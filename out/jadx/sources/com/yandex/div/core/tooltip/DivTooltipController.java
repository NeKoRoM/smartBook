package com.yandex.div.core.tooltip;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.ViewGroupKt;
import com.json.C13832nb;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.R;
import com.yandex.div.core.DivPreloader;
import com.yandex.div.core.DivTooltipRestrictor;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.core.state.DivStatePath;
import com.yandex.div.core.util.AccessibilityStateProvider;
import com.yandex.div.core.util.SafePopupWindow;
import com.yandex.div.core.util.ViewsKt;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.Div2Builder;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.DivVisibilityActionTracker;
import com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt;
import com.yandex.div.core.view2.errors.ErrorCollectors;
import com.yandex.div.internal.Assert;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.Div;
import com.yandex.div2.DivBase;
import com.yandex.div2.DivSize;
import com.yandex.div2.DivTooltip;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u00002\u00020\u0001B\u0090\u0001\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012O\u0010\u0019\u001aK\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00170\u000fj\u0002`\u0018¢\u0006\u0004\b\u001a\u0010\u001bB?\b\u0017\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u001cJ/\u0010%\u001a\u00020$2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0012¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\u00020$2\u0006\u0010!\u001a\u00020 2\u0006\u0010'\u001a\u00020\u0010H\u0012¢\u0006\u0004\b(\u0010)J/\u0010*\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0012¢\u0006\u0004\b*\u0010+J'\u0010/\u001a\u00020$2\u0006\u0010!\u001a\u00020 2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u0010H\u0012¢\u0006\u0004\b/\u00100J\u001f\u00101\u001a\u00020$2\u0006\u0010!\u001a\u00020 2\u0006\u0010-\u001a\u00020,H\u0012¢\u0006\u0004\b1\u00102J\u0013\u00103\u001a\u00020\u0010*\u00020\u0010H\u0012¢\u0006\u0004\b3\u00104J)\u00107\u001a\u00020$2\u0006\u00106\u001a\u0002052\u0006\u0010!\u001a\u00020 2\b\b\u0002\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b7\u00108J\u001f\u0010<\u001a\u00020$2\u0006\u00109\u001a\u0002052\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020$2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b>\u0010?J'\u0010B\u001a\u00020$2\u0006\u0010'\u001a\u00020\u00102\u000e\u0010A\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010@H\u0016¢\u0006\u0004\bB\u0010CR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\u0006\u001a\u00020\u00058\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010\b\u001a\u00020\u00078\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010\n\u001a\u00020\t8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\f\u001a\u00020\u000b8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\u000e\u001a\u00020\r8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\bN\u0010OR]\u0010\u0019\u001aK\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00170\u000fj\u0002`\u00188\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\bP\u0010QR \u0010A\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020S0R8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b>\u0010TR\u0014\u0010W\u001a\u00020U8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b(\u0010V¨\u0006X"}, m150671d2 = {"Lcom/yandex/div/core/tooltip/DivTooltipController;", "", "Ljavax/inject/Provider;", "Lcom/yandex/div/core/view2/Div2Builder;", "div2Builder", "Lcom/yandex/div/core/DivTooltipRestrictor;", "tooltipRestrictor", "Lcom/yandex/div/core/view2/DivVisibilityActionTracker;", "divVisibilityActionTracker", "Lcom/yandex/div/core/DivPreloader;", "divPreloader", "Lcom/yandex/div/core/view2/errors/ErrorCollectors;", "errorCollectors", "Lcom/yandex/div/core/util/AccessibilityStateProvider;", "accessibilityStateProvider", "Lkotlin/Function3;", "Landroid/view/View;", "Lkotlin/ParameterName;", "name", "contentView", "", "width", "height", "Lcom/yandex/div/core/util/SafePopupWindow;", "Lcom/yandex/div/core/tooltip/CreatePopupCall;", "createPopup", "<init>", "(Ljavax/inject/Provider;Lcom/yandex/div/core/DivTooltipRestrictor;Lcom/yandex/div/core/view2/DivVisibilityActionTracker;Lcom/yandex/div/core/DivPreloader;Lcom/yandex/div/core/view2/errors/ErrorCollectors;Lcom/yandex/div/core/util/AccessibilityStateProvider;Lkotlin/jvm/functions/Function3;)V", "(Ljavax/inject/Provider;Lcom/yandex/div/core/DivTooltipRestrictor;Lcom/yandex/div/core/view2/DivVisibilityActionTracker;Lcom/yandex/div/core/DivPreloader;Lcom/yandex/div/core/util/AccessibilityStateProvider;Lcom/yandex/div/core/view2/errors/ErrorCollectors;)V", "Lcom/yandex/div2/DivTooltip;", "divTooltip", "anchor", "Lcom/yandex/div/core/view2/BindingContext;", "context", "", "multiple", "", "m", "(Lcom/yandex/div2/DivTooltip;Landroid/view/View;Lcom/yandex/div/core/view2/BindingContext;Z)V", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "i", "(Lcom/yandex/div/core/view2/BindingContext;Landroid/view/View;)V", CampaignEx.JSON_KEY_AD_Q, "(Landroid/view/View;Lcom/yandex/div2/DivTooltip;Lcom/yandex/div/core/view2/BindingContext;Z)V", "Lcom/yandex/div2/Div;", TtmlNode.TAG_DIV, "tooltipView", "o", "(Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div2/Div;Landroid/view/View;)V", TtmlNode.TAG_P, "(Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div2/Div;)V", "j", "(Landroid/view/View;)Landroid/view/View;", "", "tooltipId", C13832nb.f102296q, "(Ljava/lang/String;Lcom/yandex/div/core/view2/BindingContext;Z)V", "id", "Lcom/yandex/div/core/view2/Div2View;", "div2View", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/String;Lcom/yandex/div/core/view2/Div2View;)V", "h", "(Lcom/yandex/div/core/view2/BindingContext;)V", "", "tooltips", "l", "(Landroid/view/View;Ljava/util/List;)V", "a", "Ljavax/inject/Provider;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/core/DivTooltipRestrictor;", "c", "Lcom/yandex/div/core/view2/DivVisibilityActionTracker;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div/core/DivPreloader;", "e", "Lcom/yandex/div/core/view2/errors/ErrorCollectors;", "f", "Lcom/yandex/div/core/util/AccessibilityStateProvider;", "g", "Lkotlin/jvm/functions/Function3;", "", "Lcom/yandex/div/core/tooltip/TooltipData;", "Ljava/util/Map;", "Landroid/os/Handler;", "Landroid/os/Handler;", "mainThreadHandler", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
@SourceDebugExtension
public class DivTooltipController {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Provider div2Builder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DivTooltipRestrictor tooltipRestrictor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final DivVisibilityActionTracker divVisibilityActionTracker;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final DivPreloader divPreloader;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final ErrorCollectors errorCollectors;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final AccessibilityStateProvider accessibilityStateProvider;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Function3 createPopup;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Map tooltips;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Handler mainThreadHandler;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DivTooltipController(Provider div2Builder, DivTooltipRestrictor tooltipRestrictor, DivVisibilityActionTracker divVisibilityActionTracker, DivPreloader divPreloader, AccessibilityStateProvider accessibilityStateProvider, ErrorCollectors errorCollectors) {
        this(div2Builder, tooltipRestrictor, divVisibilityActionTracker, divPreloader, errorCollectors, accessibilityStateProvider, new Function3<View, Integer, Integer, SafePopupWindow>() { // from class: com.yandex.div.core.tooltip.DivTooltipController.1
            /* JADX INFO: renamed from: b */
            public final SafePopupWindow m120693b(View c3, int i3, int i4) {
                Intrinsics.m151744j(c3, "c");
                return new DivTooltipWindow(c3, i3, i4, false, 8, null);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m120693b((View) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
            }
        });
        Intrinsics.m151744j(div2Builder, "div2Builder");
        Intrinsics.m151744j(tooltipRestrictor, "tooltipRestrictor");
        Intrinsics.m151744j(divVisibilityActionTracker, "divVisibilityActionTracker");
        Intrinsics.m151744j(divPreloader, "divPreloader");
        Intrinsics.m151744j(accessibilityStateProvider, "accessibilityStateProvider");
        Intrinsics.m151744j(errorCollectors, "errorCollectors");
    }

    public DivTooltipController(Provider div2Builder, DivTooltipRestrictor tooltipRestrictor, DivVisibilityActionTracker divVisibilityActionTracker, DivPreloader divPreloader, ErrorCollectors errorCollectors, AccessibilityStateProvider accessibilityStateProvider, Function3 createPopup) {
        Intrinsics.m151744j(div2Builder, "div2Builder");
        Intrinsics.m151744j(tooltipRestrictor, "tooltipRestrictor");
        Intrinsics.m151744j(divVisibilityActionTracker, "divVisibilityActionTracker");
        Intrinsics.m151744j(divPreloader, "divPreloader");
        Intrinsics.m151744j(errorCollectors, "errorCollectors");
        Intrinsics.m151744j(accessibilityStateProvider, "accessibilityStateProvider");
        Intrinsics.m151744j(createPopup, "createPopup");
        this.div2Builder = div2Builder;
        this.tooltipRestrictor = tooltipRestrictor;
        this.divVisibilityActionTracker = divVisibilityActionTracker;
        this.divPreloader = divPreloader;
        this.errorCollectors = errorCollectors;
        this.accessibilityStateProvider = accessibilityStateProvider;
        this.createPopup = createPopup;
        this.tooltips = new LinkedHashMap();
        this.mainThreadHandler = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: i */
    private void m120681i(BindingContext context, View view) {
        Object tag = view.getTag(R.id.f131631r);
        List<DivTooltip> list = tag instanceof List ? (List) tag : null;
        if (list != null) {
            for (DivTooltip divTooltip : list) {
                ArrayList arrayList = new ArrayList();
                TooltipData tooltipData = (TooltipData) this.tooltips.get(divTooltip.id);
                if (tooltipData != null) {
                    tooltipData.m120708d(true);
                    if (tooltipData.getPopupWindow().isShowing()) {
                        DivTooltipAnimationKt.m120669a(tooltipData.getPopupWindow());
                        tooltipData.getPopupWindow().dismiss();
                    } else {
                        arrayList.add(divTooltip.id);
                        m120685p(context, divTooltip.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String);
                    }
                    DivPreloader.Ticket ticketM120707c = tooltipData.getTicket();
                    if (ticketM120707c != null) {
                        ticketM120707c.cancel();
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    this.tooltips.remove((String) it.next());
                }
            }
        }
        if (view instanceof ViewGroup) {
            Iterator f180295a = ViewGroupKt.m28099b((ViewGroup) view).getF180295a();
            while (f180295a.hasNext()) {
                m120681i(context, (View) f180295a.next());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public View m120682j(View view) {
        Sequence sequenceM28099b;
        View view2;
        FrameLayout frameLayout = view instanceof FrameLayout ? (FrameLayout) view : null;
        return (frameLayout == null || (sequenceM28099b = ViewGroupKt.m28099b(frameLayout)) == null || (view2 = (View) SequencesKt.m157819v(sequenceM28099b)) == null) ? view : view2;
    }

    /* JADX INFO: renamed from: m */
    private void m120683m(final DivTooltip divTooltip, final View anchor, final BindingContext context, final boolean multiple) {
        if (this.tooltips.containsKey(divTooltip.id)) {
            return;
        }
        if (!ViewsKt.m120820d(anchor) || anchor.isLayoutRequested()) {
            anchor.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.yandex.div.core.tooltip.DivTooltipController$showTooltip$$inlined$doOnActualLayout$1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                    Intrinsics.m151744j(view, "view");
                    view.removeOnLayoutChangeListener(this);
                    this.f132332b.m120686q(anchor, divTooltip, context, multiple);
                }
            });
        } else {
            m120686q(anchor, divTooltip, context, multiple);
        }
        if (ViewsKt.m120820d(anchor) || anchor.isLayoutRequested()) {
            return;
        }
        anchor.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public void m120684o(BindingContext context, Div div, View tooltipView) {
        m120685p(context, div);
        DivVisibilityActionTracker.m121167v(this.divVisibilityActionTracker, context.getDivView(), context.getExpressionResolver(), tooltipView, div, null, 16, null);
    }

    /* JADX INFO: renamed from: p */
    private void m120685p(BindingContext context, Div div) {
        DivVisibilityActionTracker.m121167v(this.divVisibilityActionTracker, context.getDivView(), context.getExpressionResolver(), null, div, null, 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public void m120686q(final View anchor, final DivTooltip divTooltip, final BindingContext context, final boolean multiple) {
        final Div2View divView = context.getDivView();
        if (this.tooltipRestrictor.mo120081d(divView, anchor, divTooltip, multiple)) {
            final Div div = divTooltip.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String;
            DivBase divBaseM124531d = div.m124531d();
            final View viewM120952a = ((Div2Builder) this.div2Builder.get()).m120952a(div, context, DivStatePath.INSTANCE.m120584d(0L));
            if (viewM120952a == null) {
                Assert.m123222k("Broken div in popup");
                return;
            }
            DisplayMetrics displayMetrics = context.getDivView().getResources().getDisplayMetrics();
            final ExpressionResolver expressionResolver = context.getExpressionResolver();
            Function3 function3 = this.createPopup;
            DivSize width = divBaseM124531d.getWidth();
            Intrinsics.m151743i(displayMetrics, "displayMetrics");
            final SafePopupWindow safePopupWindow = (SafePopupWindow) function3.invoke(viewM120952a, Integer.valueOf(BaseDivViewExtensionsKt.m121312A0(width, displayMetrics, expressionResolver, null, 4, null)), Integer.valueOf(BaseDivViewExtensionsKt.m121312A0(divBaseM124531d.getHeight(), displayMetrics, expressionResolver, null, 4, null)));
            safePopupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.yandex.div.core.tooltip.c
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    DivTooltipController.m120687r(this.f132361b, divTooltip, context, viewM120952a, divView, anchor);
                }
            });
            DivTooltipControllerKt.m120703j(safePopupWindow);
            DivTooltipAnimationKt.m120672d(safePopupWindow, divTooltip, expressionResolver);
            final TooltipData tooltipData = new TooltipData(safePopupWindow, div, null, false, 8, null);
            this.tooltips.put(divTooltip.id, tooltipData);
            DivPreloader.Ticket ticketM120045h = this.divPreloader.m120045h(div, expressionResolver, new DivPreloader.Callback() { // from class: com.yandex.div.core.tooltip.d
                @Override // com.yandex.div.core.DivPreloader.Callback
                /* JADX INFO: renamed from: a */
                public final void mo120046a(boolean z2) {
                    DivTooltipController.m120688s(tooltipData, anchor, this, divView, divTooltip, multiple, viewM120952a, safePopupWindow, expressionResolver, context, div, z2);
                }
            });
            TooltipData tooltipData2 = (TooltipData) this.tooltips.get(divTooltip.id);
            if (tooltipData2 == null) {
                return;
            }
            tooltipData2.m120709e(ticketM120045h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final void m120687r(DivTooltipController this$0, DivTooltip divTooltip, BindingContext context, View tooltipView, Div2View div2View, View anchor) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(divTooltip, "$divTooltip");
        Intrinsics.m151744j(context, "$context");
        Intrinsics.m151744j(tooltipView, "$tooltipView");
        Intrinsics.m151744j(div2View, "$div2View");
        Intrinsics.m151744j(anchor, "$anchor");
        this$0.tooltips.remove(divTooltip.id);
        this$0.m120685p(context, divTooltip.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String);
        Div div = (Div) this$0.divVisibilityActionTracker.m121171n().get(tooltipView);
        if (div != null) {
            this$0.divVisibilityActionTracker.m121173r(context, tooltipView, div);
        }
        DivTooltipRestrictor.DivTooltipShownCallback divTooltipShownCallbackMo120078a = this$0.tooltipRestrictor.mo120078a();
        if (divTooltipShownCallbackMo120078a != null) {
            divTooltipShownCallbackMo120078a.m120083b(div2View, anchor, divTooltip);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final void m120688s(TooltipData tooltipData, final View anchor, final DivTooltipController this$0, final Div2View div2View, final DivTooltip divTooltip, boolean z2, final View tooltipView, final SafePopupWindow popup, final ExpressionResolver resolver, final BindingContext context, final Div div, boolean z3) {
        Intrinsics.m151744j(tooltipData, "$tooltipData");
        Intrinsics.m151744j(anchor, "$anchor");
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(div2View, "$div2View");
        Intrinsics.m151744j(divTooltip, "$divTooltip");
        Intrinsics.m151744j(tooltipView, "$tooltipView");
        Intrinsics.m151744j(popup, "$popup");
        Intrinsics.m151744j(resolver, "$resolver");
        Intrinsics.m151744j(context, "$context");
        Intrinsics.m151744j(div, "$div");
        if (z3 || tooltipData.getDismissed() || !DivTooltipControllerKt.m120702i(anchor) || !this$0.tooltipRestrictor.mo120081d(div2View, anchor, divTooltip, z2)) {
            return;
        }
        if (!ViewsKt.m120820d(tooltipView) || tooltipView.isLayoutRequested()) {
            tooltipView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.yandex.div.core.tooltip.DivTooltipController$tryShowTooltip$lambda$14$$inlined$doOnActualLayout$1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                    Intrinsics.m151744j(view, "view");
                    view.removeOnLayoutChangeListener(this);
                    Rect rectM120701h = DivTooltipControllerKt.m120701h(div2View);
                    Point pointM120699f = DivTooltipControllerKt.m120699f(tooltipView, anchor, divTooltip, resolver);
                    int iMin = Math.min(tooltipView.getWidth(), rectM120701h.right);
                    int iMin2 = Math.min(tooltipView.getHeight(), rectM120701h.bottom);
                    if (iMin < tooltipView.getWidth()) {
                        this$0.errorCollectors.m122383a(div2View.getDataTag(), div2View.getDivData()).m122381f(new Throwable("Tooltip width > screen size, width was changed"));
                    }
                    if (iMin2 < tooltipView.getHeight()) {
                        this$0.errorCollectors.m122383a(div2View.getDataTag(), div2View.getDivData()).m122381f(new Throwable("Tooltip height > screen size, height was changed"));
                    }
                    popup.update(pointM120699f.x, pointM120699f.y, iMin, iMin2);
                    this$0.m120684o(context, div, tooltipView);
                    DivTooltipRestrictor.DivTooltipShownCallback divTooltipShownCallbackMo120078a = this$0.tooltipRestrictor.mo120078a();
                    if (divTooltipShownCallbackMo120078a != null) {
                        divTooltipShownCallbackMo120078a.m120082a(div2View, anchor, divTooltip);
                    }
                }
            });
        } else {
            Rect rectM120701h = DivTooltipControllerKt.m120701h(div2View);
            Point pointM120699f = DivTooltipControllerKt.m120699f(tooltipView, anchor, divTooltip, resolver);
            int iMin = Math.min(tooltipView.getWidth(), rectM120701h.right);
            int iMin2 = Math.min(tooltipView.getHeight(), rectM120701h.bottom);
            if (iMin < tooltipView.getWidth()) {
                this$0.errorCollectors.m122383a(div2View.getDataTag(), div2View.getDivData()).m122381f(new Throwable("Tooltip width > screen size, width was changed"));
            }
            if (iMin2 < tooltipView.getHeight()) {
                this$0.errorCollectors.m122383a(div2View.getDataTag(), div2View.getDivData()).m122381f(new Throwable("Tooltip height > screen size, height was changed"));
            }
            popup.update(pointM120699f.x, pointM120699f.y, iMin, iMin2);
            this$0.m120684o(context, div, tooltipView);
            DivTooltipRestrictor.DivTooltipShownCallback divTooltipShownCallbackMo120078a = this$0.tooltipRestrictor.mo120078a();
            if (divTooltipShownCallbackMo120078a != null) {
                divTooltipShownCallbackMo120078a.m120082a(div2View, anchor, divTooltip);
            }
        }
        AccessibilityStateProvider accessibilityStateProvider = this$0.accessibilityStateProvider;
        Context context2 = tooltipView.getContext();
        Intrinsics.m151743i(context2, "tooltipView.context");
        if (accessibilityStateProvider.m120716a(context2)) {
            Intrinsics.m151743i(OneShotPreDrawListener.m27830a(tooltipView, new Runnable() { // from class: com.yandex.div.core.tooltip.DivTooltipController$tryShowTooltip$lambda$14$$inlined$doOnPreDraw$1
                @Override // java.lang.Runnable
                public final void run() {
                    View viewM120682j = this$0.m120682j(tooltipView);
                    viewM120682j.sendAccessibilityEvent(8);
                    viewM120682j.performAccessibilityAction(64, null);
                    viewM120682j.sendAccessibilityEvent(32768);
                }
            }), "View.doOnPreDraw(\n    cr…dd(this) { action(this) }");
        }
        popup.showAtLocation(anchor, 0, 0, 0);
        if (((Number) divTooltip.duration.mo124184c(resolver)).longValue() != 0) {
            this$0.mainThreadHandler.postDelayed(new Runnable() { // from class: com.yandex.div.core.tooltip.DivTooltipController$tryShowTooltip$lambda$14$$inlined$postDelayed$default$1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f132348b.m120690k(divTooltip.id, div2View);
                }
            }, ((Number) divTooltip.duration.mo124184c(resolver)).longValue());
        }
    }

    /* JADX INFO: renamed from: h */
    public void m120689h(BindingContext context) {
        Intrinsics.m151744j(context, "context");
        m120681i(context, context.getDivView());
    }

    /* JADX INFO: renamed from: k */
    public void m120690k(String id, Div2View div2View) {
        SafePopupWindow safePopupWindowM120706b;
        Intrinsics.m151744j(id, "id");
        Intrinsics.m151744j(div2View, "div2View");
        TooltipData tooltipData = (TooltipData) this.tooltips.get(id);
        if (tooltipData == null || (safePopupWindowM120706b = tooltipData.getPopupWindow()) == null) {
            return;
        }
        safePopupWindowM120706b.dismiss();
    }

    /* JADX INFO: renamed from: l */
    public void m120691l(View view, List tooltips) {
        Intrinsics.m151744j(view, "view");
        view.setTag(R.id.f131631r, tooltips);
    }

    /* JADX INFO: renamed from: n */
    public void m120692n(String tooltipId, BindingContext context, boolean multiple) {
        Intrinsics.m151744j(tooltipId, "tooltipId");
        Intrinsics.m151744j(context, "context");
        Pair pairM120700g = DivTooltipControllerKt.m120700g(tooltipId, context.getDivView());
        if (pairM120700g != null) {
            m120683m((DivTooltip) pairM120700g.getFirst(), (View) pairM120700g.getSecond(), context, multiple);
        }
    }
}
