package androidx.media3.exoplayer;

import android.util.Pair;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.source.ShuffleOrder;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public abstract class AbstractConcatenatedTimeline extends Timeline {

    /* JADX INFO: renamed from: h */
    private final int f40360h;

    /* JADX INFO: renamed from: i */
    private final ShuffleOrder f40361i;

    /* JADX INFO: renamed from: j */
    private final boolean f40362j;

    public AbstractConcatenatedTimeline(boolean z2, ShuffleOrder shuffleOrder) {
        this.f40362j = z2;
        this.f40361i = shuffleOrder;
        this.f40360h = shuffleOrder.getLength();
    }

    /* JADX INFO: renamed from: A */
    public static Object m33395A(Object obj) {
        return ((Pair) obj).first;
    }

    /* JADX INFO: renamed from: C */
    public static Object m33396C(Object obj, Object obj2) {
        return Pair.create(obj, obj2);
    }

    /* JADX INFO: renamed from: F */
    private int m33397F(int i3, boolean z2) {
        if (z2) {
            return this.f40361i.getNextIndex(i3);
        }
        if (i3 < this.f40360h - 1) {
            return i3 + 1;
        }
        return -1;
    }

    /* JADX INFO: renamed from: G */
    private int m33398G(int i3, boolean z2) {
        if (z2) {
            return this.f40361i.getPreviousIndex(i3);
        }
        if (i3 > 0) {
            return i3 - 1;
        }
        return -1;
    }

    /* JADX INFO: renamed from: z */
    public static Object m33399z(Object obj) {
        return ((Pair) obj).second;
    }

    /* JADX INFO: renamed from: B */
    protected abstract Object mo33400B(int i3);

    /* JADX INFO: renamed from: D */
    protected abstract int mo33401D(int i3);

    /* JADX INFO: renamed from: E */
    protected abstract int mo33402E(int i3);

    /* JADX INFO: renamed from: H */
    protected abstract Timeline mo33403H(int i3);

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: e */
    public int mo32280e(boolean z2) {
        if (this.f40360h == 0) {
            return -1;
        }
        if (this.f40362j) {
            z2 = false;
        }
        int firstIndex = z2 ? this.f40361i.getFirstIndex() : 0;
        while (mo33403H(firstIndex).m32362u()) {
            firstIndex = m33397F(firstIndex, z2);
            if (firstIndex == -1) {
                return -1;
            }
        }
        return mo33402E(firstIndex) + mo33403H(firstIndex).mo32280e(z2);
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: f */
    public final int mo32281f(Object obj) {
        int iMo32281f;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Object objM33395A = m33395A(obj);
        Object objM33399z = m33399z(obj);
        int iMo33404w = mo33404w(objM33395A);
        if (iMo33404w == -1 || (iMo32281f = mo33403H(iMo33404w).mo32281f(objM33399z)) == -1) {
            return -1;
        }
        return mo33401D(iMo33404w) + iMo32281f;
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: g */
    public int mo32282g(boolean z2) {
        int i3 = this.f40360h;
        if (i3 == 0) {
            return -1;
        }
        if (this.f40362j) {
            z2 = false;
        }
        int lastIndex = z2 ? this.f40361i.getLastIndex() : i3 - 1;
        while (mo33403H(lastIndex).m32362u()) {
            lastIndex = m33398G(lastIndex, z2);
            if (lastIndex == -1) {
                return -1;
            }
        }
        return mo33402E(lastIndex) + mo33403H(lastIndex).mo32282g(z2);
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: i */
    public int mo32283i(int i3, int i4, boolean z2) {
        if (this.f40362j) {
            if (i4 == 1) {
                i4 = 2;
            }
            z2 = false;
        }
        int iMo33406y = mo33406y(i3);
        int iMo33402E = mo33402E(iMo33406y);
        int iMo32283i = mo33403H(iMo33406y).mo32283i(i3 - iMo33402E, i4 != 2 ? i4 : 0, z2);
        if (iMo32283i != -1) {
            return iMo33402E + iMo32283i;
        }
        int iM33397F = m33397F(iMo33406y, z2);
        while (iM33397F != -1 && mo33403H(iM33397F).m32362u()) {
            iM33397F = m33397F(iM33397F, z2);
        }
        if (iM33397F != -1) {
            return mo33402E(iM33397F) + mo33403H(iM33397F).mo32280e(z2);
        }
        if (i4 == 2) {
            return mo32280e(z2);
        }
        return -1;
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: k */
    public final Timeline.Period mo32284k(int i3, Timeline.Period period, boolean z2) {
        int iMo33405x = mo33405x(i3);
        int iMo33402E = mo33402E(iMo33405x);
        mo33403H(iMo33405x).mo32284k(i3 - mo33401D(iMo33405x), period, z2);
        period.f39477d += iMo33402E;
        if (z2) {
            period.f39476c = m33396C(mo33400B(iMo33405x), Assertions.m32644e(period.f39476c));
        }
        return period;
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: l */
    public final Timeline.Period mo32285l(Object obj, Timeline.Period period) {
        Object objM33395A = m33395A(obj);
        Object objM33399z = m33399z(obj);
        int iMo33404w = mo33404w(objM33395A);
        int iMo33402E = mo33402E(iMo33404w);
        mo33403H(iMo33404w).mo32285l(objM33399z, period);
        period.f39477d += iMo33402E;
        period.f39476c = obj;
        return period;
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: p */
    public int mo32287p(int i3, int i4, boolean z2) {
        if (this.f40362j) {
            if (i4 == 1) {
                i4 = 2;
            }
            z2 = false;
        }
        int iMo33406y = mo33406y(i3);
        int iMo33402E = mo33402E(iMo33406y);
        int iMo32287p = mo33403H(iMo33406y).mo32287p(i3 - iMo33402E, i4 != 2 ? i4 : 0, z2);
        if (iMo32287p != -1) {
            return iMo33402E + iMo32287p;
        }
        int iM33398G = m33398G(iMo33406y, z2);
        while (iM33398G != -1 && mo33403H(iM33398G).m32362u()) {
            iM33398G = m33398G(iM33398G, z2);
        }
        if (iM33398G != -1) {
            return mo33402E(iM33398G) + mo33403H(iM33398G).mo32282g(z2);
        }
        if (i4 == 2) {
            return mo32282g(z2);
        }
        return -1;
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: q */
    public final Object mo32288q(int i3) {
        int iMo33405x = mo33405x(i3);
        return m33396C(mo33400B(iMo33405x), mo33403H(iMo33405x).mo32288q(i3 - mo33401D(iMo33405x)));
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: s */
    public final Timeline.Window mo32289s(int i3, Timeline.Window window, long j3) {
        int iMo33406y = mo33406y(i3);
        int iMo33402E = mo33402E(iMo33406y);
        int iMo33401D = mo33401D(iMo33406y);
        mo33403H(iMo33406y).mo32289s(i3 - iMo33402E, window, j3);
        Object objMo33400B = mo33400B(iMo33406y);
        if (!Timeline.Window.f39496t.equals(window.f39503b)) {
            objMo33400B = m33396C(objMo33400B, window.f39503b);
        }
        window.f39503b = objMo33400B;
        window.f39517q += iMo33401D;
        window.f39518r += iMo33401D;
        return window;
    }

    /* JADX INFO: renamed from: w */
    protected abstract int mo33404w(Object obj);

    /* JADX INFO: renamed from: x */
    protected abstract int mo33405x(int i3);

    /* JADX INFO: renamed from: y */
    protected abstract int mo33406y(int i3);
}
