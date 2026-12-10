package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeBindings;
import com.fasterxml.jackson.databind.type.TypeFactory;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes11.dex */
final class MethodGenericTypeResolver {
    /* JADX INFO: renamed from: a */
    static TypeBindings m64609a(Method method, JavaType javaType, TypeResolutionContext typeResolutionContext) {
        JavaType javaTypeM65400m;
        TypeVariable typeVariableM64610b;
        TypeVariable<Method>[] typeParameters = method.getTypeParameters();
        if (typeParameters.length == 0 || javaType.mo63126k().m65403p()) {
            return null;
        }
        Type genericReturnType = method.getGenericReturnType();
        if (!(genericReturnType instanceof ParameterizedType)) {
            return null;
        }
        ParameterizedType parameterizedType = (ParameterizedType) genericReturnType;
        if (!Objects.equals(javaType.m63133s(), parameterizedType.getRawType())) {
            return null;
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        ArrayList arrayList = new ArrayList(typeParameters.length);
        ArrayList arrayList2 = new ArrayList(typeParameters.length);
        for (int i3 = 0; i3 < actualTypeArguments.length; i3++) {
            TypeVariable typeVariableM64612d = m64612d(actualTypeArguments[i3]);
            if (typeVariableM64612d != null) {
                String name = typeVariableM64612d.getName();
                if (name == null || (javaTypeM65400m = javaType.mo63126k().m65400m(i3)) == null || (typeVariableM64610b = m64610b(typeParameters, name)) == null) {
                    return null;
                }
                if (m64615g(typeResolutionContext, javaTypeM65400m, typeVariableM64610b.getBounds())) {
                    int iIndexOf = arrayList.indexOf(name);
                    if (iIndexOf != -1) {
                        JavaType javaType2 = (JavaType) arrayList2.get(iIndexOf);
                        if (javaTypeM65400m.equals(javaType2)) {
                            continue;
                        } else {
                            boolean zM63111P = javaType2.m63111P(javaTypeM65400m.m63133s());
                            boolean zM63111P2 = javaTypeM65400m.m63111P(javaType2.m63133s());
                            if (!zM63111P && !zM63111P2) {
                                return null;
                            }
                            if ((zM63111P ^ zM63111P2) && zM63111P2) {
                                arrayList2.set(iIndexOf, javaTypeM65400m);
                            }
                        }
                    } else {
                        arrayList.add(name);
                        arrayList2.add(javaTypeM65400m);
                    }
                } else {
                    continue;
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return TypeBindings.m65394f(arrayList, arrayList2);
    }

    /* JADX INFO: renamed from: b */
    private static TypeVariable m64610b(TypeVariable[] typeVariableArr, String str) {
        if (typeVariableArr != null && str != null) {
            for (TypeVariable typeVariable : typeVariableArr) {
                if (str.equals(typeVariable.getName())) {
                    return typeVariable;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private static ParameterizedType m64611c(Type type) {
        if (type instanceof ParameterizedType) {
            return (ParameterizedType) type;
        }
        if (type instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) type;
            if (wildcardType.getLowerBounds().length != 0) {
                return null;
            }
            Type[] upperBounds = wildcardType.getUpperBounds();
            if (upperBounds.length == 1) {
                return m64611c(upperBounds[0]);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    private static TypeVariable m64612d(Type type) {
        if (type instanceof TypeVariable) {
            return (TypeVariable) type;
        }
        if (type instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) type;
            if (wildcardType.getLowerBounds().length != 0) {
                return null;
            }
            Type[] upperBounds = wildcardType.getUpperBounds();
            if (upperBounds.length == 1) {
                return m64612d(upperBounds[0]);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static TypeResolutionContext m64613e(Method method, JavaType javaType, TypeFactory typeFactory, TypeResolutionContext typeResolutionContext) {
        TypeBindings typeBindingsM64609a = m64609a(method, javaType, typeResolutionContext);
        return typeBindingsM64609a == null ? typeResolutionContext : new TypeResolutionContext.Basic(typeFactory, typeBindingsM64609a);
    }

    /* JADX INFO: renamed from: f */
    private static boolean m64614f(TypeResolutionContext typeResolutionContext, JavaType javaType, Type type) {
        if (!javaType.m63111P(typeResolutionContext.mo64422a(type).m63133s())) {
            return false;
        }
        ParameterizedType parameterizedTypeM64611c = m64611c(type);
        if (parameterizedTypeM64611c == null || !Objects.equals(javaType.m63133s(), parameterizedTypeM64611c.getRawType())) {
            return true;
        }
        Type[] actualTypeArguments = parameterizedTypeM64611c.getActualTypeArguments();
        TypeBindings typeBindingsMo63126k = javaType.mo63126k();
        if (typeBindingsMo63126k.m65404q() != actualTypeArguments.length) {
            return false;
        }
        for (int i3 = 0; i3 < typeBindingsMo63126k.m65404q(); i3++) {
            if (!m64614f(typeResolutionContext, typeBindingsMo63126k.m65400m(i3), actualTypeArguments[i3])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    private static boolean m64615g(TypeResolutionContext typeResolutionContext, JavaType javaType, Type[] typeArr) {
        for (Type type : typeArr) {
            if (!m64614f(typeResolutionContext, javaType, type)) {
                return false;
            }
        }
        return true;
    }
}
