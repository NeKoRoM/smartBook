package com.google.android.exoplayer2;

import android.os.Bundle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class PlaybackParameters implements Bundleable {

    /* JADX INFO: renamed from: f */
    public static final PlaybackParameters f74011f = new PlaybackParameters(1.0f);

    /* JADX INFO: renamed from: g */
    private static final String f74012g = Util.m74051q0(0);

    /* JADX INFO: renamed from: h */
    private static final String f74013h = Util.m74051q0(1);

    /* JADX INFO: renamed from: i */
    public static final Bundleable.Creator f74014i = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.l1
        @Override // com.google.android.exoplayer2.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return PlaybackParameters.m68001c(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    public final float f74015b;

    /* JADX INFO: renamed from: c */
    public final float f74016c;

    /* JADX INFO: renamed from: d */
    private final int f74017d;

    public PlaybackParameters(float f3) {
        this(f3, 1.0f);
    }

    public PlaybackParameters(float f3, float f4) {
        Assertions.m73582a(f3 > 0.0f);
        Assertions.m73582a(f4 > 0.0f);
        this.f74015b = f3;
        this.f74016c = f4;
        this.f74017d = Math.round(f3 * 1000.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ PlaybackParameters m68001c(Bundle bundle) {
        return new PlaybackParameters(bundle.getFloat(f74012g, 1.0f), bundle.getFloat(f74013h, 1.0f));
    }

    /* JADX INFO: renamed from: b */
    public long m68002b(long j3) {
        return j3 * ((long) this.f74017d);
    }

    /* JADX INFO: renamed from: d */
    public PlaybackParameters m68003d(float f3) {
        return new PlaybackParameters(f3, this.f74016c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || PlaybackParameters.class != obj.getClass()) {
            return false;
        }
        PlaybackParameters playbackParameters = (PlaybackParameters) obj;
        return this.f74015b == playbackParameters.f74015b && this.f74016c == playbackParameters.f74016c;
    }

    public int hashCode() {
        return ((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + Float.floatToRawIntBits(this.f74015b)) * 31) + Float.floatToRawIntBits(this.f74016c);
    }

    @Override // com.google.android.exoplayer2.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putFloat(f74012g, this.f74015b);
        bundle.putFloat(f74013h, this.f74016c);
        return bundle;
    }

    public String toString() {
        return Util.m73963D("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.f74015b), Float.valueOf(this.f74016c));
    }
}
