public class Main {
    public static void main(String[] args) {
        //        1.1.11 Write a code fragment that prints the contents of a two-dimensional boolean
//        array, using * to represent true and a space to represent false. Include row and column
//        numbers.
        boolean [][]table={{true,false,false},{false,true,false},{false,false,true}};
        for (int i = 0; i < table.length ; i++) {
            for (int j = 0; j < table[0].length; j++) {
                if(table[i][j]) System.out.print(" * ");
                else System.out.print(" $ ");
            }
            System.out.println();
        }

    }
}