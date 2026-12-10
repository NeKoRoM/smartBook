package com.kursx.smartbook.translation;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes12.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class TranslationExceptionHandler_Factory implements Factory<TranslationExceptionHandler> {

    /* JADX INFO: loaded from: classes3.dex */
    private static final class InstanceHolder {

        /* JADX INFO: renamed from: a */
        private static final TranslationExceptionHandler_Factory f119922a = new TranslationExceptionHandler_Factory();
    }

    /* JADX INFO: renamed from: b */
    public static TranslationExceptionHandler m110085b() {
        return new TranslationExceptionHandler();
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public TranslationExceptionHandler get() {
        return m110085b();
    }
}
