public class simple_intrest {
    public static void main(String[] args){
        int p=69, r=5, t=8;
        double si = p*r*t/100;
        System.out.println(si);//output= 27.0 which is wrong

        double si1 = p*r*t/100.0;
        System.out.println(si1);//output= 27.6 which is correct

    }
}
