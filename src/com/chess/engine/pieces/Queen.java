package com.chess.engine.pieces;

import com.chess.engine.Alliance;
import com.chess.engine.board.Board;
import com.chess.engine.board.BoardUtils;
import com.chess.engine.board.Move;
import com.chess.engine.board.Tile;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Queen extends Piece{

    private static final int[] CANDIATE_MOVE_VECTOR_COORDINATE = {-9, -8, -7, -1, 1, 7, 8, 9};

    public Queen(final Alliance pieceAlliance, final int piecePosition, final boolean isFirstMove) {
        super(PieceType.QUEEN, piecePosition, pieceAlliance,  isFirstMove);
    }
    public Queen(Alliance pieceAlliance, final int piecePosition) {
        super(PieceType.QUEEN, piecePosition, pieceAlliance);
    }

    @Override
    public Collection<Move> calculateLegalMoves(Board board) {
        final List<Move> legalMoves = new ArrayList<>();

        for(final int offset : CANDIATE_MOVE_VECTOR_COORDINATE){
            int currentPosition = this.piecePosition;
            int candidateDestinationCoordinate = currentPosition;
            while(BoardUtils.isValidCoordinate(candidateDestinationCoordinate)){
                if(isFirstColumnExclusion(candidateDestinationCoordinate, offset) ||
                        isEightColumnExclusion(candidateDestinationCoordinate, offset) ||
                        isFirstRowExclusio(candidateDestinationCoordinate, offset) ||
                        isEightRowExclusion(candidateDestinationCoordinate, offset)) break;

                candidateDestinationCoordinate += offset;

                if(BoardUtils.isValidCoordinate(candidateDestinationCoordinate)){


                    final Tile destinationTile = board.getTile(candidateDestinationCoordinate);// getTile would be made latter.
                    if(!destinationTile.isTileOccupied()){
                        legalMoves.add(new Move.MajorMove(board, this, candidateDestinationCoordinate));
                    }else {
                        final Piece pieceAtDestination = destinationTile.getPiece();
                        final Alliance destAlliance = pieceAtDestination.getPieceAlliance();
                        if (this.pieceAlliance != destAlliance) {
                            legalMoves.add(new Move.AttackMove(board, this, candidateDestinationCoordinate, pieceAtDestination));
                        }
                        break;
                    }
                }
            }
        }

        return List.copyOf(legalMoves);
    }
    @Override
    public Queen movePiece(Move move) {
        return new Queen(move.getMovedPiece().getPieceAlliance(), move.getDestinationCoordinate());
    }

    @Override
    public String toString(){
        return PieceType.QUEEN.toString();
    }
    private boolean isEightRowExclusion(int currentPosition, int offset) {
        return BoardUtils.EIGHT_ROW[currentPosition] && (offset == 9 || offset == 7);
    }

    private boolean isFirstRowExclusio(int currentPosition, int offset) {
        return BoardUtils.FIRST_ROW[currentPosition] && (offset == -9 || offset == -7);
    }

    private boolean isEightColumnExclusion(int currentPosition, int offset) {
        return BoardUtils.EIGHT_COLUMN[currentPosition] && (offset == 9 || offset == -7 || offset == 1);
    }

    private boolean isFirstColumnExclusion(int currentPosition, int offset) {
        return BoardUtils.FIRST_COLUMN[currentPosition] && (offset == -9 || offset == 7 || offset == -1);
    }


}
