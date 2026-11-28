public class strRep {

    public String code;

    public strRep(String inputter) {
        this.code = inputter;
    }   


    public void caesar(int shift){
        // return "hello";
        // this.decode = "hello";

        shift = ((shift % 26) + 26) % 26;

        String decoded = "";


        for (int i = 0; i < this.code.length(); i++) {
            // if (this.code.charAt(i).isAlpha())
            char zeroOut = 'A';
            if (this.code.charAt(i) >= 'a') {
                zeroOut = 'a';
            }
            char current = Character.toLowerCase(this.code.charAt(i));
            if (current >= 'a' && current <= 'z') {
                int letter = this.code.charAt(i) - zeroOut;
                int letterShift = (letter + shift) % 26;
                decoded += (char) (letterShift + zeroOut);
            } else {
                decoded += current;
            }
            // this.decode.setCharAt(i,this.decode.charAt(i) + shift);
        }

        this.code = decoded;

    }


    public static void main(String[] args) {


        int x = 55;
        strRep alan = new strRep("Trying anything and coding it and then decoding it again.");
        System.out.println(alan.code);
        alan.caesar(x);
        System.out.println(alan.code);
        alan.caesar(26 - (x % 26));
        System.out.println(alan.code);

    }    

}