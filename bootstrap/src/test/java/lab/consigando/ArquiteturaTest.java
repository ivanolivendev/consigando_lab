package lab.consigando;

import static com.tngtech.archunit.base.DescribedPredicate.alwaysTrue;
import static com.tngtech.archunit.core.domain.JavaClass.Predicates.resideInAPackage;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
import static com.tngtech.archunit.library.dependencies.SlicesRuleDefinition.slices;

import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

/** Regras válidas para todos os módulos, inclusive os que ainda serão criados. */
@AnalyzeClasses(packages = "lab.consigando", importOptions = ImportOption.DoNotIncludeTests.class)
class ArquiteturaTest {

    @ArchTest
    static final ArchRule dominioSoConheceJava = classes()
            .that().resideInAPackage("lab.consigando.*.dominio..")
            .should().onlyDependOnClassesThat()
            .resideInAnyPackage("java..", "lab.consigando.*.dominio..");

    @ArchTest
    static final ArchRule aplicacaoNaoConheceFrameworksNemAdaptadores = classes()
            .that().resideInAPackage("lab.consigando.*.aplicacao..")
            .should().onlyDependOnClassesThat()
            .resideInAnyPackage("java..", "lab.consigando.*.dominio..", "lab.consigando.*.aplicacao..",
                    "lab.consigando.*.contrato..");

    @ArchTest
    static final ArchRule entradaNaoConheceSaida = noClasses()
            .that().resideInAPackage("..adaptador.entrada..")
            .should().dependOnClassesThat().resideInAnyPackage("..adaptador.saida..", "..aplicacao.porta.saida..");

    /** Um módulo só enxerga do outro o pacote "contrato", com o que ele decidiu tornar público. */
    @ArchTest
    static final ArchRule modulosSoSeConhecemPeloContrato = slices()
            .matching("lab.consigando.(*)..")
            .should().notDependOnEachOther()
            .ignoreDependency(alwaysTrue(), resideInAPackage("lab.consigando.*.contrato.."));
}
