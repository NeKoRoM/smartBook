package com.mbridge.msdk.playercommon.exoplayer2.trackselection;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlaybackException;
import com.mbridge.msdk.playercommon.exoplayer2.RendererCapabilities;
import com.mbridge.msdk.playercommon.exoplayer2.RendererConfiguration;
import com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroup;
import com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroupArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public abstract class MappingTrackSelector extends TrackSelector {

    @Nullable
    private MappedTrackInfo currentMappedTrackInfo;

    /* JADX INFO: loaded from: classes4.dex */
    public static final class MappedTrackInfo {
        public static final int RENDERER_SUPPORT_EXCEEDS_CAPABILITIES_TRACKS = 2;
        public static final int RENDERER_SUPPORT_NO_TRACKS = 0;
        public static final int RENDERER_SUPPORT_PLAYABLE_TRACKS = 3;
        public static final int RENDERER_SUPPORT_UNSUPPORTED_TRACKS = 1;

        @Deprecated
        public final int length;
        private final int rendererCount;
        private final int[][][] rendererFormatSupports;
        private final int[] rendererMixedMimeTypeAdaptiveSupports;
        private final TrackGroupArray[] rendererTrackGroups;
        private final int[] rendererTrackTypes;
        private final TrackGroupArray unmappedTrackGroups;

        @Retention(RetentionPolicy.SOURCE)
        @interface RendererSupport {
        }

        MappedTrackInfo(int[] iArr, TrackGroupArray[] trackGroupArrayArr, int[] iArr2, int[][][] iArr3, TrackGroupArray trackGroupArray) {
            this.rendererTrackTypes = iArr;
            this.rendererTrackGroups = trackGroupArrayArr;
            this.rendererFormatSupports = iArr3;
            this.rendererMixedMimeTypeAdaptiveSupports = iArr2;
            this.unmappedTrackGroups = trackGroupArray;
            int length = iArr.length;
            this.rendererCount = length;
            this.length = length;
        }

        public final int getAdaptiveSupport(int i3, int i4, boolean z2) {
            int i5 = this.rendererTrackGroups[i3].get(i4).length;
            int[] iArr = new int[i5];
            int i6 = 0;
            for (int i7 = 0; i7 < i5; i7++) {
                int trackSupport = getTrackSupport(i3, i4, i7);
                if (trackSupport == 4 || (z2 && trackSupport == 3)) {
                    iArr[i6] = i7;
                    i6++;
                }
            }
            return getAdaptiveSupport(i3, i4, Arrays.copyOf(iArr, i6));
        }

        public final int getAdaptiveSupport(int i3, int i4, int[] iArr) {
            int i5 = 0;
            String str = null;
            boolean z2 = false;
            int i6 = 0;
            int iMin = 16;
            while (i5 < iArr.length) {
                String str2 = this.rendererTrackGroups[i3].get(i4).getFormat(iArr[i5]).sampleMimeType;
                int i7 = i6 + 1;
                if (i6 == 0) {
                    str = str2;
                } else {
                    z2 |= !Util.areEqual(str, str2);
                }
                iMin = Math.min(iMin, this.rendererFormatSupports[i3][i4][i5] & 24);
                i5++;
                i6 = i7;
            }
            return z2 ? Math.min(iMin, this.rendererMixedMimeTypeAdaptiveSupports[i3]) : iMin;
        }

        public final int getRendererCount() {
            return this.rendererCount;
        }

        public final int getRendererSupport(int i3) {
            int i4;
            int iMax = 0;
            for (int[] iArr : this.rendererFormatSupports[i3]) {
                int i5 = 0;
                while (true) {
                    if (i5 < iArr.length) {
                        int i6 = iArr[i5] & 7;
                        if (i6 == 3) {
                            i4 = 2;
                        } else {
                            if (i6 == 4) {
                                return 3;
                            }
                            i4 = 1;
                        }
                        iMax = Math.max(iMax, i4);
                        i5++;
                    }
                }
            }
            return iMax;
        }

        public final int getRendererType(int i3) {
            return this.rendererTrackTypes[i3];
        }

        @Deprecated
        public final int getTrackFormatSupport(int i3, int i4, int i5) {
            return getTrackSupport(i3, i4, i5);
        }

        public final TrackGroupArray getTrackGroups(int i3) {
            return this.rendererTrackGroups[i3];
        }

        public final int getTrackSupport(int i3, int i4, int i5) {
            return this.rendererFormatSupports[i3][i4][i5] & 7;
        }

        @Deprecated
        public final int getTrackTypeRendererSupport(int i3) {
            return getTypeSupport(i3);
        }

        public final int getTypeSupport(int i3) {
            int iMax = 0;
            for (int i4 = 0; i4 < this.rendererCount; i4++) {
                if (this.rendererTrackTypes[i4] == i3) {
                    iMax = Math.max(iMax, getRendererSupport(i4));
                }
            }
            return iMax;
        }

        @Deprecated
        public final TrackGroupArray getUnassociatedTrackGroups() {
            return getUnmappedTrackGroups();
        }

        public final TrackGroupArray getUnmappedTrackGroups() {
            return this.unmappedTrackGroups;
        }
    }

    private static int findRenderer(RendererCapabilities[] rendererCapabilitiesArr, TrackGroup trackGroup) throws ExoPlaybackException {
        int length = rendererCapabilitiesArr.length;
        int i3 = 0;
        for (int i4 = 0; i4 < rendererCapabilitiesArr.length; i4++) {
            RendererCapabilities rendererCapabilities = rendererCapabilitiesArr[i4];
            for (int i5 = 0; i5 < trackGroup.length; i5++) {
                int iSupportsFormat = rendererCapabilities.supportsFormat(trackGroup.getFormat(i5)) & 7;
                if (iSupportsFormat > i3) {
                    if (iSupportsFormat == 4) {
                        return i4;
                    }
                    length = i4;
                    i3 = iSupportsFormat;
                }
            }
        }
        return length;
    }

    private static int[] getFormatSupport(RendererCapabilities rendererCapabilities, TrackGroup trackGroup) throws ExoPlaybackException {
        int[] iArr = new int[trackGroup.length];
        for (int i3 = 0; i3 < trackGroup.length; i3++) {
            iArr[i3] = rendererCapabilities.supportsFormat(trackGroup.getFormat(i3));
        }
        return iArr;
    }

    private static int[] getMixedMimeTypeAdaptationSupports(RendererCapabilities[] rendererCapabilitiesArr) throws ExoPlaybackException {
        int length = rendererCapabilitiesArr.length;
        int[] iArr = new int[length];
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = rendererCapabilitiesArr[i3].supportsMixedMimeTypeAdaptation();
        }
        return iArr;
    }

    @Nullable
    public final MappedTrackInfo getCurrentMappedTrackInfo() {
        return this.currentMappedTrackInfo;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelector
    public final void onSelectionActivated(Object obj) {
        this.currentMappedTrackInfo = (MappedTrackInfo) obj;
    }

    protected abstract Pair<RendererConfiguration[], TrackSelection[]> selectTracks(MappedTrackInfo mappedTrackInfo, int[][][] iArr, int[] iArr2) throws ExoPlaybackException;

    @Override // com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelector
    public final TrackSelectorResult selectTracks(RendererCapabilities[] rendererCapabilitiesArr, TrackGroupArray trackGroupArray) throws ExoPlaybackException {
        int[] iArr = new int[rendererCapabilitiesArr.length + 1];
        int length = rendererCapabilitiesArr.length + 1;
        TrackGroup[][] trackGroupArr = new TrackGroup[length][];
        int[][][] iArr2 = new int[rendererCapabilitiesArr.length + 1][][];
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = trackGroupArray.length;
            trackGroupArr[i3] = new TrackGroup[i4];
            iArr2[i3] = new int[i4][];
        }
        int[] mixedMimeTypeAdaptationSupports = getMixedMimeTypeAdaptationSupports(rendererCapabilitiesArr);
        for (int i5 = 0; i5 < trackGroupArray.length; i5++) {
            TrackGroup trackGroup = trackGroupArray.get(i5);
            int iFindRenderer = findRenderer(rendererCapabilitiesArr, trackGroup);
            int[] formatSupport = iFindRenderer == rendererCapabilitiesArr.length ? new int[trackGroup.length] : getFormatSupport(rendererCapabilitiesArr[iFindRenderer], trackGroup);
            int i6 = iArr[iFindRenderer];
            trackGroupArr[iFindRenderer][i6] = trackGroup;
            iArr2[iFindRenderer][i6] = formatSupport;
            iArr[iFindRenderer] = i6 + 1;
        }
        TrackGroupArray[] trackGroupArrayArr = new TrackGroupArray[rendererCapabilitiesArr.length];
        int[] iArr3 = new int[rendererCapabilitiesArr.length];
        for (int i7 = 0; i7 < rendererCapabilitiesArr.length; i7++) {
            int i8 = iArr[i7];
            trackGroupArrayArr[i7] = new TrackGroupArray((TrackGroup[]) Util.nullSafeArrayCopy(trackGroupArr[i7], i8));
            iArr2[i7] = (int[][]) Util.nullSafeArrayCopy(iArr2[i7], i8);
            iArr3[i7] = rendererCapabilitiesArr[i7].getTrackType();
        }
        MappedTrackInfo mappedTrackInfo = new MappedTrackInfo(iArr3, trackGroupArrayArr, mixedMimeTypeAdaptationSupports, iArr2, new TrackGroupArray((TrackGroup[]) Util.nullSafeArrayCopy(trackGroupArr[rendererCapabilitiesArr.length], iArr[rendererCapabilitiesArr.length])));
        Pair<RendererConfiguration[], TrackSelection[]> pairSelectTracks = selectTracks(mappedTrackInfo, iArr2, mixedMimeTypeAdaptationSupports);
        return new TrackSelectorResult((RendererConfiguration[]) pairSelectTracks.first, (TrackSelection[]) pairSelectTracks.second, mappedTrackInfo);
    }
}
