package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class wg2 extends xf2 {
    public wg2(gg2.InterfaceC21673b interfaceC21673b, HashSet<String> hashSet, JSONObject jSONObject, long j3) {
        super(interfaceC21673b, hashSet, jSONObject, j3);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.yandex.mobile.ads.impl.gg2, android.os.AsyncTask
    /* JADX INFO: renamed from: a */
    public final void onPostExecute(String str) {
        rf2 rf2VarM140302a;
        if (!TextUtils.isEmpty(str) && (rf2VarM140302a = rf2.m140302a()) != null) {
            for (qf2 qf2Var : rf2VarM140302a.m140304b()) {
                if (this.f160943c.contains(qf2Var.m140057i())) {
                    qf2Var.m140058j().m135259a(str, this.f160945e);
                }
            }
        }
        super.onPostExecute(str);
    }

    @Override // android.os.AsyncTask
    protected final String doInBackground(Object[] objArr) {
        if (dg2.m135465b(this.f160944d, ((fg2) this.f152793b).m136178b())) {
            return null;
        }
        ((fg2) this.f152793b).m136176a(this.f160944d);
        return this.f160944d.toString();
    }
}
