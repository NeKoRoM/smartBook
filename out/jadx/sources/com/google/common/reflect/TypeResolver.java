package com.google.common.reflect;

import com.google.common.base.Joiner;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes12.dex */
@ElementTypesAreNonnullByDefault
public final class TypeResolver {

    /* JADX INFO: renamed from: a */
    private final TypeTable f88172a;

    /* JADX INFO: loaded from: classes4.dex */
    private static final class TypeMappingIntrospector extends TypeVisitor {

        /* JADX INFO: renamed from: b */
        private final Map f88175b = Maps.m80659A();

        private TypeMappingIntrospector() {
        }

        /* JADX INFO: renamed from: g */
        static ImmutableMap m81821g(Type type) {
            Preconditions.m79303q(type);
            TypeMappingIntrospector typeMappingIntrospector = new TypeMappingIntrospector();
            typeMappingIntrospector.m81867a(type);
            return ImmutableMap.m80233c(typeMappingIntrospector.f88175b);
        }

        /* JADX INFO: renamed from: h */
        private void m81822h(TypeVariableKey typeVariableKey, Type type) {
            if (this.f88175b.containsKey(typeVariableKey)) {
                return;
            }
            Type type2 = type;
            while (type2 != null) {
                if (typeVariableKey.m81828a(type2)) {
                    while (type != null) {
                        type = (Type) this.f88175b.remove(TypeVariableKey.m81827c(type));
                    }
                    return;
                }
                type2 = (Type) this.f88175b.get(TypeVariableKey.m81827c(type2));
            }
            this.f88175b.put(typeVariableKey, type);
        }

        @Override // com.google.common.reflect.TypeVisitor
        /* JADX INFO: renamed from: b */
        void mo81816b(Class cls) {
            m81867a(cls.getGenericSuperclass());
            m81867a(cls.getGenericInterfaces());
        }

        @Override // com.google.common.reflect.TypeVisitor
        /* JADX INFO: renamed from: d */
        void mo81818d(ParameterizedType parameterizedType) {
            Class cls = (Class) parameterizedType.getRawType();
            TypeVariable[] typeParameters = cls.getTypeParameters();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            Preconditions.m79309w(typeParameters.length == actualTypeArguments.length);
            for (int i3 = 0; i3 < typeParameters.length; i3++) {
                m81822h(new TypeVariableKey(typeParameters[i3]), actualTypeArguments[i3]);
            }
            m81867a(cls);
            m81867a(parameterizedType.getOwnerType());
        }

        @Override // com.google.common.reflect.TypeVisitor
        /* JADX INFO: renamed from: e */
        void mo81819e(TypeVariable typeVariable) {
            m81867a(typeVariable.getBounds());
        }

