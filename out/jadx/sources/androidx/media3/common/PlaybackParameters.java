package androidx.media3.common;

import android.os.Bundle;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes2.dex */
public final class PlaybackParameters implements Bundleable {

    /* JADX INFO: renamed from: f */
    public static final PlaybackParameters f39295f = new PlaybackParameters(1.0f);

    /* JADX INFO: renamed from: g */
    private static final String f39296g = Util.m33029t0(0);

    /* JADX INFO: renamed from: h */
    private static final String f39297h = Util.m33029t0(1);

    /* JADX INFO: renamed from: i */
    public static final Bundleable.Creator f39298i = new Bundleable.Creator() { // from class: androidx.media3.common.a0
        @Override // androidx.media3.common.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return PlaybackParameters.m32145c(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    public final float f39299b;

    /* JADX INFO: renamed from: c */
    public final float f39300c;

    /* JADX INFO: renamed from: d */
    private final int f39301d;

    public PlaybackParameters(float f3) {
        this(f3, 1.0f);
    }

    public PlaybackParameters(float f3, float f4) {
        Assertions.m32640a(f3 > 0.0f);
        Assertions.m32640a(f4 > 0.0f);
        this.f39299b = f3;
        this.f39300c = f4;
        this.f39301d = Math.round(f3 * 1000.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ PlaybackParameters m32145c(Bundle bundle) {
        return new PlaybackParameters(bundle.getFloat(f39296g, 1.0f), bundle.getFloat(f39297h, 1.0f));
    }

    /* JADX INFO: renamed from: b */
    public long m32146b(long j3) {
        return j3 * ((long) this.f39301d);
    }

    /* JADX INFO: renamed from: d */
    public PlaybackParameters m32147d(float f3) {
        return new PlaybackParameters(f3, this.f39300c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || PlaybackParameters.class != obj.getClass()) {
            return false;
        }
        PlaybackParameters playbackParameters = (PlaybackParameters) obj;
        return this.f39299b == playbackParameters.f39299b && this.f39300c == playbackParameters.f39300c;
    }

    public int hashCode() {
        return ((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + Float.floatToRawIntBits(this.f39299b)) * 31) + Float.floatToRawIntBits(this.f39300c);
    }

    @Override // androidx.media3.common.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putFloat(f39296g, this.f39299b);
        bundle.putFloat(f39297h, this.f39300c);
        return bundle;
    }

    public String toString() {
        return Util.m32927C("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.f39299b), Float.valueOf(this.f39300c));
    }
}
