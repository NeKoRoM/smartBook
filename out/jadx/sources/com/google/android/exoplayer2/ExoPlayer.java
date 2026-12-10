package com.google.android.exoplayer2;

import com.google.android.exoplayer2.decoder.DecoderCounters;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public interface ExoPlayer extends Player {

    /* JADX INFO: loaded from: classes7.dex */
    @Deprecated
    public interface AudioComponent {
    }

    /* JADX INFO: loaded from: classes7.dex */
    public interface AudioOffloadListener {
        /* JADX INFO: renamed from: v */
        void mo67275v(boolean z2);

        /* JADX INFO: renamed from: x */
        void mo67276x(boolean z2);
    }

    public static final class Builder {
    }

    @Deprecated
    public interface DeviceComponent {
    }

    @Deprecated
    public interface TextComponent {
    }

    @Deprecated
    public interface VideoComponent {
    }

    /* JADX INFO: renamed from: e */
    DecoderCounters mo67271e();

    /* JADX INFO: renamed from: f */
    DecoderCounters mo67272f();

    /* JADX INFO: renamed from: h */
    Format mo67273h();

    /* JADX INFO: renamed from: i */
    Format mo67274i();
}
