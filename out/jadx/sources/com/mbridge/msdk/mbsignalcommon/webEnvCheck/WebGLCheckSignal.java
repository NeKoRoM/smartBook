package com.mbridge.msdk.mbsignalcommon.webEnvCheck;

import com.mbridge.msdk.foundation.controller.C16315c;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class WebGLCheckSignal extends BaseWebGLCheckSignal {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ int f124117g = 0;

    public void webglState(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            C16315c.m112030m().m111985c(jSONObject.optInt("webgl"));
            C16315c.m112030m().m111979a(jSONObject);
        } catch (JSONException e3) {
            e3.printStackTrace();
        }
    }
}
