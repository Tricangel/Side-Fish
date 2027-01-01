import bee.sidefish.SideFish;

void main() {


    double average = 0;
    int rolls = 30;
    Map<Double, Double> diffs = new HashMap<>();

    for (int i = 0; i < rolls; i++) {
        double size = getSize();
        Random random = new Random();
        double avgSize = 1;

        double difficultyMult = size > 1 ?
                Math.pow(size, 3) / avgSize
                :
                Math.pow(size, -2) / avgSize;

        double difficulty = Math.clamp((difficultyMult * 1.5), 1, 300);
        difficulty = Math.ceil(difficulty);

        average += difficulty;
        diffs.put(size, difficulty);

    }

    List<Double> sizes = diffs.keySet().stream().sorted().toList();
    List<Double> sorted = new ArrayList<>();
    for (double size : sizes) {
        sorted.add(diffs.get(size));
    }

    System.out.println("Average difficulty is " + (average / rolls));

    System.out.println(sizes);
    System.out.println(sorted);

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