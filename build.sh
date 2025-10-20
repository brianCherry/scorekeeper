mvn clean install --settings  ~/.m2/golfsettings.xml
docker build -t scorecard --build-arg JARFILE=scorekeeper.jar .
