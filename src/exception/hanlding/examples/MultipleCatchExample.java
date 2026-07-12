package exception.hanlding.examples;

public class MultipleCatchExample {
    public static void main(String[] args) {
        int a =10;
        int b=0;
        int res=0;
        //add dummy lines
        try{
            res=a/b;
            System.out.println("res is : "+res);
            String msg1 = "hi hello";
            String msg2 = null;
            System.out.println("length of msg1 is : "+msg1.length());
            System.out.println("length of msg2 is : "+msg2.length());
        } catch (ArithmeticException e1){
            System.out.println("Exception occurred : "+e1.getMessage()+", "+e1.getClass());
        } catch (NullPointerException e2){
            System.out.println("Exception occurred : "+e2.getMessage()+", "+e2.getClass());
        }
    }
}
