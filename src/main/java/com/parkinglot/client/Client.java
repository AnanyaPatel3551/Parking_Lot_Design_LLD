import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Client {

    public static void main(String[] args) {

        // Create floors
        Floor floor1 = new Floor(1);
        floor1.addSlot(new Slot(1, SlotType.SMALL));
        floor1.addSlot(new Slot(2, SlotType.MEDIUM));
        floor1.addSlot(new Slot(3, SlotType.LARGE));

        List<Floor> floors = new ArrayList<>();
        floors.add(floor1);

        // Distance matrix
        DistanceMatrix matrix = new DistanceMatrix();
        matrix.setDistance(1, 1, 5);
        matrix.setDistance(1, 2, 2);
        matrix.setDistance(1, 3, 7);

        // Slot allocation system
        SlotCheck slotCheck = new SlotCheck(floors, matrix);

        // Billing system
        BillCalculation billCalculation = new BillCalculation();

        // Parking lot system
        ParkingLot parkingLot = new ParkingLot(slotCheck, billCalculation);

        // Vehicle enters
        Vehicle vehicle = new Vehicle(
                "KA01AB1234",
                "Red",
                "Honda",
                VehicleType.CAR
        );

        ParkingTicket ticket = parkingLot.generateParkingTicket(
                vehicle,
                LocalDateTime.now(),
                SlotType.MEDIUM,
                1
        );

        System.out.println("Ticket Generated: " + ticket.getTicketId());

        parkingLot.showStatus();

        // Vehicle exits
        Bill bill = parkingLot.generateBill(
                ticket,
                LocalDateTime.now().plusHours(3)
        );

        System.out.println(bill);
    }
}