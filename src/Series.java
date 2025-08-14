import org.w3c.dom.ls.LSOutput;

import java.util.ArrayList;
import java.util.Scanner;
public class Series extends SeriesModel {

    Scanner scanner = new Scanner(System.in);
    int option;
    ArrayList<SeriesModel> seriesList = new ArrayList<>();

    public void captureANewSeries() {
        SeriesModel seriesModel = new SeriesModel();
        System.out.println("Capture a new series");
        System.out.println("******************************");
        System.out.println("Enter the series id:");
        seriesId = scanner.next();
        seriesModel.setSeriesId(seriesId);
        System.out.println("Enter the series name:");
        seriesName = scanner.next();
        seriesModel.setSeriesName(seriesName);
        System.out.println("Enter the series age restrictions:");
        seriesAge = scanner.nextInt();
        seriesModel.setSeriesAge(seriesAge);
        while (seriesAge < 2 || seriesAge > 18) {
            System.out.println("You have entered a incorrect series age !!!" +
                    "Please re-enter the series age");
            seriesAge = scanner.nextInt();
            System.out.print("Enter the series age restrictions:");
            seriesAge = scanner.nextInt();
        }
        System.out.println("Enter the number of episodes for " + getSeriesName() + ":");
        seriesNumberOfEpisodes = scanner.nextInt();
        seriesList.add(seriesModel);
        System.out.print("Series successfully captured !!!");
    }

    public void searchSeries() {
        System.out.println("Enter your ID to search:");
        seriesId = scanner.next();
        for (int i = 0; i < seriesList.size(); i++) {
            SeriesModel seriesModel = seriesList.get(i);
            if (seriesModel.getSeriesId() != null && seriesModel.getSeriesId().equals(seriesId)) {
                System.out.println("SeriesID " + seriesModel.getSeriesId());
                System.out.println("Series name : " + seriesModel.getSeriesName());
                System.out.println("Series age : " + seriesModel.getSeriesAge());
            }
            else{
                System.out.println("series was not found");
            }
        }
        System.out.println("Enter (1) to launch menu or any other key to exit");
        option=scanner.nextInt();
        if(option==1){
            menu();
        }

    }

    public void updateSeries() {
        for (int i = 0; i < seriesList.size(); i++) {
            SeriesModel seriesModel = seriesList.get(i);


            System.out.println("Enter the series id: ");
            seriesId = scanner.next();
            seriesModel.setSeriesId(seriesId);

            System.out.println("Enter the series name: ");
            seriesName = scanner.next();
            seriesModel.setSeriesName(seriesName);

            System.out.println("Enter the series age: ");
            seriesAge = scanner.nextInt();
            seriesModel.setSeriesAge(seriesAge);

            System.out.println("Enter the number of episodes: ");
            seriesNumberOfEpisodes = scanner.nextInt();
            seriesModel.setSeriesNumberOfEpisodes(seriesNumberOfEpisodes);

            System.out.println("Enter (1) to launch menu or any other key to exit");
            option=scanner.nextInt();
            if(option==1){
                menu();
            }
        }
    }

    public void deleteSeries() {
        for (int i = 0; i < seriesList.size(); i++) {
            String answer;
            System.out.print("Enter the series id to delete:");
            seriesId = scanner.next();
            System.out.print("Are you series you want to delete the series from the system? (yes/no) ");
            answer = scanner.next();
            if ((answer.equals("yes"))) {
                if (seriesId.matches(seriesId)) {
                    seriesList.clear();
                }
                System.out.println("---------------------------------------------------------------------------------\n" + "Series with ID" + getSeriesId() + "\t Was deleted! \n");
                System.out.println("Enter (1) launch menu or any other key to exit ");
                option = scanner.nextInt();
                    if(option==1){
                        menu();
                    }
            }
        }
    }

    public void seriesReport() {
        for (int i = 0; i < seriesList.size(); i++) {
            SeriesModel seriesModel = seriesList.get(i);

            System.out.print("Series ID: " +seriesModel.getSeriesId());
            System.out.println("Series name:"+ seriesModel.getSeriesName());
            System.out.println("Series age:"+seriesModel.getSeriesAge());
            System.out.println("Number of episodes:"+seriesModel.getSeriesNumberOfEpisodes());
        }
    }
    public void exitApp(){
        System.out.println("Thank you for using the application");
    }
    public void menu(){
        System.out.print("""
                (1)Capture a new series\s
                (2)Search for the series\s
                (3)Update series age restriction
                (4)delete a series
                (5)Print series report - 2025
                (6) Exit Application
                """
        );
        option= scanner.nextInt();
        while(option==1||option==2||option==3||option==4||option==5||option==6){
            if(option==1){
                captureANewSeries();
            } else if (option==2) {
                searchSeries();
            } else if (option==3) {
                updateSeries();
            } else if (option==4) {
                deleteSeries();
            } else if (option==5) {
                seriesReport();
            } else {
                exitApp();
                return;
            }
        }
    }
}




