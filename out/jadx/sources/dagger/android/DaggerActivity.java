package dagger.android;

import android.app.Activity;
import android.os.Bundle;

/* JADX INFO: loaded from: classes13.dex */
public abstract class DaggerActivity extends Activity implements HasAndroidInjector {

    /* JADX INFO: renamed from: b */
    DispatchingAndroidInjector f162321b;

    @Override // dagger.android.HasAndroidInjector
    /* JADX INFO: renamed from: a */
    public AndroidInjector mo143719a() {
        return this.f162321b;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        AndroidInjection.m143709b(this);
        super.onCreate(bundle);
    }
}
