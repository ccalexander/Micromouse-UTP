package pe.utp.micromouse.student;

import pe.utp.micromouse.solver.MoveDecision;
import pe.utp.micromouse.solver.MoveResult;
import pe.utp.micromouse.solver.MouseSolver;
import pe.utp.micromouse.solver.SolverContext;

/**
 * STUB 2. Diseñe una exploración DFS recursiva.
 * Puede usar context.getMaze() en Mapa completo; en Solo sensores debe basarse en movimientos legales y memoria propia.
 */
public class StudentRecursiveDfs implements MouseSolver {
    @Override public String getName() { return "STUB: DFS recursivo del estudiante"; }
    @Override public void reset() { /* TODO: limpie visitados, pila y plan. */ }

    @Override
    public MoveDecision nextMove(SolverContext context) {
        // TODO: construya o ejecute una traza recursiva.
        return MoveDecision.stop("TODO: implemente StudentRecursiveDfs.nextMove().");
    }

    @Override public void onMoveResult(MoveResult result) { /* TODO opcional */ }
}
