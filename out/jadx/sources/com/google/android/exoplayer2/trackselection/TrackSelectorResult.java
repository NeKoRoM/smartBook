package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.RendererConfiguration;
import com.google.android.exoplayer2.Tracks;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public final class TrackSelectorResult {

    /* JADX INFO: renamed from: a */
    public final int f79470a;

    /* JADX INFO: renamed from: b */
    public final RendererConfiguration[] f79471b;

    /* JADX INFO: renamed from: c */
    public final ExoTrackSelection[] f79472c;

    /* JADX INFO: renamed from: d */
    public final Tracks f79473d;

    /* JADX INFO: renamed from: e */
    public final Object f79474e;

    public TrackSelectorResult(RendererConfiguration[] rendererConfigurationArr, ExoTrackSelection[] exoTrackSelectionArr, Tracks tracks, Object obj) {
        this.f79471b = rendererConfigurationArr;
        this.f79472c = (ExoTrackSelection[]) exoTrackSelectionArr.clone();
        this.f79473d = tracks;
        this.f79474e = obj;
        this.f79470a = rendererConfigurationArr.length;
    }

    /* JADX INFO: renamed from: a */
    public boolean m72850a(TrackSelectorResult trackSelectorResult) {
        if (trackSelectorResult == null || trackSelectorResult.f79472c.length != this.f79472c.length) {
            return false;
        }
        for (int i3 = 0; i3 < this.f79472c.length; i3++) {
            if (!m72851b(trackSelectorResult, i3)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public boolean m72851b(TrackSelectorResult trackSelectorResult, int i3) {
        return trackSelectorResult != null && Util.m74015c(this.f79471b[i3], trackSelectorResult.f79471b[i3]) && Util.m74015c(this.f79472c[i3], trackSelectorResult.f79472c[i3]);
    }

    /* JADX INFO: renamed from: c */
    public boolean m72852c(int i3) {
        return this.f79471b[i3] != null;
    }
}
