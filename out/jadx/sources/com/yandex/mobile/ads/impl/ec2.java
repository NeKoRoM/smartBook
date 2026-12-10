package com.yandex.mobile.ads.impl;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.drm.WidevineUtil;
import com.monetization.ads.exo.drm.InterfaceC17575e;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public final class ec2 {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static Pair<Long, Long> m135756a(InterfaceC17575e interfaceC17575e) {
        long j3;
        Map<String, String> mapQueryKeyStatus = interfaceC17575e.queryKeyStatus();
        if (mapQueryKeyStatus == null) {
            return null;
        }
        long j4 = C16907C.TIME_UNSET;
        try {
            String str = mapQueryKeyStatus.get(WidevineUtil.PROPERTY_LICENSE_DURATION_REMAINING);
            j3 = str != null ? Long.parseLong(str) : -9223372036854775807L;
        } catch (NumberFormatException unused) {
        }
        Long lValueOf = Long.valueOf(j3);
        try {
            String str2 = mapQueryKeyStatus.get(WidevineUtil.PROPERTY_PLAYBACK_DURATION_REMAINING);
            if (str2 != null) {
                j4 = Long.parseLong(str2);
            }
        } catch (NumberFormatException unused2) {
        }
        return new Pair<>(lValueOf, Long.valueOf(j4));
    }
}
