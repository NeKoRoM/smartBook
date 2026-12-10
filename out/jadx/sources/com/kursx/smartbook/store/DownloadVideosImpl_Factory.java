package com.kursx.smartbook.store;

import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.server.api.TranslatorApiProvider;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.QuestionLinksImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DownloadVideosImpl_Factory implements Factory<DownloadVideosImpl> {

    /* JADX INFO: renamed from: a */
    private final Provider f118883a;

    /* JADX INFO: renamed from: b */
    private final Provider f118884b;

    /* JADX INFO: renamed from: c */
    private final Provider f118885c;

    /* JADX INFO: renamed from: d */
    private final Provider f118886d;

    /* JADX INFO: renamed from: e */
    private final Provider f118887e;

    /* JADX INFO: renamed from: b */
    public static DownloadVideosImpl m109299b(TranslatorApiProvider translatorApiProvider, DirectoriesManager directoriesManager, FirebaseRemoteConfig firebaseRemoteConfig, AnalyticsImpl analyticsImpl, QuestionLinksImpl questionLinksImpl) {
        return new DownloadVideosImpl(translatorApiProvider, directoriesManager, firebaseRemoteConfig, analyticsImpl, questionLinksImpl);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public DownloadVideosImpl get() {
        return m109299b((TranslatorApiProvider) this.f118883a.get(), (DirectoriesManager) this.f118884b.get(), (FirebaseRemoteConfig) this.f118885c.get(), (AnalyticsImpl) this.f118886d.get(), (QuestionLinksImpl) this.f118887e.get());
    }
}
