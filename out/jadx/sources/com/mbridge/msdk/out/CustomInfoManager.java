package com.mbridge.msdk.out;

import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16528z;
import com.mbridge.msdk.system.NoProGuard;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes12.dex */
public class CustomInfoManager implements NoProGuard {
    private static CustomInfoManager INSTANCE = null;
    private static String TAG = "CustomInfoManager";
    public static final int TYPE_BID = 6;
    public static final int TYPE_BIDLOAD = 7;
    public static final int TYPE_LOAD = 8;
    private ConcurrentHashMap<String, String> infoMap = new ConcurrentHashMap<>();

    private CustomInfoManager() {
    }

    public static synchronized CustomInfoManager getInstance() {
        try {
            if (INSTANCE == null) {
                synchronized (CustomInfoManager.class) {
                    try {
                        if (INSTANCE == null) {
                            INSTANCE = new CustomInfoManager();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return INSTANCE;
    }

    public String getCustomInfoByType(String str, int i3) {
        return TextUtils.isEmpty(str) ? "" : getCustomInfoByUnitId(str, i3);
    }

    public String getCustomInfoByUnitId(String str, int i3) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (i3 == 6) {
            return this.infoMap.get(str + "_bid");
        }
        if (i3 != 7) {
            return i3 != 8 ? "" : this.infoMap.get(str);
        }
        return this.infoMap.get(str + "_bidload");
    }

    public String getCustomInfoByUnitId(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return "";
        }
        try {
            Uri uri = Uri.parse(str2);
            if (uri != null) {
                String host = uri.getHost();
                String path = uri.getPath();
                if (!TextUtils.isEmpty(host) && host.contains(CampaignEx.JSON_KEY_HB) && !TextUtils.isEmpty(path) && path.contains("bid")) {
                    return getCustomInfoByUnitId(str, 6);
                }
                if (!TextUtils.isEmpty(host) && host.contains(CampaignEx.JSON_KEY_HB) && !TextUtils.isEmpty(path) && path.contains("load")) {
                    return getCustomInfoByUnitId(str, 7);
                }
                if (!TextUtils.isEmpty(path) && path.contains("v3")) {
                    return getCustomInfoByUnitId(str, 8);
                }
            }
        } catch (Throwable th) {
            C16489af.m112968b(TAG, "Exception", th);
        }
        return "";
    }

    public void setCustomInfo(String str, int i3, String str2) {
        if (TextUtils.isEmpty(str) || str2 == null) {
            return;
        }
        String strM113185b = C16528z.m113185b(str2);
        if (i3 == 6) {
            this.infoMap.put(str + "_bid", strM113185b);
            return;
        }
        if (i3 != 7) {
            if (i3 != 8) {
                return;
            }
            this.infoMap.put(str, strM113185b);
        } else {
            this.infoMap.put(str + "_bidload", strM113185b);
        }
    }
}
