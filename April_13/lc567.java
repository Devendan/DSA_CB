package April_13;
import java.util.HashMap;

public class lc567 {
    public boolean checkInclusion(String s1, String s2) {
        int n = s2.length() ;
        int m = s1.length() ;
        HashMap<Character,Integer> a = new HashMap<>() ;
        for( int i = 0 ; i < m ; i++){
            char ch = s1.charAt(i) ;
            a.put(ch, a.getOrDefault(ch , 0)+1) ;
        }
        int count = a.size() ;

        int i = 0 ; int j = 0 ;
        while(j < n){
            char ch1 = s2.charAt(j) ;
            if(a.containsKey(ch1)){
                a.put(ch1 , a.get(ch1)-1) ;
                if(a.get(ch1) == 0 ){
                    // a.remove(ch1) ;
                    count-- ;
                }
            }

            if(j-i+1 == m){
                if(count == 0 ) return true ;

                char ch0 = s2.charAt(i) ;
                if(a.containsKey(ch0)){
                    a.put(ch0 , a.get(ch0)+1) ;
                    if(a.get(ch0) == 1){
                        count++ ;
                    }
                }
                i++ ;
            }
            j++ ;
        }

        return false ;
        
    }
}
