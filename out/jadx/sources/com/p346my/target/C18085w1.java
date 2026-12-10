package com.p346my.target;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.p346my.target.common.MyTargetConfig;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.my.target.w1 */
/* JADX INFO: loaded from: classes11.dex */
public class C18085w1 extends AbstractC17987q1 {

    /* JADX INFO: renamed from: a */
    public Map f129391a;

    /* JADX INFO: renamed from: a */
    public static boolean m118130a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return !str.matches("^[0]+(-[0]+)+$");
    }

    /* JADX INFO: renamed from: a */
    public synchronized Map m118131a(MyTargetConfig myTargetConfig, Context context) {
        if (AbstractC17733c0.m116548a()) {
            AbstractC17864ja.m117087a("GoogleAIdDataProvider: You must not call collectData method from main thread");
            return new HashMap();
        }
        if (this.f129391a == null) {
            HashMap map = new HashMap();
            this.f129391a = map;
            m118133b(map, context);
        }
        return new HashMap(this.f129391a);
    }

    /* JADX INFO: renamed from: a */
    public final void m118132a(Map map, Context context) {
        ContentResolver contentResolver = context.getContentResolver();
        if (contentResolver == null) {
            return;
        }
        String string = Settings.Secure.getString(contentResolver, "android_id");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        map.put("android_id", string);
    }

    /* JADX INFO: renamed from: b */
    public final void m118133b(Map map, Context context) {
        AbstractC17864ja.m117087a("GoogleAIdDataProvider: Send google AId");
        String id = null;
        try {
            id = AdvertisingIdClient.getAdvertisingIdInfo(context).getId();
            AbstractC17864ja.m117087a("GoogleAIdDataProvider: Google AId - " + id);
            boolean zIsLimitAdTrackingEnabled = AdvertisingIdClient.getAdvertisingIdInfo(context).isLimitAdTrackingEnabled();
            int i3 = !zIsLimitAdTrackingEnabled ? 1 : 0;
            AbstractC17864ja.m117087a("GoogleAIdDataProvider: Ad tracking enabled - " + zIsLimitAdTrackingEnabled);
            map.put("advertising_id", id);
            map.put("advertising_tracking_enabled", i3 + "");
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("GoogleAIdDataProvider: Failed to send google AId - " + th.getMessage());
        }
        if (m118130a(id)) {
            return;
        }
        m118132a(map, context);
    }
}
