package com.bean.AnnotationPractice.pojos;

import org.springframework.context.annotation.Bean;

import java.util.Date;

public class Books {

    private String title;
    private String authorName;
    private Date publishYear;

    public Books(String title,String authorName,Date publishYear){
        this.title = title;
        this.authorName = authorName;
        this.publishYear = publishYear;
    }
}
