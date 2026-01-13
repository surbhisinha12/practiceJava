public class Calculator
{
    public static void main (String a[]){
       Demo demo = new Demo();
        int num1 = 5;
        int num2 = 5;

        int answer =  demo.add(num1,num2);
        System.out.println(answer);
    }
}

 class Demo {
    public int add(int n1 , int n2){
        int result = n1 + n2 ;
        return result;
    }
}
