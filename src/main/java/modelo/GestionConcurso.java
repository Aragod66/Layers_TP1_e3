package modelo;

import javax.swing.*;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Locale;

public class GestionConcurso {

    public List<Concurso> todosLosConcursos(ConcursoRepo concursoRepo, LocalDate hoy){
        List<Concurso> concursos = concursoRepo.obtenerTodos();
        concursos = concursos.stream().filter(concurso -> todayBetween(concurso.getIncioInscripcion(), concurso.getFinalInscripcion(), hoy)).toList();
        return concursos;
    }

    public void saveInscription(Participante participante, ParticipanteRepo participanteRepo) throws IOException {
            participanteRepo.guardar(participante);
    }

    public boolean todayBetween(LocalDate inicio, LocalDate fin, LocalDate hoy){
        return !hoy.isBefore(inicio) && !hoy.isAfter(fin);
    }

}
