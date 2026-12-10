package androidx.media3.exoplayer.text;

import androidx.media3.common.util.Assertions;
import androidx.media3.extractor.text.CuesWithTiming;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Ordering;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
final class MergingCuesResolver implements CuesResolver {

    /* JADX INFO: renamed from: b */
    private static final Ordering f43138b = Ordering.m80903f().m80908k(new Function() { // from class: androidx.media3.exoplayer.text.a
        @Override // com.google.common.base.Function
        public final Object apply(Object obj) {
            return MergingCuesResolver.m36427h((CuesWithTiming) obj);
        }
    }).m80904a(Ordering.m80903f().mo79730m().m80908k(new Function() { // from class: androidx.media3.exoplayer.text.b
        @Override // com.google.common.base.Function
        public final Object apply(Object obj) {
            return MergingCuesResolver.m36428i((CuesWithTiming) obj);
        }
    }));

    /* JADX INFO: renamed from: a */
    private final List f43139a = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static /* synthetic */ Long m36427h(CuesWithTiming cuesWithTiming) {
        return Long.valueOf(cuesWithTiming.f44826b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static /* synthetic */ Long m36428i(CuesWithTiming cuesWithTiming) {
        return Long.valueOf(cuesWithTiming.f44827c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.media3.exoplayer.text.CuesResolver
    /* JADX INFO: renamed from: a */
    public ImmutableList mo36419a(long j3) {
        if (!this.f43139a.isEmpty()) {
            if (j3 >= ((CuesWithTiming) this.f43139a.get(0)).f44826b) {
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < this.f43139a.size(); i3++) {
                    CuesWithTiming cuesWithTiming = (CuesWithTiming) this.f43139a.get(i3);
                    if (j3 >= cuesWithTiming.f44826b && j3 < cuesWithTiming.f44828d) {
                        arrayList.add(cuesWithTiming);
                    }
                    if (j3 < cuesWithTiming.f44826b) {
                        break;
                    }
                }
                ImmutableList immutableListM80199G = ImmutableList.m80199G(f43138b, arrayList);
                ImmutableList.Builder builderM80202o = ImmutableList.m80202o();
                for (int i4 = 0; i4 < immutableListM80199G.size(); i4++) {
                    builderM80202o.m80216k(((CuesWithTiming) immutableListM80199G.get(i4)).f44825a);
                }
                return builderM80202o.m80218m();
            }
        }
        return ImmutableList.m80208z();
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    /* JADX INFO: renamed from: b */
    public long mo36420b(long j3) {
        long jMin = -9223372036854775807L;
        for (int i3 = 0; i3 < this.f43139a.size(); i3++) {
            long j4 = ((CuesWithTiming) this.f43139a.get(i3)).f44826b;
            long j5 = ((CuesWithTiming) this.f43139a.get(i3)).f44828d;
            if (j3 < j4) {
                if (jMin != C16907C.TIME_UNSET) {
                    jMin = Math.min(jMin, j4);
                    break;
                }
                jMin = j4;
                break;
            }
            if (j3 < j5) {
                jMin = jMin == C16907C.TIME_UNSET ? j5 : Math.min(jMin, j5);
            }
        }
        if (jMin != C16907C.TIME_UNSET) {
            return jMin;
        }
        return Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    /* JADX INFO: renamed from: c */
    public void mo36421c(long j3) {
        int i3 = 0;
        while (i3 < this.f43139a.size()) {
            long j4 = ((CuesWithTiming) this.f43139a.get(i3)).f44826b;
            if (j3 > j4 && j3 > ((CuesWithTiming) this.f43139a.get(i3)).f44828d) {
                this.f43139a.remove(i3);
                i3--;
            } else if (j3 < j4) {
                return;
            }
            i3++;
        }
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    public void clear() {
        this.f43139a.clear();
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    /* JADX INFO: renamed from: d */
    public boolean mo36422d(CuesWithTiming cuesWithTiming, long j3) {
        Assertions.m32640a(cuesWithTiming.f44826b != C16907C.TIME_UNSET);
        Assertions.m32640a(cuesWithTiming.f44827c != C16907C.TIME_UNSET);
        boolean z2 = cuesWithTiming.f44826b <= j3 && j3 < cuesWithTiming.f44828d;
        for (int size = this.f43139a.size() - 1; size >= 0; size--) {
            if (cuesWithTiming.f44826b >= ((CuesWithTiming) this.f43139a.get(size)).f44826b) {
                this.f43139a.add(size + 1, cuesWithTiming);
                return z2;
            }
        }
        this.f43139a.add(0, cuesWithTiming);
        return z2;
    }

    @Override // androidx.media3.exoplayer.text.CuesResolver
    /* JADX INFO: renamed from: e */
    public long mo36423e(long j3) {
        if (this.f43139a.isEmpty()) {
            return C16907C.TIME_UNSET;
        }
        if (j3 < ((CuesWithTiming) this.f43139a.get(0)).f44826b) {
            return C16907C.TIME_UNSET;
        }
        long jMax = ((CuesWithTiming) this.f43139a.get(0)).f44826b;
        for (int i3 = 0; i3 < this.f43139a.size(); i3++) {
            long j4 = ((CuesWithTiming) this.f43139a.get(i3)).f44826b;
            long j5 = ((CuesWithTiming) this.f43139a.get(i3)).f44828d;
            if (j5 > j3) {
                if (j4 > j3) {
                    break;
                }
                jMax = Math.max(jMax, j4);
            } else {
                jMax = Math.max(jMax, j5);
            }
        }
        return jMax;
    }
}
