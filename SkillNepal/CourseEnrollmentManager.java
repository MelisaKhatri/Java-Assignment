package SkillNepal;

public class CourseEnrollmentManager {

    public static void processEnrollment( String learnerId, String subjectCode, EligibilityRule rule) {

        System.out.println("Processing enrollment for " + learnerId + " into " + subjectCode + "...");

        try {
            if (rule.isEligible(learnerId, subjectCode)) {

                System.out.println( "Registration completed for " + learnerId + " in " + subjectCode + ".");
            }

        }
        catch (EnrollmentDeniedException e) {

            System.out.println( "Registration unsuccessful for " + learnerId + ": " + e.getMessage());
        }

        System.out.println();
    }

    public static void main(String[] args) {

        EligibilityRule rule = (learnerId, subjectCode) -> {

            if (learnerId.equals("LEARN999")) {

                throw new EnrollmentDeniedException( "Account temporarily blocked due to pending payments.");
            }

            if (subjectCode.equals("JAVA101") && !learnerId.startsWith("LEARN")) {

                throw new EnrollmentDeniedException( "Learner ID must begin with 'LEARN'.");
            }

            if (learnerId.startsWith("LEARN") && subjectCode.equals("JAVA101")) {

                return true;
            }

            return false;
        };

        processEnrollment("LEARN123", "JAVA101", rule);

        processEnrollment("LEARN999", "PYTHON202", rule);

        processEnrollment("USER001", "JAVA101", rule);

        processEnrollment("LEARN123", "PYTHON202", rule);
    }
}