import java.util.List;

public class CartAnalyzer {
    public List<ShoppingCard> cardList = new ArrayList;

    public CartAnalyzer(List<ShoppingCard> cardList) {
        this.cardList = cardList;
    }

    public List<ShoppingCard> getCardList() {
        return cardList;
    }
}
