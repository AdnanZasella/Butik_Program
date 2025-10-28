package model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Cart {

    public static  record Line (Product product, int quantity){}

    private final List<Line> lines = new ArrayList<>();

    public void add(Product p, int qty) {
        if (qty < 1) return;

        // Kolla om produkten redan finns
        for (int i = 0; i < lines.size(); i++) {
            Line line = lines.get(i);
            if (line.product().getProductId() == p.getProductId()) {
                // Slå ihop kvantiteter
                lines.set(i, new Line(p, line.quantity() + qty));
                return;
            }
        }

        // Om inte finns, lägg till som ny rad
        lines.add(new Line(p, qty));
    }

    public boolean removeByProductId(int productId) {
        return lines.removeIf(l -> l.product().getProductId() == productId);
    }

    public List<Line> lines(){return List.copyOf(lines);}

    public  long subtotalCents(){
        return lines.stream()
                .mapToLong(l -> l.product().priceCents() * l.quantity())
                .sum();
    }
    public String toPrettyLines() {
        return lines.stream()
                .map(l -> "ID:%d - %s x%d = %.2f kr".formatted(
                        l.product().getProductId(),
                        l.product().getProductName(),
                        l.quantity(),
                        l.product().getProductPrice() * l.quantity()))
                .collect(Collectors.joining("\n"));
    }

    public void clear() {
        lines.clear();
    }
    public boolean isEmpty() {
        return lines.isEmpty();
    }

    public boolean removeQuantityByProductId(int productId, int qtyToRemove) {
        for (int i = 0; i < lines.size(); i++) {
            Line line = lines.get(i);
            if (line.product().getProductId() == productId) {
                if (line.quantity() > qtyToRemove) {
                    // Minska kvantitet
                    lines.set(i, new Line(line.product(), line.quantity() - qtyToRemove));
                } else {
                    // Ta bort hela raden
                    lines.remove(i);
                }
                return true;
            }
        }
        return false; // hittades inte
    }

}
