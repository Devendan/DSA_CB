package April_17;

import java.util.Scanner;

public class BooksAllocation {

    public static boolean canPossible (int[] books , int maxPages , int maxStu ){
        int n = books.length ;

        int pages = 0 ;
        int student = 1 ;

        for(int i = 0 ; i < n ; i++){
            if(pages+books[i] > maxPages){
                student++ ;

                pages = books[i] ;
                if(student > maxStu) return false ;
            }else{
                pages += books[i] ;
            }
        }

        return true ;
    }

    public static int bookAllc (int[] books , int students , int low , int high) {
        if(low > high ) return low ;

        int mid = (low + high)/2 ;

        if(canPossible(books, mid, students)) {
            return bookAllc(books, students, low, mid-1) ;
        }
        else{
            return bookAllc(books, students, mid+1, high) ;
        }
    }

    public static void main(String[] args) {
        
        Scanner src = new Scanner(System.in) ;
        int t = src.nextInt() ;

        while (t-- > 0 ) {
            int n = src.nextInt() ;
            int k = src.nextInt();

            int[] books = new int[n] ;
            int maxPage = 0 ;
            for(int i = 0 ; i < n ; i++){
                books[i] = src.nextInt() ;
                maxPage +=books[i] ;
            }

            int low = books[0] ;
            int high = maxPage ;

            int ans = bookAllc(books, k, low, high) ;

            System.out.println(ans);
        }
    }
    
}
