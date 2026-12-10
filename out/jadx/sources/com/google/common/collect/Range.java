package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import java.io.Serializable;
import java.lang.Comparable;

/* JADX INFO: loaded from: classes11.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Range<C extends Comparable> extends RangeGwtSerializationDependencies implements Predicate<C>, Serializable {

    /* JADX INFO: renamed from: d */
    private static final Range f87172d = new Range(Cut.m79943c(), Cut.m79941a());

    /* JADX INFO: renamed from: b */
    final Cut f87173b;

    /* JADX INFO: renamed from: c */
    final Cut f87174c;

    /* JADX INFO: renamed from: com.google.common.collect.Range$1 */
    /* JADX INFO: loaded from: classes10.dex */
    static /* synthetic */ class C112011 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f87175a;

        static {
            int[] iArr = new int[BoundType.values().length];
            f87175a = iArr;
            try {
                iArr[BoundType.OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87175a[BoundType.CLOSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    static class LowerBoundFn implements Function<Range, Cut> {

        /* JADX INFO: renamed from: b */
        static final LowerBoundFn f87176b = new LowerBoundFn();

        LowerBoundFn() {
        }

        @Override // com.google.common.base.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cut apply(Range range) {
            return range.f87173b;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private static class RangeLexOrdering extends Ordering<Range<?>> implements Serializable {

        /* JADX INFO: renamed from: b */
        static final Ordering f87177b = new RangeLexOrdering();

        private RangeLexOrdering() {
        }

        @Override // com.google.common.collect.Ordering, java.util.Comparator
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public int compare(Range range, Range range2) {
            return ComparisonChain.m79904k().mo79907f(range.f87173b, range2.f87173b).mo79907f(range.f87174c, range2.f87174c).mo79911j();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static class UpperBoundFn implements Function<Range, Cut> {

        /* JADX INFO: renamed from: b */
        static final UpperBoundFn f87178b = new UpperBoundFn();

        UpperBoundFn() {
        }

        @Override // com.google.common.base.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cut apply(Range range) {
            return range.f87174c;
        }
    }

    private Range(Cut cut, Cut cut2) {
        this.f87173b = (Cut) Preconditions.m79303q(cut);
        this.f87174c = (Cut) Preconditions.m79303q(cut2);
        if (cut.compareTo(cut2) > 0 || cut == Cut.m79941a() || cut2 == Cut.m79943c()) {
            String strValueOf = String.valueOf(m80933y(cut, cut2));
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "Invalid range: ".concat(strValueOf) : new String("Invalid range: "));
        }
    }

    /* JADX INFO: renamed from: A */
    static Function m80921A() {
        return UpperBoundFn.f87178b;
    }

    /* JADX INFO: renamed from: a */
    public static Range m80922a() {
        return f87172d;
    }

    /* JADX INFO: renamed from: c */
    public static Range m80923c(Comparable comparable) {
        return m80926i(Cut.m79944d(comparable), Cut.m79941a());
    }

    /* JADX INFO: renamed from: d */
    public static Range m80924d(Comparable comparable) {
        return m80926i(Cut.m79943c(), Cut.m79942b(comparable));
    }

    /* JADX INFO: renamed from: f */
    static int m80925f(Comparable comparable, Comparable comparable2) {
        return comparable.compareTo(comparable2);
    }

    /* JADX INFO: renamed from: i */
    static Range m80926i(Cut cut, Cut cut2) {
        return new Range(cut, cut2);
    }

    /* JADX INFO: renamed from: j */
    public static Range m80927j(Comparable comparable, BoundType boundType) {
        int i3 = C112011.f87175a[boundType.ordinal()];
        if (i3 == 1) {
            return m80928m(comparable);
        }
        if (i3 == 2) {
            return m80923c(comparable);
        }
        throw new AssertionError();
    }

    /* JADX INFO: renamed from: m */
    public static Range m80928m(Comparable comparable) {
        return m80926i(Cut.m79942b(comparable), Cut.m79941a());
    }

    /* JADX INFO: renamed from: s */
    public static Range m80929s(Comparable comparable) {
        return m80926i(Cut.m79943c(), Cut.m79944d(comparable));
    }

    /* JADX INFO: renamed from: t */
    static Function m80930t() {
        return LowerBoundFn.f87176b;
    }

    /* JADX INFO: renamed from: w */
    public static Range m80931w(Comparable comparable, BoundType boundType, Comparable comparable2, BoundType boundType2) {
        Preconditions.m79303q(boundType);
        Preconditions.m79303q(boundType2);
        BoundType boundType3 = BoundType.OPEN;
        return m80926i(boundType == boundType3 ? Cut.m79942b(comparable) : Cut.m79944d(comparable), boundType2 == boundType3 ? Cut.m79944d(comparable2) : Cut.m79942b(comparable2));
    }

    /* JADX INFO: renamed from: x */
    static Ordering m80932x() {
        return RangeLexOrdering.f87177b;
    }

    /* JADX INFO: renamed from: y */
    private static String m80933y(Cut cut, Cut cut2) {
        StringBuilder sb = new StringBuilder(16);
        cut.mo79947i(sb);
        sb.append("..");
        cut2.mo79948j(sb);
        return sb.toString();
    }

    /* JADX INFO: renamed from: z */
    public static Range m80934z(Comparable comparable, BoundType boundType) {
        int i3 = C112011.f87175a[boundType.ordinal()];
        if (i3 == 1) {
            return m80929s(comparable);
        }
        if (i3 == 2) {
            return m80924d(comparable);
        }
        throw new AssertionError();
    }

    /* JADX INFO: renamed from: B */
    public BoundType m80935B() {
        return this.f87174c.mo79954r();
    }

    /* JADX INFO: renamed from: C */
    public Comparable m80936C() {
        return this.f87174c.mo79949k();
    }

    @Override // com.google.common.base.Predicate
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean apply(Comparable comparable) {
        return m80939g(comparable);
    }

    /* JADX INFO: renamed from: e */
    public Range m80938e(DiscreteDomain discreteDomain) {
        Preconditions.m79303q(discreteDomain);
        Cut cutMo79945e = this.f87173b.mo79945e(discreteDomain);
        Cut cutMo79945e2 = this.f87174c.mo79945e(discreteDomain);
        return (cutMo79945e == this.f87173b && cutMo79945e2 == this.f87174c) ? this : m80926i(cutMo79945e, cutMo79945e2);
    }

    @Override // com.google.common.base.Predicate
    public boolean equals(Object obj) {
        if (!(obj instanceof Range)) {
            return false;
        }
        Range range = (Range) obj;
        return this.f87173b.equals(range.f87173b) && this.f87174c.equals(range.f87174c);
    }

    /* JADX INFO: renamed from: g */
    public boolean m80939g(Comparable comparable) {
        Preconditions.m79303q(comparable);
        return this.f87173b.mo79951n(comparable) && !this.f87174c.mo79951n(comparable);
    }

    public int hashCode() {
        return (this.f87173b.hashCode() * 31) + this.f87174c.hashCode();
    }

    /* JADX INFO: renamed from: k */
    public boolean m80940k(Range range) {
        return this.f87173b.compareTo(range.f87173b) <= 0 && this.f87174c.compareTo(range.f87174c) >= 0;
    }

    /* JADX INFO: renamed from: n */
    public boolean m80941n() {
        return this.f87173b != Cut.m79943c();
    }

    /* JADX INFO: renamed from: o */
    public boolean m80942o() {
        return this.f87174c != Cut.m79941a();
    }

    /* JADX INFO: renamed from: p */
    public Range m80943p(Range range) {
        int iCompareTo = this.f87173b.compareTo(range.f87173b);
        int iCompareTo2 = this.f87174c.compareTo(range.f87174c);
        if (iCompareTo >= 0 && iCompareTo2 <= 0) {
            return this;
        }
        if (iCompareTo <= 0 && iCompareTo2 >= 0) {
            return range;
        }
        Cut cut = iCompareTo >= 0 ? this.f87173b : range.f87173b;
        Cut cut2 = iCompareTo2 <= 0 ? this.f87174c : range.f87174c;
        Preconditions.m79298l(cut.compareTo(cut2) <= 0, "intersection is undefined for disconnected ranges %s and %s", this, range);
        return m80926i(cut, cut2);
    }

    /* JADX INFO: renamed from: q */
    public boolean m80944q(Range range) {
        return this.f87173b.compareTo(range.f87174c) <= 0 && range.f87173b.compareTo(this.f87174c) <= 0;
    }

    /* JADX INFO: renamed from: r */
    public boolean m80945r() {
        return this.f87173b.equals(this.f87174c);
    }

    public String toString() {
        return m80933y(this.f87173b, this.f87174c);
    }

    /* JADX INFO: renamed from: u */
    public BoundType m80946u() {
        return this.f87173b.mo79953q();
    }

    /* JADX INFO: renamed from: v */
    public Comparable m80947v() {
        return this.f87173b.mo79949k();
    }
}
