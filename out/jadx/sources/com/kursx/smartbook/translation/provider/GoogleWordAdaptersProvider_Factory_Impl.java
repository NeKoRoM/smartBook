package com.kursx.smartbook.translation.provider;

import android.content.Context;
import android.os.Bundle;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.words.count.WordsCountViewModel;
import dagger.internal.DaggerGenerated;

/* JADX INFO: loaded from: classes11.dex */
@DaggerGenerated
public final class GoogleWordAdaptersProvider_Factory_Impl implements GoogleWordAdaptersProvider.Factory {

    /* JADX INFO: renamed from: a */
    private final C28462GoogleWordAdaptersProvider_Factory f120651a;

    @Override // com.kursx.smartbook.translation.provider.GoogleWordAdaptersProvider.Factory
    /* JADX INFO: renamed from: a */
    public GoogleWordAdaptersProvider mo99716a(Context context, Bundle bundle, ServerTranslation serverTranslation, WordsCountViewModel wordsCountViewModel) {
        return this.f120651a.m110570a(context, serverTranslation, bundle, wordsCountViewModel);
    }
}
