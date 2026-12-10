package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Booleans;
import com.unity3d.services.UnityAdsConstants;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes11.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class Cut<C extends Comparable> implements Comparable<Cut<C>>, Serializable {

    /* JADX INFO: renamed from: b */
    final Comparable f86547b;

    /* JADX INFO: renamed from: com.google.common.collect.Cut$1 */
    /* JADX INFO: loaded from: classes.dex */
    static /* synthetic */ class C110921 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f86548a;

        static {
            int[] iArr = new int[BoundType.values().length];
            f86548a = iArr;
            try {
                iArr[BoundType.CLOSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86548a[BoundType.OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class AboveAll extends Cut<Comparable<?>> {

        /* JADX INFO: renamed from: c */
        private static final AboveAll f86549c = new AboveAll();

        private AboveAll() {
            super("");
        }

        @Override // com.google.common.collect.Cut, java.lang.Comparable
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public int compareTo(Cut cut) {
            return cut == this ? 0 : 1;
        }

        @Override // com.google.common.collect.Cut
        public int hashCode() {
            return System.identityHashCode(this);
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: i */
        void mo79947i(StringBuilder sb) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: j */
        void mo79948j(StringBuilder sb) {
            sb.append("+∞)");
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: k */
        Comparable mo79949k() {
            throw new IllegalStateException("range unbounded on this side");
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: m */
        Comparable mo79950m(DiscreteDomain discreteDomain) {
            return discreteDomain.mo79992b();
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: n */
        boolean mo79951n(Comparable comparable) {
            return false;
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: p */
        Comparable mo79952p(DiscreteDomain discreteDomain) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: q */
        BoundType mo79953q() {
            throw new AssertionError("this statement should be unreachable");
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: r */
        BoundType mo79954r() {
            throw new IllegalStateException();
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: s */
        Cut mo79955s(BoundType boundType, DiscreteDomain discreteDomain) {
            throw new AssertionError("this statement should be unreachable");
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: t */
        Cut mo79956t(BoundType boundType, DiscreteDomain discreteDomain) {
            throw new IllegalStateException();
        }

        public String toString() {
            return "+∞";
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static final class AboveValue<C extends Comparable> extends Cut<C> {
        AboveValue(Comparable comparable) {
            super((Comparable) Preconditions.m79303q(comparable));
        }

        @Override // com.google.common.collect.Cut, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return super.compareTo((Cut) obj);
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: e */
        Cut mo79945e(DiscreteDomain discreteDomain) {
            Comparable comparableMo79952p = mo79952p(discreteDomain);
            return comparableMo79952p != null ? Cut.m79944d(comparableMo79952p) : Cut.m79941a();
        }

        @Override // com.google.common.collect.Cut
        public int hashCode() {
            return ~this.f86547b.hashCode();
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: i */
        void mo79947i(StringBuilder sb) {
            sb.append('(');
            sb.append(this.f86547b);
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: j */
        void mo79948j(StringBuilder sb) {
            sb.append(this.f86547b);
            sb.append(']');
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: m */
        Comparable mo79950m(DiscreteDomain discreteDomain) {
            return this.f86547b;
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: n */
        boolean mo79951n(Comparable comparable) {
            return Range.m80925f(this.f86547b, comparable) < 0;
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: p */
        Comparable mo79952p(DiscreteDomain discreteDomain) {
            return discreteDomain.mo79994d(this.f86547b);
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: q */
        BoundType mo79953q() {
            return BoundType.OPEN;
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: r */
        BoundType mo79954r() {
            return BoundType.CLOSED;
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: s */
        Cut mo79955s(BoundType boundType, DiscreteDomain discreteDomain) {
            int i3 = C110921.f86548a[boundType.ordinal()];
            if (i3 == 1) {
                Comparable comparableMo79994d = discreteDomain.mo79994d(this.f86547b);
                return comparableMo79994d == null ? Cut.m79943c() : Cut.m79944d(comparableMo79994d);
            }
            if (i3 == 2) {
                return this;
            }
            throw new AssertionError();
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: t */
        Cut mo79956t(BoundType boundType, DiscreteDomain discreteDomain) {
            int i3 = C110921.f86548a[boundType.ordinal()];
            if (i3 == 1) {
                return this;
            }
            if (i3 != 2) {
                throw new AssertionError();
            }
            Comparable comparableMo79994d = discreteDomain.mo79994d(this.f86547b);
            return comparableMo79994d == null ? Cut.m79941a() : Cut.m79944d(comparableMo79994d);
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f86547b);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 2);
            sb.append(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
            sb.append(strValueOf);
            sb.append("\\");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private static final class BelowAll extends Cut<Comparable<?>> {

        /* JADX INFO: renamed from: c */
        private static final BelowAll f86550c = new BelowAll();

        private BelowAll() {
            super("");
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: e */
        Cut mo79945e(DiscreteDomain discreteDomain) {
            try {
                return Cut.m79944d(discreteDomain.mo79993c());
            } catch (NoSuchElementException unused) {
                return this;
            }
        }

        @Override // com.google.common.collect.Cut, java.lang.Comparable
        /* JADX INFO: renamed from: g */
        public int compareTo(Cut cut) {
            return cut == this ? 0 : -1;
        }

        @Override // com.google.common.collect.Cut
        public int hashCode() {
            return System.identityHashCode(this);
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: i */
        void mo79947i(StringBuilder sb) {
            sb.append("(-∞");
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: j */
        void mo79948j(StringBuilder sb) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: k */
        Comparable mo79949k() {
            throw new IllegalStateException("range unbounded on this side");
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: m */
        Comparable mo79950m(DiscreteDomain discreteDomain) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: n */
        boolean mo79951n(Comparable comparable) {
            return true;
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: p */
        Comparable mo79952p(DiscreteDomain discreteDomain) {
            return discreteDomain.mo79993c();
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: q */
        BoundType mo79953q() {
            throw new IllegalStateException();
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: r */
        BoundType mo79954r() {
            throw new AssertionError("this statement should be unreachable");
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: s */
        Cut mo79955s(BoundType boundType, DiscreteDomain discreteDomain) {
            throw new IllegalStateException();
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: t */
        Cut mo79956t(BoundType boundType, DiscreteDomain discreteDomain) {
            throw new AssertionError("this statement should be unreachable");
        }

        public String toString() {
            return "-∞";
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static final class BelowValue<C extends Comparable> extends Cut<C> {
        BelowValue(Comparable comparable) {
            super((Comparable) Preconditions.m79303q(comparable));
        }

        @Override // com.google.common.collect.Cut, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return super.compareTo((Cut) obj);
        }

        @Override // com.google.common.collect.Cut
        public int hashCode() {
            return this.f86547b.hashCode();
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: i */
        void mo79947i(StringBuilder sb) {
            sb.append('[');
            sb.append(this.f86547b);
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: j */
        void mo79948j(StringBuilder sb) {
            sb.append(this.f86547b);
            sb.append(')');
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: m */
        Comparable mo79950m(DiscreteDomain discreteDomain) {
            return discreteDomain.mo79996f(this.f86547b);
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: n */
        boolean mo79951n(Comparable comparable) {
            return Range.m80925f(this.f86547b, comparable) <= 0;
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: p */
        Comparable mo79952p(DiscreteDomain discreteDomain) {
            return this.f86547b;
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: q */
        BoundType mo79953q() {
            return BoundType.CLOSED;
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: r */
        BoundType mo79954r() {
            return BoundType.OPEN;
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: s */
        Cut mo79955s(BoundType boundType, DiscreteDomain discreteDomain) {
            int i3 = C110921.f86548a[boundType.ordinal()];
            if (i3 == 1) {
                return this;
            }
            if (i3 != 2) {
                throw new AssertionError();
            }
            Comparable comparableMo79996f = discreteDomain.mo79996f(this.f86547b);
            return comparableMo79996f == null ? Cut.m79943c() : new AboveValue(comparableMo79996f);
        }

        @Override // com.google.common.collect.Cut
        /* JADX INFO: renamed from: t */
        Cut mo79956t(BoundType boundType, DiscreteDomain discreteDomain) {
            int i3 = C110921.f86548a[boundType.ordinal()];
            if (i3 == 1) {
                Comparable comparableMo79996f = discreteDomain.mo79996f(this.f86547b);
                return comparableMo79996f == null ? Cut.m79941a() : new AboveValue(comparableMo79996f);
            }
            if (i3 == 2) {
                return this;
            }
            throw new AssertionError();
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f86547b);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 2);
            sb.append("\\");
            sb.append(strValueOf);
            sb.append(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
            return sb.toString();
        }
    }

    Cut(Comparable comparable) {
        this.f86547b = comparable;
    }

    /* JADX INFO: renamed from: a */
    static Cut m79941a() {
        return AboveAll.f86549c;
    }

    /* JADX INFO: renamed from: b */
    static Cut m79942b(Comparable comparable) {
        return new AboveValue(comparable);
    }

    /* JADX INFO: renamed from: c */
    static Cut m79943c() {
        return BelowAll.f86550c;
    }

    /* JADX INFO: renamed from: d */
    static Cut m79944d(Comparable comparable) {
        return new BelowValue(comparable);
    }

    /* JADX INFO: renamed from: e */
    Cut mo79945e(DiscreteDomain discreteDomain) {
        return this;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Cut)) {
            return false;
        }
        try {
            return compareTo((Cut) obj) == 0;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: g */
    public int compareTo(Cut cut) {
        if (cut == m79943c()) {
            return 1;
        }
        if (cut == m79941a()) {
            return -1;
        }
        int iM80925f = Range.m80925f(this.f86547b, cut.f86547b);
        return iM80925f != 0 ? iM80925f : Booleans.m81620c(this instanceof AboveValue, cut instanceof AboveValue);
    }

    public abstract int hashCode();

    /* JADX INFO: renamed from: i */
    abstract void mo79947i(StringBuilder sb);

    /* JADX INFO: renamed from: j */
    abstract void mo79948j(StringBuilder sb);

    /* JADX INFO: renamed from: k */
    Comparable mo79949k() {
        return this.f86547b;
    }

    /* JADX INFO: renamed from: m */
    abstract Comparable mo79950m(DiscreteDomain discreteDomain);

    /* JADX INFO: renamed from: n */
    abstract boolean mo79951n(Comparable comparable);

    /* JADX INFO: renamed from: p */
    abstract Comparable mo79952p(DiscreteDomain discreteDomain);

    /* JADX INFO: renamed from: q */
    abstract BoundType mo79953q();

    /* JADX INFO: renamed from: r */
    abstract BoundType mo79954r();

    /* JADX INFO: renamed from: s */
    abstract Cut mo79955s(BoundType boundType, DiscreteDomain discreteDomain);

    /* JADX INFO: renamed from: t */
    abstract Cut mo79956t(BoundType boundType, DiscreteDomain discreteDomain);
}
