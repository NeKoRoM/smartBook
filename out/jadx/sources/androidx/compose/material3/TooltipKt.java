package androidx.compose.material3;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.layout.AlignmentLineKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.internal.BasicTooltip_androidKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.platform.InspectableValueKt;
import androidx.compose.p005ui.platform.InspectorInfo;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.window.PopupPositionProvider;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.json.C13832nb;
import com.json.mediationsdk.metadata.C13781a;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u0003\u001an\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005¢\u0006\u0002\b\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a#\u0010\u0015\u001a\u00020\n*\u00020\n2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\fH\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a!\u0010\u0019\u001a\u00020\n*\u00020\n2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\u0017H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\"\u001a\u0010\u001f\u001a\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u001a\u0010!\u001a\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001c\u001a\u0004\b \u0010\u001e\"\u001a\u0010$\u001a\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u001e\"\u001a\u0010'\u001a\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010\u001c\u001a\u0004\b&\u0010\u001e\"\u0014\u0010)\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\u001c\"\u0014\u0010+\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010\u001c\"\u001a\u0010/\u001a\u00020,8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u0010-\u001a\u0004\b*\u0010.\"\u001a\u00102\u001a\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b0\u0010\u001c\u001a\u0004\b1\u0010\u001e\"\u001a\u00103\u001a\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b1\u0010\u001c\u001a\u0004\b0\u0010\u001e\"\u001a\u00104\u001a\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b(\u0010\u001e\"\u0014\u00105\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001c\"\u0014\u00106\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001c\"\u001a\u00107\u001a\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u001c\u001a\u0004\b%\u0010\u001e\"\u001a\u00109\u001a\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b8\u0010\u001c\u001a\u0004\b\"\u0010\u001e¨\u0006=²\u0006\f\u0010;\u001a\u00020:8\nX\u008a\u0084\u0002²\u0006\f\u0010<\u001a\u00020:8\nX\u008a\u0084\u0002"}, m150671d2 = {"Landroidx/compose/ui/window/PopupPositionProvider;", "positionProvider", "Lkotlin/Function1;", "Landroidx/compose/material3/TooltipScope;", "", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "tooltip", "Landroidx/compose/material3/TooltipState;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "", "focusable", "enableUserInput", "Lkotlin/Function0;", "content", "a", "(Landroidx/compose/ui/window/PopupPositionProvider;Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/TooltipState;Landroidx/compose/ui/Modifier;ZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "subheadExists", "actionExists", "m", "(Landroidx/compose/ui/Modifier;ZZ)Landroidx/compose/ui/Modifier;", "Landroidx/compose/animation/core/Transition;", "transition", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/Modifier;Landroidx/compose/animation/core/Transition;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/unit/Dp;", "F", "j", "()F", "SpacingBetweenTooltipAndAnchor", CampaignEx.JSON_KEY_AD_K, "TooltipMinHeight", "c", "l", "TooltipMinWidth", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "g", "PlainTooltipMaxWidth", "e", "PlainTooltipVerticalPadding", "f", "PlainTooltipHorizontalPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "Landroidx/compose/foundation/layout/PaddingValues;", "()Landroidx/compose/foundation/layout/PaddingValues;", "PlainTooltipContentPadding", "h", "i", "RichTooltipMaxWidth", "RichTooltipHorizontalPadding", "HeightToSubheadFirstLine", "HeightFromSubheadToTextFirstLine", "TextBottomPadding", "ActionLabelMinHeight", C13832nb.f102296q, "ActionLabelBottomPadding", "", "scale", "alpha", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TooltipKt {

    /* JADX INFO: renamed from: a */
    private static final float f21829a;

    /* JADX INFO: renamed from: b */
    private static final float f21830b;

    /* JADX INFO: renamed from: c */
    private static final float f21831c = C1840Dp.m23553h(40);

    /* JADX INFO: renamed from: d */
    private static final float f21832d = C1840Dp.m23553h(200);

    /* JADX INFO: renamed from: e */
    private static final float f21833e;

    /* JADX INFO: renamed from: f */
    private static final float f21834f;

    /* JADX INFO: renamed from: g */
    private static final PaddingValues f21835g;

    /* JADX INFO: renamed from: h */
    private static final float f21836h;

    /* JADX INFO: renamed from: i */
    private static final float f21837i;

    /* JADX INFO: renamed from: j */
    private static final float f21838j;

    /* JADX INFO: renamed from: k */
    private static final float f21839k;

    /* JADX INFO: renamed from: l */
    private static final float f21840l;

    /* JADX INFO: renamed from: m */
    private static final float f21841m;

    /* JADX INFO: renamed from: n */
    private static final float f21842n;

    static {
        float f3 = 4;
        f21829a = C1840Dp.m23553h(f3);
        float f4 = 24;
        f21830b = C1840Dp.m23553h(f4);
        float fM23553h = C1840Dp.m23553h(f3);
        f21833e = fM23553h;
        float f5 = 8;
        float fM23553h2 = C1840Dp.m23553h(f5);
        f21834f = fM23553h2;
        f21835g = PaddingKt.m5384b(fM23553h2, fM23553h);
        f21836h = C1840Dp.m23553h(320);
        float f6 = 16;
        f21837i = C1840Dp.m23553h(f6);
        f21838j = C1840Dp.m23553h(28);
        f21839k = C1840Dp.m23553h(f4);
        f21840l = C1840Dp.m23553h(f6);
        f21841m = C1840Dp.m23553h(36);
        f21842n = C1840Dp.m23553h(f5);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0124  */
    /* JADX WARN: Code duplicated, block: B:103:0x0139  */
    /* JADX WARN: Code duplicated, block: B:106:0x018e  */
    /* JADX WARN: Code duplicated, block: B:110:0x019d  */
    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0082  */
    /* JADX WARN: Code duplicated, block: B:51:0x0087  */
    /* JADX WARN: Code duplicated, block: B:53:0x008b  */
    /* JADX WARN: Code duplicated, block: B:55:0x0093  */
    /* JADX WARN: Code duplicated, block: B:56:0x0096  */
    /* JADX WARN: Code duplicated, block: B:60:0x009f  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:93:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:94:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:97:0x0103  */
    /* JADX INFO: renamed from: a */
    public static final void m13373a(final PopupPositionProvider popupPositionProvider, final Function3 function3, final TooltipState tooltipState, Modifier modifier, boolean z2, boolean z3, final Function2 function2, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        boolean z4;
        int i7;
        int i8;
        boolean z5;
        int i9;
        int i10;
        Modifier modifier3;
        boolean z6;
        boolean z7;
        Object objMo14909L;
        Composer.Companion companion;
        final MutableState mutableState;
        Object objMo14909L2;
        final Modifier modifier4;
        final boolean z8;
        final boolean z9;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(1836749106);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(popupPositionProvider) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(function3) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= (i3 & 512) == 0 ? composerMo14944y.mo14935p(tooltipState) : composerMo14944y.mo14911N(tooltipState) ? 256 : 128;
        }
        int i11 = i4 & 8;
        if (i11 == 0) {
            if ((i3 & 3072) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? C13781a.f101803n : 1024;
            }
            i6 = i4 & 16;
            if (i6 != 0) {
                if ((i3 & 24576) == 0) {
                    z4 = z2;
                    if (composerMo14944y.mo14938s(z4)) {
                        i7 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i7 = Segment.SIZE;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 32;
                if (i8 != 0) {
                    if ((196608 & i3) == 0) {
                        z5 = z3;
                        if (composerMo14944y.mo14938s(z5)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i5 |= i9;
                    }
                    if ((i4 & 64) != 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function2)) {
                            i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i10 = 524288;
                        }
                        i5 |= i10;
                    }
                    if ((599187 & i5) == 599186 || !composerMo14944y.mo14921b()) {
                        if (i11 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z6 = true;
                        } else {
                            z6 = z4;
                        }
                        if (i8 != 0) {
                            z7 = true;
                        } else {
                            z7 = z5;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1836749106, i5, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:131)");
                        }
                        final Transition transitionM3664g = TransitionKt.m3664g(tooltipState.getTransition(), "tooltip transition", composerMo14944y, MutableTransitionState.f5030d | 48, 0);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableState = (MutableState) objMo14909L;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = new TooltipScopeImpl(new Function0<LayoutCoordinates>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final LayoutCoordinates invoke() {
                                    return (LayoutCoordinates) mutableState.getValue();
                                }
                            });
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        final TooltipScopeImpl tooltipScopeImpl = (TooltipScopeImpl) objMo14909L2;
                        BasicTooltip_androidKt.m13711a(popupPositionProvider, ComposableLambdaKt.m16516e(-149611544, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13386b(Composer composer2, int i12) {
                                if ((i12 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-149611544, i12, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:143)");
                                }
                                Modifier modifierM13374b = TooltipKt.m13374b(Modifier.INSTANCE, transitionM3664g);
                                Function3 function4 = function3;
                                TooltipScopeImpl tooltipScopeImpl2 = tooltipScopeImpl;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM13374b);
                                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion2.m19969a();
                                if (!(composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.getInserting()) {
                                    composer2.mo14915R(function0M19969a);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                                Function2 function2M19970b = companion2.m19970b();
                                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                function4.invoke(tooltipScopeImpl2, composer2, 6);
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m13386b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), tooltipState, modifier3, z6, z7, ComposableLambdaKt.m16516e(-1130808188, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13389b(Composer composer2, int i12) {
                                if ((i12 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1130808188, i12, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:138)");
                                }
                                Modifier.Companion companion2 = Modifier.INSTANCE;
                                final MutableState mutableState2 = mutableState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m13390b(LayoutCoordinates layoutCoordinates) {
                                            mutableState2.setValue(layoutCoordinates);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m13390b((LayoutCoordinates) obj);
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                Modifier modifierM19765a = OnGloballyPositionedModifierKt.m19765a(companion2, (Function1) objMo14909L3);
                                Function2 function4 = function2;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM19765a);
                                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion3.m19969a();
                                if (!(composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.getInserting()) {
                                    composer2.mo14915R(function0M19969a);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                                Function2 function2M19970b = companion3.m19970b();
                                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                function4.invoke(composer2, 0);
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m13389b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i5 & 14) | 1572912 | (i5 & 896) | (i5 & 7168) | (57344 & i5) | (i5 & 458752), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        z8 = z6;
                        z9 = z7;
                    } else {
                        composerMo14944y.mo14930k();
                        modifier4 = modifier2;
                        z8 = z4;
                        z9 = z5;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13387b(Composer composer2, int i12) {
                                TooltipKt.m13373a(popupPositionProvider, function3, tooltipState, modifier4, z8, z9, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m13387b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                z5 = z3;
                if ((i4 & 64) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i10 = 524288;
                    }
                    i5 |= i10;
                }
                if ((599187 & i5) == 599186) {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z6 = true;
                    } else {
                        z6 = z4;
                    }
                    if (i8 != 0) {
                        z7 = true;
                    } else {
                        z7 = z5;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1836749106, i5, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:131)");
                    }
                    final Transition transitionM3664g2 = TransitionKt.m3664g(tooltipState.getTransition(), "tooltip transition", composerMo14944y, MutableTransitionState.f5030d | 48, 0);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new TooltipScopeImpl(new Function0<LayoutCoordinates>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final LayoutCoordinates invoke() {
                                return (LayoutCoordinates) mutableState.getValue();
                            }
                        });
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final TooltipScopeImpl tooltipScopeImpl2 = (TooltipScopeImpl) objMo14909L2;
                    BasicTooltip_androidKt.m13711a(popupPositionProvider, ComposableLambdaKt.m16516e(-149611544, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13386b(Composer composer2, int i12) {
                            if ((i12 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-149611544, i12, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:143)");
                            }
                            Modifier modifierM13374b = TooltipKt.m13374b(Modifier.INSTANCE, transitionM3664g2);
                            Function3 function4 = function3;
                            TooltipScopeImpl tooltipScopeImpl3 = tooltipScopeImpl2;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM13374b);
                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion2.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                            Function2 function2M19970b = companion2.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            function4.invoke(tooltipScopeImpl3, composer2, 6);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13386b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), tooltipState, modifier3, z6, z7, ComposableLambdaKt.m16516e(-1130808188, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13389b(Composer composer2, int i12) {
                            if ((i12 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1130808188, i12, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:138)");
                            }
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            final MutableState mutableState2 = mutableState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m13390b(LayoutCoordinates layoutCoordinates) {
                                        mutableState2.setValue(layoutCoordinates);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m13390b((LayoutCoordinates) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Modifier modifierM19765a = OnGloballyPositionedModifierKt.m19765a(companion2, (Function1) objMo14909L3);
                            Function2 function4 = function2;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM19765a);
                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion3.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                            Function2 function2M19970b = companion3.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            function4.invoke(composer2, 0);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13389b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i5 & 14) | 1572912 | (i5 & 896) | (i5 & 7168) | (57344 & i5) | (i5 & 458752), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    z8 = z6;
                    z9 = z7;
                } else {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z6 = true;
                    } else {
                        z6 = z4;
                    }
                    if (i8 != 0) {
                        z7 = true;
                    } else {
                        z7 = z5;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1836749106, i5, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:131)");
                    }
                    final Transition transitionM3664g3 = TransitionKt.m3664g(tooltipState.getTransition(), "tooltip transition", composerMo14944y, MutableTransitionState.f5030d | 48, 0);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new TooltipScopeImpl(new Function0<LayoutCoordinates>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final LayoutCoordinates invoke() {
                                return (LayoutCoordinates) mutableState.getValue();
                            }
                        });
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final TooltipScopeImpl tooltipScopeImpl3 = (TooltipScopeImpl) objMo14909L2;
                    BasicTooltip_androidKt.m13711a(popupPositionProvider, ComposableLambdaKt.m16516e(-149611544, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13386b(Composer composer2, int i12) {
                            if ((i12 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-149611544, i12, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:143)");
                            }
                            Modifier modifierM13374b = TooltipKt.m13374b(Modifier.INSTANCE, transitionM3664g3);
                            Function3 function4 = function3;
                            TooltipScopeImpl tooltipScopeImpl4 = tooltipScopeImpl3;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM13374b);
                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion2.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                            Function2 function2M19970b = companion2.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            function4.invoke(tooltipScopeImpl4, composer2, 6);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13386b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), tooltipState, modifier3, z6, z7, ComposableLambdaKt.m16516e(-1130808188, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13389b(Composer composer2, int i12) {
                            if ((i12 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1130808188, i12, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:138)");
                            }
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            final MutableState mutableState2 = mutableState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m13390b(LayoutCoordinates layoutCoordinates) {
                                        mutableState2.setValue(layoutCoordinates);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m13390b((LayoutCoordinates) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Modifier modifierM19765a = OnGloballyPositionedModifierKt.m19765a(companion2, (Function1) objMo14909L3);
                            Function2 function4 = function2;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM19765a);
                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion3.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                            Function2 function2M19970b = companion3.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            function4.invoke(composer2, 0);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13389b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i5 & 14) | 1572912 | (i5 & 896) | (i5 & 7168) | (57344 & i5) | (i5 & 458752), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    z8 = z6;
                    z9 = z7;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13387b(Composer composer2, int i12) {
                            TooltipKt.m13373a(popupPositionProvider, function3, tooltipState, modifier4, z8, z9, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13387b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            z4 = z2;
            i8 = i4 & 32;
            if (i8 != 0) {
                if ((196608 & i3) == 0) {
                    z5 = z3;
                    if (composerMo14944y.mo14938s(z5)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((i4 & 64) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i10 = 524288;
                    }
                    i5 |= i10;
                }
                if ((599187 & i5) == 599186) {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z6 = true;
                    } else {
                        z6 = z4;
                    }
                    if (i8 != 0) {
                        z7 = true;
                    } else {
                        z7 = z5;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1836749106, i5, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:131)");
                    }
                    final Transition transitionM3664g4 = TransitionKt.m3664g(tooltipState.getTransition(), "tooltip transition", composerMo14944y, MutableTransitionState.f5030d | 48, 0);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new TooltipScopeImpl(new Function0<LayoutCoordinates>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final LayoutCoordinates invoke() {
                                return (LayoutCoordinates) mutableState.getValue();
                            }
                        });
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final TooltipScopeImpl tooltipScopeImpl4 = (TooltipScopeImpl) objMo14909L2;
                    BasicTooltip_androidKt.m13711a(popupPositionProvider, ComposableLambdaKt.m16516e(-149611544, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13386b(Composer composer2, int i12) {
                            if ((i12 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-149611544, i12, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:143)");
                            }
                            Modifier modifierM13374b = TooltipKt.m13374b(Modifier.INSTANCE, transitionM3664g4);
                            Function3 function4 = function3;
                            TooltipScopeImpl tooltipScopeImpl5 = tooltipScopeImpl4;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM13374b);
                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion2.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                            Function2 function2M19970b = companion2.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            function4.invoke(tooltipScopeImpl5, composer2, 6);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13386b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), tooltipState, modifier3, z6, z7, ComposableLambdaKt.m16516e(-1130808188, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13389b(Composer composer2, int i12) {
                            if ((i12 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1130808188, i12, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:138)");
                            }
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            final MutableState mutableState2 = mutableState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m13390b(LayoutCoordinates layoutCoordinates) {
                                        mutableState2.setValue(layoutCoordinates);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m13390b((LayoutCoordinates) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Modifier modifierM19765a = OnGloballyPositionedModifierKt.m19765a(companion2, (Function1) objMo14909L3);
                            Function2 function4 = function2;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM19765a);
                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion3.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                            Function2 function2M19970b = companion3.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            function4.invoke(composer2, 0);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13389b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i5 & 14) | 1572912 | (i5 & 896) | (i5 & 7168) | (57344 & i5) | (i5 & 458752), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    z8 = z6;
                    z9 = z7;
                } else {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z6 = true;
                    } else {
                        z6 = z4;
                    }
                    if (i8 != 0) {
                        z7 = true;
                    } else {
                        z7 = z5;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1836749106, i5, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:131)");
                    }
                    final Transition transitionM3664g5 = TransitionKt.m3664g(tooltipState.getTransition(), "tooltip transition", composerMo14944y, MutableTransitionState.f5030d | 48, 0);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new TooltipScopeImpl(new Function0<LayoutCoordinates>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final LayoutCoordinates invoke() {
                                return (LayoutCoordinates) mutableState.getValue();
                            }
                        });
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final TooltipScopeImpl tooltipScopeImpl5 = (TooltipScopeImpl) objMo14909L2;
                    BasicTooltip_androidKt.m13711a(popupPositionProvider, ComposableLambdaKt.m16516e(-149611544, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13386b(Composer composer2, int i12) {
                            if ((i12 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-149611544, i12, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:143)");
                            }
                            Modifier modifierM13374b = TooltipKt.m13374b(Modifier.INSTANCE, transitionM3664g5);
                            Function3 function4 = function3;
                            TooltipScopeImpl tooltipScopeImpl6 = tooltipScopeImpl5;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM13374b);
                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion2.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                            Function2 function2M19970b = companion2.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            function4.invoke(tooltipScopeImpl6, composer2, 6);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13386b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), tooltipState, modifier3, z6, z7, ComposableLambdaKt.m16516e(-1130808188, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13389b(Composer composer2, int i12) {
                            if ((i12 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1130808188, i12, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:138)");
                            }
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            final MutableState mutableState2 = mutableState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m13390b(LayoutCoordinates layoutCoordinates) {
                                        mutableState2.setValue(layoutCoordinates);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m13390b((LayoutCoordinates) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Modifier modifierM19765a = OnGloballyPositionedModifierKt.m19765a(companion2, (Function1) objMo14909L3);
                            Function2 function4 = function2;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM19765a);
                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion3.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                            Function2 function2M19970b = companion3.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            function4.invoke(composer2, 0);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13389b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i5 & 14) | 1572912 | (i5 & 896) | (i5 & 7168) | (57344 & i5) | (i5 & 458752), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    z8 = z6;
                    z9 = z7;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13387b(Composer composer2, int i12) {
                            TooltipKt.m13373a(popupPositionProvider, function3, tooltipState, modifier4, z8, z9, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13387b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            z5 = z3;
            if ((i4 & 64) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i10 = 524288;
                }
                i5 |= i10;
            }
            if ((599187 & i5) == 599186) {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z6 = true;
                } else {
                    z6 = z4;
                }
                if (i8 != 0) {
                    z7 = true;
                } else {
                    z7 = z5;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1836749106, i5, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:131)");
                }
                final Transition transitionM3664g6 = TransitionKt.m3664g(tooltipState.getTransition(), "tooltip transition", composerMo14944y, MutableTransitionState.f5030d | 48, 0);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new TooltipScopeImpl(new Function0<LayoutCoordinates>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final LayoutCoordinates invoke() {
                            return (LayoutCoordinates) mutableState.getValue();
                        }
                    });
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                final TooltipScopeImpl tooltipScopeImpl6 = (TooltipScopeImpl) objMo14909L2;
                BasicTooltip_androidKt.m13711a(popupPositionProvider, ComposableLambdaKt.m16516e(-149611544, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13386b(Composer composer2, int i12) {
                        if ((i12 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-149611544, i12, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:143)");
                        }
                        Modifier modifierM13374b = TooltipKt.m13374b(Modifier.INSTANCE, transitionM3664g6);
                        Function3 function4 = function3;
                        TooltipScopeImpl tooltipScopeImpl7 = tooltipScopeImpl6;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM13374b);
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion2.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                        Function2 function2M19970b = companion2.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        function4.invoke(tooltipScopeImpl7, composer2, 6);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13386b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), tooltipState, modifier3, z6, z7, ComposableLambdaKt.m16516e(-1130808188, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13389b(Composer composer2, int i12) {
                        if ((i12 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1130808188, i12, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:138)");
                        }
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        final MutableState mutableState2 = mutableState;
                        Object objMo14909L3 = composer2.mo14909L();
                        if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1$1$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m13390b(LayoutCoordinates layoutCoordinates) {
                                    mutableState2.setValue(layoutCoordinates);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m13390b((LayoutCoordinates) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        Modifier modifierM19765a = OnGloballyPositionedModifierKt.m19765a(companion2, (Function1) objMo14909L3);
                        Function2 function4 = function2;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM19765a);
                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion3.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                        Function2 function2M19970b = companion3.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        function4.invoke(composer2, 0);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13389b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i5 & 14) | 1572912 | (i5 & 896) | (i5 & 7168) | (57344 & i5) | (i5 & 458752), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                z8 = z6;
                z9 = z7;
            } else {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z6 = true;
                } else {
                    z6 = z4;
                }
                if (i8 != 0) {
                    z7 = true;
                } else {
                    z7 = z5;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1836749106, i5, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:131)");
                }
                final Transition transitionM3664g7 = TransitionKt.m3664g(tooltipState.getTransition(), "tooltip transition", composerMo14944y, MutableTransitionState.f5030d | 48, 0);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new TooltipScopeImpl(new Function0<LayoutCoordinates>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final LayoutCoordinates invoke() {
                            return (LayoutCoordinates) mutableState.getValue();
                        }
                    });
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                final TooltipScopeImpl tooltipScopeImpl7 = (TooltipScopeImpl) objMo14909L2;
                BasicTooltip_androidKt.m13711a(popupPositionProvider, ComposableLambdaKt.m16516e(-149611544, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13386b(Composer composer2, int i12) {
                        if ((i12 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-149611544, i12, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:143)");
                        }
                        Modifier modifierM13374b = TooltipKt.m13374b(Modifier.INSTANCE, transitionM3664g7);
                        Function3 function4 = function3;
                        TooltipScopeImpl tooltipScopeImpl8 = tooltipScopeImpl7;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM13374b);
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion2.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                        Function2 function2M19970b = companion2.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        function4.invoke(tooltipScopeImpl8, composer2, 6);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13386b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), tooltipState, modifier3, z6, z7, ComposableLambdaKt.m16516e(-1130808188, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13389b(Composer composer2, int i12) {
                        if ((i12 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1130808188, i12, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:138)");
                        }
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        final MutableState mutableState2 = mutableState;
                        Object objMo14909L3 = composer2.mo14909L();
                        if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1$1$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m13390b(LayoutCoordinates layoutCoordinates) {
                                    mutableState2.setValue(layoutCoordinates);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m13390b((LayoutCoordinates) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        Modifier modifierM19765a = OnGloballyPositionedModifierKt.m19765a(companion2, (Function1) objMo14909L3);
                        Function2 function4 = function2;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM19765a);
                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion3.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                        Function2 function2M19970b = companion3.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        function4.invoke(composer2, 0);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13389b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i5 & 14) | 1572912 | (i5 & 896) | (i5 & 7168) | (57344 & i5) | (i5 & 458752), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                z8 = z6;
                z9 = z7;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13387b(Composer composer2, int i12) {
                        TooltipKt.m13373a(popupPositionProvider, function3, tooltipState, modifier4, z8, z9, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13387b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        modifier2 = modifier;
        i6 = i4 & 16;
        if (i6 != 0) {
            if ((i3 & 24576) == 0) {
                z4 = z2;
                if (composerMo14944y.mo14938s(z4)) {
                    i7 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i7 = Segment.SIZE;
                }
                i5 |= i7;
            }
            i8 = i4 & 32;
            if (i8 != 0) {
                if ((196608 & i3) == 0) {
                    z5 = z3;
                    if (composerMo14944y.mo14938s(z5)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((i4 & 64) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i10 = 524288;
                    }
                    i5 |= i10;
                }
                if ((599187 & i5) == 599186) {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z6 = true;
                    } else {
                        z6 = z4;
                    }
                    if (i8 != 0) {
                        z7 = true;
                    } else {
                        z7 = z5;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1836749106, i5, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:131)");
                    }
                    final Transition transitionM3664g8 = TransitionKt.m3664g(tooltipState.getTransition(), "tooltip transition", composerMo14944y, MutableTransitionState.f5030d | 48, 0);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new TooltipScopeImpl(new Function0<LayoutCoordinates>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final LayoutCoordinates invoke() {
                                return (LayoutCoordinates) mutableState.getValue();
                            }
                        });
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final TooltipScopeImpl tooltipScopeImpl8 = (TooltipScopeImpl) objMo14909L2;
                    BasicTooltip_androidKt.m13711a(popupPositionProvider, ComposableLambdaKt.m16516e(-149611544, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13386b(Composer composer2, int i12) {
                            if ((i12 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-149611544, i12, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:143)");
                            }
                            Modifier modifierM13374b = TooltipKt.m13374b(Modifier.INSTANCE, transitionM3664g8);
                            Function3 function4 = function3;
                            TooltipScopeImpl tooltipScopeImpl9 = tooltipScopeImpl8;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM13374b);
                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion2.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                            Function2 function2M19970b = companion2.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            function4.invoke(tooltipScopeImpl9, composer2, 6);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13386b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), tooltipState, modifier3, z6, z7, ComposableLambdaKt.m16516e(-1130808188, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13389b(Composer composer2, int i12) {
                            if ((i12 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1130808188, i12, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:138)");
                            }
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            final MutableState mutableState2 = mutableState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m13390b(LayoutCoordinates layoutCoordinates) {
                                        mutableState2.setValue(layoutCoordinates);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m13390b((LayoutCoordinates) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Modifier modifierM19765a = OnGloballyPositionedModifierKt.m19765a(companion2, (Function1) objMo14909L3);
                            Function2 function4 = function2;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM19765a);
                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion3.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                            Function2 function2M19970b = companion3.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            function4.invoke(composer2, 0);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13389b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i5 & 14) | 1572912 | (i5 & 896) | (i5 & 7168) | (57344 & i5) | (i5 & 458752), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    z8 = z6;
                    z9 = z7;
                } else {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z6 = true;
                    } else {
                        z6 = z4;
                    }
                    if (i8 != 0) {
                        z7 = true;
                    } else {
                        z7 = z5;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1836749106, i5, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:131)");
                    }
                    final Transition transitionM3664g9 = TransitionKt.m3664g(tooltipState.getTransition(), "tooltip transition", composerMo14944y, MutableTransitionState.f5030d | 48, 0);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new TooltipScopeImpl(new Function0<LayoutCoordinates>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final LayoutCoordinates invoke() {
                                return (LayoutCoordinates) mutableState.getValue();
                            }
                        });
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final TooltipScopeImpl tooltipScopeImpl9 = (TooltipScopeImpl) objMo14909L2;
                    BasicTooltip_androidKt.m13711a(popupPositionProvider, ComposableLambdaKt.m16516e(-149611544, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13386b(Composer composer2, int i12) {
                            if ((i12 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-149611544, i12, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:143)");
                            }
                            Modifier modifierM13374b = TooltipKt.m13374b(Modifier.INSTANCE, transitionM3664g9);
                            Function3 function4 = function3;
                            TooltipScopeImpl tooltipScopeImpl10 = tooltipScopeImpl9;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM13374b);
                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion2.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                            Function2 function2M19970b = companion2.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            function4.invoke(tooltipScopeImpl10, composer2, 6);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13386b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), tooltipState, modifier3, z6, z7, ComposableLambdaKt.m16516e(-1130808188, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13389b(Composer composer2, int i12) {
                            if ((i12 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1130808188, i12, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:138)");
                            }
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            final MutableState mutableState2 = mutableState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m13390b(LayoutCoordinates layoutCoordinates) {
                                        mutableState2.setValue(layoutCoordinates);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m13390b((LayoutCoordinates) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Modifier modifierM19765a = OnGloballyPositionedModifierKt.m19765a(companion2, (Function1) objMo14909L3);
                            Function2 function4 = function2;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM19765a);
                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion3.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                            Function2 function2M19970b = companion3.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            function4.invoke(composer2, 0);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13389b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i5 & 14) | 1572912 | (i5 & 896) | (i5 & 7168) | (57344 & i5) | (i5 & 458752), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    z8 = z6;
                    z9 = z7;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13387b(Composer composer2, int i12) {
                            TooltipKt.m13373a(popupPositionProvider, function3, tooltipState, modifier4, z8, z9, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13387b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            z5 = z3;
            if ((i4 & 64) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i10 = 524288;
                }
                i5 |= i10;
            }
            if ((599187 & i5) == 599186) {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z6 = true;
                } else {
                    z6 = z4;
                }
                if (i8 != 0) {
                    z7 = true;
                } else {
                    z7 = z5;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1836749106, i5, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:131)");
                }
                final Transition transitionM3664g10 = TransitionKt.m3664g(tooltipState.getTransition(), "tooltip transition", composerMo14944y, MutableTransitionState.f5030d | 48, 0);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new TooltipScopeImpl(new Function0<LayoutCoordinates>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final LayoutCoordinates invoke() {
                            return (LayoutCoordinates) mutableState.getValue();
                        }
                    });
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                final TooltipScopeImpl tooltipScopeImpl10 = (TooltipScopeImpl) objMo14909L2;
                BasicTooltip_androidKt.m13711a(popupPositionProvider, ComposableLambdaKt.m16516e(-149611544, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13386b(Composer composer2, int i12) {
                        if ((i12 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-149611544, i12, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:143)");
                        }
                        Modifier modifierM13374b = TooltipKt.m13374b(Modifier.INSTANCE, transitionM3664g10);
                        Function3 function4 = function3;
                        TooltipScopeImpl tooltipScopeImpl11 = tooltipScopeImpl10;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM13374b);
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion2.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                        Function2 function2M19970b = companion2.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        function4.invoke(tooltipScopeImpl11, composer2, 6);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13386b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), tooltipState, modifier3, z6, z7, ComposableLambdaKt.m16516e(-1130808188, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13389b(Composer composer2, int i12) {
                        if ((i12 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1130808188, i12, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:138)");
                        }
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        final MutableState mutableState2 = mutableState;
                        Object objMo14909L3 = composer2.mo14909L();
                        if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1$1$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m13390b(LayoutCoordinates layoutCoordinates) {
                                    mutableState2.setValue(layoutCoordinates);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m13390b((LayoutCoordinates) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        Modifier modifierM19765a = OnGloballyPositionedModifierKt.m19765a(companion2, (Function1) objMo14909L3);
                        Function2 function4 = function2;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM19765a);
                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion3.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                        Function2 function2M19970b = companion3.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        function4.invoke(composer2, 0);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13389b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i5 & 14) | 1572912 | (i5 & 896) | (i5 & 7168) | (57344 & i5) | (i5 & 458752), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                z8 = z6;
                z9 = z7;
            } else {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z6 = true;
                } else {
                    z6 = z4;
                }
                if (i8 != 0) {
                    z7 = true;
                } else {
                    z7 = z5;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1836749106, i5, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:131)");
                }
                final Transition transitionM3664g11 = TransitionKt.m3664g(tooltipState.getTransition(), "tooltip transition", composerMo14944y, MutableTransitionState.f5030d | 48, 0);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new TooltipScopeImpl(new Function0<LayoutCoordinates>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final LayoutCoordinates invoke() {
                            return (LayoutCoordinates) mutableState.getValue();
                        }
                    });
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                final TooltipScopeImpl tooltipScopeImpl11 = (TooltipScopeImpl) objMo14909L2;
                BasicTooltip_androidKt.m13711a(popupPositionProvider, ComposableLambdaKt.m16516e(-149611544, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13386b(Composer composer2, int i12) {
                        if ((i12 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-149611544, i12, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:143)");
                        }
                        Modifier modifierM13374b = TooltipKt.m13374b(Modifier.INSTANCE, transitionM3664g11);
                        Function3 function4 = function3;
                        TooltipScopeImpl tooltipScopeImpl12 = tooltipScopeImpl11;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM13374b);
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion2.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                        Function2 function2M19970b = companion2.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        function4.invoke(tooltipScopeImpl12, composer2, 6);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13386b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), tooltipState, modifier3, z6, z7, ComposableLambdaKt.m16516e(-1130808188, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13389b(Composer composer2, int i12) {
                        if ((i12 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1130808188, i12, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:138)");
                        }
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        final MutableState mutableState2 = mutableState;
                        Object objMo14909L3 = composer2.mo14909L();
                        if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1$1$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m13390b(LayoutCoordinates layoutCoordinates) {
                                    mutableState2.setValue(layoutCoordinates);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m13390b((LayoutCoordinates) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        Modifier modifierM19765a = OnGloballyPositionedModifierKt.m19765a(companion2, (Function1) objMo14909L3);
                        Function2 function4 = function2;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM19765a);
                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion3.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                        Function2 function2M19970b = companion3.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        function4.invoke(composer2, 0);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13389b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i5 & 14) | 1572912 | (i5 & 896) | (i5 & 7168) | (57344 & i5) | (i5 & 458752), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                z8 = z6;
                z9 = z7;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13387b(Composer composer2, int i12) {
                        TooltipKt.m13373a(popupPositionProvider, function3, tooltipState, modifier4, z8, z9, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13387b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        z4 = z2;
        i8 = i4 & 32;
        if (i8 != 0) {
            if ((196608 & i3) == 0) {
                z5 = z3;
                if (composerMo14944y.mo14938s(z5)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i5 |= i9;
            }
            if ((i4 & 64) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i10 = 524288;
                }
                i5 |= i10;
            }
            if ((599187 & i5) == 599186) {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z6 = true;
                } else {
                    z6 = z4;
                }
                if (i8 != 0) {
                    z7 = true;
                } else {
                    z7 = z5;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1836749106, i5, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:131)");
                }
                final Transition transitionM3664g12 = TransitionKt.m3664g(tooltipState.getTransition(), "tooltip transition", composerMo14944y, MutableTransitionState.f5030d | 48, 0);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new TooltipScopeImpl(new Function0<LayoutCoordinates>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final LayoutCoordinates invoke() {
                            return (LayoutCoordinates) mutableState.getValue();
                        }
                    });
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                final TooltipScopeImpl tooltipScopeImpl12 = (TooltipScopeImpl) objMo14909L2;
                BasicTooltip_androidKt.m13711a(popupPositionProvider, ComposableLambdaKt.m16516e(-149611544, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13386b(Composer composer2, int i12) {
                        if ((i12 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-149611544, i12, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:143)");
                        }
                        Modifier modifierM13374b = TooltipKt.m13374b(Modifier.INSTANCE, transitionM3664g12);
                        Function3 function4 = function3;
                        TooltipScopeImpl tooltipScopeImpl13 = tooltipScopeImpl12;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM13374b);
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion2.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                        Function2 function2M19970b = companion2.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        function4.invoke(tooltipScopeImpl13, composer2, 6);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13386b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), tooltipState, modifier3, z6, z7, ComposableLambdaKt.m16516e(-1130808188, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13389b(Composer composer2, int i12) {
                        if ((i12 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1130808188, i12, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:138)");
                        }
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        final MutableState mutableState2 = mutableState;
                        Object objMo14909L3 = composer2.mo14909L();
                        if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1$1$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m13390b(LayoutCoordinates layoutCoordinates) {
                                    mutableState2.setValue(layoutCoordinates);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m13390b((LayoutCoordinates) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        Modifier modifierM19765a = OnGloballyPositionedModifierKt.m19765a(companion2, (Function1) objMo14909L3);
                        Function2 function4 = function2;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM19765a);
                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion3.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                        Function2 function2M19970b = companion3.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        function4.invoke(composer2, 0);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13389b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i5 & 14) | 1572912 | (i5 & 896) | (i5 & 7168) | (57344 & i5) | (i5 & 458752), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                z8 = z6;
                z9 = z7;
            } else {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z6 = true;
                } else {
                    z6 = z4;
                }
                if (i8 != 0) {
                    z7 = true;
                } else {
                    z7 = z5;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1836749106, i5, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:131)");
                }
                final Transition transitionM3664g13 = TransitionKt.m3664g(tooltipState.getTransition(), "tooltip transition", composerMo14944y, MutableTransitionState.f5030d | 48, 0);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new TooltipScopeImpl(new Function0<LayoutCoordinates>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final LayoutCoordinates invoke() {
                            return (LayoutCoordinates) mutableState.getValue();
                        }
                    });
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                final TooltipScopeImpl tooltipScopeImpl13 = (TooltipScopeImpl) objMo14909L2;
                BasicTooltip_androidKt.m13711a(popupPositionProvider, ComposableLambdaKt.m16516e(-149611544, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13386b(Composer composer2, int i12) {
                        if ((i12 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-149611544, i12, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:143)");
                        }
                        Modifier modifierM13374b = TooltipKt.m13374b(Modifier.INSTANCE, transitionM3664g13);
                        Function3 function4 = function3;
                        TooltipScopeImpl tooltipScopeImpl14 = tooltipScopeImpl13;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM13374b);
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion2.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                        Function2 function2M19970b = companion2.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        function4.invoke(tooltipScopeImpl14, composer2, 6);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13386b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), tooltipState, modifier3, z6, z7, ComposableLambdaKt.m16516e(-1130808188, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13389b(Composer composer2, int i12) {
                        if ((i12 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1130808188, i12, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:138)");
                        }
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        final MutableState mutableState2 = mutableState;
                        Object objMo14909L3 = composer2.mo14909L();
                        if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1$1$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m13390b(LayoutCoordinates layoutCoordinates) {
                                    mutableState2.setValue(layoutCoordinates);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m13390b((LayoutCoordinates) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        Modifier modifierM19765a = OnGloballyPositionedModifierKt.m19765a(companion2, (Function1) objMo14909L3);
                        Function2 function4 = function2;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM19765a);
                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion3.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                        Function2 function2M19970b = companion3.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        function4.invoke(composer2, 0);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13389b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i5 & 14) | 1572912 | (i5 & 896) | (i5 & 7168) | (57344 & i5) | (i5 & 458752), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                z8 = z6;
                z9 = z7;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13387b(Composer composer2, int i12) {
                        TooltipKt.m13373a(popupPositionProvider, function3, tooltipState, modifier4, z8, z9, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13387b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 196608;
        z5 = z3;
        if ((i4 & 64) != 0) {
            i5 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (composerMo14944y.mo14911N(function2)) {
                i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i10 = 524288;
            }
            i5 |= i10;
        }
        if ((599187 & i5) == 599186) {
            if (i11 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                z6 = true;
            } else {
                z6 = z4;
            }
            if (i8 != 0) {
                z7 = true;
            } else {
                z7 = z5;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1836749106, i5, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:131)");
            }
            final Transition transitionM3664g14 = TransitionKt.m3664g(tooltipState.getTransition(), "tooltip transition", composerMo14944y, MutableTransitionState.f5030d | 48, 0);
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableState = (MutableState) objMo14909L;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = new TooltipScopeImpl(new Function0<LayoutCoordinates>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final LayoutCoordinates invoke() {
                        return (LayoutCoordinates) mutableState.getValue();
                    }
                });
                composerMo14944y.mo14902E(objMo14909L2);
            }
            final TooltipScopeImpl tooltipScopeImpl14 = (TooltipScopeImpl) objMo14909L2;
            BasicTooltip_androidKt.m13711a(popupPositionProvider, ComposableLambdaKt.m16516e(-149611544, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13386b(Composer composer2, int i12) {
                    if ((i12 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-149611544, i12, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:143)");
                    }
                    Modifier modifierM13374b = TooltipKt.m13374b(Modifier.INSTANCE, transitionM3664g14);
                    Function3 function4 = function3;
                    TooltipScopeImpl tooltipScopeImpl15 = tooltipScopeImpl14;
                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM13374b);
                    ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a = companion2.m19969a();
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer2.mo14928i();
                    if (composer2.getInserting()) {
                        composer2.mo14915R(function0M19969a);
                    } else {
                        composer2.mo14924e();
                    }
                    Composer composerM15873a = Updater.m15873a(composer2);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                    Function2 function2M19970b = companion2.m19970b();
                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                    function4.invoke(tooltipScopeImpl15, composer2, 6);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13386b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), tooltipState, modifier3, z6, z7, ComposableLambdaKt.m16516e(-1130808188, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13389b(Composer composer2, int i12) {
                    if ((i12 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1130808188, i12, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:138)");
                    }
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    final MutableState mutableState2 = mutableState;
                    Object objMo14909L3 = composer2.mo14909L();
                    if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                        objMo14909L3 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1$1$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13390b(LayoutCoordinates layoutCoordinates) {
                                mutableState2.setValue(layoutCoordinates);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m13390b((LayoutCoordinates) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L3);
                    }
                    Modifier modifierM19765a = OnGloballyPositionedModifierKt.m19765a(companion2, (Function1) objMo14909L3);
                    Function2 function4 = function2;
                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM19765a);
                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a = companion3.m19969a();
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer2.mo14928i();
                    if (composer2.getInserting()) {
                        composer2.mo14915R(function0M19969a);
                    } else {
                        composer2.mo14924e();
                    }
                    Composer composerM15873a = Updater.m15873a(composer2);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                    Function2 function2M19970b = companion3.m19970b();
                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                    function4.invoke(composer2, 0);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13389b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i5 & 14) | 1572912 | (i5 & 896) | (i5 & 7168) | (57344 & i5) | (i5 & 458752), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
            z8 = z6;
            z9 = z7;
        } else {
            if (i11 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                z6 = true;
            } else {
                z6 = z4;
            }
            if (i8 != 0) {
                z7 = true;
            } else {
                z7 = z5;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1836749106, i5, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:131)");
            }
            final Transition transitionM3664g15 = TransitionKt.m3664g(tooltipState.getTransition(), "tooltip transition", composerMo14944y, MutableTransitionState.f5030d | 48, 0);
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableState = (MutableState) objMo14909L;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = new TooltipScopeImpl(new Function0<LayoutCoordinates>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final LayoutCoordinates invoke() {
                        return (LayoutCoordinates) mutableState.getValue();
                    }
                });
                composerMo14944y.mo14902E(objMo14909L2);
            }
            final TooltipScopeImpl tooltipScopeImpl15 = (TooltipScopeImpl) objMo14909L2;
            BasicTooltip_androidKt.m13711a(popupPositionProvider, ComposableLambdaKt.m16516e(-149611544, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13386b(Composer composer2, int i12) {
                    if ((i12 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-149611544, i12, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:143)");
                    }
                    Modifier modifierM13374b = TooltipKt.m13374b(Modifier.INSTANCE, transitionM3664g15);
                    Function3 function4 = function3;
                    TooltipScopeImpl tooltipScopeImpl16 = tooltipScopeImpl15;
                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM13374b);
                    ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a = companion2.m19969a();
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer2.mo14928i();
                    if (composer2.getInserting()) {
                        composer2.mo14915R(function0M19969a);
                    } else {
                        composer2.mo14924e();
                    }
                    Composer composerM15873a = Updater.m15873a(composer2);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                    Function2 function2M19970b = companion2.m19970b();
                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                    function4.invoke(tooltipScopeImpl16, composer2, 6);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13386b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), tooltipState, modifier3, z6, z7, ComposableLambdaKt.m16516e(-1130808188, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13389b(Composer composer2, int i12) {
                    if ((i12 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1130808188, i12, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:138)");
                    }
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    final MutableState mutableState2 = mutableState;
                    Object objMo14909L3 = composer2.mo14909L();
                    if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                        objMo14909L3 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1$1$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13390b(LayoutCoordinates layoutCoordinates) {
                                mutableState2.setValue(layoutCoordinates);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m13390b((LayoutCoordinates) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L3);
                    }
                    Modifier modifierM19765a = OnGloballyPositionedModifierKt.m19765a(companion2, (Function1) objMo14909L3);
                    Function2 function4 = function2;
                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM19765a);
                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a = companion3.m19969a();
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer2.mo14928i();
                    if (composer2.getInserting()) {
                        composer2.mo14915R(function0M19969a);
                    } else {
                        composer2.mo14924e();
                    }
                    Composer composerM15873a = Updater.m15873a(composer2);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                    Function2 function2M19970b = companion3.m19970b();
                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                    function4.invoke(composer2, 0);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13389b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i5 & 14) | 1572912 | (i5 & 896) | (i5 & 7168) | (57344 & i5) | (i5 & 458752), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
            z8 = z6;
            z9 = z7;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13387b(Composer composer2, int i12) {
                    TooltipKt.m13373a(popupPositionProvider, function3, tooltipState, modifier4, z8, z9, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13387b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public static final Modifier m13374b(Modifier modifier, final Transition transition) {
        return ComposedModifierKt.m16931b(modifier, InspectableValueKt.m21300b() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.material3.TooltipKt$animateTooltip$$inlined$debugInspectorInfo$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m13391b(InspectorInfo inspectorInfo) {
                inspectorInfo.m21305b("animateTooltip");
                inspectorInfo.getProperties().m21411c("transition", transition);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m13391b((InspectorInfo) obj);
                return Unit.f175455a;
            }
        } : InspectableValueKt.m21299a(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.material3.TooltipKt$animateTooltip$2
            {
                super(3);
            }

            /* JADX INFO: renamed from: c */
            private static final float m13392c(State state) {
                return ((Number) state.getValue()).floatValue();
            }

            /* JADX INFO: renamed from: f */
            private static final float m13393f(State state) {
                return ((Number) state.getValue()).floatValue();
            }

            /* JADX INFO: renamed from: b */
            public final Modifier m13394b(Modifier modifier2, Composer composer, int i3) {
                composer.mo14936q(-1498516085);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1498516085, i3, -1, "androidx.compose.material3.animateTooltip.<anonymous> (Tooltip.kt:584)");
                }
                Transition transition2 = transition;
                TooltipKt$animateTooltip$2$scale$2 tooltipKt$animateTooltip$2$scale$2 = new Function3<Transition.Segment<Boolean>, Composer, Integer, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.material3.TooltipKt$animateTooltip$2$scale$2
                    /* JADX INFO: renamed from: b */
                    public final FiniteAnimationSpec m13396b(Transition.Segment segment, Composer composer2, int i4) {
                        composer2.mo14936q(386845748);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(386845748, i4, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:587)");
                        }
                        TweenSpec tweenSpecM3258n = segment.mo2716a(Boolean.FALSE, Boolean.TRUE) ? AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, EasingKt.m3364f(), 2, null) : AnimationSpecKt.m3258n(75, 0, EasingKt.m3364f(), 2, null);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        composer2.mo14933n();
                        return tweenSpecM3258n;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return m13396b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                    }
                };
                FloatCompanionObject floatCompanionObject = FloatCompanionObject.f175956a;
                TwoWayConverter twoWayConverterM3696i = VectorConvertersKt.m3696i(floatCompanionObject);
                boolean zBooleanValue = ((Boolean) transition2.m3604i()).booleanValue();
                composer.mo14936q(-1553362193);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1553362193, 0, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:603)");
                }
                float f3 = zBooleanValue ? 1.0f : 0.8f;
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composer.mo14933n();
                Float fValueOf = Float.valueOf(f3);
                boolean zBooleanValue2 = ((Boolean) transition2.m3612q()).booleanValue();
                composer.mo14936q(-1553362193);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1553362193, 0, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:603)");
                }
                float f4 = zBooleanValue2 ? 1.0f : 0.8f;
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composer.mo14933n();
                State stateM3661d = TransitionKt.m3661d(transition2, fValueOf, Float.valueOf(f4), (FiniteAnimationSpec) tooltipKt$animateTooltip$2$scale$2.invoke(transition2.m3610o(), composer, 0), twoWayConverterM3696i, "tooltip transition: scaling", composer, 196608);
                Transition transition3 = transition;
                TooltipKt$animateTooltip$2$alpha$2 tooltipKt$animateTooltip$2$alpha$2 = new Function3<Transition.Segment<Boolean>, Composer, Integer, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.material3.TooltipKt$animateTooltip$2$alpha$2
                    /* JADX INFO: renamed from: b */
                    public final FiniteAnimationSpec m13395b(Transition.Segment segment, Composer composer2, int i4) {
                        composer2.mo14936q(-281714272);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-281714272, i4, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:609)");
                        }
                        TweenSpec tweenSpecM3258n = segment.mo2716a(Boolean.FALSE, Boolean.TRUE) ? AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, EasingKt.m3363e(), 2, null) : AnimationSpecKt.m3258n(75, 0, EasingKt.m3363e(), 2, null);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        composer2.mo14933n();
                        return tweenSpecM3258n;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return m13395b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                    }
                };
                TwoWayConverter twoWayConverterM3696i2 = VectorConvertersKt.m3696i(floatCompanionObject);
                boolean zBooleanValue3 = ((Boolean) transition3.m3604i()).booleanValue();
                composer.mo14936q(2073045083);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(2073045083, 0, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:619)");
                }
                float f5 = zBooleanValue3 ? 1.0f : 0.0f;
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composer.mo14933n();
                Float fValueOf2 = Float.valueOf(f5);
                boolean zBooleanValue4 = ((Boolean) transition3.m3612q()).booleanValue();
                composer.mo14936q(2073045083);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(2073045083, 0, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:619)");
                }
                float f6 = zBooleanValue4 ? 1.0f : 0.0f;
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composer.mo14933n();
                Modifier modifierM17911c = GraphicsLayerModifierKt.m17911c(modifier2, m13392c(stateM3661d), m13392c(stateM3661d), m13393f(TransitionKt.m3661d(transition3, fValueOf2, Float.valueOf(f6), (FiniteAnimationSpec) tooltipKt$animateTooltip$2$alpha$2.invoke(transition3.m3610o(), composer, 0), twoWayConverterM3696i2, "tooltip transition: alpha", composer, 196608)), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131064, null);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composer.mo14933n();
                return modifierM17911c;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m13394b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public static final float m13375c() {
        return f21842n;
    }

    /* JADX INFO: renamed from: d */
    public static final float m13376d() {
        return f21841m;
    }

    /* JADX INFO: renamed from: e */
    public static final float m13377e() {
        return f21838j;
    }

    /* JADX INFO: renamed from: f */
    public static final PaddingValues m13378f() {
        return f21835g;
    }

    /* JADX INFO: renamed from: g */
    public static final float m13379g() {
        return f21832d;
    }

    /* JADX INFO: renamed from: h */
    public static final float m13380h() {
        return f21837i;
    }

    /* JADX INFO: renamed from: i */
    public static final float m13381i() {
        return f21836h;
    }

    /* JADX INFO: renamed from: j */
    public static final float m13382j() {
        return f21829a;
    }

    /* JADX INFO: renamed from: k */
    public static final float m13383k() {
        return f21830b;
    }

    /* JADX INFO: renamed from: l */
    public static final float m13384l() {
        return f21831c;
    }

    /* JADX INFO: renamed from: m */
    public static final Modifier m13385m(Modifier modifier, boolean z2, boolean z3) {
        return (z2 || z3) ? PaddingKt.m5395m(AlignmentLineKt.m4990h(modifier, f21839k, 0.0f, 2, null), 0.0f, 0.0f, 0.0f, f21840l, 7, null) : PaddingKt.m5393k(modifier, 0.0f, f21833e, 1, null);
    }
}
