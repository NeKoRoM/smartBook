package com.kursx.smartbook.news;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import com.json.C14170v8;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B3\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010*R\u0014\u0010/\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010*R\u0014\u00101\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010*R\u0014\u00103\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010*¨\u00064"}, m150671d2 = {"Lcom/kursx/smartbook/news/UpdatesPagerAdapter;", "Landroidx/viewpager/widget/PagerAdapter;", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "regionManager", "Lcom/kursx/smartbook/news/UpdatesPrefs;", "updatesPrefs", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "<init>", "(Landroid/content/Context;Lcom/kursx/smartbook/shared/RegionManagerImpl;Lcom/kursx/smartbook/news/UpdatesPrefs;Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/prefs/Preferences;)V", "Landroid/view/ViewGroup;", "collection", "", C14170v8.h.f104147L, "", "instantiateItem", "(Landroid/view/ViewGroup;I)Ljava/lang/Object;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "destroyItem", "(Landroid/view/ViewGroup;ILjava/lang/Object;)V", "Landroid/view/View;", "any", "", "isViewFromObject", "(Landroid/view/View;Ljava/lang/Object;)Z", "getCount", "()I", "a", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/news/UpdatesPrefs;", "c", "Lcom/kursx/smartbook/shared/routing/Router;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/prefs/Preferences;", "Landroidx/recyclerview/widget/RecyclerView;", "e", "Landroidx/recyclerview/widget/RecyclerView;", "version3", "f", "version3dot1", "g", "version3dot2", "h", "version3dot3", "i", "version3dot4", "news_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class UpdatesPagerAdapter extends PagerAdapter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final RegionManagerImpl regionManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final UpdatesPrefs updatesPrefs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Router router;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final RecyclerView version3;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final RecyclerView version3dot1;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final RecyclerView version3dot2;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final RecyclerView version3dot3;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final RecyclerView version3dot4;

    public UpdatesPagerAdapter(Context context, RegionManagerImpl regionManager, UpdatesPrefs updatesPrefs, Router router, Preferences prefs) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(regionManager, "regionManager");
        Intrinsics.m151744j(updatesPrefs, "updatesPrefs");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(prefs, "prefs");
        this.regionManager = regionManager;
        this.updatesPrefs = updatesPrefs;
        this.router = router;
        this.prefs = prefs;
        RecyclerView recyclerView = new RecyclerView(context);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.setAdapter(new Version3Adapter());
        this.version3 = recyclerView;
        RecyclerView recyclerView2 = new RecyclerView(context);
        recyclerView2.setLayoutManager(new LinearLayoutManager(context));
        recyclerView2.setAdapter(new UpdatesAdapter(CollectionsKt.m151116d1(updatesPrefs.m104167e(), new Comparator() { // from class: com.kursx.smartbook.news.UpdatesPagerAdapter$version3dot1$lambda$2$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ComparisonsKt.m151394d(Boolean.valueOf(!((InnovationItem) obj).m104128c(this.f111462b.updatesPrefs)), Boolean.valueOf(!((InnovationItem) obj2).m104128c(this.f111462b.updatesPrefs)));
            }
        }), updatesPrefs, regionManager, true, router, prefs));
        this.version3dot1 = recyclerView2;
        RecyclerView recyclerView3 = new RecyclerView(context);
        recyclerView3.setLayoutManager(new LinearLayoutManager(context));
        recyclerView3.setAdapter(new UpdatesAdapter(CollectionsKt.m151116d1(updatesPrefs.m104168f(), new Comparator() { // from class: com.kursx.smartbook.news.UpdatesPagerAdapter$version3dot2$lambda$4$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ComparisonsKt.m151394d(Boolean.valueOf(!((InnovationItem) obj).m104128c(this.f111463b.updatesPrefs)), Boolean.valueOf(!((InnovationItem) obj2).m104128c(this.f111463b.updatesPrefs)));
            }
        }), updatesPrefs, regionManager, true, router, prefs));
        this.version3dot2 = recyclerView3;
        RecyclerView recyclerView4 = new RecyclerView(context);
        recyclerView4.setLayoutManager(new LinearLayoutManager(context));
        recyclerView4.setAdapter(new UpdatesAdapter(CollectionsKt.m151116d1(updatesPrefs.m104169g(), new Comparator() { // from class: com.kursx.smartbook.news.UpdatesPagerAdapter$version3dot3$lambda$6$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ComparisonsKt.m151394d(Boolean.valueOf(!((InnovationItem) obj).m104128c(this.f111464b.updatesPrefs)), Boolean.valueOf(!((InnovationItem) obj2).m104128c(this.f111464b.updatesPrefs)));
            }
        }), updatesPrefs, regionManager, false, router, prefs));
        this.version3dot3 = recyclerView4;
        RecyclerView recyclerView5 = new RecyclerView(context);
        recyclerView5.setLayoutManager(new LinearLayoutManager(context));
        recyclerView5.setAdapter(new UpdatesAdapter(CollectionsKt.m151116d1(updatesPrefs.m104170h(), new Comparator() { // from class: com.kursx.smartbook.news.UpdatesPagerAdapter$version3dot4$lambda$8$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ComparisonsKt.m151394d(Boolean.valueOf(!((InnovationItem) obj).m104128c(this.f111465b.updatesPrefs)), Boolean.valueOf(!((InnovationItem) obj2).m104128c(this.f111465b.updatesPrefs)));
            }
        }), updatesPrefs, regionManager, false, router, prefs));
        this.version3dot4 = recyclerView5;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup collection, int position, Object view) {
        Intrinsics.m151744j(collection, "collection");
        Intrinsics.m151744j(view, "view");
        collection.removeView((View) view);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return 5;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup collection, int position) {
        RecyclerView recyclerView;
        Intrinsics.m151744j(collection, "collection");
        if (position == 0) {
            recyclerView = this.version3;
        } else if (position == 1) {
            recyclerView = this.version3dot1;
        } else if (position != 2) {
            recyclerView = position != 3 ? this.version3dot4 : this.version3dot3;
        } else {
            recyclerView = this.version3dot2;
        }
        collection.addView(recyclerView);
        return recyclerView;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object any) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(any, "any");
        return view == any;
    }
}
