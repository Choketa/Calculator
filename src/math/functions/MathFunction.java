package math.functions;

import main.Calculator;

public abstract class MathFunction {
    protected String[] functions;
    protected char[] bracket; //i.e | | or ( )
    public static final double NUNO = -69;

    public abstract String getFunction(String str, int i);
    /**
     * Returns by how many indices it should advance. -1 if it's not the function
     * Typically it's length_of_func + 1 (to include the '(')
     */
    public abstract int isFunction(String str, int i);
    /**
     *
     * @param str String
     * @return Calculates the expression inside the first appearance a specific function
     * and returns an array of 3 doubles
     * 0th index = result (69 if doesn't exist)
     * 1st index = startIndex of the function func in the str (-1 if none)
     * 2nd index = endIndex of the func in the str (the ')') (-1 if none)
     *
     */
    public abstract double[] calcFunction(String str);
    /**
     *
     * @param str String
     * @return Calculates the expression inside the first appearance a specific function
     * and returns an array of 1 String and 3 doubles
     * 0th index = function name
     * 1st index = result (69 if doesn't exist)
     * 2nd index = startIndex of the function func in the str (-1 if none)
     * 3rd index = endIndex of the func in the str (the ')') (-1 if none)
     *
     */
    protected Object[] computeTheInside(String str) {
        StringBuilder toRet = new StringBuilder();
        //sin(5+(5+6)+3) sin(5)
        int startIndex = -1, endIndex = -1;
        for (int i = 0; i < str.length() - 5; i++) {
            int jumpNum = isFunction(str, i);
            if (jumpNum == -1) continue;
            int numOfBrackets = 1;
            startIndex = i;
            i += jumpNum;
            while (i < str.length()) {
                char c = str.charAt(i);
                if (c == bracket[0]) numOfBrackets++;
                else if (c == bracket[1]) {
                    numOfBrackets--;
                    if (numOfBrackets == 0) break;
                }
                toRet.append(c);
                i++;
            }
            endIndex = i;
            break;
        }
        if (toRet.isEmpty()) return new Object[]{"", NUNO, -1, -1};
        String func = getFunction(str, startIndex);
        return new Object[]{func, Calculator.compute(toRet.toString()), startIndex, endIndex};
    }
}
