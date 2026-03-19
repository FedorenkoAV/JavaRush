package com.javarush.task.task35.task3513;

import java.util.*;
import java.util.stream.Collectors;

//Класс Model содержит игровую логику и хранит игровое поле.
public class Model {

    private static final int FIELD_WIDTH = 4;//ширина игрового поля
    private Tile[][] gameTiles;
    private Stack<Tile[][]> previousStates;
    private Stack<Integer> previousScores;
    private boolean isSaveNeeded = true;

    int score = 0;//текущий счет
    int maxTile;//максимальный вес плитки на игровом поле

    public Model() {
        resetGameTiles();
        previousStates = new Stack<>();
        previousScores = new Stack<>();
    }

    private void saveState(Tile[][] tiles) {
        Tile[][] tilesToSave = new Tile[tiles.length][];
        for (int row = 0; row < tiles.length; row++) {
            int currentTilesRowLength = tiles[row].length;
            tilesToSave[row] = new Tile[currentTilesRowLength];
            for (int col = 0; col < currentTilesRowLength; col++) {
                tilesToSave[row][col] = new Tile(tiles[row][col].value);
            }
        }
        previousStates.push(tilesToSave);
        previousScores.push(score);
        isSaveNeeded = false;
    }

    public void rollback() {
        if (previousStates.isEmpty() || previousScores.isEmpty()) {
            return;
        }
        gameTiles = previousStates.pop();
        score = previousScores.pop();
    }

    void resetGameTiles() {
        gameTiles = new Tile[FIELD_WIDTH][FIELD_WIDTH];
        for (int i = 0; i < gameTiles.length; i++) {
            for (int j = 0; j < gameTiles[i].length; j++) {
                gameTiles[i][j] = new Tile();
            }
        }
        addTile();
        addTile();
    }

    //Метод addTile смотрит какие плитки пустуют и, если такие имеются, меняет вес одной из них, выбранной случайным
    // образом, на 2 или 4 (на 9 двоек приходится 1 четверка).
    private void addTile() {
        List<Tile> emptyTiles = getEmptyTiles();
        if (emptyTiles.isEmpty()) {
            return;
        }
        Tile randomTile = emptyTiles.get((int) (emptyTiles.size() * Math.random()));
        randomTile.value = Math.random() < 0.9 ? 2 : 4;
    }

    //Метод getEmptyTiles возвращает список свободных плиток в массиве gameTiles.
    private List<Tile> getEmptyTiles() {
        return Arrays.stream(gameTiles)
                .flatMap(Arrays::stream)
                .filter(Tile::isEmpty)
                .collect(Collectors.toList());
    }

    private boolean compressTiles(Tile[] tiles) {
        Tile[] tilesCopy = Arrays.copyOf(tiles, tiles.length);
        Arrays.sort(tiles, Comparator.comparing(Tile::isEmpty));
        for (int i = 0; i < tiles.length; i++) {
            if (tiles[i].value != tilesCopy[i].value) {
                return true;
            }
        }
        return false;
    }

    private boolean mergeTiles(Tile[] tiles) {
        boolean isChanged = false;
        for (int i = 0; i < tiles.length - 1; i++) {
            if (tiles[i].value == 0) {
                continue;
            }
            if (tiles[i].value == tiles[i + 1].value) {
                int newValue = tiles[i].value * 2;
                tiles[i] = new Tile(newValue);
                if (newValue > maxTile) {
                    maxTile = newValue;
                }
                score += newValue;
                tiles[i + 1] = new Tile();
                isChanged = true;
            }
        }
        compressTiles(tiles);
        return isChanged;
    }

    void left() {
        if(isSaveNeeded) {
            saveState(gameTiles);
        }
        boolean isChanged = false;
        for (Tile[] tile : gameTiles) {
            boolean isCompressed = compressTiles(tile);
            boolean isMerged = mergeTiles(tile);
            if (isCompressed || isMerged) {
                isChanged = true;
            }
        }
        if (isChanged) {
            addTile();
        }
        isSaveNeeded = true;
    }

    void right() {
        saveState(gameTiles);
        rotate90();
        rotate90();
        left();
        rotate90();
        rotate90();
    }

