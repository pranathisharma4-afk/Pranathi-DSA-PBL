import java.util.*;

class JobPortal
{
    static ArrayList<String> jobs = new ArrayList<>();
    static ArrayList<String> appliedJobs = new ArrayList<>();

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        jobs.add("Software Developer");
        jobs.add("Web Designer");
        jobs.add("Data Analyst");
        jobs.add("Java Developer");

        int choice;

        do
        {
            System.out.println("\n==== ONLINE JOB APPLICATION PORTAL ====");
            System.out.println("1. View Available Jobs");
            System.out.println("2. Apply for Job");
            System.out.println("3. View Applied Jobs");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch(choice)
            {
                case 1:
                    System.out.println("\nAvailable Jobs:");
                    for(int i=0;i<jobs.size();i++)
                    {
                        System.out.println((i+1) + ". " + jobs.get(i));
                    }
                    break;

                case 2:
                    System.out.println("\nSelect Job Number to Apply:");
                    for(int i=0;i<jobs.size();i++)
                    {
                        System.out.println((i+1) + ". " + jobs.get(i));
                    }

                    int jobChoice = sc.nextInt();

                    if(jobChoice>0 && jobChoice<=jobs.size())
                    {
                        String selectedJob = jobs.get(jobChoice-1);
                        appliedJobs.add(selectedJob);
                        System.out.println("Successfully applied for: " + selectedJob);
                    }
                    else
                    {
                        System.out.println("Invalid choice!");
                    }
                    break;

                case 3:
                    System.out.println("\nApplied Jobs:");
                    if(appliedJobs.isEmpty())
                    {
                        System.out.println("No jobs applied yet.");
                    }
                    else
                    {
                        for(String job : appliedJobs)
                        {
                            System.out.println(job);
                        }
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using Job Portal!");
                    break;

                default:
                    System.out.println("Invalid option!");
            }

        } while(choice!=4);

        sc.close();
    }
}