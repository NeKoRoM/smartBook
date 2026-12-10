package com.kursx.smartbook.dictionary.adapters;

import com.kursx.smartbook.dictionary.DictionaryMvpPresenter;
import com.kursx.smartbook.export.reword.ReWordDao;
import com.kursx.smartbook.prefs.Preferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ReWordDictionaryAdapter_Factory implements Factory<ReWordDictionaryAdapter> {

    /* JADX INFO: renamed from: a */
    private final Provider f108776a;

    /* JADX INFO: renamed from: b */
    private final Provider f108777b;

    /* JADX INFO: renamed from: c */
    private final Provider f108778c;

    /* JADX INFO: renamed from: b */
    public static ReWordDictionaryAdapter m102294b(DictionaryMvpPresenter dictionaryMvpPresenter, Preferences preferences, ReWordDao reWordDao) {
        return new ReWordDictionaryAdapter(dictionaryMvpPresenter, preferences, reWordDao);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ReWordDictionaryAdapter get() {
        return m102294b((DictionaryMvpPresenter) this.f108776a.get(), (Preferences) this.f108777b.get(), (ReWordDao) this.f108778c.get());
    }
}
