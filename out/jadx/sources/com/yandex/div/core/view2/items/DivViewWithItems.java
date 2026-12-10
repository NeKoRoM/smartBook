package com.yandex.div.core.view2.items;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.view2.divs.widgets.DivPagerView;
import com.yandex.div.core.view2.divs.widgets.DivRecyclerView;
import com.yandex.div.core.view2.divs.widgets.DivTabsLayout;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.KAssert;
import com.yandex.div2.DivGallery;
import com.yandex.div2.DivSizeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000 \u00172\u00020\u0001:\u0005\u001d\u001e\u001f !B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0003R\u001a\u0010\u0010\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u001c\u0010\u0016\u001a\u00020\u00048&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u000f\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000fR\u0014\u0010\u001c\u001a\u00020\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\u0082\u0001\u0004\"#$%¨\u0006&"}, m150671d2 = {"Lcom/yandex/div/core/view2/items/DivViewWithItems;", "", "<init>", "()V", "", "value", "Lcom/yandex/div2/DivSizeUnit;", "sizeUnit", "", "g", "(ILcom/yandex/div2/DivSizeUnit;)V", "i", "a", "I", "f", "()I", "scrollRange", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "e", "scrollOffset", "j", "(I)V", "currentItem", "c", "itemCount", "Landroid/util/DisplayMetrics;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroid/util/DisplayMetrics;", "metrics", "Companion", "Gallery", "Pager", "PagingGallery", "Tabs", "Lcom/yandex/div/core/view2/items/DivViewWithItems$Gallery;", "Lcom/yandex/div/core/view2/items/DivViewWithItems$Pager;", "Lcom/yandex/div/core/view2/items/DivViewWithItems$PagingGallery;", "Lcom/yandex/div/core/view2/items/DivViewWithItems$Tabs;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public abstract class DivViewWithItems {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d */
    private static DivViewWithItems f134092d;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int scrollRange;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int scrollOffset;

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R.\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0000@AX\u0080\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lcom/yandex/div/core/view2/items/DivViewWithItems$Companion;", "", "<init>", "()V", "Lcom/yandex/div/core/view2/items/DivViewWithItems;", "<set-?>", "viewForTests", "Lcom/yandex/div/core/view2/items/DivViewWithItems;", "a", "()Lcom/yandex/div/core/view2/items/DivViewWithItems;", "setViewForTests$div_release", "(Lcom/yandex/div/core/view2/items/DivViewWithItems;)V", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: loaded from: classes10.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 176)
        public /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f134095a;

            static {
                int[] iArr = new int[DivGallery.ScrollMode.values().length];
                try {
                    iArr[DivGallery.ScrollMode.DEFAULT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DivGallery.ScrollMode.PAGING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f134095a = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final DivViewWithItems m122460a() {
            return DivViewWithItems.f134092d;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\"\u0010\u001a\u001a\n \u0016*\u0004\u0018\u00010\u00150\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R$\u0010\u001f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001cR\u0014\u0010\"\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u001cR\u0014\u0010#\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u001c¨\u0006$"}, m150671d2 = {"Lcom/yandex/div/core/view2/items/DivViewWithItems$Gallery;", "Lcom/yandex/div/core/view2/items/DivViewWithItems;", "Lcom/yandex/div/core/view2/divs/widgets/DivRecyclerView;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lcom/yandex/div/core/view2/items/Direction;", "direction", "<init>", "(Lcom/yandex/div/core/view2/divs/widgets/DivRecyclerView;Lcom/yandex/div/core/view2/items/Direction;)V", "", "value", "Lcom/yandex/div2/DivSizeUnit;", "sizeUnit", "", "g", "(ILcom/yandex/div2/DivSizeUnit;)V", "i", "()V", "e", "Lcom/yandex/div/core/view2/divs/widgets/DivRecyclerView;", "f", "Lcom/yandex/div/core/view2/items/Direction;", "Landroid/util/DisplayMetrics;", "kotlin.jvm.PlatformType", "Landroid/util/DisplayMetrics;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroid/util/DisplayMetrics;", "metrics", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()I", "j", "(I)V", "currentItem", "c", "itemCount", "scrollRange", "scrollOffset", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Gallery extends DivViewWithItems {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final DivRecyclerView view;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final Direction direction;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final DisplayMetrics metrics;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Gallery(DivRecyclerView view, Direction direction) {
            super(null);
            Intrinsics.m151744j(view, "view");
            Intrinsics.m151744j(direction, "direction");
            this.view = view;
            this.direction = direction;
            this.metrics = view.getResources().getDisplayMetrics();
        }

        @Override // com.yandex.div.core.view2.items.DivViewWithItems
        /* JADX INFO: renamed from: b */
        public int mo122452b() {
            return DivViewWithItemsKt.m122469i(this.view, this.direction);
        }

        @Override // com.yandex.div.core.view2.items.DivViewWithItems
        /* JADX INFO: renamed from: c */
        public int mo122453c() {
            return DivViewWithItemsKt.m122470j(this.view);
        }

        @Override // com.yandex.div.core.view2.items.DivViewWithItems
        /* JADX INFO: renamed from: d, reason: from getter */
        public DisplayMetrics getMetrics() {
            return this.metrics;
        }

        @Override // com.yandex.div.core.view2.items.DivViewWithItems
        /* JADX INFO: renamed from: e */
        public int getScrollOffset() {
            return DivViewWithItemsKt.m122472l(this.view);
        }

        @Override // com.yandex.div.core.view2.items.DivViewWithItems
        /* JADX INFO: renamed from: f */
        public int getScrollRange() {
            return DivViewWithItemsKt.m122473m(this.view);
        }

        @Override // com.yandex.div.core.view2.items.DivViewWithItems
        /* JADX INFO: renamed from: g */
        public void mo122457g(int value, DivSizeUnit sizeUnit) {
            Intrinsics.m151744j(sizeUnit, "sizeUnit");
            DivRecyclerView divRecyclerView = this.view;
            DisplayMetrics metrics = getMetrics();
            Intrinsics.m151743i(metrics, "metrics");
            DivViewWithItemsKt.m122474n(divRecyclerView, value, sizeUnit, metrics);
        }

        @Override // com.yandex.div.core.view2.items.DivViewWithItems
        /* JADX INFO: renamed from: i */
        public void mo122458i() {
            DivRecyclerView divRecyclerView = this.view;
            DisplayMetrics metrics = getMetrics();
            Intrinsics.m151743i(metrics, "metrics");
            DivViewWithItemsKt.m122475o(divRecyclerView, metrics);
        }

        @Override // com.yandex.div.core.view2.items.DivViewWithItems
        /* JADX INFO: renamed from: j */
        public void mo122459j(int i3) {
            int iMo122453c = mo122453c();
            if (i3 >= 0 && i3 < iMo122453c) {
                final Context context = this.view.getContext();
                LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: com.yandex.div.core.view2.items.DivViewWithItems$Gallery$currentItem$1$smoothScroller$1

                    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                    private final float MILLISECONDS_PER_INCH = 50.0f;

                    @Override // androidx.recyclerview.widget.LinearSmoothScroller
                    protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                        Intrinsics.m151744j(displayMetrics, "displayMetrics");
                        return this.MILLISECONDS_PER_INCH / displayMetrics.densityDpi;
                    }

                    @Override // androidx.recyclerview.widget.LinearSmoothScroller
                    protected int getHorizontalSnapPreference() {
                        return -1;
                    }

                    @Override // androidx.recyclerview.widget.LinearSmoothScroller
                    protected int getVerticalSnapPreference() {
                        return -1;
                    }
                };
                linearSmoothScroller.setTargetPosition(i3);
                RecyclerView.LayoutManager layoutManager = this.view.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.startSmoothScroll(linearSmoothScroller);
                    return;
                }
                return;
            }
            KAssert kAssert = KAssert.f135472a;
            if (Assert.m123228q()) {
                Assert.m123222k(i3 + " is not in range [0, " + iMo122453c + ')');
            }
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\"\u0010\u000e\u001a\n \t*\u0004\u0018\u00010\b0\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR$\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012¨\u0006\u0018"}, m150671d2 = {"Lcom/yandex/div/core/view2/items/DivViewWithItems$Pager;", "Lcom/yandex/div/core/view2/items/DivViewWithItems;", "Lcom/yandex/div/core/view2/divs/widgets/DivPagerView;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "<init>", "(Lcom/yandex/div/core/view2/divs/widgets/DivPagerView;)V", "e", "Lcom/yandex/div/core/view2/divs/widgets/DivPagerView;", "Landroid/util/DisplayMetrics;", "kotlin.jvm.PlatformType", "f", "Landroid/util/DisplayMetrics;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroid/util/DisplayMetrics;", "metrics", "", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()I", "j", "(I)V", "currentItem", "c", "itemCount", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Pager extends DivViewWithItems {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final DivPagerView view;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final DisplayMetrics metrics;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Pager(DivPagerView view) {
            super(null);
            Intrinsics.m151744j(view, "view");
            this.view = view;
            this.metrics = view.getResources().getDisplayMetrics();
        }

        @Override // com.yandex.div.core.view2.items.DivViewWithItems
        /* JADX INFO: renamed from: b */
        public int mo122452b() {
            return this.view.getViewPager().getCurrentItem();
        }

        @Override // com.yandex.div.core.view2.items.DivViewWithItems
        /* JADX INFO: renamed from: c */
        public int mo122453c() {
            RecyclerView.Adapter adapter = this.view.getViewPager().getAdapter();
            if (adapter != null) {
                return adapter.getItemCount();
            }
            return 0;
        }

        @Override // com.yandex.div.core.view2.items.DivViewWithItems
        /* JADX INFO: renamed from: d, reason: from getter */
        public DisplayMetrics getMetrics() {
            return this.metrics;
        }

        @Override // com.yandex.div.core.view2.items.DivViewWithItems
        /* JADX INFO: renamed from: j */
        public void mo122459j(int i3) {
            int iMo122453c = mo122453c();
            if (i3 >= 0 && i3 < iMo122453c) {
                this.view.getViewPager().m41401l(i3, true);
                return;
            }
            KAssert kAssert = KAssert.f135472a;
            if (Assert.m123228q()) {
                Assert.m123222k(i3 + " is not in range [0, " + iMo122453c + ')');
            }
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\"\u0010\u001a\u001a\n \u0016*\u0004\u0018\u00010\u00150\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R$\u0010\u001f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001cR\u0014\u0010\"\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u001cR\u0014\u0010#\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u001c¨\u0006$"}, m150671d2 = {"Lcom/yandex/div/core/view2/items/DivViewWithItems$PagingGallery;", "Lcom/yandex/div/core/view2/items/DivViewWithItems;", "Lcom/yandex/div/core/view2/divs/widgets/DivRecyclerView;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lcom/yandex/div/core/view2/items/Direction;", "direction", "<init>", "(Lcom/yandex/div/core/view2/divs/widgets/DivRecyclerView;Lcom/yandex/div/core/view2/items/Direction;)V", "", "value", "Lcom/yandex/div2/DivSizeUnit;", "sizeUnit", "", "g", "(ILcom/yandex/div2/DivSizeUnit;)V", "i", "()V", "e", "Lcom/yandex/div/core/view2/divs/widgets/DivRecyclerView;", "f", "Lcom/yandex/div/core/view2/items/Direction;", "Landroid/util/DisplayMetrics;", "kotlin.jvm.PlatformType", "Landroid/util/DisplayMetrics;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroid/util/DisplayMetrics;", "metrics", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()I", "j", "(I)V", "currentItem", "c", "itemCount", "scrollRange", "scrollOffset", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    public static final class PagingGallery extends DivViewWithItems {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final DivRecyclerView view;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final Direction direction;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final DisplayMetrics metrics;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PagingGallery(DivRecyclerView view, Direction direction) {
            super(null);
            Intrinsics.m151744j(view, "view");
            Intrinsics.m151744j(direction, "direction");
            this.view = view;
            this.direction = direction;
            this.metrics = view.getResources().getDisplayMetrics();
        }

        @Override // com.yandex.div.core.view2.items.DivViewWithItems
        /* JADX INFO: renamed from: b */
        public int mo122452b() {
            return DivViewWithItemsKt.m122469i(this.view, this.direction);
        }

        @Override // com.yandex.div.core.view2.items.DivViewWithItems
        /* JADX INFO: renamed from: c */
        public int mo122453c() {
            return DivViewWithItemsKt.m122470j(this.view);
        }

        @Override // com.yandex.div.core.view2.items.DivViewWithItems
        /* JADX INFO: renamed from: d, reason: from getter */
        public DisplayMetrics getMetrics() {
            return this.metrics;
        }

        @Override // com.yandex.div.core.view2.items.DivViewWithItems
        /* JADX INFO: renamed from: e */
        public int getScrollOffset() {
            return DivViewWithItemsKt.m122472l(this.view);
        }

        @Override // com.yandex.div.core.view2.items.DivViewWithItems
        /* JADX INFO: renamed from: f */
        public int getScrollRange() {
            return DivViewWithItemsKt.m122473m(this.view);
        }

        @Override // com.yandex.div.core.view2.items.DivViewWithItems
        /* JADX INFO: renamed from: g */
        public void mo122457g(int value, DivSizeUnit sizeUnit) {
            Intrinsics.m151744j(sizeUnit, "sizeUnit");
            DivRecyclerView divRecyclerView = this.view;
            DisplayMetrics metrics = getMetrics();
            Intrinsics.m151743i(metrics, "metrics");
            DivViewWithItemsKt.m122474n(divRecyclerView, value, sizeUnit, metrics);
        }

        @Override // com.yandex.div.core.view2.items.DivViewWithItems
        /* JADX INFO: renamed from: i */
        public void mo122458i() {
            DivRecyclerView divRecyclerView = this.view;
            DisplayMetrics metrics = getMetrics();
            Intrinsics.m151743i(metrics, "metrics");
            DivViewWithItemsKt.m122475o(divRecyclerView, metrics);
        }

        @Override // com.yandex.div.core.view2.items.DivViewWithItems
        /* JADX INFO: renamed from: j */
        public void mo122459j(int i3) {
            int iMo122453c = mo122453c();
            if (i3 >= 0 && i3 < iMo122453c) {
                this.view.smoothScrollToPosition(i3);
                return;
            }
            KAssert kAssert = KAssert.f135472a;
            if (Assert.m123228q()) {
                Assert.m123222k(i3 + " is not in range [0, " + iMo122453c + ')');
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\"\u0010\u000e\u001a\n \t*\u0004\u0018\u00010\b0\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR$\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012¨\u0006\u0018"}, m150671d2 = {"Lcom/yandex/div/core/view2/items/DivViewWithItems$Tabs;", "Lcom/yandex/div/core/view2/items/DivViewWithItems;", "Lcom/yandex/div/core/view2/divs/widgets/DivTabsLayout;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "<init>", "(Lcom/yandex/div/core/view2/divs/widgets/DivTabsLayout;)V", "e", "Lcom/yandex/div/core/view2/divs/widgets/DivTabsLayout;", "Landroid/util/DisplayMetrics;", "kotlin.jvm.PlatformType", "f", "Landroid/util/DisplayMetrics;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroid/util/DisplayMetrics;", "metrics", "", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()I", "j", "(I)V", "currentItem", "c", "itemCount", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Tabs extends DivViewWithItems {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final DivTabsLayout view;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final DisplayMetrics metrics;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Tabs(DivTabsLayout view) {
            super(null);
            Intrinsics.m151744j(view, "view");
            this.view = view;
            this.metrics = view.getResources().getDisplayMetrics();
        }

        @Override // com.yandex.div.core.view2.items.DivViewWithItems
        /* JADX INFO: renamed from: b */
        public int mo122452b() {
            return this.view.getViewPager().getCurrentItem();
        }

        @Override // com.yandex.div.core.view2.items.DivViewWithItems
        /* JADX INFO: renamed from: c */
        public int mo122453c() {
            PagerAdapter adapter = this.view.getViewPager().getAdapter();
            if (adapter != null) {
                return adapter.getCount();
            }
            return 0;
        }

        @Override // com.yandex.div.core.view2.items.DivViewWithItems
        /* JADX INFO: renamed from: d, reason: from getter */
        public DisplayMetrics getMetrics() {
            return this.metrics;
        }

        @Override // com.yandex.div.core.view2.items.DivViewWithItems
        /* JADX INFO: renamed from: j */
        public void mo122459j(int i3) {
            int iMo122453c = mo122453c();
            if (i3 >= 0 && i3 < iMo122453c) {
                this.view.getViewPager().mo41294O(i3, true);
                return;
            }
            KAssert kAssert = KAssert.f135472a;
            if (Assert.m123228q()) {
                Assert.m123222k(i3 + " is not in range [0, " + iMo122453c + ')');
            }
        }
    }

    private DivViewWithItems() {
    }

    public /* synthetic */ DivViewWithItems(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m122451h(DivViewWithItems divViewWithItems, int i3, DivSizeUnit divSizeUnit, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scrollTo");
        }
        if ((i4 & 2) != 0) {
            divSizeUnit = DivSizeUnit.PX;
        }
        divViewWithItems.mo122457g(i3, divSizeUnit);
    }

    /* JADX INFO: renamed from: b */
    public abstract int mo122452b();

    /* JADX INFO: renamed from: c */
    public abstract int mo122453c();

    /* JADX INFO: renamed from: d */
    public abstract DisplayMetrics getMetrics();

    /* JADX INFO: renamed from: e, reason: from getter */
    public int getScrollOffset() {
        return this.scrollOffset;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public int getScrollRange() {
        return this.scrollRange;
    }

    /* JADX INFO: renamed from: g */
    public void mo122457g(int value, DivSizeUnit sizeUnit) {
        Intrinsics.m151744j(sizeUnit, "sizeUnit");
    }

    /* JADX INFO: renamed from: i */
    public void mo122458i() {
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo122459j(int i3);
}
