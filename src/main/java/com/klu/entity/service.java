package com.klu.entity;
import jakarta.persistence.*;
import java.util.Date;
@Entity
@Table(name = "service")   
public class service
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Temporal(TemporalType.DATE)
    @Column(name = "date")
    private Date date;

    @Column(name = "status", length = 50)
    private String status;

    
    public service()
    {
    }

    public service(String name, Date date, String status)
    {
        this.name = name;
        this.date = date;
        this.status = status;
    }

 
    public int getId()
    {
        return id;
    }

    public void setId(int id)
    {
        this.id = id;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public Date getDate()
    {
        return date;
    }

    public void setDate(Date date)
    {
        this.date = date;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    @Override
    public String toString()
    {
        return "Service [id=" + id +
               ", name=" + name +
               ", date=" + date +
               ", status=" + status +
               "]";
    }
}