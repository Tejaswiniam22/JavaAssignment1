public class EmployeeOnboardingSystem {
    public void EmployeeOnboarding(){
        String ename="Tejaswini";
        int age = 22;
        String city = "Mumbai";
        float joiningPercentage = 92;
        char performanceGrade;
        final String COMPANY_NAME="HDFC Life";
        System.out.println("Welocme to " +COMPANY_NAME +"!");
        System.out.println("Employee Name:" + ename + " |" +" Employee Age:" + age +" |" + " Employee city:" + city);
        System.out.println("Employee Joining Percentage:" +joiningPercentage);


        if(joiningPercentage>90) {
            performanceGrade = 'A';
        }
        else if(joiningPercentage>75 && joiningPercentage<90)
        {
            performanceGrade = 'B';
        }
        else if(joiningPercentage>60 && joiningPercentage<74)
        {
            performanceGrade = 'C';
        }
        else
        {
            performanceGrade = 'D';
        }

        System.out.println("Performance Grade is: " +performanceGrade);
        switch(performanceGrade)
        {
            case 'A':
                System.out.println("HR Feedback : Start Performer");
                break;
            case 'B':
                System.out.println("HR Feedback : Strong Start");
                break;
            case 'C':
                System.out.println("HR Feedback : Satisfactory");
                break;
            case 'D':
                System.out.println("HR Feedback : Needs Mentorship");
                break;
        }



    }
}

