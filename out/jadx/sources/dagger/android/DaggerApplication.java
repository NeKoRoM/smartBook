package dagger.android;

import android.app.Application;

/* JADX INFO: loaded from: classes11.dex */
public abstract class DaggerApplication extends Application implements HasAndroidInjector {

    /* JADX INFO: renamed from: b */
    volatile DispatchingAndroidInjector f162322b;

    /* JADX INFO: renamed from: c */
    private void m143720c() {
        if (this.f162322b == null) {
            synchronized (this) {
                try {
                    if (this.f162322b == null) {
                        m143721b().mo143715a(this);
                        if (this.f162322b == null) {
                            throw new IllegalStateException("The AndroidInjector returned from applicationInjector() did not inject the DaggerApplication");
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // dagger.android.HasAndroidInjector
    /* JADX INFO: renamed from: a */
    public AndroidInjector mo143719a() {
        m143720c();
        return this.f162322b;
    }

    /* JADX INFO: renamed from: b */
    protected abstract AndroidInjector m143721b();

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        m143720c();
    }
}
