Programming Assignment 8:  Traveling Salesperson Problem


/******************************************************************************
 *  Approximate number of hours to complete this assignment
 ******************************************************************************/

Number of hours: 4

/******************************************************************************
 *   Explain how you implemented the nearest insertion heuristic.
 ******************************************************************************/

I loop through all the nodes, and create another local variable 'target' to
store the current nearest node (before finishing looping) if the distance from
that node to the point is less than the previous low. After finding that node,
I insert a node (made based on the given point) by setting its next to target next
and new target next to it.

/******************************************************************************
 *  Explain how you implemented the smallest insertion heuristic. Describe
 *  only the differences between this heuristic and the nearest insertion one.
 ******************************************************************************/

I loop through all the nodes, and create another local variable 'target' to
store the current smallest increase in distance node (before finishing looping)
if added distance from that node to is less than the previous low. The actual
implementation is adding two sides of a triangle and minus the third side. After
finding that node, I insert a node (made based on the given point) by setting
its next to target next and new target next to it.

/******************************************************************************
 *  Explain the advantage of using a linked list instead of an array.
 ******************************************************************************/

The length of an array cannot be modified, and insertion of one point would need
all points after it to move. Whereas a linked list guarantees that the insertion
of a node only involves the two nodes next to it.

/******************************************************************************
 *  Explain what is the advantage of using a *circular* linked list instead
 *  of a null-terminated linked list.
 ******************************************************************************/

In this case, a circularly linked list guarantees that the route is closed (instead
of a one way street). Also, we only need one instance variable start instead of
using another instance variable 'end' or 'last'.

/******************************************************************************
 *  In the table below, fill in the lengths that are computed by the two
 *  heuristics (nearest insertion and smallest insertion).
 ******************************************************************************/

data file      nearest insertion     smallest insertion
-----------------------------------------------------
tsp10.txt         1566.1363             1655.7462
tsp100.txt        7389.9297             4887.2190
tsp1000.txt       27868.7106            17265.6282
usa13509.txt      77449.9794            45074.7769

/******************************************************************************
 *  Do two timing analyses. Estimate the running time (in seconds)
 *  of each heuristic as a function of n, using expressions of the
 *  form: a * n^b, where b is an integer.
 *
 *  Explain how you determined each of your answers. You must include
 *  your experimental data.
 *
 *  To get your data points, run the two heuristics for n = 1,000,
 *  and repeatedly double n until the execution time exceeds 60
 *  seconds.
 *
 *  You may use TSPTimer to help do this, as per the checklist.
 *  If you do so, execute it with the -Xint option. This turns off
 *  various compiler optimizations, which helps normalize and
 *  stabilize the timing data that you collect.
 *
 *  If n = 1,000 takes over 60 seconds, your code is too slow.
 *
 *  Use the table below to provide your data for n = 1000, 2000
 *  etc.
 *
 ******************************************************************************/

n               nearest time           smallest time
------------------------------------------------------------
1000               0.024                   0.063
2000               0.091                   0.249
4000               0.371                   1.022
8000               1.504                   4.072
16000              6.188                   16.381
32000              24.474                  65.504
estimated time     2.390E-8 * n^2          6.397E-8 * n^2

As n doubles, time quadruples, suggesting quadratic time. Then plugging n back in
and I get the 'a' values for nearest and smallest time.

/******************************************************************************
 *  If you implemented your own heuristic, please describe here how it differs
 *  from the assignments' heuristics, and why you think it will perform better.
 ******************************************************************************/

[ if you made a Leaderboard submission, you may copy your answer here ]



/******************************************************************************
 *  If you implemented your own heuristic, please provide the lengths of
 *  these heuristics for the following two input files.
 ******************************************************************************/

[ if you made a Leaderboard submission, you may copy your answer here ]

- distance on tsp1000.txt:
- distance on usa13509.txt:



/******************************************************************************
 *  Did you encounter any serious problems? If so, please describe.
 ******************************************************************************/

No.




/******************************************************************************
 *  Write any other comments here.
 ******************************************************************************/

NA
