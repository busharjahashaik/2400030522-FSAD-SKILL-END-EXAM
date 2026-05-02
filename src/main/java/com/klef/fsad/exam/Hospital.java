package com.klef.fsad.exam;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "hospital")
public class Hospital 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String description;

    @Temporal(TemporalType.DATE)
    private Date date;

    private String status;
    private String location;
    private int capacity;

    public Hospital() {}

    public Hospital(String name, String description, Date date,
                    String status, String location, int capacity) {
        this.name = name;
        this.description = description;
        this.date = date;
        this.status = status;
        this.location = location;
        this.capacity = capacity;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public Date getDate() { return date; }
    public String getStatus() { return status; }
    public String getLocation() { return location; }
    public int getCapacity() { return capacity; }
}