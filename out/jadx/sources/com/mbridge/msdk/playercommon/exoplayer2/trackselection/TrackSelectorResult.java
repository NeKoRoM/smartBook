package com.mbridge.msdk.playercommon.exoplayer2.trackselection;

import com.mbridge.msdk.playercommon.exoplayer2.RendererConfiguration;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes8.dex */
public final class TrackSelectorResult {
    public final Object info;
    public final int length;
    public final RendererConfiguration[] rendererConfigurations;
    public final TrackSelectionArray selections;

    public TrackSelectorResult(RendererConfiguration[] rendererConfigurationArr, TrackSelection[] trackSelectionArr, Object obj) {
        this.rendererConfigurations = rendererConfigurationArr;
        this.selections = new TrackSelectionArray(trackSelectionArr);
        this.info = obj;
        this.length = rendererConfigurationArr.length;
    }

    public final boolean isEquivalent(TrackSelectorResult trackSelectorResult) {
        if (trackSelectorResult == null || trackSelectorResult.selections.length != this.selections.length) {
            return false;
        }
        for (int i3 = 0; i3 < this.selections.length; i3++) {
            if (!isEquivalent(trackSelectorResult, i3)) {
                return false;
            }
        }
        return true;
    }

    public final boolean isEquivalent(TrackSelectorResult trackSelectorResult, int i3) {
        return trackSelectorResult != null && Util.areEqual(this.rendererConfigurations[i3], trackSelectorResult.rendererConfigurations[i3]) && Util.areEqual(this.selections.get(i3), trackSelectorResult.selections.get(i3));
    }

    public final boolean isRendererEnabled(int i3) {
        return this.rendererConfigurations[i3] != null;
    }
}
