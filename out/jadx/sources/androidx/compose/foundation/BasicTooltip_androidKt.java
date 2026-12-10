package androidx.compose.foundation;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.res.StringResources_androidKt;
import androidx.compose.p005ui.semantics.LiveRegionMode;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.window.AndroidPopup_androidKt;
import androidx.compose.p005ui.window.PopupPositionProvider;
import androidx.compose.p005ui.window.PopupProperties;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\u001ac\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\u0011\u0010\r\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a<\u0010\u0010\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0011\u0010\r\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001aB\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0011\u0010\r\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a#\u0010\u0017\u001a\u00020\b*\u00020\b2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a3\u0010\u001b\u001a\u00020\b*\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m150671d2 = {"Landroidx/compose/ui/window/PopupPositionProvider;", "positionProvider", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "tooltip", "Landroidx/compose/foundation/BasicTooltipState;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "", "focusable", "enableUserInput", "content", "a", "(Landroidx/compose/ui/window/PopupPositionProvider;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/BasicTooltipState;Landroidx/compose/ui/Modifier;ZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "c", "(ZLandroidx/compose/foundation/BasicTooltipState;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Lkotlinx/coroutines/CoroutineScope;", "scope", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/window/PopupPositionProvider;Landroidx/compose/foundation/BasicTooltipState;Lkotlinx/coroutines/CoroutineScope;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "enabled", "g", "(Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/BasicTooltipState;)Landroidx/compose/ui/Modifier;", "", "label", "f", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;ZLandroidx/compose/foundation/BasicTooltipState;Lkotlinx/coroutines/CoroutineScope;)Landroidx/compose/ui/Modifier;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BasicTooltip_androidKt {
    /* JADX WARN: Code duplicated, block: B:100:0x014c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0158  */
    /* JADX WARN: Code duplicated, block: B:104:0x015c  */
    /* JADX WARN: Code duplicated, block: B:107:0x017b  */
    /* JADX WARN: Code duplicated, block: B:109:0x0189  */
    /* JADX WARN: Code duplicated, block: B:112:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:113:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:116:0x0202  */
    /* JADX WARN: Code duplicated, block: B:119:0x020a  */
    /* JADX WARN: Code duplicated, block: B:121:0x0210  */
    /* JADX WARN: Code duplicated, block: B:124:0x0227  */
    /* JADX WARN: Code duplicated, block: B:128:0x0234  */
    /* JADX WARN: Code duplicated, block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x0089  */
    /* JADX WARN: Code duplicated, block: B:52:0x0091  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:57:0x009d  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:64:0x00af  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:79:0x00da  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:94:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:97:0x0110  */
    /* JADX INFO: renamed from: a */
    public static final void m3877a(final PopupPositionProvider popupPositionProvider, final Function2 function2, final BasicTooltipState basicTooltipState, Modifier modifier, boolean z2, boolean z3, final Function2 function3, Composer composer, final int i3, final int i4) {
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
        Object objMo14909L;
        Composer.Companion companion;
        CoroutineScope coroutineScope;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        boolean z7;
        Object objMo14909L2;
        final Modifier modifier4;
        final boolean z8;
        final boolean z9;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-868234445);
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
            i5 |= composerMo14944y.mo14911N(function2) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14935p(basicTooltipState) ? 256 : 128;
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
                        if ((i3 & 1572864) == 0) {
                            if (composerMo14944y.mo14911N(function3)) {
                                i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i10 = 524288;
                            }
                            i5 |= i10;
                        }
                        if ((i5 & 599187) == 599186 || !composerMo14944y.mo14921b()) {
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
                                z5 = true;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-868234445, i5, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                            }
                            objMo14909L = composerMo14944y.mo14909L();
                            companion = Composer.INSTANCE;
                            if (objMo14909L == companion.m14946a()) {
                                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller);
                                objMo14909L = compositionScopedCoroutineScopeCanceller;
                            }
                            coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, companion2);
                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                            function0M19969a = companion3.m19969a();
                            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composerMo14944y.mo14928i();
                            if (composerMo14944y.getInserting()) {
                                composerMo14944y.mo14915R(function0M19969a);
                            } else {
                                composerMo14944y.mo14924e();
                            }
                            composerM15873a = Updater.m15873a(composerMo14944y);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                            function2M19970b = companion3.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            if (basicTooltipState.isVisible()) {
                                composerMo14944y.mo14936q(136814616);
                                int i12 = i5 >> 3;
                                z7 = false;
                                m3878b(popupPositionProvider, basicTooltipState, coroutineScope, z6, function2, composerMo14944y, (i5 & 14) | (i12 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i12 & 7168) | ((i5 << 9) & 57344));
                                composerMo14944y.mo14933n();
                            } else {
                                z7 = false;
                                composerMo14944y.mo14936q(137044295);
                                composerMo14944y.mo14933n();
                            }
                            int i13 = i5 >> 3;
                            m3879c(z5, basicTooltipState, modifier3, function3, composerMo14944y, ((i5 >> 15) & 14) | (i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i13 & 896) | ((i5 >> 9) & 7168), 0);
                            composerMo14944y.mo14926g();
                            if ((i5 & 896) == 256) {
                                z7 = true;
                            }
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (z7 || objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                        final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                        return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                            @Override // androidx.compose.runtime.DisposableEffectResult
                                            public void dispose() {
                                                basicTooltipState2.mo3872a();
                                            }
                                        };
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            EffectsKt.m15217b(basicTooltipState, (Function1) objMo14909L2, composerMo14944y, (i5 >> 6) & 14);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier4 = modifier3;
                            z8 = z6;
                        } else {
                            composerMo14944y.mo14930k();
                            modifier4 = modifier2;
                            z8 = z4;
                        }
                        z9 = z5;
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m3885b(Composer composer2, int i14) {
                                    BasicTooltip_androidKt.m3877a(popupPositionProvider, function2, basicTooltipState, modifier4, z8, z9, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m3885b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= 1572864;
                    if ((i5 & 599187) == 599186) {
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
                            z5 = true;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-868234445, i5, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller2 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                            composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller2);
                            objMo14909L = compositionScopedCoroutineScopeCanceller2;
                        }
                        coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                        Modifier.Companion companion4 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, companion4);
                        ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion5.m19969a();
                        if (!(composerMo14944y.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.getInserting()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h2, companion5.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d2, companion5.m19973e());
                        function2M19970b = companion5.m19970b();
                        if (composerM15873a.getInserting()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e2, companion5.m19972d());
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
                        if (basicTooltipState.isVisible()) {
                            composerMo14944y.mo14936q(136814616);
                            int i14 = i5 >> 3;
                            z7 = false;
                            m3878b(popupPositionProvider, basicTooltipState, coroutineScope, z6, function2, composerMo14944y, (i5 & 14) | (i14 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i14 & 7168) | ((i5 << 9) & 57344));
                            composerMo14944y.mo14933n();
                        } else {
                            z7 = false;
                            composerMo14944y.mo14936q(137044295);
                            composerMo14944y.mo14933n();
                        }
                        int i15 = i5 >> 3;
                        m3879c(z5, basicTooltipState, modifier3, function3, composerMo14944y, ((i5 >> 15) & 14) | (i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i15 & 896) | ((i5 >> 9) & 7168), 0);
                        composerMo14944y.mo14926g();
                        if ((i5 & 896) == 256) {
                            z7 = true;
                        }
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z7) {
                            objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                    final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                    return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                        @Override // androidx.compose.runtime.DisposableEffectResult
                                        public void dispose() {
                                            basicTooltipState2.mo3872a();
                                        }
                                    };
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                    final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                    return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                        @Override // androidx.compose.runtime.DisposableEffectResult
                                        public void dispose() {
                                            basicTooltipState2.mo3872a();
                                        }
                                    };
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        EffectsKt.m15217b(basicTooltipState, (Function1) objMo14909L2, composerMo14944y, (i5 >> 6) & 14);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        z8 = z6;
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
                            z5 = true;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-868234445, i5, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller3 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                            composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller3);
                            objMo14909L = compositionScopedCoroutineScopeCanceller3;
                        }
                        coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                        Modifier.Companion companion6 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, companion6);
                        ComposeUiNode.Companion companion7 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion7.m19969a();
                        if (!(composerMo14944y.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.getInserting()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h3, companion7.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d3, companion7.m19973e());
                        function2M19970b = companion7.m19970b();
                        if (composerM15873a.getInserting()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e3, companion7.m19972d());
                        BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.f7298a;
                        if (basicTooltipState.isVisible()) {
                            composerMo14944y.mo14936q(136814616);
                            int i16 = i5 >> 3;
                            z7 = false;
                            m3878b(popupPositionProvider, basicTooltipState, coroutineScope, z6, function2, composerMo14944y, (i5 & 14) | (i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i16 & 7168) | ((i5 << 9) & 57344));
                            composerMo14944y.mo14933n();
                        } else {
                            z7 = false;
                            composerMo14944y.mo14936q(137044295);
                            composerMo14944y.mo14933n();
                        }
                        int i17 = i5 >> 3;
                        m3879c(z5, basicTooltipState, modifier3, function3, composerMo14944y, ((i5 >> 15) & 14) | (i17 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i17 & 896) | ((i5 >> 9) & 7168), 0);
                        composerMo14944y.mo14926g();
                        if ((i5 & 896) == 256) {
                            z7 = true;
                        }
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z7) {
                            objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                    final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                    return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                        @Override // androidx.compose.runtime.DisposableEffectResult
                                        public void dispose() {
                                            basicTooltipState2.mo3872a();
                                        }
                                    };
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                    final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                    return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                        @Override // androidx.compose.runtime.DisposableEffectResult
                                        public void dispose() {
                                            basicTooltipState2.mo3872a();
                                        }
                                    };
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        EffectsKt.m15217b(basicTooltipState, (Function1) objMo14909L2, composerMo14944y, (i5 >> 6) & 14);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        z8 = z6;
                    }
                    z9 = z5;
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m3885b(Composer composer2, int i18) {
                                BasicTooltip_androidKt.m3877a(popupPositionProvider, function2, basicTooltipState, modifier4, z8, z9, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m3885b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                z5 = z3;
                if ((i4 & 64) != 0) {
                    if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i10 = 524288;
                        }
                        i5 |= i10;
                    }
                    if ((i5 & 599187) == 599186) {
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
                            z5 = true;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-868234445, i5, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller4 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                            composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller4);
                            objMo14909L = compositionScopedCoroutineScopeCanceller4;
                        }
                        coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                        Modifier.Companion companion8 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyM5080h4 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, companion8);
                        ComposeUiNode.Companion companion9 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion9.m19969a();
                        if (!(composerMo14944y.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.getInserting()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h4, companion9.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d4, companion9.m19973e());
                        function2M19970b = companion9.m19970b();
                        if (composerM15873a.getInserting()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e4, companion9.m19972d());
                        BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.f7298a;
                        if (basicTooltipState.isVisible()) {
                            composerMo14944y.mo14936q(136814616);
                            int i18 = i5 >> 3;
                            z7 = false;
                            m3878b(popupPositionProvider, basicTooltipState, coroutineScope, z6, function2, composerMo14944y, (i5 & 14) | (i18 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i18 & 7168) | ((i5 << 9) & 57344));
                            composerMo14944y.mo14933n();
                        } else {
                            z7 = false;
                            composerMo14944y.mo14936q(137044295);
                            composerMo14944y.mo14933n();
                        }
                        int i19 = i5 >> 3;
                        m3879c(z5, basicTooltipState, modifier3, function3, composerMo14944y, ((i5 >> 15) & 14) | (i19 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i19 & 896) | ((i5 >> 9) & 7168), 0);
                        composerMo14944y.mo14926g();
                        if ((i5 & 896) == 256) {
                            z7 = true;
                        }
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z7) {
                            objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                    final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                    return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                        @Override // androidx.compose.runtime.DisposableEffectResult
                                        public void dispose() {
                                            basicTooltipState2.mo3872a();
                                        }
                                    };
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                    final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                    return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                        @Override // androidx.compose.runtime.DisposableEffectResult
                                        public void dispose() {
                                            basicTooltipState2.mo3872a();
                                        }
                                    };
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        EffectsKt.m15217b(basicTooltipState, (Function1) objMo14909L2, composerMo14944y, (i5 >> 6) & 14);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        z8 = z6;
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
                            z5 = true;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-868234445, i5, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller5 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                            composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller5);
                            objMo14909L = compositionScopedCoroutineScopeCanceller5;
                        }
                        coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                        Modifier.Companion companion10 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyM5080h5 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d5 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composerMo14944y, companion10);
                        ComposeUiNode.Companion companion11 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion11.m19969a();
                        if (!(composerMo14944y.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.getInserting()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h5, companion11.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d5, companion11.m19973e());
                        function2M19970b = companion11.m19970b();
                        if (composerM15873a.getInserting()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e5, companion11.m19972d());
                        BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.f7298a;
                        if (basicTooltipState.isVisible()) {
                            composerMo14944y.mo14936q(136814616);
                            int i110 = i5 >> 3;
                            z7 = false;
                            m3878b(popupPositionProvider, basicTooltipState, coroutineScope, z6, function2, composerMo14944y, (i5 & 14) | (i110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i110 & 7168) | ((i5 << 9) & 57344));
                            composerMo14944y.mo14933n();
                        } else {
                            z7 = false;
                            composerMo14944y.mo14936q(137044295);
                            composerMo14944y.mo14933n();
                        }
                        int i111 = i5 >> 3;
                        m3879c(z5, basicTooltipState, modifier3, function3, composerMo14944y, ((i5 >> 15) & 14) | (i111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111 & 896) | ((i5 >> 9) & 7168), 0);
                        composerMo14944y.mo14926g();
                        if ((i5 & 896) == 256) {
                            z7 = true;
                        }
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z7) {
                            objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                    final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                    return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                        @Override // androidx.compose.runtime.DisposableEffectResult
                                        public void dispose() {
                                            basicTooltipState2.mo3872a();
                                        }
                                    };
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                    final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                    return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                        @Override // androidx.compose.runtime.DisposableEffectResult
                                        public void dispose() {
                                            basicTooltipState2.mo3872a();
                                        }
                                    };
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        EffectsKt.m15217b(basicTooltipState, (Function1) objMo14909L2, composerMo14944y, (i5 >> 6) & 14);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        z8 = z6;
                    }
                    z9 = z5;
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m3885b(Composer composer2, int i112) {
                                BasicTooltip_androidKt.m3877a(popupPositionProvider, function2, basicTooltipState, modifier4, z8, z9, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m3885b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 1572864;
                if ((i5 & 599187) == 599186) {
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
                        z5 = true;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-868234445, i5, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller6 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller6);
                        objMo14909L = compositionScopedCoroutineScopeCanceller6;
                    }
                    coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    Modifier.Companion companion12 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyM5080h6 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d6 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composerMo14944y, companion12);
                    ComposeUiNode.Companion companion13 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion13.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h6, companion13.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d6, companion13.m19973e());
                    function2M19970b = companion13.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e6, companion13.m19972d());
                    BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.f7298a;
                    if (basicTooltipState.isVisible()) {
                        composerMo14944y.mo14936q(136814616);
                        int i112 = i5 >> 3;
                        z7 = false;
                        m3878b(popupPositionProvider, basicTooltipState, coroutineScope, z6, function2, composerMo14944y, (i5 & 14) | (i112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i112 & 7168) | ((i5 << 9) & 57344));
                        composerMo14944y.mo14933n();
                    } else {
                        z7 = false;
                        composerMo14944y.mo14936q(137044295);
                        composerMo14944y.mo14933n();
                    }
                    int i113 = i5 >> 3;
                    m3879c(z5, basicTooltipState, modifier3, function3, composerMo14944y, ((i5 >> 15) & 14) | (i113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i113 & 896) | ((i5 >> 9) & 7168), 0);
                    composerMo14944y.mo14926g();
                    if ((i5 & 896) == 256) {
                        z7 = true;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z7) {
                        objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                    @Override // androidx.compose.runtime.DisposableEffectResult
                                    public void dispose() {
                                        basicTooltipState2.mo3872a();
                                    }
                                };
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                    @Override // androidx.compose.runtime.DisposableEffectResult
                                    public void dispose() {
                                        basicTooltipState2.mo3872a();
                                    }
                                };
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15217b(basicTooltipState, (Function1) objMo14909L2, composerMo14944y, (i5 >> 6) & 14);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    z8 = z6;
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
                        z5 = true;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-868234445, i5, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller7 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller7);
                        objMo14909L = compositionScopedCoroutineScopeCanceller7;
                    }
                    coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    Modifier.Companion companion14 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyM5080h7 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d7 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e7 = ComposedModifierKt.m16934e(composerMo14944y, companion14);
                    ComposeUiNode.Companion companion15 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion15.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h7, companion15.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d7, companion15.m19973e());
                    function2M19970b = companion15.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e7, companion15.m19972d());
                    BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.f7298a;
                    if (basicTooltipState.isVisible()) {
                        composerMo14944y.mo14936q(136814616);
                        int i114 = i5 >> 3;
                        z7 = false;
                        m3878b(popupPositionProvider, basicTooltipState, coroutineScope, z6, function2, composerMo14944y, (i5 & 14) | (i114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i114 & 7168) | ((i5 << 9) & 57344));
                        composerMo14944y.mo14933n();
                    } else {
                        z7 = false;
                        composerMo14944y.mo14936q(137044295);
                        composerMo14944y.mo14933n();
                    }
                    int i115 = i5 >> 3;
                    m3879c(z5, basicTooltipState, modifier3, function3, composerMo14944y, ((i5 >> 15) & 14) | (i115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i115 & 896) | ((i5 >> 9) & 7168), 0);
                    composerMo14944y.mo14926g();
                    if ((i5 & 896) == 256) {
                        z7 = true;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z7) {
                        objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                    @Override // androidx.compose.runtime.DisposableEffectResult
                                    public void dispose() {
                                        basicTooltipState2.mo3872a();
                                    }
                                };
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                    @Override // androidx.compose.runtime.DisposableEffectResult
                                    public void dispose() {
                                        basicTooltipState2.mo3872a();
                                    }
                                };
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15217b(basicTooltipState, (Function1) objMo14909L2, composerMo14944y, (i5 >> 6) & 14);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    z8 = z6;
                }
                z9 = z5;
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m3885b(Composer composer2, int i116) {
                            BasicTooltip_androidKt.m3877a(popupPositionProvider, function2, basicTooltipState, modifier4, z8, z9, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m3885b((Composer) obj, ((Number) obj2).intValue());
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
                    if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i10 = 524288;
                        }
                        i5 |= i10;
                    }
                    if ((i5 & 599187) == 599186) {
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
                            z5 = true;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-868234445, i5, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller8 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                            composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller8);
                            objMo14909L = compositionScopedCoroutineScopeCanceller8;
                        }
                        coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                        Modifier.Companion companion16 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyM5080h8 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d8 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e8 = ComposedModifierKt.m16934e(composerMo14944y, companion16);
                        ComposeUiNode.Companion companion17 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion17.m19969a();
                        if (!(composerMo14944y.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.getInserting()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h8, companion17.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d8, companion17.m19973e());
                        function2M19970b = companion17.m19970b();
                        if (composerM15873a.getInserting()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e8, companion17.m19972d());
                        BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.f7298a;
                        if (basicTooltipState.isVisible()) {
                            composerMo14944y.mo14936q(136814616);
                            int i116 = i5 >> 3;
                            z7 = false;
                            m3878b(popupPositionProvider, basicTooltipState, coroutineScope, z6, function2, composerMo14944y, (i5 & 14) | (i116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i116 & 7168) | ((i5 << 9) & 57344));
                            composerMo14944y.mo14933n();
                        } else {
                            z7 = false;
                            composerMo14944y.mo14936q(137044295);
                            composerMo14944y.mo14933n();
                        }
                        int i117 = i5 >> 3;
                        m3879c(z5, basicTooltipState, modifier3, function3, composerMo14944y, ((i5 >> 15) & 14) | (i117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i117 & 896) | ((i5 >> 9) & 7168), 0);
                        composerMo14944y.mo14926g();
                        if ((i5 & 896) == 256) {
                            z7 = true;
                        }
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z7) {
                            objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                    final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                    return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                        @Override // androidx.compose.runtime.DisposableEffectResult
                                        public void dispose() {
                                            basicTooltipState2.mo3872a();
                                        }
                                    };
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                    final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                    return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                        @Override // androidx.compose.runtime.DisposableEffectResult
                                        public void dispose() {
                                            basicTooltipState2.mo3872a();
                                        }
                                    };
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        EffectsKt.m15217b(basicTooltipState, (Function1) objMo14909L2, composerMo14944y, (i5 >> 6) & 14);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        z8 = z6;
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
                            z5 = true;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-868234445, i5, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller9 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                            composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller9);
                            objMo14909L = compositionScopedCoroutineScopeCanceller9;
                        }
                        coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                        Modifier.Companion companion18 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyM5080h9 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d9 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e9 = ComposedModifierKt.m16934e(composerMo14944y, companion18);
                        ComposeUiNode.Companion companion19 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion19.m19969a();
                        if (!(composerMo14944y.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.getInserting()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h9, companion19.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d9, companion19.m19973e());
                        function2M19970b = companion19.m19970b();
                        if (composerM15873a.getInserting()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e9, companion19.m19972d());
                        BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.f7298a;
                        if (basicTooltipState.isVisible()) {
                            composerMo14944y.mo14936q(136814616);
                            int i118 = i5 >> 3;
                            z7 = false;
                            m3878b(popupPositionProvider, basicTooltipState, coroutineScope, z6, function2, composerMo14944y, (i5 & 14) | (i118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i118 & 7168) | ((i5 << 9) & 57344));
                            composerMo14944y.mo14933n();
                        } else {
                            z7 = false;
                            composerMo14944y.mo14936q(137044295);
                            composerMo14944y.mo14933n();
                        }
                        int i119 = i5 >> 3;
                        m3879c(z5, basicTooltipState, modifier3, function3, composerMo14944y, ((i5 >> 15) & 14) | (i119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i119 & 896) | ((i5 >> 9) & 7168), 0);
                        composerMo14944y.mo14926g();
                        if ((i5 & 896) == 256) {
                            z7 = true;
                        }
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z7) {
                            objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                    final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                    return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                        @Override // androidx.compose.runtime.DisposableEffectResult
                                        public void dispose() {
                                            basicTooltipState2.mo3872a();
                                        }
                                    };
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                    final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                    return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                        @Override // androidx.compose.runtime.DisposableEffectResult
                                        public void dispose() {
                                            basicTooltipState2.mo3872a();
                                        }
                                    };
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        EffectsKt.m15217b(basicTooltipState, (Function1) objMo14909L2, composerMo14944y, (i5 >> 6) & 14);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        z8 = z6;
                    }
                    z9 = z5;
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m3885b(Composer composer2, int i1110) {
                                BasicTooltip_androidKt.m3877a(popupPositionProvider, function2, basicTooltipState, modifier4, z8, z9, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m3885b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 1572864;
                if ((i5 & 599187) == 599186) {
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
                        z5 = true;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-868234445, i5, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller10 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller10);
                        objMo14909L = compositionScopedCoroutineScopeCanceller10;
                    }
                    coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    Modifier.Companion companion110 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyM5080h10 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d10 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e10 = ComposedModifierKt.m16934e(composerMo14944y, companion110);
                    ComposeUiNode.Companion companion111 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion111.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h10, companion111.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d10, companion111.m19973e());
                    function2M19970b = companion111.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e10, companion111.m19972d());
                    BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.f7298a;
                    if (basicTooltipState.isVisible()) {
                        composerMo14944y.mo14936q(136814616);
                        int i1110 = i5 >> 3;
                        z7 = false;
                        m3878b(popupPositionProvider, basicTooltipState, coroutineScope, z6, function2, composerMo14944y, (i5 & 14) | (i1110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1110 & 7168) | ((i5 << 9) & 57344));
                        composerMo14944y.mo14933n();
                    } else {
                        z7 = false;
                        composerMo14944y.mo14936q(137044295);
                        composerMo14944y.mo14933n();
                    }
                    int i1111 = i5 >> 3;
                    m3879c(z5, basicTooltipState, modifier3, function3, composerMo14944y, ((i5 >> 15) & 14) | (i1111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111 & 896) | ((i5 >> 9) & 7168), 0);
                    composerMo14944y.mo14926g();
                    if ((i5 & 896) == 256) {
                        z7 = true;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z7) {
                        objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                    @Override // androidx.compose.runtime.DisposableEffectResult
                                    public void dispose() {
                                        basicTooltipState2.mo3872a();
                                    }
                                };
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                    @Override // androidx.compose.runtime.DisposableEffectResult
                                    public void dispose() {
                                        basicTooltipState2.mo3872a();
                                    }
                                };
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15217b(basicTooltipState, (Function1) objMo14909L2, composerMo14944y, (i5 >> 6) & 14);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    z8 = z6;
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
                        z5 = true;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-868234445, i5, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller11 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller11);
                        objMo14909L = compositionScopedCoroutineScopeCanceller11;
                    }
                    coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    Modifier.Companion companion112 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyM5080h11 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d11 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e11 = ComposedModifierKt.m16934e(composerMo14944y, companion112);
                    ComposeUiNode.Companion companion113 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion113.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h11, companion113.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d11, companion113.m19973e());
                    function2M19970b = companion113.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e11, companion113.m19972d());
                    BoxScopeInstance boxScopeInstance11 = BoxScopeInstance.f7298a;
                    if (basicTooltipState.isVisible()) {
                        composerMo14944y.mo14936q(136814616);
                        int i1112 = i5 >> 3;
                        z7 = false;
                        m3878b(popupPositionProvider, basicTooltipState, coroutineScope, z6, function2, composerMo14944y, (i5 & 14) | (i1112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1112 & 7168) | ((i5 << 9) & 57344));
                        composerMo14944y.mo14933n();
                    } else {
                        z7 = false;
                        composerMo14944y.mo14936q(137044295);
                        composerMo14944y.mo14933n();
                    }
                    int i1113 = i5 >> 3;
                    m3879c(z5, basicTooltipState, modifier3, function3, composerMo14944y, ((i5 >> 15) & 14) | (i1113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1113 & 896) | ((i5 >> 9) & 7168), 0);
                    composerMo14944y.mo14926g();
                    if ((i5 & 896) == 256) {
                        z7 = true;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z7) {
                        objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                    @Override // androidx.compose.runtime.DisposableEffectResult
                                    public void dispose() {
                                        basicTooltipState2.mo3872a();
                                    }
                                };
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                    @Override // androidx.compose.runtime.DisposableEffectResult
                                    public void dispose() {
                                        basicTooltipState2.mo3872a();
                                    }
                                };
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15217b(basicTooltipState, (Function1) objMo14909L2, composerMo14944y, (i5 >> 6) & 14);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    z8 = z6;
                }
                z9 = z5;
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m3885b(Composer composer2, int i1114) {
                            BasicTooltip_androidKt.m3877a(popupPositionProvider, function2, basicTooltipState, modifier4, z8, z9, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m3885b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            z5 = z3;
            if ((i4 & 64) != 0) {
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i10 = 524288;
                    }
                    i5 |= i10;
                }
                if ((i5 & 599187) == 599186) {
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
                        z5 = true;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-868234445, i5, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller12 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller12);
                        objMo14909L = compositionScopedCoroutineScopeCanceller12;
                    }
                    coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    Modifier.Companion companion114 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyM5080h12 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d12 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e12 = ComposedModifierKt.m16934e(composerMo14944y, companion114);
                    ComposeUiNode.Companion companion115 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion115.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h12, companion115.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d12, companion115.m19973e());
                    function2M19970b = companion115.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e12, companion115.m19972d());
                    BoxScopeInstance boxScopeInstance12 = BoxScopeInstance.f7298a;
                    if (basicTooltipState.isVisible()) {
                        composerMo14944y.mo14936q(136814616);
                        int i1114 = i5 >> 3;
                        z7 = false;
                        m3878b(popupPositionProvider, basicTooltipState, coroutineScope, z6, function2, composerMo14944y, (i5 & 14) | (i1114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1114 & 7168) | ((i5 << 9) & 57344));
                        composerMo14944y.mo14933n();
                    } else {
                        z7 = false;
                        composerMo14944y.mo14936q(137044295);
                        composerMo14944y.mo14933n();
                    }
                    int i1115 = i5 >> 3;
                    m3879c(z5, basicTooltipState, modifier3, function3, composerMo14944y, ((i5 >> 15) & 14) | (i1115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1115 & 896) | ((i5 >> 9) & 7168), 0);
                    composerMo14944y.mo14926g();
                    if ((i5 & 896) == 256) {
                        z7 = true;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z7) {
                        objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                    @Override // androidx.compose.runtime.DisposableEffectResult
                                    public void dispose() {
                                        basicTooltipState2.mo3872a();
                                    }
                                };
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                    @Override // androidx.compose.runtime.DisposableEffectResult
                                    public void dispose() {
                                        basicTooltipState2.mo3872a();
                                    }
                                };
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15217b(basicTooltipState, (Function1) objMo14909L2, composerMo14944y, (i5 >> 6) & 14);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    z8 = z6;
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
                        z5 = true;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-868234445, i5, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller13 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller13);
                        objMo14909L = compositionScopedCoroutineScopeCanceller13;
                    }
                    coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    Modifier.Companion companion116 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyM5080h13 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d13 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e13 = ComposedModifierKt.m16934e(composerMo14944y, companion116);
                    ComposeUiNode.Companion companion117 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion117.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h13, companion117.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d13, companion117.m19973e());
                    function2M19970b = companion117.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e13, companion117.m19972d());
                    BoxScopeInstance boxScopeInstance13 = BoxScopeInstance.f7298a;
                    if (basicTooltipState.isVisible()) {
                        composerMo14944y.mo14936q(136814616);
                        int i1116 = i5 >> 3;
                        z7 = false;
                        m3878b(popupPositionProvider, basicTooltipState, coroutineScope, z6, function2, composerMo14944y, (i5 & 14) | (i1116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1116 & 7168) | ((i5 << 9) & 57344));
                        composerMo14944y.mo14933n();
                    } else {
                        z7 = false;
                        composerMo14944y.mo14936q(137044295);
                        composerMo14944y.mo14933n();
                    }
                    int i1117 = i5 >> 3;
                    m3879c(z5, basicTooltipState, modifier3, function3, composerMo14944y, ((i5 >> 15) & 14) | (i1117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1117 & 896) | ((i5 >> 9) & 7168), 0);
                    composerMo14944y.mo14926g();
                    if ((i5 & 896) == 256) {
                        z7 = true;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z7) {
                        objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                    @Override // androidx.compose.runtime.DisposableEffectResult
                                    public void dispose() {
                                        basicTooltipState2.mo3872a();
                                    }
                                };
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                    @Override // androidx.compose.runtime.DisposableEffectResult
                                    public void dispose() {
                                        basicTooltipState2.mo3872a();
                                    }
                                };
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15217b(basicTooltipState, (Function1) objMo14909L2, composerMo14944y, (i5 >> 6) & 14);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    z8 = z6;
                }
                z9 = z5;
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m3885b(Composer composer2, int i1118) {
                            BasicTooltip_androidKt.m3877a(popupPositionProvider, function2, basicTooltipState, modifier4, z8, z9, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m3885b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 1572864;
            if ((i5 & 599187) == 599186) {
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
                    z5 = true;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-868234445, i5, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller14 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller14);
                    objMo14909L = compositionScopedCoroutineScopeCanceller14;
                }
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                Modifier.Companion companion118 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyM5080h14 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d14 = composerMo14944y.mo14923d();
                Modifier modifierM16934e14 = ComposedModifierKt.m16934e(composerMo14944y, companion118);
                ComposeUiNode.Companion companion119 = ComposeUiNode.INSTANCE;
                function0M19969a = companion119.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h14, companion119.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d14, companion119.m19973e());
                function2M19970b = companion119.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e14, companion119.m19972d());
                BoxScopeInstance boxScopeInstance14 = BoxScopeInstance.f7298a;
                if (basicTooltipState.isVisible()) {
                    composerMo14944y.mo14936q(136814616);
                    int i1118 = i5 >> 3;
                    z7 = false;
                    m3878b(popupPositionProvider, basicTooltipState, coroutineScope, z6, function2, composerMo14944y, (i5 & 14) | (i1118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1118 & 7168) | ((i5 << 9) & 57344));
                    composerMo14944y.mo14933n();
                } else {
                    z7 = false;
                    composerMo14944y.mo14936q(137044295);
                    composerMo14944y.mo14933n();
                }
                int i1119 = i5 >> 3;
                m3879c(z5, basicTooltipState, modifier3, function3, composerMo14944y, ((i5 >> 15) & 14) | (i1119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1119 & 896) | ((i5 >> 9) & 7168), 0);
                composerMo14944y.mo14926g();
                if ((i5 & 896) == 256) {
                    z7 = true;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z7) {
                    objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            final BasicTooltipState basicTooltipState2 = basicTooltipState;
                            return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    basicTooltipState2.mo3872a();
                                }
                            };
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            final BasicTooltipState basicTooltipState2 = basicTooltipState;
                            return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    basicTooltipState2.mo3872a();
                                }
                            };
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                EffectsKt.m15217b(basicTooltipState, (Function1) objMo14909L2, composerMo14944y, (i5 >> 6) & 14);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                z8 = z6;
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
                    z5 = true;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-868234445, i5, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller15 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller15);
                    objMo14909L = compositionScopedCoroutineScopeCanceller15;
                }
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                Modifier.Companion companion1110 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyM5080h15 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d15 = composerMo14944y.mo14923d();
                Modifier modifierM16934e15 = ComposedModifierKt.m16934e(composerMo14944y, companion1110);
                ComposeUiNode.Companion companion1111 = ComposeUiNode.INSTANCE;
                function0M19969a = companion1111.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h15, companion1111.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d15, companion1111.m19973e());
                function2M19970b = companion1111.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e15, companion1111.m19972d());
                BoxScopeInstance boxScopeInstance15 = BoxScopeInstance.f7298a;
                if (basicTooltipState.isVisible()) {
                    composerMo14944y.mo14936q(136814616);
                    int i11110 = i5 >> 3;
                    z7 = false;
                    m3878b(popupPositionProvider, basicTooltipState, coroutineScope, z6, function2, composerMo14944y, (i5 & 14) | (i11110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11110 & 7168) | ((i5 << 9) & 57344));
                    composerMo14944y.mo14933n();
                } else {
                    z7 = false;
                    composerMo14944y.mo14936q(137044295);
                    composerMo14944y.mo14933n();
                }
                int i11111 = i5 >> 3;
                m3879c(z5, basicTooltipState, modifier3, function3, composerMo14944y, ((i5 >> 15) & 14) | (i11111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11111 & 896) | ((i5 >> 9) & 7168), 0);
                composerMo14944y.mo14926g();
                if ((i5 & 896) == 256) {
                    z7 = true;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z7) {
                    objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            final BasicTooltipState basicTooltipState2 = basicTooltipState;
                            return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    basicTooltipState2.mo3872a();
                                }
                            };
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            final BasicTooltipState basicTooltipState2 = basicTooltipState;
                            return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    basicTooltipState2.mo3872a();
                                }
                            };
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                EffectsKt.m15217b(basicTooltipState, (Function1) objMo14909L2, composerMo14944y, (i5 >> 6) & 14);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                z8 = z6;
            }
            z9 = z5;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m3885b(Composer composer2, int i11112) {
                        BasicTooltip_androidKt.m3877a(popupPositionProvider, function2, basicTooltipState, modifier4, z8, z9, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m3885b((Composer) obj, ((Number) obj2).intValue());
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
                    if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i10 = 524288;
                        }
                        i5 |= i10;
                    }
                    if ((i5 & 599187) == 599186) {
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
                            z5 = true;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-868234445, i5, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller16 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                            composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller16);
                            objMo14909L = compositionScopedCoroutineScopeCanceller16;
                        }
                        coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                        Modifier.Companion companion1112 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyM5080h16 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d16 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e16 = ComposedModifierKt.m16934e(composerMo14944y, companion1112);
                        ComposeUiNode.Companion companion1113 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion1113.m19969a();
                        if (!(composerMo14944y.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.getInserting()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h16, companion1113.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d16, companion1113.m19973e());
                        function2M19970b = companion1113.m19970b();
                        if (composerM15873a.getInserting()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e16, companion1113.m19972d());
                        BoxScopeInstance boxScopeInstance16 = BoxScopeInstance.f7298a;
                        if (basicTooltipState.isVisible()) {
                            composerMo14944y.mo14936q(136814616);
                            int i11112 = i5 >> 3;
                            z7 = false;
                            m3878b(popupPositionProvider, basicTooltipState, coroutineScope, z6, function2, composerMo14944y, (i5 & 14) | (i11112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11112 & 7168) | ((i5 << 9) & 57344));
                            composerMo14944y.mo14933n();
                        } else {
                            z7 = false;
                            composerMo14944y.mo14936q(137044295);
                            composerMo14944y.mo14933n();
                        }
                        int i11113 = i5 >> 3;
                        m3879c(z5, basicTooltipState, modifier3, function3, composerMo14944y, ((i5 >> 15) & 14) | (i11113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11113 & 896) | ((i5 >> 9) & 7168), 0);
                        composerMo14944y.mo14926g();
                        if ((i5 & 896) == 256) {
                            z7 = true;
                        }
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z7) {
                            objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                    final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                    return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                        @Override // androidx.compose.runtime.DisposableEffectResult
                                        public void dispose() {
                                            basicTooltipState2.mo3872a();
                                        }
                                    };
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                    final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                    return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                        @Override // androidx.compose.runtime.DisposableEffectResult
                                        public void dispose() {
                                            basicTooltipState2.mo3872a();
                                        }
                                    };
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        EffectsKt.m15217b(basicTooltipState, (Function1) objMo14909L2, composerMo14944y, (i5 >> 6) & 14);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        z8 = z6;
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
                            z5 = true;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-868234445, i5, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller17 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                            composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller17);
                            objMo14909L = compositionScopedCoroutineScopeCanceller17;
                        }
                        coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                        Modifier.Companion companion1114 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyM5080h17 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d17 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e17 = ComposedModifierKt.m16934e(composerMo14944y, companion1114);
                        ComposeUiNode.Companion companion1115 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion1115.m19969a();
                        if (!(composerMo14944y.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.getInserting()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h17, companion1115.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d17, companion1115.m19973e());
                        function2M19970b = companion1115.m19970b();
                        if (composerM15873a.getInserting()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e17, companion1115.m19972d());
                        BoxScopeInstance boxScopeInstance17 = BoxScopeInstance.f7298a;
                        if (basicTooltipState.isVisible()) {
                            composerMo14944y.mo14936q(136814616);
                            int i11114 = i5 >> 3;
                            z7 = false;
                            m3878b(popupPositionProvider, basicTooltipState, coroutineScope, z6, function2, composerMo14944y, (i5 & 14) | (i11114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11114 & 7168) | ((i5 << 9) & 57344));
                            composerMo14944y.mo14933n();
                        } else {
                            z7 = false;
                            composerMo14944y.mo14936q(137044295);
                            composerMo14944y.mo14933n();
                        }
                        int i11115 = i5 >> 3;
                        m3879c(z5, basicTooltipState, modifier3, function3, composerMo14944y, ((i5 >> 15) & 14) | (i11115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11115 & 896) | ((i5 >> 9) & 7168), 0);
                        composerMo14944y.mo14926g();
                        if ((i5 & 896) == 256) {
                            z7 = true;
                        }
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z7) {
                            objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                    final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                    return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                        @Override // androidx.compose.runtime.DisposableEffectResult
                                        public void dispose() {
                                            basicTooltipState2.mo3872a();
                                        }
                                    };
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                    final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                    return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                        @Override // androidx.compose.runtime.DisposableEffectResult
                                        public void dispose() {
                                            basicTooltipState2.mo3872a();
                                        }
                                    };
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        EffectsKt.m15217b(basicTooltipState, (Function1) objMo14909L2, composerMo14944y, (i5 >> 6) & 14);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                        z8 = z6;
                    }
                    z9 = z5;
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m3885b(Composer composer2, int i11116) {
                                BasicTooltip_androidKt.m3877a(popupPositionProvider, function2, basicTooltipState, modifier4, z8, z9, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m3885b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 1572864;
                if ((i5 & 599187) == 599186) {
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
                        z5 = true;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-868234445, i5, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller18 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller18);
                        objMo14909L = compositionScopedCoroutineScopeCanceller18;
                    }
                    coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    Modifier.Companion companion1116 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyM5080h18 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d18 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e18 = ComposedModifierKt.m16934e(composerMo14944y, companion1116);
                    ComposeUiNode.Companion companion1117 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion1117.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h18, companion1117.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d18, companion1117.m19973e());
                    function2M19970b = companion1117.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e18, companion1117.m19972d());
                    BoxScopeInstance boxScopeInstance18 = BoxScopeInstance.f7298a;
                    if (basicTooltipState.isVisible()) {
                        composerMo14944y.mo14936q(136814616);
                        int i11116 = i5 >> 3;
                        z7 = false;
                        m3878b(popupPositionProvider, basicTooltipState, coroutineScope, z6, function2, composerMo14944y, (i5 & 14) | (i11116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11116 & 7168) | ((i5 << 9) & 57344));
                        composerMo14944y.mo14933n();
                    } else {
                        z7 = false;
                        composerMo14944y.mo14936q(137044295);
                        composerMo14944y.mo14933n();
                    }
                    int i11117 = i5 >> 3;
                    m3879c(z5, basicTooltipState, modifier3, function3, composerMo14944y, ((i5 >> 15) & 14) | (i11117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11117 & 896) | ((i5 >> 9) & 7168), 0);
                    composerMo14944y.mo14926g();
                    if ((i5 & 896) == 256) {
                        z7 = true;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z7) {
                        objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                    @Override // androidx.compose.runtime.DisposableEffectResult
                                    public void dispose() {
                                        basicTooltipState2.mo3872a();
                                    }
                                };
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                    @Override // androidx.compose.runtime.DisposableEffectResult
                                    public void dispose() {
                                        basicTooltipState2.mo3872a();
                                    }
                                };
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15217b(basicTooltipState, (Function1) objMo14909L2, composerMo14944y, (i5 >> 6) & 14);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    z8 = z6;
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
                        z5 = true;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-868234445, i5, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller19 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller19);
                        objMo14909L = compositionScopedCoroutineScopeCanceller19;
                    }
                    coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    Modifier.Companion companion1118 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyM5080h19 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d19 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e19 = ComposedModifierKt.m16934e(composerMo14944y, companion1118);
                    ComposeUiNode.Companion companion1119 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion1119.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h19, companion1119.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d19, companion1119.m19973e());
                    function2M19970b = companion1119.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e19, companion1119.m19972d());
                    BoxScopeInstance boxScopeInstance19 = BoxScopeInstance.f7298a;
                    if (basicTooltipState.isVisible()) {
                        composerMo14944y.mo14936q(136814616);
                        int i11118 = i5 >> 3;
                        z7 = false;
                        m3878b(popupPositionProvider, basicTooltipState, coroutineScope, z6, function2, composerMo14944y, (i5 & 14) | (i11118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11118 & 7168) | ((i5 << 9) & 57344));
                        composerMo14944y.mo14933n();
                    } else {
                        z7 = false;
                        composerMo14944y.mo14936q(137044295);
                        composerMo14944y.mo14933n();
                    }
                    int i11119 = i5 >> 3;
                    m3879c(z5, basicTooltipState, modifier3, function3, composerMo14944y, ((i5 >> 15) & 14) | (i11119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11119 & 896) | ((i5 >> 9) & 7168), 0);
                    composerMo14944y.mo14926g();
                    if ((i5 & 896) == 256) {
                        z7 = true;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z7) {
                        objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                    @Override // androidx.compose.runtime.DisposableEffectResult
                                    public void dispose() {
                                        basicTooltipState2.mo3872a();
                                    }
                                };
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                    @Override // androidx.compose.runtime.DisposableEffectResult
                                    public void dispose() {
                                        basicTooltipState2.mo3872a();
                                    }
                                };
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15217b(basicTooltipState, (Function1) objMo14909L2, composerMo14944y, (i5 >> 6) & 14);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    z8 = z6;
                }
                z9 = z5;
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m3885b(Composer composer2, int i111110) {
                            BasicTooltip_androidKt.m3877a(popupPositionProvider, function2, basicTooltipState, modifier4, z8, z9, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m3885b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            z5 = z3;
            if ((i4 & 64) != 0) {
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i10 = 524288;
                    }
                    i5 |= i10;
                }
                if ((i5 & 599187) == 599186) {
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
                        z5 = true;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-868234445, i5, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller110 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller110);
                        objMo14909L = compositionScopedCoroutineScopeCanceller110;
                    }
                    coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    Modifier.Companion companion11110 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyM5080h110 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d110 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e110 = ComposedModifierKt.m16934e(composerMo14944y, companion11110);
                    ComposeUiNode.Companion companion11111 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion11111.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h110, companion11111.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d110, companion11111.m19973e());
                    function2M19970b = companion11111.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e110, companion11111.m19972d());
                    BoxScopeInstance boxScopeInstance110 = BoxScopeInstance.f7298a;
                    if (basicTooltipState.isVisible()) {
                        composerMo14944y.mo14936q(136814616);
                        int i111110 = i5 >> 3;
                        z7 = false;
                        m3878b(popupPositionProvider, basicTooltipState, coroutineScope, z6, function2, composerMo14944y, (i5 & 14) | (i111110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111110 & 7168) | ((i5 << 9) & 57344));
                        composerMo14944y.mo14933n();
                    } else {
                        z7 = false;
                        composerMo14944y.mo14936q(137044295);
                        composerMo14944y.mo14933n();
                    }
                    int i111111 = i5 >> 3;
                    m3879c(z5, basicTooltipState, modifier3, function3, composerMo14944y, ((i5 >> 15) & 14) | (i111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111111 & 896) | ((i5 >> 9) & 7168), 0);
                    composerMo14944y.mo14926g();
                    if ((i5 & 896) == 256) {
                        z7 = true;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z7) {
                        objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                    @Override // androidx.compose.runtime.DisposableEffectResult
                                    public void dispose() {
                                        basicTooltipState2.mo3872a();
                                    }
                                };
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                    @Override // androidx.compose.runtime.DisposableEffectResult
                                    public void dispose() {
                                        basicTooltipState2.mo3872a();
                                    }
                                };
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15217b(basicTooltipState, (Function1) objMo14909L2, composerMo14944y, (i5 >> 6) & 14);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    z8 = z6;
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
                        z5 = true;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-868234445, i5, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller111 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller111);
                        objMo14909L = compositionScopedCoroutineScopeCanceller111;
                    }
                    coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    Modifier.Companion companion11112 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyM5080h111 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d111 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e111 = ComposedModifierKt.m16934e(composerMo14944y, companion11112);
                    ComposeUiNode.Companion companion11113 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion11113.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h111, companion11113.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d111, companion11113.m19973e());
                    function2M19970b = companion11113.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e111, companion11113.m19972d());
                    BoxScopeInstance boxScopeInstance111 = BoxScopeInstance.f7298a;
                    if (basicTooltipState.isVisible()) {
                        composerMo14944y.mo14936q(136814616);
                        int i111112 = i5 >> 3;
                        z7 = false;
                        m3878b(popupPositionProvider, basicTooltipState, coroutineScope, z6, function2, composerMo14944y, (i5 & 14) | (i111112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111112 & 7168) | ((i5 << 9) & 57344));
                        composerMo14944y.mo14933n();
                    } else {
                        z7 = false;
                        composerMo14944y.mo14936q(137044295);
                        composerMo14944y.mo14933n();
                    }
                    int i111113 = i5 >> 3;
                    m3879c(z5, basicTooltipState, modifier3, function3, composerMo14944y, ((i5 >> 15) & 14) | (i111113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111113 & 896) | ((i5 >> 9) & 7168), 0);
                    composerMo14944y.mo14926g();
                    if ((i5 & 896) == 256) {
                        z7 = true;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z7) {
                        objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                    @Override // androidx.compose.runtime.DisposableEffectResult
                                    public void dispose() {
                                        basicTooltipState2.mo3872a();
                                    }
                                };
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                    @Override // androidx.compose.runtime.DisposableEffectResult
                                    public void dispose() {
                                        basicTooltipState2.mo3872a();
                                    }
                                };
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15217b(basicTooltipState, (Function1) objMo14909L2, composerMo14944y, (i5 >> 6) & 14);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    z8 = z6;
                }
                z9 = z5;
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m3885b(Composer composer2, int i111114) {
                            BasicTooltip_androidKt.m3877a(popupPositionProvider, function2, basicTooltipState, modifier4, z8, z9, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m3885b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 1572864;
            if ((i5 & 599187) == 599186) {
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
                    z5 = true;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-868234445, i5, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller112 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller112);
                    objMo14909L = compositionScopedCoroutineScopeCanceller112;
                }
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                Modifier.Companion companion11114 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyM5080h112 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d112 = composerMo14944y.mo14923d();
                Modifier modifierM16934e112 = ComposedModifierKt.m16934e(composerMo14944y, companion11114);
                ComposeUiNode.Companion companion11115 = ComposeUiNode.INSTANCE;
                function0M19969a = companion11115.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h112, companion11115.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d112, companion11115.m19973e());
                function2M19970b = companion11115.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e112, companion11115.m19972d());
                BoxScopeInstance boxScopeInstance112 = BoxScopeInstance.f7298a;
                if (basicTooltipState.isVisible()) {
                    composerMo14944y.mo14936q(136814616);
                    int i111114 = i5 >> 3;
                    z7 = false;
                    m3878b(popupPositionProvider, basicTooltipState, coroutineScope, z6, function2, composerMo14944y, (i5 & 14) | (i111114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111114 & 7168) | ((i5 << 9) & 57344));
                    composerMo14944y.mo14933n();
                } else {
                    z7 = false;
                    composerMo14944y.mo14936q(137044295);
                    composerMo14944y.mo14933n();
                }
                int i111115 = i5 >> 3;
                m3879c(z5, basicTooltipState, modifier3, function3, composerMo14944y, ((i5 >> 15) & 14) | (i111115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111115 & 896) | ((i5 >> 9) & 7168), 0);
                composerMo14944y.mo14926g();
                if ((i5 & 896) == 256) {
                    z7 = true;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z7) {
                    objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            final BasicTooltipState basicTooltipState2 = basicTooltipState;
                            return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    basicTooltipState2.mo3872a();
                                }
                            };
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            final BasicTooltipState basicTooltipState2 = basicTooltipState;
                            return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    basicTooltipState2.mo3872a();
                                }
                            };
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                EffectsKt.m15217b(basicTooltipState, (Function1) objMo14909L2, composerMo14944y, (i5 >> 6) & 14);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                z8 = z6;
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
                    z5 = true;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-868234445, i5, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller113 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller113);
                    objMo14909L = compositionScopedCoroutineScopeCanceller113;
                }
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                Modifier.Companion companion11116 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyM5080h113 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d113 = composerMo14944y.mo14923d();
                Modifier modifierM16934e113 = ComposedModifierKt.m16934e(composerMo14944y, companion11116);
                ComposeUiNode.Companion companion11117 = ComposeUiNode.INSTANCE;
                function0M19969a = companion11117.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h113, companion11117.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d113, companion11117.m19973e());
                function2M19970b = companion11117.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e113, companion11117.m19972d());
                BoxScopeInstance boxScopeInstance113 = BoxScopeInstance.f7298a;
                if (basicTooltipState.isVisible()) {
                    composerMo14944y.mo14936q(136814616);
                    int i111116 = i5 >> 3;
                    z7 = false;
                    m3878b(popupPositionProvider, basicTooltipState, coroutineScope, z6, function2, composerMo14944y, (i5 & 14) | (i111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111116 & 7168) | ((i5 << 9) & 57344));
                    composerMo14944y.mo14933n();
                } else {
                    z7 = false;
                    composerMo14944y.mo14936q(137044295);
                    composerMo14944y.mo14933n();
                }
                int i111117 = i5 >> 3;
                m3879c(z5, basicTooltipState, modifier3, function3, composerMo14944y, ((i5 >> 15) & 14) | (i111117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111117 & 896) | ((i5 >> 9) & 7168), 0);
                composerMo14944y.mo14926g();
                if ((i5 & 896) == 256) {
                    z7 = true;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z7) {
                    objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            final BasicTooltipState basicTooltipState2 = basicTooltipState;
                            return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    basicTooltipState2.mo3872a();
                                }
                            };
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            final BasicTooltipState basicTooltipState2 = basicTooltipState;
                            return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    basicTooltipState2.mo3872a();
                                }
                            };
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                EffectsKt.m15217b(basicTooltipState, (Function1) objMo14909L2, composerMo14944y, (i5 >> 6) & 14);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                z8 = z6;
            }
            z9 = z5;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m3885b(Composer composer2, int i111118) {
                        BasicTooltip_androidKt.m3877a(popupPositionProvider, function2, basicTooltipState, modifier4, z8, z9, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m3885b((Composer) obj, ((Number) obj2).intValue());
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
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i10 = 524288;
                    }
                    i5 |= i10;
                }
                if ((i5 & 599187) == 599186) {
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
                        z5 = true;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-868234445, i5, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller114 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller114);
                        objMo14909L = compositionScopedCoroutineScopeCanceller114;
                    }
                    coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    Modifier.Companion companion11118 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyM5080h114 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d114 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e114 = ComposedModifierKt.m16934e(composerMo14944y, companion11118);
                    ComposeUiNode.Companion companion11119 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion11119.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h114, companion11119.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d114, companion11119.m19973e());
                    function2M19970b = companion11119.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e114, companion11119.m19972d());
                    BoxScopeInstance boxScopeInstance114 = BoxScopeInstance.f7298a;
                    if (basicTooltipState.isVisible()) {
                        composerMo14944y.mo14936q(136814616);
                        int i111118 = i5 >> 3;
                        z7 = false;
                        m3878b(popupPositionProvider, basicTooltipState, coroutineScope, z6, function2, composerMo14944y, (i5 & 14) | (i111118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111118 & 7168) | ((i5 << 9) & 57344));
                        composerMo14944y.mo14933n();
                    } else {
                        z7 = false;
                        composerMo14944y.mo14936q(137044295);
                        composerMo14944y.mo14933n();
                    }
                    int i111119 = i5 >> 3;
                    m3879c(z5, basicTooltipState, modifier3, function3, composerMo14944y, ((i5 >> 15) & 14) | (i111119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111119 & 896) | ((i5 >> 9) & 7168), 0);
                    composerMo14944y.mo14926g();
                    if ((i5 & 896) == 256) {
                        z7 = true;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z7) {
                        objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                    @Override // androidx.compose.runtime.DisposableEffectResult
                                    public void dispose() {
                                        basicTooltipState2.mo3872a();
                                    }
                                };
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                    @Override // androidx.compose.runtime.DisposableEffectResult
                                    public void dispose() {
                                        basicTooltipState2.mo3872a();
                                    }
                                };
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15217b(basicTooltipState, (Function1) objMo14909L2, composerMo14944y, (i5 >> 6) & 14);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    z8 = z6;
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
                        z5 = true;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-868234445, i5, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller115 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller115);
                        objMo14909L = compositionScopedCoroutineScopeCanceller115;
                    }
                    coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    Modifier.Companion companion111110 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyM5080h115 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d115 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e115 = ComposedModifierKt.m16934e(composerMo14944y, companion111110);
                    ComposeUiNode.Companion companion111111 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion111111.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h115, companion111111.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d115, companion111111.m19973e());
                    function2M19970b = companion111111.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e115, companion111111.m19972d());
                    BoxScopeInstance boxScopeInstance115 = BoxScopeInstance.f7298a;
                    if (basicTooltipState.isVisible()) {
                        composerMo14944y.mo14936q(136814616);
                        int i1111110 = i5 >> 3;
                        z7 = false;
                        m3878b(popupPositionProvider, basicTooltipState, coroutineScope, z6, function2, composerMo14944y, (i5 & 14) | (i1111110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111110 & 7168) | ((i5 << 9) & 57344));
                        composerMo14944y.mo14933n();
                    } else {
                        z7 = false;
                        composerMo14944y.mo14936q(137044295);
                        composerMo14944y.mo14933n();
                    }
                    int i1111111 = i5 >> 3;
                    m3879c(z5, basicTooltipState, modifier3, function3, composerMo14944y, ((i5 >> 15) & 14) | (i1111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111111 & 896) | ((i5 >> 9) & 7168), 0);
                    composerMo14944y.mo14926g();
                    if ((i5 & 896) == 256) {
                        z7 = true;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z7) {
                        objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                    @Override // androidx.compose.runtime.DisposableEffectResult
                                    public void dispose() {
                                        basicTooltipState2.mo3872a();
                                    }
                                };
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                final BasicTooltipState basicTooltipState2 = basicTooltipState;
                                return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                    @Override // androidx.compose.runtime.DisposableEffectResult
                                    public void dispose() {
                                        basicTooltipState2.mo3872a();
                                    }
                                };
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15217b(basicTooltipState, (Function1) objMo14909L2, composerMo14944y, (i5 >> 6) & 14);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    z8 = z6;
                }
                z9 = z5;
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m3885b(Composer composer2, int i1111112) {
                            BasicTooltip_androidKt.m3877a(popupPositionProvider, function2, basicTooltipState, modifier4, z8, z9, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m3885b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 1572864;
            if ((i5 & 599187) == 599186) {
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
                    z5 = true;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-868234445, i5, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller116 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller116);
                    objMo14909L = compositionScopedCoroutineScopeCanceller116;
                }
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                Modifier.Companion companion111112 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyM5080h116 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d116 = composerMo14944y.mo14923d();
                Modifier modifierM16934e116 = ComposedModifierKt.m16934e(composerMo14944y, companion111112);
                ComposeUiNode.Companion companion111113 = ComposeUiNode.INSTANCE;
                function0M19969a = companion111113.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h116, companion111113.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d116, companion111113.m19973e());
                function2M19970b = companion111113.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e116, companion111113.m19972d());
                BoxScopeInstance boxScopeInstance116 = BoxScopeInstance.f7298a;
                if (basicTooltipState.isVisible()) {
                    composerMo14944y.mo14936q(136814616);
                    int i1111112 = i5 >> 3;
                    z7 = false;
                    m3878b(popupPositionProvider, basicTooltipState, coroutineScope, z6, function2, composerMo14944y, (i5 & 14) | (i1111112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111112 & 7168) | ((i5 << 9) & 57344));
                    composerMo14944y.mo14933n();
                } else {
                    z7 = false;
                    composerMo14944y.mo14936q(137044295);
                    composerMo14944y.mo14933n();
                }
                int i1111113 = i5 >> 3;
                m3879c(z5, basicTooltipState, modifier3, function3, composerMo14944y, ((i5 >> 15) & 14) | (i1111113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111113 & 896) | ((i5 >> 9) & 7168), 0);
                composerMo14944y.mo14926g();
                if ((i5 & 896) == 256) {
                    z7 = true;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z7) {
                    objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            final BasicTooltipState basicTooltipState2 = basicTooltipState;
                            return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    basicTooltipState2.mo3872a();
                                }
                            };
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            final BasicTooltipState basicTooltipState2 = basicTooltipState;
                            return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    basicTooltipState2.mo3872a();
                                }
                            };
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                EffectsKt.m15217b(basicTooltipState, (Function1) objMo14909L2, composerMo14944y, (i5 >> 6) & 14);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                z8 = z6;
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
                    z5 = true;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-868234445, i5, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller117 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller117);
                    objMo14909L = compositionScopedCoroutineScopeCanceller117;
                }
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                Modifier.Companion companion111114 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyM5080h117 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d117 = composerMo14944y.mo14923d();
                Modifier modifierM16934e117 = ComposedModifierKt.m16934e(composerMo14944y, companion111114);
                ComposeUiNode.Companion companion111115 = ComposeUiNode.INSTANCE;
                function0M19969a = companion111115.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h117, companion111115.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d117, companion111115.m19973e());
                function2M19970b = companion111115.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e117, companion111115.m19972d());
                BoxScopeInstance boxScopeInstance117 = BoxScopeInstance.f7298a;
                if (basicTooltipState.isVisible()) {
                    composerMo14944y.mo14936q(136814616);
                    int i1111114 = i5 >> 3;
                    z7 = false;
                    m3878b(popupPositionProvider, basicTooltipState, coroutineScope, z6, function2, composerMo14944y, (i5 & 14) | (i1111114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111114 & 7168) | ((i5 << 9) & 57344));
                    composerMo14944y.mo14933n();
                } else {
                    z7 = false;
                    composerMo14944y.mo14936q(137044295);
                    composerMo14944y.mo14933n();
                }
                int i1111115 = i5 >> 3;
                m3879c(z5, basicTooltipState, modifier3, function3, composerMo14944y, ((i5 >> 15) & 14) | (i1111115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111115 & 896) | ((i5 >> 9) & 7168), 0);
                composerMo14944y.mo14926g();
                if ((i5 & 896) == 256) {
                    z7 = true;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z7) {
                    objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            final BasicTooltipState basicTooltipState2 = basicTooltipState;
                            return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    basicTooltipState2.mo3872a();
                                }
                            };
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            final BasicTooltipState basicTooltipState2 = basicTooltipState;
                            return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    basicTooltipState2.mo3872a();
                                }
                            };
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                EffectsKt.m15217b(basicTooltipState, (Function1) objMo14909L2, composerMo14944y, (i5 >> 6) & 14);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                z8 = z6;
            }
            z9 = z5;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m3885b(Composer composer2, int i1111116) {
                        BasicTooltip_androidKt.m3877a(popupPositionProvider, function2, basicTooltipState, modifier4, z8, z9, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m3885b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 196608;
        z5 = z3;
        if ((i4 & 64) != 0) {
            if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i10 = 524288;
                }
                i5 |= i10;
            }
            if ((i5 & 599187) == 599186) {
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
                    z5 = true;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-868234445, i5, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller118 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller118);
                    objMo14909L = compositionScopedCoroutineScopeCanceller118;
                }
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                Modifier.Companion companion111116 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyM5080h118 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d118 = composerMo14944y.mo14923d();
                Modifier modifierM16934e118 = ComposedModifierKt.m16934e(composerMo14944y, companion111116);
                ComposeUiNode.Companion companion111117 = ComposeUiNode.INSTANCE;
                function0M19969a = companion111117.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h118, companion111117.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d118, companion111117.m19973e());
                function2M19970b = companion111117.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e118, companion111117.m19972d());
                BoxScopeInstance boxScopeInstance118 = BoxScopeInstance.f7298a;
                if (basicTooltipState.isVisible()) {
                    composerMo14944y.mo14936q(136814616);
                    int i1111116 = i5 >> 3;
                    z7 = false;
                    m3878b(popupPositionProvider, basicTooltipState, coroutineScope, z6, function2, composerMo14944y, (i5 & 14) | (i1111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111116 & 7168) | ((i5 << 9) & 57344));
                    composerMo14944y.mo14933n();
                } else {
                    z7 = false;
                    composerMo14944y.mo14936q(137044295);
                    composerMo14944y.mo14933n();
                }
                int i1111117 = i5 >> 3;
                m3879c(z5, basicTooltipState, modifier3, function3, composerMo14944y, ((i5 >> 15) & 14) | (i1111117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111117 & 896) | ((i5 >> 9) & 7168), 0);
                composerMo14944y.mo14926g();
                if ((i5 & 896) == 256) {
                    z7 = true;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z7) {
                    objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            final BasicTooltipState basicTooltipState2 = basicTooltipState;
                            return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    basicTooltipState2.mo3872a();
                                }
                            };
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            final BasicTooltipState basicTooltipState2 = basicTooltipState;
                            return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    basicTooltipState2.mo3872a();
                                }
                            };
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                EffectsKt.m15217b(basicTooltipState, (Function1) objMo14909L2, composerMo14944y, (i5 >> 6) & 14);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                z8 = z6;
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
                    z5 = true;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-868234445, i5, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller119 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller119);
                    objMo14909L = compositionScopedCoroutineScopeCanceller119;
                }
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                Modifier.Companion companion111118 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyM5080h119 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d119 = composerMo14944y.mo14923d();
                Modifier modifierM16934e119 = ComposedModifierKt.m16934e(composerMo14944y, companion111118);
                ComposeUiNode.Companion companion111119 = ComposeUiNode.INSTANCE;
                function0M19969a = companion111119.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h119, companion111119.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d119, companion111119.m19973e());
                function2M19970b = companion111119.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e119, companion111119.m19972d());
                BoxScopeInstance boxScopeInstance119 = BoxScopeInstance.f7298a;
                if (basicTooltipState.isVisible()) {
                    composerMo14944y.mo14936q(136814616);
                    int i1111118 = i5 >> 3;
                    z7 = false;
                    m3878b(popupPositionProvider, basicTooltipState, coroutineScope, z6, function2, composerMo14944y, (i5 & 14) | (i1111118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111118 & 7168) | ((i5 << 9) & 57344));
                    composerMo14944y.mo14933n();
                } else {
                    z7 = false;
                    composerMo14944y.mo14936q(137044295);
                    composerMo14944y.mo14933n();
                }
                int i1111119 = i5 >> 3;
                m3879c(z5, basicTooltipState, modifier3, function3, composerMo14944y, ((i5 >> 15) & 14) | (i1111119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111119 & 896) | ((i5 >> 9) & 7168), 0);
                composerMo14944y.mo14926g();
                if ((i5 & 896) == 256) {
                    z7 = true;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z7) {
                    objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            final BasicTooltipState basicTooltipState2 = basicTooltipState;
                            return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    basicTooltipState2.mo3872a();
                                }
                            };
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            final BasicTooltipState basicTooltipState2 = basicTooltipState;
                            return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    basicTooltipState2.mo3872a();
                                }
                            };
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                EffectsKt.m15217b(basicTooltipState, (Function1) objMo14909L2, composerMo14944y, (i5 >> 6) & 14);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                z8 = z6;
            }
            z9 = z5;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m3885b(Composer composer2, int i11111110) {
                        BasicTooltip_androidKt.m3877a(popupPositionProvider, function2, basicTooltipState, modifier4, z8, z9, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m3885b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 1572864;
        if ((i5 & 599187) == 599186) {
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
                z5 = true;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-868234445, i5, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller1110 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller1110);
                objMo14909L = compositionScopedCoroutineScopeCanceller1110;
            }
            coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
            Modifier.Companion companion1111110 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyM5080h1110 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d1110 = composerMo14944y.mo14923d();
            Modifier modifierM16934e1110 = ComposedModifierKt.m16934e(composerMo14944y, companion1111110);
            ComposeUiNode.Companion companion1111111 = ComposeUiNode.INSTANCE;
            function0M19969a = companion1111111.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5080h1110, companion1111111.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d1110, companion1111111.m19973e());
            function2M19970b = companion1111111.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e1110, companion1111111.m19972d());
            BoxScopeInstance boxScopeInstance1110 = BoxScopeInstance.f7298a;
            if (basicTooltipState.isVisible()) {
                composerMo14944y.mo14936q(136814616);
                int i11111110 = i5 >> 3;
                z7 = false;
                m3878b(popupPositionProvider, basicTooltipState, coroutineScope, z6, function2, composerMo14944y, (i5 & 14) | (i11111110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11111110 & 7168) | ((i5 << 9) & 57344));
                composerMo14944y.mo14933n();
            } else {
                z7 = false;
                composerMo14944y.mo14936q(137044295);
                composerMo14944y.mo14933n();
            }
            int i11111111 = i5 >> 3;
            m3879c(z5, basicTooltipState, modifier3, function3, composerMo14944y, ((i5 >> 15) & 14) | (i11111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11111111 & 896) | ((i5 >> 9) & 7168), 0);
            composerMo14944y.mo14926g();
            if ((i5 & 896) == 256) {
                z7 = true;
            }
            objMo14909L2 = composerMo14944y.mo14909L();
            if (z7) {
                objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                        final BasicTooltipState basicTooltipState2 = basicTooltipState;
                        return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                                basicTooltipState2.mo3872a();
                            }
                        };
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                        final BasicTooltipState basicTooltipState2 = basicTooltipState;
                        return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                                basicTooltipState2.mo3872a();
                            }
                        };
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            EffectsKt.m15217b(basicTooltipState, (Function1) objMo14909L2, composerMo14944y, (i5 >> 6) & 14);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
            z8 = z6;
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
                z5 = true;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-868234445, i5, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller1111 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller1111);
                objMo14909L = compositionScopedCoroutineScopeCanceller1111;
            }
            coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
            Modifier.Companion companion1111112 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyM5080h1111 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d1111 = composerMo14944y.mo14923d();
            Modifier modifierM16934e1111 = ComposedModifierKt.m16934e(composerMo14944y, companion1111112);
            ComposeUiNode.Companion companion1111113 = ComposeUiNode.INSTANCE;
            function0M19969a = companion1111113.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5080h1111, companion1111113.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d1111, companion1111113.m19973e());
            function2M19970b = companion1111113.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e1111, companion1111113.m19972d());
            BoxScopeInstance boxScopeInstance1111 = BoxScopeInstance.f7298a;
            if (basicTooltipState.isVisible()) {
                composerMo14944y.mo14936q(136814616);
                int i11111112 = i5 >> 3;
                z7 = false;
                m3878b(popupPositionProvider, basicTooltipState, coroutineScope, z6, function2, composerMo14944y, (i5 & 14) | (i11111112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11111112 & 7168) | ((i5 << 9) & 57344));
                composerMo14944y.mo14933n();
            } else {
                z7 = false;
                composerMo14944y.mo14936q(137044295);
                composerMo14944y.mo14933n();
            }
            int i11111113 = i5 >> 3;
            m3879c(z5, basicTooltipState, modifier3, function3, composerMo14944y, ((i5 >> 15) & 14) | (i11111113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11111113 & 896) | ((i5 >> 9) & 7168), 0);
            composerMo14944y.mo14926g();
            if ((i5 & 896) == 256) {
                z7 = true;
            }
            objMo14909L2 = composerMo14944y.mo14909L();
            if (z7) {
                objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                        final BasicTooltipState basicTooltipState2 = basicTooltipState;
                        return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                                basicTooltipState2.mo3872a();
                            }
                        };
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                        final BasicTooltipState basicTooltipState2 = basicTooltipState;
                        return new DisposableEffectResult() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                                basicTooltipState2.mo3872a();
                            }
                        };
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            EffectsKt.m15217b(basicTooltipState, (Function1) objMo14909L2, composerMo14944y, (i5 >> 6) & 14);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
            z8 = z6;
        }
        z9 = z5;
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m3885b(Composer composer2, int i11111114) {
                    BasicTooltip_androidKt.m3877a(popupPositionProvider, function2, basicTooltipState, modifier4, z8, z9, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m3885b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m3878b(final PopupPositionProvider popupPositionProvider, final BasicTooltipState basicTooltipState, final CoroutineScope coroutineScope, final boolean z2, final Function2 function2, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(-73658727);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(popupPositionProvider) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14935p(basicTooltipState) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14911N(coroutineScope) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerMo14944y.mo14938s(z2) ? C13781a.f101803n : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerMo14944y.mo14911N(function2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i4 & 9363) == 9362 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-73658727, i4, -1, "androidx.compose.foundation.TooltipPopup (BasicTooltip.android.kt:124)");
            }
            final String strM21601a = StringResources_androidKt.m21601a(R.string.f5986a, composerMo14944y, 0);
            boolean zMo14911N = composerMo14944y.mo14911N(coroutineScope) | ((i4 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new Function0<Unit>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$TooltipPopup$1$1

                    /* JADX INFO: renamed from: androidx.compose.foundation.BasicTooltip_androidKt$TooltipPopup$1$1$1 */
                    /* JADX INFO: loaded from: classes9.dex */
                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                    @DebugMetadata(m151440c = "androidx.compose.foundation.BasicTooltip_androidKt$TooltipPopup$1$1$1", m151441f = "BasicTooltip.android.kt", m151442l = {}, m151443m = "invokeSuspend")
                    static final class C05801 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                        /* JADX INFO: renamed from: l */
                        int f5556l;

                        /* JADX INFO: renamed from: m */
                        final /* synthetic */ BasicTooltipState f5557m;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        C05801(BasicTooltipState basicTooltipState, Continuation continuation) {
                            super(2, continuation);
                            this.f5557m = basicTooltipState;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new C05801(this.f5557m, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                            return ((C05801) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            IntrinsicsKt.m151432f();
                            if (this.f5556l != 0) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.m150695b(obj);
                            this.f5557m.dismiss();
                            return Unit.f175455a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168111invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168111invoke() {
                        if (basicTooltipState.isVisible()) {
                            BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C05801(basicTooltipState, null), 3, null);
                        }
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            AndroidPopup_androidKt.m23823a(popupPositionProvider, (Function0) objMo14909L, new PopupProperties(z2, false, false, false, 14, (DefaultConstructorMarker) null), ComposableLambdaKt.m16516e(-1147839433, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$TooltipPopup$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m3886b(Composer composer2, int i5) {
                    if ((i5 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1147839433, i5, -1, "androidx.compose.foundation.TooltipPopup.<anonymous> (BasicTooltip.android.kt:135)");
                    }
                    Modifier.Companion companion = Modifier.INSTANCE;
                    boolean zMo14935p = composer2.mo14935p(strM21601a);
                    final String str = strM21601a;
                    Object objMo14909L2 = composer2.mo14909L();
                    if (zMo14935p || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        objMo14909L2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$TooltipPopup$2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m3887b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21887g0(semanticsPropertyReceiver, LiveRegionMode.INSTANCE.m21673a());
                                SemanticsPropertiesKt.m21891i0(semanticsPropertyReceiver, str);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m3887b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L2);
                    }
                    Modifier modifierM21748d = SemanticsModifierKt.m21748d(companion, false, (Function1) objMo14909L2, 1, null);
                    Function2 function3 = function2;
                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM21748d);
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
                    function3.invoke(composer2, 0);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m3886b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i4 & 14) | 3072, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$TooltipPopup$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m3888b(Composer composer2, int i5) {
                    BasicTooltip_androidKt.m3878b(popupPositionProvider, basicTooltipState, coroutineScope, z2, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m3888b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m3879c(final boolean z2, final BasicTooltipState basicTooltipState, Modifier modifier, final Function2 function2, Composer composer, final int i3, final int i4) {
        int i5;
        Composer composerMo14944y = composer.mo14944y(1712976033);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14938s(z2) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((2 & i4) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14935p(basicTooltipState) ? 32 : 16;
        }
        int i6 = i4 & 4;
        if (i6 != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14935p(modifier) ? 256 : 128;
        }
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i5 |= composerMo14944y.mo14911N(function2) ? C13781a.f101803n : 1024;
        }
        if ((i5 & 1171) == 1170 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (i6 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1712976033, i5, -1, "androidx.compose.foundation.WrappedAnchor (BasicTooltip.android.kt:107)");
            }
            Object objMo14909L = composerMo14944y.mo14909L();
            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller);
                objMo14909L = compositionScopedCoroutineScopeCanceller;
            }
            Modifier modifierM3882f = m3882f(m3883g(modifier, z2, basicTooltipState), StringResources_androidKt.m21601a(R.string.f5987b, composerMo14944y, 0), z2, basicTooltipState, ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope());
            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM3882f);
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            Composer composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
            Function2 function2M19970b = companion.m19970b();
            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
            function2.invoke(composerMo14944y, Integer.valueOf((i5 >> 9) & 14));
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        final Modifier modifier2 = modifier;
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$WrappedAnchor$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m3889b(Composer composer2, int i7) {
                    BasicTooltip_androidKt.m3879c(z2, basicTooltipState, modifier2, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m3889b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: f */
    private static final Modifier m3882f(Modifier modifier, final String str, boolean z2, final BasicTooltipState basicTooltipState, final CoroutineScope coroutineScope) {
        return z2 ? SemanticsModifierKt.m21747c(modifier, true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$anchorSemantics$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m3890b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                String str2 = str;
                final CoroutineScope coroutineScope2 = coroutineScope;
                final BasicTooltipState basicTooltipState2 = basicTooltipState;
                SemanticsPropertiesKt.m21846C(semanticsPropertyReceiver, str2, new Function0<Boolean>() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$anchorSemantics$1.1

                    /* JADX INFO: renamed from: androidx.compose.foundation.BasicTooltip_androidKt$anchorSemantics$1$1$1, reason: invalid class name */
                    /* JADX INFO: loaded from: classes12.dex */
                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                    @DebugMetadata(m151440c = "androidx.compose.foundation.BasicTooltip_androidKt$anchorSemantics$1$1$1", m151441f = "BasicTooltip.android.kt", m151442l = {216}, m151443m = "invokeSuspend")
                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                        /* JADX INFO: renamed from: l */
                        int f5578l;

                        /* JADX INFO: renamed from: m */
                        final /* synthetic */ BasicTooltipState f5579m;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        AnonymousClass1(BasicTooltipState basicTooltipState, Continuation continuation) {
                            super(2, continuation);
                            this.f5579m = basicTooltipState;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new AnonymousClass1(this.f5579m, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            Object objF = IntrinsicsKt.m151432f();
                            int i3 = this.f5578l;
                            if (i3 == 0) {
                                ResultKt.m150695b(obj);
                                BasicTooltipState basicTooltipState = this.f5579m;
                                this.f5578l = 1;
                                if (AbstractC0597a.m4257a(basicTooltipState, null, this, 1, null) == objF) {
                                    return objF;
                                }
                            } else {
                                if (i3 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.m150695b(obj);
                            }
                            return Unit.f175455a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Boolean invoke() {
                        BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(basicTooltipState2, null), 3, null);
                        return Boolean.TRUE;
                    }
                });
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m3890b((SemanticsPropertyReceiver) obj);
                return Unit.f175455a;
            }
        }) : modifier;
    }

    /* JADX INFO: renamed from: g */
    private static final Modifier m3883g(Modifier modifier, boolean z2, BasicTooltipState basicTooltipState) {
        return z2 ? SuspendingPointerInputFilterKt.m19501d(SuspendingPointerInputFilterKt.m19501d(modifier, basicTooltipState, new BasicTooltip_androidKt$handleGestures$1(basicTooltipState, null)), basicTooltipState, new BasicTooltip_androidKt$handleGestures$2(basicTooltipState, null)) : modifier;
    }
}
