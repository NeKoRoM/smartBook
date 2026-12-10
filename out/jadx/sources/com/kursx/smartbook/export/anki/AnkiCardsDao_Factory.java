package com.kursx.smartbook.export.anki;

import android.content.Context;
import com.kursx.smartbook.prefs.Preferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class AnkiCardsDao_Factory implements Factory<AnkiCardsDao> {

    /* JADX INFO: renamed from: a */
    private final Provider f109254a;

    /* JADX INFO: renamed from: b */
    private final Provider f109255b;

    /* JADX INFO: renamed from: c */
    private final Provider f109256c;

    /* JADX INFO: renamed from: b */
    public static AnkiCardsDao m102694b(Context context, AnkiApi ankiApi, Preferences preferences) {
        return new AnkiCardsDao(context, ankiApi, preferences);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AnkiCardsDao get() {
        return m102694b((Context) this.f109254a.get(), (AnkiApi) this.f109255b.get(), (Preferences) this.f109256c.get());
    }
}
