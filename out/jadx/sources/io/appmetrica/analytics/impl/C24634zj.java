package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.identifiers.SdkIdentifiers;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleRemoteConfig;
import io.appmetrica.analytics.modulesapi.internal.service.RemoteConfigMetaInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.zj */
/* JADX INFO: loaded from: classes8.dex */
public final class C24634zj implements ModuleRemoteConfig {

    /* JADX INFO: renamed from: a */
    public final SdkIdentifiers f166078a;

    /* JADX INFO: renamed from: b */
    public final RemoteConfigMetaInfo f166079b;

    /* JADX INFO: renamed from: c */
    public final Object f166080c;

    public C24634zj(@NotNull SdkIdentifiers sdkIdentifiers, @NotNull RemoteConfigMetaInfo remoteConfigMetaInfo, Object obj) {
        this.f166078a = sdkIdentifiers;
        this.f166079b = remoteConfigMetaInfo;
        this.f166080c = obj;
    }

    /* JADX INFO: renamed from: a */
    public static C24634zj m145997a(C24634zj c24634zj, SdkIdentifiers sdkIdentifiers, RemoteConfigMetaInfo remoteConfigMetaInfo, Object obj, int i3, Object obj2) {
        if ((i3 & 1) != 0) {
            sdkIdentifiers = c24634zj.f166078a;
        }
        if ((i3 & 2) != 0) {
            remoteConfigMetaInfo = c24634zj.f166079b;
        }
        if ((i3 & 4) != 0) {
            obj = c24634zj.f166080c;
        }
        c24634zj.getClass();
        return new C24634zj(sdkIdentifiers, remoteConfigMetaInfo, obj);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final SdkIdentifiers m145998a() {
        return this.f166078a;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C24634zj m145999a(@NotNull SdkIdentifiers sdkIdentifiers, @NotNull RemoteConfigMetaInfo remoteConfigMetaInfo, Object obj) {
        return new C24634zj(sdkIdentifiers, remoteConfigMetaInfo, obj);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final RemoteConfigMetaInfo m146000b() {
        return this.f166079b;
    }

    /* JADX INFO: renamed from: c */
    public final Object m146001c() {
        return this.f166080c;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C24634zj)) {
            return false;
        }
        C24634zj c24634zj = (C24634zj) obj;
        return Intrinsics.m151739e(this.f166078a, c24634zj.f166078a) && Intrinsics.m151739e(this.f166079b, c24634zj.f166079b) && Intrinsics.m151739e(this.f166080c, c24634zj.f166080c);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ModuleRemoteConfig
    public final Object getFeaturesConfig() {
        return this.f166080c;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ModuleRemoteConfig
    @NotNull
    public final SdkIdentifiers getIdentifiers() {
        return this.f166078a;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ModuleRemoteConfig
    @NotNull
    public final RemoteConfigMetaInfo getRemoteConfigMetaInfo() {
        return this.f166079b;
    }

    public final int hashCode() {
        int iHashCode = (this.f166079b.hashCode() + (this.f166078a.hashCode() * 31)) * 31;
        Object obj = this.f166080c;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    @NotNull
    public final String toString() {
        return "ServiceModuleRemoteConfigModel(identifiers=" + this.f166078a + ", remoteConfigMetaInfo=" + this.f166079b + ", featuresConfig=" + this.f166080c + ')';
    }
}
