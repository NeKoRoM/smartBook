package androidx.hilt.work;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.WorkerFactory;
import androidx.work.WorkerParameters;
import java.util.Map;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
public final class HiltWorkerFactory extends WorkerFactory {

    /* JADX INFO: renamed from: b */
    private final Map f38079b;

    HiltWorkerFactory(Map map) {
        this.f38079b = map;
    }

    @Override // androidx.work.WorkerFactory
    /* JADX INFO: renamed from: a */
    public ListenableWorker mo31277a(Context context, String str, WorkerParameters workerParameters) {
        Provider provider = (Provider) this.f38079b.get(str);
        if (provider == null) {
            return null;
        }
        return ((WorkerAssistedFactory) provider.get()).mo31278a(context, workerParameters);
    }
}
