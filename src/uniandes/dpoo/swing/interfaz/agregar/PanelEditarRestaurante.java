package uniandes.dpoo.swing.interfaz.agregar;

import java.awt.GridLayout;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

@SuppressWarnings("serial")
public class PanelEditarRestaurante extends JPanel
{
    /**
     * El campo para que el usuario ingrese el nombre del restaurante
     */
    private JTextField txtNombre;

    /**
     * Un selector (JComboBox) para que el usuario seleccione la calificación (1 a 5) del restaurante
     */
    private JComboBox<String> cbbCalificacion;

    /**
     * Un selector (JComboBox) para que el usuario indique si ya visitó el restaurante o no
     */
    private JComboBox<String> cbbVisitado;

    public PanelEditarRestaurante( )
    {
        // Crea el campo para el nombre con una etiqueta al frente
        setLayout(new GridLayout(3,2));
        JLabel labelNombre=new JLabel("Nombre:");
        txtNombre=new JTextField(15);
        
        // Crea el selector para la calificación con una etiqueta al frente
        JLabel labelCalificacion=new JLabel("Clasificacion del 1-5:");
        String [] calificaciones= {"1","2","3","4","5"};
        cbbCalificacion=new JComboBox<>(calificaciones);
        
        
        // Crea el selector para indicar si ya ha sido visitado, con una etiqueta al frente
        JLabel labelVisitado=new JLabel("Visitado:");
        String[] opcionesVisitado= {"Sí","No"};
        cbbVisitado=new JComboBox<>(opcionesVisitado);

        // Agregar todos los elementos al panel
        this.add(labelNombre);
        this.add(txtNombre);
        this.add(labelCalificacion);
        this.add(cbbCalificacion);
        this.add(labelVisitado);
        this.add(cbbVisitado);

    }

    /**
     * Indica si en el selector se seleccionó la opción que dice que el restaurante fue visitado
     * @return
     */
    public boolean getVisitado( )
    {
        String seleccion=(String)cbbVisitado.getSelectedItem();
        return seleccion.equals("Sí");
    }

    /**
     * Indica la calificación marcada en el selector
     * @return
     */
    public int getCalificacion( )
    {
        String calif = ( String )cbbCalificacion.getSelectedItem( );
        return Integer.parseInt( calif );
    }

    /**
     * Indica el nombre digitado para el restaurante
     * @return
     */
    public String getNombre( )
    {
        return txtNombre.getText();
    }
}
