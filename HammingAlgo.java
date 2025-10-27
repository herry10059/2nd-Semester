public class HammingAlgo{
    public static void main(String[] args) {
        int[] inp = { 1,  0, 1, 1,  0, 1, 1, 0, 1, 0, 1, 0};
        int tot = totalParityBit(inp);

        System.out.println(tot);
    }

    public static int totalParityBit (int[] inp){
        int lengthOfInp = inp.length;

        int r =0 ;

        while(Math.pow(2, r) < lengthOfInp + r + 1){
            r++;
        }


        return r ;
    }

    // public static int[] paritybitPlacer(int totalparityBit, int[] inp){
    //     int lengthOfInp = inp.length;

    //     int[] placedArr = new int[totalparityBit + lengthOfInp];

    //     for (int i = 0; i < placedArr.length; i++) {

    //         if (i ) {   
    //             placedArr[i] = inp[i];
    //         }
    //     }
    // }

    
}