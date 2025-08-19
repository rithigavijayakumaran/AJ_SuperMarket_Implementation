package AJSupermarket2;

import java.util.Map;

public class OfferHandler {
    private Map<Integer,Offer> productsOffer;
    public OfferHandler( Map<Integer,Offer> productsOffer){
        this.productsOffer = productsOffer;
    }
    public boolean checkAnyOfferApplicableToTheProduct(int productId){
        for(Map.Entry<Integer,Offer> offerEntry : productsOffer.entrySet()){
            int offerProductId = offerEntry.getKey();
            boolean isIdSame =  offerProductId == productId;
            if(isIdSame)
                return true;
        }
        return false;
    }
    public Offer getOfferApplicableToTheProduct(int productId){
        for(Map.Entry<Integer,Offer> offerEntry : productsOffer.entrySet()){
            int offerProductId = offerEntry.getKey();
            boolean isIdSame = offerProductId==productId;
            if(isIdSame){
                return offerEntry.getValue();
            }
        }

        return null;
    }
}
