package com.google.common.reflect;

import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicates;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterables;
import com.google.common.collect.UnmodifiableIterator;
import java.io.Serializable;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.security.AccessControlException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes12.dex */
@ElementTypesAreNonnullByDefault
final class Types {

    /* JADX INFO: renamed from: a */
    private static final Joiner f88206a = Joiner.m79244i(", ").mo79252k("null");

    /* JADX INFO: loaded from: classes8.dex */
    private enum ClassOwnership {
        OWNED_BY_ENCLOSING_CLASS { // from class: com.google.common.reflect.Types.ClassOwnership.1
            @Override // com.google.common.reflect.Types.ClassOwnership
            /* JADX INFO: renamed from: c */
            Class mo81889c(Class cls) {
                return cls.getEnclosingClass();
            }
        },
        LOCAL_CLASS_HAS_NO_OWNER { // from class: com.google.common.reflect.Types.ClassOwnership.2
            @Override // com.google.common.reflect.Types.ClassOwnership
            /* JADX INFO: renamed from: c */
            Class mo81889c(Class cls) {
                if (cls.isLocalClass()) {
                    return null;
                }
                return cls.getEnclosingClass();
            }
        };


        /* JADX INFO: renamed from: d */
        static final ClassOwnership f88210d = m81888b();

        /* JADX INFO: renamed from: b */
        private static ClassOwnership m81888b() {
            new C1LocalClass<String>() { // from class: com.google.common.reflect.Types.ClassOwnership.3
            };
            ParameterizedType parameterizedType = (ParameterizedType) C113953.class.getGenericSuperclass();
            Objects.requireNonNull(parameterizedType);
            ParameterizedType parameterizedType2 = parameterizedType;
            for (ClassOwnership classOwnership : values()) {
                if (classOwnership.mo81889c(C1LocalClass.class) == parameterizedType2.getOwnerType()) {
                    return classOwnership;
                }
            }
            throw new AssertionError();
        }

