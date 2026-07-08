package pe.utp.micromouse.student;

import pe.utp.micromouse.model.Direction;
import pe.utp.micromouse.model.Position;
import pe.utp.micromouse.solver.MouseSolver;
import pe.utp.micromouse.solver.MoveDecision;
import pe.utp.micromouse.solver.MoveResult;
import pe.utp.micromouse.solver.SolverContext;

import java.util.Stack;
import java.util.HashSet;
import java.util.Set;

public class StudentBacktrackingSolver implements MouseSolver {

    private final Stack<Position> pathStack = new Stack<>();
    private final Set<Position> visitedCells = new HashSet<>();
    private boolean initialized = false;

    @Override
    public String getName() {
        return "UTP Backtracking (Estudiante)";
    }

    @Override
    public void reset() {
        // Actividad: Reiniciar las estructuras de datos para una nueva simulación
        pathStack.clear();
        visitedCells.clear();
        initialized = false;
    }

    @Override
    public MoveDecision nextMove(SolverContext context) {
        Position currentPos = context.getCurrentPosition();
        
        // Registrar la celda actual como visitada
        visitedCells.add(currentPos);

        // 1. Buscar movimientos legales que NO hayan sido visitados
        for (Direction dir : context.getLegalMoves()) {
            Position nextPos = currentPos.move(dir);
            
            if (!visitedCells.contains(nextPos)) {
                // Guardamos dónde estamos antes de avanzar (para poder volver si es callejón sin salida)
                pathStack.push(currentPos); 
                return MoveDecision.move(dir, "Avanzando a celda no visitada");
            }
        }

        // 2. Si no hay movimientos nuevos disponibles -> ¡Backtracking! (Callejón sin salida)
        if (!pathStack.isEmpty()) {
            Position previousPos = pathStack.pop();
            
            // Determinar qué dirección nos regresa a la posición anterior
            for (Direction dir : context.getLegalMoves()) {
                if (currentPos.move(dir).equals(previousPos)) {
                    return MoveDecision.move(dir, "Retrocediendo (Backtracking)");
                }
            }
        }

        // Si la pila está vacía y no hay movimientos, nos detenemos
        return MoveDecision.stop("Laberinto sin solución o exploración terminada");
    }

    @Override
    public void onMoveResult(MoveResult result) {
        // Aquí puedes procesar si el último movimiento fue exitoso, 
        // chocó (aunque getLegalMoves evita choques), o si encontró la meta.
    }
}