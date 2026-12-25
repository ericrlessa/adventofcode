package com.javatorontochallenge.day9;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Mainboard {

    private char[][] grid;
    private int lastI;
    private int lastJ;

    public Mainboard(char[][] grid) {
        this.grid = grid;
        this.lastI = grid.length - 1;
        this.lastJ = grid[0].length - 1;
    }

    public long calculateTimeToPrintFirstPart() {
        deduceShapeTraces();
        return calculateFactorTime();
    }

    private long calculateFactorTime() {
        int[][] factors = calculateFactor();
        long result = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                final int time = getTime(i, j);
                final int factor = factors[i][j];
                result += (time * factor);
            }
        }
        return result;
    }

    public long calculateTimeToPrintFull() {
        deduceShapeTraces();
        deduceOthers();
        return calculateFactorTime();
    }

    int getTime(int i, int j) {
        switch (this.grid[i][j]) {
            case Trace.VERTICAL_TRACE:
                return Trace.Time.VERTICAL_TRACE;
            case Trace.HORIZONTAL_TRACE:
                return Trace.Time.HORIZONTAL_TRACE;
            case Trace.Corner.BELOW_RIGHT:
                return Trace.Time.BELOW_RIGHT;
            case Trace.Corner.BELOW_LEFT:
                return Trace.Time.BELOW_LEFT;
            case Trace.Corner.ABOVE_RIGHT:
                return Trace.Time.ABOVE_RIGHT;
            case Trace.Corner.ABOVE_LEFT:
                return Trace.Time.ABOVE_LEFT;
            default:
                return 0;
        }
    }

    void deduceShapeTraces() {
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                deduce(i, j);
            }
        }
    }

    void deduce(int i, int j) {
        if (i < 0 || i > this.lastI ||
                j < 0 || j > this.lastJ) {
            return;
        }

        if (isDamaged(i, j)) {
            TraceStatus above = above(i, j);
            TraceStatus below = below(i, j);
            TraceStatus left = left(i, j);
            TraceStatus right = right(i, j);

            final boolean aboveBelow = above.available && below.available && !(left.available || right.available);
            final boolean leftRight = left.available && right.available && !(above.available || below.available);
            final boolean belowRight = below.available && right.available && !(above.available || left.available);
            final boolean belowLeft = below.available && left.available && !(above.available || right.available);
            final boolean aboveLeft = above.available && left.available && !(below.available || right.available);
            final boolean aboveRight = above.available && right.available && !(below.available || left.available);

            final boolean adjacentLeftRight = left.validTrace && right.validTrace;
            final boolean adjacentAboveBelow = above.validTrace && below.validTrace;
            final boolean adjacentBelowRight = below.validTrace && right.validTrace;
            final boolean adjacentBelowLeft = below.validTrace && left.validTrace;
            final boolean adjacentAboveLeft = above.validTrace && left.validTrace;
            final boolean adjacentAboveRight = above.validTrace && right.validTrace;

            if (aboveBelow || adjacentAboveBelow) {
                grid[i][j] = Trace.VERTICAL_TRACE;
                review(i, j);
            } else if (leftRight || adjacentLeftRight) {
                grid[i][j] = Trace.HORIZONTAL_TRACE;
                review(i, j);
            } else if (belowRight || adjacentBelowRight) {
                grid[i][j] = Trace.Corner.BELOW_RIGHT;
                review(i, j);
            } else if (belowLeft || adjacentBelowLeft) {
                grid[i][j] = Trace.Corner.BELOW_LEFT;
                review(i, j);
            } else if (aboveLeft || adjacentAboveLeft) {
                grid[i][j] = Trace.Corner.ABOVE_LEFT;
                review(i, j);
            } else if (aboveRight || adjacentAboveRight) {
                grid[i][j] = Trace.Corner.ABOVE_RIGHT;
                review(i, j);
            }
        }
    }

    record Position(int i, int j, Position parent, int length) {
    }

    void deduceOthers() {

        boolean visited[][] = new boolean[this.grid.length][this.grid[0].length];
        Position position = null;
        int count = 0;
        for (int i = 0; i < this.grid.length; i++) {
            for (int j = 0; j < this.grid[0].length; j++) {
                if (isObstruction(i, j)) {
                    visited[i][j] = true;
                    count++;
                } else if (position == null && !isDamaged(i, j)) {
                    position = new Position(i, j, null, 0);
                }
            }
        }

        Position p = findPath(position, visited, count);
        if (!validatePath(p)) {
            throw new IllegalStateException("Error in Graph!");
        }
    }

    private boolean isRepeated(Position p) {

        Set<String> s = new HashSet<>();

        boolean result = false;
        while(p != null){
            String v = "(" + p.i + "," + p.j + ")";
            if(!s.add(v)){
                result = true;
                System.out.println(v);
            }
            p = p.parent;
        }

        return result;

    }

    private void printPath(Position p) {

        char[][] g = new char[this.grid.length][this.grid[0].length];

        for (int i = 0; i < this.grid.length; i++) {
            for (int j = 0; j < this.grid[0].length; j++) {
                g[i][j] = this.grid[i][j];
            }
        }

        Position child = null;
        Position first = null;
        while (p != null) {
            if (child == null) {
                child = p;
                first = p;
                p = p.parent;
            } else {
                boolean fromBelow, fromAbove, fromLeft, fromRight;
                fromBelow = fromAbove = fromLeft = fromRight = false;
                if (child.i == p.i + 1) {
                    fromBelow = true;
                }
                if (child.i == p.i - 1) {
                    fromAbove = true;
                }
                if (child.j == p.j + 1) {
                    fromRight = true;
                }
                if (child.j == p.j - 1) {
                    fromLeft = true;
                }

                boolean toBelow, toAbove, toLeft, toRight;
                toBelow = toAbove = toLeft = toRight = false;

                Position parent = p.parent != null ? p.parent : first.parent;// comeback to the first closing loop
                if (parent.i == p.i + 1) {
                    toBelow = true;
                }
                if (parent.i == p.i - 1) {
                    toAbove = true;
                }
                if (parent.j == p.j + 1) {
                    toRight = true;
                }
                if (parent.j == p.j - 1) {
                    toLeft = true;
                }

                if (fromBelow && toAbove || fromAbove && toBelow) {
                    g[p.i][p.j] = Trace.VERTICAL_TRACE;
                } else if (fromLeft && toRight || fromRight && toLeft) {
                    g[p.i][p.j] = Trace.HORIZONTAL_TRACE;
                } else if (fromBelow && toRight || fromRight && toBelow) {
                    g[p.i][p.j] = Trace.Corner.BELOW_RIGHT;
                } else if (fromBelow && toLeft || fromLeft && toBelow) {
                    g[p.i][p.j] = Trace.Corner.BELOW_LEFT;
                } else if (fromAbove && toLeft || fromLeft && toAbove) {
                    g[p.i][p.j] = Trace.Corner.ABOVE_LEFT;
                } else if (fromAbove && toRight || fromRight && toAbove) {
                    g[p.i][p.j] = Trace.Corner.ABOVE_RIGHT;
                }

                p = p.parent;
                child = child.parent;
            }
        }

        System.out.println(Arrays.deepToString(g));
    }

    private boolean validatePath(Position p) {
        Position child = null;
        Position first = null;
        while (p != null) {
            if (child == null) {
                child = p;
                first = p;
                p = p.parent;
            } else {
                boolean fromBelow, fromAbove, fromLeft, fromRight;
                fromBelow = fromAbove = fromLeft = fromRight = false;
                if (child.i == p.i + 1) {
                    fromBelow = true;
                }
                if (child.i == p.i - 1) {
                    fromAbove = true;
                }
                if (child.j == p.j + 1) {
                    fromRight = true;
                }
                if (child.j == p.j - 1) {
                    fromLeft = true;
                }

                boolean toBelow, toAbove, toLeft, toRight;
                toBelow = toAbove = toLeft = toRight = false;

                Position parent = p.parent != null ? p.parent : first.parent;// comeback to the first closing loop
                if (parent.i == p.i + 1) {
                    toBelow = true;
                }
                if (parent.i == p.i - 1) {
                    toAbove = true;
                }
                if (parent.j == p.j + 1) {
                    toRight = true;
                }
                if (parent.j == p.j - 1) {
                    toLeft = true;
                }

                if (fromBelow && toAbove || fromAbove && toBelow) {
                    this.grid[p.i][p.j] = Trace.VERTICAL_TRACE;
                } else if (fromLeft && toRight || fromRight && toLeft) {
                    this.grid[p.i][p.j] = Trace.HORIZONTAL_TRACE;
                } else if (fromBelow && toRight || fromRight && toBelow) {
                    this.grid[p.i][p.j] = Trace.Corner.BELOW_RIGHT;
                } else if (fromBelow && toLeft || fromLeft && toBelow) {
                    this.grid[p.i][p.j] = Trace.Corner.BELOW_LEFT;
                } else if (fromAbove && toLeft || fromLeft && toAbove) {
                    this.grid[p.i][p.j] = Trace.Corner.ABOVE_LEFT;
                } else if (fromAbove && toRight || fromRight && toAbove) {
                    this.grid[p.i][p.j] = Trace.Corner.ABOVE_RIGHT;
                } else {
                    return false;
                }

                p = p.parent;
                child = child.parent;
            }
        }
        return true;
    }

    Position findPath(Position position, boolean visited[][], int obstructions) {

        Deque<Position> stack = new ArrayDeque<>();

        stack.push(position);

        Position firstNode = position;
        Position firstNodeEnd = null;

        // int[][] countNeighbours = countNeighbours();
        int[][] visitedNodesReachable = new int[this.grid.length][this.grid[0].length];
        int nextTokenVisited = 1;

        final int gridSize = visited.length * visited[0].length;
        final int finalLength = gridSize - obstructions;

        boolean unvisitedNodesAreReachable = true;

        while (!stack.isEmpty()) {

            position = stack.pop();

            if (position.length == -1) {
                visited[position.i][position.j] = false;
                // incrementNeighbours(position, countNeighbours);
                continue;
            }

            if (position.length == finalLength) {
                if (position.i == firstNode.i && position.j == firstNode.j) {
                    return position;
                } else {
                    visited[position.i][position.j] = false;
                    // incrementNeighbours(position, countNeighbours);
                    continue;
                }
            }

            if (visited[position.i][position.j]) {
                continue;
            }

           
            // if (isRepeated(position)) {
            //     System.out.println("CRAZY!");
            // }

            // if (!validNeighbours(position, countNeighbours, visited)) {
            //     continue;
            //     // visited[position.i][position.j] = false;
            //     // incrementNeighbours(position, countNeighbours);
            // }


            stack.push(new Position(position.i, position.j, null, -1));

            visited[position.i][position.j] = true;
            // decrementNeighbours(position, countNeighbours);

            if(!unvisitedNodesAreReachable || position.length % 1000 == 1){
                final int qtNodesUnvisited = finalLength - position.length;
                unvisitedNodesAreReachable = verifyUnvisitedNodesAreReachable(position, visited, qtNodesUnvisited,
                        visitedNodesReachable, nextTokenVisited++);
                if (!unvisitedNodesAreReachable) {
                    // printPath(position);
                    visited[position.i][position.j] = false;
                    continue;
                }
            }


            if (firstNodeEnd != null
                    && visited[firstNodeEnd.i][firstNodeEnd.j]
                    && position.length < finalLength - 1) {
                visited[position.i][position.j] = false;
                // incrementNeighbours(position, countNeighbours);
                // printPath(position);
                continue;
            }

            boolean fromBelow, fromAbove, fromLeft, fromRight;
            fromBelow = fromAbove = fromLeft = fromRight = false;

            if (position.parent == null) {
                switch (this.grid[position.i][position.j]) {
                    case Trace.VERTICAL_TRACE:
                        ;
                    case Trace.Corner.BELOW_LEFT:
                        ;
                    case Trace.Corner.BELOW_RIGHT:
                        fromBelow = true;
                        break;
                    case Trace.HORIZONTAL_TRACE:
                        ;
                    case Trace.Corner.ABOVE_LEFT:
                        fromLeft = true;
                        break;
                    case Trace.Corner.ABOVE_RIGHT:
                        fromRight = true;
                        break;
                }
                if (fromBelow) {
                    firstNodeEnd = new Position(position.i + 1, position.j, null, 0);
                } else if (fromLeft) {
                    firstNodeEnd = new Position(position.i, position.j - 1, null, 0);
                } else if (fromRight) {
                    firstNodeEnd = new Position(position.i, position.j + 1, null, 0);
                }
            } else {
                if (position.parent.i == position.i + 1) {
                    fromBelow = true;
                }
                if (position.parent.i == position.i - 1) {
                    fromAbove = true;
                }
                if (position.parent.j == position.j + 1) {
                    fromRight = true;
                }
                if (position.parent.j == position.j - 1) {
                    fromLeft = true;
                }
            }

            if (isDamaged(position.i, position.j)) {
                TraceStatus above = above(position.i, position.j);
                TraceStatus below = below(position.i, position.j);
                TraceStatus left = left(position.i, position.j);
                TraceStatus right = right(position.i, position.j);

                List<PositionCost> bestNodesOrder = new ArrayList<>();
                Position onlyOption = null;

                if (!fromAbove && above.available && !visited[position.i - 1][position.j]) {
                    Position p = new Position(position.i - 1, position.j, position, position.length + 1);
                    bestNodesOrder.add(totalCost(p, visited));
                    if (above.validTrace && !fromAbove) {
                        onlyOption = p;
                    }
                }
                if (!fromBelow && below.available && !visited[position.i + 1][position.j]) {
                    Position p = new Position(position.i + 1, position.j, position, position.length + 1);
                    bestNodesOrder.add(totalCost(p, visited));
                    if (below.validTrace) {
                        if (onlyOption != null) {
                            throw new IllegalStateException();
                        }
                        onlyOption = p;
                    }
                }
                if (!fromLeft && left.available && !visited[position.i][position.j - 1]) {
                    Position p = new Position(position.i, position.j - 1, position, position.length + 1);
                    bestNodesOrder.add(totalCost(p, visited));
                    if (left.validTrace) {
                        if (onlyOption != null) {
                            throw new IllegalStateException();
                        }
                        onlyOption = p;
                    }
                }
                if (!fromRight && right.available && !visited[position.i][position.j + 1]) {
                    Position p = new Position(position.i, position.j + 1, position, position.length + 1);
                    bestNodesOrder.add(totalCost(p, visited));
                    if (right.validTrace) {
                        if (onlyOption != null) {
                            throw new IllegalStateException();
                        }
                        onlyOption = p;
                    }
                }

                if (onlyOption == null && bestNodesOrder.isEmpty()) {
                    visited[position.i][position.j] = false;
                    // incrementNeighbours(position, countNeighbours);
                    continue;
                }

                if (onlyOption != null) {
                    stack.push(onlyOption);
                } else {
                    // worse cost go first to the stack so it process later.
                    bestNodesOrder.sort(Comparator.comparing(PositionCost::cost).reversed());
                    bestNodesOrder.forEach(i -> stack.push(i.p));
                }

            } else if (!isObstruction(position.i, position.j)) {
                Position next;

                if (fromBelow) {
                    if (this.grid[position.i][position.j] == Trace.VERTICAL_TRACE) {
                        next = new Position(position.i - 1, position.j, position, position.length + 1);
                    } else if (this.grid[position.i][position.j] == Trace.Corner.BELOW_LEFT) {
                        next = new Position(position.i, position.j - 1, position, position.length + 1);
                    } else if (this.grid[position.i][position.j] == Trace.Corner.BELOW_RIGHT) {
                        next = new Position(position.i, position.j + 1, position, position.length + 1);
                    } else {
                        throw new IllegalStateException();
                    }
                } else if (fromLeft) {
                    if (this.grid[position.i][position.j] == Trace.HORIZONTAL_TRACE) {
                        next = new Position(position.i, position.j + 1, position, position.length + 1);
                    } else if (this.grid[position.i][position.j] == Trace.Corner.BELOW_LEFT) {
                        next = new Position(position.i + 1, position.j, position, position.length + 1);
                    } else if (this.grid[position.i][position.j] == Trace.Corner.ABOVE_LEFT) {
                        next = new Position(position.i - 1, position.j, position, position.length + 1);
                    } else {
                        throw new IllegalStateException();
                    }
                } else if (fromRight) {
                    if (this.grid[position.i][position.j] == Trace.HORIZONTAL_TRACE) {
                        next = new Position(position.i, position.j - 1, position, position.length + 1);
                    } else if (this.grid[position.i][position.j] == Trace.Corner.BELOW_RIGHT) {
                        next = new Position(position.i + 1, position.j, position, position.length + 1);
                    } else if (this.grid[position.i][position.j] == Trace.Corner.ABOVE_RIGHT) {
                        next = new Position(position.i - 1, position.j, position, position.length + 1);
                    } else {
                        throw new IllegalStateException();
                    }
                } else if (fromAbove) {
                    if (this.grid[position.i][position.j] == Trace.VERTICAL_TRACE) {
                        next = new Position(position.i + 1, position.j, position, position.length + 1);
                    } else if (this.grid[position.i][position.j] == Trace.Corner.ABOVE_LEFT) {
                        next = new Position(position.i, position.j - 1, position, position.length + 1);
                    } else if (this.grid[position.i][position.j] == Trace.Corner.ABOVE_RIGHT) {
                        next = new Position(position.i, position.j + 1, position, position.length + 1);
                    } else {
                        throw new IllegalStateException();
                    }
                } else {
                    throw new IllegalStateException("Error in the mainboard!");
                }

                stack.push(next);
            }
        }

        throw new IllegalStateException("Deu ruim!");
    }

    boolean verifyUnvisitedNodesAreReachable(Position position, boolean visited[][], final int qtNodesUnvisited,
            int visitedNodesReachable[][], int nextTokenVisited) {

        Deque<Position> stack = new ArrayDeque<>();

        stack.push(position);

        int qtNodesCount = 0;

        while (!stack.isEmpty()) {

            position = stack.pop();

            if(qtNodesCount > 0){
                if (visited[position.i][position.j] || visitedNodesReachable[position.i][position.j] == nextTokenVisited) {
                    continue;
                }
            }

            visitedNodesReachable[position.i][position.j] = nextTokenVisited;
            qtNodesCount++;

            boolean fromBelow, fromAbove, fromLeft, fromRight;
            fromBelow = fromAbove = fromLeft = fromRight = false;

            if (position.parent.i == position.i + 1) {
                fromBelow = true;
            }
            if (position.parent.i == position.i - 1) {
                fromAbove = true;
            }
            if (position.parent.j == position.j + 1) {
                fromRight = true;
            }
            if (position.parent.j == position.j - 1) {
                fromLeft = true;
            }

            if (isDamaged(position.i, position.j)) {
                TraceStatus above = above(position.i, position.j);
                TraceStatus below = below(position.i, position.j);
                TraceStatus left = left(position.i, position.j);
                TraceStatus right = right(position.i, position.j);

                if (!fromAbove && above.available) {
                    Position p = new Position(position.i - 1, position.j, position, position.length + 1);
                    stack.push(p);
                }
                if (!fromBelow && below.available) {
                    Position p = new Position(position.i + 1, position.j, position, position.length + 1);
                    stack.push(p);
                }
                if (!fromLeft && left.available) {
                    Position p = new Position(position.i, position.j - 1, position, position.length + 1);
                    stack.push(p);
                }
                if (!fromRight && right.available) {
                    Position p = new Position(position.i, position.j + 1, position, position.length + 1);
                    stack.push(p);
                }

            } else if (!isObstruction(position.i, position.j)) {
                Position next;

                if (fromBelow) {
                    if (this.grid[position.i][position.j] == Trace.VERTICAL_TRACE) {
                        next = new Position(position.i - 1, position.j, position, position.length + 1);
                    } else if (this.grid[position.i][position.j] == Trace.Corner.BELOW_LEFT) {
                        next = new Position(position.i, position.j - 1, position, position.length + 1);
                    } else if (this.grid[position.i][position.j] == Trace.Corner.BELOW_RIGHT) {
                        next = new Position(position.i, position.j + 1, position, position.length + 1);
                    } else {
                        throw new IllegalStateException();
                    }
                } else if (fromLeft) {
                    if (this.grid[position.i][position.j] == Trace.HORIZONTAL_TRACE) {
                        next = new Position(position.i, position.j + 1, position, position.length + 1);
                    } else if (this.grid[position.i][position.j] == Trace.Corner.BELOW_LEFT) {
                        next = new Position(position.i + 1, position.j, position, position.length + 1);
                    } else if (this.grid[position.i][position.j] == Trace.Corner.ABOVE_LEFT) {
                        next = new Position(position.i - 1, position.j, position, position.length + 1);
                    } else {
                        throw new IllegalStateException();
                    }
                } else if (fromRight) {
                    if (this.grid[position.i][position.j] == Trace.HORIZONTAL_TRACE) {
                        next = new Position(position.i, position.j - 1, position, position.length + 1);
                    } else if (this.grid[position.i][position.j] == Trace.Corner.BELOW_RIGHT) {
                        next = new Position(position.i + 1, position.j, position, position.length + 1);
                    } else if (this.grid[position.i][position.j] == Trace.Corner.ABOVE_RIGHT) {
                        next = new Position(position.i - 1, position.j, position, position.length + 1);
                    } else {
                        throw new IllegalStateException();
                    }
                } else if (fromAbove) {
                    if (this.grid[position.i][position.j] == Trace.VERTICAL_TRACE) {
                        next = new Position(position.i + 1, position.j, position, position.length + 1);
                    } else if (this.grid[position.i][position.j] == Trace.Corner.ABOVE_LEFT) {
                        next = new Position(position.i, position.j - 1, position, position.length + 1);
                    } else if (this.grid[position.i][position.j] == Trace.Corner.ABOVE_RIGHT) {
                        next = new Position(position.i, position.j + 1, position, position.length + 1);
                    } else {
                        throw new IllegalStateException();
                    }
                } else {
                    throw new IllegalStateException("Error in the mainboard!");
                }

                stack.push(next);
            }
        }

        if(qtNodesCount > qtNodesUnvisited){
            throw new IllegalStateException();
        }

        return qtNodesCount == qtNodesUnvisited;
    }

    boolean validNeighbours(Position p, int[][] countNeighbours, boolean[][] visited) {
        boolean moreThanOneNeighbourInvalid = false;
        if (p.i - 1 >= 0 && !visited[p.i - 1][p.j]) {
            if (countNeighbours[p.i - 1][p.j] == 0) {
                return false;
            } else if (countNeighbours[p.i - 1][p.j] == 1) {
                moreThanOneNeighbourInvalid = true;
            }
        }
        if (p.i + 1 <= this.lastI && !visited[p.i + 1][p.j]) {
            if (countNeighbours[p.i + 1][p.j] == 0) {
                return false;
            } else if (countNeighbours[p.i + 1][p.j] == 1) {
                if (moreThanOneNeighbourInvalid) {
                    return false;
                }
                moreThanOneNeighbourInvalid = true;
            }
        }
        if (p.j - 1 >= 0 && !visited[p.i][p.j - 1]) {
            if (countNeighbours[p.i][p.j - 1] == 0) {
                return false;
            } else if (countNeighbours[p.i][p.j - 1] == 1) {
                if (moreThanOneNeighbourInvalid) {
                    return false;
                }
                moreThanOneNeighbourInvalid = true;
            }
        }
        if (p.j + 1 <= this.lastJ && !visited[p.i][p.j + 1]) {
            if (countNeighbours[p.i][p.j + 1] == 0) {
                return false;
            } else if (countNeighbours[p.i][p.j + 1] == 1) {
                if (moreThanOneNeighbourInvalid) {
                    return false;
                }
            }
        }

        return true;
    }

    public void decrementNeighbours(Position p, int[][] countNeighbours) {
        if (p.i - 1 >= 0) {
            countNeighbours[p.i - 1][p.j]--;
        }
        if (p.i + 1 <= this.lastI) {
            countNeighbours[p.i + 1][p.j]--;
        }
        if (p.j - 1 >= 0) {
            countNeighbours[p.i][p.j - 1]--;
        }
        if (p.j + 1 <= this.lastJ) {
            countNeighbours[p.i][p.j + 1]--;
        }
    }

    public void incrementNeighbours(Position p, int[][] countNeighbours) {
        if (p.i - 1 >= 0) {
            countNeighbours[p.i - 1][p.j]++;
        }
        if (p.i + 1 <= this.lastI) {
            countNeighbours[p.i + 1][p.j]++;
        }
        if (p.j - 1 >= 0) {
            countNeighbours[p.i][p.j - 1]++;
        }
        if (p.j + 1 <= this.lastJ) {
            countNeighbours[p.i][p.j + 1]++;
        }
    }

    public int[][] countNeighbours() {
        int[][] result = new int[this.grid.length][this.grid[0].length];
        for (int i = 0; i < this.grid.length; i++) {
            for (int j = 0; j < this.grid[0].length; j++) {
                TraceStatus above = above(i, j);
                TraceStatus below = below(i, j);
                TraceStatus left = left(i, j);
                TraceStatus right = right(i, j);

                int count = 0;
                if (above.available) {
                    count++;
                }
                if (below.available) {
                    count++;
                }
                if (left.available) {
                    count++;
                }
                if (right.available) {
                    count++;
                }
                result[i][j] = count;
            }
        }

        return result;
    }

    record PositionCost(Position p, int cost) {
    }

    PositionCost totalCost(Position p, boolean visited[][]) {
        if (!isDamaged(p.i, p.j) && !visited[p.i][p.j]) {
            return new PositionCost(p, 0);
        } else {
            int cost = 0;
            cost += cost(p.i - 1, p.j, visited);
            cost += cost(p.i + 1, p.j, visited);
            cost += cost(p.i, p.j - 1, visited);
            cost += cost(p.i, p.j + 1, visited);
            return new PositionCost(p, cost);
        }
    }

    int cost(int i, int j, boolean visited[][]) {
        if (i < 0 || i > this.lastI
                || j < 0 || j > this.lastJ) {
            return 0;
        }

        if (isDamaged(i, j) && !visited[i][j])
            return 1;
        else
            return 0;
    }

    void review(int i, int j) {
        deduce(i - 1, j);
        deduce(i + 1, j);
        deduce(i, j - 1);
        deduce(i, j + 1);
    }

    record TraceStatus(boolean available, boolean isDamaged, boolean validTrace) {
    }

    TraceStatus above(int i, int j) {
        if (i == 0) {
            return new TraceStatus(false, false, false);
        }

        boolean validTrace = this.grid[i - 1][j] == Trace.VERTICAL_TRACE
                || this.grid[i - 1][j] == Trace.Corner.BELOW_LEFT
                || this.grid[i - 1][j] == Trace.Corner.BELOW_RIGHT;

        boolean isDamaged = isDamaged(i - 1, j);

        boolean available = validTrace || isDamaged;

        return new TraceStatus(available, isDamaged, validTrace);
    }

    TraceStatus below(int i, int j) {
        if (i == this.lastI) {
            return new TraceStatus(false, false, false);
        }

        final int below = i + 1;

        boolean validTrace = this.grid[below][j] == Trace.VERTICAL_TRACE
                || this.grid[below][j] == Trace.Corner.ABOVE_LEFT
                || this.grid[below][j] == Trace.Corner.ABOVE_RIGHT;

        boolean isDamaged = isDamaged(below, j);

        boolean available = validTrace || isDamaged;

        return new TraceStatus(available, isDamaged, validTrace);
    }

    TraceStatus left(int i, int j) {
        if (j == 0) {
            return new TraceStatus(false, false, false);
        }

        final int left = j - 1;

        boolean validTrace = this.grid[i][left] == Trace.HORIZONTAL_TRACE
                || this.grid[i][left] == Trace.Corner.ABOVE_RIGHT
                || this.grid[i][left] == Trace.Corner.BELOW_RIGHT;

        boolean isDamaged = isDamaged(i, left);

        boolean available = validTrace || isDamaged;

        return new TraceStatus(available, isDamaged, validTrace);
    }

    TraceStatus right(int i, int j) {
        if (j == this.lastJ) {
            return new TraceStatus(false, false, false);
        }

        final int right = j + 1;

        boolean validTrace = this.grid[i][right] == Trace.HORIZONTAL_TRACE
                || this.grid[i][right] == Trace.Corner.ABOVE_LEFT
                || this.grid[i][right] == Trace.Corner.BELOW_LEFT;

        boolean isDamaged = isDamaged(i, right);

        boolean available = validTrace || isDamaged;

        return new TraceStatus(available, isDamaged, validTrace);

    }

    boolean isDamaged(int i, int j) {
        return this.grid[i][j] == Trace.DAMAGE;
    }

    boolean isObstruction(int i, int j) {
        return this.grid[i][j] == Trace.OBSTRUCTION;
    }

    int[][] calculateFactor() {

        int[][] result = new int[this.grid.length][this.grid[0].length];

        final int factorLeft = 1000;
        for (int i = 0; i < grid.length; i++) {
            int acc = 0;
            for (int j = 0; j < grid[0].length; j++) {
                result[i][j] += 1;
                result[i][j] += acc;
                acc += factorLeft;
            }
        }

        final int factorAbove = 1;
        for (int j = 0; j < grid[0].length; j++) {
            int acc = 0;
            for (int i = 0; i < grid.length; i++) {
                result[i][j] += acc;
                acc += factorAbove;
            }
        }

        return result;
    }

}