import bee.sidefish.SideFish;

void main() {


    int unwanted = 0;
    double average = 0;
    double averageRare = 0;
    double averageRareSmall = 0;
    double averageRareLarge = 0;
    double averageSmall = 0;
    double averageLarge = 0;
    double highest = 0;
    double lowest = 1;
    int rolls = 1000;
    for (int i = 0; i < rolls; i++) {
        double size = getSize();

        if (isRare(size)) {
            if (size > 1) averageRareLarge++;
            else averageRareSmall++;
            unwanted++;
            averageRare += size;
        }
        if (size > 1) averageLarge++;
        else averageSmall++;

        if (size > highest) highest = size;
        if (lowest > size) lowest = size;

        average += size;
    }
    double percentage = (double) unwanted / rolls;
    double rareSmallPercentage = averageRareSmall / unwanted;
    double rareLargePercentage = averageRareLarge / unwanted;
    double smallPercentage = averageSmall / rolls;
    double largePercentage = averageLarge / rolls;
    System.out.println("Average roll is " + (average / rolls));
    System.out.println(smallPercentage * 100 + "% of rolls were small");
    System.out.println(largePercentage * 100 + "% of rolls were large");
    System.out.println(percentage * 100 + "% of rolls were rare");
    System.out.println("Average rare roll is " + (averageRare / unwanted));
    System.out.println(rareSmallPercentage * 100 + "% of rare rolls were small");
    System.out.println(rareLargePercentage * 100 + "% of rare rolls were large");

    System.out.println();
    System.out.println("Highest was " + highest);
    System.out.println("Lowest was " + lowest);
}

private static double getSize() {
    Random random = new Random();


    double size = 3;
    boolean isSmall = random.nextBoolean();

    if (isSmall) {
        while (size >= 1 || size < 0.5) {
            size = Math.max(
                    random.nextGaussian(1, 0.5),
                    random.nextGaussian(1, 0.5)
            );
            size = Math.max(
                    size,
                    random.nextGaussian(1, 0.5)
            );

        }
    } else {
        while (size < 1 || size > 2.25) {
            size = Math.min(
                    random.nextGaussian(1.25, 0.55),
                    random.nextGaussian(1.25, 0.55)
            );
            size = Math.min(
                    size,
                    random.nextGaussian(1.25, 0.55)
            );
        }
    }

    size = Math.floor(size * 1000) / 1000;

    return size;
}

private static boolean isRare(double size) {
    return size >= 1.4 || size <= 0.7;
}