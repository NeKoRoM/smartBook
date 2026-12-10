package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

/* JADX INFO: loaded from: classes10.dex */
public final class ShortValue extends IntegerValueConstant<Short> {
    public ShortValue(short s2) {
        super(Short.valueOf(s2));
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public SimpleType mo156556a(ModuleDescriptor module) {
        Intrinsics.m151744j(module, "module");
        SimpleType simpleTypeM152433T = module.mo152775o().m152433T();
        Intrinsics.m151743i(simpleTypeM152433T, "module.builtIns.shortType");
        return simpleTypeM152433T;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue
    public String toString() {
        return ((Number) mo156566b()).intValue() + ".toShort()";
    }
}
