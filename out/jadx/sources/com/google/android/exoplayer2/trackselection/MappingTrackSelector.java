package com.google.android.exoplayer2.trackselection;

import android.util.Pair;
import com.google.android.exoplayer2.AbstractC10020r1;
import com.google.android.exoplayer2.RendererCapabilities;
import com.google.android.exoplayer2.RendererConfiguration;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.util.Util;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public abstract class MappingTrackSelector extends TrackSelector {

    /* JADX INFO: renamed from: c */
    private MappedTrackInfo f79369c;

    /* JADX INFO: loaded from: classes7.dex */
    public static final class MappedTrackInfo {

        /* JADX INFO: renamed from: a */
        private final int f79370a;

        /* JADX INFO: renamed from: b */
        private final String[] f79371b;

        /* JADX INFO: renamed from: c */
        private final int[] f79372c;

        /* JADX INFO: renamed from: d */
        private final TrackGroupArray[] f79373d;

        /* JADX INFO: renamed from: e */
        private final int[] f79374e;

        /* JADX INFO: renamed from: f */
        private final int[][][] f79375f;

        /* JADX INFO: renamed from: g */
        private final TrackGroupArray f79376g;

        @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface RendererSupport {
        }

        MappedTrackInfo(String[] strArr, int[] iArr, TrackGroupArray[] trackGroupArrayArr, int[] iArr2, int[][][] iArr3, TrackGroupArray trackGroupArray) {
            this.f79371b = strArr;
            this.f79372c = iArr;
            this.f79373d = trackGroupArrayArr;
            this.f79375f = iArr3;
            this.f79374e = iArr2;
            this.f79376g = trackGroupArray;
            this.f79370a = iArr.length;
        }

        /* JADX INFO: renamed from: a */
        public int m72772a(int i3, int i4, boolean z2) {
            int i5 = this.f79373d[i3].m71037b(i4).f77296b;
            int[] iArr = new int[i5];
            int i6 = 0;
            for (int i7 = 0; i7 < i5; i7++) {
                int iM72778g = m72778g(i3, i4, i7);
                if (iM72778g == 4 || (z2 && iM72778g == 3)) {
                    iArr[i6] = i7;
                    i6++;
                }
            }
            return m72773b(i3, i4, Arrays.copyOf(iArr, i6));
        }

        /* JADX INFO: renamed from: b */
        public int m72773b(int i3, int i4, int[] iArr) {
            int i5 = 0;
            String str = null;
            boolean z2 = false;
            int i6 = 0;
            int iMin = 16;
            while (i5 < iArr.length) {
                String str2 = this.f79373d[i3].m71037b(i4).m71032c(iArr[i5]).f73597n;
                int i7 = i6 + 1;
                if (i6 == 0) {
                    str = str2;
                } else {
                    z2 |= !Util.m74015c(str, str2);
                }
                iMin = Math.min(iMin, AbstractC10020r1.m70606e(this.f79375f[i3][i4][i5]));
                i5++;
                i6 = i7;
            }
            return z2 ? Math.min(iMin, this.f79374e[i3]) : iMin;
        }

        /* JADX INFO: renamed from: c */
        public int m72774c(int i3, int i4, int i5) {
            return this.f79375f[i3][i4][i5];
        }

        /* JADX INFO: renamed from: d */
        public int m72775d() {
            return this.f79370a;
        }

        /* JADX INFO: renamed from: e */
        public int m72776e(int i3) {
            return this.f79372c[i3];
        }

        /* JADX INFO: renamed from: f */
        public TrackGroupArray m72777f(int i3) {
            return this.f79373d[i3];
        }

        /* JADX INFO: renamed from: g */
        public int m72778g(int i3, int i4, int i5) {
            return AbstractC10020r1.m70608g(m72774c(i3, i4, i5));
        }

        /* JADX INFO: renamed from: h */
        public TrackGroupArray m72779h() {
            return this.f79376g;
        }
    }

    /* JADX INFO: renamed from: j */
    private static int m72767j(RendererCapabilities[] rendererCapabilitiesArr, TrackGroup trackGroup, int[] iArr, boolean z2) {
        int length = rendererCapabilitiesArr.length;
        int i3 = 0;
        boolean z3 = true;
        for (int i4 = 0; i4 < rendererCapabilitiesArr.length; i4++) {
            RendererCapabilities rendererCapabilities = rendererCapabilitiesArr[i4];
            int iMax = 0;
            for (int i5 = 0; i5 < trackGroup.f77296b; i5++) {
                iMax = Math.max(iMax, AbstractC10020r1.m70608g(rendererCapabilities.mo67966a(trackGroup.m71032c(i5))));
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

    /* JADX INFO: renamed from: k */
    private static int[] m72768k(RendererCapabilities rendererCapabilities, TrackGroup trackGroup) {
        int[] iArr = new int[trackGroup.f77296b];
        for (int i3 = 0; i3 < trackGroup.f77296b; i3++) {
            iArr[i3] = rendererCapabilities.mo67966a(trackGroup.m71032c(i3));
        }
        return iArr;
    }

    /* JADX INFO: renamed from: l */
    private static int[] m72769l(RendererCapabilities[] rendererCapabilitiesArr) {
        int length = rendererCapabilitiesArr.length;
        int[] iArr = new int[length];
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = rendererCapabilitiesArr[i3].supportsMixedMimeTypeAdaptation();
        }
        return iArr;
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelector
    /* JADX INFO: renamed from: g */
    public final void mo72770g(Object obj) {
        this.f79369c = (MappedTrackInfo) obj;
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelector
    /* JADX INFO: renamed from: h */
    public final TrackSelectorResult mo72771h(RendererCapabilities[] rendererCapabilitiesArr, TrackGroupArray trackGroupArray, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline) {
        int[] iArr = new int[rendererCapabilitiesArr.length + 1];
        int length = rendererCapabilitiesArr.length + 1;
        TrackGroup[][] trackGroupArr = new TrackGroup[length][];
        int[][][] iArr2 = new int[rendererCapabilitiesArr.length + 1][][];
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = trackGroupArray.f77304b;
            trackGroupArr[i3] = new TrackGroup[i4];
            iArr2[i3] = new int[i4][];
        }
        int[] iArrM72769l = m72769l(rendererCapabilitiesArr);
        for (int i5 = 0; i5 < trackGroupArray.f77304b; i5++) {
            TrackGroup trackGroupM71037b = trackGroupArray.m71037b(i5);
            int iM72767j = m72767j(rendererCapabilitiesArr, trackGroupM71037b, iArr, trackGroupM71037b.f77298d == 5);
            int[] iArrM72768k = iM72767j == rendererCapabilitiesArr.length ? new int[trackGroupM71037b.f77296b] : m72768k(rendererCapabilitiesArr[iM72767j], trackGroupM71037b);
            int i6 = iArr[iM72767j];
            trackGroupArr[iM72767j][i6] = trackGroupM71037b;
            iArr2[iM72767j][i6] = iArrM72768k;
            iArr[iM72767j] = i6 + 1;
        }
        TrackGroupArray[] trackGroupArrayArr = new TrackGroupArray[rendererCapabilitiesArr.length];
        String[] strArr = new String[rendererCapabilitiesArr.length];
        int[] iArr3 = new int[rendererCapabilitiesArr.length];
        for (int i7 = 0; i7 < rendererCapabilitiesArr.length; i7++) {
            int i8 = iArr[i7];
            trackGroupArrayArr[i7] = new TrackGroupArray((TrackGroup[]) Util.m73970G0(trackGroupArr[i7], i8));
            iArr2[i7] = (int[][]) Util.m73970G0(iArr2[i7], i8);
            strArr[i7] = rendererCapabilitiesArr[i7].getName();
            iArr3[i7] = rendererCapabilitiesArr[i7].getTrackType();
        }
        MappedTrackInfo mappedTrackInfo = new MappedTrackInfo(strArr, iArr3, trackGroupArrayArr, iArrM72769l, iArr2, new TrackGroupArray((TrackGroup[]) Util.m73970G0(trackGroupArr[rendererCapabilitiesArr.length], iArr[rendererCapabilitiesArr.length])));
        Pair pairMo72654m = mo72654m(mappedTrackInfo, iArr2, iArrM72769l, mediaPeriodId, timeline);
        return new TrackSelectorResult((RendererConfiguration[]) pairMo72654m.first, (ExoTrackSelection[]) pairMo72654m.second, TrackSelectionUtil.m72842a(mappedTrackInfo, (TrackSelection[]) pairMo72654m.second), mappedTrackInfo);
    }

    /* JADX INFO: renamed from: m */
    protected abstract Pair mo72654m(MappedTrackInfo mappedTrackInfo, int[][][] iArr, int[] iArr2, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline);
}
