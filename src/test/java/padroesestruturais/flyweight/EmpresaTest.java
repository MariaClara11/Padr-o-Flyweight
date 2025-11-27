package padroesestruturais.flyweight;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EmpresaTest {

    @Test
    void deveRetornarFuncionarios() {
        Empresa empresa = new Empresa();
        empresa.contratar("Carlos", "TI", "Tecnologia");
        empresa.contratar("Julia", "TI", "Tecnologia");
        empresa.contratar("Marcos", "Vendas", "Comercial");

        List<String> saida = Arrays.asList(
                "Funcionario{nome='Carlos', departamento='TI', setor='Tecnologia'}",
                "Funcionario{nome='Julia', departamento='TI', setor='Tecnologia'}",
                "Funcionario{nome='Marcos', departamento='Vendas', setor='Comercial'}"
        );

        assertEquals(saida, empresa.obterFuncionarios());
    }

    @Test
    void deveRetornarTotalDepartamentos() {
        Empresa empresa = new Empresa();
        empresa.contratar("Carlos", "TI", "Tecnologia");
        empresa.contratar("Julia", "TI", "Tecnologia");
        empresa.contratar("Marcos", "Vendas", "Comercial");

        assertEquals(2, DepartamentoFactory.getTotalDepartamentos());
    }
}
