package sandbox;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

@AnalyzeClasses(packages = "sandbox", importOptions = ImportOption.DoNotIncludeTests.class)
class ArchitectureTest {

    // [slide archunit]
    @ArchTest
    static final ArchRule only_safety_talks_to_the_device =
        noClasses()
            .that().resideOutsideOfPackages(
                "sandbox.safety..", "sandbox.device..")
            .should().dependOnClassesThat()
            .resideInAPackage("sandbox.device..")
            .because("the safety layer owns the limits");
    // [/slide]
}
