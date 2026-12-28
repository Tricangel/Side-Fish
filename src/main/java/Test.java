import bee.sidefish.SideFish;

void main() {


    int unwanted = 0;
    double average = 0;
    double averageRare = 0;
    double averageRareSmall = 0;
    double averageRareLarge = 0;
    int rolls = 1000000000;
    for (int i = 0; i < rolls; i++) {
        double size = getSize();



        average += size;
    }
    double percentage = (double) unwanted / rolls;
    double smallPercentage = averageRareSmall / unwanted;
    double largePercentage = averageRareLarge / unwanted;
    System.out.println(percentage * 100 + "% of rolls were rare");
    System.out.println("Average roll is " + (average / rolls));
    System.out.println("Average rare roll is " + (averageRare / unwanted));
    System.out.println(smallPercentage * 100 + "% of rare rolls were small");
    System.out.println(largePercentage * 100 + "% of rare rolls were large");

}

private static double getSize() {
    Random random = new Random();


    double a = 3;
    while (a > 2.25 || a < 0.5) {
        a = random.nextGaussian(1.25, 0.55);
    }
    double b = 3;
    while (b > 2.25 || b < 0.5) {
        b = random.nextGaussian(1.25, 0.55);
    }

    double testA = a < 1 ? a * 1.25 : a - 1;
    double testB = b < 1 ? b * 1.25 : b - 1;

    double size = 1 - testA > 1 - testB ? a : b;

    size = Math.floor(size * 1000) / 1000;

    return size;
}

private static boolean isRare(double size) {
    return size > 1.9 || size < 0.6;
}