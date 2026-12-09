public class condition{
  public static void main(String[] args) {
  
    // variables
    int age = 20;
    boolean ticket = true;


    // AND condition == works only if both condition true
    if(age>18&&ticket){
      System.out.println("Eligible");
    }

/*
 * True | True = True
 * True | False = False
 * False | False = False
 * False | True = False
 *
 *
 * 
A	B	!A (NOT)	A && B (AND)	A || B (OR)	A ^ B (XOR)
false	false	true	false	false	false
false	true	true	false	true	true
true	false	false	false	true	true
true	true	false	true	true	false


  }
}
