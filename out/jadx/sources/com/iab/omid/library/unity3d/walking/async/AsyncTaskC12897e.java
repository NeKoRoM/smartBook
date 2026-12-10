package com.iab.omid.library.unity3d.walking.async;

import com.iab.omid.library.unity3d.adsession.C12858a;
import com.iab.omid.library.unity3d.internal.C12868c;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.unity3d.walking.async.e */
/* JADX INFO: loaded from: classes13.dex */
public class AsyncTaskC12897e extends AbstractAsyncTaskC12893a {
    public AsyncTaskC12897e(AbstractAsyncTaskC12894b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j3) {
        super(bVar, hashSet, jSONObject, j3);
    }

    /* JADX INFO: renamed from: b */
    private void m90602b(String str) {
        C12868c c12868cM90425c = C12868c.m90425c();
        if (c12868cM90425c != null) {
            for (C12858a c12858a : c12868cM90425c.m90428b()) {
                if (this.f95274c.contains(c12858a.getAdSessionId())) {
                    c12858a.getAdSessionStatePublisher().m90488a(str, this.f95276e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String doInBackground(Object... objArr) {
        return this.f95275d.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.iab.omid.library.unity3d.walking.async.AbstractAsyncTaskC12894b, android.os.AsyncTask
    /* JADX INFO: renamed from: a */
    public void onPostExecute(String str) {
        m90602b(str);
        super.onPostExecute(str);
    }
}
