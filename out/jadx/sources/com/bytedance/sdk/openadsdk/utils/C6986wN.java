package com.bytedance.sdk.openadsdk.utils;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import com.applovin.sdk.AppLovinEventTypes;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.wN */
/* JADX INFO: loaded from: classes12.dex */
public class C6986wN {

    /* JADX INFO: renamed from: Sg */
    static float f67577Sg = 0.0f;
    static int YFl = -1;

    /* JADX INFO: renamed from: tN */
    private static long f67578tN;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.wN$YFl */
    public static class YFl {

        /* JADX INFO: renamed from: Sg */
        public final float f67579Sg;
        public final int YFl;

        public YFl(int i3, float f3) {
            this.YFl = i3;
            this.f67579Sg = f3;
        }
    }

    @NonNull
    public static YFl YFl() {
        if (f67578tN == 0 || SystemClock.elapsedRealtime() - f67578tN > ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) {
            Intent intentRegisterReceiver = C6707lG.YFl().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            Log.d("BatteryDataWatcher", "obtainCurrentState: registerReceiver result is ".concat(String.valueOf(intentRegisterReceiver)));
            if (intentRegisterReceiver != null) {
                YFl(intentRegisterReceiver);
                f67578tN = SystemClock.elapsedRealtime();
            }
        }
        return new YFl(YFl, f67577Sg);
    }

    private static void YFl(Intent intent) {
        if (intent.getIntExtra("status", -1) == 2) {
            YFl = 1;
        } else {
            YFl = 0;
        }
        f67577Sg = (intent.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1) * 100) / intent.getIntExtra("scale", -1);
    }
}
