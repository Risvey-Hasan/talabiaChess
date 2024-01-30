package Components.base;

/**
 * @author KAWSAR
 */
public abstract class View <Mdl extends Model>{
    protected Mdl model;
    /**
     * @author KAWSAR
    */
    public void setModel (Mdl model){
        this.model = model;
    }

    /**
     * @author KAWSAR
    */
    public void update (){
    }
}
