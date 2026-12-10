package com.applovin.impl;

import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.drm.WidevineUtil;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.bs */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC4225bs {
    /* JADX INFO: renamed from: a */
    private static long m46738a(Map map, String str) {
        if (map == null) {
            return C16907C.TIME_UNSET;
        }
        try {
            String str2 = (String) map.get(str);
            return str2 != null ? Long.parseLong(str2) : C16907C.TIME_UNSET;
        } catch (NumberFormatException unused) {
            return C16907C.TIME_UNSET;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Pair m46739a(InterfaceC5306y6 interfaceC5306y6) {
        Map mapMo52578d = interfaceC5306y6.mo52578d();
        if (mapMo52578d == null) {
            return null;
        }
        return new Pair(Long.valueOf(m46738a(mapMo52578d, WidevineUtil.PROPERTY_LICENSE_DURATION_REMAINING)), Long.valueOf(m46738a(mapMo52578d, WidevineUtil.PROPERTY_PLAYBACK_DURATION_REMAINING)));
    }
}
