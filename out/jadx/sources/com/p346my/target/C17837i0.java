package com.p346my.target;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.sdk.AppLovinEventTypes;
import com.p346my.target.common.MyTargetConfig;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.my.target.i0 */
/* JADX INFO: loaded from: classes5.dex */
public class C17837i0 extends AbstractC17987q1 {
    /* JADX INFO: renamed from: a */
    public synchronized Map m116954a(MyTargetConfig myTargetConfig, Context context) {
        try {
            HashMap map = new HashMap();
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver == null) {
                return map;
            }
            int intExtra = intentRegisterReceiver.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1);
            int intExtra2 = intentRegisterReceiver.getIntExtra("scale", -1);
            int intExtra3 = intentRegisterReceiver.getIntExtra("status", 1);
            if (intExtra >= 0 && intExtra2 > 0) {
                map.put("bl", String.valueOf((intExtra * 100) / intExtra2));
            }
            map.put("bs", String.valueOf(intExtra3));
            return map;
        } catch (Throwable th) {
            throw th;
        }
    }
}
