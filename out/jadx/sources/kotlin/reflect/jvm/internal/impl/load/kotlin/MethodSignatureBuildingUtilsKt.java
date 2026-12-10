package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;

/* JADX INFO: loaded from: classes4.dex */
public final class MethodSignatureBuildingUtilsKt {
    /* JADX INFO: renamed from: a */
    public static final String m154197a(SignatureBuildingComponents signatureBuildingComponents, ClassDescriptor classDescriptor, String jvmDescriptor) {
        Intrinsics.m151744j(signatureBuildingComponents, "<this>");
        Intrinsics.m151744j(classDescriptor, "classDescriptor");
        Intrinsics.m151744j(jvmDescriptor, "jvmDescriptor");
        return signatureBuildingComponents.m154216k(MethodSignatureMappingKt.m154203f(classDescriptor), jvmDescriptor);
    }
}
