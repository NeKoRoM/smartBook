package androidx.work;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Context;
import androidx.p504lifecycle.LiveData;
import androidx.work.impl.WorkManagerImpl;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"AddedAbstractMethod"})
public abstract class WorkManager {

    /* JADX INFO: loaded from: classes4.dex */
    public enum UpdateResult {
        NOT_APPLIED,
        APPLIED_IMMEDIATELY,
        APPLIED_FOR_NEXT_RUN
    }

    protected WorkManager() {
    }

    /* JADX INFO: renamed from: f */
    public static WorkManager m41938f(Context context) {
        return WorkManagerImpl.m42073l(context);
    }

    /* JADX INFO: renamed from: h */
    public static void m41939h(Context context, Configuration configuration) {
        WorkManagerImpl.m42071h(context, configuration);
    }

    /* JADX INFO: renamed from: a */
    public abstract Operation mo41940a(String str);

    /* JADX INFO: renamed from: b */
    public abstract Operation mo41941b(UUID uuid);

    /* JADX INFO: renamed from: c */
    public abstract PendingIntent mo41942c(UUID uuid);

    /* JADX INFO: renamed from: d */
    public final Operation m41943d(WorkRequest workRequest) {
        return mo41944e(Collections.singletonList(workRequest));
    }

    /* JADX INFO: renamed from: e */
    public abstract Operation mo41944e(List list);

    /* JADX INFO: renamed from: g */
    public abstract LiveData mo41945g(UUID uuid);
}
