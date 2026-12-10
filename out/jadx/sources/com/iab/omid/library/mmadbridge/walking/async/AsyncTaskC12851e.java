package com.iab.omid.library.mmadbridge.walking.async;

import com.iab.omid.library.mmadbridge.adsession.C12809a;
import com.iab.omid.library.mmadbridge.internal.C12819c;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.walking.async.e */
/* JADX INFO: loaded from: classes.dex */
public class AsyncTaskC12851e extends AbstractAsyncTaskC12847a {
    public AsyncTaskC12851e(AbstractAsyncTaskC12848b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j3) {
        super(bVar, hashSet, jSONObject, j3);
    }

    /* JADX INFO: renamed from: b */
    private void m90368b(String str) {
        C12819c c12819cM90169c = C12819c.m90169c();
        if (c12819cM90169c != null) {
            for (C12809a c12809a : c12819cM90169c.m90172b()) {
                if (this.f95146c.contains(c12809a.getAdSessionId())) {
                    c12809a.getAdSessionStatePublisher().m90246a(str, this.f95148e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String doInBackground(Object... objArr) {
        return this.f95147d.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.iab.omid.library.mmadbridge.walking.async.AbstractAsyncTaskC12848b, android.os.AsyncTask
    /* JADX INFO: renamed from: a */
    public void onPostExecute(String str) {
        m90368b(str);
        super.onPostExecute(str);
    }
}
