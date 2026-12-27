public abstract class AIModel
{   
    //Adding four attributes
    private String modelName;
    private double price;
    private long parameterCount;
    private final int contextWindow = 64000;
    //creating a construtor
    public AIModel (String modelName, double price, long parameterCount)
    {
        this.modelName = modelName;
        this.price= price;
        this.parameterCount = parameterCount;
    }
    //getter methods for the attributes
    public String getModelName()
    {
        return modelName;
    }
    public double getPrice()
    {
        return price;
    }
    public long getParameterCount()
    {
        return parameterCount;
    }
    public int getContextWindow()
    {
        return contextWindow;
    }
    //abstract display
    public abstract String display();
    protected int calculateTotalToken(String promptText)
    {
        int inputTokens = promptText.length() * 5;
        int outputTokens = inputTokens * 2;
        int totalTokens = inputTokens + outputTokens;
        if (totalTokens > contextWindow)
        {
            System.out.println("Context limit exceeded (" + totalTokens + ">" + contextWindow);
        }
        return totalTokens;
    }
}
