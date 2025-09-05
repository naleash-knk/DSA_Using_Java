package DynamicProgramming.JobSequence;

import java.util.*;

public class JobSequence {

    static class Job {
        char id;
        int deadline;
        int profit;

        Job(char id, int deadline, int profit) {
            this.id = id;
            this.deadline = deadline;
            this.profit = profit;
        }
    }

    public static void jobSequencing(Job[] jobs) {
        Arrays.sort(jobs, (a, b) -> b.profit - a.profit);

        int maxDeadline = 0;
        
        for (Job job : jobs) {
            maxDeadline = Math.max(maxDeadline, job.deadline);
        }

        char[] result = new char[maxDeadline];
        boolean[] slots = new boolean[maxDeadline];
        Arrays.fill(slots, false);

        for (int i = 0; i < jobs.length; i++) {
            int init = Math.min(maxDeadline - 1, jobs[i].deadline - 1);
            for (int j = init; j >= 0; j--) {
                if (!slots[j]) {
                    result[j] = jobs[i].id;
                    slots[j] = true;
                    break;
                }
            }
        }

        System.out.println("Job Sequence: ");
        for (int i = 0; i < maxDeadline; i++) {
            if (slots[i]) {
                System.out.print(result[i] + " ");
            }
        }
    }

    public static void main(String[] args) {
        Job[] jobs = {
            new Job('a', 2, 20),
            new Job('b', 2, 15),
            new Job('c', 1, 10),
            new Job('d', 3, 5),
            new Job('e', 3, 1),
        };

        jobSequencing(jobs);
    }
}
