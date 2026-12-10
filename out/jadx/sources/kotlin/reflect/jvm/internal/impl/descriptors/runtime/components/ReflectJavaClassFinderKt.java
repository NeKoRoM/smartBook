package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class ReflectJavaClassFinderKt {
    /* JADX INFO: renamed from: a */
    public static final Class m153168a(ClassLoader classLoader, String fqName) {
        Intrinsics.m151744j(classLoader, "<this>");
        Intrinsics.m151744j(fqName, "fqName");
        try {
            return Class.forName(fqName, false, classLoader);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
