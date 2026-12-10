package androidx.media3.common;

import android.os.Bundle;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.google.common.base.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class PercentageRating extends Rating {

    /* JADX INFO: renamed from: f */
    private static final String f39284f = Util.m33029t0(1);

    /* JADX INFO: renamed from: g */
    public static final Bundleable.Creator f39285g = new Bundleable.Creator() { // from class: androidx.media3.common.y
        @Override // androidx.media3.common.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return PercentageRating.m32138d(bundle);
        }
    };

    /* JADX INFO: renamed from: d */
    private final float f39286d;

    public PercentageRating() {
        this.f39286d = -1.0f;
    }

    public PercentageRating(float f3) {
        Assertions.m32641b(f3 >= 0.0f && f3 <= 100.0f, "percent must be in the range of [0, 100]");
        this.f39286d = f3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static PercentageRating m32138d(Bundle bundle) {
        Assertions.m32640a(bundle.getInt(Rating.f39330b, -1) == 1);
        float f3 = bundle.getFloat(f39284f, -1.0f);
        return f3 == -1.0f ? new PercentageRating() : new PercentageRating(f3);
    }

    public boolean equals(Object obj) {
        return (obj instanceof PercentageRating) && this.f39286d == ((PercentageRating) obj).f39286d;
    }

    public int hashCode() {
        return Objects.m79273b(Float.valueOf(this.f39286d));
    }

    @Override // androidx.media3.common.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(Rating.f39330b, 1);
        bundle.putFloat(f39284f, this.f39286d);
        return bundle;
    }
}
