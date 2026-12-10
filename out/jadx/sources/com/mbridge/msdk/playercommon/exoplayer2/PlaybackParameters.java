package com.mbridge.msdk.playercommon.exoplayer2;

import androidx.annotation.Nullable;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes2.dex */
public final class PlaybackParameters {
    public static final PlaybackParameters DEFAULT = new PlaybackParameters(1.0f);
    public final float pitch;
    private final int scaledUsPerMs;
    public final boolean skipSilence;
    public final float speed;

    public PlaybackParameters(float f3) {
        this(f3, 1.0f, false);
    }

    public PlaybackParameters(float f3, float f4) {
        this(f3, f4, false);
    }

    public PlaybackParameters(float f3, float f4, boolean z2) {
        Assertions.checkArgument(f3 > 0.0f);
        Assertions.checkArgument(f4 > 0.0f);
        this.speed = f3;
        this.pitch = f4;
        this.skipSilence = z2;
        this.scaledUsPerMs = Math.round(f3 * 1000.0f);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || PlaybackParameters.class != obj.getClass()) {
            return false;
        }
        PlaybackParameters playbackParameters = (PlaybackParameters) obj;
        return this.speed == playbackParameters.speed && this.pitch == playbackParameters.pitch && this.skipSilence == playbackParameters.skipSilence;
    }

    public final long getMediaTimeUsForPlayoutTimeMs(long j3) {
        return j3 * ((long) this.scaledUsPerMs);
    }

    public final int hashCode() {
        return ((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + Float.floatToRawIntBits(this.speed)) * 31) + Float.floatToRawIntBits(this.pitch)) * 31) + (this.skipSilence ? 1 : 0);
    }
}
