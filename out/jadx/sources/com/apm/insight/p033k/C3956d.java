package com.apm.insight.p033k;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import com.apm.insight.C3944i;
import com.apm.insight.CrashType;
import com.apm.insight.Npth;
import com.apm.insight.p030h.C3942b;
import com.apm.insight.p034l.C3966a;
import com.apm.insight.p034l.C3973h;
import com.apm.insight.p034l.C3979n;
import com.apm.insight.p034l.C3981p;
import com.apm.insight.p034l.C3982q;
import com.apm.insight.runtime.C3999a;
import com.apm.insight.runtime.C4026p;
import com.apm.insight.runtime.C4028r;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.apm.insight.k.d */
/* JADX INFO: loaded from: classes4.dex */
public class C3956d {

    /* JADX INFO: renamed from: a */
    @SuppressLint({"StaticFieldLeak"})
    private static volatile C3956d f52186a;

    /* JADX INFO: renamed from: b */
    private volatile Context f52187b;

    private C3956d(@NonNull Context context) {
        this.f52187b = context;
    }

    /* JADX INFO: renamed from: a */
    public static C3956d m44824a() {
        if (f52186a == null) {
            f52186a = new C3956d(C3944i.m44756g());
        }
        return f52186a;
    }

    /* JADX INFO: renamed from: a */
    public void m44825a(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0) {
            return;
        }
        try {
            String strM44853f = C3957e.m44853f();
            File file = new File(C3979n.m45001a(this.f52187b), C3979n.m45013c());
            C3973h.m44937a(file, file.getName(), strM44853f, jSONObject, C3957e.m44845b());
            if (C3957e.m44831a(strM44853f, jSONObject.toString()).m44888a()) {
                C3973h.m44949a(file);
            }
        } catch (Throwable th) {
            C3981p.m45048b(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m44826a(JSONObject jSONObject, long j3, boolean z2) {
        File[] fileArr;
        if (jSONObject == null || jSONObject.length() <= 0) {
            return;
        }
        try {
            String strM44848c = C3957e.m44848c();
            int i3 = 0;
            File file = new File(C3979n.m45001a(this.f52187b), C3944i.m44737a(j3, CrashType.ANR, false, false));
            C3973h.m44937a(file, file.getName(), strM44848c, jSONObject, C3957e.m44845b());
            if (z2 && !Npth.isStopUpload()) {
                jSONObject.put("upload_scene", DevicePublicKeyStringDef.DIRECT);
                jSONObject.put("crash_uuid", file.getName());
                C3982q.m45052a(jSONObject);
                if (C3999a.m45222j()) {
                    HashMap<String, C4028r.a> mapM45424a = C4028r.m45424a(j3, "anr_trace");
                    fileArr = new File[mapM45424a.size() + 2];
                    for (Map.Entry<String, C4028r.a> entry : mapM45424a.entrySet()) {
                        if (!entry.getKey().equals(C3966a.m44902c(this.f52187b))) {
                            fileArr[i3] = C3979n.m45002a(this.f52187b, entry.getValue().f52424b);
                            i3++;
                        }
                    }
                } else {
                    fileArr = new File[2];
                }
                fileArr[fileArr.length - 1] = C3979n.m45002a(this.f52187b, C3944i.m44755f());
                fileArr[fileArr.length - 2] = C4028r.m45423a(j3);
                if (C3957e.m44833a(strM44848c, jSONObject.toString(), fileArr).m44888a()) {
                    C3973h.m44949a(file);
                    if (Npth.hasCrash()) {
                        return;
                    }
                    C3973h.m44949a(C3979n.m45017e(C3944i.m44756g()));
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m44827a(long j3, JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() > 0) {
            try {
                String strM44848c = C3957e.m44848c();
                File file = new File(C3979n.m45001a(this.f52187b), C3979n.m45005a(C3944i.m44753e()));
                C3973h.m44937a(file, file.getName(), strM44848c, jSONObject, C3957e.m44837a());
                jSONObject.put("upload_scene", DevicePublicKeyStringDef.DIRECT);
                C3982q.m45052a(jSONObject);
                if (!C3957e.m44842b(strM44848c, jSONObject.toString()).m44888a()) {
                    return false;
                }
                C3973h.m44949a(file);
                return true;
            } catch (Throwable th) {
                C3981p.m45048b(th);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public boolean m44828a(JSONObject jSONObject, File file, File file2) {
        try {
            String strM44854g = C3957e.m44854g();
            C3982q.m45052a(jSONObject);
            return C3957e.m44833a(strM44854g, jSONObject.toString(), file, file2, C4028r.m45423a(System.currentTimeMillis()), new File(C3942b.m44724a())).m44888a();
        } catch (Throwable th) {
            C3981p.m45048b(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m44829b(final JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        C4026p.m45415b().m45466a(new Runnable() { // from class: com.apm.insight.k.d.1
            @Override // java.lang.Runnable
            public void run() {
                String strM44848c = C3957e.m44848c();
                try {
                    jSONObject.put("upload_scene", DevicePublicKeyStringDef.DIRECT);
                } catch (JSONException e3) {
                    e3.printStackTrace();
                }
                C3957e.m44842b(strM44848c, jSONObject.toString());
            }
        });
    }
}
