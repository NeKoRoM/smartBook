package com.kursx.smartbook.export.reword;

import android.content.Context;
import com.kursx.smartbook.prefs.Preferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes14.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ReWordApi_Factory implements Factory<ReWordApi> {

    /* JADX INFO: renamed from: a */
    private final Provider f109369a;

    /* JADX INFO: renamed from: b */
    private final Provider f109370b;

    /* JADX INFO: renamed from: b */
    public static ReWordApi m102761b(Context context, Preferences preferences) {
        return new ReWordApi(context, preferences);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ReWordApi get() {
        return m102761b((Context) this.f109369a.get(), (Preferences) this.f109370b.get());
    }
}
