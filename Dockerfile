FROM ubuntu:latest
LABEL authors="garci"

ENTRYPOINT ["top", "-b"]