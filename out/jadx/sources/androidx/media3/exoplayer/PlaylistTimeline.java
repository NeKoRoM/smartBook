package androidx.media3.exoplayer;

import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.ForwardingTimeline;
import androidx.media3.exoplayer.source.ShuffleOrder;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
final class PlaylistTimeline extends AbstractConcatenatedTimeline {

    /* JADX INFO: renamed from: k */
    private final int f40787k;

    /* JADX INFO: renamed from: l */
    private final int f40788l;

    /* JADX INFO: renamed from: m */
    private final int[] f40789m;

    /* JADX INFO: renamed from: n */
    private final int[] f40790n;

    /* JADX INFO: renamed from: o */
    private final Timeline[] f40791o;

    /* JADX INFO: renamed from: p */
    private final Object[] f40792p;

    /* JADX INFO: renamed from: q */
    private final HashMap f40793q;

    public PlaylistTimeline(Collection collection, ShuffleOrder shuffleOrder) {
        this(m34024K(collection), m34025L(collection), shuffleOrder);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private PlaylistTimeline(Timeline[] timelineArr, Object[] objArr, ShuffleOrder shuffleOrder) {
        super(false, shuffleOrder);
        int i3 = 0;
        int length = timelineArr.length;
        this.f40791o = timelineArr;
        this.f40789m = new int[length];
        this.f40790n = new int[length];
        this.f40792p = objArr;
        this.f40793q = new HashMap();
        int length2 = timelineArr.length;
        int iMo32290t = 0;
        int iMo32286m = 0;
        int i4 = 0;
        while (i3 < length2) {
            Timeline timeline = timelineArr[i3];
            this.f40791o[i4] = timeline;
            this.f40790n[i4] = iMo32290t;
            this.f40789m[i4] = iMo32286m;
            iMo32290t += timeline.mo32290t();
            iMo32286m += this.f40791o[i4].mo32286m();
            this.f40793q.put(objArr[i4], Integer.valueOf(i4));
            i3++;
            i4++;
        }
        this.f40787k = iMo32290t;
        this.f40788l = iMo32286m;
    }

    /* JADX INFO: renamed from: K */
    private static Timeline[] m34024K(Collection collection) {
        Timeline[] timelineArr = new Timeline[collection.size()];
        Iterator it = collection.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            timelineArr[i3] = ((MediaSourceInfoHolder) it.next()).mo33692b();
            i3++;
        }
        return timelineArr;
    }

    /* JADX INFO: renamed from: L */
    private static Object[] m34025L(Collection collection) {
        Object[] objArr = new Object[collection.size()];
        Iterator it = collection.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            objArr[i3] = ((MediaSourceInfoHolder) it.next()).mo33691a();
            i3++;
        }
        return objArr;
    }

    @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
    /* JADX INFO: renamed from: B */
    protected Object mo33400B(int i3) {
        return this.f40792p[i3];
    }

    @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
    /* JADX INFO: renamed from: D */
    protected int mo33401D(int i3) {
        return this.f40789m[i3];
    }

    @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
    /* JADX INFO: renamed from: E */
    protected int mo33402E(int i3) {
        return this.f40790n[i3];
    }

    @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
    /* JADX INFO: renamed from: H */
    protected Timeline mo33403H(int i3) {
        return this.f40791o[i3];
    }

    /* JADX INFO: renamed from: I */
    public PlaylistTimeline m34026I(ShuffleOrder shuffleOrder) {
        Timeline[] timelineArr = new Timeline[this.f40791o.length];
        int i3 = 0;
        while (true) {
            Timeline[] timelineArr2 = this.f40791o;
            if (i3 >= timelineArr2.length) {
                return new PlaylistTimeline(timelineArr, this.f40792p, shuffleOrder);
            }
            timelineArr[i3] = new ForwardingTimeline(timelineArr2[i3]) { // from class: androidx.media3.exoplayer.PlaylistTimeline.1

                /* JADX INFO: renamed from: i */
                private final Timeline.Window f40794i = new Timeline.Window();

                @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
                /* JADX INFO: renamed from: k */
                public Timeline.Period mo32284k(int i4, Timeline.Period period, boolean z2) {
                    Timeline.Period periodMo32284k = super.mo32284k(i4, period, z2);
                    if (super.m32361r(periodMo32284k.f39477d, this.f40794i).m32395h()) {
                        periodMo32284k.m32387x(period.f39475b, period.f39476c, period.f39477d, period.f39478f, period.f39479g, AdPlaybackState.f38783i, true);
                    } else {
                        periodMo32284k.f39480h = true;
                    }
                    return periodMo32284k;
                }
            };
            i3++;
        }
    }

    /* JADX INFO: renamed from: J */
    List m34027J() {
        return Arrays.asList(this.f40791o);
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: m */
    public int mo32286m() {
        return this.f40788l;
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: t */
    public int mo32290t() {
        return this.f40787k;
    }

    @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
    /* JADX INFO: renamed from: w */
    protected int mo33404w(Object obj) {
        Integer num = (Integer) this.f40793q.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
    /* JADX INFO: renamed from: x */
    protected int mo33405x(int i3) {
        return Util.m32993g(this.f40789m, i3 + 1, false, false);
    }

    @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
    /* JADX INFO: renamed from: y */
    protected int mo33406y(int i3) {
        return Util.m32993g(this.f40790n, i3 + 1, false, false);
    }
}
