package com.chess.engine.pieces;

import com.chess.engine.Alliance;
import com.chess.engine.board.Board;
import com.chess.engine.board.BoardUtils;
import com.chess.engine.board.Move;
import com.chess.engine.board.Tile;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class King extends Piece {
    private static final int[] CANDIATE_MOVE_VECTOR_COORDINATE = {-9, -8, -7, -1, 1, 7, 8, 9};
    public King(final Alliance pieceAlliance, final int piecePosition, final boolean isFirstMove) {
        super(PieceType.KING, piecePosition, pieceAlliance, isFirstMove);
    }
    public King(Alliance pieceAlliance, final int piecePosition) {
        super(PieceType.KING, piecePosition, pieceAlliance);
    }

    @Override
    public Collection<Move> calculateLegalMoves(Board board) {
        final Collection<Move> legalMoves = new ArrayList<>();

        for(final int offset : CANDIATE_MOVE_VECTOR_COORDINATE){
            final int candidateDestinationCoordinate = this.piecePosition + offset;
            if(isFirstColumnExclusion(this.piecePosition, offset)
            || isEightColumnExclusion(this.piecePosition, offset)
            || isFirstRowExclusio(this.piecePosition, offset)
            || isEightRowExclusion(this.piecePosition, offset)){
                continue;
            }
            if(BoardUtils.isValidCoordinate(candidateDestinationCoordinate)){
                final Tile candidateDestinationTile = board.getTile(candidateDestinationCoordinate);
                if(!candidateDestinationTile.isTileOccupied()){
                    //TODO : check for is that tile being attack
                    legalMoves.add(new Move.MajorMove(board, this, candidateDestinationCoordinate));
                }
                else{
                    final Piece pieceAtDestination = board.getTile(candidateDestinationCoordinate).getPiece();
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
    public King movePiece(Move move) {
        return new King(move.getMovedPiece().getPieceAlliance(), move.getDestinationCoordinate());
    }

    @Override
    public String toString(){
        return PieceType.KING.toString();
    }
    private boolean isEightColumnExclusion(int currentPosition, int offset) {
        return BoardUtils.EIGHT_COLUMN[currentPosition] && (offset == 9 || offset == -7 ||  offset == 1);
    }
    private boolean isFirstColumnExclusion(int currentPosition, int offset) {
        return BoardUtils.FIRST_COLUMN[currentPosition] && (offset == -9 || offset == 7 || offset == -1);
    }
    private boolean isEightRowExclusion(int currentPosition, int offset) {
        return BoardUtils.EIGHT_ROW[currentPosition] && (offset == 9 || offset == 8 || offset == 7);
    }
    private boolean isFirstRowExclusio(int currentPosition, int offset) {
        return BoardUtils.FIRST_ROW[currentPosition] && (offset == -9 || offset == -8 || offset == -7);
    }
}
