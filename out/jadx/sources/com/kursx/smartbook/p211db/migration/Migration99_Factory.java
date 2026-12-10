package com.kursx.smartbook.p211db.migration;

import android.content.Context;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.prefs.Preferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class Migration99_Factory implements Factory<Migration99> {

    /* JADX INFO: renamed from: a */
    private final Provider f107932a;

    /* JADX INFO: renamed from: b */
    private final Provider f107933b;

    /* JADX INFO: renamed from: c */
    private final Provider f107934c;

    /* JADX INFO: renamed from: b */
    public static Migration99 m101544b(Context context, Preferences preferences, FilesManager filesManager) {
        return new Migration99(context, preferences, filesManager);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Migration99 get() {
        return m101544b((Context) this.f107932a.get(), (Preferences) this.f107933b.get(), (FilesManager) this.f107934c.get());
    }
}
