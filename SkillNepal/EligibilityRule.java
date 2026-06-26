package SkillNepal;

@FunctionalInterface
public interface EligibilityRule 
{
    public boolean isEligible(String studentId, String courseId) throws EnrollmentDeniedException;
}
class EnrollmentDeniedException extends Exception
{
   public EnrollmentDeniedException(String message)
   {
    super(message);
   }
}