package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.text.TextUtils;
import com.json.C13977r8;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;

/* JADX INFO: renamed from: com.bytedance.sdk.component.utils.EH */
/* JADX INFO: loaded from: classes13.dex */
public class C6122EH {
    public static boolean AlY(Context context) {
        return m57470tN(context) == 4;
    }

    public static String DSW(Context context) {
        int iM57470tN = m57470tN(context);
        if (iM57470tN == 2) {
            return "2g";
        }
        if (iM57470tN == 3) {
            return C13977r8.f102825a;
        }
        if (iM57470tN == 4) {
            return C13977r8.f102826b;
        }
        if (iM57470tN != 5) {
            return iM57470tN != 6 ? "mobile" : "5g";
        }
        return "4g";
    }

    /* JADX INFO: renamed from: Sg */
    public static int m57469Sg(Context context) {
        int iM57470tN = m57470tN(context);
        if (iM57470tN == 1) {
            return 0;
        }
        if (iM57470tN == 4) {
            return 1;
        }
        if (iM57470tN == 5) {
            return 4;
        }
        if (iM57470tN != 6) {
            return iM57470tN;
        }
        return 6;
    }

    public static boolean YFl(Context context) {
        return m57470tN(context) != 0;
    }

    public static boolean YFl(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("http://") || str.startsWith("https://");
    }

    public static boolean qsH(Context context) {
        if (context == null) {
            return false;
        }
        int iM57470tN = m57470tN(context);
        return iM57470tN == 2 || iM57470tN == 3 || iM57470tN == 4 || iM57470tN == 5 || iM57470tN == 6;
    }

    /* JADX INFO: renamed from: tN */
    public static int m57470tN(Context context) {
        return C6124Ne.YFl(context, ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
    }

    /* JADX INFO: renamed from: vc */
    public static boolean m57471vc(Context context) {
        return m57470tN(context) == 6;
    }

    /* JADX INFO: renamed from: wN */
    public static boolean m57472wN(Context context) {
        return m57470tN(context) == 5;
    }
}
