package com.kursx.smartbook.translation.provider;

import android.content.Context;
import android.os.Bundle;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.words.count.WordsCountViewModel;
import dagger.internal.DaggerGenerated;

/* JADX INFO: loaded from: classes11.dex */
@DaggerGenerated
public final class OxfordAdaptersProvider_Factory_Impl implements OxfordAdaptersProvider.Factory {

    /* JADX INFO: renamed from: a */
    private final C28463OxfordAdaptersProvider_Factory f120677a;

    @Override // com.kursx.smartbook.translation.provider.OxfordAdaptersProvider.Factory
    /* JADX INFO: renamed from: a */
    public OxfordAdaptersProvider mo99717a(Context context, Bundle bundle, ServerTranslation serverTranslation, WordsCountViewModel wordsCountViewModel) {
        return this.f120677a.m110583a(context, serverTranslation, bundle, wordsCountViewModel);
    }
}
