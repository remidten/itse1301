#Remi Teniente
#The Purpose of this code is to extract the count of uppercase words
textfile= open('text.txt','r')
infile = textfile.read()
words = infile.split()
myw = len(words)
period = infile.count('.')
periods = period - 1
print('average words per sentence is:',myw/periods)
count=0
for letter in infile:
    if letter.isupper():
        count+=1
print(f'UpperCase amount is {count}')

