package com.example.employemanagement;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class employe {
@Id
int id;
int age;
int salery;
String name;
String date;

public int getId() {
    return id;
}
public void setId(int id) {
    this.id = id;
}
public int getAge() {
    return age;
}
public void setAge(int age) {
    this.age = age;
}
public int getSalery() {
    return salery;
}
public void setSalery(int salery) {
    this.salery = salery;
}
public String getName() {
    return name;
}
public void setName(String name) {
    this.name = name;
}
public String getDate() {
    return date;
}
public void setDate(String date) {
    this.date = date;
}

}
