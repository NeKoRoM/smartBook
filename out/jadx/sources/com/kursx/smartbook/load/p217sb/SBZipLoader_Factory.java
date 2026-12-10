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
public final class SBZipLoader_Factory implements Factory<SBZipLoader> {

    /* JADX INFO: renamed from: a */
    private final Provider f111217a;

    /* JADX INFO: renamed from: b */
    private final Provider f111218b;

    /* JADX INFO: renamed from: c */
    private final Provider f111219c;

    /* JADX INFO: renamed from: d */
    private final Provider f111220d;

    /* JADX INFO: renamed from: e */
    private final Provider f111221e;

    /* JADX INFO: renamed from: f */
    private final Provider f111222f;

    /* JADX INFO: renamed from: g */
    private final Provider f111223g;

    /* JADX INFO: renamed from: h */
    private final Provider f111224h;

    /* JADX INFO: renamed from: b */
    public static SBZipLoader m104082b(Router router, NetworkManager networkManager, FilesManager filesManager, FirebaseRemoteConfig firebaseRemoteConfig, Server server, StringResource stringResource, BookStatisticsRepository bookStatisticsRepository, Backends backends) {
        return new SBZipLoader(router, networkManager, filesManager, firebaseRemoteConfig, server, stringResource, bookStatisticsRepository, backends);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public SBZipLoader get() {
        return m104082b((Router) this.f111217a.get(), (NetworkManager) this.f111218b.get(), (FilesManager) this.f111219c.get(), (FirebaseRemoteConfig) this.f111220d.get(), (Server) this.f111221e.get(), (StringResource) this.f111222f.get(), (BookStatisticsRepository) this.f111223g.get(), (Backends) this.f111224h.get());
    }
}
