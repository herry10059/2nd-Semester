public class h2 {
    public static void main(String[] args) {
        int [] inp = {1,1,0,0,0,0,1,1,1,0,0,1};
        int [] msg = {2,9,9,1,9,1,0,0,9,0,0,1,1,1,0,0,9,1};
        String ParityScheme = "ODD";   // choose "ODD" or "EVEN"

        int msglength = msg.length;
        int sum2 = 0, hammingbit2 = 0;

        // Take 2, skip 2
        for(int i = 3; i < msglength; i += 4) {   
            sum2 += msg[i];
            if (i + 1 < msglength) sum2 += msg[i + 1];
        }

        if (ParityScheme.equals("ODD")) {
            int r = sum2 % 2;
            if (r != 0) {
                hammingbit2 = 0;
            } else {
                hammingbit2 = 1;
            }
        } else if (ParityScheme.equals("EVEN")) {
            int r = sum2 % 2;
            if (r != 0) {
                hammingbit2 = 1;
            } else {
                hammingbit2 = 0;
            }
        }

        System.out.println("Hamming bit 2 = " + hammingbit2);
    }
}
