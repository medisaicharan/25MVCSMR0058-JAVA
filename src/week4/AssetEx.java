package week4;
class rohith{
    int asset(){
        return 50000;
    }

}
class siddhu extends rohith{
    @Override
    int asset() {
        return 60000;
    }
}
public class AssetEx {
    public static void main(String[] args) {
        rohith obj=new rohith();
        System.out.println(obj.asset());
        siddhu obj1=new siddhu();
        System.out.println(obj1.asset());
    }
}
