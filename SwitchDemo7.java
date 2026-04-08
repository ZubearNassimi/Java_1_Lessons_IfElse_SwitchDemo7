package Lessons.IfElse;

/*
	Demonstrates switch statement
	It is similar to nested if -else statement, but easier to work with
*/
public class SwitchDemo7
{
    public static void main (String args[ ])
    {
        int temperature = 68;

        switch(temperature)
        {
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
                System.out.println("It is too cold.");
                break;
            case 65:
            case 66:
            case 67:
            case 68:
            case 69:
                System.out.println("It is cool.");
                break;
            case 70:
            case 71:
            case 72:
            case 73:
            case 74:
            case 75:
                System.out.println("It is warm.");
                break;
            default:
                System.out.println("It is probably too hot.");

        }
    }
}
