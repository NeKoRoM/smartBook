package com.iab.omid.library.bytedance2.walking.async;

import android.text.TextUtils;
import com.iab.omid.library.bytedance2.adsession.C12673a;
import com.iab.omid.library.bytedance2.internal.C12683c;
import com.iab.omid.library.bytedance2.utils.C12698c;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.bytedance2.walking.async.f */
/* JADX INFO: loaded from: classes10.dex */
public class AsyncTaskC12713f extends AbstractAsyncTaskC12708a {
    public AsyncTaskC12713f(AbstractAsyncTaskC12709b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j3) {
        super(bVar, hashSet, jSONObject, j3);
    }

    /* JADX INFO: renamed from: b */
    private void m89673b(String str) {
        C12683c c12683cM89493c = C12683c.m89493c();
        if (c12683cM89493c != null) {
            for (C12673a c12673a : c12683cM89493c.m89496b()) {
                if (this.f94773c.contains(c12673a.getAdSessionId())) {
                    c12673a.getAdSessionStatePublisher().m89563b(str, this.f94775e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String doInBackground(Object... objArr) {
        if (C12698c.m89599h(this.f94774d, this.f94777b.mo89666a())) {
            return null;
        }
        this.f94777b.mo89667a(this.f94774d);
        return this.f94774d.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.iab.omid.library.bytedance2.walking.async.AbstractAsyncTaskC12709b, android.os.AsyncTask
    /* JADX INFO: renamed from: a */
    public void onPostExecute(String str) {
        if (!TextUtils.isEmpty(str)) {
            m89673b(str);
        }
        super.onPostExecute(str);
    }
}
