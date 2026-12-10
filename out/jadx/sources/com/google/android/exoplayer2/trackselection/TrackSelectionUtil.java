package com.google.android.exoplayer2.trackselection;

import android.os.SystemClock;
import com.google.android.exoplayer2.Tracks;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public final class TrackSelectionUtil {

    /* JADX INFO: loaded from: classes10.dex */
    public interface AdaptiveTrackSelectionFactory {
        /* JADX INFO: renamed from: a */
        ExoTrackSelection mo72846a(ExoTrackSelection.Definition definition);
    }

    /* JADX INFO: renamed from: a */
    public static Tracks m72842a(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, TrackSelection[] trackSelectionArr) {
        List[] listArr = new List[trackSelectionArr.length];
        for (int i3 = 0; i3 < trackSelectionArr.length; i3++) {
            TrackSelection trackSelection = trackSelectionArr[i3];
            listArr[i3] = trackSelection != null ? ImmutableList.m80194A(trackSelection) : ImmutableList.m80208z();
        }
        return m72843b(mappedTrackInfo, listArr);
    }

    /* JADX INFO: renamed from: b */
    public static Tracks m72843b(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, List[] listArr) {
        boolean z2;
        ImmutableList.Builder builder = new ImmutableList.Builder();
        for (int i3 = 0; i3 < mappedTrackInfo.m72775d(); i3++) {
            TrackGroupArray trackGroupArrayM72777f = mappedTrackInfo.m72777f(i3);
            List list = listArr[i3];
            for (int i4 = 0; i4 < trackGroupArrayM72777f.f77304b; i4++) {
                TrackGroup trackGroupM71037b = trackGroupArrayM72777f.m71037b(i4);
                boolean z3 = mappedTrackInfo.m72772a(i3, i4, false) != 0;
                int i5 = trackGroupM71037b.f77296b;
                int[] iArr = new int[i5];
                boolean[] zArr = new boolean[i5];
                for (int i6 = 0; i6 < trackGroupM71037b.f77296b; i6++) {
                    iArr[i6] = mappedTrackInfo.m72778g(i3, i4, i6);
                    int i7 = 0;
                    while (true) {
                        if (i7 >= list.size()) {
                            z2 = false;
                            break;
                        }
                        TrackSelection trackSelection = (TrackSelection) list.get(i7);
                        if (trackSelection.getTrackGroup().equals(trackGroupM71037b) && trackSelection.indexOf(i6) != -1) {
                            z2 = true;
                            break;
                        }
                        i7++;
                    }
                    zArr[i6] = z2;
                }
                builder.mo80186a(new Tracks.Group(trackGroupM71037b, z3, iArr, zArr));
            }
        }
        TrackGroupArray trackGroupArrayM72779h = mappedTrackInfo.m72779h();
        for (int i8 = 0; i8 < trackGroupArrayM72779h.f77304b; i8++) {
            TrackGroup trackGroupM71037b2 = trackGroupArrayM72779h.m71037b(i8);
            int[] iArr2 = new int[trackGroupM71037b2.f77296b];
            Arrays.fill(iArr2, 0);
            builder.mo80186a(new Tracks.Group(trackGroupM71037b2, false, iArr2, new boolean[trackGroupM71037b2.f77296b]));
        }
        return new Tracks(builder.m80218m());
    }

    /* JADX INFO: renamed from: c */
    public static LoadErrorHandlingPolicy.FallbackOptions m72844c(ExoTrackSelection exoTrackSelection) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int length = exoTrackSelection.length();
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            if (exoTrackSelection.mo70846b(i4, jElapsedRealtime)) {
                i3++;
            }
        }
        return new LoadErrorHandlingPolicy.FallbackOptions(1, 0, length, i3);
    }

    /* JADX INFO: renamed from: d */
    public static ExoTrackSelection[] m72845d(ExoTrackSelection.Definition[] definitionArr, AdaptiveTrackSelectionFactory adaptiveTrackSelectionFactory) {
        ExoTrackSelection[] exoTrackSelectionArr = new ExoTrackSelection[definitionArr.length];
        boolean z2 = false;
        for (int i3 = 0; i3 < definitionArr.length; i3++) {
            ExoTrackSelection.Definition definition = definitionArr[i3];
            if (definition != null) {
                int[] iArr = definition.f79365b;
                if (iArr.length <= 1 || z2) {
                    exoTrackSelectionArr[i3] = new FixedTrackSelection(definition.f79364a, iArr[0], definition.f79366c);
                } else {
                    exoTrackSelectionArr[i3] = adaptiveTrackSelectionFactory.mo72846a(definition);
                    z2 = true;
                }
            }
        }
        return exoTrackSelectionArr;
    }
}
