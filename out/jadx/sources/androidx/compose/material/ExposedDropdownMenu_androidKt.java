package androidx.compose.material;

import android.graphics.Rect;
import android.view.View;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.focus.FocusRequester;
import androidx.compose.p005ui.focus.FocusRequesterModifierKt;
import androidx.compose.p005ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.layout.LayoutCoordinatesKt;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.node.Ref;
import androidx.compose.p005ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.Updater;
import com.json.C14207w8;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u001aS\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u001c\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\b¢\u0006\u0002\b\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a)\u0010\u0010\u001a\u00020\u0005*\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a=\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001d²\u0006\u000e\u0010\u001b\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001c\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002"}, m150671d2 = {"", MRAIDCommunicatorUtil.STATES_EXPANDED, "Lkotlin/Function1;", "", "onExpandedChange", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/material/ExposedDropdownMenuBoxScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "content", "a", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Lkotlin/Function0;", "", "menuLabel", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Ljava/lang/String;)Landroidx/compose/ui/Modifier;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroidx/compose/ui/layout/LayoutCoordinates;", C14207w8.COORDINATES, "", "verticalMarginInPx", "onHeightUpdate", "l", "(Landroid/view/View;Landroidx/compose/ui/layout/LayoutCoordinates;ILkotlin/jvm/functions/Function1;)V", "width", "menuHeight", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ExposedDropdownMenu_androidKt {
    /* JADX WARN: Code duplicated, block: B:101:0x0204  */
    /* JADX WARN: Code duplicated, block: B:103:0x0212  */
    /* JADX WARN: Code duplicated, block: B:106:0x023b  */
    /* JADX WARN: Code duplicated, block: B:107:0x023d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0244  */
    /* JADX WARN: Code duplicated, block: B:112:0x024a  */
    /* JADX WARN: Code duplicated, block: B:115:0x026e  */
    /* JADX WARN: Code duplicated, block: B:117:0x0274  */
    /* JADX WARN: Code duplicated, block: B:120:0x0288  */
    /* JADX WARN: Code duplicated, block: B:124:0x0293  */
    /* JADX WARN: Code duplicated, block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:50:0x0088 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0093  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:66:0x0112  */
    /* JADX WARN: Code duplicated, block: B:68:0x0118  */
    /* JADX WARN: Code duplicated, block: B:71:0x012d  */
    /* JADX WARN: Code duplicated, block: B:74:0x014d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0158  */
    /* JADX WARN: Code duplicated, block: B:81:0x0179  */
    /* JADX WARN: Code duplicated, block: B:82:0x017b  */
    /* JADX WARN: Code duplicated, block: B:85:0x0181  */
    /* JADX WARN: Code duplicated, block: B:86:0x0183  */
    /* JADX WARN: Code duplicated, block: B:89:0x018b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0191  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:97:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:98:0x01e5  */
    /* JADX INFO: renamed from: a */
    public static final void m9651a(final boolean z2, final Function1 function1, Modifier modifier, final Function3 function3, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        final Density density;
        final View view;
        Object objMo14909L;
        Composer.Companion companion;
        final MutableIntState mutableIntState;
        Object objMo14909L2;
        final MutableIntState mutableIntState2;
        int iMo4391b1;
        Object objMo14909L3;
        final Ref ref;
        boolean zMo14940u;
        Object objMo14909L4;
        Object objMo14909L5;
        final FocusRequester focusRequester;
        boolean zMo14911N;
        Object objMo14909L6;
        final int i7;
        boolean z3;
        int i8;
        boolean z4;
        boolean z5;
        Object objMo14909L7;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        boolean z6;
        Object objMo14909L8;
        final int i9;
        boolean zMo14911N2;
        Object objMo14909L9;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-617870381);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14938s(z2) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(function1) ? 32 : 16;
        }
        int i10 = i4 & 4;
        if (i10 == 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 256 : 128;
            }
            if ((i4 & 8) != 0) {
                i5 |= 3072;
            } else if ((i3 & 3072) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i6 = C13781a.f101803n;
                } else {
                    i6 = 1024;
                }
                i5 |= i6;
            }
            if ((i5 & 1171) == 1170 || !composerMo14944y.mo14921b()) {
                if (i10 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-617870381, i5, -1, "androidx.compose.material.ExposedDropdownMenuBox (ExposedDropdownMenu.android.kt:94)");
                }
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                view = (View) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotIntStateKt.m15798a(0);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableIntState = (MutableIntState) objMo14909L;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = SnapshotIntStateKt.m15798a(0);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableIntState2 = (MutableIntState) objMo14909L2;
                iMo4391b1 = density.mo4391b1(MenuKt.m9775j());
                objMo14909L3 = composerMo14944y.mo14909L();
                if (objMo14909L3 == companion.m14946a()) {
                    objMo14909L3 = new Ref();
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                ref = (Ref) objMo14909L3;
                int iM9654d = m9654d(mutableIntState2);
                zMo14940u = composerMo14944y.mo14940u(m9652b(mutableIntState)) | composerMo14944y.mo14935p(density) | composerMo14944y.mo14940u(iM9654d);
                objMo14909L4 = composerMo14944y.mo14909L();
                if (zMo14940u || objMo14909L4 == companion.m14946a()) {
                    objMo14909L4 = new ExposedDropdownMenuBoxScope() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1
                        @Override // androidx.compose.material.ExposedDropdownMenuBoxScope
                        /* JADX INFO: renamed from: b */
                        public Modifier mo9643b(Modifier modifier4, boolean z7) {
                            Density density2 = density;
                            MutableIntState mutableIntState3 = mutableIntState2;
                            MutableIntState mutableIntState4 = mutableIntState;
                            Modifier modifierM5465k = SizeKt.m5465k(modifier4, 0.0f, density2.mo4394w(ExposedDropdownMenu_androidKt.m9654d(mutableIntState3)), 1, null);
                            return z7 ? SizeKt.m5479y(modifierM5465k, density2.mo4394w(ExposedDropdownMenu_androidKt.m9652b(mutableIntState4))) : modifierM5465k;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                Object obj = (ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1) objMo14909L4;
                objMo14909L5 = composerMo14944y.mo14909L();
                if (objMo14909L5 == companion.m14946a()) {
                    objMo14909L5 = new FocusRequester();
                    composerMo14944y.mo14902E(objMo14909L5);
                }
                focusRequester = (FocusRequester) objMo14909L5;
                zMo14911N = composerMo14944y.mo14911N(ref) | composerMo14944y.mo14911N(view) | composerMo14944y.mo14940u(iMo4391b1);
                objMo14909L6 = composerMo14944y.mo14909L();
                if (!zMo14911N || objMo14909L6 == companion.m14946a()) {
                    i7 = iMo4391b1;
                    objMo14909L6 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9663b(LayoutCoordinates layoutCoordinates) {
                            ExposedDropdownMenu_androidKt.m9653c(mutableIntState, IntSize.m23637g(layoutCoordinates.mo19651a()));
                            ref.m20724b(layoutCoordinates);
                            View rootView = view.getRootView();
                            LayoutCoordinates layoutCoordinates2 = (LayoutCoordinates) ref.getValue();
                            int i11 = i7;
                            final MutableIntState mutableIntState3 = mutableIntState2;
                            ExposedDropdownMenu_androidKt.m9662l(rootView, layoutCoordinates2, i11, new Function1<Integer, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$1$1.1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9664b(int i12) {
                                    ExposedDropdownMenu_androidKt.m9655e(mutableIntState3, i12);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m9664b(((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            m9663b((LayoutCoordinates) obj2);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L6);
                } else {
                    i7 = iMo4391b1;
                }
                Modifier modifierM19765a = OnGloballyPositionedModifierKt.m19765a(modifier2, (Function1) objMo14909L6);
                if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                i8 = i5 & 14;
                if (i8 == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z4 | z3;
                objMo14909L7 = composerMo14944y.mo14909L();
                if (z5 || objMo14909L7 == companion.m14946a()) {
                    objMo14909L7 = new Function0<Unit>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168181invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168181invoke() {
                            function1.invoke(Boolean.valueOf(!z2));
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L7);
                }
                Modifier modifierM17314a = FocusRequesterModifierKt.m17314a(m9661k(modifierM19765a, (Function0) objMo14909L7, Strings_androidKt.m10176a(Strings.INSTANCE.m10172d(), composerMo14944y, 6)), focusRequester);
                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM17314a);
                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                function0M19969a = companion2.m19969a();
                Modifier modifier4 = modifier2;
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
                function3.invoke(obj, composerMo14944y, Integer.valueOf((i5 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                composerMo14944y.mo14926g();
                if (i8 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objMo14909L8 = composerMo14944y.mo14909L();
                if (z6 || objMo14909L8 == companion.m14946a()) {
                    objMo14909L8 = new Function0<Unit>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168182invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168182invoke() {
                            if (z2) {
                                focusRequester.m17307f();
                            }
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L8);
                }
                EffectsKt.m15222g((Function0) objMo14909L8, composerMo14944y, 0);
                i9 = i7;
                zMo14911N2 = composerMo14944y.mo14911N(view) | composerMo14944y.mo14911N(ref) | composerMo14944y.mo14940u(i9);
                objMo14909L9 = composerMo14944y.mo14909L();
                if (zMo14911N2 || objMo14909L9 == companion.m14946a()) {
                    objMo14909L9 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            final View view2 = view;
                            final Ref ref2 = ref;
                            final int i11 = i9;
                            final MutableIntState mutableIntState3 = mutableIntState2;
                            final OnGlobalLayoutListener onGlobalLayoutListener = new OnGlobalLayoutListener(view2, new Function0<Unit>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$5$1$listener$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168183invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168183invoke() {
                                    View rootView = view2.getRootView();
                                    LayoutCoordinates layoutCoordinates = (LayoutCoordinates) ref2.getValue();
                                    int i12 = i11;
                                    final MutableIntState mutableIntState4 = mutableIntState3;
                                    ExposedDropdownMenu_androidKt.m9662l(rootView, layoutCoordinates, i12, new Function1<Integer, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$5$1$listener$1.1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9666b(int i13) {
                                            ExposedDropdownMenu_androidKt.m9655e(mutableIntState4, i13);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                            m9666b(((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    });
                                }
                            });
                            return new DisposableEffectResult() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$5$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    onGlobalLayoutListener.m9865a();
                                }
                            };
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L9);
                }
                EffectsKt.m15217b(view, (Function1) objMo14909L9, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier4;
            } else {
                composerMo14944y.mo14930k();
                modifier3 = modifier2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9667b(Composer composer2, int i11) {
                        ExposedDropdownMenu_androidKt.m9651a(z2, function1, modifier3, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m9667b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        modifier2 = modifier;
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i6 = C13781a.f101803n;
            } else {
                i6 = 1024;
            }
            i5 |= i6;
        }
        if ((i5 & 1171) == 1170) {
            if (i10 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-617870381, i5, -1, "androidx.compose.material.ExposedDropdownMenuBox (ExposedDropdownMenu.android.kt:94)");
            }
            density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
            view = (View) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotIntStateKt.m15798a(0);
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableIntState = (MutableIntState) objMo14909L;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = SnapshotIntStateKt.m15798a(0);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            mutableIntState2 = (MutableIntState) objMo14909L2;
            iMo4391b1 = density.mo4391b1(MenuKt.m9775j());
            objMo14909L3 = composerMo14944y.mo14909L();
            if (objMo14909L3 == companion.m14946a()) {
                objMo14909L3 = new Ref();
                composerMo14944y.mo14902E(objMo14909L3);
            }
            ref = (Ref) objMo14909L3;
            int iM9654d2 = m9654d(mutableIntState2);
            zMo14940u = composerMo14944y.mo14940u(m9652b(mutableIntState)) | composerMo14944y.mo14935p(density) | composerMo14944y.mo14940u(iM9654d2);
            objMo14909L4 = composerMo14944y.mo14909L();
            if (zMo14940u) {
                objMo14909L4 = new ExposedDropdownMenuBoxScope() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1
                    @Override // androidx.compose.material.ExposedDropdownMenuBoxScope
                    /* JADX INFO: renamed from: b */
                    public Modifier mo9643b(Modifier modifier5, boolean z7) {
                        Density density2 = density;
                        MutableIntState mutableIntState3 = mutableIntState2;
                        MutableIntState mutableIntState4 = mutableIntState;
                        Modifier modifierM5465k = SizeKt.m5465k(modifier5, 0.0f, density2.mo4394w(ExposedDropdownMenu_androidKt.m9654d(mutableIntState3)), 1, null);
                        return z7 ? SizeKt.m5479y(modifierM5465k, density2.mo4394w(ExposedDropdownMenu_androidKt.m9652b(mutableIntState4))) : modifierM5465k;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L4);
            } else {
                objMo14909L4 = new ExposedDropdownMenuBoxScope() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1
                    @Override // androidx.compose.material.ExposedDropdownMenuBoxScope
                    /* JADX INFO: renamed from: b */
                    public Modifier mo9643b(Modifier modifier5, boolean z7) {
                        Density density2 = density;
                        MutableIntState mutableIntState3 = mutableIntState2;
                        MutableIntState mutableIntState4 = mutableIntState;
                        Modifier modifierM5465k = SizeKt.m5465k(modifier5, 0.0f, density2.mo4394w(ExposedDropdownMenu_androidKt.m9654d(mutableIntState3)), 1, null);
                        return z7 ? SizeKt.m5479y(modifierM5465k, density2.mo4394w(ExposedDropdownMenu_androidKt.m9652b(mutableIntState4))) : modifierM5465k;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L4);
            }
            Object obj2 = (ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1) objMo14909L4;
            objMo14909L5 = composerMo14944y.mo14909L();
            if (objMo14909L5 == companion.m14946a()) {
                objMo14909L5 = new FocusRequester();
                composerMo14944y.mo14902E(objMo14909L5);
            }
            focusRequester = (FocusRequester) objMo14909L5;
            zMo14911N = composerMo14944y.mo14911N(ref) | composerMo14944y.mo14911N(view) | composerMo14944y.mo14940u(iMo4391b1);
            objMo14909L6 = composerMo14944y.mo14909L();
            if (zMo14911N) {
                i7 = iMo4391b1;
                objMo14909L6 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9663b(LayoutCoordinates layoutCoordinates) {
                        ExposedDropdownMenu_androidKt.m9653c(mutableIntState, IntSize.m23637g(layoutCoordinates.mo19651a()));
                        ref.m20724b(layoutCoordinates);
                        View rootView = view.getRootView();
                        LayoutCoordinates layoutCoordinates2 = (LayoutCoordinates) ref.getValue();
                        int i11 = i7;
                        final MutableIntState mutableIntState3 = mutableIntState2;
                        ExposedDropdownMenu_androidKt.m9662l(rootView, layoutCoordinates2, i11, new Function1<Integer, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$1$1.1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9664b(int i12) {
                                ExposedDropdownMenu_androidKt.m9655e(mutableIntState3, i12);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                                m9664b(((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                        m9663b((LayoutCoordinates) obj3);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L6);
            } else {
                i7 = iMo4391b1;
                objMo14909L6 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9663b(LayoutCoordinates layoutCoordinates) {
                        ExposedDropdownMenu_androidKt.m9653c(mutableIntState, IntSize.m23637g(layoutCoordinates.mo19651a()));
                        ref.m20724b(layoutCoordinates);
                        View rootView = view.getRootView();
                        LayoutCoordinates layoutCoordinates2 = (LayoutCoordinates) ref.getValue();
                        int i11 = i7;
                        final MutableIntState mutableIntState3 = mutableIntState2;
                        ExposedDropdownMenu_androidKt.m9662l(rootView, layoutCoordinates2, i11, new Function1<Integer, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$1$1.1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9664b(int i12) {
                                ExposedDropdownMenu_androidKt.m9655e(mutableIntState3, i12);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                                m9664b(((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                        m9663b((LayoutCoordinates) obj3);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L6);
            }
            Modifier modifierM19765a2 = OnGloballyPositionedModifierKt.m19765a(modifier2, (Function1) objMo14909L6);
            if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            i8 = i5 & 14;
            if (i8 == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = z4 | z3;
            objMo14909L7 = composerMo14944y.mo14909L();
            if (z5) {
                objMo14909L7 = new Function0<Unit>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168181invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168181invoke() {
                        function1.invoke(Boolean.valueOf(!z2));
                    }
                };
                composerMo14944y.mo14902E(objMo14909L7);
            } else {
                objMo14909L7 = new Function0<Unit>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168181invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168181invoke() {
                        function1.invoke(Boolean.valueOf(!z2));
                    }
                };
                composerMo14944y.mo14902E(objMo14909L7);
            }
            Modifier modifierM17314a2 = FocusRequesterModifierKt.m17314a(m9661k(modifierM19765a2, (Function0) objMo14909L7, Strings_androidKt.m10176a(Strings.INSTANCE.m10172d(), composerMo14944y, 6)), focusRequester);
            MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17314a2);
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            function0M19969a = companion3.m19969a();
            Modifier modifier5 = modifier2;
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
            Updater.m15877e(composerM15873a, measurePolicyM5080h2, companion3.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d2, companion3.m19973e());
            function2M19970b = companion3.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e2, companion3.m19972d());
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
            function3.invoke(obj2, composerMo14944y, Integer.valueOf((i5 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
            composerMo14944y.mo14926g();
            if (i8 == 4) {
                z6 = true;
            } else {
                z6 = false;
            }
            objMo14909L8 = composerMo14944y.mo14909L();
            if (z6) {
                objMo14909L8 = new Function0<Unit>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168182invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168182invoke() {
                        if (z2) {
                            focusRequester.m17307f();
                        }
                    }
                };
                composerMo14944y.mo14902E(objMo14909L8);
            } else {
                objMo14909L8 = new Function0<Unit>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168182invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168182invoke() {
                        if (z2) {
                            focusRequester.m17307f();
                        }
                    }
                };
                composerMo14944y.mo14902E(objMo14909L8);
            }
            EffectsKt.m15222g((Function0) objMo14909L8, composerMo14944y, 0);
            i9 = i7;
            zMo14911N2 = composerMo14944y.mo14911N(view) | composerMo14944y.mo14911N(ref) | composerMo14944y.mo14940u(i9);
            objMo14909L9 = composerMo14944y.mo14909L();
            if (zMo14911N2) {
                objMo14909L9 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$5$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                        final View view2 = view;
                        final Ref ref2 = ref;
                        final int i11 = i9;
                        final MutableIntState mutableIntState3 = mutableIntState2;
                        final OnGlobalLayoutListener onGlobalLayoutListener = new OnGlobalLayoutListener(view2, new Function0<Unit>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$5$1$listener$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168183invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168183invoke() {
                                View rootView = view2.getRootView();
                                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) ref2.getValue();
                                int i12 = i11;
                                final MutableIntState mutableIntState4 = mutableIntState3;
                                ExposedDropdownMenu_androidKt.m9662l(rootView, layoutCoordinates, i12, new Function1<Integer, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$5$1$listener$1.1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9666b(int i13) {
                                        ExposedDropdownMenu_androidKt.m9655e(mutableIntState4, i13);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                                        m9666b(((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                });
                            }
                        });
                        return new DisposableEffectResult() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$5$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                                onGlobalLayoutListener.m9865a();
                            }
                        };
                    }
                };
                composerMo14944y.mo14902E(objMo14909L9);
            } else {
                objMo14909L9 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$5$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                        final View view2 = view;
                        final Ref ref2 = ref;
                        final int i11 = i9;
                        final MutableIntState mutableIntState3 = mutableIntState2;
                        final OnGlobalLayoutListener onGlobalLayoutListener = new OnGlobalLayoutListener(view2, new Function0<Unit>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$5$1$listener$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168183invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168183invoke() {
                                View rootView = view2.getRootView();
                                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) ref2.getValue();
                                int i12 = i11;
                                final MutableIntState mutableIntState4 = mutableIntState3;
                                ExposedDropdownMenu_androidKt.m9662l(rootView, layoutCoordinates, i12, new Function1<Integer, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$5$1$listener$1.1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9666b(int i13) {
                                        ExposedDropdownMenu_androidKt.m9655e(mutableIntState4, i13);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                                        m9666b(((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                });
                            }
                        });
                        return new DisposableEffectResult() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$5$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                                onGlobalLayoutListener.m9865a();
                            }
                        };
                    }
                };
                composerMo14944y.mo14902E(objMo14909L9);
            }
            EffectsKt.m15217b(view, (Function1) objMo14909L9, composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier5;
        } else {
            if (i10 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-617870381, i5, -1, "androidx.compose.material.ExposedDropdownMenuBox (ExposedDropdownMenu.android.kt:94)");
            }
            density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
            view = (View) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotIntStateKt.m15798a(0);
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableIntState = (MutableIntState) objMo14909L;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = SnapshotIntStateKt.m15798a(0);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            mutableIntState2 = (MutableIntState) objMo14909L2;
            iMo4391b1 = density.mo4391b1(MenuKt.m9775j());
            objMo14909L3 = composerMo14944y.mo14909L();
            if (objMo14909L3 == companion.m14946a()) {
                objMo14909L3 = new Ref();
                composerMo14944y.mo14902E(objMo14909L3);
            }
            ref = (Ref) objMo14909L3;
            int iM9654d3 = m9654d(mutableIntState2);
            zMo14940u = composerMo14944y.mo14940u(m9652b(mutableIntState)) | composerMo14944y.mo14935p(density) | composerMo14944y.mo14940u(iM9654d3);
            objMo14909L4 = composerMo14944y.mo14909L();
            if (zMo14940u) {
                objMo14909L4 = new ExposedDropdownMenuBoxScope() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1
                    @Override // androidx.compose.material.ExposedDropdownMenuBoxScope
                    /* JADX INFO: renamed from: b */
                    public Modifier mo9643b(Modifier modifier6, boolean z7) {
                        Density density2 = density;
                        MutableIntState mutableIntState3 = mutableIntState2;
                        MutableIntState mutableIntState4 = mutableIntState;
                        Modifier modifierM5465k = SizeKt.m5465k(modifier6, 0.0f, density2.mo4394w(ExposedDropdownMenu_androidKt.m9654d(mutableIntState3)), 1, null);
                        return z7 ? SizeKt.m5479y(modifierM5465k, density2.mo4394w(ExposedDropdownMenu_androidKt.m9652b(mutableIntState4))) : modifierM5465k;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L4);
            } else {
                objMo14909L4 = new ExposedDropdownMenuBoxScope() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1
                    @Override // androidx.compose.material.ExposedDropdownMenuBoxScope
                    /* JADX INFO: renamed from: b */
                    public Modifier mo9643b(Modifier modifier6, boolean z7) {
                        Density density2 = density;
                        MutableIntState mutableIntState3 = mutableIntState2;
                        MutableIntState mutableIntState4 = mutableIntState;
                        Modifier modifierM5465k = SizeKt.m5465k(modifier6, 0.0f, density2.mo4394w(ExposedDropdownMenu_androidKt.m9654d(mutableIntState3)), 1, null);
                        return z7 ? SizeKt.m5479y(modifierM5465k, density2.mo4394w(ExposedDropdownMenu_androidKt.m9652b(mutableIntState4))) : modifierM5465k;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L4);
            }
            Object obj3 = (ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1) objMo14909L4;
            objMo14909L5 = composerMo14944y.mo14909L();
            if (objMo14909L5 == companion.m14946a()) {
                objMo14909L5 = new FocusRequester();
                composerMo14944y.mo14902E(objMo14909L5);
            }
            focusRequester = (FocusRequester) objMo14909L5;
            zMo14911N = composerMo14944y.mo14911N(ref) | composerMo14944y.mo14911N(view) | composerMo14944y.mo14940u(iMo4391b1);
            objMo14909L6 = composerMo14944y.mo14909L();
            if (zMo14911N) {
                i7 = iMo4391b1;
                objMo14909L6 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9663b(LayoutCoordinates layoutCoordinates) {
                        ExposedDropdownMenu_androidKt.m9653c(mutableIntState, IntSize.m23637g(layoutCoordinates.mo19651a()));
                        ref.m20724b(layoutCoordinates);
                        View rootView = view.getRootView();
                        LayoutCoordinates layoutCoordinates2 = (LayoutCoordinates) ref.getValue();
                        int i11 = i7;
                        final MutableIntState mutableIntState3 = mutableIntState2;
                        ExposedDropdownMenu_androidKt.m9662l(rootView, layoutCoordinates2, i11, new Function1<Integer, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$1$1.1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9664b(int i12) {
                                ExposedDropdownMenu_androidKt.m9655e(mutableIntState3, i12);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj4) {
                                m9664b(((Number) obj4).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj4) {
                        m9663b((LayoutCoordinates) obj4);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L6);
            } else {
                i7 = iMo4391b1;
                objMo14909L6 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9663b(LayoutCoordinates layoutCoordinates) {
                        ExposedDropdownMenu_androidKt.m9653c(mutableIntState, IntSize.m23637g(layoutCoordinates.mo19651a()));
                        ref.m20724b(layoutCoordinates);
                        View rootView = view.getRootView();
                        LayoutCoordinates layoutCoordinates2 = (LayoutCoordinates) ref.getValue();
                        int i11 = i7;
                        final MutableIntState mutableIntState3 = mutableIntState2;
                        ExposedDropdownMenu_androidKt.m9662l(rootView, layoutCoordinates2, i11, new Function1<Integer, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$1$1.1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9664b(int i12) {
                                ExposedDropdownMenu_androidKt.m9655e(mutableIntState3, i12);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj4) {
                                m9664b(((Number) obj4).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj4) {
                        m9663b((LayoutCoordinates) obj4);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L6);
            }
            Modifier modifierM19765a3 = OnGloballyPositionedModifierKt.m19765a(modifier2, (Function1) objMo14909L6);
            if ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            i8 = i5 & 14;
            if (i8 == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = z4 | z3;
            objMo14909L7 = composerMo14944y.mo14909L();
            if (z5) {
                objMo14909L7 = new Function0<Unit>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168181invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168181invoke() {
                        function1.invoke(Boolean.valueOf(!z2));
                    }
                };
                composerMo14944y.mo14902E(objMo14909L7);
            } else {
                objMo14909L7 = new Function0<Unit>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168181invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168181invoke() {
                        function1.invoke(Boolean.valueOf(!z2));
                    }
                };
                composerMo14944y.mo14902E(objMo14909L7);
            }
            Modifier modifierM17314a3 = FocusRequesterModifierKt.m17314a(m9661k(modifierM19765a3, (Function0) objMo14909L7, Strings_androidKt.m10176a(Strings.INSTANCE.m10172d(), composerMo14944y, 6)), focusRequester);
            MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17314a3);
            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
            function0M19969a = companion4.m19969a();
            Modifier modifier6 = modifier2;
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
            Updater.m15877e(composerM15873a, measurePolicyM5080h3, companion4.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d3, companion4.m19973e());
            function2M19970b = companion4.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e3, companion4.m19972d());
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.f7298a;
            function3.invoke(obj3, composerMo14944y, Integer.valueOf((i5 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
            composerMo14944y.mo14926g();
            if (i8 == 4) {
                z6 = true;
            } else {
                z6 = false;
            }
            objMo14909L8 = composerMo14944y.mo14909L();
            if (z6) {
                objMo14909L8 = new Function0<Unit>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168182invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168182invoke() {
                        if (z2) {
                            focusRequester.m17307f();
                        }
                    }
                };
                composerMo14944y.mo14902E(objMo14909L8);
            } else {
                objMo14909L8 = new Function0<Unit>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168182invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168182invoke() {
                        if (z2) {
                            focusRequester.m17307f();
                        }
                    }
                };
                composerMo14944y.mo14902E(objMo14909L8);
            }
            EffectsKt.m15222g((Function0) objMo14909L8, composerMo14944y, 0);
            i9 = i7;
            zMo14911N2 = composerMo14944y.mo14911N(view) | composerMo14944y.mo14911N(ref) | composerMo14944y.mo14940u(i9);
            objMo14909L9 = composerMo14944y.mo14909L();
            if (zMo14911N2) {
                objMo14909L9 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$5$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                        final View view2 = view;
                        final Ref ref2 = ref;
                        final int i11 = i9;
                        final MutableIntState mutableIntState3 = mutableIntState2;
                        final OnGlobalLayoutListener onGlobalLayoutListener = new OnGlobalLayoutListener(view2, new Function0<Unit>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$5$1$listener$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168183invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168183invoke() {
                                View rootView = view2.getRootView();
                                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) ref2.getValue();
                                int i12 = i11;
                                final MutableIntState mutableIntState4 = mutableIntState3;
                                ExposedDropdownMenu_androidKt.m9662l(rootView, layoutCoordinates, i12, new Function1<Integer, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$5$1$listener$1.1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9666b(int i13) {
                                        ExposedDropdownMenu_androidKt.m9655e(mutableIntState4, i13);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj4) {
                                        m9666b(((Number) obj4).intValue());
                                        return Unit.f175455a;
                                    }
                                });
                            }
                        });
                        return new DisposableEffectResult() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$5$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                                onGlobalLayoutListener.m9865a();
                            }
                        };
                    }
                };
                composerMo14944y.mo14902E(objMo14909L9);
            } else {
                objMo14909L9 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$5$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                        final View view2 = view;
                        final Ref ref2 = ref;
                        final int i11 = i9;
                        final MutableIntState mutableIntState3 = mutableIntState2;
                        final OnGlobalLayoutListener onGlobalLayoutListener = new OnGlobalLayoutListener(view2, new Function0<Unit>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$5$1$listener$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168183invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168183invoke() {
                                View rootView = view2.getRootView();
                                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) ref2.getValue();
                                int i12 = i11;
                                final MutableIntState mutableIntState4 = mutableIntState3;
                                ExposedDropdownMenu_androidKt.m9662l(rootView, layoutCoordinates, i12, new Function1<Integer, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$5$1$listener$1.1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9666b(int i13) {
                                        ExposedDropdownMenu_androidKt.m9655e(mutableIntState4, i13);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj4) {
                                        m9666b(((Number) obj4).intValue());
                                        return Unit.f175455a;
                                    }
                                });
                            }
                        });
                        return new DisposableEffectResult() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$5$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                                onGlobalLayoutListener.m9865a();
                            }
                        };
                    }
                };
                composerMo14944y.mo14902E(objMo14909L9);
            }
            EffectsKt.m15217b(view, (Function1) objMo14909L9, composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier6;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9667b(Composer composer2, int i11) {
                    ExposedDropdownMenu_androidKt.m9651a(z2, function1, modifier3, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj4, Object obj5) {
                    m9667b((Composer) obj4, ((Number) obj5).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final int m9652b(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m9653c(MutableIntState mutableIntState, int i3) {
        mutableIntState.mo15326a(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final int m9654d(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m9655e(MutableIntState mutableIntState, int i3) {
        mutableIntState.mo15326a(i3);
    }

    /* JADX INFO: renamed from: k */
    private static final Modifier m9661k(Modifier modifier, final Function0 function0, final String str) {
        return SemanticsModifierKt.m21748d(SuspendingPointerInputFilterKt.m19501d(modifier, function0, new ExposedDropdownMenu_androidKt$expandable$1(function0, null)), false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$expandable$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m9670b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                final Function0 function1 = function0;
                SemanticsPropertiesKt.m21924z(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.ExposedDropdownMenu_androidKt$expandable$2.1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Boolean invoke() {
                        function1.invoke();
                        return Boolean.TRUE;
                    }
                }, 1, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m9670b((SemanticsPropertyReceiver) obj);
                return Unit.f175455a;
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final void m9662l(View view, LayoutCoordinates layoutCoordinates, int i3, Function1 function1) {
        if (layoutCoordinates == null) {
            return;
        }
        Rect rect = new Rect();
        view.getWindowVisibleDisplayFrame(rect);
        float fM17499r = LayoutCoordinatesKt.m19658c(layoutCoordinates).m17499r();
        int i4 = rect.top;
        function1.invoke(Integer.valueOf(((int) Math.max(fM17499r - i4, (rect.bottom - i4) - LayoutCoordinatesKt.m19658c(layoutCoordinates).m17490i())) - i3));
    }
}
