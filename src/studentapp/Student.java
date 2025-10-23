/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentapp;

/**
 *
 * @author shaun
 */
public class Student {
    private String name;
    private String id;
    private int age;
    private String prog;
    
    //default constructor
    public Student(){
        name = " ";
        id = " ";
        age = 0;
        prog = " ";
    }
    
    //overloaded constructor
    public Student(String name, String id, String prog, int age){
        this.name = name;
        this.age = age;
        this.id = id;
        this.prog = prog;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getProg() {
        return prog;
    }

    public void setProg(String prog) {
        this.prog = prog;
    }

    public String getDetails(){
        return "Student Details: " +name+" , " +age+" ,"+id+ ", "+prog;
    }
    
    
    
}
