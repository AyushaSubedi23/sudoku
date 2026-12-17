#  Devlog
- This is my personal everyday notes on what I did and what errors I had to go through 
## Day 1 
- Nothing fancy created new project, packages and first ever sudoku push to github!!
## Day 2 
- I learned about how loop and methods works and did a lot mistakes during print which was printing outside the main 
## Day 3 
- IllegalStateException : it is a crash type which means it is not allowed or the object state doesn't allow it 
- IllegalArgumentException : It is also same crash type shich says not allowed ,but this time the value we entered
- We use throw to cause crash knowingly so that later my game doesn't die
- I learned how to use throw
- I made the fields private and exposed them through getters and a validated setter (encapsulation), so a cell can never hold an invalid value.
#
- Mistake: IntelliJ created Class.java instead of Solver.java, and I fixed it with Refactor → Rename.
  Why candidateOrder() is abstract: the base class doesn't know which order to try the numbers in, so each subclass decides.