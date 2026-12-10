package com.google.common.reflect;

import com.google.common.base.Joiner;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.collect.FluentIterable;
import com.google.common.collect.ForwardingSet;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import com.google.common.collect.Ordering;
import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
@ElementTypesAreNonnullByDefault
public abstract class TypeToken<T> extends TypeCapture<T> implements Serializable {

    /* JADX INFO: renamed from: b */
    private final Type f88183b;

    /* JADX INFO: renamed from: c */
    private transient TypeResolver f88184c;

    /* JADX INFO: renamed from: d */
    private transient TypeResolver f88185d;

    /* JADX INFO: renamed from: com.google.common.reflect.TypeToken$1 */
    /* JADX INFO: loaded from: classes8.dex */
    class C113821 extends Invokable.MethodInvokable<Object> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ TypeToken f88186c;

        @Override // com.google.common.reflect.Invokable
        /* JADX INFO: renamed from: a */
        public TypeToken mo81792a() {
            return this.f88186c;
        }

        @Override // com.google.common.reflect.Invokable
        public String toString() {
            String strValueOf = String.valueOf(mo81792a());
            String string = super.toString();
            StringBuilder sb = new StringBuilder(strValueOf.length() + 1 + String.valueOf(string).length());
            sb.append(strValueOf);
            sb.append(".");
            sb.append(string);
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: com.google.common.reflect.TypeToken$2 */
    /* JADX INFO: loaded from: classes3.dex */
    class C113832 extends Invokable.ConstructorInvokable<Object> {

        /* JADX INFO: renamed from: d */
        final /* synthetic */ TypeToken f88187d;

        @Override // com.google.common.reflect.Invokable
        /* JADX INFO: renamed from: a */
        public TypeToken mo81792a() {
            return this.f88187d;
        }

        @Override // com.google.common.reflect.Invokable.ConstructorInvokable
        /* JADX INFO: renamed from: b */
        Type[] mo81794b() {
            return this.f88187d.m81840k().m81814l(super.mo81794b());
        }

        @Override // com.google.common.reflect.Invokable
        public String toString() {
            String strValueOf = String.valueOf(mo81792a());
            String strM79250g = Joiner.m79244i(", ").m79250g(mo81794b());
            StringBuilder sb = new StringBuilder(strValueOf.length() + 2 + String.valueOf(strM79250g).length());
            sb.append(strValueOf);
            sb.append("(");
            sb.append(strM79250g);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: com.google.common.reflect.TypeToken$3 */
    /* JADX INFO: loaded from: classes6.dex */
    class C113843 extends TypeVisitor {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ TypeToken f88188b;

        @Override // com.google.common.reflect.TypeVisitor
        /* JADX INFO: renamed from: c */
        void mo81817c(GenericArrayType genericArrayType) {
            m81867a(genericArrayType.getGenericComponentType());
        }

        @Override // com.google.common.reflect.TypeVisitor
        /* JADX INFO: renamed from: d */
        void mo81818d(ParameterizedType parameterizedType) {
            m81867a(parameterizedType.getActualTypeArguments());
            m81867a(parameterizedType.getOwnerType());
        }

        @Override // com.google.common.reflect.TypeVisitor
        /* JADX INFO: renamed from: e */
        void mo81819e(TypeVariable typeVariable) {
            String strValueOf = String.valueOf(this.f88188b.f88183b);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 58);
            sb.append(strValueOf);
            sb.append("contains a type variable and is not safe for the operation");
            throw new IllegalArgumentException(sb.toString());
        }

        @Override // com.google.common.reflect.TypeVisitor
        /* JADX INFO: renamed from: f */
        void mo81820f(WildcardType wildcardType) {
            m81867a(wildcardType.getLowerBounds());
            m81867a(wildcardType.getUpperBounds());
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static class Bounds {
    }

    /* JADX INFO: loaded from: classes8.dex */
    private final class ClassSet extends TypeToken<T>.TypeSet {

        /* JADX INFO: renamed from: d */
        private transient ImmutableSet f88190d;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ TypeToken f88191f;

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.reflect.TypeToken.TypeSet, com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Set mo80088M() {
            ImmutableSet immutableSet = this.f88190d;
            if (immutableSet != null) {
                return immutableSet;
            }
            ImmutableSet immutableSetM80065k = FluentIterable.m80059g(TypeCollector.f88195a.m81852a().m81854d(this.f88191f)).m80061d(TypeFilter.IGNORE_TYPE_VARIABLE_OR_WILDCARD).m80065k();
            this.f88190d = immutableSetM80065k;
            return immutableSetM80065k;
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        /* JADX INFO: renamed from: M */
        public Set mo81849M() {
            return ImmutableSet.m80311v(TypeCollector.f88196b.m81852a().mo81853c(this.f88191f.m81841n()));
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private final class InterfaceSet extends TypeToken<T>.TypeSet {

        /* JADX INFO: renamed from: d */
        private final transient TypeSet f88192d;

        /* JADX INFO: renamed from: f */
        private transient ImmutableSet f88193f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ TypeToken f88194g;

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.reflect.TypeToken.TypeSet, com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public Set mo80088M() {
            ImmutableSet immutableSet = this.f88193f;
            if (immutableSet != null) {
                return immutableSet;
            }
            ImmutableSet immutableSetM80065k = FluentIterable.m80059g(this.f88192d).m80061d(TypeFilter.INTERFACE_ONLY).m80065k();
            this.f88193f = immutableSetM80065k;
            return immutableSetM80065k;
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        /* JADX INFO: renamed from: M */
        public Set mo81849M() {
            return FluentIterable.m80059g(TypeCollector.f88196b.mo81853c(this.f88194g.m81841n())).m80061d(new Predicate() { // from class: com.google.common.reflect.b
                @Override // com.google.common.base.Predicate
                public final boolean apply(Object obj) {
                    return ((Class) obj).isInterface();
                }
            }).m80065k();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static final class SimpleTypeToken<T> extends TypeToken<T> {
        SimpleTypeToken(Type type) {
            super(type, null);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static abstract class TypeCollector<K> {

        /* JADX INFO: renamed from: a */
        static final TypeCollector f88195a = new TypeCollector<TypeToken<?>>() { // from class: com.google.common.reflect.TypeToken.TypeCollector.1
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.reflect.TypeToken.TypeCollector
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public Iterable mo81855e(TypeToken typeToken) {
                return typeToken.m81845i();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.reflect.TypeToken.TypeCollector
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Class mo81856f(TypeToken typeToken) {
                return typeToken.m81847m();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.reflect.TypeToken.TypeCollector
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public TypeToken mo81857g(TypeToken typeToken) {
                return typeToken.m81846j();
            }
        };

        /* JADX INFO: renamed from: b */
        static final TypeCollector f88196b = new TypeCollector<Class<?>>() { // from class: com.google.common.reflect.TypeToken.TypeCollector.2
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.reflect.TypeToken.TypeCollector
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public Iterable mo81855e(Class cls) {
                return Arrays.asList(cls.getInterfaces());
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.reflect.TypeToken.TypeCollector
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Class mo81856f(Class cls) {
                return cls;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.reflect.TypeToken.TypeCollector
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public Class mo81857g(Class cls) {
                return cls.getSuperclass();
            }
        };

        /* JADX INFO: loaded from: classes10.dex */
        private static class ForwardingTypeCollector<K> extends TypeCollector<K> {

            /* JADX INFO: renamed from: c */
            private final TypeCollector f88199c;

            ForwardingTypeCollector(TypeCollector typeCollector) {
                super(null);
                this.f88199c = typeCollector;
            }

            @Override // com.google.common.reflect.TypeToken.TypeCollector
            /* JADX INFO: renamed from: e */
            Iterable mo81855e(Object obj) {
                return this.f88199c.mo81855e(obj);
            }

            @Override // com.google.common.reflect.TypeToken.TypeCollector
            /* JADX INFO: renamed from: f */
            Class mo81856f(Object obj) {
                return this.f88199c.mo81856f(obj);
            }

            @Override // com.google.common.reflect.TypeToken.TypeCollector
            /* JADX INFO: renamed from: g */
            Object mo81857g(Object obj) {
                return this.f88199c.mo81857g(obj);
            }
        }

        private TypeCollector() {
        }

        /* synthetic */ TypeCollector(C113821 c113821) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        private int m81850b(Object obj, Map map) {
            Integer num = (Integer) map.get(obj);
            if (num != null) {
                return num.intValue();
            }
            boolean zIsInterface = mo81856f(obj).isInterface();
            Iterator<T> it = mo81855e(obj).iterator();
            int iMax = zIsInterface;
            while (it.hasNext()) {
                iMax = Math.max(iMax, m81850b(it.next(), map));
            }
            Object objMo81857g = mo81857g(obj);
            int iMax2 = iMax;
            if (objMo81857g != null) {
                iMax2 = Math.max(iMax, m81850b(objMo81857g, map));
            }
            int i3 = iMax2 + 1;
            map.put(obj, Integer.valueOf(i3));
            return i3;
        }

        /* JADX INFO: renamed from: h */
        private static ImmutableList m81851h(final Map map, final Comparator comparator) {
            return new Ordering<Object>() { // from class: com.google.common.reflect.TypeToken.TypeCollector.4
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.google.common.collect.Ordering, java.util.Comparator
                public int compare(Object obj, Object obj2) {
                    Comparator comparator2 = comparator;
                    Object obj3 = map.get(obj);
                    Objects.requireNonNull(obj3);
                    Object obj4 = map.get(obj2);
                    Objects.requireNonNull(obj4);
                    return comparator2.compare(obj3, obj4);
                }
            }.mo79729c(map.keySet());
        }

        /* JADX INFO: renamed from: a */
        final TypeCollector m81852a() {
            return new ForwardingTypeCollector<K>(this, this) { // from class: com.google.common.reflect.TypeToken.TypeCollector.3
                @Override // com.google.common.reflect.TypeToken.TypeCollector
                /* JADX INFO: renamed from: c */
                ImmutableList mo81853c(Iterable iterable) {
                    ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
                    for (T t2 : iterable) {
                        if (!mo81856f(t2).isInterface()) {
                            builderM80202o.mo80186a(t2);
                        }
                    }
                    return super.mo81853c(builderM80202o.m80218m());
                }

                @Override // com.google.common.reflect.TypeToken.TypeCollector.ForwardingTypeCollector, com.google.common.reflect.TypeToken.TypeCollector
                /* JADX INFO: renamed from: e */
                Iterable mo81855e(Object obj) {
                    return ImmutableSet.m80298A();
                }
            };
        }

        /* JADX INFO: renamed from: c */
        ImmutableList mo81853c(Iterable iterable) {
            HashMap mapM80659A = Maps.m80659A();
            Iterator<T> it = iterable.iterator();
            while (it.hasNext()) {
                m81850b(it.next(), mapM80659A);
            }
            return m81851h(mapM80659A, Ordering.m80903f().mo79730m());
        }

        /* JADX INFO: renamed from: d */
        final ImmutableList m81854d(Object obj) {
            return mo81853c(ImmutableList.m80194A(obj));
        }

        /* JADX INFO: renamed from: e */
        abstract Iterable mo81855e(Object obj);

        /* JADX INFO: renamed from: f */
        abstract Class mo81856f(Object obj);

        /* JADX INFO: renamed from: g */
        abstract Object mo81857g(Object obj);
    }

    /* JADX INFO: loaded from: classes14.dex */
    private enum TypeFilter implements Predicate<TypeToken<?>> {
        IGNORE_TYPE_VARIABLE_OR_WILDCARD { // from class: com.google.common.reflect.TypeToken.TypeFilter.1
            @Override // com.google.common.base.Predicate
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public boolean apply(TypeToken typeToken) {
                return ((typeToken.f88183b instanceof TypeVariable) || (typeToken.f88183b instanceof WildcardType)) ? false : true;
            }
        },
        INTERFACE_ONLY { // from class: com.google.common.reflect.TypeToken.TypeFilter.2
            @Override // com.google.common.base.Predicate
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public boolean apply(TypeToken typeToken) {
                return typeToken.m81847m().isInterface();
            }
        };

        /* synthetic */ TypeFilter(C113821 c113821) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public class TypeSet extends ForwardingSet<TypeToken<? super T>> implements Serializable {

        /* JADX INFO: renamed from: b */
        private transient ImmutableSet f88203b;

        TypeSet() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection
        /* JADX INFO: renamed from: I */
        public Set mo80088M() {
            ImmutableSet immutableSet = this.f88203b;
            if (immutableSet != null) {
                return immutableSet;
            }
            ImmutableSet immutableSetM80065k = FluentIterable.m80059g(TypeCollector.f88195a.m81854d(TypeToken.this)).m80061d(TypeFilter.IGNORE_TYPE_VARIABLE_OR_WILDCARD).m80065k();
            this.f88203b = immutableSetM80065k;
            return immutableSetM80065k;
        }

        /* JADX INFO: renamed from: M */
        public Set mo81849M() {
            return ImmutableSet.m80311v(TypeCollector.f88196b.mo81853c(TypeToken.this.m81841n()));
        }
    }

    private TypeToken(Type type) {
        this.f88183b = (Type) Preconditions.m79303q(type);
    }

    /* synthetic */ TypeToken(Type type, C113821 c113821) {
        this(type);
    }

    /* JADX INFO: renamed from: e */
    private TypeToken m81837e(Type type) {
        TypeToken typeTokenM81843q = m81843q(type);
        if (typeTokenM81843q.m81847m().isInterface()) {
            return null;
        }
        return typeTokenM81843q;
    }

    /* JADX INFO: renamed from: f */
    private ImmutableList m81838f(Type[] typeArr) {
        ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
        for (Type type : typeArr) {
            TypeToken typeTokenM81843q = m81843q(type);
            if (typeTokenM81843q.m81847m().isInterface()) {
                builderM80202o.mo80186a(typeTokenM81843q);
            }
        }
        return builderM80202o.m80218m();
    }

    /* JADX INFO: renamed from: g */
    private TypeResolver m81839g() {
        TypeResolver typeResolver = this.f88185d;
        if (typeResolver != null) {
            return typeResolver;
        }
        TypeResolver typeResolverM81805d = TypeResolver.m81805d(this.f88183b);
        this.f88185d = typeResolverM81805d;
        return typeResolverM81805d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public TypeResolver m81840k() {
        TypeResolver typeResolver = this.f88184c;
        if (typeResolver != null) {
            return typeResolver;
        }
        TypeResolver typeResolverM81807f = TypeResolver.m81807f(this.f88183b);
        this.f88184c = typeResolverM81807f;
        return typeResolverM81807f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public ImmutableSet m81841n() {
        final ImmutableSet.Builder builderM80307o = ImmutableSet.m80307o();
        new TypeVisitor(this) { // from class: com.google.common.reflect.TypeToken.4
            @Override // com.google.common.reflect.TypeVisitor
            /* JADX INFO: renamed from: b */
            void mo81816b(Class cls) {
                builderM80307o.mo80186a(cls);
            }

            @Override // com.google.common.reflect.TypeVisitor
            /* JADX INFO: renamed from: c */
            void mo81817c(GenericArrayType genericArrayType) {
                builderM80307o.mo80186a(Types.m81875h(TypeToken.m81843q(genericArrayType.getGenericComponentType()).m81847m()));
            }

            @Override // com.google.common.reflect.TypeVisitor
            /* JADX INFO: renamed from: d */
            void mo81818d(ParameterizedType parameterizedType) {
                builderM80307o.mo80186a((Class) parameterizedType.getRawType());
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
        }.m81867a(this.f88183b);
        return builderM80307o.mo80319n();
    }

    /* JADX INFO: renamed from: p */
    public static TypeToken m81842p(Class cls) {
        return new SimpleTypeToken(cls);
    }

    /* JADX INFO: renamed from: q */
    public static TypeToken m81843q(Type type) {
        return new SimpleTypeToken(type);
    }

    /* JADX INFO: renamed from: r */
    private TypeToken m81844r(Type type) {
        TypeToken typeTokenM81843q = m81843q(m81839g().m81813j(type));
        typeTokenM81843q.f88185d = this.f88185d;
        typeTokenM81843q.f88184c = this.f88184c;
        return typeTokenM81843q;
    }

    public boolean equals(Object obj) {
        if (obj instanceof TypeToken) {
            return this.f88183b.equals(((TypeToken) obj).f88183b);
        }
        return false;
    }

    public int hashCode() {
        return this.f88183b.hashCode();
    }

    /* JADX INFO: renamed from: i */
    final ImmutableList m81845i() {
        Type type = this.f88183b;
        if (type instanceof TypeVariable) {
            return m81838f(((TypeVariable) type).getBounds());
        }
        if (type instanceof WildcardType) {
            return m81838f(((WildcardType) type).getUpperBounds());
        }
        ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
        for (Type type2 : m81847m().getGenericInterfaces()) {
            builderM80202o.mo80186a(m81844r(type2));
        }
        return builderM80202o.m80218m();
    }

    /* JADX INFO: renamed from: j */
    final TypeToken m81846j() {
        Type type = this.f88183b;
        if (type instanceof TypeVariable) {
            return m81837e(((TypeVariable) type).getBounds()[0]);
        }
        if (type instanceof WildcardType) {
            return m81837e(((WildcardType) type).getUpperBounds()[0]);
        }
        Type genericSuperclass = m81847m().getGenericSuperclass();
        if (genericSuperclass == null) {
            return null;
        }
        return m81844r(genericSuperclass);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: m */
    public final Class m81847m() {
        return (Class) m81841n().iterator().next();
    }

    /* JADX INFO: renamed from: o */
    public final TypeSet m81848o() {
        return new TypeSet();
    }

    public String toString() {
        return Types.m81886s(this.f88183b);
    }
}
