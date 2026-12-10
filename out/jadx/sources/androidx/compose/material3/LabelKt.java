package androidx.compose.material3;

import androidx.compose.foundation.MutatorMutex;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.material3.internal.BasicTooltipKt;
import androidx.compose.material3.internal.BasicTooltip_androidKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.window.PopupPositionProvider;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a`\u0010\u000e\u001a\u00020\u00022\u001c\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003¢\u0006\u0002\b\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0011\u0010\r\u001a\r\u0012\u0004\u0012\u00020\u00020\f¢\u0006\u0002\b\u0003H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a'\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lkotlin/Function1;", "Landroidx/compose/material3/TooltipScope;", "", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "label", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "", "isPersistent", "Lkotlin/Function0;", "content", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/interaction/MutableInteractionSource;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "enabled", "Landroidx/compose/material3/TooltipState;", "state", "a", "(ZLandroidx/compose/material3/TooltipState;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;I)V", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LabelKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m11930a(final boolean z2, final TooltipState tooltipState, final MutableInteractionSource mutableInteractionSource, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(-627258109);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14938s(z2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= (i3 & 64) == 0 ? composerMo14944y.mo14935p(tooltipState) : composerMo14944y.mo14911N(tooltipState) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14935p(mutableInteractionSource) ? 256 : 128;
        }
        if ((i4 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-627258109, i4, -1, "androidx.compose.material3.HandleInteractions (Label.kt:108)");
            }
            if (z2) {
                boolean z3 = false;
                boolean z4 = (i4 & 896) == 256;
                if ((i4 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32 || ((i4 & 64) != 0 && composerMo14944y.mo14911N(tooltipState))) {
                    z3 = true;
                }
                boolean z5 = z4 | z3;
                Object objMo14909L = composerMo14944y.mo14909L();
                if (z5 || objMo14909L == Composer.INSTANCE.m14946a()) {
                    objMo14909L = new LabelKt$HandleInteractions$1$1(mutableInteractionSource, tooltipState, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                EffectsKt.m15220e(mutableInteractionSource, (Function2) objMo14909L, composerMo14944y, (i4 >> 6) & 14);
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$HandleInteractions$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11934b(Composer composer2, int i5) {
                    LabelKt.m11930a(z2, tooltipState, mutableInteractionSource, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11934b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0046  */
    /* JADX WARN: Code duplicated, block: B:28:0x004b  */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0057  */
    /* JADX WARN: Code duplicated, block: B:33:0x005a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Code duplicated, block: B:39:0x0066  */
    /* JADX WARN: Code duplicated, block: B:41:0x006a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0072  */
    /* JADX WARN: Code duplicated, block: B:44:0x0075  */
    /* JADX WARN: Code duplicated, block: B:48:0x007c  */
    /* JADX WARN: Code duplicated, block: B:49:0x007f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0083  */
    /* JADX WARN: Code duplicated, block: B:53:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0095  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:67:0x00af  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:80:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:87:0x0109  */
    /* JADX WARN: Code duplicated, block: B:90:0x0119  */
    /* JADX WARN: Code duplicated, block: B:93:0x0142  */
    /* JADX WARN: Code duplicated, block: B:96:0x0157  */
    /* JADX WARN: Code duplicated, block: B:99:0x01a8  */
    /* JADX INFO: renamed from: b */
    public static final void m11931b(final Function3 function3, Modifier modifier, MutableInteractionSource mutableInteractionSource, boolean z2, final Function2 function2, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        MutableInteractionSource mutableInteractionSource2;
        int i7;
        int i8;
        boolean z3;
        int i9;
        int i10;
        Modifier modifier3;
        MutableInteractionSource mutableInteractionSource3;
        boolean z4;
        MutableInteractionSource mutableInteractionSource4;
        TooltipState tooltipStateM13707a;
        final Ref.ObjectRef objectRef;
        Object objMo14909L;
        Composer.Companion companion;
        Object objMo14909L2;
        final MutableInteractionSource mutableInteractionSource5;
        final boolean z5;
        Object objMo14909L3;
        Object objMo14909L4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-544399326);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(function3) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i11 = i4 & 2;
        if (i11 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 384) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 8;
                if (i8 != 0) {
                    if ((i3 & 3072) == 0) {
                        z3 = z2;
                        if (composerMo14944y.mo14938s(z3)) {
                            i9 = C13781a.f101803n;
                        } else {
                            i9 = 1024;
                        }
                        i5 |= i9;
                    }
                    if ((i4 & 16) != 0) {
                        i5 |= 24576;
                    } else if ((i3 & 24576) == 0) {
                        if (composerMo14944y.mo14911N(function2)) {
                            i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i10 = Segment.SIZE;
                        }
                        i5 |= i10;
                    }
                    if ((i5 & 9363) == 9362 || !composerMo14944y.mo14921b()) {
                        if (i11 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if (i8 != 0) {
                            z4 = false;
                        } else {
                            z4 = z3;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-544399326, i5, -1, "androidx.compose.material3.Label (Label.kt:70)");
                        }
                        composerMo14944y.mo14936q(519104973);
                        if (mutableInteractionSource3 == null) {
                            objMo14909L4 = composerMo14944y.mo14909L();
                            if (objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                objMo14909L4 = InteractionSourceKt.m4968a();
                                composerMo14944y.mo14902E(objMo14909L4);
                            }
                            mutableInteractionSource4 = (MutableInteractionSource) objMo14909L4;
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource3;
                        }
                        composerMo14944y.mo14933n();
                        PopupPositionProvider popupPositionProviderM13371f = TooltipDefaults.f21825a.m13371f(0.0f, composerMo14944y, 48, 1);
                        if (z4) {
                            composerMo14944y.mo14936q(-1087377900);
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new LabelStateImpl(false, false, 3, null);
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            tooltipStateM13707a = (LabelStateImpl) objMo14909L3;
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(519114025);
                            tooltipStateM13707a = BasicTooltipKt.m13707a(false, false, new MutatorMutex(), composerMo14944y, 0, 3);
                            composerMo14944y.mo14933n();
                        }
                        TooltipState tooltipState = tooltipStateM13707a;
                        objectRef = new Ref.ObjectRef();
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        objectRef.f175969b = (MutableState) objMo14909L;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = new TooltipScopeImpl(new Function0<LayoutCoordinates>() { // from class: androidx.compose.material3.LabelKt$Label$scope$1$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final LayoutCoordinates invoke() {
                                    return (LayoutCoordinates) ((MutableState) objectRef.f175969b).getValue();
                                }
                            });
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        final TooltipScopeImpl tooltipScopeImpl = (TooltipScopeImpl) objMo14909L2;
                        BasicTooltip_androidKt.m13711a(popupPositionProviderM13371f, ComposableLambdaKt.m16516e(784196780, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11935b(Composer composer2, int i12) {
                                if ((i12 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(784196780, i12, -1, "androidx.compose.material3.Label.<anonymous> (Label.kt:88)");
                                }
                                function3.invoke(tooltipScopeImpl, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11935b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), tooltipState, modifier3, false, false, ComposableLambdaKt.m16516e(1950723216, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$wrappedContent$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11938b(Composer composer2, int i12) {
                                if ((i12 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1950723216, i12, -1, "androidx.compose.material3.Label.<anonymous> (Label.kt:83)");
                                }
                                Modifier.Companion companion2 = Modifier.INSTANCE;
                                final Ref.ObjectRef objectRef2 = objectRef;
                                Modifier modifierM19765a = OnGloballyPositionedModifierKt.m19765a(companion2, new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$wrappedContent$1.1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11939b(LayoutCoordinates layoutCoordinates) {
                                        ((MutableState) objectRef2.f175969b).setValue(layoutCoordinates);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11939b((LayoutCoordinates) obj);
                                        return Unit.f175455a;
                                    }
                                });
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
                                m11938b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, ((i5 << 6) & 7168) | 1794096, 0);
                        m11930a(!z4, tooltipState, mutableInteractionSource4, composerMo14944y, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier2 = modifier3;
                        mutableInteractionSource5 = mutableInteractionSource3;
                        z5 = z4;
                    } else {
                        composerMo14944y.mo14930k();
                        mutableInteractionSource5 = mutableInteractionSource2;
                        z5 = z3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier4 = modifier2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11936b(Composer composer2, int i12) {
                                LabelKt.m11931b(function3, modifier4, mutableInteractionSource5, z5, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11936b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 3072;
                z3 = z2;
                if ((i4 & 16) != 0) {
                    i5 |= 24576;
                } else if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i10 = Segment.SIZE;
                    }
                    i5 |= i10;
                }
                if ((i5 & 9363) == 9362) {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    } else {
                        z4 = z3;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-544399326, i5, -1, "androidx.compose.material3.Label (Label.kt:70)");
                    }
                    composerMo14944y.mo14936q(519104973);
                    if (mutableInteractionSource3 == null) {
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            objMo14909L4 = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        mutableInteractionSource4 = (MutableInteractionSource) objMo14909L4;
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource3;
                    }
                    composerMo14944y.mo14933n();
                    PopupPositionProvider popupPositionProviderM13371f2 = TooltipDefaults.f21825a.m13371f(0.0f, composerMo14944y, 48, 1);
                    if (z4) {
                        composerMo14944y.mo14936q(-1087377900);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new LabelStateImpl(false, false, 3, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        tooltipStateM13707a = (LabelStateImpl) objMo14909L3;
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(519114025);
                        tooltipStateM13707a = BasicTooltipKt.m13707a(false, false, new MutatorMutex(), composerMo14944y, 0, 3);
                        composerMo14944y.mo14933n();
                    }
                    TooltipState tooltipState2 = tooltipStateM13707a;
                    objectRef = new Ref.ObjectRef();
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    objectRef.f175969b = (MutableState) objMo14909L;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new TooltipScopeImpl(new Function0<LayoutCoordinates>() { // from class: androidx.compose.material3.LabelKt$Label$scope$1$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final LayoutCoordinates invoke() {
                                return (LayoutCoordinates) ((MutableState) objectRef.f175969b).getValue();
                            }
                        });
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final TooltipScopeImpl tooltipScopeImpl2 = (TooltipScopeImpl) objMo14909L2;
                    BasicTooltip_androidKt.m13711a(popupPositionProviderM13371f2, ComposableLambdaKt.m16516e(784196780, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11935b(Composer composer2, int i12) {
                            if ((i12 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(784196780, i12, -1, "androidx.compose.material3.Label.<anonymous> (Label.kt:88)");
                            }
                            function3.invoke(tooltipScopeImpl2, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11935b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), tooltipState2, modifier3, false, false, ComposableLambdaKt.m16516e(1950723216, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$wrappedContent$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11938b(Composer composer2, int i12) {
                            if ((i12 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1950723216, i12, -1, "androidx.compose.material3.Label.<anonymous> (Label.kt:83)");
                            }
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            final Ref.ObjectRef objectRef2 = objectRef;
                            Modifier modifierM19765a = OnGloballyPositionedModifierKt.m19765a(companion2, new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$wrappedContent$1.1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11939b(LayoutCoordinates layoutCoordinates) {
                                    ((MutableState) objectRef2.f175969b).setValue(layoutCoordinates);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11939b((LayoutCoordinates) obj);
                                    return Unit.f175455a;
                                }
                            });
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
                            m11938b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i5 << 6) & 7168) | 1794096, 0);
                    m11930a(!z4, tooltipState2, mutableInteractionSource4, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier3;
                    mutableInteractionSource5 = mutableInteractionSource3;
                    z5 = z4;
                } else {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    } else {
                        z4 = z3;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-544399326, i5, -1, "androidx.compose.material3.Label (Label.kt:70)");
                    }
                    composerMo14944y.mo14936q(519104973);
                    if (mutableInteractionSource3 == null) {
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            objMo14909L4 = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        mutableInteractionSource4 = (MutableInteractionSource) objMo14909L4;
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource3;
                    }
                    composerMo14944y.mo14933n();
                    PopupPositionProvider popupPositionProviderM13371f3 = TooltipDefaults.f21825a.m13371f(0.0f, composerMo14944y, 48, 1);
                    if (z4) {
                        composerMo14944y.mo14936q(-1087377900);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new LabelStateImpl(false, false, 3, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        tooltipStateM13707a = (LabelStateImpl) objMo14909L3;
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(519114025);
                        tooltipStateM13707a = BasicTooltipKt.m13707a(false, false, new MutatorMutex(), composerMo14944y, 0, 3);
                        composerMo14944y.mo14933n();
                    }
                    TooltipState tooltipState3 = tooltipStateM13707a;
                    objectRef = new Ref.ObjectRef();
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    objectRef.f175969b = (MutableState) objMo14909L;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new TooltipScopeImpl(new Function0<LayoutCoordinates>() { // from class: androidx.compose.material3.LabelKt$Label$scope$1$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final LayoutCoordinates invoke() {
                                return (LayoutCoordinates) ((MutableState) objectRef.f175969b).getValue();
                            }
                        });
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final TooltipScopeImpl tooltipScopeImpl3 = (TooltipScopeImpl) objMo14909L2;
                    BasicTooltip_androidKt.m13711a(popupPositionProviderM13371f3, ComposableLambdaKt.m16516e(784196780, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11935b(Composer composer2, int i12) {
                            if ((i12 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(784196780, i12, -1, "androidx.compose.material3.Label.<anonymous> (Label.kt:88)");
                            }
                            function3.invoke(tooltipScopeImpl3, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11935b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), tooltipState3, modifier3, false, false, ComposableLambdaKt.m16516e(1950723216, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$wrappedContent$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11938b(Composer composer2, int i12) {
                            if ((i12 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1950723216, i12, -1, "androidx.compose.material3.Label.<anonymous> (Label.kt:83)");
                            }
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            final Ref.ObjectRef objectRef2 = objectRef;
                            Modifier modifierM19765a = OnGloballyPositionedModifierKt.m19765a(companion2, new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$wrappedContent$1.1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11939b(LayoutCoordinates layoutCoordinates) {
                                    ((MutableState) objectRef2.f175969b).setValue(layoutCoordinates);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11939b((LayoutCoordinates) obj);
                                    return Unit.f175455a;
                                }
                            });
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
                            m11938b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i5 << 6) & 7168) | 1794096, 0);
                    m11930a(!z4, tooltipState3, mutableInteractionSource4, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier3;
                    mutableInteractionSource5 = mutableInteractionSource3;
                    z5 = z4;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier5 = modifier2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11936b(Composer composer2, int i12) {
                            LabelKt.m11931b(function3, modifier5, mutableInteractionSource5, z5, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11936b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            mutableInteractionSource2 = mutableInteractionSource;
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                if ((i4 & 16) != 0) {
                    i5 |= 24576;
                } else if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i10 = Segment.SIZE;
                    }
                    i5 |= i10;
                }
                if ((i5 & 9363) == 9362) {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    } else {
                        z4 = z3;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-544399326, i5, -1, "androidx.compose.material3.Label (Label.kt:70)");
                    }
                    composerMo14944y.mo14936q(519104973);
                    if (mutableInteractionSource3 == null) {
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            objMo14909L4 = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        mutableInteractionSource4 = (MutableInteractionSource) objMo14909L4;
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource3;
                    }
                    composerMo14944y.mo14933n();
                    PopupPositionProvider popupPositionProviderM13371f4 = TooltipDefaults.f21825a.m13371f(0.0f, composerMo14944y, 48, 1);
                    if (z4) {
                        composerMo14944y.mo14936q(-1087377900);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new LabelStateImpl(false, false, 3, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        tooltipStateM13707a = (LabelStateImpl) objMo14909L3;
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(519114025);
                        tooltipStateM13707a = BasicTooltipKt.m13707a(false, false, new MutatorMutex(), composerMo14944y, 0, 3);
                        composerMo14944y.mo14933n();
                    }
                    TooltipState tooltipState4 = tooltipStateM13707a;
                    objectRef = new Ref.ObjectRef();
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    objectRef.f175969b = (MutableState) objMo14909L;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new TooltipScopeImpl(new Function0<LayoutCoordinates>() { // from class: androidx.compose.material3.LabelKt$Label$scope$1$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final LayoutCoordinates invoke() {
                                return (LayoutCoordinates) ((MutableState) objectRef.f175969b).getValue();
                            }
                        });
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final TooltipScopeImpl tooltipScopeImpl4 = (TooltipScopeImpl) objMo14909L2;
                    BasicTooltip_androidKt.m13711a(popupPositionProviderM13371f4, ComposableLambdaKt.m16516e(784196780, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11935b(Composer composer2, int i12) {
                            if ((i12 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(784196780, i12, -1, "androidx.compose.material3.Label.<anonymous> (Label.kt:88)");
                            }
                            function3.invoke(tooltipScopeImpl4, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11935b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), tooltipState4, modifier3, false, false, ComposableLambdaKt.m16516e(1950723216, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$wrappedContent$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11938b(Composer composer2, int i12) {
                            if ((i12 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1950723216, i12, -1, "androidx.compose.material3.Label.<anonymous> (Label.kt:83)");
                            }
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            final Ref.ObjectRef objectRef2 = objectRef;
                            Modifier modifierM19765a = OnGloballyPositionedModifierKt.m19765a(companion2, new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$wrappedContent$1.1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11939b(LayoutCoordinates layoutCoordinates) {
                                    ((MutableState) objectRef2.f175969b).setValue(layoutCoordinates);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11939b((LayoutCoordinates) obj);
                                    return Unit.f175455a;
                                }
                            });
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
                            m11938b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i5 << 6) & 7168) | 1794096, 0);
                    m11930a(!z4, tooltipState4, mutableInteractionSource4, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier3;
                    mutableInteractionSource5 = mutableInteractionSource3;
                    z5 = z4;
                } else {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    } else {
                        z4 = z3;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-544399326, i5, -1, "androidx.compose.material3.Label (Label.kt:70)");
                    }
                    composerMo14944y.mo14936q(519104973);
                    if (mutableInteractionSource3 == null) {
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            objMo14909L4 = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        mutableInteractionSource4 = (MutableInteractionSource) objMo14909L4;
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource3;
                    }
                    composerMo14944y.mo14933n();
                    PopupPositionProvider popupPositionProviderM13371f5 = TooltipDefaults.f21825a.m13371f(0.0f, composerMo14944y, 48, 1);
                    if (z4) {
                        composerMo14944y.mo14936q(-1087377900);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new LabelStateImpl(false, false, 3, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        tooltipStateM13707a = (LabelStateImpl) objMo14909L3;
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(519114025);
                        tooltipStateM13707a = BasicTooltipKt.m13707a(false, false, new MutatorMutex(), composerMo14944y, 0, 3);
                        composerMo14944y.mo14933n();
                    }
                    TooltipState tooltipState5 = tooltipStateM13707a;
                    objectRef = new Ref.ObjectRef();
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    objectRef.f175969b = (MutableState) objMo14909L;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new TooltipScopeImpl(new Function0<LayoutCoordinates>() { // from class: androidx.compose.material3.LabelKt$Label$scope$1$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final LayoutCoordinates invoke() {
                                return (LayoutCoordinates) ((MutableState) objectRef.f175969b).getValue();
                            }
                        });
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final TooltipScopeImpl tooltipScopeImpl5 = (TooltipScopeImpl) objMo14909L2;
                    BasicTooltip_androidKt.m13711a(popupPositionProviderM13371f5, ComposableLambdaKt.m16516e(784196780, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11935b(Composer composer2, int i12) {
                            if ((i12 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(784196780, i12, -1, "androidx.compose.material3.Label.<anonymous> (Label.kt:88)");
                            }
                            function3.invoke(tooltipScopeImpl5, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11935b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), tooltipState5, modifier3, false, false, ComposableLambdaKt.m16516e(1950723216, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$wrappedContent$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11938b(Composer composer2, int i12) {
                            if ((i12 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1950723216, i12, -1, "androidx.compose.material3.Label.<anonymous> (Label.kt:83)");
                            }
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            final Ref.ObjectRef objectRef2 = objectRef;
                            Modifier modifierM19765a = OnGloballyPositionedModifierKt.m19765a(companion2, new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$wrappedContent$1.1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11939b(LayoutCoordinates layoutCoordinates) {
                                    ((MutableState) objectRef2.f175969b).setValue(layoutCoordinates);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11939b((LayoutCoordinates) obj);
                                    return Unit.f175455a;
                                }
                            });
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
                            m11938b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i5 << 6) & 7168) | 1794096, 0);
                    m11930a(!z4, tooltipState5, mutableInteractionSource4, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier3;
                    mutableInteractionSource5 = mutableInteractionSource3;
                    z5 = z4;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier6 = modifier2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11936b(Composer composer2, int i12) {
                            LabelKt.m11931b(function3, modifier6, mutableInteractionSource5, z5, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11936b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            z3 = z2;
            if ((i4 & 16) != 0) {
                i5 |= 24576;
            } else if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i10 = Segment.SIZE;
                }
                i5 |= i10;
            }
            if ((i5 & 9363) == 9362) {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (i8 != 0) {
                    z4 = false;
                } else {
                    z4 = z3;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-544399326, i5, -1, "androidx.compose.material3.Label (Label.kt:70)");
                }
                composerMo14944y.mo14936q(519104973);
                if (mutableInteractionSource3 == null) {
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (objMo14909L4 == Composer.INSTANCE.m14946a()) {
                        objMo14909L4 = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    mutableInteractionSource4 = (MutableInteractionSource) objMo14909L4;
                } else {
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                composerMo14944y.mo14933n();
                PopupPositionProvider popupPositionProviderM13371f6 = TooltipDefaults.f21825a.m13371f(0.0f, composerMo14944y, 48, 1);
                if (z4) {
                    composerMo14944y.mo14936q(-1087377900);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                        objMo14909L3 = new LabelStateImpl(false, false, 3, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    tooltipStateM13707a = (LabelStateImpl) objMo14909L3;
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(519114025);
                    tooltipStateM13707a = BasicTooltipKt.m13707a(false, false, new MutatorMutex(), composerMo14944y, 0, 3);
                    composerMo14944y.mo14933n();
                }
                TooltipState tooltipState6 = tooltipStateM13707a;
                objectRef = new Ref.ObjectRef();
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                objectRef.f175969b = (MutableState) objMo14909L;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new TooltipScopeImpl(new Function0<LayoutCoordinates>() { // from class: androidx.compose.material3.LabelKt$Label$scope$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final LayoutCoordinates invoke() {
                            return (LayoutCoordinates) ((MutableState) objectRef.f175969b).getValue();
                        }
                    });
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                final TooltipScopeImpl tooltipScopeImpl6 = (TooltipScopeImpl) objMo14909L2;
                BasicTooltip_androidKt.m13711a(popupPositionProviderM13371f6, ComposableLambdaKt.m16516e(784196780, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11935b(Composer composer2, int i12) {
                        if ((i12 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(784196780, i12, -1, "androidx.compose.material3.Label.<anonymous> (Label.kt:88)");
                        }
                        function3.invoke(tooltipScopeImpl6, composer2, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11935b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), tooltipState6, modifier3, false, false, ComposableLambdaKt.m16516e(1950723216, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$wrappedContent$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11938b(Composer composer2, int i12) {
                        if ((i12 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1950723216, i12, -1, "androidx.compose.material3.Label.<anonymous> (Label.kt:83)");
                        }
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        final Ref.ObjectRef objectRef2 = objectRef;
                        Modifier modifierM19765a = OnGloballyPositionedModifierKt.m19765a(companion2, new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$wrappedContent$1.1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11939b(LayoutCoordinates layoutCoordinates) {
                                ((MutableState) objectRef2.f175969b).setValue(layoutCoordinates);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m11939b((LayoutCoordinates) obj);
                                return Unit.f175455a;
                            }
                        });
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
                        m11938b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i5 << 6) & 7168) | 1794096, 0);
                m11930a(!z4, tooltipState6, mutableInteractionSource4, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier3;
                mutableInteractionSource5 = mutableInteractionSource3;
                z5 = z4;
            } else {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (i8 != 0) {
                    z4 = false;
                } else {
                    z4 = z3;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-544399326, i5, -1, "androidx.compose.material3.Label (Label.kt:70)");
                }
                composerMo14944y.mo14936q(519104973);
                if (mutableInteractionSource3 == null) {
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (objMo14909L4 == Composer.INSTANCE.m14946a()) {
                        objMo14909L4 = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    mutableInteractionSource4 = (MutableInteractionSource) objMo14909L4;
                } else {
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                composerMo14944y.mo14933n();
                PopupPositionProvider popupPositionProviderM13371f7 = TooltipDefaults.f21825a.m13371f(0.0f, composerMo14944y, 48, 1);
                if (z4) {
                    composerMo14944y.mo14936q(-1087377900);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                        objMo14909L3 = new LabelStateImpl(false, false, 3, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    tooltipStateM13707a = (LabelStateImpl) objMo14909L3;
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(519114025);
                    tooltipStateM13707a = BasicTooltipKt.m13707a(false, false, new MutatorMutex(), composerMo14944y, 0, 3);
                    composerMo14944y.mo14933n();
                }
                TooltipState tooltipState7 = tooltipStateM13707a;
                objectRef = new Ref.ObjectRef();
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                objectRef.f175969b = (MutableState) objMo14909L;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new TooltipScopeImpl(new Function0<LayoutCoordinates>() { // from class: androidx.compose.material3.LabelKt$Label$scope$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final LayoutCoordinates invoke() {
                            return (LayoutCoordinates) ((MutableState) objectRef.f175969b).getValue();
                        }
                    });
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                final TooltipScopeImpl tooltipScopeImpl7 = (TooltipScopeImpl) objMo14909L2;
                BasicTooltip_androidKt.m13711a(popupPositionProviderM13371f7, ComposableLambdaKt.m16516e(784196780, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11935b(Composer composer2, int i12) {
                        if ((i12 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(784196780, i12, -1, "androidx.compose.material3.Label.<anonymous> (Label.kt:88)");
                        }
                        function3.invoke(tooltipScopeImpl7, composer2, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11935b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), tooltipState7, modifier3, false, false, ComposableLambdaKt.m16516e(1950723216, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$wrappedContent$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11938b(Composer composer2, int i12) {
                        if ((i12 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1950723216, i12, -1, "androidx.compose.material3.Label.<anonymous> (Label.kt:83)");
                        }
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        final Ref.ObjectRef objectRef2 = objectRef;
                        Modifier modifierM19765a = OnGloballyPositionedModifierKt.m19765a(companion2, new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$wrappedContent$1.1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11939b(LayoutCoordinates layoutCoordinates) {
                                ((MutableState) objectRef2.f175969b).setValue(layoutCoordinates);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m11939b((LayoutCoordinates) obj);
                                return Unit.f175455a;
                            }
                        });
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
                        m11938b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i5 << 6) & 7168) | 1794096, 0);
                m11930a(!z4, tooltipState7, mutableInteractionSource4, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier3;
                mutableInteractionSource5 = mutableInteractionSource3;
                z5 = z4;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier7 = modifier2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11936b(Composer composer2, int i12) {
                        LabelKt.m11931b(function3, modifier7, mutableInteractionSource5, z5, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11936b((Composer) obj, ((Number) obj2).intValue());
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
                mutableInteractionSource2 = mutableInteractionSource;
                if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                if ((i4 & 16) != 0) {
                    i5 |= 24576;
                } else if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i10 = Segment.SIZE;
                    }
                    i5 |= i10;
                }
                if ((i5 & 9363) == 9362) {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    } else {
                        z4 = z3;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-544399326, i5, -1, "androidx.compose.material3.Label (Label.kt:70)");
                    }
                    composerMo14944y.mo14936q(519104973);
                    if (mutableInteractionSource3 == null) {
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            objMo14909L4 = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        mutableInteractionSource4 = (MutableInteractionSource) objMo14909L4;
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource3;
                    }
                    composerMo14944y.mo14933n();
                    PopupPositionProvider popupPositionProviderM13371f8 = TooltipDefaults.f21825a.m13371f(0.0f, composerMo14944y, 48, 1);
                    if (z4) {
                        composerMo14944y.mo14936q(-1087377900);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new LabelStateImpl(false, false, 3, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        tooltipStateM13707a = (LabelStateImpl) objMo14909L3;
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(519114025);
                        tooltipStateM13707a = BasicTooltipKt.m13707a(false, false, new MutatorMutex(), composerMo14944y, 0, 3);
                        composerMo14944y.mo14933n();
                    }
                    TooltipState tooltipState8 = tooltipStateM13707a;
                    objectRef = new Ref.ObjectRef();
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    objectRef.f175969b = (MutableState) objMo14909L;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new TooltipScopeImpl(new Function0<LayoutCoordinates>() { // from class: androidx.compose.material3.LabelKt$Label$scope$1$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final LayoutCoordinates invoke() {
                                return (LayoutCoordinates) ((MutableState) objectRef.f175969b).getValue();
                            }
                        });
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final TooltipScopeImpl tooltipScopeImpl8 = (TooltipScopeImpl) objMo14909L2;
                    BasicTooltip_androidKt.m13711a(popupPositionProviderM13371f8, ComposableLambdaKt.m16516e(784196780, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11935b(Composer composer2, int i12) {
                            if ((i12 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(784196780, i12, -1, "androidx.compose.material3.Label.<anonymous> (Label.kt:88)");
                            }
                            function3.invoke(tooltipScopeImpl8, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11935b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), tooltipState8, modifier3, false, false, ComposableLambdaKt.m16516e(1950723216, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$wrappedContent$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11938b(Composer composer2, int i12) {
                            if ((i12 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1950723216, i12, -1, "androidx.compose.material3.Label.<anonymous> (Label.kt:83)");
                            }
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            final Ref.ObjectRef objectRef2 = objectRef;
                            Modifier modifierM19765a = OnGloballyPositionedModifierKt.m19765a(companion2, new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$wrappedContent$1.1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11939b(LayoutCoordinates layoutCoordinates) {
                                    ((MutableState) objectRef2.f175969b).setValue(layoutCoordinates);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11939b((LayoutCoordinates) obj);
                                    return Unit.f175455a;
                                }
                            });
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
                            m11938b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i5 << 6) & 7168) | 1794096, 0);
                    m11930a(!z4, tooltipState8, mutableInteractionSource4, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier3;
                    mutableInteractionSource5 = mutableInteractionSource3;
                    z5 = z4;
                } else {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (i8 != 0) {
                        z4 = false;
                    } else {
                        z4 = z3;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-544399326, i5, -1, "androidx.compose.material3.Label (Label.kt:70)");
                    }
                    composerMo14944y.mo14936q(519104973);
                    if (mutableInteractionSource3 == null) {
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            objMo14909L4 = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        mutableInteractionSource4 = (MutableInteractionSource) objMo14909L4;
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource3;
                    }
                    composerMo14944y.mo14933n();
                    PopupPositionProvider popupPositionProviderM13371f9 = TooltipDefaults.f21825a.m13371f(0.0f, composerMo14944y, 48, 1);
                    if (z4) {
                        composerMo14944y.mo14936q(-1087377900);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new LabelStateImpl(false, false, 3, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        tooltipStateM13707a = (LabelStateImpl) objMo14909L3;
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(519114025);
                        tooltipStateM13707a = BasicTooltipKt.m13707a(false, false, new MutatorMutex(), composerMo14944y, 0, 3);
                        composerMo14944y.mo14933n();
                    }
                    TooltipState tooltipState9 = tooltipStateM13707a;
                    objectRef = new Ref.ObjectRef();
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    objectRef.f175969b = (MutableState) objMo14909L;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new TooltipScopeImpl(new Function0<LayoutCoordinates>() { // from class: androidx.compose.material3.LabelKt$Label$scope$1$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final LayoutCoordinates invoke() {
                                return (LayoutCoordinates) ((MutableState) objectRef.f175969b).getValue();
                            }
                        });
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final TooltipScopeImpl tooltipScopeImpl9 = (TooltipScopeImpl) objMo14909L2;
                    BasicTooltip_androidKt.m13711a(popupPositionProviderM13371f9, ComposableLambdaKt.m16516e(784196780, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11935b(Composer composer2, int i12) {
                            if ((i12 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(784196780, i12, -1, "androidx.compose.material3.Label.<anonymous> (Label.kt:88)");
                            }
                            function3.invoke(tooltipScopeImpl9, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11935b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), tooltipState9, modifier3, false, false, ComposableLambdaKt.m16516e(1950723216, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$wrappedContent$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11938b(Composer composer2, int i12) {
                            if ((i12 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1950723216, i12, -1, "androidx.compose.material3.Label.<anonymous> (Label.kt:83)");
                            }
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            final Ref.ObjectRef objectRef2 = objectRef;
                            Modifier modifierM19765a = OnGloballyPositionedModifierKt.m19765a(companion2, new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$wrappedContent$1.1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11939b(LayoutCoordinates layoutCoordinates) {
                                    ((MutableState) objectRef2.f175969b).setValue(layoutCoordinates);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11939b((LayoutCoordinates) obj);
                                    return Unit.f175455a;
                                }
                            });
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
                            m11938b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i5 << 6) & 7168) | 1794096, 0);
                    m11930a(!z4, tooltipState9, mutableInteractionSource4, composerMo14944y, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier3;
                    mutableInteractionSource5 = mutableInteractionSource3;
                    z5 = z4;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier8 = modifier2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11936b(Composer composer2, int i12) {
                            LabelKt.m11931b(function3, modifier8, mutableInteractionSource5, z5, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11936b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            z3 = z2;
            if ((i4 & 16) != 0) {
                i5 |= 24576;
            } else if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i10 = Segment.SIZE;
                }
                i5 |= i10;
            }
            if ((i5 & 9363) == 9362) {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (i8 != 0) {
                    z4 = false;
                } else {
                    z4 = z3;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-544399326, i5, -1, "androidx.compose.material3.Label (Label.kt:70)");
                }
                composerMo14944y.mo14936q(519104973);
                if (mutableInteractionSource3 == null) {
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (objMo14909L4 == Composer.INSTANCE.m14946a()) {
                        objMo14909L4 = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    mutableInteractionSource4 = (MutableInteractionSource) objMo14909L4;
                } else {
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                composerMo14944y.mo14933n();
                PopupPositionProvider popupPositionProviderM13371f10 = TooltipDefaults.f21825a.m13371f(0.0f, composerMo14944y, 48, 1);
                if (z4) {
                    composerMo14944y.mo14936q(-1087377900);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                        objMo14909L3 = new LabelStateImpl(false, false, 3, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    tooltipStateM13707a = (LabelStateImpl) objMo14909L3;
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(519114025);
                    tooltipStateM13707a = BasicTooltipKt.m13707a(false, false, new MutatorMutex(), composerMo14944y, 0, 3);
                    composerMo14944y.mo14933n();
                }
                TooltipState tooltipState10 = tooltipStateM13707a;
                objectRef = new Ref.ObjectRef();
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                objectRef.f175969b = (MutableState) objMo14909L;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new TooltipScopeImpl(new Function0<LayoutCoordinates>() { // from class: androidx.compose.material3.LabelKt$Label$scope$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final LayoutCoordinates invoke() {
                            return (LayoutCoordinates) ((MutableState) objectRef.f175969b).getValue();
                        }
                    });
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                final TooltipScopeImpl tooltipScopeImpl10 = (TooltipScopeImpl) objMo14909L2;
                BasicTooltip_androidKt.m13711a(popupPositionProviderM13371f10, ComposableLambdaKt.m16516e(784196780, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11935b(Composer composer2, int i12) {
                        if ((i12 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(784196780, i12, -1, "androidx.compose.material3.Label.<anonymous> (Label.kt:88)");
                        }
                        function3.invoke(tooltipScopeImpl10, composer2, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11935b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), tooltipState10, modifier3, false, false, ComposableLambdaKt.m16516e(1950723216, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$wrappedContent$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11938b(Composer composer2, int i12) {
                        if ((i12 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1950723216, i12, -1, "androidx.compose.material3.Label.<anonymous> (Label.kt:83)");
                        }
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        final Ref.ObjectRef objectRef2 = objectRef;
                        Modifier modifierM19765a = OnGloballyPositionedModifierKt.m19765a(companion2, new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$wrappedContent$1.1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11939b(LayoutCoordinates layoutCoordinates) {
                                ((MutableState) objectRef2.f175969b).setValue(layoutCoordinates);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m11939b((LayoutCoordinates) obj);
                                return Unit.f175455a;
                            }
                        });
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
                        m11938b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i5 << 6) & 7168) | 1794096, 0);
                m11930a(!z4, tooltipState10, mutableInteractionSource4, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier3;
                mutableInteractionSource5 = mutableInteractionSource3;
                z5 = z4;
            } else {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (i8 != 0) {
                    z4 = false;
                } else {
                    z4 = z3;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-544399326, i5, -1, "androidx.compose.material3.Label (Label.kt:70)");
                }
                composerMo14944y.mo14936q(519104973);
                if (mutableInteractionSource3 == null) {
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (objMo14909L4 == Composer.INSTANCE.m14946a()) {
                        objMo14909L4 = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    mutableInteractionSource4 = (MutableInteractionSource) objMo14909L4;
                } else {
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                composerMo14944y.mo14933n();
                PopupPositionProvider popupPositionProviderM13371f11 = TooltipDefaults.f21825a.m13371f(0.0f, composerMo14944y, 48, 1);
                if (z4) {
                    composerMo14944y.mo14936q(-1087377900);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                        objMo14909L3 = new LabelStateImpl(false, false, 3, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    tooltipStateM13707a = (LabelStateImpl) objMo14909L3;
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(519114025);
                    tooltipStateM13707a = BasicTooltipKt.m13707a(false, false, new MutatorMutex(), composerMo14944y, 0, 3);
                    composerMo14944y.mo14933n();
                }
                TooltipState tooltipState11 = tooltipStateM13707a;
                objectRef = new Ref.ObjectRef();
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                objectRef.f175969b = (MutableState) objMo14909L;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new TooltipScopeImpl(new Function0<LayoutCoordinates>() { // from class: androidx.compose.material3.LabelKt$Label$scope$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final LayoutCoordinates invoke() {
                            return (LayoutCoordinates) ((MutableState) objectRef.f175969b).getValue();
                        }
                    });
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                final TooltipScopeImpl tooltipScopeImpl11 = (TooltipScopeImpl) objMo14909L2;
                BasicTooltip_androidKt.m13711a(popupPositionProviderM13371f11, ComposableLambdaKt.m16516e(784196780, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11935b(Composer composer2, int i12) {
                        if ((i12 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(784196780, i12, -1, "androidx.compose.material3.Label.<anonymous> (Label.kt:88)");
                        }
                        function3.invoke(tooltipScopeImpl11, composer2, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11935b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), tooltipState11, modifier3, false, false, ComposableLambdaKt.m16516e(1950723216, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$wrappedContent$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11938b(Composer composer2, int i12) {
                        if ((i12 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1950723216, i12, -1, "androidx.compose.material3.Label.<anonymous> (Label.kt:83)");
                        }
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        final Ref.ObjectRef objectRef2 = objectRef;
                        Modifier modifierM19765a = OnGloballyPositionedModifierKt.m19765a(companion2, new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$wrappedContent$1.1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11939b(LayoutCoordinates layoutCoordinates) {
                                ((MutableState) objectRef2.f175969b).setValue(layoutCoordinates);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m11939b((LayoutCoordinates) obj);
                                return Unit.f175455a;
                            }
                        });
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
                        m11938b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i5 << 6) & 7168) | 1794096, 0);
                m11930a(!z4, tooltipState11, mutableInteractionSource4, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier3;
                mutableInteractionSource5 = mutableInteractionSource3;
                z5 = z4;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier9 = modifier2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11936b(Composer composer2, int i12) {
                        LabelKt.m11931b(function3, modifier9, mutableInteractionSource5, z5, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11936b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        mutableInteractionSource2 = mutableInteractionSource;
        i8 = i4 & 8;
        if (i8 != 0) {
            if ((i3 & 3072) == 0) {
                z3 = z2;
                if (composerMo14944y.mo14938s(z3)) {
                    i9 = C13781a.f101803n;
                } else {
                    i9 = 1024;
                }
                i5 |= i9;
            }
            if ((i4 & 16) != 0) {
                i5 |= 24576;
            } else if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i10 = Segment.SIZE;
                }
                i5 |= i10;
            }
            if ((i5 & 9363) == 9362) {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (i8 != 0) {
                    z4 = false;
                } else {
                    z4 = z3;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-544399326, i5, -1, "androidx.compose.material3.Label (Label.kt:70)");
                }
                composerMo14944y.mo14936q(519104973);
                if (mutableInteractionSource3 == null) {
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (objMo14909L4 == Composer.INSTANCE.m14946a()) {
                        objMo14909L4 = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    mutableInteractionSource4 = (MutableInteractionSource) objMo14909L4;
                } else {
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                composerMo14944y.mo14933n();
                PopupPositionProvider popupPositionProviderM13371f12 = TooltipDefaults.f21825a.m13371f(0.0f, composerMo14944y, 48, 1);
                if (z4) {
                    composerMo14944y.mo14936q(-1087377900);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                        objMo14909L3 = new LabelStateImpl(false, false, 3, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    tooltipStateM13707a = (LabelStateImpl) objMo14909L3;
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(519114025);
                    tooltipStateM13707a = BasicTooltipKt.m13707a(false, false, new MutatorMutex(), composerMo14944y, 0, 3);
                    composerMo14944y.mo14933n();
                }
                TooltipState tooltipState12 = tooltipStateM13707a;
                objectRef = new Ref.ObjectRef();
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                objectRef.f175969b = (MutableState) objMo14909L;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new TooltipScopeImpl(new Function0<LayoutCoordinates>() { // from class: androidx.compose.material3.LabelKt$Label$scope$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final LayoutCoordinates invoke() {
                            return (LayoutCoordinates) ((MutableState) objectRef.f175969b).getValue();
                        }
                    });
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                final TooltipScopeImpl tooltipScopeImpl12 = (TooltipScopeImpl) objMo14909L2;
                BasicTooltip_androidKt.m13711a(popupPositionProviderM13371f12, ComposableLambdaKt.m16516e(784196780, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11935b(Composer composer2, int i12) {
                        if ((i12 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(784196780, i12, -1, "androidx.compose.material3.Label.<anonymous> (Label.kt:88)");
                        }
                        function3.invoke(tooltipScopeImpl12, composer2, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11935b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), tooltipState12, modifier3, false, false, ComposableLambdaKt.m16516e(1950723216, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$wrappedContent$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11938b(Composer composer2, int i12) {
                        if ((i12 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1950723216, i12, -1, "androidx.compose.material3.Label.<anonymous> (Label.kt:83)");
                        }
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        final Ref.ObjectRef objectRef2 = objectRef;
                        Modifier modifierM19765a = OnGloballyPositionedModifierKt.m19765a(companion2, new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$wrappedContent$1.1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11939b(LayoutCoordinates layoutCoordinates) {
                                ((MutableState) objectRef2.f175969b).setValue(layoutCoordinates);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m11939b((LayoutCoordinates) obj);
                                return Unit.f175455a;
                            }
                        });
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
                        m11938b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i5 << 6) & 7168) | 1794096, 0);
                m11930a(!z4, tooltipState12, mutableInteractionSource4, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier3;
                mutableInteractionSource5 = mutableInteractionSource3;
                z5 = z4;
            } else {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (i8 != 0) {
                    z4 = false;
                } else {
                    z4 = z3;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-544399326, i5, -1, "androidx.compose.material3.Label (Label.kt:70)");
                }
                composerMo14944y.mo14936q(519104973);
                if (mutableInteractionSource3 == null) {
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (objMo14909L4 == Composer.INSTANCE.m14946a()) {
                        objMo14909L4 = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    mutableInteractionSource4 = (MutableInteractionSource) objMo14909L4;
                } else {
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                composerMo14944y.mo14933n();
                PopupPositionProvider popupPositionProviderM13371f13 = TooltipDefaults.f21825a.m13371f(0.0f, composerMo14944y, 48, 1);
                if (z4) {
                    composerMo14944y.mo14936q(-1087377900);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                        objMo14909L3 = new LabelStateImpl(false, false, 3, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    tooltipStateM13707a = (LabelStateImpl) objMo14909L3;
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(519114025);
                    tooltipStateM13707a = BasicTooltipKt.m13707a(false, false, new MutatorMutex(), composerMo14944y, 0, 3);
                    composerMo14944y.mo14933n();
                }
                TooltipState tooltipState13 = tooltipStateM13707a;
                objectRef = new Ref.ObjectRef();
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                objectRef.f175969b = (MutableState) objMo14909L;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new TooltipScopeImpl(new Function0<LayoutCoordinates>() { // from class: androidx.compose.material3.LabelKt$Label$scope$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final LayoutCoordinates invoke() {
                            return (LayoutCoordinates) ((MutableState) objectRef.f175969b).getValue();
                        }
                    });
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                final TooltipScopeImpl tooltipScopeImpl13 = (TooltipScopeImpl) objMo14909L2;
                BasicTooltip_androidKt.m13711a(popupPositionProviderM13371f13, ComposableLambdaKt.m16516e(784196780, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11935b(Composer composer2, int i12) {
                        if ((i12 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(784196780, i12, -1, "androidx.compose.material3.Label.<anonymous> (Label.kt:88)");
                        }
                        function3.invoke(tooltipScopeImpl13, composer2, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11935b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), tooltipState13, modifier3, false, false, ComposableLambdaKt.m16516e(1950723216, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$wrappedContent$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11938b(Composer composer2, int i12) {
                        if ((i12 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1950723216, i12, -1, "androidx.compose.material3.Label.<anonymous> (Label.kt:83)");
                        }
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        final Ref.ObjectRef objectRef2 = objectRef;
                        Modifier modifierM19765a = OnGloballyPositionedModifierKt.m19765a(companion2, new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$wrappedContent$1.1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11939b(LayoutCoordinates layoutCoordinates) {
                                ((MutableState) objectRef2.f175969b).setValue(layoutCoordinates);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m11939b((LayoutCoordinates) obj);
                                return Unit.f175455a;
                            }
                        });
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
                        m11938b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i5 << 6) & 7168) | 1794096, 0);
                m11930a(!z4, tooltipState13, mutableInteractionSource4, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier3;
                mutableInteractionSource5 = mutableInteractionSource3;
                z5 = z4;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier10 = modifier2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11936b(Composer composer2, int i12) {
                        LabelKt.m11931b(function3, modifier10, mutableInteractionSource5, z5, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11936b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        z3 = z2;
        if ((i4 & 16) != 0) {
            i5 |= 24576;
        } else if ((i3 & 24576) == 0) {
            if (composerMo14944y.mo14911N(function2)) {
                i10 = Http2.INITIAL_MAX_FRAME_SIZE;
            } else {
                i10 = Segment.SIZE;
            }
            i5 |= i10;
        }
        if ((i5 & 9363) == 9362) {
            if (i11 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                mutableInteractionSource3 = null;
            } else {
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            if (i8 != 0) {
                z4 = false;
            } else {
                z4 = z3;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-544399326, i5, -1, "androidx.compose.material3.Label (Label.kt:70)");
            }
            composerMo14944y.mo14936q(519104973);
            if (mutableInteractionSource3 == null) {
                objMo14909L4 = composerMo14944y.mo14909L();
                if (objMo14909L4 == Composer.INSTANCE.m14946a()) {
                    objMo14909L4 = InteractionSourceKt.m4968a();
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                mutableInteractionSource4 = (MutableInteractionSource) objMo14909L4;
            } else {
                mutableInteractionSource4 = mutableInteractionSource3;
            }
            composerMo14944y.mo14933n();
            PopupPositionProvider popupPositionProviderM13371f14 = TooltipDefaults.f21825a.m13371f(0.0f, composerMo14944y, 48, 1);
            if (z4) {
                composerMo14944y.mo14936q(-1087377900);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                    objMo14909L3 = new LabelStateImpl(false, false, 3, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                tooltipStateM13707a = (LabelStateImpl) objMo14909L3;
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(519114025);
                tooltipStateM13707a = BasicTooltipKt.m13707a(false, false, new MutatorMutex(), composerMo14944y, 0, 3);
                composerMo14944y.mo14933n();
            }
            TooltipState tooltipState14 = tooltipStateM13707a;
            objectRef = new Ref.ObjectRef();
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                composerMo14944y.mo14902E(objMo14909L);
            }
            objectRef.f175969b = (MutableState) objMo14909L;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = new TooltipScopeImpl(new Function0<LayoutCoordinates>() { // from class: androidx.compose.material3.LabelKt$Label$scope$1$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final LayoutCoordinates invoke() {
                        return (LayoutCoordinates) ((MutableState) objectRef.f175969b).getValue();
                    }
                });
                composerMo14944y.mo14902E(objMo14909L2);
            }
            final TooltipScopeImpl tooltipScopeImpl14 = (TooltipScopeImpl) objMo14909L2;
            BasicTooltip_androidKt.m13711a(popupPositionProviderM13371f14, ComposableLambdaKt.m16516e(784196780, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11935b(Composer composer2, int i12) {
                    if ((i12 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(784196780, i12, -1, "androidx.compose.material3.Label.<anonymous> (Label.kt:88)");
                    }
                    function3.invoke(tooltipScopeImpl14, composer2, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11935b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), tooltipState14, modifier3, false, false, ComposableLambdaKt.m16516e(1950723216, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$wrappedContent$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11938b(Composer composer2, int i12) {
                    if ((i12 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1950723216, i12, -1, "androidx.compose.material3.Label.<anonymous> (Label.kt:83)");
                    }
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    final Ref.ObjectRef objectRef2 = objectRef;
                    Modifier modifierM19765a = OnGloballyPositionedModifierKt.m19765a(companion2, new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$wrappedContent$1.1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11939b(LayoutCoordinates layoutCoordinates) {
                            ((MutableState) objectRef2.f175969b).setValue(layoutCoordinates);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m11939b((LayoutCoordinates) obj);
                            return Unit.f175455a;
                        }
                    });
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
                    m11938b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, ((i5 << 6) & 7168) | 1794096, 0);
            m11930a(!z4, tooltipState14, mutableInteractionSource4, composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier2 = modifier3;
            mutableInteractionSource5 = mutableInteractionSource3;
            z5 = z4;
        } else {
            if (i11 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                mutableInteractionSource3 = null;
            } else {
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            if (i8 != 0) {
                z4 = false;
            } else {
                z4 = z3;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-544399326, i5, -1, "androidx.compose.material3.Label (Label.kt:70)");
            }
            composerMo14944y.mo14936q(519104973);
            if (mutableInteractionSource3 == null) {
                objMo14909L4 = composerMo14944y.mo14909L();
                if (objMo14909L4 == Composer.INSTANCE.m14946a()) {
                    objMo14909L4 = InteractionSourceKt.m4968a();
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                mutableInteractionSource4 = (MutableInteractionSource) objMo14909L4;
            } else {
                mutableInteractionSource4 = mutableInteractionSource3;
            }
            composerMo14944y.mo14933n();
            PopupPositionProvider popupPositionProviderM13371f15 = TooltipDefaults.f21825a.m13371f(0.0f, composerMo14944y, 48, 1);
            if (z4) {
                composerMo14944y.mo14936q(-1087377900);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                    objMo14909L3 = new LabelStateImpl(false, false, 3, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                tooltipStateM13707a = (LabelStateImpl) objMo14909L3;
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(519114025);
                tooltipStateM13707a = BasicTooltipKt.m13707a(false, false, new MutatorMutex(), composerMo14944y, 0, 3);
                composerMo14944y.mo14933n();
            }
            TooltipState tooltipState15 = tooltipStateM13707a;
            objectRef = new Ref.ObjectRef();
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                composerMo14944y.mo14902E(objMo14909L);
            }
            objectRef.f175969b = (MutableState) objMo14909L;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = new TooltipScopeImpl(new Function0<LayoutCoordinates>() { // from class: androidx.compose.material3.LabelKt$Label$scope$1$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final LayoutCoordinates invoke() {
                        return (LayoutCoordinates) ((MutableState) objectRef.f175969b).getValue();
                    }
                });
                composerMo14944y.mo14902E(objMo14909L2);
            }
            final TooltipScopeImpl tooltipScopeImpl15 = (TooltipScopeImpl) objMo14909L2;
            BasicTooltip_androidKt.m13711a(popupPositionProviderM13371f15, ComposableLambdaKt.m16516e(784196780, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11935b(Composer composer2, int i12) {
                    if ((i12 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(784196780, i12, -1, "androidx.compose.material3.Label.<anonymous> (Label.kt:88)");
                    }
                    function3.invoke(tooltipScopeImpl15, composer2, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11935b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), tooltipState15, modifier3, false, false, ComposableLambdaKt.m16516e(1950723216, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$wrappedContent$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11938b(Composer composer2, int i12) {
                    if ((i12 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1950723216, i12, -1, "androidx.compose.material3.Label.<anonymous> (Label.kt:83)");
                    }
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    final Ref.ObjectRef objectRef2 = objectRef;
                    Modifier modifierM19765a = OnGloballyPositionedModifierKt.m19765a(companion2, new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$wrappedContent$1.1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11939b(LayoutCoordinates layoutCoordinates) {
                            ((MutableState) objectRef2.f175969b).setValue(layoutCoordinates);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m11939b((LayoutCoordinates) obj);
                            return Unit.f175455a;
                        }
                    });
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
                    m11938b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, ((i5 << 6) & 7168) | 1794096, 0);
            m11930a(!z4, tooltipState15, mutableInteractionSource4, composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier2 = modifier3;
            mutableInteractionSource5 = mutableInteractionSource3;
            z5 = z4;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier11 = modifier2;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.LabelKt$Label$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11936b(Composer composer2, int i12) {
                    LabelKt.m11931b(function3, modifier11, mutableInteractionSource5, z5, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11936b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
