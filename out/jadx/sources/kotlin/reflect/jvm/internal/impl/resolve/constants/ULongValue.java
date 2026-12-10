package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class ULongValue extends UnsignedValueConstant<Long> {
    public ULongValue(long j3) {
        super(Long.valueOf(j3));
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue
    /* JADX INFO: renamed from: a */
    public KotlinType mo156556a(ModuleDescriptor module) {
        Intrinsics.m151744j(module, "module");
        ClassDescriptor classDescriptorM152733a = FindClassInModuleKt.m152733a(module, StandardNames.FqNames.f176503C0);
        SimpleType simpleTypeMo152678r = classDescriptorM152733a != null ? classDescriptorM152733a.mo152678r() : null;
        return simpleTypeMo152678r == null ? ErrorUtils.m157577d(ErrorTypeKind.f180075z0, "ULong") : simpleTypeMo152678r;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue
    public String toString() {
        return ((Number) mo156566b()).longValue() + ".toULong()";
    }
}
