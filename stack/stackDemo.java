package stack;

import java.util.Deque;
import java.util.ArrayDeque;
import java.util.Scanner;

public class stackDemo {
    private String input1;
    public void inputcirce(){
        System.out.println("input:");
        Scanner sc=new Scanner(System.in);
        input1=sc.nextLine();
        boolean find=false;
        Deque<Character> deque=new ArrayDeque<>();
        for(char str:input1.toCharArray()){
            if(str=='('||str=='{'||str=='['){
                deque.push(str);
                find=true;
            }
            else if(str=='}'||str==']'||str==')'){
                if(deque.isEmpty()){
                    System.out.println("is empty");
                }
                else if(str=='}'&&deque.peek()=='{'){
                    deque.pop();
                }
                else if(str==']'&&deque.peek()=='['){
                    deque.pop();
                }
                else if(str==')'&&deque.peek()=='('){
                    deque.pop();
                }
                else{
                    System.out.println("this is no balanced");
                }
            }
        }
        if(find==true){
            if(!deque.isEmpty()){
                System.out.println("no balance");
            }
            else{
                System.out.println("balance");
            }
        }
        sc.close();
    }
     
    

}
