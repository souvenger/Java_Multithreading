public class VolatileEx {
    // Its t=used to solve the visiblity problem
    /*
    Flag = true
             Core 1           Core 2
     flag    Ture->False      True
Main Memory  True

if thread 1 changes flag from true to false thread-2 cant see it so its visiblity problem.
By using volatile variable we can solve this
     */

    /*
     Synchronization Problem
     Read modify write -- it cant be solved by volatile variable as read has already happend and thread will write the value
     synchronized(obj)
     {
     value++;
     }
     */
}
