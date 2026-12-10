package com.google.android.play.core.review.model;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class zza {

    /* JADX INFO: renamed from: a */
    private static final Map f85705a;

    /* JADX INFO: renamed from: b */
    private static final Map f85706b;

    static {
        HashMap map = new HashMap();
        f85705a = map;
        HashMap map2 = new HashMap();
        f85706b = map2;
        map.put(-1, "The Play Store app is either not installed or not the official version.");
        map.put(-2, "Call first requestReviewFlow to get the ReviewInfo.");
        map.put(-100, "Retry with an exponential backoff. Consider filing a bug if fails consistently.");
        map2.put(-1, "PLAY_STORE_NOT_FOUND");
        map2.put(-2, "INVALID_REQUEST");
        map2.put(-100, "INTERNAL_ERROR");
    }

    /* JADX INFO: renamed from: a */
    public static String m79065a(int i3) {
        Map map = f85705a;
        Integer numValueOf = Integer.valueOf(i3);
        if (!map.containsKey(numValueOf)) {
            return "";
        }
        return ((String) map.get(numValueOf)) + " (https://developer.android.com/reference/com/google/android/play/core/review/model/ReviewErrorCode.html#" + ((String) f85706b.get(numValueOf)) + ")";
    }
}
