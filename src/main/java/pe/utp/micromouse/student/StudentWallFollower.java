package pe.utp.micromouse.student;

import pe.utp.micromouse.solver.MoveDecision;
import pe.utp.micromouse.solver.MoveResult;
import pe.utp.micromouse.solver.MouseSolver;
import pe.utp.micromouse.solver.SolverContext;

/**
 * STUB 1. Implemente una estrategia iterativa que use sensores y siga una pared.
 * Recibe sensores, movimientos legales, posición actual y meta mediante SolverContext.
 */
public class StudentWallFollower implements MouseSolver {
    @Override public String getName() { return "STUB: Seguidor de pared del estudiante"; }
    @Override public void reset() { /* TODO: reinicie orientación y estado. */ }

    @Override
    public MoveDecision nextMove(SolverContext context) {
        // TODO:
        // 1) consulte context.getSensors();
        // 2) elija una dirección legal;
        // 3) devuelva MoveDecision.move(direccion, "explicación").
        return MoveDecision.stop("TODO: implemente StudentWallFollower.nextMove().");
    }

    @Override public void onMoveResult(MoveResult result) { /* TODO opcional */ }
}
