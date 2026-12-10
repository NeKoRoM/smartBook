package com.google.android.exoplayer2.video;

import android.os.Bundle;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class VideoSize implements Bundleable {

    /* JADX INFO: renamed from: g */
    public static final VideoSize f80856g = new VideoSize(0, 0);

    /* JADX INFO: renamed from: h */
    private static final String f80857h = Util.m74051q0(0);

    /* JADX INFO: renamed from: i */
    private static final String f80858i = Util.m74051q0(1);

    /* JADX INFO: renamed from: j */
    private static final String f80859j = Util.m74051q0(2);

    /* JADX INFO: renamed from: k */
    private static final String f80860k = Util.m74051q0(3);

    /* JADX INFO: renamed from: l */
    public static final Bundleable.Creator f80861l = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.video.n
        @Override // com.google.android.exoplayer2.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return VideoSize.m74306b(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    public final int f80862b;

    /* JADX INFO: renamed from: c */
    public final int f80863c;

    /* JADX INFO: renamed from: d */
    public final int f80864d;

    /* JADX INFO: renamed from: f */
    public final float f80865f;

    public VideoSize(int i3, int i4) {
        this(i3, i4, 0, 1.0f);
    }

    public VideoSize(int i3, int i4, int i5, float f3) {
        this.f80862b = i3;
        this.f80863c = i4;
        this.f80864d = i5;
        this.f80865f = f3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ VideoSize m74306b(Bundle bundle) {
        return new VideoSize(bundle.getInt(f80857h, 0), bundle.getInt(f80858i, 0), bundle.getInt(f80859j, 0), bundle.getFloat(f80860k, 1.0f));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoSize)) {
            return false;
        }
        VideoSize videoSize = (VideoSize) obj;
        return this.f80862b == videoSize.f80862b && this.f80863c == videoSize.f80863c && this.f80864d == videoSize.f80864d && this.f80865f == videoSize.f80865f;
    }

    public int hashCode() {
        return ((((((217 + this.f80862b) * 31) + this.f80863c) * 31) + this.f80864d) * 31) + Float.floatToRawIntBits(this.f80865f);
    }

    @Override // com.google.android.exoplayer2.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(f80857h, this.f80862b);
        bundle.putInt(f80858i, this.f80863c);
        bundle.putInt(f80859j, this.f80864d);
        bundle.putFloat(f80860k, this.f80865f);
        return bundle;
    }
}
