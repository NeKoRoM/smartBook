package androidx.media3.common;

import android.os.Bundle;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes9.dex */
public final class VideoSize implements Bundleable {

    /* JADX INFO: renamed from: g */
    public static final VideoSize f39645g = new VideoSize(0, 0);

    /* JADX INFO: renamed from: h */
    private static final String f39646h = Util.m33029t0(0);

    /* JADX INFO: renamed from: i */
    private static final String f39647i = Util.m33029t0(1);

    /* JADX INFO: renamed from: j */
    private static final String f39648j = Util.m33029t0(2);

    /* JADX INFO: renamed from: k */
    private static final String f39649k = Util.m33029t0(3);

    /* JADX INFO: renamed from: l */
    public static final Bundleable.Creator f39650l = new Bundleable.Creator() { // from class: androidx.media3.common.d2
        @Override // androidx.media3.common.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return VideoSize.m32508b(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    public final int f39651b;

    /* JADX INFO: renamed from: c */
    public final int f39652c;

    /* JADX INFO: renamed from: d */
    public final int f39653d;

    /* JADX INFO: renamed from: f */
    public final float f39654f;

    public VideoSize(int i3, int i4) {
        this(i3, i4, 0, 1.0f);
    }

    public VideoSize(int i3, int i4, int i5, float f3) {
        this.f39651b = i3;
        this.f39652c = i4;
        this.f39653d = i5;
        this.f39654f = f3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ VideoSize m32508b(Bundle bundle) {
        return new VideoSize(bundle.getInt(f39646h, 0), bundle.getInt(f39647i, 0), bundle.getInt(f39648j, 0), bundle.getFloat(f39649k, 1.0f));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoSize)) {
            return false;
        }
        VideoSize videoSize = (VideoSize) obj;
        return this.f39651b == videoSize.f39651b && this.f39652c == videoSize.f39652c && this.f39653d == videoSize.f39653d && this.f39654f == videoSize.f39654f;
    }

    public int hashCode() {
        return ((((((217 + this.f39651b) * 31) + this.f39652c) * 31) + this.f39653d) * 31) + Float.floatToRawIntBits(this.f39654f);
    }

    @Override // androidx.media3.common.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(f39646h, this.f39651b);
        bundle.putInt(f39647i, this.f39652c);
        bundle.putInt(f39648j, this.f39653d);
        bundle.putFloat(f39649k, this.f39654f);
        return bundle;
    }
}
