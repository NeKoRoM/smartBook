package com.dynatrace.android.callback;

import com.dynatrace.android.agent.Global;
import org.apache.http.HttpRequest;

/* JADX INFO: loaded from: classes14.dex */
class UriReqStateParms extends WebReqStateParms {

    /* JADX INFO: renamed from: f */
    private static final String f68980f = Global.f68522a + "UriReqStateParms";

    /* JADX INFO: renamed from: d */
    private HttpRequest f68981d;

    /* JADX INFO: renamed from: e */
    private CbURIDesc f68982e;

    @Override // com.dynatrace.android.callback.WebReqStateParms
    /* JADX INFO: renamed from: a */
    protected String mo61524a() {
        return m61528b(this.f68981d);
    }

    @Override // com.dynatrace.android.callback.WebReqStateParms
    /* JADX INFO: renamed from: c */
    String mo61525c() {
        String str = this.f68983a;
        if (str != null) {
            return str;
        }
        String str2 = this.f68982e.f68952a;
        this.f68983a = str2;
        return str2;
    }
}
