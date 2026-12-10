package androidx.compose.material;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.p005ui.graphics.GraphicsLayerScope;
import androidx.compose.p005ui.graphics.TransformOrigin;
import androidx.compose.p005ui.graphics.TransformOriginKt;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.IntRect;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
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
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a[\u0010\u0010\u001a\u00020\f2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001ae\u0010\u001a\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u00122\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001f\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cH\u0000¢\u0006\u0004\b\u001f\u0010 \"\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\"\"\u001a\u0010'\u001a\u00020!8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b%\u0010&\"\u0014\u0010)\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\"\"\u001a\u0010+\u001a\u00020!8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\"\u001a\u0004\b*\u0010&\"\u0014\u0010-\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010\"\"\u0014\u0010/\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010\"\"\u0014\u00101\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010\"¨\u00065²\u0006\f\u00103\u001a\u0002028\nX\u008a\u0084\u0002²\u0006\f\u00104\u001a\u0002028\nX\u008a\u0084\u0002"}, m150671d2 = {"Landroidx/compose/animation/core/MutableTransitionState;", "", "expandedStates", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/ui/graphics/TransformOrigin;", "transformOriginState", "Landroidx/compose/foundation/ScrollState;", "scrollState", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "content", "a", "(Landroidx/compose/animation/core/MutableTransitionState;Landroidx/compose/runtime/MutableState;Landroidx/compose/foundation/ScrollState;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Lkotlin/Function0;", "onClick", "enabled", "Landroidx/compose/foundation/layout/PaddingValues;", "contentPadding", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "Landroidx/compose/foundation/layout/RowScope;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/unit/IntRect;", "parentBounds", "menuBounds", "h", "(Landroidx/compose/ui/unit/IntRect;Landroidx/compose/ui/unit/IntRect;)J", "Landroidx/compose/ui/unit/Dp;", "F", "MenuElevation", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "j", "()F", "MenuVerticalMargin", "c", "DropdownMenuItemHorizontalPadding", "i", "DropdownMenuVerticalPadding", "e", "DropdownMenuItemDefaultMinWidth", "f", "DropdownMenuItemDefaultMaxWidth", "g", "DropdownMenuItemDefaultMinHeight", "", "scale", "alpha", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MenuKt {

    /* JADX INFO: renamed from: a */
    private static final float f13405a;

    /* JADX INFO: renamed from: b */
    private static final float f13406b;

    /* JADX INFO: renamed from: d */
    private static final float f13408d;

    /* JADX INFO: renamed from: g */
    private static final float f13411g;

    /* JADX INFO: renamed from: c */
    private static final float f13407c = C1840Dp.m23553h(16);

    /* JADX INFO: renamed from: e */
    private static final float f13409e = C1840Dp.m23553h(InterfaceC13347c3.d.b.INSTANCE_DESTROYED);

    /* JADX INFO: renamed from: f */
    private static final float f13410f = C1840Dp.m23553h(280);

    static {
        float f3 = 8;
        f13405a = C1840Dp.m23553h(f3);
        float f4 = 48;
        f13406b = C1840Dp.m23553h(f4);
        f13408d = C1840Dp.m23553h(f3);
        f13411g = C1840Dp.m23553h(f4);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:104:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:107:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:110:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:111:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:114:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:116:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:119:0x0234  */
    /* JADX WARN: Code duplicated, block: B:123:0x023f  */
    /* JADX WARN: Code duplicated, block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0080  */
    /* JADX WARN: Code duplicated, block: B:51:0x0084  */
    /* JADX WARN: Code duplicated, block: B:53:0x0088  */
    /* JADX WARN: Code duplicated, block: B:55:0x008e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0091  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:82:0x011b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0120  */
    /* JADX WARN: Code duplicated, block: B:87:0x0128  */
    /* JADX WARN: Code duplicated, block: B:90:0x0171  */
    /* JADX WARN: Code duplicated, block: B:91:0x0177  */
    /* JADX WARN: Code duplicated, block: B:94:0x017d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0180  */
    /* JADX WARN: Code duplicated, block: B:98:0x0187  */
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
    /* JADX INFO: renamed from: a */
    public static final void m9766a(final MutableTransitionState mutableTransitionState, final MutableState mutableState, final ScrollState scrollState, Modifier modifier, final Function3 function3, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        int i7;
        Modifier modifier3;
        boolean zBooleanValue;
        float f3;
        final State stateM3661d;
        boolean zBooleanValue2;
        int i8;
        int i9;
        float f4;
        final State stateM3661d2;
        boolean z2;
        boolean z3;
        Object objMo14909L;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(435109845);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = ((i3 & 8) == 0 ? composerMo14944y.mo14935p(mutableTransitionState) : composerMo14944y.mo14911N(mutableTransitionState) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14935p(mutableState) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14935p(scrollState) ? 256 : 128;
        }
        int i10 = i4 & 8;
        if (i10 == 0) {
            if ((i3 & 3072) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? C13781a.f101803n : 1024;
            }
            if ((i4 & 16) != 0) {
                i5 |= 24576;
            } else if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i6 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i6 = Segment.SIZE;
                }
                i5 |= i6;
            }
            i7 = i5;
            if ((i7 & 9363) == 9362 || !composerMo14944y.mo14921b()) {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(435109845, i7, -1, "androidx.compose.material.DropdownMenuContent (Menu.kt:64)");
                }
                Transition transitionM3663f = TransitionKt.m3663f(mutableTransitionState, "DropDownMenu", composerMo14944y, MutableTransitionState.f5030d | 48 | (i7 & 14), 0);
                MenuKt$DropdownMenuContent$scale$2 menuKt$DropdownMenuContent$scale$2 = new Function3<Transition.Segment<Boolean>, Composer, Integer, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.material.MenuKt$DropdownMenuContent$scale$2
                    /* JADX INFO: renamed from: b */
                    public final FiniteAnimationSpec m9780b(Transition.Segment segment, Composer composer2, int i11) {
                        composer2.mo14936q(-800950068);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-800950068, i11, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:70)");
                        }
                        TweenSpec tweenSpecM3258n = segment.mo2716a(Boolean.FALSE, Boolean.TRUE) ? AnimationSpecKt.m3258n(120, 0, EasingKt.m3364f(), 2, null) : AnimationSpecKt.m3258n(1, 74, null, 4, null);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        composer2.mo14933n();
                        return tweenSpecM3258n;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return m9780b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                    }
                };
                FloatCompanionObject floatCompanionObject = FloatCompanionObject.f175956a;
                TwoWayConverter twoWayConverterM3696i = VectorConvertersKt.m3696i(floatCompanionObject);
                zBooleanValue = ((Boolean) transitionM3663f.m3604i()).booleanValue();
                composerMo14944y.mo14936q(1652594929);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1652594929, 0, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:85)");
                }
                if (zBooleanValue) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.8f;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composerMo14944y.mo14933n();
                Float fValueOf = Float.valueOf(f3);
                boolean zBooleanValue3 = ((Boolean) transitionM3663f.m3612q()).booleanValue();
                composerMo14944y.mo14936q(1652594929);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1652594929, 0, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:85)");
                }
                float f5 = zBooleanValue3 ? 1.0f : 0.8f;
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composerMo14944y.mo14933n();
                final Modifier modifier4 = modifier3;
                stateM3661d = TransitionKt.m3661d(transitionM3663f, fValueOf, Float.valueOf(f5), (FiniteAnimationSpec) menuKt$DropdownMenuContent$scale$2.invoke(transitionM3663f.m3610o(), composerMo14944y, 0), twoWayConverterM3696i, "FloatAnimation", composerMo14944y, 0);
                MenuKt$DropdownMenuContent$alpha$2 menuKt$DropdownMenuContent$alpha$2 = new Function3<Transition.Segment<Boolean>, Composer, Integer, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.material.MenuKt$DropdownMenuContent$alpha$2
                    /* JADX INFO: renamed from: b */
                    public final FiniteAnimationSpec m9779b(Transition.Segment segment, Composer composer2, int i11) {
                        composer2.mo14936q(-2065494304);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2065494304, i11, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:96)");
                        }
                        TweenSpec tweenSpecM3258n = segment.mo2716a(Boolean.FALSE, Boolean.TRUE) ? AnimationSpecKt.m3258n(30, 0, null, 6, null) : AnimationSpecKt.m3258n(75, 0, null, 6, null);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        composer2.mo14933n();
                        return tweenSpecM3258n;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return m9779b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                    }
                };
                TwoWayConverter twoWayConverterM3696i2 = VectorConvertersKt.m3696i(floatCompanionObject);
                zBooleanValue2 = ((Boolean) transitionM3663f.m3604i()).booleanValue();
                composerMo14944y.mo14936q(388050693);
                if (ComposerKt.m15069J()) {
                    i8 = -1;
                    i9 = 0;
                    ComposerKt.m15078S(388050693, 0, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:105)");
                } else {
                    i8 = -1;
                    i9 = 0;
                }
                if (zBooleanValue2) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composerMo14944y.mo14933n();
                Float fValueOf2 = Float.valueOf(f4);
                boolean zBooleanValue4 = ((Boolean) transitionM3663f.m3612q()).booleanValue();
                composerMo14944y.mo14936q(388050693);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(388050693, i9, i8, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:105)");
                }
                float f6 = zBooleanValue4 ? 1.0f : 0.0f;
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composerMo14944y.mo14933n();
                stateM3661d2 = TransitionKt.m3661d(transitionM3663f, fValueOf2, Float.valueOf(f6), (FiniteAnimationSpec) menuKt$DropdownMenuContent$alpha$2.invoke(transitionM3663f.m3610o(), composerMo14944y, Integer.valueOf(i9)), twoWayConverterM3696i2, "FloatAnimation", composerMo14944y, 0);
                Modifier.Companion companion = Modifier.INSTANCE;
                boolean zMo14935p = composerMo14944y.mo14935p(stateM3661d) | composerMo14944y.mo14935p(stateM3661d2);
                if ((i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = zMo14935p | z2;
                objMo14909L = composerMo14944y.mo14909L();
                if (z3 || objMo14909L == Composer.INSTANCE.m14946a()) {
                    objMo14909L = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuContent$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9776b(GraphicsLayerScope graphicsLayerScope) {
                            graphicsLayerScope.mo17931i(MenuKt.m9767b(stateM3661d));
                            graphicsLayerScope.mo17933k(MenuKt.m9767b(stateM3661d));
                            graphicsLayerScope.mo17924c(MenuKt.m9768c(stateM3661d2));
                            graphicsLayerScope.mo17926d0(((TransformOrigin) mutableState.getValue()).getPackedValue());
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9776b((GraphicsLayerScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                CardKt.m9345a(GraphicsLayerModifierKt.m17909a(companion, (Function1) objMo14909L), null, 0L, 0L, null, f13405a, ComposableLambdaKt.m16516e(895555282, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuContent$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9777b(Composer composer2, int i11) {
                        if ((i11 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(895555282, i11, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:122)");
                        }
                        Modifier modifierM4212f = ScrollKt.m4212f(IntrinsicKt.m5322b(PaddingKt.m5393k(modifier4, 0.0f, MenuKt.m9774i(), 1, null), IntrinsicSize.Max), scrollState, false, null, false, 14, null);
                        Function3 function4 = function3;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM4212f);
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
                        Updater.m15877e(composerM15873a, measurePolicyM5098a, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                        Function2 function2M19970b = companion2.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                        function4.invoke(ColumnScopeInstance.f7322a, composer2, 6);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9777b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 1769472, 30);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier4;
            } else {
                composerMo14944y.mo14930k();
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier5 = modifier2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuContent$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9778b(Composer composer2, int i11) {
                        MenuKt.m9766a(mutableTransitionState, mutableState, scrollState, modifier5, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9778b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        modifier2 = modifier;
        if ((i4 & 16) != 0) {
            i5 |= 24576;
        } else if ((i3 & 24576) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i6 = Http2.INITIAL_MAX_FRAME_SIZE;
            } else {
                i6 = Segment.SIZE;
            }
            i5 |= i6;
        }
        i7 = i5;
        if ((i7 & 9363) == 9362) {
            if (i10 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(435109845, i7, -1, "androidx.compose.material.DropdownMenuContent (Menu.kt:64)");
            }
            Transition transitionM3663f2 = TransitionKt.m3663f(mutableTransitionState, "DropDownMenu", composerMo14944y, MutableTransitionState.f5030d | 48 | (i7 & 14), 0);
            MenuKt$DropdownMenuContent$scale$2 menuKt$DropdownMenuContent$scale$3 = new Function3<Transition.Segment<Boolean>, Composer, Integer, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.material.MenuKt$DropdownMenuContent$scale$2
                /* JADX INFO: renamed from: b */
                public final FiniteAnimationSpec m9780b(Transition.Segment segment, Composer composer2, int i11) {
                    composer2.mo14936q(-800950068);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-800950068, i11, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:70)");
                    }
                    TweenSpec tweenSpecM3258n = segment.mo2716a(Boolean.FALSE, Boolean.TRUE) ? AnimationSpecKt.m3258n(120, 0, EasingKt.m3364f(), 2, null) : AnimationSpecKt.m3258n(1, 74, null, 4, null);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer2.mo14933n();
                    return tweenSpecM3258n;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m9780b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            };
            FloatCompanionObject floatCompanionObject2 = FloatCompanionObject.f175956a;
            TwoWayConverter twoWayConverterM3696i3 = VectorConvertersKt.m3696i(floatCompanionObject2);
            zBooleanValue = ((Boolean) transitionM3663f2.m3604i()).booleanValue();
            composerMo14944y.mo14936q(1652594929);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1652594929, 0, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:85)");
            }
            if (zBooleanValue) {
                f3 = 1.0f;
            } else {
                f3 = 0.8f;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            Float fValueOf3 = Float.valueOf(f3);
            boolean zBooleanValue5 = ((Boolean) transitionM3663f2.m3612q()).booleanValue();
            composerMo14944y.mo14936q(1652594929);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1652594929, 0, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:85)");
            }
            if (zBooleanValue5) {
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            final Modifier modifier6 = modifier3;
            stateM3661d = TransitionKt.m3661d(transitionM3663f2, fValueOf3, Float.valueOf(f5), (FiniteAnimationSpec) menuKt$DropdownMenuContent$scale$3.invoke(transitionM3663f2.m3610o(), composerMo14944y, 0), twoWayConverterM3696i3, "FloatAnimation", composerMo14944y, 0);
            MenuKt$DropdownMenuContent$alpha$2 menuKt$DropdownMenuContent$alpha$3 = new Function3<Transition.Segment<Boolean>, Composer, Integer, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.material.MenuKt$DropdownMenuContent$alpha$2
                /* JADX INFO: renamed from: b */
                public final FiniteAnimationSpec m9779b(Transition.Segment segment, Composer composer2, int i11) {
                    composer2.mo14936q(-2065494304);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-2065494304, i11, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:96)");
                    }
                    TweenSpec tweenSpecM3258n = segment.mo2716a(Boolean.FALSE, Boolean.TRUE) ? AnimationSpecKt.m3258n(30, 0, null, 6, null) : AnimationSpecKt.m3258n(75, 0, null, 6, null);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer2.mo14933n();
                    return tweenSpecM3258n;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m9779b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            };
            TwoWayConverter twoWayConverterM3696i4 = VectorConvertersKt.m3696i(floatCompanionObject2);
            zBooleanValue2 = ((Boolean) transitionM3663f2.m3604i()).booleanValue();
            composerMo14944y.mo14936q(388050693);
            if (ComposerKt.m15069J()) {
                i8 = -1;
                i9 = 0;
                ComposerKt.m15078S(388050693, 0, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:105)");
            } else {
                i8 = -1;
                i9 = 0;
            }
            if (zBooleanValue2) {
                f4 = 1.0f;
            } else {
                f4 = 0.0f;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            Float fValueOf4 = Float.valueOf(f4);
            boolean zBooleanValue6 = ((Boolean) transitionM3663f2.m3612q()).booleanValue();
            composerMo14944y.mo14936q(388050693);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(388050693, i9, i8, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:105)");
            }
            if (zBooleanValue6) {
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            stateM3661d2 = TransitionKt.m3661d(transitionM3663f2, fValueOf4, Float.valueOf(f6), (FiniteAnimationSpec) menuKt$DropdownMenuContent$alpha$3.invoke(transitionM3663f2.m3610o(), composerMo14944y, Integer.valueOf(i9)), twoWayConverterM3696i4, "FloatAnimation", composerMo14944y, 0);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            boolean zMo14935p2 = composerMo14944y.mo14935p(stateM3661d) | composerMo14944y.mo14935p(stateM3661d2);
            if ((i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = zMo14935p2 | z2;
            objMo14909L = composerMo14944y.mo14909L();
            if (z3) {
                objMo14909L = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuContent$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9776b(GraphicsLayerScope graphicsLayerScope) {
                        graphicsLayerScope.mo17931i(MenuKt.m9767b(stateM3661d));
                        graphicsLayerScope.mo17933k(MenuKt.m9767b(stateM3661d));
                        graphicsLayerScope.mo17924c(MenuKt.m9768c(stateM3661d2));
                        graphicsLayerScope.mo17926d0(((TransformOrigin) mutableState.getValue()).getPackedValue());
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9776b((GraphicsLayerScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuContent$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9776b(GraphicsLayerScope graphicsLayerScope) {
                        graphicsLayerScope.mo17931i(MenuKt.m9767b(stateM3661d));
                        graphicsLayerScope.mo17933k(MenuKt.m9767b(stateM3661d));
                        graphicsLayerScope.mo17924c(MenuKt.m9768c(stateM3661d2));
                        graphicsLayerScope.mo17926d0(((TransformOrigin) mutableState.getValue()).getPackedValue());
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9776b((GraphicsLayerScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            CardKt.m9345a(GraphicsLayerModifierKt.m17909a(companion2, (Function1) objMo14909L), null, 0L, 0L, null, f13405a, ComposableLambdaKt.m16516e(895555282, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuContent$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9777b(Composer composer2, int i11) {
                    if ((i11 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(895555282, i11, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:122)");
                    }
                    Modifier modifierM4212f = ScrollKt.m4212f(IntrinsicKt.m5322b(PaddingKt.m5393k(modifier6, 0.0f, MenuKt.m9774i(), 1, null), IntrinsicSize.Max), scrollState, false, null, false, 14, null);
                    Function3 function4 = function3;
                    MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM4212f);
                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a = companion3.m19969a();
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
                    Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                    Function2 function2M19970b = companion3.m19970b();
                    if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                    function4.invoke(ColumnScopeInstance.f7322a, composer2, 6);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9777b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, 1769472, 30);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier2 = modifier6;
        } else {
            if (i10 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(435109845, i7, -1, "androidx.compose.material.DropdownMenuContent (Menu.kt:64)");
            }
            Transition transitionM3663f3 = TransitionKt.m3663f(mutableTransitionState, "DropDownMenu", composerMo14944y, MutableTransitionState.f5030d | 48 | (i7 & 14), 0);
            MenuKt$DropdownMenuContent$scale$2 menuKt$DropdownMenuContent$scale$4 = new Function3<Transition.Segment<Boolean>, Composer, Integer, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.material.MenuKt$DropdownMenuContent$scale$2
                /* JADX INFO: renamed from: b */
                public final FiniteAnimationSpec m9780b(Transition.Segment segment, Composer composer2, int i11) {
                    composer2.mo14936q(-800950068);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-800950068, i11, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:70)");
                    }
                    TweenSpec tweenSpecM3258n = segment.mo2716a(Boolean.FALSE, Boolean.TRUE) ? AnimationSpecKt.m3258n(120, 0, EasingKt.m3364f(), 2, null) : AnimationSpecKt.m3258n(1, 74, null, 4, null);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer2.mo14933n();
                    return tweenSpecM3258n;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m9780b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            };
            FloatCompanionObject floatCompanionObject3 = FloatCompanionObject.f175956a;
            TwoWayConverter twoWayConverterM3696i5 = VectorConvertersKt.m3696i(floatCompanionObject3);
            zBooleanValue = ((Boolean) transitionM3663f3.m3604i()).booleanValue();
            composerMo14944y.mo14936q(1652594929);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1652594929, 0, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:85)");
            }
            if (zBooleanValue) {
                f3 = 1.0f;
            } else {
                f3 = 0.8f;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            Float fValueOf5 = Float.valueOf(f3);
            boolean zBooleanValue7 = ((Boolean) transitionM3663f3.m3612q()).booleanValue();
            composerMo14944y.mo14936q(1652594929);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1652594929, 0, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:85)");
            }
            if (zBooleanValue7) {
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            final Modifier modifier7 = modifier3;
            stateM3661d = TransitionKt.m3661d(transitionM3663f3, fValueOf5, Float.valueOf(f5), (FiniteAnimationSpec) menuKt$DropdownMenuContent$scale$4.invoke(transitionM3663f3.m3610o(), composerMo14944y, 0), twoWayConverterM3696i5, "FloatAnimation", composerMo14944y, 0);
            MenuKt$DropdownMenuContent$alpha$2 menuKt$DropdownMenuContent$alpha$4 = new Function3<Transition.Segment<Boolean>, Composer, Integer, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.material.MenuKt$DropdownMenuContent$alpha$2
                /* JADX INFO: renamed from: b */
                public final FiniteAnimationSpec m9779b(Transition.Segment segment, Composer composer2, int i11) {
                    composer2.mo14936q(-2065494304);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-2065494304, i11, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:96)");
                    }
                    TweenSpec tweenSpecM3258n = segment.mo2716a(Boolean.FALSE, Boolean.TRUE) ? AnimationSpecKt.m3258n(30, 0, null, 6, null) : AnimationSpecKt.m3258n(75, 0, null, 6, null);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer2.mo14933n();
                    return tweenSpecM3258n;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m9779b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            };
            TwoWayConverter twoWayConverterM3696i6 = VectorConvertersKt.m3696i(floatCompanionObject3);
            zBooleanValue2 = ((Boolean) transitionM3663f3.m3604i()).booleanValue();
            composerMo14944y.mo14936q(388050693);
            if (ComposerKt.m15069J()) {
                i8 = -1;
                i9 = 0;
                ComposerKt.m15078S(388050693, 0, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:105)");
            } else {
                i8 = -1;
                i9 = 0;
            }
            if (zBooleanValue2) {
                f4 = 1.0f;
            } else {
                f4 = 0.0f;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            Float fValueOf6 = Float.valueOf(f4);
            boolean zBooleanValue8 = ((Boolean) transitionM3663f3.m3612q()).booleanValue();
            composerMo14944y.mo14936q(388050693);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(388050693, i9, i8, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:105)");
            }
            if (zBooleanValue8) {
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            stateM3661d2 = TransitionKt.m3661d(transitionM3663f3, fValueOf6, Float.valueOf(f6), (FiniteAnimationSpec) menuKt$DropdownMenuContent$alpha$4.invoke(transitionM3663f3.m3610o(), composerMo14944y, Integer.valueOf(i9)), twoWayConverterM3696i6, "FloatAnimation", composerMo14944y, 0);
            Modifier.Companion companion3 = Modifier.INSTANCE;
            boolean zMo14935p3 = composerMo14944y.mo14935p(stateM3661d) | composerMo14944y.mo14935p(stateM3661d2);
            if ((i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = zMo14935p3 | z2;
            objMo14909L = composerMo14944y.mo14909L();
            if (z3) {
                objMo14909L = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuContent$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9776b(GraphicsLayerScope graphicsLayerScope) {
                        graphicsLayerScope.mo17931i(MenuKt.m9767b(stateM3661d));
                        graphicsLayerScope.mo17933k(MenuKt.m9767b(stateM3661d));
                        graphicsLayerScope.mo17924c(MenuKt.m9768c(stateM3661d2));
                        graphicsLayerScope.mo17926d0(((TransformOrigin) mutableState.getValue()).getPackedValue());
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9776b((GraphicsLayerScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuContent$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9776b(GraphicsLayerScope graphicsLayerScope) {
                        graphicsLayerScope.mo17931i(MenuKt.m9767b(stateM3661d));
                        graphicsLayerScope.mo17933k(MenuKt.m9767b(stateM3661d));
                        graphicsLayerScope.mo17924c(MenuKt.m9768c(stateM3661d2));
                        graphicsLayerScope.mo17926d0(((TransformOrigin) mutableState.getValue()).getPackedValue());
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9776b((GraphicsLayerScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            CardKt.m9345a(GraphicsLayerModifierKt.m17909a(companion3, (Function1) objMo14909L), null, 0L, 0L, null, f13405a, ComposableLambdaKt.m16516e(895555282, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuContent$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9777b(Composer composer2, int i11) {
                    if ((i11 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(895555282, i11, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:122)");
                    }
                    Modifier modifierM4212f = ScrollKt.m4212f(IntrinsicKt.m5322b(PaddingKt.m5393k(modifier7, 0.0f, MenuKt.m9774i(), 1, null), IntrinsicSize.Max), scrollState, false, null, false, 14, null);
                    Function3 function4 = function3;
                    MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM4212f);
                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a = companion4.m19969a();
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
                    Updater.m15877e(composerM15873a, measurePolicyM5098a, companion4.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion4.m19973e());
                    Function2 function2M19970b = companion4.m19970b();
                    if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion4.m19972d());
                    function4.invoke(ColumnScopeInstance.f7322a, composer2, 6);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9777b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, 1769472, 30);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier2 = modifier7;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier8 = modifier2;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuContent$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9778b(Composer composer2, int i11) {
                    MenuKt.m9766a(mutableTransitionState, mutableState, scrollState, modifier8, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9778b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final float m9767b(State state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final float m9768c(State state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0199  */
    /* JADX WARN: Code duplicated, block: B:104:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:108:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:110:? A[RETURN, SYNTHETIC] */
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
    /* JADX WARN: Code duplicated, block: B:60:0x009f  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:82:0x00de  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:89:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:92:0x015c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0168  */
    /* JADX WARN: Code duplicated, block: B:96:0x016c  */
    /* JADX WARN: Code duplicated, block: B:99:0x018b  */
    /* JADX INFO: renamed from: d */
    public static final void m9769d(final Function0 function0, Modifier modifier, boolean z2, PaddingValues paddingValues, MutableInteractionSource mutableInteractionSource, final Function3 function3, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        boolean z3;
        int i7;
        int i8;
        PaddingValues paddingValues2;
        int i9;
        int i10;
        MutableInteractionSource mutableInteractionSource2;
        int i11;
        int i12;
        Modifier modifier3;
        boolean z4;
        PaddingValues paddingValuesM9765a;
        MutableInteractionSource mutableInteractionSource3;
        PaddingValues paddingValues3;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        final boolean z5;
        final MutableInteractionSource mutableInteractionSource4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(87134531);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(function0) ? 4 : 2) | i3;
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
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 8;
                if (i8 != 0) {
                    if ((i3 & 3072) == 0) {
                        paddingValues2 = paddingValues;
                        if (composerMo14944y.mo14935p(paddingValues2)) {
                            i9 = C13781a.f101803n;
                        } else {
                            i9 = 1024;
                        }
                        i5 |= i9;
                    }
                    i10 = i4 & 16;
                    if (i10 != 0) {
                        if ((i3 & 24576) == 0) {
                            mutableInteractionSource2 = mutableInteractionSource;
                            if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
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
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if (i8 != 0) {
                                paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                            } else {
                                paddingValuesM9765a = paddingValues2;
                            }
                            if (i10 != 0) {
                                mutableInteractionSource3 = null;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource2;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(87134531, i5, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:140)");
                            }
                            final boolean z6 = z4;
                            paddingValues3 = paddingValuesM9765a;
                            Modifier modifierM5390h = PaddingKt.m5390h(SizeKt.m5478x(SizeKt.m5462h(ClickableKt.m3945a(modifier3, mutableInteractionSource3, RippleKt.m9987f(true, 0.0f, 0L, composerMo14944y, 6, 6), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0), 0.0f, 1, null), f13409e, f13411g, f13410f, 0.0f, 8, null), paddingValues3);
                            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
                            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM5390h);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            function0M19969a = companion.m19969a();
                            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composerMo14944y.mo14928i();
                            if (composerMo14944y.mo14943x()) {
                                composerMo14944y.mo14915R(function0M19969a);
                            } else {
                                composerMo14944y.mo14924e();
                            }
                            composerM15873a = Updater.m15873a(composerMo14944y);
                            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                            function2M19970b = companion.m19970b();
                            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                            final RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                            TextKt.m10465a(MaterialTheme.f13391a.m9758c(composerMo14944y, 6).getSubtitle1(), ComposableLambdaKt.m16516e(1190489496, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9781b(Composer composer2, int i14) {
                                    float fM9478b;
                                    if ((i14 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1190489496, i14, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:162)");
                                    }
                                    if (z6) {
                                        composer2.mo14936q(-187009902);
                                        fM9478b = ContentAlpha.f12829a.m9479c(composer2, 6);
                                    } else {
                                        composer2.mo14936q(-187009162);
                                        fM9478b = ContentAlpha.f12829a.m9478b(composer2, 6);
                                    }
                                    composer2.mo14933n();
                                    ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b));
                                    final Function3 function4 = function3;
                                    final RowScope rowScope = rowScopeInstance;
                                    CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1705995688, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9782b(Composer composer3, int i15) {
                                            if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                                composer3.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-1705995688, i15, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:164)");
                                            }
                                            function4.invoke(rowScope, composer3, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m9782b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9781b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, 48);
                            composerMo14944y.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            z5 = z6;
                            mutableInteractionSource4 = mutableInteractionSource3;
                        } else {
                            composerMo14944y.mo14930k();
                            modifier3 = modifier2;
                            z5 = z3;
                            paddingValues3 = paddingValues2;
                            mutableInteractionSource4 = mutableInteractionSource2;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier4 = modifier3;
                            final PaddingValues paddingValues4 = paddingValues3;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9783b(Composer composer2, int i14) {
                                    MenuKt.m9769d(function0, modifier4, z5, paddingValues4, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9783b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= 24576;
                    mutableInteractionSource2 = mutableInteractionSource;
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
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i8 != 0) {
                            paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                        } else {
                            paddingValuesM9765a = paddingValues2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(87134531, i5, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:140)");
                        }
                        final boolean z7 = z4;
                        paddingValues3 = paddingValuesM9765a;
                        Modifier modifierM5390h2 = PaddingKt.m5390h(SizeKt.m5478x(SizeKt.m5462h(ClickableKt.m3945a(modifier3, mutableInteractionSource3, RippleKt.m9987f(true, 0.0f, 0L, composerMo14944y, 6, 6), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0), 0.0f, 1, null), f13409e, f13411g, f13410f, 0.0f, 8, null), paddingValues3);
                        MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5390h2);
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion2.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicyM5432b2, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d2, companion2.m19973e());
                        function2M19970b = companion2.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e2, companion2.m19972d());
                        final RowScope rowScopeInstance2 = RowScopeInstance.f7721a;
                        TextKt.m10465a(MaterialTheme.f13391a.m9758c(composerMo14944y, 6).getSubtitle1(), ComposableLambdaKt.m16516e(1190489496, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9781b(Composer composer2, int i14) {
                                float fM9478b;
                                if ((i14 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1190489496, i14, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:162)");
                                }
                                if (z7) {
                                    composer2.mo14936q(-187009902);
                                    fM9478b = ContentAlpha.f12829a.m9479c(composer2, 6);
                                } else {
                                    composer2.mo14936q(-187009162);
                                    fM9478b = ContentAlpha.f12829a.m9478b(composer2, 6);
                                }
                                composer2.mo14933n();
                                ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b));
                                final Function3 function4 = function3;
                                final RowScope rowScope = rowScopeInstance2;
                                CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1705995688, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9782b(Composer composer3, int i15) {
                                        if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1705995688, i15, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:164)");
                                        }
                                        function4.invoke(rowScope, composer3, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9782b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9781b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 48);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z7;
                        mutableInteractionSource4 = mutableInteractionSource3;
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i8 != 0) {
                            paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                        } else {
                            paddingValuesM9765a = paddingValues2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(87134531, i5, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:140)");
                        }
                        final boolean z8 = z4;
                        paddingValues3 = paddingValuesM9765a;
                        Modifier modifierM5390h3 = PaddingKt.m5390h(SizeKt.m5478x(SizeKt.m5462h(ClickableKt.m3945a(modifier3, mutableInteractionSource3, RippleKt.m9987f(true, 0.0f, 0L, composerMo14944y, 6, 6), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0), 0.0f, 1, null), f13409e, f13411g, f13410f, 0.0f, 8, null), paddingValues3);
                        MeasurePolicy measurePolicyM5432b3 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5390h3);
                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion3.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicyM5432b3, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d3, companion3.m19973e());
                        function2M19970b = companion3.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e3, companion3.m19972d());
                        final RowScope rowScopeInstance3 = RowScopeInstance.f7721a;
                        TextKt.m10465a(MaterialTheme.f13391a.m9758c(composerMo14944y, 6).getSubtitle1(), ComposableLambdaKt.m16516e(1190489496, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9781b(Composer composer2, int i14) {
                                float fM9478b;
                                if ((i14 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1190489496, i14, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:162)");
                                }
                                if (z8) {
                                    composer2.mo14936q(-187009902);
                                    fM9478b = ContentAlpha.f12829a.m9479c(composer2, 6);
                                } else {
                                    composer2.mo14936q(-187009162);
                                    fM9478b = ContentAlpha.f12829a.m9478b(composer2, 6);
                                }
                                composer2.mo14933n();
                                ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b));
                                final Function3 function4 = function3;
                                final RowScope rowScope = rowScopeInstance3;
                                CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1705995688, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9782b(Composer composer3, int i15) {
                                        if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1705995688, i15, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:164)");
                                        }
                                        function4.invoke(rowScope, composer3, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9782b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9781b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 48);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z8;
                        mutableInteractionSource4 = mutableInteractionSource3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier5 = modifier3;
                        final PaddingValues paddingValues5 = paddingValues3;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9783b(Composer composer2, int i14) {
                                MenuKt.m9769d(function0, modifier5, z5, paddingValues5, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9783b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 3072;
                paddingValues2 = paddingValues;
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        mutableInteractionSource2 = mutableInteractionSource;
                        if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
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
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i8 != 0) {
                            paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                        } else {
                            paddingValuesM9765a = paddingValues2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(87134531, i5, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:140)");
                        }
                        final boolean z9 = z4;
                        paddingValues3 = paddingValuesM9765a;
                        Modifier modifierM5390h4 = PaddingKt.m5390h(SizeKt.m5478x(SizeKt.m5462h(ClickableKt.m3945a(modifier3, mutableInteractionSource3, RippleKt.m9987f(true, 0.0f, 0L, composerMo14944y, 6, 6), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0), 0.0f, 1, null), f13409e, f13411g, f13410f, 0.0f, 8, null), paddingValues3);
                        MeasurePolicy measurePolicyM5432b4 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5390h4);
                        ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion4.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicyM5432b4, companion4.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d4, companion4.m19973e());
                        function2M19970b = companion4.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e4, companion4.m19972d());
                        final RowScope rowScopeInstance4 = RowScopeInstance.f7721a;
                        TextKt.m10465a(MaterialTheme.f13391a.m9758c(composerMo14944y, 6).getSubtitle1(), ComposableLambdaKt.m16516e(1190489496, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9781b(Composer composer2, int i14) {
                                float fM9478b;
                                if ((i14 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1190489496, i14, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:162)");
                                }
                                if (z9) {
                                    composer2.mo14936q(-187009902);
                                    fM9478b = ContentAlpha.f12829a.m9479c(composer2, 6);
                                } else {
                                    composer2.mo14936q(-187009162);
                                    fM9478b = ContentAlpha.f12829a.m9478b(composer2, 6);
                                }
                                composer2.mo14933n();
                                ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b));
                                final Function3 function4 = function3;
                                final RowScope rowScope = rowScopeInstance4;
                                CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1705995688, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9782b(Composer composer3, int i15) {
                                        if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1705995688, i15, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:164)");
                                        }
                                        function4.invoke(rowScope, composer3, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9782b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9781b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 48);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z9;
                        mutableInteractionSource4 = mutableInteractionSource3;
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i8 != 0) {
                            paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                        } else {
                            paddingValuesM9765a = paddingValues2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(87134531, i5, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:140)");
                        }
                        final boolean z10 = z4;
                        paddingValues3 = paddingValuesM9765a;
                        Modifier modifierM5390h5 = PaddingKt.m5390h(SizeKt.m5478x(SizeKt.m5462h(ClickableKt.m3945a(modifier3, mutableInteractionSource3, RippleKt.m9987f(true, 0.0f, 0L, composerMo14944y, 6, 6), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0), 0.0f, 1, null), f13409e, f13411g, f13410f, 0.0f, 8, null), paddingValues3);
                        MeasurePolicy measurePolicyM5432b5 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d5 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5390h5);
                        ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion5.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicyM5432b5, companion5.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d5, companion5.m19973e());
                        function2M19970b = companion5.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e5, companion5.m19972d());
                        final RowScope rowScopeInstance5 = RowScopeInstance.f7721a;
                        TextKt.m10465a(MaterialTheme.f13391a.m9758c(composerMo14944y, 6).getSubtitle1(), ComposableLambdaKt.m16516e(1190489496, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9781b(Composer composer2, int i14) {
                                float fM9478b;
                                if ((i14 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1190489496, i14, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:162)");
                                }
                                if (z10) {
                                    composer2.mo14936q(-187009902);
                                    fM9478b = ContentAlpha.f12829a.m9479c(composer2, 6);
                                } else {
                                    composer2.mo14936q(-187009162);
                                    fM9478b = ContentAlpha.f12829a.m9478b(composer2, 6);
                                }
                                composer2.mo14933n();
                                ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b));
                                final Function3 function4 = function3;
                                final RowScope rowScope = rowScopeInstance5;
                                CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1705995688, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9782b(Composer composer3, int i15) {
                                        if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1705995688, i15, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:164)");
                                        }
                                        function4.invoke(rowScope, composer3, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9782b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9781b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 48);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z10;
                        mutableInteractionSource4 = mutableInteractionSource3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier6 = modifier3;
                        final PaddingValues paddingValues6 = paddingValues3;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9783b(Composer composer2, int i14) {
                                MenuKt.m9769d(function0, modifier6, z5, paddingValues6, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9783b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                mutableInteractionSource2 = mutableInteractionSource;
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
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                    } else {
                        paddingValuesM9765a = paddingValues2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(87134531, i5, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:140)");
                    }
                    final boolean z11 = z4;
                    paddingValues3 = paddingValuesM9765a;
                    Modifier modifierM5390h6 = PaddingKt.m5390h(SizeKt.m5478x(SizeKt.m5462h(ClickableKt.m3945a(modifier3, mutableInteractionSource3, RippleKt.m9987f(true, 0.0f, 0L, composerMo14944y, 6, 6), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0), 0.0f, 1, null), f13409e, f13411g, f13410f, 0.0f, 8, null), paddingValues3);
                    MeasurePolicy measurePolicyM5432b6 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d6 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5390h6);
                    ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion6.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5432b6, companion6.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d6, companion6.m19973e());
                    function2M19970b = companion6.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e6, companion6.m19972d());
                    final RowScope rowScopeInstance6 = RowScopeInstance.f7721a;
                    TextKt.m10465a(MaterialTheme.f13391a.m9758c(composerMo14944y, 6).getSubtitle1(), ComposableLambdaKt.m16516e(1190489496, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9781b(Composer composer2, int i14) {
                            float fM9478b;
                            if ((i14 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1190489496, i14, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:162)");
                            }
                            if (z11) {
                                composer2.mo14936q(-187009902);
                                fM9478b = ContentAlpha.f12829a.m9479c(composer2, 6);
                            } else {
                                composer2.mo14936q(-187009162);
                                fM9478b = ContentAlpha.f12829a.m9478b(composer2, 6);
                            }
                            composer2.mo14933n();
                            ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b));
                            final Function3 function4 = function3;
                            final RowScope rowScope = rowScopeInstance6;
                            CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1705995688, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9782b(Composer composer3, int i15) {
                                    if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1705995688, i15, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:164)");
                                    }
                                    function4.invoke(rowScope, composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9782b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9781b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 48);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z11;
                    mutableInteractionSource4 = mutableInteractionSource3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                    } else {
                        paddingValuesM9765a = paddingValues2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(87134531, i5, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:140)");
                    }
                    final boolean z12 = z4;
                    paddingValues3 = paddingValuesM9765a;
                    Modifier modifierM5390h7 = PaddingKt.m5390h(SizeKt.m5478x(SizeKt.m5462h(ClickableKt.m3945a(modifier3, mutableInteractionSource3, RippleKt.m9987f(true, 0.0f, 0L, composerMo14944y, 6, 6), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0), 0.0f, 1, null), f13409e, f13411g, f13410f, 0.0f, 8, null), paddingValues3);
                    MeasurePolicy measurePolicyM5432b7 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d7 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e7 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5390h7);
                    ComposeUiNode.Companion companion7 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion7.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5432b7, companion7.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d7, companion7.m19973e());
                    function2M19970b = companion7.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e7, companion7.m19972d());
                    final RowScope rowScopeInstance7 = RowScopeInstance.f7721a;
                    TextKt.m10465a(MaterialTheme.f13391a.m9758c(composerMo14944y, 6).getSubtitle1(), ComposableLambdaKt.m16516e(1190489496, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9781b(Composer composer2, int i14) {
                            float fM9478b;
                            if ((i14 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1190489496, i14, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:162)");
                            }
                            if (z12) {
                                composer2.mo14936q(-187009902);
                                fM9478b = ContentAlpha.f12829a.m9479c(composer2, 6);
                            } else {
                                composer2.mo14936q(-187009162);
                                fM9478b = ContentAlpha.f12829a.m9478b(composer2, 6);
                            }
                            composer2.mo14933n();
                            ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b));
                            final Function3 function4 = function3;
                            final RowScope rowScope = rowScopeInstance7;
                            CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1705995688, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9782b(Composer composer3, int i15) {
                                    if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1705995688, i15, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:164)");
                                    }
                                    function4.invoke(rowScope, composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9782b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9781b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 48);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z12;
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier7 = modifier3;
                    final PaddingValues paddingValues7 = paddingValues3;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9783b(Composer composer2, int i14) {
                            MenuKt.m9769d(function0, modifier7, z5, paddingValues7, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9783b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            z3 = z2;
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    paddingValues2 = paddingValues;
                    if (composerMo14944y.mo14935p(paddingValues2)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        mutableInteractionSource2 = mutableInteractionSource;
                        if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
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
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i8 != 0) {
                            paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                        } else {
                            paddingValuesM9765a = paddingValues2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(87134531, i5, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:140)");
                        }
                        final boolean z13 = z4;
                        paddingValues3 = paddingValuesM9765a;
                        Modifier modifierM5390h8 = PaddingKt.m5390h(SizeKt.m5478x(SizeKt.m5462h(ClickableKt.m3945a(modifier3, mutableInteractionSource3, RippleKt.m9987f(true, 0.0f, 0L, composerMo14944y, 6, 6), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0), 0.0f, 1, null), f13409e, f13411g, f13410f, 0.0f, 8, null), paddingValues3);
                        MeasurePolicy measurePolicyM5432b8 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d8 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e8 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5390h8);
                        ComposeUiNode.Companion companion8 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion8.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicyM5432b8, companion8.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d8, companion8.m19973e());
                        function2M19970b = companion8.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e8, companion8.m19972d());
                        final RowScope rowScopeInstance8 = RowScopeInstance.f7721a;
                        TextKt.m10465a(MaterialTheme.f13391a.m9758c(composerMo14944y, 6).getSubtitle1(), ComposableLambdaKt.m16516e(1190489496, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9781b(Composer composer2, int i14) {
                                float fM9478b;
                                if ((i14 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1190489496, i14, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:162)");
                                }
                                if (z13) {
                                    composer2.mo14936q(-187009902);
                                    fM9478b = ContentAlpha.f12829a.m9479c(composer2, 6);
                                } else {
                                    composer2.mo14936q(-187009162);
                                    fM9478b = ContentAlpha.f12829a.m9478b(composer2, 6);
                                }
                                composer2.mo14933n();
                                ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b));
                                final Function3 function4 = function3;
                                final RowScope rowScope = rowScopeInstance8;
                                CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1705995688, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9782b(Composer composer3, int i15) {
                                        if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1705995688, i15, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:164)");
                                        }
                                        function4.invoke(rowScope, composer3, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9782b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9781b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 48);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z13;
                        mutableInteractionSource4 = mutableInteractionSource3;
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i8 != 0) {
                            paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                        } else {
                            paddingValuesM9765a = paddingValues2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(87134531, i5, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:140)");
                        }
                        final boolean z14 = z4;
                        paddingValues3 = paddingValuesM9765a;
                        Modifier modifierM5390h9 = PaddingKt.m5390h(SizeKt.m5478x(SizeKt.m5462h(ClickableKt.m3945a(modifier3, mutableInteractionSource3, RippleKt.m9987f(true, 0.0f, 0L, composerMo14944y, 6, 6), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0), 0.0f, 1, null), f13409e, f13411g, f13410f, 0.0f, 8, null), paddingValues3);
                        MeasurePolicy measurePolicyM5432b9 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d9 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e9 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5390h9);
                        ComposeUiNode.Companion companion9 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion9.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicyM5432b9, companion9.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d9, companion9.m19973e());
                        function2M19970b = companion9.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e9, companion9.m19972d());
                        final RowScope rowScopeInstance9 = RowScopeInstance.f7721a;
                        TextKt.m10465a(MaterialTheme.f13391a.m9758c(composerMo14944y, 6).getSubtitle1(), ComposableLambdaKt.m16516e(1190489496, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9781b(Composer composer2, int i14) {
                                float fM9478b;
                                if ((i14 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1190489496, i14, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:162)");
                                }
                                if (z14) {
                                    composer2.mo14936q(-187009902);
                                    fM9478b = ContentAlpha.f12829a.m9479c(composer2, 6);
                                } else {
                                    composer2.mo14936q(-187009162);
                                    fM9478b = ContentAlpha.f12829a.m9478b(composer2, 6);
                                }
                                composer2.mo14933n();
                                ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b));
                                final Function3 function4 = function3;
                                final RowScope rowScope = rowScopeInstance9;
                                CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1705995688, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9782b(Composer composer3, int i15) {
                                        if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1705995688, i15, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:164)");
                                        }
                                        function4.invoke(rowScope, composer3, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9782b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9781b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 48);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z14;
                        mutableInteractionSource4 = mutableInteractionSource3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier8 = modifier3;
                        final PaddingValues paddingValues8 = paddingValues3;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9783b(Composer composer2, int i14) {
                                MenuKt.m9769d(function0, modifier8, z5, paddingValues8, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9783b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                mutableInteractionSource2 = mutableInteractionSource;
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
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                    } else {
                        paddingValuesM9765a = paddingValues2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(87134531, i5, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:140)");
                    }
                    final boolean z15 = z4;
                    paddingValues3 = paddingValuesM9765a;
                    Modifier modifierM5390h10 = PaddingKt.m5390h(SizeKt.m5478x(SizeKt.m5462h(ClickableKt.m3945a(modifier3, mutableInteractionSource3, RippleKt.m9987f(true, 0.0f, 0L, composerMo14944y, 6, 6), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0), 0.0f, 1, null), f13409e, f13411g, f13410f, 0.0f, 8, null), paddingValues3);
                    MeasurePolicy measurePolicyM5432b10 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d10 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e10 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5390h10);
                    ComposeUiNode.Companion companion10 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion10.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5432b10, companion10.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d10, companion10.m19973e());
                    function2M19970b = companion10.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e10, companion10.m19972d());
                    final RowScope rowScopeInstance10 = RowScopeInstance.f7721a;
                    TextKt.m10465a(MaterialTheme.f13391a.m9758c(composerMo14944y, 6).getSubtitle1(), ComposableLambdaKt.m16516e(1190489496, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9781b(Composer composer2, int i14) {
                            float fM9478b;
                            if ((i14 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1190489496, i14, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:162)");
                            }
                            if (z15) {
                                composer2.mo14936q(-187009902);
                                fM9478b = ContentAlpha.f12829a.m9479c(composer2, 6);
                            } else {
                                composer2.mo14936q(-187009162);
                                fM9478b = ContentAlpha.f12829a.m9478b(composer2, 6);
                            }
                            composer2.mo14933n();
                            ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b));
                            final Function3 function4 = function3;
                            final RowScope rowScope = rowScopeInstance10;
                            CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1705995688, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9782b(Composer composer3, int i15) {
                                    if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1705995688, i15, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:164)");
                                    }
                                    function4.invoke(rowScope, composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9782b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9781b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 48);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z15;
                    mutableInteractionSource4 = mutableInteractionSource3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                    } else {
                        paddingValuesM9765a = paddingValues2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(87134531, i5, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:140)");
                    }
                    final boolean z16 = z4;
                    paddingValues3 = paddingValuesM9765a;
                    Modifier modifierM5390h11 = PaddingKt.m5390h(SizeKt.m5478x(SizeKt.m5462h(ClickableKt.m3945a(modifier3, mutableInteractionSource3, RippleKt.m9987f(true, 0.0f, 0L, composerMo14944y, 6, 6), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0), 0.0f, 1, null), f13409e, f13411g, f13410f, 0.0f, 8, null), paddingValues3);
                    MeasurePolicy measurePolicyM5432b11 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d11 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e11 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5390h11);
                    ComposeUiNode.Companion companion11 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion11.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5432b11, companion11.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d11, companion11.m19973e());
                    function2M19970b = companion11.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e11, companion11.m19972d());
                    final RowScope rowScopeInstance11 = RowScopeInstance.f7721a;
                    TextKt.m10465a(MaterialTheme.f13391a.m9758c(composerMo14944y, 6).getSubtitle1(), ComposableLambdaKt.m16516e(1190489496, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9781b(Composer composer2, int i14) {
                            float fM9478b;
                            if ((i14 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1190489496, i14, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:162)");
                            }
                            if (z16) {
                                composer2.mo14936q(-187009902);
                                fM9478b = ContentAlpha.f12829a.m9479c(composer2, 6);
                            } else {
                                composer2.mo14936q(-187009162);
                                fM9478b = ContentAlpha.f12829a.m9478b(composer2, 6);
                            }
                            composer2.mo14933n();
                            ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b));
                            final Function3 function4 = function3;
                            final RowScope rowScope = rowScopeInstance11;
                            CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1705995688, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9782b(Composer composer3, int i15) {
                                    if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1705995688, i15, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:164)");
                                    }
                                    function4.invoke(rowScope, composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9782b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9781b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 48);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z16;
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier9 = modifier3;
                    final PaddingValues paddingValues9 = paddingValues3;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9783b(Composer composer2, int i14) {
                            MenuKt.m9769d(function0, modifier9, z5, paddingValues9, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9783b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            paddingValues2 = paddingValues;
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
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
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                    } else {
                        paddingValuesM9765a = paddingValues2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(87134531, i5, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:140)");
                    }
                    final boolean z17 = z4;
                    paddingValues3 = paddingValuesM9765a;
                    Modifier modifierM5390h12 = PaddingKt.m5390h(SizeKt.m5478x(SizeKt.m5462h(ClickableKt.m3945a(modifier3, mutableInteractionSource3, RippleKt.m9987f(true, 0.0f, 0L, composerMo14944y, 6, 6), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0), 0.0f, 1, null), f13409e, f13411g, f13410f, 0.0f, 8, null), paddingValues3);
                    MeasurePolicy measurePolicyM5432b12 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d12 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e12 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5390h12);
                    ComposeUiNode.Companion companion12 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion12.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5432b12, companion12.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d12, companion12.m19973e());
                    function2M19970b = companion12.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e12, companion12.m19972d());
                    final RowScope rowScopeInstance12 = RowScopeInstance.f7721a;
                    TextKt.m10465a(MaterialTheme.f13391a.m9758c(composerMo14944y, 6).getSubtitle1(), ComposableLambdaKt.m16516e(1190489496, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9781b(Composer composer2, int i14) {
                            float fM9478b;
                            if ((i14 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1190489496, i14, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:162)");
                            }
                            if (z17) {
                                composer2.mo14936q(-187009902);
                                fM9478b = ContentAlpha.f12829a.m9479c(composer2, 6);
                            } else {
                                composer2.mo14936q(-187009162);
                                fM9478b = ContentAlpha.f12829a.m9478b(composer2, 6);
                            }
                            composer2.mo14933n();
                            ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b));
                            final Function3 function4 = function3;
                            final RowScope rowScope = rowScopeInstance12;
                            CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1705995688, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9782b(Composer composer3, int i15) {
                                    if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1705995688, i15, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:164)");
                                    }
                                    function4.invoke(rowScope, composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9782b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9781b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 48);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z17;
                    mutableInteractionSource4 = mutableInteractionSource3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                    } else {
                        paddingValuesM9765a = paddingValues2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(87134531, i5, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:140)");
                    }
                    final boolean z18 = z4;
                    paddingValues3 = paddingValuesM9765a;
                    Modifier modifierM5390h13 = PaddingKt.m5390h(SizeKt.m5478x(SizeKt.m5462h(ClickableKt.m3945a(modifier3, mutableInteractionSource3, RippleKt.m9987f(true, 0.0f, 0L, composerMo14944y, 6, 6), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0), 0.0f, 1, null), f13409e, f13411g, f13410f, 0.0f, 8, null), paddingValues3);
                    MeasurePolicy measurePolicyM5432b13 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d13 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e13 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5390h13);
                    ComposeUiNode.Companion companion13 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion13.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5432b13, companion13.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d13, companion13.m19973e());
                    function2M19970b = companion13.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e13, companion13.m19972d());
                    final RowScope rowScopeInstance13 = RowScopeInstance.f7721a;
                    TextKt.m10465a(MaterialTheme.f13391a.m9758c(composerMo14944y, 6).getSubtitle1(), ComposableLambdaKt.m16516e(1190489496, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9781b(Composer composer2, int i14) {
                            float fM9478b;
                            if ((i14 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1190489496, i14, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:162)");
                            }
                            if (z18) {
                                composer2.mo14936q(-187009902);
                                fM9478b = ContentAlpha.f12829a.m9479c(composer2, 6);
                            } else {
                                composer2.mo14936q(-187009162);
                                fM9478b = ContentAlpha.f12829a.m9478b(composer2, 6);
                            }
                            composer2.mo14933n();
                            ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b));
                            final Function3 function4 = function3;
                            final RowScope rowScope = rowScopeInstance13;
                            CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1705995688, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9782b(Composer composer3, int i15) {
                                    if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1705995688, i15, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:164)");
                                    }
                                    function4.invoke(rowScope, composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9782b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9781b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 48);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z18;
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier10 = modifier3;
                    final PaddingValues paddingValues10 = paddingValues3;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9783b(Composer composer2, int i14) {
                            MenuKt.m9769d(function0, modifier10, z5, paddingValues10, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9783b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            mutableInteractionSource2 = mutableInteractionSource;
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
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i8 != 0) {
                    paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                } else {
                    paddingValuesM9765a = paddingValues2;
                }
                if (i10 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(87134531, i5, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:140)");
                }
                final boolean z19 = z4;
                paddingValues3 = paddingValuesM9765a;
                Modifier modifierM5390h14 = PaddingKt.m5390h(SizeKt.m5478x(SizeKt.m5462h(ClickableKt.m3945a(modifier3, mutableInteractionSource3, RippleKt.m9987f(true, 0.0f, 0L, composerMo14944y, 6, 6), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0), 0.0f, 1, null), f13409e, f13411g, f13410f, 0.0f, 8, null), paddingValues3);
                MeasurePolicy measurePolicyM5432b14 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d14 = composerMo14944y.mo14923d();
                Modifier modifierM16934e14 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5390h14);
                ComposeUiNode.Companion companion14 = ComposeUiNode.INSTANCE;
                function0M19969a = companion14.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5432b14, companion14.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d14, companion14.m19973e());
                function2M19970b = companion14.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e14, companion14.m19972d());
                final RowScope rowScopeInstance14 = RowScopeInstance.f7721a;
                TextKt.m10465a(MaterialTheme.f13391a.m9758c(composerMo14944y, 6).getSubtitle1(), ComposableLambdaKt.m16516e(1190489496, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9781b(Composer composer2, int i14) {
                        float fM9478b;
                        if ((i14 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1190489496, i14, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:162)");
                        }
                        if (z19) {
                            composer2.mo14936q(-187009902);
                            fM9478b = ContentAlpha.f12829a.m9479c(composer2, 6);
                        } else {
                            composer2.mo14936q(-187009162);
                            fM9478b = ContentAlpha.f12829a.m9478b(composer2, 6);
                        }
                        composer2.mo14933n();
                        ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b));
                        final Function3 function4 = function3;
                        final RowScope rowScope = rowScopeInstance14;
                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1705995688, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9782b(Composer composer3, int i15) {
                                if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1705995688, i15, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:164)");
                                }
                                function4.invoke(rowScope, composer3, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9782b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9781b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 48);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z5 = z19;
                mutableInteractionSource4 = mutableInteractionSource3;
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i8 != 0) {
                    paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                } else {
                    paddingValuesM9765a = paddingValues2;
                }
                if (i10 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(87134531, i5, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:140)");
                }
                final boolean z110 = z4;
                paddingValues3 = paddingValuesM9765a;
                Modifier modifierM5390h15 = PaddingKt.m5390h(SizeKt.m5478x(SizeKt.m5462h(ClickableKt.m3945a(modifier3, mutableInteractionSource3, RippleKt.m9987f(true, 0.0f, 0L, composerMo14944y, 6, 6), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0), 0.0f, 1, null), f13409e, f13411g, f13410f, 0.0f, 8, null), paddingValues3);
                MeasurePolicy measurePolicyM5432b15 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d15 = composerMo14944y.mo14923d();
                Modifier modifierM16934e15 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5390h15);
                ComposeUiNode.Companion companion15 = ComposeUiNode.INSTANCE;
                function0M19969a = companion15.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5432b15, companion15.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d15, companion15.m19973e());
                function2M19970b = companion15.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e15, companion15.m19972d());
                final RowScope rowScopeInstance15 = RowScopeInstance.f7721a;
                TextKt.m10465a(MaterialTheme.f13391a.m9758c(composerMo14944y, 6).getSubtitle1(), ComposableLambdaKt.m16516e(1190489496, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9781b(Composer composer2, int i14) {
                        float fM9478b;
                        if ((i14 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1190489496, i14, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:162)");
                        }
                        if (z110) {
                            composer2.mo14936q(-187009902);
                            fM9478b = ContentAlpha.f12829a.m9479c(composer2, 6);
                        } else {
                            composer2.mo14936q(-187009162);
                            fM9478b = ContentAlpha.f12829a.m9478b(composer2, 6);
                        }
                        composer2.mo14933n();
                        ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b));
                        final Function3 function4 = function3;
                        final RowScope rowScope = rowScopeInstance15;
                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1705995688, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9782b(Composer composer3, int i15) {
                                if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1705995688, i15, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:164)");
                                }
                                function4.invoke(rowScope, composer3, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9782b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9781b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 48);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z5 = z110;
                mutableInteractionSource4 = mutableInteractionSource3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier11 = modifier3;
                final PaddingValues paddingValues11 = paddingValues3;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9783b(Composer composer2, int i14) {
                        MenuKt.m9769d(function0, modifier11, z5, paddingValues11, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9783b((Composer) obj, ((Number) obj2).intValue());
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
                z3 = z2;
                if (composerMo14944y.mo14938s(z3)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    paddingValues2 = paddingValues;
                    if (composerMo14944y.mo14935p(paddingValues2)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 16;
                if (i10 != 0) {
                    if ((i3 & 24576) == 0) {
                        mutableInteractionSource2 = mutableInteractionSource;
                        if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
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
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i8 != 0) {
                            paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                        } else {
                            paddingValuesM9765a = paddingValues2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(87134531, i5, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:140)");
                        }
                        final boolean z111 = z4;
                        paddingValues3 = paddingValuesM9765a;
                        Modifier modifierM5390h16 = PaddingKt.m5390h(SizeKt.m5478x(SizeKt.m5462h(ClickableKt.m3945a(modifier3, mutableInteractionSource3, RippleKt.m9987f(true, 0.0f, 0L, composerMo14944y, 6, 6), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0), 0.0f, 1, null), f13409e, f13411g, f13410f, 0.0f, 8, null), paddingValues3);
                        MeasurePolicy measurePolicyM5432b16 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d16 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e16 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5390h16);
                        ComposeUiNode.Companion companion16 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion16.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicyM5432b16, companion16.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d16, companion16.m19973e());
                        function2M19970b = companion16.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e16, companion16.m19972d());
                        final RowScope rowScopeInstance16 = RowScopeInstance.f7721a;
                        TextKt.m10465a(MaterialTheme.f13391a.m9758c(composerMo14944y, 6).getSubtitle1(), ComposableLambdaKt.m16516e(1190489496, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9781b(Composer composer2, int i14) {
                                float fM9478b;
                                if ((i14 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1190489496, i14, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:162)");
                                }
                                if (z111) {
                                    composer2.mo14936q(-187009902);
                                    fM9478b = ContentAlpha.f12829a.m9479c(composer2, 6);
                                } else {
                                    composer2.mo14936q(-187009162);
                                    fM9478b = ContentAlpha.f12829a.m9478b(composer2, 6);
                                }
                                composer2.mo14933n();
                                ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b));
                                final Function3 function4 = function3;
                                final RowScope rowScope = rowScopeInstance16;
                                CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1705995688, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9782b(Composer composer3, int i15) {
                                        if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1705995688, i15, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:164)");
                                        }
                                        function4.invoke(rowScope, composer3, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9782b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9781b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 48);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z111;
                        mutableInteractionSource4 = mutableInteractionSource3;
                    } else {
                        if (i13 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i8 != 0) {
                            paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                        } else {
                            paddingValuesM9765a = paddingValues2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(87134531, i5, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:140)");
                        }
                        final boolean z112 = z4;
                        paddingValues3 = paddingValuesM9765a;
                        Modifier modifierM5390h17 = PaddingKt.m5390h(SizeKt.m5478x(SizeKt.m5462h(ClickableKt.m3945a(modifier3, mutableInteractionSource3, RippleKt.m9987f(true, 0.0f, 0L, composerMo14944y, 6, 6), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0), 0.0f, 1, null), f13409e, f13411g, f13410f, 0.0f, 8, null), paddingValues3);
                        MeasurePolicy measurePolicyM5432b17 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d17 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e17 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5390h17);
                        ComposeUiNode.Companion companion17 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion17.m19969a();
                        if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.mo14943x()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicyM5432b17, companion17.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d17, companion17.m19973e());
                        function2M19970b = companion17.m19970b();
                        if (composerM15873a.mo14943x()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e17, companion17.m19972d());
                        final RowScope rowScopeInstance17 = RowScopeInstance.f7721a;
                        TextKt.m10465a(MaterialTheme.f13391a.m9758c(composerMo14944y, 6).getSubtitle1(), ComposableLambdaKt.m16516e(1190489496, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9781b(Composer composer2, int i14) {
                                float fM9478b;
                                if ((i14 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1190489496, i14, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:162)");
                                }
                                if (z112) {
                                    composer2.mo14936q(-187009902);
                                    fM9478b = ContentAlpha.f12829a.m9479c(composer2, 6);
                                } else {
                                    composer2.mo14936q(-187009162);
                                    fM9478b = ContentAlpha.f12829a.m9478b(composer2, 6);
                                }
                                composer2.mo14933n();
                                ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b));
                                final Function3 function4 = function3;
                                final RowScope rowScope = rowScopeInstance17;
                                CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1705995688, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9782b(Composer composer3, int i15) {
                                        if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1705995688, i15, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:164)");
                                        }
                                        function4.invoke(rowScope, composer3, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9782b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9781b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 48);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z112;
                        mutableInteractionSource4 = mutableInteractionSource3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier12 = modifier3;
                        final PaddingValues paddingValues12 = paddingValues3;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9783b(Composer composer2, int i14) {
                                MenuKt.m9769d(function0, modifier12, z5, paddingValues12, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9783b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                mutableInteractionSource2 = mutableInteractionSource;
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
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                    } else {
                        paddingValuesM9765a = paddingValues2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(87134531, i5, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:140)");
                    }
                    final boolean z113 = z4;
                    paddingValues3 = paddingValuesM9765a;
                    Modifier modifierM5390h18 = PaddingKt.m5390h(SizeKt.m5478x(SizeKt.m5462h(ClickableKt.m3945a(modifier3, mutableInteractionSource3, RippleKt.m9987f(true, 0.0f, 0L, composerMo14944y, 6, 6), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0), 0.0f, 1, null), f13409e, f13411g, f13410f, 0.0f, 8, null), paddingValues3);
                    MeasurePolicy measurePolicyM5432b18 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d18 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e18 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5390h18);
                    ComposeUiNode.Companion companion18 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion18.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5432b18, companion18.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d18, companion18.m19973e());
                    function2M19970b = companion18.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e18, companion18.m19972d());
                    final RowScope rowScopeInstance18 = RowScopeInstance.f7721a;
                    TextKt.m10465a(MaterialTheme.f13391a.m9758c(composerMo14944y, 6).getSubtitle1(), ComposableLambdaKt.m16516e(1190489496, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9781b(Composer composer2, int i14) {
                            float fM9478b;
                            if ((i14 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1190489496, i14, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:162)");
                            }
                            if (z113) {
                                composer2.mo14936q(-187009902);
                                fM9478b = ContentAlpha.f12829a.m9479c(composer2, 6);
                            } else {
                                composer2.mo14936q(-187009162);
                                fM9478b = ContentAlpha.f12829a.m9478b(composer2, 6);
                            }
                            composer2.mo14933n();
                            ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b));
                            final Function3 function4 = function3;
                            final RowScope rowScope = rowScopeInstance18;
                            CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1705995688, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9782b(Composer composer3, int i15) {
                                    if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1705995688, i15, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:164)");
                                    }
                                    function4.invoke(rowScope, composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9782b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9781b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 48);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z113;
                    mutableInteractionSource4 = mutableInteractionSource3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                    } else {
                        paddingValuesM9765a = paddingValues2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(87134531, i5, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:140)");
                    }
                    final boolean z114 = z4;
                    paddingValues3 = paddingValuesM9765a;
                    Modifier modifierM5390h19 = PaddingKt.m5390h(SizeKt.m5478x(SizeKt.m5462h(ClickableKt.m3945a(modifier3, mutableInteractionSource3, RippleKt.m9987f(true, 0.0f, 0L, composerMo14944y, 6, 6), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0), 0.0f, 1, null), f13409e, f13411g, f13410f, 0.0f, 8, null), paddingValues3);
                    MeasurePolicy measurePolicyM5432b19 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d19 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e19 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5390h19);
                    ComposeUiNode.Companion companion19 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion19.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5432b19, companion19.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d19, companion19.m19973e());
                    function2M19970b = companion19.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e19, companion19.m19972d());
                    final RowScope rowScopeInstance19 = RowScopeInstance.f7721a;
                    TextKt.m10465a(MaterialTheme.f13391a.m9758c(composerMo14944y, 6).getSubtitle1(), ComposableLambdaKt.m16516e(1190489496, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9781b(Composer composer2, int i14) {
                            float fM9478b;
                            if ((i14 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1190489496, i14, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:162)");
                            }
                            if (z114) {
                                composer2.mo14936q(-187009902);
                                fM9478b = ContentAlpha.f12829a.m9479c(composer2, 6);
                            } else {
                                composer2.mo14936q(-187009162);
                                fM9478b = ContentAlpha.f12829a.m9478b(composer2, 6);
                            }
                            composer2.mo14933n();
                            ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b));
                            final Function3 function4 = function3;
                            final RowScope rowScope = rowScopeInstance19;
                            CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1705995688, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9782b(Composer composer3, int i15) {
                                    if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1705995688, i15, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:164)");
                                    }
                                    function4.invoke(rowScope, composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9782b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9781b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 48);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z114;
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier13 = modifier3;
                    final PaddingValues paddingValues13 = paddingValues3;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9783b(Composer composer2, int i14) {
                            MenuKt.m9769d(function0, modifier13, z5, paddingValues13, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9783b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            paddingValues2 = paddingValues;
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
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
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                    } else {
                        paddingValuesM9765a = paddingValues2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(87134531, i5, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:140)");
                    }
                    final boolean z115 = z4;
                    paddingValues3 = paddingValuesM9765a;
                    Modifier modifierM5390h110 = PaddingKt.m5390h(SizeKt.m5478x(SizeKt.m5462h(ClickableKt.m3945a(modifier3, mutableInteractionSource3, RippleKt.m9987f(true, 0.0f, 0L, composerMo14944y, 6, 6), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0), 0.0f, 1, null), f13409e, f13411g, f13410f, 0.0f, 8, null), paddingValues3);
                    MeasurePolicy measurePolicyM5432b110 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d110 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e110 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5390h110);
                    ComposeUiNode.Companion companion110 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion110.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5432b110, companion110.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d110, companion110.m19973e());
                    function2M19970b = companion110.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e110, companion110.m19972d());
                    final RowScope rowScopeInstance110 = RowScopeInstance.f7721a;
                    TextKt.m10465a(MaterialTheme.f13391a.m9758c(composerMo14944y, 6).getSubtitle1(), ComposableLambdaKt.m16516e(1190489496, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9781b(Composer composer2, int i14) {
                            float fM9478b;
                            if ((i14 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1190489496, i14, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:162)");
                            }
                            if (z115) {
                                composer2.mo14936q(-187009902);
                                fM9478b = ContentAlpha.f12829a.m9479c(composer2, 6);
                            } else {
                                composer2.mo14936q(-187009162);
                                fM9478b = ContentAlpha.f12829a.m9478b(composer2, 6);
                            }
                            composer2.mo14933n();
                            ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b));
                            final Function3 function4 = function3;
                            final RowScope rowScope = rowScopeInstance110;
                            CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1705995688, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9782b(Composer composer3, int i15) {
                                    if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1705995688, i15, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:164)");
                                    }
                                    function4.invoke(rowScope, composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9782b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9781b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 48);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z115;
                    mutableInteractionSource4 = mutableInteractionSource3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                    } else {
                        paddingValuesM9765a = paddingValues2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(87134531, i5, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:140)");
                    }
                    final boolean z116 = z4;
                    paddingValues3 = paddingValuesM9765a;
                    Modifier modifierM5390h111 = PaddingKt.m5390h(SizeKt.m5478x(SizeKt.m5462h(ClickableKt.m3945a(modifier3, mutableInteractionSource3, RippleKt.m9987f(true, 0.0f, 0L, composerMo14944y, 6, 6), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0), 0.0f, 1, null), f13409e, f13411g, f13410f, 0.0f, 8, null), paddingValues3);
                    MeasurePolicy measurePolicyM5432b111 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d111 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e111 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5390h111);
                    ComposeUiNode.Companion companion111 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion111.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5432b111, companion111.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d111, companion111.m19973e());
                    function2M19970b = companion111.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e111, companion111.m19972d());
                    final RowScope rowScopeInstance111 = RowScopeInstance.f7721a;
                    TextKt.m10465a(MaterialTheme.f13391a.m9758c(composerMo14944y, 6).getSubtitle1(), ComposableLambdaKt.m16516e(1190489496, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9781b(Composer composer2, int i14) {
                            float fM9478b;
                            if ((i14 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1190489496, i14, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:162)");
                            }
                            if (z116) {
                                composer2.mo14936q(-187009902);
                                fM9478b = ContentAlpha.f12829a.m9479c(composer2, 6);
                            } else {
                                composer2.mo14936q(-187009162);
                                fM9478b = ContentAlpha.f12829a.m9478b(composer2, 6);
                            }
                            composer2.mo14933n();
                            ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b));
                            final Function3 function4 = function3;
                            final RowScope rowScope = rowScopeInstance111;
                            CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1705995688, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9782b(Composer composer3, int i15) {
                                    if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1705995688, i15, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:164)");
                                    }
                                    function4.invoke(rowScope, composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9782b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9781b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 48);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z116;
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier14 = modifier3;
                    final PaddingValues paddingValues14 = paddingValues3;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9783b(Composer composer2, int i14) {
                            MenuKt.m9769d(function0, modifier14, z5, paddingValues14, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9783b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            mutableInteractionSource2 = mutableInteractionSource;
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
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i8 != 0) {
                    paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                } else {
                    paddingValuesM9765a = paddingValues2;
                }
                if (i10 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(87134531, i5, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:140)");
                }
                final boolean z117 = z4;
                paddingValues3 = paddingValuesM9765a;
                Modifier modifierM5390h112 = PaddingKt.m5390h(SizeKt.m5478x(SizeKt.m5462h(ClickableKt.m3945a(modifier3, mutableInteractionSource3, RippleKt.m9987f(true, 0.0f, 0L, composerMo14944y, 6, 6), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0), 0.0f, 1, null), f13409e, f13411g, f13410f, 0.0f, 8, null), paddingValues3);
                MeasurePolicy measurePolicyM5432b112 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d112 = composerMo14944y.mo14923d();
                Modifier modifierM16934e112 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5390h112);
                ComposeUiNode.Companion companion112 = ComposeUiNode.INSTANCE;
                function0M19969a = companion112.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5432b112, companion112.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d112, companion112.m19973e());
                function2M19970b = companion112.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e112, companion112.m19972d());
                final RowScope rowScopeInstance112 = RowScopeInstance.f7721a;
                TextKt.m10465a(MaterialTheme.f13391a.m9758c(composerMo14944y, 6).getSubtitle1(), ComposableLambdaKt.m16516e(1190489496, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9781b(Composer composer2, int i14) {
                        float fM9478b;
                        if ((i14 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1190489496, i14, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:162)");
                        }
                        if (z117) {
                            composer2.mo14936q(-187009902);
                            fM9478b = ContentAlpha.f12829a.m9479c(composer2, 6);
                        } else {
                            composer2.mo14936q(-187009162);
                            fM9478b = ContentAlpha.f12829a.m9478b(composer2, 6);
                        }
                        composer2.mo14933n();
                        ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b));
                        final Function3 function4 = function3;
                        final RowScope rowScope = rowScopeInstance112;
                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1705995688, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9782b(Composer composer3, int i15) {
                                if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1705995688, i15, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:164)");
                                }
                                function4.invoke(rowScope, composer3, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9782b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9781b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 48);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z5 = z117;
                mutableInteractionSource4 = mutableInteractionSource3;
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i8 != 0) {
                    paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                } else {
                    paddingValuesM9765a = paddingValues2;
                }
                if (i10 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(87134531, i5, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:140)");
                }
                final boolean z118 = z4;
                paddingValues3 = paddingValuesM9765a;
                Modifier modifierM5390h113 = PaddingKt.m5390h(SizeKt.m5478x(SizeKt.m5462h(ClickableKt.m3945a(modifier3, mutableInteractionSource3, RippleKt.m9987f(true, 0.0f, 0L, composerMo14944y, 6, 6), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0), 0.0f, 1, null), f13409e, f13411g, f13410f, 0.0f, 8, null), paddingValues3);
                MeasurePolicy measurePolicyM5432b113 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d113 = composerMo14944y.mo14923d();
                Modifier modifierM16934e113 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5390h113);
                ComposeUiNode.Companion companion113 = ComposeUiNode.INSTANCE;
                function0M19969a = companion113.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5432b113, companion113.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d113, companion113.m19973e());
                function2M19970b = companion113.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e113, companion113.m19972d());
                final RowScope rowScopeInstance113 = RowScopeInstance.f7721a;
                TextKt.m10465a(MaterialTheme.f13391a.m9758c(composerMo14944y, 6).getSubtitle1(), ComposableLambdaKt.m16516e(1190489496, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9781b(Composer composer2, int i14) {
                        float fM9478b;
                        if ((i14 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1190489496, i14, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:162)");
                        }
                        if (z118) {
                            composer2.mo14936q(-187009902);
                            fM9478b = ContentAlpha.f12829a.m9479c(composer2, 6);
                        } else {
                            composer2.mo14936q(-187009162);
                            fM9478b = ContentAlpha.f12829a.m9478b(composer2, 6);
                        }
                        composer2.mo14933n();
                        ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b));
                        final Function3 function4 = function3;
                        final RowScope rowScope = rowScopeInstance113;
                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1705995688, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9782b(Composer composer3, int i15) {
                                if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1705995688, i15, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:164)");
                                }
                                function4.invoke(rowScope, composer3, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9782b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9781b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 48);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z5 = z118;
                mutableInteractionSource4 = mutableInteractionSource3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier15 = modifier3;
                final PaddingValues paddingValues15 = paddingValues3;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9783b(Composer composer2, int i14) {
                        MenuKt.m9769d(function0, modifier15, z5, paddingValues15, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9783b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        z3 = z2;
        i8 = i4 & 8;
        if (i8 != 0) {
            if ((i3 & 3072) == 0) {
                paddingValues2 = paddingValues;
                if (composerMo14944y.mo14935p(paddingValues2)) {
                    i9 = C13781a.f101803n;
                } else {
                    i9 = 1024;
                }
                i5 |= i9;
            }
            i10 = i4 & 16;
            if (i10 != 0) {
                if ((i3 & 24576) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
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
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                    } else {
                        paddingValuesM9765a = paddingValues2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(87134531, i5, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:140)");
                    }
                    final boolean z119 = z4;
                    paddingValues3 = paddingValuesM9765a;
                    Modifier modifierM5390h114 = PaddingKt.m5390h(SizeKt.m5478x(SizeKt.m5462h(ClickableKt.m3945a(modifier3, mutableInteractionSource3, RippleKt.m9987f(true, 0.0f, 0L, composerMo14944y, 6, 6), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0), 0.0f, 1, null), f13409e, f13411g, f13410f, 0.0f, 8, null), paddingValues3);
                    MeasurePolicy measurePolicyM5432b114 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d114 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e114 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5390h114);
                    ComposeUiNode.Companion companion114 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion114.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5432b114, companion114.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d114, companion114.m19973e());
                    function2M19970b = companion114.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e114, companion114.m19972d());
                    final RowScope rowScopeInstance114 = RowScopeInstance.f7721a;
                    TextKt.m10465a(MaterialTheme.f13391a.m9758c(composerMo14944y, 6).getSubtitle1(), ComposableLambdaKt.m16516e(1190489496, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9781b(Composer composer2, int i14) {
                            float fM9478b;
                            if ((i14 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1190489496, i14, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:162)");
                            }
                            if (z119) {
                                composer2.mo14936q(-187009902);
                                fM9478b = ContentAlpha.f12829a.m9479c(composer2, 6);
                            } else {
                                composer2.mo14936q(-187009162);
                                fM9478b = ContentAlpha.f12829a.m9478b(composer2, 6);
                            }
                            composer2.mo14933n();
                            ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b));
                            final Function3 function4 = function3;
                            final RowScope rowScope = rowScopeInstance114;
                            CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1705995688, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9782b(Composer composer3, int i15) {
                                    if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1705995688, i15, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:164)");
                                    }
                                    function4.invoke(rowScope, composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9782b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9781b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 48);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z119;
                    mutableInteractionSource4 = mutableInteractionSource3;
                } else {
                    if (i13 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i8 != 0) {
                        paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                    } else {
                        paddingValuesM9765a = paddingValues2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(87134531, i5, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:140)");
                    }
                    final boolean z1110 = z4;
                    paddingValues3 = paddingValuesM9765a;
                    Modifier modifierM5390h115 = PaddingKt.m5390h(SizeKt.m5478x(SizeKt.m5462h(ClickableKt.m3945a(modifier3, mutableInteractionSource3, RippleKt.m9987f(true, 0.0f, 0L, composerMo14944y, 6, 6), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0), 0.0f, 1, null), f13409e, f13411g, f13410f, 0.0f, 8, null), paddingValues3);
                    MeasurePolicy measurePolicyM5432b115 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d115 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e115 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5390h115);
                    ComposeUiNode.Companion companion115 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion115.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5432b115, companion115.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d115, companion115.m19973e());
                    function2M19970b = companion115.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e115, companion115.m19972d());
                    final RowScope rowScopeInstance115 = RowScopeInstance.f7721a;
                    TextKt.m10465a(MaterialTheme.f13391a.m9758c(composerMo14944y, 6).getSubtitle1(), ComposableLambdaKt.m16516e(1190489496, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9781b(Composer composer2, int i14) {
                            float fM9478b;
                            if ((i14 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1190489496, i14, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:162)");
                            }
                            if (z1110) {
                                composer2.mo14936q(-187009902);
                                fM9478b = ContentAlpha.f12829a.m9479c(composer2, 6);
                            } else {
                                composer2.mo14936q(-187009162);
                                fM9478b = ContentAlpha.f12829a.m9478b(composer2, 6);
                            }
                            composer2.mo14933n();
                            ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b));
                            final Function3 function4 = function3;
                            final RowScope rowScope = rowScopeInstance115;
                            CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1705995688, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9782b(Composer composer3, int i15) {
                                    if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1705995688, i15, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:164)");
                                    }
                                    function4.invoke(rowScope, composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9782b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9781b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 48);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z1110;
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier16 = modifier3;
                    final PaddingValues paddingValues16 = paddingValues3;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9783b(Composer composer2, int i14) {
                            MenuKt.m9769d(function0, modifier16, z5, paddingValues16, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9783b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            mutableInteractionSource2 = mutableInteractionSource;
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
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i8 != 0) {
                    paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                } else {
                    paddingValuesM9765a = paddingValues2;
                }
                if (i10 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(87134531, i5, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:140)");
                }
                final boolean z1111 = z4;
                paddingValues3 = paddingValuesM9765a;
                Modifier modifierM5390h116 = PaddingKt.m5390h(SizeKt.m5478x(SizeKt.m5462h(ClickableKt.m3945a(modifier3, mutableInteractionSource3, RippleKt.m9987f(true, 0.0f, 0L, composerMo14944y, 6, 6), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0), 0.0f, 1, null), f13409e, f13411g, f13410f, 0.0f, 8, null), paddingValues3);
                MeasurePolicy measurePolicyM5432b116 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d116 = composerMo14944y.mo14923d();
                Modifier modifierM16934e116 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5390h116);
                ComposeUiNode.Companion companion116 = ComposeUiNode.INSTANCE;
                function0M19969a = companion116.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5432b116, companion116.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d116, companion116.m19973e());
                function2M19970b = companion116.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e116, companion116.m19972d());
                final RowScope rowScopeInstance116 = RowScopeInstance.f7721a;
                TextKt.m10465a(MaterialTheme.f13391a.m9758c(composerMo14944y, 6).getSubtitle1(), ComposableLambdaKt.m16516e(1190489496, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9781b(Composer composer2, int i14) {
                        float fM9478b;
                        if ((i14 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1190489496, i14, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:162)");
                        }
                        if (z1111) {
                            composer2.mo14936q(-187009902);
                            fM9478b = ContentAlpha.f12829a.m9479c(composer2, 6);
                        } else {
                            composer2.mo14936q(-187009162);
                            fM9478b = ContentAlpha.f12829a.m9478b(composer2, 6);
                        }
                        composer2.mo14933n();
                        ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b));
                        final Function3 function4 = function3;
                        final RowScope rowScope = rowScopeInstance116;
                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1705995688, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9782b(Composer composer3, int i15) {
                                if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1705995688, i15, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:164)");
                                }
                                function4.invoke(rowScope, composer3, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9782b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9781b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 48);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z5 = z1111;
                mutableInteractionSource4 = mutableInteractionSource3;
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i8 != 0) {
                    paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                } else {
                    paddingValuesM9765a = paddingValues2;
                }
                if (i10 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(87134531, i5, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:140)");
                }
                final boolean z1112 = z4;
                paddingValues3 = paddingValuesM9765a;
                Modifier modifierM5390h117 = PaddingKt.m5390h(SizeKt.m5478x(SizeKt.m5462h(ClickableKt.m3945a(modifier3, mutableInteractionSource3, RippleKt.m9987f(true, 0.0f, 0L, composerMo14944y, 6, 6), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0), 0.0f, 1, null), f13409e, f13411g, f13410f, 0.0f, 8, null), paddingValues3);
                MeasurePolicy measurePolicyM5432b117 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d117 = composerMo14944y.mo14923d();
                Modifier modifierM16934e117 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5390h117);
                ComposeUiNode.Companion companion117 = ComposeUiNode.INSTANCE;
                function0M19969a = companion117.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5432b117, companion117.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d117, companion117.m19973e());
                function2M19970b = companion117.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e117, companion117.m19972d());
                final RowScope rowScopeInstance117 = RowScopeInstance.f7721a;
                TextKt.m10465a(MaterialTheme.f13391a.m9758c(composerMo14944y, 6).getSubtitle1(), ComposableLambdaKt.m16516e(1190489496, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9781b(Composer composer2, int i14) {
                        float fM9478b;
                        if ((i14 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1190489496, i14, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:162)");
                        }
                        if (z1112) {
                            composer2.mo14936q(-187009902);
                            fM9478b = ContentAlpha.f12829a.m9479c(composer2, 6);
                        } else {
                            composer2.mo14936q(-187009162);
                            fM9478b = ContentAlpha.f12829a.m9478b(composer2, 6);
                        }
                        composer2.mo14933n();
                        ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b));
                        final Function3 function4 = function3;
                        final RowScope rowScope = rowScopeInstance117;
                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1705995688, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9782b(Composer composer3, int i15) {
                                if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1705995688, i15, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:164)");
                                }
                                function4.invoke(rowScope, composer3, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9782b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9781b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 48);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z5 = z1112;
                mutableInteractionSource4 = mutableInteractionSource3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier17 = modifier3;
                final PaddingValues paddingValues17 = paddingValues3;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9783b(Composer composer2, int i14) {
                        MenuKt.m9769d(function0, modifier17, z5, paddingValues17, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9783b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        paddingValues2 = paddingValues;
        i10 = i4 & 16;
        if (i10 != 0) {
            if ((i3 & 24576) == 0) {
                mutableInteractionSource2 = mutableInteractionSource;
                if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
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
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i8 != 0) {
                    paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                } else {
                    paddingValuesM9765a = paddingValues2;
                }
                if (i10 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(87134531, i5, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:140)");
                }
                final boolean z1113 = z4;
                paddingValues3 = paddingValuesM9765a;
                Modifier modifierM5390h118 = PaddingKt.m5390h(SizeKt.m5478x(SizeKt.m5462h(ClickableKt.m3945a(modifier3, mutableInteractionSource3, RippleKt.m9987f(true, 0.0f, 0L, composerMo14944y, 6, 6), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0), 0.0f, 1, null), f13409e, f13411g, f13410f, 0.0f, 8, null), paddingValues3);
                MeasurePolicy measurePolicyM5432b118 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d118 = composerMo14944y.mo14923d();
                Modifier modifierM16934e118 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5390h118);
                ComposeUiNode.Companion companion118 = ComposeUiNode.INSTANCE;
                function0M19969a = companion118.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5432b118, companion118.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d118, companion118.m19973e());
                function2M19970b = companion118.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e118, companion118.m19972d());
                final RowScope rowScopeInstance118 = RowScopeInstance.f7721a;
                TextKt.m10465a(MaterialTheme.f13391a.m9758c(composerMo14944y, 6).getSubtitle1(), ComposableLambdaKt.m16516e(1190489496, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9781b(Composer composer2, int i14) {
                        float fM9478b;
                        if ((i14 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1190489496, i14, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:162)");
                        }
                        if (z1113) {
                            composer2.mo14936q(-187009902);
                            fM9478b = ContentAlpha.f12829a.m9479c(composer2, 6);
                        } else {
                            composer2.mo14936q(-187009162);
                            fM9478b = ContentAlpha.f12829a.m9478b(composer2, 6);
                        }
                        composer2.mo14933n();
                        ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b));
                        final Function3 function4 = function3;
                        final RowScope rowScope = rowScopeInstance118;
                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1705995688, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9782b(Composer composer3, int i15) {
                                if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1705995688, i15, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:164)");
                                }
                                function4.invoke(rowScope, composer3, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9782b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9781b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 48);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z5 = z1113;
                mutableInteractionSource4 = mutableInteractionSource3;
            } else {
                if (i13 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i8 != 0) {
                    paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
                } else {
                    paddingValuesM9765a = paddingValues2;
                }
                if (i10 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(87134531, i5, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:140)");
                }
                final boolean z1114 = z4;
                paddingValues3 = paddingValuesM9765a;
                Modifier modifierM5390h119 = PaddingKt.m5390h(SizeKt.m5478x(SizeKt.m5462h(ClickableKt.m3945a(modifier3, mutableInteractionSource3, RippleKt.m9987f(true, 0.0f, 0L, composerMo14944y, 6, 6), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0), 0.0f, 1, null), f13409e, f13411g, f13410f, 0.0f, 8, null), paddingValues3);
                MeasurePolicy measurePolicyM5432b119 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d119 = composerMo14944y.mo14923d();
                Modifier modifierM16934e119 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5390h119);
                ComposeUiNode.Companion companion119 = ComposeUiNode.INSTANCE;
                function0M19969a = companion119.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5432b119, companion119.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d119, companion119.m19973e());
                function2M19970b = companion119.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e119, companion119.m19972d());
                final RowScope rowScopeInstance119 = RowScopeInstance.f7721a;
                TextKt.m10465a(MaterialTheme.f13391a.m9758c(composerMo14944y, 6).getSubtitle1(), ComposableLambdaKt.m16516e(1190489496, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9781b(Composer composer2, int i14) {
                        float fM9478b;
                        if ((i14 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1190489496, i14, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:162)");
                        }
                        if (z1114) {
                            composer2.mo14936q(-187009902);
                            fM9478b = ContentAlpha.f12829a.m9479c(composer2, 6);
                        } else {
                            composer2.mo14936q(-187009162);
                            fM9478b = ContentAlpha.f12829a.m9478b(composer2, 6);
                        }
                        composer2.mo14933n();
                        ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b));
                        final Function3 function4 = function3;
                        final RowScope rowScope = rowScopeInstance119;
                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1705995688, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9782b(Composer composer3, int i15) {
                                if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1705995688, i15, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:164)");
                                }
                                function4.invoke(rowScope, composer3, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9782b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9781b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 48);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z5 = z1114;
                mutableInteractionSource4 = mutableInteractionSource3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier18 = modifier3;
                final PaddingValues paddingValues18 = paddingValues3;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9783b(Composer composer2, int i14) {
                        MenuKt.m9769d(function0, modifier18, z5, paddingValues18, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9783b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        mutableInteractionSource2 = mutableInteractionSource;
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
                z4 = true;
            } else {
                z4 = z3;
            }
            if (i8 != 0) {
                paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
            } else {
                paddingValuesM9765a = paddingValues2;
            }
            if (i10 != 0) {
                mutableInteractionSource3 = null;
            } else {
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(87134531, i5, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:140)");
            }
            final boolean z1115 = z4;
            paddingValues3 = paddingValuesM9765a;
            Modifier modifierM5390h1110 = PaddingKt.m5390h(SizeKt.m5478x(SizeKt.m5462h(ClickableKt.m3945a(modifier3, mutableInteractionSource3, RippleKt.m9987f(true, 0.0f, 0L, composerMo14944y, 6, 6), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0), 0.0f, 1, null), f13409e, f13411g, f13410f, 0.0f, 8, null), paddingValues3);
            MeasurePolicy measurePolicyM5432b1110 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d1110 = composerMo14944y.mo14923d();
            Modifier modifierM16934e1110 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5390h1110);
            ComposeUiNode.Companion companion1110 = ComposeUiNode.INSTANCE;
            function0M19969a = companion1110.m19969a();
            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.mo14943x()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5432b1110, companion1110.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d1110, companion1110.m19973e());
            function2M19970b = companion1110.m19970b();
            if (composerM15873a.mo14943x()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e1110, companion1110.m19972d());
            final RowScope rowScopeInstance1110 = RowScopeInstance.f7721a;
            TextKt.m10465a(MaterialTheme.f13391a.m9758c(composerMo14944y, 6).getSubtitle1(), ComposableLambdaKt.m16516e(1190489496, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9781b(Composer composer2, int i14) {
                    float fM9478b;
                    if ((i14 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1190489496, i14, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:162)");
                    }
                    if (z1115) {
                        composer2.mo14936q(-187009902);
                        fM9478b = ContentAlpha.f12829a.m9479c(composer2, 6);
                    } else {
                        composer2.mo14936q(-187009162);
                        fM9478b = ContentAlpha.f12829a.m9478b(composer2, 6);
                    }
                    composer2.mo14933n();
                    ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b));
                    final Function3 function4 = function3;
                    final RowScope rowScope = rowScopeInstance1110;
                    CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1705995688, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9782b(Composer composer3, int i15) {
                            if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1705995688, i15, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:164)");
                            }
                            function4.invoke(rowScope, composer3, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9782b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9781b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, 48);
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z5 = z1115;
            mutableInteractionSource4 = mutableInteractionSource3;
        } else {
            if (i13 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                z4 = true;
            } else {
                z4 = z3;
            }
            if (i8 != 0) {
                paddingValuesM9765a = MenuDefaults.f13403a.m9765a();
            } else {
                paddingValuesM9765a = paddingValues2;
            }
            if (i10 != 0) {
                mutableInteractionSource3 = null;
            } else {
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(87134531, i5, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:140)");
            }
            final boolean z1116 = z4;
            paddingValues3 = paddingValuesM9765a;
            Modifier modifierM5390h1111 = PaddingKt.m5390h(SizeKt.m5478x(SizeKt.m5462h(ClickableKt.m3945a(modifier3, mutableInteractionSource3, RippleKt.m9987f(true, 0.0f, 0L, composerMo14944y, 6, 6), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0), 0.0f, 1, null), f13409e, f13411g, f13410f, 0.0f, 8, null), paddingValues3);
            MeasurePolicy measurePolicyM5432b1111 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d1111 = composerMo14944y.mo14923d();
            Modifier modifierM16934e1111 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5390h1111);
            ComposeUiNode.Companion companion1111 = ComposeUiNode.INSTANCE;
            function0M19969a = companion1111.m19969a();
            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.mo14943x()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5432b1111, companion1111.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d1111, companion1111.m19973e());
            function2M19970b = companion1111.m19970b();
            if (composerM15873a.mo14943x()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e1111, companion1111.m19972d());
            final RowScope rowScopeInstance1111 = RowScopeInstance.f7721a;
            TextKt.m10465a(MaterialTheme.f13391a.m9758c(composerMo14944y, 6).getSubtitle1(), ComposableLambdaKt.m16516e(1190489496, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9781b(Composer composer2, int i14) {
                    float fM9478b;
                    if ((i14 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1190489496, i14, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:162)");
                    }
                    if (z1116) {
                        composer2.mo14936q(-187009902);
                        fM9478b = ContentAlpha.f12829a.m9479c(composer2, 6);
                    } else {
                        composer2.mo14936q(-187009162);
                        fM9478b = ContentAlpha.f12829a.m9478b(composer2, 6);
                    }
                    composer2.mo14933n();
                    ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(fM9478b));
                    final Function3 function4 = function3;
                    final RowScope rowScope = rowScopeInstance1111;
                    CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1705995688, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$1$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9782b(Composer composer3, int i15) {
                            if ((i15 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1705995688, i15, -1, "androidx.compose.material.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:164)");
                            }
                            function4.invoke(rowScope, composer3, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9782b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9781b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, 48);
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z5 = z1116;
            mutableInteractionSource4 = mutableInteractionSource3;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier19 = modifier3;
            final PaddingValues paddingValues19 = paddingValues3;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.MenuKt$DropdownMenuItemContent$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9783b(Composer composer2, int i14) {
                    MenuKt.m9769d(function0, modifier19, z5, paddingValues19, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9783b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0054  */
    /* JADX WARN: Code duplicated, block: B:4:0x000d  */
    /* JADX INFO: renamed from: h */
    public static final long m9773h(IntRect intRect, IntRect intRect2) {
        float fMax;
        float fMax2 = 1.0f;
        if (intRect2.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String() >= intRect.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String()) {
            fMax = 0.0f;
        } else if (intRect2.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String() <= intRect.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String()) {
            fMax = 1.0f;
        } else if (intRect2.m23625l() == 0) {
            fMax = 0.0f;
        } else {
            fMax = (((Math.max(intRect.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String(), intRect2.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String()) + Math.min(intRect.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String(), intRect2.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String())) / 2) - intRect2.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String()) / intRect2.m23625l();
        }
        if (intRect2.getTop() >= intRect.getBottom()) {
            fMax2 = 0.0f;
        } else if (intRect2.getBottom() > intRect.getTop()) {
            if (intRect2.m23619f() == 0) {
                fMax2 = 0.0f;
            } else {
                fMax2 = (((Math.max(intRect.getTop(), intRect2.getTop()) + Math.min(intRect.getBottom(), intRect2.getBottom())) / 2) - intRect2.getTop()) / intRect2.m23619f();
            }
        }
        return TransformOriginKt.m18219a(fMax, fMax2);
    }

    /* JADX INFO: renamed from: i */
    public static final float m9774i() {
        return f13408d;
    }

    /* JADX INFO: renamed from: j */
    public static final float m9775j() {
        return f13406b;
    }
}
