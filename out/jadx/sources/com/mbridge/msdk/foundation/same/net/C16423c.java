package com.mbridge.msdk.foundation.same.net;

import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.C16384h;
import com.mbridge.msdk.foundation.same.net.p261a.C16420a;
import com.mbridge.msdk.foundation.same.net.p265e.C16430c;
import com.mbridge.msdk.foundation.same.report.p267a.C16444b;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.p229c.C16181h;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.net.c */
/* JADX INFO: loaded from: classes6.dex */
public class C16423c<T> implements InterfaceC16421b<T> {
    private long startTime;
    public int adType = 0;
    public String placementId = "";
    public String unitId = "";
    private C16444b mRequestTime = null;

    public void calcRequestTime(long j3) {
        C16444b c16444b = new C16444b(new C16384h());
        this.mRequestTime = c16444b;
        c16444b.m112631b(this.unitId);
        this.mRequestTime.m112630b(1);
        this.mRequestTime.m112629a((j3 - this.startTime) + "");
    }

    public void onCancel() {
    }

    @Override // com.mbridge.msdk.foundation.same.net.InterfaceC16421b
    public void onError(C16420a c16420a) {
    }

    public void onFinish() {
    }

    public void onNetworking() {
    }

    public void onPreExecute() {
        this.startTime = System.currentTimeMillis();
    }

    public void onProgressChange(long j3, long j4) {
    }

    public void onRetry() {
    }

    @Override // com.mbridge.msdk.foundation.same.net.InterfaceC16421b
    public void onSuccess(C16425d<T> c16425d) {
        try {
            String str = C16315c.m112030m().m111997k() + "_" + this.placementId + "_" + this.unitId + "_" + this.adType;
            C16181h.m111482a();
            C16489af.m112967b("Listener", c16425d.f123207c + " " + str);
            T t2 = c16425d.f123207c;
            if (t2 instanceof JSONObject) {
                C16430c.m112581a().m112585a(str, ((JSONObject) t2).optInt("status"), ((JSONObject) c16425d.f123207c).toString(), System.currentTimeMillis());
            }
            if (c16425d.f123207c instanceof String) {
                C16430c.m112581a().m112585a(str, new JSONObject((String) c16425d.f123207c).optInt("status"), (String) c16425d.f123207c, System.currentTimeMillis());
            }
        } catch (Exception e3) {
            C16489af.m112967b("Listener", e3.getMessage());
        }
    }

    public void saveHbState(int i3) {
        C16444b c16444b = this.mRequestTime;
        if (c16444b != null) {
            c16444b.m112632c(i3);
        }
    }

    public void saveRequestTime(int i3) {
        C16444b c16444b = this.mRequestTime;
        if (c16444b != null) {
            c16444b.m112628a(i3);
            this.mRequestTime.m112627a();
        }
    }

    public void setAdType(int i3) {
        this.adType = i3;
    }

    public void setPlacementId(String str) {
        this.placementId = str;
    }

    public void setUnitId(String str) {
        this.unitId = str;
    }
}
