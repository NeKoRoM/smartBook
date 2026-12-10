package androidx.hilt.work;

import android.content.Context;
import androidx.annotation.RestrictTo;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;

/* JADX INFO: loaded from: classes9.dex */
@RestrictTo
public interface WorkerAssistedFactory<T extends ListenableWorker> {
    /* JADX INFO: renamed from: a */
    ListenableWorker mo31278a(Context context, WorkerParameters workerParameters);
}
