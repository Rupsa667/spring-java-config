package com.example.tuition;

public class Teacher {
    private Pl pl;
    private String value;
    public Teacher(Pl pl, String value){
        this.pl=pl;
    }
    public Teacher(Pl pl) {
        this.pl = pl;
    }
    public void startclass(){
        this.pl.syntax();
    }
}
