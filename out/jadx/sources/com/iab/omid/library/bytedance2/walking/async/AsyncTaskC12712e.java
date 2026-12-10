package com.iab.omid.library.bytedance2.walking.async;

import com.iab.omid.library.bytedance2.adsession.C12673a;
import com.iab.omid.library.bytedance2.internal.C12683c;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.bytedance2.walking.async.e */
/* JADX INFO: loaded from: classes.dex */
public class AsyncTaskC12712e extends AbstractAsyncTaskC12708a {
    public AsyncTaskC12712e(AbstractAsyncTaskC12709b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j3) {
        super(bVar, hashSet, jSONObject, j3);
    }

    /* JADX INFO: renamed from: b */
    private void m89671b(String str) {
        C12683c c12683cM89493c = C12683c.m89493c();
        if (c12683cM89493c != null) {
            for (C12673a c12673a : c12683cM89493c.m89496b()) {
                if (this.f94773c.contains(c12673a.getAdSessionId())) {
                    c12673a.getAdSessionStatePublisher().m89557a(str, this.f94775e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String doInBackground(Object... objArr) {
        return this.f94774d.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.iab.omid.library.bytedance2.walking.async.AbstractAsyncTaskC12709b, android.os.AsyncTask
    /* JADX INFO: renamed from: a */
    public void onPostExecute(String str) {
        m89671b(str);
        super.onPostExecute(str);
    }
}
