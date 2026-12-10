package androidx.media3.exoplayer.trackselection;

import androidx.media3.common.Tracks;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.RendererConfiguration;

/* JADX INFO: loaded from: classes10.dex */
@UnstableApi
public final class TrackSelectorResult {

    /* JADX INFO: renamed from: a */
    public final int f43344a;

    /* JADX INFO: renamed from: b */
    public final RendererConfiguration[] f43345b;

    /* JADX INFO: renamed from: c */
    public final ExoTrackSelection[] f43346c;

    /* JADX INFO: renamed from: d */
    public final Tracks f43347d;

    /* JADX INFO: renamed from: e */
    public final Object f43348e;

    public TrackSelectorResult(RendererConfiguration[] rendererConfigurationArr, ExoTrackSelection[] exoTrackSelectionArr, Tracks tracks, Object obj) {
        this.f43345b = rendererConfigurationArr;
        this.f43346c = (ExoTrackSelection[]) exoTrackSelectionArr.clone();
        this.f43347d = tracks;
        this.f43348e = obj;
        this.f43344a = rendererConfigurationArr.length;
    }

    /* JADX INFO: renamed from: a */
    public boolean m36647a(TrackSelectorResult trackSelectorResult) {
        if (trackSelectorResult == null || trackSelectorResult.f43346c.length != this.f43346c.length) {
            return false;
        }
        for (int i3 = 0; i3 < this.f43346c.length; i3++) {
            if (!m36648b(trackSelectorResult, i3)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public boolean m36648b(TrackSelectorResult trackSelectorResult, int i3) {
        return trackSelectorResult != null && Util.m32981c(this.f43345b[i3], trackSelectorResult.f43345b[i3]) && Util.m32981c(this.f43346c[i3], trackSelectorResult.f43346c[i3]);
    }

    /* JADX INFO: renamed from: c */
    public boolean m36649c(int i3) {
        return this.f43345b[i3] != null;
    }
}
