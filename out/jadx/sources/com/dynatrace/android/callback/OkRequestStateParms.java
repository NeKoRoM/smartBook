package com.dynatrace.android.callback;

import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.util.Utility;
import okhttp3.Request;

/* JADX INFO: loaded from: classes8.dex */
class OkRequestStateParms extends WebReqStateParms {

    /* JADX INFO: renamed from: e */
    private static final String f68978e = Global.f68522a + "OkRequestStateParms";

    /* JADX INFO: renamed from: d */
    Request f68979d;

    @Override // com.dynatrace.android.callback.WebReqStateParms
    /* JADX INFO: renamed from: a */
    protected String mo61524a() {
        return m61528b(this.f68979d);
    }

    @Override // com.dynatrace.android.callback.WebReqStateParms
    /* JADX INFO: renamed from: c */
    String mo61525c() {
        return Utility.m61507p(this.f68979d.url().getUrl());
    }
}
