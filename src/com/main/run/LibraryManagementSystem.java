package com.main.run;

import java.util.Scanner;

import com.book.Book;
import com.library.Library;
import com.member.Member;
import com.studentmember.StudentMember;
import com.teachermember.TeacherMember;

public class LibraryManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Library library = new Library();

        while(true) {

            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Register Member");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Search Book");
            System.out.println("7. Exit");

            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();

            switch(choice) {

            case 1:

                System.out.print("Book ID : ");
                int bookId = sc.nextInt();

                sc.nextLine();

                System.out.print("Title : ");
                String title = sc.nextLine();

                System.out.print("Author : ");
                String author = sc.nextLine();

                library.addBook(new Book(bookId, title, author, true));

                break;

            case 2:

                library.viewBooks();

                break;

            case 3:

                System.out.print("Member ID : ");
                int memberId = sc.nextInt();

                sc.nextLine();

                System.out.print("Name : ");
                String name = sc.nextLine();

                System.out.println("1.Student");
                System.out.println("2.Teacher");

                int type = sc.nextInt();

                if(type == 1) {

                    Member m = new StudentMember(memberId,name);

                    library.registerMember(m);

                } else {

                    Member m = new TeacherMember(memberId,name);

                    library.registerMember(m);
                }

                break;

            case 4:

                System.out.print("Book ID : ");
                int bId = sc.nextInt();

                System.out.print("Member ID : ");
                int mId = sc.nextInt();

                library.issueBook(bId, mId);

                break;

            case 5:

                System.out.print("Book ID : ");
                bId = sc.nextInt();

                System.out.print("Member ID : ");
                mId = sc.nextInt();

                library.returnBook(bId, mId);

                break;

            case 6:

                System.out.print("Enter Book ID : ");

                Book book =
                        library.searchBook(
                                sc.nextInt());

                if(book == null) {

                    System.out.println("Book Not Found");
                }
                else {

                    System.out.println(book);
                }

                break;

            case 7:

                System.out.println("Thank You");
                System.exit(0);

            default:

                System.out.println("Invalid Choice");
                
                
                sc.close();
            }
        }
    }
}