package main;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartUtils;
import org.jfree.chart.JFreeChart;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;

import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;

public class ChartPlotter {

    public static void saveMultiLine(
            Map<String, double[][]> series,
            String title, String xLabel, String yLabel, String outPngPath
    ) throws Exception {
        XYSeriesCollection dataset = new XYSeriesCollection();
        for (Map.Entry<String, double[][]> e : series.entrySet()) {
            String name = e.getKey();
            double[] xs = e.getValue()[0];
            double[] ys = e.getValue()[1];
            XYSeries s = new XYSeries(name);
            for (int i = 0; i < xs.length; i++) s.add(xs[i], ys[i]);
            dataset.addSeries(s);
        }
        JFreeChart chart = ChartFactory.createXYLineChart(title, xLabel, yLabel, dataset);
        File out = new File(outPngPath);
        out.getParentFile().mkdirs();
        ChartUtils.saveChartAsPNG(out, chart, 1200, 700);
        System.out.println("Wrote chart: " + out.getAbsolutePath());

    }
}