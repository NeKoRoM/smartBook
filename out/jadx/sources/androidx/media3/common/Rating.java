package androidx.media3.common;

import android.os.Bundle;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes14.dex */
public abstract class Rating implements Bundleable {

    /* JADX INFO: renamed from: b */
    static final String f39330b = Util.m33029t0(0);

    /* JADX INFO: renamed from: c */
    public static final Bundleable.Creator f39331c = new Bundleable.Creator() { // from class: androidx.media3.common.e0
        @Override // androidx.media3.common.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return Rating.m32168b(bundle);
        }
    };

    Rating() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static Rating m32168b(Bundle bundle) {
        int i3 = bundle.getInt(f39330b, -1);
        if (i3 == 0) {
            return (Rating) HeartRating.f39012i.fromBundle(bundle);
        }
        if (i3 == 1) {
            return (Rating) PercentageRating.f39285g.fromBundle(bundle);
        }
        if (i3 == 2) {
            return (Rating) StarRating.f39446i.fromBundle(bundle);
        }
        if (i3 == 3) {
            return (Rating) ThumbRating.f39461i.fromBundle(bundle);
        }
        throw new IllegalArgumentException("Unknown RatingType: " + i3);
    }
}
