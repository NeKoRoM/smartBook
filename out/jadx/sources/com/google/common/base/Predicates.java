package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Predicates {

    /* JADX INFO: loaded from: classes12.dex */
    private static class AndPredicate<T> implements Predicate<T>, Serializable {

        /* JADX INFO: renamed from: b */
        private final List f86038b;

        private AndPredicate(List list) {
            this.f86038b = list;
        }

        @Override // com.google.common.base.Predicate
        public boolean apply(Object obj) {
            for (int i3 = 0; i3 < this.f86038b.size(); i3++) {
                if (!((Predicate) this.f86038b.get(i3)).apply(obj)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object obj) {
            if (obj instanceof AndPredicate) {
                return this.f86038b.equals(((AndPredicate) obj).f86038b);
            }
            return false;
        }

        public int hashCode() {
            return this.f86038b.hashCode() + 306654252;
        }

        public String toString() {
            return Predicates.m79323k("and", this.f86038b);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static class CompositionPredicate<A, B> implements Predicate<A>, Serializable {

        /* JADX INFO: renamed from: b */
        final Predicate f86039b;

        /* JADX INFO: renamed from: c */
        final Function f86040c;

        private CompositionPredicate(Predicate predicate, Function function) {
            this.f86039b = (Predicate) Preconditions.m79303q(predicate);
            this.f86040c = (Function) Preconditions.m79303q(function);
        }

        @Override // com.google.common.base.Predicate
        public boolean apply(Object obj) {
            return this.f86039b.apply(this.f86040c.apply(obj));
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object obj) {
            if (!(obj instanceof CompositionPredicate)) {
                return false;
            }
            CompositionPredicate compositionPredicate = (CompositionPredicate) obj;
            return this.f86040c.equals(compositionPredicate.f86040c) && this.f86039b.equals(compositionPredicate.f86039b);
        }

        public int hashCode() {
            return this.f86040c.hashCode() ^ this.f86039b.hashCode();
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f86039b);
            String strValueOf2 = String.valueOf(this.f86040c);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 2 + strValueOf2.length());
            sb.append(strValueOf);
            sb.append("(");
            sb.append(strValueOf2);
            sb.append(")");
            return sb.toString();
        }
    }

    @GwtIncompatible
    private static class ContainsPatternFromStringPredicate extends ContainsPatternPredicate {
        @Override // com.google.common.base.Predicates.ContainsPatternPredicate
        public String toString() {
            String strMo79216c = this.f86041b.mo79216c();
            StringBuilder sb = new StringBuilder(String.valueOf(strMo79216c).length() + 28);
            sb.append("Predicates.containsPattern(");
            sb.append(strMo79216c);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @GwtIncompatible
    private static class ContainsPatternPredicate implements Predicate<CharSequence>, Serializable {

        /* JADX INFO: renamed from: b */
        final CommonPattern f86041b;

        @Override // com.google.common.base.Predicate
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean apply(CharSequence charSequence) {
            return this.f86041b.mo79215b(charSequence).mo79210b();
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object obj) {
            if (!(obj instanceof ContainsPatternPredicate)) {
                return false;
            }
            ContainsPatternPredicate containsPatternPredicate = (ContainsPatternPredicate) obj;
            return Objects.m79272a(this.f86041b.mo79216c(), containsPatternPredicate.f86041b.mo79216c()) && this.f86041b.mo79214a() == containsPatternPredicate.f86041b.mo79214a();
        }

        public int hashCode() {
            return Objects.m79273b(this.f86041b.mo79216c(), Integer.valueOf(this.f86041b.mo79214a()));
        }

        public String toString() {
            String string = MoreObjects.m79259c(this.f86041b).m79269d("pattern", this.f86041b.mo79216c()).m79267b("pattern.flags", this.f86041b.mo79214a()).toString();
            StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 21);
            sb.append("Predicates.contains(");
            sb.append(string);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static class InPredicate<T> implements Predicate<T>, Serializable {

        /* JADX INFO: renamed from: b */
        private final Collection f86042b;

        private InPredicate(Collection collection) {
            this.f86042b = (Collection) Preconditions.m79303q(collection);
        }

        @Override // com.google.common.base.Predicate
        public boolean apply(Object obj) {
            try {
                return this.f86042b.contains(obj);
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object obj) {
            if (obj instanceof InPredicate) {
                return this.f86042b.equals(((InPredicate) obj).f86042b);
            }
            return false;
        }

        public int hashCode() {
            return this.f86042b.hashCode();
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f86042b);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 15);
            sb.append("Predicates.in(");
            sb.append(strValueOf);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @GwtIncompatible
    private static class InstanceOfPredicate<T> implements Predicate<T>, Serializable {

        /* JADX INFO: renamed from: b */
        private final Class f86043b;

        private InstanceOfPredicate(Class cls) {
            this.f86043b = (Class) Preconditions.m79303q(cls);
        }

        @Override // com.google.common.base.Predicate
        public boolean apply(Object obj) {
            return this.f86043b.isInstance(obj);
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object obj) {
            return (obj instanceof InstanceOfPredicate) && this.f86043b == ((InstanceOfPredicate) obj).f86043b;
        }

        public int hashCode() {
            return this.f86043b.hashCode();
        }

        public String toString() {
            String name = this.f86043b.getName();
            StringBuilder sb = new StringBuilder(name.length() + 23);
            sb.append("Predicates.instanceOf(");
            sb.append(name);
            sb.append(")");
            return sb.toString();
        }
    }

    private static class IsEqualToPredicate implements Predicate<Object>, Serializable {

        /* JADX INFO: renamed from: b */
        private final Object f86044b;

        private IsEqualToPredicate(Object obj) {
            this.f86044b = obj;
        }

        /* JADX INFO: renamed from: a */
        Predicate m79325a() {
            return this;
        }

        @Override // com.google.common.base.Predicate
        public boolean apply(Object obj) {
            return this.f86044b.equals(obj);
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object obj) {
            if (obj instanceof IsEqualToPredicate) {
                return this.f86044b.equals(((IsEqualToPredicate) obj).f86044b);
            }
            return false;
        }

        public int hashCode() {
            return this.f86044b.hashCode();
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f86044b);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 20);
            sb.append("Predicates.equalTo(");
            sb.append(strValueOf);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static class NotPredicate<T> implements Predicate<T>, Serializable {

        /* JADX INFO: renamed from: b */
        final Predicate f86045b;

        NotPredicate(Predicate predicate) {
            this.f86045b = (Predicate) Preconditions.m79303q(predicate);
        }

        @Override // com.google.common.base.Predicate
        public boolean apply(Object obj) {
            return !this.f86045b.apply(obj);
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object obj) {
            if (obj instanceof NotPredicate) {
                return this.f86045b.equals(((NotPredicate) obj).f86045b);
            }
            return false;
        }

        public int hashCode() {
            return ~this.f86045b.hashCode();
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f86045b);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 16);
            sb.append("Predicates.not(");
            sb.append(strValueOf);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    enum ObjectPredicate implements Predicate<Object> {
        ALWAYS_TRUE { // from class: com.google.common.base.Predicates.ObjectPredicate.1
            @Override // com.google.common.base.Predicate
            public boolean apply(Object obj) {
                return true;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysTrue()";
            }
        },
        ALWAYS_FALSE { // from class: com.google.common.base.Predicates.ObjectPredicate.2
            @Override // com.google.common.base.Predicate
            public boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysFalse()";
            }
        },
        IS_NULL { // from class: com.google.common.base.Predicates.ObjectPredicate.3
            @Override // com.google.common.base.Predicate
            public boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.isNull()";
            }
        },
        NOT_NULL { // from class: com.google.common.base.Predicates.ObjectPredicate.4
            @Override // com.google.common.base.Predicate
            public boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.notNull()";
            }
        };

        /* JADX INFO: renamed from: b */
        Predicate m79327b() {
            return this;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static class OrPredicate<T> implements Predicate<T>, Serializable {

        /* JADX INFO: renamed from: b */
        private final List f86051b;

        @Override // com.google.common.base.Predicate
        public boolean apply(Object obj) {
            for (int i3 = 0; i3 < this.f86051b.size(); i3++) {
                if (((Predicate) this.f86051b.get(i3)).apply(obj)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object obj) {
            if (obj instanceof OrPredicate) {
                return this.f86051b.equals(((OrPredicate) obj).f86051b);
            }
            return false;
        }

        public int hashCode() {
            return this.f86051b.hashCode() + 87855567;
        }

        public String toString() {
            return Predicates.m79323k("or", this.f86051b);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @GwtIncompatible
    private static class SubtypeOfPredicate implements Predicate<Class<?>>, Serializable {

        /* JADX INFO: renamed from: b */
        private final Class f86052b;

        @Override // com.google.common.base.Predicate
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean apply(Class cls) {
            return this.f86052b.isAssignableFrom(cls);
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object obj) {
            return (obj instanceof SubtypeOfPredicate) && this.f86052b == ((SubtypeOfPredicate) obj).f86052b;
        }

        public int hashCode() {
            return this.f86052b.hashCode();
        }

        public String toString() {
            String name = this.f86052b.getName();
            StringBuilder sb = new StringBuilder(name.length() + 22);
            sb.append("Predicates.subtypeOf(");
            sb.append(name);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: b */
    public static Predicate m79314b() {
        return ObjectPredicate.ALWAYS_TRUE.m79327b();
    }

    /* JADX INFO: renamed from: c */
    public static Predicate m79315c(Predicate predicate, Predicate predicate2) {
        return new AndPredicate(m79316d((Predicate) Preconditions.m79303q(predicate), (Predicate) Preconditions.m79303q(predicate2)));
    }

    /* JADX INFO: renamed from: d */
    private static List m79316d(Predicate predicate, Predicate predicate2) {
        return Arrays.asList(predicate, predicate2);
    }

    /* JADX INFO: renamed from: e */
    public static Predicate m79317e(Predicate predicate, Function function) {
        return new CompositionPredicate(predicate, function);
    }

    /* JADX INFO: renamed from: f */
    public static Predicate m79318f(Object obj) {
        return obj == null ? m79321i() : new IsEqualToPredicate(obj).m79325a();
    }

    /* JADX INFO: renamed from: g */
    public static Predicate m79319g(Collection collection) {
        return new InPredicate(collection);
    }

    /* JADX INFO: renamed from: h */
    public static Predicate m79320h(Class cls) {
        return new InstanceOfPredicate(cls);
    }

    /* JADX INFO: renamed from: i */
    public static Predicate m79321i() {
        return ObjectPredicate.IS_NULL.m79327b();
    }

    /* JADX INFO: renamed from: j */
    public static Predicate m79322j(Predicate predicate) {
        return new NotPredicate(predicate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static String m79323k(String str, Iterable iterable) {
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
