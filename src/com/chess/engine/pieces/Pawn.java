package com.chess.engine.pieces;

import com.chess.engine.Alliance;
import com.chess.engine.board.Board;
import com.chess.engine.board.BoardUtils;
import com.chess.engine.board.Move;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Pawn extends Piece{

    private static final int[] CANDIATE_MOVE_VECTOR_COORDINATE = {7, 8, 9, 16};

    public Pawn(final Alliance pieceAlliance, final int piecePosition, final boolean isFirstMove) {
        super(PieceType.PAWN, piecePosition, pieceAlliance, isFirstMove);
    }
    public Pawn(Alliance pieceAlliance, final int piecePosition) {
        super(PieceType.PAWN, piecePosition, pieceAlliance);
    }

    @Override
    public Collection<Move> calculateLegalMoves(Board board) {

        final List<Move> legalMoves = new ArrayList<>();

        for(final int offset : CANDIATE_MOVE_VECTOR_COORDINATE){
            final int candidateDestinationCoordinate = this.piecePosition + offset * this.getPieceAlliance().getDirection();

            if(!BoardUtils.isValidCoordinate(candidateDestinationCoordinate)) continue;

            if(offset == 8 && !board.getTile(candidateDestinationCoordinate).isTileOccupied()){
                //TODO : Deal with promotions
                legalMoves.add(new Move.PawnMove(board, this, candidateDestinationCoordinate));
            }
            else if(offset == 16 && this.isFirstMove() &&
                    ((BoardUtils.SECOND_ROW[this.piecePosition] && this.getPieceAlliance().isBlack()) ||
                    (BoardUtils.SEVENTH_ROW[this.piecePosition] && this.getPieceAlliance().isWhite())) ){

                final int behindDestinationCoordinate = this.piecePosition + (this.getPieceAlliance().getDirection() * 8);

                if(!board.getTile(behindDestinationCoordinate).isTileOccupied() &&
                !board.getTile(candidateDestinationCoordinate).isTileOccupied()){
                    legalMoves.add(new Move.PawnJump(board, this, candidateDestinationCoordinate));
                }
            }
            else if(offset == 7){
                // Check this below if conditions
                if(
                        !(
                        ( BoardUtils.FIRST_COLUMN[this.piecePosition] && this.getPieceAlliance().isBlack() ) ||
                        ( BoardUtils.EIGHT_COLUMN[this.piecePosition] && this.getPieceAlliance().isWhite() )
                        )
                ){
                    if(board.getTile(candidateDestinationCoordinate).isTileOccupied()){
                        final Piece pieceOnCandidate = board.getTile(candidateDestinationCoordinate).getPiece();
                        if( this.pieceAlliance != pieceOnCandidate.getPieceAlliance() ){
                            legalMoves.add(new Move.PawnAttackMove(board, this, candidateDestinationCoordinate, pieceOnCandidate));
                        }
                    }
                }
            }
            else if(offset == 9){
                if(
                        !(( BoardUtils.EIGHT_COLUMN[this.piecePosition] && this.getPieceAlliance().isBlack() ) ||
                        ( BoardUtils.FIRST_COLUMN[this.piecePosition] && this.getPieceAlliance().isWhite() ))
                ){
                    if(board.getTile(candidateDestinationCoordinate).isTileOccupied()){
                        final Piece pieceOnCandidate = board.getTile(candidateDestinationCoordinate).getPiece();
                        if( this.pieceAlliance != pieceOnCandidate.getPieceAlliance() ){
                            legalMoves.add(new Move.PawnAttackMove(board, this, candidateDestinationCoordinate, pieceOnCandidate));
                        }
                    }
                }
            }
        }

        return List.copyOf(legalMoves);
    }
    @Override
    public Pawn movePiece(Move move) {
        return new Pawn(move.getMovedPiece().getPieceAlliance(), move.getDestinationCoordinate());
    }
    @Override
    public String toString(){
        return PieceType.PAWN.toString();
    }
}
