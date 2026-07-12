package exception.hanlding.examples;

public class ThrowExample {
    public static void main(String[] args) {
        int a =20;
        // add dummy lines
        try{
            if(a!=20){
                System.out.println("a is : "+a);
            } else {
                throw new RuntimeException("a is 20, hence manually throwing an exception");
            }
            //add dummy lines
        } catch (Exception e){
            System.out.println("exception occurred : "+e.getMessage()+", "+e.getClass());
        }
    }
}
