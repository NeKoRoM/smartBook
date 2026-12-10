package com.iab.omid.library.corpmailru.walking.p208a;

import android.text.TextUtils;
import com.iab.omid.library.corpmailru.adsession.C12724a;
import com.iab.omid.library.corpmailru.p204b.C12726a;
import com.iab.omid.library.corpmailru.p206d.C12738b;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.corpmailru.walking.a.f */
/* JADX INFO: loaded from: classes10.dex */
public class AsyncTaskC12757f extends AbstractAsyncTaskC12752a {
    public AsyncTaskC12757f(AbstractAsyncTaskC12753b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j3) {
        super(bVar, hashSet, jSONObject, j3);
    }

    /* JADX INFO: renamed from: b */
    private void m89882b(String str) {
        C12726a c12726aM89710a = C12726a.m89710a();
        if (c12726aM89710a != null) {
            for (C12724a c12724a : c12726aM89710a.m89712b()) {
                if (((AbstractAsyncTaskC12752a) this).f94886a.contains(c12724a.getAdSessionId())) {
                    c12724a.getAdSessionStatePublisher().m89821a(str, this.f94888c);
                }
            }
        }
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String doInBackground(Object... objArr) {
        if (C12738b.m89785b(this.f94887b, this.f94890d.mo89876b())) {
            return null;
        }
        this.f94890d.mo89875a(this.f94887b);
        return this.f94887b.toString();
    }

    @Override // com.iab.omid.library.corpmailru.walking.p208a.AbstractAsyncTaskC12753b, android.os.AsyncTask
    /* JADX INFO: renamed from: a */
    public void onPostExecute(String str) {
        if (!TextUtils.isEmpty(str)) {
            m89882b(str);
        }
        super.onPostExecute(str);
    }
}
