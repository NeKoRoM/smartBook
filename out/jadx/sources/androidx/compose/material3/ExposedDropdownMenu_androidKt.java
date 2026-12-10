package androidx.compose.material3;

import android.content.res.Configuration;
import android.view.View;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.material3.internal.Strings;
import androidx.compose.material3.internal.Strings_androidKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.focus.FocusRequester;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.geometry.RectKt;
import androidx.compose.p005ui.graphics.RectHelper_androidKt;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.layout.LayoutCoordinatesKt;
import androidx.compose.p005ui.layout.LayoutModifierKt;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.platform.SoftwareKeyboardController;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.ConstraintsKt;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.view.compose.BackHandlerKt;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000Z\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aS\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u001c\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\b¢\u0006\u0002\b\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a-\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a)\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0013\u0010\u001c\u001a\u00020\u0015*\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0015\u0010\u001f\u001a\u00020\u0015*\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 \"\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\"¨\u0006'²\u0006\u0010\u0010$\u001a\u0004\u0018\u00010\u001e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010%\u001a\u00020\u00188\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010&\u001a\u00020\u00188\n@\nX\u008a\u008e\u0002"}, m150671d2 = {"", MRAIDCommunicatorUtil.STATES_EXPANDED, "Lkotlin/Function1;", "", "onExpandedChange", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/material3/ExposedDropdownMenuBoxScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "content", "a", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroidx/compose/ui/unit/Density;", "density", "Lkotlin/Function0;", "onKeyboardVisibilityChange", "h", "(Landroid/view/View;Landroidx/compose/ui/unit/Density;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/geometry/Rect;", "windowBounds", "anchorBounds", "", "verticalMargin", "t", "(Landroidx/compose/ui/geometry/Rect;Landroidx/compose/ui/geometry/Rect;I)I", "v", "(Landroid/view/View;)Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "u", "(Landroidx/compose/ui/layout/LayoutCoordinates;)Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/unit/Dp;", "F", "ExposedDropdownMenuItemHorizontalPadding", "anchorCoordinates", "anchorWidth", "menuMaxHeight", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ExposedDropdownMenu_androidKt {

    /* JADX INFO: renamed from: a */
    private static final float f17930a = C1840Dp.m23553h(16);

    /* JADX WARN: Code duplicated, block: B:102:0x026a  */
    /* JADX WARN: Code duplicated, block: B:104:0x0278  */
    /* JADX WARN: Code duplicated, block: B:107:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:109:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:111:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:115:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:116:0x02de  */
    /* JADX WARN: Code duplicated, block: B:119:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:121:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:125:0x0302  */
    /* JADX WARN: Code duplicated, block: B:128:0x030a  */
    /* JADX WARN: Code duplicated, block: B:132:0x0314  */
    /* JADX WARN: Code duplicated, block: B:135:0x032a  */
    /* JADX WARN: Code duplicated, block: B:139:0x0334  */
    /* JADX WARN: Code duplicated, block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0062  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:40:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:51:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x008f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0093  */
    /* JADX WARN: Code duplicated, block: B:56:0x009a  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:68:0x0113  */
    /* JADX WARN: Code duplicated, block: B:71:0x0154  */
    /* JADX WARN: Code duplicated, block: B:72:0x016a  */
    /* JADX WARN: Code duplicated, block: B:75:0x0175  */
    /* JADX WARN: Code duplicated, block: B:76:0x0177  */
    /* JADX WARN: Code duplicated, block: B:79:0x0180  */
    /* JADX WARN: Code duplicated, block: B:80:0x0183  */
    /* JADX WARN: Code duplicated, block: B:83:0x019c  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:92:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:95:0x023b  */
    /* JADX WARN: Code duplicated, block: B:98:0x0247  */
    /* JADX WARN: Code duplicated, block: B:99:0x024b  */
    /* JADX INFO: renamed from: a */
    public static final void m11708a(final boolean z2, final Function1 function1, Modifier modifier, final Function3 function3, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        int i7;
        Modifier modifier3;
        final View view;
        Density density;
        final int iMo4391b1;
        Object objMo14909L;
        Composer.Companion companion;
        final MutableState mutableState;
        Object objMo14909L2;
        final MutableIntState mutableIntState;
        Object objMo14909L3;
        MutableIntState mutableIntState2;
        Object objMo14909L4;
        final FocusRequester focusRequester;
        final SoftwareKeyboardController softwareKeyboardController;
        final String strM13855a;
        final String strM13855a2;
        final String strM13855a3;
        Object objMo14909L5;
        final MutableState mutableState2;
        int i8;
        boolean z3;
        int i9;
        boolean z4;
        boolean zMo14935p;
        Object objMo14909L6;
        final MutableIntState mutableIntState3;
        boolean zMo14911N;
        Object objMo14909L7;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        boolean z5;
        Object objMo14909L8;
        boolean z6;
        Object objMo14909L9;
        final Modifier modifier4;
        boolean zMo14911N2;
        Object objMo14909L10;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(2067579792);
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
            i7 = i5;
            if ((i7 & 1171) == 1170 || !composerMo14944y.mo14921b()) {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(2067579792, i7, -1, "androidx.compose.material3.ExposedDropdownMenuBox (ExposedDropdownMenu.android.kt:139)");
                }
                Configuration configuration = (Configuration) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21075f());
                view = (View) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                iMo4391b1 = density.mo4391b1(MenuKt.m12051j());
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = SnapshotIntStateKt.m15798a(0);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableIntState = (MutableIntState) objMo14909L2;
                objMo14909L3 = composerMo14944y.mo14909L();
                if (objMo14909L3 == companion.m14946a()) {
                    objMo14909L3 = SnapshotIntStateKt.m15798a(0);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                mutableIntState2 = (MutableIntState) objMo14909L3;
                objMo14909L4 = composerMo14944y.mo14909L();
                if (objMo14909L4 == companion.m14946a()) {
                    objMo14909L4 = new FocusRequester();
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                focusRequester = (FocusRequester) objMo14909L4;
                softwareKeyboardController = (SoftwareKeyboardController) composerMo14944y.mo14900C(CompositionLocalsKt.m21169o());
                Strings.Companion companion2 = Strings.INSTANCE;
                strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19609M), composerMo14944y, 0);
                strM13855a2 = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19608L), composerMo14944y, 0);
                strM13855a3 = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19610N), composerMo14944y, 0);
                objMo14909L5 = composerMo14944y.mo14909L();
                if (objMo14909L5 == companion.m14946a()) {
                    objMo14909L5 = SnapshotStateKt__SnapshotStateKt.m15856e(MenuAnchorType.m12020d(MenuAnchorType.INSTANCE.m12028b()), null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L5);
                }
                mutableState2 = (MutableState) objMo14909L5;
                i8 = i7 & 14;
                if (i8 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                i9 = i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                if (i9 == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zMo14935p = composerMo14944y.mo14935p(configuration) | z3 | z4 | composerMo14944y.mo14935p(view) | composerMo14944y.mo14935p(density);
                objMo14909L6 = composerMo14944y.mo14909L();
                if (!zMo14935p || objMo14909L6 == companion.m14946a()) {
                    mutableIntState3 = mutableIntState2;
                    Object obj = new ExposedDropdownMenuBoxScopeImpl() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1
                        @Override // androidx.compose.material3.ExposedDropdownMenuBoxScope
                        /* JADX INFO: renamed from: d */
                        public Modifier mo11694d(Modifier modifier5, final boolean z7) {
                            final MutableIntState mutableIntState4 = mutableIntState;
                            final MutableIntState mutableIntState5 = mutableIntState3;
                            return LayoutModifierKt.m19681a(modifier5, new Function3<MeasureScope, Measurable, Constraints, MeasureResult>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$exposedDropdownSize$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final MeasureResult m11732b(MeasureScope measureScope, Measurable measurable, long j3) {
                                    int iM23538i = ConstraintsKt.m23538i(j3, ExposedDropdownMenu_androidKt.m11711d(mutableIntState4));
                                    int iM23537h = ConstraintsKt.m23537h(j3, ExposedDropdownMenu_androidKt.m11713f(mutableIntState5));
                                    int iM23520n = z7 ? iM23538i : Constraints.m23520n(j3);
                                    if (!z7) {
                                        iM23538i = Constraints.m23518l(j3);
                                    }
                                    final Placeable placeableMo19637f0 = measurable.mo19637f0(Constraints.m23510d(j3, iM23520n, iM23538i, 0, iM23537h, 4, null));
                                    return AbstractC1627e.m19872b(measureScope, placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$exposedDropdownSize$1.1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11733b(Placeable.PlacementScope placementScope) {
                                            Placeable.PlacementScope.m19798i(placementScope, placeableMo19637f0, 0, 0, 0.0f, 4, null);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                            m11733b((Placeable.PlacementScope) obj2);
                                            return Unit.f175455a;
                                        }
                                    }, 4, null);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                                    return m11732b((MeasureScope) obj2, (Measurable) obj3, ((Constraints) obj4).getValue());
                                }
                            });
                        }

                        @Override // androidx.compose.material3.ExposedDropdownMenuBoxScope
                        /* JADX INFO: renamed from: e */
                        public String mo11695e() {
                            return ((MenuAnchorType) mutableState2.getValue()).getName();
                        }
                    };
                    composerMo14944y.mo14902E(obj);
                    objMo14909L6 = obj;
                } else {
                    mutableIntState3 = mutableIntState2;
                }
                Object obj2 = (ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1) objMo14909L6;
                zMo14911N = composerMo14944y.mo14911N(view) | composerMo14944y.mo14940u(iMo4391b1);
                objMo14909L7 = composerMo14944y.mo14909L();
                if (zMo14911N || objMo14909L7 == companion.m14946a()) {
                    final MutableIntState mutableIntState4 = mutableIntState3;
                    objMo14909L7 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11730b(LayoutCoordinates layoutCoordinates) {
                            ExposedDropdownMenu_androidKt.m11710c(mutableState, layoutCoordinates);
                            ExposedDropdownMenu_androidKt.m11712e(mutableIntState, IntSize.m23637g(layoutCoordinates.mo19651a()));
                            ExposedDropdownMenu_androidKt.m11714g(mutableIntState4, ExposedDropdownMenu_androidKt.m11727t(ExposedDropdownMenu_androidKt.m11729v(view.getRootView()), ExposedDropdownMenu_androidKt.m11728u(ExposedDropdownMenu_androidKt.m11709b(mutableState)), iMo4391b1));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                            m11730b((LayoutCoordinates) obj3);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L7);
                }
                Modifier modifierM19765a = OnGloballyPositionedModifierKt.m19765a(modifier3, (Function1) objMo14909L7);
                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM19765a);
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
                Modifier modifier5 = modifier3;
                function3.invoke(obj2, composerMo14944y, Integer.valueOf((i7 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                composerMo14944y.mo14926g();
                composerMo14944y.mo14936q(426363998);
                if (z2) {
                    zMo14911N2 = composerMo14944y.mo14911N(view) | composerMo14944y.mo14940u(iMo4391b1);
                    objMo14909L10 = composerMo14944y.mo14909L();
                    if (zMo14911N2 || objMo14909L10 == companion.m14946a()) {
                        final MutableIntState mutableIntState5 = mutableIntState3;
                        objMo14909L10 = new Function0<Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168208invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168208invoke() {
                                ExposedDropdownMenu_androidKt.m11714g(mutableIntState5, ExposedDropdownMenu_androidKt.m11727t(ExposedDropdownMenu_androidKt.m11729v(view.getRootView()), ExposedDropdownMenu_androidKt.m11728u(ExposedDropdownMenu_androidKt.m11709b(mutableState)), iMo4391b1));
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L10);
                    }
                    m11715h(view, density, (Function0) objMo14909L10, composerMo14944y, 0);
                }
                composerMo14944y.mo14933n();
                if (i8 == 4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objMo14909L8 = composerMo14944y.mo14909L();
                if (z5 || objMo14909L8 == companion.m14946a()) {
                    objMo14909L8 = new Function0<Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168209invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168209invoke() {
                            if (z2) {
                                focusRequester.m17307f();
                            }
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L8);
                }
                EffectsKt.m15222g((Function0) objMo14909L8, composerMo14944y, 0);
                z6 = i9 == 32;
                objMo14909L9 = composerMo14944y.mo14909L();
                if (z6 || objMo14909L9 == companion.m14946a()) {
                    objMo14909L9 = new Function0<Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$5$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168210invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168210invoke() {
                            function1.invoke(Boolean.FALSE);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L9);
                }
                BackHandlerKt.m362a(z2, (Function0) objMo14909L9, composerMo14944y, i8, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier5;
            } else {
                composerMo14944y.mo14930k();
                modifier4 = modifier2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11731b(Composer composer2, int i11) {
                        ExposedDropdownMenu_androidKt.m11708a(z2, function1, modifier4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj3, Object obj4) {
                        m11731b((Composer) obj3, ((Number) obj4).intValue());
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
        i7 = i5;
        if ((i7 & 1171) == 1170) {
            if (i10 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(2067579792, i7, -1, "androidx.compose.material3.ExposedDropdownMenuBox (ExposedDropdownMenu.android.kt:139)");
            }
            Configuration configuration2 = (Configuration) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21075f());
            view = (View) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
            density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
            iMo4391b1 = density.mo4391b1(MenuKt.m12051j());
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableState = (MutableState) objMo14909L;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = SnapshotIntStateKt.m15798a(0);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            mutableIntState = (MutableIntState) objMo14909L2;
            objMo14909L3 = composerMo14944y.mo14909L();
            if (objMo14909L3 == companion.m14946a()) {
                objMo14909L3 = SnapshotIntStateKt.m15798a(0);
                composerMo14944y.mo14902E(objMo14909L3);
            }
            mutableIntState2 = (MutableIntState) objMo14909L3;
            objMo14909L4 = composerMo14944y.mo14909L();
            if (objMo14909L4 == companion.m14946a()) {
                objMo14909L4 = new FocusRequester();
                composerMo14944y.mo14902E(objMo14909L4);
            }
            focusRequester = (FocusRequester) objMo14909L4;
            softwareKeyboardController = (SoftwareKeyboardController) composerMo14944y.mo14900C(CompositionLocalsKt.m21169o());
            Strings.Companion companion4 = Strings.INSTANCE;
            strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19609M), composerMo14944y, 0);
            strM13855a2 = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19608L), composerMo14944y, 0);
            strM13855a3 = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19610N), composerMo14944y, 0);
            objMo14909L5 = composerMo14944y.mo14909L();
            if (objMo14909L5 == companion.m14946a()) {
                objMo14909L5 = SnapshotStateKt__SnapshotStateKt.m15856e(MenuAnchorType.m12020d(MenuAnchorType.INSTANCE.m12028b()), null, 2, null);
                composerMo14944y.mo14902E(objMo14909L5);
            }
            mutableState2 = (MutableState) objMo14909L5;
            i8 = i7 & 14;
            if (i8 == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            i9 = i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
            if (i9 == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            zMo14935p = composerMo14944y.mo14935p(configuration2) | z3 | z4 | composerMo14944y.mo14935p(view) | composerMo14944y.mo14935p(density);
            objMo14909L6 = composerMo14944y.mo14909L();
            if (zMo14935p) {
                mutableIntState3 = mutableIntState2;
                Object obj3 = new ExposedDropdownMenuBoxScopeImpl() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1
                    @Override // androidx.compose.material3.ExposedDropdownMenuBoxScope
                    /* JADX INFO: renamed from: d */
                    public Modifier mo11694d(Modifier modifier6, final boolean z7) {
                        final MutableIntState mutableIntState6 = mutableIntState;
                        final MutableIntState mutableIntState7 = mutableIntState3;
                        return LayoutModifierKt.m19681a(modifier6, new Function3<MeasureScope, Measurable, Constraints, MeasureResult>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$exposedDropdownSize$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final MeasureResult m11732b(MeasureScope measureScope, Measurable measurable, long j3) {
                                int iM23538i = ConstraintsKt.m23538i(j3, ExposedDropdownMenu_androidKt.m11711d(mutableIntState6));
                                int iM23537h = ConstraintsKt.m23537h(j3, ExposedDropdownMenu_androidKt.m11713f(mutableIntState7));
                                int iM23520n = z7 ? iM23538i : Constraints.m23520n(j3);
                                if (!z7) {
                                    iM23538i = Constraints.m23518l(j3);
                                }
                                final Placeable placeableMo19637f0 = measurable.mo19637f0(Constraints.m23510d(j3, iM23520n, iM23538i, 0, iM23537h, 4, null));
                                return AbstractC1627e.m19872b(measureScope, placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$exposedDropdownSize$1.1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11733b(Placeable.PlacementScope placementScope) {
                                        Placeable.PlacementScope.m19798i(placementScope, placeableMo19637f0, 0, 0, 0.0f, 4, null);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj4) {
                                        m11733b((Placeable.PlacementScope) obj4);
                                        return Unit.f175455a;
                                    }
                                }, 4, null);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj4, Object obj5, Object obj6) {
                                return m11732b((MeasureScope) obj4, (Measurable) obj5, ((Constraints) obj6).getValue());
                            }
                        });
                    }

                    @Override // androidx.compose.material3.ExposedDropdownMenuBoxScope
                    /* JADX INFO: renamed from: e */
                    public String mo11695e() {
                        return ((MenuAnchorType) mutableState2.getValue()).getName();
                    }
                };
                composerMo14944y.mo14902E(obj3);
                objMo14909L6 = obj3;
            } else {
                mutableIntState3 = mutableIntState2;
                Object obj4 = new ExposedDropdownMenuBoxScopeImpl() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1
                    @Override // androidx.compose.material3.ExposedDropdownMenuBoxScope
                    /* JADX INFO: renamed from: d */
                    public Modifier mo11694d(Modifier modifier6, final boolean z7) {
                        final MutableIntState mutableIntState6 = mutableIntState;
                        final MutableIntState mutableIntState7 = mutableIntState3;
                        return LayoutModifierKt.m19681a(modifier6, new Function3<MeasureScope, Measurable, Constraints, MeasureResult>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$exposedDropdownSize$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final MeasureResult m11732b(MeasureScope measureScope, Measurable measurable, long j3) {
                                int iM23538i = ConstraintsKt.m23538i(j3, ExposedDropdownMenu_androidKt.m11711d(mutableIntState6));
                                int iM23537h = ConstraintsKt.m23537h(j3, ExposedDropdownMenu_androidKt.m11713f(mutableIntState7));
                                int iM23520n = z7 ? iM23538i : Constraints.m23520n(j3);
                                if (!z7) {
                                    iM23538i = Constraints.m23518l(j3);
                                }
                                final Placeable placeableMo19637f0 = measurable.mo19637f0(Constraints.m23510d(j3, iM23520n, iM23538i, 0, iM23537h, 4, null));
                                return AbstractC1627e.m19872b(measureScope, placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$exposedDropdownSize$1.1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11733b(Placeable.PlacementScope placementScope) {
                                        Placeable.PlacementScope.m19798i(placementScope, placeableMo19637f0, 0, 0, 0.0f, 4, null);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj5) {
                                        m11733b((Placeable.PlacementScope) obj5);
                                        return Unit.f175455a;
                                    }
                                }, 4, null);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj5, Object obj6, Object obj7) {
                                return m11732b((MeasureScope) obj5, (Measurable) obj6, ((Constraints) obj7).getValue());
                            }
                        });
                    }

                    @Override // androidx.compose.material3.ExposedDropdownMenuBoxScope
                    /* JADX INFO: renamed from: e */
                    public String mo11695e() {
                        return ((MenuAnchorType) mutableState2.getValue()).getName();
                    }
                };
                composerMo14944y.mo14902E(obj4);
                objMo14909L6 = obj4;
            }
            Object obj5 = (ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1) objMo14909L6;
            zMo14911N = composerMo14944y.mo14911N(view) | composerMo14944y.mo14940u(iMo4391b1);
            objMo14909L7 = composerMo14944y.mo14909L();
            if (zMo14911N) {
                final MutableIntState mutableIntState6 = mutableIntState3;
                objMo14909L7 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11730b(LayoutCoordinates layoutCoordinates) {
                        ExposedDropdownMenu_androidKt.m11710c(mutableState, layoutCoordinates);
                        ExposedDropdownMenu_androidKt.m11712e(mutableIntState, IntSize.m23637g(layoutCoordinates.mo19651a()));
                        ExposedDropdownMenu_androidKt.m11714g(mutableIntState6, ExposedDropdownMenu_androidKt.m11727t(ExposedDropdownMenu_androidKt.m11729v(view.getRootView()), ExposedDropdownMenu_androidKt.m11728u(ExposedDropdownMenu_androidKt.m11709b(mutableState)), iMo4391b1));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj6) {
                        m11730b((LayoutCoordinates) obj6);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L7);
            } else {
                final MutableIntState mutableIntState7 = mutableIntState3;
                objMo14909L7 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11730b(LayoutCoordinates layoutCoordinates) {
                        ExposedDropdownMenu_androidKt.m11710c(mutableState, layoutCoordinates);
                        ExposedDropdownMenu_androidKt.m11712e(mutableIntState, IntSize.m23637g(layoutCoordinates.mo19651a()));
                        ExposedDropdownMenu_androidKt.m11714g(mutableIntState7, ExposedDropdownMenu_androidKt.m11727t(ExposedDropdownMenu_androidKt.m11729v(view.getRootView()), ExposedDropdownMenu_androidKt.m11728u(ExposedDropdownMenu_androidKt.m11709b(mutableState)), iMo4391b1));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj6) {
                        m11730b((LayoutCoordinates) obj6);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L7);
            }
            Modifier modifierM19765a2 = OnGloballyPositionedModifierKt.m19765a(modifier3, (Function1) objMo14909L7);
            MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19765a2);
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
            Modifier modifier6 = modifier3;
            function3.invoke(obj5, composerMo14944y, Integer.valueOf((i7 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
            composerMo14944y.mo14926g();
            composerMo14944y.mo14936q(426363998);
            if (z2) {
                zMo14911N2 = composerMo14944y.mo14911N(view) | composerMo14944y.mo14940u(iMo4391b1);
                objMo14909L10 = composerMo14944y.mo14909L();
                if (zMo14911N2) {
                    final MutableIntState mutableIntState8 = mutableIntState3;
                    objMo14909L10 = new Function0<Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168208invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168208invoke() {
                            ExposedDropdownMenu_androidKt.m11714g(mutableIntState8, ExposedDropdownMenu_androidKt.m11727t(ExposedDropdownMenu_androidKt.m11729v(view.getRootView()), ExposedDropdownMenu_androidKt.m11728u(ExposedDropdownMenu_androidKt.m11709b(mutableState)), iMo4391b1));
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L10);
                } else {
                    final MutableIntState mutableIntState9 = mutableIntState3;
                    objMo14909L10 = new Function0<Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168208invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168208invoke() {
                            ExposedDropdownMenu_androidKt.m11714g(mutableIntState9, ExposedDropdownMenu_androidKt.m11727t(ExposedDropdownMenu_androidKt.m11729v(view.getRootView()), ExposedDropdownMenu_androidKt.m11728u(ExposedDropdownMenu_androidKt.m11709b(mutableState)), iMo4391b1));
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L10);
                }
                m11715h(view, density, (Function0) objMo14909L10, composerMo14944y, 0);
            }
            composerMo14944y.mo14933n();
            if (i8 == 4) {
                z5 = true;
            } else {
                z5 = false;
            }
            objMo14909L8 = composerMo14944y.mo14909L();
            if (z5) {
                objMo14909L8 = new Function0<Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168209invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168209invoke() {
                        if (z2) {
                            focusRequester.m17307f();
                        }
                    }
                };
                composerMo14944y.mo14902E(objMo14909L8);
            } else {
                objMo14909L8 = new Function0<Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168209invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168209invoke() {
                        if (z2) {
                            focusRequester.m17307f();
                        }
                    }
                };
                composerMo14944y.mo14902E(objMo14909L8);
            }
            EffectsKt.m15222g((Function0) objMo14909L8, composerMo14944y, 0);
            if (i9 == 32) {
            }
            objMo14909L9 = composerMo14944y.mo14909L();
            if (z6) {
                objMo14909L9 = new Function0<Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$5$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168210invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168210invoke() {
                        function1.invoke(Boolean.FALSE);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L9);
            } else {
                objMo14909L9 = new Function0<Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$5$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168210invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168210invoke() {
                        function1.invoke(Boolean.FALSE);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L9);
            }
            BackHandlerKt.m362a(z2, (Function0) objMo14909L9, composerMo14944y, i8, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier6;
        } else {
            if (i10 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(2067579792, i7, -1, "androidx.compose.material3.ExposedDropdownMenuBox (ExposedDropdownMenu.android.kt:139)");
            }
            Configuration configuration3 = (Configuration) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21075f());
            view = (View) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
            density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
            iMo4391b1 = density.mo4391b1(MenuKt.m12051j());
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableState = (MutableState) objMo14909L;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = SnapshotIntStateKt.m15798a(0);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            mutableIntState = (MutableIntState) objMo14909L2;
            objMo14909L3 = composerMo14944y.mo14909L();
            if (objMo14909L3 == companion.m14946a()) {
                objMo14909L3 = SnapshotIntStateKt.m15798a(0);
                composerMo14944y.mo14902E(objMo14909L3);
            }
            mutableIntState2 = (MutableIntState) objMo14909L3;
            objMo14909L4 = composerMo14944y.mo14909L();
            if (objMo14909L4 == companion.m14946a()) {
                objMo14909L4 = new FocusRequester();
                composerMo14944y.mo14902E(objMo14909L4);
            }
            focusRequester = (FocusRequester) objMo14909L4;
            softwareKeyboardController = (SoftwareKeyboardController) composerMo14944y.mo14900C(CompositionLocalsKt.m21169o());
            Strings.Companion companion6 = Strings.INSTANCE;
            strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19609M), composerMo14944y, 0);
            strM13855a2 = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19608L), composerMo14944y, 0);
            strM13855a3 = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19610N), composerMo14944y, 0);
            objMo14909L5 = composerMo14944y.mo14909L();
            if (objMo14909L5 == companion.m14946a()) {
                objMo14909L5 = SnapshotStateKt__SnapshotStateKt.m15856e(MenuAnchorType.m12020d(MenuAnchorType.INSTANCE.m12028b()), null, 2, null);
                composerMo14944y.mo14902E(objMo14909L5);
            }
            mutableState2 = (MutableState) objMo14909L5;
            i8 = i7 & 14;
            if (i8 == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            i9 = i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
            if (i9 == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            zMo14935p = composerMo14944y.mo14935p(configuration3) | z3 | z4 | composerMo14944y.mo14935p(view) | composerMo14944y.mo14935p(density);
            objMo14909L6 = composerMo14944y.mo14909L();
            if (zMo14935p) {
                mutableIntState3 = mutableIntState2;
                Object obj6 = new ExposedDropdownMenuBoxScopeImpl() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1
                    @Override // androidx.compose.material3.ExposedDropdownMenuBoxScope
                    /* JADX INFO: renamed from: d */
                    public Modifier mo11694d(Modifier modifier7, final boolean z7) {
                        final MutableIntState mutableIntState10 = mutableIntState;
                        final MutableIntState mutableIntState11 = mutableIntState3;
                        return LayoutModifierKt.m19681a(modifier7, new Function3<MeasureScope, Measurable, Constraints, MeasureResult>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$exposedDropdownSize$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final MeasureResult m11732b(MeasureScope measureScope, Measurable measurable, long j3) {
                                int iM23538i = ConstraintsKt.m23538i(j3, ExposedDropdownMenu_androidKt.m11711d(mutableIntState10));
                                int iM23537h = ConstraintsKt.m23537h(j3, ExposedDropdownMenu_androidKt.m11713f(mutableIntState11));
                                int iM23520n = z7 ? iM23538i : Constraints.m23520n(j3);
                                if (!z7) {
                                    iM23538i = Constraints.m23518l(j3);
                                }
                                final Placeable placeableMo19637f0 = measurable.mo19637f0(Constraints.m23510d(j3, iM23520n, iM23538i, 0, iM23537h, 4, null));
                                return AbstractC1627e.m19872b(measureScope, placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$exposedDropdownSize$1.1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11733b(Placeable.PlacementScope placementScope) {
                                        Placeable.PlacementScope.m19798i(placementScope, placeableMo19637f0, 0, 0, 0.0f, 4, null);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj7) {
                                        m11733b((Placeable.PlacementScope) obj7);
                                        return Unit.f175455a;
                                    }
                                }, 4, null);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj7, Object obj8, Object obj9) {
                                return m11732b((MeasureScope) obj7, (Measurable) obj8, ((Constraints) obj9).getValue());
                            }
                        });
                    }

                    @Override // androidx.compose.material3.ExposedDropdownMenuBoxScope
                    /* JADX INFO: renamed from: e */
                    public String mo11695e() {
                        return ((MenuAnchorType) mutableState2.getValue()).getName();
                    }
                };
                composerMo14944y.mo14902E(obj6);
                objMo14909L6 = obj6;
            } else {
                mutableIntState3 = mutableIntState2;
                Object obj7 = new ExposedDropdownMenuBoxScopeImpl() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1
                    @Override // androidx.compose.material3.ExposedDropdownMenuBoxScope
                    /* JADX INFO: renamed from: d */
                    public Modifier mo11694d(Modifier modifier7, final boolean z7) {
                        final MutableIntState mutableIntState10 = mutableIntState;
                        final MutableIntState mutableIntState11 = mutableIntState3;
                        return LayoutModifierKt.m19681a(modifier7, new Function3<MeasureScope, Measurable, Constraints, MeasureResult>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$exposedDropdownSize$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final MeasureResult m11732b(MeasureScope measureScope, Measurable measurable, long j3) {
                                int iM23538i = ConstraintsKt.m23538i(j3, ExposedDropdownMenu_androidKt.m11711d(mutableIntState10));
                                int iM23537h = ConstraintsKt.m23537h(j3, ExposedDropdownMenu_androidKt.m11713f(mutableIntState11));
                                int iM23520n = z7 ? iM23538i : Constraints.m23520n(j3);
                                if (!z7) {
                                    iM23538i = Constraints.m23518l(j3);
                                }
                                final Placeable placeableMo19637f0 = measurable.mo19637f0(Constraints.m23510d(j3, iM23520n, iM23538i, 0, iM23537h, 4, null));
                                return AbstractC1627e.m19872b(measureScope, placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$exposedDropdownSize$1.1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11733b(Placeable.PlacementScope placementScope) {
                                        Placeable.PlacementScope.m19798i(placementScope, placeableMo19637f0, 0, 0, 0.0f, 4, null);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj8) {
                                        m11733b((Placeable.PlacementScope) obj8);
                                        return Unit.f175455a;
                                    }
                                }, 4, null);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj8, Object obj9, Object obj10) {
                                return m11732b((MeasureScope) obj8, (Measurable) obj9, ((Constraints) obj10).getValue());
                            }
                        });
                    }

                    @Override // androidx.compose.material3.ExposedDropdownMenuBoxScope
                    /* JADX INFO: renamed from: e */
                    public String mo11695e() {
                        return ((MenuAnchorType) mutableState2.getValue()).getName();
                    }
                };
                composerMo14944y.mo14902E(obj7);
                objMo14909L6 = obj7;
            }
            Object obj8 = (ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1) objMo14909L6;
            zMo14911N = composerMo14944y.mo14911N(view) | composerMo14944y.mo14940u(iMo4391b1);
            objMo14909L7 = composerMo14944y.mo14909L();
            if (zMo14911N) {
                final MutableIntState mutableIntState10 = mutableIntState3;
                objMo14909L7 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11730b(LayoutCoordinates layoutCoordinates) {
                        ExposedDropdownMenu_androidKt.m11710c(mutableState, layoutCoordinates);
                        ExposedDropdownMenu_androidKt.m11712e(mutableIntState, IntSize.m23637g(layoutCoordinates.mo19651a()));
                        ExposedDropdownMenu_androidKt.m11714g(mutableIntState10, ExposedDropdownMenu_androidKt.m11727t(ExposedDropdownMenu_androidKt.m11729v(view.getRootView()), ExposedDropdownMenu_androidKt.m11728u(ExposedDropdownMenu_androidKt.m11709b(mutableState)), iMo4391b1));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj9) {
                        m11730b((LayoutCoordinates) obj9);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L7);
            } else {
                final MutableIntState mutableIntState11 = mutableIntState3;
                objMo14909L7 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11730b(LayoutCoordinates layoutCoordinates) {
                        ExposedDropdownMenu_androidKt.m11710c(mutableState, layoutCoordinates);
                        ExposedDropdownMenu_androidKt.m11712e(mutableIntState, IntSize.m23637g(layoutCoordinates.mo19651a()));
                        ExposedDropdownMenu_androidKt.m11714g(mutableIntState11, ExposedDropdownMenu_androidKt.m11727t(ExposedDropdownMenu_androidKt.m11729v(view.getRootView()), ExposedDropdownMenu_androidKt.m11728u(ExposedDropdownMenu_androidKt.m11709b(mutableState)), iMo4391b1));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj9) {
                        m11730b((LayoutCoordinates) obj9);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L7);
            }
            Modifier modifierM19765a3 = OnGloballyPositionedModifierKt.m19765a(modifier3, (Function1) objMo14909L7);
            MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19765a3);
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
            Modifier modifier7 = modifier3;
            function3.invoke(obj8, composerMo14944y, Integer.valueOf((i7 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
            composerMo14944y.mo14926g();
            composerMo14944y.mo14936q(426363998);
            if (z2) {
                zMo14911N2 = composerMo14944y.mo14911N(view) | composerMo14944y.mo14940u(iMo4391b1);
                objMo14909L10 = composerMo14944y.mo14909L();
                if (zMo14911N2) {
                    final MutableIntState mutableIntState12 = mutableIntState3;
                    objMo14909L10 = new Function0<Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168208invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168208invoke() {
                            ExposedDropdownMenu_androidKt.m11714g(mutableIntState12, ExposedDropdownMenu_androidKt.m11727t(ExposedDropdownMenu_androidKt.m11729v(view.getRootView()), ExposedDropdownMenu_androidKt.m11728u(ExposedDropdownMenu_androidKt.m11709b(mutableState)), iMo4391b1));
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L10);
                } else {
                    final MutableIntState mutableIntState13 = mutableIntState3;
                    objMo14909L10 = new Function0<Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168208invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168208invoke() {
                            ExposedDropdownMenu_androidKt.m11714g(mutableIntState13, ExposedDropdownMenu_androidKt.m11727t(ExposedDropdownMenu_androidKt.m11729v(view.getRootView()), ExposedDropdownMenu_androidKt.m11728u(ExposedDropdownMenu_androidKt.m11709b(mutableState)), iMo4391b1));
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L10);
                }
                m11715h(view, density, (Function0) objMo14909L10, composerMo14944y, 0);
            }
            composerMo14944y.mo14933n();
            if (i8 == 4) {
                z5 = true;
            } else {
                z5 = false;
            }
            objMo14909L8 = composerMo14944y.mo14909L();
            if (z5) {
                objMo14909L8 = new Function0<Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168209invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168209invoke() {
                        if (z2) {
                            focusRequester.m17307f();
                        }
                    }
                };
                composerMo14944y.mo14902E(objMo14909L8);
            } else {
                objMo14909L8 = new Function0<Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168209invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168209invoke() {
                        if (z2) {
                            focusRequester.m17307f();
                        }
                    }
                };
                composerMo14944y.mo14902E(objMo14909L8);
            }
            EffectsKt.m15222g((Function0) objMo14909L8, composerMo14944y, 0);
            if (i9 == 32) {
            }
            objMo14909L9 = composerMo14944y.mo14909L();
            if (z6) {
                objMo14909L9 = new Function0<Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$5$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168210invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168210invoke() {
                        function1.invoke(Boolean.FALSE);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L9);
            } else {
                objMo14909L9 = new Function0<Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$5$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168210invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168210invoke() {
                        function1.invoke(Boolean.FALSE);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L9);
            }
            BackHandlerKt.m362a(z2, (Function0) objMo14909L9, composerMo14944y, i8, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier7;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11731b(Composer composer2, int i11) {
                    ExposedDropdownMenu_androidKt.m11708a(z2, function1, modifier4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj9, Object obj10) {
                    m11731b((Composer) obj9, ((Number) obj10).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final LayoutCoordinates m11709b(MutableState mutableState) {
        return (LayoutCoordinates) mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m11710c(MutableState mutableState, LayoutCoordinates layoutCoordinates) {
        mutableState.setValue(layoutCoordinates);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final int m11711d(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m11712e(MutableIntState mutableIntState, int i3) {
        mutableIntState.mo15326a(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final int m11713f(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m11714g(MutableIntState mutableIntState, int i3) {
        mutableIntState.mo15326a(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m11715h(final View view, final Density density, final Function0 function0, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(-1319522472);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14911N(view) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14935p(density) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14911N(function0) ? 256 : 128;
        }
        if ((i4 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1319522472, i4, -1, "androidx.compose.material3.SoftKeyboardListener (ExposedDropdownMenu.android.kt:237)");
            }
            boolean zMo14911N = composerMo14944y.mo14911N(view) | ((i4 & 896) == 256);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$SoftKeyboardListener$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                        final ViewOnAttachStateChangeListenerC1201xa756564b viewOnAttachStateChangeListenerC1201xa756564b = new ViewOnAttachStateChangeListenerC1201xa756564b(view, function0);
                        return new DisposableEffectResult() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$SoftKeyboardListener$1$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                                viewOnAttachStateChangeListenerC1201xa756564b.m11737a();
                            }
                        };
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            EffectsKt.m15216a(view, density, (Function1) objMo14909L, composerMo14944y, i4 & WebSocketProtocol.PAYLOAD_SHORT);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$SoftKeyboardListener$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11738b(Composer composer2, int i5) {
                    ExposedDropdownMenu_androidKt.m11715h(view, density, function0, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11738b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final int m11727t(Rect rect, Rect rect2, int i3) {
        if (rect2 == null) {
            return 0;
        }
        float f3 = i3;
        float fM17499r = rect.m17499r() + f3;
        float fM17490i = rect.m17490i() - f3;
        return Math.max((rect2.m17499r() > rect.m17490i() || rect2.m17490i() < rect.m17499r()) ? MathKt.m151831d(fM17490i - fM17499r) : MathKt.m151831d(Math.max(rect2.m17499r() - fM17499r, fM17490i - rect2.m17490i())), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static final Rect m11728u(LayoutCoordinates layoutCoordinates) {
        return layoutCoordinates == null ? Rect.INSTANCE.m17508a() : RectKt.m17511c(LayoutCoordinatesKt.m19661f(layoutCoordinates), IntSizeKt.m23646e(layoutCoordinates.mo19651a()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final Rect m11729v(View view) {
        android.graphics.Rect rect = new android.graphics.Rect();
        view.getWindowVisibleDisplayFrame(rect);
        return RectHelper_androidKt.m18087e(rect);
    }
}
