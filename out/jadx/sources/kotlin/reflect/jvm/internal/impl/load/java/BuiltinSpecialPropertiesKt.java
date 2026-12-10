package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes11.dex */
public final class BuiltinSpecialPropertiesKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final FqName m153372c(FqName fqName, String str) {
        FqName fqNameM155632c = fqName.m155632c(Name.m155663g(str));
        Intrinsics.m151743i(fqNameM155632c, "child(Name.identifier(name))");
        return fqNameM155632c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final FqName m153373d(FqNameUnsafe fqNameUnsafe, String str) {
        FqName fqNameM155652l = fqNameUnsafe.m155644c(Name.m155663g(str)).m155652l();
        Intrinsics.m151743i(fqNameM155652l, "child(Name.identifier(name)).toSafe()");
        return fqNameM155652l;
    }
}
