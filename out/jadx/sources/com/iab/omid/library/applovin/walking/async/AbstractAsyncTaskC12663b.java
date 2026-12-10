package com.iab.omid.library.applovin.walking.async;

import android.os.AsyncTask;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.applovin.walking.async.b */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractAsyncTaskC12663b extends AsyncTask<Object, Void, String> {

    /* JADX INFO: renamed from: a */
    private a f94650a;

    /* JADX INFO: renamed from: b */
    protected final b f94651b;

    /* JADX INFO: renamed from: com.iab.omid.library.applovin.walking.async.b$a */
    /* JADX INFO: loaded from: classes6.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo89430a(AbstractAsyncTaskC12663b abstractAsyncTaskC12663b);
    }

    /* JADX INFO: renamed from: com.iab.omid.library.applovin.walking.async.b$b */
    /* JADX INFO: loaded from: classes3.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        JSONObject mo89431a();

        /* JADX INFO: renamed from: a */
        void mo89432a(JSONObject jSONObject);
    }

    public AbstractAsyncTaskC12663b(b bVar) {
        this.f94651b = bVar;
    }

    /* JADX INFO: renamed from: a */
    public void m89427a(a aVar) {
        this.f94650a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        a aVar = this.f94650a;
        if (aVar != null) {
            aVar.mo89430a(this);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m89429a(ThreadPoolExecutor threadPoolExecutor) {
        executeOnExecutor(threadPoolExecutor, new Object[0]);
    }
}
