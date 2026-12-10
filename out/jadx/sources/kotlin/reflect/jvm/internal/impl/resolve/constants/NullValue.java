package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

/* JADX INFO: loaded from: classes9.dex */
public final class NullValue extends ConstantValue<Void> {
    public NullValue() {
        super(null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public SimpleType mo156556a(ModuleDescriptor module) {
        Intrinsics.m151744j(module, "module");
        SimpleType simpleTypeM152427J = module.mo152775o().m152427J();
        Intrinsics.m151743i(simpleTypeM152427J, "module.builtIns.nullableNothingType");
        return simpleTypeM152427J;
    }
}
