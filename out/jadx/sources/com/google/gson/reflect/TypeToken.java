package com.google.gson.reflect;

import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.TroubleshootingGuide;
import com.json.mediationsdk.metadata.C13781a;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public class TypeToken<T> {

    /* JADX INFO: renamed from: a */
    private final Class f92944a;

    /* JADX INFO: renamed from: b */
    private final Type f92945b;

    /* JADX INFO: renamed from: c */
    private final int f92946c;

    protected TypeToken() {
        Type typeM87428e = m87428e();
        this.f92945b = typeM87428e;
        this.f92944a = C$Gson$Types.m87166k(typeM87428e);
        this.f92946c = typeM87428e.hashCode();
    }

    private TypeToken(Type type) {
        Objects.requireNonNull(type);
        Type typeM87157b = C$Gson$Types.m87157b(type);
        this.f92945b = typeM87157b;
        this.f92944a = C$Gson$Types.m87166k(typeM87157b);
        this.f92946c = typeM87157b.hashCode();
    }

    /* JADX INFO: renamed from: a */
    public static TypeToken m87426a(Class cls) {
        return new TypeToken(cls);
    }

    /* JADX INFO: renamed from: b */
    public static TypeToken m87427b(Type type) {
        return new TypeToken(type);
    }

    /* JADX INFO: renamed from: e */
    private Type m87428e() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) genericSuperclass;
            if (parameterizedType.getRawType() == TypeToken.class) {
                Type typeM87157b = C$Gson$Types.m87157b(parameterizedType.getActualTypeArguments()[0]);
                if (m87429f()) {
                    m87430g(typeM87157b);
                }
                return typeM87157b;
            }
        } else if (genericSuperclass == TypeToken.class) {
            throw new IllegalStateException("TypeToken must be created with a type argument: new TypeToken<...>() {}; When using code shrinkers (ProGuard, R8, ...) make sure that generic signatures are preserved.\nSee " + TroubleshootingGuide.m87236a("type-token-raw"));
        }
        throw new IllegalStateException("Must only create direct subclasses of TypeToken");
    }

    /* JADX INFO: renamed from: f */
    private static boolean m87429f() {
        return !Objects.equals(System.getProperty("gson.allowCapturingTypeVariables"), C13781a.f101796g);
    }

    /* JADX INFO: renamed from: g */
    private static void m87430g(Type type) {
        if (type instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) type;
            throw new IllegalArgumentException("TypeToken type argument must not contain a type variable; captured type variable " + typeVariable.getName() + " declared by " + typeVariable.getGenericDeclaration() + "\nSee " + TroubleshootingGuide.m87236a("typetoken-type-variable"));
        }
        if (type instanceof GenericArrayType) {
            m87430g(((GenericArrayType) type).getGenericComponentType());
            return;
        }
        int i3 = 0;
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type ownerType = parameterizedType.getOwnerType();
            if (ownerType != null) {
                m87430g(ownerType);
            }
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            int length = actualTypeArguments.length;
            while (i3 < length) {
                m87430g(actualTypeArguments[i3]);
                i3++;
            }
            return;
        }
        if (!(type instanceof WildcardType)) {
            if (type == null) {
                throw new IllegalArgumentException("TypeToken captured `null` as type argument; probably a compiler / runtime bug");
            }
            return;
        }
        WildcardType wildcardType = (WildcardType) type;
        for (Type type2 : wildcardType.getLowerBounds()) {
            m87430g(type2);
        }
        Type[] upperBounds = wildcardType.getUpperBounds();
        int length2 = upperBounds.length;
        while (i3 < length2) {
            m87430g(upperBounds[i3]);
            i3++;
        }
    }

    /* JADX INFO: renamed from: c */
    public final Class m87431c() {
        return this.f92944a;
    }

    /* JADX INFO: renamed from: d */
    public final Type m87432d() {
        return this.f92945b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof TypeToken) && C$Gson$Types.m87161f(this.f92945b, ((TypeToken) obj).f92945b);
    }

    public final int hashCode() {
        return this.f92946c;
    }

    public final String toString() {
        return C$Gson$Types.m87176u(this.f92945b);
    }
}
