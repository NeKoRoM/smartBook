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

/* JADX INFO: renamed from: com.kursx.smartbook.translation.provider.GoogleWordAdaptersProvider_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C28462GoogleWordAdaptersProvider_Factory {

    /* JADX INFO: renamed from: a */
    private final Provider f120644a;

    /* JADX INFO: renamed from: b */
    private final Provider f120645b;

    /* JADX INFO: renamed from: c */
    private final Provider f120646c;

    /* JADX INFO: renamed from: d */
    private final Provider f120647d;

    /* JADX INFO: renamed from: e */
    private final Provider f120648e;

    /* JADX INFO: renamed from: f */
    private final Provider f120649f;

    /* JADX INFO: renamed from: g */
    private final Provider f120650g;

    /* JADX INFO: renamed from: b */
    public static GoogleWordAdaptersProvider m110569b(Context context, ServerTranslation serverTranslation, Bundle bundle, WordsCountViewModel wordsCountViewModel, CoroutineScope coroutineScope, Preferences preferences, IFonts iFonts, Colors colors, Router router, KnownWordsRepository knownWordsRepository, Provider provider) {
        return new GoogleWordAdaptersProvider(context, serverTranslation, bundle, wordsCountViewModel, coroutineScope, preferences, iFonts, colors, router, knownWordsRepository, provider);
    }

    /* JADX INFO: renamed from: a */
    public GoogleWordAdaptersProvider m110570a(Context context, ServerTranslation serverTranslation, Bundle bundle, WordsCountViewModel wordsCountViewModel) {
        return m110569b(context, serverTranslation, bundle, wordsCountViewModel, (CoroutineScope) this.f120644a.get(), (Preferences) this.f120645b.get(), (IFonts) this.f120646c.get(), (Colors) this.f120647d.get(), (Router) this.f120648e.get(), (KnownWordsRepository) this.f120649f.get(), this.f120650g);
    }
}
