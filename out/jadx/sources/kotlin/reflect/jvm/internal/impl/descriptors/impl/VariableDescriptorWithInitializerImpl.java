package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes.dex */
public abstract class VariableDescriptorWithInitializerImpl extends VariableDescriptorImpl {

    /* JADX INFO: renamed from: h */
    private final boolean f177162h;

    /* JADX INFO: renamed from: i */
    protected NullableLazyValue f177163i;

    /* JADX INFO: renamed from: j */
    protected Function0 f177164j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VariableDescriptorWithInitializerImpl(DeclarationDescriptor declarationDescriptor, Annotations annotations, Name name, KotlinType kotlinType, boolean z2, SourceElement sourceElement) {
        super(declarationDescriptor, annotations, name, kotlinType, sourceElement);
        if (declarationDescriptor == null) {
            m153151S(0);
        }
        if (annotations == null) {
            m153151S(1);
        }
        if (name == null) {
            m153151S(2);
        }
        if (sourceElement == null) {
            m153151S(3);
        }
        this.f177162h = z2;
    }

    /* JADX INFO: renamed from: S */
    private static /* synthetic */ void m153151S(int i3) {
        Object[] objArr = new Object[3];
        if (i3 == 1) {
            objArr[0] = "annotations";
        } else if (i3 == 2) {
            objArr[0] = "name";
        } else if (i3 == 3) {
            objArr[0] = "source";
        } else if (i3 == 4 || i3 == 5) {
            objArr[0] = "compileTimeInitializerFactory";
        } else {
            objArr[0] = "containingDeclaration";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorWithInitializerImpl";
        if (i3 == 4) {
            objArr[2] = "setCompileTimeInitializerFactory";
        } else if (i3 != 5) {
            objArr[2] = "<init>";
        } else {
            objArr[2] = "setCompileTimeInitializer";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor
    /* JADX INFO: renamed from: B */
    public boolean mo152838B() {
        return this.f177162h;
    }

    /* JADX INFO: renamed from: H0 */
    public void m153152H0(NullableLazyValue nullableLazyValue, Function0 function0) {
        if (function0 == null) {
            m153151S(5);
        }
        this.f177164j = function0;
        if (nullableLazyValue == null) {
            nullableLazyValue = (NullableLazyValue) function0.invoke();
        }
        this.f177163i = nullableLazyValue;
    }

    /* JADX INFO: renamed from: I0 */
    public void m153153I0(Function0 function0) {
        if (function0 == null) {
            m153151S(4);
        }
        m153152H0(null, function0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor
    /* JADX INFO: renamed from: t0 */
    public ConstantValue mo152840t0() {
        NullableLazyValue nullableLazyValue = this.f177163i;
        if (nullableLazyValue != null) {
            return (ConstantValue) nullableLazyValue.invoke();
        }
        return null;
    }
}
