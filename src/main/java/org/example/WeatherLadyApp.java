package org.example;

import org.example.dao.LocationDAO;
import org.example.entity.Location;
import org.example.service.WeatherService;

import java.util.List;
import java.util.Scanner;

public class WeatherLadyApp
{
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        WeatherService weatherService = new WeatherService();

        while (true){
            System.out.println("\n --- MENU ---");
            System.out.println("1. Shto nje qytet");
            System.out.println("2. Shiko mesataren e temperatures per qytet");
            System.out.println("3. Exit");
            System.out.println("4. Importo te dhena moti nga CSV");
            System.out.println("5. Shfaq lokacionet.");

            System.out.println("Zgjedhja e user-it: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch(choice) {
                case 1:
                    System.out.println("Emri i qytetit: ");
                    String city = scanner.nextLine();
                    System.out.println("Emri i shtetit: ");
                    String country = scanner.nextLine();
                    System.out.println("Rajoni: ");
                    String region = scanner.nextLine();

                    //Koordinatat per tirane, por do i zvd me vone
                    Location location = new Location(city, region, country, 41.2, 19.6);
                    new LocationDAO().saveLocation(location);
                    System.out.println("Qyteti u shtua me sukses");
                    break;

                case 2:
                    System.out.println("Emri i qytetit: ");
                    city = scanner.nextLine();
                    System.out.println("Emri i shtetit: " );
                    country = scanner.nextLine();
                    double avgTemp = weatherService.calculateAverageTemperature(city, country);
                    if (Double.isNaN(avgTemp)) {
                        System.out.println("Nuk u gjetën të dhëna për këtë qytet.");
                    } else {
                        System.out.printf("Mesatarja e temperaturës për %s, %s: %.2f°C%n", city, country, avgTemp);
                    }
                    break;
                case 3:
                    System.out.println("Programi u mbyll.");
                    return;
                case 4:
//                    String csvPath = "C:\\Users\\Erik\\Desktop\\SDA Course\\Week_15 16-17.08.25\\Practical Project 1\\csvFile.csv";
//                    weatherService.importWeatherDataFromCSV(csvPath);
//                    break;

                    System.out.println("Shkruaj path-in e plote te CSV file: ");
                    String csvPath = scanner.nextLine();
                    weatherService.importWeatherDataFromCSV(csvPath);
                    break;
                case 5:
//                    new LocationDAO().printLocations();  versioni im
                    //Versioni i Athines
                    List<Location> allLocations = new LocationDAO().getAllLocations();
                    if (allLocations.isEmpty()) {
                        System.out.println("Nuk ka vendndodhje ne databaze");
                    } else {
                        System.out.println("----Lista e vendndodhjeve----");
                        for (Location loc : allLocations) {
                            System.out.printf("Qyteti: %s | Shteti: %s | Rajoni: %s | Lat: %.2f | Lon: %.2f%n",
                                    loc.getCity(), loc.getCountry(), loc.getRegion(), loc.getLatitude(), loc. getLongitude());
                        }
                    }
                    break;
                default:
                    System.out.println("Nje choice e pavlefshme!");
            }
        }
    }
}
