package org.apache.commons.lang3.reflect;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import okhttp3.HttpUrl;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.ClassUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.Validate;
import org.apache.commons.lang3.builder.Builder;

/* JADX INFO: loaded from: classes4.dex */
public class TypeUtils {

    /* JADX INFO: renamed from: a */
    public static final WildcardType f185701a = m163387K().m163416b(Object.class).m163415a();

    private static final class GenericArrayTypeImpl implements GenericArrayType {

        /* JADX INFO: renamed from: b */
        private final Type f185702b;

        public boolean equals(Object obj) {
            return obj == this || ((obj instanceof GenericArrayType) && TypeUtils.m163396h(this, (GenericArrayType) obj));
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.f185702b;
        }

        public int hashCode() {
            return this.f185702b.hashCode() | 1072;
        }

        public String toString() {
            return TypeUtils.m163384H(this);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class ParameterizedTypeImpl implements ParameterizedType {

        /* JADX INFO: renamed from: b */
        private final Class f185703b;

        /* JADX INFO: renamed from: c */
        private final Type f185704c;

        /* JADX INFO: renamed from: d */
        private final Type[] f185705d;

        public boolean equals(Object obj) {
            return obj == this || ((obj instanceof ParameterizedType) && TypeUtils.m163397i(this, (ParameterizedType) obj));
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return (Type[]) this.f185705d.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.f185704c;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f185703b;
        }

        public int hashCode() {
            return ((((this.f185703b.hashCode() | 1136) << 4) | Objects.hashCode(this.f185704c)) << 8) | Arrays.hashCode(this.f185705d);
        }

        public String toString() {
            return TypeUtils.m163384H(this);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static class WildcardTypeBuilder implements Builder<WildcardType> {

        /* JADX INFO: renamed from: b */
        private Type[] f185706b;

        /* JADX INFO: renamed from: c */
        private Type[] f185707c;

        private WildcardTypeBuilder() {
        }

        /* JADX INFO: renamed from: a */
        public WildcardType m163415a() {
            return new WildcardTypeImpl(this.f185706b, this.f185707c);
        }

        /* JADX INFO: renamed from: b */
        public WildcardTypeBuilder m163416b(Type... typeArr) {
            this.f185706b = typeArr;
            return this;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static final class WildcardTypeImpl implements WildcardType {

        /* JADX INFO: renamed from: b */
        private final Type[] f185708b;

        /* JADX INFO: renamed from: c */
        private final Type[] f185709c;

        private WildcardTypeImpl(Type[] typeArr, Type[] typeArr2) {
            Type[] typeArr3 = ArrayUtils.f185294w;
            this.f185708b = (Type[]) ObjectUtils.m163078a(typeArr, typeArr3);
            this.f185709c = (Type[]) ObjectUtils.m163078a(typeArr2, typeArr3);
        }

        public boolean equals(Object obj) {
            return obj == this || ((obj instanceof WildcardType) && TypeUtils.m163399k(this, (WildcardType) obj));
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            return (Type[]) this.f185709c.clone();
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return (Type[]) this.f185708b.clone();
        }

        public int hashCode() {
            return ((Arrays.hashCode(this.f185708b) | 18688) << 8) | Arrays.hashCode(this.f185709c);
        }

        public String toString() {
            return TypeUtils.m163384H(this);
        }
    }

    /* JADX INFO: renamed from: A */
    private static boolean m163377A(Type type, Type type2, Map map) {
        if (type2 == null || (type2 instanceof Class)) {
            return m163411w(type, (Class) type2);
        }
        if (type2 instanceof ParameterizedType) {
            return m163413y(type, (ParameterizedType) type2, map);
        }
        if (type2 instanceof GenericArrayType) {
            return m163412x(type, (GenericArrayType) type2, map);
        }
        if (type2 instanceof WildcardType) {
            return m163379C(type, (WildcardType) type2, map);
        }
        if (type2 instanceof TypeVariable) {
            return m163378B(type, (TypeVariable) type2, map);
        }
        throw new IllegalStateException("found an unhandled type: " + type2);
    }

    /* JADX INFO: renamed from: B */
    private static boolean m163378B(Type type, TypeVariable typeVariable, Map map) {
        if (type == null) {
            return true;
        }
        if (typeVariable == null) {
            return false;
        }
        if (typeVariable.equals(type)) {
            return true;
        }
        if (type instanceof TypeVariable) {
            for (Type type2 : m163404p((TypeVariable) type)) {
                if (m163378B(type2, typeVariable, map)) {
                    return true;
                }
            }
        }
        if ((type instanceof Class) || (type instanceof ParameterizedType) || (type instanceof GenericArrayType) || (type instanceof WildcardType)) {
            return false;
        }
        throw new IllegalStateException("found an unhandled type: " + type);
    }

    /* JADX INFO: renamed from: C */
    private static boolean m163379C(Type type, WildcardType wildcardType, Map map) {
        if (type == null) {
            return true;
        }
        if (wildcardType == null) {
            return false;
        }
        if (wildcardType.equals(type)) {
            return true;
        }
        Type[] typeArrM163406r = m163406r(wildcardType);
        Type[] typeArrM163405q = m163405q(wildcardType);
        if (!(type instanceof WildcardType)) {
            for (Type type2 : typeArrM163406r) {
                if (!m163377A(type, m163382F(type2, map), map)) {
                    return false;
                }
            }
            for (Type type3 : typeArrM163405q) {
                if (!m163377A(m163382F(type3, map), type, map)) {
                    return false;
                }
            }
            return true;
        }
        WildcardType wildcardType2 = (WildcardType) type;
        Type[] typeArrM163406r2 = m163406r(wildcardType2);
        Type[] typeArrM163405q2 = m163405q(wildcardType2);
        for (Type type4 : typeArrM163406r) {
            Type typeM163382F = m163382F(type4, map);
            for (Type type5 : typeArrM163406r2) {
                if (!m163377A(type5, typeM163382F, map)) {
                    return false;
                }
            }
        }
        for (Type type6 : typeArrM163405q) {
            Type typeM163382F2 = m163382F(type6, map);
            for (Type type7 : typeArrM163405q2) {
                if (!m163377A(typeM163382F2, type7, map)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: D */
    public static Type[] m163380D(Type[] typeArr) {
        Validate.m163128p(typeArr, "bounds", new Object[0]);
        if (typeArr.length < 2) {
            return typeArr;
        }
        HashSet hashSet = new HashSet(typeArr.length);
        for (Type type : typeArr) {
            int length = typeArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    hashSet.add(type);
                    break;
                }
                Type type2 = typeArr[i3];
                if (type != type2 && m163377A(type2, type, null)) {
                    break;
                }
                i3++;
            }
        }
        return (Type[]) hashSet.toArray(ArrayUtils.f185294w);
    }

    /* JADX INFO: renamed from: E */
    private static String m163381E(ParameterizedType parameterizedType) {
        StringBuilder sb = new StringBuilder();
        Type ownerType = parameterizedType.getOwnerType();
        Class cls = (Class) parameterizedType.getRawType();
        if (ownerType == null) {
            sb.append(cls.getName());
        } else {
            if (ownerType instanceof Class) {
                sb.append(((Class) ownerType).getName());
            } else {
                sb.append(ownerType.toString());
            }
            sb.append('.');
            sb.append(cls.getSimpleName());
        }
        int[] iArrM163401m = m163401m(parameterizedType);
        if (iArrM163401m.length > 0) {
            m163393e(sb, iArrM163401m, parameterizedType.getActualTypeArguments());
        } else {
            sb.append('<');
            m163392d(sb, ", ", parameterizedType.getActualTypeArguments()).append('>');
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: F */
    private static Type m163382F(Type type, Map map) {
        if (!(type instanceof TypeVariable) || map == null) {
            return type;
        }
        Type type2 = (Type) map.get(type);
        if (type2 != null) {
            return type2;
        }
        throw new IllegalArgumentException("missing assignment type for type variable " + type);
    }

    /* JADX INFO: renamed from: G */
    private static String m163383G(Object obj) {
        return obj instanceof Type ? m163384H((Type) obj) : obj.toString();
    }

    /* JADX INFO: renamed from: H */
    public static String m163384H(Type type) {
        Validate.m163127o(type);
        if (type instanceof Class) {
            return m163394f((Class) type);
        }
        if (type instanceof ParameterizedType) {
            return m163381E((ParameterizedType) type);
        }
        if (type instanceof WildcardType) {
            return m163388L((WildcardType) type);
        }
        if (type instanceof TypeVariable) {
            return m163385I((TypeVariable) type);
        }
        if (type instanceof GenericArrayType) {
            return m163402n((GenericArrayType) type);
        }
        throw new IllegalArgumentException(ObjectUtils.m163080c(type));
    }

    /* JADX INFO: renamed from: I */
    private static String m163385I(TypeVariable typeVariable) {
        StringBuilder sb = new StringBuilder(typeVariable.getName());
        Type[] bounds = typeVariable.getBounds();
        if (bounds.length > 0 && (bounds.length != 1 || !Object.class.equals(bounds[0]))) {
            sb.append(" extends ");
            m163392d(sb, " & ", typeVariable.getBounds());
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: J */
    private static Type m163386J(TypeVariable typeVariable, Map map) {
        Type type;
        while (true) {
            type = (Type) map.get(typeVariable);
            if (!(type instanceof TypeVariable) || type.equals(typeVariable)) {
                break;
            }
            typeVariable = (TypeVariable) type;
        }
        return type;
    }

    /* JADX INFO: renamed from: K */
    public static WildcardTypeBuilder m163387K() {
        return new WildcardTypeBuilder();
    }

    /* JADX INFO: renamed from: L */
    private static String m163388L(WildcardType wildcardType) {
        StringBuilder sb = new StringBuilder();
        sb.append('?');
        Type[] lowerBounds = wildcardType.getLowerBounds();
        Type[] upperBounds = wildcardType.getUpperBounds();
        if (lowerBounds.length > 1 || (lowerBounds.length == 1 && lowerBounds[0] != null)) {
            sb.append(" super ");
            m163392d(sb, " & ", lowerBounds);
        } else if (upperBounds.length > 1 || (upperBounds.length == 1 && !Object.class.equals(upperBounds[0]))) {
            sb.append(" extends ");
            m163392d(sb, " & ", upperBounds);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    private static StringBuilder m163392d(StringBuilder sb, String str, Object... objArr) {
        Validate.m163125m(Validate.m163122j(objArr));
        if (objArr.length > 0) {
            sb.append(m163383G(objArr[0]));
            for (int i3 = 1; i3 < objArr.length; i3++) {
                sb.append(str);
                sb.append(m163383G(objArr[i3]));
            }
        }
        return sb;
    }

    /* JADX INFO: renamed from: e */
    private static void m163393e(StringBuilder sb, int[] iArr, Type[] typeArr) {
        for (int i3 = 0; i3 < iArr.length; i3++) {
            sb.append('<');
            m163392d(sb, ", ", typeArr[i3].toString()).append('>');
        }
        Type[] typeArr2 = (Type[]) ArrayUtils.m163036r(typeArr, iArr);
        if (typeArr2.length > 0) {
            sb.append('<');
            m163392d(sb, ", ", typeArr2).append('>');
        }
    }

    /* JADX INFO: renamed from: f */
    private static String m163394f(Class cls) {
        if (cls.isArray()) {
            return m163384H(cls.getComponentType()) + HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb = new StringBuilder();
        if (cls.getEnclosingClass() != null) {
            sb.append(m163394f(cls.getEnclosingClass()));
            sb.append('.');
            sb.append(cls.getSimpleName());
        } else {
            sb.append(cls.getName());
        }
        if (cls.getTypeParameters().length > 0) {
            sb.append('<');
            m163392d(sb, ", ", cls.getTypeParameters());
            sb.append('>');
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: g */
    private static boolean m163395g(TypeVariable typeVariable, ParameterizedType parameterizedType) {
        return ArrayUtils.m163023e(typeVariable.getBounds(), parameterizedType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static boolean m163396h(GenericArrayType genericArrayType, Type type) {
        return (type instanceof GenericArrayType) && m163398j(genericArrayType.getGenericComponentType(), ((GenericArrayType) type).getGenericComponentType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static boolean m163397i(ParameterizedType parameterizedType, Type type) {
        if (!(type instanceof ParameterizedType)) {
            return false;
        }
        ParameterizedType parameterizedType2 = (ParameterizedType) type;
        if (m163398j(parameterizedType.getRawType(), parameterizedType2.getRawType()) && m163398j(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType())) {
            return m163400l(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m163398j(Type type, Type type2) {
        if (Objects.equals(type, type2)) {
            return true;
        }
        if (type instanceof ParameterizedType) {
            return m163397i((ParameterizedType) type, type2);
        }
        if (type instanceof GenericArrayType) {
            return m163396h((GenericArrayType) type, type2);
        }
        if (type instanceof WildcardType) {
            return m163399k((WildcardType) type, type2);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static boolean m163399k(WildcardType wildcardType, Type type) {
        if (!(type instanceof WildcardType)) {
            return false;
        }
        WildcardType wildcardType2 = (WildcardType) type;
        return m163400l(m163405q(wildcardType), m163405q(wildcardType2)) && m163400l(m163406r(wildcardType), m163406r(wildcardType2));
    }

    /* JADX INFO: renamed from: l */
    private static boolean m163400l(Type[] typeArr, Type[] typeArr2) {
        if (typeArr.length != typeArr2.length) {
            return false;
        }
        for (int i3 = 0; i3 < typeArr.length; i3++) {
            if (!m163398j(typeArr[i3], typeArr2[i3])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    private static int[] m163401m(ParameterizedType parameterizedType) {
        Type[] typeArr = (Type[]) Arrays.copyOf(parameterizedType.getActualTypeArguments(), parameterizedType.getActualTypeArguments().length);
        int[] iArrM163019a = new int[0];
        for (int i3 = 0; i3 < typeArr.length; i3++) {
            Type type = typeArr[i3];
            if ((type instanceof TypeVariable) && m163395g((TypeVariable) type, parameterizedType)) {
                iArrM163019a = ArrayUtils.m163019a(iArrM163019a, i3);
            }
        }
        return iArrM163019a;
    }

    /* JADX INFO: renamed from: n */
    private static String m163402n(GenericArrayType genericArrayType) {
        return String.format("%s[]", m163384H(genericArrayType.getGenericComponentType()));
    }

    /* JADX INFO: renamed from: o */
    private static Type m163403o(Class cls, Class cls2) {
        Class clsM163407s;
        if (cls2.isInterface()) {
            Type type = null;
            for (Type type2 : cls.getGenericInterfaces()) {
                if (type2 instanceof ParameterizedType) {
                    clsM163407s = m163407s((ParameterizedType) type2);
                } else {
                    if (!(type2 instanceof Class)) {
                        throw new IllegalStateException("Unexpected generic interface type found: " + type2);
                    }
                    clsM163407s = (Class) type2;
                }
                if (m163411w(clsM163407s, cls2) && m163414z(type, clsM163407s)) {
                    type = type2;
                }
            }
            if (type != null) {
                return type;
            }
        }
        return cls.getGenericSuperclass();
    }

    /* JADX INFO: renamed from: p */
    public static Type[] m163404p(TypeVariable typeVariable) {
        Validate.m163128p(typeVariable, "typeVariable", new Object[0]);
        Type[] bounds = typeVariable.getBounds();
        return bounds.length == 0 ? new Type[]{Object.class} : m163380D(bounds);
    }

    /* JADX INFO: renamed from: q */
    public static Type[] m163405q(WildcardType wildcardType) {
        Validate.m163128p(wildcardType, "wildcardType", new Object[0]);
        Type[] lowerBounds = wildcardType.getLowerBounds();
        return lowerBounds.length == 0 ? new Type[]{null} : lowerBounds;
    }

    /* JADX INFO: renamed from: r */
    public static Type[] m163406r(WildcardType wildcardType) {
        Validate.m163128p(wildcardType, "wildcardType", new Object[0]);
        Type[] upperBounds = wildcardType.getUpperBounds();
        return upperBounds.length == 0 ? new Type[]{Object.class} : m163380D(upperBounds);
    }

    /* JADX INFO: renamed from: s */
    private static Class m163407s(ParameterizedType parameterizedType) {
        Type rawType = parameterizedType.getRawType();
        if (rawType instanceof Class) {
            return (Class) rawType;
        }
        throw new IllegalStateException("Wait... What!? Type of rawType: " + rawType);
    }

    /* JADX INFO: renamed from: t */
    private static Map m163408t(Class cls, Class cls2, Map map) {
        if (!m163411w(cls, cls2)) {
            return null;
        }
        if (cls.isPrimitive()) {
            if (cls2.isPrimitive()) {
                return new HashMap();
            }
            cls = ClassUtils.m163068j(cls);
        }
        HashMap map2 = map == null ? new HashMap() : new HashMap(map);
        return cls2.equals(cls) ? map2 : m163410v(m163403o(cls, cls2), cls2, map2);
    }

    /* JADX INFO: renamed from: u */
    private static Map m163409u(ParameterizedType parameterizedType, Class cls, Map map) {
        Map map2;
        Class clsM163407s = m163407s(parameterizedType);
        if (!m163411w(clsM163407s, cls)) {
            return null;
        }
        Type ownerType = parameterizedType.getOwnerType();
        if (ownerType instanceof ParameterizedType) {
            ParameterizedType parameterizedType2 = (ParameterizedType) ownerType;
            map2 = m163409u(parameterizedType2, m163407s(parameterizedType2), map);
        } else {
            map2 = map == null ? new HashMap() : new HashMap(map);
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        TypeVariable[] typeParameters = clsM163407s.getTypeParameters();
        for (int i3 = 0; i3 < typeParameters.length; i3++) {
            Type type = actualTypeArguments[i3];
            map2.put(typeParameters[i3], map2.getOrDefault(type, type));
        }
        return cls.equals(clsM163407s) ? map2 : m163410v(m163403o(clsM163407s, cls), cls, map2);
    }

    /* JADX INFO: renamed from: v */
    private static Map m163410v(Type type, Class cls, Map map) {
        if (type instanceof Class) {
            return m163408t((Class) type, cls, map);
        }
        if (type instanceof ParameterizedType) {
            return m163409u((ParameterizedType) type, cls, map);
        }
        if (type instanceof GenericArrayType) {
            Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
            if (cls.isArray()) {
                cls = cls.getComponentType();
            }
            return m163410v(genericComponentType, cls, map);
        }
        int i3 = 0;
        if (type instanceof WildcardType) {
            Type[] typeArrM163406r = m163406r((WildcardType) type);
            int length = typeArrM163406r.length;
            while (i3 < length) {
                Type type2 = typeArrM163406r[i3];
                if (m163411w(type2, cls)) {
                    return m163410v(type2, cls, map);
                }
                i3++;
            }
            return null;
        }
        if (!(type instanceof TypeVariable)) {
            throw new IllegalStateException("found an unhandled type: " + type);
        }
        Type[] typeArrM163404p = m163404p((TypeVariable) type);
        int length2 = typeArrM163404p.length;
        while (i3 < length2) {
            Type type3 = typeArrM163404p[i3];
            if (m163411w(type3, cls)) {
                return m163410v(type3, cls, map);
            }
            i3++;
        }
        return null;
    }

    /* JADX INFO: renamed from: w */
    private static boolean m163411w(Type type, Class cls) {
        if (type == null) {
            return cls == null || !cls.isPrimitive();
        }
        if (cls == null) {
            return false;
        }
        if (cls.equals(type)) {
            return true;
        }
        if (type instanceof Class) {
            return ClassUtils.m163064f((Class) type, cls);
        }
        if (type instanceof ParameterizedType) {
            return m163411w(m163407s((ParameterizedType) type), cls);
        }
        if (type instanceof TypeVariable) {
            for (Type type2 : ((TypeVariable) type).getBounds()) {
                if (m163411w(type2, cls)) {
                    return true;
                }
            }
            return false;
        }
        if (type instanceof GenericArrayType) {
            if (cls.equals(Object.class)) {
                return true;
            }
            return cls.isArray() && m163411w(((GenericArrayType) type).getGenericComponentType(), cls.getComponentType());
        }
        if (type instanceof WildcardType) {
            return false;
        }
        throw new IllegalStateException("found an unhandled type: " + type);
    }

    /* JADX INFO: renamed from: x */
    private static boolean m163412x(Type type, GenericArrayType genericArrayType, Map map) {
        if (type == null) {
            return true;
        }
        if (genericArrayType == null) {
            return false;
        }
        if (genericArrayType.equals(type)) {
            return true;
        }
        Type genericComponentType = genericArrayType.getGenericComponentType();
        if (type instanceof Class) {
            Class cls = (Class) type;
            return cls.isArray() && m163377A(cls.getComponentType(), genericComponentType, map);
        }
        if (type instanceof GenericArrayType) {
            return m163377A(((GenericArrayType) type).getGenericComponentType(), genericComponentType, map);
        }
        if (type instanceof WildcardType) {
            for (Type type2 : m163406r((WildcardType) type)) {
                if (m163414z(type2, genericArrayType)) {
                    return true;
                }
            }
            return false;
        }
        if (!(type instanceof TypeVariable)) {
            if (type instanceof ParameterizedType) {
                return false;
            }
            throw new IllegalStateException("found an unhandled type: " + type);
        }
        for (Type type3 : m163404p((TypeVariable) type)) {
            if (m163414z(type3, genericArrayType)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: y */
    private static boolean m163413y(Type type, ParameterizedType parameterizedType, Map map) {
        if (type == null) {
            return true;
        }
        if (parameterizedType == null || (type instanceof GenericArrayType)) {
            return false;
        }
        if (parameterizedType.equals(type)) {
            return true;
        }
        Class clsM163407s = m163407s(parameterizedType);
        Map mapM163410v = m163410v(type, clsM163407s, null);
        if (mapM163410v == null) {
            return false;
        }
        if (mapM163410v.isEmpty()) {
            return true;
        }
        Map mapM163409u = m163409u(parameterizedType, clsM163407s, map);
        for (TypeVariable typeVariable : mapM163409u.keySet()) {
            Type typeM163386J = m163386J(typeVariable, mapM163409u);
            Type typeM163386J2 = m163386J(typeVariable, mapM163410v);
            if (typeM163386J != null || !(typeM163386J2 instanceof Class)) {
                if (typeM163386J2 != null && typeM163386J != null && !typeM163386J.equals(typeM163386J2) && (!(typeM163386J instanceof WildcardType) || !m163377A(typeM163386J2, typeM163386J, map))) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: z */
    public static boolean m163414z(Type type, Type type2) {
        return m163377A(type, type2, null);
    }
}
