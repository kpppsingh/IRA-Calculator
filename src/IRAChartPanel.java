/*
 * Project Title: IRA Retirement Account Calculator
 * Course: CSCI 185
 * Contributor: Kawarpal Singh
 * Date of Last Contribution: 2026-05-12
 */

import org.jfree.chart.*;
import org.jfree.chart.plot.XYPlot;
import org.jfree.chart.renderer.xy.XYLineAndShapeRenderer;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;

import javax.swing.*;
import java.awt.*;

public class IRAChartPanel extends JPanel {

    private JFreeChart chart;
    private ChartPanel chartPanel;
    private String title;

    public IRAChartPanel(String title) {
        this.title = title;
        setLayout(new BorderLayout(5, 5));
        setBorder(BorderFactory.createTitledBorder(title));

        chart = ChartFactory.createXYLineChart(title, "Age", "Balance ($)", new XYSeriesCollection());
        chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new Dimension(500, 300));

        add(chartPanel, BorderLayout.CENTER);
    }

    public void updateChart(double[][] results) {
        XYSeries balanceSeries = new XYSeries("Retirement Savings");
        XYSeries contribSeries = new XYSeries("Total Contributions");

        for (double[] row : results) {
            balanceSeries.add(row[0], row[1]);
            contribSeries.add(row[0], row[2]);
        }

        XYSeriesCollection dataset = new XYSeriesCollection();
        dataset.addSeries(balanceSeries);
        dataset.addSeries(contribSeries);

        chart = ChartFactory.createXYLineChart(title, "Age", "Balance ($)", dataset);

        XYPlot plot = chart.getXYPlot();
        XYLineAndShapeRenderer renderer = new XYLineAndShapeRenderer(true, false);
        renderer.setSeriesPaint(0, Color.BLUE);
        renderer.setSeriesPaint(1, new Color(0, 150, 0));
        plot.setRenderer(renderer);

        chartPanel.setChart(chart);
    }
}
