package com.json;

import android.util.Base64;
import com.json.mediationsdk.logger.IronLog;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.ironsource.zc */
/* JADX INFO: loaded from: classes14.dex */
public class C14322zc {
    /* JADX INFO: renamed from: a */
    public static String m99140a(String str) {
        try {
            return new String(Base64.decode(str, 0), C16907C.UTF8_NAME);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    static String m99141b(String str) {
        return Base64.encodeToString(str.getBytes(), 10);
    }
}
