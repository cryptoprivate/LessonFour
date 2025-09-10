import java.util.HashMap;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        TaskOne();
        TaskTwo();
        TaskThree();
    }
    public static void TaskOne(){
        HashMap<String, Double> orders = new HashMap<>();
        orders.put("Иван И.", 4345.5);
        orders.put("Ольга С.", 76564.43);
        orders.put("Александр Т.", 1234.86);
        orders.put("Александр Р.", 23432.87);
        orders.put("Екатерина О.", 1034753.6);
        orders.put("Ярослав В.", 450.0);

        double sum = 0;
        for (Double order : orders.values()) { // пройдитесь в цикле по значениям
            sum += order;
        }

        System.out.println("Всего было совершено заказов на сумму: " + sum);
    }

    public static void TaskTwo(){
        HashMap<String, ArrayList<Integer>> stateHolidays = new HashMap<>();
        ArrayList<Integer> january = new ArrayList<>();
        january.add(1);
        january.add(7);

        ArrayList<Integer> february = new ArrayList<>();
        february.add(23);

        ArrayList<Integer> march = new ArrayList<>();
        march.add(8);

        ArrayList<Integer> may = new ArrayList<>();
        may.add(1);
        may.add(9);

        ArrayList<Integer> june = new ArrayList<>();
        june.add(12);

        ArrayList<Integer> november = new ArrayList<>();
        november.add(4);

        stateHolidays.put("Январь",january);
        stateHolidays.put("Февраль",february);
        stateHolidays.put("Март",march);
        stateHolidays.put("Май",may);
        stateHolidays.put("Июнь",june);
        stateHolidays.put("Ноябрь",november);

        for (var stholidays : stateHolidays.entrySet()){
            System.out.println(stholidays);
        }
    }

    public static void TaskThree(){
        OrdersManager ordersManager = new OrdersManager();

        ordersManager.printAllOrders();
        System.out.println("Всего заказов на сумму: " + ordersManager.getOrdersSum());

        String maxOrderCustomerName = ordersManager.getMaxOrderCustomerName();
        System.out.println("Самая большая сумма заказов у " + maxOrderCustomerName);
        ordersManager.printCustomerOrders(maxOrderCustomerName);

        ordersManager.removeUnprofitableOrders();
    }
}