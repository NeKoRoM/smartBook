package com.google.android.exoplayer2;

import android.os.Bundle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Objects;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class PercentageRating extends Rating {

    /* JADX INFO: renamed from: f */
    private static final String f73980f = Util.m74051q0(1);

    /* JADX INFO: renamed from: g */
    public static final Bundleable.Creator f73981g = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.j1
        @Override // com.google.android.exoplayer2.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return PercentageRating.m67980d(bundle);
        }
    };

    /* JADX INFO: renamed from: d */
    private final float f73982d;

    public PercentageRating() {
        this.f73982d = -1.0f;
    }

    public PercentageRating(float f3) {
        Assertions.m73583b(f3 >= 0.0f && f3 <= 100.0f, "percent must be in the range of [0, 100]");
        this.f73982d = f3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static PercentageRating m67980d(Bundle bundle) {
        Assertions.m73582a(bundle.getInt(Rating.f74079b, -1) == 1);
        float f3 = bundle.getFloat(f73980f, -1.0f);
        return f3 == -1.0f ? new PercentageRating() : new PercentageRating(f3);
    }

    public boolean equals(Object obj) {
        return (obj instanceof PercentageRating) && this.f73982d == ((PercentageRating) obj).f73982d;
    }

    public int hashCode() {
        return Objects.m79273b(Float.valueOf(this.f73982d));
    }

    @Override // com.google.android.exoplayer2.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(Rating.f74079b, 1);
        bundle.putFloat(f73980f, this.f73982d);
        return bundle;
    }
}
