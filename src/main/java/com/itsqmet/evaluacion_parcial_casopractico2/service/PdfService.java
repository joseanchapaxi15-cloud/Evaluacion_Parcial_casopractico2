package com.itsqmet.evaluacion_parcial_casopractico2.service;

import com.itsqmet.evaluacion_parcial_casopractico2.model.Evento;
import com.itsqmet.evaluacion_parcial_casopractico2.repository.EventoRepository;
import com.lowagie.text.*;
import com.lowagie.text.pdf.*;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.io.IOException;
import java.util.List;

@Service
public class PdfService {

    @Autowired
    private EventoRepository eventoRepository;

    public void generarReporteEventos(HttpServletResponse response) throws IOException {
        Document document = new Document(PageSize.A4);
        PdfWriter.getInstance(document, response.getOutputStream());

        document.open();

        Font fontTitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
        Paragraph titulo = new Paragraph("Reporte de Eventos Tecnológicos - TechEvent", fontTitulo);
        titulo.setAlignment(Element.ALIGN_CENTER);
        titulo.setSpacingAfter(20);
        document.add(titulo);

        PdfPTable tabla = new PdfPTable(4);
        tabla.setWidthPercentage(100);

        tabla.addCell(new PdfPCell(new Phrase("Nombre del Evento")));
        tabla.addCell(new PdfPCell(new Phrase("Tipo")));
        tabla.addCell(new PdfPCell(new Phrase("Fecha")));
        tabla.addCell(new PdfPCell(new Phrase("Ponente")));

        List<Evento> eventos = eventoRepository.findAll();
        for (Evento e : eventos) {
            tabla.addCell(e.getNombre());
            tabla.addCell(e.getTipo());
            tabla.addCell(e.getFecha());
            tabla.addCell(e.getPonente() != null ? e.getPonente().getNombre() : "Sin Asignar");
        }

        document.add(tabla);
        document.close();
    }
}