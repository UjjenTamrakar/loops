public class first10 {
    public static void main(String[] args){
        for(int i = 2; i <= 10; i += 2) {
            System.out.println(i);
        }

        int a = 2;
        while(a <= 10){
            System.out.println(a);
            a += 2; 
        }

        a = 2; 
        do {
            System.out.println(a);
            a += 2; 
        } while(a <= 10);
    }
}