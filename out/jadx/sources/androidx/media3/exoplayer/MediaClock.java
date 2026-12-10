package androidx.media3.exoplayer;

import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes14.dex */
@UnstableApi
public interface MediaClock {
    /* JADX INFO: renamed from: b */
    void mo33486b(PlaybackParameters playbackParameters);

    PlaybackParameters getPlaybackParameters();

    long getPositionUs();
}
