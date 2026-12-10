package androidx.media3.exoplayer.drm;

import android.util.Pair;
import androidx.media3.common.util.UnstableApi;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
@UnstableApi
public final class WidevineUtil {
    /* JADX INFO: renamed from: a */
    private static long m35031a(Map map, String str) {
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

    /* JADX INFO: renamed from: b */
    public static Pair m35032b(DrmSession drmSession) {
        Map mapQueryKeyStatus = drmSession.queryKeyStatus();
        if (mapQueryKeyStatus == null) {
            return null;
        }
        return new Pair(Long.valueOf(m35031a(mapQueryKeyStatus, com.mbridge.msdk.playercommon.exoplayer2.drm.WidevineUtil.PROPERTY_LICENSE_DURATION_REMAINING)), Long.valueOf(m35031a(mapQueryKeyStatus, com.mbridge.msdk.playercommon.exoplayer2.drm.WidevineUtil.PROPERTY_PLAYBACK_DURATION_REMAINING)));
    }
}
