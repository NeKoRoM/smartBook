package com.kursx.smartbook.home.p216vm;

import android.content.Context;
import com.kursx.smartbook.ads.Ads;
import com.kursx.smartbook.auth.UserEmailProvider;
import com.kursx.smartbook.common.RegionManager;
import com.kursx.smartbook.home.RatingManager;
import com.kursx.smartbook.home.ShortcutManagerController;
import com.kursx.smartbook.home.adapter.HomeAdapter;
import com.kursx.smartbook.home.p216vm.mapper.BookmarkItemMapper;
import com.kursx.smartbook.home.p216vm.mapper.InnovationItemMapper;
import com.kursx.smartbook.home.p216vm.processor.RafflesProcessor;
import com.kursx.smartbook.load.DefaultBooks;
import com.kursx.smartbook.news.UpdatesPrefs;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.repository.NotificationsRepository;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.Backends;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.DeepLinkFlow;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.UpdatesManager;
import com.kursx.smartbook.shared.routing.Router;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: renamed from: com.kursx.smartbook.home.vm.HomeViewModel_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes14.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C28442HomeViewModel_Factory {

    /* JADX INFO: renamed from: A */
    private final Provider f110338A;

    /* JADX INFO: renamed from: B */
    private final Provider f110339B;

    /* JADX INFO: renamed from: C */
    private final Provider f110340C;

    /* JADX INFO: renamed from: a */
    private final Provider f110341a;

    /* JADX INFO: renamed from: b */
    private final Provider f110342b;

    /* JADX INFO: renamed from: c */
    private final Provider f110343c;

    /* JADX INFO: renamed from: d */
    private final Provider f110344d;

    /* JADX INFO: renamed from: e */
    private final Provider f110345e;

    /* JADX INFO: renamed from: f */
    private final Provider f110346f;

    /* JADX INFO: renamed from: g */
    private final Provider f110347g;

    /* JADX INFO: renamed from: h */
    private final Provider f110348h;

    /* JADX INFO: renamed from: i */
    private final Provider f110349i;

    /* JADX INFO: renamed from: j */
    private final Provider f110350j;

    /* JADX INFO: renamed from: k */
    private final Provider f110351k;

    /* JADX INFO: renamed from: l */
    private final Provider f110352l;

    /* JADX INFO: renamed from: m */
    private final Provider f110353m;

    /* JADX INFO: renamed from: n */
    private final Provider f110354n;

    /* JADX INFO: renamed from: o */
    private final Provider f110355o;

    /* JADX INFO: renamed from: p */
    private final Provider f110356p;

    /* JADX INFO: renamed from: q */
    private final Provider f110357q;

    /* JADX INFO: renamed from: r */
    private final Provider f110358r;

    /* JADX INFO: renamed from: s */
    private final Provider f110359s;

    /* JADX INFO: renamed from: t */
    private final Provider f110360t;

    /* JADX INFO: renamed from: u */
    private final Provider f110361u;

    /* JADX INFO: renamed from: v */
    private final Provider f110362v;

    /* JADX INFO: renamed from: w */
    private final Provider f110363w;

    /* JADX INFO: renamed from: x */
    private final Provider f110364x;

    /* JADX INFO: renamed from: y */
    private final Provider f110365y;

    /* JADX INFO: renamed from: z */
    private final Provider f110366z;

    /* JADX INFO: renamed from: b */
    public static HomeViewModel m103524b(Context context, BookmarksDao bookmarksDao, BooksDao booksDao, ReadingTimeRepository readingTimeRepository, HomeAdapter homeAdapter, DefaultBooks defaultBooks, Preferences preferences, Router router, StringResource stringResource, DatabaseHelper databaseHelper, NotificationsRepository notificationsRepository, UpdatesPrefs updatesPrefs, FirebaseRemoteConfig firebaseRemoteConfig, Backends backends, PurchasesChecker purchasesChecker, UpdatesManager updatesManager, NetworkManager networkManager, UserEmailProvider userEmailProvider, Ads ads, ShortcutManagerController shortcutManagerController, BookmarkItemMapper bookmarkItemMapper, InnovationItemMapper innovationItemMapper, AnalyticsImpl analyticsImpl, BookStatisticsRepository bookStatisticsRepository, RatingManager ratingManager, RafflesProcessor rafflesProcessor, RegionManager regionManager, Profile profile, DeepLinkFlow deepLinkFlow) {
        return new HomeViewModel(context, bookmarksDao, booksDao, readingTimeRepository, homeAdapter, defaultBooks, preferences, router, stringResource, databaseHelper, notificationsRepository, updatesPrefs, firebaseRemoteConfig, backends, purchasesChecker, updatesManager, networkManager, userEmailProvider, ads, shortcutManagerController, bookmarkItemMapper, innovationItemMapper, analyticsImpl, bookStatisticsRepository, ratingManager, rafflesProcessor, regionManager, profile, deepLinkFlow);
    }

    /* JADX INFO: renamed from: a */
    public HomeViewModel m103525a() {
        return m103524b((Context) this.f110341a.get(), (BookmarksDao) this.f110342b.get(), (BooksDao) this.f110343c.get(), (ReadingTimeRepository) this.f110344d.get(), (HomeAdapter) this.f110345e.get(), (DefaultBooks) this.f110346f.get(), (Preferences) this.f110347g.get(), (Router) this.f110348h.get(), (StringResource) this.f110349i.get(), (DatabaseHelper) this.f110350j.get(), (NotificationsRepository) this.f110351k.get(), (UpdatesPrefs) this.f110352l.get(), (FirebaseRemoteConfig) this.f110353m.get(), (Backends) this.f110354n.get(), (PurchasesChecker) this.f110355o.get(), (UpdatesManager) this.f110356p.get(), (NetworkManager) this.f110357q.get(), (UserEmailProvider) this.f110358r.get(), (Ads) this.f110359s.get(), (ShortcutManagerController) this.f110360t.get(), (BookmarkItemMapper) this.f110361u.get(), (InnovationItemMapper) this.f110362v.get(), (AnalyticsImpl) this.f110363w.get(), (BookStatisticsRepository) this.f110364x.get(), (RatingManager) this.f110365y.get(), (RafflesProcessor) this.f110366z.get(), (RegionManager) this.f110338A.get(), (Profile) this.f110339B.get(), (DeepLinkFlow) this.f110340C.get());
    }
}
