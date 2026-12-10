package com.kursx.smartbook.export.anki;

import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.prefs.Preferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class AnkiExport_Factory implements Factory<AnkiExport> {

    /* JADX INFO: renamed from: a */
    private final Provider f109264a;

    /* JADX INFO: renamed from: b */
    private final Provider f109265b;

    /* JADX INFO: renamed from: c */
    private final Provider f109266c;

    /* JADX INFO: renamed from: b */
    public static AnkiExport m102701b(DatabaseHelper databaseHelper, Preferences preferences, AnkiApi ankiApi) {
        return new AnkiExport(databaseHelper, preferences, ankiApi);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AnkiExport get() {
        return m102701b((DatabaseHelper) this.f109264a.get(), (Preferences) this.f109265b.get(), (AnkiApi) this.f109266c.get());
    }
}
