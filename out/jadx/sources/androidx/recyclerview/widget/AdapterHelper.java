package androidx.recyclerview.widget;

import androidx.core.util.Pools;
import com.json.C14170v8;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
final class AdapterHelper implements OpReorderer.Callback {

    /* JADX INFO: renamed from: a */
    private Pools.Pool f46406a;

    /* JADX INFO: renamed from: b */
    final ArrayList f46407b;

    /* JADX INFO: renamed from: c */
    final ArrayList f46408c;

    /* JADX INFO: renamed from: d */
    final Callback f46409d;

    /* JADX INFO: renamed from: e */
    Runnable f46410e;

    /* JADX INFO: renamed from: f */
    final boolean f46411f;

    /* JADX INFO: renamed from: g */
    final OpReorderer f46412g;

    /* JADX INFO: renamed from: h */
    private int f46413h;

    interface Callback {
        /* JADX INFO: renamed from: a */
        void mo39571a(int i3, int i4);

        /* JADX INFO: renamed from: b */
        void mo39572b(UpdateOp updateOp);

        /* JADX INFO: renamed from: c */
        void mo39573c(UpdateOp updateOp);

        /* JADX INFO: renamed from: d */
        RecyclerView.ViewHolder mo39574d(int i3);

        /* JADX INFO: renamed from: e */
        void mo39575e(int i3, int i4);

        /* JADX INFO: renamed from: f */
        void mo39576f(int i3, int i4);

        /* JADX INFO: renamed from: g */
        void mo39577g(int i3, int i4);

