package Procurement;

public class CountHighValuePO {
    public static void main(String[] args) {
        int count=0;

        int [] PO ={20000, 300000, 500000, 5647, 6789, 567};
        for (int i=1; i<=PO.length; i++){
            count++;
        }
        System.out.println(" Total No of POs : " + count);
    }
}
