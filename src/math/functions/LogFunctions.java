package math.functions;


public class LogFunctions extends MathFunction{
    private static LogFunctions instance;

    public static LogFunctions getInstance() {
        if (instance == null)
            instance = new LogFunctions();
        return instance;
    }
    protected LogFunctions() {
        this.functions = new String[]{"log", "ln"};
        this.bracket = new char[]{'(', ')'};
    }
    @Override
    public String getFunction(String str, int i) {
        if (i >= str.length() - 4 || i < 0) return "";
        String subStr = str.substring(i, i+3);
        for (String log : functions) {
            if (subStr.startsWith(log)) return log;
        }
        return "";
    }

    @Override
    public int isFunction(String str, int i) {
        String log = getFunction(str, i);
        return log.isEmpty() ? -1 : (log.charAt(1) == 'n' ? 3 : 4);
    }

    @Override
    public double[] calcFunction(String str) {
        Object[] arr = computeTheInside(str);
        int startIndex = (int)arr[2], endIndex = (int)arr[3];
        double res = (double)arr[1];
        arr[1] = switch ((String)arr[0]) {
            case "log" -> Math.log(res);
            case "ln" -> Math.log(res)/Math.log(Math.E);
            default -> NUNO;
        };
        return new double[]{(double)arr[1], startIndex, endIndex};
    }
}
