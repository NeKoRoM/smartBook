package com.google.android.exoplayer2;

import android.os.Bundle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Objects;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class ThumbRating extends Rating {

    /* JADX INFO: renamed from: g */
    private static final String f74216g = Util.m74051q0(1);

    /* JADX INFO: renamed from: h */
    private static final String f74217h = Util.m74051q0(2);

    /* JADX INFO: renamed from: i */
    public static final Bundleable.Creator f74218i = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.q3
        @Override // com.google.android.exoplayer2.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return ThumbRating.m68251d(bundle);
        }
    };

    /* JADX INFO: renamed from: d */
    private final boolean f74219d;

    /* JADX INFO: renamed from: f */
    private final boolean f74220f;

    public ThumbRating() {
        this.f74219d = false;
        this.f74220f = false;
    }

    public ThumbRating(boolean z2) {
        this.f74219d = true;
        this.f74220f = z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static ThumbRating m68251d(Bundle bundle) {
        Assertions.m73582a(bundle.getInt(Rating.f74079b, -1) == 3);
        return bundle.getBoolean(f74216g, false) ? new ThumbRating(bundle.getBoolean(f74217h, false)) : new ThumbRating();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ThumbRating)) {
            return false;
        }
        ThumbRating thumbRating = (ThumbRating) obj;
        return this.f74220f == thumbRating.f74220f && this.f74219d == thumbRating.f74219d;
    }

    public int hashCode() {
        return Objects.m79273b(Boolean.valueOf(this.f74219d), Boolean.valueOf(this.f74220f));
    }

    @Override // com.google.android.exoplayer2.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(Rating.f74079b, 3);
        bundle.putBoolean(f74216g, this.f74219d);
        bundle.putBoolean(f74217h, this.f74220f);
        return bundle;
    }
}
