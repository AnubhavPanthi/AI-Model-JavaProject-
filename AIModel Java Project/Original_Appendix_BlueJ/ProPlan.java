/**
 * Write a description of class ProPlan here.
 * This is the second sub-class of the parent class i.e. AIModel.
 * It makes use of its parent class attributes and a new attribute that lets it control team member slots.
 * This class showcases a Pro Plan the user can upgrade to, which provides premium features like Teams and unlimited prompt usage.
 * It also shares some of its features with Personal Plan like the token system.
 * @author (Anubhav Panthi)
 * @version (3/9/2026)
 */
public class ProPlan extends AIModel
{
    //initialization of attribute
    private int teamMemberSlots;
    //constructor class
    public ProPlan(String modelName, double price, long parameterCount, int teamMemberSlots)
    {
        //to call the constructors from the parent class
        super(modelName, price, parameterCount);
        //initialization
        this.teamMemberSlots = teamMemberSlots;
    }
    public int getTeamMemberSlots()
    {
        return teamMemberSlots;
    }
    //a method to add a team member to the slot
    public String addMember(String memberName)
    {
        if (teamMemberSlots > 0)
        {
            teamMemberSlots--;
            return memberName + " has been added to the team." +
                   "\nRemaining slots :- " + teamMemberSlots;
        }
        else
        {
            return "The team is full as no team slots are open.";
        }
    }
    //to remove a team member from the team
    public String removeMember(String memberName)
    {
        teamMemberSlots++;
        return memberName + " has been removed from the team." +
               "\nAvailable Slots :- " + teamMemberSlots;
    }
    public String promptUsage(String promptText)
    {
        try
        {
            int consumedTokens = calculateTotalToken(promptText);
            return "Prompt Executed Successfully. \nPrompt: " + promptText +
                   "\nTokens Used: " + consumedTokens +
                   "\nNo tokens have been deducted";
        }
        catch(IllegalArgumentException e)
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
               "\nAvailable Team Slots: " + teamMemberSlots;
    }
}
