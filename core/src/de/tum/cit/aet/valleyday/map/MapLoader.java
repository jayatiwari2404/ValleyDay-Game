package de.tum.cit.aet.valleyday.map;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;

/**
 * This is a utility class for loading and parsing map files
 * bridge between external level design files and the internal 
 * GameMap coordinate system.
 * PARSING SPECIFICATIONS:
 * It takes as a parameter .properties files, as FileHandle(type) object
 * It expects a general format of "x,y = type" perline, ignoring comments
 * starting
 * Delimiters: Supports newline, semicolon, and spaces for line separation.
 * Comments: Lines beginning with '#' are treated as metadata and ignored.
 * ignoring whitespaces
 * Implements robust error catching to prevent a single bad line 
 * from crashing the entire level loading process.
 */
public class MapLoader {

    /**
     * declared private constructor to prevent instantiation
     * of this class since it is a utility class
     * 
    */
    private MapLoader() {

    }

    /**
     * Parses a .properties map file into a Map of Coordinates and entity types.
     *
     * @param file The libGDX FileHandle pointing to the map file.
     * @return A Map containing Coordinates as keys and Integer types as values.
     * @throws IOException           If the file cannot be read.
     * @throws NumberFormatException If the coordinates or types are not valid integers.
     * 
     */
    public static Map<Coordinate, Integer> mapLoader(FileHandle file) throws IOException {

        //// Initialize the result map which will hold the successfully parsed tiles
        Map<Coordinate, Integer> farmMap = new HashMap<>();

        /**
         * FILE EXTRACTION:
         * We extract the entire properties file into a single String.
         * This is efficient for the small-to-medium map sizes used in the gameMap.
         */
        //reading the entire file as a string. 
        String content = file.readString();
        

        /**
         * LINE SPLITTING:
         * Split the content based on a regular expression that targets newlines, 
         * semicolons, or whitespace to isolate individual tile definitions and support 
         * map files with slightly different format.
         */
        //splitting the string into an array of lines, with each line in the format "x,y = type"
        String[] allLines = content.split("[\n; ]");

        /**
         * PARSING LOOP:
         * Iterate through the raw string segments to validate(try-catch) and extract(more split) data.
         */
        int i = 0;
        while (i < allLines.length) {
            String currentLine = allLines[i].trim();

            //skips "#" and empty lines
            //
            if (currentLine.startsWith("#") || currentLine.isEmpty()) {
                i++;
                continue;
            }
            // check null or empty spaces (validation)
            try {

                /**
                 * KEY-VALUE SEPARATION:
                 * Isolates the Coordinate string (key) from the TileType ID (value).
                 * Expected result from "x,y=type": ["x,y", "type"]
                */
                // Splits the line into two parts: the coordinate string (key) and the entity type (value).
                // Example: "5,6=1" becomes ["5,6", "1"]

                String[] keyValuePair = currentLine.split("=");

                // validate format for example 0,0=0
                // ensure exactly one '=' sign exists per line
                if (keyValuePair.length != 2) {
                    i++;
                    continue;
                }
                


                /**
                 * COORDINATE EXTRACTION:
                 * Decouples the horizontal (X) and vertical (Y) components.
                 * Expected result from "x,y": ["x", "y"]
                 */
                // Splits the key into two parts: Coordinates(X,Y)
                // Example: "5,6" becomes x = 5 and y = 6 
                String[] coordinateSplit = keyValuePair[0].split(",");

                // validate format for eg 2,3
                // ensure exactly one ',' exists per line, only x and y
                if (coordinateSplit.length != 2) {
                    i++;
                    continue;
                }
                

                
                /** 
                 * Creates a new Coordinate object from the parsed X and Y strings.
                 * Integer.parseInt converts the text "5" into the actual number 5.
                 * 
                */
                Coordinate coordinate = new Coordinate(Integer.parseInt(coordinateSplit[0]),
                        Integer.parseInt(coordinateSplit[1]));

                /**
                 * store the finished coordinate and it's corresponding TileType 
                 * value into the parsedMap 'farmMap'
                 */
                farmMap.put(coordinate, Integer.parseInt(keyValuePair[1]));
            } 
            catch (NumberFormatException e) {

                /**
                 * ERROR LOGGING:
                 * If a non-numeric character is found where a number was expected,
                 * we log the error but allow the loop to continue parsing other tiles.
                 */
                //System.err.println("Skipping invalid line: " + currentLine);
                Gdx.app.error("MapLoader", "Skipping invalid line : " + currentLine);
            }
            //// Advance to the next line
            i++;
        }
        return farmMap;
    }

}
