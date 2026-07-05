package com.library;

import com.library.controller.LibraryController;
import com.library.enums.Genre;
import com.library.enums.Status;
import com.library.model.Author;
import com.library.model.Book;

import java.util.Arrays;
import java.util.Scanner;

public class LibraryManagement {

    public static void main(String args[]){
        LibraryController libraryController;
        System.out.println("-------------------Welcome to Library Management --------------------");
        Scanner sc=new Scanner(System.in);
        int choice;
        System.out.println("Enter the Choice ?");

        System.out.println("1.Insert Book");
        System.out.println("2.FindBooksByAuthor");
        System.out.println("3.FindBooksBorrowedByMember");
        System.out.println("4.Update MemberShip");

        choice=sc.nextInt();
        sc.nextLine();
        switch (choice){
            case 1 -> {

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

                Author author = new Author();

                System.out.println("Enter Author Name:");
                author.setName(sc.nextLine());

                System.out.println("Enter Author Country:");
                author.setCountary(sc.nextLine());

                author = libraryController.saveAuthor(author);

                book.setAuthor(author);

                book = libraryController.saveBook(book);

                System.out.println("Book Saved Successfully.");
            }
        }
    }
}
