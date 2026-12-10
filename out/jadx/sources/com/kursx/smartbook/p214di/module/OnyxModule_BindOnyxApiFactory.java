package com.kursx.smartbook.p214di.module;

import com.kursx.smartbook.onyx.OnyxApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes12.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class OnyxModule_BindOnyxApiFactory implements Factory<OnyxApi> {

    /* JADX INFO: loaded from: classes4.dex */
    private static final class InstanceHolder {

        /* JADX INFO: renamed from: a */
        private static final OnyxModule_BindOnyxApiFactory f108424a = new OnyxModule_BindOnyxApiFactory();
    }

    /* JADX INFO: renamed from: a */
    public static OnyxApi m101988a() {
        return (OnyxApi) Preconditions.m143820e(OnyxModule.f108422a.m101985b());
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OnyxApi get() {
        return m101988a();
    }
}
