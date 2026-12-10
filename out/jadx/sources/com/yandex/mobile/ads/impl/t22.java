package com.yandex.mobile.ads.impl;

import android.util.Log;
import com.json.C14170v8;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class t22 {

    /* JADX INFO: renamed from: a */
    private final boolean f158573a;

    /* JADX INFO: renamed from: b */
    private final Float f158574b;

    /* JADX INFO: renamed from: c */
    private final boolean f158575c = true;

    /* JADX INFO: renamed from: d */
    private final nd1 f158576d;

    private t22(boolean z2, Float f3, nd1 nd1Var) {
        this.f158573a = z2;
        this.f158574b = f3;
        this.f158576d = nd1Var;
    }

    /* JADX INFO: renamed from: a */
    public static t22 m140942a(float f3, nd1 nd1Var) {
        return new t22(true, Float.valueOf(f3), nd1Var);
    }

    /* JADX INFO: renamed from: a */
    public static t22 m140943a(nd1 nd1Var) {
        return new t22(false, null, nd1Var);
    }

    /* JADX INFO: renamed from: a */
    public final JSONObject m140944a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("skippable", this.f158573a);
            if (this.f158573a) {
                jSONObject.put("skipOffset", this.f158574b);
            }
            jSONObject.put("autoPlay", this.f158575c);
            jSONObject.put(C14170v8.h.f104147L, this.f158576d);
        } catch (JSONException e3) {
            Log.e("OMIDLIB", "VastProperties: JSON error", e3);
        }
        return jSONObject;
    }
}
