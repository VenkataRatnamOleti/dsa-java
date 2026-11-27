import java.util.Scanner;
import java.util.Arrays;
public class Grapefruit_Juice{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            int k = sc.nextInt();
            int p = sc.nextInt();
            int[] arr = new int[n];
            for(int i=0; i<n; i++){
                arr[i] = sc.nextInt();
            }
            Arrays.sort(arr);
            long totalJoy = 0;
            for(int i=0; i<n; i+=k){
                int count = 0;
                long sum = 0;
               for(int j=i; j<n && j<i+k; j++){
                    sum += arr[j];
                    count++;
                }
                
                if(count == k && p > sum) totalJoy += p;
                else totalJoy += sum;
            }
            System.out.println(totalJoy);
        }
        sc.close();
    }
}