package main;

import java.util.Scanner;

public class GraphingCalculator {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Input an equation to graph");
        String str = scn.nextLine();
        while (!str.equalsIgnoreCase("OFF")) {
            graphFunction(str);
            System.out.println("Input an equation to graph");
            str = scn.nextLine();
        }
    }
    private static int graphPoint(String func, char[][] graph, int i, int xAxisOffset, int yAxisOffset) {
        //Graphing out
        String temp = func.replaceAll("x", "(" + (i - xAxisOffset) + ")");
        long res = Math.round(Calculator.compute(temp));
        if (Math.abs(res) >= yAxisOffset) return -1;
        graph[(int) (yAxisOffset - res)][i] = '*';
        return (int) (yAxisOffset - res);
    }
    public static void graphFunction(String func) {
        final int dimensionX = 100, dimensionY = 100;
        final int xAxisOffset = dimensionX / 2;
        final int yAxisOffset = dimensionY / 2;
        //Rows = Y, Columns = X
        char[][] graph = new char[dimensionY][dimensionX];
        for (int i = 0; i < dimensionY; i++) {
            for (int j = 0; j < dimensionX; j++) {
                graph[i][j] = ' ';
            }
            graph[i][xAxisOffset] = '|';
        }
        graph[0][xAxisOffset] = '^';
        graph[0][xAxisOffset-2] = 'y';
        boolean isFirst = true;
        int prevIndex = graphPoint(func, graph, 0, xAxisOffset, yAxisOffset);
        for (int i = 1; i < dimensionX; i++) {
            graph[yAxisOffset][i] = '-';
            //Graphing out
            int index = graphPoint(func, graph, i, xAxisOffset, yAxisOffset);
            int max = Math.max(prevIndex, index);
            if (index == -1) continue;
            if (0 > Math.min(prevIndex, index) && isFirst) {
                prevIndex = index;
                continue;
            }
            isFirst = false;
            int ifShouldMinus = prevIndex > index ? 0 : 1;
            for (int j = max - 1; j >
                    Math.max(0, Math.min(prevIndex, index)); j--) {
                graph[j][i - ifShouldMinus] = '*';
            }
            prevIndex = index;
        }

        for (int i = 0; i < dimensionY; i++) {
            for (int j = 0; j < dimensionX; j++) {
                System.out.print(graph[i][j]);
            }
            if (yAxisOffset == i) System.out.print("> x");
            System.out.println();
        }


    }
}
