package com.kursx.smartbook.server.reverso;

import com.kursx.smartbook.database.repository.NotTranslatableRepository;
import com.kursx.smartbook.database.repository.OfflineTranslationRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.api.TranslatorApiProvider;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.StringResource;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ReversoTranslator_Factory implements Factory<ReversoTranslator> {

    /* JADX INFO: renamed from: a */
    private final Provider f114982a;

    /* JADX INFO: renamed from: b */
    private final Provider f114983b;

    /* JADX INFO: renamed from: c */
    private final Provider f114984c;

    /* JADX INFO: renamed from: d */
    private final Provider f114985d;

    /* JADX INFO: renamed from: e */
    private final Provider f114986e;

    /* JADX INFO: renamed from: f */
    private final Provider f114987f;

    /* JADX INFO: renamed from: g */
    private final Provider f114988g;

    /* JADX INFO: renamed from: h */
    private final Provider f114989h;

    /* JADX INFO: renamed from: i */
    private final Provider f114990i;

    /* JADX INFO: renamed from: j */
    private final Provider f114991j;

    /* JADX INFO: renamed from: k */
    private final Provider f114992k;

    /* JADX INFO: renamed from: b */
    public static ReversoTranslator m106508b(CoroutineScope coroutineScope, TranslatorApiProvider translatorApiProvider, OfflineTranslationRepository offlineTranslationRepository, Server server, LanguageStorage languageStorage, NetworkManager networkManager, StringResource stringResource, NotTranslatableRepository notTranslatableRepository, PurchasesChecker purchasesChecker, EncrDataImpl encrDataImpl, Preferences preferences) {
        return new ReversoTranslator(coroutineScope, translatorApiProvider, offlineTranslationRepository, server, languageStorage, networkManager, stringResource, notTranslatableRepository, purchasesChecker, encrDataImpl, preferences);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ReversoTranslator get() {
        return m106508b((CoroutineScope) this.f114982a.get(), (TranslatorApiProvider) this.f114983b.get(), (OfflineTranslationRepository) this.f114984c.get(), (Server) this.f114985d.get(), (LanguageStorage) this.f114986e.get(), (NetworkManager) this.f114987f.get(), (StringResource) this.f114988g.get(), (NotTranslatableRepository) this.f114989h.get(), (PurchasesChecker) this.f114990i.get(), (EncrDataImpl) this.f114991j.get(), (Preferences) this.f114992k.get());
    }
}
