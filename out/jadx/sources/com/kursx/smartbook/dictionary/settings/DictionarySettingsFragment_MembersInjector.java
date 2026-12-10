package com.kursx.smartbook.dictionary.settings;

import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.SynchronizationPossibilities;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes3.dex */
@DaggerGenerated
@QualifierMetadata
public final class DictionarySettingsFragment_MembersInjector implements MembersInjector<DictionarySettingsFragment> {
    /* JADX INFO: renamed from: a */
    public static void m102428a(DictionarySettingsFragment dictionarySettingsFragment, DictionarySettingsManager dictionarySettingsManager) {
        dictionarySettingsFragment.dictionarySettings = dictionarySettingsManager;
    }

    /* JADX INFO: renamed from: b */
    public static void m102429b(DictionarySettingsFragment dictionarySettingsFragment, LanguageStorage languageStorage) {
        dictionarySettingsFragment.languageStorage = languageStorage;
    }

    /* JADX INFO: renamed from: c */
    public static void m102430c(DictionarySettingsFragment dictionarySettingsFragment, SynchronizationPossibilities synchronizationPossibilities) {
        dictionarySettingsFragment.synchronizationPossibilities = synchronizationPossibilities;
    }

    /* JADX INFO: renamed from: d */
    public static void m102431d(DictionarySettingsFragment dictionarySettingsFragment, WordsDao wordsDao) {
        dictionarySettingsFragment.wordsDao = wordsDao;
    }
}
