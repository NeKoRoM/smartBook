package com.bykv.p040vk.openvk.preload.p054a.p056b;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Properties;
import okhttp3.HttpUrl;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.b */
/* JADX INFO: loaded from: classes7.dex */
public final class C5530b {

    /* JADX INFO: renamed from: a */
    static final Type[] f62460a = new Type[0];

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.b$a */
    static final class a implements Serializable, GenericArrayType {

        /* JADX INFO: renamed from: a */
        private final Type f62461a;

        public a(Type type) {
            this.f62461a = C5530b.m55853a(type);
        }

        public final boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && C5530b.m55858a(this, (GenericArrayType) obj);
        }

        @Override // java.lang.reflect.GenericArrayType
        public final Type getGenericComponentType() {
            return this.f62461a;
        }

        public final int hashCode() {
            return this.f62461a.hashCode();
        }

        public final String toString() {
            return C5530b.m55862c(this.f62461a) + HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
    }

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.b$b */
    /* JADX INFO: loaded from: classes2.dex */
    static final class b implements Serializable, ParameterizedType {

        /* JADX INFO: renamed from: a */
        private final Type f62462a;

        /* JADX INFO: renamed from: b */
        private final Type f62463b;

        /* JADX INFO: renamed from: c */
        private final Type[] f62464c;

        public b(Type type, Type type2, Type... typeArr) {
            if (type2 instanceof Class) {
                Class cls = (Class) type2;
                boolean z2 = true;
                boolean z3 = Modifier.isStatic(cls.getModifiers()) || cls.getEnclosingClass() == null;
                if (type == null && !z3) {
                    z2 = false;
                }
                C5514a.m55787a(z2);
            }
            this.f62462a = type == null ? null : C5530b.m55853a(type);
            this.f62463b = C5530b.m55853a(type2);
            Type[] typeArr2 = (Type[]) typeArr.clone();
            this.f62464c = typeArr2;
            int length = typeArr2.length;
            for (int i3 = 0; i3 < length; i3++) {
                C5514a.m55786a(this.f62464c[i3]);
                C5530b.m55864e(this.f62464c[i3]);
                Type[] typeArr3 = this.f62464c;
                typeArr3[i3] = C5530b.m55853a(typeArr3[i3]);
            }
        }

        public final boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && C5530b.m55858a(this, (ParameterizedType) obj);
        }

