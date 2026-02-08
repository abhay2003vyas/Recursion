import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import javax.script.ScriptException;

 class Rp14{
    public static void main(String[] args) {
        String expression = "((2-1)-1)";
        
        // Create a ScriptEngineManager instance
        ScriptEngineManager manager = new ScriptEngineManager();
        
        // Get the JavaScript engine
        ScriptEngine engine = manager.getEngineByName("JavaScript");
        
        try {
            // Evaluate the expression
            Object result = engine.eval(expression);
            System.out.println("Result: " + result); // Output: 0
        } catch (ScriptException e) {
            System.err.println("Error evaluating expression: " + e.getMessage());
        }
    }
}
