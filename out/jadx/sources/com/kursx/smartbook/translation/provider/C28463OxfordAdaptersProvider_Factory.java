package com.kursx.smartbook.translation.provider;

import android.content.Context;
import android.os.Bundle;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.Server;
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

/* JADX INFO: renamed from: com.kursx.smartbook.translation.provider.OxfordAdaptersProvider_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C28463OxfordAdaptersProvider_Factory {

    /* JADX INFO: renamed from: a */
    private final Provider f120669a;

    /* JADX INFO: renamed from: b */
    private final Provider f120670b;

    /* JADX INFO: renamed from: c */
    private final Provider f120671c;

    /* JADX INFO: renamed from: d */
    private final Provider f120672d;

    /* JADX INFO: renamed from: e */
    private final Provider f120673e;

    /* JADX INFO: renamed from: f */
    private final Provider f120674f;

    /* JADX INFO: renamed from: g */
    private final Provider f120675g;

    /* JADX INFO: renamed from: h */
    private final Provider f120676h;

    /* JADX INFO: renamed from: b */
    public static OxfordAdaptersProvider m110582b(Context context, ServerTranslation serverTranslation, Bundle bundle, WordsCountViewModel wordsCountViewModel, CoroutineScope coroutineScope, Colors colors, Server server, IFonts iFonts, Router router, Preferences preferences, Provider provider, KnownWordsRepository knownWordsRepository) {
        return new OxfordAdaptersProvider(context, serverTranslation, bundle, wordsCountViewModel, coroutineScope, colors, server, iFonts, router, preferences, provider, knownWordsRepository);
    }

    /* JADX INFO: renamed from: a */
    public OxfordAdaptersProvider m110583a(Context context, ServerTranslation serverTranslation, Bundle bundle, WordsCountViewModel wordsCountViewModel) {
        return m110582b(context, serverTranslation, bundle, wordsCountViewModel, (CoroutineScope) this.f120669a.get(), (Colors) this.f120670b.get(), (Server) this.f120671c.get(), (IFonts) this.f120672d.get(), (Router) this.f120673e.get(), (Preferences) this.f120674f.get(), this.f120675g, (KnownWordsRepository) this.f120676h.get());
    }
}
