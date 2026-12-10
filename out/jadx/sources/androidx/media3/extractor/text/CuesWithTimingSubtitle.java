package androidx.media3.extractor.text;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.google.common.collect.Ordering;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public final class CuesWithTimingSubtitle implements Subtitle {

    /* JADX INFO: renamed from: d */
    private static final Ordering f44829d = Ordering.m80903f().m80908k(new Function() { // from class: androidx.media3.extractor.text.a
        @Override // com.google.common.base.Function
        public final Object apply(Object obj) {
            return CuesWithTimingSubtitle.m37891c((CuesWithTiming) obj);
        }
    });

    /* JADX INFO: renamed from: b */
    private final ImmutableList f44830b;

    /* JADX INFO: renamed from: c */
    private final long[] f44831c;

    /* JADX WARN: Code duplicated, block: B:23:0x00b5  */
    /* JADX WARN: Multi-variable type inference failed */
    public CuesWithTimingSubtitle(List list) {
        if (list.size() == 1) {
            CuesWithTiming cuesWithTiming = (CuesWithTiming) Iterables.m80396l(list);
            long jM37892d = m37892d(cuesWithTiming.f44826b);
            if (cuesWithTiming.f44827c == C16907C.TIME_UNSET) {
                this.f44830b = ImmutableList.m80194A(cuesWithTiming.f44825a);
                this.f44831c = new long[]{jM37892d};
                return;
            } else {
                this.f44830b = ImmutableList.m80195B(cuesWithTiming.f44825a, ImmutableList.m80208z());
                this.f44831c = new long[]{jM37892d, cuesWithTiming.f44827c + jM37892d};
                return;
            }
        }
        long[] jArr = new long[list.size() * 2];
        this.f44831c = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        ImmutableList immutableListM80199G = ImmutableList.m80199G(f44829d, list);
        int i3 = 0;
        for (int i4 = 0; i4 < immutableListM80199G.size(); i4++) {
            CuesWithTiming cuesWithTiming2 = (CuesWithTiming) immutableListM80199G.get(i4);
            long jM37892d2 = m37892d(cuesWithTiming2.f44826b);
            long j3 = cuesWithTiming2.f44827c + jM37892d2;
            if (i3 != 0) {
                int i5 = i3 - 1;
                long j4 = this.f44831c[i5];
                if (j4 < jM37892d2) {
                    this.f44831c[i3] = jM37892d2;
                    arrayList.add(cuesWithTiming2.f44825a);
                    i3++;
                } else if (j4 == jM37892d2 && ((ImmutableList) arrayList.get(i5)).isEmpty()) {
                    arrayList.set(i5, cuesWithTiming2.f44825a);
                } else {
                    Log.m32767i("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                    this.f44831c[i5] = jM37892d2;
                    arrayList.set(i5, cuesWithTiming2.f44825a);
                }
            } else {
                this.f44831c[i3] = jM37892d2;
                arrayList.add(cuesWithTiming2.f44825a);
                i3++;
            }
            if (cuesWithTiming2.f44827c != C16907C.TIME_UNSET) {
                this.f44831c[i3] = j3;
                arrayList.add(ImmutableList.m80208z());
                i3++;
            }
        }
        this.f44830b = ImmutableList.m80205u(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Comparable m37891c(CuesWithTiming cuesWithTiming) {
        return Long.valueOf(m37892d(cuesWithTiming.f44826b));
    }

    /* JADX INFO: renamed from: d */
    private static long m37892d(long j3) {
        if (j3 == C16907C.TIME_UNSET) {
            return 0L;
        }
        return j3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.media3.extractor.text.Subtitle
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ImmutableList getCues(long j3) {
        int iM32996h = Util.m32996h(this.f44831c, j3, true, false);
        return iM32996h == -1 ? ImmutableList.m80208z() : (ImmutableList) this.f44830b.get(iM32996h);
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public long getEventTime(int i3) {
        Assertions.m32640a(i3 < this.f44830b.size());
        return this.f44831c[i3];
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public int getEventTimeCount() {
        return this.f44830b.size();
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public int getNextEventTimeIndex(long j3) {
        int iM32984d = Util.m32984d(this.f44831c, j3, false, false);
        if (iM32984d < this.f44830b.size()) {
            return iM32984d;
        }
        return -1;
    }
}
