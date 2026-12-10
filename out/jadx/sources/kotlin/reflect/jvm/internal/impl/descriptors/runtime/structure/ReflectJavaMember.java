package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.java.JavaVisibilities;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public abstract class ReflectJavaMember extends ReflectJavaElement implements ReflectJavaAnnotationOwner, ReflectJavaModifierListOwner, JavaMember {
    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public ReflectJavaClass mo153289C() {
        Class<?> declaringClass = mo153280Q().getDeclaringClass();
        Intrinsics.m151743i(declaringClass, "member.declaringClass");
        return new ReflectJavaClass(declaringClass);
    }

    /* JADX INFO: renamed from: Q */
    public abstract Member mo153280Q();

    /* JADX INFO: renamed from: R */
    protected final List m153291R(Type[] parameterTypes, Annotation[][] parameterAnnotations, boolean z2) throws IllegalAccessException, InvocationTargetException {
        String str;
        Intrinsics.m151744j(parameterTypes, "parameterTypes");
        Intrinsics.m151744j(parameterAnnotations, "parameterAnnotations");
        ArrayList arrayList = new ArrayList(parameterTypes.length);
        List listM153211b = Java8ParameterNamesLoader.f177198a.m153211b(mo153280Q());
        int size = listM153211b != null ? listM153211b.size() - parameterTypes.length : 0;
        int length = parameterTypes.length;
        int i3 = 0;
        while (i3 < length) {
            ReflectJavaType reflectJavaTypeM153302a = ReflectJavaType.f177239a.m153302a(parameterTypes[i3]);
            if (listM153211b != null) {
                str = (String) CollectionsKt.m151154x0(listM153211b, i3 + size);
                if (str == null) {
                    throw new IllegalStateException(("No parameter with index " + i3 + '+' + size + " (name=" + getName() + " type=" + reflectJavaTypeM153302a + ") in " + this).toString());
                }
            } else {
                str = null;
            }
            arrayList.add(new ReflectJavaValueParameter(reflectJavaTypeM153302a, parameterAnnotations[i3], str, z2 && i3 == ArraysKt.m151008w0(parameterTypes)));
            i3++;
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaAnnotationOwner
    /* JADX INFO: renamed from: a */
    public AnnotatedElement mo153233a() {
        Member memberMo153280Q = mo153280Q();
        Intrinsics.m151742h(memberMo153280Q, "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
        return (AnnotatedElement) memberMo153280Q;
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
        return (obj instanceof ReflectJavaMember) && Intrinsics.m151739e(mo153280Q(), ((ReflectJavaMember) obj).mo153280Q());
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

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaModifierListOwner
    public int getModifiers() {
        return mo153280Q().getModifiers();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaNamedElement
    public Name getName() {
        String name = mo153280Q().getName();
        Name nameM155663g = name != null ? Name.m155663g(name) : null;
        return nameM155663g == null ? SpecialNames.f178771b : nameM155663g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaModifierListOwner
    public Visibility getVisibility() {
        int modifiers = getModifiers();
        if (Modifier.isPublic(modifiers)) {
            return Visibilities.Public.f176816c;
        }
        if (Modifier.isPrivate(modifiers)) {
            return Visibilities.Private.f176813c;
        }
        if (Modifier.isProtected(modifiers)) {
            return Modifier.isStatic(modifiers) ? JavaVisibilities.ProtectedStaticVisibility.f177168c : JavaVisibilities.ProtectedAndPackage.f177167c;
        }
        return JavaVisibilities.PackageVisibility.f177166c;
    }

    public int hashCode() {
        return mo153280Q().hashCode();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaModifierListOwner
    public boolean isAbstract() {
        return Modifier.isAbstract(getModifiers());
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaModifierListOwner
    public boolean isFinal() {
        return Modifier.isFinal(getModifiers());
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaModifierListOwner
    /* JADX INFO: renamed from: l */
    public boolean mo153260l() {
        return Modifier.isStatic(getModifiers());
    }

    public String toString() {
        return getClass().getName() + ": " + mo153280Q();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    /* JADX INFO: renamed from: w */
    public boolean mo153241w() {
        return false;
    }
}
