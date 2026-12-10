package androidx.media3.common;

import android.os.Bundle;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.google.common.base.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class HeartRating extends Rating {

    /* JADX INFO: renamed from: g */
    private static final String f39010g = Util.m33029t0(1);

    /* JADX INFO: renamed from: h */
    private static final String f39011h = Util.m33029t0(2);

    /* JADX INFO: renamed from: i */
    public static final Bundleable.Creator f39012i = new Bundleable.Creator() { // from class: androidx.media3.common.l
        @Override // androidx.media3.common.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return HeartRating.m31923d(bundle);
        }
    };

    /* JADX INFO: renamed from: d */
    private final boolean f39013d;

    /* JADX INFO: renamed from: f */
    private final boolean f39014f;

    public HeartRating() {
        this.f39013d = false;
        this.f39014f = false;
    }

    public HeartRating(boolean z2) {
        this.f39013d = true;
        this.f39014f = z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static HeartRating m31923d(Bundle bundle) {
        Assertions.m32640a(bundle.getInt(Rating.f39330b, -1) == 0);
        return bundle.getBoolean(f39010g, false) ? new HeartRating(bundle.getBoolean(f39011h, false)) : new HeartRating();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof HeartRating)) {
            return false;
        }
        HeartRating heartRating = (HeartRating) obj;
        return this.f39014f == heartRating.f39014f && this.f39013d == heartRating.f39013d;
    }

    public int hashCode() {
        return Objects.m79273b(Boolean.valueOf(this.f39013d), Boolean.valueOf(this.f39014f));
    }

    @Override // androidx.media3.common.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(Rating.f39330b, 0);
        bundle.putBoolean(f39010g, this.f39013d);
        bundle.putBoolean(f39011h, this.f39014f);
        return bundle;
    }
}
