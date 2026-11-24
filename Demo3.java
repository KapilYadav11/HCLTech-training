public class Demo3 {
    public static void main(String[] args) {
        // Array
        // int[] rollNums = new int[3];
        // int x = 101;
        // for(int i = 0; i < rollNums.length; i++){
        //     rollNums[i] = x;
        //     x++;
        // }
        // for(int i = 0; i < rollNums.length; i++){
        //     System.out.println(rollNums[i]);
        // }



        // 2D- Array
        int[][] marks =  new int[3][3];
        marks[0][0] = 74;
        marks[0][1] = 44;
        marks[0][2] = 94;

        marks[1][0] = 48;
        marks[1][1] = 76;
        marks[1][2] = 14;

        marks[2][0] = 80;
        marks[2][1] = 70;
        marks[2][2] = 40;

        for(int row = 0; row < marks.length; row++){
            for(int col = 0; col < marks.length; col++){
                System.out.print(marks[row][col] + " ");
            }
            System.out.println();
        }

    }
}
