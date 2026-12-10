package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class JavaTypeAttributesKt {
    /* JADX INFO: renamed from: a */
    public static final JavaTypeAttributes m153847a(TypeUsage typeUsage, boolean z2, boolean z3, TypeParameterDescriptor typeParameterDescriptor) {
        Intrinsics.m151744j(typeUsage, "<this>");
        return new JavaTypeAttributes(typeUsage, null, z3, z2, typeParameterDescriptor != null ? SetsKt.m151241d(typeParameterDescriptor) : null, null, 34, null);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ JavaTypeAttributes m153848b(TypeUsage typeUsage, boolean z2, boolean z3, TypeParameterDescriptor typeParameterDescriptor, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = false;
        }
        if ((i3 & 2) != 0) {
            z3 = false;
        }
        if ((i3 & 4) != 0) {
            typeParameterDescriptor = null;
        }
        return m153847a(typeUsage, z2, z3, typeParameterDescriptor);
    }
}
