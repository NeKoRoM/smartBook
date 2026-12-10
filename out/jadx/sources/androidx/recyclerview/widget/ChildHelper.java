package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
class ChildHelper {

    /* JADX INFO: renamed from: a */
    final Callback f46473a;

    /* JADX INFO: renamed from: b */
    final Bucket f46474b = new Bucket();

    /* JADX INFO: renamed from: c */
    final List f46475c = new ArrayList();

    /* JADX INFO: loaded from: classes6.dex */
    static class Bucket {

        /* JADX INFO: renamed from: a */
        long f46476a = 0;

        /* JADX INFO: renamed from: b */
        Bucket f46477b;

        Bucket() {
        }

        /* JADX INFO: renamed from: c */
        private void m39646c() {
            if (this.f46477b == null) {
                this.f46477b = new Bucket();
            }
        }

        /* JADX INFO: renamed from: a */
        void m39647a(int i3) {
            if (i3 < 64) {
                this.f46476a &= ~(1 << i3);
                return;
            }
            Bucket bucket = this.f46477b;
            if (bucket != null) {
                bucket.m39647a(i3 - 64);
            }
        }

        /* JADX INFO: renamed from: b */
        int m39648b(int i3) {
            Bucket bucket = this.f46477b;
            if (bucket == null) {
                return i3 >= 64 ? Long.bitCount(this.f46476a) : Long.bitCount(this.f46476a & ((1 << i3) - 1));
            }
            return i3 < 64 ? Long.bitCount(this.f46476a & ((1 << i3) - 1)) : bucket.m39648b(i3 - 64) + Long.bitCount(this.f46476a);
        }

        /* JADX INFO: renamed from: d */
        boolean m39649d(int i3) {
            if (i3 < 64) {
                return (this.f46476a & (1 << i3)) != 0;
            }
            m39646c();
            return this.f46477b.m39649d(i3 - 64);
        }

        /* JADX INFO: renamed from: e */
        void m39650e(int i3, boolean z2) {
            if (i3 >= 64) {
                m39646c();
                this.f46477b.m39650e(i3 - 64, z2);
                return;
            }
            long j3 = this.f46476a;
            boolean z3 = (Long.MIN_VALUE & j3) != 0;
            long j4 = (1 << i3) - 1;
            this.f46476a = ((j3 & (~j4)) << 1) | (j3 & j4);
            if (z2) {
                m39653h(i3);
            } else {
                m39647a(i3);
            }
            if (z3 || this.f46477b != null) {
                m39646c();
                this.f46477b.m39650e(0, z3);
            }
        }

        /* JADX INFO: renamed from: f */
        boolean m39651f(int i3) {
            if (i3 >= 64) {
                m39646c();
                return this.f46477b.m39651f(i3 - 64);
            }
            long j3 = 1 << i3;
            long j4 = this.f46476a;
            boolean z2 = (j4 & j3) != 0;
            long j5 = j4 & (~j3);
            this.f46476a = j5;
            long j6 = j3 - 1;
            this.f46476a = (j5 & j6) | Long.rotateRight((~j6) & j5, 1);
            Bucket bucket = this.f46477b;
            if (bucket != null) {
                if (bucket.m39649d(0)) {
                    m39653h(63);
                }
                this.f46477b.m39651f(0);
            }
            return z2;
        }

        /* JADX INFO: renamed from: g */
        void m39652g() {
            this.f46476a = 0L;
            Bucket bucket = this.f46477b;
            if (bucket != null) {
                bucket.m39652g();
            }
        }

        /* JADX INFO: renamed from: h */
        void m39653h(int i3) {
            if (i3 < 64) {
                this.f46476a |= 1 << i3;
            } else {
                m39646c();
                this.f46477b.m39653h(i3 - 64);
            }
        }

        public String toString() {
            if (this.f46477b == null) {
                return Long.toBinaryString(this.f46476a);
            }
            return this.f46477b.toString() + "xx" + Long.toBinaryString(this.f46476a);
        }
    }

    interface Callback {
        /* JADX INFO: renamed from: J */
        int mo39654J();

        /* JADX INFO: renamed from: K */
        View mo39655K(int i3);

        /* JADX INFO: renamed from: L */
        void mo39656L(View view);

        /* JADX INFO: renamed from: M */
        RecyclerView.ViewHolder mo39657M(View view);

        /* JADX INFO: renamed from: N */
        void mo39658N();

        /* JADX INFO: renamed from: O */
        void mo39659O(View view, int i3, ViewGroup.LayoutParams layoutParams);

        /* JADX INFO: renamed from: P */
        void mo39660P(int i3);

        /* JADX INFO: renamed from: Q */
        int mo39661Q(View view);

        /* JADX INFO: renamed from: R */
        void mo39662R(View view);

        /* JADX INFO: renamed from: S */
        void mo39663S(int i3);

        void addView(View view, int i3);
    }

    ChildHelper(Callback callback) {
        this.f46473a = callback;
    }

    /* JADX INFO: renamed from: h */
    private int m39626h(int i3) {
        if (i3 < 0) {
            return -1;
        }
        int iMo39654J = this.f46473a.mo39654J();
        int i4 = i3;
        while (i4 < iMo39654J) {
            int iM39648b = i3 - (i4 - this.f46474b.m39648b(i4));
            if (iM39648b == 0) {
                while (this.f46474b.m39649d(i4)) {
                    i4++;
                }
                return i4;
            }
            i4 += iM39648b;
        }
        return -1;
    }

