package org.example.restclientdemo.models;

import lombok.Data;

@Data
public class Todo {

    private Integer id;
    private Integer userId;
    private String title;
    private Boolean completed = false;



}
