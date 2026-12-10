package com.mbridge.msdk.out;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.interstitial.c.a;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class MBInterstitialHandler {
    private a mController;
    private String unitId;

    public MBInterstitialHandler(Context context, Map<String, Object> map) {
        if (this.mController == null) {
            this.mController = new a();
        }
        if (map != null && map.containsKey(MBridgeConstans.PROPERTIES_UNIT_ID)) {
            String str = (String) map.get(MBridgeConstans.PROPERTIES_UNIT_ID);
            this.unitId = str;
            if (!TextUtils.isEmpty(str)) {
                String strM113065e = C16494ak.m113065e(str);
                if (!TextUtils.isEmpty(strM113065e)) {
                    C16494ak.m113050b(str, strM113065e);
                }
            }
        }
        this.mController.a(context, map);
        if (C16315c.m112030m().m111984c() != null || context == null) {
            return;
        }
        C16315c.m112030m().m111982b(context);
    }

    public String getCreativeIdWithUnitId() {
        a aVar = this.mController;
        return aVar != null ? aVar.c() : "";
    }

    public String getRequestId() {
        a aVar = this.mController;
        return aVar != null ? aVar.b() : "";
    }

    public void preload() {
        try {
            a aVar = this.mController;
            if (aVar != null) {
                aVar.a();
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public void setInterstitialListener(InterstitialListener interstitialListener) {
        try {
            a aVar = this.mController;
            if (aVar != null) {
                aVar.a(interstitialListener);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public void show() {
        try {
            this.mController.d();
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }
}
