package androidx.media3.exoplayer.trackselection;

import android.util.Pair;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.AbstractC2909r1;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.RendererConfiguration;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.TrackGroupArray;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Arrays;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public abstract class MappingTrackSelector extends TrackSelector {

    /* JADX INFO: renamed from: c */
    private MappedTrackInfo f43329c;

    /* JADX INFO: loaded from: classes14.dex */
    public static final class MappedTrackInfo {

        /* JADX INFO: renamed from: a */
        private final int f43330a;

        /* JADX INFO: renamed from: b */
        private final String[] f43331b;

        /* JADX INFO: renamed from: c */
        private final int[] f43332c;

        /* JADX INFO: renamed from: d */
        private final TrackGroupArray[] f43333d;

        /* JADX INFO: renamed from: e */
        private final int[] f43334e;

        /* JADX INFO: renamed from: f */
        private final int[][][] f43335f;

        /* JADX INFO: renamed from: g */
        private final TrackGroupArray f43336g;

        @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface RendererSupport {
        }

        MappedTrackInfo(String[] strArr, int[] iArr, TrackGroupArray[] trackGroupArrayArr, int[] iArr2, int[][][] iArr3, TrackGroupArray trackGroupArray) {
            this.f43331b = strArr;
            this.f43332c = iArr;
            this.f43333d = trackGroupArrayArr;
            this.f43335f = iArr3;
            this.f43334e = iArr2;
            this.f43336g = trackGroupArray;
            this.f43330a = iArr.length;
        }

        /* JADX INFO: renamed from: a */
        public int m36628a(int i3, int i4, boolean z2) {
            int i5 = this.f43333d[i3].m36219b(i4).f39523b;
            int[] iArr = new int[i5];
            int i6 = 0;
            for (int i7 = 0; i7 < i5; i7++) {
                int iM36634g = m36634g(i3, i4, i7);
                if (iM36634g == 4 || (z2 && iM36634g == 3)) {
                    iArr[i6] = i7;
                    i6++;
                }
            }
            return m36629b(i3, i4, Arrays.copyOf(iArr, i6));
        }

        /* JADX INFO: renamed from: b */
        public int m36629b(int i3, int i4, int[] iArr) {
            int i5 = 0;
            String str = null;
            boolean z2 = false;
            int i6 = 0;
            int iMin = 16;
            while (i5 < iArr.length) {
                String str2 = this.f43333d[i3].m36219b(i4).m32404c(iArr[i5]).f38947n;
                int i7 = i6 + 1;
                if (i6 == 0) {
                    str = str2;
                } else {
                    z2 |= !Util.m32981c(str, str2);
                }
                iMin = Math.min(iMin, AbstractC2909r1.m35807h(this.f43335f[i3][i4][i5]));
                i5++;
                i6 = i7;
            }
            return z2 ? Math.min(iMin, this.f43334e[i3]) : iMin;
        }

        /* JADX INFO: renamed from: c */
        public int m36630c(int i3, int i4, int i5) {
            return this.f43335f[i3][i4][i5];
        }

        /* JADX INFO: renamed from: d */
        public int m36631d() {
            return this.f43330a;
        }

        /* JADX INFO: renamed from: e */
        public int m36632e(int i3) {
            return this.f43332c[i3];
        }

        /* JADX INFO: renamed from: f */
        public TrackGroupArray m36633f(int i3) {
            return this.f43333d[i3];
        }

        /* JADX INFO: renamed from: g */
        public int m36634g(int i3, int i4, int i5) {
            return AbstractC2909r1.m35810k(m36630c(i3, i4, i5));
        }

        /* JADX INFO: renamed from: h */
        public TrackGroupArray m36635h() {
            return this.f43336g;
        }
    }

    /* JADX INFO: renamed from: l */
    private static int m36623l(RendererCapabilities[] rendererCapabilitiesArr, TrackGroup trackGroup, int[] iArr, boolean z2) {
        int length = rendererCapabilitiesArr.length;
        int i3 = 0;
        boolean z3 = true;
        for (int i4 = 0; i4 < rendererCapabilitiesArr.length; i4++) {
            RendererCapabilities rendererCapabilities = rendererCapabilitiesArr[i4];
            int iMax = 0;
            for (int i5 = 0; i5 < trackGroup.f39523b; i5++) {
                iMax = Math.max(iMax, AbstractC2909r1.m35810k(rendererCapabilities.mo33987a(trackGroup.m32404c(i5))));
            }
            boolean z4 = iArr[i4] == 0;
            if (iMax > i3 || (iMax == i3 && z2 && !z3 && z4)) {
                length = i4;
                z3 = z4;
                i3 = iMax;
            }
        }
        return length;
    }

    /* JADX INFO: renamed from: m */
    private static int[] m36624m(RendererCapabilities rendererCapabilities, TrackGroup trackGroup) {
        int[] iArr = new int[trackGroup.f39523b];
        for (int i3 = 0; i3 < trackGroup.f39523b; i3++) {
            iArr[i3] = rendererCapabilities.mo33987a(trackGroup.m32404c(i3));
        }
        return iArr;
    }

    /* JADX INFO: renamed from: n */
    private static int[] m36625n(RendererCapabilities[] rendererCapabilitiesArr) {
        int length = rendererCapabilitiesArr.length;
        int[] iArr = new int[length];
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = rendererCapabilitiesArr[i3].supportsMixedMimeTypeAdaptation();
        }
        return iArr;
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelector
    /* JADX INFO: renamed from: h */
    public final void mo36626h(Object obj) {
        this.f43329c = (MappedTrackInfo) obj;
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelector
    /* JADX INFO: renamed from: j */
    public final TrackSelectorResult mo36627j(RendererCapabilities[] rendererCapabilitiesArr, TrackGroupArray trackGroupArray, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline) {
        int[] iArr = new int[rendererCapabilitiesArr.length + 1];
        int length = rendererCapabilitiesArr.length + 1;
        TrackGroup[][] trackGroupArr = new TrackGroup[length][];
        int[][][] iArr2 = new int[rendererCapabilitiesArr.length + 1][][];
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = trackGroupArray.f42897b;
            trackGroupArr[i3] = new TrackGroup[i4];
            iArr2[i3] = new int[i4][];
        }
        int[] iArrM36625n = m36625n(rendererCapabilitiesArr);
        for (int i5 = 0; i5 < trackGroupArray.f42897b; i5++) {
            TrackGroup trackGroupM36219b = trackGroupArray.m36219b(i5);
            int iM36623l = m36623l(rendererCapabilitiesArr, trackGroupM36219b, iArr, trackGroupM36219b.f39525d == 5);
            int[] iArrM36624m = iM36623l == rendererCapabilitiesArr.length ? new int[trackGroupM36219b.f39523b] : m36624m(rendererCapabilitiesArr[iM36623l], trackGroupM36219b);
            int i6 = iArr[iM36623l];
            trackGroupArr[iM36623l][i6] = trackGroupM36219b;
            iArr2[iM36623l][i6] = iArrM36624m;
            iArr[iM36623l] = i6 + 1;
        }
        TrackGroupArray[] trackGroupArrayArr = new TrackGroupArray[rendererCapabilitiesArr.length];
        String[] strArr = new String[rendererCapabilitiesArr.length];
        int[] iArr3 = new int[rendererCapabilitiesArr.length];
        for (int i7 = 0; i7 < rendererCapabilitiesArr.length; i7++) {
            int i8 = iArr[i7];
            trackGroupArrayArr[i7] = new TrackGroupArray((TrackGroup[]) Util.m32946L0(trackGroupArr[i7], i8));
            iArr2[i7] = (int[][]) Util.m32946L0(iArr2[i7], i8);
            strArr[i7] = rendererCapabilitiesArr[i7].getName();
            iArr3[i7] = rendererCapabilitiesArr[i7].getTrackType();
        }
        MappedTrackInfo mappedTrackInfo = new MappedTrackInfo(strArr, iArr3, trackGroupArrayArr, iArrM36625n, iArr2, new TrackGroupArray((TrackGroup[]) Util.m32946L0(trackGroupArr[rendererCapabilitiesArr.length], iArr[rendererCapabilitiesArr.length])));
        Pair pairMo36512o = mo36512o(mappedTrackInfo, iArr2, iArrM36625n, mediaPeriodId, timeline);
        return new TrackSelectorResult((RendererConfiguration[]) pairMo36512o.first, (ExoTrackSelection[]) pairMo36512o.second, TrackSelectionUtil.m36638a(mappedTrackInfo, (TrackSelection[]) pairMo36512o.second), mappedTrackInfo);
    }

    /* JADX INFO: renamed from: o */
    protected abstract Pair mo36512o(MappedTrackInfo mappedTrackInfo, int[][][] iArr, int[] iArr2, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline);
}
