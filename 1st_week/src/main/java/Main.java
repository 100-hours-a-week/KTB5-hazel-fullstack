import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        GameSystem gamesystem = new GameSystem();

        System.out.println("🐑🐑🐑🐑🐑🐑🐑🐑🐑🐑🐑🐑🐑🐑🐑🐑🐑");
        System.out.println("🐑      새해 맞이 양 세기 프로그램       🐑");
        System.out.println("🐑🐑🐑🐑🐑🐑🐑🐑🐑🐑🐑🐑🐑🐑🐑🐑🐑");

        System.out.println("\n1. 화면에 뜨는 양이 몇 마리인지 세어주세요.");
        System.out.println("2. '진짜' 양만 셀 수 있도록 주의!");

        do {
            print_next();
        } while (gamesystem.play_game());
        gamesystem.end_game();
        print_next();

        gamesystem.finish_game();

    }

    static void print_next() {
        Scanner sc = new Scanner(System.in);

        System.out.print(">>계속하려면 엔터");
        for (int i=0; i<3; i++) {
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            System.out.print(".");
        }
        sc.nextLine();
    }
}