package com.kursx.smartbook.export.reword;

import android.content.Context;
import com.kursx.smartbook.prefs.Preferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes10.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ReWordDao_Factory implements Factory<ReWordDao> {

    /* JADX INFO: renamed from: a */
    private final Provider f109375a;

    /* JADX INFO: renamed from: b */
    private final Provider f109376b;

    /* JADX INFO: renamed from: c */
    private final Provider f109377c;

    /* JADX INFO: renamed from: b */
    public static ReWordDao m102765b(Context context, Preferences preferences, ReWordApi reWordApi) {
        return new ReWordDao(context, preferences, reWordApi);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ReWordDao get() {
        return m102765b((Context) this.f109375a.get(), (Preferences) this.f109376b.get(), (ReWordApi) this.f109377c.get());
    }
}
