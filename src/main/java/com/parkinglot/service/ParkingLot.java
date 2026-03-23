import java.time.LocalDateTime;
import java.util.List;

// Main class that client interacts with
public class ParkingLot {

    private SlotCheck slotCheck;
    private BillCalculation billCalculation;

    public ParkingLot(SlotCheck slotCheck, BillCalculation billCalculation) {
        this.slotCheck = slotCheck;
        this.billCalculation = billCalculation;
    }

    // Generates ticket when vehicle enters
    public ParkingTicket generateParkingTicket(
            Vehicle vehicle,
            LocalDateTime inTime,
            SlotType requestedSlot,
            int entryGateId) {

        Slot slot = slotCheck.assignSlot(requestedSlot, entryGateId);

        slot.occupy();

        return new ParkingTicket(vehicle, slot, inTime, entryGateId);
    }

    // Generates bill when vehicle exits
    public Bill generateBill(ParkingTicket ticket, LocalDateTime outTime) {

        Bill bill = billCalculation.calculateBill(ticket, outTime);

        ticket.getSlot().free();

        return bill;
    }

    public void showStatus() {
        slotCheck.printAvailableSlots();
    }
}