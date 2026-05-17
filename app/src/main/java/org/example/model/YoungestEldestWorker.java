package org.example.model;

import java.sql.Date;

public class YoungestEldestWorker {
    private String name;
    private Date birthday;
    private String type;

    public YoungestEldestWorker(String name, Date birthday, String type) {
        this.name = name;
        this.birthday = birthday;
        this.type = type;
    }

    public String getName() { return name; }
    public Date getBirthday() { return birthday; }
    public String getType() { return type; }
}