package androidx.media3.common;

import android.os.Bundle;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.google.common.base.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class ThumbRating extends Rating {

    /* JADX INFO: renamed from: g */
    private static final String f39459g = Util.m33029t0(1);

    /* JADX INFO: renamed from: h */
    private static final String f39460h = Util.m33029t0(2);

    /* JADX INFO: renamed from: i */
    public static final Bundleable.Creator f39461i = new Bundleable.Creator() { // from class: androidx.media3.common.u1
        @Override // androidx.media3.common.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return ThumbRating.m32352d(bundle);
        }
    };

    /* JADX INFO: renamed from: d */
    private final boolean f39462d;

    /* JADX INFO: renamed from: f */
    private final boolean f39463f;

    public ThumbRating() {
        this.f39462d = false;
        this.f39463f = false;
    }

    public ThumbRating(boolean z2) {
        this.f39462d = true;
        this.f39463f = z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static ThumbRating m32352d(Bundle bundle) {
        Assertions.m32640a(bundle.getInt(Rating.f39330b, -1) == 3);
        return bundle.getBoolean(f39459g, false) ? new ThumbRating(bundle.getBoolean(f39460h, false)) : new ThumbRating();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ThumbRating)) {
            return false;
        }
        ThumbRating thumbRating = (ThumbRating) obj;
        return this.f39463f == thumbRating.f39463f && this.f39462d == thumbRating.f39462d;
    }

    public int hashCode() {
        return Objects.m79273b(Boolean.valueOf(this.f39462d), Boolean.valueOf(this.f39463f));
    }

    @Override // androidx.media3.common.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(Rating.f39330b, 3);
        bundle.putBoolean(f39459g, this.f39462d);
        bundle.putBoolean(f39460h, this.f39463f);
        return bundle;
    }
}
