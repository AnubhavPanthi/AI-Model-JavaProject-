/**
 * Write a description of class PersonalPlan here.
 * PersonalPlan is the first sub-class to it's parent class i.e AIModel. It is used to display the AI system's personal usage plan.
 * It showcases a promptUsage method with a monthly limit of 500 prompts, and a method to buy more prompts if the user wants to.
 * It has another attribute i.e avPrompts and it also makes use of its parent attributes.
 * It also uses a token system with a token limit of 64,000.
 * 
 * @author (Anubhav Panthi)
 * @version (3/9/2026)
 */
public class PersonalPlan extends AIModel
{   
    //intialization of attribute for monthly remaining quota
    private int avTokens;
    //constructor method with parameters 
    public PersonalPlan (String modelName, double price, long parameterCount, int avTokens)
    {
        //parent class 
        super(modelName, price, parameterCount);
        //remaining
        this.avTokens = avTokens;
    }
    //accesor/getter method for monthly quota
    public int getAvTokens()
    {
        return avTokens;
    }
    //a system that allows the user to purchase more tokens and add to the quota
    public String purchaseTokens (int tokens)
    {
        if (tokens <= 0)
        {
            //error message to display if the input is invalid
            return "User must enter a valid number of tokens to purchase or should upgrade to Pro Plan.";
        }
        else
        {
            //to add tokens to the monthly quota
            avTokens += tokens;
            //validation message
            return "Requested amount of prompts have been succesfully credited to your monthly quota.";
        }
    }
    //to use prompt
    public String promptUsage (String promptText)
    {
        try
        {
            int consumedTokens = calculateTotalToken(promptText);
            if (consumedTokens > avTokens)
            {
                return "Insufficient tokens. Please buy more. Balance: " + avTokens;
            }
            else
            {
                avTokens = avTokens - consumedTokens;
                return "Prompt Executed Successfully. \nPrompt: " + promptText +
                   "\nTokens Used: " + consumedTokens +
                   "\nRemaining Prompts: " + avTokens;
            }
        }
        catch (IllegalArgumentException e)
        {
            return e.getMessage();
        }
    }
    public String display()
    {
        return "AI Model: " + getModelName() +
               "\nPrice (per 1 lakh tokens): " + getPrice() +
               "\nParameter Count (billions): " + getParameterCount() +
               "\nContext Window: " + getContextWindow() +
               "\nAvailable Tokens: " + avTokens;
    }
}
