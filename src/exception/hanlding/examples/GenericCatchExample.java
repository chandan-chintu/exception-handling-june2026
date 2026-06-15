package exception.hanlding.examples;

public class GenericCatchExample {
    public static void main(String[] args) {
        int a =10;
        int b=10;
        int res=0;
        try{
            res=a/b;
            System.out.println("res is : "+res);

            String msg1 = "hi hello";
            String msg2 = null;
            System.out.println("length of msg1 is : "+msg1.length());
            System.out.println("length of msg2 is : "+msg2.length());
        } catch (Exception e1){
            System.out.println("Exception occurred : "+e1.getMessage()+", "+e1.getClass());
        }

    }
}
