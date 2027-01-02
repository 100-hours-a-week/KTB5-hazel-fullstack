public class FakeSheep extends Sheep{
    private String shapes[] = {"🦙", "🐇", "🐩", "☁️"};

    @Override
    void appear() {
        shape = shapes[(int)(Math.random() * 4)];
        System.out.print(shape);
    }
}
