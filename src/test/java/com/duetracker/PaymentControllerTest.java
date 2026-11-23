package com.duetracker;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.http.MediaType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.Assert.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import com.duetracker.charge.Charge;
import com.duetracker.charge.ChargeRepository;
import com.duetracker.member.Member;
import com.duetracker.member.MemberRepository;
import com.duetracker.payment.Payment;
import com.duetracker.payment.PaymentRepository;

class PaymentControllerTest extends AbstractIntegrationTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ChargeRepository chargeRepository;
    @Autowired
    private PaymentRepository paymentRepository;
    @Autowired
    private MemberRepository memberRepository;
    private Payment savedPayment;

    @BeforeEach
    void setUp() {
        chargeRepository.deleteAll();
        paymentRepository.deleteAll();
        memberRepository.deleteAll();
        memberRepository.save(new Member(2L, "Anna Nowak"));
        chargeRepository.save(new Charge(2L, new BigDecimal("100.00"), LocalDate.of(2026, 1, 27), "payment"));
        savedPayment = paymentRepository
                .save(new Payment(null, 2L, new BigDecimal("60.00"), LocalDate.of(2026, 2, 27)));
    }

    @Test
    void listedPaymentsContainId() throws Exception {
        mockMvc.perform(get("/payments"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").exists());
    }

    @Test
    void createdPaymentReturnsId() throws Exception {
        mockMvc.perform(post("/payments")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"idOfMember": 2, "amount": 30.00, "date": "2026-03-01"}
                        """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists());
    }

    @Test
    void deletedPaymentIsRemoved() throws Exception {
        mockMvc.perform(delete("/payments/" + savedPayment.id()))
                .andExpect(status().isNoContent());
        Assertions.assertThat(paymentRepository.findAll()).isEmpty();
    }
}
