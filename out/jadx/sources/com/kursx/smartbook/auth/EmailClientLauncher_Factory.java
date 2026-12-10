package com.kursx.smartbook.auth;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes9.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class EmailClientLauncher_Factory implements Factory<EmailClientLauncher> {

    /* JADX INFO: loaded from: classes13.dex */
    private static final class InstanceHolder {

        /* JADX INFO: renamed from: a */
        private static final EmailClientLauncher_Factory f105763a = new EmailClientLauncher_Factory();
    }

    /* JADX INFO: renamed from: b */
    public static EmailClientLauncher m100128b() {
        return new EmailClientLauncher();
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public EmailClientLauncher get() {
        return m100128b();
    }
}
