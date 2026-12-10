package com.kursx.smartbook.server.p220ai.gpt;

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

/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ChatGptTextTranslator_Factory implements Factory<ChatGptTextTranslator> {

    /* JADX INFO: renamed from: a */
    private final Provider f114713a;

    /* JADX INFO: renamed from: b */
    private final Provider f114714b;

    /* JADX INFO: renamed from: c */
    private final Provider f114715c;

    /* JADX INFO: renamed from: d */
    private final Provider f114716d;

    /* JADX INFO: renamed from: e */
    private final Provider f114717e;

    /* JADX INFO: renamed from: f */
    private final Provider f114718f;

    /* JADX INFO: renamed from: g */
    private final Provider f114719g;

    /* JADX INFO: renamed from: h */
    private final Provider f114720h;

    /* JADX INFO: renamed from: b */
    public static ChatGptTextTranslator m106187b(ChatGptApi chatGptApi, EncrDataImpl encrDataImpl, Analytics analytics, NetworkManager networkManager, Preferences preferences, PurchasesChecker purchasesChecker, TextTranslationRepository textTranslationRepository, LanguageStorage languageStorage) {
        return new ChatGptTextTranslator(chatGptApi, encrDataImpl, analytics, networkManager, preferences, purchasesChecker, textTranslationRepository, languageStorage);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ChatGptTextTranslator get() {
        return m106187b((ChatGptApi) this.f114713a.get(), (EncrDataImpl) this.f114714b.get(), (Analytics) this.f114715c.get(), (NetworkManager) this.f114716d.get(), (Preferences) this.f114717e.get(), (PurchasesChecker) this.f114718f.get(), (TextTranslationRepository) this.f114719g.get(), (LanguageStorage) this.f114720h.get());
    }
}
