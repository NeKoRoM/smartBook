package com.iab.omid.library.mmadbridge.walking.async;

import android.os.AsyncTask;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.walking.async.b */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractAsyncTaskC12848b extends AsyncTask<Object, Void, String> {

    /* JADX INFO: renamed from: a */
    private a f95149a;

    /* JADX INFO: renamed from: b */
    protected final b f95150b;

    /* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.walking.async.b$a */
    /* JADX INFO: loaded from: classes6.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo90362a(AbstractAsyncTaskC12848b abstractAsyncTaskC12848b);
    }

    /* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.walking.async.b$b */
    /* JADX INFO: loaded from: classes10.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        JSONObject mo90363a();

        /* JADX INFO: renamed from: a */
        void mo90364a(JSONObject jSONObject);
    }

    public AbstractAsyncTaskC12848b(b bVar) {
        this.f95150b = bVar;
    }

    /* JADX INFO: renamed from: a */
    public void m90359a(a aVar) {
        this.f95149a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        a aVar = this.f95149a;
        if (aVar != null) {
            aVar.mo90362a(this);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m90361a(ThreadPoolExecutor threadPoolExecutor) {
        executeOnExecutor(threadPoolExecutor, new Object[0]);
    }
}
