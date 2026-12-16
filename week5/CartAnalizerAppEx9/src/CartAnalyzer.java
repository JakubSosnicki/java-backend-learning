import java.util.ArrayList;
import java.util.List;

public class CartAnalyzer {
    public List<ShoppingCart> cardList;

    public CartAnalyzer(List<ShoppingCart> cardList) {
        this.cardList = cardList;
    }

    public List<ShoppingCart> getCardList() {
        return cardList;
    }
}
