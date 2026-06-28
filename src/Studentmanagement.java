import java.sql.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Studentmanagement{
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        while(true){
            System.out.println("=====Student Management system====");
            System.out.println("1.ADD Student");
            System.out.println("2.VIEW Student");
            System.out.println("3.UPDATE Student");
            System.out.println("4.DELETE Student");
            System.out.println("5.SEARCH Student");
            System.out.println("6.EXIT");
            System.out.println("enter your choice");
            int choice=sc.nextInt();
            switch(choice){
            case 1:
                addStudent(sc);
                break;
            case 2:
                viewStudent();
                break;
            case 3:
                updateStudent();
                break;
            case 4:
                deleteStudent();
                break;
            case 5:
                searchStudent();
                break;
            case 6:
                System.out.println("THANK YOU");
                break;
            default:
                System.out.println("INVALID");
                break;                        
 
 
 
            }}}
            public static void addStudent(Scanner sc){
                try{
                    Connection con=DBconnection.getConnection();
                    System.out.println("Enter Student id");
                    int id=sc.nextInt();
                    System.out.println("Enter Student name");
                    String  name=sc.next();
                    System.out.println("Enter Student Age");
                    int age=sc.nextInt();
                    PreparedStatement ps=con.prepareStatement("INSERT INTO student VALUES(?,?,?)");
                    ps.setInt(1,id);
                    ps.setString(2,name);
                    ps.setInt(3,age);
                    int rows=ps.executeUpdate();
                    if(rows>0){
                        System.out.println("Student add sucessfully");
                    }else{
                        System.out.println(" failed add student");
                    }
                    con.close();
                }catch(Exception e){
                    e.printStackTrace();
                }
            }
 
     public static void viewStudent(){
        try{
            Connection con=DBconnection.getConnection();
            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery("SELECT *FROM student");
            System.out.println(".....student details.....");
            while(rs.next()){
                System.out.println("ID:"+rs.getInt("id"));
                System.out.println("Name:"+rs.getString("name"));
                System.out.println("Age:"+rs.getInt("age"));
                System.out.println("...........");

            }
            con.close();

            }catch(Exception e){
                e.printStackTrace();
            }
             
        }    

    public static void searchStudent(){
        try{
           Connection con=DBconnection.getConnection();
           System.out.println("enter your id: ");
           Scanner sc=new Scanner(System.in);
           int id=sc.nextInt();
           PreparedStatement ps=con.prepareStatement("SELECT *FROM student where id=?");
           ps.setInt(1,id);
           ResultSet rs=ps.executeQuery();
           if(rs.next()){
                System.out.println("ID:"+rs.getInt("id"));
                System.out.println("Name:"+rs.getString("name"));
                System.out.println("Age:"+rs.getInt("age"));
                System.out.println("...........");

            }else{
                 System.out.println("not found");
                 }
           con.close();
            }catch(Exception e){
                e.printStackTrace();
            }
    } 
    public static void updateStudent(){
        try{
             Connection con=DBconnection.getConnection();
             System.out.println("enter your id: ");
             Scanner sc=new Scanner(System.in);
            int id=sc.nextInt();
            System.out.println("enter age");
            int age=sc.nextInt();
            PreparedStatement ps=con.prepareStatement(
                "UPDATE student SET age =? WHERE ID=?");
            ps.setInt(1,age);
            ps.setInt(2,id);
            int rows=ps.executeUpdate();
            System.out.println(rows+"rows updated");
            System.out.println("data updated sucessfully");
            con.close();
        }
            catch(Exception e){
                e.printStackTrace();
            }
            
           
        }
    public static void deleteStudent(){
        try{
            Connection con=DBconnection.getConnection();
            System.out.println("enter id to be deleted");
            Scanner sc=new Scanner(System.in);
            int id=sc.nextInt();
            PreparedStatement ps=con.prepareStatement("DELETE FROM student WHERE id=?");
            ps.setInt(1,id);
            int rows=ps.executeUpdate();
            System.out.println("data deleted sucessfully");
            con.close();
        }catch(Exception e){
            e.printStackTrace();
        }

        }
    }    
           


    

