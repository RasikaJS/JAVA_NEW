package JavaLearn;

public class Array2 {
    public static void main(String[] args) {

        int[] arr = {23, 2, 34, 56, 67, 89, 45, 26};

        int evenCount = 0;
        int oddCount = 0;

        // 1️⃣ Count even and odd numbers
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }

        // 2️⃣ Print total even count
        System.out.println("Total Even Numbers: " + evenCount);

        // 3️⃣ Print all even elements
        System.out.print("Even Elements: ");
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                System.out.print(arr[i] + " ");
            }
        }

        System.out.println();

        // 4️⃣ Print total odd count
        System.out.println("Total Odd Numbers: " + oddCount);

        // 5️⃣ Print all odd elements
        System.out.print("Odd Elements: ");
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}
