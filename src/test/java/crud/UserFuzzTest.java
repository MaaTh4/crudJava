package crud;

import net.jqwik.api.*;
import org.example.crud.*;

class UserFuzzTest {

    private final UserService service = new UserService(new InMemoryUserRepository());

    @Property
    void fuzzNomeEmailIdade(
            @ForAll("nomes") String nome,
            @ForAll("emails") String email,
            @ForAll("idades") Integer idade) {

        try {
            service.create(nome, email, idade);
        } catch (Exception ignored) {
            // esperado: fail early
        }
    }

    @Provide
    Arbitrary<String> nomes() {
        return Arbitraries.strings().withCharRange(' ', '~').ofMinLength(0).ofMaxLength(200);
    }

    @Provide
    Arbitrary<String> emails() {
        return Arbitraries.strings().withCharRange(' ', '~').ofMinLength(0).ofMaxLength(200);
    }

    @Provide
    Arbitrary<Integer> idades() {
        return Arbitraries.integers().between(-1000, 2000);
    }
}