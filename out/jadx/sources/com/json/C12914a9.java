package com.json;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.a9 */
/* JADX INFO: loaded from: classes6.dex */
public class C12914a9 {

    /* JADX INFO: renamed from: a */
    private String f95369a;

    /* JADX INFO: renamed from: b */
    private JSONObject f95370b;

    /* JADX INFO: renamed from: c */
    private String f95371c;

    /* JADX INFO: renamed from: d */
    private String f95372d;

    public C12914a9(String str) {
        this.f95369a = str;
    }

    public C12914a9(String str, String str2, String str3) {
        this.f95369a = str;
        this.f95371c = str2;
        this.f95372d = str3;
    }

    public C12914a9(String str, JSONObject jSONObject) {
        this.f95369a = str;
        this.f95370b = jSONObject;
    }

    public C12914a9(String str, JSONObject jSONObject, String str2, String str3) {
        this.f95369a = str;
        this.f95370b = jSONObject;
        this.f95371c = str2;
        this.f95372d = str3;
    }

    /* JADX INFO: renamed from: a */
    public String m90700a() {
        return this.f95372d;
    }

    /* JADX INFO: renamed from: b */
    public String m90701b() {
        return this.f95369a;
    }

    /* JADX INFO: renamed from: c */
    public JSONObject m90702c() {
        return this.f95370b;
    }

    /* JADX INFO: renamed from: d */
    public String m90703d() {
        return this.f95371c;
    }
}
