package androidx.work;

import android.content.Context;
import androidx.startup.Initializer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class WorkManagerInitializer implements Initializer<WorkManager> {

    /* JADX INFO: renamed from: a */
    private static final String f48776a = Logger.m41906i("WrkMgrInitializer");

    @Override // androidx.startup.Initializer
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public WorkManager create(Context context) {
        Logger.m41904e().mo41907a(f48776a, "Initializing WorkManager with default configuration.");
        WorkManager.m41939h(context, new Configuration.Builder().m41832a());
        return WorkManager.m41938f(context);
    }

    @Override // androidx.startup.Initializer
    public List dependencies() {
        return Collections.emptyList();
    }
}
