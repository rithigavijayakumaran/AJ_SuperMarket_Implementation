package AJSupermarket2;

public class OfferFactory {
    public static Offer createOffer(int offerId,int productId,int minimumQuantity,int discountPercent){
     return new BuyXMoreOffer(offerId,productId,minimumQuantity,discountPercent);
    }
}
