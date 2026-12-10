package com.google.common.reflect;

import com.google.common.annotations.Beta;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@Beta
@ElementTypesAreNonnullByDefault
public abstract class Invokable<T, R> implements AnnotatedElement, Member {

    /* JADX INFO: renamed from: a */
    private final AccessibleObject f88161a;

    /* JADX INFO: renamed from: b */
    private final Member f88162b;

    /* JADX INFO: loaded from: classes11.dex */
    static class ConstructorInvokable<T> extends Invokable<T, T> {

        /* JADX INFO: renamed from: c */
        final Constructor f88163c;

        /* JADX INFO: renamed from: c */
        private boolean m81793c() {
            Class<T> declaringClass = this.f88163c.getDeclaringClass();
            if (declaringClass.getEnclosingConstructor() != null) {
                return true;
            }
            Method enclosingMethod = declaringClass.getEnclosingMethod();
            if (enclosingMethod != null) {
                return !Modifier.isStatic(enclosingMethod.getModifiers());
            }
            return (declaringClass.getEnclosingClass() == null || Modifier.isStatic(declaringClass.getModifiers())) ? false : true;
        }

        /* JADX INFO: renamed from: b */
        Type[] mo81794b() {
            Type[] genericParameterTypes = this.f88163c.getGenericParameterTypes();
            if (genericParameterTypes.length <= 0 || !m81793c()) {
                return genericParameterTypes;
            }
            Class<?>[] parameterTypes = this.f88163c.getParameterTypes();
            return (genericParameterTypes.length == parameterTypes.length && parameterTypes[0] == getDeclaringClass().getEnclosingClass()) ? (Type[]) Arrays.copyOfRange(genericParameterTypes, 1, genericParameterTypes.length) : genericParameterTypes;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static class MethodInvokable<T> extends Invokable<T, Object> {
    }

    /* JADX INFO: renamed from: a */
    public TypeToken mo81792a() {
        return TypeToken.m81842p(getDeclaringClass());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Invokable)) {
            return false;
        }
        Invokable invokable = (Invokable) obj;
        return mo81792a().equals(invokable.mo81792a()) && this.f88162b.equals(invokable.f88162b);
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final Annotation getAnnotation(Class cls) {
        return this.f88161a.getAnnotation(cls);
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final Annotation[] getAnnotations() {
        return this.f88161a.getAnnotations();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final Annotation[] getDeclaredAnnotations() {
        return this.f88161a.getDeclaredAnnotations();
    }

    @Override // java.lang.reflect.Member
    public final Class getDeclaringClass() {
        return this.f88162b.getDeclaringClass();
    }

    @Override // java.lang.reflect.Member
    public final int getModifiers() {
        return this.f88162b.getModifiers();
    }

    @Override // java.lang.reflect.Member
    public final String getName() {
        return this.f88162b.getName();
    }

    public int hashCode() {
        return this.f88162b.hashCode();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final boolean isAnnotationPresent(Class cls) {
        return this.f88161a.isAnnotationPresent(cls);
    }

    @Override // java.lang.reflect.Member
    public final boolean isSynthetic() {
        return this.f88162b.isSynthetic();
    }

    public String toString() {
        return this.f88162b.toString();
    }
}
