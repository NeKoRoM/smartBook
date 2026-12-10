package com.iab.omid.library.mmadbridge.walking.async;

import android.text.TextUtils;
import com.iab.omid.library.mmadbridge.adsession.C12809a;
import com.iab.omid.library.mmadbridge.internal.C12819c;
import com.iab.omid.library.mmadbridge.utils.C12836c;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.walking.async.f */
/* JADX INFO: loaded from: classes10.dex */
public class AsyncTaskC12852f extends AbstractAsyncTaskC12847a {
    public AsyncTaskC12852f(AbstractAsyncTaskC12848b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j3) {
        super(bVar, hashSet, jSONObject, j3);
    }

    /* JADX INFO: renamed from: b */
    private void m90370b(String str) {
        C12819c c12819cM90169c = C12819c.m90169c();
        if (c12819cM90169c != null) {
            for (C12809a c12809a : c12819cM90169c.m90172b()) {
                if (this.f95146c.contains(c12809a.getAdSessionId())) {
                    c12809a.getAdSessionStatePublisher().m90252b(str, this.f95148e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String doInBackground(Object... objArr) {
        if (C12836c.m90290h(this.f95147d, this.f95150b.mo90363a())) {
            return null;
        }
        this.f95150b.mo90364a(this.f95147d);
        return this.f95147d.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.iab.omid.library.mmadbridge.walking.async.AbstractAsyncTaskC12848b, android.os.AsyncTask
    /* JADX INFO: renamed from: a */
    public void onPostExecute(String str) {
        if (!TextUtils.isEmpty(str)) {
            m90370b(str);
        }
        super.onPostExecute(str);
    }
}
