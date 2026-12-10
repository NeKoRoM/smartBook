package com.kursx.smartbook.books;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.json.C13832nb;
import com.kursx.smartbook.ads.banner.BannerAds;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0010\u001a\u00020\t8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00108\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u00069"}, m150671d2 = {"Lcom/kursx/smartbook/books/BookmarksActivity;", "Lcom/kursx/smartbook/shared/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/ads/banner/BannerAds;", "j", "Lcom/kursx/smartbook/ads/banner/BannerAds;", "u0", "()Lcom/kursx/smartbook/ads/banner/BannerAds;", "setAds", "(Lcom/kursx/smartbook/ads/banner/BannerAds;)V", AbstractC16378b.JSON_KEY_ADS, "Lcom/kursx/smartbook/common/files/FilesManager;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/common/files/FilesManager;", "getFilesManager", "()Lcom/kursx/smartbook/common/files/FilesManager;", "setFilesManager", "(Lcom/kursx/smartbook/common/files/FilesManager;)V", "filesManager", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "l", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "getRemoteConfig", "()Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "setRemoteConfig", "(Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;)V", "remoteConfig", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "m", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "getPurchasesChecker", "()Lcom/kursx/smartbook/shared/PurchasesChecker;", "setPurchasesChecker", "(Lcom/kursx/smartbook/shared/PurchasesChecker;)V", "purchasesChecker", "Lcom/kursx/smartbook/books/BookmarksAdapter;", C13832nb.f102296q, "Lcom/kursx/smartbook/books/BookmarksAdapter;", "t0", "()Lcom/kursx/smartbook/books/BookmarksAdapter;", "setAdapter", "(Lcom/kursx/smartbook/books/BookmarksAdapter;)V", "adapter", "Lcom/kursx/smartbook/shared/routing/Router;", "o", "Lcom/kursx/smartbook/shared/routing/Router;", "getRouter", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "books_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
public final class BookmarksActivity extends Hilt_BookmarksActivity {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public BannerAds ads;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public FilesManager filesManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public BookmarksAdapter adapter;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public Router router;

    @Override // com.kursx.smartbook.books.Hilt_BookmarksActivity, com.kursx.smartbook.shared.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.f106293a);
        BannerAds bannerAdsM100401u0 = m100401u0();
        View viewFindViewById = findViewById(R.id.f106269c);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        BannerAds.m100091e(bannerAdsM100401u0, (FrameLayout) viewFindViewById, false, 2, null);
        setTitle(com.kursx.smartbook.shared.R.string.f117558L);
        View viewFindViewById2 = findViewById(R.id.f106255F);
        Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById2;
        recyclerView.setAdapter(m100400t0());
        recyclerView.setLayoutManager(new StaggeredGridLayoutManager(getResources().getInteger(com.kursx.smartbook.res.R.integer.f114268b), 1));
    }

    /* JADX INFO: renamed from: t0 */
    public final BookmarksAdapter m100400t0() {
        BookmarksAdapter bookmarksAdapter = this.adapter;
        if (bookmarksAdapter != null) {
            return bookmarksAdapter;
        }
        Intrinsics.m151734B("adapter");
        return null;
    }

    /* JADX INFO: renamed from: u0 */
    public final BannerAds m100401u0() {
        BannerAds bannerAds = this.ads;
        if (bannerAds != null) {
            return bannerAds;
        }
        Intrinsics.m151734B(AbstractC16378b.JSON_KEY_ADS);
        return null;
    }
}
