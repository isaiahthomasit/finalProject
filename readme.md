# menu()
```
menu():
  initialize userChoice to -1

  while userChoice != 0:
    print "🏆 Welcome to the Grammys!"
    print "0) Exit"
    print "1) Create New Grammys
    print "2) View past Grammys

    prompt user to enter 0-2 and store in userChoice

    if userChoice is 1:
      createNewGrammys()

    else if userChoice is 2:
      viewPastGrammys()

    else if userChoice is 0:
      saveGrammys()
      exit menu

    else:
      print "Invalid! Please enter 0-2!
end
```
# createNewGrammys()
```
createNewGrammys():
  prompt user to enter a year
  get year

  if year is invalid:
    print error message
    return
  end if

  create new AwardsCeremony object
  add ceremony to pastGrammys

  call saveCeremonies()

  print confirmation message

  call ceremony menu
end
```
# viewPastGrammys()
```
viewPastGrammys():
  if pastGrammys is empty:
    display "No past Grammys found"
    return
  end if

  display all saved ceremonies

  prompt user to select a ceremony
  get selection

  if selection is valid:
    open selected ceremony

  else
    print error message

  end if
end
```
# saveCeremonies()
```
saveCeremonies():
  open save file
  for each ceremony in pastGrammys
    write ceremony info into the file
  end for

  close save file
end
```
# loadCeremonies()
```
loadCeremonies():
  check if save file exists

  if file does not exist
    return
  end if

  open save file

  while there is ceremony info to read
    read ceremony information
    create AwardsCeremony object
    restore its saved information
    add ceremony to pastGrammys
  end while

  close save file
```
