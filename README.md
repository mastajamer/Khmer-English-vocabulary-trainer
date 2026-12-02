Khmer-English vocabulary trainer is a game where people can learn Khmer words from an interactive learning terminal. 

Let me walk you through the game flow: 
Initially we will see the categories show up for you to select we have 1) All 2) phrases 3) food 4) animals.
Once user select a specific categories the program will ask a question to choose how many questions? then ask for the mode to be entered.
For the mode there are 2 -> multiple choices/ typing (every input that ask user to enter has exception handling).
We give user 3 lives. for every correct answer, the score is being added and we as well have streak to make the game interactive to the players.
for the point that is added will be increase by 2 meaning the first correct answer add 12 points and will continue to go up by 2 every right answer until users reach 5 streaks. 
The game will no longer add additional 2 points (20 points max) meaning if the user keep answering right the user will still get 20 points after the 5th streaks.
If the answer is wrong the streak return to 0 and the user lose 1 lives and the word that is wrong will appear on the questions asked again but not right after the question is answered wrong.
Moreover, if the user keep answer any specific questions wrong the game will record it and will keep showing it until the user answer it right then it will decrease the chance of that specific questions being asked. 
Alongside from that the wrong answer is being recorded to show user later on what they missed and how many time did they get it wrong.
After the game end the user will see the point they get and the program will ask them to fill out their name to be added to the leaderboard (to save in hard-disk, no API usage) meaning it is save on the user's computer only, it will not appear on another person computer.

**there is still something i want to clarify for the leaderboard part if any user get the same score then the leaderboard will choose the first person who got that score.
We will work on this and looking to add more features if possible.**
