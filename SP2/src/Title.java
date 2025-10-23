abstract class Title {
    protected String name;
    protected String literatureType;
    protected static final double RATE_2025 = 0.067574;

    public Title(String name, String literatureType) {
        this.name = name;
        this.literatureType = literatureType;
    }

    public double calculateRoyalties() {
        return calculatePoints() * RATE_2025;
    }

    protected double convertLiteratureTypePoints() {
        return switch (literatureType) {
            case "BI" -> 3.0;       // Billedbøger
            case "TE" -> 3.0;       // Tegneserier
            case "LYRIK" -> 6.0;    // Lyrik
            case "SKØN" -> 1.7;     // Skønlitteratur
            case "FAG" -> 1.0;      // Fagbøger
            default -> throw new IllegalArgumentException("Ukendt litteraturtype: " + literatureType);
        };
    }

    protected abstract double calculatePoints();

    public String getName() { return name; }
    public String getLiteratureType() { return literatureType; }
}

