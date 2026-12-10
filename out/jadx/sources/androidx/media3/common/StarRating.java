package androidx.media3.common;

import android.os.Bundle;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.google.common.base.Objects;

/* JADX INFO: loaded from: classes8.dex */
public final class StarRating extends Rating {

    /* JADX INFO: renamed from: g */
    private static final String f39444g = Util.m33029t0(1);

    /* JADX INFO: renamed from: h */
    private static final String f39445h = Util.m33029t0(2);

    /* JADX INFO: renamed from: i */
    public static final Bundleable.Creator f39446i = new Bundleable.Creator() { // from class: androidx.media3.common.t1
        @Override // androidx.media3.common.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return StarRating.m32346d(bundle);
        }
    };

    /* JADX INFO: renamed from: d */
    private final int f39447d;

    /* JADX INFO: renamed from: f */
    private final float f39448f;

    public StarRating(int i3) {
        Assertions.m32641b(i3 > 0, "maxStars must be a positive integer");
        this.f39447d = i3;
        this.f39448f = -1.0f;
    }

    public StarRating(int i3, float f3) {
        boolean z2 = false;
        Assertions.m32641b(i3 > 0, "maxStars must be a positive integer");
        if (f3 >= 0.0f && f3 <= i3) {
            z2 = true;
        }
        Assertions.m32641b(z2, "starRating is out of range [0, maxStars]");
        this.f39447d = i3;
        this.f39448f = f3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static StarRating m32346d(Bundle bundle) {
        Assertions.m32640a(bundle.getInt(Rating.f39330b, -1) == 2);
        int i3 = bundle.getInt(f39444g, 5);
        float f3 = bundle.getFloat(f39445h, -1.0f);
        return f3 == -1.0f ? new StarRating(i3) : new StarRating(i3, f3);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof StarRating)) {
            return false;
        }
        StarRating starRating = (StarRating) obj;
        return this.f39447d == starRating.f39447d && this.f39448f == starRating.f39448f;
    }

    public int hashCode() {
        return Objects.m79273b(Integer.valueOf(this.f39447d), Float.valueOf(this.f39448f));
    }

    @Override // androidx.media3.common.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(Rating.f39330b, 2);
        bundle.putInt(f39444g, this.f39447d);
        bundle.putFloat(f39445h, this.f39448f);
        return bundle;
    }
}
