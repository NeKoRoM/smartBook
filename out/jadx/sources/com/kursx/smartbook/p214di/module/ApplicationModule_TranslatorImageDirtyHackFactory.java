package com.kursx.smartbook.p214di.module;

import com.kursx.smartbook.server.TranslatorImageDirtyHack;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ApplicationModule_TranslatorImageDirtyHackFactory implements Factory<TranslatorImageDirtyHack> {

    /* JADX INFO: loaded from: classes6.dex */
    private static final class InstanceHolder {

        /* JADX INFO: renamed from: a */
        private static final ApplicationModule_TranslatorImageDirtyHackFactory f108381a = new ApplicationModule_TranslatorImageDirtyHackFactory();
    }

    /* JADX INFO: renamed from: b */
    public static TranslatorImageDirtyHack m101895b() {
        return (TranslatorImageDirtyHack) Preconditions.m143820e(ApplicationModule.f108372a.m101878h());
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public TranslatorImageDirtyHack get() {
        return m101895b();
    }
}
