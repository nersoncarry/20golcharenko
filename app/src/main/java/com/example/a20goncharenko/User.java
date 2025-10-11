package com.example.a20goncharenko;

public class User {
    private final String name;
    private final String surname;
    private final String age;
    private final String year_of_birth;
    private final String city;

    private final String profession;
    public User() {
        this.name = "";
        this.city = "";
        this.year_of_birth = "";
        this.age = "";
        this.surname = "";
        this.profession = "";
    }
    public User(String Name, String Surname, String age, String city, String year_of_birth, String profession) {
        this.name = Name;
        this.city = city;
        this.year_of_birth = year_of_birth;
        this.age = age;
        this.surname = Surname;
        this.profession = profession;

    }

    public String getCity() {
        return city;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public String getAge() {
        return age;
    }

    public String getYear_of_birth() {
        return year_of_birth;
    }
    public String getProfession() {
        return profession;
    }
}