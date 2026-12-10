package com.iab.omid.library.bytedance2.walking.async;

import android.os.AsyncTask;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.bytedance2.walking.async.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractAsyncTaskC12709b extends AsyncTask<Object, Void, String> {

    /* JADX INFO: renamed from: a */
    private a f94776a;

    /* JADX INFO: renamed from: b */
    protected final b f94777b;

    /* JADX INFO: renamed from: com.iab.omid.library.bytedance2.walking.async.b$a */
    /* JADX INFO: loaded from: classes6.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo89665a(AbstractAsyncTaskC12709b abstractAsyncTaskC12709b);
    }

    /* JADX INFO: renamed from: com.iab.omid.library.bytedance2.walking.async.b$b */
    /* JADX INFO: loaded from: classes10.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        JSONObject mo89666a();

        /* JADX INFO: renamed from: a */
        void mo89667a(JSONObject jSONObject);
    }

    public AbstractAsyncTaskC12709b(b bVar) {
        this.f94777b = bVar;
    }

    /* JADX INFO: renamed from: a */
    public void m89662a(a aVar) {
        this.f94776a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        a aVar = this.f94776a;
        if (aVar != null) {
            aVar.mo89665a(this);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m89664a(ThreadPoolExecutor threadPoolExecutor) {
        executeOnExecutor(threadPoolExecutor, new Object[0]);
    }
}
