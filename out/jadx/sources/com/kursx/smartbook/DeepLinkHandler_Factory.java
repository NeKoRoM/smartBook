package com.kursx.smartbook;

import com.kursx.smartbook.home.raffle.ReceiveRaffles;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.shared.DeepLinkFlow;
import com.kursx.smartbook.shared.RegionManagerImpl;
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
public final class DeepLinkHandler_Factory implements Factory<DeepLinkHandler> {

    /* JADX INFO: renamed from: a */
    private final Provider f105402a;

    /* JADX INFO: renamed from: b */
    private final Provider f105403b;

    /* JADX INFO: renamed from: c */
    private final Provider f105404c;

    /* JADX INFO: renamed from: d */
    private final Provider f105405d;

    /* JADX INFO: renamed from: e */
    private final Provider f105406e;

    /* JADX INFO: renamed from: b */
    public static DeepLinkHandler m99916b(DeepLinkFlow deepLinkFlow, BookmarksDao bookmarksDao, Router router, RegionManagerImpl regionManagerImpl, ReceiveRaffles receiveRaffles) {
        return new DeepLinkHandler(deepLinkFlow, bookmarksDao, router, regionManagerImpl, receiveRaffles);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public DeepLinkHandler get() {
        return m99916b((DeepLinkFlow) this.f105402a.get(), (BookmarksDao) this.f105403b.get(), (Router) this.f105404c.get(), (RegionManagerImpl) this.f105405d.get(), (ReceiveRaffles) this.f105406e.get());
    }
}
