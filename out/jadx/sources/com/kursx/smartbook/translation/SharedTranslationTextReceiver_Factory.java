package com.kursx.smartbook.translation;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class SharedTranslationTextReceiver_Factory implements Factory<SharedTranslationTextReceiver> {

    private static final class InstanceHolder {

        /* JADX INFO: renamed from: a */
        private static final SharedTranslationTextReceiver_Factory f119868a = new SharedTranslationTextReceiver_Factory();
    }

    /* JADX INFO: renamed from: b */
    public static SharedTranslationTextReceiver m110050b() {
        return new SharedTranslationTextReceiver();
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public SharedTranslationTextReceiver get() {
        return m110050b();
    }
}
