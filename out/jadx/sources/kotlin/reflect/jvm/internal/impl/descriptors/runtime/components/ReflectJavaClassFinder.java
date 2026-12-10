package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaPackage;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaClassFinder implements JavaClassFinder {

    /* JADX INFO: renamed from: a */
    private final ClassLoader f177174a;

    public ReflectJavaClassFinder(ClassLoader classLoader) {
        Intrinsics.m151744j(classLoader, "classLoader");
        this.f177174a = classLoader;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder
    /* JADX INFO: renamed from: a */
    public Set mo153165a(FqName packageFqName) {
        Intrinsics.m151744j(packageFqName, "packageFqName");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder
    /* JADX INFO: renamed from: b */
    public JavaClass mo153166b(JavaClassFinder.Request request) {
        Intrinsics.m151744j(request, "request");
        ClassId classIdM153391a = request.m153391a();
        FqName fqNameM155624h = classIdM153391a.m155624h();
        Intrinsics.m151743i(fqNameM155624h, "classId.packageFqName");
        String strM155631b = classIdM153391a.m155625i().m155631b();
        Intrinsics.m151743i(strM155631b, "classId.relativeClassName.asString()");
        String strI = StringsKt.m157962I(strM155631b, '.', '$', false, 4, null);
        if (!fqNameM155624h.m155633d()) {
            strI = fqNameM155624h.m155631b() + '.' + strI;
        }
        Class clsM153168a = ReflectJavaClassFinderKt.m153168a(this.f177174a, strI);
        if (clsM153168a != null) {
            return new ReflectJavaClass(clsM153168a);
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder
    /* JADX INFO: renamed from: c */
    public JavaPackage mo153167c(FqName fqName, boolean z2) {
        Intrinsics.m151744j(fqName, "fqName");
        return new ReflectJavaPackage(fqName);
    }
}
