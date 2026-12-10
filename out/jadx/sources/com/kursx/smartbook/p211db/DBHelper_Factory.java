package com.kursx.smartbook.p211db;

import android.content.Context;
import com.kursx.smartbook.prefs.Preferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DBHelper_Factory implements Factory<DBHelper> {

    /* JADX INFO: renamed from: a */
    private final Provider f107661a;

    /* JADX INFO: renamed from: b */
    private final Provider f107662b;

    /* JADX INFO: renamed from: c */
    private final Provider f107663c;

    /* JADX INFO: renamed from: d */
    private final Provider f107664d;

    /* JADX INFO: renamed from: e */
    private final Provider f107665e;

    /* JADX INFO: renamed from: f */
    private final Provider f107666f;

    /* JADX INFO: renamed from: g */
    private final Provider f107667g;

    /* JADX INFO: renamed from: h */
    private final Provider f107668h;

    /* JADX INFO: renamed from: i */
    private final Provider f107669i;

    /* JADX INFO: renamed from: b */
    public static DBHelper m101355b(Context context, CoroutineScope coroutineScope, Provider provider, Provider provider2, Preferences preferences, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
        return new DBHelper(context, coroutineScope, provider, provider2, preferences, provider3, provider4, provider5, provider6);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public DBHelper get() {
        return m101355b((Context) this.f107661a.get(), (CoroutineScope) this.f107662b.get(), this.f107663c, this.f107664d, (Preferences) this.f107665e.get(), this.f107666f, this.f107667g, this.f107668h, this.f107669i);
    }
}
