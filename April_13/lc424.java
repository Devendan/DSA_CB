package April_13;

public class lc424 {
    public int characterReplacement(String s, int k) {
        int n = s.length() ;
        int i = 0 ;
        int j = 0 ;
        int maxFreq = 0 ;
        int maxLen = 1 ;
        int[] freq = new int[26] ;

        while( j < n){
            char ch = s.charAt(j) ;
            freq[ch - 'A']++ ;

            maxFreq = Math.max(maxFreq , freq[ch - 'A']) ;

            while( (j-i+1) - maxFreq > k ){
                char chl = s.charAt(i) ;
                freq[chl - 'A']-- ;

                i++ ;
            }
            maxLen = Math.max(maxLen , j-i+1) ;
            j++ ;
        }
        return maxLen ;
    }
}
    