    void down() {
        saveState(gameTiles);
        rotate90();
        left();
        rotate90();
        rotate90();
        rotate90();
    }

    void up() {
        saveState(gameTiles);
        rotate90();
        rotate90();
        rotate90();
        left();
        rotate90();
    }

    private void rotate90() {
        int maxColLength = Arrays.stream(gameTiles)
                .mapToInt(x -> x.length)
                .max()
                .orElse(0);
        Tile[][] newGameTiles = new Tile[maxColLength][gameTiles.length];
        for (int r = 0; r < gameTiles.length; r++) {
            int newColCord = gameTiles.length - 1 - r;
            for (int c = 0; c < gameTiles[r].length; c++) {
                newGameTiles[c][newColCord] = gameTiles[r][c];
            }
        }
        gameTiles = newGameTiles;
    }

    public Tile[][] getGameTiles() {
        return gameTiles;
    }

    // Метод canMove возвращает true в случае, если в текущей позиции возможно сделать ход так, чтобы состояние игрового
    // поля изменилось. Иначе - false.
    boolean canMove() {
        if (!getEmptyTiles().isEmpty()) {//Если есть пустые ячейки, то в текущей позиции возможно сделать ход так, чтобы состояние игрового поля изменилось.
            return true;
        }
        // Пустых ячеек нет, проверим, есть ли возможность объединить ячейки
        for (int i = 0; i < 4; i++) {//
            for (Tile[] tileRow : gameTiles) {
                Tile[] copyOfTileRow = Arrays.copyOf(tileRow, tileRow.length);
                if (mergeTiles(copyOfTileRow)) {
                    return true;
                }
            }
            rotate90();
        }
        return false;
    }

    public void randomMove() {
        int n = ((int) (Math.random() * 100)) % 4;
        switch (n) {
            case 0:
                left();
                break;
            case 1:
                right();
                break;
            case 2:
                up();
                break;
            case 3:
                down();
                break;

        }
    }

    public boolean hasBoardChanged() {
        Tile[][] tilesFromStack = previousStates.peek();
        for (int row = 0; row < gameTiles.length; row++) {
            for (int col = 0; col < gameTiles[row].length; col++) {
                if(tilesFromStack[row][col].value != gameTiles[row][col].value) {
                    return true;
                }
            }
        }
        return false;
    }

    public MoveEfficiency getMoveEfficiency(Move move) {
        move.move();
        MoveEfficiency moveEfficiency;
        if(!hasBoardChanged()) {
            moveEfficiency = new MoveEfficiency(-1, 0, move);
        } else {
            moveEfficiency = new MoveEfficiency(getEmptyTiles().size(), score, move);
        }
        rollback();
        return moveEfficiency;
    }

    public void autoMove() {
        PriorityQueue<MoveEfficiency> priorityQueue = new PriorityQueue<>(4, Collections.reverseOrder());
        int numberOfEmptyTiles = getEmptyTiles().size();
        priorityQueue.add(new MoveEfficiency(numberOfEmptyTiles, score, this::left));
        priorityQueue.add(new MoveEfficiency(numberOfEmptyTiles, score, this::right));
        priorityQueue.add(new MoveEfficiency(numberOfEmptyTiles, score, this::up));
        priorityQueue.add(new MoveEfficiency(numberOfEmptyTiles, score, this::down));
        MoveEfficiency moveEfficiency = priorityQueue.poll();
        Move move = moveEfficiency.getMove();
        move.move();
    }

    private void printArray(Tile[][] array) {
        Arrays.stream(array)
                .forEach(this::printArray);
        System.out.println();
    }

    private void printArray(Tile[] array) {
        Arrays.stream(array)
                .forEach(x -> System.out.printf("%04d ", x.value));
        System.out.println();
    }

    private void testGameTile() {
        Random random = new Random();
        int[] values = {2, 4, 8, 16, 32, 64, 128, 256, 512, 1024, 2048};
        Arrays.stream(gameTiles)
                .flatMap(Arrays::stream)
                .forEach(x -> x.value = values[random.nextInt(values.length)]);
    }
}






























