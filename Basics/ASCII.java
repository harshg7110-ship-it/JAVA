// a->97, A->65, 0->48  and so on

public class ASCII {
    public static void main(String[] args){
        char ch = 'A';
        int ascii = ch;//implicit type casting from char to int
        System.out.println(ascii);//output= 65

        char ch1 = '$';
        int ascii1 = (int) ch1;//explicit type casting from char to int
        System.out.println(ascii1);//output= 36

        char harsh = '3';
        System.out.println((int)harsh);//output= 51

        char x = 'b';
        System.out.println(x + x);//output= 196

        //int to char
        int y = 65;
        char z = (char) y;
        System.out.println(z);//output= A
    }

}
