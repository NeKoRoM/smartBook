package com.kursx.smartbook.dictionary.exportchoice;

import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.shared.dto.DictionaryOrderAndFiltersDto;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: renamed from: com.kursx.smartbook.dictionary.exportchoice.ExportChoiceViewModel_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C28440ExportChoiceViewModel_Factory {

    /* JADX INFO: renamed from: a */
    private final Provider f108914a;

    /* JADX INFO: renamed from: b */
    private final Provider f108915b;

    /* JADX INFO: renamed from: b */
    public static ExportChoiceViewModel m102376b(DictionaryOrderAndFiltersDto dictionaryOrderAndFiltersDto, DatabaseHelper databaseHelper, WordsDao wordsDao) {
        return new ExportChoiceViewModel(dictionaryOrderAndFiltersDto, databaseHelper, wordsDao);
    }

    /* JADX INFO: renamed from: a */
    public ExportChoiceViewModel m102377a(DictionaryOrderAndFiltersDto dictionaryOrderAndFiltersDto) {
        return m102376b(dictionaryOrderAndFiltersDto, (DatabaseHelper) this.f108914a.get(), (WordsDao) this.f108915b.get());
    }
}
