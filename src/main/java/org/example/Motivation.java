package org.example;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Motivation {
    int id;
    String content;
    String author;
    LocalDateTime regDate;

    public Motivation(int id, String content, String author, LocalDateTime regDate) {
        this.id = id;
        this.content = content;
        this.author = author;
        this.regDate = regDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getRegDate() {
        DateTimeFormatter regDateFormat = DateTimeFormatter.ofPattern("yy-MM-dd HH:mm:ss");
        String regDateStr = regDate.format(regDateFormat);
        return regDateStr;
    }

    public void setRegDate(LocalDateTime regDate) {
        this.regDate = regDate;
    }

    @Override
    public String toString() {
        return "Motivation{" +
                "id=" + id +
                ", content='" + content + '\'' +
                ", author='" + author + '\'' +
                ", regDate='" + regDate + '\'' +
                '}';
    }
}
