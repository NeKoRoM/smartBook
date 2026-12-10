package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class ReflectJavaTypeParameter extends ReflectJavaElement implements ReflectJavaAnnotationOwner, JavaTypeParameter {

    /* JADX INFO: renamed from: a */
    private final TypeVariable f177240a;

    public ReflectJavaTypeParameter(TypeVariable typeVariable) {
        Intrinsics.m151744j(typeVariable, "typeVariable");
        this.f177240a = typeVariable;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public List getUpperBounds() {
        Type[] bounds = this.f177240a.getBounds();
        Intrinsics.m151743i(bounds, "typeVariable.bounds");
        ArrayList arrayList = new ArrayList(bounds.length);
        for (Type type : bounds) {
            arrayList.add(new ReflectJavaClassifierType(type));
        }
        ReflectJavaClassifierType reflectJavaClassifierType = (ReflectJavaClassifierType) CollectionsKt.m151113a1(arrayList);
        return Intrinsics.m151739e(reflectJavaClassifierType != null ? reflectJavaClassifierType.mo153238P() : null, Object.class) ? CollectionsKt.m151042n() : arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaAnnotationOwner
    /* JADX INFO: renamed from: a */
    public AnnotatedElement mo153233a() {
        TypeVariable typeVariable = this.f177240a;
        if (typeVariable instanceof AnnotatedElement) {
            return (AnnotatedElement) typeVariable;
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaAnnotationOwner, kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    /* JADX INFO: renamed from: c */
    public ReflectJavaAnnotation mo153234c(FqName fqName) {
        Annotation[] declaredAnnotations;
        Intrinsics.m151744j(fqName, "fqName");
        AnnotatedElement annotatedElementMo153233a = mo153233a();
        if (annotatedElementMo153233a == null || (declaredAnnotations = annotatedElementMo153233a.getDeclaredAnnotations()) == null) {
            return null;
        }
        return ReflectJavaAnnotationOwnerKt.m153235a(declaredAnnotations, fqName);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    /* JADX INFO: renamed from: c */
    public /* bridge */ /* synthetic */ JavaAnnotation mo153234c(FqName fqName) {
        return mo153234c(fqName);
    }

    public boolean equals(Object obj) {
        return (obj instanceof ReflectJavaTypeParameter) && Intrinsics.m151739e(this.f177240a, ((ReflectJavaTypeParameter) obj).f177240a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    public /* bridge */ /* synthetic */ Collection getAnnotations() {
        return getAnnotations();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaAnnotationOwner, kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    public List getAnnotations() {
        Annotation[] declaredAnnotations;
        List listM153236b;
        AnnotatedElement annotatedElementMo153233a = mo153233a();
        return (annotatedElementMo153233a == null || (declaredAnnotations = annotatedElementMo153233a.getDeclaredAnnotations()) == null || (listM153236b = ReflectJavaAnnotationOwnerKt.m153236b(declaredAnnotations)) == null) ? CollectionsKt.m151042n() : listM153236b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaNamedElement
    public Name getName() {
        Name nameM155663g = Name.m155663g(this.f177240a.getName());
        Intrinsics.m151743i(nameM155663g, "identifier(typeVariable.name)");
        return nameM155663g;
    }

    public int hashCode() {
        return this.f177240a.hashCode();
    }

    public String toString() {
        return ReflectJavaTypeParameter.class.getName() + ": " + this.f177240a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    /* JADX INFO: renamed from: w */
    public boolean mo153241w() {
        return false;
    }
}
