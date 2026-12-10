package com.kursx.smartbook.server.p220ai.open.router;

import com.kursx.smartbook.common.Analytics;
import com.kursx.smartbook.database.repository.TextTranslationRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.PurchasesChecker;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class OpenRouterTextTranslator_Factory implements Factory<OpenRouterTextTranslator> {

    /* JADX INFO: renamed from: a */
    private final Provider f114727a;

    /* JADX INFO: renamed from: b */
    private final Provider f114728b;

    /* JADX INFO: renamed from: c */
    private final Provider f114729c;

    /* JADX INFO: renamed from: d */
    private final Provider f114730d;

    /* JADX INFO: renamed from: e */
    private final Provider f114731e;

    /* JADX INFO: renamed from: f */
    private final Provider f114732f;

    /* JADX INFO: renamed from: g */
    private final Provider f114733g;

    /* JADX INFO: renamed from: h */
    private final Provider f114734h;

    /* JADX INFO: renamed from: b */
    public static OpenRouterTextTranslator m106195b(OpenRouterApi openRouterApi, EncrDataImpl encrDataImpl, Analytics analytics, NetworkManager networkManager, Preferences preferences, PurchasesChecker purchasesChecker, TextTranslationRepository textTranslationRepository, LanguageStorage languageStorage) {
        return new OpenRouterTextTranslator(openRouterApi, encrDataImpl, analytics, networkManager, preferences, purchasesChecker, textTranslationRepository, languageStorage);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public OpenRouterTextTranslator get() {
        return m106195b((OpenRouterApi) this.f114727a.get(), (EncrDataImpl) this.f114728b.get(), (Analytics) this.f114729c.get(), (NetworkManager) this.f114730d.get(), (Preferences) this.f114731e.get(), (PurchasesChecker) this.f114732f.get(), (TextTranslationRepository) this.f114733g.get(), (LanguageStorage) this.f114734h.get());
    }
}
