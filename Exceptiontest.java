import java.io.*;
import java.util.*;

class userexception extends Exception {
public userexception(String msg) {
super(msg);
}
}

class except {
public static void main(String[] args) {
Scanner s = new Scanner(System.in);

try {
System.out.println("Enter your deposit amount : ");
int deposit = s.nextInt();

if(deposit <= 50000) {
System.out.println("Take a cash");
} 
else {
String msg = "Entered amount more than limit. Enter the amount less than 50000";
userexception e = new userexception(msg);
throw e;
}
}

catch(userexception ex) {
System.out.println(ex.getMessage());
}
}
}