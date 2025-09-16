/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package modul3;

/**
 *
 * @author inicl
 */
interface Sports {
    public void SetHomeTeam(String name);
    public void setVisitingTeam(String name);
}

interface Football extends Sports{
    public void homeTeamScored(int points);
    public void visitingGoalScored(int points);
    public void endOfQuarter(int quarter);
}

interface Hockey extends Sports{
    public void homeTeamScored();
    public void visitingGoalScored();
    public void endOfPeriod(int period);
    public void overTimePeriod(int ot);
}

interface Event{
    public void organize();
}