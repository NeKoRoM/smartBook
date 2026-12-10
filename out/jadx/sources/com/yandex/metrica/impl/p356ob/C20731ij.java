package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ij */
/* JADX INFO: loaded from: classes13.dex */
public class C20731ij {
    /* JADX INFO: renamed from: a */
    private boolean m132283a(JSONObject jSONObject, String str, boolean z2) throws JSONException {
        Boolean boolValueOf = jSONObject.has(str) ? Boolean.valueOf(jSONObject.getJSONObject(str).getBoolean("enabled")) : null;
        Boolean boolValueOf2 = Boolean.valueOf(z2);
        if (boolValueOf == null) {
            boolValueOf = boolValueOf2;
        }
        return boolValueOf.booleanValue();
    }

    /* JADX INFO: renamed from: a */
    void m132284a(@NonNull C21082vj c21082vj, @NonNull C21166ym.a aVar) {
        C20782kg.i iVar = new C20782kg.i();
        try {
            Object jSONObject = new JSONObject();
            try {
                jSONObject = aVar.get("features");
            } catch (Throwable unused) {
            }
            JSONObject jSONObjectOptJSONObject = ((JSONObject) jSONObject).optJSONObject("list");
            if (jSONObjectOptJSONObject != null) {
                C21000si c21000si = new C21000si(new C21000si.a().m132971d(m132283a(jSONObjectOptJSONObject, "easy_collecting", iVar.f147956b)).m132972e(m132283a(jSONObjectOptJSONObject, "egress", iVar.f147979y)).m132980m(m132283a(jSONObjectOptJSONObject, "package_info", iVar.f147957c)).m132981n(m132283a(jSONObjectOptJSONObject, "permissions_collecting", iVar.f147958d)).m132973f(m132283a(jSONObjectOptJSONObject, "features_collecting", iVar.f147959e)).m132982o(m132283a(jSONObjectOptJSONObject, "sdk_list", iVar.f147965k)).m132974g(m132283a(jSONObjectOptJSONObject, "google_aid", iVar.f147960f)).m132984q(m132283a(jSONObjectOptJSONObject, "throttling", iVar.f147974t)).m132990w(m132283a(jSONObjectOptJSONObject, "wifi_around", iVar.f147961g)).m132991x(m132283a(jSONObjectOptJSONObject, "wifi_connected", iVar.f147962h)).m132970c(m132283a(jSONObjectOptJSONObject, "cells_around", iVar.f147963i)).m132983p(m132283a(jSONObjectOptJSONObject, "sim_info", iVar.f147964j)).m132977j(m132283a(jSONObjectOptJSONObject, "identity_light_collecting", iVar.f147966l)).m132979l(m132283a(jSONObjectOptJSONObject, "location_collecting", iVar.f147967m)).m132978k(m132283a(jSONObjectOptJSONObject, "lbs_collecting", iVar.f147968n)).m132975h(m132283a(jSONObjectOptJSONObject, "gpl_collecting", iVar.f147970p)).m132989v(m132283a(jSONObjectOptJSONObject, "wakeup", iVar.f147969o)).m132987t(m132283a(jSONObjectOptJSONObject, "ui_parsing", iVar.f147971q)).m132986s(m132283a(jSONObjectOptJSONObject, "ui_event_sending", iVar.f147972r)).m132988u(m132283a(jSONObjectOptJSONObject, "ui_raw_event_sending", iVar.f147972r)).m132985r(m132283a(jSONObjectOptJSONObject, "ui_collecting_for_bridge", iVar.f147973s)).m132967a(m132283a(jSONObjectOptJSONObject, "cell_additional_info", iVar.f147975u)).m132969b(m132283a(jSONObjectOptJSONObject, "cell_additional_info_connected_only", iVar.f147976v)).m132976i(m132283a(jSONObjectOptJSONObject, "huawei_oaid", iVar.f147978x)).m132966a(jSONObjectOptJSONObject.has("ssl_pinning") ? Boolean.valueOf(jSONObjectOptJSONObject.getJSONObject("ssl_pinning").getBoolean("enabled")) : null));
                c21082vj.m133250a(m132283a(jSONObjectOptJSONObject, "socket", false));
                c21082vj.m133241a(c21000si);
            }
        } catch (Throwable unused2) {
        }
    }
}
