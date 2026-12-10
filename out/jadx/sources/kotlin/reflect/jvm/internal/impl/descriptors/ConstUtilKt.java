package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.UnsignedTypes;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class ConstUtilKt {
    /* JADX INFO: renamed from: a */
    public static final boolean m152689a(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        return ((KotlinBuiltIns.m152410s0(kotlinType) || UnsignedTypes.m152497d(kotlinType)) && !TypeUtils.m157397l(kotlinType)) || KotlinBuiltIns.m152413v0(kotlinType);
    }
}
