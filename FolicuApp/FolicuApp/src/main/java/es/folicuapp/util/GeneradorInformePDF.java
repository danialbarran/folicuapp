package es.folicuapp.util;

import com.lowagie.text.*;
import com.lowagie.text.pdf.*;
import es.folicuapp.modelo.*;

import java.awt.Color;
import java.io.FileOutputStream;
import java.util.List;

public class GeneradorInformePDF {

    public static void generarInforme(
            Paciente paciente,
            Ciclo ciclo,
            List<Visita> visitas,
            List<Foliculo> foliculos,
            String rutaArchivo
    ) throws Exception {

        Document doc = new Document(PageSize.A4, 40, 40, 40, 40);
        PdfWriter.getInstance(doc, new FileOutputStream(rutaArchivo));
        doc.open();

        Font fTitulo = new Font(Font.HELVETICA, 16, Font.BOLD);
        Font fSub = new Font(Font.HELVETICA, 12, Font.BOLD);
        Font fTxt = new Font(Font.HELVETICA, 10);

        Paragraph titulo = new Paragraph("Informe de Foliculometría", fTitulo);
        titulo.setAlignment(Element.ALIGN_CENTER);
        doc.add(titulo);
        doc.add(new Paragraph(" "));

        doc.add(new Paragraph("Datos de la paciente", fSub));
        doc.add(tablaDosColumnas(new String[][]{
                {"NHC", safe(paciente.getNhc())},
                {"Nombre", safe(paciente.getNombreCompleto())},
                {"DNI", safe(paciente.getDni())},
                {"Fecha nacimiento", safe(paciente.getFechaNacimiento())},
                {"Altura (cm)", String.valueOf(paciente.getAlturaCm())},
                {"Peso (kg)", String.valueOf(paciente.getPesoKg())}
        }, fTxt));
        doc.add(new Paragraph(" "));

        doc.add(new Paragraph("Datos del ciclo", fSub));
        doc.add(tablaDosColumnas(new String[][]{
                {"Fecha inicio estimulación", safe(ciclo.getFechaInicio())},
                {"Fecha fin estimulación", safe(ciclo.getFechaFin())},
                {"Fecha prevista punción", safe(ciclo.getFechaPrevistaPuncion())},
                {"Estradiol (pg/mL)", valor(ciclo.getEstradiol())},
                {"Progesterona (ng/mL)", valor(ciclo.getProgesterona())}
        }, fTxt));
        doc.add(new Paragraph(" "));

        if (visitas == null || visitas.isEmpty()) {
            doc.add(new Paragraph("No existen visitas registradas para este ciclo.", fTxt));
            doc.close();
            return;
        }

        doc.add(new Paragraph("Desarrollo del tratamiento", fSub));
        doc.add(new Paragraph(" "));

        for (Visita v : visitas) {

            doc.add(new Paragraph("Visita D" + v.getDia() + " - Fecha: " + v.getFecha(), fSub));

            doc.add(tablaDosColumnas(new String[][]{
                    {"Medicación", safe(v.getMedicacion())},
                    {"Observaciones", safe(v.getObservaciones())}
            }, fTxt));

            PdfPTable tablaFoliculos = new PdfPTable(4);
            tablaFoliculos.setWidthPercentage(100);
            tablaFoliculos.setSpacingBefore(8);
            tablaFoliculos.setSpacingAfter(10);

            tablaFoliculos.addCell(celdaCabecera("Ovario", fTxt));
            tablaFoliculos.addCell(celdaCabecera("Medida 1", fTxt));
            tablaFoliculos.addCell(celdaCabecera("Medida 2", fTxt));
            tablaFoliculos.addCell(celdaCabecera("Media", fTxt));

            int countI = 0;
            int countD = 0;
            boolean hay = false;

            for (Foliculo f : foliculos) {
                if (f.getIdVisita() == v.getId()) {
                    hay = true;

                    if ("I".equalsIgnoreCase(f.getLado())) countI++;
                    else countD++;

                    String ovario = "I".equalsIgnoreCase(f.getLado()) ? "Izquierdo" : "Derecho";

                    tablaFoliculos.addCell(celdaNormal(ovario, fTxt));
                    tablaFoliculos.addCell(celdaNormal(num(f.getMedida1()), fTxt));
                    tablaFoliculos.addCell(celdaNormal(num(f.getMedida2()), fTxt));
                    tablaFoliculos.addCell(celdaNormal(num(f.getMedia()), fTxt));
                }
            }

            if (!hay) {
                tablaFoliculos.addCell(celdaNormal("-", fTxt));
                tablaFoliculos.addCell(celdaNormal("-", fTxt));
                tablaFoliculos.addCell(celdaNormal("-", fTxt));
                tablaFoliculos.addCell(celdaNormal("Sin folículos registrados", fTxt));
            }

            doc.add(tablaFoliculos);

            doc.add(new Paragraph(
                    "Recuento folículos: Izquierdo = " + countI +
                            " | Derecho = " + countD +
                            " | Total = " + (countI + countD),
                    fTxt
            ));

            doc.add(new Paragraph(" "));
        }

        doc.close();
    }

    private static PdfPTable tablaDosColumnas(String[][] filas, Font fTxt) {
        PdfPTable t = new PdfPTable(2);
        t.setWidthPercentage(100);
        t.setSpacingBefore(6);
        t.setSpacingAfter(6);

        for (String[] fila : filas) {
            t.addCell(celdaCabecera(fila[0], fTxt));
            t.addCell(celdaNormal(fila[1], fTxt));
        }

        return t;
    }

    private static PdfPCell celdaCabecera(String texto, Font fTxt) {
        PdfPCell c = new PdfPCell(new Phrase(texto, fTxt));
        c.setPadding(5);
        c.setBackgroundColor(new Color(230, 230, 230));
        return c;
    }

    private static PdfPCell celdaNormal(String texto, Font fTxt) {
        PdfPCell c = new PdfPCell(new Phrase(texto, fTxt));
        c.setPadding(5);
        return c;
    }

    private static String safe(String s) {
        return (s == null || s.trim().isEmpty()) ? "-" : s.trim();
    }

    private static String valor(Double d) {
        return d == null ? "-" : String.valueOf(d);
    }

    private static String num(double d) {
        return String.format("%.2f", d).replace(".", ",");
    }
}