package edu.udistrital.ChibchaWeb.presentation.componentes;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

/** Modelo de tabla genérico de solo lectura definido por columnas (nombre + extractor). */
public class ModeloTabla<T> extends AbstractTableModel {
    private final List<String> nombres = new ArrayList<>();
    private final List<Function<T, Object>> extractores = new ArrayList<>();
    private final List<Class<?>> tipos = new ArrayList<>();
    private List<T> datos = new ArrayList<>();

    public ModeloTabla<T> columna(String nombre, Function<T, Object> extractor) {
        return columna(nombre, Object.class, extractor);
    }

    public ModeloTabla<T> columna(String nombre, Class<?> tipo, Function<T, Object> extractor) {
        nombres.add(nombre);
        extractores.add(extractor);
        tipos.add(tipo);
        return this;
    }

    public void setDatos(List<T> nuevos) {
        datos = new ArrayList<>(nuevos);
        fireTableDataChanged();
    }

    public List<T> getDatos() {
        return datos;
    }

    public T getFila(int indiceModelo) {
        return indiceModelo < 0 || indiceModelo >= datos.size() ? null : datos.get(indiceModelo);
    }

    @Override
    public int getRowCount() {
        return datos.size();
    }

    @Override
    public int getColumnCount() {
        return nombres.size();
    }

    @Override
    public String getColumnName(int column) {
        return nombres.get(column);
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return tipos.get(columnIndex);
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        return extractores.get(columnIndex).apply(datos.get(rowIndex));
    }
}
