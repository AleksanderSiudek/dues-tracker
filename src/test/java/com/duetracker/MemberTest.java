package com.duetracker;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import com.duetracker.member.Member;

public class MemberTest {
    @Test
    void membersWithSameIdButDifferentNamesAreEqual() {
        var member = new Member(1L, "Jan Nowak");
        var member1 = new Member(1L, "Anna Nowak");
        var result = member.equals(member1);
        Assertions.assertThat(result).isTrue();
    }

    @Test
    void membersWithDifferentIdsAreNotEqual() {
        var member = new Member(2L, "Jan Nowak");
        var member1 = new Member(1L, "Anna Nowak");
        var result = member.equals(member1);
        Assertions.assertThat(result).isFalse();
    }

    @Test
    void memberIsNotEqualToNull() {
        var member = new Member(1L, "Jan Nowak");
        Assertions.assertThat(member.equals(null)).isFalse();
    }
}
