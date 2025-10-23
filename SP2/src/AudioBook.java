class AudioBook extends Title {
    private int durationInMinutes;
    private int copies;

    public AudioBook(String name, String literatureType, int durationInMinutes, int copies) {
        super(name, literatureType);
        this.durationInMinutes = durationInMinutes;
        this.copies = copies;
    }

    @Override
    protected double calculatePoints() {
        double lt = convertLiteratureTypePoints();
        return (durationInMinutes * 0.5) * lt * copies;
    }
}
