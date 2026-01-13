public class myEncapsulation{
    public static void main(String[] args) {
        Secret s = new Secret();
        s.setAge(25);
        s.setheight(5.2f);
        s.setName("Amita");
        System.out.println("Name : " +s.getName() + ", "  + "height : " +s.getHeight()+ ", " + "Age :" +s.getAge());
    }
}
 class Secret
{
    private String name;
    private int age;
    private float  height;
    public int getAge(){
        return age;
    }
    public void setAge(int a){
            age = a ;
    }
    public float getHeight(){
        return height;
    }
     public void setheight(float h){
            height = h ;
    }
    public String getName(){
           return name;
    }
     public void setName(String n){
            name= n ;
    }
    
}
