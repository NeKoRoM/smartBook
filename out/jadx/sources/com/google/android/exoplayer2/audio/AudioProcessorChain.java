package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.PlaybackParameters;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public interface AudioProcessorChain {
    /* JADX INFO: renamed from: a */
    boolean mo68711a(boolean z2);

    /* JADX INFO: renamed from: b */
    PlaybackParameters mo68712b(PlaybackParameters playbackParameters);

    AudioProcessor[] getAudioProcessors();

    long getMediaDuration(long j3);

    long getSkippedOutputFrameCount();
}
