package com.kursx.smartbook;

import androidx.multidex.MultiDexApplication;
import dagger.hilt.android.internal.managers.ApplicationComponentManager;
import dagger.hilt.android.internal.managers.ComponentSupplier;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.internal.GeneratedComponentManagerHolder;
import dagger.hilt.internal.UnsafeCasts;

/* JADX INFO: loaded from: classes7.dex */
public abstract class Hilt_SmartBook extends MultiDexApplication implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private boolean f105417b = false;

    /* JADX INFO: renamed from: c */
    private final ApplicationComponentManager f105418c = new ApplicationComponentManager(new ComponentSupplier() { // from class: com.kursx.smartbook.Hilt_SmartBook.1
        @Override // dagger.hilt.android.internal.managers.ComponentSupplier
        public Object get() {
            return DaggerSmartBook_HiltComponents_SingletonC.m99399a().m99564a(new ApplicationContextModule(Hilt_SmartBook.this)).m99565b();
        }
    });

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m99929b().mo99920C();
    }

    /* JADX INFO: renamed from: b */
    public final ApplicationComponentManager m99929b() {
        return this.f105418c;
    }

    /* JADX INFO: renamed from: c */
    protected void m99930c() {
        if (this.f105417b) {
            return;
        }
        this.f105417b = true;
        ((SmartBook_GeneratedInjector) mo99920C()).mo99889b((SmartBook) UnsafeCasts.m143789a(this));
    }

    @Override // android.app.Application
    public void onCreate() {
        m99930c();
        super.onCreate();
    }
}
