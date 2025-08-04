//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        EmployeeOnboardingSystem empSystem=new EmployeeOnboardingSystem();
        empSystem.EmployeeOnboarding();

        System.out.println();
        System.out.println("--- Prime Employee Codes ---");
        int n=0;
        for(int i=2;i<=50;i++)
        {
            boolean isPrime=true;
            for(int j=2;j<i;j++)
            {
                if(i%j==0)
                {
                   isPrime=false;
                   break;
                }
            }
            if(!isPrime)
                continue;
            System.out.print(i + " ");
        }
        System.out.println();

        System.out.println();
        System.out.println("--- Badge Pattern ---");
        for(int i = 1; i<=5;i++)
        {
            for(int j=1;j<=i;j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println();
        float monthlyCTC = 58000.50f;
        int monthlyCTCInt = (int)monthlyCTC;
        System.out.println("Monthly CTC(float):" +monthlyCTC);
        System.out.println("Monthly CTC(int):" +monthlyCTCInt);

        int annualCTC= monthlyCTCInt*12;
        annualCTC+=10000;
        System.out.println("Annual CTC (after bonus) :" +annualCTC);

        }
    }