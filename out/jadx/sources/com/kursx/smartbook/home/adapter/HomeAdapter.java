package com.kursx.smartbook.home.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.home.adapter.HomeAdapter;
import com.kursx.smartbook.home.adapter.holder.AppUpdateHolder;
import com.kursx.smartbook.home.adapter.holder.BookExampleHolder;
import com.kursx.smartbook.home.adapter.holder.BookmarkHolder;
import com.kursx.smartbook.home.adapter.holder.ButtonHolder;
import com.kursx.smartbook.home.adapter.holder.HomeHeaderHolder;
import com.kursx.smartbook.home.adapter.holder.ImportHolder;
import com.kursx.smartbook.home.adapter.holder.InnovationHolder;
import com.kursx.smartbook.home.adapter.holder.NotificationHolder;
import com.kursx.smartbook.home.adapter.holder.PushPermissionHolder;
import com.kursx.smartbook.home.adapter.holder.RaffleHolder;
import com.kursx.smartbook.home.adapter.holder.RewordHolder;
import com.kursx.smartbook.home.adapter.holder.StarsHolder;
import com.kursx.smartbook.home.p216vm.HomeViewModelEvent;
import com.kursx.smartbook.home_new.ExpandItemHolder;
import com.kursx.smartbook.home_new.FirstDayTrialWidgetHolder;
import com.kursx.smartbook.home_new.RateAppHolder;
import com.kursx.smartbook.home_new.SiteItemHolder;
import com.kursx.smartbook.p211db.ThumbnailDrawer;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.kursx.smartbook.shared.interfaces.BookSitesInitializer;
import com.kursx.smartbook.shared.model.C15665SB;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import dagger.hilt.android.scopes.FragmentScoped;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@FragmentScoped
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0012\u001a\u00020\u00112\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R&\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, m150671d2 = {"Lcom/kursx/smartbook/home/adapter/HomeAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/kursx/smartbook/db/ThumbnailDrawer;", "thumbnailDrawer", "Lcom/kursx/smartbook/shared/interfaces/BookSitesInitializer;", "bookSitesInitializer", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "<init>", "(Lcom/kursx/smartbook/db/ThumbnailDrawer;Lcom/kursx/smartbook/shared/interfaces/BookSitesInitializer;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/shared/StringResource;)V", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem;", "Lkotlin/collections/ArrayList;", "data", "", "l0", "(Ljava/util/ArrayList;)V", "", C14170v8.h.f104147L, "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewTYPE", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getItemCount", "()I", "holder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "j", "Lcom/kursx/smartbook/db/ThumbnailDrawer;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/interfaces/BookSitesInitializer;", "l", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "m", "Lcom/kursx/smartbook/shared/StringResource;", C13832nb.f102296q, "Ljava/util/ArrayList;", "", "o", "Z", "isLangVisible", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class HomeAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final ThumbnailDrawer thumbnailDrawer;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final BookSitesInitializer bookSitesInitializer;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final StringResource stringResource;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private ArrayList data;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private boolean isLangVisible;

    public HomeAdapter(ThumbnailDrawer thumbnailDrawer, BookSitesInitializer bookSitesInitializer, PurchasesChecker purchasesChecker, StringResource stringResource) {
        Intrinsics.m151744j(thumbnailDrawer, "thumbnailDrawer");
        Intrinsics.m151744j(bookSitesInitializer, "bookSitesInitializer");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(stringResource, "stringResource");
        this.thumbnailDrawer = thumbnailDrawer;
        this.bookSitesInitializer = bookSitesInitializer;
        this.purchasesChecker = purchasesChecker;
        this.stringResource = stringResource;
        this.data = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public static final Unit m103092J(HomeAdapter homeAdapter, int i3) {
        Object obj = homeAdapter.data.get(i3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.Button");
        ((HomeAdapterItem.Button) obj).getOnEvent().invoke();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public static final Unit m103093K(HomeAdapter homeAdapter, int i3) {
        Object obj = homeAdapter.data.get(i3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.BookExample");
        HomeAdapterItem.BookExample bookExample = (HomeAdapterItem.BookExample) obj;
        bookExample.getOnEvent().invoke(new HomeViewModelEvent.OnClickRemoveRecommendation(bookExample.getSb().getFilename()));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public static final Unit m103094L(HomeAdapter homeAdapter, int i3) {
        Object obj = homeAdapter.data.get(i3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.BookExample");
        HomeAdapterItem.BookExample bookExample = (HomeAdapterItem.BookExample) obj;
        bookExample.getOnEvent().invoke(new HomeViewModelEvent.OnClickOpenRecommendation(bookExample.getSb()));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public static final Unit m103095M(HomeAdapter homeAdapter, int i3) {
        Object obj = homeAdapter.data.get(i3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.Header");
        HomeAdapterItem.Header header = (HomeAdapterItem.Header) obj;
        Function1 onEvent = header.getOnEvent();
        HomeViewModelEvent event = header.getEvent();
        if (event == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        onEvent.invoke(event);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public static final Unit m103096N(HomeAdapter homeAdapter, int i3) {
        Object obj = homeAdapter.data.get(i3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.Innovation");
        HomeAdapterItem.Innovation innovation = (HomeAdapterItem.Innovation) obj;
        String url = innovation.getUrl();
        if (url != null) {
            innovation.getOnEvent().invoke(new HomeViewModelEvent.OnClickOpenUrl(url));
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public static final Unit m103097O(HomeAdapter homeAdapter, int i3) {
        Object obj = homeAdapter.data.get(i3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.Innovation");
        HomeAdapterItem.Innovation innovation = (HomeAdapterItem.Innovation) obj;
        innovation.getOnEvent().invoke(new HomeViewModelEvent.OnClickCloseInnovation(innovation.getCom.ironsource.v8.h.W java.lang.String()));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public static final Unit m103098P(HomeAdapter homeAdapter, int i3) {
        Object obj = homeAdapter.data.get(i3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.Notification");
        HomeAdapterItem.Notification notification = (HomeAdapterItem.Notification) obj;
        notification.getOnEvent().invoke(new HomeViewModelEvent.OnClickCloseNotification(notification.getNotification()));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public static final Unit m103099Q(HomeAdapter homeAdapter, int i3) {
        Object obj = homeAdapter.data.get(i3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.App");
        HomeAdapterItem.App app2 = (HomeAdapterItem.App) obj;
        app2.getOnEvent().invoke(new HomeViewModelEvent.OnClickOpenApp(app2.getPackageName()));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public static final Unit m103100R(HomeAdapter homeAdapter, int i3) {
        Object obj = homeAdapter.data.get(i3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.App");
        HomeAdapterItem.App app2 = (HomeAdapterItem.App) obj;
        app2.getOnEvent().invoke(new HomeViewModelEvent.OnClickCloseApp(app2.getPackageName()));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public static final Unit m103101S(HomeAdapter homeAdapter, int i3) {
        Object obj = homeAdapter.data.get(i3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.AppUpdate");
        ((HomeAdapterItem.AppUpdate) obj).getOnEvent().invoke(HomeViewModelEvent.OnClickUpdateApp.f110332a);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public static final Unit m103102T(HomeAdapter homeAdapter, int i3) {
        Object obj = homeAdapter.data.get(i3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.Import");
        ((HomeAdapterItem.Import) obj).getOnEvent().invoke(HomeViewModelEvent.OnClickImport.f110313a);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public static final Unit m103103U(HomeAdapter homeAdapter, int i3) {
        Object obj = homeAdapter.data.get(i3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.AppUpdate");
        ((HomeAdapterItem.AppUpdate) obj).getOnEvent().invoke(HomeViewModelEvent.OnClickSkipUpdate.f110330a);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public static final Unit m103104V(HomeAdapter homeAdapter, int i3) {
        Object obj = homeAdapter.data.get(i3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.Raffle");
        HomeAdapterItem.Raffle raffle = (HomeAdapterItem.Raffle) obj;
        raffle.getOnEvent().invoke(new HomeViewModelEvent.OnClickOpenUrl(raffle.getDto().getLink()));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public static final Unit m103105W(HomeAdapter homeAdapter, int i3) {
        Object obj = homeAdapter.data.get(i3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.Raffle");
        HomeAdapterItem.Raffle raffle = (HomeAdapterItem.Raffle) obj;
        raffle.getOnEvent().invoke(new HomeViewModelEvent.OnClickParticipateRaffle(raffle.getDto()));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public static final Unit m103106X(HomeAdapter homeAdapter, int i3) {
        Object obj = homeAdapter.data.get(i3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.Raffle");
        HomeAdapterItem.Raffle raffle = (HomeAdapterItem.Raffle) obj;
        raffle.getOnEvent().invoke(new HomeViewModelEvent.OnClickCloseRaffle(raffle));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public static final Unit m103107Y(HomeAdapter homeAdapter, int i3) {
        Object obj = homeAdapter.data.get(i3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.Raffle");
        ((HomeAdapterItem.Raffle) obj).getOnEvent().invoke(HomeViewModelEvent.OnClickNotShowRaffles.f110314a);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public static final Unit m103108Z(HomeAdapter homeAdapter, int i3, boolean z2) {
        if (z2) {
            Object obj = homeAdapter.data.get(i3);
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.PushPermission");
            ((HomeAdapterItem.PushPermission) obj).getOnEvent().invoke(HomeViewModelEvent.ShowPushPermission.f110337a);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public static final Unit m103109a0(HomeAdapter homeAdapter, int i3) {
        Object obj = homeAdapter.data.get(i3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.PushPermission");
        ((HomeAdapterItem.PushPermission) obj).getOnEvent().invoke(HomeViewModelEvent.ClosePushPermission.f110304a);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b0 */
    public static final Unit m103110b0(HomeAdapter homeAdapter, int i3, int i4) {
        Object obj = homeAdapter.data.get(i3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.Stars");
        ((HomeAdapterItem.Stars) obj).getOnEvent().invoke(new HomeViewModelEvent.OnClickRate(i4));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public static final Unit m103111c0(HomeAdapter homeAdapter, int i3, int i4) {
        Object obj = homeAdapter.data.get(i3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.Stars");
        ((HomeAdapterItem.Stars) obj).getOnEvent().invoke(new HomeViewModelEvent.OnClickRate(i4));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public static final Unit m103112d0(HomeAdapter homeAdapter, int i3) {
        Object obj = homeAdapter.data.get(i3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.FirstDayTrial");
        ((HomeAdapterItem.FirstDayTrial) obj).getOnEvent().invoke(HomeViewModelEvent.OnClickCloseFirstDayTrial.f110307a);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public static final Unit m103113e0(HomeAdapter homeAdapter, int i3) {
        Object obj = homeAdapter.data.get(i3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.Import");
        ((HomeAdapterItem.Import) obj).getOnEvent().invoke(HomeViewModelEvent.OnCloseImport.f110333a);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public static final Unit m103114f0(HomeAdapter homeAdapter, int i3) {
        Object obj = homeAdapter.data.get(i3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.FirstDayTrial");
        ((HomeAdapterItem.FirstDayTrial) obj).getOnEvent().invoke(HomeViewModelEvent.OnClickStartFirstDayTrial.f110331a);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public static final Unit m103115g0(HomeAdapter homeAdapter, int i3) {
        Object obj = homeAdapter.data.get(i3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.FirstDayTrial");
        ((HomeAdapterItem.FirstDayTrial) obj).getOnEvent().invoke(HomeViewModelEvent.OnClickOpenStore.f110325a);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public static final Unit m103117h0(HomeAdapter homeAdapter, int i3) {
        Object obj = homeAdapter.data.get(i3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.Expand");
        ((HomeAdapterItem.Expand) obj).getOnEvent().invoke(HomeViewModelEvent.OnClickExpand.f110312a);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public static final Unit m103119i0(HomeAdapter homeAdapter, int i3) {
        Object obj = homeAdapter.data.get(i3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.Site");
        ((HomeAdapterItem.Site) obj).getOnEvent().invoke(HomeViewModelEvent.OnClickOpenBooksSite.f110319a);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j0 */
    public static final Unit m103121j0(HomeAdapter homeAdapter, int i3) {
        Object obj = homeAdapter.data.get(i3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.BookmarkItem");
        HomeAdapterItem.BookmarkItem bookmarkItem = (HomeAdapterItem.BookmarkItem) obj;
        bookmarkItem.getOnEvent().invoke(new HomeViewModelEvent.OnClickOpenBook(bookmarkItem.getBookmark()));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public static final Unit m103123k0(HomeAdapter homeAdapter, int i3) {
        Object obj = homeAdapter.data.get(i3);
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.BookmarkItem");
        HomeAdapterItem.BookmarkItem bookmarkItem = (HomeAdapterItem.BookmarkItem) obj;
        bookmarkItem.getOnEvent().invoke(new HomeViewModelEvent.OnClickOpenBookmark(bookmarkItem.getBookmark()));
        return Unit.f175455a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        HomeAdapterItem homeAdapterItem = (HomeAdapterItem) this.data.get(position);
        if (homeAdapterItem instanceof HomeAdapterItem.Import) {
            return 0;
        }
        if (homeAdapterItem instanceof HomeAdapterItem.BookmarkItem) {
            return 1;
        }
        if (homeAdapterItem instanceof HomeAdapterItem.BookExample) {
            return 3;
        }
        if (homeAdapterItem instanceof HomeAdapterItem.Header) {
            return 2;
        }
        if (homeAdapterItem instanceof HomeAdapterItem.Innovation) {
            return 4;
        }
        if (homeAdapterItem instanceof HomeAdapterItem.Notification) {
            return 5;
        }
        if (homeAdapterItem instanceof HomeAdapterItem.App) {
            return 6;
        }
        if (homeAdapterItem instanceof HomeAdapterItem.AppUpdate) {
            return 7;
        }
        if (homeAdapterItem instanceof HomeAdapterItem.Raffle) {
            return 8;
        }
        if (homeAdapterItem instanceof HomeAdapterItem.Button) {
            return 10;
        }
        if (homeAdapterItem instanceof HomeAdapterItem.PushPermission) {
            return 11;
        }
        if (homeAdapterItem instanceof HomeAdapterItem.Stars) {
            return 12;
        }
        if (homeAdapterItem instanceof HomeAdapterItem.FirstDayTrial) {
            return 15;
        }
        if (homeAdapterItem instanceof HomeAdapterItem.Expand) {
            return 13;
        }
        if (homeAdapterItem instanceof HomeAdapterItem.Site) {
            return 14;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: l0 */
    public final void m103139l0(ArrayList data) {
        C15665SB sb;
        Direction directionM108860a;
        String language;
        Intrinsics.m151744j(data, "data");
        DiffUtil.DiffResult diffResultM39710b = DiffUtil.m39710b(new HomeDiffUtil(this.data, data));
        Intrinsics.m151743i(diffResultM39710b, "calculateDiff(...)");
        this.data = data;
        diffResultM39710b.m39726c(this);
        HashSet hashSet = new HashSet();
        Iterator it = data.iterator();
        while (it.hasNext()) {
            HomeAdapterItem homeAdapterItem = (HomeAdapterItem) it.next();
            String from = null;
            HomeAdapterItem.BookmarkItem bookmarkItem = homeAdapterItem instanceof HomeAdapterItem.BookmarkItem ? (HomeAdapterItem.BookmarkItem) homeAdapterItem : null;
            if (bookmarkItem == null || (language = bookmarkItem.getLanguage()) == null) {
                HomeAdapterItem.BookExample bookExample = homeAdapterItem instanceof HomeAdapterItem.BookExample ? (HomeAdapterItem.BookExample) homeAdapterItem : null;
                if (bookExample != null && (sb = bookExample.getSb()) != null && (directionM108860a = sb.m108860a()) != null) {
                    from = directionM108860a.getFrom();
                }
            } else {
                from = language;
            }
            if (from != null) {
                hashSet.add(from);
            }
        }
        this.isLangVisible = hashSet.size() > 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        if (holder instanceof BookExampleHolder) {
            Object obj = this.data.get(position);
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.BookExample");
            ((BookExampleHolder) holder).m103192j((HomeAdapterItem.BookExample) obj, this.isLangVisible);
            return;
        }
        if (holder instanceof BookmarkHolder) {
            Object obj2 = this.data.get(position);
            Intrinsics.m151742h(obj2, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.BookmarkItem");
            ((BookmarkHolder) holder).m103197j((HomeAdapterItem.BookmarkItem) obj2, this.isLangVisible);
            return;
        }
        if (holder instanceof HomeHeaderHolder) {
            Object obj3 = this.data.get(position);
            Intrinsics.m151742h(obj3, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.Header");
            ((HomeHeaderHolder) holder).m103203h((HomeAdapterItem.Header) obj3);
            return;
        }
        if (holder instanceof InnovationHolder) {
            Object obj4 = this.data.get(position);
            Intrinsics.m151742h(obj4, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.Innovation");
            ((InnovationHolder) holder).m103213j((HomeAdapterItem.Innovation) obj4);
            return;
        }
        if (holder instanceof NotificationHolder) {
            Object obj5 = this.data.get(position);
            Intrinsics.m151742h(obj5, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.Notification");
            ((NotificationHolder) holder).m103218i((HomeAdapterItem.Notification) obj5);
            return;
        }
        if (holder instanceof RewordHolder) {
            Object obj6 = this.data.get(position);
            Intrinsics.m151742h(obj6, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.App");
            ((RewordHolder) holder).m103242l((HomeAdapterItem.App) obj6);
            return;
        }
        if (holder instanceof ImportHolder) {
            Object obj7 = this.data.get(position);
            Intrinsics.m151742h(obj7, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.Import");
            ((ImportHolder) holder).m103208j((HomeAdapterItem.Import) obj7);
            return;
        }
        if (holder instanceof AppUpdateHolder) {
            Object obj8 = this.data.get(position);
            Intrinsics.m151742h(obj8, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.AppUpdate");
            ((AppUpdateHolder) holder).m103187j((HomeAdapterItem.AppUpdate) obj8);
            return;
        }
        if (holder instanceof RaffleHolder) {
            Object obj9 = this.data.get(position);
            Intrinsics.m151742h(obj9, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.Raffle");
            ((RaffleHolder) holder).m103231n((HomeAdapterItem.Raffle) obj9);
        } else if (holder instanceof ButtonHolder) {
            Object obj10 = this.data.get(position);
            Intrinsics.m151742h(obj10, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.Button");
            ((ButtonHolder) holder).m103200h((HomeAdapterItem.Button) obj10);
        } else if (holder instanceof FirstDayTrialWidgetHolder) {
            Object obj11 = this.data.get(position);
            Intrinsics.m151742h(obj11, "null cannot be cast to non-null type com.kursx.smartbook.home.adapter.HomeAdapterItem.FirstDayTrial");
            ((FirstDayTrialWidgetHolder) holder).m103568l(((HomeAdapterItem.FirstDayTrial) obj11).getDescription());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewTYPE) {
        Intrinsics.m151744j(parent, "parent");
        switch (viewTYPE) {
            case 0:
                return new ImportHolder(parent, this.bookSitesInitializer, new Function1() { // from class: m0.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HomeAdapter.m103102T(this.f183453b, ((Integer) obj).intValue());
                    }
                }, new Function1() { // from class: m0.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HomeAdapter.m103113e0(this.f183463b, ((Integer) obj).intValue());
                    }
                });
            case 1:
                return new BookmarkHolder(parent, this.thumbnailDrawer, new Function1() { // from class: m0.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HomeAdapter.m103121j0(this.f183464b, ((Integer) obj).intValue());
                    }
                }, new Function1() { // from class: m0.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HomeAdapter.m103123k0(this.f183465b, ((Integer) obj).intValue());
                    }
                });
            case 2:
                return new HomeHeaderHolder(parent, new Function1() { // from class: m0.r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HomeAdapter.m103095M(this.f183468b, ((Integer) obj).intValue());
                    }
                });
            case 3:
                return new BookExampleHolder(parent, this.thumbnailDrawer, new Function1() { // from class: m0.p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HomeAdapter.m103093K(this.f183466b, ((Integer) obj).intValue());
                    }
                }, new Function1() { // from class: m0.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HomeAdapter.m103094L(this.f183467b, ((Integer) obj).intValue());
                    }
                });
            case 4:
                return new InnovationHolder(parent, new Function1() { // from class: m0.s
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HomeAdapter.m103096N(this.f183469b, ((Integer) obj).intValue());
                    }
                }, new Function1() { // from class: m0.t
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HomeAdapter.m103097O(this.f183470b, ((Integer) obj).intValue());
                    }
                });
            case 5:
                return new NotificationHolder(parent, new Function1() { // from class: m0.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HomeAdapter.m103098P(this.f183462b, ((Integer) obj).intValue());
                    }
                });
            case 6:
                return new RewordHolder(parent, new Function1() { // from class: m0.u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HomeAdapter.m103099Q(this.f183471b, ((Integer) obj).intValue());
                    }
                }, new Function1() { // from class: m0.v
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HomeAdapter.m103100R(this.f183472b, ((Integer) obj).intValue());
                    }
                });
            case 7:
                return new AppUpdateHolder(parent, new Function1() { // from class: m0.w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HomeAdapter.m103101S(this.f183473b, ((Integer) obj).intValue());
                    }
                }, new Function1() { // from class: m0.x
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HomeAdapter.m103103U(this.f183474b, ((Integer) obj).intValue());
                    }
                });
            case 8:
                return new RaffleHolder(this.purchasesChecker, parent, new Function1() { // from class: m0.y
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HomeAdapter.m103104V(this.f183475b, ((Integer) obj).intValue());
                    }
                }, new Function1() { // from class: m0.z
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HomeAdapter.m103105W(this.f183476b, ((Integer) obj).intValue());
                    }
                }, new Function1() { // from class: m0.a0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HomeAdapter.m103106X(this.f183450b, ((Integer) obj).intValue());
                    }
                }, new Function1() { // from class: m0.b0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HomeAdapter.m103107Y(this.f183452b, ((Integer) obj).intValue());
                    }
                });
            case 9:
            default:
                throw new IllegalArgumentException("Unknown viewType " + viewTYPE);
            case 10:
                return new ButtonHolder(parent, new Function1() { // from class: m0.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HomeAdapter.m103092J(this.f183449b, ((Integer) obj).intValue());
                    }
                });
            case 11:
                return new PushPermissionHolder(parent, new Function2() { // from class: m0.b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return HomeAdapter.m103108Z(this.f183451b, ((Integer) obj).intValue(), ((Boolean) obj2).booleanValue());
                    }
                }, new Function1() { // from class: m0.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HomeAdapter.m103109a0(this.f183454b, ((Integer) obj).intValue());
                    }
                });
            case 12:
                return ExtensionsKt.m108735g() ? new RateAppHolder(parent, new Function2() { // from class: m0.e
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return HomeAdapter.m103110b0(this.f183455b, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                    }
                }) : new StarsHolder(parent, new Function2() { // from class: m0.f
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return HomeAdapter.m103111c0(this.f183456b, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                    }
                });
            case 13:
                return new ExpandItemHolder(parent, new Function1() { // from class: m0.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HomeAdapter.m103117h0(this.f183460b, ((Integer) obj).intValue());
                    }
                });
            case 14:
                return new SiteItemHolder(this.stringResource.invoke(R.string.f117760h, new Object[0]), parent, new Function1() { // from class: m0.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HomeAdapter.m103119i0(this.f183461b, ((Integer) obj).intValue());
                    }
                });
            case 15:
                return new FirstDayTrialWidgetHolder(parent, new Function1() { // from class: m0.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HomeAdapter.m103112d0(this.f183457b, ((Integer) obj).intValue());
                    }
                }, new Function1() { // from class: m0.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HomeAdapter.m103114f0(this.f183458b, ((Integer) obj).intValue());
                    }
                }, new Function1() { // from class: m0.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HomeAdapter.m103115g0(this.f183459b, ((Integer) obj).intValue());
                    }
                });
        }
    }
}
