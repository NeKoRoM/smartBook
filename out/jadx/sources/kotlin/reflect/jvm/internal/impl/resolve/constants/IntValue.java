package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

/* JADX INFO: loaded from: classes7.dex */
public final class IntValue extends IntegerValueConstant<Integer> {
    public IntValue(int i3) {
        super(Integer.valueOf(i3));
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public SimpleType mo156556a(ModuleDescriptor module) {
        Intrinsics.m151744j(module, "module");
        SimpleType simpleTypeM152420D = module.mo152775o().m152420D();
        Intrinsics.m151743i(simpleTypeM152420D, "module.builtIns.intType");
        return simpleTypeM152420D;
    }
}
