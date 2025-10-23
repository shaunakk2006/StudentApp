/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package studentapp;

import javax.swing.JOptionPane;

/**
 *
 * @author shaun
 */
public class StudentApp {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String name, id, prog;
        int age;
        
        //make an empty student instance
        Student s1 = new Student();
        
        //add details to a student
        s1.setName("Shauna");
        s1.setAge(22);
        s1.setId("12345h");
        s1.setProg("BSHC");
        
        JOptionPane.showMessageDialog(null, "Name:"+s1.getName()+ "\n Age: "+s1.getAge()+"\n ID: "+s1.getId()+"\n Programme: "+s1.getProg());
        
        Student s2 = new Student("Joe","12345b","BSHC", 23);
        JOptionPane.showMessageDialog(null, "Name:"+s2.getName()+ "\n Age: "+s2.getAge()+"\n ID: "+s2.getId()+"\n Programme: "+s2.getProg());
        
        Student s3 = new Student("Barbara","54321g","BSHDS", 33);
        JOptionPane.showMessageDialog(null, s3.getDetails());
        
        s3.setProg("BSHC"); //change programme
        JOptionPane.showMessageDialog(null, s3.getDetails());
        
        name = JOptionPane.showInputDialog(null,"Enter name: ");
        id = JOptionPane.showInputDialog(null,"Enter id: ");
        age = Integer.parseInt(JOptionPane.showInputDialog(null,"Enter name: "));
        prog = JOptionPane.showInputDialog(null,"Enter programme: ");
        
        Student s4 = new Student(name, id, prog, age);
        JOptionPane.showMessageDialog(null, s4.getDetails());
        
        
    }
    
}