    /* JADX INFO: renamed from: l */
    private void m39627l(View view) {
        this.f46475c.add(view);
        this.f46473a.mo39656L(view);
    }

    /* JADX INFO: renamed from: t */
    private boolean m39628t(View view) {
        if (!this.f46475c.remove(view)) {
            return false;
        }
        this.f46473a.mo39662R(view);
        return true;
    }

    /* JADX INFO: renamed from: a */
    void m39629a(View view, int i3, boolean z2) {
        int iMo39654J = i3 < 0 ? this.f46473a.mo39654J() : m39626h(i3);
        this.f46474b.m39650e(iMo39654J, z2);
        if (z2) {
            m39627l(view);
        }
        this.f46473a.addView(view, iMo39654J);
    }

    /* JADX INFO: renamed from: b */
    void m39630b(View view, boolean z2) {
        m39629a(view, -1, z2);
    }

    /* JADX INFO: renamed from: c */
    void m39631c(View view, int i3, ViewGroup.LayoutParams layoutParams, boolean z2) {
        int iMo39654J = i3 < 0 ? this.f46473a.mo39654J() : m39626h(i3);
        this.f46474b.m39650e(iMo39654J, z2);
        if (z2) {
            m39627l(view);
        }
        this.f46473a.mo39659O(view, iMo39654J, layoutParams);
    }

    /* JADX INFO: renamed from: d */
    void m39632d(int i3) {
        int iM39626h = m39626h(i3);
        this.f46474b.m39651f(iM39626h);
        this.f46473a.mo39660P(iM39626h);
    }

    /* JADX INFO: renamed from: e */
    View m39633e(int i3) {
        int size = this.f46475c.size();
        for (int i4 = 0; i4 < size; i4++) {
            View view = (View) this.f46475c.get(i4);
            RecyclerView.ViewHolder viewHolderMo39657M = this.f46473a.mo39657M(view);
            if (viewHolderMo39657M.getLayoutPosition() == i3 && !viewHolderMo39657M.isInvalid() && !viewHolderMo39657M.isRemoved()) {
                return view;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    View m39634f(int i3) {
        return this.f46473a.mo39655K(m39626h(i3));
    }

    /* JADX INFO: renamed from: g */
    int m39635g() {
        return this.f46473a.mo39654J() - this.f46475c.size();
    }

    /* JADX INFO: renamed from: i */
    View m39636i(int i3) {
        return this.f46473a.mo39655K(i3);
    }

    /* JADX INFO: renamed from: j */
    int m39637j() {
        return this.f46473a.mo39654J();
    }

    /* JADX INFO: renamed from: k */
    void m39638k(View view) {
        int iMo39661Q = this.f46473a.mo39661Q(view);
        if (iMo39661Q >= 0) {
            this.f46474b.m39653h(iMo39661Q);
            m39627l(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    /* JADX INFO: renamed from: m */
    int m39639m(View view) {
        int iMo39661Q = this.f46473a.mo39661Q(view);
        if (iMo39661Q == -1 || this.f46474b.m39649d(iMo39661Q)) {
            return -1;
        }
        return iMo39661Q - this.f46474b.m39648b(iMo39661Q);
    }

    /* JADX INFO: renamed from: n */
    boolean m39640n(View view) {
        return this.f46475c.contains(view);
    }

    /* JADX INFO: renamed from: o */
    void m39641o() {
        this.f46474b.m39652g();
        for (int size = this.f46475c.size() - 1; size >= 0; size--) {
            this.f46473a.mo39662R((View) this.f46475c.get(size));
            this.f46475c.remove(size);
        }
        this.f46473a.mo39658N();
    }

    /* JADX INFO: renamed from: p */
    void m39642p(View view) {
        int iMo39661Q = this.f46473a.mo39661Q(view);
        if (iMo39661Q < 0) {
            return;
        }
        if (this.f46474b.m39651f(iMo39661Q)) {
            m39628t(view);
        }
        this.f46473a.mo39663S(iMo39661Q);
    }

    /* JADX INFO: renamed from: q */
    void m39643q(int i3) {
        int iM39626h = m39626h(i3);
        View viewMo39655K = this.f46473a.mo39655K(iM39626h);
        if (viewMo39655K == null) {
            return;
        }
        if (this.f46474b.m39651f(iM39626h)) {
            m39628t(viewMo39655K);
        }
        this.f46473a.mo39663S(iM39626h);
    }

    /* JADX INFO: renamed from: r */
    boolean m39644r(View view) {
        int iMo39661Q = this.f46473a.mo39661Q(view);
        if (iMo39661Q == -1) {
            m39628t(view);
            return true;
        }
        if (!this.f46474b.m39649d(iMo39661Q)) {
            return false;
        }
        this.f46474b.m39651f(iMo39661Q);
        m39628t(view);
        this.f46473a.mo39663S(iMo39661Q);
        return true;
    }

    /* JADX INFO: renamed from: s */
    void m39645s(View view) {
        int iMo39661Q = this.f46473a.mo39661Q(view);
        if (iMo39661Q < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        if (this.f46474b.m39649d(iMo39661Q)) {
            this.f46474b.m39647a(iMo39661Q);
            m39628t(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public String toString() {
        return this.f46474b.toString() + ", hidden list:" + this.f46475c.size();
    }
}
