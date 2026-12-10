package com.yandex.div.core.view2.divs.tabs;

import android.content.Context;
import android.graphics.drawable.PictureDrawable;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.graphics.drawable.DrawableKt;
import com.json.C13832nb;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.DivDataTag;
import com.yandex.div.R;
import com.yandex.div.core.Disposable;
import com.yandex.div.core.Div2Logger;
import com.yandex.div.core.DivIdLoggingImageDownloadCallback;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.core.downloader.DivPatchCache;
import com.yandex.div.core.images.CachedBitmap;
import com.yandex.div.core.images.DivImageLoader;
import com.yandex.div.core.images.LoadReference;
import com.yandex.div.core.state.DivStatePath;
import com.yandex.div.core.util.ReleasablesKt;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.DivBinder;
import com.yandex.div.core.view2.DivViewCreator;
import com.yandex.div.core.view2.DivVisibilityActionTracker;
import com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt;
import com.yandex.div.core.view2.divs.DivActionBinder;
import com.yandex.div.core.view2.divs.DivBaseBinder;
import com.yandex.div.core.view2.divs.widgets.DivTabsLayout;
import com.yandex.div.core.view2.divs.widgets.ParentScrollRestrictor;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.KAssert;
import com.yandex.div.internal.core.ExpressionSubscriber;
import com.yandex.div.internal.util.UiThreadHandler;
import com.yandex.div.internal.viewpool.ViewFactory;
import com.yandex.div.internal.viewpool.ViewPool;
import com.yandex.div.internal.widget.tabs.BaseDivTabbedCardUi;
import com.yandex.div.internal.widget.tabs.BaseIndicatorTabLayout;
import com.yandex.div.internal.widget.tabs.DynamicCardHeightCalculator;
import com.yandex.div.internal.widget.tabs.HeightCalculatorFactory;
import com.yandex.div.internal.widget.tabs.MaxCardHeightCalculator;
import com.yandex.div.internal.widget.tabs.TabItemLayout;
import com.yandex.div.internal.widget.tabs.TabTextStyleProvider;
import com.yandex.div.internal.widget.tabs.TabTitlesLayoutView;
import com.yandex.div.internal.widget.tabs.ViewPagerFixedSizeLayout;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivCornersRadius;
import com.yandex.div2.DivEdgeInsets;
import com.yandex.div2.DivFixedSize;
import com.yandex.div2.DivSizeUnit;
import com.yandex.div2.DivTabs;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\t\n\u0002\b\u0005\b\u0001\u0018\u0000 @2\u00020\u0001:\u0001dB[\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0001\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017JI\u0010&\u001a\u00020%2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010'J7\u0010)\u001a\u00020(2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b)\u0010*J%\u00100\u001a\b\u0012\u0004\u0012\u00020+0/2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b0\u00101J'\u00105\u001a\u00020%*\u0006\u0012\u0002\b\u0003022\u0006\u0010 \u001a\u00020\u001e2\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106J%\u00109\u001a\u00020%*\u00020\u001c2\u0006\u00104\u001a\u0002032\b\u00108\u001a\u0004\u0018\u000107H\u0002¢\u0006\u0004\b9\u0010:J'\u0010;\u001a\u00020%*\u0006\u0012\u0002\b\u0003022\u0006\u00104\u001a\u0002032\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b;\u0010<J-\u0010>\u001a\u00020%*\u00020\u001c2\u0006\u00104\u001a\u0002032\b\u00108\u001a\u0004\u0018\u00010=2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b>\u0010?J/\u0010@\u001a\u00020%*\u0006\u0012\u0002\b\u0003022\u0006\u00104\u001a\u0002032\u0006\u00108\u001a\u00020=2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b@\u0010AJ#\u0010E\u001a\u00020D*\u0002072\u0006\u0010C\u001a\u00020B2\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\bE\u0010FJ\u000f\u0010H\u001a\u00020GH\u0002¢\u0006\u0004\bH\u0010IJ5\u0010J\u001a\u00020%2\u0006\u0010\u0015\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\bJ\u0010KR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010c\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010b¨\u0006e"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/tabs/DivTabsBinder;", "", "Lcom/yandex/div/core/view2/divs/DivBaseBinder;", "baseBinder", "Lcom/yandex/div/core/view2/DivViewCreator;", "viewCreator", "Lcom/yandex/div/internal/viewpool/ViewPool;", "viewPool", "Lcom/yandex/div/internal/widget/tabs/TabTextStyleProvider;", "textStyleProvider", "Lcom/yandex/div/core/view2/divs/DivActionBinder;", "actionBinder", "Lcom/yandex/div/core/Div2Logger;", "div2Logger", "Lcom/yandex/div/core/images/DivImageLoader;", "imageLoader", "Lcom/yandex/div/core/view2/DivVisibilityActionTracker;", "visibilityActionTracker", "Lcom/yandex/div/core/downloader/DivPatchCache;", "divPatchCache", "Landroid/content/Context;", "context", "<init>", "(Lcom/yandex/div/core/view2/divs/DivBaseBinder;Lcom/yandex/div/core/view2/DivViewCreator;Lcom/yandex/div/internal/viewpool/ViewPool;Lcom/yandex/div/internal/widget/tabs/TabTextStyleProvider;Lcom/yandex/div/core/view2/divs/DivActionBinder;Lcom/yandex/div/core/Div2Logger;Lcom/yandex/div/core/images/DivImageLoader;Lcom/yandex/div/core/view2/DivVisibilityActionTracker;Lcom/yandex/div/core/downloader/DivPatchCache;Landroid/content/Context;)V", "Lcom/yandex/div/core/state/DivStatePath;", "path", "Lcom/yandex/div/core/view2/BindingContext;", "bindingContext", "Lcom/yandex/div/core/view2/divs/widgets/DivTabsLayout;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lcom/yandex/div2/DivTabs;", "oldDiv", TtmlNode.TAG_DIV, "Lcom/yandex/div/core/view2/DivBinder;", "divBinder", "Lcom/yandex/div/internal/core/ExpressionSubscriber;", "subscriber", "", C13832nb.f102296q, "(Lcom/yandex/div/core/state/DivStatePath;Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div/core/view2/divs/widgets/DivTabsLayout;Lcom/yandex/div2/DivTabs;Lcom/yandex/div2/DivTabs;Lcom/yandex/div/core/view2/DivBinder;Lcom/yandex/div/internal/core/ExpressionSubscriber;)V", "Lcom/yandex/div/core/view2/divs/tabs/DivTabsAdapter;", "t", "(Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div2/DivTabs;Lcom/yandex/div/core/view2/divs/widgets/DivTabsLayout;Lcom/yandex/div/core/view2/DivBinder;Lcom/yandex/div/core/state/DivStatePath;)Lcom/yandex/div/core/view2/divs/tabs/DivTabsAdapter;", "", "lastPageNumber", "", "isSwipeEnabled", "", "w", "(IZ)Ljava/util/Set;", "Lcom/yandex/div/internal/widget/tabs/TabTitlesLayoutView;", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "z", "(Lcom/yandex/div/internal/widget/tabs/TabTitlesLayoutView;Lcom/yandex/div2/DivTabs;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "Lcom/yandex/div2/DivTabs$TabTitleStyle;", TtmlNode.TAG_STYLE, "A", "(Lcom/yandex/div/core/view2/divs/widgets/DivTabsLayout;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div2/DivTabs$TabTitleStyle;)V", "m", "(Lcom/yandex/div/internal/widget/tabs/TabTitlesLayoutView;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div2/DivTabs$TabTitleStyle;)V", "Lcom/yandex/div2/DivTabs$TabTitleDelimiter;", "y", "(Lcom/yandex/div/core/view2/divs/widgets/DivTabsLayout;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div2/DivTabs$TabTitleDelimiter;Lcom/yandex/div/core/view2/BindingContext;)V", "l", "(Lcom/yandex/div/internal/widget/tabs/TabTitlesLayoutView;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div2/DivTabs$TabTitleDelimiter;Lcom/yandex/div/core/view2/BindingContext;)V", "Landroid/util/DisplayMetrics;", "metrics", "", "u", "(Lcom/yandex/div2/DivTabs$TabTitleStyle;Landroid/util/DisplayMetrics;Lcom/yandex/div/json/expressions/ExpressionResolver;)[F", "Lcom/yandex/div/internal/widget/tabs/BaseDivTabbedCardUi$TabbedCardConfig;", "x", "()Lcom/yandex/div/internal/widget/tabs/BaseDivTabbedCardUi$TabbedCardConfig;", "r", "(Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div/core/view2/divs/widgets/DivTabsLayout;Lcom/yandex/div2/DivTabs;Lcom/yandex/div/core/view2/DivBinder;Lcom/yandex/div/core/state/DivStatePath;)V", "a", "Lcom/yandex/div/core/view2/divs/DivBaseBinder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/core/view2/DivViewCreator;", "c", "Lcom/yandex/div/internal/viewpool/ViewPool;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div/internal/widget/tabs/TabTextStyleProvider;", "e", "Lcom/yandex/div/core/view2/divs/DivActionBinder;", "f", "Lcom/yandex/div/core/Div2Logger;", "g", "Lcom/yandex/div/core/images/DivImageLoader;", "h", "Lcom/yandex/div/core/view2/DivVisibilityActionTracker;", "i", "Lcom/yandex/div/core/downloader/DivPatchCache;", "j", "Landroid/content/Context;", "", CampaignEx.JSON_KEY_AD_K, "Ljava/lang/Long;", "oldDivSelectedTab", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
@SourceDebugExtension
public final class DivTabsBinder {

    /* JADX INFO: renamed from: l */
    private static final Companion f133826l = new Companion(null);

    /* JADX INFO: renamed from: m */
    private static final DivTabs.TabTitleStyle f133827m = new DivTabs.TabTitleStyle(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivBaseBinder baseBinder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DivViewCreator viewCreator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ViewPool viewPool;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final TabTextStyleProvider textStyleProvider;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final DivActionBinder actionBinder;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Div2Logger div2Logger;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final DivImageLoader imageLoader;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final DivVisibilityActionTracker visibilityActionTracker;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final DivPatchCache divPatchCache;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private Long oldDivSelectedTab;

    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/tabs/DivTabsBinder$Companion;", "", "()V", "DEFAULT_LINE_HEIGHT_COEFFICIENT", "", "DEFAULT_TAB_TITLE_STYLE", "Lcom/yandex/div2/DivTabs$TabTitleStyle;", "TAG_TAB_HEADER", "", "TAG_TAB_ITEM", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f133839a;

        static {
            int[] iArr = new int[DivTabs.TabTitleStyle.AnimationType.values().length];
            try {
                iArr[DivTabs.TabTitleStyle.AnimationType.SLIDE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DivTabs.TabTitleStyle.AnimationType.FADE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DivTabs.TabTitleStyle.AnimationType.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f133839a = iArr;
        }
    }

    public DivTabsBinder(DivBaseBinder baseBinder, DivViewCreator viewCreator, ViewPool viewPool, TabTextStyleProvider textStyleProvider, DivActionBinder actionBinder, Div2Logger div2Logger, DivImageLoader imageLoader, DivVisibilityActionTracker visibilityActionTracker, DivPatchCache divPatchCache, Context context) {
        Intrinsics.m151744j(baseBinder, "baseBinder");
        Intrinsics.m151744j(viewCreator, "viewCreator");
        Intrinsics.m151744j(viewPool, "viewPool");
        Intrinsics.m151744j(textStyleProvider, "textStyleProvider");
        Intrinsics.m151744j(actionBinder, "actionBinder");
        Intrinsics.m151744j(div2Logger, "div2Logger");
        Intrinsics.m151744j(imageLoader, "imageLoader");
        Intrinsics.m151744j(visibilityActionTracker, "visibilityActionTracker");
        Intrinsics.m151744j(divPatchCache, "divPatchCache");
        Intrinsics.m151744j(context, "context");
        this.baseBinder = baseBinder;
        this.viewCreator = viewCreator;
        this.viewPool = viewPool;
        this.textStyleProvider = textStyleProvider;
        this.actionBinder = actionBinder;
        this.div2Logger = div2Logger;
        this.imageLoader = imageLoader;
        this.visibilityActionTracker = visibilityActionTracker;
        this.divPatchCache = divPatchCache;
        this.context = context;
        viewPool.mo123569a("DIV2.TAB_HEADER_VIEW", new TabTitlesLayoutView.TabViewFactory(context), 12);
        viewPool.mo123569a("DIV2.TAB_ITEM_VIEW", new ViewFactory() { // from class: com.yandex.div.core.view2.divs.tabs.d
            @Override // com.yandex.div.internal.viewpool.ViewFactory
            /* JADX INFO: renamed from: a */
            public final View mo121310a() {
                return DivTabsBinder.m122191e(this.f133906a);
            }
        }, 2);
    }

    /* JADX INFO: renamed from: A */
    private final void m122186A(final DivTabsLayout divTabsLayout, final ExpressionResolver expressionResolver, final DivTabs.TabTitleStyle tabTitleStyle) {
        Expression expression;
        Expression expression2;
        Expression expression3;
        DivCornersRadius divCornersRadius;
        Expression expression4;
        DivCornersRadius divCornersRadius2;
        Expression expression5;
        DivCornersRadius divCornersRadius3;
        Expression expression6;
        DivCornersRadius divCornersRadius4;
        Expression expression7;
        Expression expression8;
        Expression expression9;
        Expression expression10;
        Expression expression11;
        Expression expression12;
        m122199m(divTabsLayout.getTitleLayout(), expressionResolver, tabTitleStyle == null ? f133827m : tabTitleStyle);
        Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.tabs.DivTabsBinder$observeStyle$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122224b(Object obj) {
                DivTabsBinder divTabsBinder = this.f133876g;
                TabTitlesLayoutView<?> titleLayout = divTabsLayout.getTitleLayout();
                ExpressionResolver expressionResolver2 = expressionResolver;
                DivTabs.TabTitleStyle tabTitleStyle2 = tabTitleStyle;
                if (tabTitleStyle2 == null) {
                    tabTitleStyle2 = DivTabsBinder.f133827m;
                }
                divTabsBinder.m122199m(titleLayout, expressionResolver2, tabTitleStyle2);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122224b(obj);
                return Unit.f175455a;
            }
        };
        if (tabTitleStyle != null && (expression12 = tabTitleStyle.activeTextColor) != null) {
            expression12.mo124186f(expressionResolver, function1);
        }
        if (tabTitleStyle != null && (expression11 = tabTitleStyle.activeBackgroundColor) != null) {
            expression11.mo124186f(expressionResolver, function1);
        }
        if (tabTitleStyle != null && (expression10 = tabTitleStyle.inactiveTextColor) != null) {
            expression10.mo124186f(expressionResolver, function1);
        }
        if (tabTitleStyle != null && (expression9 = tabTitleStyle.inactiveBackgroundColor) != null) {
            expression9.mo124186f(expressionResolver, function1);
        }
        if (tabTitleStyle != null && (expression8 = tabTitleStyle.cornerRadius) != null) {
            expression8.mo124186f(expressionResolver, function1);
        }
        if (tabTitleStyle != null && (divCornersRadius4 = tabTitleStyle.cornersRadius) != null && (expression7 = divCornersRadius4.topLeft) != null) {
            expression7.mo124186f(expressionResolver, function1);
        }
        if (tabTitleStyle != null && (divCornersRadius3 = tabTitleStyle.cornersRadius) != null && (expression6 = divCornersRadius3.topRight) != null) {
            expression6.mo124186f(expressionResolver, function1);
        }
        if (tabTitleStyle != null && (divCornersRadius2 = tabTitleStyle.cornersRadius) != null && (expression5 = divCornersRadius2.bottomRight) != null) {
            expression5.mo124186f(expressionResolver, function1);
        }
        if (tabTitleStyle != null && (divCornersRadius = tabTitleStyle.cornersRadius) != null && (expression4 = divCornersRadius.bottomLeft) != null) {
            expression4.mo124186f(expressionResolver, function1);
        }
        if (tabTitleStyle != null && (expression3 = tabTitleStyle.itemSpacing) != null) {
            expression3.mo124186f(expressionResolver, function1);
        }
        if (tabTitleStyle != null && (expression2 = tabTitleStyle.animationType) != null) {
            expression2.mo124186f(expressionResolver, function1);
        }
        if (tabTitleStyle == null || (expression = tabTitleStyle.animationDuration) == null) {
            return;
        }
        expression.mo124186f(expressionResolver, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final TabItemLayout m122191e(DivTabsBinder this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        return new TabItemLayout(this$0.context, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public final void m122198l(final TabTitlesLayoutView tabTitlesLayoutView, ExpressionResolver expressionResolver, DivTabs.TabTitleDelimiter tabTitleDelimiter, BindingContext bindingContext) {
        DisplayMetrics metrics = tabTitlesLayoutView.getResources().getDisplayMetrics();
        DivFixedSize divFixedSize = tabTitleDelimiter.width;
        long jLongValue = ((Number) divFixedSize.value.mo124184c(expressionResolver)).longValue();
        DivSizeUnit divSizeUnit = (DivSizeUnit) divFixedSize.unit.mo124184c(expressionResolver);
        Intrinsics.m151743i(metrics, "metrics");
        final int iM121316C0 = BaseDivViewExtensionsKt.m121316C0(jLongValue, divSizeUnit, metrics);
        DivFixedSize divFixedSize2 = tabTitleDelimiter.height;
        final int iM121316C1 = BaseDivViewExtensionsKt.m121316C0(((Number) divFixedSize2.value.mo124184c(expressionResolver)).longValue(), (DivSizeUnit) divFixedSize2.unit.mo124184c(expressionResolver), metrics);
        DivImageLoader divImageLoader = this.imageLoader;
        String string = ((Uri) tabTitleDelimiter.imageUrl.mo124184c(expressionResolver)).toString();
        final Div2View divView = bindingContext.getDivView();
        LoadReference loadReferenceLoadImage = divImageLoader.loadImage(string, new DivIdLoggingImageDownloadCallback(divView) { // from class: com.yandex.div.core.view2.divs.tabs.DivTabsBinder$applyDelimiterStyle$reference$1
            @Override // com.yandex.div.core.images.DivImageDownloadCallback
            /* JADX INFO: renamed from: a */
            public void mo120048a() {
                super.mo120048a();
                tabTitlesLayoutView.m124042O(null, 0, 0);
            }

            @Override // com.yandex.div.core.images.DivImageDownloadCallback
            /* JADX INFO: renamed from: b */
            public void mo120049b(PictureDrawable pictureDrawable) {
                Intrinsics.m151744j(pictureDrawable, "pictureDrawable");
                super.mo120049b(pictureDrawable);
                tabTitlesLayoutView.m124042O(DrawableKt.m27212b(pictureDrawable, 0, 0, null, 7, null), iM121316C0, iM121316C1);
            }

            @Override // com.yandex.div.core.images.DivImageDownloadCallback
            /* JADX INFO: renamed from: c */
            public void mo120050c(CachedBitmap cachedBitmap) {
                Intrinsics.m151744j(cachedBitmap, "cachedBitmap");
                super.mo120050c(cachedBitmap);
                tabTitlesLayoutView.m124042O(cachedBitmap.m120518a(), iM121316C0, iM121316C1);
            }
        });
        Intrinsics.m151743i(loadReferenceLoadImage, "TabTitlesLayoutView<*>.a…}\n            }\n        )");
        bindingContext.getDivView().m120986C(loadReferenceLoadImage, tabTitlesLayoutView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public final void m122199m(TabTitlesLayoutView tabTitlesLayoutView, ExpressionResolver expressionResolver, DivTabs.TabTitleStyle tabTitleStyle) {
        BaseIndicatorTabLayout.AnimationType animationType;
        int iIntValue = ((Number) tabTitleStyle.activeTextColor.mo124184c(expressionResolver)).intValue();
        int iIntValue2 = ((Number) tabTitleStyle.activeBackgroundColor.mo124184c(expressionResolver)).intValue();
        int iIntValue3 = ((Number) tabTitleStyle.inactiveTextColor.mo124184c(expressionResolver)).intValue();
        Expression expression = tabTitleStyle.inactiveBackgroundColor;
        tabTitlesLayoutView.m124122V(iIntValue, iIntValue2, iIntValue3, expression != null ? ((Number) expression.mo124184c(expressionResolver)).intValue() : 0);
        DisplayMetrics metrics = tabTitlesLayoutView.getResources().getDisplayMetrics();
        Intrinsics.m151743i(metrics, "metrics");
        tabTitlesLayoutView.setTabIndicatorCornersRadii(m122206u(tabTitleStyle, metrics, expressionResolver));
        tabTitlesLayoutView.setTabItemSpacing(BaseDivViewExtensionsKt.m121325H((Long) tabTitleStyle.itemSpacing.mo124184c(expressionResolver), metrics));
        int i3 = WhenMappings.f133839a[((DivTabs.TabTitleStyle.AnimationType) tabTitleStyle.animationType.mo124184c(expressionResolver)).ordinal()];
        if (i3 == 1) {
            animationType = BaseIndicatorTabLayout.AnimationType.SLIDE;
        } else if (i3 == 2) {
            animationType = BaseIndicatorTabLayout.AnimationType.FADE;
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            animationType = BaseIndicatorTabLayout.AnimationType.NONE;
        }
        tabTitlesLayoutView.setAnimationType(animationType);
        tabTitlesLayoutView.setAnimationDuration(((Number) tabTitleStyle.animationDuration.mo124184c(expressionResolver)).longValue());
        tabTitlesLayoutView.setTabTitleStyle(tabTitleStyle);
    }

    /* JADX INFO: renamed from: n */
    private final void m122200n(final DivStatePath path, final BindingContext bindingContext, final DivTabsLayout view, DivTabs oldDiv, final DivTabs div, final DivBinder divBinder, ExpressionSubscriber subscriber) {
        int i3;
        Long l2;
        final ExpressionResolver expressionResolver = bindingContext.getExpressionResolver();
        List<DivTabs.Item> list = div.items;
        final ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        for (DivTabs.Item item : list) {
            DisplayMetrics displayMetrics = view.getResources().getDisplayMetrics();
            Intrinsics.m151743i(displayMetrics, "view.resources.displayMetrics");
            arrayList.add(new DivSimpleTab(item, displayMetrics, expressionResolver));
        }
        DivTabsAdapter divTabsAdapterM122234j = DivTabsBinderKt.m122234j(view.getDivTabsAdapter(), div, expressionResolver);
        if (divTabsAdapterM122234j != null) {
            divTabsAdapterM122234j.m122181I(path);
            divTabsAdapterM122234j.getDivTabsEventManager().m122242g(div);
            if (oldDiv == div) {
                divTabsAdapterM122234j.m122179G();
            } else {
                divTabsAdapterM122234j.m123989v(new BaseDivTabbedCardUi.Input() { // from class: com.yandex.div.core.view2.divs.tabs.e
                    @Override // com.yandex.div.internal.widget.tabs.BaseDivTabbedCardUi.Input
                    /* JADX INFO: renamed from: a */
                    public final List mo122247a() {
                        return DivTabsBinder.m122201o(arrayList);
                    }
                }, expressionResolver, subscriber);
            }
        } else {
            long jLongValue = ((Number) div.selectedTab.mo124184c(expressionResolver)).longValue();
            long j3 = jLongValue >> 31;
            if (j3 == 0 || j3 == -1) {
                i3 = (int) jLongValue;
            } else {
                KAssert kAssert = KAssert.f135472a;
                if (Assert.m123228q()) {
                    Assert.m123222k("Unable convert '" + jLongValue + "' to Int");
                }
                i3 = jLongValue > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }
            m122202p(this, bindingContext, div, view, divBinder, path, arrayList, i3);
        }
        DivTabsBinderKt.m122230f(div.items, expressionResolver, subscriber, new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.tabs.DivTabsBinder$bindAdapter$2
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122213b(Object obj) {
                DivTabsAdapter divTabsAdapter = view.getDivTabsAdapter();
                if (divTabsAdapter != null) {
                    divTabsAdapter.m122179G();
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122213b(obj);
                return Unit.f175455a;
            }
        });
        Function1<Long, Unit> function1 = new Function1<Long, Unit>() { // from class: com.yandex.div.core.view2.divs.tabs.DivTabsBinder$bindAdapter$selectTab$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122216b(long j4) {
                PagerController pager;
                int i4;
                this.f133855g.oldDivSelectedTab = Long.valueOf(j4);
                DivTabsAdapter divTabsAdapter = view.getDivTabsAdapter();
                if (divTabsAdapter == null || (pager = divTabsAdapter.getPager()) == null) {
                    return;
                }
                long j5 = j4 >> 31;
                if (j5 == 0 || j5 == -1) {
                    i4 = (int) j4;
                } else {
                    KAssert kAssert2 = KAssert.f135472a;
                    if (Assert.m123228q()) {
                        Assert.m123222k("Unable convert '" + j4 + "' to Int");
                    }
                    i4 = j4 > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
                }
                if (pager.m122243a() != i4) {
                    pager.m122244b(i4);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122216b(((Number) obj).longValue());
                return Unit.f175455a;
            }
        };
        subscriber.mo120776c(div.dynamicHeight.mo124186f(expressionResolver, new Function1<Boolean, Unit>() { // from class: com.yandex.div.core.view2.divs.tabs.DivTabsBinder$bindAdapter$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122214b(boolean z2) {
                int iM122243a;
                PagerController pager;
                DivTabsAdapter divTabsAdapter = view.getDivTabsAdapter();
                if (divTabsAdapter == null || divTabsAdapter.getIsDynamicHeight() != z2) {
                    DivTabsBinder divTabsBinder = this;
                    BindingContext bindingContext2 = bindingContext;
                    DivTabs divTabs = div;
                    DivTabsLayout divTabsLayout = view;
                    DivBinder divBinder2 = divBinder;
                    DivStatePath divStatePath = path;
                    List list2 = arrayList;
                    DivTabsAdapter divTabsAdapter2 = divTabsLayout.getDivTabsAdapter();
                    if (divTabsAdapter2 == null || (pager = divTabsAdapter2.getPager()) == null) {
                        long jLongValue2 = ((Number) div.selectedTab.mo124184c(expressionResolver)).longValue();
                        long j4 = jLongValue2 >> 31;
                        if (j4 == 0 || j4 == -1) {
                            iM122243a = (int) jLongValue2;
                        } else {
                            KAssert kAssert2 = KAssert.f135472a;
                            if (Assert.m123228q()) {
                                Assert.m123222k("Unable convert '" + jLongValue2 + "' to Int");
                            }
                            iM122243a = jLongValue2 > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
                        }
                    } else {
                        iM122243a = pager.m122243a();
                    }
                    DivTabsBinder.m122202p(divTabsBinder, bindingContext2, divTabs, divTabsLayout, divBinder2, divStatePath, list2, iM122243a);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122214b(((Boolean) obj).booleanValue());
                return Unit.f175455a;
            }
        }));
        subscriber.mo120776c(div.selectedTab.mo124186f(expressionResolver, function1));
        Div2View divView = bindingContext.getDivView();
        boolean z2 = Intrinsics.m151739e(divView.getPrevDataTag(), DivDataTag.f131593b) || Intrinsics.m151739e(divView.getDataTag(), divView.getPrevDataTag());
        long jLongValue2 = ((Number) div.selectedTab.mo124184c(expressionResolver)).longValue();
        if (!z2 || (l2 = this.oldDivSelectedTab) == null || l2.longValue() != jLongValue2) {
            function1.invoke(Long.valueOf(jLongValue2));
        }
        subscriber.mo120776c(div.switchTabsByContentSwipeEnabled.mo124187g(expressionResolver, new Function1<Boolean, Unit>() { // from class: com.yandex.div.core.view2.divs.tabs.DivTabsBinder$bindAdapter$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122215b(boolean z3) {
                DivTabsAdapter divTabsAdapter = view.getDivTabsAdapter();
                if (divTabsAdapter != null) {
                    divTabsAdapter.m123990w(this.m122208w(div.items.size() - 1, z3));
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122215b(((Boolean) obj).booleanValue());
                return Unit.f175455a;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final List m122201o(List list) {
        Intrinsics.m151744j(list, "$list");
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final void m122202p(DivTabsBinder divTabsBinder, BindingContext bindingContext, DivTabs divTabs, DivTabsLayout divTabsLayout, DivBinder divBinder, DivStatePath divStatePath, final List list, int i3) {
        DivTabsAdapter divTabsAdapterM122205t = divTabsBinder.m122205t(bindingContext, divTabs, divTabsLayout, divBinder, divStatePath);
        divTabsAdapterM122205t.m122180H(new BaseDivTabbedCardUi.Input() { // from class: com.yandex.div.core.view2.divs.tabs.b
            @Override // com.yandex.div.internal.widget.tabs.BaseDivTabbedCardUi.Input
            /* JADX INFO: renamed from: a */
            public final List mo122247a() {
                return DivTabsBinder.m122203q(list);
            }
        }, i3);
        divTabsLayout.setDivTabsAdapter(divTabsAdapterM122205t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final List m122203q(List list) {
        Intrinsics.m151744j(list, "$list");
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final void m122204s(DivTabsBinder this$0, Div2View divView) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(divView, "$divView");
        this$0.div2Logger.mo119961q(divView);
    }

    /* JADX INFO: renamed from: t */
    private final DivTabsAdapter m122205t(BindingContext bindingContext, DivTabs div, DivTabsLayout view, DivBinder divBinder, DivStatePath path) {
        final DivTabsEventManager divTabsEventManager = new DivTabsEventManager(bindingContext, this.actionBinder, this.div2Logger, this.visibilityActionTracker, view, div);
        boolean zBooleanValue = ((Boolean) div.dynamicHeight.mo124184c(bindingContext.getExpressionResolver())).booleanValue();
        HeightCalculatorFactory heightCalculatorFactory = zBooleanValue ? new HeightCalculatorFactory() { // from class: com.yandex.div.core.view2.divs.tabs.f
            @Override // com.yandex.div.internal.widget.tabs.HeightCalculatorFactory
            /* JADX INFO: renamed from: a */
            public final ViewPagerFixedSizeLayout.HeightCalculator mo122249a(ViewGroup viewGroup, HeightCalculatorFactory.MeasureTabHeightFn measureTabHeightFn, HeightCalculatorFactory.GetTabCountFn getTabCountFn) {
                return new DynamicCardHeightCalculator(viewGroup, measureTabHeightFn, getTabCountFn);
            }
        } : new HeightCalculatorFactory() { // from class: com.yandex.div.core.view2.divs.tabs.g
            @Override // com.yandex.div.internal.widget.tabs.HeightCalculatorFactory
            /* JADX INFO: renamed from: a */
            public final ViewPagerFixedSizeLayout.HeightCalculator mo122249a(ViewGroup viewGroup, HeightCalculatorFactory.MeasureTabHeightFn measureTabHeightFn, HeightCalculatorFactory.GetTabCountFn getTabCountFn) {
                return new MaxCardHeightCalculator(viewGroup, measureTabHeightFn, getTabCountFn);
            }
        };
        int currentItem = view.getViewPager().getCurrentItem();
        final int currentItem2 = view.getViewPager().getCurrentItem();
        if (currentItem2 == currentItem) {
            UiThreadHandler.f135722a.m123564e(new Function0<Unit>() { // from class: com.yandex.div.core.view2.divs.tabs.DivTabsBinder$createAdapter$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168504invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168504invoke() {
                    divTabsEventManager.m122241f(currentItem2);
                }
            });
        }
        return new DivTabsAdapter(this.viewPool, view, m122209x(), heightCalculatorFactory, zBooleanValue, bindingContext, this.textStyleProvider, this.viewCreator, divBinder, divTabsEventManager, path, this.divPatchCache);
    }

    /* JADX INFO: renamed from: u */
    private final float[] m122206u(DivTabs.TabTitleStyle tabTitleStyle, DisplayMetrics displayMetrics, ExpressionResolver expressionResolver) {
        float fM122207v;
        Expression expression;
        Expression expression2;
        Expression expression3;
        Expression expression4;
        Expression expression5 = tabTitleStyle.cornerRadius;
        if (expression5 != null) {
            fM122207v = m122207v(expression5, expressionResolver, displayMetrics);
        } else {
            fM122207v = tabTitleStyle.cornersRadius == null ? -1.0f : 0.0f;
        }
        DivCornersRadius divCornersRadius = tabTitleStyle.cornersRadius;
        float fM122207v2 = (divCornersRadius == null || (expression4 = divCornersRadius.topLeft) == null) ? fM122207v : m122207v(expression4, expressionResolver, displayMetrics);
        DivCornersRadius divCornersRadius2 = tabTitleStyle.cornersRadius;
        float fM122207v3 = (divCornersRadius2 == null || (expression3 = divCornersRadius2.topRight) == null) ? fM122207v : m122207v(expression3, expressionResolver, displayMetrics);
        DivCornersRadius divCornersRadius3 = tabTitleStyle.cornersRadius;
        float fM122207v4 = (divCornersRadius3 == null || (expression2 = divCornersRadius3.bottomLeft) == null) ? fM122207v : m122207v(expression2, expressionResolver, displayMetrics);
        DivCornersRadius divCornersRadius4 = tabTitleStyle.cornersRadius;
        if (divCornersRadius4 != null && (expression = divCornersRadius4.bottomRight) != null) {
            fM122207v = m122207v(expression, expressionResolver, displayMetrics);
        }
        return new float[]{fM122207v2, fM122207v2, fM122207v3, fM122207v3, fM122207v, fM122207v, fM122207v4, fM122207v4};
    }

    /* JADX INFO: renamed from: v */
    private static final float m122207v(Expression expression, ExpressionResolver expressionResolver, DisplayMetrics displayMetrics) {
        return BaseDivViewExtensionsKt.m121325H((Long) expression.mo124184c(expressionResolver), displayMetrics);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public final Set m122208w(int lastPageNumber, boolean isSwipeEnabled) {
        return isSwipeEnabled ? new LinkedHashSet() : CollectionsKt.m151145s1(new IntRange(0, lastPageNumber));
    }

    /* JADX INFO: renamed from: x */
    private final BaseDivTabbedCardUi.TabbedCardConfig m122209x() {
        return new BaseDivTabbedCardUi.TabbedCardConfig(R.id.f131614a, R.id.f131630q, R.id.f131628o, true, false, "DIV2.TAB_HEADER_VIEW", "DIV2.TAB_ITEM_VIEW");
    }

    /* JADX INFO: renamed from: y */
    private final void m122210y(final DivTabsLayout divTabsLayout, final ExpressionResolver expressionResolver, final DivTabs.TabTitleDelimiter tabTitleDelimiter, final BindingContext bindingContext) {
        if (tabTitleDelimiter == null) {
            return;
        }
        m122198l(divTabsLayout.getTitleLayout(), expressionResolver, tabTitleDelimiter, bindingContext);
        Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.tabs.DivTabsBinder$observeDividerStyle$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122222b(Object obj) {
                this.f133868g.m122198l(divTabsLayout.getTitleLayout(), expressionResolver, tabTitleDelimiter, bindingContext);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122222b(obj);
                return Unit.f175455a;
            }
        };
        tabTitleDelimiter.width.value.mo124186f(expressionResolver, function1);
        tabTitleDelimiter.width.unit.mo124186f(expressionResolver, function1);
        tabTitleDelimiter.height.value.mo124186f(expressionResolver, function1);
        tabTitleDelimiter.height.unit.mo124186f(expressionResolver, function1);
        tabTitleDelimiter.imageUrl.mo124186f(expressionResolver, function1);
    }

    /* JADX INFO: renamed from: z */
    private final void m122211z(final TabTitlesLayoutView tabTitlesLayoutView, final DivTabs divTabs, final ExpressionResolver expressionResolver) {
        DivEdgeInsets divEdgeInsets;
        Expression expression;
        DivEdgeInsets divEdgeInsets2;
        Expression expression2;
        Expression expression3;
        Expression expression4;
        Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.tabs.DivTabsBinder$observeHeight$applyHeight$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122223b(Object obj) {
                DivTabs.TabTitleStyle tabTitleStyle = divTabs.tabTitleStyle;
                if (tabTitleStyle == null) {
                    tabTitleStyle = DivTabsBinder.f133827m;
                }
                DivEdgeInsets divEdgeInsets3 = tabTitleStyle.paddings;
                DivEdgeInsets divEdgeInsets4 = divTabs.titlePaddings;
                Expression expression5 = tabTitleStyle.lineHeight;
                long jLongValue = (expression5 != null ? ((Number) expression5.mo124184c(expressionResolver)).longValue() : (long) (((Number) tabTitleStyle.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_SIZE java.lang.String.mo124184c(expressionResolver)).floatValue() * 1.3f)) + ((Number) divEdgeInsets3.top.mo124184c(expressionResolver)).longValue() + ((Number) divEdgeInsets3.bottom.mo124184c(expressionResolver)).longValue() + ((Number) divEdgeInsets4.top.mo124184c(expressionResolver)).longValue() + ((Number) divEdgeInsets4.bottom.mo124184c(expressionResolver)).longValue();
                DisplayMetrics metrics = tabTitlesLayoutView.getResources().getDisplayMetrics();
                ViewGroup.LayoutParams layoutParams = tabTitlesLayoutView.getLayoutParams();
                Long lValueOf = Long.valueOf(jLongValue);
                Intrinsics.m151743i(metrics, "metrics");
                layoutParams.height = BaseDivViewExtensionsKt.m121383p0(lValueOf, metrics);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122223b(obj);
                return Unit.f175455a;
            }
        };
        Disposable disposableMo124186f = null;
        function1.invoke(null);
        ExpressionSubscriber expressionSubscriberM120807a = ReleasablesKt.m120807a(tabTitlesLayoutView);
        DivTabs.TabTitleStyle tabTitleStyle = divTabs.tabTitleStyle;
        expressionSubscriberM120807a.mo120776c((tabTitleStyle == null || (expression4 = tabTitleStyle.lineHeight) == null) ? null : expression4.mo124186f(expressionResolver, function1));
        DivTabs.TabTitleStyle tabTitleStyle2 = divTabs.tabTitleStyle;
        expressionSubscriberM120807a.mo120776c((tabTitleStyle2 == null || (expression3 = tabTitleStyle2.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_SIZE java.lang.String) == null) ? null : expression3.mo124186f(expressionResolver, function1));
        DivTabs.TabTitleStyle tabTitleStyle3 = divTabs.tabTitleStyle;
        expressionSubscriberM120807a.mo120776c((tabTitleStyle3 == null || (divEdgeInsets2 = tabTitleStyle3.paddings) == null || (expression2 = divEdgeInsets2.top) == null) ? null : expression2.mo124186f(expressionResolver, function1));
        DivTabs.TabTitleStyle tabTitleStyle4 = divTabs.tabTitleStyle;
        if (tabTitleStyle4 != null && (divEdgeInsets = tabTitleStyle4.paddings) != null && (expression = divEdgeInsets.bottom) != null) {
            disposableMo124186f = expression.mo124186f(expressionResolver, function1);
        }
        expressionSubscriberM120807a.mo120776c(disposableMo124186f);
        expressionSubscriberM120807a.mo120776c(divTabs.titlePaddings.top.mo124186f(expressionResolver, function1));
        expressionSubscriberM120807a.mo120776c(divTabs.titlePaddings.bottom.mo124186f(expressionResolver, function1));
    }

    /* JADX INFO: renamed from: r */
    public final void m122212r(BindingContext context, final DivTabsLayout view, final DivTabs div, DivBinder divBinder, DivStatePath path) {
        DivTabsAdapter divTabsAdapter;
        DivTabs divTabsM122185z;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(div, "div");
        Intrinsics.m151744j(divBinder, "divBinder");
        Intrinsics.m151744j(path, "path");
        DivTabs div2 = view.getDiv();
        final ExpressionResolver expressionResolver = context.getExpressionResolver();
        if (div2 == div && (divTabsAdapter = view.getDivTabsAdapter()) != null && (divTabsM122185z = divTabsAdapter.m122185z(expressionResolver, div)) != null) {
            view.setDiv(divTabsM122185z);
            return;
        }
        final Div2View divView = context.getDivView();
        this.baseBinder.m121553M(context, view, div, div2);
        view.setClipToPadding(false);
        Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.tabs.DivTabsBinder$bindView$applyPaddings$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122221b(Object obj) {
                BaseDivViewExtensionsKt.m121394v(view.getTitleLayout(), div.titlePaddings, expressionResolver);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122221b(obj);
                return Unit.f175455a;
            }
        };
        function1.invoke(null);
        div.titlePaddings.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String.mo124186f(expressionResolver, function1);
        div.titlePaddings.right.mo124186f(expressionResolver, function1);
        div.titlePaddings.top.mo124186f(expressionResolver, function1);
        div.titlePaddings.bottom.mo124186f(expressionResolver, function1);
        m122211z(view.getTitleLayout(), div, expressionResolver);
        m122186A(view, expressionResolver, div.tabTitleStyle);
        m122210y(view, expressionResolver, div.tabTitleDelimiter, context);
        view.getPagerLayout().setClipToPadding(false);
        DivTabsBinderKt.m122229e(div.separatorPaddings, expressionResolver, view, new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.tabs.DivTabsBinder$bindView$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122217b(Object obj) {
                BaseDivViewExtensionsKt.m121384q(view.getDivider(), div.separatorPaddings, expressionResolver);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122217b(obj);
                return Unit.f175455a;
            }
        });
        view.mo120776c(div.separatorColor.mo124187g(expressionResolver, new Function1<Integer, Unit>() { // from class: com.yandex.div.core.view2.divs.tabs.DivTabsBinder$bindView$3
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122218b(int i3) {
                view.getDivider().setBackgroundColor(i3);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122218b(((Number) obj).intValue());
                return Unit.f175455a;
            }
        }));
        view.mo120776c(div.hasSeparator.mo124187g(expressionResolver, new Function1<Boolean, Unit>() { // from class: com.yandex.div.core.view2.divs.tabs.DivTabsBinder$bindView$4
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122219b(boolean z2) {
                view.getDivider().setVisibility(z2 ? 0 : 8);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122219b(((Boolean) obj).booleanValue());
                return Unit.f175455a;
            }
        }));
        view.getTitleLayout().setOnScrollChangedListener(new TabTitlesLayoutView.OnScrollChangedListener() { // from class: com.yandex.div.core.view2.divs.tabs.c
            @Override // com.yandex.div.internal.widget.tabs.TabTitlesLayoutView.OnScrollChangedListener
            /* JADX INFO: renamed from: a */
            public final void mo122248a() {
                DivTabsBinder.m122204s(this.f133904a, divView);
            }
        });
        view.getTitleLayout().setFocusTracker(context.getDivView().getInputFocusTracker());
        m122200n(path, context, view, div2, div, divBinder, view);
        view.mo120776c(div.restrictParentScroll.mo124187g(expressionResolver, new Function1<Boolean, Unit>() { // from class: com.yandex.div.core.view2.divs.tabs.DivTabsBinder$bindView$6
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122220b(boolean z2) {
                view.getViewPager().setOnInterceptTouchEventListener(z2 ? ParentScrollRestrictor.f134023a : null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122220b(((Boolean) obj).booleanValue());
                return Unit.f175455a;
            }
        }));
    }
}
