import java.util.ArrayList;
import java.util.List;

public class TupleSpace {
    private List<Bug> space;

    public TupleSpace() {
        space = new ArrayList<>();
    }

    // ===================== ADD OR UPDATE ======================
    // If bug already exists -> update it
    // If not -> add new one
    public void addOrUpdate(Bug bug) {
        for (int i = 0; i < space.size(); i++) {
            if (space.get(i).getId() == bug.getId()) {
                space.set(i, bug);
                return;
            }
        }
        space.add(bug);
    }

    // ===================== PICK UNASSIGNED BUG =================
    // Finds any unassigned open bug WITHOUT removing it
    public Bug pickUnassignedBug() {
        for (Bug b : space) {
            if (b.getStatus().equals("Open") && b.getAssignedTo().equals("Unassigned")) {
                return b;
            }
        }
        return null;
    }

    // ===================== REMOVE + RETURN MATCH =================
    public Bug inp(String status, String assignedTo) {
        for (int i = 0; i < space.size(); i++) {
            Bug currentBug = space.get(i);
            if (currentBug.getStatus().equals(status) &&
                currentBug.getAssignedTo().equals(assignedTo)) {
                return space.remove(i);
            }
        }
        return null;
    }

    // ===================== READ MATCH (DON’T REMOVE) ============
    public Bug rd(String status, String assignedTo) {
        for (Bug b : space) {
            if (b.getStatus().equals(status) &&
                b.getAssignedTo().equals(assignedTo)) {
                return b;
            }
        }
        return null;
    }

    // ===================== GET ALL BUGS =========================
    public List<Bug> getAllBugs() {
        return new ArrayList<>(space);
    }
}
