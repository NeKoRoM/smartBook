package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.PlaybackParameters;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public interface MediaClock {
    /* JADX INFO: renamed from: b */
    void mo67248b(PlaybackParameters playbackParameters);

    PlaybackParameters getPlaybackParameters();

    long getPositionUs();
}
