package com.chess.engine.pieces;

import com.chess.engine.Alliance;
import com.chess.engine.board.Board;
import com.chess.engine.board.BoardUtils;
import com.chess.engine.board.Move;
import com.chess.engine.board.Tile;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Rook extends Piece{


    private static final int[] CANDIATE_MOVE_VECTOR_COORDINATE = {-8, -1, 1, 8};

    public Rook(final Alliance pieceAlliance, final int piecePosition, final boolean isFirstMove) {
        super(PieceType.ROOK, piecePosition, pieceAlliance, isFirstMove);
    }
    public Rook(Alliance pieceAlliance, final int piecePosition) {
        super(PieceType.ROOK, piecePosition, pieceAlliance);
    }

    @Override
    public Collection<Move> calculateLegalMoves(Board board) {
        final List<Move> legalMoves = new ArrayList<>();

        for(final int offset : CANDIATE_MOVE_VECTOR_COORDINATE){
            int currentPosition = this.piecePosition;
            int candidateDestinationCoordinate = currentPosition;
            while(BoardUtils.isValidCoordinate(candidateDestinationCoordinate)){
                if(isFirstColumnExclusion(candidateDestinationCoordinate, offset) ||
                        isEightColumnExclusion(candidateDestinationCoordinate, offset)
                ) break;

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
    public Rook movePiece(Move move) {
        return new Rook(move.getMovedPiece().getPieceAlliance(), move.getDestinationCoordinate());
    }
    @Override
    public String toString(){
        return PieceType.ROOK.toString();
    }

    private boolean isEightColumnExclusion(int currentPosition, int offset) {
        return BoardUtils.EIGHT_COLUMN[currentPosition] && offset == 1;
    }

    private boolean isFirstColumnExclusion(int currentPosition, int offset) {
        return BoardUtils.FIRST_COLUMN[currentPosition] && offset == -1;
    }
}