package April_17;

import java.util.Arrays;
import java.util.Scanner;

public class Aggressive_Cow {

    public static boolean canPlace(int[] stalls , int cow , int dist ){

        int count = 1 ;
        int last = stalls[0] ;

        for(int i = 1 ; i < stalls.length ;i++){
            if(stalls[i]-last >= dist ){
                count++ ;
                last = stalls[i] ;
                if(count == cow ) return true ;
            }
        }
        return false ;
    }

    public static int minDisCow (int[] stalls , int cow , int low , int high ){
        if(low > high) return high ;

        int mid = (low+high)/2 ;

        if(canPlace(stalls, cow, mid)){
            return minDisCow(stalls, cow, mid+1, high) ;
        }
        
        else{
            return minDisCow(stalls, cow, low, mid-1) ;
        }
    }
    public static void main(String[] args) {

        Scanner src = new Scanner (System.in) ;
        int t = src.nextInt() ;

        while(t-- > 0 ){
            int n = src.nextInt() ;
            int cow = src.nextInt() ;
            int[] stalls = new int[n] ;

            for(int i = 0 ; i < n ; i++){
                stalls[i] = src.nextInt() ;
            }

            Arrays.sort(stalls);
            int low = 0 ;
            int high = stalls[n-1] -stalls[0] ;
            
            int ans = minDisCow(stalls, cow, low, high) ;

            System.out.println(ans ); 
        }
        
    }
}
