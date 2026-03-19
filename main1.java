import java.util.*;
class Student {
    int regno;
    String name;
    String course;
    String dep;
    String email;
    
    Student(int a, String b, String c, String d, String e){
            
            this.regno = a;
            this.name = b;
            this.course = c;
            this.dep = d;
            this.email = e;
    }
}
    public class Solution {
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter the student detail");
           
            int n = sc.nextInt();
            Student s[] = new Student[n];
            for(int i=0;i<n;i++){
                System.out.println("Enter the Student number" +(i+1));

                String input = sc.nextLine();
                String arr[] = input.split("#");
                int a = Integer.parseInt(arr[0]);
                String b = arr[1];
                String c = arr[2];
                String d = arr[3];
                String e = arr[4];
                s[i] = new Student(a,b,c,d,e);
            } 
            for(int i=0;i<n;i++){
               	System.out.println("Student Detail");
       		    System.out.println("Reg.No: "+s[i].regno);  
       		    System.out.println("Student name: "+s[i].name);
        	    System.out.println("Course: "+s[i].course);
        	    System.out.println("Department: "+s[i].dep);
        	    System.out.println("Email Id: "+s[i].email);
            }


        }
    }
