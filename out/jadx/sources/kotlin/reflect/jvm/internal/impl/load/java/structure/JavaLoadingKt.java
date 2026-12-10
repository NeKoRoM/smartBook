package kotlin.reflect.jvm.internal.impl.load.java.structure;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes11.dex */
public final class JavaLoadingKt {
    /* JADX INFO: renamed from: a */
    private static final boolean m153891a(JavaMethod javaMethod) {
        FqName fqNameMo153257d;
        JavaValueParameter javaValueParameter = (JavaValueParameter) CollectionsKt.m151113a1(javaMethod.mo153295h());
        JavaType type = javaValueParameter != null ? javaValueParameter.getType() : null;
        JavaClassifierType javaClassifierType = type instanceof JavaClassifierType ? (JavaClassifierType) type : null;
        if (javaClassifierType == null) {
            return false;
        }
        JavaClassifier javaClassifierMo153276f = javaClassifierType.mo153276f();
        return (javaClassifierMo153276f instanceof JavaClass) && (fqNameMo153257d = ((JavaClass) javaClassifierMo153276f).mo153257d()) != null && Intrinsics.m151739e(fqNameMo153257d.m155631b(), "java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        if (r0.equals("hashCode") == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0039, code lost:
    
        if (r0.equals("toString") != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:?, code lost:
    
        return r3.mo153295h().isEmpty();
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final boolean m153892b(JavaMethod javaMethod) {
        String strM155666b = javaMethod.getName().m155666b();
        int iHashCode = strM155666b.hashCode();
        if (iHashCode != -1776922004) {
            if (iHashCode != -1295482945) {
                if (iHashCode == 147696667) {
                }
            } else if (strM155666b.equals("equals")) {
                return m153891a(javaMethod);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m153893c(JavaMember javaMember) {
        Intrinsics.m151744j(javaMember, "<this>");
        return javaMember.mo153289C().mo153250M() && (javaMember instanceof JavaMethod) && m153892b((JavaMethod) javaMember);
    }
}
