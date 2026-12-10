package com.applovin.exoplayer2.common.base;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes4.dex */
public final class Predicates {

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.Predicates$b */
    /* JADX INFO: loaded from: classes3.dex */
    private static class C4076b implements Predicate, Serializable {

        /* JADX INFO: renamed from: a */
        private final List f52546a;

        private C4076b(List list) {
            this.f52546a = list;
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean apply(Object obj) {
            for (int i3 = 0; i3 < this.f52546a.size(); i3++) {
                if (!((Predicate) this.f52546a.get(i3)).apply(obj)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean equals(Object obj) {
            if (obj instanceof C4076b) {
                return this.f52546a.equals(((C4076b) obj).f52546a);
            }
            return false;
        }

        public int hashCode() {
            return this.f52546a.hashCode() + 306654252;
        }

        public String toString() {
            return Predicates.toStringHelper("and", this.f52546a);
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.Predicates$c */
    private static class C4077c implements Predicate, Serializable {

        /* JADX INFO: renamed from: a */
        final Predicate f52547a;

        /* JADX INFO: renamed from: b */
        final Function f52548b;

        private C4077c(Predicate predicate, Function function) {
            this.f52547a = (Predicate) Preconditions.checkNotNull(predicate);
            this.f52548b = (Function) Preconditions.checkNotNull(function);
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean apply(Object obj) {
            return this.f52547a.apply(this.f52548b.apply(obj));
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean equals(Object obj) {
            if (!(obj instanceof C4077c)) {
                return false;
            }
            C4077c c4077c = (C4077c) obj;
            return this.f52548b.equals(c4077c.f52548b) && this.f52547a.equals(c4077c.f52547a);
        }

        public int hashCode() {
            return this.f52548b.hashCode() ^ this.f52547a.hashCode();
        }

        public String toString() {
            return this.f52547a + "(" + this.f52548b + ")";
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.Predicates$d */
    /* JADX INFO: loaded from: classes13.dex */
    private static class C4078d implements Predicate, Serializable {

        /* JADX INFO: renamed from: a */
        private final Collection f52549a;

        private C4078d(Collection collection) {
            this.f52549a = (Collection) Preconditions.checkNotNull(collection);
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean apply(Object obj) {
            try {
                return this.f52549a.contains(obj);
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean equals(Object obj) {
            if (obj instanceof C4078d) {
                return this.f52549a.equals(((C4078d) obj).f52549a);
            }
            return false;
        }

        public int hashCode() {
            return this.f52549a.hashCode();
        }

        public String toString() {
            return "Predicates.in(" + this.f52549a + ")";
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.Predicates$e */
    /* JADX INFO: loaded from: classes5.dex */
    private static class C4079e implements Predicate, Serializable {

        /* JADX INFO: renamed from: a */
        private final Class f52550a;

        private C4079e(Class cls) {
            this.f52550a = (Class) Preconditions.checkNotNull(cls);
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean apply(Object obj) {
            return this.f52550a.isInstance(obj);
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean equals(Object obj) {
            return (obj instanceof C4079e) && this.f52550a == ((C4079e) obj).f52550a;
        }

        public int hashCode() {
            return this.f52550a.hashCode();
        }

        public String toString() {
            return "Predicates.instanceOf(" + this.f52550a.getName() + ")";
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.Predicates$f */
    /* JADX INFO: loaded from: classes11.dex */
    private static class C4080f implements Predicate, Serializable {

        /* JADX INFO: renamed from: a */
        private final Object f52551a;

        private C4080f(Object obj) {
            this.f52551a = obj;
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean apply(Object obj) {
            return this.f52551a.equals(obj);
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean equals(Object obj) {
            if (obj instanceof C4080f) {
                return this.f52551a.equals(((C4080f) obj).f52551a);
            }
            return false;
        }

        public int hashCode() {
            return this.f52551a.hashCode();
        }

        public String toString() {
            return "Predicates.equalTo(" + this.f52551a + ")";
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.Predicates$g */
    /* JADX INFO: loaded from: classes8.dex */
    private static class C4081g implements Predicate, Serializable {

        /* JADX INFO: renamed from: a */
        final Predicate f52552a;

        C4081g(Predicate predicate) {
            this.f52552a = (Predicate) Preconditions.checkNotNull(predicate);
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean apply(Object obj) {
            return !this.f52552a.apply(obj);
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean equals(Object obj) {
            if (obj instanceof C4081g) {
                return this.f52552a.equals(((C4081g) obj).f52552a);
            }
            return false;
        }

        public int hashCode() {
            return ~this.f52552a.hashCode();
        }

        public String toString() {
            return "Predicates.not(" + this.f52552a + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.Predicates$h */
    /* JADX INFO: loaded from: classes12.dex */
    static abstract class EnumC4082h implements Predicate {

        /* JADX INFO: renamed from: a */
        public static final EnumC4082h f52553a = new a("ALWAYS_TRUE", 0);

        /* JADX INFO: renamed from: b */
        public static final EnumC4082h f52554b = new b("ALWAYS_FALSE", 1);

        /* JADX INFO: renamed from: c */
        public static final EnumC4082h f52555c = new c("IS_NULL", 2);

        /* JADX INFO: renamed from: d */
        public static final EnumC4082h f52556d = new d("NOT_NULL", 3);

        /* JADX INFO: renamed from: f */
        private static final /* synthetic */ EnumC4082h[] f52557f = m45500a();

        /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.Predicates$h$a */
        /* JADX INFO: loaded from: classes9.dex */
        final enum a extends EnumC4082h {
            a(String str, int i3) {
                super(str, i3);
            }

            @Override // com.applovin.exoplayer2.common.base.Predicate
            public boolean apply(Object obj) {
                return true;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysTrue()";
            }
        }

        /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.Predicates$h$b */
        /* JADX INFO: loaded from: classes9.dex */
        final enum b extends EnumC4082h {
            b(String str, int i3) {
                super(str, i3);
            }

            @Override // com.applovin.exoplayer2.common.base.Predicate
            public boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysFalse()";
            }
        }

        /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.Predicates$h$c */
        /* JADX INFO: loaded from: classes11.dex */
        final enum c extends EnumC4082h {
            c(String str, int i3) {
                super(str, i3);
            }

            @Override // com.applovin.exoplayer2.common.base.Predicate
            public boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.isNull()";
            }
        }

        /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.Predicates$h$d */
        /* JADX INFO: loaded from: classes3.dex */
        final enum d extends EnumC4082h {
            d(String str, int i3) {
                super(str, i3);
            }

            @Override // com.applovin.exoplayer2.common.base.Predicate
            public boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.notNull()";
            }
        }

        private EnumC4082h(String str, int i3) {
            super(str, i3);
        }

        /* JADX INFO: renamed from: a */
        private static /* synthetic */ EnumC4082h[] m45500a() {
            return new EnumC4082h[]{f52553a, f52554b, f52555c, f52556d};
        }

        public static EnumC4082h valueOf(String str) {
            return (EnumC4082h) Enum.valueOf(EnumC4082h.class, str);
        }

        public static EnumC4082h[] values() {
            return (EnumC4082h[]) f52557f.clone();
        }

        /* JADX INFO: renamed from: b */
        Predicate m45501b() {
            return this;
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.Predicates$i */
    /* JADX INFO: loaded from: classes13.dex */
    private static class C4083i implements Predicate, Serializable {

        /* JADX INFO: renamed from: a */
        private final List f52558a;

        private C4083i(List list) {
            this.f52558a = list;
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean apply(Object obj) {
            for (int i3 = 0; i3 < this.f52558a.size(); i3++) {
                if (((Predicate) this.f52558a.get(i3)).apply(obj)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean equals(Object obj) {
            if (obj instanceof C4083i) {
                return this.f52558a.equals(((C4083i) obj).f52558a);
            }
            return false;
        }

        public int hashCode() {
            return this.f52558a.hashCode() + 87855567;
        }

        public String toString() {
            return Predicates.toStringHelper("or", this.f52558a);
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.Predicates$j */
    /* JADX INFO: loaded from: classes5.dex */
    private static class C4084j implements Predicate, Serializable {

        /* JADX INFO: renamed from: a */
        private final Class f52559a;

        private C4084j(Class cls) {
            this.f52559a = (Class) Preconditions.checkNotNull(cls);
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean apply(Class cls) {
            return this.f52559a.isAssignableFrom(cls);
        }

        @Override // com.applovin.exoplayer2.common.base.Predicate
        public boolean equals(Object obj) {
            return (obj instanceof C4084j) && this.f52559a == ((C4084j) obj).f52559a;
        }

        public int hashCode() {
            return this.f52559a.hashCode();
        }

        public String toString() {
            return "Predicates.subtypeOf(" + this.f52559a.getName() + ")";
        }
    }

    private Predicates() {
    }

    public static <T> Predicate<T> alwaysFalse() {
        return EnumC4082h.f52554b.m45501b();
    }

    public static <T> Predicate<T> alwaysTrue() {
        return EnumC4082h.f52553a.m45501b();
    }

    public static <T> Predicate<T> and(Predicate<? super T> predicate, Predicate<? super T> predicate2) {
        return new C4076b(asList((Predicate) Preconditions.checkNotNull(predicate), (Predicate) Preconditions.checkNotNull(predicate2)));
    }

    public static <T> Predicate<T> and(Iterable<? extends Predicate<? super T>> iterable) {
        return new C4076b(defensiveCopy(iterable));
    }

    @SafeVarargs
    public static <T> Predicate<T> and(Predicate<? super T>... predicateArr) {
        return new C4076b(defensiveCopy(predicateArr));
    }

    private static <T> List<Predicate<? super T>> asList(Predicate<? super T> predicate, Predicate<? super T> predicate2) {
        return Arrays.asList(predicate, predicate2);
    }

    public static <A, B> Predicate<A> compose(Predicate<B> predicate, Function<A, ? extends B> function) {
        return new C4077c(predicate, function);
    }

    static <T> List<T> defensiveCopy(Iterable<T> iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Preconditions.checkNotNull(it.next()));
        }
        return arrayList;
    }

    private static <T> List<T> defensiveCopy(T... tArr) {
        return defensiveCopy(Arrays.asList(tArr));
    }

    public static <T> Predicate<T> equalTo(@NullableDecl T t2) {
        return t2 == null ? isNull() : new C4080f(t2);
    }

    /* JADX INFO: renamed from: in */
    public static <T> Predicate<T> m45496in(Collection<? extends T> collection) {
        return new C4078d(collection);
    }

    public static Predicate<Object> instanceOf(Class<?> cls) {
        return new C4079e(cls);
    }

    public static <T> Predicate<T> isNull() {
        return EnumC4082h.f52555c.m45501b();
    }

    public static <T> Predicate<T> not(Predicate<T> predicate) {
        return new C4081g(predicate);
    }

    public static <T> Predicate<T> notNull() {
        return EnumC4082h.f52556d.m45501b();
    }

    /* JADX INFO: renamed from: or */
    public static <T> Predicate<T> m45497or(Predicate<? super T> predicate, Predicate<? super T> predicate2) {
        return new C4083i(asList((Predicate) Preconditions.checkNotNull(predicate), (Predicate) Preconditions.checkNotNull(predicate2)));
    }

    /* JADX INFO: renamed from: or */
    public static <T> Predicate<T> m45498or(Iterable<? extends Predicate<? super T>> iterable) {
        return new C4083i(defensiveCopy(iterable));
    }

    @SafeVarargs
    /* JADX INFO: renamed from: or */
    public static <T> Predicate<T> m45499or(Predicate<? super T>... predicateArr) {
        return new C4083i(defensiveCopy(predicateArr));
    }

    public static Predicate<Class<?>> subtypeOf(Class<?> cls) {
        return new C4084j(cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String toStringHelper(String str, Iterable<?> iterable) {
        StringBuilder sb = new StringBuilder("Predicates.");
        sb.append(str);
        sb.append('(');
        boolean z2 = true;
        for (Object obj : iterable) {
            if (!z2) {
                sb.append(',');
            }
            sb.append(obj);
            z2 = false;
        }
        sb.append(')');
        return sb.toString();
    }
}
