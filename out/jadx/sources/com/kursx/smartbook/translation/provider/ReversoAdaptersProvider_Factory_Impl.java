package com.kursx.smartbook.translation.provider;

import android.content.Context;
import android.os.Bundle;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.words.count.WordsCountViewModel;
import dagger.internal.DaggerGenerated;

/* JADX INFO: loaded from: classes13.dex */
@DaggerGenerated
public final class ReversoAdaptersProvider_Factory_Impl implements ReversoAdaptersProvider.Factory {

    /* JADX INFO: renamed from: a */
    private final C28464ReversoAdaptersProvider_Factory f120702a;

    @Override // com.kursx.smartbook.translation.provider.ReversoAdaptersProvider.Factory
    /* JADX INFO: renamed from: a */
    public ReversoAdaptersProvider mo99718a(Context context, Bundle bundle, ServerTranslation serverTranslation, WordsCountViewModel wordsCountViewModel) {
        return this.f120702a.m110598a(context, serverTranslation, bundle, wordsCountViewModel);
    }
}
