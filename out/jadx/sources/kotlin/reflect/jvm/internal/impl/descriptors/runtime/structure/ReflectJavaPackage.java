package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes8.dex */
public final class ReflectJavaPackage extends ReflectJavaElement implements JavaPackage {

    /* JADX INFO: renamed from: a */
    private final FqName f177234a;

    public ReflectJavaPackage(FqName fqName) {
        Intrinsics.m151744j(fqName, "fqName");
        this.f177234a = fqName;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage
    /* JADX INFO: renamed from: K */
    public Collection mo153297K(Function1 nameFilter) {
        Intrinsics.m151744j(nameFilter, "nameFilter");
        return CollectionsKt.m151042n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    /* JADX INFO: renamed from: c */
    public JavaAnnotation mo153234c(FqName fqName) {
        Intrinsics.m151744j(fqName, "fqName");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage
    /* JADX INFO: renamed from: d */
    public FqName mo153298d() {
        return this.f177234a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof ReflectJavaPackage) && Intrinsics.m151739e(mo153298d(), ((ReflectJavaPackage) obj).mo153298d());
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    public List getAnnotations() {
        return CollectionsKt.m151042n();
    }

    public int hashCode() {
        return mo153298d().hashCode();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage
    /* JADX INFO: renamed from: q */
    public Collection mo153299q() {
        return CollectionsKt.m151042n();
    }

    public String toString() {
        return ReflectJavaPackage.class.getName() + ": " + mo153298d();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    /* JADX INFO: renamed from: w */
    public boolean mo153241w() {
        return false;
    }
}
