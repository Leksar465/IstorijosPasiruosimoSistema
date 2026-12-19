package lt.vbe.istorija.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.util.List;

/*
SubmitExamRequest – Egzamino pateikimo (užduočių) siuntimas. Gauname iš frontend.

 * DTO, skirtas viso egzamino atsakymams gauti iš frontend.
 * Šiuo metu bus naudojamas, kai ExamController turės
 * egzamino pateikimo POST endpointą.


Užduočių sąrašas negali būti null.
Validacija per @Valid (viduje Controller)
 */
public record SubmitExamRequest (
        @NotNull
        List<@NotNull @Valid ExamAnswerRequest> answers //Vieno egzamino užduoties atsakymas
) {
}
