public class Enumm {
    public static void main(String[] args) {
        Directions d = Directions.EAST;
        System.out.println(d.getDegree());
       // PaymentStatus status = PaymentStatus.FAILED;
       //PaymentStatus status = PaymentStatus.PENDING;
       //System.out.println(status.name());
    }
}

// enum PaymentStatus{
//     SUCCESS,
//     FAILED,
//     PENDING
// }

// class PaymentStatus2{
//     public static final int SUCCESS = 1;
//     public static final int FAILED = 2;
//     public static final int PENDING = 3;
// }


enum Directions{
    NORTH(0),
    SOUTH(180),
    EAST(90),
    WEST(270);

    public int degree;

    Directions(int degree){
        this.degree = degree;
    }

    public int getDegree(){
        return  this.degree;
    }
}