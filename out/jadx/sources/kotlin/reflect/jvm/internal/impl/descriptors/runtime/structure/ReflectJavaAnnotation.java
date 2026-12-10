package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ReflectJavaAnnotation extends ReflectJavaElement implements JavaAnnotation {

    /* JADX INFO: renamed from: a */
    private final Annotation f177208a;

    public ReflectJavaAnnotation(Annotation annotation) {
        Intrinsics.m151744j(annotation, "annotation");
        this.f177208a = annotation;
    }

    /* JADX INFO: renamed from: P */
    public final Annotation m153225P() {
        return this.f177208a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public ReflectJavaClass mo153224H() {
        return new ReflectJavaClass(JvmClassMappingKt.m151690b(JvmClassMappingKt.m151689a(this.f177208a)));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation
    /* JADX INFO: renamed from: e */
    public ClassId mo153227e() {
        return ReflectClassUtilKt.m153214a(JvmClassMappingKt.m151690b(JvmClassMappingKt.m151689a(this.f177208a)));
    }

    public boolean equals(Object obj) {
        return (obj instanceof ReflectJavaAnnotation) && this.f177208a == ((ReflectJavaAnnotation) obj).f177208a;
    }

    public int hashCode() {
        return System.identityHashCode(this.f177208a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation
    /* JADX INFO: renamed from: j */
    public boolean mo153228j() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation
    /* JADX INFO: renamed from: k */
    public Collection mo153229k() throws IllegalAccessException, InvocationTargetException {
        Method[] declaredMethods = JvmClassMappingKt.m151690b(JvmClassMappingKt.m151689a(this.f177208a)).getDeclaredMethods();
        Intrinsics.m151743i(declaredMethods, "annotation.annotationClass.java.declaredMethods");
        ArrayList arrayList = new ArrayList(declaredMethods.length);
        for (Method method : declaredMethods) {
            ReflectJavaAnnotationArgument.Factory factory = ReflectJavaAnnotationArgument.f177209b;
            Object objInvoke = method.invoke(this.f177208a, null);
            Intrinsics.m151743i(objInvoke, "method.invoke(annotation)");
            arrayList.add(factory.m153231a(objInvoke, Name.m155663g(method.getName())));
        }
        return arrayList;
    }

    public String toString() {
        return ReflectJavaAnnotation.class.getName() + ": " + this.f177208a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation
    /* JADX INFO: renamed from: y */
    public boolean mo153230y() {
        return false;
    }
}
