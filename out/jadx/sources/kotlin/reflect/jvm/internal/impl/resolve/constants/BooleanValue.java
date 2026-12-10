package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

/* JADX INFO: loaded from: classes8.dex */
public final class BooleanValue extends ConstantValue<Boolean> {
    public BooleanValue(boolean z2) {
        super(Boolean.valueOf(z2));
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public SimpleType mo156556a(ModuleDescriptor module) {
        Intrinsics.m151744j(module, "module");
        SimpleType simpleTypeM152448n = module.mo152775o().m152448n();
        Intrinsics.m151743i(simpleTypeM152448n, "module.builtIns.booleanType");
        return simpleTypeM152448n;
    }
}
