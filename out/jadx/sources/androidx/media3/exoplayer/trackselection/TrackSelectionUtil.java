package androidx.media3.exoplayer.trackselection;

import android.os.SystemClock;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.Tracks;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public final class TrackSelectionUtil {

    /* JADX INFO: loaded from: classes10.dex */
    public interface AdaptiveTrackSelectionFactory {
        /* JADX INFO: renamed from: a */
        ExoTrackSelection mo36642a(ExoTrackSelection.Definition definition);
    }

    /* JADX INFO: renamed from: a */
    public static Tracks m36638a(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, TrackSelection[] trackSelectionArr) {
        List[] listArr = new List[trackSelectionArr.length];
        for (int i3 = 0; i3 < trackSelectionArr.length; i3++) {
            TrackSelection trackSelection = trackSelectionArr[i3];
            listArr[i3] = trackSelection != null ? ImmutableList.m80194A(trackSelection) : ImmutableList.m80208z();
        }
        return m36639b(mappedTrackInfo, listArr);
    }

    /* JADX INFO: renamed from: b */
    public static Tracks m36639b(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, List[] listArr) {
        boolean z2;
        ImmutableList.Builder builder = new ImmutableList.Builder();
        for (int i3 = 0; i3 < mappedTrackInfo.m36631d(); i3++) {
            TrackGroupArray trackGroupArrayM36633f = mappedTrackInfo.m36633f(i3);
            List list = listArr[i3];
            for (int i4 = 0; i4 < trackGroupArrayM36633f.f42897b; i4++) {
                TrackGroup trackGroupM36219b = trackGroupArrayM36633f.m36219b(i4);
                boolean z3 = mappedTrackInfo.m36628a(i3, i4, false) != 0;
                int i5 = trackGroupM36219b.f39523b;
                int[] iArr = new int[i5];
                boolean[] zArr = new boolean[i5];
                for (int i6 = 0; i6 < trackGroupM36219b.f39523b; i6++) {
                    iArr[i6] = mappedTrackInfo.m36634g(i3, i4, i6);
                    int i7 = 0;
                    while (true) {
                        if (i7 >= list.size()) {
                            z2 = false;
                            break;
                        }
                        TrackSelection trackSelection = (TrackSelection) list.get(i7);
                        if (trackSelection.getTrackGroup().equals(trackGroupM36219b) && trackSelection.indexOf(i6) != -1) {
                            z2 = true;
                            break;
                        }
                        i7++;
                    }
                    zArr[i6] = z2;
                }
                builder.mo80186a(new Tracks.Group(trackGroupM36219b, z3, iArr, zArr));
            }
        }
        TrackGroupArray trackGroupArrayM36635h = mappedTrackInfo.m36635h();
        for (int i8 = 0; i8 < trackGroupArrayM36635h.f42897b; i8++) {
            TrackGroup trackGroupM36219b2 = trackGroupArrayM36635h.m36219b(i8);
            int[] iArr2 = new int[trackGroupM36219b2.f39523b];
            Arrays.fill(iArr2, 0);
            builder.mo80186a(new Tracks.Group(trackGroupM36219b2, false, iArr2, new boolean[trackGroupM36219b2.f39523b]));
        }
        return new Tracks(builder.m80218m());
    }

    /* JADX INFO: renamed from: c */
    public static LoadErrorHandlingPolicy.FallbackOptions m36640c(ExoTrackSelection exoTrackSelection) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int length = exoTrackSelection.length();
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            if (exoTrackSelection.mo36045b(i4, jElapsedRealtime)) {
                i3++;
            }
        }
        return new LoadErrorHandlingPolicy.FallbackOptions(1, 0, length, i3);
    }

    /* JADX INFO: renamed from: d */
    public static ExoTrackSelection[] m36641d(ExoTrackSelection.Definition[] definitionArr, AdaptiveTrackSelectionFactory adaptiveTrackSelectionFactory) {
        ExoTrackSelection[] exoTrackSelectionArr = new ExoTrackSelection[definitionArr.length];
        boolean z2 = false;
        for (int i3 = 0; i3 < definitionArr.length; i3++) {
            ExoTrackSelection.Definition definition = definitionArr[i3];
            if (definition != null) {
                int[] iArr = definition.f43325b;
                if (iArr.length <= 1 || z2) {
                    exoTrackSelectionArr[i3] = new FixedTrackSelection(definition.f43324a, iArr[0], definition.f43326c);
                } else {
                    exoTrackSelectionArr[i3] = adaptiveTrackSelectionFactory.mo36642a(definition);
                    z2 = true;
                }
            }
        }
        return exoTrackSelectionArr;
    }
}
