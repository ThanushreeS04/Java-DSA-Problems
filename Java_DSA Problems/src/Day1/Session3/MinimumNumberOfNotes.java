package Day1.Session3;

public class MinimumNumberOfNotes
{
    static int minNotes(int amount)
    {
        int[] notes={1,2,5,10,20,50,100};
        int count=0;
        for(int i=notes.length-1; i>=0; i--)
        {
            if(notes[i]<=amount)
            {
                count+=amount/notes[i];
                amount=amount%notes[i];
                System.out.println(notes[i]+"-Total"+count);
                System.out.println("Remaining Amount:"+amount);
            }
        }
        return count;
    }
    public static void main(String[] args) 
    {
        int amount=985;
        System.out.println("The number of notes:"+minNotes(amount));
    }
}
