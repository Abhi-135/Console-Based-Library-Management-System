package com.studentmember;

import com.member.Member;

public class StudentMember extends Member {

    public StudentMember(int memberId, String name) {

        super(memberId, name);
    }

    @Override
    public int getMaxBooks() {
        return 2;
    }

    @Override
    public String toString() {

        return super.toString() +
                "\nType : Student";
    }
}