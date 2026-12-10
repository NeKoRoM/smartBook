package com.kursx.smartbook.translation.provider;

import android.content.Context;
import android.os.Bundle;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.words.count.WordsCountViewModel;
import dagger.internal.DaggerGenerated;

/* JADX INFO: loaded from: classes.dex */
@DaggerGenerated
public final class YandexAdaptersProvider_Factory_Impl implements YandexAdaptersProvider.Factory {

    /* JADX INFO: renamed from: a */
    private final C28465YandexAdaptersProvider_Factory f120726a;

    @Override // com.kursx.smartbook.translation.provider.YandexAdaptersProvider.Factory
    /* JADX INFO: renamed from: a */
    public YandexAdaptersProvider mo99719a(Context context, Bundle bundle, ServerTranslation serverTranslation, WordsCountViewModel wordsCountViewModel) {
        return this.f120726a.m110609a(context, serverTranslation, bundle, wordsCountViewModel);
    }
}
