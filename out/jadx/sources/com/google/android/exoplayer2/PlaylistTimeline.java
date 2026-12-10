package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.ForwardingTimeline;
import com.google.android.exoplayer2.source.ShuffleOrder;
import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import com.google.android.exoplayer2.util.Util;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
final class PlaylistTimeline extends AbstractConcatenatedTimeline {

    /* JADX INFO: renamed from: k */
    private final int f74057k;

    /* JADX INFO: renamed from: l */
    private final int f74058l;

    /* JADX INFO: renamed from: m */
    private final int[] f74059m;

    /* JADX INFO: renamed from: n */
    private final int[] f74060n;

    /* JADX INFO: renamed from: o */
    private final Timeline[] f74061o;

    /* JADX INFO: renamed from: p */
    private final Object[] f74062p;

    /* JADX INFO: renamed from: q */
    private final HashMap f74063q;

    public PlaylistTimeline(Collection collection, ShuffleOrder shuffleOrder) {
        this(m68029J(collection), m68030K(collection), shuffleOrder);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private PlaylistTimeline(Timeline[] timelineArr, Object[] objArr, ShuffleOrder shuffleOrder) {
        super(false, shuffleOrder);
        int i3 = 0;
        int length = timelineArr.length;
        this.f74061o = timelineArr;
        this.f74059m = new int[length];
        this.f74060n = new int[length];
        this.f74062p = objArr;
        this.f74063q = new HashMap();
        int length2 = timelineArr.length;
        int iMo68033t = 0;
        int iMo68032m = 0;
        int i4 = 0;
        while (i3 < length2) {
            Timeline timeline = timelineArr[i3];
            this.f74061o[i4] = timeline;
            this.f74060n[i4] = iMo68033t;
            this.f74059m[i4] = iMo68032m;
            iMo68033t += timeline.mo68033t();
            iMo68032m += this.f74061o[i4].mo68032m();
            this.f74063q.put(objArr[i4], Integer.valueOf(i4));
            i3++;
            i4++;
        }
        this.f74057k = iMo68033t;
        this.f74058l = iMo68032m;
    }

    /* JADX INFO: renamed from: J */
    private static Timeline[] m68029J(Collection collection) {
        Timeline[] timelineArr = new Timeline[collection.size()];
        Iterator it = collection.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            timelineArr[i3] = ((MediaSourceInfoHolder) it.next()).mo67433b();
            i3++;
        }
        return timelineArr;
    }

    /* JADX INFO: renamed from: K */
    private static Object[] m68030K(Collection collection) {
        Object[] objArr = new Object[collection.size()];
        Iterator it = collection.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            objArr[i3] = ((MediaSourceInfoHolder) it.next()).mo67432a();
            i3++;
        }
        return objArr;
    }

    @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
    /* JADX INFO: renamed from: B */
    protected Object mo67151B(int i3) {
        return this.f74062p[i3];
    }

    @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
    /* JADX INFO: renamed from: D */
    protected int mo67152D(int i3) {
        return this.f74059m[i3];
    }

    @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
    /* JADX INFO: renamed from: E */
    protected int mo67153E(int i3) {
        return this.f74060n[i3];
    }

    @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
    /* JADX INFO: renamed from: H */
    protected Timeline mo67154H(int i3) {
        return this.f74061o[i3];
    }

    /* JADX INFO: renamed from: I */
    public PlaylistTimeline m68031I(ShuffleOrder shuffleOrder) {
        Timeline[] timelineArr = new Timeline[this.f74061o.length];
        int i3 = 0;
        while (true) {
            Timeline[] timelineArr2 = this.f74061o;
            if (i3 >= timelineArr2.length) {
                return new PlaylistTimeline(timelineArr, this.f74062p, shuffleOrder);
            }
            timelineArr[i3] = new ForwardingTimeline(timelineArr2[i3]) { // from class: com.google.android.exoplayer2.PlaylistTimeline.1

                /* JADX INFO: renamed from: i */
                private final Timeline.Window f74064i = new Timeline.Window();

                @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
                /* JADX INFO: renamed from: k */
                public Timeline.Period mo67159k(int i4, Timeline.Period period, boolean z2) {
                    Timeline.Period periodMo67159k = super.mo67159k(i4, period, z2);
                    if (super.m68260r(periodMo67159k.f74234d, this.f74064i).m68294h()) {
                        periodMo67159k.m68286x(period.f74232b, period.f74233c, period.f74234d, period.f74235f, period.f74236g, AdPlaybackState.f77312i, true);
                    } else {
                        periodMo67159k.f74237h = true;
                    }
                    return periodMo67159k;
                }
            };
            i3++;
        }
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* JADX INFO: renamed from: m */
    public int mo68032m() {
        return this.f74058l;
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* JADX INFO: renamed from: t */
    public int mo68033t() {
        return this.f74057k;
    }

    @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
    /* JADX INFO: renamed from: w */
    protected int mo67164w(Object obj) {
        Integer num = (Integer) this.f74063q.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
    /* JADX INFO: renamed from: x */
    protected int mo67165x(int i3) {
        return Util.m74030h(this.f74059m, i3 + 1, false, false);
    }

    @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
    /* JADX INFO: renamed from: y */
    protected int mo67166y(int i3) {
        return Util.m74030h(this.f74060n, i3 + 1, false, false);
    }
}
