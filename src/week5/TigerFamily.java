package week5;
class sherni{
    void eating(){
        System.out.printf("sherni won");

    }

}
class pulli extends sherni{
    void eating(){
        System.out.printf("pulli won");

    }

}
class pullichinnabidda extends pulli{
    void eating(){
        System.out.printf("pullichinnabidda won");

    }
    void ludo(){
        System.out.printf("pullichinnabidda ludo won");
    }
}
public class TigerFamily {
public static void main(String[] args) {
    sherni obj=new pulli();
    obj.eating();

    }
}
