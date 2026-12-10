package com.applovin.impl;

import com.applovin.impl.sdk.C5015i;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5021k;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.wn */
/* JADX INFO: loaded from: classes8.dex */
public class C5249wn {

    /* JADX INFO: renamed from: a */
    private final C5018j f60139a;

    /* JADX INFO: renamed from: b */
    private boolean f60140b;

    /* JADX INFO: renamed from: c */
    private List f60141c;

    public C5249wn(C5018j c5018j) {
        this.f60139a = c5018j;
        C5171uj c5171uj = C5171uj.f59641J;
        this.f60140b = ((Boolean) c5018j.m52029a(c5171uj, Boolean.FALSE)).booleanValue() || C5115t0.m52541a(C5018j.m51984m()).m52544a("applovin.sdk.is_test_environment") || AppLovinSdkUtils.isEmulator() || c5018j.m52092x().m52145M();
        c5018j.m52051c(c5171uj);
    }

    /* JADX INFO: renamed from: e */
    private void m53588e() {
        C5015i c5015iM52079q = this.f60139a.m52079q();
        if (this.f60140b) {
            c5015iM52079q.m51930b(this.f60141c);
        } else {
            c5015iM52079q.m51924a(this.f60141c);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m53589a() {
        this.f60139a.m52047b(C5171uj.f59641J, Boolean.TRUE);
    }

    /* JADX INFO: renamed from: a */
    public void m53590a(String str) {
        if (StringUtils.isValidString(str)) {
            m53591a(Collections.singletonList(str));
        } else {
            m53591a((List) null);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m53591a(List list) {
        if (list == null && this.f60141c == null) {
            return;
        }
        if (list == null || !list.equals(this.f60141c)) {
            this.f60141c = list;
            m53588e();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m53592a(JSONObject jSONObject) {
        if (this.f60140b) {
            return;
        }
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "test_mode_idfas", new JSONArray());
        C5021k c5021kM52092x = this.f60139a.m52092x();
        boolean zM52145M = c5021kM52092x.m52145M();
        String strM49347a = c5021kM52092x.m52152f().m49347a();
        C5021k.b bVarM52140C = c5021kM52092x.m52140C();
        this.f60140b = zM52145M || JsonUtils.containsCaseInsensitiveString(strM49347a, jSONArray) || JsonUtils.containsCaseInsensitiveString(bVarM52140C != null ? bVarM52140C.f58386a : null, jSONArray);
    }

    /* JADX INFO: renamed from: b */
    public List m53593b() {
        return this.f60141c;
    }

    /* JADX INFO: renamed from: c */
    public boolean m53594c() {
        return this.f60140b;
    }

    /* JADX INFO: renamed from: d */
    public boolean m53595d() {
        List list = this.f60141c;
        return (list == null || list.isEmpty()) ? false : true;
    }
}
