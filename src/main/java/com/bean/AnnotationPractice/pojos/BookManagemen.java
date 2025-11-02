package com.bean.AnnotationPractice.pojos;

import java.awt.print.Book;
import java.util.List;

public class BookManagemen {

    private String bookCategory;
    private String bookShell;
     private List<Book> book;

    public BookManagemen(String bookCategory,String bookShell,List<Book> book){
        this.bookCategory = bookCategory;
        this.bookShell = bookShell;
        this.book = book;
    }
}
