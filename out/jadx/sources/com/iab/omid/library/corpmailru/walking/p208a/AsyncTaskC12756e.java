package com.iab.omid.library.corpmailru.walking.p208a;

import com.iab.omid.library.corpmailru.adsession.C12724a;
import com.iab.omid.library.corpmailru.p204b.C12726a;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.corpmailru.walking.a.e */
/* JADX INFO: loaded from: classes11.dex */
public class AsyncTaskC12756e extends AbstractAsyncTaskC12752a {
    public AsyncTaskC12756e(AbstractAsyncTaskC12753b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j3) {
        super(bVar, hashSet, jSONObject, j3);
    }

    /* JADX INFO: renamed from: b */
    private void m89880b(String str) {
        C12726a c12726aM89710a = C12726a.m89710a();
        if (c12726aM89710a != null) {
            for (C12724a c12724a : c12726aM89710a.m89712b()) {
                if (((AbstractAsyncTaskC12752a) this).f94886a.contains(c12724a.getAdSessionId())) {
                    c12724a.getAdSessionStatePublisher().m89826b(str, this.f94888c);
                }
            }
        }
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String doInBackground(Object... objArr) {
        return this.f94887b.toString();
    }

    @Override // com.iab.omid.library.corpmailru.walking.p208a.AbstractAsyncTaskC12753b, android.os.AsyncTask
    /* JADX INFO: renamed from: a */
    public void onPostExecute(String str) {
        m89880b(str);
        super.onPostExecute(str);
    }
}
