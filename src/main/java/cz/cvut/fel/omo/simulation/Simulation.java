package cz.cvut.fel.omo.simulation;

import cz.cvut.fel.omo.channel.*;
import cz.cvut.fel.omo.food.*;
import cz.cvut.fel.omo.food.factory.*;
import cz.cvut.fel.omo.party.*;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import cz.cvut.fel.omo.transaction.AbstractTransaction;
import cz.cvut.fel.omo.transaction.GrowTransaction;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class Simulation {
    private static Simulation instance;
    private static int time;
    private List<AbstractParty> parties;
    private List<AbstractParty> roots;
    private List<Food> foods;
    private Map<Integer, ArrayList<AbstractTransaction>> requests;

    private PaymentChannel paymentChannel;
    private MeatChannel meatChannel;
    private FruitChannel fruitChannel;
    private VegetableChannel vegetableChannel;

    private PorkFactory porkFactory;
    private BeefFactory beefFactory;
    private AppleFactory appleFactory;
    private OrangeFactory orangeFactory;
    private PotatoFactory potatoFactory;
    private TomatoFactory tomatoFactory;

    private String transactionReport;

    private Simulation(){
        parties = new ArrayList<>();
        roots = new ArrayList<>();
        foods = new ArrayList<>();
        requests = new HashMap<>();
        paymentChannel = PaymentChannel.getInstance();
        meatChannel = new MeatChannel();
        fruitChannel = new FruitChannel();
        vegetableChannel = new VegetableChannel();

        porkFactory = new PorkFactory("Czechia");
        beefFactory = new BeefFactory("USA");
        appleFactory = new AppleFactory("Poland");
        orangeFactory = new OrangeFactory("Spain");
        potatoFactory = new PotatoFactory("Slovakia");
        tomatoFactory = new TomatoFactory("Netherlands");

        transactionReport = "";
    }

    public static Simulation getInstance() {
        if(instance == null){
            instance = new Simulation();
        }
        return instance;
    }

    public void loadScenario(String filename) throws IOException, ParseException {
        JSONParser jsonParser = new JSONParser();
        FileReader reader = new FileReader(filename);
        Object obj = jsonParser.parse(reader);
        JSONObject file = (JSONObject) obj;

        JSONArray growers = (JSONArray) file.get("Grower");
        JSONArray processors = (JSONArray) file.get("Processor");
        JSONArray suppliers = (JSONArray) file.get("Supplier");
        JSONArray retailers = (JSONArray) file.get("Retailer");
        JSONArray logistics = (JSONArray) file.get("Logistic");
        JSONArray customers = (JSONArray) file.get("Customer");

        growers.forEach(g -> {
            parties.add(new Grower(
                    (int)(long) ((JSONObject) g).get("id"),
                    (double) ((JSONObject) g).get("marginRate")
            ));
        });

        processors.forEach(p -> {
            parties.add(new Processor(
                    (int)(long) ((JSONObject) p).get("id"),
                    (double) ((JSONObject) p).get("marginRate")
            ));
        });

        suppliers.forEach(s -> {
            parties.add(new Supplier(
                    (int)(long) ((JSONObject) s).get("id"),
                    (double) ((JSONObject) s).get("marginRate")
            ));
        });

        retailers.forEach(r -> {
            parties.add(new Retailer(
                    (int)(long) ((JSONObject) r).get("id"),
                    (double) ((JSONObject) r).get("marginRate")
            ));
        });

        logistics.forEach(l -> {
            parties.add(new Logistic(
                    (int)(long) ((JSONObject) l).get("id"),
                    (double) ((JSONObject) l).get("marginRate")
            ));
        });

        customers.forEach(c -> {
            parties.add(new Customer(
                    (int)(long) ((JSONObject) c).get("id"),
                    (double) ((JSONObject) c).get("marginRate")
            ));
        });

        JSONObject setup = (JSONObject) file.get("Setup");

        for(AbstractParty party : parties){
            JSONObject p = (JSONObject) setup.get(String.valueOf(party.getId()));
            Object ss = p.get("s");
            if(ss != null) {
                int s = (int)(long)ss;
                party.setSuccessor(parties.stream()
                        .filter(par -> par.getId() == s)
                        .findAny()
                        .get());
            }
            JSONArray foods = (JSONArray) p.get("foods");
            foods.forEach(f -> {
                party.registerFood(parseFood((String)f));
            });
            JSONArray channels = (JSONArray) p.get("channels");
            channels.forEach(ch -> {
                party.registerChannel(parseChannel((String) ch));
            });
        }

        JSONArray roots = (JSONArray) file.get("Roots");
        roots.forEach(r -> {
            int s = (int)(long)r;
            this.roots.add(parties.stream()
                    .filter(par -> par.getId() == s)
                    .findAny()
                    .get());
        });

        JSONObject foods = (JSONObject) file.get("Foods");
        JSONArray pork = (JSONArray) foods.get("Pork");
        JSONArray beef = (JSONArray) foods.get("Beef");
        JSONArray apple = (JSONArray) foods.get("Apple");
        JSONArray orange = (JSONArray) foods.get("Orange");
        JSONArray tomato = (JSONArray) foods.get("Tomato");
        JSONArray potato = (JSONArray) foods.get("Potato");

        pork.forEach(p -> {
            int amount = (int)(long)((JSONObject) p).get("amount");
            int receiverId = (int)(long)((JSONObject) p).get("receiver");
            int time = (int)(long)((JSONObject) p).get("time");
            AbstractParty receiver = parties
                    .stream()
                    .filter(par -> par.getId() == receiverId)
                    .findAny()
                    .get();
            Meat m = porkFactory.makeMeat(amount);
            this.foods.add(m);
            if(requests.get(time) == null){
                requests.put(time, new ArrayList<>());
            }
            requests.get(time).add(new GrowTransaction(null, receiver, m));
        });
        beef.forEach(b -> {
            int amount = (int)(long)((JSONObject) b).get("amount");
            int receiverId = (int)(long)((JSONObject) b).get("receiver");
            int time = (int)(long)((JSONObject) b).get("time");
            AbstractParty receiver = parties
                    .stream()
                    .filter(par -> par.getId() == receiverId)
                    .findAny()
                    .get();
            Meat m = beefFactory.makeMeat(amount);
            this.foods.add(m);
            if(requests.get(time) == null){
                requests.put(time, new ArrayList<>());
            }
            requests.get(time).add(new GrowTransaction(null, receiver, m));
        });
        apple.forEach(a -> {
            int amount = (int)(long)((JSONObject) a).get("amount");
            int receiverId = (int)(long)((JSONObject) a).get("receiver");
            int time = (int)(long)((JSONObject) a).get("time");
            AbstractParty receiver = parties
                    .stream()
                    .filter(par -> par.getId() == receiverId)
                    .findAny()
                    .get();
            Fruit m = appleFactory.makeFruit(amount);
            this.foods.add(m);
            if(requests.get(time) == null){
                requests.put(time, new ArrayList<>());
            }
            requests.get(time).add(new GrowTransaction(null, receiver, m));
        });
        orange.forEach(o -> {
            int amount = (int)(long)((JSONObject) o).get("amount");
            int receiverId = (int)(long)((JSONObject) o).get("receiver");
            int time = (int)(long)((JSONObject) o).get("time");
            AbstractParty receiver = parties
                    .stream()
                    .filter(par -> par.getId() == receiverId)
                    .findAny()
                    .get();
            Fruit m = orangeFactory.makeFruit(amount);
            this.foods.add(m);
            if(requests.get(time) == null){
                requests.put(time, new ArrayList<>());
            }
            requests.get(time).add(new GrowTransaction(null, receiver, m));
        });
        tomato.forEach(t -> {
            int amount = (int)(long)((JSONObject) t).get("amount");
            int receiverId = (int)(long)((JSONObject) t).get("receiver");
            int time = (int)(long)((JSONObject) t).get("time");
            AbstractParty receiver = parties
                    .stream()
                    .filter(par -> par.getId() == receiverId)
                    .findAny()
                    .get();
            Vegetable m = tomatoFactory.makeVegetable(amount);
            this.foods.add(m);
            if(requests.get(time) == null){
                requests.put(time, new ArrayList<>());
            }
            requests.get(time).add(new GrowTransaction(null, receiver, m));
        });
        potato.forEach(p -> {
            int amount = (int)(long)((JSONObject) p).get("amount");
            int receiverId = (int)(long)((JSONObject) p).get("receiver");
            int time = (int)(long)((JSONObject) p).get("time");
            AbstractParty receiver = parties
                    .stream()
                    .filter(par -> par.getId() == receiverId)
                    .findAny()
                    .get();
            Vegetable m = potatoFactory.makeVegetable(amount);
            this.foods.add(m);
            if(requests.get(time) == null){
                requests.put(time, new ArrayList<>());
            }
            requests.get(time).add(new GrowTransaction(null, receiver, m));
        });
    }

    private FoodType parseFood(String name){
        return switch (name) {
            case "pork" -> FoodType.PORK;
            case "beef" -> FoodType.BEEF;
            case "apple" -> FoodType.APPLE;
            case "orange" -> FoodType.ORANGE;
            case "potato" -> FoodType.POTATO;
            case "tomato" -> FoodType.TOMATO;
            default -> FoodType.NONE;
        };
    }

    private ChannelType parseChannel(String name){
        return switch (name) {
            case "payment" -> ChannelType.PAYMENT;
            case "meat" -> ChannelType.MEAT;
            case "fruit" -> ChannelType.FRUIT;
            case "vegetable" -> ChannelType.VEGETABLE;
            default -> ChannelType.NONE;
        };
    }

    public static int getTime() {
        return time;
    }

    private void updateTransactionReport(){
        transactionReport += "-------------\n";
        transactionReport += time + ":\n";
        /*
        parties.stream()
                .forEach(p -> {
                    transactionReport += p + " " + p.getBalance() + " ";
                    transactionReport += p.getOpenTransactions()
                            .stream()
                            .map(AbstractTransaction::getFood).toList() + "\n";
                });
        */
        paymentChannel.getPendingTransactions()
                .stream()
                .forEach(t -> transactionReport += "  " + t + "\n");
        meatChannel.getPendingTransactions()
                .stream()
                .forEach(t -> transactionReport += "  " + t + "\n");
        fruitChannel.getPendingTransactions()
                .stream()
                .forEach(t -> transactionReport += "  " + t + "\n");
        vegetableChannel.getPendingTransactions()
                .stream()
                .forEach(t -> transactionReport += "  " + t + "\n");
    }

    private void addTransaction(AbstractTransaction transaction){
        if(transaction.getFood() == null){
            paymentChannel.addPendingTransaction(transaction);
        }else{
            switch (transaction.getFood().getType()){
                case BEEF, PORK -> meatChannel.addPendingTransaction(transaction);
                case APPLE, ORANGE -> fruitChannel.addPendingTransaction(transaction);
                case POTATO, TOMATO -> vegetableChannel.addPendingTransaction(transaction);
            }
        }
    }

    public void runSimulation() throws IOException, ParseException {

        loadScenario("scenario1.json");
        for(time = 0; time < 20; time++){
            if(requests.get(time) != null){
                requests.get(time).forEach(t -> {
                    addTransaction(t);
                });
            }
            updateTransactionReport();
            roots.forEach(r -> {
                r.processPendingTransactions(paymentChannel.getPendingTransactions());
                r.processPendingTransactions(meatChannel.getPendingTransactions());
                r.processPendingTransactions(fruitChannel.getPendingTransactions());
                r.processPendingTransactions(vegetableChannel.getPendingTransactions());
            });
            parties.forEach(p -> p.work());
        }

        /*
        foods.forEach(f -> {
            System.out.println(f.getFoodChainReport());
            System.out.println();
        });

        */

        System.out.println(transactionReport);
        /*
        paymentChannel.getChain().stream().forEach(b -> {
            System.out.println(b.getPreviousHash() + " " + b.getHash());
        });
        System.out.println(paymentChannel.isChainValid());
        System.out.println();
        meatChannel.getChain().stream().forEach(b -> {
            System.out.println(b.getPreviousHash() + " " + b.getHash());
        });
        System.out.println(meatChannel.isChainValid());
        System.out.println();
        vegetableChannel.getChain().stream().forEach(b -> {
            System.out.println(b.getPreviousHash() + " " + b.getHash());
        });
        System.out.println(vegetableChannel.isChainValid());
        System.out.println();
        fruitChannel.getChain().stream().forEach(b -> {
            System.out.println(b.getPreviousHash() + " " + b.getHash());
        });
        System.out.println(fruitChannel.isChainValid());
        */
        /*
        System.out.println(transactionReport);

        parties.forEach(p -> {
            System.out.println(p.getBalance());
        });
        foods.forEach(f -> {
            System.out.println(f.getFoodChainReport());
            System.out.println();
        });
        */
        parties.forEach(p -> {
            System.out.println(p.getPartyReport());
            System.out.println();
        });
    }
}
