package com.chess.engine.pieces;

import com.chess.engine.Alliance;
import com.chess.engine.board.Board;
import com.chess.engine.board.BoardUtils;
import com.chess.engine.board.Move;
import com.chess.engine.board.Tile;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Knight extends Piece{
    private final static int[] KNIGHTmOVES = {-6, -10, -15, -17, 6, 10, 15, 17};
    public Knight(final Alliance pieceAlliance, final int piecePosition, final boolean isFirstMove) {
        super(PieceType.KNIGHT, piecePosition, pieceAlliance, isFirstMove);
    }
    public Knight(Alliance pieceAlliance, final int piecePosition) {
        super(PieceType.KNIGHT, piecePosition, pieceAlliance);
    }

    @Override
    public Collection<Move> calculateLegalMoves(Board board) {
        int candidateDestinationCoordinate;
        final List<Move> legalMoves = new ArrayList<>();

        for(int offest : KNIGHTmOVES){
            candidateDestinationCoordinate = this.piecePosition + offest;
            if(BoardUtils.isValidCoordinate(candidateDestinationCoordinate) /*if candidate-Destination-coordinate is valid */){

                if(
                        firstColumnException(this.piecePosition, offest)
                        || secondColumnException(this.piecePosition, offest)
                        || seventhColumnException(this.piecePosition, offest)
                        || eightColumnException(this.piecePosition, offest)
                ) continue;

                final Tile destinationTile = board.getTile(candidateDestinationCoordinate);// getTile would be made latter.
                if(!destinationTile.isTileOccupied()){
                    legalMoves.add(new Move.MajorMove(board, this, candidateDestinationCoordinate));
                }else{
                    final Piece pieceAtDestination = destinationTile.getPiece();
                    final Alliance destAlliance = pieceAtDestination.getPieceAlliance();
                    if(this.pieceAlliance != destAlliance){
                        legalMoves.add(new Move.AttackMove(board, this, candidateDestinationCoordinate, pieceAtDestination));
                    }
                }
            }
        }
        return List.copyOf(legalMoves);
    }
    @Override
    public Knight movePiece(Move move) {
        return new Knight(move.getMovedPiece().getPieceAlliance(), move.getDestinationCoordinate());
    }
    @Override
    public String toString(){
        return PieceType.KNIGHT.toString();
    }
    protected boolean firstColumnException(final int currentPosition, final int offset){
        return BoardUtils.FIRST_COLUMN[currentPosition] && (offset == -10 ||
                offset == -17 || offset == 6 || offset == 15);
    }
    protected boolean secondColumnException(final int currentPosition, final int offset){
        return BoardUtils.SECOND_COLUMN[currentPosition] && (offset == -10 || offset == 6);
    }
    protected boolean seventhColumnException(final int currentPosition, final int offset){
        return BoardUtils.SEVENTH_COLUMN[currentPosition] && (offset == 10 || offset == -6);
    }
    protected boolean eightColumnException(final int currentPosition, final int offset){
        return BoardUtils.EIGHT_COLUMN[currentPosition] && (offset == 10 ||
                offset == 17 || offset == -6 || offset == -15);
    }

}
