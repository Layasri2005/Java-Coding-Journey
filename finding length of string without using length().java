import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a string:");
        String str = sc.nextLine();
        int count =0;
        char[] temp = str.toCharArray();
        for(char ch:temp){
            count++;
            
        }
        System.out.println(count);
        sc.close();
    }
    
}
    
    
