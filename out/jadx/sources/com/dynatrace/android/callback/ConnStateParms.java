package com.dynatrace.android.callback;

import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.util.Utility;
import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
class ConnStateParms extends WebReqStateParms {

    /* JADX INFO: renamed from: f */
    private static final Map f68968f;

    /* JADX INFO: renamed from: d */
    HttpURLConnection f68970d;

    /* JADX INFO: renamed from: e */
    private static final String f68967e = Global.f68522a + "ConnStateParms";

    /* JADX INFO: renamed from: g */
    private static final int f68969g = 49;

    static {
        HashMap map = new HashMap();
        f68968f = map;
        map.put("User-Agent", Integer.valueOf(12 + CallbackCore.m61518d().length()));
        map.put("Connection", 22);
        map.put("Accept-Encoding", 21);
    }

    @Override // com.dynatrace.android.callback.WebReqStateParms
    /* JADX INFO: renamed from: a */
    protected String mo61524a() {
        return m61528b(this.f68970d);
    }

    @Override // com.dynatrace.android.callback.WebReqStateParms
    /* JADX INFO: renamed from: c */
    String mo61525c() {
        String str = this.f68983a;
        if (str != null) {
            return str;
        }
        this.f68983a = "NA";
        HttpURLConnection httpURLConnection = this.f68970d;
        if (httpURLConnection != null) {
            this.f68983a = Utility.m61507p(httpURLConnection.getURL().toString());
        }
        return this.f68983a;
    }
}
