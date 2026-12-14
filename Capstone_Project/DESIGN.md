<img width="682" height="758" alt="Untitled Diagram drawio" src="https://github.com/user-attachments/assets/71ce7b83-31fa-4174-be38-8551b65cf5ae" />



Java's PriorityQueue collection is useful for this problem because it can sort an class (like Patient) by their severity level.
To do this, I need to create my own Comparator function to compare the patient's severity level, if both patients' severity levels are the same, we then compare their arrivalTimes.
However, Java's PriorityQueue cannot automatically reorder the queue so I needed an ArrayList to check the patients by the aging rule. 
If a patient passes the aging rule, they will be added to the ArrayList, and inserted back to the queue with aged properties
If I want to make a proper triage, I can supply the user with two extra features: finding a patient in the queue and getting all patients that are treated
Finding a patient in the queue requires me to traverse the list, which is ineffcient O(n). So, I need a HashMap that stores patients that are in the queue and get patients info instantly.
After the patient is out of the queue to be treated, there will be an ArrayList to store patients that are treated.

For my Big-O expectations:
+ addPatient(): O(log n) -- upheap
+ treatNextPatient(): O(log n) -- downheap
+ agingRule(): O(n) to scan all waiting patients from the queue, plus O(n log n) to remove and re-insert any aged patient into the queue
+ findPatient(): O(1) -- HashMap for instant info grab
+ getTreatedLog(): O(n) to get all treated patients IN the array. (used for verification or history purposes)