        /* JADX INFO: renamed from: h */
        void mo39578h(int i3, int i4, Object obj);
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class UpdateOp {

        /* JADX INFO: renamed from: a */
        int f46414a;

        /* JADX INFO: renamed from: b */
        int f46415b;

        /* JADX INFO: renamed from: c */
        Object f46416c;

        /* JADX INFO: renamed from: d */
        int f46417d;

        UpdateOp(int i3, int i4, int i5, Object obj) {
            this.f46414a = i3;
            this.f46415b = i4;
            this.f46417d = i5;
            this.f46416c = obj;
        }

        /* JADX INFO: renamed from: a */
        String m39579a() {
            int i3 = this.f46414a;
            if (i3 == 1) {
                return "add";
            }
            if (i3 == 2) {
                return "rm";
            }
            if (i3 != 4) {
                return i3 != 8 ? "??" : "mv";
            }
            return "up";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UpdateOp)) {
                return false;
            }
            UpdateOp updateOp = (UpdateOp) obj;
            int i3 = this.f46414a;
            if (i3 != updateOp.f46414a) {
                return false;
            }
            if (i3 == 8 && Math.abs(this.f46417d - this.f46415b) == 1 && this.f46417d == updateOp.f46415b && this.f46415b == updateOp.f46417d) {
                return true;
            }
            if (this.f46417d != updateOp.f46417d || this.f46415b != updateOp.f46415b) {
                return false;
            }
            Object obj2 = this.f46416c;
            if (obj2 != null) {
                if (!obj2.equals(updateOp.f46416c)) {
                    return false;
                }
            } else if (updateOp.f46416c != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f46414a * 31) + this.f46415b) * 31) + this.f46417d;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + C14170v8.i.f104246d + m39579a() + ",s:" + this.f46415b + "c:" + this.f46417d + ",p:" + this.f46416c + C14170v8.i.f104248e;
        }
    }

    AdapterHelper(Callback callback) {
        this(callback, false);
    }

    AdapterHelper(Callback callback, boolean z2) {
        this.f46406a = new Pools.SimplePool(30);
        this.f46407b = new ArrayList();
        this.f46408c = new ArrayList();
        this.f46413h = 0;
        this.f46409d = callback;
        this.f46411f = z2;
        this.f46412g = new OpReorderer(this);
    }

    /* JADX INFO: renamed from: c */
    private void m39545c(UpdateOp updateOp) {
        m39551v(updateOp);
    }

    /* JADX INFO: renamed from: d */
    private void m39546d(UpdateOp updateOp) {
        m39551v(updateOp);
    }

    /* JADX INFO: renamed from: f */
    private void m39547f(UpdateOp updateOp) {
        boolean z2;
        byte b3;
        int i3 = updateOp.f46415b;
        int i4 = updateOp.f46417d + i3;
        byte b4 = -1;
        int i5 = i3;
        int i6 = 0;
        while (i5 < i4) {
            if (this.f46409d.mo39574d(i5) != null || m39549h(i5)) {
                if (b4 == 0) {
                    m39550k(mo39553a(2, i3, i6, null));
                    z2 = true;
                } else {
                    z2 = false;
                }
                b3 = 1;
            } else {
                if (b4 == 1) {
                    m39551v(mo39553a(2, i3, i6, null));
                    z2 = true;
                } else {
                    z2 = false;
                }
                b3 = 0;
            }
            if (z2) {
                i5 -= i6;
                i4 -= i6;
                i6 = 1;
            } else {
                i6++;
            }
            i5++;
            b4 = b3;
        }
        if (i6 != updateOp.f46417d) {
            mo39554b(updateOp);
            updateOp = mo39553a(2, i3, i6, null);
        }
        if (b4 == 0) {
            m39550k(updateOp);
        } else {
            m39551v(updateOp);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m39548g(UpdateOp updateOp) {
        int i3 = updateOp.f46415b;
        int i4 = updateOp.f46417d + i3;
        int i5 = i3;
        byte b3 = -1;
        int i6 = 0;
        while (i3 < i4) {
            if (this.f46409d.mo39574d(i3) != null || m39549h(i3)) {
                if (b3 == 0) {
                    m39550k(mo39553a(4, i5, i6, updateOp.f46416c));
                    i5 = i3;
                    i6 = 0;
                }
                b3 = 1;
            } else {
                if (b3 == 1) {
                    m39551v(mo39553a(4, i5, i6, updateOp.f46416c));
                    i5 = i3;
                    i6 = 0;
                }
                b3 = 0;
            }
            i6++;
            i3++;
        }
        if (i6 != updateOp.f46417d) {
            Object obj = updateOp.f46416c;
            mo39554b(updateOp);
            updateOp = mo39553a(4, i5, i6, obj);
        }
        if (b3 == 0) {
            m39550k(updateOp);
        } else {
            m39551v(updateOp);
        }
    }

    /* JADX INFO: renamed from: h */
    private boolean m39549h(int i3) {
        int size = this.f46408c.size();
        for (int i4 = 0; i4 < size; i4++) {
            UpdateOp updateOp = (UpdateOp) this.f46408c.get(i4);
            int i5 = updateOp.f46414a;
            if (i5 == 8) {
                if (m39560n(updateOp.f46417d, i4 + 1) == i3) {
                    return true;
                }
            } else if (i5 == 1) {
                int i6 = updateOp.f46415b;
                int i7 = updateOp.f46417d + i6;
                while (i6 < i7) {
                    if (m39560n(i6, i4 + 1) == i3) {
                        return true;
                    }
                    i6++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    private void m39550k(UpdateOp updateOp) {
        int i3;
        int i4 = updateOp.f46414a;
        if (i4 == 1 || i4 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iM39552z = m39552z(updateOp.f46415b, i4);
        int i5 = updateOp.f46415b;
        int i6 = updateOp.f46414a;
        if (i6 == 2) {
            i3 = 0;
        } else {
            if (i6 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + updateOp);
            }
            i3 = 1;
        }
        int i7 = 1;
        for (int i8 = 1; i8 < updateOp.f46417d; i8++) {
            int iM39552z2 = m39552z(updateOp.f46415b + (i3 * i8), updateOp.f46414a);
            int i9 = updateOp.f46414a;
            if (i9 == 2 ? iM39552z2 != iM39552z : !(i9 == 4 && iM39552z2 == iM39552z + 1)) {
                UpdateOp updateOpMo39553a = mo39553a(i9, iM39552z, i7, updateOp.f46416c);
                m39558l(updateOpMo39553a, i5);
                mo39554b(updateOpMo39553a);
                if (updateOp.f46414a == 4) {
                    i5 += i7;
                }
                iM39552z = iM39552z2;
                i7 = 1;
            } else {
                i7++;
            }
        }
        Object obj = updateOp.f46416c;
        mo39554b(updateOp);
        if (i7 > 0) {
            UpdateOp updateOpMo39553a2 = mo39553a(updateOp.f46414a, iM39552z, i7, obj);
            m39558l(updateOpMo39553a2, i5);
            mo39554b(updateOpMo39553a2);
        }
    }

    /* JADX INFO: renamed from: v */
    private void m39551v(UpdateOp updateOp) {
        this.f46408c.add(updateOp);
        int i3 = updateOp.f46414a;
        if (i3 == 1) {
            this.f46409d.mo39575e(updateOp.f46415b, updateOp.f46417d);
            return;
        }
        if (i3 == 2) {
            this.f46409d.mo39577g(updateOp.f46415b, updateOp.f46417d);
            return;
        }
        if (i3 == 4) {
            this.f46409d.mo39578h(updateOp.f46415b, updateOp.f46417d, updateOp.f46416c);
        } else {
            if (i3 == 8) {
                this.f46409d.mo39571a(updateOp.f46415b, updateOp.f46417d);
                return;
            }
            throw new IllegalArgumentException("Unknown update op type for " + updateOp);
        }
    }

    /* JADX INFO: renamed from: z */
    private int m39552z(int i3, int i4) {
        int i5;
        int i6;
        for (int size = this.f46408c.size() - 1; size >= 0; size--) {
            UpdateOp updateOp = (UpdateOp) this.f46408c.get(size);
            int i7 = updateOp.f46414a;
            if (i7 == 8) {
                int i8 = updateOp.f46415b;
                int i9 = updateOp.f46417d;
                if (i8 < i9) {
                    i6 = i8;
                    i5 = i9;
                } else {
                    i5 = i8;
                    i6 = i9;
                }
                if (i3 < i6 || i3 > i5) {
                    if (i3 < i8) {
                        if (i4 == 1) {
                            updateOp.f46415b = i8 + 1;
                            updateOp.f46417d = i9 + 1;
                        } else if (i4 == 2) {
                            updateOp.f46415b = i8 - 1;
                            updateOp.f46417d = i9 - 1;
                        }
                    }
                } else if (i6 == i8) {
                    if (i4 == 1) {
                        updateOp.f46417d = i9 + 1;
                    } else if (i4 == 2) {
                        updateOp.f46417d = i9 - 1;
                    }
                    i3++;
                } else {
                    if (i4 == 1) {
                        updateOp.f46415b = i8 + 1;
                    } else if (i4 == 2) {
                        updateOp.f46415b = i8 - 1;
                    }
                    i3--;
                }
            } else {
                int i10 = updateOp.f46415b;
                if (i10 <= i3) {
                    if (i7 == 1) {
                        i3 -= updateOp.f46417d;
                    } else if (i7 == 2) {
                        i3 += updateOp.f46417d;
                    }
                } else if (i4 == 1) {
                    updateOp.f46415b = i10 + 1;
                } else if (i4 == 2) {
                    updateOp.f46415b = i10 - 1;
                }
            }
        }
        for (int size2 = this.f46408c.size() - 1; size2 >= 0; size2--) {
            UpdateOp updateOp2 = (UpdateOp) this.f46408c.get(size2);
            if (updateOp2.f46414a == 8) {
                int i11 = updateOp2.f46417d;
                if (i11 == updateOp2.f46415b || i11 < 0) {
                    this.f46408c.remove(size2);
                    mo39554b(updateOp2);
                }
            } else if (updateOp2.f46417d <= 0) {
                this.f46408c.remove(size2);
                mo39554b(updateOp2);
            }
        }
        return i3;
    }

    @Override // androidx.recyclerview.widget.OpReorderer.Callback
    /* JADX INFO: renamed from: a */
    public UpdateOp mo39553a(int i3, int i4, int i5, Object obj) {
        UpdateOp updateOp = (UpdateOp) this.f46406a.mo27660a();
        if (updateOp == null) {
            return new UpdateOp(i3, i4, i5, obj);
        }
        updateOp.f46414a = i3;
        updateOp.f46415b = i4;
        updateOp.f46417d = i5;
        updateOp.f46416c = obj;
        return updateOp;
    }

    @Override // androidx.recyclerview.widget.OpReorderer.Callback
    /* JADX INFO: renamed from: b */
    public void mo39554b(UpdateOp updateOp) {
        if (this.f46411f) {
            return;
        }
        updateOp.f46416c = null;
        this.f46406a.mo27661b(updateOp);
    }

    /* JADX INFO: renamed from: e */
    public int m39555e(int i3) {
        int size = this.f46407b.size();
        for (int i4 = 0; i4 < size; i4++) {
            UpdateOp updateOp = (UpdateOp) this.f46407b.get(i4);
            int i5 = updateOp.f46414a;
            if (i5 != 1) {
                if (i5 == 2) {
                    int i6 = updateOp.f46415b;
                    if (i6 <= i3) {
                        int i7 = updateOp.f46417d;
                        if (i6 + i7 > i3) {
                            return -1;
                        }
                        i3 -= i7;
                    } else {
                        continue;
                    }
                } else if (i5 == 8) {
                    int i8 = updateOp.f46415b;
                    if (i8 == i3) {
                        i3 = updateOp.f46417d;
                    } else {
                        if (i8 < i3) {
                            i3--;
                        }
                        if (updateOp.f46417d <= i3) {
                            i3++;
                        }
                    }
                }
            } else if (updateOp.f46415b <= i3) {
                i3 += updateOp.f46417d;
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: i */
    void m39556i() {
        int size = this.f46408c.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.f46409d.mo39573c((UpdateOp) this.f46408c.get(i3));
        }
        m39569x(this.f46408c);
        this.f46413h = 0;
    }

    /* JADX INFO: renamed from: j */
    void m39557j() {
        m39556i();
        int size = this.f46407b.size();
        for (int i3 = 0; i3 < size; i3++) {
            UpdateOp updateOp = (UpdateOp) this.f46407b.get(i3);
            int i4 = updateOp.f46414a;
            if (i4 == 1) {
                this.f46409d.mo39573c(updateOp);
                this.f46409d.mo39575e(updateOp.f46415b, updateOp.f46417d);
            } else if (i4 == 2) {
                this.f46409d.mo39573c(updateOp);
                this.f46409d.mo39576f(updateOp.f46415b, updateOp.f46417d);
            } else if (i4 == 4) {
                this.f46409d.mo39573c(updateOp);
                this.f46409d.mo39578h(updateOp.f46415b, updateOp.f46417d, updateOp.f46416c);
            } else if (i4 == 8) {
                this.f46409d.mo39573c(updateOp);
                this.f46409d.mo39571a(updateOp.f46415b, updateOp.f46417d);
            }
            Runnable runnable = this.f46410e;
            if (runnable != null) {
                runnable.run();
            }
        }
        m39569x(this.f46407b);
        this.f46413h = 0;
    }

    /* JADX INFO: renamed from: l */
    void m39558l(UpdateOp updateOp, int i3) {
        this.f46409d.mo39572b(updateOp);
        int i4 = updateOp.f46414a;
        if (i4 == 2) {
            this.f46409d.mo39576f(i3, updateOp.f46417d);
        } else {
            if (i4 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            this.f46409d.mo39578h(i3, updateOp.f46417d, updateOp.f46416c);
        }
    }

    /* JADX INFO: renamed from: m */
    int m39559m(int i3) {
        return m39560n(i3, 0);
    }

    /* JADX INFO: renamed from: n */
    int m39560n(int i3, int i4) {
        int size = this.f46408c.size();
        while (i4 < size) {
            UpdateOp updateOp = (UpdateOp) this.f46408c.get(i4);
            int i5 = updateOp.f46414a;
            if (i5 == 8) {
                int i6 = updateOp.f46415b;
                if (i6 == i3) {
                    i3 = updateOp.f46417d;
                } else {
                    if (i6 < i3) {
                        i3--;
                    }
                    if (updateOp.f46417d <= i3) {
                        i3++;
                    }
                }
            } else {
                int i7 = updateOp.f46415b;
                if (i7 > i3) {
                    continue;
                } else if (i5 == 2) {
                    int i8 = updateOp.f46417d;
                    if (i3 < i7 + i8) {
                        return -1;
                    }
                    i3 -= i8;
                } else if (i5 == 1) {
                    i3 += updateOp.f46417d;
                }
            }
            i4++;
        }
        return i3;
    }

    /* JADX INFO: renamed from: o */
    boolean m39561o(int i3) {
        return (i3 & this.f46413h) != 0;
    }

    /* JADX INFO: renamed from: p */
    boolean m39562p() {
        return this.f46407b.size() > 0;
    }

    /* JADX INFO: renamed from: q */
    boolean m39563q() {
        return (this.f46408c.isEmpty() || this.f46407b.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: r */
    boolean m39564r(int i3, int i4, Object obj) {
        if (i4 < 1) {
            return false;
        }
        this.f46407b.add(mo39553a(4, i3, i4, obj));
        this.f46413h |= 4;
        return this.f46407b.size() == 1;
    }

    /* JADX INFO: renamed from: s */
    boolean m39565s(int i3, int i4) {
        if (i4 < 1) {
            return false;
        }
        this.f46407b.add(mo39553a(1, i3, i4, null));
        this.f46413h |= 1;
        return this.f46407b.size() == 1;
    }

    /* JADX INFO: renamed from: t */
    boolean m39566t(int i3, int i4, int i5) {
        if (i3 == i4) {
            return false;
        }
        if (i5 != 1) {
            throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
        }
        this.f46407b.add(mo39553a(8, i3, i4, null));
        this.f46413h |= 8;
        return this.f46407b.size() == 1;
    }

    /* JADX INFO: renamed from: u */
    boolean m39567u(int i3, int i4) {
        if (i4 < 1) {
            return false;
        }
        this.f46407b.add(mo39553a(2, i3, i4, null));
        this.f46413h |= 2;
        return this.f46407b.size() == 1;
    }

    /* JADX INFO: renamed from: w */
    void m39568w() {
        this.f46412g.m39964b(this.f46407b);
        int size = this.f46407b.size();
        for (int i3 = 0; i3 < size; i3++) {
            UpdateOp updateOp = (UpdateOp) this.f46407b.get(i3);
            int i4 = updateOp.f46414a;
            if (i4 == 1) {
                m39545c(updateOp);
            } else if (i4 == 2) {
                m39547f(updateOp);
            } else if (i4 == 4) {
                m39548g(updateOp);
            } else if (i4 == 8) {
                m39546d(updateOp);
            }
            Runnable runnable = this.f46410e;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f46407b.clear();
    }

    /* JADX INFO: renamed from: x */
    void m39569x(List list) {
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            mo39554b((UpdateOp) list.get(i3));
        }
        list.clear();
    }

    /* JADX INFO: renamed from: y */
    void m39570y() {
        m39569x(this.f46407b);
        m39569x(this.f46408c);
        this.f46413h = 0;
    }
}
