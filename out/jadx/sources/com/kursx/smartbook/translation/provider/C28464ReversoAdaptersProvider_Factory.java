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

/* JADX INFO: renamed from: com.kursx.smartbook.translation.provider.ReversoAdaptersProvider_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes8.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C28464ReversoAdaptersProvider_Factory {

    /* JADX INFO: renamed from: a */
    private final Provider f120695a;

    /* JADX INFO: renamed from: b */
    private final Provider f120696b;

    /* JADX INFO: renamed from: c */
    private final Provider f120697c;

    /* JADX INFO: renamed from: d */
    private final Provider f120698d;

    /* JADX INFO: renamed from: e */
    private final Provider f120699e;

    /* JADX INFO: renamed from: f */
    private final Provider f120700f;

    /* JADX INFO: renamed from: g */
    private final Provider f120701g;

    /* JADX INFO: renamed from: b */
    public static ReversoAdaptersProvider m110597b(Context context, ServerTranslation serverTranslation, Bundle bundle, WordsCountViewModel wordsCountViewModel, CoroutineScope coroutineScope, IFonts iFonts, Colors colors, Router router, Preferences preferences, Provider provider, KnownWordsRepository knownWordsRepository) {
        return new ReversoAdaptersProvider(context, serverTranslation, bundle, wordsCountViewModel, coroutineScope, iFonts, colors, router, preferences, provider, knownWordsRepository);
    }

    /* JADX INFO: renamed from: a */
    public ReversoAdaptersProvider m110598a(Context context, ServerTranslation serverTranslation, Bundle bundle, WordsCountViewModel wordsCountViewModel) {
        return m110597b(context, serverTranslation, bundle, wordsCountViewModel, (CoroutineScope) this.f120695a.get(), (IFonts) this.f120696b.get(), (Colors) this.f120697c.get(), (Router) this.f120698d.get(), (Preferences) this.f120699e.get(), this.f120700f, (KnownWordsRepository) this.f120701g.get());
    }
}
