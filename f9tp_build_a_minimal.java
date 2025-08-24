import java.util.ArrayList;
import java.util.List;

public class f9tp_build_a_minimal {
    public static void main(String[] args) {
        // Data Model: Minimalist Data Visualization Analyzer
        VisualizationAnalyzer analyzer = new VisualizationAnalyzer();

        // Add Data Points
        analyzer.addDataPoint(new DataPoint("Category A", 10));
        analyzer.addDataPoint(new DataPoint("Category B", 20));
        analyzer.addDataPoint(new DataPoint("Category C", 30));
        analyzer.addDataPoint(new DataPoint("Category D", 40));

        // Analyze Data
        analyzer.analyzeData();

        // Print Results
        analyzer.printResults();
    }
}

class VisualizationAnalyzer {
    private List<DataPoint> dataPoints;

    public VisualizationAnalyzer() {
        this.dataPoints = new ArrayList<>();
    }

    public void addDataPoint(DataPoint dataPoint) {
        dataPoints.add(dataPoint);
    }

    public void analyzeData() {
        // TO DO: Implement data analysis logic
    }

    public void printResults() {
        for (DataPoint dataPoint : dataPoints) {
            System.out.println("Category: " + dataPoint.category + ", Value: " + dataPoint.value);
        }
    }
}

class DataPoint {
    public String category;
    public int value;

    public DataPoint(String category, int value) {
        this.category = category;
        this.value = value;
    }
}