package com.google.common.reflect;

import com.google.common.annotations.Beta;
import com.google.common.base.Preconditions;
import com.google.common.collect.FluentIterable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;

/* JADX INFO: loaded from: classes10.dex */
@Beta
@ElementTypesAreNonnullByDefault
public final class Parameter implements AnnotatedElement {

    /* JADX INFO: renamed from: a */
    private final Invokable f88167a;

    /* JADX INFO: renamed from: b */
    private final int f88168b;

    /* JADX INFO: renamed from: c */
    private final TypeToken f88169c;

    /* JADX INFO: renamed from: d */
    private final ImmutableList f88170d;

    public boolean equals(Object obj) {
        if (!(obj instanceof Parameter)) {
            return false;
        }
        Parameter parameter = (Parameter) obj;
        return this.f88168b == parameter.f88168b && this.f88167a.equals(parameter.f88167a);
    }

    @Override // java.lang.reflect.AnnotatedElement
    public Annotation getAnnotation(Class cls) {
        Preconditions.m79303q(cls);
        UnmodifiableIterator it = this.f88170d.iterator();
        while (it.hasNext()) {
            Annotation annotation = (Annotation) it.next();
            if (cls.isInstance(annotation)) {
                return (Annotation) cls.cast(annotation);
            }
        }
        return null;
    }

    @Override // java.lang.reflect.AnnotatedElement
    public Annotation[] getAnnotations() {
        return getDeclaredAnnotations();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public Annotation[] getAnnotationsByType(Class cls) {
        return getDeclaredAnnotationsByType(cls);
    }

    @Override // java.lang.reflect.AnnotatedElement
    public Annotation getDeclaredAnnotation(Class cls) {
        Preconditions.m79303q(cls);
        return (Annotation) FluentIterable.m80059g(this.f88170d).m80062e(cls).m80063f().mo79160f();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public Annotation[] getDeclaredAnnotations() {
        return (Annotation[]) this.f88170d.toArray(new Annotation[0]);
    }

    @Override // java.lang.reflect.AnnotatedElement
    public Annotation[] getDeclaredAnnotationsByType(Class cls) {
        return (Annotation[]) FluentIterable.m80059g(this.f88170d).m80062e(cls).m80064j(cls);
    }

    public int hashCode() {
        return this.f88168b;
    }

    @Override // java.lang.reflect.AnnotatedElement
    public boolean isAnnotationPresent(Class cls) {
        return getAnnotation(cls) != null;
    }

    public String toString() {
        String strValueOf = String.valueOf(this.f88169c);
        int i3 = this.f88168b;
        StringBuilder sb = new StringBuilder(strValueOf.length() + 15);
        sb.append(strValueOf);
        sb.append(" arg");
        sb.append(i3);
        return sb.toString();
    }
}
