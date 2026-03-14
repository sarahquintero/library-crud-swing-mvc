package co.unicauca.biblioteca.view;

import javax.swing.*;

import co.unicauca.biblioteca.core.events.LibraryEvent;
import co.unicauca.biblioteca.core.events.LibraryEventBus;
import co.unicauca.biblioteca.core.events.LibraryEventType;
import co.unicauca.biblioteca.core.events.LibraryObserver;

import java.awt.*;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class DashboardObserverView extends JPanel implements LibraryObserver {

    private JLabel lblTotalLibros;
    private JLabel lblUltimaAccion;
    private JLabel lblHora;

    public DashboardObserverView(LibraryEventBus eventBus) {

        setBorder(BorderFactory.createTitledBorder("Dashboard"));
        setLayout(new GridBagLayout());
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(4, 4, 4, 4);

        JLabel lblTotalTitulo = new JLabel("Total libros:");
        lblTotalLibros = new JLabel("0");

        JLabel lblAccionTitulo = new JLabel("Última acción:");
        lblUltimaAccion = new JLabel("Ninguna");

        JLabel lblHoraTitulo = new JLabel("Hora:");
        lblHora = new JLabel("--");

        gbc.gridx = 0;
        gbc.gridy = 0;
        add(lblTotalTitulo, gbc);

        gbc.gridx = 1;
        add(lblTotalLibros, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        add(lblAccionTitulo, gbc);

        gbc.gridx = 1;
        add(lblUltimaAccion, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        add(lblHoraTitulo, gbc);

        gbc.gridx = 1;
        add(lblHora, gbc);

        eventBus.subscribe(this);
    }

    @Override
    public void onEvent(LibraryEvent event) {

        if (event.getType() == LibraryEventType.BOOKS_CHANGED) {
            lblUltimaAccion.setText(event.getMessage());
            lblHora.setText("Hora: " + LocalTime.now());
        }
    }

    public void setTotalLibros(int total) {
        lblTotalLibros.setText("Total libros: " + total);
    }
}