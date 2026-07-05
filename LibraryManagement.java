package com.library;

import com.library.controller.LibraryController;
import com.library.enums.Genre;
import com.library.enums.MembershipType;
import com.library.enums.Status;
import com.library.model.Author;
import com.library.model.Book;
import com.library.model.Member;

import java.time.Instant;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class LibraryManagement {

    public static void main(String args[]) {
        LibraryController libraryController;
        Scanner sc = new Scanner(System.in);
        int choice;
        while (true) {
            System.out.println("-------------------Welcome to Library Management --------------------");

            System.out.println("Enter Your Choice:");
            System.out.println("1.  Add Author");
            System.out.println("2.  Add Member");
            System.out.println("3.  Add Book");
            System.out.println("4.  Find Author By Id");
            System.out.println("5.  Find Book By Id");
            System.out.println("6.  Find Member By Id");
            System.out.println("7.  View All Authors");
            System.out.println("8.  View All Books");
            System.out.println("9.  View All Members");
            System.out.println("10. Update Book");
            System.out.println("11. Update Member");
            System.out.println("12. Delete Book");
            System.out.println("13. Delete Author");
            System.out.println("14. Delete Member");
            System.out.println("15. Find Books By Author");
            System.out.println("16. Find Books Borrowed By Member");
            System.out.println("17. Filter Books");
            System.out.println("0. Exit");
            System.out.print("Enter Your Choice: ");

            choice = sc.nextInt();
            if (choice == 0) {
                    break;
                }
            sc.nextLine();
            switch (choice) {

                case 1 -> {
                    Author author = new Author();
                    libraryController = new LibraryController();

                    System.out.println("Enter Author Name:");
                    author.setName(sc.nextLine());

                    System.out.println("Enter Author Country:");
                    author.setCountary(sc.nextLine());

                    author = libraryController.saveAuthor(author);
                    System.out.println(author);


                    System.out.println("Author Saved Successfully.");
                    break;
                }
                case 2 -> {
                    libraryController = new LibraryController();
                    Member member = new Member();
                    System.out.println("Enter Member Name : ");
                    member.setName(sc.nextLine());
                    System.out.println("Enter Member Email : ");
                    member.setEmail(sc.nextLine());
                    System.out.println("Enter MemberShip Type : ");
                    Arrays.stream(MembershipType.values()).forEach(System.out::println);
                    member.setMembershipType(MembershipType.valueOf(sc.nextLine()));
                    member.setJoinedAt(Instant.now());
                    member = libraryController.saveMember(member);
                    System.out.println(member);
                    break;

                }
                case 3 -> {

                    libraryController = new LibraryController();

                    Book book = new Book();

                    System.out.println("Enter Book Title:");
                    book.setTitle(sc.nextLine());

                    System.out.println("Select Genre:");

                    Arrays.stream(Genre.values()).forEach(System.out::println);

                    book.setGenre(Genre.valueOf(sc.nextLine().toUpperCase()));

                    System.out.println("Select Status:");

                    Arrays.stream(Status.values()).forEach(System.out::println);

                    book.setStatus(Status.valueOf(sc.nextLine().toUpperCase()));

                    System.out.println("Enter Published Year:");

                    int year = sc.nextInt();
                    sc.nextLine();

                    book.setPublishedYear(year);

                    book = libraryController.saveBook(book);
                    System.out.println(book);
                    break;
                }
case  4->{
    libraryController = new LibraryController();
    System.out.println("Enter the Author Id : ");
    int id = sc.nextInt();
    Author author = libraryController.findAuthorById(id);
    System.out.println(author);
    break;
}
                case 5 -> {
                    libraryController = new LibraryController();
                    System.out.println("Enter the Book Id : ");
                    int id = sc.nextInt();
                    Book book = libraryController.findBookById(id);
                    System.out.println(book);
                    break;

                }
                case 6 -> {
                    libraryController = new LibraryController();
                    System.out.println("Enter the Member Id : ");
                    int id = sc.nextInt();
                    Member member=libraryController.findMemberById(id);
                    System.out.println( member);
                    break;


                }
                case 7->{
                    libraryController = new LibraryController();
                    System.out.println("All Authors : ");

                    List<Author> author = libraryController.findAllAuthor();
                    System.out.println(author);
                    break;

                }
                case 8 ->{
                    libraryController = new LibraryController();
                    System.out.println("All Books : ");

                    List<Book> book = libraryController.findAllBooks();
                    System.out.println(book);
                    break;

                }
                case 9->{
                    libraryController = new LibraryController();
                    System.out.println("All Members : ");

                    List<Member> members = libraryController.findAllMembers();
                    System.out.println(members);
                    break;
                }
                default -> System.out.println("wrong choice");



            }
        }

    }
}
