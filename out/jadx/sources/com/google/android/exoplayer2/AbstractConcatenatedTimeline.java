package com.google.android.exoplayer2;

import android.util.Pair;
import com.google.android.exoplayer2.source.ShuffleOrder;
import com.google.android.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public abstract class AbstractConcatenatedTimeline extends Timeline {

    /* JADX INFO: renamed from: h */
    private final int f73306h;

    /* JADX INFO: renamed from: i */
    private final ShuffleOrder f73307i;

    /* JADX INFO: renamed from: j */
    private final boolean f73308j;

    public AbstractConcatenatedTimeline(boolean z2, ShuffleOrder shuffleOrder) {
        this.f73308j = z2;
        this.f73307i = shuffleOrder;
        this.f73306h = shuffleOrder.getLength();
    }

    /* JADX INFO: renamed from: A */
    public static Object m67146A(Object obj) {
        return ((Pair) obj).first;
    }

    /* JADX INFO: renamed from: C */
    public static Object m67147C(Object obj, Object obj2) {
        return Pair.create(obj, obj2);
    }

    /* JADX INFO: renamed from: F */
    private int m67148F(int i3, boolean z2) {
        if (z2) {
            return this.f73307i.getNextIndex(i3);
        }
        if (i3 < this.f73306h - 1) {
            return i3 + 1;
        }
        return -1;
    }

    /* JADX INFO: renamed from: G */
    private int m67149G(int i3, boolean z2) {
        if (z2) {
            return this.f73307i.getPreviousIndex(i3);
        }
        if (i3 > 0) {
            return i3 - 1;
        }
        return -1;
    }

    /* JADX INFO: renamed from: z */
    public static Object m67150z(Object obj) {
        return ((Pair) obj).second;
    }

    /* JADX INFO: renamed from: B */
    protected abstract Object mo67151B(int i3);

    /* JADX INFO: renamed from: D */
    protected abstract int mo67152D(int i3);

    /* JADX INFO: renamed from: E */
    protected abstract int mo67153E(int i3);

    /* JADX INFO: renamed from: H */
    protected abstract Timeline mo67154H(int i3);

    @Override // com.google.android.exoplayer2.Timeline
    /* JADX INFO: renamed from: e */
    public int mo67155e(boolean z2) {
        if (this.f73306h == 0) {
            return -1;
        }
        if (this.f73308j) {
            z2 = false;
        }
        int firstIndex = z2 ? this.f73307i.getFirstIndex() : 0;
        while (mo67154H(firstIndex).m68261u()) {
            firstIndex = m67148F(firstIndex, z2);
            if (firstIndex == -1) {
                return -1;
            }
        }
        return mo67153E(firstIndex) + mo67154H(firstIndex).mo67155e(z2);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* JADX INFO: renamed from: f */
    public final int mo67156f(Object obj) {
        int iMo67156f;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Object objM67146A = m67146A(obj);
        Object objM67150z = m67150z(obj);
        int iMo67164w = mo67164w(objM67146A);
        if (iMo67164w == -1 || (iMo67156f = mo67154H(iMo67164w).mo67156f(objM67150z)) == -1) {
            return -1;
        }
        return mo67152D(iMo67164w) + iMo67156f;
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* JADX INFO: renamed from: g */
    public int mo67157g(boolean z2) {
        int i3 = this.f73306h;
        if (i3 == 0) {
            return -1;
        }
        if (this.f73308j) {
            z2 = false;
        }
        int lastIndex = z2 ? this.f73307i.getLastIndex() : i3 - 1;
        while (mo67154H(lastIndex).m68261u()) {
            lastIndex = m67149G(lastIndex, z2);
            if (lastIndex == -1) {
                return -1;
            }
        }
        return mo67153E(lastIndex) + mo67154H(lastIndex).mo67157g(z2);
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* JADX INFO: renamed from: i */
    public int mo67158i(int i3, int i4, boolean z2) {
        if (this.f73308j) {
            if (i4 == 1) {
                i4 = 2;
            }
            z2 = false;
        }
        int iMo67166y = mo67166y(i3);
        int iMo67153E = mo67153E(iMo67166y);
        int iMo67158i = mo67154H(iMo67166y).mo67158i(i3 - iMo67153E, i4 != 2 ? i4 : 0, z2);
        if (iMo67158i != -1) {
            return iMo67153E + iMo67158i;
        }
        int iM67148F = m67148F(iMo67166y, z2);
        while (iM67148F != -1 && mo67154H(iM67148F).m68261u()) {
            iM67148F = m67148F(iM67148F, z2);
        }
        if (iM67148F != -1) {
            return mo67153E(iM67148F) + mo67154H(iM67148F).mo67155e(z2);
        }
        if (i4 == 2) {
            return mo67155e(z2);
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* JADX INFO: renamed from: k */
    public final Timeline.Period mo67159k(int i3, Timeline.Period period, boolean z2) {
        int iMo67165x = mo67165x(i3);
        int iMo67153E = mo67153E(iMo67165x);
        mo67154H(iMo67165x).mo67159k(i3 - mo67152D(iMo67165x), period, z2);
        period.f74234d += iMo67153E;
        if (z2) {
            period.f74233c = m67147C(mo67151B(iMo67165x), Assertions.m73586e(period.f74233c));
        }
        return period;
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* JADX INFO: renamed from: l */
    public final Timeline.Period mo67160l(Object obj, Timeline.Period period) {
        Object objM67146A = m67146A(obj);
        Object objM67150z = m67150z(obj);
        int iMo67164w = mo67164w(objM67146A);
        int iMo67153E = mo67153E(iMo67164w);
        mo67154H(iMo67164w).mo67160l(objM67150z, period);
        period.f74234d += iMo67153E;
        period.f74233c = obj;
        return period;
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* JADX INFO: renamed from: p */
    public int mo67161p(int i3, int i4, boolean z2) {
        if (this.f73308j) {
            if (i4 == 1) {
                i4 = 2;
            }
            z2 = false;
        }
        int iMo67166y = mo67166y(i3);
        int iMo67153E = mo67153E(iMo67166y);
        int iMo67161p = mo67154H(iMo67166y).mo67161p(i3 - iMo67153E, i4 != 2 ? i4 : 0, z2);
        if (iMo67161p != -1) {
            return iMo67153E + iMo67161p;
        }
        int iM67149G = m67149G(iMo67166y, z2);
        while (iM67149G != -1 && mo67154H(iM67149G).m68261u()) {
            iM67149G = m67149G(iM67149G, z2);
        }
        if (iM67149G != -1) {
            return mo67153E(iM67149G) + mo67154H(iM67149G).mo67157g(z2);
        }
        if (i4 == 2) {
            return mo67157g(z2);
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* JADX INFO: renamed from: q */
    public final Object mo67162q(int i3) {
        int iMo67165x = mo67165x(i3);
        return m67147C(mo67151B(iMo67165x), mo67154H(iMo67165x).mo67162q(i3 - mo67152D(iMo67165x)));
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* JADX INFO: renamed from: s */
    public final Timeline.Window mo67163s(int i3, Timeline.Window window, long j3) {
        int iMo67166y = mo67166y(i3);
        int iMo67153E = mo67153E(iMo67166y);
        int iMo67152D = mo67152D(iMo67166y);
        mo67154H(iMo67166y).mo67163s(i3 - iMo67153E, window, j3);
        Object objMo67151B = mo67151B(iMo67166y);
        if (!Timeline.Window.f74253t.equals(window.f74260b)) {
            objMo67151B = m67147C(objMo67151B, window.f74260b);
        }
        window.f74260b = objMo67151B;
        window.f74274q += iMo67152D;
        window.f74275r += iMo67152D;
        return window;
    }

    /* JADX INFO: renamed from: w */
    protected abstract int mo67164w(Object obj);

    /* JADX INFO: renamed from: x */
    protected abstract int mo67165x(int i3);

    /* JADX INFO: renamed from: y */
    protected abstract int mo67166y(int i3);
}
