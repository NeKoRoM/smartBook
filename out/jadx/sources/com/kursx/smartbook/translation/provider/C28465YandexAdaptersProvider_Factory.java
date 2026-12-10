package com.kursx.smartbook.translation.provider;

import android.content.Context;
import android.os.Bundle;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.shared.IFonts;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.words.count.WordsCountViewModel;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: com.kursx.smartbook.translation.provider.YandexAdaptersProvider_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C28465YandexAdaptersProvider_Factory {

    /* JADX INFO: renamed from: a */
    private final Provider f120719a;

    /* JADX INFO: renamed from: b */
    private final Provider f120720b;

    /* JADX INFO: renamed from: c */
    private final Provider f120721c;

    /* JADX INFO: renamed from: d */
    private final Provider f120722d;

    /* JADX INFO: renamed from: e */
    private final Provider f120723e;

    /* JADX INFO: renamed from: f */
    private final Provider f120724f;

    /* JADX INFO: renamed from: g */
    private final Provider f120725g;

    /* JADX INFO: renamed from: b */
    public static YandexAdaptersProvider m110608b(Context context, ServerTranslation serverTranslation, Bundle bundle, WordsCountViewModel wordsCountViewModel, CoroutineScope coroutineScope, Preferences preferences, IFonts iFonts, Colors colors, Router router, Provider provider, KnownWordsRepository knownWordsRepository) {
        return new YandexAdaptersProvider(context, serverTranslation, bundle, wordsCountViewModel, coroutineScope, preferences, iFonts, colors, router, provider, knownWordsRepository);
    }

    /* JADX INFO: renamed from: a */
    public YandexAdaptersProvider m110609a(Context context, ServerTranslation serverTranslation, Bundle bundle, WordsCountViewModel wordsCountViewModel) {
        return m110608b(context, serverTranslation, bundle, wordsCountViewModel, (CoroutineScope) this.f120719a.get(), (Preferences) this.f120720b.get(), (IFonts) this.f120721c.get(), (Colors) this.f120722d.get(), (Router) this.f120723e.get(), this.f120724f, (KnownWordsRepository) this.f120725g.get());
    }
}
