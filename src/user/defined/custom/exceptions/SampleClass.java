package user.defined.custom.exceptions;

public class SampleClass {
    public static void main(String[] args) {
        try {
            String user = null; // search user from database
            if(user== null){
                throw new UserNotFoundException("User is not present!!");
            } else {
                System.out.println("user found!!");
            }
        } catch (Exception e){
            System.out.println("exception occurred : "+e.getMessage()+"----"+e.getClass());
        }

    }
}
