package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class TreeMultiset<E> extends AbstractSortedMultiset<E> implements Serializable {

    /* JADX INFO: renamed from: g */
    private final transient Reference f87383g;

    /* JADX INFO: renamed from: h */
    private final transient GeneralRange f87384h;

    /* JADX INFO: renamed from: i */
    private final transient AvlNode f87385i;

    /* JADX INFO: renamed from: com.google.common.collect.TreeMultiset$4 */
    /* JADX INFO: loaded from: classes.dex */
    static /* synthetic */ class C112464 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f87394a;

        static {
            int[] iArr = new int[BoundType.values().length];
            f87394a = iArr;
            try {
                iArr[BoundType.OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87394a[BoundType.CLOSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private enum Aggregate {
        SIZE { // from class: com.google.common.collect.TreeMultiset.Aggregate.1
            @Override // com.google.common.collect.TreeMultiset.Aggregate
            /* JADX INFO: renamed from: b */
            int mo81135b(AvlNode avlNode) {
                return avlNode.f87399b;
            }

            @Override // com.google.common.collect.TreeMultiset.Aggregate
            /* JADX INFO: renamed from: c */
            long mo81136c(AvlNode avlNode) {
                if (avlNode == null) {
                    return 0L;
                }
                return avlNode.f87401d;
            }
        },
        DISTINCT { // from class: com.google.common.collect.TreeMultiset.Aggregate.2
            @Override // com.google.common.collect.TreeMultiset.Aggregate
            /* JADX INFO: renamed from: b */
            int mo81135b(AvlNode avlNode) {
                return 1;
            }

            @Override // com.google.common.collect.TreeMultiset.Aggregate
            /* JADX INFO: renamed from: c */
            long mo81136c(AvlNode avlNode) {
                if (avlNode == null) {
                    return 0L;
                }
                return avlNode.f87400c;
            }
        };

        /* JADX INFO: renamed from: b */
        abstract int mo81135b(AvlNode avlNode);

        /* JADX INFO: renamed from: c */
        abstract long mo81136c(AvlNode avlNode);
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static final class AvlNode<E> {

        /* JADX INFO: renamed from: a */
        private final Object f87398a;

        /* JADX INFO: renamed from: b */
        private int f87399b;

        /* JADX INFO: renamed from: c */
        private int f87400c;

        /* JADX INFO: renamed from: d */
        private long f87401d;

        /* JADX INFO: renamed from: e */
        private int f87402e;

        /* JADX INFO: renamed from: f */
        private AvlNode f87403f;

        /* JADX INFO: renamed from: g */
        private AvlNode f87404g;

        /* JADX INFO: renamed from: h */
        private AvlNode f87405h;

        /* JADX INFO: renamed from: i */
        private AvlNode f87406i;

        AvlNode(Object obj, int i3) {
            Preconditions.m79290d(i3 > 0);
            this.f87398a = obj;
            this.f87399b = i3;
            this.f87401d = i3;
            this.f87400c = 1;
            this.f87402e = 1;
            this.f87403f = null;
            this.f87404g = null;
        }

        /* JADX INFO: renamed from: A */
        private AvlNode m81137A() {
            int iM81163r = m81163r();
            if (iM81163r == -2) {
                Objects.requireNonNull(this.f87404g);
                if (this.f87404g.m81163r() > 0) {
                    this.f87404g = this.f87404g.m81144I();
                }
                return m81143H();
            }
            if (iM81163r != 2) {
                m81139C();
                return this;
            }
            Objects.requireNonNull(this.f87403f);
            if (this.f87403f.m81163r() < 0) {
                this.f87403f = this.f87403f.m81143H();
            }
            return m81144I();
        }

        /* JADX INFO: renamed from: B */
        private void m81138B() {
            m81140D();
            m81139C();
        }

        /* JADX INFO: renamed from: C */
        private void m81139C() {
            this.f87402e = Math.max(m81167y(this.f87403f), m81167y(this.f87404g)) + 1;
        }

        /* JADX INFO: renamed from: D */
        private void m81140D() {
            this.f87400c = TreeMultiset.m81116A(this.f87403f) + 1 + TreeMultiset.m81116A(this.f87404g);
            this.f87401d = ((long) this.f87399b) + m81146M(this.f87403f) + m81146M(this.f87404g);
        }

        /* JADX INFO: renamed from: F */
        private AvlNode m81141F(AvlNode avlNode) {
            AvlNode avlNode2 = this.f87404g;
            if (avlNode2 == null) {
                return this.f87403f;
            }
            this.f87404g = avlNode2.m81141F(avlNode);
            this.f87400c--;
            this.f87401d -= (long) avlNode.f87399b;
            return m81137A();
        }

        /* JADX INFO: renamed from: G */
        private AvlNode m81142G(AvlNode avlNode) {
            AvlNode avlNode2 = this.f87403f;
            if (avlNode2 == null) {
                return this.f87404g;
            }
            this.f87403f = avlNode2.m81142G(avlNode);
            this.f87400c--;
            this.f87401d -= (long) avlNode.f87399b;
            return m81137A();
        }

        /* JADX INFO: renamed from: H */
        private AvlNode m81143H() {
            Preconditions.m79309w(this.f87404g != null);
            AvlNode avlNode = this.f87404g;
            this.f87404g = avlNode.f87403f;
            avlNode.f87403f = this;
            avlNode.f87401d = this.f87401d;
            avlNode.f87400c = this.f87400c;
            m81138B();
            avlNode.m81139C();
            return avlNode;
        }

        /* JADX INFO: renamed from: I */
        private AvlNode m81144I() {
            Preconditions.m79309w(this.f87403f != null);
            AvlNode avlNode = this.f87403f;
            this.f87403f = avlNode.f87404g;
            avlNode.f87404g = this;
            avlNode.f87401d = this.f87401d;
            avlNode.f87400c = this.f87400c;
            m81138B();
            avlNode.m81139C();
            return avlNode;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: L */
        public AvlNode m81145L() {
            AvlNode avlNode = this.f87406i;
            Objects.requireNonNull(avlNode);
            return avlNode;
        }

        /* JADX INFO: renamed from: M */
        private static long m81146M(AvlNode avlNode) {
            if (avlNode == null) {
                return 0L;
            }
            return avlNode.f87401d;
        }

        /* JADX INFO: renamed from: p */
        private AvlNode m81161p(Object obj, int i3) {
            this.f87403f = new AvlNode(obj, i3);
            TreeMultiset.m81120E(m81168z(), this.f87403f, this);
            this.f87402e = Math.max(2, this.f87402e);
            this.f87400c++;
            this.f87401d += (long) i3;
            return this;
        }

        /* JADX INFO: renamed from: q */
        private AvlNode m81162q(Object obj, int i3) {
            AvlNode avlNode = new AvlNode(obj, i3);
            this.f87404g = avlNode;
            TreeMultiset.m81120E(this, avlNode, m81145L());
            this.f87402e = Math.max(2, this.f87402e);
            this.f87400c++;
            this.f87401d += (long) i3;
            return this;
        }

        /* JADX INFO: renamed from: r */
        private int m81163r() {
            return m81167y(this.f87403f) - m81167y(this.f87404g);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: s */
        public AvlNode m81164s(Comparator comparator, Object obj) {
            int iCompare = comparator.compare(obj, m81175x());
            if (iCompare < 0) {
                AvlNode avlNode = this.f87403f;
                return avlNode == null ? this : (AvlNode) MoreObjects.m79257a(avlNode.m81164s(comparator, obj), this);
            }
            if (iCompare == 0) {
                return this;
            }
            AvlNode avlNode2 = this.f87404g;
            if (avlNode2 == null) {
                return null;
            }
            return avlNode2.m81164s(comparator, obj);
        }

        /* JADX INFO: renamed from: u */
        private AvlNode m81165u() {
            int i3 = this.f87399b;
            this.f87399b = 0;
            TreeMultiset.m81119D(m81168z(), m81145L());
            AvlNode avlNode = this.f87403f;
            if (avlNode == null) {
                return this.f87404g;
            }
            AvlNode avlNode2 = this.f87404g;
            if (avlNode2 == null) {
                return avlNode;
            }
            if (avlNode.f87402e >= avlNode2.f87402e) {
                AvlNode avlNodeM81168z = m81168z();
                avlNodeM81168z.f87403f = this.f87403f.m81141F(avlNodeM81168z);
                avlNodeM81168z.f87404g = this.f87404g;
                avlNodeM81168z.f87400c = this.f87400c - 1;
                avlNodeM81168z.f87401d = this.f87401d - ((long) i3);
                return avlNodeM81168z.m81137A();
            }
            AvlNode avlNodeM81145L = m81145L();
            avlNodeM81145L.f87404g = this.f87404g.m81142G(avlNodeM81145L);
            avlNodeM81145L.f87403f = this.f87403f;
            avlNodeM81145L.f87400c = this.f87400c - 1;
            avlNodeM81145L.f87401d = this.f87401d - ((long) i3);
            return avlNodeM81145L.m81137A();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: v */
        public AvlNode m81166v(Comparator comparator, Object obj) {
            int iCompare = comparator.compare(obj, m81175x());
            if (iCompare > 0) {
                AvlNode avlNode = this.f87404g;
                return avlNode == null ? this : (AvlNode) MoreObjects.m79257a(avlNode.m81166v(comparator, obj), this);
            }
            if (iCompare == 0) {
                return this;
            }
            AvlNode avlNode2 = this.f87403f;
            if (avlNode2 == null) {
                return null;
            }
            return avlNode2.m81166v(comparator, obj);
        }

        /* JADX INFO: renamed from: y */
        private static int m81167y(AvlNode avlNode) {
            if (avlNode == null) {
                return 0;
            }
            return avlNode.f87402e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: z */
        public AvlNode m81168z() {
            AvlNode avlNode = this.f87405h;
            Objects.requireNonNull(avlNode);
            return avlNode;
        }

        /* JADX INFO: renamed from: E */
        AvlNode m81169E(Comparator comparator, Object obj, int i3, int[] iArr) {
            int iCompare = comparator.compare(obj, m81175x());
            if (iCompare < 0) {
                AvlNode avlNode = this.f87403f;
                if (avlNode == null) {
                    iArr[0] = 0;
                    return this;
                }
                this.f87403f = avlNode.m81169E(comparator, obj, i3, iArr);
                int i4 = iArr[0];
                if (i4 > 0) {
                    if (i3 >= i4) {
                        this.f87400c--;
                        this.f87401d -= (long) i4;
                    } else {
                        this.f87401d -= (long) i3;
                    }
                }
                return i4 == 0 ? this : m81137A();
            }
            if (iCompare <= 0) {
                int i5 = this.f87399b;
                iArr[0] = i5;
                if (i3 >= i5) {
                    return m81165u();
                }
                this.f87399b = i5 - i3;
                this.f87401d -= (long) i3;
                return this;
            }
            AvlNode avlNode2 = this.f87404g;
            if (avlNode2 == null) {
                iArr[0] = 0;
                return this;
            }
            this.f87404g = avlNode2.m81169E(comparator, obj, i3, iArr);
            int i6 = iArr[0];
            if (i6 > 0) {
                if (i3 >= i6) {
                    this.f87400c--;
                    this.f87401d -= (long) i6;
                } else {
                    this.f87401d -= (long) i3;
                }
            }
            return m81137A();
        }

        /* JADX INFO: renamed from: J */
        AvlNode m81170J(Comparator comparator, Object obj, int i3, int i4, int[] iArr) {
            int iCompare = comparator.compare(obj, m81175x());
            if (iCompare < 0) {
                AvlNode avlNode = this.f87403f;
                if (avlNode == null) {
                    iArr[0] = 0;
                    return (i3 != 0 || i4 <= 0) ? this : m81161p(obj, i4);
                }
                this.f87403f = avlNode.m81170J(comparator, obj, i3, i4, iArr);
                int i5 = iArr[0];
                if (i5 == i3) {
                    if (i4 == 0 && i5 != 0) {
                        this.f87400c--;
                    } else if (i4 > 0 && i5 == 0) {
                        this.f87400c++;
                    }
                    this.f87401d += (long) (i4 - i5);
                }
                return m81137A();
            }
            if (iCompare <= 0) {
                int i6 = this.f87399b;
                iArr[0] = i6;
                if (i3 == i6) {
                    if (i4 == 0) {
                        return m81165u();
                    }
                    this.f87401d += (long) (i4 - i6);
                    this.f87399b = i4;
                }
                return this;
            }
            AvlNode avlNode2 = this.f87404g;
            if (avlNode2 == null) {
                iArr[0] = 0;
                return (i3 != 0 || i4 <= 0) ? this : m81162q(obj, i4);
            }
            this.f87404g = avlNode2.m81170J(comparator, obj, i3, i4, iArr);
            int i7 = iArr[0];
            if (i7 == i3) {
                if (i4 == 0 && i7 != 0) {
                    this.f87400c--;
                } else if (i4 > 0 && i7 == 0) {
                    this.f87400c++;
                }
                this.f87401d += (long) (i4 - i7);
            }
            return m81137A();
        }

        /* JADX INFO: renamed from: K */
        AvlNode m81171K(Comparator comparator, Object obj, int i3, int[] iArr) {
            int iCompare = comparator.compare(obj, m81175x());
            if (iCompare < 0) {
                AvlNode avlNode = this.f87403f;
                if (avlNode == null) {
                    iArr[0] = 0;
                    return i3 > 0 ? m81161p(obj, i3) : this;
                }
                this.f87403f = avlNode.m81171K(comparator, obj, i3, iArr);
                if (i3 == 0 && iArr[0] != 0) {
                    this.f87400c--;
                } else if (i3 > 0 && iArr[0] == 0) {
                    this.f87400c++;
                }
                this.f87401d += (long) (i3 - iArr[0]);
                return m81137A();
            }
            if (iCompare <= 0) {
                int i4 = this.f87399b;
                iArr[0] = i4;
                if (i3 == 0) {
                    return m81165u();
                }
                this.f87401d += (long) (i3 - i4);
                this.f87399b = i3;
                return this;
            }
            AvlNode avlNode2 = this.f87404g;
            if (avlNode2 == null) {
                iArr[0] = 0;
                return i3 > 0 ? m81162q(obj, i3) : this;
            }
            this.f87404g = avlNode2.m81171K(comparator, obj, i3, iArr);
            if (i3 == 0 && iArr[0] != 0) {
                this.f87400c--;
            } else if (i3 > 0 && iArr[0] == 0) {
                this.f87400c++;
            }
            this.f87401d += (long) (i3 - iArr[0]);
            return m81137A();
        }

        /* JADX INFO: renamed from: o */
        AvlNode m81172o(Comparator comparator, Object obj, int i3, int[] iArr) {
            int iCompare = comparator.compare(obj, m81175x());
            if (iCompare < 0) {
                AvlNode avlNode = this.f87403f;
                if (avlNode == null) {
                    iArr[0] = 0;
                    return m81161p(obj, i3);
                }
                int i4 = avlNode.f87402e;
                AvlNode avlNodeM81172o = avlNode.m81172o(comparator, obj, i3, iArr);
                this.f87403f = avlNodeM81172o;
                if (iArr[0] == 0) {
                    this.f87400c++;
                }
                this.f87401d += (long) i3;
                return avlNodeM81172o.f87402e == i4 ? this : m81137A();
            }
            if (iCompare <= 0) {
                int i5 = this.f87399b;
                iArr[0] = i5;
                long j3 = i3;
                Preconditions.m79290d(((long) i5) + j3 <= 2147483647L);
                this.f87399b += i3;
                this.f87401d += j3;
                return this;
            }
            AvlNode avlNode2 = this.f87404g;
            if (avlNode2 == null) {
                iArr[0] = 0;
                return m81162q(obj, i3);
            }
            int i6 = avlNode2.f87402e;
            AvlNode avlNodeM81172o2 = avlNode2.m81172o(comparator, obj, i3, iArr);
            this.f87404g = avlNodeM81172o2;
            if (iArr[0] == 0) {
                this.f87400c++;
            }
            this.f87401d += (long) i3;
            return avlNodeM81172o2.f87402e == i6 ? this : m81137A();
        }

        /* JADX INFO: renamed from: t */
        int m81173t(Comparator comparator, Object obj) {
            int iCompare = comparator.compare(obj, m81175x());
            if (iCompare < 0) {
                AvlNode avlNode = this.f87403f;
                if (avlNode == null) {
                    return 0;
                }
                return avlNode.m81173t(comparator, obj);
            }
            if (iCompare <= 0) {
                return this.f87399b;
            }
            AvlNode avlNode2 = this.f87404g;
            if (avlNode2 == null) {
                return 0;
            }
            return avlNode2.m81173t(comparator, obj);
        }

        public String toString() {
            return Multisets.m80828g(m81175x(), m81174w()).toString();
        }

        /* JADX INFO: renamed from: w */
        int m81174w() {
            return this.f87399b;
        }

        /* JADX INFO: renamed from: x */
        Object m81175x() {
            return NullnessCasts.m80854a(this.f87398a);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static final class Reference<T> {

        /* JADX INFO: renamed from: a */
        private Object f87407a;

        /* JADX INFO: renamed from: a */
        public void m81176a(Object obj, Object obj2) {
            if (this.f87407a != obj) {
                throw new ConcurrentModificationException();
            }
            this.f87407a = obj2;
        }

        /* JADX INFO: renamed from: b */
        void m81177b() {
            this.f87407a = null;
        }

        /* JADX INFO: renamed from: c */
        public Object m81178c() {
            return this.f87407a;
        }
    }

    TreeMultiset(Reference reference, GeneralRange generalRange, AvlNode avlNode) {
        super(generalRange.m80100a());
        this.f87383g = reference;
        this.f87384h = generalRange;
        this.f87385i = avlNode;
    }

    /* JADX INFO: renamed from: A */
    static int m81116A(AvlNode avlNode) {
        if (avlNode == null) {
            return 0;
        }
        return avlNode.f87400c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public AvlNode m81117B() {
        AvlNode avlNodeM81145L;
        AvlNode avlNode = (AvlNode) this.f87383g.m81178c();
        if (avlNode == null) {
            return null;
        }
        if (this.f87384h.m80106i()) {
            Object objM80854a = NullnessCasts.m80854a(this.f87384h.m80103e());
            avlNodeM81145L = avlNode.m81164s(comparator(), objM80854a);
            if (avlNodeM81145L == null) {
                return null;
            }
            if (this.f87384h.m80102d() == BoundType.OPEN && comparator().compare(objM80854a, avlNodeM81145L.m81175x()) == 0) {
                avlNodeM81145L = avlNodeM81145L.m81145L();
            }
        } else {
            avlNodeM81145L = this.f87385i.m81145L();
        }
        if (avlNodeM81145L == this.f87385i || !this.f87384h.m80101b(avlNodeM81145L.m81175x())) {
            return null;
        }
        return avlNodeM81145L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public AvlNode m81118C() {
        AvlNode avlNodeM81168z;
        AvlNode avlNode = (AvlNode) this.f87383g.m81178c();
        if (avlNode == null) {
            return null;
        }
        if (this.f87384h.m80107j()) {
            Object objM80854a = NullnessCasts.m80854a(this.f87384h.m80105g());
            avlNodeM81168z = avlNode.m81166v(comparator(), objM80854a);
            if (avlNodeM81168z == null) {
                return null;
            }
            if (this.f87384h.m80104f() == BoundType.OPEN && comparator().compare(objM80854a, avlNodeM81168z.m81175x()) == 0) {
                avlNodeM81168z = avlNodeM81168z.m81168z();
            }
        } else {
            avlNodeM81168z = this.f87385i.m81168z();
        }
        if (avlNodeM81168z == this.f87385i || !this.f87384h.m80101b(avlNodeM81168z.m81175x())) {
            return null;
        }
        return avlNodeM81168z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public static void m81119D(AvlNode avlNode, AvlNode avlNode2) {
        avlNode.f87406i = avlNode2;
        avlNode2.f87405h = avlNode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public static void m81120E(AvlNode avlNode, AvlNode avlNode2, AvlNode avlNode3) {
        m81119D(avlNode, avlNode2);
        m81119D(avlNode2, avlNode3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public Multiset.Entry m81121F(final AvlNode avlNode) {
        return new Multisets.AbstractEntry<E>() { // from class: com.google.common.collect.TreeMultiset.1
            @Override // com.google.common.collect.Multiset.Entry
            /* JADX INFO: renamed from: a */
            public Object mo80032a() {
                return avlNode.m81175x();
            }

            @Override // com.google.common.collect.Multiset.Entry
            public int getCount() {
                int iM81174w = avlNode.m81174w();
                return iM81174w == 0 ? TreeMultiset.this.mo79679R1(mo80032a()) : iM81174w;
            }
        };
    }

    /* JADX INFO: renamed from: x */
    private long m81129x(Aggregate aggregate, AvlNode avlNode) {
        long jMo81136c;
        long jM81129x;
        if (avlNode == null) {
            return 0L;
        }
        int iCompare = comparator().compare(NullnessCasts.m80854a(this.f87384h.m80105g()), avlNode.m81175x());
        if (iCompare > 0) {
            return m81129x(aggregate, avlNode.f87404g);
        }
        if (iCompare == 0) {
            int i3 = C112464.f87394a[this.f87384h.m80104f().ordinal()];
            if (i3 != 1) {
                if (i3 == 2) {
                    return aggregate.mo81136c(avlNode.f87404g);
                }
                throw new AssertionError();
            }
            jMo81136c = aggregate.mo81135b(avlNode);
            jM81129x = aggregate.mo81136c(avlNode.f87404g);
        } else {
            jMo81136c = aggregate.mo81136c(avlNode.f87404g) + ((long) aggregate.mo81135b(avlNode));
            jM81129x = m81129x(aggregate, avlNode.f87403f);
        }
        return jMo81136c + jM81129x;
    }

    /* JADX INFO: renamed from: y */
    private long m81130y(Aggregate aggregate, AvlNode avlNode) {
        long jMo81136c;
        long jM81130y;
        if (avlNode == null) {
            return 0L;
        }
        int iCompare = comparator().compare(NullnessCasts.m80854a(this.f87384h.m80103e()), avlNode.m81175x());
        if (iCompare < 0) {
            return m81130y(aggregate, avlNode.f87403f);
        }
        if (iCompare == 0) {
            int i3 = C112464.f87394a[this.f87384h.m80102d().ordinal()];
            if (i3 != 1) {
                if (i3 == 2) {
                    return aggregate.mo81136c(avlNode.f87403f);
                }
                throw new AssertionError();
            }
            jMo81136c = aggregate.mo81135b(avlNode);
            jM81130y = aggregate.mo81136c(avlNode.f87403f);
        } else {
            jMo81136c = aggregate.mo81136c(avlNode.f87403f) + ((long) aggregate.mo81135b(avlNode));
            jM81130y = m81130y(aggregate, avlNode.f87404g);
        }
        return jMo81136c + jM81130y;
    }

    /* JADX INFO: renamed from: z */
    private long m81131z(Aggregate aggregate) {
        AvlNode avlNode = (AvlNode) this.f87383g.m81178c();
        long jMo81136c = aggregate.mo81136c(avlNode);
        if (this.f87384h.m80106i()) {
            jMo81136c -= m81130y(aggregate, avlNode);
        }
        return this.f87384h.m80107j() ? jMo81136c - m81129x(aggregate, avlNode) : jMo81136c;
    }

    @Override // com.google.common.collect.Multiset
    /* JADX INFO: renamed from: R1 */
    public int mo79679R1(Object obj) {
        try {
            AvlNode avlNode = (AvlNode) this.f87383g.m81178c();
            if (this.f87384h.m80101b(obj) && avlNode != null) {
                return avlNode.m81173t(comparator(), obj);
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    @Override // com.google.common.collect.SortedMultiset
    /* JADX INFO: renamed from: T1 */
    public SortedMultiset mo79979T1(Object obj, BoundType boundType) {
        return new TreeMultiset(this.f87383g, this.f87384h.m80108k(GeneralRange.m80098c(comparator(), obj, boundType)), this.f87385i);
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    /* JADX INFO: renamed from: X0 */
    public int mo79680X0(Object obj, int i3) {
        CollectPreconditions.m79768b(i3, "count");
        if (!this.f87384h.m80101b(obj)) {
            Preconditions.m79290d(i3 == 0);
            return 0;
        }
        AvlNode avlNode = (AvlNode) this.f87383g.m81178c();
        if (avlNode == null) {
            if (i3 > 0) {
                mo79686q(obj, i3);
            }
            return 0;
        }
        int[] iArr = new int[1];
        this.f87383g.m81176a(avlNode, avlNode.m81171K(comparator(), obj, i3, iArr));
        return iArr[0];
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        if (this.f87384h.m80106i() || this.f87384h.m80107j()) {
            Iterators.m80427e(mo79683g());
            return;
        }
        AvlNode avlNodeM81145L = this.f87385i.m81145L();
        while (true) {
            AvlNode avlNode = this.f87385i;
            if (avlNodeM81145L == avlNode) {
                m81119D(avlNode, avlNode);
                this.f87383g.m81177b();
                return;
            }
            AvlNode avlNodeM81145L2 = avlNodeM81145L.m81145L();
            avlNodeM81145L.f87399b = 0;
            avlNodeM81145L.f87403f = null;
            avlNodeM81145L.f87404g = null;
            avlNodeM81145L.f87405h = null;
            avlNodeM81145L.f87406i = null;
            avlNodeM81145L = avlNodeM81145L2;
        }
    }

    @Override // com.google.common.collect.AbstractSortedMultiset, com.google.common.collect.SortedMultiset, com.google.common.collect.SortedIterable
    public /* bridge */ /* synthetic */ Comparator comparator() {
        return super.comparator();
    }

    @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public /* bridge */ /* synthetic */ boolean contains(Object obj) {
        return super.contains(obj);
    }

    @Override // com.google.common.collect.AbstractMultiset
    /* JADX INFO: renamed from: e */
    int mo79681e() {
        return Ints.m81719m(m81131z(Aggregate.DISTINCT));
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.AbstractMultiset
    /* JADX INFO: renamed from: f */
    Iterator mo79682f() {
        return Multisets.m80826e(mo79683g());
    }

    @Override // com.google.common.collect.AbstractSortedMultiset, com.google.common.collect.SortedMultiset
    public /* bridge */ /* synthetic */ Multiset.Entry firstEntry() {
        return super.firstEntry();
    }

    @Override // com.google.common.collect.AbstractMultiset
    /* JADX INFO: renamed from: g */
    Iterator mo79683g() {
        return new Iterator<Multiset.Entry<E>>() { // from class: com.google.common.collect.TreeMultiset.2

            /* JADX INFO: renamed from: b */
            AvlNode f87388b;

            /* JADX INFO: renamed from: c */
            Multiset.Entry f87389c;

            {
                this.f87388b = TreeMultiset.this.m81117B();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Multiset.Entry next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                TreeMultiset treeMultiset = TreeMultiset.this;
                AvlNode avlNode = this.f87388b;
                Objects.requireNonNull(avlNode);
                Multiset.Entry entryM81121F = treeMultiset.m81121F(avlNode);
                this.f87389c = entryM81121F;
                if (this.f87388b.m81145L() == TreeMultiset.this.f87385i) {
                    this.f87388b = null;
                } else {
                    this.f87388b = this.f87388b.m81145L();
                }
                return entryM81121F;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                if (this.f87388b == null) {
                    return false;
                }
                if (!TreeMultiset.this.f87384h.m80109m(this.f87388b.m81175x())) {
                    return true;
                }
                this.f87388b = null;
                return false;
            }

            @Override // java.util.Iterator
            public void remove() {
                Preconditions.m79310x(this.f87389c != null, "no calls to next() since the last call to remove()");
                TreeMultiset.this.mo79680X0(this.f87389c.mo80032a(), 0);
                this.f87389c = null;
            }
        };
    }

    @Override // com.google.common.collect.AbstractSortedMultiset, com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    /* JADX INFO: renamed from: i */
    public /* bridge */ /* synthetic */ NavigableSet mo79697i() {
        return super.mo79697i();
    }

    @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.Multiset
    public Iterator iterator() {
        return Multisets.m80830i(this);
    }

    @Override // com.google.common.collect.AbstractSortedMultiset, com.google.common.collect.SortedMultiset
    public /* bridge */ /* synthetic */ Multiset.Entry lastEntry() {
        return super.lastEntry();
    }

    @Override // com.google.common.collect.AbstractSortedMultiset
    /* JADX INFO: renamed from: m */
    Iterator mo79711m() {
        return new Iterator<Multiset.Entry<E>>() { // from class: com.google.common.collect.TreeMultiset.3

            /* JADX INFO: renamed from: b */
            AvlNode f87391b;

            /* JADX INFO: renamed from: c */
            Multiset.Entry f87392c = null;

            {
                this.f87391b = TreeMultiset.this.m81118C();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Multiset.Entry next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Objects.requireNonNull(this.f87391b);
                Multiset.Entry entryM81121F = TreeMultiset.this.m81121F(this.f87391b);
                this.f87392c = entryM81121F;
                if (this.f87391b.m81168z() == TreeMultiset.this.f87385i) {
                    this.f87391b = null;
                } else {
                    this.f87391b = this.f87391b.m81168z();
                }
                return entryM81121F;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                if (this.f87391b == null) {
                    return false;
                }
                if (!TreeMultiset.this.f87384h.m80110n(this.f87391b.m81175x())) {
                    return true;
                }
                this.f87391b = null;
                return false;
            }

            @Override // java.util.Iterator
            public void remove() {
                Preconditions.m79310x(this.f87392c != null, "no calls to next() since the last call to remove()");
                TreeMultiset.this.mo79680X0(this.f87392c.mo80032a(), 0);
                this.f87392c = null;
            }
        };
    }

    @Override // com.google.common.collect.AbstractSortedMultiset, com.google.common.collect.SortedMultiset
    public /* bridge */ /* synthetic */ Multiset.Entry pollFirstEntry() {
        return super.pollFirstEntry();
    }

    @Override // com.google.common.collect.AbstractSortedMultiset, com.google.common.collect.SortedMultiset
    public /* bridge */ /* synthetic */ Multiset.Entry pollLastEntry() {
        return super.pollLastEntry();
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    /* JADX INFO: renamed from: q */
    public int mo79686q(Object obj, int i3) {
        CollectPreconditions.m79768b(i3, "occurrences");
        if (i3 == 0) {
            return mo79679R1(obj);
        }
        Preconditions.m79290d(this.f87384h.m80101b(obj));
        AvlNode avlNode = (AvlNode) this.f87383g.m81178c();
        if (avlNode != null) {
            int[] iArr = new int[1];
            this.f87383g.m81176a(avlNode, avlNode.m81172o(comparator(), obj, i3, iArr));
            return iArr[0];
        }
        comparator().compare(obj, obj);
        AvlNode avlNode2 = new AvlNode(obj, i3);
        AvlNode avlNode3 = this.f87385i;
        m81120E(avlNode3, avlNode2, avlNode3);
        this.f87383g.m81176a(avlNode, avlNode2);
        return 0;
    }

    @Override // com.google.common.collect.AbstractSortedMultiset, com.google.common.collect.SortedMultiset
    /* JADX INFO: renamed from: r */
    public /* bridge */ /* synthetic */ SortedMultiset mo79712r() {
        return super.mo79712r();
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    /* JADX INFO: renamed from: r0 */
    public boolean mo79687r0(Object obj, int i3, int i4) {
        CollectPreconditions.m79768b(i4, "newCount");
        CollectPreconditions.m79768b(i3, "oldCount");
        Preconditions.m79290d(this.f87384h.m80101b(obj));
        AvlNode avlNode = (AvlNode) this.f87383g.m81178c();
        if (avlNode != null) {
            int[] iArr = new int[1];
            this.f87383g.m81176a(avlNode, avlNode.m81170J(comparator(), obj, i3, i4, iArr));
            return iArr[0] == i3;
        }
        if (i3 != 0) {
            return false;
        }
        if (i4 > 0) {
            mo79686q(obj, i4);
        }
        return true;
    }

    @Override // com.google.common.collect.AbstractSortedMultiset, com.google.common.collect.SortedMultiset
    /* JADX INFO: renamed from: s1 */
    public /* bridge */ /* synthetic */ SortedMultiset mo79713s1(Object obj, BoundType boundType, Object obj2, BoundType boundType2) {
        return super.mo79713s1(obj, boundType, obj2, boundType2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public int size() {
        return Ints.m81719m(m81131z(Aggregate.SIZE));
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    /* JADX INFO: renamed from: w1 */
    public int mo79688w1(Object obj, int i3) {
        CollectPreconditions.m79768b(i3, "occurrences");
        if (i3 == 0) {
            return mo79679R1(obj);
        }
        AvlNode avlNode = (AvlNode) this.f87383g.m81178c();
        int[] iArr = new int[1];
        try {
            if (this.f87384h.m80101b(obj) && avlNode != null) {
                this.f87383g.m81176a(avlNode, avlNode.m81169E(comparator(), obj, i3, iArr));
                return iArr[0];
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    @Override // com.google.common.collect.SortedMultiset
    /* JADX INFO: renamed from: y0 */
    public SortedMultiset mo79985y0(Object obj, BoundType boundType) {
        return new TreeMultiset(this.f87383g, this.f87384h.m80108k(GeneralRange.m80099o(comparator(), obj, boundType)), this.f87385i);
    }
}
