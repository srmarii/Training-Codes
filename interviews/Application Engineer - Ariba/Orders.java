import java.util.HashMap;
import java.util.List;

//claude: 
public class Orders{
    public static void processOrders(List<String> raw) {

        // HashMap externo: key=orderId, value=HashMap interno
        // HashMap interno: key=itemName, value=price
        HashMap<String, HashMap<String, Double>> rawHash = new HashMap<>();

        for (int i = 0; i < raw.size(); i++) {          // List usa .size(), não .length
            String[] parts = raw.get(i).split(",");      // pega o elemento i e divide

            String rawId    = parts[0];
            String rawName  = parts[1];
            double rawPrice = Double.parseDouble(parts[2]);

            // condição invertida: PULA se inválido, processa se válido
            if (rawPrice < 0 || rawName.isEmpty()) {
                continue;                                // continue, não break
            }

            // getOrDefault garante que o map interno existe antes de inserir
            HashMap<String, Double> itemMap = rawHash.getOrDefault(rawId, new HashMap<>());
            itemMap.put(rawName, rawPrice);              // sobrescreve duplicata automaticamente
            rawHash.put(rawId, itemMap);
        }

        // percorre o map externo para calcular o total de cada pedido
        for (String orderId : rawHash.keySet()) {        // for-each no keySet()
            double total = 0;
            for (double price : rawHash.get(orderId).values()) {
                total += price;
            }
            System.out.println("OrderId: " + orderId + ", Order Total: " + total);
        }
    }
}