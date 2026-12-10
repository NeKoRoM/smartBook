package com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p049wN;

import android.os.Build;
import android.view.View;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: loaded from: classes5.dex */
public class YFl {

    /* JADX INFO: renamed from: a */
    private static final int f62267a = Build.VERSION.SDK_INT;

    /* JADX INFO: renamed from: a */
    public static int m55653a(long j3, long j4) {
        return Math.min(Math.max(0, j4 > 0 ? (int) (((j3 * 1.0d) / j4) * 100.0d) : 0), 100);
    }

    /* JADX INFO: renamed from: b */
    public static String m55654b(long j3) {
        StringBuilder sb = new StringBuilder();
        long j4 = j3 / ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
        long j5 = ((j3 % 3600000) % ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) / 1000;
        if (j4 >= 10) {
            sb.append(j4);
        } else if (j4 > 0) {
            sb.append(0);
            sb.append(j4);
        } else {
            sb.append(0);
            sb.append(0);
        }
        sb.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
        if (j5 >= 10) {
            sb.append(j5);
        } else if (j5 > 0) {
            sb.append(0);
            sb.append(j5);
        } else {
            sb.append(0);
            sb.append(0);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    public static void m55655c(View view, boolean z2) {
        if (view == null) {
            return;
        }
        if (z2) {
            view.setSystemUiVisibility(0);
            return;
        }
        int i3 = f62267a;
        if (i3 >= 19) {
            view.setSystemUiVisibility(3846);
        } else if (i3 >= 16) {
            view.setSystemUiVisibility(5);
        } else {
            view.setSystemUiVisibility(1);
        }
    }
}
