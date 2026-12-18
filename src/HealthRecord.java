//Taichak Chaiprakarn 680610749
public class HealthRecord {
    private int height;  // person's height in centimeters

    // Constants (static final)
    private static final int MIN_PERMITTED_HEIGHT = 30;
    private static final int MAX_PERMITTED_HEIGHT = 275;
    private static final int DEFAULT_HEIGHT = 165;

    // TODO: Initialize appropriately
    // Class-level tracking (static)
    private static int tallestHeight = MIN_PERMITTED_HEIGHT;
    private static int shortestHeight = MAX_PERMITTED_HEIGHT;

    public HealthRecord(int height) {
        this.setHeight(height);
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        if (MIN_PERMITTED_HEIGHT <= height && height <= MAX_PERMITTED_HEIGHT)
            this.height = height ;
        else
            this.height = DEFAULT_HEIGHT;

        if(this.height > tallestHeight) {
            tallestHeight = this.height ;
        }
        if(this.height < shortestHeight) {
            shortestHeight = this.height ;
        }
        // Update average using: y' = (y*n + x)/(n+1)
        averageHeight = (averageHeight * counter + this.height) / (counter + 1);
        counter++;
    }
    public static int getTallestHeight() {
        return tallestHeight ;
    }
    public static int getShortestHeight() {
        return shortestHeight;
    }
    public static double getAverageHeight() {
        return averageHeight;
    }

    public String getDetails() {
        return "Height (cm): " + getHeight();
    }

    public static String getClassDetails() {
        return "The tallest height (cm): " + getTallestHeight() + "\n" +
                "The shortest height (cm): " + getShortestHeight() + "\n" +
                "The average height (cm): " + getAverageHeight();
    }
    private static int counter = 0;      // count number of objects
    private static double averageHeight; // track average height

}
















