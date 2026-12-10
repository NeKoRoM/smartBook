package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

/* JADX INFO: loaded from: classes10.dex */
public final class DoubleValue extends ConstantValue<Double> {
    public DoubleValue(double d3) {
        super(Double.valueOf(d3));
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public SimpleType mo156556a(ModuleDescriptor module) {
        Intrinsics.m151744j(module, "module");
        SimpleType simpleTypeM152458z = module.mo152775o().m152458z();
        Intrinsics.m151743i(simpleTypeM152458z, "module.builtIns.doubleType");
        return simpleTypeM152458z;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue
    public String toString() {
        return ((Number) mo156566b()).doubleValue() + ".toDouble()";
    }
}
