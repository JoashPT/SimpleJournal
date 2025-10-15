public class Entry {
    private String entryDate;
    private String title;
    private String description;

    public Entry(String _entryDate, String _title, String _description) {
        entryDate = _entryDate;
        title = _title;
        description = _description;
    }

    public String getEntryDate() {
        return entryDate;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Entry deepCopy() {
        return new Entry(this.entryDate, this.title, this.description);
    }

    public void display() {
        System.out.print("Date: ");
        System.out.println(entryDate);
        System.out.print("Title: ");
        System.out.println(title);
        System.out.print("Description: ");
        System.out.println(description);
        System.out.println("\n");
    }
}
