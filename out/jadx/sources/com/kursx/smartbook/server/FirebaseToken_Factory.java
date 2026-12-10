package com.kursx.smartbook.server;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes9.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class FirebaseToken_Factory implements Factory<FirebaseToken> {

    /* JADX INFO: loaded from: classes14.dex */
    private static final class InstanceHolder {

        /* JADX INFO: renamed from: a */
        private static final FirebaseToken_Factory f114475a = new FirebaseToken_Factory();
    }

    /* JADX INFO: renamed from: b */
    public static FirebaseToken m106061b() {
        return new FirebaseToken();
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public FirebaseToken get() {
        return m106061b();
    }
}
