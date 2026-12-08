<img width="562" height="634" alt="capstone drawio" src="https://github.com/user-attachments/assets/736cf190-9f0e-4ed4-a363-c8137f869638" />

Java's PriorityQueue collection is useful for this problem because it can sort an class (like Patient) by their severity level.
To do this, I need to create my own Comparator function to compare the patient's severity level, if both patients' severity levels are the same, we then compare their arrivalTimes.
However, Java's PriorityQueue cannot automatically reorder the queue so I needed an ArrayList to check the patients by the aging rule. 
If a patient passes the aging rule, they will be added to the ArrayList, and inserted back to the queue with aged properties

For my Big-O expectations:
+ addPatients(): O(log n) -- upheap
+ treatNextPatient(): O(log n) -- downheap
+ agingRule(): O(n) to scan all waiting patients from the queue, plus O(n log n) to remove and re-insert any aged patient into the queue
