package com.library;

import java.util.ArrayList;

import com.book.Book;
import com.member.Member;

public class Library {

    ArrayList<Book> books = new ArrayList<>();
    ArrayList<Member> members = new ArrayList<>();

    public Library() {

        books.add(new Book(101,"Java","James Gosling",true));
        books.add(new Book(102,"Python","Guido",true));
        books.add(new Book(103,"C","Dennis Ritchie",true));
        books.add(new Book(104,"C++","Bjarne",true));
        books.add(new Book(105,"DSA","Mark Weiss",true));
        books.add(new Book(106,"OS","Galvin",true));
        books.add(new Book(107,"CN","Tanenbaum",true));
        books.add(new Book(108,"DBMS","Korth",true));
        books.add(new Book(109,"AI","Russell",true));
        books.add(new Book(110,"Cyber Security","Stallings",true));
    }

    public void addBook(Book book) {

        books.add(book);

        System.out.println("Book Added");
    }

    public void registerMember(Member member) {

        members.add(member);

        System.out.println("Member Registered");
    }

    public void viewBooks() {

        for(Book b : books) {
            System.out.println(b);
            System.out.println("----------------");
        }
    }

    public Book searchBook(int bookId) {

        for(Book b : books) {

            if(b.getBookId() == bookId) {
                return b;
            }
        }

        return null;
    }

    public Member searchMember(int memberId) {

        for(Member m : members) {

            if(m.getMemberId() == memberId) {
                return m;
            }
        }

        return null;
    }

    public void issueBook(int bookId,
                          int memberId) {

        Book book = searchBook(bookId);

        Member member = searchMember(memberId);

        if(book == null) {
            System.out.println("Book Not Found");
            return;
        }

        if(member == null) {
            System.out.println("Member Not Found");
            return;
        }

        if(!book.isAvailable()) {

            System.out.println("Book Already Issued");
            return;
        }

        if(member.getIssuedBooks()
                >= member.getMaxBooks()) {

            System.out.println("Issue Limit Reached");
            return;
        }

        book.setAvailable(false);

        member.issueBook();

        System.out.println("Book Issued");
    }

    public void returnBook(int bookId,
                           int memberId) {

        Book book = searchBook(bookId);

        Member member = searchMember(memberId);

        if(book == null || member == null) {

            System.out.println("Invalid Data");
            return;
        }

        book.setAvailable(true);

        member.returnBook();

        System.out.println("Book Returned");
    }
}