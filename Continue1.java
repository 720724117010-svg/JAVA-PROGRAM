public class Continue1 {
    public static void main(String[]args){
        
        for(int i=1;i<=5;i++){
            switch(i){
                case 1, 2 -> System.out.println(i);
                    case 3 -> {
                }

                        case 4, 5 -> {
                            i=i+1;
                            System.out.println(i);
                }
                        default -> System.out.println("default");
                        
            }
        }
    }
}

