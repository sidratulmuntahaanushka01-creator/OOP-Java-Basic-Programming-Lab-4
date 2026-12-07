public class else_if_1{
    public static void main(String [] args){
       
        int isStudent = 3 ;
        if(isStudent == 1){
            System.out.println("You are enrolled as a student");
        } else if(isStudent == 0){
            System.out.println("You are not enrolled");
        }
        else{
            System.out.println("you need to provide a valid id");
        }

    }
}