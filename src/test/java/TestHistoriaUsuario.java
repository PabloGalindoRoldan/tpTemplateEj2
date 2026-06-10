import org.junit.jupiter.api.Test;
import org.example.ItemTrabajo;
import org.example.Tarea;
import org.example.Spike;
import org.example.HistoriaUsuario;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestHistoriaUsuario {

    @Test
    public void testTiempoEstimado(){
    //arrange

        ItemTrabajo tarea1 = new Tarea(10);
        ItemTrabajo tarea2 = new Tarea(7);
        ItemTrabajo spike1 = new Spike(2);
        HistoriaUsuario historia1 = new HistoriaUsuario(50);

    //act
        historia1.agregarTareas(tarea1);
        historia1.agregarTareas(tarea2);
        historia1.agregarTareas(spike1);

    //assert
        assertEquals(69.0, historia1.getTiempoEstimado(), 0.01);
    }
}