        @Override // com.google.common.reflect.TypeVisitor
        /* JADX INFO: renamed from: f */
        void mo81820f(WildcardType wildcardType) {
            m81867a(wildcardType.getUpperBounds());
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static class TypeTable {

        /* JADX INFO: renamed from: a */
        private final ImmutableMap f88176a;

        TypeTable() {
            this.f88176a = ImmutableMap.m80234p();
        }

        private TypeTable(ImmutableMap immutableMap) {
            this.f88176a = immutableMap;
        }

        /* JADX INFO: renamed from: a */
        final Type m81823a(final TypeVariable typeVariable) {
            return mo81824b(typeVariable, new TypeTable(this) { // from class: com.google.common.reflect.TypeResolver.TypeTable.1
                @Override // com.google.common.reflect.TypeResolver.TypeTable
                /* JADX INFO: renamed from: b */
                public Type mo81824b(TypeVariable typeVariable2, TypeTable typeTable) {
                    return typeVariable2.getGenericDeclaration().equals(typeVariable.getGenericDeclaration()) ? typeVariable2 : this.mo81824b(typeVariable2, typeTable);
                }
            });
        }

        /* JADX INFO: renamed from: b */
        Type mo81824b(TypeVariable typeVariable, TypeTable typeTable) {
            Type type = (Type) this.f88176a.get(new TypeVariableKey(typeVariable));
            if (type != null) {
                return new TypeResolver(typeTable).m81813j(type);
            }
            Type[] bounds = typeVariable.getBounds();
            if (bounds.length == 0) {
                return typeVariable;
            }
            Type[] typeArrM81811k = new TypeResolver(typeTable).m81811k(bounds);
            return (Types.NativeTypeVariableEquals.f88219a && Arrays.equals(bounds, typeArrM81811k)) ? typeVariable : Types.m81878k(typeVariable.getGenericDeclaration(), typeVariable.getName(), typeArrM81811k);
        }

        /* JADX INFO: renamed from: c */
        final TypeTable m81825c(Map map) {
            ImmutableMap.Builder builderM80231a = ImmutableMap.m80231a();
            builderM80231a.mo80173j(this.f88176a);
            for (Map.Entry entry : map.entrySet()) {
                TypeVariableKey typeVariableKey = (TypeVariableKey) entry.getKey();
                Type type = (Type) entry.getValue();
                Preconditions.m79296j(!typeVariableKey.m81828a(type), "Type variable %s bound to itself", typeVariableKey);
                builderM80231a.mo80170g(typeVariableKey, type);
            }
            return new TypeTable(builderM80231a.mo80169d());
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static final class TypeVariableKey {

        /* JADX INFO: renamed from: a */
        private final TypeVariable f88179a;

        TypeVariableKey(TypeVariable typeVariable) {
            this.f88179a = (TypeVariable) Preconditions.m79303q(typeVariable);
        }

        /* JADX INFO: renamed from: b */
        private boolean m81826b(TypeVariable typeVariable) {
            return this.f88179a.getGenericDeclaration().equals(typeVariable.getGenericDeclaration()) && this.f88179a.getName().equals(typeVariable.getName());
        }

        /* JADX INFO: renamed from: c */
        static TypeVariableKey m81827c(Type type) {
            if (type instanceof TypeVariable) {
                return new TypeVariableKey((TypeVariable) type);
            }
            return null;
        }

        /* JADX INFO: renamed from: a */
        boolean m81828a(Type type) {
            if (type instanceof TypeVariable) {
                return m81826b((TypeVariable) type);
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (obj instanceof TypeVariableKey) {
                return m81826b(((TypeVariableKey) obj).f88179a);
            }
            return false;
        }

        public int hashCode() {
            return Objects.m79273b(this.f88179a.getGenericDeclaration(), this.f88179a.getName());
        }

        public String toString() {
            return this.f88179a.toString();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static class WildcardCapturer {

        /* JADX INFO: renamed from: b */
        static final WildcardCapturer f88180b = new WildcardCapturer();

        /* JADX INFO: renamed from: a */
        private final AtomicInteger f88181a;

        private WildcardCapturer() {
            this(new AtomicInteger());
        }

        private WildcardCapturer(AtomicInteger atomicInteger) {
            this.f88181a = atomicInteger;
        }

        /* JADX INFO: renamed from: c */
        private Type m81829c(Type type) {
            if (type == null) {
                return null;
            }
            return m81832a(type);
        }

        /* JADX INFO: renamed from: d */
        private WildcardCapturer m81830d(final TypeVariable typeVariable) {
            return new WildcardCapturer(this, this.f88181a) { // from class: com.google.common.reflect.TypeResolver.WildcardCapturer.1
                @Override // com.google.common.reflect.TypeResolver.WildcardCapturer
                /* JADX INFO: renamed from: b */
                TypeVariable mo81833b(Type[] typeArr) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(Arrays.asList(typeArr));
                    linkedHashSet.addAll(Arrays.asList(typeVariable.getBounds()));
                    if (linkedHashSet.size() > 1) {
                        linkedHashSet.remove(Object.class);
                    }
                    return super.mo81833b((Type[]) linkedHashSet.toArray(new Type[0]));
                }
            };
        }

        /* JADX INFO: renamed from: e */
        private WildcardCapturer m81831e() {
            return new WildcardCapturer(this.f88181a);
        }

        /* JADX INFO: renamed from: a */
        final Type m81832a(Type type) {
            Preconditions.m79303q(type);
            if ((type instanceof Class) || (type instanceof TypeVariable)) {
                return type;
            }
            if (type instanceof GenericArrayType) {
                return Types.m81877j(m81831e().m81832a(((GenericArrayType) type).getGenericComponentType()));
            }
            if (!(type instanceof ParameterizedType)) {
                if (!(type instanceof WildcardType)) {
                    throw new AssertionError("must have been one of the known types");
                }
                WildcardType wildcardType = (WildcardType) type;
                return wildcardType.getLowerBounds().length == 0 ? mo81833b(wildcardType.getUpperBounds()) : type;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Class cls = (Class) parameterizedType.getRawType();
            TypeVariable[] typeParameters = cls.getTypeParameters();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            for (int i3 = 0; i3 < actualTypeArguments.length; i3++) {
                actualTypeArguments[i3] = m81830d(typeParameters[i3]).m81832a(actualTypeArguments[i3]);
            }
            return Types.m81880m(m81831e().m81829c(parameterizedType.getOwnerType()), cls, actualTypeArguments);
        }

        /* JADX INFO: renamed from: b */
        TypeVariable mo81833b(Type[] typeArr) {
            int iIncrementAndGet = this.f88181a.incrementAndGet();
            String strM79250g = Joiner.m79243h('&').m79250g(typeArr);
            StringBuilder sb = new StringBuilder(String.valueOf(strM79250g).length() + 33);
            sb.append("capture#");
            sb.append(iIncrementAndGet);
            sb.append("-of ? extends ");
            sb.append(strM79250g);
            return Types.m81878k(WildcardCapturer.class, sb.toString(), typeArr);
        }
    }

    public TypeResolver() {
        this.f88172a = new TypeTable();
    }

    private TypeResolver(TypeTable typeTable) {
        this.f88172a = typeTable;
    }

    /* JADX INFO: renamed from: d */
    static TypeResolver m81805d(Type type) {
        return new TypeResolver().m81815n(TypeMappingIntrospector.m81821g(type));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static Object m81806e(Class cls, Object obj) {
        try {
            return cls.cast(obj);
        } catch (ClassCastException unused) {
            String strValueOf = String.valueOf(obj);
            String simpleName = cls.getSimpleName();
            StringBuilder sb = new StringBuilder(strValueOf.length() + 10 + simpleName.length());
            sb.append(strValueOf);
            sb.append(" is not a ");
            sb.append(simpleName);
            throw new IllegalArgumentException(sb.toString());
        }
    }

    /* JADX INFO: renamed from: f */
    static TypeResolver m81807f(Type type) {
        return new TypeResolver().m81815n(TypeMappingIntrospector.m81821g(WildcardCapturer.f88180b.m81832a(type)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static void m81808g(final Map map, Type type, final Type type2) {
        if (type.equals(type2)) {
            return;
        }
        new TypeVisitor() { // from class: com.google.common.reflect.TypeResolver.1
            @Override // com.google.common.reflect.TypeVisitor
            /* JADX INFO: renamed from: b */
            void mo81816b(Class cls) {
                if (type2 instanceof WildcardType) {
                    return;
                }
                String strValueOf = String.valueOf(cls);
                String strValueOf2 = String.valueOf(type2);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 25 + strValueOf2.length());
                sb.append("No type mapping from ");
                sb.append(strValueOf);
                sb.append(" to ");
                sb.append(strValueOf2);
                throw new IllegalArgumentException(sb.toString());
            }

            @Override // com.google.common.reflect.TypeVisitor
            /* JADX INFO: renamed from: c */
            void mo81817c(GenericArrayType genericArrayType) {
                Type type3 = type2;
                if (type3 instanceof WildcardType) {
                    return;
                }
                Type typeM81876i = Types.m81876i(type3);
                Preconditions.m79296j(typeM81876i != null, "%s is not an array type.", type2);
                TypeResolver.m81808g(map, genericArrayType.getGenericComponentType(), typeM81876i);
            }

            @Override // com.google.common.reflect.TypeVisitor
            /* JADX INFO: renamed from: d */
            void mo81818d(ParameterizedType parameterizedType) {
                Type type3 = type2;
                if (type3 instanceof WildcardType) {
                    return;
                }
                ParameterizedType parameterizedType2 = (ParameterizedType) TypeResolver.m81806e(ParameterizedType.class, type3);
                if (parameterizedType.getOwnerType() != null && parameterizedType2.getOwnerType() != null) {
                    TypeResolver.m81808g(map, parameterizedType.getOwnerType(), parameterizedType2.getOwnerType());
                }
                Preconditions.m79298l(parameterizedType.getRawType().equals(parameterizedType2.getRawType()), "Inconsistent raw type: %s vs. %s", parameterizedType, type2);
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                Type[] actualTypeArguments2 = parameterizedType2.getActualTypeArguments();
                Preconditions.m79298l(actualTypeArguments.length == actualTypeArguments2.length, "%s not compatible with %s", parameterizedType, parameterizedType2);
                for (int i3 = 0; i3 < actualTypeArguments.length; i3++) {
                    TypeResolver.m81808g(map, actualTypeArguments[i3], actualTypeArguments2[i3]);
                }
            }

            @Override // com.google.common.reflect.TypeVisitor
            /* JADX INFO: renamed from: e */
            void mo81819e(TypeVariable typeVariable) {
                map.put(new TypeVariableKey(typeVariable), type2);
            }

            @Override // com.google.common.reflect.TypeVisitor
            /* JADX INFO: renamed from: f */
            void mo81820f(WildcardType wildcardType) {
                Type type3 = type2;
                if (type3 instanceof WildcardType) {
                    WildcardType wildcardType2 = (WildcardType) type3;
                    Type[] upperBounds = wildcardType.getUpperBounds();
                    Type[] upperBounds2 = wildcardType2.getUpperBounds();
                    Type[] lowerBounds = wildcardType.getLowerBounds();
                    Type[] lowerBounds2 = wildcardType2.getLowerBounds();
                    Preconditions.m79298l(upperBounds.length == upperBounds2.length && lowerBounds.length == lowerBounds2.length, "Incompatible type: %s vs. %s", wildcardType, type2);
                    for (int i3 = 0; i3 < upperBounds.length; i3++) {
                        TypeResolver.m81808g(map, upperBounds[i3], upperBounds2[i3]);
                    }
                    for (int i4 = 0; i4 < lowerBounds.length; i4++) {
                        TypeResolver.m81808g(map, lowerBounds[i4], lowerBounds2[i4]);
                    }
                }
            }
        }.m81867a(type);
    }

    /* JADX INFO: renamed from: h */
    private Type m81809h(GenericArrayType genericArrayType) {
        return Types.m81877j(m81813j(genericArrayType.getGenericComponentType()));
    }

    /* JADX INFO: renamed from: i */
    private ParameterizedType m81810i(ParameterizedType parameterizedType) {
        Type ownerType = parameterizedType.getOwnerType();
        return Types.m81880m(ownerType == null ? null : m81813j(ownerType), (Class) m81813j(parameterizedType.getRawType()), m81811k(parameterizedType.getActualTypeArguments()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public Type[] m81811k(Type[] typeArr) {
        Type[] typeArr2 = new Type[typeArr.length];
        for (int i3 = 0; i3 < typeArr.length; i3++) {
            typeArr2[i3] = m81813j(typeArr[i3]);
        }
        return typeArr2;
    }

    /* JADX INFO: renamed from: m */
    private WildcardType m81812m(WildcardType wildcardType) {
        return new Types.WildcardTypeImpl(m81811k(wildcardType.getLowerBounds()), m81811k(wildcardType.getUpperBounds()));
    }

    /* JADX INFO: renamed from: j */
    public Type m81813j(Type type) {
        Preconditions.m79303q(type);
        if (type instanceof TypeVariable) {
            return this.f88172a.m81823a((TypeVariable) type);
        }
        if (type instanceof ParameterizedType) {
            return m81810i((ParameterizedType) type);
        }
        if (type instanceof GenericArrayType) {
            return m81809h((GenericArrayType) type);
        }
        return type instanceof WildcardType ? m81812m((WildcardType) type) : type;
    }

    /* JADX INFO: renamed from: l */
    Type[] m81814l(Type[] typeArr) {
        for (int i3 = 0; i3 < typeArr.length; i3++) {
            typeArr[i3] = m81813j(typeArr[i3]);
        }
        return typeArr;
    }

    /* JADX INFO: renamed from: n */
    TypeResolver m81815n(Map map) {
        return new TypeResolver(this.f88172a.m81825c(map));
    }
}
