package com.google.common.reflect;

import com.google.common.collect.Sets;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
abstract class TypeVisitor {

    /* JADX INFO: renamed from: a */
    private final Set f88205a = Sets.m80990h();

    TypeVisitor() {
    }

    /* JADX INFO: renamed from: a */
    public final void m81867a(Type... typeArr) {
        for (Type type : typeArr) {
            if (type != null && this.f88205a.add(type)) {
                try {
                    if (type instanceof TypeVariable) {
                        mo81819e((TypeVariable) type);
                    } else if (type instanceof WildcardType) {
                        mo81820f((WildcardType) type);
                    } else if (type instanceof ParameterizedType) {
                        mo81818d((ParameterizedType) type);
                    } else if (type instanceof Class) {
                        mo81816b((Class) type);
                    } else {
                        if (!(type instanceof GenericArrayType)) {
                            String strValueOf = String.valueOf(type);
                            StringBuilder sb = new StringBuilder(strValueOf.length() + 14);
                            sb.append("Unknown type: ");
                            sb.append(strValueOf);
                            throw new AssertionError(sb.toString());
                        }
                        mo81817c((GenericArrayType) type);
                    }
                } catch (Throwable th) {
                    this.f88205a.remove(type);
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    void mo81816b(Class cls) {
    }

    /* JADX INFO: renamed from: c */
    void mo81817c(GenericArrayType genericArrayType) {
    }

    /* JADX INFO: renamed from: d */
    void mo81818d(ParameterizedType parameterizedType) {
    }

    /* JADX INFO: renamed from: e */
    void mo81819e(TypeVariable typeVariable) {
    }

    /* JADX INFO: renamed from: f */
    void mo81820f(WildcardType wildcardType) {
    }
}
