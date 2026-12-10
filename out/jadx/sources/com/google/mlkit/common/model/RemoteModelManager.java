package com.google.mlkit.common.model;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.firebase.inject.Provider;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.model.RemoteModelManagerInterface;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class RemoteModelManager {

    /* JADX INFO: renamed from: a */
    private final Map f93303a = new HashMap();

    @KeepForSdk
    public static class RemoteModelManagerRegistration {

        /* JADX INFO: renamed from: a */
        private final Class f93304a;

        /* JADX INFO: renamed from: b */
        private final Provider f93305b;

        public RemoteModelManagerRegistration(Class cls, Provider provider) {
            this.f93304a = cls;
            this.f93305b = provider;
        }

        /* JADX INFO: renamed from: a */
        final Provider m87732a() {
            return this.f93305b;
        }

        /* JADX INFO: renamed from: b */
        final Class m87733b() {
            return this.f93304a;
        }
    }

    public RemoteModelManager(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            RemoteModelManagerRegistration remoteModelManagerRegistration = (RemoteModelManagerRegistration) it.next();
            this.f93303a.put(remoteModelManagerRegistration.m87733b(), remoteModelManagerRegistration.m87732a());
        }
    }

    /* JADX INFO: renamed from: b */
    public static synchronized RemoteModelManager m87729b() {
        return (RemoteModelManager) MlKitContext.m87749c().m87753a(RemoteModelManager.class);
    }

    /* JADX INFO: renamed from: c */
    private final RemoteModelManagerInterface m87730c(Class cls) {
        return (RemoteModelManagerInterface) ((Provider) Preconditions.checkNotNull((Provider) this.f93303a.get(cls))).get();
    }

    /* JADX INFO: renamed from: a */
    public Task m87731a(RemoteModel remoteModel) {
        Preconditions.checkNotNull(remoteModel, "RemoteModel cannot be null");
        return m87730c(remoteModel.getClass()).mo87716a(remoteModel);
    }
}
