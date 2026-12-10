package com.iab.omid.library.ironsrc.walking.async;

import android.os.AsyncTask;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.ironsrc.walking.async.b */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractAsyncTaskC12797b extends AsyncTask<Object, Void, String> {

    /* JADX INFO: renamed from: a */
    private a f95014a;

    /* JADX INFO: renamed from: b */
    protected final b f95015b;

    /* JADX INFO: renamed from: com.iab.omid.library.ironsrc.walking.async.b$a */
    /* JADX INFO: loaded from: classes5.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo90109a(AbstractAsyncTaskC12797b abstractAsyncTaskC12797b);
    }

    /* JADX INFO: renamed from: com.iab.omid.library.ironsrc.walking.async.b$b */
    /* JADX INFO: loaded from: classes6.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        JSONObject mo90110a();

        /* JADX INFO: renamed from: a */
        void mo90111a(JSONObject jSONObject);
    }

    public AbstractAsyncTaskC12797b(b bVar) {
        this.f95015b = bVar;
    }

    /* JADX INFO: renamed from: a */
    public void m90106a(a aVar) {
        this.f95014a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        a aVar = this.f95014a;
        if (aVar != null) {
            aVar.mo90109a(this);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m90108a(ThreadPoolExecutor threadPoolExecutor) {
        executeOnExecutor(threadPoolExecutor, new Object[0]);
    }
}
