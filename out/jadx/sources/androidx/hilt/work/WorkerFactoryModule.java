package androidx.hilt.work;

import dagger.Module;
import dagger.hilt.InstallIn;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
@Module
@InstallIn
abstract class WorkerFactoryModule {
    /* JADX INFO: renamed from: a */
    static HiltWorkerFactory m31279a(Map map) {
        return new HiltWorkerFactory(map);
    }
}
