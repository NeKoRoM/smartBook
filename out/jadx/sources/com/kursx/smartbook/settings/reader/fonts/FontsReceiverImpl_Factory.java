package com.kursx.smartbook.settings.reader.fonts;

import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.server.api.TranslatorApiProvider;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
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
public final class FontsReceiverImpl_Factory implements Factory<FontsReceiverImpl> {

    /* JADX INFO: renamed from: a */
    private final Provider f116569a;

    /* JADX INFO: renamed from: b */
    private final Provider f116570b;

    /* JADX INFO: renamed from: c */
    private final Provider f116571c;

    /* JADX INFO: renamed from: d */
    private final Provider f116572d;

    /* JADX INFO: renamed from: b */
    public static FontsReceiverImpl m107717b(DirectoriesManager directoriesManager, CoroutineScope coroutineScope, FirebaseRemoteConfig firebaseRemoteConfig, TranslatorApiProvider translatorApiProvider) {
        return new FontsReceiverImpl(directoriesManager, coroutineScope, firebaseRemoteConfig, translatorApiProvider);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public FontsReceiverImpl get() {
        return m107717b((DirectoriesManager) this.f116569a.get(), (CoroutineScope) this.f116570b.get(), (FirebaseRemoteConfig) this.f116571c.get(), (TranslatorApiProvider) this.f116572d.get());
    }
}
