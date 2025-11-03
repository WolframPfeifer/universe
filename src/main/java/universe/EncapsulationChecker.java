package universe;

import org.checkerframework.common.basetype.BaseTypeVisitor;

public class EncapsulationChecker extends UniverseChecker {
    @Override
    protected BaseTypeVisitor<?> createSourceVisitor() {
        return new EncapsulationVisitor(this, new UniverseAnnotatedTypeFactory(this));
    }

    @Override
    public void initChecker() {
        super.initChecker();
    }
}
