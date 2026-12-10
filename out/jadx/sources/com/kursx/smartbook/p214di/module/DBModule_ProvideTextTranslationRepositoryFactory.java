package com.kursx.smartbook.p214di.module;

import android.content.Context;
import com.kursx.smartbook.database.repository.TextTranslationRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DBModule_ProvideTextTranslationRepositoryFactory implements Factory<TextTranslationRepository> {

    /* JADX INFO: renamed from: a */
    private final Provider f108420a;

    /* JADX INFO: renamed from: b */
    public static TextTranslationRepository m101980b(Context context) {
        return (TextTranslationRepository) Preconditions.m143820e(DBModule.f108387a.m101932x(context));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public TextTranslationRepository get() {
        return m101980b((Context) this.f108420a.get());
    }
}
