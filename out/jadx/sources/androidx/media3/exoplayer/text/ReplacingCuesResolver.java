package androidx.media3.exoplayer.text;

import androidx.media3.common.util.Assertions;
import androidx.media3.extractor.text.CuesWithTiming;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
final class ReplacingCuesResolver implements CuesResolver {

    /* JADX INFO: renamed from: a */
    private final ArrayList f43140a = new ArrayList();

    /* JADX INFO: renamed from: f */
    private int m36429f(long j3) {
        for (int i3 = 0; i3 < this.f43140a.size(); i3++) {
            if (j3 < ((CuesWithTiming) this.f43140a.get(i3)).f44826b) {
                return i3;
            }
        }
        return this.f43140a.size();
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    /* JADX INFO: renamed from: a */
    public ImmutableList mo36419a(long j3) {
        int iM36429f = m36429f(j3);
        if (iM36429f == 0) {
            return ImmutableList.m80208z();
        }
        CuesWithTiming cuesWithTiming = (CuesWithTiming) this.f43140a.get(iM36429f - 1);
        long j4 = cuesWithTiming.f44828d;
        return (j4 == C16907C.TIME_UNSET || j3 < j4) ? cuesWithTiming.f44825a : ImmutableList.m80208z();
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    /* JADX INFO: renamed from: b */
    public long mo36420b(long j3) {
        if (this.f43140a.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j3 < ((CuesWithTiming) this.f43140a.get(0)).f44826b) {
            return ((CuesWithTiming) this.f43140a.get(0)).f44826b;
        }
        for (int i3 = 1; i3 < this.f43140a.size(); i3++) {
            CuesWithTiming cuesWithTiming = (CuesWithTiming) this.f43140a.get(i3);
            if (j3 < cuesWithTiming.f44826b) {
                long j4 = ((CuesWithTiming) this.f43140a.get(i3 - 1)).f44828d;
                return (j4 == C16907C.TIME_UNSET || j4 <= j3 || j4 >= cuesWithTiming.f44826b) ? cuesWithTiming.f44826b : j4;
            }
        }
        long j5 = ((CuesWithTiming) Iterables.m80393i(this.f43140a)).f44828d;
        if (j5 == C16907C.TIME_UNSET || j3 >= j5) {
            return Long.MIN_VALUE;
        }
        return j5;
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    /* JADX INFO: renamed from: c */
    public void mo36421c(long j3) {
        int iM36429f = m36429f(j3);
        if (iM36429f > 0) {
            this.f43140a.subList(0, iM36429f).clear();
        }
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    public void clear() {
        this.f43140a.clear();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    @Override // androidx.media3.exoplayer.text.CuesResolver
    /* JADX INFO: renamed from: d */
    public boolean mo36422d(CuesWithTiming cuesWithTiming, long j3) {
        boolean z2;
        Assertions.m32640a(cuesWithTiming.f44826b != C16907C.TIME_UNSET);
        if (cuesWithTiming.f44826b <= j3) {
            long j4 = cuesWithTiming.f44828d;
            if (j4 == C16907C.TIME_UNSET || j3 < j4) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        for (int size = this.f43140a.size() - 1; size >= 0; size--) {
            if (cuesWithTiming.f44826b >= ((CuesWithTiming) this.f43140a.get(size)).f44826b) {
                this.f43140a.add(size + 1, cuesWithTiming);
                return z2;
            }
            if (((CuesWithTiming) this.f43140a.get(size)).f44826b <= j3) {
                z2 = false;
            }
        }
        this.f43140a.add(0, cuesWithTiming);
        return z2;
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    /* JADX INFO: renamed from: e */
    public long mo36423e(long j3) {
        if (this.f43140a.isEmpty() || j3 < ((CuesWithTiming) this.f43140a.get(0)).f44826b) {
            return C16907C.TIME_UNSET;
        }
        for (int i3 = 1; i3 < this.f43140a.size(); i3++) {
            long j4 = ((CuesWithTiming) this.f43140a.get(i3)).f44826b;
            if (j3 == j4) {
                return j4;
            }
            if (j3 < j4) {
                CuesWithTiming cuesWithTiming = (CuesWithTiming) this.f43140a.get(i3 - 1);
                long j5 = cuesWithTiming.f44828d;
                return (j5 == C16907C.TIME_UNSET || j5 > j3) ? cuesWithTiming.f44826b : j5;
            }
        }
        CuesWithTiming cuesWithTiming2 = (CuesWithTiming) Iterables.m80393i(this.f43140a);
        long j6 = cuesWithTiming2.f44828d;
        return (j6 == C16907C.TIME_UNSET || j3 < j6) ? cuesWithTiming2.f44826b : j6;
    }
}
