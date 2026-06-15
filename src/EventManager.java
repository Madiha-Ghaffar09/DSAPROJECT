import java.io.*;
import java.util.ArrayList;

class EventManager {

    private ArrayList<Event> events;

    public EventManager() {
        events = new ArrayList<>();
        loadEvents();
    }

    public void addEvent(Event event) {
        events.add(event);
        saveEvents();
    }

    public ArrayList<Event> getEvents() {
        return events;
    }

    private void saveEvents() {

        try {

            PrintWriter writer =
                    new PrintWriter(new FileWriter("events.txt"));

            for (Event event : events) {

                writer.println(
                        event.getTitle() + "," +
                                event.getDate() + "," +
                                event.getVenue()
                );
            }

            writer.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadEvents() {

        try {

            File file = new File("events.txt");

            if (!file.exists()) {
                return;
            }

            BufferedReader br =
                    new BufferedReader(new FileReader(file));

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length == 3) {

                    Event event = new Event(
                            data[0],
                            data[1],
                            data[2]
                    );

                    events.add(event);
                }
            }

            br.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