        @Override // java.lang.reflect.ParameterizedType
        public final Type[] getActualTypeArguments() {
            return (Type[]) this.f62464c.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public final Type getOwnerType() {
            return this.f62462a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public final Type getRawType() {
            return this.f62463b;
        }

        public final int hashCode() {
            return (Arrays.hashCode(this.f62464c) ^ this.f62463b.hashCode()) ^ C5530b.m55852a((Object) this.f62462a);
        }

        public final String toString() {
            int length = this.f62464c.length;
            if (length == 0) {
                return C5530b.m55862c(this.f62463b);
            }
            StringBuilder sb = new StringBuilder((length + 1) * 30);
            sb.append(C5530b.m55862c(this.f62463b));
            sb.append("<");
            sb.append(C5530b.m55862c(this.f62464c[0]));
            for (int i3 = 1; i3 < length; i3++) {
                sb.append(", ");
                sb.append(C5530b.m55862c(this.f62464c[i3]));
            }
            sb.append(">");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.b$c */
    /* JADX INFO: loaded from: classes6.dex */
    static final class c implements Serializable, WildcardType {

        /* JADX INFO: renamed from: a */
        private final Type f62465a;

        /* JADX INFO: renamed from: b */
        private final Type f62466b;

        public c(Type[] typeArr, Type[] typeArr2) {
            C5514a.m55787a(typeArr2.length <= 1);
            C5514a.m55787a(typeArr.length == 1);
            if (typeArr2.length != 1) {
                C5514a.m55786a(typeArr[0]);
                C5530b.m55864e(typeArr[0]);
                this.f62466b = null;
                this.f62465a = C5530b.m55853a(typeArr[0]);
                return;
            }
            C5514a.m55786a(typeArr2[0]);
            C5530b.m55864e(typeArr2[0]);
            C5514a.m55787a(typeArr[0] == Object.class);
            this.f62466b = C5530b.m55853a(typeArr2[0]);
            this.f62465a = Object.class;
        }

        public final boolean equals(Object obj) {
            return (obj instanceof WildcardType) && C5530b.m55858a(this, (WildcardType) obj);
        }

        @Override // java.lang.reflect.WildcardType
        public final Type[] getLowerBounds() {
            Type type = this.f62466b;
            return type != null ? new Type[]{type} : C5530b.f62460a;
        }

        @Override // java.lang.reflect.WildcardType
        public final Type[] getUpperBounds() {
            return new Type[]{this.f62465a};
        }

        public final int hashCode() {
            Type type = this.f62466b;
            return (type != null ? type.hashCode() + 31 : 1) ^ (this.f62465a.hashCode() + 31);
        }

        public final String toString() {
            if (this.f62466b != null) {
                return "? super " + C5530b.m55862c(this.f62466b);
            }
            if (this.f62465a == Object.class) {
                return "?";
            }
            return "? extends " + C5530b.m55862c(this.f62465a);
        }
    }

    /* JADX INFO: renamed from: a */
    static int m55852a(Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static Type m55853a(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            boolean zIsArray = cls.isArray();
            Type aVar = cls;
            if (zIsArray) {
                aVar = new a(m55853a((Type) cls.getComponentType()));
            }
            return aVar;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new b(parameterizedType.getOwnerType(), parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            return new a(((GenericArrayType) type).getGenericComponentType());
        }
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        return new c(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
    }

    /* JADX INFO: renamed from: a */
    public static Type m55854a(Type type, Class<?> cls) {
        Type typeM55860b = m55860b(type, cls, Collection.class);
        if (typeM55860b instanceof WildcardType) {
            typeM55860b = ((WildcardType) typeM55860b).getUpperBounds()[0];
        }
        return typeM55860b instanceof ParameterizedType ? ((ParameterizedType) typeM55860b).getActualTypeArguments()[0] : Object.class;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0037 A[LOOP:2: B:19:0x0037->B:28:0x0051, LOOP_START, PHI: r5
      0x0037: PHI (r5v2 java.lang.Class<?>) = (r5v1 java.lang.Class<?>), (r5v4 java.lang.Class<?>) binds: [B:18:0x0035, B:28:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x003b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0046  */
    /* JADX WARN: Code duplicated, block: B:28:0x0051 A[LOOP:2: B:19:0x0037->B:28:0x0051, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x0053 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0041 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x004c A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    private static Type m55855a(Type type, Class<?> cls, Class<?> cls2) {
        Class<?> superclass;
        Type genericSuperclass;
        while (cls2 != cls) {
            if (!cls2.isInterface()) {
                if (!cls.isInterface()) {
                    while (cls != Object.class) {
                        superclass = cls.getSuperclass();
                        if (superclass == cls2) {
                            return cls.getGenericSuperclass();
                        }
                        if (cls2.isAssignableFrom(superclass)) {
                            genericSuperclass = cls.getGenericSuperclass();
                        } else {
                            cls = superclass;
                        }
                    }
                }
                return cls2;
            }
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    if (!cls.isInterface()) {
                        while (cls != Object.class) {
                            superclass = cls.getSuperclass();
                            if (superclass == cls2) {
                                return cls.getGenericSuperclass();
                            }
                            if (cls2.isAssignableFrom(superclass)) {
                                genericSuperclass = cls.getGenericSuperclass();
                            } else {
                                cls = superclass;
                            }
                        }
                    }
                    return cls2;
                }
                Class<?> cls3 = interfaces[i3];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i3];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    genericSuperclass = cls.getGenericInterfaces()[i3];
                    superclass = interfaces[i3];
                } else {
                    i3++;
                }
            }
            Type type2 = genericSuperclass;
            cls = superclass;
            type = type2;
        }
        return type;
    }

    /* JADX INFO: renamed from: a */
    public static Type m55856a(Type type, Class<?> cls, Type type2) {
        return m55857a(type, cls, type2, new HashSet());
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX INFO: renamed from: a */
    private static Type m55857a(Type type, Class<?> cls, Type type2, Collection<TypeVariable> collection) {
        while (type2 instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) type2;
            if (collection.contains(typeVariable)) {
                return type2;
            }
            collection.add(typeVariable);
            GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
            Class cls2 = genericDeclaration instanceof Class ? (Class) genericDeclaration : null;
            if (cls2 != null) {
                Type typeM55855a = m55855a(type, cls, (Class<?>) cls2);
                if (typeM55855a instanceof ParameterizedType) {
                    TypeVariable[] typeParameters = cls2.getTypeParameters();
                    int length = typeParameters.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            throw new NoSuchElementException();
                        }
                        if (typeVariable.equals(typeParameters[i3])) {
                            type2 = ((ParameterizedType) typeM55855a).getActualTypeArguments()[i3];
                            break;
                        }
                        i3++;
                    }
                } else {
                    type2 = typeVariable;
                }
            } else {
                type2 = typeVariable;
            }
            if (type2 == typeVariable) {
                return type2;
            }
        }
        if (type2 instanceof Class) {
            Class cls3 = (Class) type2;
            if (cls3.isArray()) {
                Class<?> componentType = cls3.getComponentType();
                Type typeM55857a = m55857a(type, cls, componentType, collection);
                return componentType == typeM55857a ? cls3 : m55865f(typeM55857a);
            }
        }
        if (type2 instanceof GenericArrayType) {
            GenericArrayType genericArrayType = (GenericArrayType) type2;
            Type genericComponentType = genericArrayType.getGenericComponentType();
            Type typeM55857a2 = m55857a(type, cls, genericComponentType, collection);
            return genericComponentType == typeM55857a2 ? genericArrayType : m55865f(typeM55857a2);
        }
        if (type2 instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type2;
            Type ownerType = parameterizedType.getOwnerType();
            Type typeM55857a3 = m55857a(type, cls, ownerType, collection);
            boolean z2 = typeM55857a3 != ownerType;
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            int length2 = actualTypeArguments.length;
            for (int i4 = 0; i4 < length2; i4++) {
                Type typeM55857a4 = m55857a(type, cls, actualTypeArguments[i4], collection);
                if (typeM55857a4 != actualTypeArguments[i4]) {
                    if (!z2) {
                        actualTypeArguments = (Type[]) actualTypeArguments.clone();
                        z2 = true;
                    }
                    actualTypeArguments[i4] = typeM55857a4;
                }
            }
            return z2 ? new b(typeM55857a3, parameterizedType.getRawType(), actualTypeArguments) : parameterizedType;
        }
        boolean z3 = type2 instanceof WildcardType;
        Type type3 = type2;
        if (z3) {
            WildcardType wildcardType = (WildcardType) type2;
            Type[] lowerBounds = wildcardType.getLowerBounds();
            Type[] upperBounds = wildcardType.getUpperBounds();
            if (lowerBounds.length == 1) {
                Type typeM55857a5 = m55857a(type, cls, lowerBounds[0], collection);
                type3 = wildcardType;
                if (typeM55857a5 != lowerBounds[0]) {
                    return new c(new Type[]{Object.class}, typeM55857a5 instanceof WildcardType ? ((WildcardType) typeM55857a5).getLowerBounds() : new Type[]{typeM55857a5});
                }
            } else {
                type3 = wildcardType;
                if (upperBounds.length == 1) {
                    Type typeM55857a6 = m55857a(type, cls, upperBounds[0], collection);
                    type3 = wildcardType;
                    if (typeM55857a6 != upperBounds[0]) {
                        return new c(typeM55857a6 instanceof WildcardType ? ((WildcardType) typeM55857a6).getUpperBounds() : new Type[]{typeM55857a6}, f62460a);
                    }
                }
            }
        }
        return type3;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m55858a(Type type, Type type2) {
        while (type != type2) {
            if (type instanceof Class) {
                return type.equals(type2);
            }
            if (type instanceof ParameterizedType) {
                if (!(type2 instanceof ParameterizedType)) {
                    return false;
                }
                ParameterizedType parameterizedType = (ParameterizedType) type;
                ParameterizedType parameterizedType2 = (ParameterizedType) type2;
                Type ownerType = parameterizedType.getOwnerType();
                Type ownerType2 = parameterizedType2.getOwnerType();
                return (ownerType == ownerType2 || (ownerType != null && ownerType.equals(ownerType2))) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
            }
            if (!(type instanceof GenericArrayType)) {
                if (type instanceof WildcardType) {
                    if (!(type2 instanceof WildcardType)) {
                        return false;
                    }
                    WildcardType wildcardType = (WildcardType) type;
                    WildcardType wildcardType2 = (WildcardType) type2;
                    return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
                }
                if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
                    return false;
                }
                TypeVariable typeVariable = (TypeVariable) type;
                TypeVariable typeVariable2 = (TypeVariable) type2;
                return typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName());
            }
            if (!(type2 instanceof GenericArrayType)) {
                return false;
            }
            type = ((GenericArrayType) type).getGenericComponentType();
            type2 = ((GenericArrayType) type2).getGenericComponentType();
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static Class<?> m55859b(Type type) {
        while (!(type instanceof Class)) {
            if (type instanceof ParameterizedType) {
                Type rawType = ((ParameterizedType) type).getRawType();
                C5514a.m55787a(rawType instanceof Class);
                return (Class) rawType;
            }
            if (type instanceof GenericArrayType) {
                return Array.newInstance(m55859b(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
            }
            if (type instanceof TypeVariable) {
                return Object.class;
            }
            if (!(type instanceof WildcardType)) {
                throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? "null" : type.getClass().getName()));
            }
            type = ((WildcardType) type).getUpperBounds()[0];
        }
        return (Class) type;
    }

    /* JADX INFO: renamed from: b */
    private static Type m55860b(Type type, Class<?> cls, Class<?> cls2) {
        if (type instanceof WildcardType) {
            type = ((WildcardType) type).getUpperBounds()[0];
        }
        C5514a.m55787a(cls2.isAssignableFrom(cls));
        return m55856a(type, cls, m55855a(type, cls, cls2));
    }

    /* JADX INFO: renamed from: b */
    public static Type[] m55861b(Type type, Class<?> cls) {
        if (type == Properties.class) {
            return new Type[]{String.class, String.class};
        }
        Type typeM55860b = m55860b(type, cls, Map.class);
        return typeM55860b instanceof ParameterizedType ? ((ParameterizedType) typeM55860b).getActualTypeArguments() : new Type[]{Object.class, Object.class};
    }

    /* JADX INFO: renamed from: c */
    public static String m55862c(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    /* JADX INFO: renamed from: d */
    public static Type m55863d(Type type) {
        return type instanceof GenericArrayType ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
    }

    /* JADX INFO: renamed from: e */
    static void m55864e(Type type) {
        C5514a.m55787a(((type instanceof Class) && ((Class) type).isPrimitive()) ? false : true);
    }

    /* JADX INFO: renamed from: f */
    private static GenericArrayType m55865f(Type type) {
        return new a(type);
    }
}
