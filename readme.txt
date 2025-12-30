Programming Assignment 1:  Conditionals and Loops


PLEASE REMEMBER NOT TO INCLUDE YOUR NAME ANYWHERE IN THIS SUBMISSION.


/******************************************************************************
 * Approximate number of hours to complete this assignment
 ******************************************************************************/

Number of hours: 2.5



/******************************************************************************
 *  What is the relationship between the number of steps n of the random walk
 *  and the mean squared distance? By "relationship," we mean something like:
 *
 *      mean squared distance = 126 n^9
 *
 *  Briefly justify your answer based on computational experiments.
 *  Describe the experiments and list several data points.
 ******************************************************************************/

Mean sqaured distance = (approximately) n

I ran RandomWalkers with different step lengths but the same number of trials
(100), each with two trials.
java:
RandomWalkers 1 100: 1.0   1.0
RandomWalkers 10 100: 9.38   10.06
RandomWalkers 100 100: 95.04    104.38
RandomWalkers 1000 100: 945.92  836.74

the mean squared distance is almost exactly proportional to the step length, a
fact which strongly suggests a positive linear relationship. (although as I
increase the step length, the deviation from the expected value increases, but
the mean value follows the trend pretty consistently)



/******************************************************************************
 *  Did you encounter any serious problems? If so, please describe.
 ******************************************************************************/

 Checkerboard: I did not realize that we are supposed to make * and space
 alternate, so I spent a lot of time trying to figure out how to add space based
 on even/odd row.

 RGBtoCMYK: I struggled a bit with computing cyan magenta and yellow because I
 did not represent numbers as double (Integer division produces different
 results).

 RandomWalkers: my first method of using 3 Math.random() turned out to be
 effective but poorly designed, so I remodeled the entire "random" process by
 setting one "random" variable and then build my conditionals based on that
 variable.





/******************************************************************************
 *  Write any other comments here.
 ******************************************************************************/
N/A
