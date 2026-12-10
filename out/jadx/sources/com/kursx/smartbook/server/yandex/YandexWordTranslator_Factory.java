package com.kursx.smartbook.server.yandex;

import com.kursx.smartbook.database.repository.OfflineTranslationRepository;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.shared.NetworkManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class YandexWordTranslator_Factory implements Factory<YandexWordTranslator> {

    /* JADX INFO: renamed from: a */
    private final Provider f115198a;

    /* JADX INFO: renamed from: b */
    private final Provider f115199b;

    /* JADX INFO: renamed from: c */
    private final Provider f115200c;

    /* JADX INFO: renamed from: d */
    private final Provider f115201d;

    /* JADX INFO: renamed from: b */
    public static YandexWordTranslator m106605b(CoroutineScope coroutineScope, OfflineTranslationRepository offlineTranslationRepository, Server server, NetworkManager networkManager) {
        return new YandexWordTranslator(coroutineScope, offlineTranslationRepository, server, networkManager);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public YandexWordTranslator get() {
        return m106605b((CoroutineScope) this.f115198a.get(), (OfflineTranslationRepository) this.f115199b.get(), (Server) this.f115200c.get(), (NetworkManager) this.f115201d.get());
    }
}
