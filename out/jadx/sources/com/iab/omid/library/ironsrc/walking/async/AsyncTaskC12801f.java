package com.iab.omid.library.ironsrc.walking.async;

import android.text.TextUtils;
import com.iab.omid.library.ironsrc.adsession.C12761a;
import com.iab.omid.library.ironsrc.internal.C12771c;
import com.iab.omid.library.ironsrc.utils.C12786c;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.ironsrc.walking.async.f */
/* JADX INFO: loaded from: classes6.dex */
public class AsyncTaskC12801f extends AbstractAsyncTaskC12796a {
    public AsyncTaskC12801f(AbstractAsyncTaskC12797b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j3) {
        super(bVar, hashSet, jSONObject, j3);
    }

    /* JADX INFO: renamed from: b */
    private void m90117b(String str) {
        C12771c c12771cM89937c = C12771c.m89937c();
        if (c12771cM89937c != null) {
            for (C12761a c12761a : c12771cM89937c.m89940b()) {
                if (this.f95011c.contains(c12761a.getAdSessionId())) {
                    c12761a.getAdSessionStatePublisher().m90007b(str, this.f95013e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String doInBackground(Object... objArr) {
        if (C12786c.m90043h(this.f95012d, this.f95015b.mo90110a())) {
            return null;
        }
        this.f95015b.mo90111a(this.f95012d);
        return this.f95012d.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.iab.omid.library.ironsrc.walking.async.AbstractAsyncTaskC12797b, android.os.AsyncTask
    /* JADX INFO: renamed from: a */
    public void onPostExecute(String str) {
        if (!TextUtils.isEmpty(str)) {
            m90117b(str);
        }
        super.onPostExecute(str);
    }
}
