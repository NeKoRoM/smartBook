package com.yandex.div.core.view2.divs;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationSet;
import androidx.core.view.ViewGroupKt;
import androidx.transition.Transition;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.Div2Logger;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.core.downloader.DivPatchCache;
import com.yandex.div.core.downloader.DivPatchManager;
import com.yandex.div.core.expression.variables.TwoWayStringVariableBinder;
import com.yandex.div.core.state.DivPathUtils;
import com.yandex.div.core.state.DivStatePath;
import com.yandex.div.core.state.TemporaryDivStateCache;
import com.yandex.div.core.util.DivTreeWalk;
import com.yandex.div.core.util.DivTreeWalkKt;
import com.yandex.div.core.util.DivUtilKt;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.DivBinder;
import com.yandex.div.core.view2.DivTransitionBuilder;
import com.yandex.div.core.view2.DivViewCreator;
import com.yandex.div.core.view2.DivVisibilityActionTracker;
import com.yandex.div.core.view2.animations.DivComparator;
import com.yandex.div.core.view2.animations.DivTransitionsKt;
import com.yandex.div.core.view2.divs.widgets.DivStateLayout;
import com.yandex.div.core.view2.divs.widgets.ReleaseUtils;
import com.yandex.div.core.view2.errors.ErrorCollectors;
import com.yandex.div.core.view2.reuse.ReusableTokenList;
import com.yandex.div.core.view2.state.DivStateTransitionHolder;
import com.yandex.div.internal.KLog;
import com.yandex.div.internal.core.DivItemBuilderResult;
import com.yandex.div.internal.widget.DivLayoutParams;
import com.yandex.div.json.ParsingExceptionKt;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div.logging.Severity;
import com.yandex.div.state.DivStateCache;
import com.yandex.div2.Div;
import com.yandex.div2.DivAction;
import com.yandex.div2.DivAlignmentHorizontal;
import com.yandex.div2.DivAlignmentVertical;
import com.yandex.div2.DivAnimation;
import com.yandex.div2.DivAnimationInterpolator;
import com.yandex.div2.DivBase;
import com.yandex.div2.DivContentAlignmentHorizontal;
import com.yandex.div2.DivContentAlignmentVertical;
import com.yandex.div2.DivState;
import java.util.Iterator;
import java.util.List;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0001\u0018\u0000 _2\u00020\u0001:\u0001`Bw\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010&\u001a\u00020%*\u00020\u001f2\u0006\u0010!\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010 2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010'J5\u0010.\u001a\u00020%*\u00020\u001f2\u0006\u0010!\u001a\u00020 2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\b\u0010-\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b.\u0010/J)\u00102\u001a\u00020%2\b\u00101\u001a\u0004\u0018\u0001002\u0006\u0010)\u001a\u00020(2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b2\u00103JG\u0010<\u001a\u0004\u0018\u00010;2\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u00020 2\u0006\u00108\u001a\u0002072\b\u00109\u001a\u0004\u0018\u0001072\b\u0010:\u001a\u0004\u0018\u0001002\b\u00101\u001a\u0004\u0018\u000100H\u0002¢\u0006\u0004\b<\u0010=J\u0013\u0010>\u001a\u00020%*\u000200H\u0002¢\u0006\u0004\b>\u0010?JC\u0010F\u001a\u0004\u0018\u00010;2\u0006\u0010A\u001a\u00020@2\u0006\u0010C\u001a\u00020B2\u0006\u00108\u001a\u0002072\b\u00109\u001a\u0004\u0018\u0001072\u0006\u0010D\u001a\u00020#2\u0006\u0010E\u001a\u00020#H\u0002¢\u0006\u0004\bF\u0010GJ?\u0010H\u001a\u0004\u0018\u00010;2\u0006\u00105\u001a\u0002042\u0006\u00108\u001a\u0002072\b\u00109\u001a\u0004\u0018\u0001072\b\u0010:\u001a\u0004\u0018\u0001002\b\u00101\u001a\u0004\u0018\u000100H\u0002¢\u0006\u0004\bH\u0010IJ-\u0010K\u001a\u00020%2\u0006\u00105\u001a\u0002042\u0006\u0010J\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020 2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\bK\u0010LR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010WR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010XR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010YR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010ZR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010[R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010\\R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010]R\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010^¨\u0006a"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivStateBinder;", "", "Lcom/yandex/div/core/view2/divs/DivBaseBinder;", "baseBinder", "Lcom/yandex/div/core/view2/DivViewCreator;", "viewCreator", "Ljavax/inject/Provider;", "Lcom/yandex/div/core/view2/DivBinder;", "viewBinder", "Lcom/yandex/div/state/DivStateCache;", "divStateCache", "Lcom/yandex/div/core/state/TemporaryDivStateCache;", "temporaryStateCache", "Lcom/yandex/div/core/view2/divs/DivActionBinder;", "divActionBinder", "Lcom/yandex/div/core/view2/divs/DivActionBeaconSender;", "divActionBeaconSender", "Lcom/yandex/div/core/downloader/DivPatchManager;", "divPatchManager", "Lcom/yandex/div/core/downloader/DivPatchCache;", "divPatchCache", "Lcom/yandex/div/core/Div2Logger;", "div2Logger", "Lcom/yandex/div/core/view2/DivVisibilityActionTracker;", "divVisibilityActionTracker", "Lcom/yandex/div/core/view2/errors/ErrorCollectors;", "errorCollectors", "Lcom/yandex/div/core/expression/variables/TwoWayStringVariableBinder;", "variableBinder", "<init>", "(Lcom/yandex/div/core/view2/divs/DivBaseBinder;Lcom/yandex/div/core/view2/DivViewCreator;Ljavax/inject/Provider;Lcom/yandex/div/state/DivStateCache;Lcom/yandex/div/core/state/TemporaryDivStateCache;Lcom/yandex/div/core/view2/divs/DivActionBinder;Lcom/yandex/div/core/view2/divs/DivActionBeaconSender;Lcom/yandex/div/core/downloader/DivPatchManager;Lcom/yandex/div/core/downloader/DivPatchCache;Lcom/yandex/div/core/Div2Logger;Lcom/yandex/div/core/view2/DivVisibilityActionTracker;Lcom/yandex/div/core/view2/errors/ErrorCollectors;Lcom/yandex/div/core/expression/variables/TwoWayStringVariableBinder;)V", "Lcom/yandex/div/core/view2/divs/widgets/DivStateLayout;", "Lcom/yandex/div2/DivState;", TtmlNode.TAG_DIV, "oldDiv", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "", "h", "(Lcom/yandex/div/core/view2/divs/widgets/DivStateLayout;Lcom/yandex/div2/DivState;Lcom/yandex/div2/DivState;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "Lcom/yandex/div/core/view2/Div2View;", "divView", "Lcom/yandex/div/core/state/DivStatePath;", "divStatePath", "", "currentStateId", "i", "(Lcom/yandex/div/core/view2/divs/widgets/DivStateLayout;Lcom/yandex/div2/DivState;Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div/core/state/DivStatePath;Ljava/lang/String;)V", "Landroid/view/View;", "outgoing", "m", "(Landroid/view/View;Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "Lcom/yandex/div/core/view2/BindingContext;", "context", "divState", "Lcom/yandex/div2/DivState$State;", "incomingState", "outgoingState", "incoming", "Landroidx/transition/Transition;", "j", "(Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div2/DivState;Lcom/yandex/div2/DivState$State;Lcom/yandex/div2/DivState$State;Landroid/view/View;Landroid/view/View;)Landroidx/transition/Transition;", "g", "(Landroid/view/View;)V", "Lcom/yandex/div/core/view2/DivTransitionBuilder;", "transitionBuilder", "Lcom/yandex/div/core/view2/state/DivStateTransitionHolder;", "transitionHolder", "incomingResolver", "outgoingResolver", "l", "(Lcom/yandex/div/core/view2/DivTransitionBuilder;Lcom/yandex/div/core/view2/state/DivStateTransitionHolder;Lcom/yandex/div2/DivState$State;Lcom/yandex/div2/DivState$State;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/json/expressions/ExpressionResolver;)Landroidx/transition/Transition;", CampaignEx.JSON_KEY_AD_K, "(Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div2/DivState$State;Lcom/yandex/div2/DivState$State;Landroid/view/View;Landroid/view/View;)Landroidx/transition/Transition;", TtmlNode.TAG_LAYOUT, "f", "(Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div/core/view2/divs/widgets/DivStateLayout;Lcom/yandex/div2/DivState;Lcom/yandex/div/core/state/DivStatePath;)V", "a", "Lcom/yandex/div/core/view2/divs/DivBaseBinder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/core/view2/DivViewCreator;", "c", "Ljavax/inject/Provider;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div/state/DivStateCache;", "e", "Lcom/yandex/div/core/state/TemporaryDivStateCache;", "Lcom/yandex/div/core/view2/divs/DivActionBinder;", "Lcom/yandex/div/core/view2/divs/DivActionBeaconSender;", "Lcom/yandex/div/core/downloader/DivPatchManager;", "Lcom/yandex/div/core/downloader/DivPatchCache;", "Lcom/yandex/div/core/Div2Logger;", "Lcom/yandex/div/core/view2/DivVisibilityActionTracker;", "Lcom/yandex/div/core/view2/errors/ErrorCollectors;", "Lcom/yandex/div/core/expression/variables/TwoWayStringVariableBinder;", C13832nb.f102296q, "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
@SourceDebugExtension
public final class DivStateBinder {

    /* JADX INFO: renamed from: n */
    private static final Companion f133428n = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivBaseBinder baseBinder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DivViewCreator viewCreator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Provider viewBinder;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final DivStateCache divStateCache;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final TemporaryDivStateCache temporaryStateCache;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final DivActionBinder divActionBinder;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final DivActionBeaconSender divActionBeaconSender;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final DivPatchManager divPatchManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final DivPatchCache divPatchCache;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Div2Logger div2Logger;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final DivVisibilityActionTracker divVisibilityActionTracker;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ErrorCollectors errorCollectors;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final TwoWayStringVariableBinder variableBinder;

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivStateBinder$Companion;", "", "()V", "TAG", "", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public DivStateBinder(DivBaseBinder baseBinder, DivViewCreator viewCreator, Provider viewBinder, DivStateCache divStateCache, TemporaryDivStateCache temporaryStateCache, DivActionBinder divActionBinder, DivActionBeaconSender divActionBeaconSender, DivPatchManager divPatchManager, DivPatchCache divPatchCache, Div2Logger div2Logger, DivVisibilityActionTracker divVisibilityActionTracker, ErrorCollectors errorCollectors, TwoWayStringVariableBinder variableBinder) {
        Intrinsics.m151744j(baseBinder, "baseBinder");
        Intrinsics.m151744j(viewCreator, "viewCreator");
        Intrinsics.m151744j(viewBinder, "viewBinder");
        Intrinsics.m151744j(divStateCache, "divStateCache");
        Intrinsics.m151744j(temporaryStateCache, "temporaryStateCache");
        Intrinsics.m151744j(divActionBinder, "divActionBinder");
        Intrinsics.m151744j(divActionBeaconSender, "divActionBeaconSender");
        Intrinsics.m151744j(divPatchManager, "divPatchManager");
        Intrinsics.m151744j(divPatchCache, "divPatchCache");
        Intrinsics.m151744j(div2Logger, "div2Logger");
        Intrinsics.m151744j(divVisibilityActionTracker, "divVisibilityActionTracker");
        Intrinsics.m151744j(errorCollectors, "errorCollectors");
        Intrinsics.m151744j(variableBinder, "variableBinder");
        this.baseBinder = baseBinder;
        this.viewCreator = viewCreator;
        this.viewBinder = viewBinder;
        this.divStateCache = divStateCache;
        this.temporaryStateCache = temporaryStateCache;
        this.divActionBinder = divActionBinder;
        this.divActionBeaconSender = divActionBeaconSender;
        this.divPatchManager = divPatchManager;
        this.divPatchCache = divPatchCache;
        this.div2Logger = div2Logger;
        this.divVisibilityActionTracker = divVisibilityActionTracker;
        this.errorCollectors = errorCollectors;
        this.variableBinder = variableBinder;
    }

    /* JADX INFO: renamed from: g */
    private final void m121884g(View view) {
        view.setLayoutParams(new DivLayoutParams(-1, -2));
    }

    /* JADX INFO: renamed from: h */
    private final void m121885h(DivStateLayout divStateLayout, DivState divState, DivState divState2, ExpressionResolver expressionResolver) {
        DivAlignmentHorizontal divAlignmentHorizontalM121389s0;
        DivAlignmentVertical divAlignmentVertical;
        Expression alignmentHorizontal = divState.getAlignmentHorizontal();
        Expression alignmentVertical = divState.getAlignmentVertical();
        DivAlignmentVertical divAlignmentVerticalM121391t0 = null;
        if (Intrinsics.m151739e(alignmentHorizontal, divState2 != null ? divState2.getAlignmentHorizontal() : null)) {
            if (Intrinsics.m151739e(alignmentVertical, divState2 != null ? divState2.getAlignmentVertical() : null)) {
                return;
            }
        }
        if (alignmentHorizontal == null || (divAlignmentHorizontalM121389s0 = (DivAlignmentHorizontal) alignmentHorizontal.mo124184c(expressionResolver)) == null) {
            DivContentAlignmentHorizontal divContentAlignmentHorizontalM121339O = BaseDivViewExtensionsKt.m121339O(divStateLayout, expressionResolver);
            divAlignmentHorizontalM121389s0 = divContentAlignmentHorizontalM121339O != null ? BaseDivViewExtensionsKt.m121389s0(divContentAlignmentHorizontalM121339O) : null;
        }
        if (alignmentVertical == null || (divAlignmentVertical = (DivAlignmentVertical) alignmentVertical.mo124184c(expressionResolver)) == null) {
            DivContentAlignmentVertical divContentAlignmentVerticalM121341P = BaseDivViewExtensionsKt.m121341P(divStateLayout, expressionResolver);
            if (divContentAlignmentVerticalM121341P != null) {
                divAlignmentVerticalM121391t0 = BaseDivViewExtensionsKt.m121391t0(divContentAlignmentVerticalM121341P);
            }
        } else {
            divAlignmentVerticalM121391t0 = divAlignmentVertical;
        }
        BaseDivViewExtensionsKt.m121358d(divStateLayout, divAlignmentHorizontalM121389s0, divAlignmentVerticalM121391t0);
    }

    /* JADX INFO: renamed from: i */
    private final void m121886i(final DivStateLayout divStateLayout, final DivState divState, final Div2View div2View, final DivStatePath divStatePath, final String str) {
        String str2 = divState.stateIdVariable;
        if (str2 == null) {
            return;
        }
        divStateLayout.mo120776c(this.variableBinder.m120482a(div2View, str2, new TwoWayStringVariableBinder.Callbacks() { // from class: com.yandex.div.core.view2.divs.DivStateBinder$observeStateIdVariable$subscription$1
            @Override // com.yandex.div.core.expression.variables.TwoWayVariableBinder.Callbacks
            /* JADX INFO: renamed from: b */
            public void mo120484b(Function1 valueUpdater) {
                Intrinsics.m151744j(valueUpdater, "valueUpdater");
                divStateLayout.setValueUpdater(valueUpdater);
            }

            @Override // com.yandex.div.core.expression.variables.TwoWayVariableBinder.Callbacks
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void mo120483a(String value) {
                if (value == null || Intrinsics.m151739e(value, str)) {
                    return;
                }
                div2View.mo120087g(divStatePath.m120570b(DivPathUtils.m120555i(DivPathUtils.f132232a, divState, null, 1, null), value), true);
            }
        }, divStatePath));
    }

    /* JADX INFO: renamed from: j */
    private final Transition m121887j(BindingContext context, DivState divState, DivState.State incomingState, DivState.State outgoingState, View incoming, View outgoing) {
        BindingContext bindingContextM121346U;
        ExpressionResolver expressionResolver;
        Div div;
        Div div2;
        if (outgoing == null || (bindingContextM121346U = BaseDivViewExtensionsKt.m121346U(outgoing)) == null || (expressionResolver = bindingContextM121346U.getExpressionResolver()) == null) {
            return m121888k(context, incomingState, outgoingState, incoming, outgoing);
        }
        ExpressionResolver expressionResolver2 = context.getExpressionResolver();
        return (!DivTransitionsKt.m121249d(divState, expressionResolver2) || ((outgoingState == null || (div2 = outgoingState.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String) == null || !DivUtilKt.m120768b(div2, expressionResolver)) && ((div = incomingState.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String) == null || !DivUtilKt.m120768b(div, expressionResolver2)))) ? m121888k(context, incomingState, outgoingState, incoming, outgoing) : m121889l(context.getDivView().getViewComponent().mo120207b(), context.getDivView().getViewComponent().mo120208c(), incomingState, outgoingState, expressionResolver2, expressionResolver);
    }

    /* JADX INFO: renamed from: k */
    private final Transition m121888k(BindingContext context, DivState.State incomingState, DivState.State outgoingState, View incoming, View outgoing) {
        List<DivAnimation> listN;
        BindingContext bindingContextM121346U;
        List<DivAnimation> listN2;
        ExpressionResolver expressionResolver = context.getExpressionResolver();
        DivAnimation divAnimation = incomingState.animationIn;
        ExpressionResolver expressionResolver2 = null;
        DivAnimation divAnimation2 = outgoingState != null ? outgoingState.animationOut : null;
        if (divAnimation == null && divAnimation2 == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        if (divAnimation != null && incoming != null) {
            if (divAnimation.name.mo124184c(expressionResolver) != DivAnimation.Name.SET) {
                listN2 = CollectionsKt.m151033e(divAnimation);
            } else {
                listN2 = divAnimation.items;
                if (listN2 == null) {
                    listN2 = CollectionsKt.m151042n();
                }
            }
            for (DivAnimation divAnimation3 : listN2) {
                Transition transitionM121901d = DivStateBinderKt.m121901d(divAnimation3, true, expressionResolver);
                if (transitionM121901d != null) {
                    transitionSet.m41063v0(transitionM121901d.mo41002c(incoming).mo41011k0(((Number) divAnimation3.com.ironsource.mediationsdk.utils.IronSourceConstants.EVENTS_DURATION java.lang.String.mo124184c(expressionResolver)).longValue()).mo41020p0(((Number) divAnimation3.startDelay.mo124184c(expressionResolver)).longValue()).mo41014m0(DivUtilKt.m120769c((DivAnimationInterpolator) divAnimation3.interpolator.mo124184c(expressionResolver))));
                }
            }
        }
        if (outgoing != null && (bindingContextM121346U = BaseDivViewExtensionsKt.m121346U(outgoing)) != null) {
            expressionResolver2 = bindingContextM121346U.getExpressionResolver();
        }
        if (divAnimation2 != null && expressionResolver2 != null) {
            if (divAnimation2.name.mo124184c(expressionResolver2) != DivAnimation.Name.SET) {
                listN = CollectionsKt.m151033e(divAnimation2);
            } else {
                listN = divAnimation2.items;
                if (listN == null) {
                    listN = CollectionsKt.m151042n();
                }
            }
            for (DivAnimation divAnimation4 : listN) {
                Transition transitionM121901d2 = DivStateBinderKt.m121901d(divAnimation4, false, expressionResolver2);
                if (transitionM121901d2 != null) {
                    transitionSet.m41063v0(transitionM121901d2.mo41002c(outgoing).mo41011k0(((Number) divAnimation4.com.ironsource.mediationsdk.utils.IronSourceConstants.EVENTS_DURATION java.lang.String.mo124184c(expressionResolver2)).longValue()).mo41020p0(((Number) divAnimation4.startDelay.mo124184c(expressionResolver2)).longValue()).mo41014m0(DivUtilKt.m120769c((DivAnimationInterpolator) divAnimation4.interpolator.mo124184c(expressionResolver2))));
                }
            }
        }
        if (outgoing != null) {
            outgoing.clearAnimation();
        }
        return transitionSet;
    }

    /* JADX INFO: renamed from: l */
    private final Transition m121889l(DivTransitionBuilder transitionBuilder, DivStateTransitionHolder transitionHolder, DivState.State incomingState, DivState.State outgoingState, ExpressionResolver incomingResolver, ExpressionResolver outgoingResolver) {
        DivTreeWalk divTreeWalkM120766c;
        DivTreeWalk divTreeWalkM120758f;
        Div div;
        DivTreeWalk divTreeWalkM120766c2;
        DivTreeWalk divTreeWalkM120758f2;
        Sequence sequenceR = null;
        if (Intrinsics.m151739e(incomingState, outgoingState)) {
            return null;
        }
        Sequence sequenceR2 = (outgoingState == null || (div = outgoingState.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String) == null || (divTreeWalkM120766c2 = DivTreeWalkKt.m120766c(div, outgoingResolver)) == null || (divTreeWalkM120758f2 = divTreeWalkM120766c2.m120758f(new Function1<Div, Boolean>() { // from class: com.yandex.div.core.view2.divs.DivStateBinder$setupTransitions$transition$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Div div2) {
                Intrinsics.m151744j(div2, "div");
                return Boolean.valueOf(!(div2 instanceof Div.State));
            }
        })) == null) ? null : SequencesKt.m157815r(divTreeWalkM120758f2, new Function1<DivItemBuilderResult, Boolean>() { // from class: com.yandex.div.core.view2.divs.DivStateBinder$setupTransitions$transition$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(DivItemBuilderResult item) {
                Intrinsics.m151744j(item, "item");
                List transitionTriggers = item.m123281c().m124531d().getTransitionTriggers();
                return Boolean.valueOf(transitionTriggers != null ? DivTransitionsKt.m121251f(transitionTriggers) : true);
            }
        });
        Div div2 = incomingState.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String;
        if (div2 != null && (divTreeWalkM120766c = DivTreeWalkKt.m120766c(div2, incomingResolver)) != null && (divTreeWalkM120758f = divTreeWalkM120766c.m120758f(new Function1<Div, Boolean>() { // from class: com.yandex.div.core.view2.divs.DivStateBinder$setupTransitions$transition$3
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Div div3) {
                Intrinsics.m151744j(div3, "div");
                return Boolean.valueOf(!(div3 instanceof Div.State));
            }
        })) != null) {
            sequenceR = SequencesKt.m157815r(divTreeWalkM120758f, new Function1<DivItemBuilderResult, Boolean>() { // from class: com.yandex.div.core.view2.divs.DivStateBinder$setupTransitions$transition$4
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(DivItemBuilderResult item) {
                    Intrinsics.m151744j(item, "item");
                    List transitionTriggers = item.m123281c().m124531d().getTransitionTriggers();
                    return Boolean.valueOf(transitionTriggers != null ? DivTransitionsKt.m121251f(transitionTriggers) : true);
                }
            });
        }
        TransitionSet transitionSetM121094d = transitionBuilder.m121094d(sequenceR2, sequenceR, outgoingResolver, incomingResolver);
        transitionHolder.m122559a(transitionSetM121094d);
        return transitionSetM121094d;
    }

    /* JADX INFO: renamed from: m */
    private final void m121890m(View outgoing, Div2View divView, ExpressionResolver resolver) {
        if (outgoing instanceof ViewGroup) {
            for (View view : ViewGroupKt.m28099b((ViewGroup) outgoing)) {
                Div divM121010y0 = divView.m121010y0(view);
                if (divM121010y0 != null) {
                    DivVisibilityActionTracker.m121167v(this.divVisibilityActionTracker, divView, resolver, null, divM121010y0, null, 16, null);
                }
                m121890m(view, divView, resolver);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:81:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:86:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:88:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:98:0x021b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: f */
    public final void m121891f(BindingContext context, final DivStateLayout layout, DivState div, final DivStatePath divStatePath) {
        Object next;
        Object next2;
        View view;
        DivState.State state;
        DivState.State state2;
        Div div2;
        ExpressionResolver expressionResolver;
        Div2View div2View;
        ExpressionResolver expressionResolver2;
        DivStatePath divStatePath2;
        View view2;
        View view3;
        DivStatePath divStatePath3;
        boolean z2;
        View view4;
        DivState.State state3;
        View view5;
        DivBase divBaseM124531d;
        View view6;
        ReusableTokenList currentRebindReusableList$div_release;
        Function1<String, Unit> valueUpdater;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(layout, "layout");
        Intrinsics.m151744j(div, "div");
        Intrinsics.m151744j(divStatePath, "divStatePath");
        DivState div3 = layout.getDiv();
        Div activeStateDiv = layout.getActiveStateDiv();
        BindingContext bindingContext = layout.getBindingContext();
        ExpressionResolver expressionResolver3 = bindingContext != null ? bindingContext.getExpressionResolver() : null;
        final Div2View divView = context.getDivView();
        this.baseBinder.m121553M(context, layout, div, div3);
        ExpressionResolver expressionResolver4 = context.getExpressionResolver();
        m121885h(layout, div, div3, expressionResolver4);
        String strM119933a = divView.getDivTag().m119933a();
        Intrinsics.m151743i(strM119933a, "divView.divTag.id");
        String strM120559h = DivPathUtils.f132232a.m120559h(div, new Function0<Unit>() { // from class: com.yandex.div.core.view2.divs.DivStateBinder$bindView$id$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168502invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168502invoke() {
                this.f133461g.errorCollectors.m122383a(divView.getDataTag(), divView.getDivData()).m122380e(ParsingExceptionKt.m124154j("id", divStatePath.toString()));
            }
        });
        String str = divStatePath + '/' + strM120559h;
        String strM120602b = this.temporaryStateCache.m120602b(strM119933a, str);
        if (strM120602b == null) {
            strM120602b = this.divStateCache.mo124214a(strM119933a, str);
        }
        String str2 = strM120602b;
        if (str2 != null && (valueUpdater = layout.getValueUpdater()) != null) {
            valueUpdater.invoke(str2);
        }
        String str3 = str2;
        m121886i(layout, div, divView, divStatePath, str3);
        Iterator it = div.states.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.m151739e(((DivState.State) next).stateId, layout.getStateId()));
        DivState.State stateM120771e = (DivState.State) next;
        if (stateM120771e == null) {
            stateM120771e = DivUtilKt.m120771e(div, expressionResolver4);
        }
        DivState.State state4 = stateM120771e;
        Iterator it2 = div.states.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
            String str4 = str3;
            if (Intrinsics.m151739e(((DivState.State) next2).stateId, str4)) {
                break;
            } else {
                str3 = str4;
            }
        }
        DivState.State stateM120771e2 = (DivState.State) next2;
        if (stateM120771e2 == null) {
            stateM120771e2 = DivUtilKt.m120771e(div, expressionResolver4);
        }
        DivState.State state5 = stateM120771e2;
        if (state4 == null || state5 == null) {
            return;
        }
        DivStatePath divStatePathM120570b = divStatePath.m120570b(strM120559h, state5.stateId);
        Div div4 = state5.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String;
        DivBase divBaseM124531d2 = div4 != null ? div4.m124531d() : null;
        View childAt = layout.getChildCount() > 0 ? layout.getChildAt(0) : null;
        View viewM122535c = (div4 == null || (currentRebindReusableList$div_release = divView.getCurrentRebindReusableList$div_release()) == null) ? null : currentRebindReusableList$div_release.m122535c(div4);
        if (Intrinsics.m151739e(layout.getStateId(), state5.stateId)) {
            view = childAt;
            state = state5;
            state2 = state4;
            div2 = div4;
            if (divBaseM124531d2 != null) {
                if (view == null || expressionResolver3 == null) {
                    expressionResolver = expressionResolver4;
                    div2View = divView;
                    expressionResolver2 = expressionResolver3;
                    divStatePath3 = divStatePathM120570b;
                    view2 = null;
                } else {
                    expressionResolver = expressionResolver4;
                    div2View = divView;
                    expressionResolver2 = expressionResolver3;
                    divStatePath3 = divStatePathM120570b;
                    view2 = null;
                    z2 = DivComparator.m121212d(DivComparator.f132722a, activeStateDiv, div2, expressionResolver2, expressionResolver, null, 16, null);
                    if (z2) {
                        view4 = view;
                    } else {
                        if (viewM122535c == null) {
                            viewM122535c = this.viewCreator.m121133L(div2, expressionResolver);
                            m121884g(viewM122535c);
                        }
                        view4 = viewM122535c;
                    }
                    if (!z2) {
                        ReleaseUtils.f134024a.m122362a(layout, div2View);
                        layout.addView(view4);
                    }
                    if (view4 != null) {
                        divStatePath2 = divStatePath3;
                        ((DivBinder) this.viewBinder.get()).m121056b(context, view4, div2, divStatePath2);
                    } else {
                        divStatePath2 = divStatePath3;
                    }
                    view3 = view4;
                }
                if (z2) {
                    view4 = view;
                } else {
                    if (viewM122535c == null) {
                        viewM122535c = this.viewCreator.m121133L(div2, expressionResolver);
                        m121884g(viewM122535c);
                    }
                    view4 = viewM122535c;
                }
                if (!z2) {
                    ReleaseUtils.f134024a.m122362a(layout, div2View);
                    layout.addView(view4);
                }
                if (view4 != null) {
                    divStatePath2 = divStatePath3;
                    ((DivBinder) this.viewBinder.get()).m121056b(context, view4, div2, divStatePath2);
                } else {
                    divStatePath2 = divStatePath3;
                }
                view3 = view4;
            } else {
                expressionResolver = expressionResolver4;
                div2View = divView;
                expressionResolver2 = expressionResolver3;
                divStatePath2 = divStatePathM120570b;
                view2 = null;
                ReleaseUtils.f134024a.m122362a(layout, div2View);
                view3 = null;
            }
        } else {
            if (div4 != null) {
                if (viewM122535c == null) {
                    viewM122535c = this.viewCreator.m121133L(div4, expressionResolver4);
                    m121884g(viewM122535c);
                }
                view6 = viewM122535c;
            } else {
                view6 = null;
            }
            View view7 = view6;
            View view8 = childAt;
            state = state5;
            state2 = state4;
            div2 = div4;
            Transition transitionM121887j = m121887j(context, div, state5, state4, view7, view8);
            if (transitionM121887j != null) {
                TransitionManager.m41043d(layout);
                TransitionManager.m41041b(layout, transitionM121887j);
            }
            ReleaseUtils.f134024a.m122362a(layout, divView);
            view3 = view7;
            if (view3 != null) {
                layout.addView(view3);
                if (div2 != null) {
                    ((DivBinder) this.viewBinder.get()).m121056b(context, view3, div2, divStatePathM120570b);
                }
            }
            view = view8;
            if (view != null) {
                divView.getDivTransitionHandler().m121239j(layout, false);
            }
            expressionResolver = expressionResolver4;
            div2View = divView;
            expressionResolver2 = expressionResolver3;
            divStatePath2 = divStatePathM120570b;
            view2 = null;
        }
        if (view != null) {
            view.startAnimation(new AnimationSet(false));
            DivState.State state6 = state;
            if (Intrinsics.m151739e(div3, div) && Intrinsics.m151739e(state6, state2)) {
                state3 = state6;
            } else {
                div2View.m121010y0(view);
                if (activeStateDiv == null || expressionResolver2 == null) {
                    state3 = state6;
                } else {
                    state3 = state6;
                    DivVisibilityActionTracker.m121167v(this.divVisibilityActionTracker, div2View, expressionResolver2, null, activeStateDiv, null, 16, null);
                    m121890m(view, div2View, expressionResolver2);
                }
            }
        } else {
            state3 = state;
        }
        if (view3 != null && divBaseM124531d2 != null && (divBaseM124531d2.getVisibilityAction() != null || divBaseM124531d2.getVisibilityActions() != null)) {
            div2View.m120990J(view3, div2);
            final View view9 = view3;
            final Div2View div2View2 = div2View;
            final ExpressionResolver expressionResolver5 = expressionResolver;
            final Div div5 = div2;
            view9.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.yandex.div.core.view2.divs.DivStateBinder$bindView$$inlined$doOnNextLayout$1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view10, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                    Intrinsics.m151744j(view10, "view");
                    view10.removeOnLayoutChangeListener(this);
                    DivVisibilityActionTracker.m121167v(this.f133442b.divVisibilityActionTracker, div2View2, expressionResolver5, view9, div5, null, 16, null);
                }
            });
        }
        Div activeStateDiv2 = layout.getActiveStateDiv();
        String id = (activeStateDiv2 == null || (divBaseM124531d = activeStateDiv2.m124531d()) == null) ? view2 : divBaseM124531d.getId();
        if (id != 0) {
            List listM120346a = this.divPatchManager.m120346a(context, id);
            if (listM120346a == null) {
                view5 = view2;
            } else if (listM120346a.size() > 1) {
                KLog kLog = KLog.f135483a;
                if (kLog.m123249a(Severity.ERROR)) {
                    kLog.m123250b(6, "DivStateBinder", "Unable to patch state because there is more than 1 div in the patch");
                }
                view5 = view2;
            } else {
                view5 = (View) CollectionsKt.m151152w0(listM120346a);
            }
            List listM120345b = this.divPatchCache.m120345b(div2View.getDataTag(), id);
            Div div6 = listM120345b != null ? (Div) CollectionsKt.m151152w0(listM120345b) : view2;
            if (view5 != null && div6 != null) {
                ReleaseUtils.f134024a.m122362a(layout, div2View);
                layout.addView(view5);
                if (BaseDivViewExtensionsKt.m121348W(div6.m124531d())) {
                    div2View.m120990J(view5, div6);
                }
                ((DivBinder) this.viewBinder.get()).m121056b(context, view5, div6, divStatePath2);
            }
        }
        final List list = state3.swipeOutActions;
        if (list != null) {
            final Div2View div2View3 = div2View;
            final ExpressionResolver expressionResolver6 = expressionResolver;
            layout.setSwipeOutCallback(new Function0<Unit>() { // from class: com.yandex.div.core.view2.divs.DivStateBinder$bindView$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168500invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168500invoke() {
                    final Div2View div2View4 = div2View3;
                    final DivStateBinder divStateBinder = this;
                    final ExpressionResolver expressionResolver7 = expressionResolver6;
                    final List list2 = list;
                    final DivStateLayout divStateLayout = layout;
                    div2View4.m120991O(new Function0<Unit>() { // from class: com.yandex.div.core.view2.divs.DivStateBinder$bindView$5.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168501invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168501invoke() {
                            DivActionBinder divActionBinder = divStateBinder.divActionBinder;
                            final Div2View div2View5 = div2View4;
                            final ExpressionResolver expressionResolver8 = expressionResolver7;
                            List list3 = list2;
                            final DivStateBinder divStateBinder2 = divStateBinder;
                            final DivStateLayout divStateLayout2 = divStateLayout;
                            divActionBinder.m121439A(div2View5, expressionResolver8, list3, "state_swipe_out", new Function1<DivAction, Unit>() { // from class: com.yandex.div.core.view2.divs.DivStateBinder.bindView.5.1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m121892b(DivAction it3) {
                                    Intrinsics.m151744j(it3, "it");
                                    divStateBinder2.div2Logger.mo119945a(div2View5, expressionResolver8, divStateLayout2, it3);
                                    divStateBinder2.divActionBeaconSender.m121410b(it3, expressionResolver8);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m121892b((DivAction) obj);
                                    return Unit.f175455a;
                                }
                            });
                        }
                    });
                }
            });
        } else {
            layout.setSwipeOutCallback(view2);
        }
        layout.setActiveStateDiv$div_release(div2);
        layout.setPath(divStatePath2);
    }
}
