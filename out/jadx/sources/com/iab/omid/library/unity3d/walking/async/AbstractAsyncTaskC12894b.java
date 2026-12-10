package com.iab.omid.library.unity3d.walking.async;

import android.os.AsyncTask;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.unity3d.walking.async.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractAsyncTaskC12894b extends AsyncTask<Object, Void, String> {

    /* JADX INFO: renamed from: a */
    private a f95277a;

    /* JADX INFO: renamed from: b */
    protected final b f95278b;

    /* JADX INFO: renamed from: com.iab.omid.library.unity3d.walking.async.b$a */
    /* JADX INFO: loaded from: classes4.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo90596a(AbstractAsyncTaskC12894b abstractAsyncTaskC12894b);
    }

    /* JADX INFO: renamed from: com.iab.omid.library.unity3d.walking.async.b$b */
    /* JADX INFO: loaded from: classes5.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        JSONObject mo90597a();

        /* JADX INFO: renamed from: a */
        void mo90598a(JSONObject jSONObject);
    }

    public AbstractAsyncTaskC12894b(b bVar) {
        this.f95278b = bVar;
    }

    /* JADX INFO: renamed from: a */
    public void m90593a(a aVar) {
        this.f95277a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        a aVar = this.f95277a;
        if (aVar != null) {
            aVar.mo90596a(this);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m90595a(ThreadPoolExecutor threadPoolExecutor) {
        executeOnExecutor(threadPoolExecutor, new Object[0]);
    }
}
