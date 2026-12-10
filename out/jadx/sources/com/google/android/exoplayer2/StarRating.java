package com.google.android.exoplayer2;

import android.os.Bundle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Objects;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public final class StarRating extends Rating {

    /* JADX INFO: renamed from: g */
    private static final String f74204g = Util.m74051q0(1);

    /* JADX INFO: renamed from: h */
    private static final String f74205h = Util.m74051q0(2);

    /* JADX INFO: renamed from: i */
    public static final Bundleable.Creator f74206i = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.o3
        @Override // com.google.android.exoplayer2.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return StarRating.m68242d(bundle);
        }
    };

    /* JADX INFO: renamed from: d */
    private final int f74207d;

    /* JADX INFO: renamed from: f */
    private final float f74208f;

    public StarRating(int i3) {
        Assertions.m73583b(i3 > 0, "maxStars must be a positive integer");
        this.f74207d = i3;
        this.f74208f = -1.0f;
    }

    public StarRating(int i3, float f3) {
        boolean z2 = false;
        Assertions.m73583b(i3 > 0, "maxStars must be a positive integer");
        if (f3 >= 0.0f && f3 <= i3) {
            z2 = true;
        }
        Assertions.m73583b(z2, "starRating is out of range [0, maxStars]");
        this.f74207d = i3;
        this.f74208f = f3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static StarRating m68242d(Bundle bundle) {
        Assertions.m73582a(bundle.getInt(Rating.f74079b, -1) == 2);
        int i3 = bundle.getInt(f74204g, 5);
        float f3 = bundle.getFloat(f74205h, -1.0f);
        return f3 == -1.0f ? new StarRating(i3) : new StarRating(i3, f3);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof StarRating)) {
            return false;
        }
        StarRating starRating = (StarRating) obj;
        return this.f74207d == starRating.f74207d && this.f74208f == starRating.f74208f;
    }

    public int hashCode() {
        return Objects.m79273b(Integer.valueOf(this.f74207d), Float.valueOf(this.f74208f));
    }

    @Override // com.google.android.exoplayer2.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(Rating.f74079b, 2);
        bundle.putInt(f74204g, this.f74207d);
        bundle.putFloat(f74205h, this.f74208f);
        return bundle;
    }
}
