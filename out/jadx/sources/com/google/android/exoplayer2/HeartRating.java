package com.google.android.exoplayer2;

import android.os.Bundle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Objects;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class HeartRating extends Rating {

    /* JADX INFO: renamed from: g */
    private static final String f73647g = Util.m74051q0(1);

    /* JADX INFO: renamed from: h */
    private static final String f73648h = Util.m74051q0(2);

    /* JADX INFO: renamed from: i */
    public static final Bundleable.Creator f73649i = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.k0
        @Override // com.google.android.exoplayer2.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return HeartRating.m67644d(bundle);
        }
    };

    /* JADX INFO: renamed from: d */
    private final boolean f73650d;

    /* JADX INFO: renamed from: f */
    private final boolean f73651f;

    public HeartRating() {
        this.f73650d = false;
        this.f73651f = false;
    }

    public HeartRating(boolean z2) {
        this.f73650d = true;
        this.f73651f = z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static HeartRating m67644d(Bundle bundle) {
        Assertions.m73582a(bundle.getInt(Rating.f74079b, -1) == 0);
        return bundle.getBoolean(f73647g, false) ? new HeartRating(bundle.getBoolean(f73648h, false)) : new HeartRating();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof HeartRating)) {
            return false;
        }
        HeartRating heartRating = (HeartRating) obj;
        return this.f73651f == heartRating.f73651f && this.f73650d == heartRating.f73650d;
    }

    public int hashCode() {
        return Objects.m79273b(Boolean.valueOf(this.f73650d), Boolean.valueOf(this.f73651f));
    }

    @Override // com.google.android.exoplayer2.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(Rating.f74079b, 0);
        bundle.putBoolean(f73647g, this.f73650d);
        bundle.putBoolean(f73648h, this.f73651f);
        return bundle;
    }
}
