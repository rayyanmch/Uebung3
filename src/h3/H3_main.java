package h3;

public class H3_main {

    public static void main(String[] args) {

        int max = 0;
        int fix = 0;
        int wartend = 2;
        boolean istVoll = false;

        istVoll = (max==fix);

        while(wartend!=0 && !istVoll){
            wartend--;
            fix++;
            istVoll = (max==fix);
        }

    }

}
