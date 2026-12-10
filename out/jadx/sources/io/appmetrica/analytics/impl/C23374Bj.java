package io.appmetrica.analytics.impl;

import android.content.Context;
import android.database.sqlite.SQLiteOpenHelper;
import io.appmetrica.analytics.coreapi.internal.data.TempCacheStorage;
import io.appmetrica.analytics.coreutils.internal.p389io.FileUtils;
import io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceStorageProvider;
import java.io.File;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Bj */
/* JADX INFO: loaded from: classes12.dex */
public final class C23374Bj implements ServiceStorageProvider {

    /* JADX INFO: renamed from: a */
    public final Context f163009a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC24531vk f163010b;

    /* JADX INFO: renamed from: c */
    public final SQLiteOpenHelper f163011c;

    public C23374Bj(@NotNull Context context, @NotNull InterfaceC24531vk interfaceC24531vk, @NotNull SQLiteOpenHelper sQLiteOpenHelper) {
        this.f163009a = context;
        this.f163010b = interfaceC24531vk;
        this.f163011c = sQLiteOpenHelper;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceStorageProvider
    @Nullable
    public final File getAppDataStorage() {
        return FileUtils.getAppDataDir(this.f163009a);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceStorageProvider
    @Nullable
    public final File getAppFileStorage() {
        return FileUtils.getAppStorageDirectory(this.f163009a);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceStorageProvider
    @NotNull
    public final SQLiteOpenHelper getDbStorage() {
        return this.f163011c;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceStorageProvider
    @Nullable
    public final File getSdkDataStorage() {
        return FileUtils.sdkStorage(this.f163009a);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceStorageProvider
    @NotNull
    public final TempCacheStorage getTempCacheStorage() {
        C24377pm c24377pm;
        C23939Z6 c23939z6M144815a = C23939Z6.m144815a(this.f163009a);
        synchronized (c23939z6M144815a) {
            try {
                if (c23939z6M144815a.f164273o == null) {
                    Context context = c23939z6M144815a.f164263e;
                    EnumC23810Tl enumC23810Tl = EnumC23810Tl.SERVICE;
                    if (c23939z6M144815a.f164272n == null) {
                        c23939z6M144815a.f164272n = new C24351om(new C24427rk(c23939z6M144815a.m144826h()), "temp_cache");
                    }
                    c23939z6M144815a.f164273o = new C24377pm(context, enumC23810Tl, c23939z6M144815a.f164272n);
                }
                c24377pm = c23939z6M144815a.f164273o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c24377pm;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceStorageProvider
    @NotNull
    public final ModulePreferences legacyModulePreferences() {
        return new C24470tb(this.f163010b);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceStorageProvider
    @NotNull
    public final ModulePreferences modulePreferences(@NotNull String str) {
        return new C23514Hc(str, this.f163010b);
    }
}
