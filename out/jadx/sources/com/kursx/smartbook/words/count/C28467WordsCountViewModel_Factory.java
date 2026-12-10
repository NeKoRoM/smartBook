package com.kursx.smartbook.words.count;

import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.DatabaseHelper;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.serialization.json.Json;

/* JADX INFO: renamed from: com.kursx.smartbook.words.count.WordsCountViewModel_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes8.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C28467WordsCountViewModel_Factory {

    /* JADX INFO: renamed from: a */
    private final Provider f121662a;

    /* JADX INFO: renamed from: b */
    private final Provider f121663b;

    /* JADX INFO: renamed from: c */
    private final Provider f121664c;

    /* JADX INFO: renamed from: b */
    public static WordsCountViewModel m111212b(FilesManager filesManager, DatabaseHelper databaseHelper, Json json) {
        return new WordsCountViewModel(filesManager, databaseHelper, json);
    }

    /* JADX INFO: renamed from: a */
    public WordsCountViewModel m111213a() {
        return m111212b((FilesManager) this.f121662a.get(), (DatabaseHelper) this.f121663b.get(), (Json) this.f121664c.get());
    }
}
