class Solution {
    public char nextGreatestLetter(char[] letters, char target) {

        int low = 0 ;
        int high = letters.length - 1 ;
        int ascii = (int ) target ;

        while(low <= high){

            int mid = low +( high - low ) / 2 ;
            int compare = (int) letters[mid] ;

            if(compare > ascii ){
                high = mid - 1 ;
            }
            else{
                low = mid + 1 ;
            }

           


        }

        return letters[low % letters.length ] ;
        
    }
}