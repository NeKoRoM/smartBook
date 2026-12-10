package androidx.compose.animation;

import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.animation.core.Transition;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.LayoutModifierKt;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p420ws.WebSocketProtocol;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000h\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u001a]\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aa\u0010\u0013\u001a\u00020\f*\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001aa\u0010\u0016\u001a\u00020\f*\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001ac\u0010\u001a\u001a\u00020\f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00000\u00182\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001ag\u0010\u001c\u001a\u00020\f*\u00020\u00122\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00000\u00182\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001ag\u0010\u001e\u001a\u00020\f*\u00020\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00000\u00182\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001ao\u0010\"\u001a\u00020\f\"\u0004\b\u0000\u0010 *\b\u0012\u0004\u0012\u00028\u00000!2\u0012\u0010\u0001\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00000\n2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\"\u0010#\u001am\u0010%\u001a\u00020\f\"\u0004\b\u0000\u0010 2\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000!2\u0012\u0010\u0001\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00000\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0001¢\u0006\u0004\b%\u0010&\u001a\u0093\u0001\u0010,\u001a\u00020\f\"\u0004\b\u0000\u0010 2\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000!2\u0012\u0010\u0001\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00000\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010)\u001a\u0014\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00000'2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0001¢\u0006\u0004\b,\u0010-\u001a;\u0010/\u001a\u00020(\"\u0004\b\u0000\u0010 *\b\u0012\u0004\u0012\u00028\u00000!2\u0012\u0010\u0001\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00000\n2\u0006\u0010.\u001a\u00028\u0000H\u0003¢\u0006\u0004\b/\u00100\"\u001e\u00103\u001a\u00020\u0000*\b\u0012\u0004\u0012\u00020(0!8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u00102¨\u00066²\u0006$\u00104\u001a\u0014\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00000'\"\u0004\b\u0000\u0010 8\nX\u008a\u0084\u0002²\u0006\u0012\u00105\u001a\u00020\u0000\"\u0004\b\u0000\u0010 8\nX\u008a\u0084\u0002"}, m150671d2 = {"", "visible", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/animation/EnterTransition;", "enter", "Landroidx/compose/animation/ExitTransition;", "exit", "", "label", "Lkotlin/Function1;", "Landroidx/compose/animation/AnimatedVisibilityScope;", "", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "content", "j", "(ZLandroidx/compose/ui/Modifier;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/foundation/layout/RowScope;", "i", "(Landroidx/compose/foundation/layout/RowScope;ZLandroidx/compose/ui/Modifier;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/foundation/layout/ColumnScope;", "g", "(Landroidx/compose/foundation/layout/ColumnScope;ZLandroidx/compose/ui/Modifier;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/animation/core/MutableTransitionState;", "visibleState", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/animation/core/MutableTransitionState;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "h", "(Landroidx/compose/foundation/layout/RowScope;Landroidx/compose/animation/core/MutableTransitionState;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "f", "(Landroidx/compose/foundation/layout/ColumnScope;Landroidx/compose/animation/core/MutableTransitionState;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/animation/core/Transition;", "e", "(Landroidx/compose/animation/core/Transition;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "transition", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/animation/core/Transition;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "Lkotlin/Function2;", "Landroidx/compose/animation/EnterExitState;", "shouldDisposeBlock", "Landroidx/compose/animation/OnLookaheadMeasured;", "onLookaheadMeasured", "a", "(Landroidx/compose/animation/core/Transition;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Lkotlin/jvm/functions/Function2;Landroidx/compose/animation/OnLookaheadMeasured;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "targetState", "o", "(Landroidx/compose/animation/core/Transition;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/animation/EnterExitState;", C13832nb.f102296q, "(Landroidx/compose/animation/core/Transition;)Z", "exitFinished", "shouldDisposeBlockUpdated", "shouldDisposeAfterExit", "animation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AnimatedVisibilityKt {
    /* JADX INFO: renamed from: a */
    public static final void m2748a(final Transition transition, final Function1 function1, final Modifier modifier, final EnterTransition enterTransition, final ExitTransition exitTransition, final Function2 function2, OnLookaheadMeasured onLookaheadMeasured, final Function3 function3, Composer composer, final int i3, final int i4) {
        int i5;
        final OnLookaheadMeasured onLookaheadMeasured2;
        Composer composer2;
        Modifier modifierM19681a;
        OnLookaheadMeasured onLookaheadMeasured3;
        Composer composerMo14944y = composer.mo14944y(-891967166);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(transition) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(function1) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14935p(modifier) ? 256 : 128;
        }
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i5 |= composerMo14944y.mo14935p(enterTransition) ? C13781a.f101803n : 1024;
        }
        if ((i4 & 16) != 0) {
            i5 |= 24576;
        } else if ((i3 & 24576) == 0) {
            i5 |= composerMo14944y.mo14935p(exitTransition) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i4 & 32) != 0) {
            i5 |= 196608;
        } else if ((i3 & 196608) == 0) {
            i5 |= composerMo14944y.mo14911N(function2) ? 131072 : 65536;
        }
        int i6 = i4 & 64;
        int i7 = 1572864;
        if (i6 != 0) {
            i5 |= i7;
        } else if ((i3 & 1572864) == 0) {
            i7 = (i3 & 2097152) == 0 ? composerMo14944y.mo14935p(onLookaheadMeasured) : composerMo14944y.mo14911N(onLookaheadMeasured) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
            i5 |= i7;
        }
        if ((i4 & 128) != 0) {
            i5 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            i5 |= composerMo14944y.mo14911N(function3) ? 8388608 : 4194304;
        }
        int i8 = i5;
        if ((4793491 & i8) == 4793490 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            onLookaheadMeasured3 = onLookaheadMeasured;
            composer2 = composerMo14944y;
        } else {
            OnLookaheadMeasured onLookaheadMeasured4 = i6 != 0 ? null : onLookaheadMeasured;
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-891967166, i8, -1, "androidx.compose.animation.AnimatedEnterExitImpl (AnimatedVisibility.kt:737)");
            }
            if (((Boolean) function1.invoke(transition.m3612q())).booleanValue() || ((Boolean) function1.invoke(transition.m3604i())).booleanValue() || transition.m3615v() || transition.m3605j()) {
                composerMo14944y.mo14936q(1787977937);
                int i9 = i8 & 14;
                int i10 = i9 | 48;
                int i11 = i10 & 14;
                boolean z2 = true;
                boolean z3 = ((i11 ^ 6) > 4 && composerMo14944y.mo14935p(transition)) || (i10 & 6) == 4;
                Object objMo14909L = composerMo14944y.mo14909L();
                if (z3 || objMo14909L == Composer.INSTANCE.m14946a()) {
                    objMo14909L = transition.m3604i();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                if (transition.m3615v()) {
                    objMo14909L = transition.m3604i();
                }
                composerMo14944y.mo14936q(-466616829);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-466616829, 0, -1, "androidx.compose.animation.AnimatedEnterExitImpl.<anonymous> (AnimatedVisibility.kt:742)");
                }
                int i12 = i8 & WebSocketProtocol.PAYLOAD_SHORT;
                EnterExitState enterExitStateM2762o = m2762o(transition, function1, objMo14909L, composerMo14944y, i12);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composerMo14944y.mo14933n();
                Object objM3612q = transition.m3612q();
                composerMo14944y.mo14936q(-466616829);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-466616829, 0, -1, "androidx.compose.animation.AnimatedEnterExitImpl.<anonymous> (AnimatedVisibility.kt:742)");
                }
                EnterExitState enterExitStateM2762o2 = m2762o(transition, function1, objM3612q, composerMo14944y, i12);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composerMo14944y.mo14933n();
                int i13 = i11 | 3072;
                OnLookaheadMeasured onLookaheadMeasured5 = onLookaheadMeasured4;
                Transition transitionM3659b = androidx.compose.animation.core.TransitionKt.m3659b(transition, enterExitStateM2762o, enterExitStateM2762o2, "EnterExitTransition", composerMo14944y, i13);
                State stateM15832o = SnapshotStateKt.m15832o(function2, composerMo14944y, (i8 >> 15) & 14);
                Object objInvoke = function2.invoke(transitionM3659b.m3604i(), transitionM3659b.m3612q());
                boolean zMo14935p = composerMo14944y.mo14935p(transitionM3659b) | composerMo14944y.mo14935p(stateM15832o);
                Object objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                    objMo14909L2 = new C0522xd7829780(transitionM3659b, stateM15832o, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                State stateM15830m = SnapshotStateKt.m15830m(objInvoke, (Function2) objMo14909L2, composerMo14944y, 0);
                if (m2761n(transitionM3659b) && m2750c(stateM15830m)) {
                    composerMo14944y.mo14936q(1790256282);
                    composerMo14944y.mo14933n();
                    onLookaheadMeasured2 = onLookaheadMeasured5;
                    composer2 = composerMo14944y;
                } else {
                    composerMo14944y.mo14936q(1788869559);
                    boolean z4 = i9 == 4;
                    Object objMo14909L3 = composerMo14944y.mo14909L();
                    if (z4 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                        objMo14909L3 = new AnimatedVisibilityScopeImpl(transitionM3659b);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    AnimatedVisibilityScopeImpl animatedVisibilityScopeImpl = (AnimatedVisibilityScopeImpl) objMo14909L3;
                    int i14 = i8 >> 6;
                    int i15 = (i14 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 24576 | (i14 & 896);
                    onLookaheadMeasured2 = onLookaheadMeasured5;
                    composer2 = composerMo14944y;
                    Modifier modifierM2859g = EnterExitTransitionKt.m2859g(transitionM3659b, enterTransition, exitTransition, null, "Built-in", composer2, i15, 4);
                    if (onLookaheadMeasured2 != null) {
                        composer2.mo14936q(1789227361);
                        Modifier.Companion companion = Modifier.INSTANCE;
                        if ((i8 & 3670016) != 1048576 && ((i8 & 2097152) == 0 || !composer2.mo14911N(onLookaheadMeasured2))) {
                            z2 = false;
                        }
                        Object objMo14909L4 = composer2.mo14909L();
                        if (z2 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            objMo14909L4 = new Function3<MeasureScope, Measurable, Constraints, MeasureResult>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedEnterExitImpl$2$1
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final MeasureResult m2763b(MeasureScope measureScope, Measurable measurable, long j3) {
                                    final Placeable placeableMo19637f0 = measurable.mo19637f0(j3);
                                    OnLookaheadMeasured onLookaheadMeasured6 = onLookaheadMeasured2;
                                    if (measureScope.mo6277V0()) {
                                        onLookaheadMeasured6.m2963a(IntSizeKt.m23642a(placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight()));
                                    }
                                    return AbstractC1627e.m19872b(measureScope, placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedEnterExitImpl$2$1$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m2764b(Placeable.PlacementScope placementScope) {
                                            Placeable.PlacementScope.m19798i(placementScope, placeableMo19637f0, 0, 0, 0.0f, 4, null);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m2764b((Placeable.PlacementScope) obj);
                                            return Unit.f175455a;
                                        }
                                    }, 4, null);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    return m2763b((MeasureScope) obj, (Measurable) obj2, ((Constraints) obj3).getValue());
                                }
                            };
                            composer2.mo14902E(objMo14909L4);
                        }
                        modifierM19681a = LayoutModifierKt.m19681a(companion, (Function3) objMo14909L4);
                        composer2.mo14933n();
                    } else {
                        composer2.mo14936q(1581766416);
                        composer2.mo14933n();
                        modifierM19681a = Modifier.INSTANCE;
                    }
                    Modifier modifierMo2732j0 = modifier.mo2732j0(modifierM2859g.mo2732j0(modifierM19681a));
                    Object objMo14909L5 = composer2.mo14909L();
                    if (objMo14909L5 == Composer.INSTANCE.m14946a()) {
                        objMo14909L5 = new AnimatedEnterExitMeasurePolicy(animatedVisibilityScopeImpl);
                        composer2.mo14902E(objMo14909L5);
                    }
                    AnimatedEnterExitMeasurePolicy animatedEnterExitMeasurePolicy = (AnimatedEnterExitMeasurePolicy) objMo14909L5;
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierMo2732j0);
                    ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a = companion2.m19969a();
                    if (!(composer2.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer2.mo14928i();
                    if (composer2.mo14943x()) {
                        composer2.mo14915R(function0M19969a);
                    } else {
                        composer2.mo14924e();
                    }
                    Composer composerM15873a = Updater.m15873a(composer2);
                    Updater.m15877e(composerM15873a, animatedEnterExitMeasurePolicy, companion2.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                    Function2 function2M19970b = companion2.m19970b();
                    if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                    function3.invoke(animatedVisibilityScopeImpl, composer2, Integer.valueOf((i8 >> 18) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                    composer2.mo14926g();
                    composer2.mo14933n();
                }
                composer2.mo14933n();
            } else {
                composerMo14944y.mo14936q(1790262234);
                composerMo14944y.mo14933n();
                onLookaheadMeasured2 = onLookaheadMeasured4;
                composer2 = composerMo14944y;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            onLookaheadMeasured3 = onLookaheadMeasured2;
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final OnLookaheadMeasured onLookaheadMeasured6 = onLookaheadMeasured3;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedEnterExitImpl$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m2765b(Composer composer3, int i16) {
                    AnimatedVisibilityKt.m2748a(transition, function1, modifier, enterTransition, exitTransition, function2, onLookaheadMeasured6, function3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m2765b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final Function2 m2749b(State state) {
        return (Function2) state.getValue();
    }

    /* JADX INFO: renamed from: c */
    private static final boolean m2750c(State state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0051  */
    /* JADX WARN: Code duplicated, block: B:33:0x0055  */
    /* JADX WARN: Code duplicated, block: B:35:0x005d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    /* JADX WARN: Code duplicated, block: B:40:0x0067  */
    /* JADX WARN: Code duplicated, block: B:42:0x006c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0070  */
    /* JADX WARN: Code duplicated, block: B:46:0x0078  */
    /* JADX WARN: Code duplicated, block: B:47:0x007b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0082  */
    /* JADX WARN: Code duplicated, block: B:53:0x0087  */
    /* JADX WARN: Code duplicated, block: B:55:0x008b  */
    /* JADX WARN: Code duplicated, block: B:57:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x0096  */
    /* JADX WARN: Code duplicated, block: B:62:0x009f  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00af  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00be  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:85:0x010d  */
    /* JADX WARN: Code duplicated, block: B:87:0x0110  */
    /* JADX WARN: Code duplicated, block: B:88:0x0114  */
    /* JADX WARN: Code duplicated, block: B:91:0x011b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0155  */
    /* JADX WARN: Code duplicated, block: B:98:0x0161  */
    /* JADX INFO: renamed from: d */
    public static final void m2751d(final MutableTransitionState mutableTransitionState, Modifier modifier, EnterTransition enterTransition, ExitTransition exitTransition, String str, final Function3 function3, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        EnterTransition enterTransition2;
        int i7;
        int i8;
        ExitTransition exitTransition2;
        int i9;
        int i10;
        String str2;
        int i11;
        int i12;
        Modifier modifier3;
        EnterTransition enterTransitionM2935c;
        ExitTransition exitTransitionM2939c;
        String str3;
        final String str4;
        final EnterTransition enterTransition3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-222898426);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = ((i3 & 8) == 0 ? composerMo14944y.mo14935p(mutableTransitionState) : composerMo14944y.mo14911N(mutableTransitionState) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i13 = i4 & 2;
        if (i13 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 384) == 0) {
                    enterTransition2 = enterTransition;
                    if (composerMo14944y.mo14935p(enterTransition2)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 8;
                if (i8 != 0) {
                    if ((i3 & 3072) == 0) {
                        exitTransition2 = exitTransition;
                        if (composerMo14944y.mo14935p(exitTransition2)) {
                            i9 = C13781a.f101803n;
                        } else {
                            i9 = 1024;
                        }
                        i5 |= i9;
                    }
                    i10 = i4 & 16;
                    if (i10 != 0) {
                        if ((i3 & 24576) == 0) {
                            str2 = str;
                            if (composerMo14944y.mo14935p(str2)) {
                                i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                            } else {
                                i11 = Segment.SIZE;
                            }
                            i5 |= i11;
                        }
                        if ((i4 & 32) != 0) {
                            i5 |= 196608;
                        } else if ((i3 & 196608) == 0) {
                            if (composerMo14944y.mo14911N(function3)) {
                                i12 = 131072;
                            } else {
                                i12 = 65536;
                            }
                            i5 |= i12;
                        }
                        if ((74899 & i5) == 74898 || !composerMo14944y.mo14921b()) {
                            if (i13 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                            } else {
                                enterTransitionM2935c = enterTransition2;
                            }
                            if (i8 != 0) {
                                exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2875w(null, null, false, null, 15, null));
                            } else {
                                exitTransitionM2939c = exitTransition2;
                            }
                            if (i10 != 0) {
                                str3 = "AnimatedVisibility";
                            } else {
                                str3 = str2;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-222898426, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                            }
                            int i14 = i5 << 3;
                            int i15 = (i14 & 57344) | (i14 & 896) | 48 | (i14 & 7168) | (i5 & 458752);
                            String str5 = str3;
                            m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$7
                                /* JADX INFO: renamed from: b */
                                public final Boolean m2778b(boolean z2) {
                                    return Boolean.valueOf(z2);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    return m2778b(((Boolean) obj).booleanValue());
                                }
                            }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i15);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            exitTransition2 = exitTransitionM2939c;
                            str4 = str5;
                            enterTransition3 = enterTransitionM2935c;
                        } else {
                            composerMo14944y.mo14930k();
                            modifier3 = modifier2;
                            enterTransition3 = enterTransition2;
                            str4 = str2;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier4 = modifier3;
                            final ExitTransition exitTransition3 = exitTransition2;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$8
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m2779b(Composer composer2, int i16) {
                                    AnimatedVisibilityKt.m2751d(mutableTransitionState, modifier4, enterTransition3, exitTransition3, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m2779b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= 24576;
                    str2 = str;
                    if ((i4 & 32) != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i5 |= i12;
                    }
                    if ((74899 & i5) == 74898) {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2875w(null, null, false, null, 15, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-222898426, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                        }
                        int i16 = i5 << 3;
                        int i17 = (i16 & 57344) | (i16 & 896) | 48 | (i16 & 7168) | (i5 & 458752);
                        String str6 = str3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$7
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2778b(boolean z2) {
                                return Boolean.valueOf(z2);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2778b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i17);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        exitTransition2 = exitTransitionM2939c;
                        str4 = str6;
                        enterTransition3 = enterTransitionM2935c;
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2875w(null, null, false, null, 15, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-222898426, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                        }
                        int i18 = i5 << 3;
                        int i19 = (i18 & 57344) | (i18 & 896) | 48 | (i18 & 7168) | (i5 & 458752);
                        String str7 = str3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$7
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2778b(boolean z2) {
                                return Boolean.valueOf(z2);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2778b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i19);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        exitTransition2 = exitTransitionM2939c;
                        str4 = str7;
                        enterTransition3 = enterTransitionM2935c;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier5 = modifier3;
                        final ExitTransition exitTransition4 = exitTransition2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$8
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m2779b(Composer composer2, int i110) {
                                AnimatedVisibilityKt.m2751d(mutableTransitionState, modifier5, enterTransition3, exitTransition4, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m2779b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 3072;
                exitTransition2 = exitTransition;
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        str2 = str;
                        if (composerMo14944y.mo14935p(str2)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    if ((i4 & 32) != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i5 |= i12;
                    }
                    if ((74899 & i5) == 74898) {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2875w(null, null, false, null, 15, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-222898426, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                        }
                        int i110 = i5 << 3;
                        int i111 = (i110 & 57344) | (i110 & 896) | 48 | (i110 & 7168) | (i5 & 458752);
                        String str8 = str3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$7
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2778b(boolean z2) {
                                return Boolean.valueOf(z2);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2778b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i111);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        exitTransition2 = exitTransitionM2939c;
                        str4 = str8;
                        enterTransition3 = enterTransitionM2935c;
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2875w(null, null, false, null, 15, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-222898426, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                        }
                        int i112 = i5 << 3;
                        int i113 = (i112 & 57344) | (i112 & 896) | 48 | (i112 & 7168) | (i5 & 458752);
                        String str9 = str3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$7
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2778b(boolean z2) {
                                return Boolean.valueOf(z2);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2778b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i113);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        exitTransition2 = exitTransitionM2939c;
                        str4 = str9;
                        enterTransition3 = enterTransitionM2935c;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier6 = modifier3;
                        final ExitTransition exitTransition5 = exitTransition2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$8
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m2779b(Composer composer2, int i114) {
                                AnimatedVisibilityKt.m2751d(mutableTransitionState, modifier6, enterTransition3, exitTransition5, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m2779b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                str2 = str;
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                if ((74899 & i5) == 74898) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2875w(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-222898426, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                    }
                    int i114 = i5 << 3;
                    int i115 = (i114 & 57344) | (i114 & 896) | 48 | (i114 & 7168) | (i5 & 458752);
                    String str10 = str3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$7
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2778b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2778b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i115);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    exitTransition2 = exitTransitionM2939c;
                    str4 = str10;
                    enterTransition3 = enterTransitionM2935c;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2875w(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-222898426, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                    }
                    int i116 = i5 << 3;
                    int i117 = (i116 & 57344) | (i116 & 896) | 48 | (i116 & 7168) | (i5 & 458752);
                    String str11 = str3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$7
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2778b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2778b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i117);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    exitTransition2 = exitTransitionM2939c;
                    str4 = str11;
                    enterTransition3 = enterTransitionM2935c;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier7 = modifier3;
                    final ExitTransition exitTransition6 = exitTransition2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$8
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2779b(Composer composer2, int i118) {
                            AnimatedVisibilityKt.m2751d(mutableTransitionState, modifier7, enterTransition3, exitTransition6, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2779b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            enterTransition2 = enterTransition;
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    exitTransition2 = exitTransition;
                    if (composerMo14944y.mo14935p(exitTransition2)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        str2 = str;
                        if (composerMo14944y.mo14935p(str2)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    if ((i4 & 32) != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i5 |= i12;
                    }
                    if ((74899 & i5) == 74898) {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2875w(null, null, false, null, 15, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-222898426, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                        }
                        int i118 = i5 << 3;
                        int i119 = (i118 & 57344) | (i118 & 896) | 48 | (i118 & 7168) | (i5 & 458752);
                        String str12 = str3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$7
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2778b(boolean z2) {
                                return Boolean.valueOf(z2);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2778b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i119);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        exitTransition2 = exitTransitionM2939c;
                        str4 = str12;
                        enterTransition3 = enterTransitionM2935c;
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2875w(null, null, false, null, 15, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-222898426, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                        }
                        int i1110 = i5 << 3;
                        int i1111 = (i1110 & 57344) | (i1110 & 896) | 48 | (i1110 & 7168) | (i5 & 458752);
                        String str13 = str3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$7
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2778b(boolean z2) {
                                return Boolean.valueOf(z2);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2778b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i1111);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        exitTransition2 = exitTransitionM2939c;
                        str4 = str13;
                        enterTransition3 = enterTransitionM2935c;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier8 = modifier3;
                        final ExitTransition exitTransition7 = exitTransition2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$8
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m2779b(Composer composer2, int i1112) {
                                AnimatedVisibilityKt.m2751d(mutableTransitionState, modifier8, enterTransition3, exitTransition7, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m2779b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                str2 = str;
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                if ((74899 & i5) == 74898) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2875w(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-222898426, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                    }
                    int i1112 = i5 << 3;
                    int i1113 = (i1112 & 57344) | (i1112 & 896) | 48 | (i1112 & 7168) | (i5 & 458752);
                    String str14 = str3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$7
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2778b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2778b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i1113);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    exitTransition2 = exitTransitionM2939c;
                    str4 = str14;
                    enterTransition3 = enterTransitionM2935c;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2875w(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-222898426, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                    }
                    int i1114 = i5 << 3;
                    int i1115 = (i1114 & 57344) | (i1114 & 896) | 48 | (i1114 & 7168) | (i5 & 458752);
                    String str15 = str3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$7
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2778b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2778b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i1115);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    exitTransition2 = exitTransitionM2939c;
                    str4 = str15;
                    enterTransition3 = enterTransitionM2935c;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier9 = modifier3;
                    final ExitTransition exitTransition8 = exitTransition2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$8
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2779b(Composer composer2, int i1116) {
                            AnimatedVisibilityKt.m2751d(mutableTransitionState, modifier9, enterTransition3, exitTransition8, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2779b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            exitTransition2 = exitTransition;
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    str2 = str;
                    if (composerMo14944y.mo14935p(str2)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                if ((74899 & i5) == 74898) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2875w(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-222898426, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                    }
                    int i1116 = i5 << 3;
                    int i1117 = (i1116 & 57344) | (i1116 & 896) | 48 | (i1116 & 7168) | (i5 & 458752);
                    String str16 = str3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$7
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2778b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2778b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i1117);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    exitTransition2 = exitTransitionM2939c;
                    str4 = str16;
                    enterTransition3 = enterTransitionM2935c;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2875w(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-222898426, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                    }
                    int i1118 = i5 << 3;
                    int i1119 = (i1118 & 57344) | (i1118 & 896) | 48 | (i1118 & 7168) | (i5 & 458752);
                    String str17 = str3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$7
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2778b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2778b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i1119);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    exitTransition2 = exitTransitionM2939c;
                    str4 = str17;
                    enterTransition3 = enterTransitionM2935c;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier10 = modifier3;
                    final ExitTransition exitTransition9 = exitTransition2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$8
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2779b(Composer composer2, int i11110) {
                            AnimatedVisibilityKt.m2751d(mutableTransitionState, modifier10, enterTransition3, exitTransition9, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2779b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            str2 = str;
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i5 |= i12;
            }
            if ((74899 & i5) == 74898) {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2875w(null, null, false, null, 15, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-222898426, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                }
                int i11110 = i5 << 3;
                int i11111 = (i11110 & 57344) | (i11110 & 896) | 48 | (i11110 & 7168) | (i5 & 458752);
                String str18 = str3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$7
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2778b(boolean z2) {
                        return Boolean.valueOf(z2);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2778b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i11111);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                exitTransition2 = exitTransitionM2939c;
                str4 = str18;
                enterTransition3 = enterTransitionM2935c;
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2875w(null, null, false, null, 15, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-222898426, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                }
                int i11112 = i5 << 3;
                int i11113 = (i11112 & 57344) | (i11112 & 896) | 48 | (i11112 & 7168) | (i5 & 458752);
                String str19 = str3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$7
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2778b(boolean z2) {
                        return Boolean.valueOf(z2);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2778b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i11113);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                exitTransition2 = exitTransitionM2939c;
                str4 = str19;
                enterTransition3 = enterTransitionM2935c;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier11 = modifier3;
                final ExitTransition exitTransition10 = exitTransition2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$8
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m2779b(Composer composer2, int i11114) {
                        AnimatedVisibilityKt.m2751d(mutableTransitionState, modifier11, enterTransition3, exitTransition10, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m2779b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i3 & 384) == 0) {
                enterTransition2 = enterTransition;
                if (composerMo14944y.mo14935p(enterTransition2)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    exitTransition2 = exitTransition;
                    if (composerMo14944y.mo14935p(exitTransition2)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        str2 = str;
                        if (composerMo14944y.mo14935p(str2)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    if ((i4 & 32) != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i5 |= i12;
                    }
                    if ((74899 & i5) == 74898) {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2875w(null, null, false, null, 15, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-222898426, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                        }
                        int i11114 = i5 << 3;
                        int i11115 = (i11114 & 57344) | (i11114 & 896) | 48 | (i11114 & 7168) | (i5 & 458752);
                        String str110 = str3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$7
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2778b(boolean z2) {
                                return Boolean.valueOf(z2);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2778b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i11115);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        exitTransition2 = exitTransitionM2939c;
                        str4 = str110;
                        enterTransition3 = enterTransitionM2935c;
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2875w(null, null, false, null, 15, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-222898426, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                        }
                        int i11116 = i5 << 3;
                        int i11117 = (i11116 & 57344) | (i11116 & 896) | 48 | (i11116 & 7168) | (i5 & 458752);
                        String str111 = str3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$7
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2778b(boolean z2) {
                                return Boolean.valueOf(z2);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2778b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i11117);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        exitTransition2 = exitTransitionM2939c;
                        str4 = str111;
                        enterTransition3 = enterTransitionM2935c;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier12 = modifier3;
                        final ExitTransition exitTransition11 = exitTransition2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$8
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m2779b(Composer composer2, int i11118) {
                                AnimatedVisibilityKt.m2751d(mutableTransitionState, modifier12, enterTransition3, exitTransition11, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m2779b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                str2 = str;
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                if ((74899 & i5) == 74898) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2875w(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-222898426, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                    }
                    int i11118 = i5 << 3;
                    int i11119 = (i11118 & 57344) | (i11118 & 896) | 48 | (i11118 & 7168) | (i5 & 458752);
                    String str112 = str3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$7
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2778b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2778b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i11119);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    exitTransition2 = exitTransitionM2939c;
                    str4 = str112;
                    enterTransition3 = enterTransitionM2935c;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2875w(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-222898426, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                    }
                    int i111110 = i5 << 3;
                    int i111111 = (i111110 & 57344) | (i111110 & 896) | 48 | (i111110 & 7168) | (i5 & 458752);
                    String str113 = str3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$7
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2778b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2778b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i111111);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    exitTransition2 = exitTransitionM2939c;
                    str4 = str113;
                    enterTransition3 = enterTransitionM2935c;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier13 = modifier3;
                    final ExitTransition exitTransition12 = exitTransition2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$8
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2779b(Composer composer2, int i111112) {
                            AnimatedVisibilityKt.m2751d(mutableTransitionState, modifier13, enterTransition3, exitTransition12, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2779b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            exitTransition2 = exitTransition;
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    str2 = str;
                    if (composerMo14944y.mo14935p(str2)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                if ((74899 & i5) == 74898) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2875w(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-222898426, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                    }
                    int i111112 = i5 << 3;
                    int i111113 = (i111112 & 57344) | (i111112 & 896) | 48 | (i111112 & 7168) | (i5 & 458752);
                    String str114 = str3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$7
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2778b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2778b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i111113);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    exitTransition2 = exitTransitionM2939c;
                    str4 = str114;
                    enterTransition3 = enterTransitionM2935c;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2875w(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-222898426, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                    }
                    int i111114 = i5 << 3;
                    int i111115 = (i111114 & 57344) | (i111114 & 896) | 48 | (i111114 & 7168) | (i5 & 458752);
                    String str115 = str3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$7
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2778b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2778b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i111115);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    exitTransition2 = exitTransitionM2939c;
                    str4 = str115;
                    enterTransition3 = enterTransitionM2935c;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier14 = modifier3;
                    final ExitTransition exitTransition13 = exitTransition2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$8
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2779b(Composer composer2, int i111116) {
                            AnimatedVisibilityKt.m2751d(mutableTransitionState, modifier14, enterTransition3, exitTransition13, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2779b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            str2 = str;
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i5 |= i12;
            }
            if ((74899 & i5) == 74898) {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2875w(null, null, false, null, 15, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-222898426, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                }
                int i111116 = i5 << 3;
                int i111117 = (i111116 & 57344) | (i111116 & 896) | 48 | (i111116 & 7168) | (i5 & 458752);
                String str116 = str3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$7
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2778b(boolean z2) {
                        return Boolean.valueOf(z2);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2778b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i111117);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                exitTransition2 = exitTransitionM2939c;
                str4 = str116;
                enterTransition3 = enterTransitionM2935c;
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2875w(null, null, false, null, 15, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-222898426, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                }
                int i111118 = i5 << 3;
                int i111119 = (i111118 & 57344) | (i111118 & 896) | 48 | (i111118 & 7168) | (i5 & 458752);
                String str117 = str3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$7
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2778b(boolean z2) {
                        return Boolean.valueOf(z2);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2778b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i111119);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                exitTransition2 = exitTransitionM2939c;
                str4 = str117;
                enterTransition3 = enterTransitionM2935c;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier15 = modifier3;
                final ExitTransition exitTransition14 = exitTransition2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$8
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m2779b(Composer composer2, int i1111110) {
                        AnimatedVisibilityKt.m2751d(mutableTransitionState, modifier15, enterTransition3, exitTransition14, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m2779b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        enterTransition2 = enterTransition;
        i8 = i4 & 8;
        if (i8 != 0) {
            if ((i3 & 3072) == 0) {
                exitTransition2 = exitTransition;
                if (composerMo14944y.mo14935p(exitTransition2)) {
                    i9 = C13781a.f101803n;
                } else {
                    i9 = 1024;
                }
                i5 |= i9;
            }
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    str2 = str;
                    if (composerMo14944y.mo14935p(str2)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                if ((74899 & i5) == 74898) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2875w(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-222898426, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                    }
                    int i1111110 = i5 << 3;
                    int i1111111 = (i1111110 & 57344) | (i1111110 & 896) | 48 | (i1111110 & 7168) | (i5 & 458752);
                    String str118 = str3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$7
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2778b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2778b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i1111111);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    exitTransition2 = exitTransitionM2939c;
                    str4 = str118;
                    enterTransition3 = enterTransitionM2935c;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2875w(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-222898426, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                    }
                    int i1111112 = i5 << 3;
                    int i1111113 = (i1111112 & 57344) | (i1111112 & 896) | 48 | (i1111112 & 7168) | (i5 & 458752);
                    String str119 = str3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$7
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2778b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2778b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i1111113);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    exitTransition2 = exitTransitionM2939c;
                    str4 = str119;
                    enterTransition3 = enterTransitionM2935c;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier16 = modifier3;
                    final ExitTransition exitTransition15 = exitTransition2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$8
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2779b(Composer composer2, int i1111114) {
                            AnimatedVisibilityKt.m2751d(mutableTransitionState, modifier16, enterTransition3, exitTransition15, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2779b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            str2 = str;
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i5 |= i12;
            }
            if ((74899 & i5) == 74898) {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2875w(null, null, false, null, 15, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-222898426, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                }
                int i1111114 = i5 << 3;
                int i1111115 = (i1111114 & 57344) | (i1111114 & 896) | 48 | (i1111114 & 7168) | (i5 & 458752);
                String str1110 = str3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$7
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2778b(boolean z2) {
                        return Boolean.valueOf(z2);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2778b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i1111115);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                exitTransition2 = exitTransitionM2939c;
                str4 = str1110;
                enterTransition3 = enterTransitionM2935c;
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2875w(null, null, false, null, 15, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-222898426, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                }
                int i1111116 = i5 << 3;
                int i1111117 = (i1111116 & 57344) | (i1111116 & 896) | 48 | (i1111116 & 7168) | (i5 & 458752);
                String str1111 = str3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$7
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2778b(boolean z2) {
                        return Boolean.valueOf(z2);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2778b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i1111117);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                exitTransition2 = exitTransitionM2939c;
                str4 = str1111;
                enterTransition3 = enterTransitionM2935c;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier17 = modifier3;
                final ExitTransition exitTransition16 = exitTransition2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$8
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m2779b(Composer composer2, int i1111118) {
                        AnimatedVisibilityKt.m2751d(mutableTransitionState, modifier17, enterTransition3, exitTransition16, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m2779b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        exitTransition2 = exitTransition;
        i10 = i4 & 16;
        if (i10 != 0) {
            if ((i3 & 24576) == 0) {
                str2 = str;
                if (composerMo14944y.mo14935p(str2)) {
                    i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i11 = Segment.SIZE;
                }
                i5 |= i11;
            }
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i5 |= i12;
            }
            if ((74899 & i5) == 74898) {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2875w(null, null, false, null, 15, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-222898426, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                }
                int i1111118 = i5 << 3;
                int i1111119 = (i1111118 & 57344) | (i1111118 & 896) | 48 | (i1111118 & 7168) | (i5 & 458752);
                String str1112 = str3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$7
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2778b(boolean z2) {
                        return Boolean.valueOf(z2);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2778b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i1111119);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                exitTransition2 = exitTransitionM2939c;
                str4 = str1112;
                enterTransition3 = enterTransitionM2935c;
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2875w(null, null, false, null, 15, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-222898426, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
                }
                int i11111110 = i5 << 3;
                int i11111111 = (i11111110 & 57344) | (i11111110 & 896) | 48 | (i11111110 & 7168) | (i5 & 458752);
                String str1113 = str3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$7
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2778b(boolean z2) {
                        return Boolean.valueOf(z2);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2778b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i11111111);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                exitTransition2 = exitTransitionM2939c;
                str4 = str1113;
                enterTransition3 = enterTransitionM2935c;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier18 = modifier3;
                final ExitTransition exitTransition17 = exitTransition2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$8
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m2779b(Composer composer2, int i11111112) {
                        AnimatedVisibilityKt.m2751d(mutableTransitionState, modifier18, enterTransition3, exitTransition17, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m2779b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        str2 = str;
        if ((i4 & 32) != 0) {
            i5 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i12 = 131072;
            } else {
                i12 = 65536;
            }
            i5 |= i12;
        }
        if ((74899 & i5) == 74898) {
            if (i13 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
            } else {
                enterTransitionM2935c = enterTransition2;
            }
            if (i8 != 0) {
                exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2875w(null, null, false, null, 15, null));
            } else {
                exitTransitionM2939c = exitTransition2;
            }
            if (i10 != 0) {
                str3 = "AnimatedVisibility";
            } else {
                str3 = str2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-222898426, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
            }
            int i11111112 = i5 << 3;
            int i11111113 = (i11111112 & 57344) | (i11111112 & 896) | 48 | (i11111112 & 7168) | (i5 & 458752);
            String str1114 = str3;
            m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$7
                /* JADX INFO: renamed from: b */
                public final Boolean m2778b(boolean z2) {
                    return Boolean.valueOf(z2);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return m2778b(((Boolean) obj).booleanValue());
                }
            }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i11111113);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            exitTransition2 = exitTransitionM2939c;
            str4 = str1114;
            enterTransition3 = enterTransitionM2935c;
        } else {
            if (i13 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
            } else {
                enterTransitionM2935c = enterTransition2;
            }
            if (i8 != 0) {
                exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2875w(null, null, false, null, 15, null));
            } else {
                exitTransitionM2939c = exitTransition2;
            }
            if (i10 != 0) {
                str3 = "AnimatedVisibility";
            } else {
                str3 = str2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-222898426, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:384)");
            }
            int i11111114 = i5 << 3;
            int i11111115 = (i11111114 & 57344) | (i11111114 & 896) | 48 | (i11111114 & 7168) | (i5 & 458752);
            String str1115 = str3;
            m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$7
                /* JADX INFO: renamed from: b */
                public final Boolean m2778b(boolean z2) {
                    return Boolean.valueOf(z2);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return m2778b(((Boolean) obj).booleanValue());
                }
            }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i11111115);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            exitTransition2 = exitTransitionM2939c;
            str4 = str1115;
            enterTransition3 = enterTransitionM2935c;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier19 = modifier3;
            final ExitTransition exitTransition18 = exitTransition2;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$8
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m2779b(Composer composer2, int i11111116) {
                    AnimatedVisibilityKt.m2751d(mutableTransitionState, modifier19, enterTransition3, exitTransition18, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m2779b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:82:0x010d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0114  */
    /* JADX WARN: Code duplicated, block: B:88:0x0133  */
    /* JADX WARN: Code duplicated, block: B:92:0x0140  */
    /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: e */
    public static final void m2752e(final Transition transition, final Function1 function1, Modifier modifier, EnterTransition enterTransition, ExitTransition exitTransition, final Function3 function3, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        Modifier modifier2;
        int i7;
        int i8;
        EnterTransition enterTransition2;
        int i9;
        int i10;
        ExitTransition exitTransition2;
        int i11;
        int i12;
        Modifier modifier3;
        EnterTransition enterTransitionM2935c;
        ExitTransition exitTransitionM2939c;
        final Modifier modifier4;
        final ExitTransition exitTransition3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(1031950689);
        if ((i4 & Integer.MIN_VALUE) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(transition) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 1) == 0) {
            if ((i3 & 48) == 0) {
                i5 |= composerMo14944y.mo14911N(function1) ? 32 : 16;
            }
            i6 = i4 & 2;
            if (i6 != 0) {
                if ((i3 & 384) == 0) {
                    modifier2 = modifier;
                    if (composerMo14944y.mo14935p(modifier2)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 4;
                if (i8 != 0) {
                    if ((i3 & 3072) == 0) {
                        enterTransition2 = enterTransition;
                        if (composerMo14944y.mo14935p(enterTransition2)) {
                            i9 = C13781a.f101803n;
                        } else {
                            i9 = 1024;
                        }
                        i5 |= i9;
                    }
                    i10 = i4 & 8;
                    if (i10 != 0) {
                        if ((i3 & 24576) == 0) {
                            exitTransition2 = exitTransition;
                            if (composerMo14944y.mo14935p(exitTransition2)) {
                                i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                            } else {
                                i11 = Segment.SIZE;
                            }
                            i5 |= i11;
                        }
                        if ((i4 & 16) != 0) {
                            i5 |= 196608;
                        } else if ((i3 & 196608) == 0) {
                            if (composerMo14944y.mo14911N(function3)) {
                                i12 = 131072;
                            } else {
                                i12 = 65536;
                            }
                            i5 |= i12;
                        }
                        if ((74899 & i5) == 74898 || !composerMo14944y.mo14921b()) {
                            if (i6 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i8 != 0) {
                                enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                            } else {
                                enterTransitionM2935c = enterTransition2;
                            }
                            if (i10 != 0) {
                                exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                            } else {
                                exitTransitionM2939c = exitTransition2;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1031950689, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                            }
                            m2758k(transition, function1, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, 524286 & i5);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier4 = modifier3;
                            exitTransition3 = exitTransitionM2939c;
                            enterTransition2 = enterTransitionM2935c;
                        } else {
                            composerMo14944y.mo14930k();
                            modifier4 = modifier2;
                            exitTransition3 = exitTransition2;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final EnterTransition enterTransition3 = enterTransition2;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$13
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m2772b(Composer composer2, int i13) {
                                    AnimatedVisibilityKt.m2752e(transition, function1, modifier4, enterTransition3, exitTransition3, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m2772b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= 24576;
                    exitTransition2 = exitTransition;
                    if ((i4 & 16) != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i5 |= i12;
                    }
                    if ((74899 & i5) == 74898) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i10 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1031950689, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                        }
                        m2758k(transition, function1, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, 524286 & i5);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        exitTransition3 = exitTransitionM2939c;
                        enterTransition2 = enterTransitionM2935c;
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i10 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1031950689, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                        }
                        m2758k(transition, function1, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, 524286 & i5);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        exitTransition3 = exitTransitionM2939c;
                        enterTransition2 = enterTransitionM2935c;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final EnterTransition enterTransition4 = enterTransition2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$13
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m2772b(Composer composer2, int i13) {
                                AnimatedVisibilityKt.m2752e(transition, function1, modifier4, enterTransition4, exitTransition3, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m2772b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 3072;
                enterTransition2 = enterTransition;
                i10 = i4 & 8;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        exitTransition2 = exitTransition;
                        if (composerMo14944y.mo14935p(exitTransition2)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    if ((i4 & 16) != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i5 |= i12;
                    }
                    if ((74899 & i5) == 74898) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i10 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1031950689, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                        }
                        m2758k(transition, function1, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, 524286 & i5);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        exitTransition3 = exitTransitionM2939c;
                        enterTransition2 = enterTransitionM2935c;
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i10 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1031950689, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                        }
                        m2758k(transition, function1, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, 524286 & i5);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        exitTransition3 = exitTransitionM2939c;
                        enterTransition2 = enterTransitionM2935c;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final EnterTransition enterTransition5 = enterTransition2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$13
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m2772b(Composer composer2, int i13) {
                                AnimatedVisibilityKt.m2752e(transition, function1, modifier4, enterTransition5, exitTransition3, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m2772b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                exitTransition2 = exitTransition;
                if ((i4 & 16) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                if ((74899 & i5) == 74898) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i10 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1031950689, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                    }
                    m2758k(transition, function1, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, 524286 & i5);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    exitTransition3 = exitTransitionM2939c;
                    enterTransition2 = enterTransitionM2935c;
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i10 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1031950689, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                    }
                    m2758k(transition, function1, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, 524286 & i5);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    exitTransition3 = exitTransitionM2939c;
                    enterTransition2 = enterTransitionM2935c;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final EnterTransition enterTransition6 = enterTransition2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$13
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2772b(Composer composer2, int i13) {
                            AnimatedVisibilityKt.m2752e(transition, function1, modifier4, enterTransition6, exitTransition3, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2772b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            modifier2 = modifier;
            i8 = i4 & 4;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    enterTransition2 = enterTransition;
                    if (composerMo14944y.mo14935p(enterTransition2)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 8;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        exitTransition2 = exitTransition;
                        if (composerMo14944y.mo14935p(exitTransition2)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    if ((i4 & 16) != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i5 |= i12;
                    }
                    if ((74899 & i5) == 74898) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i10 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1031950689, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                        }
                        m2758k(transition, function1, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, 524286 & i5);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        exitTransition3 = exitTransitionM2939c;
                        enterTransition2 = enterTransitionM2935c;
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i10 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1031950689, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                        }
                        m2758k(transition, function1, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, 524286 & i5);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        exitTransition3 = exitTransitionM2939c;
                        enterTransition2 = enterTransitionM2935c;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final EnterTransition enterTransition7 = enterTransition2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$13
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m2772b(Composer composer2, int i13) {
                                AnimatedVisibilityKt.m2752e(transition, function1, modifier4, enterTransition7, exitTransition3, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m2772b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                exitTransition2 = exitTransition;
                if ((i4 & 16) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                if ((74899 & i5) == 74898) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i10 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1031950689, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                    }
                    m2758k(transition, function1, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, 524286 & i5);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    exitTransition3 = exitTransitionM2939c;
                    enterTransition2 = enterTransitionM2935c;
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i10 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1031950689, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                    }
                    m2758k(transition, function1, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, 524286 & i5);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    exitTransition3 = exitTransitionM2939c;
                    enterTransition2 = enterTransitionM2935c;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final EnterTransition enterTransition8 = enterTransition2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$13
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2772b(Composer composer2, int i13) {
                            AnimatedVisibilityKt.m2752e(transition, function1, modifier4, enterTransition8, exitTransition3, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2772b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            enterTransition2 = enterTransition;
            i10 = i4 & 8;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    exitTransition2 = exitTransition;
                    if (composerMo14944y.mo14935p(exitTransition2)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                if ((i4 & 16) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                if ((74899 & i5) == 74898) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i10 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1031950689, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                    }
                    m2758k(transition, function1, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, 524286 & i5);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    exitTransition3 = exitTransitionM2939c;
                    enterTransition2 = enterTransitionM2935c;
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i10 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1031950689, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                    }
                    m2758k(transition, function1, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, 524286 & i5);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    exitTransition3 = exitTransitionM2939c;
                    enterTransition2 = enterTransitionM2935c;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final EnterTransition enterTransition9 = enterTransition2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$13
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2772b(Composer composer2, int i13) {
                            AnimatedVisibilityKt.m2752e(transition, function1, modifier4, enterTransition9, exitTransition3, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2772b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            exitTransition2 = exitTransition;
            if ((i4 & 16) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i5 |= i12;
            }
            if ((74899 & i5) == 74898) {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i10 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1031950689, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                }
                m2758k(transition, function1, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, 524286 & i5);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                exitTransition3 = exitTransitionM2939c;
                enterTransition2 = enterTransitionM2935c;
            } else {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i10 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1031950689, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                }
                m2758k(transition, function1, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, 524286 & i5);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                exitTransition3 = exitTransitionM2939c;
                enterTransition2 = enterTransitionM2935c;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final EnterTransition enterTransition10 = enterTransition2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$13
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m2772b(Composer composer2, int i13) {
                        AnimatedVisibilityKt.m2752e(transition, function1, modifier4, enterTransition10, exitTransition3, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m2772b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        i6 = i4 & 2;
        if (i6 != 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                if (composerMo14944y.mo14935p(modifier2)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            i8 = i4 & 4;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    enterTransition2 = enterTransition;
                    if (composerMo14944y.mo14935p(enterTransition2)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 8;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        exitTransition2 = exitTransition;
                        if (composerMo14944y.mo14935p(exitTransition2)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    if ((i4 & 16) != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i5 |= i12;
                    }
                    if ((74899 & i5) == 74898) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i10 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1031950689, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                        }
                        m2758k(transition, function1, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, 524286 & i5);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        exitTransition3 = exitTransitionM2939c;
                        enterTransition2 = enterTransitionM2935c;
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i10 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1031950689, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                        }
                        m2758k(transition, function1, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, 524286 & i5);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        exitTransition3 = exitTransitionM2939c;
                        enterTransition2 = enterTransitionM2935c;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final EnterTransition enterTransition11 = enterTransition2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$13
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m2772b(Composer composer2, int i13) {
                                AnimatedVisibilityKt.m2752e(transition, function1, modifier4, enterTransition11, exitTransition3, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m2772b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                exitTransition2 = exitTransition;
                if ((i4 & 16) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                if ((74899 & i5) == 74898) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i10 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1031950689, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                    }
                    m2758k(transition, function1, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, 524286 & i5);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    exitTransition3 = exitTransitionM2939c;
                    enterTransition2 = enterTransitionM2935c;
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i10 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1031950689, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                    }
                    m2758k(transition, function1, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, 524286 & i5);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    exitTransition3 = exitTransitionM2939c;
                    enterTransition2 = enterTransitionM2935c;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final EnterTransition enterTransition12 = enterTransition2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$13
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2772b(Composer composer2, int i13) {
                            AnimatedVisibilityKt.m2752e(transition, function1, modifier4, enterTransition12, exitTransition3, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2772b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            enterTransition2 = enterTransition;
            i10 = i4 & 8;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    exitTransition2 = exitTransition;
                    if (composerMo14944y.mo14935p(exitTransition2)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                if ((i4 & 16) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                if ((74899 & i5) == 74898) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i10 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1031950689, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                    }
                    m2758k(transition, function1, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, 524286 & i5);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    exitTransition3 = exitTransitionM2939c;
                    enterTransition2 = enterTransitionM2935c;
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i10 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1031950689, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                    }
                    m2758k(transition, function1, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, 524286 & i5);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    exitTransition3 = exitTransitionM2939c;
                    enterTransition2 = enterTransitionM2935c;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final EnterTransition enterTransition13 = enterTransition2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$13
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2772b(Composer composer2, int i13) {
                            AnimatedVisibilityKt.m2752e(transition, function1, modifier4, enterTransition13, exitTransition3, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2772b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            exitTransition2 = exitTransition;
            if ((i4 & 16) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i5 |= i12;
            }
            if ((74899 & i5) == 74898) {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i10 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1031950689, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                }
                m2758k(transition, function1, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, 524286 & i5);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                exitTransition3 = exitTransitionM2939c;
                enterTransition2 = enterTransitionM2935c;
            } else {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i10 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1031950689, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                }
                m2758k(transition, function1, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, 524286 & i5);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                exitTransition3 = exitTransitionM2939c;
                enterTransition2 = enterTransitionM2935c;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final EnterTransition enterTransition14 = enterTransition2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$13
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m2772b(Composer composer2, int i13) {
                        AnimatedVisibilityKt.m2752e(transition, function1, modifier4, enterTransition14, exitTransition3, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m2772b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        modifier2 = modifier;
        i8 = i4 & 4;
        if (i8 != 0) {
            if ((i3 & 3072) == 0) {
                enterTransition2 = enterTransition;
                if (composerMo14944y.mo14935p(enterTransition2)) {
                    i9 = C13781a.f101803n;
                } else {
                    i9 = 1024;
                }
                i5 |= i9;
            }
            i10 = i4 & 8;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    exitTransition2 = exitTransition;
                    if (composerMo14944y.mo14935p(exitTransition2)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                if ((i4 & 16) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                if ((74899 & i5) == 74898) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i10 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1031950689, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                    }
                    m2758k(transition, function1, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, 524286 & i5);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    exitTransition3 = exitTransitionM2939c;
                    enterTransition2 = enterTransitionM2935c;
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i10 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1031950689, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                    }
                    m2758k(transition, function1, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, 524286 & i5);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    exitTransition3 = exitTransitionM2939c;
                    enterTransition2 = enterTransitionM2935c;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final EnterTransition enterTransition15 = enterTransition2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$13
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2772b(Composer composer2, int i13) {
                            AnimatedVisibilityKt.m2752e(transition, function1, modifier4, enterTransition15, exitTransition3, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2772b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            exitTransition2 = exitTransition;
            if ((i4 & 16) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i5 |= i12;
            }
            if ((74899 & i5) == 74898) {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i10 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1031950689, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                }
                m2758k(transition, function1, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, 524286 & i5);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                exitTransition3 = exitTransitionM2939c;
                enterTransition2 = enterTransitionM2935c;
            } else {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i10 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1031950689, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                }
                m2758k(transition, function1, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, 524286 & i5);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                exitTransition3 = exitTransitionM2939c;
                enterTransition2 = enterTransitionM2935c;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final EnterTransition enterTransition16 = enterTransition2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$13
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m2772b(Composer composer2, int i13) {
                        AnimatedVisibilityKt.m2752e(transition, function1, modifier4, enterTransition16, exitTransition3, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m2772b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        enterTransition2 = enterTransition;
        i10 = i4 & 8;
        if (i10 != 0) {
            if ((i3 & 24576) == 0) {
                exitTransition2 = exitTransition;
                if (composerMo14944y.mo14935p(exitTransition2)) {
                    i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i11 = Segment.SIZE;
                }
                i5 |= i11;
            }
            if ((i4 & 16) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i5 |= i12;
            }
            if ((74899 & i5) == 74898) {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i10 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1031950689, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                }
                m2758k(transition, function1, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, 524286 & i5);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                exitTransition3 = exitTransitionM2939c;
                enterTransition2 = enterTransitionM2935c;
            } else {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i10 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1031950689, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
                }
                m2758k(transition, function1, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, 524286 & i5);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                exitTransition3 = exitTransitionM2939c;
                enterTransition2 = enterTransitionM2935c;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final EnterTransition enterTransition17 = enterTransition2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$13
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m2772b(Composer composer2, int i13) {
                        AnimatedVisibilityKt.m2752e(transition, function1, modifier4, enterTransition17, exitTransition3, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m2772b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        exitTransition2 = exitTransition;
        if ((i4 & 16) != 0) {
            i5 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i12 = 131072;
            } else {
                i12 = 65536;
            }
            i5 |= i12;
        }
        if ((74899 & i5) == 74898) {
            if (i6 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i8 != 0) {
                enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
            } else {
                enterTransitionM2935c = enterTransition2;
            }
            if (i10 != 0) {
                exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
            } else {
                exitTransitionM2939c = exitTransition2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1031950689, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
            }
            m2758k(transition, function1, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, 524286 & i5);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
            exitTransition3 = exitTransitionM2939c;
            enterTransition2 = enterTransitionM2935c;
        } else {
            if (i6 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i8 != 0) {
                enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
            } else {
                enterTransitionM2935c = enterTransition2;
            }
            if (i10 != 0) {
                exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
            } else {
                exitTransitionM2939c = exitTransition2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1031950689, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:609)");
            }
            m2758k(transition, function1, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, 524286 & i5);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
            exitTransition3 = exitTransitionM2939c;
            enterTransition2 = enterTransitionM2935c;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final EnterTransition enterTransition18 = enterTransition2;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$13
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m2772b(Composer composer2, int i13) {
                    AnimatedVisibilityKt.m2752e(transition, function1, modifier4, enterTransition18, exitTransition3, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m2772b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x004e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0053  */
    /* JADX WARN: Code duplicated, block: B:33:0x0057  */
    /* JADX WARN: Code duplicated, block: B:35:0x005f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0062  */
    /* JADX WARN: Code duplicated, block: B:40:0x0069  */
    /* JADX WARN: Code duplicated, block: B:42:0x006e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0072  */
    /* JADX WARN: Code duplicated, block: B:46:0x007a  */
    /* JADX WARN: Code duplicated, block: B:47:0x007d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x008a  */
    /* JADX WARN: Code duplicated, block: B:55:0x008d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0095  */
    /* JADX WARN: Code duplicated, block: B:58:0x0098  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00db  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:85:0x0110  */
    /* JADX WARN: Code duplicated, block: B:87:0x0113  */
    /* JADX WARN: Code duplicated, block: B:88:0x0116  */
    /* JADX WARN: Code duplicated, block: B:91:0x011d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0157  */
    /* JADX WARN: Code duplicated, block: B:98:0x0163  */
    /* JADX INFO: renamed from: f */
    public static final void m2753f(final ColumnScope columnScope, final MutableTransitionState mutableTransitionState, Modifier modifier, EnterTransition enterTransition, ExitTransition exitTransition, String str, final Function3 function3, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        EnterTransition enterTransition2;
        int i7;
        int i8;
        ExitTransition exitTransition2;
        int i9;
        int i10;
        String str2;
        int i11;
        int i12;
        Modifier modifier3;
        EnterTransition enterTransitionM2935c;
        final ExitTransition exitTransitionM2939c;
        String str3;
        final Modifier modifier4;
        final EnterTransition enterTransition3;
        final String str4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-850656618);
        if ((i4 & 1) != 0) {
            i5 = i3 | 48;
        } else if ((i3 & 48) == 0) {
            i5 = ((i3 & 64) == 0 ? composerMo14944y.mo14935p(mutableTransitionState) : composerMo14944y.mo14911N(mutableTransitionState) ? 32 : 16) | i3;
        } else {
            i5 = i3;
        }
        int i13 = i4 & 2;
        if (i13 == 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 256 : 128;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    enterTransition2 = enterTransition;
                    if (composerMo14944y.mo14935p(enterTransition2)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 8;
                if (i8 != 0) {
                    if ((i3 & 24576) == 0) {
                        exitTransition2 = exitTransition;
                        if (composerMo14944y.mo14935p(exitTransition2)) {
                            i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i9 = Segment.SIZE;
                        }
                        i5 |= i9;
                    }
                    i10 = i4 & 16;
                    if (i10 != 0) {
                        if ((196608 & i3) == 0) {
                            str2 = str;
                            if (composerMo14944y.mo14935p(str2)) {
                                i11 = 131072;
                            } else {
                                i11 = 65536;
                            }
                            i5 |= i11;
                        }
                        if ((i4 & 32) != 0) {
                            i5 |= 1572864;
                        } else if ((i3 & 1572864) == 0) {
                            if (composerMo14944y.mo14911N(function3)) {
                                i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i12 = 524288;
                            }
                            i5 |= i12;
                        }
                        if ((599185 & i5) == 599184 || !composerMo14944y.mo14921b()) {
                            if (i13 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                enterTransitionM2935c = EnterExitTransitionKt.m2865m(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                            } else {
                                enterTransitionM2935c = enterTransition2;
                            }
                            if (i8 != 0) {
                                exitTransitionM2939c = EnterExitTransitionKt.m2877y(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                            } else {
                                exitTransitionM2939c = exitTransition2;
                            }
                            if (i10 != 0) {
                                str3 = "AnimatedVisibility";
                            } else {
                                str3 = str2;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-850656618, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                            }
                            int i14 = i5 >> 3;
                            m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i14 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                                /* JADX INFO: renamed from: b */
                                public final Boolean m2770b(boolean z2) {
                                    return Boolean.valueOf(z2);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    return m2770b(((Boolean) obj).booleanValue());
                                }
                            }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i14 & 458752));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier4 = modifier3;
                            enterTransition3 = enterTransitionM2935c;
                            str4 = str3;
                        } else {
                            composerMo14944y.mo14930k();
                            modifier4 = modifier2;
                            enterTransition3 = enterTransition2;
                            exitTransitionM2939c = exitTransition2;
                            str4 = str2;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$12
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m2771b(Composer composer2, int i15) {
                                    AnimatedVisibilityKt.m2753f(columnScope, mutableTransitionState, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m2771b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= 196608;
                    str2 = str;
                    if ((i4 & 32) != 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i12 = 524288;
                        }
                        i5 |= i12;
                    }
                    if ((599185 & i5) == 599184) {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2865m(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2877y(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-850656618, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                        }
                        int i15 = i5 >> 3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i15 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2770b(boolean z2) {
                                return Boolean.valueOf(z2);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2770b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i15 & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        enterTransition3 = enterTransitionM2935c;
                        str4 = str3;
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2865m(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2877y(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-850656618, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                        }
                        int i16 = i5 >> 3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i16 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2770b(boolean z2) {
                                return Boolean.valueOf(z2);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2770b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i16 & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        enterTransition3 = enterTransitionM2935c;
                        str4 = str3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$12
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m2771b(Composer composer2, int i17) {
                                AnimatedVisibilityKt.m2753f(columnScope, mutableTransitionState, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m2771b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                exitTransition2 = exitTransition;
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((196608 & i3) == 0) {
                        str2 = str;
                        if (composerMo14944y.mo14935p(str2)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i5 |= i11;
                    }
                    if ((i4 & 32) != 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i12 = 524288;
                        }
                        i5 |= i12;
                    }
                    if ((599185 & i5) == 599184) {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2865m(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2877y(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-850656618, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                        }
                        int i17 = i5 >> 3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i17 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2770b(boolean z2) {
                                return Boolean.valueOf(z2);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2770b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i17 & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        enterTransition3 = enterTransitionM2935c;
                        str4 = str3;
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2865m(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2877y(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-850656618, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                        }
                        int i18 = i5 >> 3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i18 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2770b(boolean z2) {
                                return Boolean.valueOf(z2);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2770b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i18 & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        enterTransition3 = enterTransitionM2935c;
                        str4 = str3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$12
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m2771b(Composer composer2, int i19) {
                                AnimatedVisibilityKt.m2753f(columnScope, mutableTransitionState, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m2771b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                str2 = str;
                if ((i4 & 32) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i5 |= i12;
                }
                if ((599185 & i5) == 599184) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2865m(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2877y(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-850656618, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                    }
                    int i19 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i19 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2770b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2770b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i19 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2865m(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2877y(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-850656618, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                    }
                    int i110 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i110 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2770b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2770b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i110 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$12
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2771b(Composer composer2, int i111) {
                            AnimatedVisibilityKt.m2753f(columnScope, mutableTransitionState, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2771b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            enterTransition2 = enterTransition;
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    exitTransition2 = exitTransition;
                    if (composerMo14944y.mo14935p(exitTransition2)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((196608 & i3) == 0) {
                        str2 = str;
                        if (composerMo14944y.mo14935p(str2)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i5 |= i11;
                    }
                    if ((i4 & 32) != 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i12 = 524288;
                        }
                        i5 |= i12;
                    }
                    if ((599185 & i5) == 599184) {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2865m(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2877y(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-850656618, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                        }
                        int i111 = i5 >> 3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i111 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2770b(boolean z2) {
                                return Boolean.valueOf(z2);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2770b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i111 & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        enterTransition3 = enterTransitionM2935c;
                        str4 = str3;
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2865m(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2877y(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-850656618, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                        }
                        int i112 = i5 >> 3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i112 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2770b(boolean z2) {
                                return Boolean.valueOf(z2);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2770b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i112 & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        enterTransition3 = enterTransitionM2935c;
                        str4 = str3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$12
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m2771b(Composer composer2, int i113) {
                                AnimatedVisibilityKt.m2753f(columnScope, mutableTransitionState, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m2771b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                str2 = str;
                if ((i4 & 32) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i5 |= i12;
                }
                if ((599185 & i5) == 599184) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2865m(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2877y(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-850656618, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                    }
                    int i113 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i113 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2770b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2770b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i113 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2865m(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2877y(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-850656618, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                    }
                    int i114 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i114 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2770b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2770b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i114 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$12
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2771b(Composer composer2, int i115) {
                            AnimatedVisibilityKt.m2753f(columnScope, mutableTransitionState, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2771b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            exitTransition2 = exitTransition;
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((196608 & i3) == 0) {
                    str2 = str;
                    if (composerMo14944y.mo14935p(str2)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i5 |= i12;
                }
                if ((599185 & i5) == 599184) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2865m(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2877y(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-850656618, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                    }
                    int i115 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i115 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2770b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2770b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i115 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2865m(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2877y(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-850656618, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                    }
                    int i116 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i116 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2770b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2770b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i116 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$12
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2771b(Composer composer2, int i117) {
                            AnimatedVisibilityKt.m2753f(columnScope, mutableTransitionState, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2771b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            str2 = str;
            if ((i4 & 32) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i12 = 524288;
                }
                i5 |= i12;
            }
            if ((599185 & i5) == 599184) {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2865m(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2877y(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-850656618, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                }
                int i117 = i5 >> 3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i117 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2770b(boolean z2) {
                        return Boolean.valueOf(z2);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2770b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i117 & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                enterTransition3 = enterTransitionM2935c;
                str4 = str3;
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2865m(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2877y(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-850656618, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                }
                int i118 = i5 >> 3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i118 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2770b(boolean z2) {
                        return Boolean.valueOf(z2);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2770b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i118 & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                enterTransition3 = enterTransitionM2935c;
                str4 = str3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$12
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m2771b(Composer composer2, int i119) {
                        AnimatedVisibilityKt.m2753f(columnScope, mutableTransitionState, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m2771b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        modifier2 = modifier;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                enterTransition2 = enterTransition;
                if (composerMo14944y.mo14935p(enterTransition2)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    exitTransition2 = exitTransition;
                    if (composerMo14944y.mo14935p(exitTransition2)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((196608 & i3) == 0) {
                        str2 = str;
                        if (composerMo14944y.mo14935p(str2)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i5 |= i11;
                    }
                    if ((i4 & 32) != 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i12 = 524288;
                        }
                        i5 |= i12;
                    }
                    if ((599185 & i5) == 599184) {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2865m(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2877y(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-850656618, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                        }
                        int i119 = i5 >> 3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i119 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2770b(boolean z2) {
                                return Boolean.valueOf(z2);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2770b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i119 & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        enterTransition3 = enterTransitionM2935c;
                        str4 = str3;
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2865m(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2877y(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-850656618, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                        }
                        int i1110 = i5 >> 3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i1110 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2770b(boolean z2) {
                                return Boolean.valueOf(z2);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2770b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1110 & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        enterTransition3 = enterTransitionM2935c;
                        str4 = str3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$12
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m2771b(Composer composer2, int i1111) {
                                AnimatedVisibilityKt.m2753f(columnScope, mutableTransitionState, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m2771b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                str2 = str;
                if ((i4 & 32) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i5 |= i12;
                }
                if ((599185 & i5) == 599184) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2865m(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2877y(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-850656618, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                    }
                    int i1111 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i1111 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2770b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2770b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1111 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2865m(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2877y(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-850656618, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                    }
                    int i1112 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i1112 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2770b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2770b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1112 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$12
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2771b(Composer composer2, int i1113) {
                            AnimatedVisibilityKt.m2753f(columnScope, mutableTransitionState, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2771b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            exitTransition2 = exitTransition;
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((196608 & i3) == 0) {
                    str2 = str;
                    if (composerMo14944y.mo14935p(str2)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i5 |= i12;
                }
                if ((599185 & i5) == 599184) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2865m(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2877y(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-850656618, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                    }
                    int i1113 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i1113 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2770b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2770b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1113 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2865m(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2877y(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-850656618, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                    }
                    int i1114 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i1114 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2770b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2770b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1114 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$12
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2771b(Composer composer2, int i1115) {
                            AnimatedVisibilityKt.m2753f(columnScope, mutableTransitionState, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2771b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            str2 = str;
            if ((i4 & 32) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i12 = 524288;
                }
                i5 |= i12;
            }
            if ((599185 & i5) == 599184) {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2865m(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2877y(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-850656618, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                }
                int i1115 = i5 >> 3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i1115 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2770b(boolean z2) {
                        return Boolean.valueOf(z2);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2770b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1115 & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                enterTransition3 = enterTransitionM2935c;
                str4 = str3;
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2865m(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2877y(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-850656618, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                }
                int i1116 = i5 >> 3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i1116 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2770b(boolean z2) {
                        return Boolean.valueOf(z2);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2770b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1116 & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                enterTransition3 = enterTransitionM2935c;
                str4 = str3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$12
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m2771b(Composer composer2, int i1117) {
                        AnimatedVisibilityKt.m2753f(columnScope, mutableTransitionState, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m2771b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        enterTransition2 = enterTransition;
        i8 = i4 & 8;
        if (i8 != 0) {
            if ((i3 & 24576) == 0) {
                exitTransition2 = exitTransition;
                if (composerMo14944y.mo14935p(exitTransition2)) {
                    i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i9 = Segment.SIZE;
                }
                i5 |= i9;
            }
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((196608 & i3) == 0) {
                    str2 = str;
                    if (composerMo14944y.mo14935p(str2)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i5 |= i12;
                }
                if ((599185 & i5) == 599184) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2865m(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2877y(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-850656618, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                    }
                    int i1117 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i1117 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2770b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2770b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1117 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2865m(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2877y(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-850656618, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                    }
                    int i1118 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i1118 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2770b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2770b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1118 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$12
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2771b(Composer composer2, int i1119) {
                            AnimatedVisibilityKt.m2753f(columnScope, mutableTransitionState, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2771b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            str2 = str;
            if ((i4 & 32) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i12 = 524288;
                }
                i5 |= i12;
            }
            if ((599185 & i5) == 599184) {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2865m(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2877y(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-850656618, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                }
                int i1119 = i5 >> 3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i1119 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2770b(boolean z2) {
                        return Boolean.valueOf(z2);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2770b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1119 & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                enterTransition3 = enterTransitionM2935c;
                str4 = str3;
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2865m(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2877y(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-850656618, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                }
                int i11110 = i5 >> 3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i11110 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2770b(boolean z2) {
                        return Boolean.valueOf(z2);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2770b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i11110 & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                enterTransition3 = enterTransitionM2935c;
                str4 = str3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$12
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m2771b(Composer composer2, int i11111) {
                        AnimatedVisibilityKt.m2753f(columnScope, mutableTransitionState, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m2771b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        exitTransition2 = exitTransition;
        i10 = i4 & 16;
        if (i10 != 0) {
            if ((196608 & i3) == 0) {
                str2 = str;
                if (composerMo14944y.mo14935p(str2)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i5 |= i11;
            }
            if ((i4 & 32) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i12 = 524288;
                }
                i5 |= i12;
            }
            if ((599185 & i5) == 599184) {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2865m(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2877y(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-850656618, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                }
                int i11111 = i5 >> 3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i11111 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2770b(boolean z2) {
                        return Boolean.valueOf(z2);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2770b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i11111 & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                enterTransition3 = enterTransitionM2935c;
                str4 = str3;
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2865m(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2877y(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-850656618, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
                }
                int i11112 = i5 >> 3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i11112 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2770b(boolean z2) {
                        return Boolean.valueOf(z2);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2770b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i11112 & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                enterTransition3 = enterTransitionM2935c;
                str4 = str3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$12
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m2771b(Composer composer2, int i11113) {
                        AnimatedVisibilityKt.m2753f(columnScope, mutableTransitionState, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m2771b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 196608;
        str2 = str;
        if ((i4 & 32) != 0) {
            i5 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i12 = 524288;
            }
            i5 |= i12;
        }
        if ((599185 & i5) == 599184) {
            if (i13 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                enterTransitionM2935c = EnterExitTransitionKt.m2865m(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
            } else {
                enterTransitionM2935c = enterTransition2;
            }
            if (i8 != 0) {
                exitTransitionM2939c = EnterExitTransitionKt.m2877y(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
            } else {
                exitTransitionM2939c = exitTransition2;
            }
            if (i10 != 0) {
                str3 = "AnimatedVisibility";
            } else {
                str3 = str2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-850656618, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
            }
            int i11113 = i5 >> 3;
            m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i11113 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                /* JADX INFO: renamed from: b */
                public final Boolean m2770b(boolean z2) {
                    return Boolean.valueOf(z2);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return m2770b(((Boolean) obj).booleanValue());
                }
            }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i11113 & 458752));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
            enterTransition3 = enterTransitionM2935c;
            str4 = str3;
        } else {
            if (i13 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                enterTransitionM2935c = EnterExitTransitionKt.m2865m(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
            } else {
                enterTransitionM2935c = enterTransition2;
            }
            if (i8 != 0) {
                exitTransitionM2939c = EnterExitTransitionKt.m2877y(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
            } else {
                exitTransitionM2939c = exitTransition2;
            }
            if (i10 != 0) {
                str3 = "AnimatedVisibility";
            } else {
                str3 = str2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-850656618, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:535)");
            }
            int i11114 = i5 >> 3;
            m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i11114 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$11
                /* JADX INFO: renamed from: b */
                public final Boolean m2770b(boolean z2) {
                    return Boolean.valueOf(z2);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return m2770b(((Boolean) obj).booleanValue());
                }
            }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i11114 & 458752));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
            enterTransition3 = enterTransitionM2935c;
            str4 = str3;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$12
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m2771b(Composer composer2, int i11115) {
                    AnimatedVisibilityKt.m2753f(columnScope, mutableTransitionState, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m2771b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:82:0x010c  */
    /* JADX WARN: Code duplicated, block: B:84:0x010f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0112  */
    /* JADX WARN: Code duplicated, block: B:88:0x0119  */
    /* JADX WARN: Code duplicated, block: B:91:0x0154  */
    /* JADX WARN: Code duplicated, block: B:95:0x0160  */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: g */
    public static final void m2754g(final ColumnScope columnScope, final boolean z2, Modifier modifier, EnterTransition enterTransition, ExitTransition exitTransition, String str, final Function3 function3, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        EnterTransition enterTransition2;
        int i7;
        int i8;
        ExitTransition exitTransition2;
        int i9;
        int i10;
        String str2;
        int i11;
        int i12;
        Modifier modifier3;
        EnterTransition enterTransitionM2935c;
        final ExitTransition exitTransitionM2939c;
        String str3;
        final Modifier modifier4;
        final EnterTransition enterTransition3;
        final String str4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(1766503102);
        if ((i4 & 1) != 0) {
            i5 = i3 | 48;
        } else if ((i3 & 48) == 0) {
            i5 = (composerMo14944y.mo14938s(z2) ? 32 : 16) | i3;
        } else {
            i5 = i3;
        }
        int i13 = i4 & 2;
        if (i13 == 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 256 : 128;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    enterTransition2 = enterTransition;
                    if (composerMo14944y.mo14935p(enterTransition2)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 8;
                if (i8 != 0) {
                    if ((i3 & 24576) == 0) {
                        exitTransition2 = exitTransition;
                        if (composerMo14944y.mo14935p(exitTransition2)) {
                            i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i9 = Segment.SIZE;
                        }
                        i5 |= i9;
                    }
                    i10 = i4 & 16;
                    if (i10 != 0) {
                        if ((196608 & i3) == 0) {
                            str2 = str;
                            if (composerMo14944y.mo14935p(str2)) {
                                i11 = 131072;
                            } else {
                                i11 = 65536;
                            }
                            i5 |= i11;
                        }
                        if ((i4 & 32) != 0) {
                            i5 |= 1572864;
                        } else if ((i3 & 1572864) == 0) {
                            if (composerMo14944y.mo14911N(function3)) {
                                i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i12 = 524288;
                            }
                            i5 |= i12;
                        }
                        if ((599185 & i5) == 599184 || !composerMo14944y.mo14921b()) {
                            if (i13 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2865m(null, null, false, null, 15, null));
                            } else {
                                enterTransitionM2935c = enterTransition2;
                            }
                            if (i8 != 0) {
                                exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2877y(null, null, false, null, 15, null));
                            } else {
                                exitTransitionM2939c = exitTransition2;
                            }
                            if (i10 != 0) {
                                str3 = "AnimatedVisibility";
                            } else {
                                str3 = str2;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1766503102, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                            }
                            int i14 = i5 >> 3;
                            m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i14 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$5
                                /* JADX INFO: renamed from: b */
                                public final Boolean m2776b(boolean z3) {
                                    return Boolean.valueOf(z3);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    return m2776b(((Boolean) obj).booleanValue());
                                }
                            }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i14 & 458752));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier4 = modifier3;
                            enterTransition3 = enterTransitionM2935c;
                            str4 = str3;
                        } else {
                            composerMo14944y.mo14930k();
                            modifier4 = modifier2;
                            enterTransition3 = enterTransition2;
                            exitTransitionM2939c = exitTransition2;
                            str4 = str2;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$6
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m2777b(Composer composer2, int i15) {
                                    AnimatedVisibilityKt.m2754g(columnScope, z2, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m2777b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= 196608;
                    str2 = str;
                    if ((i4 & 32) != 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i12 = 524288;
                        }
                        i5 |= i12;
                    }
                    if ((599185 & i5) == 599184) {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2865m(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2877y(null, null, false, null, 15, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1766503102, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                        }
                        int i15 = i5 >> 3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i15 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$5
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2776b(boolean z3) {
                                return Boolean.valueOf(z3);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2776b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i15 & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        enterTransition3 = enterTransitionM2935c;
                        str4 = str3;
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2865m(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2877y(null, null, false, null, 15, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1766503102, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                        }
                        int i16 = i5 >> 3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i16 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$5
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2776b(boolean z3) {
                                return Boolean.valueOf(z3);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2776b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i16 & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        enterTransition3 = enterTransitionM2935c;
                        str4 = str3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m2777b(Composer composer2, int i17) {
                                AnimatedVisibilityKt.m2754g(columnScope, z2, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m2777b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                exitTransition2 = exitTransition;
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((196608 & i3) == 0) {
                        str2 = str;
                        if (composerMo14944y.mo14935p(str2)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i5 |= i11;
                    }
                    if ((i4 & 32) != 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i12 = 524288;
                        }
                        i5 |= i12;
                    }
                    if ((599185 & i5) == 599184) {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2865m(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2877y(null, null, false, null, 15, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1766503102, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                        }
                        int i17 = i5 >> 3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i17 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$5
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2776b(boolean z3) {
                                return Boolean.valueOf(z3);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2776b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i17 & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        enterTransition3 = enterTransitionM2935c;
                        str4 = str3;
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2865m(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2877y(null, null, false, null, 15, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1766503102, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                        }
                        int i18 = i5 >> 3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i18 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$5
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2776b(boolean z3) {
                                return Boolean.valueOf(z3);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2776b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i18 & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        enterTransition3 = enterTransitionM2935c;
                        str4 = str3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m2777b(Composer composer2, int i19) {
                                AnimatedVisibilityKt.m2754g(columnScope, z2, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m2777b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                str2 = str;
                if ((i4 & 32) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i5 |= i12;
                }
                if ((599185 & i5) == 599184) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2865m(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2877y(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1766503102, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                    }
                    int i19 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i19 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$5
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2776b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2776b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i19 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2865m(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2877y(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1766503102, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                    }
                    int i110 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i110 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$5
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2776b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2776b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i110 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2777b(Composer composer2, int i111) {
                            AnimatedVisibilityKt.m2754g(columnScope, z2, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2777b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            enterTransition2 = enterTransition;
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    exitTransition2 = exitTransition;
                    if (composerMo14944y.mo14935p(exitTransition2)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((196608 & i3) == 0) {
                        str2 = str;
                        if (composerMo14944y.mo14935p(str2)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i5 |= i11;
                    }
                    if ((i4 & 32) != 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i12 = 524288;
                        }
                        i5 |= i12;
                    }
                    if ((599185 & i5) == 599184) {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2865m(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2877y(null, null, false, null, 15, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1766503102, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                        }
                        int i111 = i5 >> 3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i111 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$5
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2776b(boolean z3) {
                                return Boolean.valueOf(z3);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2776b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i111 & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        enterTransition3 = enterTransitionM2935c;
                        str4 = str3;
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2865m(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2877y(null, null, false, null, 15, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1766503102, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                        }
                        int i112 = i5 >> 3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i112 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$5
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2776b(boolean z3) {
                                return Boolean.valueOf(z3);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2776b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i112 & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        enterTransition3 = enterTransitionM2935c;
                        str4 = str3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m2777b(Composer composer2, int i113) {
                                AnimatedVisibilityKt.m2754g(columnScope, z2, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m2777b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                str2 = str;
                if ((i4 & 32) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i5 |= i12;
                }
                if ((599185 & i5) == 599184) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2865m(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2877y(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1766503102, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                    }
                    int i113 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i113 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$5
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2776b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2776b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i113 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2865m(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2877y(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1766503102, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                    }
                    int i114 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i114 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$5
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2776b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2776b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i114 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2777b(Composer composer2, int i115) {
                            AnimatedVisibilityKt.m2754g(columnScope, z2, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2777b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            exitTransition2 = exitTransition;
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((196608 & i3) == 0) {
                    str2 = str;
                    if (composerMo14944y.mo14935p(str2)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i5 |= i12;
                }
                if ((599185 & i5) == 599184) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2865m(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2877y(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1766503102, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                    }
                    int i115 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i115 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$5
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2776b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2776b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i115 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2865m(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2877y(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1766503102, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                    }
                    int i116 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i116 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$5
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2776b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2776b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i116 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2777b(Composer composer2, int i117) {
                            AnimatedVisibilityKt.m2754g(columnScope, z2, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2777b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            str2 = str;
            if ((i4 & 32) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i12 = 524288;
                }
                i5 |= i12;
            }
            if ((599185 & i5) == 599184) {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2865m(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2877y(null, null, false, null, 15, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1766503102, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                }
                int i117 = i5 >> 3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i117 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$5
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2776b(boolean z3) {
                        return Boolean.valueOf(z3);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2776b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i117 & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                enterTransition3 = enterTransitionM2935c;
                str4 = str3;
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2865m(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2877y(null, null, false, null, 15, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1766503102, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                }
                int i118 = i5 >> 3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i118 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$5
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2776b(boolean z3) {
                        return Boolean.valueOf(z3);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2776b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i118 & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                enterTransition3 = enterTransitionM2935c;
                str4 = str3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m2777b(Composer composer2, int i119) {
                        AnimatedVisibilityKt.m2754g(columnScope, z2, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m2777b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        modifier2 = modifier;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                enterTransition2 = enterTransition;
                if (composerMo14944y.mo14935p(enterTransition2)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    exitTransition2 = exitTransition;
                    if (composerMo14944y.mo14935p(exitTransition2)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((196608 & i3) == 0) {
                        str2 = str;
                        if (composerMo14944y.mo14935p(str2)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i5 |= i11;
                    }
                    if ((i4 & 32) != 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i12 = 524288;
                        }
                        i5 |= i12;
                    }
                    if ((599185 & i5) == 599184) {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2865m(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2877y(null, null, false, null, 15, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1766503102, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                        }
                        int i119 = i5 >> 3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i119 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$5
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2776b(boolean z3) {
                                return Boolean.valueOf(z3);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2776b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i119 & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        enterTransition3 = enterTransitionM2935c;
                        str4 = str3;
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2865m(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2877y(null, null, false, null, 15, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1766503102, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                        }
                        int i1110 = i5 >> 3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i1110 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$5
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2776b(boolean z3) {
                                return Boolean.valueOf(z3);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2776b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1110 & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        enterTransition3 = enterTransitionM2935c;
                        str4 = str3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m2777b(Composer composer2, int i1111) {
                                AnimatedVisibilityKt.m2754g(columnScope, z2, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m2777b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                str2 = str;
                if ((i4 & 32) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i5 |= i12;
                }
                if ((599185 & i5) == 599184) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2865m(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2877y(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1766503102, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                    }
                    int i1111 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i1111 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$5
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2776b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2776b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1111 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2865m(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2877y(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1766503102, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                    }
                    int i1112 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i1112 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$5
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2776b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2776b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1112 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2777b(Composer composer2, int i1113) {
                            AnimatedVisibilityKt.m2754g(columnScope, z2, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2777b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            exitTransition2 = exitTransition;
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((196608 & i3) == 0) {
                    str2 = str;
                    if (composerMo14944y.mo14935p(str2)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i5 |= i12;
                }
                if ((599185 & i5) == 599184) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2865m(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2877y(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1766503102, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                    }
                    int i1113 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i1113 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$5
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2776b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2776b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1113 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2865m(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2877y(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1766503102, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                    }
                    int i1114 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i1114 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$5
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2776b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2776b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1114 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2777b(Composer composer2, int i1115) {
                            AnimatedVisibilityKt.m2754g(columnScope, z2, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2777b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            str2 = str;
            if ((i4 & 32) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i12 = 524288;
                }
                i5 |= i12;
            }
            if ((599185 & i5) == 599184) {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2865m(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2877y(null, null, false, null, 15, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1766503102, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                }
                int i1115 = i5 >> 3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i1115 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$5
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2776b(boolean z3) {
                        return Boolean.valueOf(z3);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2776b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1115 & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                enterTransition3 = enterTransitionM2935c;
                str4 = str3;
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2865m(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2877y(null, null, false, null, 15, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1766503102, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                }
                int i1116 = i5 >> 3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i1116 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$5
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2776b(boolean z3) {
                        return Boolean.valueOf(z3);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2776b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1116 & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                enterTransition3 = enterTransitionM2935c;
                str4 = str3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m2777b(Composer composer2, int i1117) {
                        AnimatedVisibilityKt.m2754g(columnScope, z2, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m2777b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        enterTransition2 = enterTransition;
        i8 = i4 & 8;
        if (i8 != 0) {
            if ((i3 & 24576) == 0) {
                exitTransition2 = exitTransition;
                if (composerMo14944y.mo14935p(exitTransition2)) {
                    i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i9 = Segment.SIZE;
                }
                i5 |= i9;
            }
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((196608 & i3) == 0) {
                    str2 = str;
                    if (composerMo14944y.mo14935p(str2)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i5 |= i12;
                }
                if ((599185 & i5) == 599184) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2865m(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2877y(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1766503102, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                    }
                    int i1117 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i1117 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$5
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2776b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2776b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1117 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2865m(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2877y(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1766503102, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                    }
                    int i1118 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i1118 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$5
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2776b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2776b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1118 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2777b(Composer composer2, int i1119) {
                            AnimatedVisibilityKt.m2754g(columnScope, z2, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2777b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            str2 = str;
            if ((i4 & 32) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i12 = 524288;
                }
                i5 |= i12;
            }
            if ((599185 & i5) == 599184) {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2865m(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2877y(null, null, false, null, 15, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1766503102, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                }
                int i1119 = i5 >> 3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i1119 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$5
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2776b(boolean z3) {
                        return Boolean.valueOf(z3);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2776b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1119 & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                enterTransition3 = enterTransitionM2935c;
                str4 = str3;
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2865m(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2877y(null, null, false, null, 15, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1766503102, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                }
                int i11110 = i5 >> 3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i11110 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$5
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2776b(boolean z3) {
                        return Boolean.valueOf(z3);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2776b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i11110 & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                enterTransition3 = enterTransitionM2935c;
                str4 = str3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m2777b(Composer composer2, int i11111) {
                        AnimatedVisibilityKt.m2754g(columnScope, z2, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m2777b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        exitTransition2 = exitTransition;
        i10 = i4 & 16;
        if (i10 != 0) {
            if ((196608 & i3) == 0) {
                str2 = str;
                if (composerMo14944y.mo14935p(str2)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i5 |= i11;
            }
            if ((i4 & 32) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i12 = 524288;
                }
                i5 |= i12;
            }
            if ((599185 & i5) == 599184) {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2865m(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2877y(null, null, false, null, 15, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1766503102, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                }
                int i11111 = i5 >> 3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i11111 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$5
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2776b(boolean z3) {
                        return Boolean.valueOf(z3);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2776b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i11111 & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                enterTransition3 = enterTransitionM2935c;
                str4 = str3;
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2865m(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2877y(null, null, false, null, 15, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1766503102, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
                }
                int i11112 = i5 >> 3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i11112 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$5
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2776b(boolean z3) {
                        return Boolean.valueOf(z3);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2776b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i11112 & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                enterTransition3 = enterTransitionM2935c;
                str4 = str3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m2777b(Composer composer2, int i11113) {
                        AnimatedVisibilityKt.m2754g(columnScope, z2, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m2777b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 196608;
        str2 = str;
        if ((i4 & 32) != 0) {
            i5 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i12 = 524288;
            }
            i5 |= i12;
        }
        if ((599185 & i5) == 599184) {
            if (i13 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2865m(null, null, false, null, 15, null));
            } else {
                enterTransitionM2935c = enterTransition2;
            }
            if (i8 != 0) {
                exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2877y(null, null, false, null, 15, null));
            } else {
                exitTransitionM2939c = exitTransition2;
            }
            if (i10 != 0) {
                str3 = "AnimatedVisibility";
            } else {
                str3 = str2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1766503102, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
            }
            int i11113 = i5 >> 3;
            m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i11113 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$5
                /* JADX INFO: renamed from: b */
                public final Boolean m2776b(boolean z3) {
                    return Boolean.valueOf(z3);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return m2776b(((Boolean) obj).booleanValue());
                }
            }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i11113 & 458752));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
            enterTransition3 = enterTransitionM2935c;
            str4 = str3;
        } else {
            if (i13 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2865m(null, null, false, null, 15, null));
            } else {
                enterTransitionM2935c = enterTransition2;
            }
            if (i8 != 0) {
                exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2877y(null, null, false, null, 15, null));
            } else {
                exitTransitionM2939c = exitTransition2;
            }
            if (i10 != 0) {
                str3 = "AnimatedVisibility";
            } else {
                str3 = str2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1766503102, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:279)");
            }
            int i11114 = i5 >> 3;
            m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i11114 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$5
                /* JADX INFO: renamed from: b */
                public final Boolean m2776b(boolean z3) {
                    return Boolean.valueOf(z3);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return m2776b(((Boolean) obj).booleanValue());
                }
            }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i11114 & 458752));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
            enterTransition3 = enterTransitionM2935c;
            str4 = str3;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m2777b(Composer composer2, int i11115) {
                    AnimatedVisibilityKt.m2754g(columnScope, z2, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m2777b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x004e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0053  */
    /* JADX WARN: Code duplicated, block: B:33:0x0057  */
    /* JADX WARN: Code duplicated, block: B:35:0x005f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0062  */
    /* JADX WARN: Code duplicated, block: B:40:0x0069  */
    /* JADX WARN: Code duplicated, block: B:42:0x006e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0072  */
    /* JADX WARN: Code duplicated, block: B:46:0x007a  */
    /* JADX WARN: Code duplicated, block: B:47:0x007d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x008a  */
    /* JADX WARN: Code duplicated, block: B:55:0x008d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0095  */
    /* JADX WARN: Code duplicated, block: B:58:0x0098  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00db  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:85:0x0110  */
    /* JADX WARN: Code duplicated, block: B:87:0x0113  */
    /* JADX WARN: Code duplicated, block: B:88:0x0116  */
    /* JADX WARN: Code duplicated, block: B:91:0x011d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0157  */
    /* JADX WARN: Code duplicated, block: B:98:0x0163  */
    /* JADX INFO: renamed from: h */
    public static final void m2755h(final RowScope rowScope, final MutableTransitionState mutableTransitionState, Modifier modifier, EnterTransition enterTransition, ExitTransition exitTransition, String str, final Function3 function3, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        EnterTransition enterTransition2;
        int i7;
        int i8;
        ExitTransition exitTransition2;
        int i9;
        int i10;
        String str2;
        int i11;
        int i12;
        Modifier modifier3;
        EnterTransition enterTransitionM2935c;
        final ExitTransition exitTransitionM2939c;
        String str3;
        final Modifier modifier4;
        final EnterTransition enterTransition3;
        final String str4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(836509870);
        if ((i4 & 1) != 0) {
            i5 = i3 | 48;
        } else if ((i3 & 48) == 0) {
            i5 = ((i3 & 64) == 0 ? composerMo14944y.mo14935p(mutableTransitionState) : composerMo14944y.mo14911N(mutableTransitionState) ? 32 : 16) | i3;
        } else {
            i5 = i3;
        }
        int i13 = i4 & 2;
        if (i13 == 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 256 : 128;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    enterTransition2 = enterTransition;
                    if (composerMo14944y.mo14935p(enterTransition2)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 8;
                if (i8 != 0) {
                    if ((i3 & 24576) == 0) {
                        exitTransition2 = exitTransition;
                        if (composerMo14944y.mo14935p(exitTransition2)) {
                            i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i9 = Segment.SIZE;
                        }
                        i5 |= i9;
                    }
                    i10 = i4 & 16;
                    if (i10 != 0) {
                        if ((196608 & i3) == 0) {
                            str2 = str;
                            if (composerMo14944y.mo14935p(str2)) {
                                i11 = 131072;
                            } else {
                                i11 = 65536;
                            }
                            i5 |= i11;
                        }
                        if ((i4 & 32) != 0) {
                            i5 |= 1572864;
                        } else if ((i3 & 1572864) == 0) {
                            if (composerMo14944y.mo14911N(function3)) {
                                i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i12 = 524288;
                            }
                            i5 |= i12;
                        }
                        if ((599185 & i5) == 599184 || !composerMo14944y.mo14921b()) {
                            if (i13 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                enterTransitionM2935c = EnterExitTransitionKt.m2861i(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                            } else {
                                enterTransitionM2935c = enterTransition2;
                            }
                            if (i8 != 0) {
                                exitTransitionM2939c = EnterExitTransitionKt.m2873u(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                            } else {
                                exitTransitionM2939c = exitTransition2;
                            }
                            if (i10 != 0) {
                                str3 = "AnimatedVisibility";
                            } else {
                                str3 = str2;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(836509870, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                            }
                            int i14 = i5 >> 3;
                            m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i14 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$9
                                /* JADX INFO: renamed from: b */
                                public final Boolean m2780b(boolean z2) {
                                    return Boolean.valueOf(z2);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    return m2780b(((Boolean) obj).booleanValue());
                                }
                            }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i14 & 458752));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier4 = modifier3;
                            enterTransition3 = enterTransitionM2935c;
                            str4 = str3;
                        } else {
                            composerMo14944y.mo14930k();
                            modifier4 = modifier2;
                            enterTransition3 = enterTransition2;
                            exitTransitionM2939c = exitTransition2;
                            str4 = str2;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$10
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m2769b(Composer composer2, int i15) {
                                    AnimatedVisibilityKt.m2755h(rowScope, mutableTransitionState, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m2769b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= 196608;
                    str2 = str;
                    if ((i4 & 32) != 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i12 = 524288;
                        }
                        i5 |= i12;
                    }
                    if ((599185 & i5) == 599184) {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2861i(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2873u(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(836509870, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                        }
                        int i15 = i5 >> 3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i15 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$9
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2780b(boolean z2) {
                                return Boolean.valueOf(z2);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2780b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i15 & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        enterTransition3 = enterTransitionM2935c;
                        str4 = str3;
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2861i(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2873u(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(836509870, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                        }
                        int i16 = i5 >> 3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i16 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$9
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2780b(boolean z2) {
                                return Boolean.valueOf(z2);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2780b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i16 & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        enterTransition3 = enterTransitionM2935c;
                        str4 = str3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$10
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m2769b(Composer composer2, int i17) {
                                AnimatedVisibilityKt.m2755h(rowScope, mutableTransitionState, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m2769b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                exitTransition2 = exitTransition;
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((196608 & i3) == 0) {
                        str2 = str;
                        if (composerMo14944y.mo14935p(str2)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i5 |= i11;
                    }
                    if ((i4 & 32) != 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i12 = 524288;
                        }
                        i5 |= i12;
                    }
                    if ((599185 & i5) == 599184) {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2861i(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2873u(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(836509870, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                        }
                        int i17 = i5 >> 3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i17 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$9
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2780b(boolean z2) {
                                return Boolean.valueOf(z2);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2780b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i17 & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        enterTransition3 = enterTransitionM2935c;
                        str4 = str3;
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2861i(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2873u(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(836509870, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                        }
                        int i18 = i5 >> 3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i18 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$9
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2780b(boolean z2) {
                                return Boolean.valueOf(z2);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2780b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i18 & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        enterTransition3 = enterTransitionM2935c;
                        str4 = str3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$10
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m2769b(Composer composer2, int i19) {
                                AnimatedVisibilityKt.m2755h(rowScope, mutableTransitionState, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m2769b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                str2 = str;
                if ((i4 & 32) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i5 |= i12;
                }
                if ((599185 & i5) == 599184) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2861i(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2873u(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(836509870, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                    }
                    int i19 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i19 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$9
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2780b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2780b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i19 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2861i(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2873u(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(836509870, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                    }
                    int i110 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i110 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$9
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2780b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2780b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i110 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$10
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2769b(Composer composer2, int i111) {
                            AnimatedVisibilityKt.m2755h(rowScope, mutableTransitionState, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2769b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            enterTransition2 = enterTransition;
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    exitTransition2 = exitTransition;
                    if (composerMo14944y.mo14935p(exitTransition2)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((196608 & i3) == 0) {
                        str2 = str;
                        if (composerMo14944y.mo14935p(str2)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i5 |= i11;
                    }
                    if ((i4 & 32) != 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i12 = 524288;
                        }
                        i5 |= i12;
                    }
                    if ((599185 & i5) == 599184) {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2861i(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2873u(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(836509870, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                        }
                        int i111 = i5 >> 3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i111 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$9
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2780b(boolean z2) {
                                return Boolean.valueOf(z2);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2780b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i111 & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        enterTransition3 = enterTransitionM2935c;
                        str4 = str3;
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2861i(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2873u(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(836509870, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                        }
                        int i112 = i5 >> 3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i112 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$9
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2780b(boolean z2) {
                                return Boolean.valueOf(z2);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2780b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i112 & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        enterTransition3 = enterTransitionM2935c;
                        str4 = str3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$10
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m2769b(Composer composer2, int i113) {
                                AnimatedVisibilityKt.m2755h(rowScope, mutableTransitionState, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m2769b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                str2 = str;
                if ((i4 & 32) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i5 |= i12;
                }
                if ((599185 & i5) == 599184) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2861i(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2873u(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(836509870, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                    }
                    int i113 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i113 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$9
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2780b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2780b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i113 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2861i(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2873u(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(836509870, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                    }
                    int i114 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i114 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$9
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2780b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2780b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i114 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$10
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2769b(Composer composer2, int i115) {
                            AnimatedVisibilityKt.m2755h(rowScope, mutableTransitionState, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2769b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            exitTransition2 = exitTransition;
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((196608 & i3) == 0) {
                    str2 = str;
                    if (composerMo14944y.mo14935p(str2)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i5 |= i12;
                }
                if ((599185 & i5) == 599184) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2861i(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2873u(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(836509870, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                    }
                    int i115 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i115 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$9
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2780b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2780b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i115 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2861i(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2873u(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(836509870, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                    }
                    int i116 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i116 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$9
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2780b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2780b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i116 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$10
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2769b(Composer composer2, int i117) {
                            AnimatedVisibilityKt.m2755h(rowScope, mutableTransitionState, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2769b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            str2 = str;
            if ((i4 & 32) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i12 = 524288;
                }
                i5 |= i12;
            }
            if ((599185 & i5) == 599184) {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2861i(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2873u(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(836509870, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                }
                int i117 = i5 >> 3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i117 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$9
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2780b(boolean z2) {
                        return Boolean.valueOf(z2);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2780b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i117 & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                enterTransition3 = enterTransitionM2935c;
                str4 = str3;
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2861i(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2873u(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(836509870, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                }
                int i118 = i5 >> 3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i118 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$9
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2780b(boolean z2) {
                        return Boolean.valueOf(z2);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2780b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i118 & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                enterTransition3 = enterTransitionM2935c;
                str4 = str3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$10
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m2769b(Composer composer2, int i119) {
                        AnimatedVisibilityKt.m2755h(rowScope, mutableTransitionState, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m2769b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        modifier2 = modifier;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                enterTransition2 = enterTransition;
                if (composerMo14944y.mo14935p(enterTransition2)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    exitTransition2 = exitTransition;
                    if (composerMo14944y.mo14935p(exitTransition2)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((196608 & i3) == 0) {
                        str2 = str;
                        if (composerMo14944y.mo14935p(str2)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i5 |= i11;
                    }
                    if ((i4 & 32) != 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i12 = 524288;
                        }
                        i5 |= i12;
                    }
                    if ((599185 & i5) == 599184) {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2861i(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2873u(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(836509870, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                        }
                        int i119 = i5 >> 3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i119 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$9
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2780b(boolean z2) {
                                return Boolean.valueOf(z2);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2780b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i119 & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        enterTransition3 = enterTransitionM2935c;
                        str4 = str3;
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2861i(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2873u(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(836509870, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                        }
                        int i1110 = i5 >> 3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i1110 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$9
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2780b(boolean z2) {
                                return Boolean.valueOf(z2);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2780b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1110 & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        enterTransition3 = enterTransitionM2935c;
                        str4 = str3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$10
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m2769b(Composer composer2, int i1111) {
                                AnimatedVisibilityKt.m2755h(rowScope, mutableTransitionState, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m2769b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                str2 = str;
                if ((i4 & 32) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i5 |= i12;
                }
                if ((599185 & i5) == 599184) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2861i(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2873u(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(836509870, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                    }
                    int i1111 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i1111 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$9
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2780b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2780b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1111 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2861i(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2873u(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(836509870, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                    }
                    int i1112 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i1112 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$9
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2780b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2780b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1112 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$10
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2769b(Composer composer2, int i1113) {
                            AnimatedVisibilityKt.m2755h(rowScope, mutableTransitionState, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2769b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            exitTransition2 = exitTransition;
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((196608 & i3) == 0) {
                    str2 = str;
                    if (composerMo14944y.mo14935p(str2)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i5 |= i12;
                }
                if ((599185 & i5) == 599184) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2861i(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2873u(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(836509870, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                    }
                    int i1113 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i1113 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$9
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2780b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2780b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1113 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2861i(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2873u(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(836509870, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                    }
                    int i1114 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i1114 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$9
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2780b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2780b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1114 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$10
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2769b(Composer composer2, int i1115) {
                            AnimatedVisibilityKt.m2755h(rowScope, mutableTransitionState, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2769b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            str2 = str;
            if ((i4 & 32) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i12 = 524288;
                }
                i5 |= i12;
            }
            if ((599185 & i5) == 599184) {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2861i(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2873u(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(836509870, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                }
                int i1115 = i5 >> 3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i1115 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$9
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2780b(boolean z2) {
                        return Boolean.valueOf(z2);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2780b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1115 & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                enterTransition3 = enterTransitionM2935c;
                str4 = str3;
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2861i(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2873u(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(836509870, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                }
                int i1116 = i5 >> 3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i1116 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$9
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2780b(boolean z2) {
                        return Boolean.valueOf(z2);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2780b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1116 & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                enterTransition3 = enterTransitionM2935c;
                str4 = str3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$10
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m2769b(Composer composer2, int i1117) {
                        AnimatedVisibilityKt.m2755h(rowScope, mutableTransitionState, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m2769b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        enterTransition2 = enterTransition;
        i8 = i4 & 8;
        if (i8 != 0) {
            if ((i3 & 24576) == 0) {
                exitTransition2 = exitTransition;
                if (composerMo14944y.mo14935p(exitTransition2)) {
                    i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i9 = Segment.SIZE;
                }
                i5 |= i9;
            }
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((196608 & i3) == 0) {
                    str2 = str;
                    if (composerMo14944y.mo14935p(str2)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i5 |= i12;
                }
                if ((599185 & i5) == 599184) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2861i(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2873u(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(836509870, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                    }
                    int i1117 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i1117 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$9
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2780b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2780b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1117 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2861i(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2873u(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(836509870, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                    }
                    int i1118 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i1118 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$9
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2780b(boolean z2) {
                            return Boolean.valueOf(z2);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2780b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1118 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$10
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2769b(Composer composer2, int i1119) {
                            AnimatedVisibilityKt.m2755h(rowScope, mutableTransitionState, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2769b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            str2 = str;
            if ((i4 & 32) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i12 = 524288;
                }
                i5 |= i12;
            }
            if ((599185 & i5) == 599184) {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2861i(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2873u(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(836509870, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                }
                int i1119 = i5 >> 3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i1119 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$9
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2780b(boolean z2) {
                        return Boolean.valueOf(z2);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2780b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1119 & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                enterTransition3 = enterTransitionM2935c;
                str4 = str3;
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2861i(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2873u(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(836509870, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                }
                int i11110 = i5 >> 3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i11110 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$9
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2780b(boolean z2) {
                        return Boolean.valueOf(z2);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2780b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i11110 & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                enterTransition3 = enterTransitionM2935c;
                str4 = str3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$10
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m2769b(Composer composer2, int i11111) {
                        AnimatedVisibilityKt.m2755h(rowScope, mutableTransitionState, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m2769b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        exitTransition2 = exitTransition;
        i10 = i4 & 16;
        if (i10 != 0) {
            if ((196608 & i3) == 0) {
                str2 = str;
                if (composerMo14944y.mo14935p(str2)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i5 |= i11;
            }
            if ((i4 & 32) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i12 = 524288;
                }
                i5 |= i12;
            }
            if ((599185 & i5) == 599184) {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2861i(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2873u(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(836509870, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                }
                int i11111 = i5 >> 3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i11111 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$9
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2780b(boolean z2) {
                        return Boolean.valueOf(z2);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2780b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i11111 & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                enterTransition3 = enterTransitionM2935c;
                str4 = str3;
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2861i(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2873u(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(836509870, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
                }
                int i11112 = i5 >> 3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i11112 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$9
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2780b(boolean z2) {
                        return Boolean.valueOf(z2);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2780b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i11112 & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                enterTransition3 = enterTransitionM2935c;
                str4 = str3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$10
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m2769b(Composer composer2, int i11113) {
                        AnimatedVisibilityKt.m2755h(rowScope, mutableTransitionState, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m2769b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 196608;
        str2 = str;
        if ((i4 & 32) != 0) {
            i5 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i12 = 524288;
            }
            i5 |= i12;
        }
        if ((599185 & i5) == 599184) {
            if (i13 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                enterTransitionM2935c = EnterExitTransitionKt.m2861i(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
            } else {
                enterTransitionM2935c = enterTransition2;
            }
            if (i8 != 0) {
                exitTransitionM2939c = EnterExitTransitionKt.m2873u(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
            } else {
                exitTransitionM2939c = exitTransition2;
            }
            if (i10 != 0) {
                str3 = "AnimatedVisibility";
            } else {
                str3 = str2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(836509870, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
            }
            int i11113 = i5 >> 3;
            m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i11113 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$9
                /* JADX INFO: renamed from: b */
                public final Boolean m2780b(boolean z2) {
                    return Boolean.valueOf(z2);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return m2780b(((Boolean) obj).booleanValue());
                }
            }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i11113 & 458752));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
            enterTransition3 = enterTransitionM2935c;
            str4 = str3;
        } else {
            if (i13 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                enterTransitionM2935c = EnterExitTransitionKt.m2861i(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.0f, 3, null));
            } else {
                enterTransitionM2935c = enterTransition2;
            }
            if (i8 != 0) {
                exitTransitionM2939c = EnterExitTransitionKt.m2873u(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
            } else {
                exitTransitionM2939c = exitTransition2;
            }
            if (i10 != 0) {
                str3 = "AnimatedVisibility";
            } else {
                str3 = str2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(836509870, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:459)");
            }
            int i11114 = i5 >> 3;
            m2758k(androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, str3, composerMo14944y, MutableTransitionState.f5030d | (i11114 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$9
                /* JADX INFO: renamed from: b */
                public final Boolean m2780b(boolean z2) {
                    return Boolean.valueOf(z2);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return m2780b(((Boolean) obj).booleanValue());
                }
            }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i11114 & 458752));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
            enterTransition3 = enterTransitionM2935c;
            str4 = str3;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$10
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m2769b(Composer composer2, int i11115) {
                    AnimatedVisibilityKt.m2755h(rowScope, mutableTransitionState, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m2769b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:82:0x010c  */
    /* JADX WARN: Code duplicated, block: B:84:0x010f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0112  */
    /* JADX WARN: Code duplicated, block: B:88:0x0119  */
    /* JADX WARN: Code duplicated, block: B:91:0x0154  */
    /* JADX WARN: Code duplicated, block: B:95:0x0160  */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: i */
    public static final void m2756i(final RowScope rowScope, final boolean z2, Modifier modifier, EnterTransition enterTransition, ExitTransition exitTransition, String str, final Function3 function3, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        EnterTransition enterTransition2;
        int i7;
        int i8;
        ExitTransition exitTransition2;
        int i9;
        int i10;
        String str2;
        int i11;
        int i12;
        Modifier modifier3;
        EnterTransition enterTransitionM2935c;
        final ExitTransition exitTransitionM2939c;
        String str3;
        final Modifier modifier4;
        final EnterTransition enterTransition3;
        final String str4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-1741346906);
        if ((i4 & 1) != 0) {
            i5 = i3 | 48;
        } else if ((i3 & 48) == 0) {
            i5 = (composerMo14944y.mo14938s(z2) ? 32 : 16) | i3;
        } else {
            i5 = i3;
        }
        int i13 = i4 & 2;
        if (i13 == 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 256 : 128;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    enterTransition2 = enterTransition;
                    if (composerMo14944y.mo14935p(enterTransition2)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 8;
                if (i8 != 0) {
                    if ((i3 & 24576) == 0) {
                        exitTransition2 = exitTransition;
                        if (composerMo14944y.mo14935p(exitTransition2)) {
                            i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i9 = Segment.SIZE;
                        }
                        i5 |= i9;
                    }
                    i10 = i4 & 16;
                    if (i10 != 0) {
                        if ((196608 & i3) == 0) {
                            str2 = str;
                            if (composerMo14944y.mo14935p(str2)) {
                                i11 = 131072;
                            } else {
                                i11 = 65536;
                            }
                            i5 |= i11;
                        }
                        if ((i4 & 32) != 0) {
                            i5 |= 1572864;
                        } else if ((i3 & 1572864) == 0) {
                            if (composerMo14944y.mo14911N(function3)) {
                                i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i12 = 524288;
                            }
                            i5 |= i12;
                        }
                        if ((599185 & i5) == 599184 || !composerMo14944y.mo14921b()) {
                            if (i13 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2861i(null, null, false, null, 15, null));
                            } else {
                                enterTransitionM2935c = enterTransition2;
                            }
                            if (i8 != 0) {
                                exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2873u(null, null, false, null, 15, null));
                            } else {
                                exitTransitionM2939c = exitTransition2;
                            }
                            if (i10 != 0) {
                                str3 = "AnimatedVisibility";
                            } else {
                                str3 = str2;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1741346906, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                            }
                            int i14 = i5 >> 3;
                            m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i14 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$3
                                /* JADX INFO: renamed from: b */
                                public final Boolean m2774b(boolean z3) {
                                    return Boolean.valueOf(z3);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    return m2774b(((Boolean) obj).booleanValue());
                                }
                            }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i14 & 458752));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier4 = modifier3;
                            enterTransition3 = enterTransitionM2935c;
                            str4 = str3;
                        } else {
                            composerMo14944y.mo14930k();
                            modifier4 = modifier2;
                            enterTransition3 = enterTransition2;
                            exitTransitionM2939c = exitTransition2;
                            str4 = str2;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$4
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m2775b(Composer composer2, int i15) {
                                    AnimatedVisibilityKt.m2756i(rowScope, z2, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m2775b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= 196608;
                    str2 = str;
                    if ((i4 & 32) != 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i12 = 524288;
                        }
                        i5 |= i12;
                    }
                    if ((599185 & i5) == 599184) {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2861i(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2873u(null, null, false, null, 15, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1741346906, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                        }
                        int i15 = i5 >> 3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i15 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$3
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2774b(boolean z3) {
                                return Boolean.valueOf(z3);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2774b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i15 & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        enterTransition3 = enterTransitionM2935c;
                        str4 = str3;
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2861i(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2873u(null, null, false, null, 15, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1741346906, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                        }
                        int i16 = i5 >> 3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i16 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$3
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2774b(boolean z3) {
                                return Boolean.valueOf(z3);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2774b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i16 & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        enterTransition3 = enterTransitionM2935c;
                        str4 = str3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m2775b(Composer composer2, int i17) {
                                AnimatedVisibilityKt.m2756i(rowScope, z2, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m2775b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                exitTransition2 = exitTransition;
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((196608 & i3) == 0) {
                        str2 = str;
                        if (composerMo14944y.mo14935p(str2)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i5 |= i11;
                    }
                    if ((i4 & 32) != 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i12 = 524288;
                        }
                        i5 |= i12;
                    }
                    if ((599185 & i5) == 599184) {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2861i(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2873u(null, null, false, null, 15, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1741346906, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                        }
                        int i17 = i5 >> 3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i17 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$3
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2774b(boolean z3) {
                                return Boolean.valueOf(z3);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2774b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i17 & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        enterTransition3 = enterTransitionM2935c;
                        str4 = str3;
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2861i(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2873u(null, null, false, null, 15, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1741346906, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                        }
                        int i18 = i5 >> 3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i18 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$3
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2774b(boolean z3) {
                                return Boolean.valueOf(z3);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2774b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i18 & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        enterTransition3 = enterTransitionM2935c;
                        str4 = str3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m2775b(Composer composer2, int i19) {
                                AnimatedVisibilityKt.m2756i(rowScope, z2, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m2775b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                str2 = str;
                if ((i4 & 32) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i5 |= i12;
                }
                if ((599185 & i5) == 599184) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2861i(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2873u(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1741346906, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                    }
                    int i19 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i19 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$3
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2774b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2774b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i19 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2861i(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2873u(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1741346906, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                    }
                    int i110 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i110 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$3
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2774b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2774b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i110 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2775b(Composer composer2, int i111) {
                            AnimatedVisibilityKt.m2756i(rowScope, z2, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2775b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            enterTransition2 = enterTransition;
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    exitTransition2 = exitTransition;
                    if (composerMo14944y.mo14935p(exitTransition2)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((196608 & i3) == 0) {
                        str2 = str;
                        if (composerMo14944y.mo14935p(str2)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i5 |= i11;
                    }
                    if ((i4 & 32) != 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i12 = 524288;
                        }
                        i5 |= i12;
                    }
                    if ((599185 & i5) == 599184) {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2861i(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2873u(null, null, false, null, 15, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1741346906, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                        }
                        int i111 = i5 >> 3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i111 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$3
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2774b(boolean z3) {
                                return Boolean.valueOf(z3);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2774b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i111 & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        enterTransition3 = enterTransitionM2935c;
                        str4 = str3;
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2861i(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2873u(null, null, false, null, 15, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1741346906, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                        }
                        int i112 = i5 >> 3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i112 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$3
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2774b(boolean z3) {
                                return Boolean.valueOf(z3);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2774b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i112 & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        enterTransition3 = enterTransitionM2935c;
                        str4 = str3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m2775b(Composer composer2, int i113) {
                                AnimatedVisibilityKt.m2756i(rowScope, z2, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m2775b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                str2 = str;
                if ((i4 & 32) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i5 |= i12;
                }
                if ((599185 & i5) == 599184) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2861i(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2873u(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1741346906, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                    }
                    int i113 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i113 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$3
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2774b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2774b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i113 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2861i(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2873u(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1741346906, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                    }
                    int i114 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i114 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$3
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2774b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2774b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i114 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2775b(Composer composer2, int i115) {
                            AnimatedVisibilityKt.m2756i(rowScope, z2, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2775b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            exitTransition2 = exitTransition;
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((196608 & i3) == 0) {
                    str2 = str;
                    if (composerMo14944y.mo14935p(str2)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i5 |= i12;
                }
                if ((599185 & i5) == 599184) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2861i(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2873u(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1741346906, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                    }
                    int i115 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i115 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$3
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2774b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2774b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i115 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2861i(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2873u(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1741346906, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                    }
                    int i116 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i116 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$3
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2774b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2774b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i116 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2775b(Composer composer2, int i117) {
                            AnimatedVisibilityKt.m2756i(rowScope, z2, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2775b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            str2 = str;
            if ((i4 & 32) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i12 = 524288;
                }
                i5 |= i12;
            }
            if ((599185 & i5) == 599184) {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2861i(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2873u(null, null, false, null, 15, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1741346906, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                }
                int i117 = i5 >> 3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i117 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$3
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2774b(boolean z3) {
                        return Boolean.valueOf(z3);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2774b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i117 & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                enterTransition3 = enterTransitionM2935c;
                str4 = str3;
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2861i(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2873u(null, null, false, null, 15, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1741346906, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                }
                int i118 = i5 >> 3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i118 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$3
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2774b(boolean z3) {
                        return Boolean.valueOf(z3);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2774b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i118 & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                enterTransition3 = enterTransitionM2935c;
                str4 = str3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m2775b(Composer composer2, int i119) {
                        AnimatedVisibilityKt.m2756i(rowScope, z2, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m2775b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        modifier2 = modifier;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                enterTransition2 = enterTransition;
                if (composerMo14944y.mo14935p(enterTransition2)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    exitTransition2 = exitTransition;
                    if (composerMo14944y.mo14935p(exitTransition2)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((196608 & i3) == 0) {
                        str2 = str;
                        if (composerMo14944y.mo14935p(str2)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i5 |= i11;
                    }
                    if ((i4 & 32) != 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i12 = 524288;
                        }
                        i5 |= i12;
                    }
                    if ((599185 & i5) == 599184) {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2861i(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2873u(null, null, false, null, 15, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1741346906, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                        }
                        int i119 = i5 >> 3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i119 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$3
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2774b(boolean z3) {
                                return Boolean.valueOf(z3);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2774b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i119 & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        enterTransition3 = enterTransitionM2935c;
                        str4 = str3;
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2861i(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2873u(null, null, false, null, 15, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1741346906, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                        }
                        int i1110 = i5 >> 3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i1110 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$3
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2774b(boolean z3) {
                                return Boolean.valueOf(z3);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2774b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1110 & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        enterTransition3 = enterTransitionM2935c;
                        str4 = str3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m2775b(Composer composer2, int i1111) {
                                AnimatedVisibilityKt.m2756i(rowScope, z2, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m2775b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                str2 = str;
                if ((i4 & 32) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i5 |= i12;
                }
                if ((599185 & i5) == 599184) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2861i(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2873u(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1741346906, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                    }
                    int i1111 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i1111 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$3
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2774b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2774b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1111 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2861i(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2873u(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1741346906, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                    }
                    int i1112 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i1112 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$3
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2774b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2774b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1112 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2775b(Composer composer2, int i1113) {
                            AnimatedVisibilityKt.m2756i(rowScope, z2, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2775b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            exitTransition2 = exitTransition;
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((196608 & i3) == 0) {
                    str2 = str;
                    if (composerMo14944y.mo14935p(str2)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i5 |= i12;
                }
                if ((599185 & i5) == 599184) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2861i(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2873u(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1741346906, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                    }
                    int i1113 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i1113 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$3
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2774b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2774b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1113 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2861i(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2873u(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1741346906, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                    }
                    int i1114 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i1114 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$3
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2774b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2774b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1114 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2775b(Composer composer2, int i1115) {
                            AnimatedVisibilityKt.m2756i(rowScope, z2, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2775b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            str2 = str;
            if ((i4 & 32) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i12 = 524288;
                }
                i5 |= i12;
            }
            if ((599185 & i5) == 599184) {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2861i(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2873u(null, null, false, null, 15, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1741346906, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                }
                int i1115 = i5 >> 3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i1115 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$3
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2774b(boolean z3) {
                        return Boolean.valueOf(z3);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2774b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1115 & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                enterTransition3 = enterTransitionM2935c;
                str4 = str3;
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2861i(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2873u(null, null, false, null, 15, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1741346906, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                }
                int i1116 = i5 >> 3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i1116 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$3
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2774b(boolean z3) {
                        return Boolean.valueOf(z3);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2774b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1116 & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                enterTransition3 = enterTransitionM2935c;
                str4 = str3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m2775b(Composer composer2, int i1117) {
                        AnimatedVisibilityKt.m2756i(rowScope, z2, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m2775b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        enterTransition2 = enterTransition;
        i8 = i4 & 8;
        if (i8 != 0) {
            if ((i3 & 24576) == 0) {
                exitTransition2 = exitTransition;
                if (composerMo14944y.mo14935p(exitTransition2)) {
                    i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i9 = Segment.SIZE;
                }
                i5 |= i9;
            }
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((196608 & i3) == 0) {
                    str2 = str;
                    if (composerMo14944y.mo14935p(str2)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i5 |= i12;
                }
                if ((599185 & i5) == 599184) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2861i(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2873u(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1741346906, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                    }
                    int i1117 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i1117 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$3
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2774b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2774b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1117 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2861i(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2873u(null, null, false, null, 15, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1741346906, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                    }
                    int i1118 = i5 >> 3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i1118 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$3
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2774b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2774b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1118 & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    enterTransition3 = enterTransitionM2935c;
                    str4 = str3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2775b(Composer composer2, int i1119) {
                            AnimatedVisibilityKt.m2756i(rowScope, z2, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2775b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            str2 = str;
            if ((i4 & 32) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i12 = 524288;
                }
                i5 |= i12;
            }
            if ((599185 & i5) == 599184) {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2861i(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2873u(null, null, false, null, 15, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1741346906, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                }
                int i1119 = i5 >> 3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i1119 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$3
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2774b(boolean z3) {
                        return Boolean.valueOf(z3);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2774b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i1119 & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                enterTransition3 = enterTransitionM2935c;
                str4 = str3;
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2861i(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2873u(null, null, false, null, 15, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1741346906, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                }
                int i11110 = i5 >> 3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i11110 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$3
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2774b(boolean z3) {
                        return Boolean.valueOf(z3);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2774b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i11110 & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                enterTransition3 = enterTransitionM2935c;
                str4 = str3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m2775b(Composer composer2, int i11111) {
                        AnimatedVisibilityKt.m2756i(rowScope, z2, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m2775b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        exitTransition2 = exitTransition;
        i10 = i4 & 16;
        if (i10 != 0) {
            if ((196608 & i3) == 0) {
                str2 = str;
                if (composerMo14944y.mo14935p(str2)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i5 |= i11;
            }
            if ((i4 & 32) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i12 = 524288;
                }
                i5 |= i12;
            }
            if ((599185 & i5) == 599184) {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2861i(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2873u(null, null, false, null, 15, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1741346906, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                }
                int i11111 = i5 >> 3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i11111 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$3
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2774b(boolean z3) {
                        return Boolean.valueOf(z3);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2774b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i11111 & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                enterTransition3 = enterTransitionM2935c;
                str4 = str3;
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2861i(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2873u(null, null, false, null, 15, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1741346906, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
                }
                int i11112 = i5 >> 3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i11112 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$3
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2774b(boolean z3) {
                        return Boolean.valueOf(z3);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2774b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i11112 & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                enterTransition3 = enterTransitionM2935c;
                str4 = str3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m2775b(Composer composer2, int i11113) {
                        AnimatedVisibilityKt.m2756i(rowScope, z2, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m2775b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 196608;
        str2 = str;
        if ((i4 & 32) != 0) {
            i5 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i12 = 524288;
            }
            i5 |= i12;
        }
        if ((599185 & i5) == 599184) {
            if (i13 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2861i(null, null, false, null, 15, null));
            } else {
                enterTransitionM2935c = enterTransition2;
            }
            if (i8 != 0) {
                exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2873u(null, null, false, null, 15, null));
            } else {
                exitTransitionM2939c = exitTransition2;
            }
            if (i10 != 0) {
                str3 = "AnimatedVisibility";
            } else {
                str3 = str2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1741346906, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
            }
            int i11113 = i5 >> 3;
            m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i11113 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$3
                /* JADX INFO: renamed from: b */
                public final Boolean m2774b(boolean z3) {
                    return Boolean.valueOf(z3);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return m2774b(((Boolean) obj).booleanValue());
                }
            }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i11113 & 458752));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
            enterTransition3 = enterTransitionM2935c;
            str4 = str3;
        } else {
            if (i13 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2861i(null, null, false, null, 15, null));
            } else {
                enterTransitionM2935c = enterTransition2;
            }
            if (i8 != 0) {
                exitTransitionM2939c = EnterExitTransitionKt.m2869q(null, 0.0f, 3, null).m2939c(EnterExitTransitionKt.m2873u(null, null, false, null, 15, null));
            } else {
                exitTransitionM2939c = exitTransition2;
            }
            if (i10 != 0) {
                str3 = "AnimatedVisibility";
            } else {
                str3 = str2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1741346906, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:206)");
            }
            int i11114 = i5 >> 3;
            m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i11114 & 14) | ((i5 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$3
                /* JADX INFO: renamed from: b */
                public final Boolean m2774b(boolean z3) {
                    return Boolean.valueOf(z3);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return m2774b(((Boolean) obj).booleanValue());
                }
            }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i11114 & 458752));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
            enterTransition3 = enterTransitionM2935c;
            str4 = str3;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m2775b(Composer composer2, int i11115) {
                    AnimatedVisibilityKt.m2756i(rowScope, z2, modifier4, enterTransition3, exitTransitionM2939c, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m2775b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:60:0x009f  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:82:0x0109  */
    /* JADX WARN: Code duplicated, block: B:84:0x010c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0110  */
    /* JADX WARN: Code duplicated, block: B:88:0x0117  */
    /* JADX WARN: Code duplicated, block: B:91:0x0152  */
    /* JADX WARN: Code duplicated, block: B:95:0x015e  */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: j */
    public static final void m2757j(final boolean z2, Modifier modifier, EnterTransition enterTransition, ExitTransition exitTransition, String str, final Function3 function3, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        EnterTransition enterTransition2;
        int i7;
        int i8;
        ExitTransition exitTransition2;
        int i9;
        int i10;
        String str2;
        int i11;
        int i12;
        Modifier modifier3;
        EnterTransition enterTransitionM2935c;
        ExitTransition exitTransitionM2939c;
        String str3;
        final String str4;
        final EnterTransition enterTransition3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(2088733774);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14938s(z2) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i13 = i4 & 2;
        if (i13 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 384) == 0) {
                    enterTransition2 = enterTransition;
                    if (composerMo14944y.mo14935p(enterTransition2)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 8;
                if (i8 != 0) {
                    if ((i3 & 3072) == 0) {
                        exitTransition2 = exitTransition;
                        if (composerMo14944y.mo14935p(exitTransition2)) {
                            i9 = C13781a.f101803n;
                        } else {
                            i9 = 1024;
                        }
                        i5 |= i9;
                    }
                    i10 = i4 & 16;
                    if (i10 != 0) {
                        if ((i3 & 24576) == 0) {
                            str2 = str;
                            if (composerMo14944y.mo14935p(str2)) {
                                i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                            } else {
                                i11 = Segment.SIZE;
                            }
                            i5 |= i11;
                        }
                        if ((i4 & 32) != 0) {
                            i5 |= 196608;
                        } else if ((i3 & 196608) == 0) {
                            if (composerMo14944y.mo14911N(function3)) {
                                i12 = 131072;
                            } else {
                                i12 = 65536;
                            }
                            i5 |= i12;
                        }
                        if ((74899 & i5) == 74898 || !composerMo14944y.mo14921b()) {
                            if (i13 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                            } else {
                                enterTransitionM2935c = enterTransition2;
                            }
                            if (i8 != 0) {
                                exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                            } else {
                                exitTransitionM2939c = exitTransition2;
                            }
                            if (i10 != 0) {
                                str3 = "AnimatedVisibility";
                            } else {
                                str3 = str2;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2088733774, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                            }
                            int i14 = i5 << 3;
                            int i15 = (i14 & 57344) | (i14 & 896) | 48 | (i14 & 7168) | (i5 & 458752);
                            String str5 = str3;
                            m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                                /* JADX INFO: renamed from: b */
                                public final Boolean m2768b(boolean z3) {
                                    return Boolean.valueOf(z3);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    return m2768b(((Boolean) obj).booleanValue());
                                }
                            }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i15);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            exitTransition2 = exitTransitionM2939c;
                            str4 = str5;
                            enterTransition3 = enterTransitionM2935c;
                        } else {
                            composerMo14944y.mo14930k();
                            modifier3 = modifier2;
                            enterTransition3 = enterTransition2;
                            str4 = str2;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier4 = modifier3;
                            final ExitTransition exitTransition3 = exitTransition2;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m2773b(Composer composer2, int i16) {
                                    AnimatedVisibilityKt.m2757j(z2, modifier4, enterTransition3, exitTransition3, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m2773b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= 24576;
                    str2 = str;
                    if ((i4 & 32) != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i5 |= i12;
                    }
                    if ((74899 & i5) == 74898) {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2088733774, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                        }
                        int i16 = i5 << 3;
                        int i17 = (i16 & 57344) | (i16 & 896) | 48 | (i16 & 7168) | (i5 & 458752);
                        String str6 = str3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2768b(boolean z3) {
                                return Boolean.valueOf(z3);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2768b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i17);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        exitTransition2 = exitTransitionM2939c;
                        str4 = str6;
                        enterTransition3 = enterTransitionM2935c;
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2088733774, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                        }
                        int i18 = i5 << 3;
                        int i19 = (i18 & 57344) | (i18 & 896) | 48 | (i18 & 7168) | (i5 & 458752);
                        String str7 = str3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2768b(boolean z3) {
                                return Boolean.valueOf(z3);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2768b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i19);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        exitTransition2 = exitTransitionM2939c;
                        str4 = str7;
                        enterTransition3 = enterTransitionM2935c;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier5 = modifier3;
                        final ExitTransition exitTransition4 = exitTransition2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m2773b(Composer composer2, int i110) {
                                AnimatedVisibilityKt.m2757j(z2, modifier5, enterTransition3, exitTransition4, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m2773b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 3072;
                exitTransition2 = exitTransition;
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        str2 = str;
                        if (composerMo14944y.mo14935p(str2)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    if ((i4 & 32) != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i5 |= i12;
                    }
                    if ((74899 & i5) == 74898) {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2088733774, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                        }
                        int i110 = i5 << 3;
                        int i111 = (i110 & 57344) | (i110 & 896) | 48 | (i110 & 7168) | (i5 & 458752);
                        String str8 = str3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2768b(boolean z3) {
                                return Boolean.valueOf(z3);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2768b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i111);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        exitTransition2 = exitTransitionM2939c;
                        str4 = str8;
                        enterTransition3 = enterTransitionM2935c;
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2088733774, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                        }
                        int i112 = i5 << 3;
                        int i113 = (i112 & 57344) | (i112 & 896) | 48 | (i112 & 7168) | (i5 & 458752);
                        String str9 = str3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2768b(boolean z3) {
                                return Boolean.valueOf(z3);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2768b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i113);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        exitTransition2 = exitTransitionM2939c;
                        str4 = str9;
                        enterTransition3 = enterTransitionM2935c;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier6 = modifier3;
                        final ExitTransition exitTransition5 = exitTransition2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m2773b(Composer composer2, int i114) {
                                AnimatedVisibilityKt.m2757j(z2, modifier6, enterTransition3, exitTransition5, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m2773b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                str2 = str;
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                if ((74899 & i5) == 74898) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2088733774, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                    }
                    int i114 = i5 << 3;
                    int i115 = (i114 & 57344) | (i114 & 896) | 48 | (i114 & 7168) | (i5 & 458752);
                    String str10 = str3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2768b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2768b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i115);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    exitTransition2 = exitTransitionM2939c;
                    str4 = str10;
                    enterTransition3 = enterTransitionM2935c;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2088733774, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                    }
                    int i116 = i5 << 3;
                    int i117 = (i116 & 57344) | (i116 & 896) | 48 | (i116 & 7168) | (i5 & 458752);
                    String str11 = str3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2768b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2768b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i117);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    exitTransition2 = exitTransitionM2939c;
                    str4 = str11;
                    enterTransition3 = enterTransitionM2935c;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier7 = modifier3;
                    final ExitTransition exitTransition6 = exitTransition2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2773b(Composer composer2, int i118) {
                            AnimatedVisibilityKt.m2757j(z2, modifier7, enterTransition3, exitTransition6, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2773b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            enterTransition2 = enterTransition;
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    exitTransition2 = exitTransition;
                    if (composerMo14944y.mo14935p(exitTransition2)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        str2 = str;
                        if (composerMo14944y.mo14935p(str2)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    if ((i4 & 32) != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i5 |= i12;
                    }
                    if ((74899 & i5) == 74898) {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2088733774, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                        }
                        int i118 = i5 << 3;
                        int i119 = (i118 & 57344) | (i118 & 896) | 48 | (i118 & 7168) | (i5 & 458752);
                        String str12 = str3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2768b(boolean z3) {
                                return Boolean.valueOf(z3);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2768b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i119);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        exitTransition2 = exitTransitionM2939c;
                        str4 = str12;
                        enterTransition3 = enterTransitionM2935c;
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2088733774, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                        }
                        int i1110 = i5 << 3;
                        int i1111 = (i1110 & 57344) | (i1110 & 896) | 48 | (i1110 & 7168) | (i5 & 458752);
                        String str13 = str3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2768b(boolean z3) {
                                return Boolean.valueOf(z3);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2768b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i1111);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        exitTransition2 = exitTransitionM2939c;
                        str4 = str13;
                        enterTransition3 = enterTransitionM2935c;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier8 = modifier3;
                        final ExitTransition exitTransition7 = exitTransition2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m2773b(Composer composer2, int i1112) {
                                AnimatedVisibilityKt.m2757j(z2, modifier8, enterTransition3, exitTransition7, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m2773b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                str2 = str;
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                if ((74899 & i5) == 74898) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2088733774, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                    }
                    int i1112 = i5 << 3;
                    int i1113 = (i1112 & 57344) | (i1112 & 896) | 48 | (i1112 & 7168) | (i5 & 458752);
                    String str14 = str3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2768b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2768b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i1113);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    exitTransition2 = exitTransitionM2939c;
                    str4 = str14;
                    enterTransition3 = enterTransitionM2935c;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2088733774, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                    }
                    int i1114 = i5 << 3;
                    int i1115 = (i1114 & 57344) | (i1114 & 896) | 48 | (i1114 & 7168) | (i5 & 458752);
                    String str15 = str3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2768b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2768b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i1115);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    exitTransition2 = exitTransitionM2939c;
                    str4 = str15;
                    enterTransition3 = enterTransitionM2935c;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier9 = modifier3;
                    final ExitTransition exitTransition8 = exitTransition2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2773b(Composer composer2, int i1116) {
                            AnimatedVisibilityKt.m2757j(z2, modifier9, enterTransition3, exitTransition8, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2773b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            exitTransition2 = exitTransition;
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    str2 = str;
                    if (composerMo14944y.mo14935p(str2)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                if ((74899 & i5) == 74898) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2088733774, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                    }
                    int i1116 = i5 << 3;
                    int i1117 = (i1116 & 57344) | (i1116 & 896) | 48 | (i1116 & 7168) | (i5 & 458752);
                    String str16 = str3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2768b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2768b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i1117);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    exitTransition2 = exitTransitionM2939c;
                    str4 = str16;
                    enterTransition3 = enterTransitionM2935c;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2088733774, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                    }
                    int i1118 = i5 << 3;
                    int i1119 = (i1118 & 57344) | (i1118 & 896) | 48 | (i1118 & 7168) | (i5 & 458752);
                    String str17 = str3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2768b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2768b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i1119);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    exitTransition2 = exitTransitionM2939c;
                    str4 = str17;
                    enterTransition3 = enterTransitionM2935c;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier10 = modifier3;
                    final ExitTransition exitTransition9 = exitTransition2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2773b(Composer composer2, int i11110) {
                            AnimatedVisibilityKt.m2757j(z2, modifier10, enterTransition3, exitTransition9, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2773b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            str2 = str;
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i5 |= i12;
            }
            if ((74899 & i5) == 74898) {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(2088733774, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                }
                int i11110 = i5 << 3;
                int i11111 = (i11110 & 57344) | (i11110 & 896) | 48 | (i11110 & 7168) | (i5 & 458752);
                String str18 = str3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2768b(boolean z3) {
                        return Boolean.valueOf(z3);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2768b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i11111);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                exitTransition2 = exitTransitionM2939c;
                str4 = str18;
                enterTransition3 = enterTransitionM2935c;
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(2088733774, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                }
                int i11112 = i5 << 3;
                int i11113 = (i11112 & 57344) | (i11112 & 896) | 48 | (i11112 & 7168) | (i5 & 458752);
                String str19 = str3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2768b(boolean z3) {
                        return Boolean.valueOf(z3);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2768b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i11113);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                exitTransition2 = exitTransitionM2939c;
                str4 = str19;
                enterTransition3 = enterTransitionM2935c;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier11 = modifier3;
                final ExitTransition exitTransition10 = exitTransition2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m2773b(Composer composer2, int i11114) {
                        AnimatedVisibilityKt.m2757j(z2, modifier11, enterTransition3, exitTransition10, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m2773b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i3 & 384) == 0) {
                enterTransition2 = enterTransition;
                if (composerMo14944y.mo14935p(enterTransition2)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    exitTransition2 = exitTransition;
                    if (composerMo14944y.mo14935p(exitTransition2)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        str2 = str;
                        if (composerMo14944y.mo14935p(str2)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i5 |= i11;
                    }
                    if ((i4 & 32) != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i5 |= i12;
                    }
                    if ((74899 & i5) == 74898) {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2088733774, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                        }
                        int i11114 = i5 << 3;
                        int i11115 = (i11114 & 57344) | (i11114 & 896) | 48 | (i11114 & 7168) | (i5 & 458752);
                        String str110 = str3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2768b(boolean z3) {
                                return Boolean.valueOf(z3);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2768b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i11115);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        exitTransition2 = exitTransitionM2939c;
                        str4 = str110;
                        enterTransition3 = enterTransitionM2935c;
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                        } else {
                            enterTransitionM2935c = enterTransition2;
                        }
                        if (i8 != 0) {
                            exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                        } else {
                            exitTransitionM2939c = exitTransition2;
                        }
                        if (i10 != 0) {
                            str3 = "AnimatedVisibility";
                        } else {
                            str3 = str2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2088733774, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                        }
                        int i11116 = i5 << 3;
                        int i11117 = (i11116 & 57344) | (i11116 & 896) | 48 | (i11116 & 7168) | (i5 & 458752);
                        String str111 = str3;
                        m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                            /* JADX INFO: renamed from: b */
                            public final Boolean m2768b(boolean z3) {
                                return Boolean.valueOf(z3);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m2768b(((Boolean) obj).booleanValue());
                            }
                        }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i11117);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        exitTransition2 = exitTransitionM2939c;
                        str4 = str111;
                        enterTransition3 = enterTransitionM2935c;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier12 = modifier3;
                        final ExitTransition exitTransition11 = exitTransition2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m2773b(Composer composer2, int i11118) {
                                AnimatedVisibilityKt.m2757j(z2, modifier12, enterTransition3, exitTransition11, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m2773b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                str2 = str;
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                if ((74899 & i5) == 74898) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2088733774, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                    }
                    int i11118 = i5 << 3;
                    int i11119 = (i11118 & 57344) | (i11118 & 896) | 48 | (i11118 & 7168) | (i5 & 458752);
                    String str112 = str3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2768b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2768b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i11119);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    exitTransition2 = exitTransitionM2939c;
                    str4 = str112;
                    enterTransition3 = enterTransitionM2935c;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2088733774, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                    }
                    int i111110 = i5 << 3;
                    int i111111 = (i111110 & 57344) | (i111110 & 896) | 48 | (i111110 & 7168) | (i5 & 458752);
                    String str113 = str3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2768b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2768b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i111111);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    exitTransition2 = exitTransitionM2939c;
                    str4 = str113;
                    enterTransition3 = enterTransitionM2935c;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier13 = modifier3;
                    final ExitTransition exitTransition12 = exitTransition2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2773b(Composer composer2, int i111112) {
                            AnimatedVisibilityKt.m2757j(z2, modifier13, enterTransition3, exitTransition12, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2773b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            exitTransition2 = exitTransition;
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    str2 = str;
                    if (composerMo14944y.mo14935p(str2)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                if ((74899 & i5) == 74898) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2088733774, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                    }
                    int i111112 = i5 << 3;
                    int i111113 = (i111112 & 57344) | (i111112 & 896) | 48 | (i111112 & 7168) | (i5 & 458752);
                    String str114 = str3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2768b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2768b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i111113);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    exitTransition2 = exitTransitionM2939c;
                    str4 = str114;
                    enterTransition3 = enterTransitionM2935c;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2088733774, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                    }
                    int i111114 = i5 << 3;
                    int i111115 = (i111114 & 57344) | (i111114 & 896) | 48 | (i111114 & 7168) | (i5 & 458752);
                    String str115 = str3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2768b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2768b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i111115);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    exitTransition2 = exitTransitionM2939c;
                    str4 = str115;
                    enterTransition3 = enterTransitionM2935c;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier14 = modifier3;
                    final ExitTransition exitTransition13 = exitTransition2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2773b(Composer composer2, int i111116) {
                            AnimatedVisibilityKt.m2757j(z2, modifier14, enterTransition3, exitTransition13, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2773b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            str2 = str;
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i5 |= i12;
            }
            if ((74899 & i5) == 74898) {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(2088733774, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                }
                int i111116 = i5 << 3;
                int i111117 = (i111116 & 57344) | (i111116 & 896) | 48 | (i111116 & 7168) | (i5 & 458752);
                String str116 = str3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2768b(boolean z3) {
                        return Boolean.valueOf(z3);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2768b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i111117);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                exitTransition2 = exitTransitionM2939c;
                str4 = str116;
                enterTransition3 = enterTransitionM2935c;
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(2088733774, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                }
                int i111118 = i5 << 3;
                int i111119 = (i111118 & 57344) | (i111118 & 896) | 48 | (i111118 & 7168) | (i5 & 458752);
                String str117 = str3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2768b(boolean z3) {
                        return Boolean.valueOf(z3);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2768b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i111119);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                exitTransition2 = exitTransitionM2939c;
                str4 = str117;
                enterTransition3 = enterTransitionM2935c;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier15 = modifier3;
                final ExitTransition exitTransition14 = exitTransition2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m2773b(Composer composer2, int i1111110) {
                        AnimatedVisibilityKt.m2757j(z2, modifier15, enterTransition3, exitTransition14, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m2773b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        enterTransition2 = enterTransition;
        i8 = i4 & 8;
        if (i8 != 0) {
            if ((i3 & 3072) == 0) {
                exitTransition2 = exitTransition;
                if (composerMo14944y.mo14935p(exitTransition2)) {
                    i9 = C13781a.f101803n;
                } else {
                    i9 = 1024;
                }
                i5 |= i9;
            }
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    str2 = str;
                    if (composerMo14944y.mo14935p(str2)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i5 |= i11;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                if ((74899 & i5) == 74898) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2088733774, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                    }
                    int i1111110 = i5 << 3;
                    int i1111111 = (i1111110 & 57344) | (i1111110 & 896) | 48 | (i1111110 & 7168) | (i5 & 458752);
                    String str118 = str3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2768b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2768b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i1111111);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    exitTransition2 = exitTransitionM2939c;
                    str4 = str118;
                    enterTransition3 = enterTransitionM2935c;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                    } else {
                        enterTransitionM2935c = enterTransition2;
                    }
                    if (i8 != 0) {
                        exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                    } else {
                        exitTransitionM2939c = exitTransition2;
                    }
                    if (i10 != 0) {
                        str3 = "AnimatedVisibility";
                    } else {
                        str3 = str2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2088733774, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                    }
                    int i1111112 = i5 << 3;
                    int i1111113 = (i1111112 & 57344) | (i1111112 & 896) | 48 | (i1111112 & 7168) | (i5 & 458752);
                    String str119 = str3;
                    m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                        /* JADX INFO: renamed from: b */
                        public final Boolean m2768b(boolean z3) {
                            return Boolean.valueOf(z3);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m2768b(((Boolean) obj).booleanValue());
                        }
                    }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i1111113);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    exitTransition2 = exitTransitionM2939c;
                    str4 = str119;
                    enterTransition3 = enterTransitionM2935c;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier16 = modifier3;
                    final ExitTransition exitTransition15 = exitTransition2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m2773b(Composer composer2, int i1111114) {
                            AnimatedVisibilityKt.m2757j(z2, modifier16, enterTransition3, exitTransition15, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m2773b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            str2 = str;
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i5 |= i12;
            }
            if ((74899 & i5) == 74898) {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(2088733774, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                }
                int i1111114 = i5 << 3;
                int i1111115 = (i1111114 & 57344) | (i1111114 & 896) | 48 | (i1111114 & 7168) | (i5 & 458752);
                String str1110 = str3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2768b(boolean z3) {
                        return Boolean.valueOf(z3);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2768b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i1111115);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                exitTransition2 = exitTransitionM2939c;
                str4 = str1110;
                enterTransition3 = enterTransitionM2935c;
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(2088733774, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                }
                int i1111116 = i5 << 3;
                int i1111117 = (i1111116 & 57344) | (i1111116 & 896) | 48 | (i1111116 & 7168) | (i5 & 458752);
                String str1111 = str3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2768b(boolean z3) {
                        return Boolean.valueOf(z3);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2768b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i1111117);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                exitTransition2 = exitTransitionM2939c;
                str4 = str1111;
                enterTransition3 = enterTransitionM2935c;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier17 = modifier3;
                final ExitTransition exitTransition16 = exitTransition2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m2773b(Composer composer2, int i1111118) {
                        AnimatedVisibilityKt.m2757j(z2, modifier17, enterTransition3, exitTransition16, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m2773b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        exitTransition2 = exitTransition;
        i10 = i4 & 16;
        if (i10 != 0) {
            if ((i3 & 24576) == 0) {
                str2 = str;
                if (composerMo14944y.mo14935p(str2)) {
                    i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i11 = Segment.SIZE;
                }
                i5 |= i11;
            }
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i5 |= i12;
            }
            if ((74899 & i5) == 74898) {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(2088733774, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                }
                int i1111118 = i5 << 3;
                int i1111119 = (i1111118 & 57344) | (i1111118 & 896) | 48 | (i1111118 & 7168) | (i5 & 458752);
                String str1112 = str3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2768b(boolean z3) {
                        return Boolean.valueOf(z3);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2768b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i1111119);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                exitTransition2 = exitTransitionM2939c;
                str4 = str1112;
                enterTransition3 = enterTransitionM2935c;
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
                } else {
                    enterTransitionM2935c = enterTransition2;
                }
                if (i8 != 0) {
                    exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
                } else {
                    exitTransitionM2939c = exitTransition2;
                }
                if (i10 != 0) {
                    str3 = "AnimatedVisibility";
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(2088733774, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
                }
                int i11111110 = i5 << 3;
                int i11111111 = (i11111110 & 57344) | (i11111110 & 896) | 48 | (i11111110 & 7168) | (i5 & 458752);
                String str1113 = str3;
                m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                    /* JADX INFO: renamed from: b */
                    public final Boolean m2768b(boolean z3) {
                        return Boolean.valueOf(z3);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m2768b(((Boolean) obj).booleanValue());
                    }
                }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i11111111);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                exitTransition2 = exitTransitionM2939c;
                str4 = str1113;
                enterTransition3 = enterTransitionM2935c;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier18 = modifier3;
                final ExitTransition exitTransition17 = exitTransition2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m2773b(Composer composer2, int i11111112) {
                        AnimatedVisibilityKt.m2757j(z2, modifier18, enterTransition3, exitTransition17, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m2773b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        str2 = str;
        if ((i4 & 32) != 0) {
            i5 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i12 = 131072;
            } else {
                i12 = 65536;
            }
            i5 |= i12;
        }
        if ((74899 & i5) == 74898) {
            if (i13 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
            } else {
                enterTransitionM2935c = enterTransition2;
            }
            if (i8 != 0) {
                exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
            } else {
                exitTransitionM2939c = exitTransition2;
            }
            if (i10 != 0) {
                str3 = "AnimatedVisibility";
            } else {
                str3 = str2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(2088733774, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
            }
            int i11111112 = i5 << 3;
            int i11111113 = (i11111112 & 57344) | (i11111112 & 896) | 48 | (i11111112 & 7168) | (i5 & 458752);
            String str1114 = str3;
            m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                /* JADX INFO: renamed from: b */
                public final Boolean m2768b(boolean z3) {
                    return Boolean.valueOf(z3);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return m2768b(((Boolean) obj).booleanValue());
                }
            }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i11111113);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            exitTransition2 = exitTransitionM2939c;
            str4 = str1114;
            enterTransition3 = enterTransitionM2935c;
        } else {
            if (i13 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                enterTransitionM2935c = EnterExitTransitionKt.m2867o(null, 0.0f, 3, null).m2935c(EnterExitTransitionKt.m2863k(null, null, false, null, 15, null));
            } else {
                enterTransitionM2935c = enterTransition2;
            }
            if (i8 != 0) {
                exitTransitionM2939c = EnterExitTransitionKt.m2875w(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null));
            } else {
                exitTransitionM2939c = exitTransition2;
            }
            if (i10 != 0) {
                str3 = "AnimatedVisibility";
            } else {
                str3 = str2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(2088733774, i5, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:131)");
            }
            int i11111114 = i5 << 3;
            int i11111115 = (i11111114 & 57344) | (i11111114 & 896) | 48 | (i11111114 & 7168) | (i5 & 458752);
            String str1115 = str3;
            m2758k(androidx.compose.animation.core.TransitionKt.m3665h(Boolean.valueOf(z2), str3, composerMo14944y, (i5 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0), new Function1<Boolean, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$1
                /* JADX INFO: renamed from: b */
                public final Boolean m2768b(boolean z3) {
                    return Boolean.valueOf(z3);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return m2768b(((Boolean) obj).booleanValue());
                }
            }, modifier3, enterTransitionM2935c, exitTransitionM2939c, function3, composerMo14944y, i11111115);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            exitTransition2 = exitTransitionM2939c;
            str4 = str1115;
            enterTransition3 = enterTransitionM2935c;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier19 = modifier3;
            final ExitTransition exitTransition18 = exitTransition2;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibility$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m2773b(Composer composer2, int i11111116) {
                    AnimatedVisibilityKt.m2757j(z2, modifier19, enterTransition3, exitTransition18, str4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m2773b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: k */
    public static final void m2758k(final Transition transition, final Function1 function1, final Modifier modifier, final EnterTransition enterTransition, final ExitTransition exitTransition, final Function3 function3, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(429978603);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(transition) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14911N(function1) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14935p(modifier) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerMo14944y.mo14935p(enterTransition) ? C13781a.f101803n : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerMo14944y.mo14935p(exitTransition) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i3 & 196608) == 0) {
            i4 |= composerMo14944y.mo14911N(function3) ? 131072 : 65536;
        }
        if ((74899 & i4) == 74898 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(429978603, i4, -1, "androidx.compose.animation.AnimatedVisibilityImpl (AnimatedVisibility.kt:693)");
            }
            int i5 = i4 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
            int i6 = i4 & 14;
            boolean z2 = (i5 == 32) | (i6 == 4);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new Function3<MeasureScope, Measurable, Constraints, MeasureResult>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibilityImpl$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final MeasureResult m2781b(MeasureScope measureScope, Measurable measurable, long j3) {
                        final Placeable placeableMo19637f0 = measurable.mo19637f0(j3);
                        long jM23642a = (!measureScope.mo6277V0() || ((Boolean) function1.invoke(transition.m3612q())).booleanValue()) ? IntSizeKt.m23642a(placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight()) : IntSize.INSTANCE.m23641a();
                        return AbstractC1627e.m19872b(measureScope, IntSize.m23637g(jM23642a), IntSize.m23636f(jM23642a), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibilityImpl$1$1.1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m2782b(Placeable.PlacementScope placementScope) {
                                Placeable.PlacementScope.m19798i(placementScope, placeableMo19637f0, 0, 0, 0.0f, 4, null);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m2782b((Placeable.PlacementScope) obj);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return m2781b((MeasureScope) obj, (Measurable) obj2, ((Constraints) obj3).getValue());
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            m2748a(transition, function1, LayoutModifierKt.m19681a(modifier, (Function3) objMo14909L), enterTransition, exitTransition, new Function2<EnterExitState, EnterExitState, Boolean>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibilityImpl$2
                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(EnterExitState enterExitState, EnterExitState enterExitState2) {
                    return Boolean.valueOf(enterExitState == enterExitState2 && enterExitState2 == EnterExitState.PostExit);
                }
            }, null, function3, composerMo14944y, i5 | 196608 | i6 | (i4 & 7168) | (57344 & i4) | ((i4 << 6) & 29360128), 64);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibilityImpl$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m2784b(Composer composer2, int i7) {
                    AnimatedVisibilityKt.m2758k(transition, function1, modifier, enterTransition, exitTransition, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m2784b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final boolean m2761n(Transition transition) {
        Object objM3604i = transition.m3604i();
        EnterExitState enterExitState = EnterExitState.PostExit;
        return objM3604i == enterExitState && transition.m3612q() == enterExitState;
    }

    /* JADX INFO: renamed from: o */
    private static final EnterExitState m2762o(Transition transition, Function1 function1, Object obj, Composer composer, int i3) {
        EnterExitState enterExitState;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(361571134, i3, -1, "androidx.compose.animation.targetEnterExit (AnimatedVisibility.kt:855)");
        }
        composer.mo14913P(-902048200, transition);
        if (transition.m3615v()) {
            composer.mo14936q(2101296683);
            composer.mo14933n();
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                enterExitState = EnterExitState.Visible;
            } else {
                enterExitState = ((Boolean) function1.invoke(transition.m3604i())).booleanValue() ? EnterExitState.PostExit : EnterExitState.PreEnter;
            }
        } else {
            composer.mo14936q(2101530516);
            Object objMo14909L = composer.mo14909L();
            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, null, 2, null);
                composer.mo14902E(objMo14909L);
            }
            MutableState mutableState = (MutableState) objMo14909L;
            if (((Boolean) function1.invoke(transition.m3604i())).booleanValue()) {
                mutableState.setValue(Boolean.TRUE);
            }
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                enterExitState = EnterExitState.Visible;
            } else {
                enterExitState = ((Boolean) mutableState.getValue()).booleanValue() ? EnterExitState.PostExit : EnterExitState.PreEnter;
            }
            composer.mo14933n();
        }
        composer.mo14918U();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return enterExitState;
    }
}
