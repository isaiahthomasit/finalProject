JAVAC = javac
JAVA = java

SOURCES = Grammys.java AwardsCeremony.java AwardCategory.java Nominee.java

all:
	$(JAVAC) $(SOURCES)

run: all
	$(JAVA) Grammys

clean:
	rm -f *.class
