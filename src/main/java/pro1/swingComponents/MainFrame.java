package pro1.swingComponents;

import pro1.drawingModel.Polyline;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

public class MainFrame extends JFrame {
    private DisplayPanel displayPanel;

    private List<Point> points = new ArrayList<>();
    private int currentThickness = 3;
    private String currentColor = "#FF0000";
    private Polyline polyline;

    public MainFrame() {
        this.setTitle("ukol2");
        this.setVisible(true);
        this.setSize(800, 800);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.displayPanel = new DisplayPanel();
        this.add(this.displayPanel, BorderLayout.CENTER);
        JPanel leftPanel = new JPanel();
        leftPanel.setPreferredSize(new Dimension(200, 0));
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        this.add(leftPanel, BorderLayout.WEST);
        JLabel thicknessLabel = new JLabel("Tloušťka čáry:");
        JSlider thicknessSlider = new JSlider(1, 20, currentThickness);
        JCheckBox colorCheckBox = new JCheckBox("Červená barva", true);
        JButton undoButton = new JButton("Zpět");
        JButton resetButton = new JButton("Reset");
        thicknessLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        thicknessSlider.setAlignmentX(Component.LEFT_ALIGNMENT);
        colorCheckBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        undoButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        resetButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        leftPanel.add(thicknessLabel);
        leftPanel.add(thicknessSlider);
        leftPanel.add(Box.createVerticalStrut(20));
        leftPanel.add(colorCheckBox);
        leftPanel.add(Box.createVerticalStrut(20));
        leftPanel.add(undoButton);
        leftPanel.add(Box.createVerticalStrut(10));
        leftPanel.add(resetButton);
        updateDrawing();

        this.displayPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                points.add(e.getPoint());
                updateDrawing();
            }
        });

        thicknessSlider.addChangeListener(e -> {
            currentThickness = thicknessSlider.getValue();
            updateDrawing();
        });

        colorCheckBox.addActionListener(e -> {
            currentColor = colorCheckBox.isSelected() ? "#FF0000" : "#808080";
            updateDrawing();
        });

        undoButton.addActionListener(e -> {
            if (!points.isEmpty()) {
                points.remove(points.size() - 1);
                updateDrawing();
            }
        });

        resetButton.addActionListener(e -> {
            points.clear();
            updateDrawing();
        });
    }

    private void updateDrawing() {
        this.polyline = new Polyline(this.points, this.currentThickness, this.currentColor);
        this.displayPanel.setDrawable(this.polyline);
    }
}