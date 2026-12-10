package com.kursx.smartbook.p214di.module;

import com.kursx.smartbook.onyx.EInkApi;
import com.kursx.smartbook.onyx.OnyxApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes14.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class OnyxModule_BindEInkApiFactory implements Factory<EInkApi> {

    /* JADX INFO: renamed from: a */
    private final Provider f108423a;

    /* JADX INFO: renamed from: a */
    public static EInkApi m101986a(OnyxApi onyxApi) {
        return (EInkApi) Preconditions.m143820e(OnyxModule.f108422a.m101984a(onyxApi));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public EInkApi get() {
        return m101986a((OnyxApi) this.f108423a.get());
    }
}
