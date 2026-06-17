package com.member;

public abstract class Member {

    private int memberId;
    private String name;
    private int issuedBooks;

    public Member(int memberId, String name) {

        this.memberId = memberId;
        this.name = name;
        this.issuedBooks = 0;
    }
    
    Member(){
    	
    }

    public int getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public int getIssuedBooks() {
        return issuedBooks;
    }

    public void issueBook() {
        issuedBooks++;
    }

    public void returnBook() {
        issuedBooks--;
    }

    public abstract int getMaxBooks();

    @Override
    public String toString() {

        return "Member ID : " + memberId +
                "\nName : " + name;
    }
}