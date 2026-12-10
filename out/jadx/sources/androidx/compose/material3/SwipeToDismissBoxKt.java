package androidx.compose.material3;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.material3.internal.AnchoredDraggableKt;
import androidx.compose.material3.internal.AnchoredDraggableState;
import androidx.compose.material3.internal.DraggableAnchors;
import androidx.compose.material3.internal.DraggableAnchorsConfig;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a{\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005¢\u0006\u0002\b\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\u001c\u0010\u000e\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012¨\u0006\u0014"}, m150671d2 = {"Landroidx/compose/material3/SwipeToDismissBoxState;", "state", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "backgroundContent", "Landroidx/compose/ui/Modifier;", "modifier", "", "enableDismissFromStartToEnd", "enableDismissFromEndToStart", "gesturesEnabled", "content", "a", "(Landroidx/compose/material3/SwipeToDismissBoxState;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;ZZZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/unit/Dp;", "F", "DismissVelocityThreshold", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SwipeToDismissBoxKt {

    /* JADX INFO: renamed from: a */
    private static final float f20720a = C1840Dp.m23553h(125);

    /* JADX WARN: Code duplicated, block: B:101:0x0116  */
    /* JADX WARN: Code duplicated, block: B:104:0x0121  */
    /* JADX WARN: Code duplicated, block: B:107:0x015b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0167  */
    /* JADX WARN: Code duplicated, block: B:111:0x016b  */
    /* JADX WARN: Code duplicated, block: B:114:0x018a  */
    /* JADX WARN: Code duplicated, block: B:116:0x0198  */
    /* JADX WARN: Code duplicated, block: B:119:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:122:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:123:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:126:0x0213  */
    /* JADX WARN: Code duplicated, block: B:128:0x0221  */
    /* JADX WARN: Code duplicated, block: B:131:0x0252  */
    /* JADX WARN: Code duplicated, block: B:132:0x0254  */
    /* JADX WARN: Code duplicated, block: B:135:0x0262  */
    /* JADX WARN: Code duplicated, block: B:136:0x0264  */
    /* JADX WARN: Code duplicated, block: B:139:0x026b  */
    /* JADX WARN: Code duplicated, block: B:140:0x026d  */
    /* JADX WARN: Code duplicated, block: B:143:0x0275  */
    /* JADX WARN: Code duplicated, block: B:145:0x027d  */
    /* JADX WARN: Code duplicated, block: B:148:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:151:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:152:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:155:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:157:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:160:0x0321  */
    /* JADX WARN: Code duplicated, block: B:164:0x0330  */
    /* JADX WARN: Code duplicated, block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x005e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0063  */
    /* JADX WARN: Code duplicated, block: B:40:0x0067  */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0072  */
    /* JADX WARN: Code duplicated, block: B:47:0x0079  */
    /* JADX WARN: Code duplicated, block: B:49:0x007e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0082  */
    /* JADX WARN: Code duplicated, block: B:53:0x008a  */
    /* JADX WARN: Code duplicated, block: B:54:0x008d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0097  */
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:87:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:89:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:94:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:97:0x010b  */
    /* JADX WARN: Code duplicated, block: B:98:0x010d  */
    /* JADX INFO: renamed from: a */
    public static final void m12957a(final SwipeToDismissBoxState swipeToDismissBoxState, final Function3 function3, Modifier modifier, boolean z2, boolean z3, boolean z4, final Function3 function4, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        final boolean z5;
        int i7;
        int i8;
        final boolean z6;
        int i9;
        int i10;
        boolean z7;
        int i11;
        int i12;
        Modifier modifier3;
        final boolean z8;
        boolean z9;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        int iM14891a2;
        Function0 function0M19969a2;
        Composer composerM15873a2;
        Function2 function2M19970b2;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        Object objMo14909L;
        int iM14891a3;
        Function0 function0M19969a3;
        Composer composerM15873a3;
        Function2 function2M19970b3;
        final boolean z14;
        final boolean z15;
        final boolean z16;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-402577235);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(swipeToDismissBoxState) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(function3) ? 32 : 16;
        }
        int i13 = i4 & 4;
        if (i13 == 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 256 : 128;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    z5 = z2;
                    if (composerMo14944y.mo14938s(z5)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 16;
                if (i8 != 0) {
                    if ((i3 & 24576) == 0) {
                        z6 = z3;
                        if (composerMo14944y.mo14938s(z6)) {
                            i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i9 = Segment.SIZE;
                        }
                        i5 |= i9;
                    }
                    i10 = i4 & 32;
                    if (i10 != 0) {
                        i5 |= 196608;
                        z7 = z4;
                    } else {
                        z7 = z4;
                        if ((i3 & 196608) == 0) {
                            if (composerMo14944y.mo14938s(z7)) {
                                i11 = 131072;
                            } else {
                                i11 = 65536;
                            }
                            i5 |= i11;
                        }
                    }
                    if ((i4 & 64) != 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function4)) {
                            i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i12 = 524288;
                        }
                        i5 |= i12;
                    }
                    if ((i5 & 599187) == 599186 || !composerMo14944y.mo14921b()) {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z5 = true;
                        }
                        if (i8 != 0) {
                            z6 = true;
                        }
                        if (i10 != 0) {
                            z7 = true;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-402577235, i5, -1, "androidx.compose.material3.SwipeToDismissBox (SwipeToDismissBox.kt:224)");
                        }
                        if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        AnchoredDraggableState anchoredDraggableState = swipeToDismissBoxState.getAnchoredDraggableState();
                        Orientation orientation = Orientation.Horizontal;
                        if (z7 || swipeToDismissBoxState.m12965b() != SwipeToDismissBoxValue.Settled) {
                            z9 = false;
                        } else {
                            z9 = true;
                        }
                        Modifier modifierM13650e = AnchoredDraggableKt.m13650e(modifier3, anchoredDraggableState, orientation, z9, false, null, 24, null);
                        Alignment.Companion companion = Alignment.INSTANCE;
                        boolean z17 = z7;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion.m16923o(), true);
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM13650e);
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion2.m19969a();
                        Modifier modifier4 = modifier3;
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
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                        function2M19970b = companion2.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        Modifier.Companion companion3 = Modifier.INSTANCE;
                        Modifier modifierMo5090b = boxScopeInstance.mo5090b(companion3);
                        int i14 = (i5 << 6) & 7168;
                        Arrangement arrangement = Arrangement.f7231a;
                        MeasurePolicy measurePolicyM5432b = RowKt.m5432b(arrangement.m5026g(), companion.m16920l(), composerMo14944y, 0);
                        iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierMo5090b);
                        function0M19969a2 = companion2.m19969a();
                        if (!(composerMo14944y.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.getInserting()) {
                            composerMo14944y.mo14915R(function0M19969a2);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a2 = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a2, measurePolicyM5432b, companion2.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion2.m19973e());
                        function2M19970b2 = companion2.m19970b();
                        if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion2.m19972d());
                        RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                        function3.invoke(rowScopeInstance, composerMo14944y, Integer.valueOf(((i14 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                        composerMo14944y.mo14926g();
                        AnchoredDraggableState anchoredDraggableState2 = swipeToDismissBoxState.getAnchoredDraggableState();
                        if ((i5 & 7168) == 2048) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        boolean zMo14938s = z10 | composerMo14944y.mo14938s(z8);
                        if ((57344 & i5) == 16384) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        boolean z18 = zMo14938s | z11;
                        if ((i5 & 14) == 4) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        z13 = z18 | z12;
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z13 || objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<SwipeToDismissBoxValue>, ? extends SwipeToDismissBoxValue>>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final Pair m12959b(long j3, long j4) {
                                    final float fM23637g = IntSize.m23637g(j3);
                                    final boolean z19 = z5;
                                    final boolean z20 = z8;
                                    final boolean z21 = z6;
                                    return TuplesKt.m150704a(AnchoredDraggableKt.m13646a(new Function1<DraggableAnchorsConfig<SwipeToDismissBoxValue>, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m12960b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                            draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.Settled, 0.0f);
                                            if (z19) {
                                                draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.StartToEnd, z20 ? -fM23637g : fM23637g);
                                            }
                                            if (z21) {
                                                draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.EndToStart, z20 ? fM23637g : -fM23637g);
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m12960b((DraggableAnchorsConfig) obj);
                                            return Unit.f175455a;
                                        }
                                    }), swipeToDismissBoxState.m12967d());
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    return m12959b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        Modifier modifierM13653h = AnchoredDraggableKt.m13653h(companion3, anchoredDraggableState2, orientation, (Function2) objMo14909L);
                        int i15 = (i5 >> 9) & 7168;
                        MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(arrangement.m5026g(), companion.m16920l(), composerMo14944y, 0);
                        iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13653h);
                        function0M19969a3 = companion2.m19969a();
                        if (!(composerMo14944y.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.getInserting()) {
                            composerMo14944y.mo14915R(function0M19969a3);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a3 = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a3, measurePolicyM5432b2, companion2.m19971c());
                        Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion2.m19973e());
                        function2M19970b3 = companion2.m19970b();
                        if (composerM15873a3.getInserting() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                            composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                            composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                        }
                        Updater.m15877e(composerM15873a3, modifierM16934e3, companion2.m19972d());
                        function4.invoke(rowScopeInstance, composerMo14944y, Integer.valueOf(((i15 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                        composerMo14944y.mo14926g();
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z14 = z17;
                        z15 = z5;
                        z16 = z6;
                        modifier2 = modifier4;
                    } else {
                        composerMo14944y.mo14930k();
                        z14 = z7;
                        z15 = z5;
                        z16 = z6;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier5 = modifier2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12961b(Composer composer2, int i16) {
                                SwipeToDismissBoxKt.m12957a(swipeToDismissBoxState, function3, modifier5, z15, z16, z14, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12961b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                z6 = z3;
                i10 = i4 & 32;
                if (i10 != 0) {
                    i5 |= 196608;
                    z7 = z4;
                } else {
                    z7 = z4;
                    if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14938s(z7)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i5 |= i11;
                    }
                }
                if ((i4 & 64) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i5 |= i12;
                }
                if ((i5 & 599187) == 599186) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z5 = true;
                    }
                    if (i8 != 0) {
                        z6 = true;
                    }
                    if (i10 != 0) {
                        z7 = true;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-402577235, i5, -1, "androidx.compose.material3.SwipeToDismissBox (SwipeToDismissBox.kt:224)");
                    }
                    if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    AnchoredDraggableState anchoredDraggableState3 = swipeToDismissBoxState.getAnchoredDraggableState();
                    Orientation orientation2 = Orientation.Horizontal;
                    if (z7) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    Modifier modifierM13650e2 = AnchoredDraggableKt.m13650e(modifier3, anchoredDraggableState3, orientation2, z9, false, null, 24, null);
                    Alignment.Companion companion4 = Alignment.INSTANCE;
                    boolean z19 = z7;
                    MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion4.m16923o(), true);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13650e2);
                    ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion5.m19969a();
                    Modifier modifier6 = modifier3;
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
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d4, companion5.m19973e());
                    function2M19970b = companion5.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e4, companion5.m19972d());
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
                    Modifier.Companion companion6 = Modifier.INSTANCE;
                    Modifier modifierMo5090b2 = boxScopeInstance2.mo5090b(companion6);
                    int i16 = (i5 << 6) & 7168;
                    Arrangement arrangement2 = Arrangement.f7231a;
                    MeasurePolicy measurePolicyM5432b3 = RowKt.m5432b(arrangement2.m5026g(), companion4.m16920l(), composerMo14944y, 0);
                    iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d5 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composerMo14944y, modifierMo5090b2);
                    function0M19969a2 = companion5.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a2);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a2 = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a2, measurePolicyM5432b3, companion5.m19971c());
                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d5, companion5.m19973e());
                    function2M19970b2 = companion5.m19970b();
                    if (composerM15873a2.getInserting()) {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    } else {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    }
                    Updater.m15877e(composerM15873a2, modifierM16934e5, companion5.m19972d());
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                    function3.invoke(rowScopeInstance2, composerMo14944y, Integer.valueOf(((i16 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                    composerMo14944y.mo14926g();
                    AnchoredDraggableState anchoredDraggableState4 = swipeToDismissBoxState.getAnchoredDraggableState();
                    if ((i5 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean zMo14938s2 = z10 | composerMo14944y.mo14938s(z8);
                    if ((57344 & i5) == 16384) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    boolean z110 = zMo14938s2 | z11;
                    if ((i5 & 14) == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = z110 | z12;
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z13) {
                        objMo14909L = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<SwipeToDismissBoxValue>, ? extends SwipeToDismissBoxValue>>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final Pair m12959b(long j3, long j4) {
                                final float fM23637g = IntSize.m23637g(j3);
                                final boolean z111 = z5;
                                final boolean z20 = z8;
                                final boolean z21 = z6;
                                return TuplesKt.m150704a(AnchoredDraggableKt.m13646a(new Function1<DraggableAnchorsConfig<SwipeToDismissBoxValue>, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12960b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.Settled, 0.0f);
                                        if (z111) {
                                            draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.StartToEnd, z20 ? -fM23637g : fM23637g);
                                        }
                                        if (z21) {
                                            draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.EndToStart, z20 ? fM23637g : -fM23637g);
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12960b((DraggableAnchorsConfig) obj);
                                        return Unit.f175455a;
                                    }
                                }), swipeToDismissBoxState.m12967d());
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m12959b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<SwipeToDismissBoxValue>, ? extends SwipeToDismissBoxValue>>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final Pair m12959b(long j3, long j4) {
                                final float fM23637g = IntSize.m23637g(j3);
                                final boolean z111 = z5;
                                final boolean z20 = z8;
                                final boolean z21 = z6;
                                return TuplesKt.m150704a(AnchoredDraggableKt.m13646a(new Function1<DraggableAnchorsConfig<SwipeToDismissBoxValue>, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12960b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.Settled, 0.0f);
                                        if (z111) {
                                            draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.StartToEnd, z20 ? -fM23637g : fM23637g);
                                        }
                                        if (z21) {
                                            draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.EndToStart, z20 ? fM23637g : -fM23637g);
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12960b((DraggableAnchorsConfig) obj);
                                        return Unit.f175455a;
                                    }
                                }), swipeToDismissBoxState.m12967d());
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m12959b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Modifier modifierM13653h2 = AnchoredDraggableKt.m13653h(companion6, anchoredDraggableState4, orientation2, (Function2) objMo14909L);
                    int i17 = (i5 >> 9) & 7168;
                    MeasurePolicy measurePolicyM5432b4 = RowKt.m5432b(arrangement2.m5026g(), companion4.m16920l(), composerMo14944y, 0);
                    iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d6 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13653h2);
                    function0M19969a3 = companion5.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a3);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a3 = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a3, measurePolicyM5432b4, companion5.m19971c());
                    Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d6, companion5.m19973e());
                    function2M19970b3 = companion5.m19970b();
                    if (composerM15873a3.getInserting()) {
                        composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                        composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                    } else {
                        composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                        composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                    }
                    Updater.m15877e(composerM15873a3, modifierM16934e6, companion5.m19972d());
                    function4.invoke(rowScopeInstance2, composerMo14944y, Integer.valueOf(((i17 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                    composerMo14944y.mo14926g();
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z14 = z19;
                    z15 = z5;
                    z16 = z6;
                    modifier2 = modifier6;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z5 = true;
                    }
                    if (i8 != 0) {
                        z6 = true;
                    }
                    if (i10 != 0) {
                        z7 = true;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-402577235, i5, -1, "androidx.compose.material3.SwipeToDismissBox (SwipeToDismissBox.kt:224)");
                    }
                    if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    AnchoredDraggableState anchoredDraggableState5 = swipeToDismissBoxState.getAnchoredDraggableState();
                    Orientation orientation3 = Orientation.Horizontal;
                    if (z7) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    Modifier modifierM13650e3 = AnchoredDraggableKt.m13650e(modifier3, anchoredDraggableState5, orientation3, z9, false, null, 24, null);
                    Alignment.Companion companion7 = Alignment.INSTANCE;
                    boolean z111 = z7;
                    MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(companion7.m16923o(), true);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d7 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e7 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13650e3);
                    ComposeUiNode.Companion companion8 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion8.m19969a();
                    Modifier modifier7 = modifier3;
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
                    Updater.m15877e(composerM15873a, measurePolicyM5080h3, companion8.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d7, companion8.m19973e());
                    function2M19970b = companion8.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e7, companion8.m19972d());
                    BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.f7298a;
                    Modifier.Companion companion9 = Modifier.INSTANCE;
                    Modifier modifierMo5090b3 = boxScopeInstance3.mo5090b(companion9);
                    int i18 = (i5 << 6) & 7168;
                    Arrangement arrangement3 = Arrangement.f7231a;
                    MeasurePolicy measurePolicyM5432b5 = RowKt.m5432b(arrangement3.m5026g(), companion7.m16920l(), composerMo14944y, 0);
                    iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d8 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e8 = ComposedModifierKt.m16934e(composerMo14944y, modifierMo5090b3);
                    function0M19969a2 = companion8.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a2);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a2 = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a2, measurePolicyM5432b5, companion8.m19971c());
                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d8, companion8.m19973e());
                    function2M19970b2 = companion8.m19970b();
                    if (composerM15873a2.getInserting()) {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    } else {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    }
                    Updater.m15877e(composerM15873a2, modifierM16934e8, companion8.m19972d());
                    RowScopeInstance rowScopeInstance3 = RowScopeInstance.f7721a;
                    function3.invoke(rowScopeInstance3, composerMo14944y, Integer.valueOf(((i18 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                    composerMo14944y.mo14926g();
                    AnchoredDraggableState anchoredDraggableState6 = swipeToDismissBoxState.getAnchoredDraggableState();
                    if ((i5 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean zMo14938s3 = z10 | composerMo14944y.mo14938s(z8);
                    if ((57344 & i5) == 16384) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    boolean z112 = zMo14938s3 | z11;
                    if ((i5 & 14) == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = z112 | z12;
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z13) {
                        objMo14909L = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<SwipeToDismissBoxValue>, ? extends SwipeToDismissBoxValue>>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final Pair m12959b(long j3, long j4) {
                                final float fM23637g = IntSize.m23637g(j3);
                                final boolean z113 = z5;
                                final boolean z20 = z8;
                                final boolean z21 = z6;
                                return TuplesKt.m150704a(AnchoredDraggableKt.m13646a(new Function1<DraggableAnchorsConfig<SwipeToDismissBoxValue>, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12960b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.Settled, 0.0f);
                                        if (z113) {
                                            draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.StartToEnd, z20 ? -fM23637g : fM23637g);
                                        }
                                        if (z21) {
                                            draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.EndToStart, z20 ? fM23637g : -fM23637g);
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12960b((DraggableAnchorsConfig) obj);
                                        return Unit.f175455a;
                                    }
                                }), swipeToDismissBoxState.m12967d());
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m12959b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<SwipeToDismissBoxValue>, ? extends SwipeToDismissBoxValue>>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final Pair m12959b(long j3, long j4) {
                                final float fM23637g = IntSize.m23637g(j3);
                                final boolean z113 = z5;
                                final boolean z20 = z8;
                                final boolean z21 = z6;
                                return TuplesKt.m150704a(AnchoredDraggableKt.m13646a(new Function1<DraggableAnchorsConfig<SwipeToDismissBoxValue>, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12960b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.Settled, 0.0f);
                                        if (z113) {
                                            draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.StartToEnd, z20 ? -fM23637g : fM23637g);
                                        }
                                        if (z21) {
                                            draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.EndToStart, z20 ? fM23637g : -fM23637g);
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12960b((DraggableAnchorsConfig) obj);
                                        return Unit.f175455a;
                                    }
                                }), swipeToDismissBoxState.m12967d());
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m12959b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Modifier modifierM13653h3 = AnchoredDraggableKt.m13653h(companion9, anchoredDraggableState6, orientation3, (Function2) objMo14909L);
                    int i19 = (i5 >> 9) & 7168;
                    MeasurePolicy measurePolicyM5432b6 = RowKt.m5432b(arrangement3.m5026g(), companion7.m16920l(), composerMo14944y, 0);
                    iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d9 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e9 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13653h3);
                    function0M19969a3 = companion8.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a3);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a3 = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a3, measurePolicyM5432b6, companion8.m19971c());
                    Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d9, companion8.m19973e());
                    function2M19970b3 = companion8.m19970b();
                    if (composerM15873a3.getInserting()) {
                        composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                        composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                    } else {
                        composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                        composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                    }
                    Updater.m15877e(composerM15873a3, modifierM16934e9, companion8.m19972d());
                    function4.invoke(rowScopeInstance3, composerMo14944y, Integer.valueOf(((i19 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                    composerMo14944y.mo14926g();
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z14 = z111;
                    z15 = z5;
                    z16 = z6;
                    modifier2 = modifier7;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier8 = modifier2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12961b(Composer composer2, int i110) {
                            SwipeToDismissBoxKt.m12957a(swipeToDismissBoxState, function3, modifier8, z15, z16, z14, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12961b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            z5 = z2;
            i8 = i4 & 16;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    z6 = z3;
                    if (composerMo14944y.mo14938s(z6)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 32;
                if (i10 != 0) {
                    i5 |= 196608;
                    z7 = z4;
                } else {
                    z7 = z4;
                    if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14938s(z7)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i5 |= i11;
                    }
                }
                if ((i4 & 64) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i5 |= i12;
                }
                if ((i5 & 599187) == 599186) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z5 = true;
                    }
                    if (i8 != 0) {
                        z6 = true;
                    }
                    if (i10 != 0) {
                        z7 = true;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-402577235, i5, -1, "androidx.compose.material3.SwipeToDismissBox (SwipeToDismissBox.kt:224)");
                    }
                    if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    AnchoredDraggableState anchoredDraggableState7 = swipeToDismissBoxState.getAnchoredDraggableState();
                    Orientation orientation4 = Orientation.Horizontal;
                    if (z7) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    Modifier modifierM13650e4 = AnchoredDraggableKt.m13650e(modifier3, anchoredDraggableState7, orientation4, z9, false, null, 24, null);
                    Alignment.Companion companion10 = Alignment.INSTANCE;
                    boolean z113 = z7;
                    MeasurePolicy measurePolicyM5080h4 = BoxKt.m5080h(companion10.m16923o(), true);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d10 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e10 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13650e4);
                    ComposeUiNode.Companion companion11 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion11.m19969a();
                    Modifier modifier9 = modifier3;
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
                    Updater.m15877e(composerM15873a, measurePolicyM5080h4, companion11.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d10, companion11.m19973e());
                    function2M19970b = companion11.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e10, companion11.m19972d());
                    BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.f7298a;
                    Modifier.Companion companion12 = Modifier.INSTANCE;
                    Modifier modifierMo5090b4 = boxScopeInstance4.mo5090b(companion12);
                    int i110 = (i5 << 6) & 7168;
                    Arrangement arrangement4 = Arrangement.f7231a;
                    MeasurePolicy measurePolicyM5432b7 = RowKt.m5432b(arrangement4.m5026g(), companion10.m16920l(), composerMo14944y, 0);
                    iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d11 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e11 = ComposedModifierKt.m16934e(composerMo14944y, modifierMo5090b4);
                    function0M19969a2 = companion11.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a2);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a2 = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a2, measurePolicyM5432b7, companion11.m19971c());
                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d11, companion11.m19973e());
                    function2M19970b2 = companion11.m19970b();
                    if (composerM15873a2.getInserting()) {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    } else {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    }
                    Updater.m15877e(composerM15873a2, modifierM16934e11, companion11.m19972d());
                    RowScopeInstance rowScopeInstance4 = RowScopeInstance.f7721a;
                    function3.invoke(rowScopeInstance4, composerMo14944y, Integer.valueOf(((i110 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                    composerMo14944y.mo14926g();
                    AnchoredDraggableState anchoredDraggableState8 = swipeToDismissBoxState.getAnchoredDraggableState();
                    if ((i5 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean zMo14938s4 = z10 | composerMo14944y.mo14938s(z8);
                    if ((57344 & i5) == 16384) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    boolean z114 = zMo14938s4 | z11;
                    if ((i5 & 14) == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = z114 | z12;
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z13) {
                        objMo14909L = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<SwipeToDismissBoxValue>, ? extends SwipeToDismissBoxValue>>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final Pair m12959b(long j3, long j4) {
                                final float fM23637g = IntSize.m23637g(j3);
                                final boolean z115 = z5;
                                final boolean z20 = z8;
                                final boolean z21 = z6;
                                return TuplesKt.m150704a(AnchoredDraggableKt.m13646a(new Function1<DraggableAnchorsConfig<SwipeToDismissBoxValue>, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12960b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.Settled, 0.0f);
                                        if (z115) {
                                            draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.StartToEnd, z20 ? -fM23637g : fM23637g);
                                        }
                                        if (z21) {
                                            draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.EndToStart, z20 ? fM23637g : -fM23637g);
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12960b((DraggableAnchorsConfig) obj);
                                        return Unit.f175455a;
                                    }
                                }), swipeToDismissBoxState.m12967d());
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m12959b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<SwipeToDismissBoxValue>, ? extends SwipeToDismissBoxValue>>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final Pair m12959b(long j3, long j4) {
                                final float fM23637g = IntSize.m23637g(j3);
                                final boolean z115 = z5;
                                final boolean z20 = z8;
                                final boolean z21 = z6;
                                return TuplesKt.m150704a(AnchoredDraggableKt.m13646a(new Function1<DraggableAnchorsConfig<SwipeToDismissBoxValue>, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12960b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.Settled, 0.0f);
                                        if (z115) {
                                            draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.StartToEnd, z20 ? -fM23637g : fM23637g);
                                        }
                                        if (z21) {
                                            draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.EndToStart, z20 ? fM23637g : -fM23637g);
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12960b((DraggableAnchorsConfig) obj);
                                        return Unit.f175455a;
                                    }
                                }), swipeToDismissBoxState.m12967d());
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m12959b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Modifier modifierM13653h4 = AnchoredDraggableKt.m13653h(companion12, anchoredDraggableState8, orientation4, (Function2) objMo14909L);
                    int i111 = (i5 >> 9) & 7168;
                    MeasurePolicy measurePolicyM5432b8 = RowKt.m5432b(arrangement4.m5026g(), companion10.m16920l(), composerMo14944y, 0);
                    iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d12 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e12 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13653h4);
                    function0M19969a3 = companion11.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a3);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a3 = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a3, measurePolicyM5432b8, companion11.m19971c());
                    Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d12, companion11.m19973e());
                    function2M19970b3 = companion11.m19970b();
                    if (composerM15873a3.getInserting()) {
                        composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                        composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                    } else {
                        composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                        composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                    }
                    Updater.m15877e(composerM15873a3, modifierM16934e12, companion11.m19972d());
                    function4.invoke(rowScopeInstance4, composerMo14944y, Integer.valueOf(((i111 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                    composerMo14944y.mo14926g();
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z14 = z113;
                    z15 = z5;
                    z16 = z6;
                    modifier2 = modifier9;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z5 = true;
                    }
                    if (i8 != 0) {
                        z6 = true;
                    }
                    if (i10 != 0) {
                        z7 = true;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-402577235, i5, -1, "androidx.compose.material3.SwipeToDismissBox (SwipeToDismissBox.kt:224)");
                    }
                    if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    AnchoredDraggableState anchoredDraggableState9 = swipeToDismissBoxState.getAnchoredDraggableState();
                    Orientation orientation5 = Orientation.Horizontal;
                    if (z7) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    Modifier modifierM13650e5 = AnchoredDraggableKt.m13650e(modifier3, anchoredDraggableState9, orientation5, z9, false, null, 24, null);
                    Alignment.Companion companion13 = Alignment.INSTANCE;
                    boolean z115 = z7;
                    MeasurePolicy measurePolicyM5080h5 = BoxKt.m5080h(companion13.m16923o(), true);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d13 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e13 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13650e5);
                    ComposeUiNode.Companion companion14 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion14.m19969a();
                    Modifier modifier10 = modifier3;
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
                    Updater.m15877e(composerM15873a, measurePolicyM5080h5, companion14.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d13, companion14.m19973e());
                    function2M19970b = companion14.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e13, companion14.m19972d());
                    BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.f7298a;
                    Modifier.Companion companion15 = Modifier.INSTANCE;
                    Modifier modifierMo5090b5 = boxScopeInstance5.mo5090b(companion15);
                    int i112 = (i5 << 6) & 7168;
                    Arrangement arrangement5 = Arrangement.f7231a;
                    MeasurePolicy measurePolicyM5432b9 = RowKt.m5432b(arrangement5.m5026g(), companion13.m16920l(), composerMo14944y, 0);
                    iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d14 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e14 = ComposedModifierKt.m16934e(composerMo14944y, modifierMo5090b5);
                    function0M19969a2 = companion14.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a2);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a2 = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a2, measurePolicyM5432b9, companion14.m19971c());
                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d14, companion14.m19973e());
                    function2M19970b2 = companion14.m19970b();
                    if (composerM15873a2.getInserting()) {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    } else {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    }
                    Updater.m15877e(composerM15873a2, modifierM16934e14, companion14.m19972d());
                    RowScopeInstance rowScopeInstance5 = RowScopeInstance.f7721a;
                    function3.invoke(rowScopeInstance5, composerMo14944y, Integer.valueOf(((i112 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                    composerMo14944y.mo14926g();
                    AnchoredDraggableState anchoredDraggableState10 = swipeToDismissBoxState.getAnchoredDraggableState();
                    if ((i5 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean zMo14938s5 = z10 | composerMo14944y.mo14938s(z8);
                    if ((57344 & i5) == 16384) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    boolean z116 = zMo14938s5 | z11;
                    if ((i5 & 14) == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = z116 | z12;
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z13) {
                        objMo14909L = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<SwipeToDismissBoxValue>, ? extends SwipeToDismissBoxValue>>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final Pair m12959b(long j3, long j4) {
                                final float fM23637g = IntSize.m23637g(j3);
                                final boolean z117 = z5;
                                final boolean z20 = z8;
                                final boolean z21 = z6;
                                return TuplesKt.m150704a(AnchoredDraggableKt.m13646a(new Function1<DraggableAnchorsConfig<SwipeToDismissBoxValue>, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12960b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.Settled, 0.0f);
                                        if (z117) {
                                            draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.StartToEnd, z20 ? -fM23637g : fM23637g);
                                        }
                                        if (z21) {
                                            draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.EndToStart, z20 ? fM23637g : -fM23637g);
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12960b((DraggableAnchorsConfig) obj);
                                        return Unit.f175455a;
                                    }
                                }), swipeToDismissBoxState.m12967d());
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m12959b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<SwipeToDismissBoxValue>, ? extends SwipeToDismissBoxValue>>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final Pair m12959b(long j3, long j4) {
                                final float fM23637g = IntSize.m23637g(j3);
                                final boolean z117 = z5;
                                final boolean z20 = z8;
                                final boolean z21 = z6;
                                return TuplesKt.m150704a(AnchoredDraggableKt.m13646a(new Function1<DraggableAnchorsConfig<SwipeToDismissBoxValue>, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12960b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.Settled, 0.0f);
                                        if (z117) {
                                            draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.StartToEnd, z20 ? -fM23637g : fM23637g);
                                        }
                                        if (z21) {
                                            draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.EndToStart, z20 ? fM23637g : -fM23637g);
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12960b((DraggableAnchorsConfig) obj);
                                        return Unit.f175455a;
                                    }
                                }), swipeToDismissBoxState.m12967d());
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m12959b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Modifier modifierM13653h5 = AnchoredDraggableKt.m13653h(companion15, anchoredDraggableState10, orientation5, (Function2) objMo14909L);
                    int i113 = (i5 >> 9) & 7168;
                    MeasurePolicy measurePolicyM5432b10 = RowKt.m5432b(arrangement5.m5026g(), companion13.m16920l(), composerMo14944y, 0);
                    iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d15 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e15 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13653h5);
                    function0M19969a3 = companion14.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a3);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a3 = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a3, measurePolicyM5432b10, companion14.m19971c());
                    Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d15, companion14.m19973e());
                    function2M19970b3 = companion14.m19970b();
                    if (composerM15873a3.getInserting()) {
                        composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                        composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                    } else {
                        composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                        composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                    }
                    Updater.m15877e(composerM15873a3, modifierM16934e15, companion14.m19972d());
                    function4.invoke(rowScopeInstance5, composerMo14944y, Integer.valueOf(((i113 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                    composerMo14944y.mo14926g();
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z14 = z115;
                    z15 = z5;
                    z16 = z6;
                    modifier2 = modifier10;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier11 = modifier2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12961b(Composer composer2, int i114) {
                            SwipeToDismissBoxKt.m12957a(swipeToDismissBoxState, function3, modifier11, z15, z16, z14, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12961b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            z6 = z3;
            i10 = i4 & 32;
            if (i10 != 0) {
                i5 |= 196608;
                z7 = z4;
            } else {
                z7 = z4;
                if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14938s(z7)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
            }
            if ((i4 & 64) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i12 = 524288;
                }
                i5 |= i12;
            }
            if ((i5 & 599187) == 599186) {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z5 = true;
                }
                if (i8 != 0) {
                    z6 = true;
                }
                if (i10 != 0) {
                    z7 = true;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-402577235, i5, -1, "androidx.compose.material3.SwipeToDismissBox (SwipeToDismissBox.kt:224)");
                }
                if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                AnchoredDraggableState anchoredDraggableState11 = swipeToDismissBoxState.getAnchoredDraggableState();
                Orientation orientation6 = Orientation.Horizontal;
                if (z7) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                Modifier modifierM13650e6 = AnchoredDraggableKt.m13650e(modifier3, anchoredDraggableState11, orientation6, z9, false, null, 24, null);
                Alignment.Companion companion16 = Alignment.INSTANCE;
                boolean z117 = z7;
                MeasurePolicy measurePolicyM5080h6 = BoxKt.m5080h(companion16.m16923o(), true);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d16 = composerMo14944y.mo14923d();
                Modifier modifierM16934e16 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13650e6);
                ComposeUiNode.Companion companion17 = ComposeUiNode.INSTANCE;
                function0M19969a = companion17.m19969a();
                Modifier modifier12 = modifier3;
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
                Updater.m15877e(composerM15873a, measurePolicyM5080h6, companion17.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d16, companion17.m19973e());
                function2M19970b = companion17.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e16, companion17.m19972d());
                BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.f7298a;
                Modifier.Companion companion18 = Modifier.INSTANCE;
                Modifier modifierMo5090b6 = boxScopeInstance6.mo5090b(companion18);
                int i114 = (i5 << 6) & 7168;
                Arrangement arrangement6 = Arrangement.f7231a;
                MeasurePolicy measurePolicyM5432b11 = RowKt.m5432b(arrangement6.m5026g(), companion16.m16920l(), composerMo14944y, 0);
                iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d17 = composerMo14944y.mo14923d();
                Modifier modifierM16934e17 = ComposedModifierKt.m16934e(composerMo14944y, modifierMo5090b6);
                function0M19969a2 = companion17.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a2);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a2 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a2, measurePolicyM5432b11, companion17.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d17, companion17.m19973e());
                function2M19970b2 = companion17.m19970b();
                if (composerM15873a2.getInserting()) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                } else {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e17, companion17.m19972d());
                RowScopeInstance rowScopeInstance6 = RowScopeInstance.f7721a;
                function3.invoke(rowScopeInstance6, composerMo14944y, Integer.valueOf(((i114 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                composerMo14944y.mo14926g();
                AnchoredDraggableState anchoredDraggableState12 = swipeToDismissBoxState.getAnchoredDraggableState();
                if ((i5 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean zMo14938s6 = z10 | composerMo14944y.mo14938s(z8);
                if ((57344 & i5) == 16384) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z118 = zMo14938s6 | z11;
                if ((i5 & 14) == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z118 | z12;
                objMo14909L = composerMo14944y.mo14909L();
                if (z13) {
                    objMo14909L = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<SwipeToDismissBoxValue>, ? extends SwipeToDismissBoxValue>>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final Pair m12959b(long j3, long j4) {
                            final float fM23637g = IntSize.m23637g(j3);
                            final boolean z119 = z5;
                            final boolean z20 = z8;
                            final boolean z21 = z6;
                            return TuplesKt.m150704a(AnchoredDraggableKt.m13646a(new Function1<DraggableAnchorsConfig<SwipeToDismissBoxValue>, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12960b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                    draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.Settled, 0.0f);
                                    if (z119) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.StartToEnd, z20 ? -fM23637g : fM23637g);
                                    }
                                    if (z21) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.EndToStart, z20 ? fM23637g : -fM23637g);
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12960b((DraggableAnchorsConfig) obj);
                                    return Unit.f175455a;
                                }
                            }), swipeToDismissBoxState.m12967d());
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m12959b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<SwipeToDismissBoxValue>, ? extends SwipeToDismissBoxValue>>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final Pair m12959b(long j3, long j4) {
                            final float fM23637g = IntSize.m23637g(j3);
                            final boolean z119 = z5;
                            final boolean z20 = z8;
                            final boolean z21 = z6;
                            return TuplesKt.m150704a(AnchoredDraggableKt.m13646a(new Function1<DraggableAnchorsConfig<SwipeToDismissBoxValue>, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12960b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                    draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.Settled, 0.0f);
                                    if (z119) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.StartToEnd, z20 ? -fM23637g : fM23637g);
                                    }
                                    if (z21) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.EndToStart, z20 ? fM23637g : -fM23637g);
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12960b((DraggableAnchorsConfig) obj);
                                    return Unit.f175455a;
                                }
                            }), swipeToDismissBoxState.m12967d());
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m12959b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Modifier modifierM13653h6 = AnchoredDraggableKt.m13653h(companion18, anchoredDraggableState12, orientation6, (Function2) objMo14909L);
                int i115 = (i5 >> 9) & 7168;
                MeasurePolicy measurePolicyM5432b12 = RowKt.m5432b(arrangement6.m5026g(), companion16.m16920l(), composerMo14944y, 0);
                iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d18 = composerMo14944y.mo14923d();
                Modifier modifierM16934e18 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13653h6);
                function0M19969a3 = companion17.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a3);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a3 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a3, measurePolicyM5432b12, companion17.m19971c());
                Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d18, companion17.m19973e());
                function2M19970b3 = companion17.m19970b();
                if (composerM15873a3.getInserting()) {
                    composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                    composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                } else {
                    composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                    composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                }
                Updater.m15877e(composerM15873a3, modifierM16934e18, companion17.m19972d());
                function4.invoke(rowScopeInstance6, composerMo14944y, Integer.valueOf(((i115 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                composerMo14944y.mo14926g();
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z14 = z117;
                z15 = z5;
                z16 = z6;
                modifier2 = modifier12;
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z5 = true;
                }
                if (i8 != 0) {
                    z6 = true;
                }
                if (i10 != 0) {
                    z7 = true;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-402577235, i5, -1, "androidx.compose.material3.SwipeToDismissBox (SwipeToDismissBox.kt:224)");
                }
                if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                AnchoredDraggableState anchoredDraggableState13 = swipeToDismissBoxState.getAnchoredDraggableState();
                Orientation orientation7 = Orientation.Horizontal;
                if (z7) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                Modifier modifierM13650e7 = AnchoredDraggableKt.m13650e(modifier3, anchoredDraggableState13, orientation7, z9, false, null, 24, null);
                Alignment.Companion companion19 = Alignment.INSTANCE;
                boolean z119 = z7;
                MeasurePolicy measurePolicyM5080h7 = BoxKt.m5080h(companion19.m16923o(), true);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d19 = composerMo14944y.mo14923d();
                Modifier modifierM16934e19 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13650e7);
                ComposeUiNode.Companion companion110 = ComposeUiNode.INSTANCE;
                function0M19969a = companion110.m19969a();
                Modifier modifier13 = modifier3;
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
                Updater.m15877e(composerM15873a, measurePolicyM5080h7, companion110.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d19, companion110.m19973e());
                function2M19970b = companion110.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e19, companion110.m19972d());
                BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.f7298a;
                Modifier.Companion companion111 = Modifier.INSTANCE;
                Modifier modifierMo5090b7 = boxScopeInstance7.mo5090b(companion111);
                int i116 = (i5 << 6) & 7168;
                Arrangement arrangement7 = Arrangement.f7231a;
                MeasurePolicy measurePolicyM5432b13 = RowKt.m5432b(arrangement7.m5026g(), companion19.m16920l(), composerMo14944y, 0);
                iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d110 = composerMo14944y.mo14923d();
                Modifier modifierM16934e110 = ComposedModifierKt.m16934e(composerMo14944y, modifierMo5090b7);
                function0M19969a2 = companion110.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a2);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a2 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a2, measurePolicyM5432b13, companion110.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d110, companion110.m19973e());
                function2M19970b2 = companion110.m19970b();
                if (composerM15873a2.getInserting()) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                } else {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e110, companion110.m19972d());
                RowScopeInstance rowScopeInstance7 = RowScopeInstance.f7721a;
                function3.invoke(rowScopeInstance7, composerMo14944y, Integer.valueOf(((i116 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                composerMo14944y.mo14926g();
                AnchoredDraggableState anchoredDraggableState14 = swipeToDismissBoxState.getAnchoredDraggableState();
                if ((i5 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean zMo14938s7 = z10 | composerMo14944y.mo14938s(z8);
                if ((57344 & i5) == 16384) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z1110 = zMo14938s7 | z11;
                if ((i5 & 14) == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z1110 | z12;
                objMo14909L = composerMo14944y.mo14909L();
                if (z13) {
                    objMo14909L = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<SwipeToDismissBoxValue>, ? extends SwipeToDismissBoxValue>>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final Pair m12959b(long j3, long j4) {
                            final float fM23637g = IntSize.m23637g(j3);
                            final boolean z1111 = z5;
                            final boolean z20 = z8;
                            final boolean z21 = z6;
                            return TuplesKt.m150704a(AnchoredDraggableKt.m13646a(new Function1<DraggableAnchorsConfig<SwipeToDismissBoxValue>, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12960b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                    draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.Settled, 0.0f);
                                    if (z1111) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.StartToEnd, z20 ? -fM23637g : fM23637g);
                                    }
                                    if (z21) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.EndToStart, z20 ? fM23637g : -fM23637g);
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12960b((DraggableAnchorsConfig) obj);
                                    return Unit.f175455a;
                                }
                            }), swipeToDismissBoxState.m12967d());
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m12959b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<SwipeToDismissBoxValue>, ? extends SwipeToDismissBoxValue>>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final Pair m12959b(long j3, long j4) {
                            final float fM23637g = IntSize.m23637g(j3);
                            final boolean z1111 = z5;
                            final boolean z20 = z8;
                            final boolean z21 = z6;
                            return TuplesKt.m150704a(AnchoredDraggableKt.m13646a(new Function1<DraggableAnchorsConfig<SwipeToDismissBoxValue>, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12960b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                    draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.Settled, 0.0f);
                                    if (z1111) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.StartToEnd, z20 ? -fM23637g : fM23637g);
                                    }
                                    if (z21) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.EndToStart, z20 ? fM23637g : -fM23637g);
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12960b((DraggableAnchorsConfig) obj);
                                    return Unit.f175455a;
                                }
                            }), swipeToDismissBoxState.m12967d());
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m12959b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Modifier modifierM13653h7 = AnchoredDraggableKt.m13653h(companion111, anchoredDraggableState14, orientation7, (Function2) objMo14909L);
                int i117 = (i5 >> 9) & 7168;
                MeasurePolicy measurePolicyM5432b14 = RowKt.m5432b(arrangement7.m5026g(), companion19.m16920l(), composerMo14944y, 0);
                iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d111 = composerMo14944y.mo14923d();
                Modifier modifierM16934e111 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13653h7);
                function0M19969a3 = companion110.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a3);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a3 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a3, measurePolicyM5432b14, companion110.m19971c());
                Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d111, companion110.m19973e());
                function2M19970b3 = companion110.m19970b();
                if (composerM15873a3.getInserting()) {
                    composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                    composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                } else {
                    composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                    composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                }
                Updater.m15877e(composerM15873a3, modifierM16934e111, companion110.m19972d());
                function4.invoke(rowScopeInstance7, composerMo14944y, Integer.valueOf(((i117 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                composerMo14944y.mo14926g();
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z14 = z119;
                z15 = z5;
                z16 = z6;
                modifier2 = modifier13;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier14 = modifier2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12961b(Composer composer2, int i118) {
                        SwipeToDismissBoxKt.m12957a(swipeToDismissBoxState, function3, modifier14, z15, z16, z14, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12961b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        modifier2 = modifier;
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                z5 = z2;
                if (composerMo14944y.mo14938s(z5)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            i8 = i4 & 16;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    z6 = z3;
                    if (composerMo14944y.mo14938s(z6)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 32;
                if (i10 != 0) {
                    i5 |= 196608;
                    z7 = z4;
                } else {
                    z7 = z4;
                    if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14938s(z7)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i5 |= i11;
                    }
                }
                if ((i4 & 64) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i5 |= i12;
                }
                if ((i5 & 599187) == 599186) {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z5 = true;
                    }
                    if (i8 != 0) {
                        z6 = true;
                    }
                    if (i10 != 0) {
                        z7 = true;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-402577235, i5, -1, "androidx.compose.material3.SwipeToDismissBox (SwipeToDismissBox.kt:224)");
                    }
                    if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    AnchoredDraggableState anchoredDraggableState15 = swipeToDismissBoxState.getAnchoredDraggableState();
                    Orientation orientation8 = Orientation.Horizontal;
                    if (z7) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    Modifier modifierM13650e8 = AnchoredDraggableKt.m13650e(modifier3, anchoredDraggableState15, orientation8, z9, false, null, 24, null);
                    Alignment.Companion companion112 = Alignment.INSTANCE;
                    boolean z1111 = z7;
                    MeasurePolicy measurePolicyM5080h8 = BoxKt.m5080h(companion112.m16923o(), true);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d112 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e112 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13650e8);
                    ComposeUiNode.Companion companion113 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion113.m19969a();
                    Modifier modifier15 = modifier3;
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
                    Updater.m15877e(composerM15873a, measurePolicyM5080h8, companion113.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d112, companion113.m19973e());
                    function2M19970b = companion113.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e112, companion113.m19972d());
                    BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.f7298a;
                    Modifier.Companion companion114 = Modifier.INSTANCE;
                    Modifier modifierMo5090b8 = boxScopeInstance8.mo5090b(companion114);
                    int i118 = (i5 << 6) & 7168;
                    Arrangement arrangement8 = Arrangement.f7231a;
                    MeasurePolicy measurePolicyM5432b15 = RowKt.m5432b(arrangement8.m5026g(), companion112.m16920l(), composerMo14944y, 0);
                    iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d113 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e113 = ComposedModifierKt.m16934e(composerMo14944y, modifierMo5090b8);
                    function0M19969a2 = companion113.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a2);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a2 = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a2, measurePolicyM5432b15, companion113.m19971c());
                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d113, companion113.m19973e());
                    function2M19970b2 = companion113.m19970b();
                    if (composerM15873a2.getInserting()) {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    } else {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    }
                    Updater.m15877e(composerM15873a2, modifierM16934e113, companion113.m19972d());
                    RowScopeInstance rowScopeInstance8 = RowScopeInstance.f7721a;
                    function3.invoke(rowScopeInstance8, composerMo14944y, Integer.valueOf(((i118 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                    composerMo14944y.mo14926g();
                    AnchoredDraggableState anchoredDraggableState16 = swipeToDismissBoxState.getAnchoredDraggableState();
                    if ((i5 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean zMo14938s8 = z10 | composerMo14944y.mo14938s(z8);
                    if ((57344 & i5) == 16384) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    boolean z1112 = zMo14938s8 | z11;
                    if ((i5 & 14) == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = z1112 | z12;
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z13) {
                        objMo14909L = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<SwipeToDismissBoxValue>, ? extends SwipeToDismissBoxValue>>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final Pair m12959b(long j3, long j4) {
                                final float fM23637g = IntSize.m23637g(j3);
                                final boolean z1113 = z5;
                                final boolean z20 = z8;
                                final boolean z21 = z6;
                                return TuplesKt.m150704a(AnchoredDraggableKt.m13646a(new Function1<DraggableAnchorsConfig<SwipeToDismissBoxValue>, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12960b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.Settled, 0.0f);
                                        if (z1113) {
                                            draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.StartToEnd, z20 ? -fM23637g : fM23637g);
                                        }
                                        if (z21) {
                                            draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.EndToStart, z20 ? fM23637g : -fM23637g);
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12960b((DraggableAnchorsConfig) obj);
                                        return Unit.f175455a;
                                    }
                                }), swipeToDismissBoxState.m12967d());
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m12959b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<SwipeToDismissBoxValue>, ? extends SwipeToDismissBoxValue>>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final Pair m12959b(long j3, long j4) {
                                final float fM23637g = IntSize.m23637g(j3);
                                final boolean z1113 = z5;
                                final boolean z20 = z8;
                                final boolean z21 = z6;
                                return TuplesKt.m150704a(AnchoredDraggableKt.m13646a(new Function1<DraggableAnchorsConfig<SwipeToDismissBoxValue>, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12960b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.Settled, 0.0f);
                                        if (z1113) {
                                            draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.StartToEnd, z20 ? -fM23637g : fM23637g);
                                        }
                                        if (z21) {
                                            draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.EndToStart, z20 ? fM23637g : -fM23637g);
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12960b((DraggableAnchorsConfig) obj);
                                        return Unit.f175455a;
                                    }
                                }), swipeToDismissBoxState.m12967d());
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m12959b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Modifier modifierM13653h8 = AnchoredDraggableKt.m13653h(companion114, anchoredDraggableState16, orientation8, (Function2) objMo14909L);
                    int i119 = (i5 >> 9) & 7168;
                    MeasurePolicy measurePolicyM5432b16 = RowKt.m5432b(arrangement8.m5026g(), companion112.m16920l(), composerMo14944y, 0);
                    iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d114 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e114 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13653h8);
                    function0M19969a3 = companion113.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a3);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a3 = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a3, measurePolicyM5432b16, companion113.m19971c());
                    Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d114, companion113.m19973e());
                    function2M19970b3 = companion113.m19970b();
                    if (composerM15873a3.getInserting()) {
                        composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                        composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                    } else {
                        composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                        composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                    }
                    Updater.m15877e(composerM15873a3, modifierM16934e114, companion113.m19972d());
                    function4.invoke(rowScopeInstance8, composerMo14944y, Integer.valueOf(((i119 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                    composerMo14944y.mo14926g();
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z14 = z1111;
                    z15 = z5;
                    z16 = z6;
                    modifier2 = modifier15;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z5 = true;
                    }
                    if (i8 != 0) {
                        z6 = true;
                    }
                    if (i10 != 0) {
                        z7 = true;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-402577235, i5, -1, "androidx.compose.material3.SwipeToDismissBox (SwipeToDismissBox.kt:224)");
                    }
                    if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    AnchoredDraggableState anchoredDraggableState17 = swipeToDismissBoxState.getAnchoredDraggableState();
                    Orientation orientation9 = Orientation.Horizontal;
                    if (z7) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    Modifier modifierM13650e9 = AnchoredDraggableKt.m13650e(modifier3, anchoredDraggableState17, orientation9, z9, false, null, 24, null);
                    Alignment.Companion companion115 = Alignment.INSTANCE;
                    boolean z1113 = z7;
                    MeasurePolicy measurePolicyM5080h9 = BoxKt.m5080h(companion115.m16923o(), true);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d115 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e115 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13650e9);
                    ComposeUiNode.Companion companion116 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion116.m19969a();
                    Modifier modifier16 = modifier3;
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
                    Updater.m15877e(composerM15873a, measurePolicyM5080h9, companion116.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d115, companion116.m19973e());
                    function2M19970b = companion116.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e115, companion116.m19972d());
                    BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.f7298a;
                    Modifier.Companion companion117 = Modifier.INSTANCE;
                    Modifier modifierMo5090b9 = boxScopeInstance9.mo5090b(companion117);
                    int i1110 = (i5 << 6) & 7168;
                    Arrangement arrangement9 = Arrangement.f7231a;
                    MeasurePolicy measurePolicyM5432b17 = RowKt.m5432b(arrangement9.m5026g(), companion115.m16920l(), composerMo14944y, 0);
                    iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d116 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e116 = ComposedModifierKt.m16934e(composerMo14944y, modifierMo5090b9);
                    function0M19969a2 = companion116.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a2);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a2 = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a2, measurePolicyM5432b17, companion116.m19971c());
                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d116, companion116.m19973e());
                    function2M19970b2 = companion116.m19970b();
                    if (composerM15873a2.getInserting()) {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    } else {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    }
                    Updater.m15877e(composerM15873a2, modifierM16934e116, companion116.m19972d());
                    RowScopeInstance rowScopeInstance9 = RowScopeInstance.f7721a;
                    function3.invoke(rowScopeInstance9, composerMo14944y, Integer.valueOf(((i1110 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                    composerMo14944y.mo14926g();
                    AnchoredDraggableState anchoredDraggableState18 = swipeToDismissBoxState.getAnchoredDraggableState();
                    if ((i5 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean zMo14938s9 = z10 | composerMo14944y.mo14938s(z8);
                    if ((57344 & i5) == 16384) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    boolean z1114 = zMo14938s9 | z11;
                    if ((i5 & 14) == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = z1114 | z12;
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z13) {
                        objMo14909L = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<SwipeToDismissBoxValue>, ? extends SwipeToDismissBoxValue>>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final Pair m12959b(long j3, long j4) {
                                final float fM23637g = IntSize.m23637g(j3);
                                final boolean z1115 = z5;
                                final boolean z20 = z8;
                                final boolean z21 = z6;
                                return TuplesKt.m150704a(AnchoredDraggableKt.m13646a(new Function1<DraggableAnchorsConfig<SwipeToDismissBoxValue>, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12960b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.Settled, 0.0f);
                                        if (z1115) {
                                            draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.StartToEnd, z20 ? -fM23637g : fM23637g);
                                        }
                                        if (z21) {
                                            draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.EndToStart, z20 ? fM23637g : -fM23637g);
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12960b((DraggableAnchorsConfig) obj);
                                        return Unit.f175455a;
                                    }
                                }), swipeToDismissBoxState.m12967d());
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m12959b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<SwipeToDismissBoxValue>, ? extends SwipeToDismissBoxValue>>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final Pair m12959b(long j3, long j4) {
                                final float fM23637g = IntSize.m23637g(j3);
                                final boolean z1115 = z5;
                                final boolean z20 = z8;
                                final boolean z21 = z6;
                                return TuplesKt.m150704a(AnchoredDraggableKt.m13646a(new Function1<DraggableAnchorsConfig<SwipeToDismissBoxValue>, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12960b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.Settled, 0.0f);
                                        if (z1115) {
                                            draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.StartToEnd, z20 ? -fM23637g : fM23637g);
                                        }
                                        if (z21) {
                                            draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.EndToStart, z20 ? fM23637g : -fM23637g);
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12960b((DraggableAnchorsConfig) obj);
                                        return Unit.f175455a;
                                    }
                                }), swipeToDismissBoxState.m12967d());
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m12959b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Modifier modifierM13653h9 = AnchoredDraggableKt.m13653h(companion117, anchoredDraggableState18, orientation9, (Function2) objMo14909L);
                    int i1111 = (i5 >> 9) & 7168;
                    MeasurePolicy measurePolicyM5432b18 = RowKt.m5432b(arrangement9.m5026g(), companion115.m16920l(), composerMo14944y, 0);
                    iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d117 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e117 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13653h9);
                    function0M19969a3 = companion116.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a3);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a3 = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a3, measurePolicyM5432b18, companion116.m19971c());
                    Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d117, companion116.m19973e());
                    function2M19970b3 = companion116.m19970b();
                    if (composerM15873a3.getInserting()) {
                        composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                        composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                    } else {
                        composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                        composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                    }
                    Updater.m15877e(composerM15873a3, modifierM16934e117, companion116.m19972d());
                    function4.invoke(rowScopeInstance9, composerMo14944y, Integer.valueOf(((i1111 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                    composerMo14944y.mo14926g();
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z14 = z1113;
                    z15 = z5;
                    z16 = z6;
                    modifier2 = modifier16;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier17 = modifier2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12961b(Composer composer2, int i1112) {
                            SwipeToDismissBoxKt.m12957a(swipeToDismissBoxState, function3, modifier17, z15, z16, z14, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12961b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            z6 = z3;
            i10 = i4 & 32;
            if (i10 != 0) {
                i5 |= 196608;
                z7 = z4;
            } else {
                z7 = z4;
                if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14938s(z7)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
            }
            if ((i4 & 64) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i12 = 524288;
                }
                i5 |= i12;
            }
            if ((i5 & 599187) == 599186) {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z5 = true;
                }
                if (i8 != 0) {
                    z6 = true;
                }
                if (i10 != 0) {
                    z7 = true;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-402577235, i5, -1, "androidx.compose.material3.SwipeToDismissBox (SwipeToDismissBox.kt:224)");
                }
                if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                AnchoredDraggableState anchoredDraggableState19 = swipeToDismissBoxState.getAnchoredDraggableState();
                Orientation orientation10 = Orientation.Horizontal;
                if (z7) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                Modifier modifierM13650e10 = AnchoredDraggableKt.m13650e(modifier3, anchoredDraggableState19, orientation10, z9, false, null, 24, null);
                Alignment.Companion companion118 = Alignment.INSTANCE;
                boolean z1115 = z7;
                MeasurePolicy measurePolicyM5080h10 = BoxKt.m5080h(companion118.m16923o(), true);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d118 = composerMo14944y.mo14923d();
                Modifier modifierM16934e118 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13650e10);
                ComposeUiNode.Companion companion119 = ComposeUiNode.INSTANCE;
                function0M19969a = companion119.m19969a();
                Modifier modifier18 = modifier3;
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
                Updater.m15877e(composerM15873a, measurePolicyM5080h10, companion119.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d118, companion119.m19973e());
                function2M19970b = companion119.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e118, companion119.m19972d());
                BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.f7298a;
                Modifier.Companion companion1110 = Modifier.INSTANCE;
                Modifier modifierMo5090b10 = boxScopeInstance10.mo5090b(companion1110);
                int i1112 = (i5 << 6) & 7168;
                Arrangement arrangement10 = Arrangement.f7231a;
                MeasurePolicy measurePolicyM5432b19 = RowKt.m5432b(arrangement10.m5026g(), companion118.m16920l(), composerMo14944y, 0);
                iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d119 = composerMo14944y.mo14923d();
                Modifier modifierM16934e119 = ComposedModifierKt.m16934e(composerMo14944y, modifierMo5090b10);
                function0M19969a2 = companion119.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a2);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a2 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a2, measurePolicyM5432b19, companion119.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d119, companion119.m19973e());
                function2M19970b2 = companion119.m19970b();
                if (composerM15873a2.getInserting()) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                } else {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e119, companion119.m19972d());
                RowScopeInstance rowScopeInstance10 = RowScopeInstance.f7721a;
                function3.invoke(rowScopeInstance10, composerMo14944y, Integer.valueOf(((i1112 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                composerMo14944y.mo14926g();
                AnchoredDraggableState anchoredDraggableState110 = swipeToDismissBoxState.getAnchoredDraggableState();
                if ((i5 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean zMo14938s10 = z10 | composerMo14944y.mo14938s(z8);
                if ((57344 & i5) == 16384) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z1116 = zMo14938s10 | z11;
                if ((i5 & 14) == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z1116 | z12;
                objMo14909L = composerMo14944y.mo14909L();
                if (z13) {
                    objMo14909L = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<SwipeToDismissBoxValue>, ? extends SwipeToDismissBoxValue>>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final Pair m12959b(long j3, long j4) {
                            final float fM23637g = IntSize.m23637g(j3);
                            final boolean z1117 = z5;
                            final boolean z20 = z8;
                            final boolean z21 = z6;
                            return TuplesKt.m150704a(AnchoredDraggableKt.m13646a(new Function1<DraggableAnchorsConfig<SwipeToDismissBoxValue>, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12960b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                    draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.Settled, 0.0f);
                                    if (z1117) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.StartToEnd, z20 ? -fM23637g : fM23637g);
                                    }
                                    if (z21) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.EndToStart, z20 ? fM23637g : -fM23637g);
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12960b((DraggableAnchorsConfig) obj);
                                    return Unit.f175455a;
                                }
                            }), swipeToDismissBoxState.m12967d());
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m12959b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<SwipeToDismissBoxValue>, ? extends SwipeToDismissBoxValue>>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final Pair m12959b(long j3, long j4) {
                            final float fM23637g = IntSize.m23637g(j3);
                            final boolean z1117 = z5;
                            final boolean z20 = z8;
                            final boolean z21 = z6;
                            return TuplesKt.m150704a(AnchoredDraggableKt.m13646a(new Function1<DraggableAnchorsConfig<SwipeToDismissBoxValue>, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12960b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                    draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.Settled, 0.0f);
                                    if (z1117) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.StartToEnd, z20 ? -fM23637g : fM23637g);
                                    }
                                    if (z21) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.EndToStart, z20 ? fM23637g : -fM23637g);
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12960b((DraggableAnchorsConfig) obj);
                                    return Unit.f175455a;
                                }
                            }), swipeToDismissBoxState.m12967d());
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m12959b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Modifier modifierM13653h10 = AnchoredDraggableKt.m13653h(companion1110, anchoredDraggableState110, orientation10, (Function2) objMo14909L);
                int i1113 = (i5 >> 9) & 7168;
                MeasurePolicy measurePolicyM5432b110 = RowKt.m5432b(arrangement10.m5026g(), companion118.m16920l(), composerMo14944y, 0);
                iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d1110 = composerMo14944y.mo14923d();
                Modifier modifierM16934e1110 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13653h10);
                function0M19969a3 = companion119.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a3);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a3 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a3, measurePolicyM5432b110, companion119.m19971c());
                Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d1110, companion119.m19973e());
                function2M19970b3 = companion119.m19970b();
                if (composerM15873a3.getInserting()) {
                    composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                    composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                } else {
                    composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                    composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                }
                Updater.m15877e(composerM15873a3, modifierM16934e1110, companion119.m19972d());
                function4.invoke(rowScopeInstance10, composerMo14944y, Integer.valueOf(((i1113 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                composerMo14944y.mo14926g();
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z14 = z1115;
                z15 = z5;
                z16 = z6;
                modifier2 = modifier18;
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z5 = true;
                }
                if (i8 != 0) {
                    z6 = true;
                }
                if (i10 != 0) {
                    z7 = true;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-402577235, i5, -1, "androidx.compose.material3.SwipeToDismissBox (SwipeToDismissBox.kt:224)");
                }
                if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                AnchoredDraggableState anchoredDraggableState111 = swipeToDismissBoxState.getAnchoredDraggableState();
                Orientation orientation11 = Orientation.Horizontal;
                if (z7) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                Modifier modifierM13650e11 = AnchoredDraggableKt.m13650e(modifier3, anchoredDraggableState111, orientation11, z9, false, null, 24, null);
                Alignment.Companion companion1111 = Alignment.INSTANCE;
                boolean z1117 = z7;
                MeasurePolicy measurePolicyM5080h11 = BoxKt.m5080h(companion1111.m16923o(), true);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d1111 = composerMo14944y.mo14923d();
                Modifier modifierM16934e1111 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13650e11);
                ComposeUiNode.Companion companion1112 = ComposeUiNode.INSTANCE;
                function0M19969a = companion1112.m19969a();
                Modifier modifier19 = modifier3;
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
                Updater.m15877e(composerM15873a, measurePolicyM5080h11, companion1112.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d1111, companion1112.m19973e());
                function2M19970b = companion1112.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e1111, companion1112.m19972d());
                BoxScopeInstance boxScopeInstance11 = BoxScopeInstance.f7298a;
                Modifier.Companion companion1113 = Modifier.INSTANCE;
                Modifier modifierMo5090b11 = boxScopeInstance11.mo5090b(companion1113);
                int i1114 = (i5 << 6) & 7168;
                Arrangement arrangement11 = Arrangement.f7231a;
                MeasurePolicy measurePolicyM5432b111 = RowKt.m5432b(arrangement11.m5026g(), companion1111.m16920l(), composerMo14944y, 0);
                iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d1112 = composerMo14944y.mo14923d();
                Modifier modifierM16934e1112 = ComposedModifierKt.m16934e(composerMo14944y, modifierMo5090b11);
                function0M19969a2 = companion1112.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a2);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a2 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a2, measurePolicyM5432b111, companion1112.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d1112, companion1112.m19973e());
                function2M19970b2 = companion1112.m19970b();
                if (composerM15873a2.getInserting()) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                } else {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e1112, companion1112.m19972d());
                RowScopeInstance rowScopeInstance11 = RowScopeInstance.f7721a;
                function3.invoke(rowScopeInstance11, composerMo14944y, Integer.valueOf(((i1114 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                composerMo14944y.mo14926g();
                AnchoredDraggableState anchoredDraggableState112 = swipeToDismissBoxState.getAnchoredDraggableState();
                if ((i5 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean zMo14938s11 = z10 | composerMo14944y.mo14938s(z8);
                if ((57344 & i5) == 16384) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z1118 = zMo14938s11 | z11;
                if ((i5 & 14) == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z1118 | z12;
                objMo14909L = composerMo14944y.mo14909L();
                if (z13) {
                    objMo14909L = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<SwipeToDismissBoxValue>, ? extends SwipeToDismissBoxValue>>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final Pair m12959b(long j3, long j4) {
                            final float fM23637g = IntSize.m23637g(j3);
                            final boolean z1119 = z5;
                            final boolean z20 = z8;
                            final boolean z21 = z6;
                            return TuplesKt.m150704a(AnchoredDraggableKt.m13646a(new Function1<DraggableAnchorsConfig<SwipeToDismissBoxValue>, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12960b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                    draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.Settled, 0.0f);
                                    if (z1119) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.StartToEnd, z20 ? -fM23637g : fM23637g);
                                    }
                                    if (z21) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.EndToStart, z20 ? fM23637g : -fM23637g);
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12960b((DraggableAnchorsConfig) obj);
                                    return Unit.f175455a;
                                }
                            }), swipeToDismissBoxState.m12967d());
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m12959b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<SwipeToDismissBoxValue>, ? extends SwipeToDismissBoxValue>>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final Pair m12959b(long j3, long j4) {
                            final float fM23637g = IntSize.m23637g(j3);
                            final boolean z1119 = z5;
                            final boolean z20 = z8;
                            final boolean z21 = z6;
                            return TuplesKt.m150704a(AnchoredDraggableKt.m13646a(new Function1<DraggableAnchorsConfig<SwipeToDismissBoxValue>, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12960b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                    draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.Settled, 0.0f);
                                    if (z1119) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.StartToEnd, z20 ? -fM23637g : fM23637g);
                                    }
                                    if (z21) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.EndToStart, z20 ? fM23637g : -fM23637g);
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12960b((DraggableAnchorsConfig) obj);
                                    return Unit.f175455a;
                                }
                            }), swipeToDismissBoxState.m12967d());
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m12959b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Modifier modifierM13653h11 = AnchoredDraggableKt.m13653h(companion1113, anchoredDraggableState112, orientation11, (Function2) objMo14909L);
                int i1115 = (i5 >> 9) & 7168;
                MeasurePolicy measurePolicyM5432b112 = RowKt.m5432b(arrangement11.m5026g(), companion1111.m16920l(), composerMo14944y, 0);
                iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d1113 = composerMo14944y.mo14923d();
                Modifier modifierM16934e1113 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13653h11);
                function0M19969a3 = companion1112.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a3);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a3 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a3, measurePolicyM5432b112, companion1112.m19971c());
                Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d1113, companion1112.m19973e());
                function2M19970b3 = companion1112.m19970b();
                if (composerM15873a3.getInserting()) {
                    composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                    composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                } else {
                    composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                    composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                }
                Updater.m15877e(composerM15873a3, modifierM16934e1113, companion1112.m19972d());
                function4.invoke(rowScopeInstance11, composerMo14944y, Integer.valueOf(((i1115 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                composerMo14944y.mo14926g();
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z14 = z1117;
                z15 = z5;
                z16 = z6;
                modifier2 = modifier19;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier110 = modifier2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12961b(Composer composer2, int i1116) {
                        SwipeToDismissBoxKt.m12957a(swipeToDismissBoxState, function3, modifier110, z15, z16, z14, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12961b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        z5 = z2;
        i8 = i4 & 16;
        if (i8 != 0) {
            if ((i3 & 24576) == 0) {
                z6 = z3;
                if (composerMo14944y.mo14938s(z6)) {
                    i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i9 = Segment.SIZE;
                }
                i5 |= i9;
            }
            i10 = i4 & 32;
            if (i10 != 0) {
                i5 |= 196608;
                z7 = z4;
            } else {
                z7 = z4;
                if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14938s(z7)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
            }
            if ((i4 & 64) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i12 = 524288;
                }
                i5 |= i12;
            }
            if ((i5 & 599187) == 599186) {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z5 = true;
                }
                if (i8 != 0) {
                    z6 = true;
                }
                if (i10 != 0) {
                    z7 = true;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-402577235, i5, -1, "androidx.compose.material3.SwipeToDismissBox (SwipeToDismissBox.kt:224)");
                }
                if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                AnchoredDraggableState anchoredDraggableState113 = swipeToDismissBoxState.getAnchoredDraggableState();
                Orientation orientation12 = Orientation.Horizontal;
                if (z7) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                Modifier modifierM13650e12 = AnchoredDraggableKt.m13650e(modifier3, anchoredDraggableState113, orientation12, z9, false, null, 24, null);
                Alignment.Companion companion1114 = Alignment.INSTANCE;
                boolean z1119 = z7;
                MeasurePolicy measurePolicyM5080h12 = BoxKt.m5080h(companion1114.m16923o(), true);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d1114 = composerMo14944y.mo14923d();
                Modifier modifierM16934e1114 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13650e12);
                ComposeUiNode.Companion companion1115 = ComposeUiNode.INSTANCE;
                function0M19969a = companion1115.m19969a();
                Modifier modifier111 = modifier3;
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
                Updater.m15877e(composerM15873a, measurePolicyM5080h12, companion1115.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d1114, companion1115.m19973e());
                function2M19970b = companion1115.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e1114, companion1115.m19972d());
                BoxScopeInstance boxScopeInstance12 = BoxScopeInstance.f7298a;
                Modifier.Companion companion1116 = Modifier.INSTANCE;
                Modifier modifierMo5090b12 = boxScopeInstance12.mo5090b(companion1116);
                int i1116 = (i5 << 6) & 7168;
                Arrangement arrangement12 = Arrangement.f7231a;
                MeasurePolicy measurePolicyM5432b113 = RowKt.m5432b(arrangement12.m5026g(), companion1114.m16920l(), composerMo14944y, 0);
                iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d1115 = composerMo14944y.mo14923d();
                Modifier modifierM16934e1115 = ComposedModifierKt.m16934e(composerMo14944y, modifierMo5090b12);
                function0M19969a2 = companion1115.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a2);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a2 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a2, measurePolicyM5432b113, companion1115.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d1115, companion1115.m19973e());
                function2M19970b2 = companion1115.m19970b();
                if (composerM15873a2.getInserting()) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                } else {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e1115, companion1115.m19972d());
                RowScopeInstance rowScopeInstance12 = RowScopeInstance.f7721a;
                function3.invoke(rowScopeInstance12, composerMo14944y, Integer.valueOf(((i1116 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                composerMo14944y.mo14926g();
                AnchoredDraggableState anchoredDraggableState114 = swipeToDismissBoxState.getAnchoredDraggableState();
                if ((i5 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean zMo14938s12 = z10 | composerMo14944y.mo14938s(z8);
                if ((57344 & i5) == 16384) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z11110 = zMo14938s12 | z11;
                if ((i5 & 14) == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z11110 | z12;
                objMo14909L = composerMo14944y.mo14909L();
                if (z13) {
                    objMo14909L = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<SwipeToDismissBoxValue>, ? extends SwipeToDismissBoxValue>>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final Pair m12959b(long j3, long j4) {
                            final float fM23637g = IntSize.m23637g(j3);
                            final boolean z11111 = z5;
                            final boolean z20 = z8;
                            final boolean z21 = z6;
                            return TuplesKt.m150704a(AnchoredDraggableKt.m13646a(new Function1<DraggableAnchorsConfig<SwipeToDismissBoxValue>, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12960b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                    draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.Settled, 0.0f);
                                    if (z11111) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.StartToEnd, z20 ? -fM23637g : fM23637g);
                                    }
                                    if (z21) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.EndToStart, z20 ? fM23637g : -fM23637g);
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12960b((DraggableAnchorsConfig) obj);
                                    return Unit.f175455a;
                                }
                            }), swipeToDismissBoxState.m12967d());
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m12959b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<SwipeToDismissBoxValue>, ? extends SwipeToDismissBoxValue>>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final Pair m12959b(long j3, long j4) {
                            final float fM23637g = IntSize.m23637g(j3);
                            final boolean z11111 = z5;
                            final boolean z20 = z8;
                            final boolean z21 = z6;
                            return TuplesKt.m150704a(AnchoredDraggableKt.m13646a(new Function1<DraggableAnchorsConfig<SwipeToDismissBoxValue>, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12960b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                    draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.Settled, 0.0f);
                                    if (z11111) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.StartToEnd, z20 ? -fM23637g : fM23637g);
                                    }
                                    if (z21) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.EndToStart, z20 ? fM23637g : -fM23637g);
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12960b((DraggableAnchorsConfig) obj);
                                    return Unit.f175455a;
                                }
                            }), swipeToDismissBoxState.m12967d());
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m12959b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Modifier modifierM13653h12 = AnchoredDraggableKt.m13653h(companion1116, anchoredDraggableState114, orientation12, (Function2) objMo14909L);
                int i1117 = (i5 >> 9) & 7168;
                MeasurePolicy measurePolicyM5432b114 = RowKt.m5432b(arrangement12.m5026g(), companion1114.m16920l(), composerMo14944y, 0);
                iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d1116 = composerMo14944y.mo14923d();
                Modifier modifierM16934e1116 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13653h12);
                function0M19969a3 = companion1115.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a3);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a3 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a3, measurePolicyM5432b114, companion1115.m19971c());
                Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d1116, companion1115.m19973e());
                function2M19970b3 = companion1115.m19970b();
                if (composerM15873a3.getInserting()) {
                    composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                    composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                } else {
                    composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                    composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                }
                Updater.m15877e(composerM15873a3, modifierM16934e1116, companion1115.m19972d());
                function4.invoke(rowScopeInstance12, composerMo14944y, Integer.valueOf(((i1117 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                composerMo14944y.mo14926g();
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z14 = z1119;
                z15 = z5;
                z16 = z6;
                modifier2 = modifier111;
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z5 = true;
                }
                if (i8 != 0) {
                    z6 = true;
                }
                if (i10 != 0) {
                    z7 = true;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-402577235, i5, -1, "androidx.compose.material3.SwipeToDismissBox (SwipeToDismissBox.kt:224)");
                }
                if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                AnchoredDraggableState anchoredDraggableState115 = swipeToDismissBoxState.getAnchoredDraggableState();
                Orientation orientation13 = Orientation.Horizontal;
                if (z7) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                Modifier modifierM13650e13 = AnchoredDraggableKt.m13650e(modifier3, anchoredDraggableState115, orientation13, z9, false, null, 24, null);
                Alignment.Companion companion1117 = Alignment.INSTANCE;
                boolean z11111 = z7;
                MeasurePolicy measurePolicyM5080h13 = BoxKt.m5080h(companion1117.m16923o(), true);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d1117 = composerMo14944y.mo14923d();
                Modifier modifierM16934e1117 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13650e13);
                ComposeUiNode.Companion companion1118 = ComposeUiNode.INSTANCE;
                function0M19969a = companion1118.m19969a();
                Modifier modifier112 = modifier3;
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
                Updater.m15877e(composerM15873a, measurePolicyM5080h13, companion1118.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d1117, companion1118.m19973e());
                function2M19970b = companion1118.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e1117, companion1118.m19972d());
                BoxScopeInstance boxScopeInstance13 = BoxScopeInstance.f7298a;
                Modifier.Companion companion1119 = Modifier.INSTANCE;
                Modifier modifierMo5090b13 = boxScopeInstance13.mo5090b(companion1119);
                int i1118 = (i5 << 6) & 7168;
                Arrangement arrangement13 = Arrangement.f7231a;
                MeasurePolicy measurePolicyM5432b115 = RowKt.m5432b(arrangement13.m5026g(), companion1117.m16920l(), composerMo14944y, 0);
                iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d1118 = composerMo14944y.mo14923d();
                Modifier modifierM16934e1118 = ComposedModifierKt.m16934e(composerMo14944y, modifierMo5090b13);
                function0M19969a2 = companion1118.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a2);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a2 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a2, measurePolicyM5432b115, companion1118.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d1118, companion1118.m19973e());
                function2M19970b2 = companion1118.m19970b();
                if (composerM15873a2.getInserting()) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                } else {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e1118, companion1118.m19972d());
                RowScopeInstance rowScopeInstance13 = RowScopeInstance.f7721a;
                function3.invoke(rowScopeInstance13, composerMo14944y, Integer.valueOf(((i1118 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                composerMo14944y.mo14926g();
                AnchoredDraggableState anchoredDraggableState116 = swipeToDismissBoxState.getAnchoredDraggableState();
                if ((i5 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean zMo14938s13 = z10 | composerMo14944y.mo14938s(z8);
                if ((57344 & i5) == 16384) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z11112 = zMo14938s13 | z11;
                if ((i5 & 14) == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z11112 | z12;
                objMo14909L = composerMo14944y.mo14909L();
                if (z13) {
                    objMo14909L = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<SwipeToDismissBoxValue>, ? extends SwipeToDismissBoxValue>>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final Pair m12959b(long j3, long j4) {
                            final float fM23637g = IntSize.m23637g(j3);
                            final boolean z11113 = z5;
                            final boolean z20 = z8;
                            final boolean z21 = z6;
                            return TuplesKt.m150704a(AnchoredDraggableKt.m13646a(new Function1<DraggableAnchorsConfig<SwipeToDismissBoxValue>, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12960b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                    draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.Settled, 0.0f);
                                    if (z11113) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.StartToEnd, z20 ? -fM23637g : fM23637g);
                                    }
                                    if (z21) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.EndToStart, z20 ? fM23637g : -fM23637g);
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12960b((DraggableAnchorsConfig) obj);
                                    return Unit.f175455a;
                                }
                            }), swipeToDismissBoxState.m12967d());
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m12959b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<SwipeToDismissBoxValue>, ? extends SwipeToDismissBoxValue>>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final Pair m12959b(long j3, long j4) {
                            final float fM23637g = IntSize.m23637g(j3);
                            final boolean z11113 = z5;
                            final boolean z20 = z8;
                            final boolean z21 = z6;
                            return TuplesKt.m150704a(AnchoredDraggableKt.m13646a(new Function1<DraggableAnchorsConfig<SwipeToDismissBoxValue>, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12960b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                    draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.Settled, 0.0f);
                                    if (z11113) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.StartToEnd, z20 ? -fM23637g : fM23637g);
                                    }
                                    if (z21) {
                                        draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.EndToStart, z20 ? fM23637g : -fM23637g);
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12960b((DraggableAnchorsConfig) obj);
                                    return Unit.f175455a;
                                }
                            }), swipeToDismissBoxState.m12967d());
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m12959b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Modifier modifierM13653h13 = AnchoredDraggableKt.m13653h(companion1119, anchoredDraggableState116, orientation13, (Function2) objMo14909L);
                int i1119 = (i5 >> 9) & 7168;
                MeasurePolicy measurePolicyM5432b116 = RowKt.m5432b(arrangement13.m5026g(), companion1117.m16920l(), composerMo14944y, 0);
                iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d1119 = composerMo14944y.mo14923d();
                Modifier modifierM16934e1119 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13653h13);
                function0M19969a3 = companion1118.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a3);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a3 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a3, measurePolicyM5432b116, companion1118.m19971c());
                Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d1119, companion1118.m19973e());
                function2M19970b3 = companion1118.m19970b();
                if (composerM15873a3.getInserting()) {
                    composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                    composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                } else {
                    composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                    composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                }
                Updater.m15877e(composerM15873a3, modifierM16934e1119, companion1118.m19972d());
                function4.invoke(rowScopeInstance13, composerMo14944y, Integer.valueOf(((i1119 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                composerMo14944y.mo14926g();
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z14 = z11111;
                z15 = z5;
                z16 = z6;
                modifier2 = modifier112;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier113 = modifier2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12961b(Composer composer2, int i11110) {
                        SwipeToDismissBoxKt.m12957a(swipeToDismissBoxState, function3, modifier113, z15, z16, z14, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12961b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        z6 = z3;
        i10 = i4 & 32;
        if (i10 != 0) {
            i5 |= 196608;
            z7 = z4;
        } else {
            z7 = z4;
            if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14938s(z7)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i5 |= i11;
            }
        }
        if ((i4 & 64) != 0) {
            i5 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (composerMo14944y.mo14911N(function4)) {
                i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i12 = 524288;
            }
            i5 |= i12;
        }
        if ((i5 & 599187) == 599186) {
            if (i13 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                z5 = true;
            }
            if (i8 != 0) {
                z6 = true;
            }
            if (i10 != 0) {
                z7 = true;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-402577235, i5, -1, "androidx.compose.material3.SwipeToDismissBox (SwipeToDismissBox.kt:224)");
            }
            if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                z8 = true;
            } else {
                z8 = false;
            }
            AnchoredDraggableState anchoredDraggableState117 = swipeToDismissBoxState.getAnchoredDraggableState();
            Orientation orientation14 = Orientation.Horizontal;
            if (z7) {
                z9 = false;
            } else {
                z9 = false;
            }
            Modifier modifierM13650e14 = AnchoredDraggableKt.m13650e(modifier3, anchoredDraggableState117, orientation14, z9, false, null, 24, null);
            Alignment.Companion companion11110 = Alignment.INSTANCE;
            boolean z11113 = z7;
            MeasurePolicy measurePolicyM5080h14 = BoxKt.m5080h(companion11110.m16923o(), true);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d11110 = composerMo14944y.mo14923d();
            Modifier modifierM16934e11110 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13650e14);
            ComposeUiNode.Companion companion11111 = ComposeUiNode.INSTANCE;
            function0M19969a = companion11111.m19969a();
            Modifier modifier114 = modifier3;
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
            Updater.m15877e(composerM15873a, measurePolicyM5080h14, companion11111.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d11110, companion11111.m19973e());
            function2M19970b = companion11111.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e11110, companion11111.m19972d());
            BoxScopeInstance boxScopeInstance14 = BoxScopeInstance.f7298a;
            Modifier.Companion companion11112 = Modifier.INSTANCE;
            Modifier modifierMo5090b14 = boxScopeInstance14.mo5090b(companion11112);
            int i11110 = (i5 << 6) & 7168;
            Arrangement arrangement14 = Arrangement.f7231a;
            MeasurePolicy measurePolicyM5432b117 = RowKt.m5432b(arrangement14.m5026g(), companion11110.m16920l(), composerMo14944y, 0);
            iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d11111 = composerMo14944y.mo14923d();
            Modifier modifierM16934e11111 = ComposedModifierKt.m16934e(composerMo14944y, modifierMo5090b14);
            function0M19969a2 = companion11111.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a2);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a2 = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a2, measurePolicyM5432b117, companion11111.m19971c());
            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d11111, companion11111.m19973e());
            function2M19970b2 = companion11111.m19970b();
            if (composerM15873a2.getInserting()) {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            } else {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            }
            Updater.m15877e(composerM15873a2, modifierM16934e11111, companion11111.m19972d());
            RowScopeInstance rowScopeInstance14 = RowScopeInstance.f7721a;
            function3.invoke(rowScopeInstance14, composerMo14944y, Integer.valueOf(((i11110 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
            composerMo14944y.mo14926g();
            AnchoredDraggableState anchoredDraggableState118 = swipeToDismissBoxState.getAnchoredDraggableState();
            if ((i5 & 7168) == 2048) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean zMo14938s14 = z10 | composerMo14944y.mo14938s(z8);
            if ((57344 & i5) == 16384) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean z11114 = zMo14938s14 | z11;
            if ((i5 & 14) == 4) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = z11114 | z12;
            objMo14909L = composerMo14944y.mo14909L();
            if (z13) {
                objMo14909L = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<SwipeToDismissBoxValue>, ? extends SwipeToDismissBoxValue>>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final Pair m12959b(long j3, long j4) {
                        final float fM23637g = IntSize.m23637g(j3);
                        final boolean z11115 = z5;
                        final boolean z20 = z8;
                        final boolean z21 = z6;
                        return TuplesKt.m150704a(AnchoredDraggableKt.m13646a(new Function1<DraggableAnchorsConfig<SwipeToDismissBoxValue>, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12960b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.Settled, 0.0f);
                                if (z11115) {
                                    draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.StartToEnd, z20 ? -fM23637g : fM23637g);
                                }
                                if (z21) {
                                    draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.EndToStart, z20 ? fM23637g : -fM23637g);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12960b((DraggableAnchorsConfig) obj);
                                return Unit.f175455a;
                            }
                        }), swipeToDismissBoxState.m12967d());
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m12959b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<SwipeToDismissBoxValue>, ? extends SwipeToDismissBoxValue>>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final Pair m12959b(long j3, long j4) {
                        final float fM23637g = IntSize.m23637g(j3);
                        final boolean z11115 = z5;
                        final boolean z20 = z8;
                        final boolean z21 = z6;
                        return TuplesKt.m150704a(AnchoredDraggableKt.m13646a(new Function1<DraggableAnchorsConfig<SwipeToDismissBoxValue>, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12960b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.Settled, 0.0f);
                                if (z11115) {
                                    draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.StartToEnd, z20 ? -fM23637g : fM23637g);
                                }
                                if (z21) {
                                    draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.EndToStart, z20 ? fM23637g : -fM23637g);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12960b((DraggableAnchorsConfig) obj);
                                return Unit.f175455a;
                            }
                        }), swipeToDismissBoxState.m12967d());
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m12959b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            Modifier modifierM13653h14 = AnchoredDraggableKt.m13653h(companion11112, anchoredDraggableState118, orientation14, (Function2) objMo14909L);
            int i11111 = (i5 >> 9) & 7168;
            MeasurePolicy measurePolicyM5432b118 = RowKt.m5432b(arrangement14.m5026g(), companion11110.m16920l(), composerMo14944y, 0);
            iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d11112 = composerMo14944y.mo14923d();
            Modifier modifierM16934e11112 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13653h14);
            function0M19969a3 = companion11111.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a3);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a3 = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a3, measurePolicyM5432b118, companion11111.m19971c());
            Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d11112, companion11111.m19973e());
            function2M19970b3 = companion11111.m19970b();
            if (composerM15873a3.getInserting()) {
                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
            } else {
                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
            }
            Updater.m15877e(composerM15873a3, modifierM16934e11112, companion11111.m19972d());
            function4.invoke(rowScopeInstance14, composerMo14944y, Integer.valueOf(((i11111 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
            composerMo14944y.mo14926g();
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z14 = z11113;
            z15 = z5;
            z16 = z6;
            modifier2 = modifier114;
        } else {
            if (i13 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                z5 = true;
            }
            if (i8 != 0) {
                z6 = true;
            }
            if (i10 != 0) {
                z7 = true;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-402577235, i5, -1, "androidx.compose.material3.SwipeToDismissBox (SwipeToDismissBox.kt:224)");
            }
            if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                z8 = true;
            } else {
                z8 = false;
            }
            AnchoredDraggableState anchoredDraggableState119 = swipeToDismissBoxState.getAnchoredDraggableState();
            Orientation orientation15 = Orientation.Horizontal;
            if (z7) {
                z9 = false;
            } else {
                z9 = false;
            }
            Modifier modifierM13650e15 = AnchoredDraggableKt.m13650e(modifier3, anchoredDraggableState119, orientation15, z9, false, null, 24, null);
            Alignment.Companion companion11113 = Alignment.INSTANCE;
            boolean z11115 = z7;
            MeasurePolicy measurePolicyM5080h15 = BoxKt.m5080h(companion11113.m16923o(), true);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d11113 = composerMo14944y.mo14923d();
            Modifier modifierM16934e11113 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13650e15);
            ComposeUiNode.Companion companion11114 = ComposeUiNode.INSTANCE;
            function0M19969a = companion11114.m19969a();
            Modifier modifier115 = modifier3;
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
            Updater.m15877e(composerM15873a, measurePolicyM5080h15, companion11114.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d11113, companion11114.m19973e());
            function2M19970b = companion11114.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e11113, companion11114.m19972d());
            BoxScopeInstance boxScopeInstance15 = BoxScopeInstance.f7298a;
            Modifier.Companion companion11115 = Modifier.INSTANCE;
            Modifier modifierMo5090b15 = boxScopeInstance15.mo5090b(companion11115);
            int i11112 = (i5 << 6) & 7168;
            Arrangement arrangement15 = Arrangement.f7231a;
            MeasurePolicy measurePolicyM5432b119 = RowKt.m5432b(arrangement15.m5026g(), companion11113.m16920l(), composerMo14944y, 0);
            iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d11114 = composerMo14944y.mo14923d();
            Modifier modifierM16934e11114 = ComposedModifierKt.m16934e(composerMo14944y, modifierMo5090b15);
            function0M19969a2 = companion11114.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a2);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a2 = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a2, measurePolicyM5432b119, companion11114.m19971c());
            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d11114, companion11114.m19973e());
            function2M19970b2 = companion11114.m19970b();
            if (composerM15873a2.getInserting()) {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            } else {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            }
            Updater.m15877e(composerM15873a2, modifierM16934e11114, companion11114.m19972d());
            RowScopeInstance rowScopeInstance15 = RowScopeInstance.f7721a;
            function3.invoke(rowScopeInstance15, composerMo14944y, Integer.valueOf(((i11112 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
            composerMo14944y.mo14926g();
            AnchoredDraggableState anchoredDraggableState1110 = swipeToDismissBoxState.getAnchoredDraggableState();
            if ((i5 & 7168) == 2048) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean zMo14938s15 = z10 | composerMo14944y.mo14938s(z8);
            if ((57344 & i5) == 16384) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean z11116 = zMo14938s15 | z11;
            if ((i5 & 14) == 4) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = z11116 | z12;
            objMo14909L = composerMo14944y.mo14909L();
            if (z13) {
                objMo14909L = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<SwipeToDismissBoxValue>, ? extends SwipeToDismissBoxValue>>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final Pair m12959b(long j3, long j4) {
                        final float fM23637g = IntSize.m23637g(j3);
                        final boolean z11117 = z5;
                        final boolean z20 = z8;
                        final boolean z21 = z6;
                        return TuplesKt.m150704a(AnchoredDraggableKt.m13646a(new Function1<DraggableAnchorsConfig<SwipeToDismissBoxValue>, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12960b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.Settled, 0.0f);
                                if (z11117) {
                                    draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.StartToEnd, z20 ? -fM23637g : fM23637g);
                                }
                                if (z21) {
                                    draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.EndToStart, z20 ? fM23637g : -fM23637g);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12960b((DraggableAnchorsConfig) obj);
                                return Unit.f175455a;
                            }
                        }), swipeToDismissBoxState.m12967d());
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m12959b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<SwipeToDismissBoxValue>, ? extends SwipeToDismissBoxValue>>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final Pair m12959b(long j3, long j4) {
                        final float fM23637g = IntSize.m23637g(j3);
                        final boolean z11117 = z5;
                        final boolean z20 = z8;
                        final boolean z21 = z6;
                        return TuplesKt.m150704a(AnchoredDraggableKt.m13646a(new Function1<DraggableAnchorsConfig<SwipeToDismissBoxValue>, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12960b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.Settled, 0.0f);
                                if (z11117) {
                                    draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.StartToEnd, z20 ? -fM23637g : fM23637g);
                                }
                                if (z21) {
                                    draggableAnchorsConfig.m13776a(SwipeToDismissBoxValue.EndToStart, z20 ? fM23637g : -fM23637g);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12960b((DraggableAnchorsConfig) obj);
                                return Unit.f175455a;
                            }
                        }), swipeToDismissBoxState.m12967d());
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m12959b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            Modifier modifierM13653h15 = AnchoredDraggableKt.m13653h(companion11115, anchoredDraggableState1110, orientation15, (Function2) objMo14909L);
            int i11113 = (i5 >> 9) & 7168;
            MeasurePolicy measurePolicyM5432b1110 = RowKt.m5432b(arrangement15.m5026g(), companion11113.m16920l(), composerMo14944y, 0);
            iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d11115 = composerMo14944y.mo14923d();
            Modifier modifierM16934e11115 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13653h15);
            function0M19969a3 = companion11114.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a3);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a3 = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a3, measurePolicyM5432b1110, companion11114.m19971c());
            Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d11115, companion11114.m19973e());
            function2M19970b3 = companion11114.m19970b();
            if (composerM15873a3.getInserting()) {
                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
            } else {
                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
            }
            Updater.m15877e(composerM15873a3, modifierM16934e11115, companion11114.m19972d());
            function4.invoke(rowScopeInstance15, composerMo14944y, Integer.valueOf(((i11113 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
            composerMo14944y.mo14926g();
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z14 = z11115;
            z15 = z5;
            z16 = z6;
            modifier2 = modifier115;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier116 = modifier2;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12961b(Composer composer2, int i11114) {
                    SwipeToDismissBoxKt.m12957a(swipeToDismissBoxState, function3, modifier116, z15, z16, z14, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12961b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
