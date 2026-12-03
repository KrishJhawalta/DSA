public class ORcondition {
  public static void main(String[]args){


    // OR Condition = Always make true until F | F = F
int age = 16;
boolean parentalcontrol = true;


// Condition
if(age>18|| parentalcontrol){
  System.out.println("Allowed to participate");
}
  }
else{
    System.out.println("Not allowed");
  }
  
}
