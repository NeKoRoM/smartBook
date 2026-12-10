package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;

/* JADX INFO: loaded from: classes13.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class Equivalence<T> {

    /* JADX INFO: loaded from: classes3.dex */
    static final class Equals extends Equivalence<Object> implements Serializable {

        /* JADX INFO: renamed from: b */
        static final Equals f85987b = new Equals();

        Equals() {
        }

        @Override // com.google.common.base.Equivalence
        /* JADX INFO: renamed from: a */
        protected boolean mo79226a(Object obj, Object obj2) {
            return obj.equals(obj2);
        }

        @Override // com.google.common.base.Equivalence
        /* JADX INFO: renamed from: b */
        protected int mo79227b(Object obj) {
            return obj.hashCode();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static final class EquivalentToPredicate<T> implements Predicate<T>, Serializable {

        /* JADX INFO: renamed from: b */
        private final Equivalence f85988b;

        /* JADX INFO: renamed from: c */
        private final Object f85989c;

        @Override // com.google.common.base.Predicate
        public boolean apply(Object obj) {
            return this.f85988b.m79228d(obj, this.f85989c);
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EquivalentToPredicate)) {
                return false;
            }
            EquivalentToPredicate equivalentToPredicate = (EquivalentToPredicate) obj;
            return this.f85988b.equals(equivalentToPredicate.f85988b) && Objects.m79272a(this.f85989c, equivalentToPredicate.f85989c);
        }

        public int hashCode() {
            return Objects.m79273b(this.f85988b, this.f85989c);
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f85988b);
            String strValueOf2 = String.valueOf(this.f85989c);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 15 + strValueOf2.length());
            sb.append(strValueOf);
            sb.append(".equivalentTo(");
            sb.append(strValueOf2);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class Identity extends Equivalence<Object> implements Serializable {

        /* JADX INFO: renamed from: b */
        static final Identity f85990b = new Identity();

        Identity() {
        }

        @Override // com.google.common.base.Equivalence
        /* JADX INFO: renamed from: a */
        protected boolean mo79226a(Object obj, Object obj2) {
            return false;
        }

        @Override // com.google.common.base.Equivalence
        /* JADX INFO: renamed from: b */
        protected int mo79227b(Object obj) {
            return System.identityHashCode(obj);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static final class Wrapper<T> implements Serializable {

        /* JADX INFO: renamed from: b */
        private final Equivalence f85991b;

        /* JADX INFO: renamed from: c */
        private final Object f85992c;

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Wrapper)) {
                return false;
            }
            Wrapper wrapper = (Wrapper) obj;
            if (this.f85991b.equals(wrapper.f85991b)) {
                return this.f85991b.m79228d(this.f85992c, wrapper.f85992c);
            }
            return false;
        }

        public int hashCode() {
            return this.f85991b.m79229e(this.f85992c);
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f85991b);
            String strValueOf2 = String.valueOf(this.f85992c);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 7 + strValueOf2.length());
            sb.append(strValueOf);
            sb.append(".wrap(");
            sb.append(strValueOf2);
            sb.append(")");
            return sb.toString();
        }
    }

    protected Equivalence() {
    }

    /* JADX INFO: renamed from: c */
    public static Equivalence m79224c() {
        return Equals.f85987b;
    }

    /* JADX INFO: renamed from: f */
    public static Equivalence m79225f() {
        return Identity.f85990b;
    }

    /* JADX INFO: renamed from: a */
    protected abstract boolean mo79226a(Object obj, Object obj2);

    /* JADX INFO: renamed from: b */
    protected abstract int mo79227b(Object obj);

    /* JADX INFO: renamed from: d */
    public final boolean m79228d(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return mo79226a(obj, obj2);
    }

    /* JADX INFO: renamed from: e */
    public final int m79229e(Object obj) {
        if (obj == null) {
            return 0;
        }
        return mo79227b(obj);
    }
}
