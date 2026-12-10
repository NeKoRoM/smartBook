package com.google.android.exoplayer2;

import android.os.Bundle;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class Rating implements Bundleable {

    /* JADX INFO: renamed from: b */
    static final String f74079b = Util.m74051q0(0);

    /* JADX INFO: renamed from: c */
    public static final Bundleable.Creator f74080c = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.p1
        @Override // com.google.android.exoplayer2.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return Rating.m68035b(bundle);
        }
    };

    Rating() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static Rating m68035b(Bundle bundle) {
        int i3 = bundle.getInt(f74079b, -1);
        if (i3 == 0) {
            return (Rating) HeartRating.f73649i.fromBundle(bundle);
        }
        if (i3 == 1) {
            return (Rating) PercentageRating.f73981g.fromBundle(bundle);
        }
        if (i3 == 2) {
            return (Rating) StarRating.f74206i.fromBundle(bundle);
        }
        if (i3 == 3) {
            return (Rating) ThumbRating.f74218i.fromBundle(bundle);
        }
        throw new IllegalArgumentException("Unknown RatingType: " + i3);
    }
}
