package com.kursx.smartbook.books;

import android.view.View;
import android.widget.TextView;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.server.Backends;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.FileSystemStateManager;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.interfaces.BookSitesInitializer;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, m150671d2 = {"Lcom/kursx/smartbook/books/BookSitesInitializerImpl;", "Lcom/kursx/smartbook/shared/interfaces/BookSitesInitializer;", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "regionManager", "Lcom/kursx/smartbook/shared/FileSystemStateManager;", "fileSystemStateManager", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/server/Backends;", "backends", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "<init>", "(Lcom/kursx/smartbook/shared/RegionManagerImpl;Lcom/kursx/smartbook/shared/FileSystemStateManager;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/server/Backends;Lcom/kursx/smartbook/shared/AnalyticsImpl;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/shared/routing/Router;)V", "Landroid/widget/TextView;", "smartBook", "gutenberg", "royalllib", "", "a", "(Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;)V", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/shared/FileSystemStateManager;", "c", "Lcom/kursx/smartbook/prefs/Preferences;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "e", "Lcom/kursx/smartbook/server/Backends;", "f", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "g", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "h", "Lcom/kursx/smartbook/shared/routing/Router;", "books_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class BookSitesInitializerImpl implements BookSitesInitializer {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final RegionManagerImpl regionManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final FileSystemStateManager fileSystemStateManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Backends backends;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final AnalyticsImpl analytics;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Router router;

    public BookSitesInitializerImpl(RegionManagerImpl regionManager, FileSystemStateManager fileSystemStateManager, Preferences prefs, FirebaseRemoteConfig remoteConfig, Backends backends, AnalyticsImpl analytics, PurchasesChecker purchasesChecker, Router router) {
        Intrinsics.m151744j(regionManager, "regionManager");
        Intrinsics.m151744j(fileSystemStateManager, "fileSystemStateManager");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(backends, "backends");
        Intrinsics.m151744j(analytics, "analytics");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(router, "router");
        this.regionManager = regionManager;
        this.fileSystemStateManager = fileSystemStateManager;
        this.prefs = prefs;
        this.remoteConfig = remoteConfig;
        this.backends = backends;
        this.analytics = analytics;
        this.purchasesChecker = purchasesChecker;
        this.router = router;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m100394e(BookSitesInitializerImpl bookSitesInitializerImpl, View view) {
        bookSitesInitializerImpl.fileSystemStateManager.m108287f();
        bookSitesInitializerImpl.router.mo104096a(bookSitesInitializerImpl.remoteConfig.m108300j(bookSitesInitializerImpl.backends.m106045n(), bookSitesInitializerImpl.purchasesChecker, bookSitesInitializerImpl.prefs), 1);
        bookSitesInitializerImpl.analytics.mo101014a("OPEN_SITE", TuplesKt.m150704a("site", "smart-book"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m100395f(BookSitesInitializerImpl bookSitesInitializerImpl, View view) {
        String str;
        String str2 = (String) CollectionsKt.m151152w0(Preferences.m104928r(bookSitesInitializerImpl.prefs, SBKey.PREFERRED_LANGUAGES.f112642c, null, 2, null));
        if (ArraysKt.m150978h0(LanguageStorage.INSTANCE.m108351b(), str2)) {
            str = "https://gutenberg.org/browse/languages/" + str2;
        } else {
            str = "https://gutenberg.org";
        }
        Router.DefaultImpls.m108933b(bookSitesInitializerImpl.router, str, null, 2, null);
        bookSitesInitializerImpl.analytics.mo101014a("OPEN_SITE", TuplesKt.m150704a("site", "gutenberg"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m100396g(BookSitesInitializerImpl bookSitesInitializerImpl, View view) {
        Router.DefaultImpls.m108933b(bookSitesInitializerImpl.router, "https://royallib.com", null, 2, null);
        bookSitesInitializerImpl.analytics.mo101014a("OPEN_SITE", TuplesKt.m150704a("site", "royallib"));
    }

    @Override // com.kursx.smartbook.shared.interfaces.BookSitesInitializer
    /* JADX INFO: renamed from: a */
    public void mo100397a(TextView smartBook, TextView gutenberg, TextView royalllib) {
        Intrinsics.m151744j(smartBook, "smartBook");
        Intrinsics.m151744j(gutenberg, "gutenberg");
        Intrinsics.m151744j(royalllib, "royalllib");
        smartBook.setPaintFlags(smartBook.getPaintFlags() | 8);
        gutenberg.setPaintFlags(gutenberg.getPaintFlags() | 8);
        royalllib.setPaintFlags(royalllib.getPaintFlags() | 8);
        if (this.regionManager.m108433o() && !this.regionManager.m108431m()) {
            ViewExtensionsKt.m108797r(royalllib);
        }
        smartBook.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.books.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BookSitesInitializerImpl.m100394e(this.f106341b, view);
            }
        });
        gutenberg.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.books.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BookSitesInitializerImpl.m100395f(this.f106343b, view);
            }
        });
        royalllib.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.books.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BookSitesInitializerImpl.m100396g(this.f106345b, view);
            }
        });
    }
}
