package cz.cvut.fel.omo;

import cz.cvut.fel.omo.simulation.Simulation;
import org.json.simple.parser.ParseException;

import java.io.FileNotFoundException;
import java.io.IOException;

public class Main {
    public static void main(String[] args){
        try{
            Simulation.getInstance().runSimulation();
        }catch (FileNotFoundException e) {
            System.out.println("No such file");
        }catch (IOException e){
            e.printStackTrace();
        }catch (ParseException e){
            e.printStackTrace();
        }
    }
}
