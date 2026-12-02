Khmer-English vocabulary trainer is a game where people can learn Khmer words from an interactive learning terminal. 

Let me walk you through the game flow: 
initially we will see the categories show up for you to select we have 1) All 2) phrases 3) food 4) animals.
once user select a specific categories the program will ask a question to choose how many questions? then ask for the mode to be entered.
for the mode is only 2 -> multiple choices/ type (every input that ask user to enter has exception handling).
we give user 3 lives. for every correct answer, the score is being added and we as well have streak to make the game interactive.
for the point that is added will be increase by 2 meaning the first correct answer added 12points and if the second correct 14points so on so forth till the user reach 5 streaks 
the game will no longer added additional 2points (22points) meaning if the user keep answering right the user will still get 20points after the 5th streaks.
if the answer is wrong the streak return to 0 and the user lose 1 lives and the word that is wrong will appear on the questions asked again. but not after the question is answered wrong 
which mean later. also if the user keep answer any specific questions wrong the game recorded it and will keep showing it till the user answer right it will decrease the chance 
of that specific questions being asked. alongside from that the wrong answer is being recorded to show user later on what they missed and how many time did they get it wrong.
after the game end the user will see the point they get and the program will ask them to fill out their name and it gonna be added to the leaderboard (hard-disk to save no api usage) 
meaning it is save on the user's computer only it will not appear on another person computer.

**there is still something i want to clarify for the leaderboard part if any user get the same score then the leaderboard will choose the first person who got that score 
we will work on this. and looking to add more features if possible.
