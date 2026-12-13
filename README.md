# Rank-Match-Java-Game

The purpose of this repository is to store the game Rank Match. 

The game can be played by 1-4 players. The game uses a standard shuffled deck of playing cards and the object is to predict how many cards are required to be dealt from the top of the deck before a selected number of cards of a nominated rank are found. The nominated rank and the number of cards to be found (2-4) are selected before the game begins. As each card is dealt, the rank of that card is compared against the nominated rank. If a match is found, the count for that rank is incremented. The game ends once the count reaches the selected value and the players score is calculated as the difference between the prediction and the number of cards dealt, divided by the number of matching cards. The winner is that who has the highest amount of points by the end of the game.

# What is each Java file for?

Each Java file in the repository (except for "CardTest.java" and "RankMatchTest.java") provides key functionality to the game. The aforementioned test files are not used in the main program, but are there to test the functionality of the game in a safe environment. Further information about "RankMatchTest.java" can be found in the setup instructions.

# How to setup the game

Step zero: Download any IDE from the internet that supports Java applications (for example, IntelliJ IDEA).

Step one: Download the repository and open it inside the IDE you downloaded.

Step two: Open the "RankMatch.java" file, and run it.

Enjoy the game!

Step three (optional, used to activate "RankMatchTest.java"): Follow this tutorial (https://www.jetbrains.com/help/idea/junit.html#intellij) to download JUnit for the repository. Once downloaded, run "RankMatchTest.java" to view the results of the tests. If you are not using IntelliJ IDEA to run this game, I suggest you find a tutorial elsewhere. 
