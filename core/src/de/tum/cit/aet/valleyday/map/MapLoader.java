package de.tum.cit.aet.valleyday.map;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.*;

/**
 * This is a utility class for loading and parsing map files
 * It takes as a parameter .properties files, as FileHandle(type) object
 * It expects a general format of "x,y = type" perline, ignoring comments
 * starting
 * "#" and ignoring whitespaces
 */
public class MapLoader {

    //declared private constructor to prevent instantiation of this class since it is a utility class
    private MapLoader() {

    }

    /**
     * Parses a .properties map file into a Map of Coordinates and entity types.
     *
     * @param file The libGDX FileHandle pointing to the map file.
     * @return A Map containing Coordinates as keys and Integer types as values.
     * @throws IOException           If the file cannot be read.
     * @throws NumberFormatException If the coordinates or types are not valid
     *                               integers.
     */
    public static Map<Coordinate, Integer> mapLoader(FileHandle file) throws IOException {

        Map<Coordinate, Integer> farmMap = new HashMap<>();

        //reading the entire file as a string. 
        String content = file.readString();
        
        //splitting the string into an array of lines, with each line in the format "x,y = type"
        String[] allLines = content.split("[\n; ]");

        int i = 0;
        while (i < allLines.length) {
            String currentLine = allLines[i].trim();

            //skips "#" and empty lines
            if (currentLine.startsWith("#") || currentLine.isEmpty()) {
                i++;
                continue;
            }
            // check null or empty spaces
            try {

                // Splits the line into two parts: the coordinate string (key) and the entity type (value).
                // Example: "5,6=1" becomes ["5,6", "1"]

                String[] keyValuePair = currentLine.split("=");

                // validate format for example 0,0=0
                if (keyValuePair.length != 2) {
                    i++;
                    continue;
                }
                
                // Splits the key into two parts: Coordinates(X,Y)
                // Example: "5,6" becomes x = 5 and y = 6 
                String[] coordinateSplit = keyValuePair[0].split(",");

                // validate format for eg 2,3
                if (coordinateSplit.length != 2) {
                    i++;
                    continue;
                }
                
                // Creates a new Coordinate object from the parsed X and Y strings.
                // Integer.parseInt converts the text "5" into the actual number 5.
                Coordinate coordinate = new Coordinate(Integer.parseInt(coordinateSplit[0]),
                        Integer.parseInt(coordinateSplit[1]));

                farmMap.put(coordinate, Integer.parseInt(keyValuePair[1]));
            } catch (NumberFormatException e) {

                //System.err.println("Skipping invalid line: " + currentLine);
                Gdx.app.error("MapLoader", "Skipping invalid line : " + currentLine);
            }
            i++;
        }
        return farmMap;
    }

}
