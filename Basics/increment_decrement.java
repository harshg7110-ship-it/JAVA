public class increment_decrement {
    public static void main(String[] args) {
        int a = 10;
        System.out.println(a++);//output= 10
        System.out.println(a);//output= 11 because a is incremented after the print statement

        int b = 20;
        System.out.println(++b);//output= 21 because b is incremented before the print statement
        System.out.println(b);//output= 21

        int x=10;
        int y=x++;
        System.out.println(x+" "+y);//output= 11 10

        int z=10;
        int t=++z;
        System.out.println(z+" "+t);//output= 11 11
    }
}
