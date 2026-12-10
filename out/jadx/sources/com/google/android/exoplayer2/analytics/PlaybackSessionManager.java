package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public interface PlaybackSessionManager {

    /* JADX INFO: loaded from: classes12.dex */
    public interface Listener {
    }

    /* JADX INFO: renamed from: a */
    String mo68563a();

    /* JADX INFO: renamed from: b */
    void mo68564b(Listener listener);

    /* JADX INFO: renamed from: c */
    String mo68565c(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId);
}
