package com.iab.omid.library.ironsrc.walking.async;

import com.iab.omid.library.ironsrc.adsession.C12761a;
import com.iab.omid.library.ironsrc.internal.C12771c;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.ironsrc.walking.async.e */
/* JADX INFO: loaded from: classes7.dex */
public class AsyncTaskC12800e extends AbstractAsyncTaskC12796a {
    public AsyncTaskC12800e(AbstractAsyncTaskC12797b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j3) {
        super(bVar, hashSet, jSONObject, j3);
    }

    /* JADX INFO: renamed from: b */
    private void m90115b(String str) {
        C12771c c12771cM89937c = C12771c.m89937c();
        if (c12771cM89937c != null) {
            for (C12761a c12761a : c12771cM89937c.m89940b()) {
                if (this.f95011c.contains(c12761a.getAdSessionId())) {
                    c12761a.getAdSessionStatePublisher().m90001a(str, this.f95013e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String doInBackground(Object... objArr) {
        return this.f95012d.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.iab.omid.library.ironsrc.walking.async.AbstractAsyncTaskC12797b, android.os.AsyncTask
    /* JADX INFO: renamed from: a */
    public void onPostExecute(String str) {
        m90115b(str);
        super.onPostExecute(str);
    }
}
