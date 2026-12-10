package com.mbridge.msdk.shake;

import android.content.Context;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.text.TextUtils;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.tools.C16489af;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.shake.a */
/* JADX INFO: loaded from: classes10.dex */
public final class C17063a {

    /* JADX INFO: renamed from: a */
    private SensorManager f125462a;

    /* JADX INFO: renamed from: com.mbridge.msdk.shake.a$a */
    private static class a {

        /* JADX INFO: renamed from: a */
        static C17063a f125463a = new C17063a();
    }

    private C17063a() {
    }

    /* JADX INFO: renamed from: a */
    public static C17063a m114540a() {
        return a.f125463a;
    }

    /* JADX INFO: renamed from: a */
    public final void m114541a(SensorEventListener sensorEventListener) {
        Context contextM111984c = C16315c.m112030m().m111984c();
        if (contextM111984c != null) {
            try {
                if (this.f125462a == null) {
                    this.f125462a = (SensorManager) contextM111984c.getSystemService("sensor");
                }
                this.f125462a.registerListener(sensorEventListener, this.f125462a.getDefaultSensor(1), 2);
            } catch (Exception e3) {
                e3.printStackTrace();
                String message = e3.getMessage();
                try {
                    if (TextUtils.isEmpty(message)) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(C14170v8.h.f104159W, "2000106");
                    if (!TextUtils.isEmpty(C16393a.f123074V)) {
                        jSONObject.put(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, C16393a.f123074V);
                    }
                    if (!TextUtils.isEmpty(C16393a.f123083g)) {
                        jSONObject.put("c", C16393a.f123083g);
                    }
                    jSONObject.put("reason", message);
                    C16457d.m112733a().m112748a(jSONObject);
                } catch (Throwable th) {
                    C16489af.m112967b("NativeShakeManager", th.getMessage());
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m114542b(SensorEventListener sensorEventListener) {
        SensorManager sensorManager = this.f125462a;
        if (sensorManager != null) {
            try {
                sensorManager.unregisterListener(sensorEventListener);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }
}
