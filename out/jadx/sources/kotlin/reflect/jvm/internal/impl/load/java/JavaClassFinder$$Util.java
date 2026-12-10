package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes4.dex */
public /* synthetic */ class JavaClassFinder$$Util {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ JavaPackage m153390a(JavaClassFinder javaClassFinder, FqName fqName, boolean z2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findPackage");
        }
        if ((i3 & 2) != 0) {
            z2 = true;
        }
        return javaClassFinder.mo153167c(fqName, z2);
    }
}
