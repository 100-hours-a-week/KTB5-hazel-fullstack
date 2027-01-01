import java.util.Scanner;

public class GameSystem {
    private int level;
    private int play_cnt;
    private int score;

    private int special_prop = 0;
    private int fake_prop = 0;

    private int m_random = 5; //임시값
    private int n_random = 5;

    private Sheep normal_sheep;
    private SpecialSheep special_sheep;
    private FakeSheep fake_sheep;

    Scanner sc = new Scanner(System.in);

    public GameSystem() {
        this.level = 1;
        this.play_cnt = 0;
        this.score = 0;

        this.normal_sheep = new Sheep();
        this.special_sheep = new SpecialSheep();
        this.fake_sheep = new FakeSheep();
    }

    int getLevel() { return this.level; }
    int getPlay_cnt() { return this.play_cnt; }
    int getScore() { return this.score; }

    Boolean play_game() {
        play_cnt++;

        int n = (int)(Math.random() * n_random)+1;
        int m, sum=0, answer, prop;

        System.out.printf("레벨: %d    점수: %d\n\n", this.level, this.score);
        for (int i=0; i<n; i++) {
            m = (int)(Math.random() * m_random)+1;
            sum += m;

            for (int j=0; j<m; j++) {
                prop = (int)(Math.random() * 100)+1;

                if (prop <= special_prop)
                    special_sheep.appear();
                else if (prop <= special_prop+fake_prop) {
                    fake_sheep.appear();
                    sum--;
                }
                else
                    normal_sheep.appear();
            }
            System.out.println();

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            for (int k=0; k<10; k++)
                System.out.print("\n");
        }

        System.out.print("양은 총 몇 마리? ");
        answer = sc.nextInt();

        if (answer == sum) {
            System.out.println("정답!");
            score += sum;
            check_level_up();
            return true;
        }
        else {
            System.out.println("오답!");
            return false;
        }

    }

    void check_level_up() {
        if (play_cnt%5 == 0) {
            level++;
            System.out.println("Level up!");

            n_random++;

            if (level>=5 && fake_prop<=30) {
                fake_prop += 10;
            }
            if (level>=3 && special_prop <= 30) {
                special_prop += 10;
            }
        }
    }

    void end_game() {
        System.out.print("앗");
        for (int i=0; i<3; i++) {
            try {
                Thread.sleep(800);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            System.out.print(".");
        }
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();

        System.out.print("양을 세다가 잠들어버렸다");
        for (int i=0; i<3; i++) {
            try {
                Thread.sleep(800);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            System.out.print(".");
        }
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();
    }

    void finish_game() {
        System.out.printf("내가 센 양: 총 %d 마리", score);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println();

        for (int i=0; i<score/10; i++) {
            if (i%10 == 0)
                System.out.println();
            System.out.println("🐑🐑🐑🐑🐑🐑🐑🐑🐑🐑");
            try {
                Thread.sleep(800);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        for (int j=0; j<score%10; j++) {
            System.out.print("🐑");
            try {
                Thread.sleep(800);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("\n새해복 많이 받으세요!!!");
    }
}
