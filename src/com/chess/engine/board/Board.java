package com.chess.engine.board;

import com.chess.engine.Alliance;
import com.chess.engine.pieces.*;
import com.chess.engine.player.BlackPlayer;
import com.chess.engine.player.Player;
import com.chess.engine.player.WhitePlayer;

import java.util.*;
import java.util.stream.Stream;

public class Board {

    private final List<Tile> gameBoard;
    private final Collection<Piece> whitePieces;
    private final Collection<Piece> blackPieces;

    private final WhitePlayer whitePlayer;
    private final BlackPlayer blackPlayer;
    private final Player currentPlayer;


    private Board(final Builder builder){
        this.gameBoard = createGameBoard(builder);
        this.whitePieces = calculateActivePieces(this.gameBoard, Alliance.WHITE);
        this.blackPieces = calculateActivePieces(this.gameBoard, Alliance.BLACK);

        final Collection<Move> whiteStandardMoves = calculateLegalMoves(this.whitePieces);
        final Collection<Move> blackStandardMoves = calculateLegalMoves(this.blackPieces);

        this.whitePlayer = new WhitePlayer(this, whiteStandardMoves, blackStandardMoves);
        this.blackPlayer = new BlackPlayer(this, blackStandardMoves, whiteStandardMoves);
        this.currentPlayer = builder.nextMoveMaker.choosePlayer(this.whitePlayer, this.blackPlayer);
    }

    @Override
    public String toString() {
        final StringBuilder builder = new StringBuilder();
        for(int i=0 ; i<BoardUtils.NUM_TILES ; i++){
            final String tileText = this.gameBoard.get(i).toString();
            builder.append(String.format("%3s", tileText));
            if( (i+1) % BoardUtils.NUM_TILES_PER_ROW == 0 ){
                builder.append("\n");
            }
        }
        return builder.toString();
    }

    public Collection<Piece> getWhitePieces() {
        return this.whitePieces;
    }
    public Collection<Piece> getBlackPieces() {
        return this.blackPieces;
    }

    private Collection<Move> calculateLegalMoves(Collection<Piece> pieces) {
        final List<Move> legalMoves = new ArrayList<>();
        for(final Piece piece : pieces){
            legalMoves.addAll(piece.calculateLegalMoves(this));
        }
        return List.copyOf(legalMoves);
    }

    private static Collection<Piece> calculateActivePieces(List<Tile> gameBoard, Alliance alliance) {
        final List<Piece> activePieces = new ArrayList<>();

        for(Tile tile : gameBoard){
            if(tile.isTileOccupied()){
                final Piece piece = tile.getPiece();
                if(piece.getPieceAlliance() == alliance){
                    activePieces.add(piece);
                }
            }
        }
        return List.copyOf(activePieces);
    }

    public Player whitePlayer() {
        return this.whitePlayer;
    }
    public Player blackPlayer() {
        return this.blackPlayer;
    }
    public Player currentPlayer() {
        return this.currentPlayer;
    }
    public Tile getTile(int tileCoordinate) {
        return gameBoard.get(tileCoordinate);
    }

    private List<Tile> createGameBoard(Builder builder) {
        final Tile[] tiles =  new Tile[BoardUtils.NUM_TILES];
        for(int i = 0; i < BoardUtils.NUM_TILES; i++){
            tiles[i] = Tile.createTile(i, builder.boardConfig.get(i));
        }
        return List.of(tiles);
    }

    public static Board createBoard(){
        final Builder builder = new Builder();
        //Black Layout
        builder.setPiece(new Rook(Alliance.BLACK, 0, true));
        builder.setPiece(new Knight(Alliance.BLACK, 1, true));
        builder.setPiece(new Bishop(Alliance.BLACK, 2, true));
        builder.setPiece(new Queen(Alliance.BLACK, 3, true));
        builder.setPiece(new King(Alliance.BLACK, 4, true));
        builder.setPiece(new Bishop(Alliance.BLACK, 5, true));
        builder.setPiece(new Knight(Alliance.BLACK, 6, true));
        builder.setPiece(new Rook(Alliance.BLACK, 7, true));
        builder.setPiece(new Pawn(Alliance.BLACK, 8, true));
        builder.setPiece(new Pawn(Alliance.BLACK, 9, true));
        builder.setPiece(new Pawn(Alliance.BLACK, 10, true));
        builder.setPiece(new Pawn(Alliance.BLACK, 11, true));
        builder.setPiece(new Pawn(Alliance.BLACK, 12, true));
        builder.setPiece(new Pawn(Alliance.BLACK, 13, true));
        builder.setPiece(new Pawn(Alliance.BLACK, 14, true));
        builder.setPiece(new Pawn(Alliance.BLACK, 15, true));

        // White Layout

        builder.setPiece(new Rook(Alliance.WHITE, 56, true));
        builder.setPiece(new Knight(Alliance.WHITE, 57, true));
        builder.setPiece(new Bishop(Alliance.WHITE, 58, true));
        builder.setPiece(new Queen(Alliance.WHITE, 59, true));
        builder.setPiece(new King(Alliance.WHITE, 60, true));
        builder.setPiece(new Bishop(Alliance.WHITE, 61, true));
        builder.setPiece(new Knight(Alliance.WHITE, 62, true));
        builder.setPiece(new Rook(Alliance.WHITE, 63, true));
        builder.setPiece(new Pawn(Alliance.WHITE, 48, true));
        builder.setPiece(new Pawn(Alliance.WHITE, 49, true));
        builder.setPiece(new Pawn(Alliance.WHITE, 50, true));
        builder.setPiece(new Pawn(Alliance.WHITE, 51, true));
        builder.setPiece(new Pawn(Alliance.WHITE, 52, true));
        builder.setPiece(new Pawn(Alliance.WHITE, 53, true));
        builder.setPiece(new Pawn(Alliance.WHITE, 54, true));
        builder.setPiece(new Pawn(Alliance.WHITE, 55, true));

        builder.setMoveMaker(Alliance.WHITE);
        return builder.build();
    }

    public Iterable<Move> getAllLegalMove() {
        return Stream.concat(
                        this.whitePlayer.getLegalMoves().stream(),
                        this.blackPlayer.getLegalMoves().stream())
                .toList();

    }

    public static class Builder{
        Map<Integer, Piece> boardConfig;
        Alliance nextMoveMaker;
        Pawn enPassantPawn;
        public Builder(){
            this.boardConfig = new HashMap<>();
        }
        public Builder setPiece(final Piece piece){
            this.boardConfig.put(piece.getPiecePosition(), piece);
            return this;
        }
        public Builder setMoveMaker(final Alliance nextMoveMaker){
            this.nextMoveMaker = nextMoveMaker;
            return this;
        }
        public Board build(){
            return new Board(this);
        }

        public void setEnPassant(Pawn enPassantPawn) {
            this.enPassantPawn = enPassantPawn;
        }
    }
}
