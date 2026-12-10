package androidx.media3.common.audio;

import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public interface AudioProcessorChain {
    /* JADX INFO: renamed from: a */
    boolean mo32524a(boolean z2);

    /* JADX INFO: renamed from: b */
    PlaybackParameters mo32525b(PlaybackParameters playbackParameters);

    AudioProcessor[] getAudioProcessors();

    long getMediaDuration(long j3);

    long getSkippedOutputFrameCount();
}
