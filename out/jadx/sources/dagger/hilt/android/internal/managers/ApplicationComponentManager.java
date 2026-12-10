package dagger.hilt.android.internal.managers;

import dagger.hilt.internal.GeneratedComponentManager;

/* JADX INFO: loaded from: classes4.dex */
public final class ApplicationComponentManager implements GeneratedComponentManager<Object> {

    /* JADX INFO: renamed from: b */
    private volatile Object f162356b;

    /* JADX INFO: renamed from: c */
    private final Object f162357c = new Object();

    /* JADX INFO: renamed from: d */
    private final ComponentSupplier f162358d;

    public ApplicationComponentManager(ComponentSupplier componentSupplier) {
        this.f162358d = componentSupplier;
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public Object mo99920C() {
        if (this.f162356b == null) {
            synchronized (this.f162357c) {
                try {
                    if (this.f162356b == null) {
                        this.f162356b = this.f162358d.get();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f162356b;
    }
}
