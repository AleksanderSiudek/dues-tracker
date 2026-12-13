package com.duetracker;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;

import com.duetracker.charge.ChargeRepository;
import com.duetracker.member.MemberRepository;
import com.duetracker.payment.PaymentRepository;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class MemberControllerTest extends AbstractIntegrationTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ChargeRepository chargeRepository;
    @Autowired
    private PaymentRepository paymentRepository;
    @Autowired
    private MemberRepository memberRepository;

    @BeforeEach
    void setUp() {
        chargeRepository.deleteAll();
        paymentRepository.deleteAll();
        memberRepository.deleteAll();
    }

    @Test
    void requestingMissingMemberReturnsNotFound() throws Exception {
        mockMvc.perform(get("/members/{id}", 404L))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.detail").value("Member not found: 404"));
    }
}
