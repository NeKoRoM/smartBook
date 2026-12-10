package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Objects;
import kotlin.Unit;
import okhttp3.HttpUrl;
import okhttp3.ResponseBody;
import okio.Buffer;

/* JADX INFO: loaded from: classes7.dex */
final class Utils {

    /* JADX INFO: renamed from: a */
    static final Type[] f187788a = new Type[0];

    /* JADX INFO: renamed from: b */
    private static boolean f187789b = true;

    private static final class GenericArrayTypeImpl implements GenericArrayType {

        /* JADX INFO: renamed from: b */
        private final Type f187790b;

        GenericArrayTypeImpl(Type type) {
            this.f187790b = type;
        }

        public boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && Utils.m165546d(this, (GenericArrayType) obj);
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.f187790b;
        }

        public int hashCode() {
            return this.f187790b.hashCode();
        }

        public String toString() {
            return Utils.m165563u(this.f187790b) + HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static final class ParameterizedTypeImpl implements ParameterizedType {

        /* JADX INFO: renamed from: b */
        private final Type f187791b;

        /* JADX INFO: renamed from: c */
        private final Type f187792c;

        /* JADX INFO: renamed from: d */
        private final Type[] f187793d;

        ParameterizedTypeImpl(Type type, Type type2, Type... typeArr) {
            if (type2 instanceof Class) {
                if ((type == null) != (((Class) type2).getEnclosingClass() == null)) {
                    throw new IllegalArgumentException();
                }
            }
            for (Type type3 : typeArr) {
                Objects.requireNonNull(type3, "typeArgument == null");
                Utils.m165544b(type3);
            }
            this.f187791b = type;
            this.f187792c = type2;
            this.f187793d = (Type[]) typeArr.clone();
        }

        public boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && Utils.m165546d(this, (ParameterizedType) obj);
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return (Type[]) this.f187793d.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.f187791b;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f187792c;
        }

        public int hashCode() {
            int iHashCode = Arrays.hashCode(this.f187793d) ^ this.f187792c.hashCode();
            Type type = this.f187791b;
            return iHashCode ^ (type != null ? type.hashCode() : 0);
        }

        public String toString() {
            Type[] typeArr = this.f187793d;
            if (typeArr.length == 0) {
                return Utils.m165563u(this.f187792c);
            }
            StringBuilder sb = new StringBuilder((typeArr.length + 1) * 30);
            sb.append(Utils.m165563u(this.f187792c));
            sb.append("<");
            sb.append(Utils.m165563u(this.f187793d[0]));
            for (int i3 = 1; i3 < this.f187793d.length; i3++) {
                sb.append(", ");
                sb.append(Utils.m165563u(this.f187793d[i3]));
            }
            sb.append(">");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class WildcardTypeImpl implements WildcardType {

        /* JADX INFO: renamed from: b */
        private final Type f187794b;

        /* JADX INFO: renamed from: c */
        private final Type f187795c;

        WildcardTypeImpl(Type[] typeArr, Type[] typeArr2) {
            if (typeArr2.length > 1) {
                throw new IllegalArgumentException();
            }
            if (typeArr.length != 1) {
                throw new IllegalArgumentException();
            }
            if (typeArr2.length != 1) {
                typeArr[0].getClass();
                Utils.m165544b(typeArr[0]);
                this.f187795c = null;
                this.f187794b = typeArr[0];
                return;
            }
            typeArr2[0].getClass();
            Utils.m165544b(typeArr2[0]);
            if (typeArr[0] != Object.class) {
                throw new IllegalArgumentException();
            }
            this.f187795c = typeArr2[0];
            this.f187794b = Object.class;
        }

        public boolean equals(Object obj) {
            return (obj instanceof WildcardType) && Utils.m165546d(this, (WildcardType) obj);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            Type type = this.f187795c;
            return type != null ? new Type[]{type} : Utils.f187788a;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return new Type[]{this.f187794b};
        }

        public int hashCode() {
            Type type = this.f187795c;
            return (type != null ? type.hashCode() + 31 : 1) ^ (this.f187794b.hashCode() + 31);
        }

        public String toString() {
            if (this.f187795c != null) {
                return "? super " + Utils.m165563u(this.f187795c);
            }
            if (this.f187794b == Object.class) {
                return "?";
            }
            return "? extends " + Utils.m165563u(this.f187794b);
        }
    }

    /* JADX INFO: renamed from: a */
    static ResponseBody m165543a(ResponseBody responseBody) throws IOException {
        Buffer buffer = new Buffer();
        responseBody.source().readAll(buffer);
        return ResponseBody.create(responseBody.contentType(), responseBody.contentLength(), buffer);
    }

    /* JADX INFO: renamed from: b */
    static void m165544b(Type type) {
        if ((type instanceof Class) && ((Class) type).isPrimitive()) {
            throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: c */
    private static Class m165545c(TypeVariable typeVariable) {
        GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            return (Class) genericDeclaration;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    static boolean m165546d(Type type, Type type2) {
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
            Type ownerType = parameterizedType.getOwnerType();
            Type ownerType2 = parameterizedType2.getOwnerType();
            return (ownerType == ownerType2 || (ownerType != null && ownerType.equals(ownerType2))) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return m165546d(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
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
        return typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName());
    }

    /* JADX INFO: renamed from: e */
    static Type m165547e(Type type, Class cls, Class cls2) {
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
                    return m165547e(cls.getGenericInterfaces()[i3], interfaces[i3], cls2);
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
                    return m165547e(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    /* JADX INFO: renamed from: f */
    static Type m165548f(int i3, ParameterizedType parameterizedType) {
        Type type = parameterizedType.getActualTypeArguments()[i3];
        return type instanceof WildcardType ? ((WildcardType) type).getLowerBounds()[0] : type;
    }

    /* JADX INFO: renamed from: g */
    static Type m165549g(int i3, ParameterizedType parameterizedType) {
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (i3 >= 0 && i3 < actualTypeArguments.length) {
            Type type = actualTypeArguments[i3];
            return type instanceof WildcardType ? ((WildcardType) type).getUpperBounds()[0] : type;
        }
        throw new IllegalArgumentException("Index " + i3 + " not in range [0," + actualTypeArguments.length + ") for " + parameterizedType);
    }

    /* JADX INFO: renamed from: h */
    static Class m165550h(Type type) {
        Objects.requireNonNull(type, "type == null");
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            if (rawType instanceof Class) {
                return (Class) rawType;
            }
            throw new IllegalArgumentException();
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance((Class<?>) m165550h(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return m165550h(((WildcardType) type).getUpperBounds()[0]);
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + type.getClass().getName());
    }

    /* JADX INFO: renamed from: i */
    static Type m165551i(Type type, Class cls, Class cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return m165560r(type, cls, m165547e(type, cls, cls2));
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: j */
    static boolean m165552j(Type type) {
        if (type instanceof Class) {
            return false;
        }
        if (type instanceof ParameterizedType) {
            for (Type type2 : ((ParameterizedType) type).getActualTypeArguments()) {
                if (m165552j(type2)) {
                    return true;
                }
            }
            return false;
        }
        if (type instanceof GenericArrayType) {
            return m165552j(((GenericArrayType) type).getGenericComponentType());
        }
        if ((type instanceof TypeVariable) || (type instanceof WildcardType)) {
            return true;
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? "null" : type.getClass().getName()));
    }

    /* JADX INFO: renamed from: k */
    private static int m165553k(Object[] objArr, Object obj) {
        for (int i3 = 0; i3 < objArr.length; i3++) {
            if (obj.equals(objArr[i3])) {
                return i3;
            }
        }
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: l */
    static boolean m165554l(Annotation[] annotationArr, Class cls) {
        for (Annotation annotation : annotationArr) {
            if (cls.isInstance(annotation)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    static boolean m165555m(Type type) {
        return f187789b && type == Unit.class;
    }

    /* JADX INFO: renamed from: n */
    static RuntimeException m165556n(Method method, String str, Object... objArr) {
        return m165557o(method, null, str, objArr);
    }

    /* JADX INFO: renamed from: o */
    static RuntimeException m165557o(Method method, Throwable th, String str, Object... objArr) {
        return new IllegalArgumentException(String.format(str, objArr) + "\n    for method " + method.getDeclaringClass().getSimpleName() + "." + method.getName(), th);
    }

    /* JADX INFO: renamed from: p */
    static RuntimeException m165558p(Method method, int i3, String str, Object... objArr) {
        return m165556n(method, str + " (" + Platform.f187711b.mo165487a(method, i3) + ")", objArr);
    }

    /* JADX INFO: renamed from: q */
    static RuntimeException m165559q(Method method, Throwable th, int i3, String str, Object... objArr) {
        return m165557o(method, th, str + " (" + Platform.f187711b.mo165487a(method, i3) + ")", objArr);
    }

    /* JADX INFO: renamed from: r */
    static Type m165560r(Type type, Class cls, Type type2) {
        Type type3 = type2;
        while (type3 instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) type3;
            Type typeM165561s = m165561s(type, cls, typeVariable);
            if (typeM165561s == typeVariable) {
                return typeM165561s;
            }
            type3 = typeM165561s;
        }
        if (type3 instanceof Class) {
            Class cls2 = (Class) type3;
            if (cls2.isArray()) {
                Class<?> componentType = cls2.getComponentType();
                Type typeM165560r = m165560r(type, cls, componentType);
                return componentType == typeM165560r ? cls2 : new GenericArrayTypeImpl(typeM165560r);
            }
        }
        if (type3 instanceof GenericArrayType) {
            GenericArrayType genericArrayType = (GenericArrayType) type3;
            Type genericComponentType = genericArrayType.getGenericComponentType();
            Type typeM165560r2 = m165560r(type, cls, genericComponentType);
            return genericComponentType == typeM165560r2 ? genericArrayType : new GenericArrayTypeImpl(typeM165560r2);
        }
        if (type3 instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type3;
            Type ownerType = parameterizedType.getOwnerType();
            Type typeM165560r3 = m165560r(type, cls, ownerType);
            boolean z2 = typeM165560r3 != ownerType;
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            int length = actualTypeArguments.length;
            for (int i3 = 0; i3 < length; i3++) {
                Type typeM165560r4 = m165560r(type, cls, actualTypeArguments[i3]);
                if (typeM165560r4 != actualTypeArguments[i3]) {
                    if (!z2) {
                        actualTypeArguments = (Type[]) actualTypeArguments.clone();
                        z2 = true;
                    }
                    actualTypeArguments[i3] = typeM165560r4;
                }
            }
            return z2 ? new ParameterizedTypeImpl(typeM165560r3, parameterizedType.getRawType(), actualTypeArguments) : parameterizedType;
        }
        boolean z3 = type3 instanceof WildcardType;
        Type type4 = type3;
        if (z3) {
            WildcardType wildcardType = (WildcardType) type3;
            Type[] lowerBounds = wildcardType.getLowerBounds();
            Type[] upperBounds = wildcardType.getUpperBounds();
            if (lowerBounds.length == 1) {
                Type typeM165560r5 = m165560r(type, cls, lowerBounds[0]);
                type4 = wildcardType;
                if (typeM165560r5 != lowerBounds[0]) {
                    return new WildcardTypeImpl(new Type[]{Object.class}, new Type[]{typeM165560r5});
                }
            } else {
                type4 = wildcardType;
                if (upperBounds.length == 1) {
                    Type typeM165560r6 = m165560r(type, cls, upperBounds[0]);
                    type4 = wildcardType;
                    if (typeM165560r6 != upperBounds[0]) {
                        return new WildcardTypeImpl(new Type[]{typeM165560r6}, f187788a);
                    }
                }
            }
        }
        return type4;
    }

    /* JADX INFO: renamed from: s */
    private static Type m165561s(Type type, Class cls, TypeVariable typeVariable) {
        Class clsM165545c = m165545c(typeVariable);
        if (clsM165545c == null) {
            return typeVariable;
        }
        Type typeM165547e = m165547e(type, cls, clsM165545c);
        if (!(typeM165547e instanceof ParameterizedType)) {
            return typeVariable;
        }
        return ((ParameterizedType) typeM165547e).getActualTypeArguments()[m165553k(clsM165545c.getTypeParameters(), typeVariable)];
    }

    /* JADX INFO: renamed from: t */
    static void m165562t(Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        }
        if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        }
        if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }

    /* JADX INFO: renamed from: u */
    static String m165563u(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }
}
