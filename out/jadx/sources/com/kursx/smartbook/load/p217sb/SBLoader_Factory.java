package com.kursx.smartbook.load.p217sb;

import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.server.Backends;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.routing.Router;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class SBLoader_Factory implements Factory<SBLoader> {

    /* JADX INFO: renamed from: a */
    private final Provider f111209a;

    /* JADX INFO: renamed from: b */
    private final Provider f111210b;

    /* JADX INFO: renamed from: c */
    private final Provider f111211c;

    /* JADX INFO: renamed from: d */
    private final Provider f111212d;

    /* JADX INFO: renamed from: e */
    private final Provider f111213e;

    /* JADX INFO: renamed from: f */
    private final Provider f111214f;

    /* JADX INFO: renamed from: g */
    private final Provider f111215g;

    /* JADX INFO: renamed from: h */
    private final Provider f111216h;

    /* JADX INFO: renamed from: b */
    public static SBLoader m104077b(Router router, NetworkManager networkManager, FilesManager filesManager, FirebaseRemoteConfig firebaseRemoteConfig, Server server, StringResource stringResource, BookStatisticsRepository bookStatisticsRepository, Backends backends) {
        return new SBLoader(router, networkManager, filesManager, firebaseRemoteConfig, server, stringResource, bookStatisticsRepository, backends);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public SBLoader get() {
        return m104077b((Router) this.f111209a.get(), (NetworkManager) this.f111210b.get(), (FilesManager) this.f111211c.get(), (FirebaseRemoteConfig) this.f111212d.get(), (Server) this.f111213e.get(), (StringResource) this.f111214f.get(), (BookStatisticsRepository) this.f111215g.get(), (Backends) this.f111216h.get());
    }
}
