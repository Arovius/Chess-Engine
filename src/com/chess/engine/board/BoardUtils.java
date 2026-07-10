package com.chess.engine.board;

public class BoardUtils {
    public static final boolean FIRST_COLUMN[] = initColumn(0);
    public static final boolean SECOND_COLUMN[] = initColumn(1);
    public static final boolean SEVENTH_COLUMN[] = initColumn(6);
    public static final boolean EIGHT_COLUMN[] = initColumn(7);

    public static final boolean FIRST_ROW[] = initRow(0);
    public static final boolean SECOND_ROW[] = initRow(1);
    public static final boolean SEVENTH_ROW[] = initRow(6);
    public static final boolean EIGHT_ROW[] = initRow(7);

    public static final int NUM_TILES = 64;
    public static final int NUM_TILES_PER_ROW = 8;


    private static boolean[] initColumn(int colNo){
        boolean[] column = new boolean[64];

        while(colNo<NUM_TILES){
            column[colNo] = true;
            colNo += NUM_TILES_PER_ROW;
        }
        return column;
    }

    private static boolean[] initRow(int rowNo){
        boolean[] rowDetails = new boolean[64];
        int start = rowNo*8;

        for(int i=0 ; i<8 ; i++){
            rowDetails[start + i] = true;
        }

        return rowDetails;
    }

    public BoardUtils(){
        throw new RuntimeException("Don't instantiate me, you hopeless creature!");
    }
    public static boolean isValidCoordinate(final int coordinate){
        return (coordinate >= 0 && coordinate < 64);
    }
}
