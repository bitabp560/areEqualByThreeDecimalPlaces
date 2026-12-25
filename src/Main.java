public class Main {
    public static void main(String[] args) {
        //test
        System.out.println(areEqualByThreeDecimalPlaces(-3.123, 3.123));
    }

    //method
    public static boolean areEqualByThreeDecimalPlaces(double num1,double num2){
        int num1Int= (int)(num1*1000);
        int num2Int= (int)(num2*1000);
        return num1Int == num2Int;
    }
}