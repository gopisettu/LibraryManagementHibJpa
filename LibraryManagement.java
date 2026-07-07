package com.library;

import com.library.controller.LibraryController;
import com.library.dto.EventRegistrationDto;
import com.library.enums.Genre;
import com.library.enums.MembershipType;
import com.library.enums.Status;
import com.library.model.Author;
import com.library.model.Book;
import com.library.model.EventRegistration;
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
            System.out.println("12. Update Author");
            System.out.println("13. Delete Book");
            System.out.println("14. Delete Author");
            System.out.println("15. Delete Member");
            System.out.println("16. Find Books By Author");
            System.out.println("17. Find Books Borrowed By Member");
            System.out.println("18. Filter Books");
            System.out.println("19. Find Registrations For Event");
            System.out.println("20. Find No Shows For Event");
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
                    book.setGenre(Genre.valueOf(sc.nextLine().trim().toUpperCase()));

                    System.out.println("Select Status:");
                    Arrays.stream(Status.values()).forEach(System.out::println);
                    book.setStatus(Status.valueOf(sc.nextLine().trim().toUpperCase()));

                    System.out.println("Enter Published Year:");
                    book.setPublishedYear(Integer.parseInt(sc.nextLine()));

                    // ----------- Author ----------------
                    System.out.println("Enter Author Id:");
                    int authorId = sc.nextInt();

                    Author author = libraryController.findAuthorById(authorId);

                    if (author == null) {
                        System.out.println("Author Not Found.");
                        break;
                    }

                    book.setAuthor(author);

                    // ----------- Borrowed Member ----------------
                    if (book.getStatus() == Status.BORROWED) {

                        System.out.println("Enter Member Id:");
                        int memberId = sc.nextInt();

                        Member member = libraryController.findMemberById(memberId);

                        if (member == null) {
                            System.out.println("Member Not Found.");
                            break;
                        }

                        book.setBorrowedBy(member);

                    } else {

                        book.setBorrowedBy(null);
                    }

                    Book savedBook = libraryController.saveBook(book);

                    System.out.println("Book Saved Successfully");
                    System.out.println(savedBook);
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

                case 10->{
                    libraryController=new LibraryController();
                    System.out.println("Enter Book Id to Update : ");
                    int id=sc.nextInt();
                    sc.nextLine();
                    Book book=libraryController.findBookById(id);
                    if(book != null){
                        System.out.println("Enter New Title : ");
                        book.setTitle(sc.nextLine());
                        System.out.println("Entre New Type : ");
                        Arrays.stream(Genre.values()).forEach(System.out::println);
                        book.setGenre(Genre.valueOf(sc.nextLine()));
                        System.out.println("Enter New Status : ");
                        Arrays.stream(Status.values()).forEach(System.out::println);
                        book.setStatus(Status.valueOf(sc.nextLine()));

                        System.out.println("Enter Published Year:");
                        book.setPublishedYear(sc.nextInt());

                        book = libraryController.updateBook(book);

                        System.out.println("Book Updated Successfully.");
                        System.out.println(book);


                    }
                    else {
                        System.out.println("Book not found ");
                    }

                }
                case 12->{
                    libraryController=new LibraryController();

                    System.out.println("Enter Author Id: ");
                    int authorId=sc.nextInt();
                    Author author=libraryController.findAuthorById(authorId);
                    if(author==null){
                        System.out.println("Invalid author Id"+authorId);
                    }
                    else {sc.nextLine();
                        System.out.println("Enter New Name : ");
                        author.setName(sc.nextLine());
                        System.out.println("Enter New Country : ");
                        author.setCountary(sc.nextLine());
                       author=libraryController.updateAuthor(author);
                        System.out.println(author);

                    }



                }

                case 11->{
                    libraryController=new LibraryController();
                    System.out.println("Enter Member Id to Update : ");
                    int id=sc.nextInt();
                    sc.nextLine();
                    Member member=libraryController.findMemberById(id);
                    if(member != null){
                        System.out.println("Enter New Name : ");
                        member.setName(sc.nextLine());
                        System.out.println("Entre New Email : ");
                        member.setEmail(sc.nextLine());
                        System.out.println("Enter New MemberShipType : ");
                        Arrays.stream(MembershipType.values()).forEach(System.out::println);
                        member.setMembershipType(MembershipType.valueOf(sc.nextLine()));



                        member = libraryController.updateMember(member);

                        System.out.println("Member Updated Successfully.");
                        System.out.println(member);


                    }
                    else {
                        System.out.println("Book not found ");
                    }






                }

                case 13 -> {
                    try {
                        System.out.println("Enter Book Id to Delete : ");
                        int bookId = sc.nextInt();
                        libraryController = new LibraryController();
                        libraryController.deleteBook(bookId);
                        System.out.println("Book successfully Deleted");
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                }

                case 14->{
                    try {
                        System.out.println("Enter Author Id to Delete : ");
                        int authorId = sc.nextInt();
                        libraryController = new LibraryController();
                        libraryController.deleteAuthor(authorId);
                        System.out.println("Author successfully Deleted");
                    }catch (Exception e){
                        System.out.println(e.getMessage());
                    }
                    break;

                }
                case 15 ->{
                    try {
                        System.out.println("Enter Member Id to Delete : ");
                        int memberId = sc.nextInt();
                        libraryController = new LibraryController();
                        libraryController.deleteMember(memberId);
                        System.out.println("Member successfully Deleted");
                    }catch (Exception e){
                        System.out.println(e.getMessage());
                    }
                    break;
                }
                case 16 ->{
                    try {


                    libraryController=new LibraryController();
                    System.out.println("Enter the Author Id : ");
                    int authorId=sc.nextInt();
                   List<Book> book=libraryController.findBookByAuthor(authorId);
                    System.out.println(book);}
                    catch (Exception e){
                        System.out.println(e.getMessage());
                    }
                   break;
                }
                case 17 ->{

                    try {


                        libraryController=new LibraryController();
                        System.out.println("Enter the Member Id : ");
                        int memberId=sc.nextInt();
                        List<Book> book=libraryController.findBorrowedBooks(memberId);
                        System.out.println(book);}
                    catch (Exception e){
                        System.out.println(e.getMessage());
                    }
                }
                case 18 ->{
                    libraryController=new LibraryController();
                    Genre genre=Genre.HISTORY ;
                    Status status=Status.LOST;
                    int year=0;
                    int authorId=0;
                    String title=null;
                    List<Book> book=libraryController.filterBooks(genre,status,year,authorId,title);
                    book.forEach(System.out::println);
                }
                case 19 ->{
                    libraryController=new LibraryController();
                    System.out.println("Enter Event Id : ");
                    long eventId=sc.nextInt();
                    List<EventRegistrationDto> eventRegistrationsDto=libraryController.findRegistrationsForEvent(eventId);
                    eventRegistrationsDto.forEach(System.out::println);
                }
                case 20 ->{
                    libraryController=new LibraryController();
                    System.out.println("Enter Event Id : ");
                    long eventId=sc.nextInt();
                    List<EventRegistrationDto> eventRegistrationsDto=libraryController.findNoShowsForEvent(eventId);
                    eventRegistrationsDto.forEach(System.out::println);

                }

                default -> System.out.println("wrong choice");




            }
        }

    }
}
