package kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes10.dex */
public class ArrayValue extends ConstantValue<List<? extends ConstantValue<?>>> {

    /* JADX INFO: renamed from: b */
    private final Function1 f179234b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArrayValue(List value, Function1 computeType) {
        super(value);
        Intrinsics.m151744j(value, "value");
        Intrinsics.m151744j(computeType, "computeType");
        this.f179234b = computeType;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue
    /* JADX INFO: renamed from: a */
    public KotlinType mo156556a(ModuleDescriptor module) {
        Intrinsics.m151744j(module, "module");
        KotlinType kotlinType = (KotlinType) this.f179234b.invoke(module);
        if (!KotlinBuiltIns.m152390c0(kotlinType) && !KotlinBuiltIns.m152408q0(kotlinType)) {
            KotlinBuiltIns.m152380D0(kotlinType);
        }
        return kotlinType;
    }
}
