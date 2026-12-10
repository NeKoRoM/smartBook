package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;

/* JADX INFO: loaded from: classes13.dex */
public interface VariableDescriptor extends ValueDescriptor {
    /* JADX INFO: renamed from: B */
    boolean mo152838B();

    /* JADX INFO: renamed from: B0 */
    boolean mo152839B0();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Substitutable
    /* JADX INFO: renamed from: c */
    VariableDescriptor mo152680c(TypeSubstitutor typeSubstitutor);

    boolean isConst();

    /* JADX INFO: renamed from: t0 */
    ConstantValue mo152840t0();
}
