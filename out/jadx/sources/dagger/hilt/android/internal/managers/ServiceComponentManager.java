package dagger.hilt.android.internal.managers;

import android.app.Application;
import android.app.Service;
import dagger.hilt.EntryPoint;
import dagger.hilt.EntryPoints;
import dagger.hilt.InstallIn;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.internal.GeneratedComponentManager;
import dagger.hilt.internal.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public final class ServiceComponentManager implements GeneratedComponentManager<Object> {

    /* JADX INFO: renamed from: b */
    private final Service f162366b;

    /* JADX INFO: renamed from: c */
    private Object f162367c;

    @EntryPoint
    @InstallIn
    public interface ServiceComponentBuilderEntryPoint {
        /* JADX INFO: renamed from: a */
        ServiceComponentBuilder mo99888a();
    }

    /* JADX INFO: renamed from: a */
    private Object m143766a() {
        Application application = this.f162366b.getApplication();
        Preconditions.m143788c(application instanceof GeneratedComponentManager, "Hilt service must be attached to an @HiltAndroidApp Application. Found: %s", application.getClass());
        return ((ServiceComponentBuilderEntryPoint) EntryPoints.m143727a(application, ServiceComponentBuilderEntryPoint.class)).mo99888a().mo99726a(this.f162366b).build();
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public Object mo99920C() {
        if (this.f162367c == null) {
            this.f162367c = m143766a();
        }
        return this.f162367c;
    }
}
