import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sideOne;
        int sideTwo;
        int sideThree;
        do {
            System.out.println("Nhập vào cạnh thứ nhất: ");
             sideOne = Integer.parseInt(sc.nextLine());
            System.out.println("Nhập vào cạnh thứ hai: ");
            sideTwo = Integer.parseInt(sc.nextLine());
            System.out.println("Nhập vào cạnh thứ ba: ");
            sideThree = Integer.parseInt(sc.nextLine());

            if (sideOne <= 0 || sideTwo <= 0 || sideThree <= 0){
                System.out.println("Dữ liệu nhập vào ko hợp lệ vui lòng nhập lại!");
            }
        } while (sideOne <= 0 || sideTwo <= 0 || sideThree <= 0);

        if (sideOne + sideTwo > sideThree && sideOne + sideThree > sideTwo && sideTwo + sideThree > sideOne) {
            if (sideOne == sideTwo && sideTwo == sideThree) {
                System.out.println("Đây là tam giác đều.");
            } else if (sideOne == sideTwo || sideTwo == sideThree || sideOne == sideThree) {
                System.out.println("Đây là tam giác cân");
            } else if ((sideOne * sideOne) + (sideTwo * sideTwo) == (sideThree * sideThree)
                    || (sideOne * sideOne) + (sideThree * sideThree) == (sideTwo * sideTwo)
                    || (sideTwo * sideTwo) + (sideThree * sideThree) == (sideOne * sideOne)) {
                System.out.println("Đây là tam giác vuông");
            } else {
                System.out.println("Đây là tam giác thường");
            }
        } else {
            System.out.println("Đây ko phải là 1 tam giác.");
        }
        sc.close();
    }
}