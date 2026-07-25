package com.chess.gui;

import javax.swing.*;
import java.awt.*;

public class Table {

    private final JFrame gameFrame;
    private static Dimension OUTER_FRAME_DIMENSION =  new Dimension(600, 600);
    public Table(){
        this.gameFrame = new JFrame("JChess");
        final JMenuBar tableMenuBar = new JMenuBar();
        populateMenubar(tableMenubar);
        this.gameFrame.setVisible(true);
        this.gameFrame.setSize(OUTER_FRAME_DIMENSION);
    }

}
