CFLAGS = -g -Wall

TARGET = userprog

all: $(TARGET)

$(TARGET): $(TARGET).c
	${CC} $(CFLAGS) -o $(TARGET) $(LDFLAGS) $(TARGET).c

clean:
	rm -f $(TARGET)
