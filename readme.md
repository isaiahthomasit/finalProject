```mermaid
classDiagram
    direction TB

    class Grammys {
        -Scanner input
        -ArrayList pastGrammys
        +start()
        +menu()
        +createNewGrammys()
        +viewPastGrammys()
        +saveData()
        +loadData()
    }

    class AwardsCeremony {
        -int year
        -boolean completed
        -ArrayList categories
        +getYear()
        +isCompleted()
        +completeCeremony()
        +addCategory()
        +getCategories()
    }

    class AwardCategory {
        -String name
        -ArrayList nominees
        -boolean voted
        +getName()
        +addNominee()
        +getNominees()
        +hasVoted()
        +setVoted()
        +getWinner()
    }

    class Nominee {
        -String name
        -int votes
        +getName()
        +getVotes()
        +addVote()
    }

    Grammys --> AwardsCeremony
    AwardsCeremony --> AwardCategory
    AwardCategory --> Nominee
```
# menu()
```
menu():
  initialize choice to 0

  while choice != 3:
    print "welcome to the grammys!"
    print "your personal music awards!"
    print "1) create new grammys"
    print "2) view past grammys"
    print "3) exit"

    prompt user to select an option
    get choice

    if choice is 1:
      createNewGrammys()

    else if choice is 2:
      viewPastGrammys()

    else if choice is 3:
      saveData()
      print "thank you for using the grammys!"

    else:
      print "invalid selection. try again."
end
```
# createNewGrammys()
```
createNewGrammys():
  prompt user to enter the year for this ceremony
  get year

  create new AwardsCeremony object using year

  add ceremony to pastGrammys

  print confirmation message

  call ceremonyMenu(ceremony)
end
```
# ceremonyMenu()
```
ceremonyMenu():
  initialize choice to 0

  while choice != 6:
    print welcome message using ceremony year
    print "1) manage award categories"
    print "2) manage nominations"
    print "3) cast votes"
    print "4) view voting results"
    print "5) host awards ceremony"
    print "6) return to main menu"

    prompt user to select an option
    get choice

    if choice is 1:
      categoryMenu(ceremony)

    else if choice is 2:
      nominationMenu(ceremony)

    else if choice is 3:
      castVote(ceremony)

    else if choice is 4:
      viewResults(ceremony)

    else if choice is 5:
      hostCeremony(ceremony)

    else if choice is 6:
      print "returning to main menu..."

    else:
      print "invalid selection. try again."
end

  close save file
```
# categoryMenu()
```
categoryMenu():
  initialize choice to 0

  while choice != 4:
    print "award category management"
    print "1) add a category"
    print "2) view all categories"
    print "3) remove a category"
    print "4) return to ceremony menu"

    prompt user to select an option
    get choice

    if choice is 1:
      addCategory(ceremony)

    else if choice is 2:
      viewCategories(ceremony)

    else if choice is 3:
      removeCategory(ceremony)

    else if choice is not 4:
      print "invalid selection. try again."
end
```
# addCategory()
```
addCategory():
  clear leftover newline from previous input

  prompt user to enter category name
  get category name

  create new AwardCategory object using name

  add category to ceremony

  print confirmation message
end
```
# viewCategories()
```
viewCategories():
  get categories from ceremony

  if categories is empty:
    print "there are no award categories yet."

  else:
    print "award categories:"

    for each category in categories:
      display category number and name
    end for
  end if
end
```
# removeCategory()
```
removeCategory():
  get categories from ceremony

  if categories is empty:
    print message that there are no categories to remove

  else:
    display all categories with their numbers

    prompt user to select a category
    get choice

    if choice is valid:
      remove selected category from categories
      print confirmation message

    else:
      print "invalid category number."
    end if
  end if
end
```
# nominationMenu()
```
nominationMenu():
  initialize choice to 0

  while choice != 4:
    print "nomination management"
    print "1) add a nominee"
    print "2) view nominees"
    print "3) remove a nominee"
    print "4) return to ceremony menu"

    prompt user to select an option
    get choice

    if choice is 1:
      addNominee(ceremony)

    else if choice is 2:
      viewNominees(ceremony)

    else if choice is 3:
      removeNominee(ceremony)

    else if choice is not 4:
      print "invalid selection. try again."
end
```
# addNominee()
```
addNominee():
  get categories from ceremony

  if categories is empty:
    print "there are no award categories yet."

  else:
    display all categories with their numbers

    prompt user to select a category
    get choice

    if choice is valid:
      get selected category

      clear leftover newline from previous input

      prompt user to enter nominee name
      get nominee name

      create new Nominee object using name

      add nominee to selected category

      print confirmation message

    else:
      print "invalid category selection."
    end if
  end if
end
```
# viewNominees()
```
viewNominees():
  get categories from ceremony

  if categories is empty:
    print "there are no award categories yet."

  else:
    display all categories with their numbers

    prompt user to select a category
    get choice

    if choice is valid:
      get selected category
      get nominees from selected category

      if nominees is empty:
        print "there are no nominees in this category."

      else:
        display all nominees with their numbers
      end if

    else:
      print "invalid category selection."
    end if
  end if
end
```
# removeNominee()
```
removeNominee():
  get categories from ceremony

  if categories is empty:
    print "there are no award categories yet."

  else:
    display all categories with their numbers

    prompt user to select a category
    get choice

    if choice is valid:
      get selected category
      get nominees from selected category

      if nominees is empty:
        print "there are no nominees in this category."

      else:
        display all nominees with their numbers

        prompt user to select a nominee
        get nomineeChoice

        if nomineeChoice is valid:
          remove selected nominee from nominees
          print confirmation message

        else:
          print "invalid nominee number."
        end if
      end if

    else:
      print "invalid category selection."
    end if
  end if
end
```
# castVote()
```
castVote():
  get categories from ceremony

  if categories is empty:
    print "there are no award categories yet."

  else:
    display all categories with their numbers

    prompt user to select a category
    get choice

    if choice is valid:
      get selected category

      if category has already been voted in:
        print "you have already voted in this category."

      else:
        get nominees from selected category

        if nominees is empty:
          print "there are no nominees in this category."

        else:
          display all nominees with their numbers

          prompt user to select a nominee
          get nomineeChoice

          if nomineeChoice is valid:
            add one vote to selected nominee

            mark category as voted

            print confirmation message

          else:
            print "invalid nominee selection."
          end if
        end if
      end if

    else:
      print "invalid category selection."
    end if
  end if
end
```
# viewResults()
```
viewResults():
  get categories from ceremony

  if categories is empty:
    print "there are no award categories yet."

  else:
    display all categories with their numbers

    prompt user to select a category
    get choice

    if choice is valid:
      get selected category
      get nominees from selected category

      if nominees is empty:
        print "there are no nominees in this category."

      else:
        display each nominee and their vote count

        get winner by calling getWinner()

        display winner name
        display winner vote count
      end if

    else:
      print "invalid category selection."
    end if
  end if
end
```
# getWinner()
```
getWinner():
  if nominees list is empty:
    return null
  end if

  set first nominee as current winner

  loop through remaining nominees:

    if current nominee has more votes than current winner:
      set current nominee as new winner
    end if

  end loop

  return current winner
end
```
# hostCeremony()
```
hostCeremony():
  get categories from ceremony

  if categories is empty:
    print "there are no award categories to announce."

  else:
    display ceremony heading and year

    for each category in categories:
      get nominees from category

      if nominees is empty:
        display category name
        print that there are no nominees

      else:
        get winner using getWinner()

        if winner has zero votes:
          print that no votes were cast

        else:
          display category name
          display winner name
          display winner vote count

        end if

        check if multiple nominees have the same highest vote count

        if there is a tie:
          display all tied nominees
        end if
      end if
    end for
  end if

  mark ceremony as completed

  print thank you message
  print completion message
end
```
# viewPastGrammys()
```
viewPastGrammys():
  initialize count to 0

  print "past grammys ceremonies:"

  for each ceremony in pastGrammys:

    if ceremony is completed:
      increase count by 1

      display ceremony number and year
    end if

  end for

  if count is 0:
    print "there are no completed ceremonies yet."
  end if
end
```
# saveData()
```
saveData():
  try:
    open "grammys.dat" for object output

    write entire pastGrammys ArrayList to file

    close file

    print "grammys data saved successfully!"

  if an IOException occurs:
    print "error saving grammys data."
  end try
end
```
# loadData()
```
loadData():
  try:
    open "grammys.dat" for object input

    read saved ArrayList from file

    restore pastGrammys using saved data

    close file

    print "saved grammys data loaded successfully!"

  if file is not found:
    print "no saved grammys data found. starting fresh."

  else if an IOException occurs:
    print "error loading grammys data."

  else if a ClassNotFoundException occurs:
    print "unable to load saved grammys data."
  end try
end
```
