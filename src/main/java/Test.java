import bee.sidefish.SideFish;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;

void main() {

    int rolls = 10000000;

    int colossalAmount = 0;
    double colossalAverageDiff = 0;

    int giganticAmount = 0;
    double giganticAverageDiff = 0;

    int massiveAmount = 0;
    double massiveAverageDiff = 0;

    int hugeAmount = 0;
    double hugeAverageDiff = 0;

    int largeAmount = 0;
    double largeAverageDiff = 0;

    int defaultAmount = 0;
    double defaultAverageDiff = 0;

    int smallAmount = 0;
    double smallAverageDiff = 0;

    int tinyAmount = 0;
    double tinyAverageDiff = 0;

    int babyAmount = 0;
    double babyAverageDiff = 0;

    int microscopicAmount = 0;
    double microscopicAverageDiff = 0;

    for (int i = 0; i < rolls; i++) {
        double size = getSize();
        double difficulty = getDiff(size);

        if (size > 2.1) {
            colossalAmount++;
            colossalAverageDiff += difficulty;
            continue;
        }
        if (size > 1.9) {
            giganticAmount++;
            giganticAverageDiff += difficulty;
            continue;
        }
        if (size > 1.7) {
            massiveAmount++;
            massiveAverageDiff += difficulty;
            continue;
        }
        if (size > 1.4) {
            hugeAmount++;
            hugeAverageDiff += difficulty;
            continue;
        }
        if (size > 1.2) {
            largeAmount++;
            largeAverageDiff += difficulty;
            continue;
        }
        if (size > 0.9) {
            defaultAmount++;
            defaultAverageDiff += difficulty;
            continue;
        }
        if (size > 0.8) {
            smallAmount++;
            smallAverageDiff += difficulty;
            continue;
        }
        if (size > 0.7) {
            tinyAmount++;
            tinyAverageDiff += difficulty;
            continue;
        }
        if (size > 0.6) {
            babyAmount++;
            babyAverageDiff += difficulty;
            continue;
        }
        if (size > 0.4) {
            microscopicAmount++;
            microscopicAverageDiff += difficulty;
            continue;
        }


    }

    double average = ((double) colossalAmount / rolls) * 100;
    System.out.println(average + "% of the rolls were colossal");

    average = ((double) giganticAmount / rolls) * 100;
    System.out.println(Mth.floor(average) + "% of the rolls were gigantic");

    average = ((double) massiveAmount / rolls) * 100;
    System.out.println(Mth.floor(average) + "% of the rolls were massive");

    average = ((double) hugeAmount / rolls) * 100;
    System.out.println(Mth.floor(average) + "% of the rolls were huge");

    average = ((double) largeAmount / rolls) * 100;
    System.out.println(Mth.floor(average) + "% of the rolls were large");

    average = ((double) defaultAmount / rolls) * 100;
    System.out.println(Mth.floor(average) + "% of the rolls were default");

    average = ((double) smallAmount / rolls) * 100;
    System.out.println(Mth.floor(average) + "% of the rolls were small");

    average = ((double) tinyAmount / rolls) * 100;
    System.out.println(Mth.floor(average) + "% of the rolls were tiny");

    average = ((double) babyAmount / rolls) * 100;
    System.out.println(Mth.floor(average) + "% of the rolls were baby");

    average = ((double) microscopicAmount / rolls) * 100;
    System.out.println(Mth.floor(average) + "% of the rolls were microscopic");



}

private static double getSize() {
    Random random = new Random();


    double size = 3;

    while (size < 0 || size > 2.25) {
        size = random.nextGaussian(1.1, 0.45);
    }

    if (size < 1) {
        size = size + (1 - size) / 2;
    }

    size = Math.floor(size * 1000) / 1000;

    return size;
}

private static double getDiff(double size) {

    double avgSize = 1;

    double difficultyMult = size > 1 ?
            Math.pow(size, 3) / avgSize
            :
            Math.pow(size, -2) / avgSize;

    double difficulty = Math.clamp((difficultyMult * 1.5), 1, 300);
    difficulty = Math.ceil(difficulty);

    return difficulty;

}

private static boolean isRare(double size) {
    return size >= 1.4 || size <= 0.7;
}