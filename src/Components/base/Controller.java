package Components.base;

/**
 * @author KAWSAR
 */
public class Controller <Mdl extends Model, Vw extends View<Mdl>> {
    protected Mdl model;
    protected Vw view;

    /**
     * @author KAWSAR
    */
    public Controller (Mdl model, Vw view){
        this.model = model;
        this.view = view;
    }
}
