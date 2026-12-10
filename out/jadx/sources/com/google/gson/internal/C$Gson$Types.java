package com.google.gson.internal;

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
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Properties;
import okhttp3.HttpUrl;

/* JADX INFO: renamed from: com.google.gson.internal.$Gson$Types, reason: invalid class name */
/* JADX INFO: loaded from: classes7.dex */
public final class C$Gson$Types {

    /* JADX INFO: renamed from: a */
    static final Type[] f92688a = new Type[0];

    /* JADX INFO: renamed from: com.google.gson.internal.$Gson$Types$GenericArrayTypeImpl */
    /* JADX INFO: loaded from: classes13.dex */
    private static final class GenericArrayTypeImpl implements GenericArrayType, Serializable {

        /* JADX INFO: renamed from: b */
        private final Type f92689b;

        public GenericArrayTypeImpl(Type type) {
            Objects.requireNonNull(type);
            this.f92689b = C$Gson$Types.m87157b(type);
        }

        public boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && C$Gson$Types.m87161f(this, (GenericArrayType) obj);
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.f92689b;
        }

        public int hashCode() {
            return this.f92689b.hashCode();
        }

        public String toString() {
            return C$Gson$Types.m87176u(this.f92689b) + HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.$Gson$Types$ParameterizedTypeImpl */
    /* JADX INFO: loaded from: classes14.dex */
    private static final class ParameterizedTypeImpl implements ParameterizedType, Serializable {

        /* JADX INFO: renamed from: b */
        private final Type f92690b;

        /* JADX INFO: renamed from: c */
        private final Type f92691c;

        /* JADX INFO: renamed from: d */
        private final Type[] f92692d;

        public ParameterizedTypeImpl(Type type, Type type2, Type... typeArr) {
            Objects.requireNonNull(type2);
            if (type == null && C$Gson$Types.m87170o(type2)) {
                throw new IllegalArgumentException("Must specify owner type for " + type2);
            }
            this.f92690b = type == null ? null : C$Gson$Types.m87157b(type);
            this.f92691c = C$Gson$Types.m87157b(type2);
            Type[] typeArr2 = (Type[]) typeArr.clone();
            this.f92692d = typeArr2;
            int length = typeArr2.length;
            for (int i3 = 0; i3 < length; i3++) {
                Objects.requireNonNull(this.f92692d[i3]);
                C$Gson$Types.m87158c(this.f92692d[i3]);
                Type[] typeArr3 = this.f92692d;
                typeArr3[i3] = C$Gson$Types.m87157b(typeArr3[i3]);
            }
        }

        /* JADX INFO: renamed from: a */
        private static int m87177a(Object obj) {
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && C$Gson$Types.m87161f(this, (ParameterizedType) obj);
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return (Type[]) this.f92692d.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.f92690b;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f92691c;
        }

        public int hashCode() {
            return (Arrays.hashCode(this.f92692d) ^ this.f92691c.hashCode()) ^ m87177a(this.f92690b);
        }

        public String toString() {
            int length = this.f92692d.length;
            if (length == 0) {
                return C$Gson$Types.m87176u(this.f92691c);
            }
            StringBuilder sb = new StringBuilder((length + 1) * 30);
            sb.append(C$Gson$Types.m87176u(this.f92691c));
            sb.append("<");
            sb.append(C$Gson$Types.m87176u(this.f92692d[0]));
            for (int i3 = 1; i3 < length; i3++) {
                sb.append(", ");
                sb.append(C$Gson$Types.m87176u(this.f92692d[i3]));
            }
            sb.append(">");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.$Gson$Types$WildcardTypeImpl */
    /* JADX INFO: loaded from: classes5.dex */
    private static final class WildcardTypeImpl implements WildcardType, Serializable {

        /* JADX INFO: renamed from: b */
        private final Type f92693b;

        /* JADX INFO: renamed from: c */
        private final Type f92694c;

        public WildcardTypeImpl(Type[] typeArr, Type[] typeArr2) {
            C$Gson$Preconditions.m87155a(typeArr2.length <= 1);
            C$Gson$Preconditions.m87155a(typeArr.length == 1);
            if (typeArr2.length != 1) {
                Objects.requireNonNull(typeArr[0]);
                C$Gson$Types.m87158c(typeArr[0]);
                this.f92694c = null;
                this.f92693b = C$Gson$Types.m87157b(typeArr[0]);
                return;
            }
            Objects.requireNonNull(typeArr2[0]);
            C$Gson$Types.m87158c(typeArr2[0]);
            C$Gson$Preconditions.m87155a(typeArr[0] == Object.class);
            this.f92694c = C$Gson$Types.m87157b(typeArr2[0]);
            this.f92693b = Object.class;
        }

        public boolean equals(Object obj) {
            return (obj instanceof WildcardType) && C$Gson$Types.m87161f(this, (WildcardType) obj);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            Type type = this.f92694c;
            return type != null ? new Type[]{type} : C$Gson$Types.f92688a;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return new Type[]{this.f92693b};
        }

        public int hashCode() {
            Type type = this.f92694c;
            return (type != null ? type.hashCode() + 31 : 1) ^ (this.f92693b.hashCode() + 31);
        }

        public String toString() {
            if (this.f92694c != null) {
                return "? super " + C$Gson$Types.m87176u(this.f92694c);
            }
            if (this.f92693b == Object.class) {
                return "?";
            }
            return "? extends " + C$Gson$Types.m87176u(this.f92693b);
        }
    }

    /* JADX INFO: renamed from: a */
    public static GenericArrayType m87156a(Type type) {
        return new GenericArrayTypeImpl(type);
    }

    /* JADX INFO: renamed from: b */
    public static Type m87157b(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            boolean zIsArray = cls.isArray();
            Type genericArrayTypeImpl = cls;
            if (zIsArray) {
                genericArrayTypeImpl = new GenericArrayTypeImpl(m87157b(cls.getComponentType()));
            }
            return genericArrayTypeImpl;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new ParameterizedTypeImpl(parameterizedType.getOwnerType(), parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            return new GenericArrayTypeImpl(((GenericArrayType) type).getGenericComponentType());
        }
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        return new WildcardTypeImpl(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
    }

    /* JADX INFO: renamed from: c */
    static void m87158c(Type type) {
        C$Gson$Preconditions.m87155a(((type instanceof Class) && ((Class) type).isPrimitive()) ? false : true);
    }

    /* JADX INFO: renamed from: d */
    private static Class m87159d(TypeVariable typeVariable) {
        GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            return (Class) genericDeclaration;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private static boolean m87160e(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m87161f(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            return m87160e(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return m87161f(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
            return false;
        }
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
        return Objects.equals(typeVariable.getGenericDeclaration(), typeVariable2.getGenericDeclaration()) && typeVariable.getName().equals(typeVariable2.getName());
    }

    /* JADX INFO: renamed from: g */
    public static Type m87162g(Type type) {
        return type instanceof GenericArrayType ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
    }

    /* JADX INFO: renamed from: h */
    public static Type m87163h(Type type, Class cls) {
        Type typeM87167l = m87167l(type, cls, Collection.class);
        return typeM87167l instanceof ParameterizedType ? ((ParameterizedType) typeM87167l).getActualTypeArguments()[0] : Object.class;
    }

    /* JADX INFO: renamed from: i */
    private static Type m87164i(Type type, Class cls, Class cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i3 = 0; i3 < length; i3++) {
                Class<?> cls3 = interfaces[i3];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i3];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return m87164i(cls.getGenericInterfaces()[i3], interfaces[i3], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<?> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return m87164i(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    /* JADX INFO: renamed from: j */
    public static Type[] m87165j(Type type, Class cls) {
        if (type == Properties.class) {
            return new Type[]{String.class, String.class};
        }
        Type typeM87167l = m87167l(type, cls, Map.class);
        return typeM87167l instanceof ParameterizedType ? ((ParameterizedType) typeM87167l).getActualTypeArguments() : new Type[]{Object.class, Object.class};
    }

    /* JADX INFO: renamed from: k */
    public static Class m87166k(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            C$Gson$Preconditions.m87155a(rawType instanceof Class);
            return (Class) rawType;
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance((Class<?>) m87166k(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return m87166k(((WildcardType) type).getUpperBounds()[0]);
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? "null" : type.getClass().getName()));
    }

    /* JADX INFO: renamed from: l */
    private static Type m87167l(Type type, Class cls, Class cls2) {
        if (type instanceof WildcardType) {
            type = ((WildcardType) type).getUpperBounds()[0];
        }
        C$Gson$Preconditions.m87155a(cls2.isAssignableFrom(cls));
        return m87171p(type, cls, m87164i(type, cls, cls2));
    }

    /* JADX INFO: renamed from: m */
    private static int m87168m(Object[] objArr, Object obj) {
        int length = objArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (obj.equals(objArr[i3])) {
                return i3;
            }
        }
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: n */
    public static ParameterizedType m87169n(Type type, Type type2, Type... typeArr) {
        return new ParameterizedTypeImpl(type, type2, typeArr);
    }

    /* JADX INFO: renamed from: o */
    public static boolean m87170o(Type type) {
        if (!(type instanceof Class)) {
            return false;
        }
        Class cls = (Class) type;
        return (Modifier.isStatic(cls.getModifiers()) || cls.getDeclaringClass() == null) ? false : true;
    }

    /* JADX INFO: renamed from: p */
    public static Type m87171p(Type type, Class cls, Type type2) {
        return m87172q(type, cls, type2, new HashMap());
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0050  */
    /* JADX WARN: Code duplicated, block: B:32:0x0062  */
    /* JADX WARN: Code duplicated, block: B:33:0x0067  */
    /* JADX WARN: Code duplicated, block: B:35:0x006d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0083  */
    /* JADX WARN: Code duplicated, block: B:39:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0093  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:47:0x00af  */
    /* JADX WARN: Code duplicated, block: B:49:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c6 A[EDGE_INSN: B:51:0x00c6->B:61:0x00df BREAK  A[LOOP:0: B:3:0x0001->B:69:?]] */
    /* JADX WARN: Code duplicated, block: B:52:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d8 A[EDGE_INSN: B:58:0x00d8->B:61:0x00df BREAK  A[LOOP:0: B:3:0x0001->B:69:?]] */
    /* JADX WARN: Code duplicated, block: B:72:0x009d A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object, java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v13, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.reflect.ParameterizedType] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.reflect.GenericArrayType] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX INFO: renamed from: q */
    private static Type m87172q(Type type, Class cls, Type type2, Map map) {
        int i3;
        Type[] lowerBounds;
        Type[] upperBounds;
        Type typeM87172q;
        Type typeM87172q2;
        Type typeM87172q3;
        boolean z2;
        Type[] actualTypeArguments;
        int length;
        Type typeM87169n;
        Type typeM87172q4;
        Type genericComponentType;
        Type typeM87172q5;
        TypeVariable typeVariable;
        TypeVariable typeVariable2 = null;
        do {
            if (!(type2 instanceof TypeVariable)) {
                if (!(type2 instanceof Class)) {
                    if (type2 instanceof GenericArrayType) {
                        if (type2 instanceof ParameterizedType) {
                            if (type2 instanceof WildcardType) {
                                break;
                            }
                            type2 = (WildcardType) type2;
                            lowerBounds = type2.getLowerBounds();
                            upperBounds = type2.getUpperBounds();
                            if (lowerBounds.length == 1) {
                                if (upperBounds.length == 1) {
                                    break;
                                }
                                typeM87172q = m87172q(type, cls, upperBounds[0], map);
                                if (typeM87172q != upperBounds[0]) {
                                    break;
                                }
                                type2 = m87174s(typeM87172q);
                                break;
                            }
                            typeM87172q2 = m87172q(type, cls, lowerBounds[0], map);
                            if (typeM87172q2 != lowerBounds[0]) {
                                break;
                            }
                            type2 = m87175t(typeM87172q2);
                            break;
                        }
                        type2 = (ParameterizedType) type2;
                        Type ownerType = type2.getOwnerType();
                        typeM87172q3 = m87172q(type, cls, ownerType, map);
                        z2 = !m87160e(typeM87172q3, ownerType);
                        actualTypeArguments = type2.getActualTypeArguments();
                        length = actualTypeArguments.length;
                        for (i3 = 0; i3 < length; i3++) {
                            typeM87172q4 = m87172q(type, cls, actualTypeArguments[i3], map);
                            if (m87160e(typeM87172q4, actualTypeArguments[i3])) {
                                if (!z2) {
                                    actualTypeArguments = (Type[]) actualTypeArguments.clone();
                                    z2 = true;
                                }
                                actualTypeArguments[i3] = typeM87172q4;
                            }
                        }
                        if (z2) {
                            break;
                        }
                        typeM87169n = m87169n(typeM87172q3, type2.getRawType(), actualTypeArguments);
                        type2 = typeM87169n;
                        break;
                    }
                    type2 = (GenericArrayType) type2;
                    genericComponentType = type2.getGenericComponentType();
                    typeM87172q5 = m87172q(type, cls, genericComponentType, map);
                    if (m87160e(genericComponentType, typeM87172q5)) {
                        typeM87169n = m87156a(typeM87172q5);
                        type2 = typeM87169n;
                        break;
                    }
                    break;
                }
                Class cls2 = (Class) type2;
                if (!cls2.isArray()) {
                    if (type2 instanceof GenericArrayType) {
                        if (type2 instanceof ParameterizedType) {
                            if (type2 instanceof WildcardType) {
                                break;
                            }
                            type2 = (WildcardType) type2;
                            lowerBounds = type2.getLowerBounds();
                            upperBounds = type2.getUpperBounds();
                            if (lowerBounds.length == 1) {
                                if (upperBounds.length == 1) {
                                    break;
                                }
                                typeM87172q = m87172q(type, cls, upperBounds[0], map);
                                if (typeM87172q != upperBounds[0]) {
                                    break;
                                }
                                type2 = m87174s(typeM87172q);
                                break;
                            }
                            typeM87172q2 = m87172q(type, cls, lowerBounds[0], map);
                            if (typeM87172q2 != lowerBounds[0]) {
                                break;
                            }
                            type2 = m87175t(typeM87172q2);
                            break;
                        }
                        type2 = (ParameterizedType) type2;
                        Type ownerType2 = type2.getOwnerType();
                        typeM87172q3 = m87172q(type, cls, ownerType2, map);
                        z2 = !m87160e(typeM87172q3, ownerType2);
                        actualTypeArguments = type2.getActualTypeArguments();
                        length = actualTypeArguments.length;
                        while (i3 < length) {
                            typeM87172q4 = m87172q(type, cls, actualTypeArguments[i3], map);
                            if (m87160e(typeM87172q4, actualTypeArguments[i3])) {
                                if (!z2) {
                                    actualTypeArguments = (Type[]) actualTypeArguments.clone();
                                    z2 = true;
                                }
                                actualTypeArguments[i3] = typeM87172q4;
                            }
                        }
                        if (z2) {
                            break;
                        }
                        typeM87169n = m87169n(typeM87172q3, type2.getRawType(), actualTypeArguments);
                        type2 = typeM87169n;
                        break;
                    }
                    type2 = (GenericArrayType) type2;
                    genericComponentType = type2.getGenericComponentType();
                    typeM87172q5 = m87172q(type, cls, genericComponentType, map);
                    if (m87160e(genericComponentType, typeM87172q5)) {
                        break;
                    }
                    typeM87169n = m87156a(typeM87172q5);
                    type2 = typeM87169n;
                    break;
                }
                Class<?> componentType = cls2.getComponentType();
                Type typeM87172q6 = m87172q(type, cls, componentType, map);
                if (!m87160e(componentType, typeM87172q6)) {
                    typeM87169n = m87156a(typeM87172q6);
                    type2 = typeM87169n;
                    break;
                }
                type2 = cls2;
                break;
            }
            typeVariable = (TypeVariable) type2;
            Type type3 = (Type) map.get(typeVariable);
            if (type3 != null) {
                return type3 == Void.TYPE ? type2 : type3;
            }
            map.put(typeVariable, Void.TYPE);
            if (typeVariable2 == null) {
                typeVariable2 = typeVariable;
            }
            type2 = m87173r(type, cls, typeVariable);
        } while (type2 != typeVariable);
        if (typeVariable2 != null) {
            map.put(typeVariable2, type2);
        }
        return type2;
    }

    /* JADX INFO: renamed from: r */
    private static Type m87173r(Type type, Class cls, TypeVariable typeVariable) {
        Class clsM87159d = m87159d(typeVariable);
        if (clsM87159d == null) {
            return typeVariable;
        }
        Type typeM87164i = m87164i(type, cls, clsM87159d);
        if (!(typeM87164i instanceof ParameterizedType)) {
            return typeVariable;
        }
        return ((ParameterizedType) typeM87164i).getActualTypeArguments()[m87168m(clsM87159d.getTypeParameters(), typeVariable)];
    }

    /* JADX INFO: renamed from: s */
    public static WildcardType m87174s(Type type) {
        return new WildcardTypeImpl(type instanceof WildcardType ? ((WildcardType) type).getUpperBounds() : new Type[]{type}, f92688a);
    }

    /* JADX INFO: renamed from: t */
    public static WildcardType m87175t(Type type) {
        return new WildcardTypeImpl(new Type[]{Object.class}, type instanceof WildcardType ? ((WildcardType) type).getLowerBounds() : new Type[]{type});
    }

    /* JADX INFO: renamed from: u */
    public static String m87176u(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }
}
