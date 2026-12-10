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
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.AbstractC0724e;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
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
import androidx.compose.material3.tokens.ListTokens;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.p005ui.graphics.GraphicsLayerScope;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.graphics.TransformOrigin;
import androidx.compose.p005ui.graphics.TransformOriginKt;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.platform.InspectionModeKt;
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
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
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
@Metadata(m150670d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a\u0086\u0001\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u001c\u0010\u0018\u001a\u0018\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013¢\u0006\u0002\b\u0016¢\u0006\u0002\b\u0017H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0084\u0001\u0010'\u001a\u00020\u00152\u0011\u0010\u001c\u001a\r\u0012\u0004\u0012\u00020\u00150\u001b¢\u0006\u0002\b\u00162\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00150\u001b2\u0006\u0010\u0001\u001a\u00020\u00002\u0013\u0010\u001e\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001b¢\u0006\u0002\b\u00162\u0013\u0010\u001f\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001b¢\u0006\u0002\b\u00162\u0006\u0010 \u001a\u00020\u00032\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\b\u0010&\u001a\u0004\u0018\u00010%H\u0001¢\u0006\u0004\b'\u0010(\u001a\u001f\u0010,\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)H\u0000¢\u0006\u0004\b,\u0010-\"\u001a\u00101\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010.\u001a\u0004\b/\u00100\"\u0014\u00103\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010.\"\u0014\u00105\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010.\"\u001a\u00107\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010.\u001a\u0004\b6\u00100\"\u0014\u00109\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010.\"\u0014\u0010;\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010.\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006?²\u0006\f\u0010=\u001a\u00020<8\nX\u008a\u0084\u0002²\u0006\f\u0010>\u001a\u00020<8\nX\u008a\u0084\u0002"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/animation/core/MutableTransitionState;", "", "expandedState", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/ui/graphics/TransformOrigin;", "transformOriginState", "Landroidx/compose/foundation/ScrollState;", "scrollState", "Landroidx/compose/ui/graphics/Shape;", "shape", "Landroidx/compose/ui/graphics/Color;", "containerColor", "Landroidx/compose/ui/unit/Dp;", "tonalElevation", "shadowElevation", "Landroidx/compose/foundation/BorderStroke;", "border", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "content", "a", "(Landroidx/compose/ui/Modifier;Landroidx/compose/animation/core/MutableTransitionState;Landroidx/compose/runtime/MutableState;Landroidx/compose/foundation/ScrollState;Landroidx/compose/ui/graphics/Shape;JFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "Lkotlin/Function0;", "text", "onClick", "leadingIcon", "trailingIcon", "enabled", "Landroidx/compose/material3/MenuItemColors;", "colors", "Landroidx/compose/foundation/layout/PaddingValues;", "contentPadding", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/MenuItemColors;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/unit/IntRect;", "anchorBounds", "menuBounds", "h", "(Landroidx/compose/ui/unit/IntRect;Landroidx/compose/ui/unit/IntRect;)J", "F", "j", "()F", "MenuVerticalMargin", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "MenuListItemContainerHeight", "c", "DropdownMenuItemHorizontalPadding", "i", "DropdownMenuVerticalPadding", "e", "DropdownMenuItemDefaultMinWidth", "f", "DropdownMenuItemDefaultMaxWidth", "", "scale", "alpha", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MenuKt {

    /* JADX INFO: renamed from: a */
    private static final float f18446a;

    /* JADX INFO: renamed from: b */
    private static final float f18447b;

    /* JADX INFO: renamed from: c */
    private static final float f18448c = C1840Dp.m23553h(12);

    /* JADX INFO: renamed from: d */
    private static final float f18449d = C1840Dp.m23553h(8);

    /* JADX INFO: renamed from: e */
    private static final float f18450e = C1840Dp.m23553h(InterfaceC13347c3.d.b.INSTANCE_DESTROYED);

    /* JADX INFO: renamed from: f */
    private static final float f18451f = C1840Dp.m23553h(280);

    static {
        float f3 = 48;
        f18446a = C1840Dp.m23553h(f3);
        f18447b = C1840Dp.m23553h(f3);
    }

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
    public static final void m12042a(final Modifier modifier, final MutableTransitionState mutableTransitionState, final MutableState mutableState, final ScrollState scrollState, final Shape shape, final long j3, final float f3, final float f4, final BorderStroke borderStroke, final Function3 function3, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(-151448888);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= (i3 & 64) == 0 ? composerMo14944y.mo14935p(mutableTransitionState) : composerMo14944y.mo14911N(mutableTransitionState) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14935p(mutableState) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerMo14944y.mo14935p(scrollState) ? C13781a.f101803n : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerMo14944y.mo14935p(shape) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i3) == 0) {
            i4 |= composerMo14944y.mo14941v(j3) ? 131072 : 65536;
        }
        if ((1572864 & i3) == 0) {
            i4 |= composerMo14944y.mo14939t(f3) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i4 |= composerMo14944y.mo14939t(f4) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i4 |= composerMo14944y.mo14935p(borderStroke) ? 67108864 : 33554432;
        }
        if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
            i4 |= composerMo14944y.mo14911N(function3) ? DriveFile.MODE_WRITE_ONLY : DriveFile.MODE_READ_ONLY;
        }
        if ((i4 & 306783379) == 306783378 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-151448888, i4, -1, "androidx.compose.material3.DropdownMenuContent (Menu.kt:374)");
            }
            Transition transitionM3664g = TransitionKt.m3664g(mutableTransitionState, "DropDownMenu", composerMo14944y, MutableTransitionState.f5030d | 48 | ((i4 >> 3) & 14), 0);
            MenuKt$DropdownMenuContent$scale$2 menuKt$DropdownMenuContent$scale$2 = new Function3<Transition.Segment<Boolean>, Composer, Integer, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.material3.MenuKt$DropdownMenuContent$scale$2
                /* JADX INFO: renamed from: b */
                public final FiniteAnimationSpec m12056b(Transition.Segment segment, Composer composer2, int i5) {
                    composer2.mo14936q(1033023423);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1033023423, i5, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:381)");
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
                    return m12056b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            };
            FloatCompanionObject floatCompanionObject = FloatCompanionObject.f175956a;
            TwoWayConverter twoWayConverterM3696i = VectorConvertersKt.m3696i(floatCompanionObject);
            boolean zBooleanValue = ((Boolean) transitionM3664g.m3604i()).booleanValue();
            composerMo14944y.mo14936q(2139028452);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(2139028452, 0, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:390)");
            }
            float f5 = zBooleanValue ? 1.0f : 0.8f;
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            Float fValueOf = Float.valueOf(f5);
            boolean zBooleanValue2 = ((Boolean) transitionM3664g.m3612q()).booleanValue();
            composerMo14944y.mo14936q(2139028452);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(2139028452, 0, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:390)");
            }
            float f6 = zBooleanValue2 ? 1.0f : 0.8f;
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            final State stateM3661d = TransitionKt.m3661d(transitionM3664g, fValueOf, Float.valueOf(f6), (FiniteAnimationSpec) menuKt$DropdownMenuContent$scale$2.invoke(transitionM3664g.m3610o(), composerMo14944y, 0), twoWayConverterM3696i, "FloatAnimation", composerMo14944y, 0);
            MenuKt$DropdownMenuContent$alpha$2 menuKt$DropdownMenuContent$alpha$2 = new Function3<Transition.Segment<Boolean>, Composer, Integer, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.material3.MenuKt$DropdownMenuContent$alpha$2
                /* JADX INFO: renamed from: b */
                public final FiniteAnimationSpec m12055b(Transition.Segment segment, Composer composer2, int i5) {
                    composer2.mo14936q(-1355418157);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1355418157, i5, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:396)");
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
                    return m12055b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            };
            TwoWayConverter twoWayConverterM3696i2 = VectorConvertersKt.m3696i(floatCompanionObject);
            boolean zBooleanValue3 = ((Boolean) transitionM3664g.m3604i()).booleanValue();
            composerMo14944y.mo14936q(-249413128);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-249413128, 0, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:405)");
            }
            float f7 = zBooleanValue3 ? 1.0f : 0.0f;
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            Float fValueOf2 = Float.valueOf(f7);
            boolean zBooleanValue4 = ((Boolean) transitionM3664g.m3612q()).booleanValue();
            composerMo14944y.mo14936q(-249413128);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-249413128, 0, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:405)");
            }
            float f8 = zBooleanValue4 ? 1.0f : 0.0f;
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            final State stateM3661d2 = TransitionKt.m3661d(transitionM3664g, fValueOf2, Float.valueOf(f8), (FiniteAnimationSpec) menuKt$DropdownMenuContent$alpha$2.invoke(transitionM3664g.m3610o(), composerMo14944y, 0), twoWayConverterM3696i2, "FloatAnimation", composerMo14944y, 0);
            final boolean zBooleanValue5 = ((Boolean) composerMo14944y.mo14900C(InspectionModeKt.m21303a())).booleanValue();
            Modifier.Companion companion = Modifier.INSTANCE;
            boolean zMo14938s = composerMo14944y.mo14938s(zBooleanValue5) | composerMo14944y.mo14935p(stateM3661d) | ((i4 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32 || ((i4 & 64) != 0 && composerMo14944y.mo14911N(mutableTransitionState))) | composerMo14944y.mo14935p(stateM3661d2) | ((i4 & 896) == 256);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14938s || objMo14909L == Composer.INSTANCE.m14946a()) {
                Function1<GraphicsLayerScope, Unit> function1 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.MenuKt$DropdownMenuContent$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12052b(GraphicsLayerScope graphicsLayerScope) {
                        float fM12043b;
                        float fM12043b2 = 0.8f;
                        float fM12044c = 1.0f;
                        if (zBooleanValue5) {
                            fM12043b = ((Boolean) mutableTransitionState.mo3428b()).booleanValue() ? 1.0f : 0.8f;
                        } else {
                            fM12043b = MenuKt.m12043b(stateM3661d);
                        }
                        graphicsLayerScope.mo17931i(fM12043b);
                        if (!zBooleanValue5) {
                            fM12043b2 = MenuKt.m12043b(stateM3661d);
                        } else if (((Boolean) mutableTransitionState.mo3428b()).booleanValue()) {
                            fM12043b2 = 1.0f;
                        }
                        graphicsLayerScope.mo17933k(fM12043b2);
                        if (!zBooleanValue5) {
                            fM12044c = MenuKt.m12044c(stateM3661d2);
                        } else if (!((Boolean) mutableTransitionState.mo3428b()).booleanValue()) {
                            fM12044c = 0.0f;
                        }
                        graphicsLayerScope.mo17924c(fM12044c);
                        graphicsLayerScope.mo17926d0(((TransformOrigin) mutableState.getValue()).getPackedValue());
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12052b((GraphicsLayerScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(function1);
                objMo14909L = function1;
            }
            int i5 = i4 >> 9;
            int i6 = i4 >> 6;
            SurfaceKt.m12940a(GraphicsLayerModifierKt.m17909a(companion, (Function1) objMo14909L), shape, j3, 0L, f3, f4, borderStroke, ComposableLambdaKt.m16516e(1573559053, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.MenuKt$DropdownMenuContent$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12053b(Composer composer2, int i7) {
                    if ((i7 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1573559053, i7, -1, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:429)");
                    }
                    Modifier modifierM4212f = ScrollKt.m4212f(IntrinsicKt.m5322b(PaddingKt.m5393k(modifier, 0.0f, MenuKt.m12050i(), 1, null), IntrinsicSize.Max), scrollState, false, null, false, 14, null);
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
                    m12053b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i5 & 896) | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 12582912 | (57344 & i6) | (458752 & i6) | (i6 & 3670016), 8);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.MenuKt$DropdownMenuContent$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12054b(Composer composer2, int i7) {
                    MenuKt.m12042a(modifier, mutableTransitionState, mutableState, scrollState, shape, j3, f3, f4, borderStroke, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12054b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final float m12043b(State state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final float m12044c(State state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX INFO: renamed from: d */
    public static final void m12045d(final Function2 function2, final Function0 function0, final Modifier modifier, final Function2 function3, final Function2 function4, final boolean z2, final MenuItemColors menuItemColors, final PaddingValues paddingValues, final MutableInteractionSource mutableInteractionSource, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(-1564716777);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14911N(function2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14911N(function0) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14935p(modifier) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerMo14944y.mo14911N(function3) ? C13781a.f101803n : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerMo14944y.mo14911N(function4) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i3) == 0) {
            i4 |= composerMo14944y.mo14938s(z2) ? 131072 : 65536;
        }
        if ((1572864 & i3) == 0) {
            i4 |= composerMo14944y.mo14935p(menuItemColors) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((12582912 & i3) == 0) {
            i4 |= composerMo14944y.mo14935p(paddingValues) ? 8388608 : 4194304;
        }
        if ((100663296 & i3) == 0) {
            i4 |= composerMo14944y.mo14935p(mutableInteractionSource) ? 67108864 : 33554432;
        }
        if ((38347923 & i4) == 38347922 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1564716777, i4, -1, "androidx.compose.material3.DropdownMenuItemContent (Menu.kt:451)");
            }
            Modifier modifierM5390h = PaddingKt.m5390h(SizeKt.m5478x(SizeKt.m5462h(ClickableKt.m3945a(modifier, mutableInteractionSource, RippleKt.m12530d(true, 0.0f, 0L, composerMo14944y, 6, 6), (24 & 4) != 0 ? true : z2, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0), 0.0f, 1, null), f18450e, f18447b, f18451f, 0.0f, 8, null), paddingValues);
            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM5390h);
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion.m19969a();
            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.mo14943x()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            Composer composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
            Function2 function2M19970b = companion.m19970b();
            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
            final RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
            TextKt.m13177a(MaterialTheme.f18408a.m12009c(composerMo14944y, 6).getLabelLarge(), ComposableLambdaKt.m16516e(1065051884, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.MenuKt$DropdownMenuItemContent$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12057b(Composer composer2, int i5) {
                    if ((i5 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1065051884, i5, -1, "androidx.compose.material3.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:473)");
                    }
                    composer2.mo14936q(1264683960);
                    if (function3 != null) {
                        ProvidedValue providedValueM15383d = ContentColorKt.m11360a().m15383d(Color.m17822h(menuItemColors.m12039b(z2)));
                        final Function2 function5 = function3;
                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(2035552199, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.MenuKt$DropdownMenuItemContent$1$1.1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12058b(Composer composer3, int i6) {
                                if ((i6 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2035552199, i6, -1, "androidx.compose.material3.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:477)");
                                }
                                Modifier modifierM5456b = SizeKt.m5456b(Modifier.INSTANCE, ListTokens.f23524a.m14347m(), 0.0f, 2, null);
                                Function2 function6 = function5;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierM5456b);
                                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a2 = companion2.m19969a();
                                if (!(composer3.mo14945z() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer3.mo14928i();
                                if (composer3.mo14943x()) {
                                    composer3.mo14915R(function0M19969a2);
                                } else {
                                    composer3.mo14924e();
                                }
                                Composer composerM15873a2 = Updater.m15873a(composer3);
                                Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion2.m19971c());
                                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion2.m19973e());
                                Function2 function2M19970b2 = companion2.m19970b();
                                if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                }
                                Updater.m15877e(composerM15873a2, modifierM16934e2, companion2.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                function6.invoke(composer3, 0);
                                composer3.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12058b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                    }
                    composer2.mo14933n();
                    ProvidedValue providedValueM15383d2 = ContentColorKt.m11360a().m15383d(Color.m17822h(menuItemColors.m12040c(z2)));
                    final RowScope rowScope = rowScopeInstance;
                    final Function2 function6 = function3;
                    final Function2 function7 = function4;
                    final Function2 function8 = function2;
                    ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-1728894036, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.MenuKt$DropdownMenuItemContent$1$1.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12059b(Composer composer3, int i6) {
                            if ((i6 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1728894036, i6, -1, "androidx.compose.material3.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:483)");
                            }
                            Modifier modifierM5395m = PaddingKt.m5395m(AbstractC0724e.m5683a(rowScope, Modifier.INSTANCE, 1.0f, false, 2, null), function6 != null ? MenuKt.f18448c : C1840Dp.m23553h(0), 0.0f, function7 != null ? MenuKt.f18448c : C1840Dp.m23553h(0), 0.0f, 10, null);
                            Function2 function9 = function8;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                            CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierM5395m);
                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a2 = companion2.m19969a();
                            if (!(composer3.mo14945z() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer3.mo14928i();
                            if (composer3.mo14943x()) {
                                composer3.mo14915R(function0M19969a2);
                            } else {
                                composer3.mo14924e();
                            }
                            Composer composerM15873a2 = Updater.m15873a(composer3);
                            Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion2.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion2.m19973e());
                            Function2 function2M19970b2 = companion2.m19970b();
                            if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e2, companion2.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            function9.invoke(composer3, 0);
                            composer3.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12059b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54);
                    int i6 = ProvidedValue.f24868i;
                    CompositionLocalKt.m15169b(providedValueM15383d2, composableLambdaM16516e, composer2, i6 | 48);
                    if (function4 != null) {
                        ProvidedValue providedValueM15383d3 = ContentColorKt.m11360a().m15383d(Color.m17822h(menuItemColors.m12041d(z2)));
                        final Function2 function9 = function4;
                        CompositionLocalKt.m15169b(providedValueM15383d3, ComposableLambdaKt.m16516e(580312062, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.MenuKt$DropdownMenuItemContent$1$1.3
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12060b(Composer composer3, int i7) {
                                if ((i7 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(580312062, i7, -1, "androidx.compose.material3.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:507)");
                                }
                                Modifier modifierM5456b = SizeKt.m5456b(Modifier.INSTANCE, ListTokens.f23524a.m14355u(), 0.0f, 2, null);
                                Function2 function10 = function9;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierM5456b);
                                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a2 = companion2.m19969a();
                                if (!(composer3.mo14945z() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer3.mo14928i();
                                if (composer3.mo14943x()) {
                                    composer3.mo14915R(function0M19969a2);
                                } else {
                                    composer3.mo14924e();
                                }
                                Composer composerM15873a2 = Updater.m15873a(composer3);
                                Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion2.m19971c());
                                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion2.m19973e());
                                Function2 function2M19970b2 = companion2.m19970b();
                                if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                }
                                Updater.m15877e(composerM15873a2, modifierM16934e2, companion2.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                function10.invoke(composer3, 0);
                                composer3.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12060b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, i6 | 48);
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12057b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, 48);
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.MenuKt$DropdownMenuItemContent$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12061b(Composer composer2, int i5) {
                    MenuKt.m12045d(function2, function0, modifier, function3, function4, z2, menuItemColors, paddingValues, mutableInteractionSource, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12061b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0054  */
    /* JADX WARN: Code duplicated, block: B:4:0x000d  */
    /* JADX INFO: renamed from: h */
    public static final long m12049h(IntRect intRect, IntRect intRect2) {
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
    public static final float m12050i() {
        return f18449d;
    }

    /* JADX INFO: renamed from: j */
    public static final float m12051j() {
        return f18446a;
    }
}
