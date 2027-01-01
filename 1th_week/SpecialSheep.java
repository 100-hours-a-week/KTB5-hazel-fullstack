public class SpecialSheep extends Sheep{

    @Override
    void appear() {
        int n = (int)(Math.random() * 5) + 1;

        for (int i=0; i<n; i++)
            System.out.print(' ');
        System.out.print(shape);
    }
}
