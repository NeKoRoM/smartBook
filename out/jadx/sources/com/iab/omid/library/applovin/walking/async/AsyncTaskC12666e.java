package com.iab.omid.library.applovin.walking.async;

import com.iab.omid.library.applovin.adsession.C12625a;
import com.iab.omid.library.applovin.internal.C12635c;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.applovin.walking.async.e */
/* JADX INFO: loaded from: classes6.dex */
public class AsyncTaskC12666e extends AbstractAsyncTaskC12662a {
    public AsyncTaskC12666e(AbstractAsyncTaskC12663b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j3) {
        super(bVar, hashSet, jSONObject, j3);
    }

    /* JADX INFO: renamed from: b */
    private void m89436b(String str) {
        C12635c c12635cM89249c = C12635c.m89249c();
        if (c12635cM89249c != null) {
            for (C12625a c12625a : c12635cM89249c.m89252b()) {
                if (this.f94647c.contains(c12625a.getAdSessionId())) {
                    c12625a.getAdSessionStatePublisher().m89319a(str, this.f94649e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String doInBackground(Object... objArr) {
        return this.f94648d.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.iab.omid.library.applovin.walking.async.AbstractAsyncTaskC12663b, android.os.AsyncTask
    /* JADX INFO: renamed from: a */
    public void onPostExecute(String str) {
        m89436b(str);
        super.onPostExecute(str);
    }
}
