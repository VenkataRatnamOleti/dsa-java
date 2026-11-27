import java.util.Scanner;
public class Picnic_for_Two{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int l = sc.nextInt();
            int a = sc.nextInt();
            int b = sc.nextInt();
            boolean[] arrA = new boolean[l];
            boolean[] arrB = new boolean[l];
            int i = 0;
            while(!arrA[i]){
                arrA[i] = true;
                i = (i+a)%l;
            }
            i = 0;
            while(!arrB[i]){
                arrB[i] = true;
                i = (i+b)%l;
            }
            int count = 0;
            for(i=0; i<l; i++){
                if(arrA[i] && arrB[i]) count++;
            }
            System.out.println(count);
        }
    }
}