        /* JADX INFO: renamed from: c */
        abstract Class mo81889c(Class cls);
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static final class GenericArrayTypeImpl implements GenericArrayType, Serializable {

        /* JADX INFO: renamed from: b */
        private final Type f88212b;

        GenericArrayTypeImpl(Type type) {
            this.f88212b = JavaVersion.f88217g.mo81895g(type);
        }

        public boolean equals(Object obj) {
            if (obj instanceof GenericArrayType) {
                return com.google.common.base.Objects.m79272a(getGenericComponentType(), ((GenericArrayType) obj).getGenericComponentType());
            }
            return false;
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.f88212b;
        }

        public int hashCode() {
            return this.f88212b.hashCode();
        }

        public String toString() {
            return String.valueOf(Types.m81886s(this.f88212b)).concat(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.google.common.reflect.Types$JavaVersion, still in use, count: 1, list:
      (r0v0 com.google.common.reflect.Types$JavaVersion) from 0x0063: SPUT (r0v0 com.google.common.reflect.Types$JavaVersion) com.google.common.reflect.Types.JavaVersion.g com.google.common.reflect.Types$JavaVersion
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes9.dex */
    static abstract class JavaVersion {
        JAVA6 { // from class: com.google.common.reflect.Types.JavaVersion.1
            @Override // com.google.common.reflect.Types.JavaVersion
            /* JADX INFO: renamed from: g */
            Type mo81895g(Type type) {
                Preconditions.m79303q(type);
                if (!(type instanceof Class)) {
                    return type;
                }
                Class cls = (Class) type;
                return cls.isArray() ? new GenericArrayTypeImpl(cls.getComponentType()) : type;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.reflect.Types.JavaVersion
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public GenericArrayType mo81892c(Type type) {
                return new GenericArrayTypeImpl(type);
            }
        },
        JAVA7 { // from class: com.google.common.reflect.Types.JavaVersion.2
            @Override // com.google.common.reflect.Types.JavaVersion
            /* JADX INFO: renamed from: c */
            Type mo81892c(Type type) {
                return type instanceof Class ? Types.m81875h((Class) type) : new GenericArrayTypeImpl(type);
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            /* JADX INFO: renamed from: g */
            Type mo81895g(Type type) {
                return (Type) Preconditions.m79303q(type);
            }
        },
        JAVA8 { // from class: com.google.common.reflect.Types.JavaVersion.3
            @Override // com.google.common.reflect.Types.JavaVersion
            /* JADX INFO: renamed from: c */
            Type mo81892c(Type type) {
                return JavaVersion.JAVA7.mo81892c(type);
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            /* JADX INFO: renamed from: d */
            String mo81893d(Type type) {
                try {
                    return (String) Type.class.getMethod("getTypeName", null).invoke(type, null);
                } catch (IllegalAccessException e3) {
                    throw new RuntimeException(e3);
                } catch (NoSuchMethodException unused) {
                    throw new AssertionError("Type.getTypeName should be available in Java 8");
                } catch (InvocationTargetException e4) {
                    throw new RuntimeException(e4);
                }
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            /* JADX INFO: renamed from: g */
            Type mo81895g(Type type) {
                return JavaVersion.JAVA7.mo81895g(type);
            }
        },
        JAVA9 { // from class: com.google.common.reflect.Types.JavaVersion.4
            @Override // com.google.common.reflect.Types.JavaVersion
            /* JADX INFO: renamed from: b */
            boolean mo81891b() {
                return false;
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            /* JADX INFO: renamed from: c */
            Type mo81892c(Type type) {
                return JavaVersion.JAVA8.mo81892c(type);
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            /* JADX INFO: renamed from: d */
            String mo81893d(Type type) {
                return JavaVersion.JAVA8.mo81893d(type);
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            /* JADX INFO: renamed from: g */
            Type mo81895g(Type type) {
                return JavaVersion.JAVA8.mo81895g(type);
            }
        };


        /* JADX INFO: renamed from: g */
        static final JavaVersion f88217g;

        static {
            if (AnnotatedElement.class.isAssignableFrom(TypeVariable.class)) {
                if (new TypeCapture<Map.Entry<String, int[][]>>() { // from class: com.google.common.reflect.Types.JavaVersion.5
                }.m81801a().toString().contains("java.util.Map.java.util.Map")) {
                    f88217g = javaVersion;
                    return;
                } else {
                    f88217g = javaVersion;
                    return;
                }
            }
            if (new TypeCapture<int[]>() { // from class: com.google.common.reflect.Types.JavaVersion.6
            }.m81801a() instanceof Class) {
                f88217g = javaVersion;
            } else {
                f88217g = javaVersion;
            }
        }

        private JavaVersion(String str, int i3) {
            super(str, i3);
        }

        public static JavaVersion valueOf(String str) {
            return (JavaVersion) Enum.valueOf(JavaVersion.class, str);
        }

        public static JavaVersion[] values() {
            return (JavaVersion[]) f88218h.clone();
        }

        /* JADX INFO: renamed from: b */
        boolean mo81891b() {
            return true;
        }

        /* JADX INFO: renamed from: c */
        abstract Type mo81892c(Type type);

        /* JADX INFO: renamed from: d */
        String mo81893d(Type type) {
            return Types.m81886s(type);
        }

        /* JADX INFO: renamed from: e */
        final ImmutableList m81894e(Type[] typeArr) {
            ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
            for (Type type : typeArr) {
                builderM80202o.mo80186a(mo81895g(type));
            }
            return builderM80202o.m80218m();
        }

        /* JADX INFO: renamed from: g */
        abstract Type mo81895g(Type type);
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class NativeTypeVariableEquals<X> {

        /* JADX INFO: renamed from: a */
        static final boolean f88219a = !NativeTypeVariableEquals.class.getTypeParameters()[0].equals(Types.m81878k(NativeTypeVariableEquals.class, "X", new Type[0]));
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class ParameterizedTypeImpl implements ParameterizedType, Serializable {

        /* JADX INFO: renamed from: b */
        private final Type f88220b;

        /* JADX INFO: renamed from: c */
        private final ImmutableList f88221c;

        /* JADX INFO: renamed from: d */
        private final Class f88222d;

        ParameterizedTypeImpl(Type type, Class cls, Type[] typeArr) {
            Preconditions.m79303q(cls);
            Preconditions.m79290d(typeArr.length == cls.getTypeParameters().length);
            Types.m81873f(typeArr, "type parameter");
            this.f88220b = type;
            this.f88222d = cls;
            this.f88221c = JavaVersion.f88217g.m81894e(typeArr);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) obj;
            return getRawType().equals(parameterizedType.getRawType()) && com.google.common.base.Objects.m79272a(getOwnerType(), parameterizedType.getOwnerType()) && Arrays.equals(getActualTypeArguments(), parameterizedType.getActualTypeArguments());
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return Types.m81885r(this.f88221c);
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.f88220b;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f88222d;
        }

        public int hashCode() {
            Type type = this.f88220b;
            return ((type == null ? 0 : type.hashCode()) ^ this.f88221c.hashCode()) ^ this.f88222d.hashCode();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            if (this.f88220b != null) {
                JavaVersion javaVersion = JavaVersion.f88217g;
                if (javaVersion.mo81891b()) {
                    sb.append(javaVersion.mo81893d(this.f88220b));
                    sb.append('.');
                }
            }
            sb.append(this.f88222d.getName());
            sb.append('<');
            Joiner joiner = Types.f88206a;
            ImmutableList immutableList = this.f88221c;
            final JavaVersion javaVersion2 = JavaVersion.f88217g;
            Objects.requireNonNull(javaVersion2);
            sb.append(joiner.m79248e(Iterables.m80407w(immutableList, new Function() { // from class: com.google.common.reflect.c
                @Override // com.google.common.base.Function
                public final Object apply(Object obj) {
                    return javaVersion2.mo81893d((Type) obj);
                }
            })));
            sb.append('>');
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class TypeVariableImpl<D extends GenericDeclaration> {

        /* JADX INFO: renamed from: a */
        private final GenericDeclaration f88223a;

        /* JADX INFO: renamed from: b */
        private final String f88224b;

        /* JADX INFO: renamed from: c */
        private final ImmutableList f88225c;

        TypeVariableImpl(GenericDeclaration genericDeclaration, String str, Type[] typeArr) {
            Types.m81873f(typeArr, "bound for type variable");
            this.f88223a = (GenericDeclaration) Preconditions.m79303q(genericDeclaration);
            this.f88224b = (String) Preconditions.m79303q(str);
            this.f88225c = ImmutableList.m80207w(typeArr);
        }

        /* JADX INFO: renamed from: a */
        public GenericDeclaration m81897a() {
            return this.f88223a;
        }

        /* JADX INFO: renamed from: b */
        public String m81898b() {
            return this.f88224b;
        }

        public boolean equals(Object obj) {
            if (!NativeTypeVariableEquals.f88219a) {
                if (!(obj instanceof TypeVariable)) {
                    return false;
                }
                TypeVariable typeVariable = (TypeVariable) obj;
                return this.f88224b.equals(typeVariable.getName()) && this.f88223a.equals(typeVariable.getGenericDeclaration());
            }
            if (obj == null || !Proxy.isProxyClass(obj.getClass()) || !(Proxy.getInvocationHandler(obj) instanceof TypeVariableInvocationHandler)) {
                return false;
            }
            TypeVariableImpl typeVariableImpl = ((TypeVariableInvocationHandler) Proxy.getInvocationHandler(obj)).f88227a;
            return this.f88224b.equals(typeVariableImpl.m81898b()) && this.f88223a.equals(typeVariableImpl.m81897a()) && this.f88225c.equals(typeVariableImpl.f88225c);
        }

        public int hashCode() {
            return this.f88223a.hashCode() ^ this.f88224b.hashCode();
        }

        public String toString() {
            return this.f88224b;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class TypeVariableInvocationHandler implements InvocationHandler {

        /* JADX INFO: renamed from: b */
        private static final ImmutableMap f88226b;

        /* JADX INFO: renamed from: a */
        private final TypeVariableImpl f88227a;

        static {
            ImmutableMap.Builder builderM80231a = ImmutableMap.m80231a();
            for (Method method : TypeVariableImpl.class.getMethods()) {
                if (method.getDeclaringClass().equals(TypeVariableImpl.class)) {
                    try {
                        method.setAccessible(true);
                    } catch (AccessControlException unused) {
                    }
                    builderM80231a.mo80170g(method.getName(), method);
                }
            }
            f88226b = builderM80231a.mo80168c();
        }

        TypeVariableInvocationHandler(TypeVariableImpl typeVariableImpl) {
            this.f88227a = typeVariableImpl;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            Method method2 = (Method) f88226b.get(name);
            if (method2 == null) {
                throw new UnsupportedOperationException(name);
            }
            try {
                return method2.invoke(this.f88227a, objArr);
            } catch (InvocationTargetException e3) {
                throw e3.getCause();
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class WildcardTypeImpl implements WildcardType, Serializable {

        /* JADX INFO: renamed from: b */
        private final ImmutableList f88228b;

        /* JADX INFO: renamed from: c */
        private final ImmutableList f88229c;

        WildcardTypeImpl(Type[] typeArr, Type[] typeArr2) {
            Types.m81873f(typeArr, "lower bound for wildcard");
            Types.m81873f(typeArr2, "upper bound for wildcard");
            JavaVersion javaVersion = JavaVersion.f88217g;
            this.f88228b = javaVersion.m81894e(typeArr);
            this.f88229c = javaVersion.m81894e(typeArr2);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) obj;
            return this.f88228b.equals(Arrays.asList(wildcardType.getLowerBounds())) && this.f88229c.equals(Arrays.asList(wildcardType.getUpperBounds()));
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            return Types.m81885r(this.f88228b);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return Types.m81885r(this.f88229c);
        }

        public int hashCode() {
            return this.f88228b.hashCode() ^ this.f88229c.hashCode();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("?");
            UnmodifiableIterator it = this.f88228b.iterator();
            while (it.hasNext()) {
                Type type = (Type) it.next();
                sb.append(" super ");
                sb.append(JavaVersion.f88217g.mo81893d(type));
            }
            for (Type type2 : Types.m81874g(this.f88229c)) {
                sb.append(" extends ");
                sb.append(JavaVersion.f88217g.mo81893d(type2));
            }
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static void m81873f(Type[] typeArr, String str) {
        for (Type type : typeArr) {
            if (type instanceof Class) {
                Class cls = (Class) type;
                Preconditions.m79298l(!cls.isPrimitive(), "Primitive type '%s' used as %s", cls, str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static Iterable m81874g(Iterable iterable) {
        return Iterables.m80389e(iterable, Predicates.m79322j(Predicates.m79318f(Object.class)));
    }

    /* JADX INFO: renamed from: h */
    static Class m81875h(Class cls) {
        return Array.newInstance((Class<?>) cls, 0).getClass();
    }

    /* JADX INFO: renamed from: i */
    static Type m81876i(Type type) {
        Preconditions.m79303q(type);
        final AtomicReference atomicReference = new AtomicReference();
        new TypeVisitor() { // from class: com.google.common.reflect.Types.1
            @Override // com.google.common.reflect.TypeVisitor
            /* JADX INFO: renamed from: b */
            void mo81816b(Class cls) {
                atomicReference.set(cls.getComponentType());
            }

            @Override // com.google.common.reflect.TypeVisitor
            /* JADX INFO: renamed from: c */
            void mo81817c(GenericArrayType genericArrayType) {
                atomicReference.set(genericArrayType.getGenericComponentType());
            }

            @Override // com.google.common.reflect.TypeVisitor
            /* JADX INFO: renamed from: e */
            void mo81819e(TypeVariable typeVariable) {
                atomicReference.set(Types.m81883p(typeVariable.getBounds()));
            }

            @Override // com.google.common.reflect.TypeVisitor
            /* JADX INFO: renamed from: f */
            void mo81820f(WildcardType wildcardType) {
                atomicReference.set(Types.m81883p(wildcardType.getUpperBounds()));
            }
        }.m81867a(type);
        return (Type) atomicReference.get();
    }

    /* JADX INFO: renamed from: j */
    static Type m81877j(Type type) {
        if (!(type instanceof WildcardType)) {
            return JavaVersion.f88217g.mo81892c(type);
        }
        WildcardType wildcardType = (WildcardType) type;
        Type[] lowerBounds = wildcardType.getLowerBounds();
        Preconditions.m79291e(lowerBounds.length <= 1, "Wildcard cannot have more than one lower bounds.");
        if (lowerBounds.length == 1) {
            return m81884q(m81877j(lowerBounds[0]));
        }
        Type[] upperBounds = wildcardType.getUpperBounds();
        Preconditions.m79291e(upperBounds.length == 1, "Wildcard should have only one upper bound.");
        return m81882o(m81877j(upperBounds[0]));
    }

    /* JADX INFO: renamed from: k */
    static TypeVariable m81878k(GenericDeclaration genericDeclaration, String str, Type... typeArr) {
        if (typeArr.length == 0) {
            typeArr = new Type[]{Object.class};
        }
        return m81881n(genericDeclaration, str, typeArr);
    }

    /* JADX INFO: renamed from: l */
    static ParameterizedType m81879l(Class cls, Type... typeArr) {
        return new ParameterizedTypeImpl(ClassOwnership.f88210d.mo81889c(cls), cls, typeArr);
    }

    /* JADX INFO: renamed from: m */
    static ParameterizedType m81880m(Type type, Class cls, Type... typeArr) {
        if (type == null) {
            return m81879l(cls, typeArr);
        }
        Preconditions.m79303q(typeArr);
        Preconditions.m79296j(cls.getEnclosingClass() != null, "Owner type for unenclosed %s", cls);
        return new ParameterizedTypeImpl(type, cls, typeArr);
    }

    /* JADX INFO: renamed from: n */
    private static TypeVariable m81881n(GenericDeclaration genericDeclaration, String str, Type[] typeArr) {
        return (TypeVariable) Reflection.m81800a(TypeVariable.class, new TypeVariableInvocationHandler(new TypeVariableImpl(genericDeclaration, str, typeArr)));
    }

    /* JADX INFO: renamed from: o */
    static WildcardType m81882o(Type type) {
        return new WildcardTypeImpl(new Type[0], new Type[]{type});
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static Type m81883p(Type[] typeArr) {
        for (Type type : typeArr) {
            Type typeM81876i = m81876i(type);
            if (typeM81876i != null) {
                if (typeM81876i instanceof Class) {
                    Class cls = (Class) typeM81876i;
                    if (cls.isPrimitive()) {
                        return cls;
                    }
                }
                return m81882o(typeM81876i);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    static WildcardType m81884q(Type type) {
        return new WildcardTypeImpl(new Type[]{type}, new Type[]{Object.class});
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static Type[] m81885r(Collection collection) {
        return (Type[]) collection.toArray(new Type[0]);
    }

    /* JADX INFO: renamed from: s */
    static String m81886s(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }
}
