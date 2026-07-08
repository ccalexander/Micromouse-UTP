package pe.utp.micromouse.student;

import pe.utp.micromouse.solver.MoveDecision;
import pe.utp.micromouse.solver.MoveResult;
import pe.utp.micromouse.solver.MouseSolver;
import pe.utp.micromouse.solver.SolverContext;

/**
 * STUB 4. Selección óptima. Proponga una estrategia que minimice pasos.
 * Compare su resultado con la referencia BFS mostrada por la interfaz.
 */
public class StudentOptimalSolver implements MouseSolver {
    @Override public String getName() { return "STUB: Selección óptima del estudiante"; }
    @Override public void reset() { /* TODO */ }

    @Override
    public MoveDecision nextMove(SolverContext context) {
        // TODO: implemente una estrategia de menor costo / menor número de pasos.
        return MoveDecision.stop("TODO: implemente StudentOptimalSolver.nextMove().");
    }

    @Override public void onMoveResult(MoveResult result) { /* TODO opcional */ }
}
