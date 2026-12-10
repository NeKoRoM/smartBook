package com.kursx.smartbook.p214di.module;

import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.ServerImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ServerModule_ProvideServerFactory implements Factory<Server> {

    /* JADX INFO: renamed from: a */
    private final Provider f108443a;

    /* JADX INFO: renamed from: b */
    public static Server m102026b(ServerImpl serverImpl) {
        return (Server) Preconditions.m143820e(ServerModule.f108425a.m102004o(serverImpl));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Server get() {
        return m102026b((ServerImpl) this.f108443a.get());
    }
}
