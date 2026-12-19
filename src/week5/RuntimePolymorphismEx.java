package week5;
class rohithDad {
    void laddu(){
        System.out.println("rohithdad won");
    }

}
class rohith extends rohithDad{
    void laddu(){
        System.out.println("rohith won");
    }
    void jumka(){
        System.out.println("lakme jumka");
    }

}
public class RuntimePolymorphismEx {
    public static void main(String[] args) {
//        rohithDad ob=new rohithDad();
//        rohith obj1=new rohith();
          rohithDad obj =new rohith();
          obj.laddu();
          rohith obj1 = new rohith();
          obj1.jumka();
    }
}
/*
rohithDad obj =new rohith();
reference        actual object
 */