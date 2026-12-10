package androidx.recyclerview.widget;

import android.util.Log;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes11.dex */
public class AsyncListUtil<T> {

    /* JADX INFO: renamed from: a */
    final Class f46444a;

    /* JADX INFO: renamed from: b */
    final int f46445b;

    /* JADX INFO: renamed from: c */
    final DataCallback f46446c;

    /* JADX INFO: renamed from: d */
    final ViewCallback f46447d;

    /* JADX INFO: renamed from: e */
    final TileList f46448e;

    /* JADX INFO: renamed from: f */
    final ThreadUtil.MainThreadCallback f46449f;

    /* JADX INFO: renamed from: g */
    final ThreadUtil.BackgroundCallback f46450g;

    /* JADX INFO: renamed from: h */
    final int[] f46451h;

    /* JADX INFO: renamed from: i */
    final int[] f46452i;

    /* JADX INFO: renamed from: j */
    final int[] f46453j;

    /* JADX INFO: renamed from: k */
    boolean f46454k;

    /* JADX INFO: renamed from: l */
    private int f46455l;

    /* JADX INFO: renamed from: m */
    int f46456m;

    /* JADX INFO: renamed from: n */
    int f46457n;

    /* JADX INFO: renamed from: o */
    int f46458o;

    /* JADX INFO: renamed from: p */
    final SparseIntArray f46459p;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.AsyncListUtil$1 */
    /* JADX INFO: loaded from: classes10.dex */
    class C32931 implements ThreadUtil.MainThreadCallback<T> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AsyncListUtil f46460a;

        /* JADX INFO: renamed from: d */
        private boolean m39601d(int i3) {
            return i3 == this.f46460a.f46458o;
        }

