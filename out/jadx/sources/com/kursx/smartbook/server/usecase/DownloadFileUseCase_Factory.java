package com.kursx.smartbook.server.usecase;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DownloadFileUseCase_Factory implements Factory<DownloadFileUseCase> {

    /* JADX INFO: loaded from: classes11.dex */
    private static final class InstanceHolder {

        /* JADX INFO: renamed from: a */
        private static final DownloadFileUseCase_Factory f115152a = new DownloadFileUseCase_Factory();
    }

    /* JADX INFO: renamed from: b */
    public static DownloadFileUseCase m106571b() {
        return new DownloadFileUseCase();
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public DownloadFileUseCase get() {
        return m106571b();
    }
}
