class PrintedBook extends Title {
    private int pages;
    private int copies;

    public PrintedBook(String name, String literatureType, int pages, int copies) {
        super(name, literatureType);
        this.pages = pages;
        this.copies = copies;
    }

    @Override
    protected double calculatePoints() {
        double lt = convertLiteratureTypePoints();
        return pages * lt * copies;
    }
}
