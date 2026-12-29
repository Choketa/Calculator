package math.functions;

import main.Calculator;
import math.TrigUtils;

public class TrigFunctions extends MathFunction {
    private static TrigFunctions instance;

    public static TrigFunctions getInstance() {
        if (instance == null)
            instance = new TrigFunctions();
        return instance;
    }

    protected TrigFunctions() {
        this.functions = new String[]{
                "sin",
                "cos",
                "tan",
                "cot",
                "csc",
                "sec"
        };
        this.bracket = new char[]{'(', ')'};
    }

    @Override
    public String getFunction(String str, int i) {
        if (i >= str.length() - 5 || i < 0) return "";
        char c = str.charAt(i);
        if (c == 'a') {
            String trig = getFunction(str.substring(i + 1), i + 1);
            return trig.isEmpty() ? "" : "a" + trig;
        }
        String subStr = str.substring(i, i+3);
        for (String trig : functions) {
            if (subStr.equals(trig))
                return trig;
        }
        return "";
    }

    @Override
    public int isFunction(String str, int i) {
        String trig = getFunction(str, i);
        return trig.isEmpty() ? -1 : (trig.charAt(0) == 'a' ? 5 : 4);
    }

    @Override
    public double[] calcFunction(String str) {
        Object[] arr = computeTheInside(str);
        int startIndex = (int)arr[2], endIndex = (int)arr[3];
        double res = (double)arr[1];
        arr[1] = TrigUtils.cleanTrig(switch ((String)arr[0]) {
            case "cos" -> Math.cos(res);
            case "sin" -> Math.sin(res);
            case "tan" -> Math.tan(res);
            case "csc" -> 1/Math.sin(res);
            case "sec" -> 1/Math.cos(res);
            case "cot" -> 1/Math.tan(res);
            case "atan" -> Math.atan(res);
            case "acos" -> Math.acos(res);
            case "asin" -> Math.asin(res);
            default -> NUNO;
        });
        return new double[]{(double)arr[1], startIndex, endIndex};
    }
}
