/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cat.paucasesnovescifp.gonzalez_sanchez_javier_sig03_tasca.Events;

import java.time.LocalTime;
import java.util.EventObject;
import javax.swing.JOptionPane;

/**
 *
 * @author Alumne
 */
public class AlarmEvent extends EventObject {
    private final LocalTime triggerTime;

    public AlarmEvent(Object source, LocalTime triggerTime) {
        super(source);
        this.triggerTime = triggerTime;
    }

    public LocalTime getTriggerTime() {
        return triggerTime;
    }
    
    public void fireEvent(String message){
        JOptionPane.showMessageDialog(null, message, "Alarma activada", JOptionPane.INFORMATION_MESSAGE);
    }
}
