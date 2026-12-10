package com.iab.omid.library.corpmailru.walking.p208a;

import android.os.AsyncTask;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.corpmailru.walking.a.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractAsyncTaskC12753b extends AsyncTask<Object, Void, String> {

    /* JADX INFO: renamed from: a */
    private a f94889a;

    /* JADX INFO: renamed from: d */
    protected final b f94890d;

    /* JADX INFO: renamed from: com.iab.omid.library.corpmailru.walking.a.b$a */
    /* JADX INFO: loaded from: classes11.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo89874a(AbstractAsyncTaskC12753b abstractAsyncTaskC12753b);
    }

    /* JADX INFO: renamed from: com.iab.omid.library.corpmailru.walking.a.b$b */
    /* JADX INFO: loaded from: classes11.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo89875a(JSONObject jSONObject);

        /* JADX INFO: renamed from: b */
        JSONObject mo89876b();
    }

    public AbstractAsyncTaskC12753b(b bVar) {
        this.f94890d = bVar;
    }

    /* JADX INFO: renamed from: a */
    public void m89871a(a aVar) {
        this.f94889a = aVar;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        a aVar = this.f94889a;
        if (aVar != null) {
            aVar.mo89874a(this);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m89873a(ThreadPoolExecutor threadPoolExecutor) {
        executeOnExecutor(threadPoolExecutor, new Object[0]);
    }
}
