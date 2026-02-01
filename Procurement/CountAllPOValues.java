package Procurement;

public class CountAllPOValues {
    public static void main(String[] args) {

        int total=0;
        int [] poValues={20000, 300000, 500000, 5647, 6789, 567};

        for(int i=0 ; i<poValues.length;i++){
            total=total+poValues[i];
        }
        System.out.println(" Total values of PO:" + total);
    }
}