        /* JADX INFO: renamed from: e */
        private void m39602e() {
            for (int i3 = 0; i3 < this.f46460a.f46448e.m40270e(); i3++) {
                AsyncListUtil asyncListUtil = this.f46460a;
                asyncListUtil.f46450g.mo39616d(asyncListUtil.f46448e.m40268c(i3));
            }
            this.f46460a.f46448e.m40267b();
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
        /* JADX INFO: renamed from: a */
        public void mo39603a(int i3, int i4) {
            if (m39601d(i3)) {
                AsyncListUtil asyncListUtil = this.f46460a;
                asyncListUtil.f46456m = i4;
                asyncListUtil.f46447d.m39623c();
                AsyncListUtil asyncListUtil2 = this.f46460a;
                asyncListUtil2.f46457n = asyncListUtil2.f46458o;
                m39602e();
                AsyncListUtil asyncListUtil3 = this.f46460a;
                asyncListUtil3.f46454k = false;
                asyncListUtil3.m39600a();
            }
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
        /* JADX INFO: renamed from: b */
        public void mo39604b(int i3, int i4) {
            if (m39601d(i3)) {
                TileList.Tile tileM40269d = this.f46460a.f46448e.m40269d(i4);
                if (tileM40269d != null) {
                    this.f46460a.f46450g.mo39616d(tileM40269d);
                    return;
                }
                Log.e("AsyncListUtil", "tile not found @" + i4);
            }
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
        /* JADX INFO: renamed from: c */
        public void mo39605c(int i3, TileList.Tile tile) {
            if (!m39601d(i3)) {
                this.f46460a.f46450g.mo39616d(tile);
                return;
            }
            TileList.Tile tileM40266a = this.f46460a.f46448e.m40266a(tile);
            if (tileM40266a != null) {
                Log.e("AsyncListUtil", "duplicate tile @" + tileM40266a.f46931b);
                this.f46460a.f46450g.mo39616d(tileM40266a);
            }
            int i4 = tile.f46931b + tile.f46932c;
            int i5 = 0;
            while (i5 < this.f46460a.f46459p.size()) {
                int iKeyAt = this.f46460a.f46459p.keyAt(i5);
                if (tile.f46931b > iKeyAt || iKeyAt >= i4) {
                    i5++;
                } else {
                    this.f46460a.f46459p.removeAt(i5);
                    this.f46460a.f46447d.m39624d(iKeyAt);
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.AsyncListUtil$2 */
    /* JADX INFO: loaded from: classes5.dex */
    class C32942 implements ThreadUtil.BackgroundCallback<T> {

        /* JADX INFO: renamed from: a */
        private TileList.Tile f46461a;

        /* JADX INFO: renamed from: b */
        final SparseBooleanArray f46462b;

        /* JADX INFO: renamed from: c */
        private int f46463c;

        /* JADX INFO: renamed from: d */
        private int f46464d;

        /* JADX INFO: renamed from: e */
        private int f46465e;

        /* JADX INFO: renamed from: f */
        private int f46466f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ AsyncListUtil f46467g;

        /* JADX INFO: renamed from: e */
        private TileList.Tile m39606e() {
            TileList.Tile tile = this.f46461a;
            if (tile != null) {
                this.f46461a = tile.f46933d;
                return tile;
            }
            AsyncListUtil asyncListUtil = this.f46467g;
            return new TileList.Tile(asyncListUtil.f46444a, asyncListUtil.f46445b);
        }

        /* JADX INFO: renamed from: f */
        private void m39607f(TileList.Tile tile) {
            this.f46462b.put(tile.f46931b, true);
            this.f46467g.f46449f.mo39605c(this.f46463c, tile);
        }

        /* JADX INFO: renamed from: g */
        private void m39608g(int i3) {
            int iM39618b = this.f46467g.f46446c.m39618b();
            while (this.f46462b.size() >= iM39618b) {
                int iKeyAt = this.f46462b.keyAt(0);
                SparseBooleanArray sparseBooleanArray = this.f46462b;
                int iKeyAt2 = sparseBooleanArray.keyAt(sparseBooleanArray.size() - 1);
                int i4 = this.f46465e - iKeyAt;
                int i5 = iKeyAt2 - this.f46466f;
                if (i4 > 0 && (i4 >= i5 || i3 == 2)) {
                    m39611j(iKeyAt);
                } else {
                    if (i5 <= 0) {
                        return;
                    }
                    if (i4 >= i5 && i3 != 1) {
                        return;
                    } else {
                        m39611j(iKeyAt2);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: h */
        private int m39609h(int i3) {
            return i3 - (i3 % this.f46467g.f46445b);
        }

        /* JADX INFO: renamed from: i */
        private boolean m39610i(int i3) {
            return this.f46462b.get(i3);
        }

        /* JADX INFO: renamed from: j */
        private void m39611j(int i3) {
            this.f46462b.delete(i3);
            this.f46467g.f46449f.mo39604b(this.f46463c, i3);
        }

        /* JADX INFO: renamed from: k */
        private void m39612k(int i3, int i4, int i5, boolean z2) {
            int i6 = i3;
            while (i6 <= i4) {
                this.f46467g.f46450g.mo39614b(z2 ? (i4 + i3) - i6 : i6, i5);
                i6 += this.f46467g.f46445b;
            }
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        /* JADX INFO: renamed from: a */
        public void mo39613a(int i3, int i4, int i5, int i6, int i7) {
            if (i3 > i4) {
                return;
            }
            int iM39609h = m39609h(i3);
            int iM39609h2 = m39609h(i4);
            this.f46465e = m39609h(i5);
            int iM39609h3 = m39609h(i6);
            this.f46466f = iM39609h3;
            if (i7 == 1) {
                m39612k(this.f46465e, iM39609h2, i7, true);
                m39612k(iM39609h2 + this.f46467g.f46445b, this.f46466f, i7, false);
            } else {
                m39612k(iM39609h, iM39609h3, i7, false);
                m39612k(this.f46465e, iM39609h - this.f46467g.f46445b, i7, true);
            }
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        /* JADX INFO: renamed from: b */
        public void mo39614b(int i3, int i4) {
            if (m39610i(i3)) {
                return;
            }
            TileList.Tile tileM39606e = m39606e();
            tileM39606e.f46931b = i3;
            int iMin = Math.min(this.f46467g.f46445b, this.f46464d - i3);
            tileM39606e.f46932c = iMin;
            this.f46467g.f46446c.m39617a(tileM39606e.f46930a, tileM39606e.f46931b, iMin);
            m39608g(i4);
            m39607f(tileM39606e);
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        /* JADX INFO: renamed from: c */
        public void mo39615c(int i3) {
            this.f46463c = i3;
            this.f46462b.clear();
            int iM39620d = this.f46467g.f46446c.m39620d();
            this.f46464d = iM39620d;
            this.f46467g.f46449f.mo39603a(this.f46463c, iM39620d);
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        /* JADX INFO: renamed from: d */
        public void mo39616d(TileList.Tile tile) {
            this.f46467g.f46446c.m39619c(tile.f46930a, tile.f46932c);
            tile.f46933d = this.f46461a;
            this.f46461a = tile;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static abstract class DataCallback<T> {
        /* JADX INFO: renamed from: a */
        public abstract void m39617a(Object[] objArr, int i3, int i4);

        /* JADX INFO: renamed from: b */
        public int m39618b() {
            return 10;
        }

        /* JADX INFO: renamed from: c */
        public void m39619c(Object[] objArr, int i3) {
        }

        /* JADX INFO: renamed from: d */
        public abstract int m39620d();
    }

    /* JADX INFO: loaded from: classes.dex */
    public static abstract class ViewCallback {
        /* JADX INFO: renamed from: a */
        public void m39621a(int[] iArr, int[] iArr2, int i3) {
            int i4 = iArr[1];
            int i5 = iArr[0];
            int i6 = (i4 - i5) + 1;
            int i7 = i6 / 2;
            iArr2[0] = i5 - (i3 == 1 ? i6 : i7);
            if (i3 != 2) {
                i6 = i7;
            }
            iArr2[1] = i4 + i6;
        }

        /* JADX INFO: renamed from: b */
        public abstract void m39622b(int[] iArr);

        /* JADX INFO: renamed from: c */
        public abstract void m39623c();

        /* JADX INFO: renamed from: d */
        public abstract void m39624d(int i3);
    }

    /* JADX INFO: renamed from: a */
    void m39600a() {
        int i3;
        this.f46447d.m39622b(this.f46451h);
        int[] iArr = this.f46451h;
        int i4 = iArr[0];
        int i5 = iArr[1];
        if (i4 > i5 || i4 < 0 || i5 >= this.f46456m) {
            return;
        }
        if (this.f46454k) {
            int[] iArr2 = this.f46452i;
            if (i4 > iArr2[1] || (i3 = iArr2[0]) > i5) {
                this.f46455l = 0;
            } else if (i4 < i3) {
                this.f46455l = 1;
            } else if (i4 > i3) {
                this.f46455l = 2;
            }
        } else {
            this.f46455l = 0;
        }
        int[] iArr3 = this.f46452i;
        iArr3[0] = i4;
        iArr3[1] = i5;
        this.f46447d.m39621a(iArr, this.f46453j, this.f46455l);
        int[] iArr4 = this.f46453j;
        iArr4[0] = Math.min(this.f46451h[0], Math.max(iArr4[0], 0));
        int[] iArr5 = this.f46453j;
        iArr5[1] = Math.max(this.f46451h[1], Math.min(iArr5[1], this.f46456m - 1));
        ThreadUtil.BackgroundCallback backgroundCallback = this.f46450g;
        int[] iArr6 = this.f46451h;
        int i6 = iArr6[0];
        int i7 = iArr6[1];
        int[] iArr7 = this.f46453j;
        backgroundCallback.mo39613a(i6, i7, iArr7[0], iArr7[1], this.f46455l);
    }
}
