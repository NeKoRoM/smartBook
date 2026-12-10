package com.bytedance.sdk.openadsdk.p185qO;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import androidx.core.app.NotificationCompat;
import com.json.C12918ad;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.qO.vc */
/* JADX INFO: loaded from: classes2.dex */
public class C6921vc {

    /* JADX INFO: renamed from: Sg */
    private WeakReference<qsH> f67358Sg;
    private Context YFl;

    /* JADX INFO: renamed from: tN */
    private Map<String, YFl> f67359tN = new HashMap();
    private SensorEventListener AlY = new SensorEventListener() { // from class: com.bytedance.sdk.openadsdk.qO.vc.1
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i3) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            qsH qshAlY;
            if (sensorEvent.sensor.getType() != 1 || (qshAlY = C6921vc.this.AlY()) == null) {
                return;
            }
            float[] fArr = sensorEvent.values;
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = fArr[2];
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("x", f3);
                jSONObject.put("y", f4);
                jSONObject.put("z", f5);
                qshAlY.YFl("accelerometer_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    };

    /* JADX INFO: renamed from: wN */
    private SensorEventListener f67361wN = new SensorEventListener() { // from class: com.bytedance.sdk.openadsdk.qO.vc.12
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i3) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            qsH qshAlY;
            if (sensorEvent.sensor.getType() != 4 || (qshAlY = C6921vc.this.AlY()) == null) {
                return;
            }
            float degrees = (float) Math.toDegrees(sensorEvent.values[0]);
            float degrees2 = (float) Math.toDegrees(sensorEvent.values[1]);
            float degrees3 = (float) Math.toDegrees(sensorEvent.values[2]);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("x", degrees);
                jSONObject.put("y", degrees2);
                jSONObject.put("z", degrees3);
                qshAlY.YFl("gyro_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    };

    /* JADX INFO: renamed from: vc */
    private SensorEventListener f67360vc = new SensorEventListener() { // from class: com.bytedance.sdk.openadsdk.qO.vc.23
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i3) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            qsH qshAlY;
            if (sensorEvent.sensor.getType() != 10 || (qshAlY = C6921vc.this.AlY()) == null) {
                return;
            }
            float[] fArr = sensorEvent.values;
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = fArr[2];
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("x", f3);
                jSONObject.put("y", f4);
                jSONObject.put("z", f5);
                qshAlY.YFl("accelerometer_grativityless_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    };
    private SensorEventListener DSW = new SensorEventListener() { // from class: com.bytedance.sdk.openadsdk.qO.vc.34
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i3) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (sensorEvent.sensor.getType() == 1) {
                float[] fArr = sensorEvent.values;
                float[] fArr2 = C6908nc.f67284Sg;
                System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            } else if (sensorEvent.sensor.getType() == 2) {
                float[] fArr3 = sensorEvent.values;
                float[] fArr4 = C6908nc.f67285tN;
                System.arraycopy(fArr3, 0, fArr4, 0, fArr4.length);
            }
            float[] fArr5 = C6908nc.AlY;
            SensorManager.getRotationMatrix(fArr5, null, C6908nc.f67284Sg, C6908nc.f67285tN);
            float[] fArr6 = C6908nc.f67286wN;
            SensorManager.getOrientation(fArr5, fArr6);
            qsH qshAlY = C6921vc.this.AlY();
            if (qshAlY == null) {
                return;
            }
            float f3 = fArr6[0];
            float f4 = fArr6[1];
            float f5 = fArr6[2];
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("alpha", f3);
                jSONObject.put("beta", f4);
                jSONObject.put("gamma", f5);
                qshAlY.YFl("rotation_vector_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    };

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.qO.vc$YFl */
    /* JADX INFO: loaded from: classes5.dex */
    interface YFl {
        JSONObject YFl(JSONObject jSONObject) throws Throwable;
    }

    public C6921vc(qsH qsh) {
        this.YFl = qsh.YFl();
        this.f67358Sg = new WeakReference<>(qsh);
        m59981tN();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public qsH AlY() {
        WeakReference<qsH> weakReference = this.f67358Sg;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* JADX INFO: renamed from: tN */
    private void m59981tN() {
        this.f67359tN.put("adInfo", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.45
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                if (qshAlY == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectM59964qO = qshAlY.m59964qO();
                if (jSONObjectM59964qO != null) {
                    jSONObjectM59964qO.put("code", 1);
                    return jSONObjectM59964qO;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", -1);
                return jSONObject3;
            }
        });
        this.f67359tN.put("appInfo", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.56
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", 1);
                jSONObject2.put("appName", "playable_sdk");
                jSONObject2.put("playableSdkEdition", "6.6.0");
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = C6921vc.this.YFl().iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject2.put("supportList", jSONArray);
                qsH qshAlY = C6921vc.this.AlY();
                if (qshAlY != null) {
                    jSONObject2.put("deviceId", qshAlY.DSW());
                    jSONObject2.put("netType", qshAlY.rkt());
                    jSONObject2.put("innerAppName", qshAlY.AlY());
                    jSONObject2.put("appName", qshAlY.m59976wN());
                    jSONObject2.put(C14170v8.i.f104237W, qshAlY.m59971vc());
                    Map<String, String> mapM59947Sg = qshAlY.m59947Sg();
                    for (String str : mapM59947Sg.keySet()) {
                        jSONObject2.put(str, mapM59947Sg.get(str));
                    }
                }
                return jSONObject2;
            }
        });
        this.f67359tN.put("playableSDKInfo", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.61
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", 1);
                jSONObject2.put("appName", "playable_sdk");
                jSONObject2.put("playableSdkEdition", "6.6.0");
                jSONObject2.put(C12918ad.f95495y, "android");
                return jSONObject2;
            }
        });
        this.f67359tN.put("subscribe_app_ad", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.62
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                com.bytedance.sdk.openadsdk.p185qO.YFl yFlM59984wN = C6921vc.this.m59984wN();
                JSONObject jSONObject2 = new JSONObject();
                if (yFlM59984wN == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put("download_app_ad", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.63
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                com.bytedance.sdk.openadsdk.p185qO.YFl yFlM59984wN = C6921vc.this.m59984wN();
                JSONObject jSONObject2 = new JSONObject();
                if (yFlM59984wN == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put(C14170v8.h.f104190o, new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.2
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                if (qshAlY == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", 1);
                jSONObject3.put("viewStatus", qshAlY.NjR());
                return jSONObject3;
            }
        });
        this.f67359tN.put("getVolume", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.3
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                if (qshAlY == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", 1);
                jSONObject3.put("endcard_mute", qshAlY.qsH());
                return jSONObject3;
            }
        });
        this.f67359tN.put("getScreenSize", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.4
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                if (qshAlY == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectWwa = qshAlY.Wwa();
                jSONObjectWwa.put("code", 1);
                return jSONObjectWwa;
            }
        });
        this.f67359tN.put("start_accelerometer_observer", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.5
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int iOptInt = 2;
                if (jSONObject != null) {
                    try {
                        iOptInt = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        DSW.YFl("PlayableJsBridge", "invoke start_accelerometer_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                C6908nc.YFl(C6921vc.this.YFl, C6921vc.this.AlY, iOptInt);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put("close_accelerometer_observer", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.6
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    C6908nc.YFl(C6921vc.this.YFl, C6921vc.this.AlY);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    DSW.YFl("PlayableJsBridge", "invoke close_accelerometer_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.f67359tN.put("start_gyro_observer", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.7
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int iOptInt = 2;
                if (jSONObject != null) {
                    try {
                        iOptInt = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        DSW.YFl("PlayableJsBridge", "invoke start_gyro_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                C6908nc.m59921Sg(C6921vc.this.YFl, C6921vc.this.f67361wN, iOptInt);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put("close_gyro_observer", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.8
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    C6908nc.YFl(C6921vc.this.YFl, C6921vc.this.f67361wN);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    DSW.YFl("PlayableJsBridge", "invoke close_gyro_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.f67359tN.put("start_accelerometer_grativityless_observer", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.9
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int iOptInt = 2;
                if (jSONObject != null) {
                    try {
                        iOptInt = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        DSW.YFl("PlayableJsBridge", "invoke start_accelerometer_grativityless_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                C6908nc.m59922tN(C6921vc.this.YFl, C6921vc.this.f67360vc, iOptInt);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put("close_accelerometer_grativityless_observer", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.10
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    C6908nc.YFl(C6921vc.this.YFl, C6921vc.this.f67360vc);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    DSW.YFl("PlayableJsBridge", "invoke close_accelerometer_grativityless_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.f67359tN.put("start_rotation_vector_observer", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.11
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int iOptInt = 2;
                if (jSONObject != null) {
                    try {
                        iOptInt = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        DSW.YFl("PlayableJsBridge", "invoke start_rotation_vector_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                C6908nc.AlY(C6921vc.this.YFl, C6921vc.this.DSW, iOptInt);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put("close_rotation_vector_observer", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.13
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    C6908nc.YFl(C6921vc.this.YFl, C6921vc.this.DSW);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    DSW.YFl("PlayableJsBridge", "invoke close_rotation_vector_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.f67359tN.put("device_shake", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.14
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    C6908nc.YFl(C6921vc.this.YFl, 300L);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    DSW.YFl("PlayableJsBridge", "invoke device_shake error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.f67359tN.put("device_shake_short", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.15
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    C6908nc.YFl(C6921vc.this.YFl, 150L);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    DSW.YFl("PlayableJsBridge", "invoke device_shake error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.f67359tN.put("playable_style", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.16
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                JSONObject jSONObject2 = new JSONObject();
                if (qshAlY == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectM59968tN = qshAlY.m59968tN();
                jSONObjectM59968tN.put("code", 1);
                return jSONObjectM59968tN;
            }
        });
        this.f67359tN.put("sendReward", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.17
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                JSONObject jSONObject2 = new JSONObject();
                if (qshAlY == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                qshAlY.wXo();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put("webview_time_track", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.18
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                return new JSONObject();
            }
        });
        this.f67359tN.put("playable_event", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.19
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                JSONObject jSONObject2 = new JSONObject();
                if (qshAlY == null || jSONObject == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                qshAlY.m59950Sg(jSONObject.optString(NotificationCompat.CATEGORY_EVENT, null), jSONObject.optJSONObject("params"));
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put("reportAd", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.20
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                JSONObject jSONObject2 = new JSONObject();
                if (qshAlY == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put(CampaignEx.JSON_NATIVE_VIDEO_CLOSE, new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.21
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                JSONObject jSONObject2 = new JSONObject();
                if (qshAlY == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put("openAdLandPageLinks", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.22
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                JSONObject jSONObject2 = new JSONObject();
                if (qshAlY == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put("get_viewport", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.24
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                JSONObject jSONObject2 = new JSONObject();
                if (qshAlY == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectAIu = qshAlY.aIu();
                jSONObjectAIu.put("code", 1);
                return jSONObjectAIu;
            }
        });
        this.f67359tN.put("jssdk_load_finish", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.25
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                JSONObject jSONObject2 = new JSONObject();
                if (qshAlY == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                qshAlY.m59956hQ();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put("playable_material_render_result", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.26
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                JSONObject jSONObject2 = new JSONObject();
                if (qshAlY == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                qshAlY.NjR(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put("detect_change_playable_click", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.27
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                JSONObject jSONObject2 = new JSONObject();
                if (qshAlY == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectM59961nc = qshAlY.m59961nc();
                jSONObjectM59961nc.put("code", 1);
                return jSONObjectM59961nc;
            }
        });
        this.f67359tN.put("check_camera_permission", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.28
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                JSONObject jSONObject2 = new JSONObject();
                if (qshAlY == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectM59939GA = qshAlY.m59939GA();
                jSONObjectM59939GA.put("code", 1);
                return jSONObjectM59939GA;
            }
        });
        this.f67359tN.put("check_external_storage", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.29
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                JSONObject jSONObject2 = new JSONObject();
                if (qshAlY == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectPDU = qshAlY.pDU();
                if (jSONObjectPDU.isNull("result")) {
                    jSONObjectPDU.put("code", -1);
                } else {
                    jSONObjectPDU.put("code", 1);
                }
                return jSONObjectPDU;
            }
        });
        this.f67359tN.put("playable_open_camera", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.30
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                JSONObject jSONObject2 = new JSONObject();
                if (qshAlY == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put("playable_pick_photo", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.31
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                JSONObject jSONObject2 = new JSONObject();
                if (qshAlY == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put("playable_download_media_in_photos", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.32
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                JSONObject jSONObject2 = new JSONObject();
                if (qshAlY == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                qshAlY.YFl(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put("playable_preventTouchEvent", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.33
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                JSONObject jSONObject2 = new JSONObject();
                if (qshAlY == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                qshAlY.m59951Sg(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put("playable_settings_info", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.35
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                JSONObject jSONObject2 = new JSONObject();
                if (qshAlY == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectM59938EH = qshAlY.m59938EH();
                jSONObjectM59938EH.put("code", 1);
                return jSONObjectM59938EH;
            }
        });
        this.f67359tN.put("playable_load_main_scene", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.36
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                JSONObject jSONObject2 = new JSONObject();
                if (qshAlY == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                qshAlY.m59942Ne();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put("playable_enter_section", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.37
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                JSONObject jSONObject2 = new JSONObject();
                if (qshAlY == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                qshAlY.AlY(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put("playable_end", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.38
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                JSONObject jSONObject2 = new JSONObject();
                if (qshAlY == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                qshAlY.VOe();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put("playable_finish_play_playable", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.39
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                JSONObject jSONObject2 = new JSONObject();
                if (qshAlY == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                qshAlY.m59953bZ();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put("playable_transfrom_module_show", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.40
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                JSONObject jSONObject2 = new JSONObject();
                if (qshAlY == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                qshAlY.UZM();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put("playable_transfrom_module_change_color", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.41
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                JSONObject jSONObject2 = new JSONObject();
                if (qshAlY == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                qshAlY.m59952YI();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put("playable_set_scroll_rect", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.42
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                JSONObject jSONObject2 = new JSONObject();
                if (qshAlY == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put("playable_click_area", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.43
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                JSONObject jSONObject2 = new JSONObject();
                if (qshAlY == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                qshAlY.m59977wN(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put("playable_real_play_start", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.44
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                JSONObject jSONObject2 = new JSONObject();
                if (qshAlY == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put("playable_material_first_frame_show", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.46
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                JSONObject jSONObject2 = new JSONObject();
                if (qshAlY == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                qshAlY.m59941Ga();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put("playable_stuck_check_pong", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.47
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                JSONObject jSONObject2 = new JSONObject();
                if (qshAlY == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                qshAlY.dXO();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put("playable_material_adnormal_mask", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.48
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                JSONObject jSONObject2 = new JSONObject();
                if (qshAlY == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                qshAlY.m59972vc(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put("playable_long_press_panel", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.49
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                JSONObject jSONObject2 = new JSONObject();
                if (qshAlY == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put("playable_alpha_player_play", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.50
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                JSONObject jSONObject2 = new JSONObject();
                if (qshAlY == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put("playable_transfrom_module_highlight", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.51
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                JSONObject jSONObject2 = new JSONObject();
                if (qshAlY == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put("playable_send_click_event", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.52
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                JSONObject jSONObject2 = new JSONObject();
                if (qshAlY == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put("playable_query_media_permission_declare", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.53
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                JSONObject jSONObject2 = new JSONObject();
                if (qshAlY == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectDSW = qshAlY.DSW(jSONObject);
                jSONObjectDSW.put("code", 1);
                return jSONObjectDSW;
            }
        });
        this.f67359tN.put("playable_query_media_permission_enable", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.54
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                qsH qshAlY = C6921vc.this.AlY();
                JSONObject jSONObject2 = new JSONObject();
                if (qshAlY == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectQsH = qshAlY.qsH(jSONObject);
                jSONObjectQsH.put("code", 1);
                return jSONObjectQsH;
            }
        });
        this.f67359tN.put("playable_apply_media_permission", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.55
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                com.bytedance.sdk.openadsdk.p185qO.YFl yFlM59984wN = C6921vc.this.m59984wN();
                JSONObject jSONObject2 = new JSONObject();
                if (yFlM59984wN == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put("playable_start_kws", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.57
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                com.bytedance.sdk.openadsdk.p185qO.YFl yFlM59984wN = C6921vc.this.m59984wN();
                JSONObject jSONObject2 = new JSONObject();
                if (yFlM59984wN == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put("playable_close_kws", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.58
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                com.bytedance.sdk.openadsdk.p185qO.YFl yFlM59984wN = C6921vc.this.m59984wN();
                JSONObject jSONObject2 = new JSONObject();
                if (yFlM59984wN == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put("playable_video_preload_task_add", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.59
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                com.bytedance.sdk.openadsdk.p185qO.YFl yFlM59984wN = C6921vc.this.m59984wN();
                JSONObject jSONObject2 = new JSONObject();
                if (yFlM59984wN == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f67359tN.put("playable_video_preload_task_cancel", new YFl() { // from class: com.bytedance.sdk.openadsdk.qO.vc.60
            @Override // com.bytedance.sdk.openadsdk.p185qO.C6921vc.YFl
            public JSONObject YFl(JSONObject jSONObject) throws Throwable {
                com.bytedance.sdk.openadsdk.p185qO.YFl yFlM59984wN = C6921vc.this.m59984wN();
                JSONObject jSONObject2 = new JSONObject();
                if (yFlM59984wN == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: wN */
    public com.bytedance.sdk.openadsdk.p185qO.YFl m59984wN() {
        qsH qshAlY = AlY();
        if (qshAlY == null) {
            return null;
        }
        return qshAlY.m59957lG();
    }

    public Set<String> YFl() {
        return this.f67359tN.keySet();
    }

    public JSONObject YFl(String str, JSONObject jSONObject) {
        try {
            YFl yFl = this.f67359tN.get(str);
            if (yFl != null) {
                return yFl.YFl(jSONObject);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", -1);
            return jSONObject2;
        } catch (Throwable th) {
            DSW.YFl("PlayableJsBridge", "invoke error", th);
            return null;
        }
    }
}
