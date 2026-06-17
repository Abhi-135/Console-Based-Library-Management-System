package com.teachermember;

import com.member.Member;

public class TeacherMember extends Member {

    public TeacherMember(int memberId, String name) {

        super(memberId, name);
    }

    @Override
    public int getMaxBooks() {
        return 5;
    }

    @Override
    public String toString() {

        return super.toString() +
                "\nType : Teacher";
    }
}