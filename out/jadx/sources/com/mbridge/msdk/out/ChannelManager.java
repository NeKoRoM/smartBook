package com.mbridge.msdk.out;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.same.net.C16418Aa;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes11.dex */
public class ChannelManager {
    public static void setChannel(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            C16418Aa c16418Aa = new C16418Aa();
            Method declaredMethod = C16418Aa.class.getDeclaredMethod(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, String.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(c16418Aa, str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
