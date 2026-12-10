package dagger.hilt.android.internal.modules;

import android.app.Application;
import android.content.Context;
import dagger.Module;
import dagger.hilt.InstallIn;
import dagger.hilt.android.internal.Contexts;

/* JADX INFO: loaded from: classes2.dex */
@Module
@InstallIn
public final class ApplicationContextModule {

    /* JADX INFO: renamed from: a */
    private final Context f162378a;

    public ApplicationContextModule(Context context) {
        this.f162378a = context;
    }

    /* JADX INFO: renamed from: a */
    Application m143778a() {
        return Contexts.m143731a(this.f162378a);
    }

    /* JADX INFO: renamed from: b */
    Context m143779b() {
        return this.f162378a;
    }
}
