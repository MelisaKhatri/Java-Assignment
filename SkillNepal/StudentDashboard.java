package SkillNepal;

public class StudentDashboard {

    public void checkEnrollment( String learnerId, String subjectCode, EligibilityRule rule) {

        System.out.println("Verifying enrollment for " + learnerId + " in " + subjectCode + "...");

        try {
            if (rule.isEligible( learnerId, subjectCode)) {

                System.out.println(
                        "Enrollment verified successfully.");
            }

        }
        catch (EnrollmentDeniedException e) {

            System.out.println( "Access denied: " + e.getMessage() + ". Please visit the administration office.");

        }
        finally {

            System.out.println("Verification completed for " + learnerId + ".");

            System.out.println();
        }
    }

    public static void main(String[] args) {

        EligibilityRule rule = (learnerId, subjectCode) -> {

            if (learnerId.equals("LEARN999")) {

                throw new EnrollmentDeniedException( "Account temporarily blocked due to pending payments.");
            }

            if (subjectCode.equals("JAVA101") && !learnerId.startsWith("LEARN")) {

                throw new EnrollmentDeniedException( "Learner ID must begin with 'LEARN'.");
            }

            if (learnerId.startsWith("LEARN")&& subjectCode.equals("JAVA101")) {

                return true;
            }

            return false;
        };

        StudentDashboard dashboard = new StudentDashboard();

        dashboard.checkEnrollment("LEARN123", "JAVA101", rule);

        dashboard.checkEnrollment("LEARN999", "PYTHON202", rule);

        dashboard.checkEnrollment( "USER001", "JAVA101", rule);
    }
}