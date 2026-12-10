package com.kursx.smartbook.dictionary;

import com.kursx.smartbook.p211db.SynchronizationApp;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import dagger.Module;
import dagger.hilt.InstallIn;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lcom/kursx/smartbook/dictionary/SynchronizationModule;", "", "<init>", "()V", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/dictionary/SDSynchronization;", "sdSynchronization", "Lcom/kursx/smartbook/db/SynchronizationApp;", "a", "(Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/dictionary/SDSynchronization;)Lcom/kursx/smartbook/db/SynchronizationApp;", "dictionary_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@Module
@InstallIn
public final class SynchronizationModule {

    /* JADX INFO: renamed from: a */
    public static final SynchronizationModule f108744a = new SynchronizationModule();

    private SynchronizationModule() {
    }

    /* JADX INFO: renamed from: a */
    public final SynchronizationApp m102270a(Preferences prefs, SDSynchronization sdSynchronization) {
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(sdSynchronization, "sdSynchronization");
        SBKey.SYNCHRONIZATION synchronization = SBKey.SYNCHRONIZATION.f112724c;
        SynchronizationApp synchronizationApp = SynchronizationApp.SmartBook;
        int iM104944e = prefs.m104944e(synchronization, synchronizationApp.getId());
        if (iM104944e != SynchronizationApp.SmartDictionary.getId() || sdSynchronization.m102266c()) {
            return SynchronizationApp.INSTANCE.m101398a(iM104944e);
        }
        prefs.m104929A(synchronization, synchronizationApp.getId());
        return synchronizationApp;
    }
}
