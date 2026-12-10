package androidx.compose.material;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.selection.ToggleableKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.ShadowKt;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.StrokeCap;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.semantics.Role;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntOffsetKt;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000f\u001aW\u0010\f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001aA\u0010\u0013\u001a\u00020\u0003*\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\t\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a.\u0010\u001a\u001a\u00020\u0003*\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0010H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\"\u001a\u0010 \u001a\u00020\u001c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u001a\u0010#\u001a\u00020\u001c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u001f\"\u001a\u0010&\u001a\u00020\u001c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010\u001d\u001a\u0004\b%\u0010\u001f\"\u0014\u0010(\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u001d\"\u0014\u0010*\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u001d\"\u0014\u0010+\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001d\"\u0014\u0010-\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010\u001d\"\u0014\u0010/\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010\u001d\"\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u0010008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102\"\u0014\u00105\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010\u001d\"\u0014\u00107\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010\u001d\"\u0014\u00109\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010\u001d\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006?²\u0006\u000e\u0010:\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002²\u0006\u001a\u0010;\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010<\u001a\u00020\u00008\nX\u008a\u0084\u0002²\u0006\f\u0010\u0017\u001a\u00020\u00168\nX\u008a\u0084\u0002²\u0006\f\u0010=\u001a\u00020\u00168\nX\u008a\u0084\u0002²\u0006\f\u0010>\u001a\u00020\u00168\nX\u008a\u0084\u0002"}, m150671d2 = {"", "checked", "Lkotlin/Function1;", "", "onCheckedChange", "Landroidx/compose/ui/Modifier;", "modifier", "enabled", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "Landroidx/compose/material/SwitchColors;", "colors", "a", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/material/SwitchColors;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/foundation/layout/BoxScope;", "Lkotlin/Function0;", "", "thumbValue", "Landroidx/compose/foundation/interaction/InteractionSource;", "f", "(Landroidx/compose/foundation/layout/BoxScope;ZZLandroidx/compose/material/SwitchColors;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Landroidx/compose/ui/graphics/Color;", "trackColor", "trackWidth", "strokeWidth", CampaignEx.JSON_KEY_AD_Q, "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFF)V", "Landroidx/compose/ui/unit/Dp;", "F", "s", "()F", "TrackWidth", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "r", "TrackStrokeWidth", "c", "getThumbDiameter", "ThumbDiameter", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "ThumbRippleRadius", "e", "DefaultSwitchPadding", "SwitchWidth", "g", "SwitchHeight", "h", "ThumbPathLength", "Landroidx/compose/animation/core/TweenSpec;", "i", "Landroidx/compose/animation/core/TweenSpec;", "AnimationSpec", "j", "ThumbDefaultElevation", CampaignEx.JSON_KEY_AD_K, "ThumbPressedElevation", "l", "SwitchVelocityThreshold", "forceAnimationCheck", "currentOnCheckedChange", "currentChecked", "thumbColor", "resolvedThumbColor", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SwitchKt {

    /* JADX INFO: renamed from: a */
    private static final float f14717a;

    /* JADX INFO: renamed from: b */
    private static final float f14718b;

    /* JADX INFO: renamed from: c */
    private static final float f14719c;

    /* JADX INFO: renamed from: d */
    private static final float f14720d;

    /* JADX INFO: renamed from: e */
    private static final float f14721e;

    /* JADX INFO: renamed from: f */
    private static final float f14722f;

    /* JADX INFO: renamed from: g */
    private static final float f14723g;

    /* JADX INFO: renamed from: h */
    private static final float f14724h;

    /* JADX INFO: renamed from: i */
    private static final TweenSpec f14725i;

    /* JADX INFO: renamed from: j */
    private static final float f14726j;

    /* JADX INFO: renamed from: k */
    private static final float f14727k;

    /* JADX INFO: renamed from: l */
    private static final float f14728l;

    static {
        float fM23553h = C1840Dp.m23553h(34);
        f14717a = fM23553h;
        f14718b = C1840Dp.m23553h(14);
        float fM23553h2 = C1840Dp.m23553h(20);
        f14719c = fM23553h2;
        f14720d = C1840Dp.m23553h(24);
        f14721e = C1840Dp.m23553h(2);
        f14722f = fM23553h;
        f14723g = fM23553h2;
        f14724h = C1840Dp.m23553h(fM23553h - fM23553h2);
        f14725i = new TweenSpec(100, 0, null, 6, null);
        f14726j = C1840Dp.m23553h(1);
        f14727k = C1840Dp.m23553h(6);
        f14728l = C1840Dp.m23553h(125);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0160  */
    /* JADX WARN: Code duplicated, block: B:103:0x016f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0196  */
    /* JADX WARN: Code duplicated, block: B:109:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:111:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:114:0x0219  */
    /* JADX WARN: Code duplicated, block: B:116:0x021f  */
    /* JADX WARN: Code duplicated, block: B:119:0x0248  */
    /* JADX WARN: Code duplicated, block: B:120:0x024a  */
    /* JADX WARN: Code duplicated, block: B:123:0x0256  */
    /* JADX WARN: Code duplicated, block: B:125:0x025c  */
    /* JADX WARN: Code duplicated, block: B:128:0x0275  */
    /* JADX WARN: Code duplicated, block: B:129:0x0278  */
    /* JADX WARN: Code duplicated, block: B:131:0x027c  */
    /* JADX WARN: Code duplicated, block: B:132:0x029a  */
    /* JADX WARN: Code duplicated, block: B:134:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:135:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:138:0x02b6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:140:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:143:0x0304  */
    /* JADX WARN: Code duplicated, block: B:146:0x0310  */
    /* JADX WARN: Code duplicated, block: B:147:0x0314  */
    /* JADX WARN: Code duplicated, block: B:150:0x0333  */
    /* JADX WARN: Code duplicated, block: B:152:0x0341  */
    /* JADX WARN: Code duplicated, block: B:155:0x036c  */
    /* JADX WARN: Code duplicated, block: B:157:0x0372  */
    /* JADX WARN: Code duplicated, block: B:160:0x039e  */
    /* JADX WARN: Code duplicated, block: B:164:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x005d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0062  */
    /* JADX WARN: Code duplicated, block: B:40:0x0066  */
    /* JADX WARN: Code duplicated, block: B:42:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:47:0x0078  */
    /* JADX WARN: Code duplicated, block: B:49:0x007d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0081  */
    /* JADX WARN: Code duplicated, block: B:53:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0094  */
    /* JADX WARN: Code duplicated, block: B:60:0x0098  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:93:0x0100  */
    /* JADX WARN: Code duplicated, block: B:94:0x0132  */
    /* JADX WARN: Code duplicated, block: B:97:0x0146  */
    /* JADX WARN: Code duplicated, block: B:99:0x014e  */
    /* JADX INFO: renamed from: a */
    public static final void m10275a(final boolean z2, final Function1 function1, Modifier modifier, boolean z3, MutableInteractionSource mutableInteractionSource, SwitchColors switchColors, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        boolean z4;
        int i7;
        int i8;
        MutableInteractionSource mutableInteractionSource2;
        int i9;
        SwitchColors switchColors2;
        Modifier modifier3;
        boolean z5;
        MutableInteractionSource mutableInteractionSource3;
        boolean z6;
        int i10;
        Modifier modifier4;
        MutableInteractionSource mutableInteractionSource4;
        SwitchColors switchColorsM10274a;
        MutableInteractionSource mutableInteractionSource5;
        final float fMo4383D1;
        Object objMo14909L;
        Composer.Companion companion;
        MutableState mutableState;
        final float fMo4383D2;
        boolean zMo14939t;
        Object objMo14909L2;
        final AnchoredDraggableState anchoredDraggableState;
        State stateM15832o;
        int i11;
        State stateM15832o2;
        boolean zMo14935p;
        Object objMo14909L3;
        boolean z7;
        boolean zMo14935p2;
        Object objMo14909L4;
        boolean z8;
        Modifier modifierM6843a;
        Modifier modifierM9728c;
        boolean z9;
        Composer composer2;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        boolean zMo14935p3;
        Object objMo14909L5;
        final Modifier modifier5;
        final boolean z10;
        final MutableInteractionSource mutableInteractionSource6;
        final SwitchColors switchColors3;
        Object objMo14909L6;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(25866825);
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
        int i12 = i4 & 4;
        if (i12 == 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 256 : 128;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    z4 = z3;
                    if (composerMo14944y.mo14938s(z4)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 16;
                if (i8 != 0) {
                    if ((i3 & 24576) == 0) {
                        mutableInteractionSource2 = mutableInteractionSource;
                        if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                            i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i9 = Segment.SIZE;
                        }
                        i5 |= i9;
                    }
                    if ((196608 & i3) == 0) {
                        if ((i4 & 32) == 0) {
                            switchColors2 = switchColors;
                            int i13 = composerMo14944y.mo14935p(switchColors2) ? 131072 : 65536;
                            i5 |= i13;
                        } else {
                            switchColors2 = switchColors;
                        }
                        i5 |= i13;
                    } else {
                        switchColors2 = switchColors;
                    }
                    if ((74899 & i5) == 74898 || !composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i12 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            if (i8 != 0) {
                                mutableInteractionSource3 = null;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource2;
                            }
                            if ((i4 & 32) != 0) {
                                z6 = z5;
                                modifier4 = modifier3;
                                mutableInteractionSource4 = mutableInteractionSource3;
                                switchColorsM10274a = SwitchDefaults.f14716a.m10274a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                                i10 = i5 & (-458753);
                            } else {
                                z6 = z5;
                                i10 = i5;
                                modifier4 = modifier3;
                                mutableInteractionSource4 = mutableInteractionSource3;
                                switchColorsM10274a = switchColors2;
                            }
                        } else {
                            composerMo14944y.mo14930k();
                            if ((i4 & 32) != 0) {
                                i5 &= -458753;
                            }
                            i10 = i5;
                            z6 = z4;
                            mutableInteractionSource4 = mutableInteractionSource2;
                            switchColorsM10274a = switchColors2;
                            modifier4 = modifier2;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(25866825, i10, -1, "androidx.compose.material.Switch (Switch.kt:99)");
                        }
                        if (mutableInteractionSource4 == null) {
                            composerMo14944y.mo14936q(-1604953567);
                            objMo14909L6 = composerMo14944y.mo14909L();
                            if (objMo14909L6 == Composer.INSTANCE.m14946a()) {
                                objMo14909L6 = InteractionSourceKt.m4968a();
                                composerMo14944y.mo14902E(objMo14909L6);
                            }
                            composerMo14944y.mo14933n();
                            mutableInteractionSource5 = (MutableInteractionSource) objMo14909L6;
                        } else {
                            composerMo14944y.mo14936q(779510646);
                            composerMo14944y.mo14933n();
                            mutableInteractionSource5 = mutableInteractionSource4;
                        }
                        fMo4383D1 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f14724h);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, r15, 2, r15);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableState = (MutableState) objMo14909L;
                        fMo4383D2 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f14728l);
                        zMo14939t = composerMo14944y.mo14939t(fMo4383D1) | composerMo14944y.mo14939t(fMo4383D2);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14939t || objMo14909L2 == companion.m14946a()) {
                            final float f3 = 0.0f;
                            objMo14909L2 = new AnchoredDraggableState(Boolean.valueOf(z2), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<Boolean>, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10296b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                    draggableAnchorsConfig.m9545a(Boolean.FALSE, f3);
                                    draggableAnchorsConfig.m9545a(Boolean.TRUE, fMo4383D1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m10296b((DraggableAnchorsConfig) obj);
                                    return Unit.f175455a;
                                }
                            }), new Function1<Float, Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$2
                                /* JADX INFO: renamed from: b */
                                public final Float m10297b(float f4) {
                                    return Float.valueOf(f4 * 0.7f);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    return m10297b(((Number) obj).floatValue());
                                }
                            }, new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Float invoke() {
                                    return Float.valueOf(fMo4383D2);
                                }
                            }, f14725i, null, 32, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        anchoredDraggableState = (AnchoredDraggableState) objMo14909L2;
                        int i14 = i10 >> 3;
                        stateM15832o = SnapshotStateKt.m15832o(function1, composerMo14944y, i14 & 14);
                        i11 = i10 & 14;
                        stateM15832o2 = SnapshotStateKt.m15832o(Boolean.valueOf(z2), composerMo14944y, i11);
                        zMo14935p = composerMo14944y.mo14935p(anchoredDraggableState) | composerMo14944y.mo14935p(stateM15832o2) | composerMo14944y.mo14935p(stateM15832o);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14935p || objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = new SwitchKt$Switch$1$1(anchoredDraggableState, stateM15832o2, stateM15832o, mutableState, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        EffectsKt.m15220e(anchoredDraggableState, (Function2) objMo14909L3, composerMo14944y, 0);
                        Boolean boolValueOf = Boolean.valueOf(z2);
                        Boolean boolValueOf2 = Boolean.valueOf(m10276b(mutableState));
                        if (i11 == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        zMo14935p2 = z7 | composerMo14944y.mo14935p(anchoredDraggableState);
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (zMo14935p2 || objMo14909L4 == companion.m14946a()) {
                            objMo14909L4 = new SwitchKt$Switch$2$1(z2, anchoredDraggableState, 0);
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        EffectsKt.m15219d(boolValueOf, boolValueOf2, (Function2) objMo14909L4, composerMo14944y, i11);
                        if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (function1 != null) {
                            modifierM6843a = ToggleableKt.m6843a(Modifier.INSTANCE, z2, mutableInteractionSource5, null, z6, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                        } else {
                            modifierM6843a = Modifier.INSTANCE;
                        }
                        if (function1 != null) {
                            modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                        } else {
                            modifierM9728c = Modifier.INSTANCE;
                        }
                        Modifier modifierMo2732j0 = modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6843a);
                        Orientation orientation = Orientation.Horizontal;
                        if (z6 || function1 == null) {
                            z9 = false;
                        } else {
                            z9 = true;
                        }
                        Modifier modifierM9050d = AnchoredDraggableKt.m9050d(modifierMo2732j0, anchoredDraggableState, orientation, z9, z8, mutableInteractionSource5, false);
                        Alignment.Companion companion2 = Alignment.INSTANCE;
                        Modifier modifierM5470p = SizeKt.m5470p(PaddingKt.m5391i(SizeKt.m5452E(modifierM9050d, companion2.m16913e(), false, 2, 0), f14721e), f14722f, f14723g);
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                        composer2 = composerMo14944y;
                        iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5470p);
                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion3.m19969a();
                        if (!(composer2.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.mo14943x()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                        function2M19970b = companion3.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        boolean zBooleanValue = ((Boolean) anchoredDraggableState.m9094x()).booleanValue();
                        zMo14935p3 = composer2.mo14935p(anchoredDraggableState);
                        objMo14909L5 = composer2.mo14909L();
                        if (zMo14935p3 || objMo14909L5 == companion.m14946a()) {
                            objMo14909L5 = new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$3$1$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Float invoke() {
                                    return Float.valueOf(anchoredDraggableState.m9080A());
                                }
                            };
                            composer2.mo14902E(objMo14909L5);
                        }
                        Modifier modifier6 = modifier4;
                        m10280f(boxScopeInstance, zBooleanValue, z6, switchColorsM10274a, (Function0) objMo14909L5, mutableInteractionSource5, composer2, (i14 & 896) | 6 | ((i10 >> 6) & 7168));
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier5 = modifier6;
                        z10 = z6;
                        mutableInteractionSource6 = mutableInteractionSource4;
                        switchColors3 = switchColorsM10274a;
                    } else {
                        composerMo14944y.mo14930k();
                        modifier5 = modifier2;
                        composer2 = composerMo14944y;
                        z10 = z4;
                        mutableInteractionSource6 = mutableInteractionSource2;
                        switchColors3 = switchColors2;
                    }
                    scopeUpdateScopeMo14898A = composer2.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10295b(Composer composer3, int i15) {
                                SwitchKt.m10275a(z2, function1, modifier5, z10, mutableInteractionSource6, switchColors3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10295b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                mutableInteractionSource2 = mutableInteractionSource;
                if ((196608 & i3) == 0) {
                    if ((i4 & 32) == 0) {
                        switchColors2 = switchColors;
                        if (composerMo14944y.mo14935p(switchColors2)) {
                        }
                        i5 |= i13;
                    } else {
                        switchColors2 = switchColors;
                    }
                    i5 |= i13;
                } else {
                    switchColors2 = switchColors;
                }
                if ((74899 & i5) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            z6 = z5;
                            modifier4 = modifier3;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            switchColorsM10274a = SwitchDefaults.f14716a.m10274a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                            i10 = i5 & (-458753);
                        } else {
                            z6 = z5;
                            i10 = i5;
                            modifier4 = modifier3;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            switchColorsM10274a = switchColors2;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            z6 = z5;
                            modifier4 = modifier3;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            switchColorsM10274a = SwitchDefaults.f14716a.m10274a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                            i10 = i5 & (-458753);
                        } else {
                            z6 = z5;
                            i10 = i5;
                            modifier4 = modifier3;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            switchColorsM10274a = switchColors2;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(25866825, i10, -1, "androidx.compose.material.Switch (Switch.kt:99)");
                    }
                    if (mutableInteractionSource4 == null) {
                        composerMo14944y.mo14936q(-1604953567);
                        objMo14909L6 = composerMo14944y.mo14909L();
                        if (objMo14909L6 == Composer.INSTANCE.m14946a()) {
                            objMo14909L6 = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L6);
                        }
                        composerMo14944y.mo14933n();
                        mutableInteractionSource5 = (MutableInteractionSource) objMo14909L6;
                    } else {
                        composerMo14944y.mo14936q(779510646);
                        composerMo14944y.mo14933n();
                        mutableInteractionSource5 = mutableInteractionSource4;
                    }
                    fMo4383D1 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f14724h);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, r15, 2, r15);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    fMo4383D2 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f14728l);
                    zMo14939t = composerMo14944y.mo14939t(fMo4383D1) | composerMo14944y.mo14939t(fMo4383D2);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14939t) {
                        final float f4 = 0.0f;
                        objMo14909L2 = new AnchoredDraggableState(Boolean.valueOf(z2), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<Boolean>, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10296b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                draggableAnchorsConfig.m9545a(Boolean.FALSE, f4);
                                draggableAnchorsConfig.m9545a(Boolean.TRUE, fMo4383D1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m10296b((DraggableAnchorsConfig) obj);
                                return Unit.f175455a;
                            }
                        }), new Function1<Float, Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$2
                            /* JADX INFO: renamed from: b */
                            public final Float m10297b(float f5) {
                                return Float.valueOf(f5 * 0.7f);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m10297b(((Number) obj).floatValue());
                            }
                        }, new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(fMo4383D2);
                            }
                        }, f14725i, null, 32, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final float f5 = 0.0f;
                        objMo14909L2 = new AnchoredDraggableState(Boolean.valueOf(z2), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<Boolean>, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10296b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                draggableAnchorsConfig.m9545a(Boolean.FALSE, f5);
                                draggableAnchorsConfig.m9545a(Boolean.TRUE, fMo4383D1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m10296b((DraggableAnchorsConfig) obj);
                                return Unit.f175455a;
                            }
                        }), new Function1<Float, Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$2
                            /* JADX INFO: renamed from: b */
                            public final Float m10297b(float f6) {
                                return Float.valueOf(f6 * 0.7f);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m10297b(((Number) obj).floatValue());
                            }
                        }, new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(fMo4383D2);
                            }
                        }, f14725i, null, 32, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    anchoredDraggableState = (AnchoredDraggableState) objMo14909L2;
                    int i15 = i10 >> 3;
                    stateM15832o = SnapshotStateKt.m15832o(function1, composerMo14944y, i15 & 14);
                    i11 = i10 & 14;
                    stateM15832o2 = SnapshotStateKt.m15832o(Boolean.valueOf(z2), composerMo14944y, i11);
                    zMo14935p = composerMo14944y.mo14935p(anchoredDraggableState) | composerMo14944y.mo14935p(stateM15832o2) | composerMo14944y.mo14935p(stateM15832o);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = new SwitchKt$Switch$1$1(anchoredDraggableState, stateM15832o2, stateM15832o, mutableState, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new SwitchKt$Switch$1$1(anchoredDraggableState, stateM15832o2, stateM15832o, mutableState, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    EffectsKt.m15220e(anchoredDraggableState, (Function2) objMo14909L3, composerMo14944y, 0);
                    Boolean boolValueOf3 = Boolean.valueOf(z2);
                    Boolean boolValueOf4 = Boolean.valueOf(m10276b(mutableState));
                    if (i11 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zMo14935p2 = z7 | composerMo14944y.mo14935p(anchoredDraggableState);
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (zMo14935p2) {
                        objMo14909L4 = new SwitchKt$Switch$2$1(z2, anchoredDraggableState, 0);
                        composerMo14944y.mo14902E(objMo14909L4);
                    } else {
                        objMo14909L4 = new SwitchKt$Switch$2$1(z2, anchoredDraggableState, 0);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    EffectsKt.m15219d(boolValueOf3, boolValueOf4, (Function2) objMo14909L4, composerMo14944y, i11);
                    if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (function1 != null) {
                        modifierM6843a = ToggleableKt.m6843a(Modifier.INSTANCE, z2, mutableInteractionSource5, null, z6, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                    } else {
                        modifierM6843a = Modifier.INSTANCE;
                    }
                    if (function1 != null) {
                        modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                    } else {
                        modifierM9728c = Modifier.INSTANCE;
                    }
                    Modifier modifierMo2732j1 = modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6843a);
                    Orientation orientation2 = Orientation.Horizontal;
                    if (z6) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    Modifier modifierM9050d2 = AnchoredDraggableKt.m9050d(modifierMo2732j1, anchoredDraggableState, orientation2, z9, z8, mutableInteractionSource5, false);
                    Alignment.Companion companion4 = Alignment.INSTANCE;
                    Modifier modifierM5470p2 = SizeKt.m5470p(PaddingKt.m5391i(SizeKt.m5452E(modifierM9050d2, companion4.m16913e(), false, 2, 0), f14721e), f14722f, f14723g);
                    MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion4.m16923o(), false);
                    composer2 = composerMo14944y;
                    iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierM5470p2);
                    ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion5.m19969a();
                    if (!(composer2.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer2.mo14928i();
                    if (composer2.mo14943x()) {
                        composer2.mo14915R(function0M19969a);
                    } else {
                        composer2.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composer2);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h2, companion5.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d2, companion5.m19973e());
                    function2M19970b = companion5.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e2, companion5.m19972d());
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
                    boolean zBooleanValue2 = ((Boolean) anchoredDraggableState.m9094x()).booleanValue();
                    zMo14935p3 = composer2.mo14935p(anchoredDraggableState);
                    objMo14909L5 = composer2.mo14909L();
                    if (zMo14935p3) {
                        objMo14909L5 = new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$3$1$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(anchoredDraggableState.m9080A());
                            }
                        };
                        composer2.mo14902E(objMo14909L5);
                    } else {
                        objMo14909L5 = new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$3$1$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(anchoredDraggableState.m9080A());
                            }
                        };
                        composer2.mo14902E(objMo14909L5);
                    }
                    Modifier modifier7 = modifier4;
                    m10280f(boxScopeInstance2, zBooleanValue2, z6, switchColorsM10274a, (Function0) objMo14909L5, mutableInteractionSource5, composer2, (i15 & 896) | 6 | ((i10 >> 6) & 7168));
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier5 = modifier7;
                    z10 = z6;
                    mutableInteractionSource6 = mutableInteractionSource4;
                    switchColors3 = switchColorsM10274a;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            z6 = z5;
                            modifier4 = modifier3;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            switchColorsM10274a = SwitchDefaults.f14716a.m10274a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                            i10 = i5 & (-458753);
                        } else {
                            z6 = z5;
                            i10 = i5;
                            modifier4 = modifier3;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            switchColorsM10274a = switchColors2;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            z6 = z5;
                            modifier4 = modifier3;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            switchColorsM10274a = SwitchDefaults.f14716a.m10274a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                            i10 = i5 & (-458753);
                        } else {
                            z6 = z5;
                            i10 = i5;
                            modifier4 = modifier3;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            switchColorsM10274a = switchColors2;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(25866825, i10, -1, "androidx.compose.material.Switch (Switch.kt:99)");
                    }
                    if (mutableInteractionSource4 == null) {
                        composerMo14944y.mo14936q(-1604953567);
                        objMo14909L6 = composerMo14944y.mo14909L();
                        if (objMo14909L6 == Composer.INSTANCE.m14946a()) {
                            objMo14909L6 = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L6);
                        }
                        composerMo14944y.mo14933n();
                        mutableInteractionSource5 = (MutableInteractionSource) objMo14909L6;
                    } else {
                        composerMo14944y.mo14936q(779510646);
                        composerMo14944y.mo14933n();
                        mutableInteractionSource5 = mutableInteractionSource4;
                    }
                    fMo4383D1 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f14724h);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, r15, 2, r15);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    fMo4383D2 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f14728l);
                    zMo14939t = composerMo14944y.mo14939t(fMo4383D1) | composerMo14944y.mo14939t(fMo4383D2);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14939t) {
                        final float f6 = 0.0f;
                        objMo14909L2 = new AnchoredDraggableState(Boolean.valueOf(z2), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<Boolean>, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10296b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                draggableAnchorsConfig.m9545a(Boolean.FALSE, f6);
                                draggableAnchorsConfig.m9545a(Boolean.TRUE, fMo4383D1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m10296b((DraggableAnchorsConfig) obj);
                                return Unit.f175455a;
                            }
                        }), new Function1<Float, Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$2
                            /* JADX INFO: renamed from: b */
                            public final Float m10297b(float f7) {
                                return Float.valueOf(f7 * 0.7f);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m10297b(((Number) obj).floatValue());
                            }
                        }, new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(fMo4383D2);
                            }
                        }, f14725i, null, 32, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final float f7 = 0.0f;
                        objMo14909L2 = new AnchoredDraggableState(Boolean.valueOf(z2), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<Boolean>, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10296b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                draggableAnchorsConfig.m9545a(Boolean.FALSE, f7);
                                draggableAnchorsConfig.m9545a(Boolean.TRUE, fMo4383D1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m10296b((DraggableAnchorsConfig) obj);
                                return Unit.f175455a;
                            }
                        }), new Function1<Float, Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$2
                            /* JADX INFO: renamed from: b */
                            public final Float m10297b(float f8) {
                                return Float.valueOf(f8 * 0.7f);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m10297b(((Number) obj).floatValue());
                            }
                        }, new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(fMo4383D2);
                            }
                        }, f14725i, null, 32, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    anchoredDraggableState = (AnchoredDraggableState) objMo14909L2;
                    int i16 = i10 >> 3;
                    stateM15832o = SnapshotStateKt.m15832o(function1, composerMo14944y, i16 & 14);
                    i11 = i10 & 14;
                    stateM15832o2 = SnapshotStateKt.m15832o(Boolean.valueOf(z2), composerMo14944y, i11);
                    zMo14935p = composerMo14944y.mo14935p(anchoredDraggableState) | composerMo14944y.mo14935p(stateM15832o2) | composerMo14944y.mo14935p(stateM15832o);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = new SwitchKt$Switch$1$1(anchoredDraggableState, stateM15832o2, stateM15832o, mutableState, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new SwitchKt$Switch$1$1(anchoredDraggableState, stateM15832o2, stateM15832o, mutableState, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    EffectsKt.m15220e(anchoredDraggableState, (Function2) objMo14909L3, composerMo14944y, 0);
                    Boolean boolValueOf5 = Boolean.valueOf(z2);
                    Boolean boolValueOf6 = Boolean.valueOf(m10276b(mutableState));
                    if (i11 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zMo14935p2 = z7 | composerMo14944y.mo14935p(anchoredDraggableState);
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (zMo14935p2) {
                        objMo14909L4 = new SwitchKt$Switch$2$1(z2, anchoredDraggableState, 0);
                        composerMo14944y.mo14902E(objMo14909L4);
                    } else {
                        objMo14909L4 = new SwitchKt$Switch$2$1(z2, anchoredDraggableState, 0);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    EffectsKt.m15219d(boolValueOf5, boolValueOf6, (Function2) objMo14909L4, composerMo14944y, i11);
                    if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (function1 != null) {
                        modifierM6843a = ToggleableKt.m6843a(Modifier.INSTANCE, z2, mutableInteractionSource5, null, z6, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                    } else {
                        modifierM6843a = Modifier.INSTANCE;
                    }
                    if (function1 != null) {
                        modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                    } else {
                        modifierM9728c = Modifier.INSTANCE;
                    }
                    Modifier modifierMo2732j2 = modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6843a);
                    Orientation orientation3 = Orientation.Horizontal;
                    if (z6) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    Modifier modifierM9050d3 = AnchoredDraggableKt.m9050d(modifierMo2732j2, anchoredDraggableState, orientation3, z9, z8, mutableInteractionSource5, false);
                    Alignment.Companion companion6 = Alignment.INSTANCE;
                    Modifier modifierM5470p3 = SizeKt.m5470p(PaddingKt.m5391i(SizeKt.m5452E(modifierM9050d3, companion6.m16913e(), false, 2, 0), f14721e), f14722f, f14723g);
                    MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(companion6.m16923o(), false);
                    composer2 = composerMo14944y;
                    iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d3 = composer2.mo14923d();
                    Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer2, modifierM5470p3);
                    ComposeUiNode.Companion companion7 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion7.m19969a();
                    if (!(composer2.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer2.mo14928i();
                    if (composer2.mo14943x()) {
                        composer2.mo14915R(function0M19969a);
                    } else {
                        composer2.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composer2);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h3, companion7.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d3, companion7.m19973e());
                    function2M19970b = companion7.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e3, companion7.m19972d());
                    BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.f7298a;
                    boolean zBooleanValue3 = ((Boolean) anchoredDraggableState.m9094x()).booleanValue();
                    zMo14935p3 = composer2.mo14935p(anchoredDraggableState);
                    objMo14909L5 = composer2.mo14909L();
                    if (zMo14935p3) {
                        objMo14909L5 = new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$3$1$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(anchoredDraggableState.m9080A());
                            }
                        };
                        composer2.mo14902E(objMo14909L5);
                    } else {
                        objMo14909L5 = new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$3$1$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(anchoredDraggableState.m9080A());
                            }
                        };
                        composer2.mo14902E(objMo14909L5);
                    }
                    Modifier modifier8 = modifier4;
                    m10280f(boxScopeInstance3, zBooleanValue3, z6, switchColorsM10274a, (Function0) objMo14909L5, mutableInteractionSource5, composer2, (i16 & 896) | 6 | ((i10 >> 6) & 7168));
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier5 = modifier8;
                    z10 = z6;
                    mutableInteractionSource6 = mutableInteractionSource4;
                    switchColors3 = switchColorsM10274a;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10295b(Composer composer3, int i17) {
                            SwitchKt.m10275a(z2, function1, modifier5, z10, mutableInteractionSource6, switchColors3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10295b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            z4 = z3;
            i8 = i4 & 16;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                if ((196608 & i3) == 0) {
                    if ((i4 & 32) == 0) {
                        switchColors2 = switchColors;
                        if (composerMo14944y.mo14935p(switchColors2)) {
                        }
                        i5 |= i13;
                    } else {
                        switchColors2 = switchColors;
                    }
                    i5 |= i13;
                } else {
                    switchColors2 = switchColors;
                }
                if ((74899 & i5) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            z6 = z5;
                            modifier4 = modifier3;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            switchColorsM10274a = SwitchDefaults.f14716a.m10274a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                            i10 = i5 & (-458753);
                        } else {
                            z6 = z5;
                            i10 = i5;
                            modifier4 = modifier3;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            switchColorsM10274a = switchColors2;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            z6 = z5;
                            modifier4 = modifier3;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            switchColorsM10274a = SwitchDefaults.f14716a.m10274a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                            i10 = i5 & (-458753);
                        } else {
                            z6 = z5;
                            i10 = i5;
                            modifier4 = modifier3;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            switchColorsM10274a = switchColors2;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(25866825, i10, -1, "androidx.compose.material.Switch (Switch.kt:99)");
                    }
                    if (mutableInteractionSource4 == null) {
                        composerMo14944y.mo14936q(-1604953567);
                        objMo14909L6 = composerMo14944y.mo14909L();
                        if (objMo14909L6 == Composer.INSTANCE.m14946a()) {
                            objMo14909L6 = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L6);
                        }
                        composerMo14944y.mo14933n();
                        mutableInteractionSource5 = (MutableInteractionSource) objMo14909L6;
                    } else {
                        composerMo14944y.mo14936q(779510646);
                        composerMo14944y.mo14933n();
                        mutableInteractionSource5 = mutableInteractionSource4;
                    }
                    fMo4383D1 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f14724h);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, r15, 2, r15);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    fMo4383D2 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f14728l);
                    zMo14939t = composerMo14944y.mo14939t(fMo4383D1) | composerMo14944y.mo14939t(fMo4383D2);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14939t) {
                        final float f8 = 0.0f;
                        objMo14909L2 = new AnchoredDraggableState(Boolean.valueOf(z2), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<Boolean>, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10296b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                draggableAnchorsConfig.m9545a(Boolean.FALSE, f8);
                                draggableAnchorsConfig.m9545a(Boolean.TRUE, fMo4383D1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m10296b((DraggableAnchorsConfig) obj);
                                return Unit.f175455a;
                            }
                        }), new Function1<Float, Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$2
                            /* JADX INFO: renamed from: b */
                            public final Float m10297b(float f9) {
                                return Float.valueOf(f9 * 0.7f);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m10297b(((Number) obj).floatValue());
                            }
                        }, new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(fMo4383D2);
                            }
                        }, f14725i, null, 32, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final float f9 = 0.0f;
                        objMo14909L2 = new AnchoredDraggableState(Boolean.valueOf(z2), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<Boolean>, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10296b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                draggableAnchorsConfig.m9545a(Boolean.FALSE, f9);
                                draggableAnchorsConfig.m9545a(Boolean.TRUE, fMo4383D1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m10296b((DraggableAnchorsConfig) obj);
                                return Unit.f175455a;
                            }
                        }), new Function1<Float, Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$2
                            /* JADX INFO: renamed from: b */
                            public final Float m10297b(float f10) {
                                return Float.valueOf(f10 * 0.7f);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m10297b(((Number) obj).floatValue());
                            }
                        }, new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(fMo4383D2);
                            }
                        }, f14725i, null, 32, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    anchoredDraggableState = (AnchoredDraggableState) objMo14909L2;
                    int i17 = i10 >> 3;
                    stateM15832o = SnapshotStateKt.m15832o(function1, composerMo14944y, i17 & 14);
                    i11 = i10 & 14;
                    stateM15832o2 = SnapshotStateKt.m15832o(Boolean.valueOf(z2), composerMo14944y, i11);
                    zMo14935p = composerMo14944y.mo14935p(anchoredDraggableState) | composerMo14944y.mo14935p(stateM15832o2) | composerMo14944y.mo14935p(stateM15832o);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = new SwitchKt$Switch$1$1(anchoredDraggableState, stateM15832o2, stateM15832o, mutableState, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new SwitchKt$Switch$1$1(anchoredDraggableState, stateM15832o2, stateM15832o, mutableState, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    EffectsKt.m15220e(anchoredDraggableState, (Function2) objMo14909L3, composerMo14944y, 0);
                    Boolean boolValueOf7 = Boolean.valueOf(z2);
                    Boolean boolValueOf8 = Boolean.valueOf(m10276b(mutableState));
                    if (i11 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zMo14935p2 = z7 | composerMo14944y.mo14935p(anchoredDraggableState);
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (zMo14935p2) {
                        objMo14909L4 = new SwitchKt$Switch$2$1(z2, anchoredDraggableState, 0);
                        composerMo14944y.mo14902E(objMo14909L4);
                    } else {
                        objMo14909L4 = new SwitchKt$Switch$2$1(z2, anchoredDraggableState, 0);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    EffectsKt.m15219d(boolValueOf7, boolValueOf8, (Function2) objMo14909L4, composerMo14944y, i11);
                    if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (function1 != null) {
                        modifierM6843a = ToggleableKt.m6843a(Modifier.INSTANCE, z2, mutableInteractionSource5, null, z6, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                    } else {
                        modifierM6843a = Modifier.INSTANCE;
                    }
                    if (function1 != null) {
                        modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                    } else {
                        modifierM9728c = Modifier.INSTANCE;
                    }
                    Modifier modifierMo2732j3 = modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6843a);
                    Orientation orientation4 = Orientation.Horizontal;
                    if (z6) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    Modifier modifierM9050d4 = AnchoredDraggableKt.m9050d(modifierMo2732j3, anchoredDraggableState, orientation4, z9, z8, mutableInteractionSource5, false);
                    Alignment.Companion companion8 = Alignment.INSTANCE;
                    Modifier modifierM5470p4 = SizeKt.m5470p(PaddingKt.m5391i(SizeKt.m5452E(modifierM9050d4, companion8.m16913e(), false, 2, 0), f14721e), f14722f, f14723g);
                    MeasurePolicy measurePolicyM5080h4 = BoxKt.m5080h(companion8.m16923o(), false);
                    composer2 = composerMo14944y;
                    iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d4 = composer2.mo14923d();
                    Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composer2, modifierM5470p4);
                    ComposeUiNode.Companion companion9 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion9.m19969a();
                    if (!(composer2.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer2.mo14928i();
                    if (composer2.mo14943x()) {
                        composer2.mo14915R(function0M19969a);
                    } else {
                        composer2.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composer2);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h4, companion9.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d4, companion9.m19973e());
                    function2M19970b = companion9.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e4, companion9.m19972d());
                    BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.f7298a;
                    boolean zBooleanValue4 = ((Boolean) anchoredDraggableState.m9094x()).booleanValue();
                    zMo14935p3 = composer2.mo14935p(anchoredDraggableState);
                    objMo14909L5 = composer2.mo14909L();
                    if (zMo14935p3) {
                        objMo14909L5 = new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$3$1$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(anchoredDraggableState.m9080A());
                            }
                        };
                        composer2.mo14902E(objMo14909L5);
                    } else {
                        objMo14909L5 = new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$3$1$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(anchoredDraggableState.m9080A());
                            }
                        };
                        composer2.mo14902E(objMo14909L5);
                    }
                    Modifier modifier9 = modifier4;
                    m10280f(boxScopeInstance4, zBooleanValue4, z6, switchColorsM10274a, (Function0) objMo14909L5, mutableInteractionSource5, composer2, (i17 & 896) | 6 | ((i10 >> 6) & 7168));
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier5 = modifier9;
                    z10 = z6;
                    mutableInteractionSource6 = mutableInteractionSource4;
                    switchColors3 = switchColorsM10274a;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            z6 = z5;
                            modifier4 = modifier3;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            switchColorsM10274a = SwitchDefaults.f14716a.m10274a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                            i10 = i5 & (-458753);
                        } else {
                            z6 = z5;
                            i10 = i5;
                            modifier4 = modifier3;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            switchColorsM10274a = switchColors2;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            z6 = z5;
                            modifier4 = modifier3;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            switchColorsM10274a = SwitchDefaults.f14716a.m10274a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                            i10 = i5 & (-458753);
                        } else {
                            z6 = z5;
                            i10 = i5;
                            modifier4 = modifier3;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            switchColorsM10274a = switchColors2;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(25866825, i10, -1, "androidx.compose.material.Switch (Switch.kt:99)");
                    }
                    if (mutableInteractionSource4 == null) {
                        composerMo14944y.mo14936q(-1604953567);
                        objMo14909L6 = composerMo14944y.mo14909L();
                        if (objMo14909L6 == Composer.INSTANCE.m14946a()) {
                            objMo14909L6 = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L6);
                        }
                        composerMo14944y.mo14933n();
                        mutableInteractionSource5 = (MutableInteractionSource) objMo14909L6;
                    } else {
                        composerMo14944y.mo14936q(779510646);
                        composerMo14944y.mo14933n();
                        mutableInteractionSource5 = mutableInteractionSource4;
                    }
                    fMo4383D1 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f14724h);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, r15, 2, r15);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    fMo4383D2 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f14728l);
                    zMo14939t = composerMo14944y.mo14939t(fMo4383D1) | composerMo14944y.mo14939t(fMo4383D2);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14939t) {
                        final float f10 = 0.0f;
                        objMo14909L2 = new AnchoredDraggableState(Boolean.valueOf(z2), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<Boolean>, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10296b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                draggableAnchorsConfig.m9545a(Boolean.FALSE, f10);
                                draggableAnchorsConfig.m9545a(Boolean.TRUE, fMo4383D1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m10296b((DraggableAnchorsConfig) obj);
                                return Unit.f175455a;
                            }
                        }), new Function1<Float, Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$2
                            /* JADX INFO: renamed from: b */
                            public final Float m10297b(float f11) {
                                return Float.valueOf(f11 * 0.7f);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m10297b(((Number) obj).floatValue());
                            }
                        }, new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(fMo4383D2);
                            }
                        }, f14725i, null, 32, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final float f11 = 0.0f;
                        objMo14909L2 = new AnchoredDraggableState(Boolean.valueOf(z2), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<Boolean>, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10296b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                draggableAnchorsConfig.m9545a(Boolean.FALSE, f11);
                                draggableAnchorsConfig.m9545a(Boolean.TRUE, fMo4383D1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m10296b((DraggableAnchorsConfig) obj);
                                return Unit.f175455a;
                            }
                        }), new Function1<Float, Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$2
                            /* JADX INFO: renamed from: b */
                            public final Float m10297b(float f12) {
                                return Float.valueOf(f12 * 0.7f);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m10297b(((Number) obj).floatValue());
                            }
                        }, new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(fMo4383D2);
                            }
                        }, f14725i, null, 32, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    anchoredDraggableState = (AnchoredDraggableState) objMo14909L2;
                    int i18 = i10 >> 3;
                    stateM15832o = SnapshotStateKt.m15832o(function1, composerMo14944y, i18 & 14);
                    i11 = i10 & 14;
                    stateM15832o2 = SnapshotStateKt.m15832o(Boolean.valueOf(z2), composerMo14944y, i11);
                    zMo14935p = composerMo14944y.mo14935p(anchoredDraggableState) | composerMo14944y.mo14935p(stateM15832o2) | composerMo14944y.mo14935p(stateM15832o);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = new SwitchKt$Switch$1$1(anchoredDraggableState, stateM15832o2, stateM15832o, mutableState, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new SwitchKt$Switch$1$1(anchoredDraggableState, stateM15832o2, stateM15832o, mutableState, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    EffectsKt.m15220e(anchoredDraggableState, (Function2) objMo14909L3, composerMo14944y, 0);
                    Boolean boolValueOf9 = Boolean.valueOf(z2);
                    Boolean boolValueOf10 = Boolean.valueOf(m10276b(mutableState));
                    if (i11 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zMo14935p2 = z7 | composerMo14944y.mo14935p(anchoredDraggableState);
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (zMo14935p2) {
                        objMo14909L4 = new SwitchKt$Switch$2$1(z2, anchoredDraggableState, 0);
                        composerMo14944y.mo14902E(objMo14909L4);
                    } else {
                        objMo14909L4 = new SwitchKt$Switch$2$1(z2, anchoredDraggableState, 0);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    EffectsKt.m15219d(boolValueOf9, boolValueOf10, (Function2) objMo14909L4, composerMo14944y, i11);
                    if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (function1 != null) {
                        modifierM6843a = ToggleableKt.m6843a(Modifier.INSTANCE, z2, mutableInteractionSource5, null, z6, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                    } else {
                        modifierM6843a = Modifier.INSTANCE;
                    }
                    if (function1 != null) {
                        modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                    } else {
                        modifierM9728c = Modifier.INSTANCE;
                    }
                    Modifier modifierMo2732j4 = modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6843a);
                    Orientation orientation5 = Orientation.Horizontal;
                    if (z6) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    Modifier modifierM9050d5 = AnchoredDraggableKt.m9050d(modifierMo2732j4, anchoredDraggableState, orientation5, z9, z8, mutableInteractionSource5, false);
                    Alignment.Companion companion10 = Alignment.INSTANCE;
                    Modifier modifierM5470p5 = SizeKt.m5470p(PaddingKt.m5391i(SizeKt.m5452E(modifierM9050d5, companion10.m16913e(), false, 2, 0), f14721e), f14722f, f14723g);
                    MeasurePolicy measurePolicyM5080h5 = BoxKt.m5080h(companion10.m16923o(), false);
                    composer2 = composerMo14944y;
                    iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d5 = composer2.mo14923d();
                    Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composer2, modifierM5470p5);
                    ComposeUiNode.Companion companion11 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion11.m19969a();
                    if (!(composer2.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer2.mo14928i();
                    if (composer2.mo14943x()) {
                        composer2.mo14915R(function0M19969a);
                    } else {
                        composer2.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composer2);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h5, companion11.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d5, companion11.m19973e());
                    function2M19970b = companion11.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e5, companion11.m19972d());
                    BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.f7298a;
                    boolean zBooleanValue5 = ((Boolean) anchoredDraggableState.m9094x()).booleanValue();
                    zMo14935p3 = composer2.mo14935p(anchoredDraggableState);
                    objMo14909L5 = composer2.mo14909L();
                    if (zMo14935p3) {
                        objMo14909L5 = new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$3$1$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(anchoredDraggableState.m9080A());
                            }
                        };
                        composer2.mo14902E(objMo14909L5);
                    } else {
                        objMo14909L5 = new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$3$1$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(anchoredDraggableState.m9080A());
                            }
                        };
                        composer2.mo14902E(objMo14909L5);
                    }
                    Modifier modifier10 = modifier4;
                    m10280f(boxScopeInstance5, zBooleanValue5, z6, switchColorsM10274a, (Function0) objMo14909L5, mutableInteractionSource5, composer2, (i18 & 896) | 6 | ((i10 >> 6) & 7168));
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier5 = modifier10;
                    z10 = z6;
                    mutableInteractionSource6 = mutableInteractionSource4;
                    switchColors3 = switchColorsM10274a;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10295b(Composer composer3, int i19) {
                            SwitchKt.m10275a(z2, function1, modifier5, z10, mutableInteractionSource6, switchColors3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10295b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    switchColors2 = switchColors;
                    if (composerMo14944y.mo14935p(switchColors2)) {
                    }
                    i5 |= i13;
                } else {
                    switchColors2 = switchColors;
                }
                i5 |= i13;
            } else {
                switchColors2 = switchColors;
            }
            if ((74899 & i5) == 74898) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        z6 = z5;
                        modifier4 = modifier3;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        switchColorsM10274a = SwitchDefaults.f14716a.m10274a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                        i10 = i5 & (-458753);
                    } else {
                        z6 = z5;
                        i10 = i5;
                        modifier4 = modifier3;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        switchColorsM10274a = switchColors2;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        z6 = z5;
                        modifier4 = modifier3;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        switchColorsM10274a = SwitchDefaults.f14716a.m10274a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                        i10 = i5 & (-458753);
                    } else {
                        z6 = z5;
                        i10 = i5;
                        modifier4 = modifier3;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        switchColorsM10274a = switchColors2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(25866825, i10, -1, "androidx.compose.material.Switch (Switch.kt:99)");
                }
                if (mutableInteractionSource4 == null) {
                    composerMo14944y.mo14936q(-1604953567);
                    objMo14909L6 = composerMo14944y.mo14909L();
                    if (objMo14909L6 == Composer.INSTANCE.m14946a()) {
                        objMo14909L6 = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L6);
                    }
                    composerMo14944y.mo14933n();
                    mutableInteractionSource5 = (MutableInteractionSource) objMo14909L6;
                } else {
                    composerMo14944y.mo14936q(779510646);
                    composerMo14944y.mo14933n();
                    mutableInteractionSource5 = mutableInteractionSource4;
                }
                fMo4383D1 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f14724h);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, r15, 2, r15);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                fMo4383D2 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f14728l);
                zMo14939t = composerMo14944y.mo14939t(fMo4383D1) | composerMo14944y.mo14939t(fMo4383D2);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14939t) {
                    final float f12 = 0.0f;
                    objMo14909L2 = new AnchoredDraggableState(Boolean.valueOf(z2), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<Boolean>, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10296b(DraggableAnchorsConfig draggableAnchorsConfig) {
                            draggableAnchorsConfig.m9545a(Boolean.FALSE, f12);
                            draggableAnchorsConfig.m9545a(Boolean.TRUE, fMo4383D1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m10296b((DraggableAnchorsConfig) obj);
                            return Unit.f175455a;
                        }
                    }), new Function1<Float, Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$2
                        /* JADX INFO: renamed from: b */
                        public final Float m10297b(float f13) {
                            return Float.valueOf(f13 * 0.7f);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m10297b(((Number) obj).floatValue());
                        }
                    }, new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(fMo4383D2);
                        }
                    }, f14725i, null, 32, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    final float f13 = 0.0f;
                    objMo14909L2 = new AnchoredDraggableState(Boolean.valueOf(z2), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<Boolean>, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10296b(DraggableAnchorsConfig draggableAnchorsConfig) {
                            draggableAnchorsConfig.m9545a(Boolean.FALSE, f13);
                            draggableAnchorsConfig.m9545a(Boolean.TRUE, fMo4383D1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m10296b((DraggableAnchorsConfig) obj);
                            return Unit.f175455a;
                        }
                    }), new Function1<Float, Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$2
                        /* JADX INFO: renamed from: b */
                        public final Float m10297b(float f14) {
                            return Float.valueOf(f14 * 0.7f);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m10297b(((Number) obj).floatValue());
                        }
                    }, new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(fMo4383D2);
                        }
                    }, f14725i, null, 32, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                anchoredDraggableState = (AnchoredDraggableState) objMo14909L2;
                int i19 = i10 >> 3;
                stateM15832o = SnapshotStateKt.m15832o(function1, composerMo14944y, i19 & 14);
                i11 = i10 & 14;
                stateM15832o2 = SnapshotStateKt.m15832o(Boolean.valueOf(z2), composerMo14944y, i11);
                zMo14935p = composerMo14944y.mo14935p(anchoredDraggableState) | composerMo14944y.mo14935p(stateM15832o2) | composerMo14944y.mo14935p(stateM15832o);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = new SwitchKt$Switch$1$1(anchoredDraggableState, stateM15832o2, stateM15832o, mutableState, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new SwitchKt$Switch$1$1(anchoredDraggableState, stateM15832o2, stateM15832o, mutableState, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                EffectsKt.m15220e(anchoredDraggableState, (Function2) objMo14909L3, composerMo14944y, 0);
                Boolean boolValueOf11 = Boolean.valueOf(z2);
                Boolean boolValueOf12 = Boolean.valueOf(m10276b(mutableState));
                if (i11 == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zMo14935p2 = z7 | composerMo14944y.mo14935p(anchoredDraggableState);
                objMo14909L4 = composerMo14944y.mo14909L();
                if (zMo14935p2) {
                    objMo14909L4 = new SwitchKt$Switch$2$1(z2, anchoredDraggableState, 0);
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new SwitchKt$Switch$2$1(z2, anchoredDraggableState, 0);
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                EffectsKt.m15219d(boolValueOf11, boolValueOf12, (Function2) objMo14909L4, composerMo14944y, i11);
                if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (function1 != null) {
                    modifierM6843a = ToggleableKt.m6843a(Modifier.INSTANCE, z2, mutableInteractionSource5, null, z6, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                } else {
                    modifierM6843a = Modifier.INSTANCE;
                }
                if (function1 != null) {
                    modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                } else {
                    modifierM9728c = Modifier.INSTANCE;
                }
                Modifier modifierMo2732j5 = modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6843a);
                Orientation orientation6 = Orientation.Horizontal;
                if (z6) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                Modifier modifierM9050d6 = AnchoredDraggableKt.m9050d(modifierMo2732j5, anchoredDraggableState, orientation6, z9, z8, mutableInteractionSource5, false);
                Alignment.Companion companion12 = Alignment.INSTANCE;
                Modifier modifierM5470p6 = SizeKt.m5470p(PaddingKt.m5391i(SizeKt.m5452E(modifierM9050d6, companion12.m16913e(), false, 2, 0), f14721e), f14722f, f14723g);
                MeasurePolicy measurePolicyM5080h6 = BoxKt.m5080h(companion12.m16923o(), false);
                composer2 = composerMo14944y;
                iM14891a = ComposablesKt.m14891a(composer2, 0);
                CompositionLocalMap compositionLocalMapMo14923d6 = composer2.mo14923d();
                Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composer2, modifierM5470p6);
                ComposeUiNode.Companion companion13 = ComposeUiNode.INSTANCE;
                function0M19969a = companion13.m19969a();
                if (!(composer2.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composer2.mo14928i();
                if (composer2.mo14943x()) {
                    composer2.mo14915R(function0M19969a);
                } else {
                    composer2.mo14924e();
                }
                composerM15873a = Updater.m15873a(composer2);
                Updater.m15877e(composerM15873a, measurePolicyM5080h6, companion13.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d6, companion13.m19973e());
                function2M19970b = companion13.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e6, companion13.m19972d());
                BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.f7298a;
                boolean zBooleanValue6 = ((Boolean) anchoredDraggableState.m9094x()).booleanValue();
                zMo14935p3 = composer2.mo14935p(anchoredDraggableState);
                objMo14909L5 = composer2.mo14909L();
                if (zMo14935p3) {
                    objMo14909L5 = new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$3$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(anchoredDraggableState.m9080A());
                        }
                    };
                    composer2.mo14902E(objMo14909L5);
                } else {
                    objMo14909L5 = new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$3$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(anchoredDraggableState.m9080A());
                        }
                    };
                    composer2.mo14902E(objMo14909L5);
                }
                Modifier modifier11 = modifier4;
                m10280f(boxScopeInstance6, zBooleanValue6, z6, switchColorsM10274a, (Function0) objMo14909L5, mutableInteractionSource5, composer2, (i19 & 896) | 6 | ((i10 >> 6) & 7168));
                composer2.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier5 = modifier11;
                z10 = z6;
                mutableInteractionSource6 = mutableInteractionSource4;
                switchColors3 = switchColorsM10274a;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        z6 = z5;
                        modifier4 = modifier3;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        switchColorsM10274a = SwitchDefaults.f14716a.m10274a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                        i10 = i5 & (-458753);
                    } else {
                        z6 = z5;
                        i10 = i5;
                        modifier4 = modifier3;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        switchColorsM10274a = switchColors2;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        z6 = z5;
                        modifier4 = modifier3;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        switchColorsM10274a = SwitchDefaults.f14716a.m10274a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                        i10 = i5 & (-458753);
                    } else {
                        z6 = z5;
                        i10 = i5;
                        modifier4 = modifier3;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        switchColorsM10274a = switchColors2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(25866825, i10, -1, "androidx.compose.material.Switch (Switch.kt:99)");
                }
                if (mutableInteractionSource4 == null) {
                    composerMo14944y.mo14936q(-1604953567);
                    objMo14909L6 = composerMo14944y.mo14909L();
                    if (objMo14909L6 == Composer.INSTANCE.m14946a()) {
                        objMo14909L6 = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L6);
                    }
                    composerMo14944y.mo14933n();
                    mutableInteractionSource5 = (MutableInteractionSource) objMo14909L6;
                } else {
                    composerMo14944y.mo14936q(779510646);
                    composerMo14944y.mo14933n();
                    mutableInteractionSource5 = mutableInteractionSource4;
                }
                fMo4383D1 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f14724h);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, r15, 2, r15);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                fMo4383D2 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f14728l);
                zMo14939t = composerMo14944y.mo14939t(fMo4383D1) | composerMo14944y.mo14939t(fMo4383D2);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14939t) {
                    final float f14 = 0.0f;
                    objMo14909L2 = new AnchoredDraggableState(Boolean.valueOf(z2), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<Boolean>, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10296b(DraggableAnchorsConfig draggableAnchorsConfig) {
                            draggableAnchorsConfig.m9545a(Boolean.FALSE, f14);
                            draggableAnchorsConfig.m9545a(Boolean.TRUE, fMo4383D1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m10296b((DraggableAnchorsConfig) obj);
                            return Unit.f175455a;
                        }
                    }), new Function1<Float, Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$2
                        /* JADX INFO: renamed from: b */
                        public final Float m10297b(float f15) {
                            return Float.valueOf(f15 * 0.7f);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m10297b(((Number) obj).floatValue());
                        }
                    }, new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(fMo4383D2);
                        }
                    }, f14725i, null, 32, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    final float f15 = 0.0f;
                    objMo14909L2 = new AnchoredDraggableState(Boolean.valueOf(z2), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<Boolean>, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10296b(DraggableAnchorsConfig draggableAnchorsConfig) {
                            draggableAnchorsConfig.m9545a(Boolean.FALSE, f15);
                            draggableAnchorsConfig.m9545a(Boolean.TRUE, fMo4383D1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m10296b((DraggableAnchorsConfig) obj);
                            return Unit.f175455a;
                        }
                    }), new Function1<Float, Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$2
                        /* JADX INFO: renamed from: b */
                        public final Float m10297b(float f16) {
                            return Float.valueOf(f16 * 0.7f);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m10297b(((Number) obj).floatValue());
                        }
                    }, new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(fMo4383D2);
                        }
                    }, f14725i, null, 32, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                anchoredDraggableState = (AnchoredDraggableState) objMo14909L2;
                int i110 = i10 >> 3;
                stateM15832o = SnapshotStateKt.m15832o(function1, composerMo14944y, i110 & 14);
                i11 = i10 & 14;
                stateM15832o2 = SnapshotStateKt.m15832o(Boolean.valueOf(z2), composerMo14944y, i11);
                zMo14935p = composerMo14944y.mo14935p(anchoredDraggableState) | composerMo14944y.mo14935p(stateM15832o2) | composerMo14944y.mo14935p(stateM15832o);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = new SwitchKt$Switch$1$1(anchoredDraggableState, stateM15832o2, stateM15832o, mutableState, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new SwitchKt$Switch$1$1(anchoredDraggableState, stateM15832o2, stateM15832o, mutableState, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                EffectsKt.m15220e(anchoredDraggableState, (Function2) objMo14909L3, composerMo14944y, 0);
                Boolean boolValueOf13 = Boolean.valueOf(z2);
                Boolean boolValueOf14 = Boolean.valueOf(m10276b(mutableState));
                if (i11 == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zMo14935p2 = z7 | composerMo14944y.mo14935p(anchoredDraggableState);
                objMo14909L4 = composerMo14944y.mo14909L();
                if (zMo14935p2) {
                    objMo14909L4 = new SwitchKt$Switch$2$1(z2, anchoredDraggableState, 0);
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new SwitchKt$Switch$2$1(z2, anchoredDraggableState, 0);
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                EffectsKt.m15219d(boolValueOf13, boolValueOf14, (Function2) objMo14909L4, composerMo14944y, i11);
                if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (function1 != null) {
                    modifierM6843a = ToggleableKt.m6843a(Modifier.INSTANCE, z2, mutableInteractionSource5, null, z6, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                } else {
                    modifierM6843a = Modifier.INSTANCE;
                }
                if (function1 != null) {
                    modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                } else {
                    modifierM9728c = Modifier.INSTANCE;
                }
                Modifier modifierMo2732j6 = modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6843a);
                Orientation orientation7 = Orientation.Horizontal;
                if (z6) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                Modifier modifierM9050d7 = AnchoredDraggableKt.m9050d(modifierMo2732j6, anchoredDraggableState, orientation7, z9, z8, mutableInteractionSource5, false);
                Alignment.Companion companion14 = Alignment.INSTANCE;
                Modifier modifierM5470p7 = SizeKt.m5470p(PaddingKt.m5391i(SizeKt.m5452E(modifierM9050d7, companion14.m16913e(), false, 2, 0), f14721e), f14722f, f14723g);
                MeasurePolicy measurePolicyM5080h7 = BoxKt.m5080h(companion14.m16923o(), false);
                composer2 = composerMo14944y;
                iM14891a = ComposablesKt.m14891a(composer2, 0);
                CompositionLocalMap compositionLocalMapMo14923d7 = composer2.mo14923d();
                Modifier modifierM16934e7 = ComposedModifierKt.m16934e(composer2, modifierM5470p7);
                ComposeUiNode.Companion companion15 = ComposeUiNode.INSTANCE;
                function0M19969a = companion15.m19969a();
                if (!(composer2.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composer2.mo14928i();
                if (composer2.mo14943x()) {
                    composer2.mo14915R(function0M19969a);
                } else {
                    composer2.mo14924e();
                }
                composerM15873a = Updater.m15873a(composer2);
                Updater.m15877e(composerM15873a, measurePolicyM5080h7, companion15.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d7, companion15.m19973e());
                function2M19970b = companion15.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e7, companion15.m19972d());
                BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.f7298a;
                boolean zBooleanValue7 = ((Boolean) anchoredDraggableState.m9094x()).booleanValue();
                zMo14935p3 = composer2.mo14935p(anchoredDraggableState);
                objMo14909L5 = composer2.mo14909L();
                if (zMo14935p3) {
                    objMo14909L5 = new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$3$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(anchoredDraggableState.m9080A());
                        }
                    };
                    composer2.mo14902E(objMo14909L5);
                } else {
                    objMo14909L5 = new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$3$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(anchoredDraggableState.m9080A());
                        }
                    };
                    composer2.mo14902E(objMo14909L5);
                }
                Modifier modifier12 = modifier4;
                m10280f(boxScopeInstance7, zBooleanValue7, z6, switchColorsM10274a, (Function0) objMo14909L5, mutableInteractionSource5, composer2, (i110 & 896) | 6 | ((i10 >> 6) & 7168));
                composer2.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier5 = modifier12;
                z10 = z6;
                mutableInteractionSource6 = mutableInteractionSource4;
                switchColors3 = switchColorsM10274a;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10295b(Composer composer3, int i111) {
                        SwitchKt.m10275a(z2, function1, modifier5, z10, mutableInteractionSource6, switchColors3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10295b((Composer) obj, ((Number) obj2).intValue());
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
                z4 = z3;
                if (composerMo14944y.mo14938s(z4)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            i8 = i4 & 16;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                if ((196608 & i3) == 0) {
                    if ((i4 & 32) == 0) {
                        switchColors2 = switchColors;
                        if (composerMo14944y.mo14935p(switchColors2)) {
                        }
                        i5 |= i13;
                    } else {
                        switchColors2 = switchColors;
                    }
                    i5 |= i13;
                } else {
                    switchColors2 = switchColors;
                }
                if ((74899 & i5) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            z6 = z5;
                            modifier4 = modifier3;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            switchColorsM10274a = SwitchDefaults.f14716a.m10274a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                            i10 = i5 & (-458753);
                        } else {
                            z6 = z5;
                            i10 = i5;
                            modifier4 = modifier3;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            switchColorsM10274a = switchColors2;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            z6 = z5;
                            modifier4 = modifier3;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            switchColorsM10274a = SwitchDefaults.f14716a.m10274a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                            i10 = i5 & (-458753);
                        } else {
                            z6 = z5;
                            i10 = i5;
                            modifier4 = modifier3;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            switchColorsM10274a = switchColors2;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(25866825, i10, -1, "androidx.compose.material.Switch (Switch.kt:99)");
                    }
                    if (mutableInteractionSource4 == null) {
                        composerMo14944y.mo14936q(-1604953567);
                        objMo14909L6 = composerMo14944y.mo14909L();
                        if (objMo14909L6 == Composer.INSTANCE.m14946a()) {
                            objMo14909L6 = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L6);
                        }
                        composerMo14944y.mo14933n();
                        mutableInteractionSource5 = (MutableInteractionSource) objMo14909L6;
                    } else {
                        composerMo14944y.mo14936q(779510646);
                        composerMo14944y.mo14933n();
                        mutableInteractionSource5 = mutableInteractionSource4;
                    }
                    fMo4383D1 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f14724h);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, r15, 2, r15);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    fMo4383D2 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f14728l);
                    zMo14939t = composerMo14944y.mo14939t(fMo4383D1) | composerMo14944y.mo14939t(fMo4383D2);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14939t) {
                        final float f16 = 0.0f;
                        objMo14909L2 = new AnchoredDraggableState(Boolean.valueOf(z2), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<Boolean>, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10296b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                draggableAnchorsConfig.m9545a(Boolean.FALSE, f16);
                                draggableAnchorsConfig.m9545a(Boolean.TRUE, fMo4383D1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m10296b((DraggableAnchorsConfig) obj);
                                return Unit.f175455a;
                            }
                        }), new Function1<Float, Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$2
                            /* JADX INFO: renamed from: b */
                            public final Float m10297b(float f17) {
                                return Float.valueOf(f17 * 0.7f);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m10297b(((Number) obj).floatValue());
                            }
                        }, new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(fMo4383D2);
                            }
                        }, f14725i, null, 32, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final float f17 = 0.0f;
                        objMo14909L2 = new AnchoredDraggableState(Boolean.valueOf(z2), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<Boolean>, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10296b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                draggableAnchorsConfig.m9545a(Boolean.FALSE, f17);
                                draggableAnchorsConfig.m9545a(Boolean.TRUE, fMo4383D1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m10296b((DraggableAnchorsConfig) obj);
                                return Unit.f175455a;
                            }
                        }), new Function1<Float, Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$2
                            /* JADX INFO: renamed from: b */
                            public final Float m10297b(float f18) {
                                return Float.valueOf(f18 * 0.7f);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m10297b(((Number) obj).floatValue());
                            }
                        }, new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(fMo4383D2);
                            }
                        }, f14725i, null, 32, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    anchoredDraggableState = (AnchoredDraggableState) objMo14909L2;
                    int i111 = i10 >> 3;
                    stateM15832o = SnapshotStateKt.m15832o(function1, composerMo14944y, i111 & 14);
                    i11 = i10 & 14;
                    stateM15832o2 = SnapshotStateKt.m15832o(Boolean.valueOf(z2), composerMo14944y, i11);
                    zMo14935p = composerMo14944y.mo14935p(anchoredDraggableState) | composerMo14944y.mo14935p(stateM15832o2) | composerMo14944y.mo14935p(stateM15832o);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = new SwitchKt$Switch$1$1(anchoredDraggableState, stateM15832o2, stateM15832o, mutableState, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new SwitchKt$Switch$1$1(anchoredDraggableState, stateM15832o2, stateM15832o, mutableState, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    EffectsKt.m15220e(anchoredDraggableState, (Function2) objMo14909L3, composerMo14944y, 0);
                    Boolean boolValueOf15 = Boolean.valueOf(z2);
                    Boolean boolValueOf16 = Boolean.valueOf(m10276b(mutableState));
                    if (i11 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zMo14935p2 = z7 | composerMo14944y.mo14935p(anchoredDraggableState);
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (zMo14935p2) {
                        objMo14909L4 = new SwitchKt$Switch$2$1(z2, anchoredDraggableState, 0);
                        composerMo14944y.mo14902E(objMo14909L4);
                    } else {
                        objMo14909L4 = new SwitchKt$Switch$2$1(z2, anchoredDraggableState, 0);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    EffectsKt.m15219d(boolValueOf15, boolValueOf16, (Function2) objMo14909L4, composerMo14944y, i11);
                    if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (function1 != null) {
                        modifierM6843a = ToggleableKt.m6843a(Modifier.INSTANCE, z2, mutableInteractionSource5, null, z6, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                    } else {
                        modifierM6843a = Modifier.INSTANCE;
                    }
                    if (function1 != null) {
                        modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                    } else {
                        modifierM9728c = Modifier.INSTANCE;
                    }
                    Modifier modifierMo2732j7 = modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6843a);
                    Orientation orientation8 = Orientation.Horizontal;
                    if (z6) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    Modifier modifierM9050d8 = AnchoredDraggableKt.m9050d(modifierMo2732j7, anchoredDraggableState, orientation8, z9, z8, mutableInteractionSource5, false);
                    Alignment.Companion companion16 = Alignment.INSTANCE;
                    Modifier modifierM5470p8 = SizeKt.m5470p(PaddingKt.m5391i(SizeKt.m5452E(modifierM9050d8, companion16.m16913e(), false, 2, 0), f14721e), f14722f, f14723g);
                    MeasurePolicy measurePolicyM5080h8 = BoxKt.m5080h(companion16.m16923o(), false);
                    composer2 = composerMo14944y;
                    iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d8 = composer2.mo14923d();
                    Modifier modifierM16934e8 = ComposedModifierKt.m16934e(composer2, modifierM5470p8);
                    ComposeUiNode.Companion companion17 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion17.m19969a();
                    if (!(composer2.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer2.mo14928i();
                    if (composer2.mo14943x()) {
                        composer2.mo14915R(function0M19969a);
                    } else {
                        composer2.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composer2);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h8, companion17.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d8, companion17.m19973e());
                    function2M19970b = companion17.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e8, companion17.m19972d());
                    BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.f7298a;
                    boolean zBooleanValue8 = ((Boolean) anchoredDraggableState.m9094x()).booleanValue();
                    zMo14935p3 = composer2.mo14935p(anchoredDraggableState);
                    objMo14909L5 = composer2.mo14909L();
                    if (zMo14935p3) {
                        objMo14909L5 = new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$3$1$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(anchoredDraggableState.m9080A());
                            }
                        };
                        composer2.mo14902E(objMo14909L5);
                    } else {
                        objMo14909L5 = new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$3$1$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(anchoredDraggableState.m9080A());
                            }
                        };
                        composer2.mo14902E(objMo14909L5);
                    }
                    Modifier modifier13 = modifier4;
                    m10280f(boxScopeInstance8, zBooleanValue8, z6, switchColorsM10274a, (Function0) objMo14909L5, mutableInteractionSource5, composer2, (i111 & 896) | 6 | ((i10 >> 6) & 7168));
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier5 = modifier13;
                    z10 = z6;
                    mutableInteractionSource6 = mutableInteractionSource4;
                    switchColors3 = switchColorsM10274a;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            z6 = z5;
                            modifier4 = modifier3;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            switchColorsM10274a = SwitchDefaults.f14716a.m10274a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                            i10 = i5 & (-458753);
                        } else {
                            z6 = z5;
                            i10 = i5;
                            modifier4 = modifier3;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            switchColorsM10274a = switchColors2;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            z6 = z5;
                            modifier4 = modifier3;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            switchColorsM10274a = SwitchDefaults.f14716a.m10274a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                            i10 = i5 & (-458753);
                        } else {
                            z6 = z5;
                            i10 = i5;
                            modifier4 = modifier3;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            switchColorsM10274a = switchColors2;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(25866825, i10, -1, "androidx.compose.material.Switch (Switch.kt:99)");
                    }
                    if (mutableInteractionSource4 == null) {
                        composerMo14944y.mo14936q(-1604953567);
                        objMo14909L6 = composerMo14944y.mo14909L();
                        if (objMo14909L6 == Composer.INSTANCE.m14946a()) {
                            objMo14909L6 = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L6);
                        }
                        composerMo14944y.mo14933n();
                        mutableInteractionSource5 = (MutableInteractionSource) objMo14909L6;
                    } else {
                        composerMo14944y.mo14936q(779510646);
                        composerMo14944y.mo14933n();
                        mutableInteractionSource5 = mutableInteractionSource4;
                    }
                    fMo4383D1 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f14724h);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, r15, 2, r15);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableState = (MutableState) objMo14909L;
                    fMo4383D2 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f14728l);
                    zMo14939t = composerMo14944y.mo14939t(fMo4383D1) | composerMo14944y.mo14939t(fMo4383D2);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14939t) {
                        final float f18 = 0.0f;
                        objMo14909L2 = new AnchoredDraggableState(Boolean.valueOf(z2), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<Boolean>, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10296b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                draggableAnchorsConfig.m9545a(Boolean.FALSE, f18);
                                draggableAnchorsConfig.m9545a(Boolean.TRUE, fMo4383D1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m10296b((DraggableAnchorsConfig) obj);
                                return Unit.f175455a;
                            }
                        }), new Function1<Float, Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$2
                            /* JADX INFO: renamed from: b */
                            public final Float m10297b(float f19) {
                                return Float.valueOf(f19 * 0.7f);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m10297b(((Number) obj).floatValue());
                            }
                        }, new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(fMo4383D2);
                            }
                        }, f14725i, null, 32, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final float f19 = 0.0f;
                        objMo14909L2 = new AnchoredDraggableState(Boolean.valueOf(z2), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<Boolean>, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10296b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                draggableAnchorsConfig.m9545a(Boolean.FALSE, f19);
                                draggableAnchorsConfig.m9545a(Boolean.TRUE, fMo4383D1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m10296b((DraggableAnchorsConfig) obj);
                                return Unit.f175455a;
                            }
                        }), new Function1<Float, Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$2
                            /* JADX INFO: renamed from: b */
                            public final Float m10297b(float f110) {
                                return Float.valueOf(f110 * 0.7f);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m10297b(((Number) obj).floatValue());
                            }
                        }, new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(fMo4383D2);
                            }
                        }, f14725i, null, 32, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    anchoredDraggableState = (AnchoredDraggableState) objMo14909L2;
                    int i112 = i10 >> 3;
                    stateM15832o = SnapshotStateKt.m15832o(function1, composerMo14944y, i112 & 14);
                    i11 = i10 & 14;
                    stateM15832o2 = SnapshotStateKt.m15832o(Boolean.valueOf(z2), composerMo14944y, i11);
                    zMo14935p = composerMo14944y.mo14935p(anchoredDraggableState) | composerMo14944y.mo14935p(stateM15832o2) | composerMo14944y.mo14935p(stateM15832o);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = new SwitchKt$Switch$1$1(anchoredDraggableState, stateM15832o2, stateM15832o, mutableState, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new SwitchKt$Switch$1$1(anchoredDraggableState, stateM15832o2, stateM15832o, mutableState, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    EffectsKt.m15220e(anchoredDraggableState, (Function2) objMo14909L3, composerMo14944y, 0);
                    Boolean boolValueOf17 = Boolean.valueOf(z2);
                    Boolean boolValueOf18 = Boolean.valueOf(m10276b(mutableState));
                    if (i11 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zMo14935p2 = z7 | composerMo14944y.mo14935p(anchoredDraggableState);
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (zMo14935p2) {
                        objMo14909L4 = new SwitchKt$Switch$2$1(z2, anchoredDraggableState, 0);
                        composerMo14944y.mo14902E(objMo14909L4);
                    } else {
                        objMo14909L4 = new SwitchKt$Switch$2$1(z2, anchoredDraggableState, 0);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    EffectsKt.m15219d(boolValueOf17, boolValueOf18, (Function2) objMo14909L4, composerMo14944y, i11);
                    if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (function1 != null) {
                        modifierM6843a = ToggleableKt.m6843a(Modifier.INSTANCE, z2, mutableInteractionSource5, null, z6, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                    } else {
                        modifierM6843a = Modifier.INSTANCE;
                    }
                    if (function1 != null) {
                        modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                    } else {
                        modifierM9728c = Modifier.INSTANCE;
                    }
                    Modifier modifierMo2732j8 = modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6843a);
                    Orientation orientation9 = Orientation.Horizontal;
                    if (z6) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    Modifier modifierM9050d9 = AnchoredDraggableKt.m9050d(modifierMo2732j8, anchoredDraggableState, orientation9, z9, z8, mutableInteractionSource5, false);
                    Alignment.Companion companion18 = Alignment.INSTANCE;
                    Modifier modifierM5470p9 = SizeKt.m5470p(PaddingKt.m5391i(SizeKt.m5452E(modifierM9050d9, companion18.m16913e(), false, 2, 0), f14721e), f14722f, f14723g);
                    MeasurePolicy measurePolicyM5080h9 = BoxKt.m5080h(companion18.m16923o(), false);
                    composer2 = composerMo14944y;
                    iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d9 = composer2.mo14923d();
                    Modifier modifierM16934e9 = ComposedModifierKt.m16934e(composer2, modifierM5470p9);
                    ComposeUiNode.Companion companion19 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion19.m19969a();
                    if (!(composer2.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer2.mo14928i();
                    if (composer2.mo14943x()) {
                        composer2.mo14915R(function0M19969a);
                    } else {
                        composer2.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composer2);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h9, companion19.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d9, companion19.m19973e());
                    function2M19970b = companion19.m19970b();
                    if (composerM15873a.mo14943x()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e9, companion19.m19972d());
                    BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.f7298a;
                    boolean zBooleanValue9 = ((Boolean) anchoredDraggableState.m9094x()).booleanValue();
                    zMo14935p3 = composer2.mo14935p(anchoredDraggableState);
                    objMo14909L5 = composer2.mo14909L();
                    if (zMo14935p3) {
                        objMo14909L5 = new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$3$1$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(anchoredDraggableState.m9080A());
                            }
                        };
                        composer2.mo14902E(objMo14909L5);
                    } else {
                        objMo14909L5 = new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$3$1$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(anchoredDraggableState.m9080A());
                            }
                        };
                        composer2.mo14902E(objMo14909L5);
                    }
                    Modifier modifier14 = modifier4;
                    m10280f(boxScopeInstance9, zBooleanValue9, z6, switchColorsM10274a, (Function0) objMo14909L5, mutableInteractionSource5, composer2, (i112 & 896) | 6 | ((i10 >> 6) & 7168));
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier5 = modifier14;
                    z10 = z6;
                    mutableInteractionSource6 = mutableInteractionSource4;
                    switchColors3 = switchColorsM10274a;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10295b(Composer composer3, int i113) {
                            SwitchKt.m10275a(z2, function1, modifier5, z10, mutableInteractionSource6, switchColors3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10295b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    switchColors2 = switchColors;
                    if (composerMo14944y.mo14935p(switchColors2)) {
                    }
                    i5 |= i13;
                } else {
                    switchColors2 = switchColors;
                }
                i5 |= i13;
            } else {
                switchColors2 = switchColors;
            }
            if ((74899 & i5) == 74898) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        z6 = z5;
                        modifier4 = modifier3;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        switchColorsM10274a = SwitchDefaults.f14716a.m10274a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                        i10 = i5 & (-458753);
                    } else {
                        z6 = z5;
                        i10 = i5;
                        modifier4 = modifier3;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        switchColorsM10274a = switchColors2;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        z6 = z5;
                        modifier4 = modifier3;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        switchColorsM10274a = SwitchDefaults.f14716a.m10274a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                        i10 = i5 & (-458753);
                    } else {
                        z6 = z5;
                        i10 = i5;
                        modifier4 = modifier3;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        switchColorsM10274a = switchColors2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(25866825, i10, -1, "androidx.compose.material.Switch (Switch.kt:99)");
                }
                if (mutableInteractionSource4 == null) {
                    composerMo14944y.mo14936q(-1604953567);
                    objMo14909L6 = composerMo14944y.mo14909L();
                    if (objMo14909L6 == Composer.INSTANCE.m14946a()) {
                        objMo14909L6 = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L6);
                    }
                    composerMo14944y.mo14933n();
                    mutableInteractionSource5 = (MutableInteractionSource) objMo14909L6;
                } else {
                    composerMo14944y.mo14936q(779510646);
                    composerMo14944y.mo14933n();
                    mutableInteractionSource5 = mutableInteractionSource4;
                }
                fMo4383D1 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f14724h);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, r15, 2, r15);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                fMo4383D2 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f14728l);
                zMo14939t = composerMo14944y.mo14939t(fMo4383D1) | composerMo14944y.mo14939t(fMo4383D2);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14939t) {
                    final float f110 = 0.0f;
                    objMo14909L2 = new AnchoredDraggableState(Boolean.valueOf(z2), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<Boolean>, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10296b(DraggableAnchorsConfig draggableAnchorsConfig) {
                            draggableAnchorsConfig.m9545a(Boolean.FALSE, f110);
                            draggableAnchorsConfig.m9545a(Boolean.TRUE, fMo4383D1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m10296b((DraggableAnchorsConfig) obj);
                            return Unit.f175455a;
                        }
                    }), new Function1<Float, Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$2
                        /* JADX INFO: renamed from: b */
                        public final Float m10297b(float f111) {
                            return Float.valueOf(f111 * 0.7f);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m10297b(((Number) obj).floatValue());
                        }
                    }, new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(fMo4383D2);
                        }
                    }, f14725i, null, 32, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    final float f111 = 0.0f;
                    objMo14909L2 = new AnchoredDraggableState(Boolean.valueOf(z2), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<Boolean>, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10296b(DraggableAnchorsConfig draggableAnchorsConfig) {
                            draggableAnchorsConfig.m9545a(Boolean.FALSE, f111);
                            draggableAnchorsConfig.m9545a(Boolean.TRUE, fMo4383D1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m10296b((DraggableAnchorsConfig) obj);
                            return Unit.f175455a;
                        }
                    }), new Function1<Float, Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$2
                        /* JADX INFO: renamed from: b */
                        public final Float m10297b(float f112) {
                            return Float.valueOf(f112 * 0.7f);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m10297b(((Number) obj).floatValue());
                        }
                    }, new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(fMo4383D2);
                        }
                    }, f14725i, null, 32, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                anchoredDraggableState = (AnchoredDraggableState) objMo14909L2;
                int i113 = i10 >> 3;
                stateM15832o = SnapshotStateKt.m15832o(function1, composerMo14944y, i113 & 14);
                i11 = i10 & 14;
                stateM15832o2 = SnapshotStateKt.m15832o(Boolean.valueOf(z2), composerMo14944y, i11);
                zMo14935p = composerMo14944y.mo14935p(anchoredDraggableState) | composerMo14944y.mo14935p(stateM15832o2) | composerMo14944y.mo14935p(stateM15832o);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = new SwitchKt$Switch$1$1(anchoredDraggableState, stateM15832o2, stateM15832o, mutableState, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new SwitchKt$Switch$1$1(anchoredDraggableState, stateM15832o2, stateM15832o, mutableState, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                EffectsKt.m15220e(anchoredDraggableState, (Function2) objMo14909L3, composerMo14944y, 0);
                Boolean boolValueOf19 = Boolean.valueOf(z2);
                Boolean boolValueOf110 = Boolean.valueOf(m10276b(mutableState));
                if (i11 == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zMo14935p2 = z7 | composerMo14944y.mo14935p(anchoredDraggableState);
                objMo14909L4 = composerMo14944y.mo14909L();
                if (zMo14935p2) {
                    objMo14909L4 = new SwitchKt$Switch$2$1(z2, anchoredDraggableState, 0);
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new SwitchKt$Switch$2$1(z2, anchoredDraggableState, 0);
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                EffectsKt.m15219d(boolValueOf19, boolValueOf110, (Function2) objMo14909L4, composerMo14944y, i11);
                if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (function1 != null) {
                    modifierM6843a = ToggleableKt.m6843a(Modifier.INSTANCE, z2, mutableInteractionSource5, null, z6, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                } else {
                    modifierM6843a = Modifier.INSTANCE;
                }
                if (function1 != null) {
                    modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                } else {
                    modifierM9728c = Modifier.INSTANCE;
                }
                Modifier modifierMo2732j9 = modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6843a);
                Orientation orientation10 = Orientation.Horizontal;
                if (z6) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                Modifier modifierM9050d10 = AnchoredDraggableKt.m9050d(modifierMo2732j9, anchoredDraggableState, orientation10, z9, z8, mutableInteractionSource5, false);
                Alignment.Companion companion110 = Alignment.INSTANCE;
                Modifier modifierM5470p10 = SizeKt.m5470p(PaddingKt.m5391i(SizeKt.m5452E(modifierM9050d10, companion110.m16913e(), false, 2, 0), f14721e), f14722f, f14723g);
                MeasurePolicy measurePolicyM5080h10 = BoxKt.m5080h(companion110.m16923o(), false);
                composer2 = composerMo14944y;
                iM14891a = ComposablesKt.m14891a(composer2, 0);
                CompositionLocalMap compositionLocalMapMo14923d10 = composer2.mo14923d();
                Modifier modifierM16934e10 = ComposedModifierKt.m16934e(composer2, modifierM5470p10);
                ComposeUiNode.Companion companion111 = ComposeUiNode.INSTANCE;
                function0M19969a = companion111.m19969a();
                if (!(composer2.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composer2.mo14928i();
                if (composer2.mo14943x()) {
                    composer2.mo14915R(function0M19969a);
                } else {
                    composer2.mo14924e();
                }
                composerM15873a = Updater.m15873a(composer2);
                Updater.m15877e(composerM15873a, measurePolicyM5080h10, companion111.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d10, companion111.m19973e());
                function2M19970b = companion111.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e10, companion111.m19972d());
                BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.f7298a;
                boolean zBooleanValue10 = ((Boolean) anchoredDraggableState.m9094x()).booleanValue();
                zMo14935p3 = composer2.mo14935p(anchoredDraggableState);
                objMo14909L5 = composer2.mo14909L();
                if (zMo14935p3) {
                    objMo14909L5 = new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$3$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(anchoredDraggableState.m9080A());
                        }
                    };
                    composer2.mo14902E(objMo14909L5);
                } else {
                    objMo14909L5 = new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$3$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(anchoredDraggableState.m9080A());
                        }
                    };
                    composer2.mo14902E(objMo14909L5);
                }
                Modifier modifier15 = modifier4;
                m10280f(boxScopeInstance10, zBooleanValue10, z6, switchColorsM10274a, (Function0) objMo14909L5, mutableInteractionSource5, composer2, (i113 & 896) | 6 | ((i10 >> 6) & 7168));
                composer2.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier5 = modifier15;
                z10 = z6;
                mutableInteractionSource6 = mutableInteractionSource4;
                switchColors3 = switchColorsM10274a;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        z6 = z5;
                        modifier4 = modifier3;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        switchColorsM10274a = SwitchDefaults.f14716a.m10274a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                        i10 = i5 & (-458753);
                    } else {
                        z6 = z5;
                        i10 = i5;
                        modifier4 = modifier3;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        switchColorsM10274a = switchColors2;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        z6 = z5;
                        modifier4 = modifier3;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        switchColorsM10274a = SwitchDefaults.f14716a.m10274a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                        i10 = i5 & (-458753);
                    } else {
                        z6 = z5;
                        i10 = i5;
                        modifier4 = modifier3;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        switchColorsM10274a = switchColors2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(25866825, i10, -1, "androidx.compose.material.Switch (Switch.kt:99)");
                }
                if (mutableInteractionSource4 == null) {
                    composerMo14944y.mo14936q(-1604953567);
                    objMo14909L6 = composerMo14944y.mo14909L();
                    if (objMo14909L6 == Composer.INSTANCE.m14946a()) {
                        objMo14909L6 = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L6);
                    }
                    composerMo14944y.mo14933n();
                    mutableInteractionSource5 = (MutableInteractionSource) objMo14909L6;
                } else {
                    composerMo14944y.mo14936q(779510646);
                    composerMo14944y.mo14933n();
                    mutableInteractionSource5 = mutableInteractionSource4;
                }
                fMo4383D1 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f14724h);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, r15, 2, r15);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                fMo4383D2 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f14728l);
                zMo14939t = composerMo14944y.mo14939t(fMo4383D1) | composerMo14944y.mo14939t(fMo4383D2);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14939t) {
                    final float f112 = 0.0f;
                    objMo14909L2 = new AnchoredDraggableState(Boolean.valueOf(z2), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<Boolean>, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10296b(DraggableAnchorsConfig draggableAnchorsConfig) {
                            draggableAnchorsConfig.m9545a(Boolean.FALSE, f112);
                            draggableAnchorsConfig.m9545a(Boolean.TRUE, fMo4383D1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m10296b((DraggableAnchorsConfig) obj);
                            return Unit.f175455a;
                        }
                    }), new Function1<Float, Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$2
                        /* JADX INFO: renamed from: b */
                        public final Float m10297b(float f113) {
                            return Float.valueOf(f113 * 0.7f);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m10297b(((Number) obj).floatValue());
                        }
                    }, new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(fMo4383D2);
                        }
                    }, f14725i, null, 32, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    final float f113 = 0.0f;
                    objMo14909L2 = new AnchoredDraggableState(Boolean.valueOf(z2), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<Boolean>, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10296b(DraggableAnchorsConfig draggableAnchorsConfig) {
                            draggableAnchorsConfig.m9545a(Boolean.FALSE, f113);
                            draggableAnchorsConfig.m9545a(Boolean.TRUE, fMo4383D1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m10296b((DraggableAnchorsConfig) obj);
                            return Unit.f175455a;
                        }
                    }), new Function1<Float, Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$2
                        /* JADX INFO: renamed from: b */
                        public final Float m10297b(float f114) {
                            return Float.valueOf(f114 * 0.7f);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m10297b(((Number) obj).floatValue());
                        }
                    }, new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(fMo4383D2);
                        }
                    }, f14725i, null, 32, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                anchoredDraggableState = (AnchoredDraggableState) objMo14909L2;
                int i114 = i10 >> 3;
                stateM15832o = SnapshotStateKt.m15832o(function1, composerMo14944y, i114 & 14);
                i11 = i10 & 14;
                stateM15832o2 = SnapshotStateKt.m15832o(Boolean.valueOf(z2), composerMo14944y, i11);
                zMo14935p = composerMo14944y.mo14935p(anchoredDraggableState) | composerMo14944y.mo14935p(stateM15832o2) | composerMo14944y.mo14935p(stateM15832o);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = new SwitchKt$Switch$1$1(anchoredDraggableState, stateM15832o2, stateM15832o, mutableState, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new SwitchKt$Switch$1$1(anchoredDraggableState, stateM15832o2, stateM15832o, mutableState, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                EffectsKt.m15220e(anchoredDraggableState, (Function2) objMo14909L3, composerMo14944y, 0);
                Boolean boolValueOf111 = Boolean.valueOf(z2);
                Boolean boolValueOf112 = Boolean.valueOf(m10276b(mutableState));
                if (i11 == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zMo14935p2 = z7 | composerMo14944y.mo14935p(anchoredDraggableState);
                objMo14909L4 = composerMo14944y.mo14909L();
                if (zMo14935p2) {
                    objMo14909L4 = new SwitchKt$Switch$2$1(z2, anchoredDraggableState, 0);
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new SwitchKt$Switch$2$1(z2, anchoredDraggableState, 0);
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                EffectsKt.m15219d(boolValueOf111, boolValueOf112, (Function2) objMo14909L4, composerMo14944y, i11);
                if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (function1 != null) {
                    modifierM6843a = ToggleableKt.m6843a(Modifier.INSTANCE, z2, mutableInteractionSource5, null, z6, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                } else {
                    modifierM6843a = Modifier.INSTANCE;
                }
                if (function1 != null) {
                    modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                } else {
                    modifierM9728c = Modifier.INSTANCE;
                }
                Modifier modifierMo2732j10 = modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6843a);
                Orientation orientation11 = Orientation.Horizontal;
                if (z6) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                Modifier modifierM9050d11 = AnchoredDraggableKt.m9050d(modifierMo2732j10, anchoredDraggableState, orientation11, z9, z8, mutableInteractionSource5, false);
                Alignment.Companion companion112 = Alignment.INSTANCE;
                Modifier modifierM5470p11 = SizeKt.m5470p(PaddingKt.m5391i(SizeKt.m5452E(modifierM9050d11, companion112.m16913e(), false, 2, 0), f14721e), f14722f, f14723g);
                MeasurePolicy measurePolicyM5080h11 = BoxKt.m5080h(companion112.m16923o(), false);
                composer2 = composerMo14944y;
                iM14891a = ComposablesKt.m14891a(composer2, 0);
                CompositionLocalMap compositionLocalMapMo14923d11 = composer2.mo14923d();
                Modifier modifierM16934e11 = ComposedModifierKt.m16934e(composer2, modifierM5470p11);
                ComposeUiNode.Companion companion113 = ComposeUiNode.INSTANCE;
                function0M19969a = companion113.m19969a();
                if (!(composer2.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composer2.mo14928i();
                if (composer2.mo14943x()) {
                    composer2.mo14915R(function0M19969a);
                } else {
                    composer2.mo14924e();
                }
                composerM15873a = Updater.m15873a(composer2);
                Updater.m15877e(composerM15873a, measurePolicyM5080h11, companion113.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d11, companion113.m19973e());
                function2M19970b = companion113.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e11, companion113.m19972d());
                BoxScopeInstance boxScopeInstance11 = BoxScopeInstance.f7298a;
                boolean zBooleanValue11 = ((Boolean) anchoredDraggableState.m9094x()).booleanValue();
                zMo14935p3 = composer2.mo14935p(anchoredDraggableState);
                objMo14909L5 = composer2.mo14909L();
                if (zMo14935p3) {
                    objMo14909L5 = new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$3$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(anchoredDraggableState.m9080A());
                        }
                    };
                    composer2.mo14902E(objMo14909L5);
                } else {
                    objMo14909L5 = new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$3$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(anchoredDraggableState.m9080A());
                        }
                    };
                    composer2.mo14902E(objMo14909L5);
                }
                Modifier modifier16 = modifier4;
                m10280f(boxScopeInstance11, zBooleanValue11, z6, switchColorsM10274a, (Function0) objMo14909L5, mutableInteractionSource5, composer2, (i114 & 896) | 6 | ((i10 >> 6) & 7168));
                composer2.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier5 = modifier16;
                z10 = z6;
                mutableInteractionSource6 = mutableInteractionSource4;
                switchColors3 = switchColorsM10274a;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10295b(Composer composer3, int i115) {
                        SwitchKt.m10275a(z2, function1, modifier5, z10, mutableInteractionSource6, switchColors3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10295b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        z4 = z3;
        i8 = i4 & 16;
        if (i8 != 0) {
            if ((i3 & 24576) == 0) {
                mutableInteractionSource2 = mutableInteractionSource;
                if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                    i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i9 = Segment.SIZE;
                }
                i5 |= i9;
            }
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    switchColors2 = switchColors;
                    if (composerMo14944y.mo14935p(switchColors2)) {
                    }
                    i5 |= i13;
                } else {
                    switchColors2 = switchColors;
                }
                i5 |= i13;
            } else {
                switchColors2 = switchColors;
            }
            if ((74899 & i5) == 74898) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        z6 = z5;
                        modifier4 = modifier3;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        switchColorsM10274a = SwitchDefaults.f14716a.m10274a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                        i10 = i5 & (-458753);
                    } else {
                        z6 = z5;
                        i10 = i5;
                        modifier4 = modifier3;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        switchColorsM10274a = switchColors2;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        z6 = z5;
                        modifier4 = modifier3;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        switchColorsM10274a = SwitchDefaults.f14716a.m10274a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                        i10 = i5 & (-458753);
                    } else {
                        z6 = z5;
                        i10 = i5;
                        modifier4 = modifier3;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        switchColorsM10274a = switchColors2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(25866825, i10, -1, "androidx.compose.material.Switch (Switch.kt:99)");
                }
                if (mutableInteractionSource4 == null) {
                    composerMo14944y.mo14936q(-1604953567);
                    objMo14909L6 = composerMo14944y.mo14909L();
                    if (objMo14909L6 == Composer.INSTANCE.m14946a()) {
                        objMo14909L6 = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L6);
                    }
                    composerMo14944y.mo14933n();
                    mutableInteractionSource5 = (MutableInteractionSource) objMo14909L6;
                } else {
                    composerMo14944y.mo14936q(779510646);
                    composerMo14944y.mo14933n();
                    mutableInteractionSource5 = mutableInteractionSource4;
                }
                fMo4383D1 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f14724h);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, r15, 2, r15);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                fMo4383D2 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f14728l);
                zMo14939t = composerMo14944y.mo14939t(fMo4383D1) | composerMo14944y.mo14939t(fMo4383D2);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14939t) {
                    final float f114 = 0.0f;
                    objMo14909L2 = new AnchoredDraggableState(Boolean.valueOf(z2), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<Boolean>, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10296b(DraggableAnchorsConfig draggableAnchorsConfig) {
                            draggableAnchorsConfig.m9545a(Boolean.FALSE, f114);
                            draggableAnchorsConfig.m9545a(Boolean.TRUE, fMo4383D1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m10296b((DraggableAnchorsConfig) obj);
                            return Unit.f175455a;
                        }
                    }), new Function1<Float, Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$2
                        /* JADX INFO: renamed from: b */
                        public final Float m10297b(float f115) {
                            return Float.valueOf(f115 * 0.7f);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m10297b(((Number) obj).floatValue());
                        }
                    }, new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(fMo4383D2);
                        }
                    }, f14725i, null, 32, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    final float f115 = 0.0f;
                    objMo14909L2 = new AnchoredDraggableState(Boolean.valueOf(z2), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<Boolean>, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10296b(DraggableAnchorsConfig draggableAnchorsConfig) {
                            draggableAnchorsConfig.m9545a(Boolean.FALSE, f115);
                            draggableAnchorsConfig.m9545a(Boolean.TRUE, fMo4383D1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m10296b((DraggableAnchorsConfig) obj);
                            return Unit.f175455a;
                        }
                    }), new Function1<Float, Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$2
                        /* JADX INFO: renamed from: b */
                        public final Float m10297b(float f116) {
                            return Float.valueOf(f116 * 0.7f);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m10297b(((Number) obj).floatValue());
                        }
                    }, new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(fMo4383D2);
                        }
                    }, f14725i, null, 32, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                anchoredDraggableState = (AnchoredDraggableState) objMo14909L2;
                int i115 = i10 >> 3;
                stateM15832o = SnapshotStateKt.m15832o(function1, composerMo14944y, i115 & 14);
                i11 = i10 & 14;
                stateM15832o2 = SnapshotStateKt.m15832o(Boolean.valueOf(z2), composerMo14944y, i11);
                zMo14935p = composerMo14944y.mo14935p(anchoredDraggableState) | composerMo14944y.mo14935p(stateM15832o2) | composerMo14944y.mo14935p(stateM15832o);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = new SwitchKt$Switch$1$1(anchoredDraggableState, stateM15832o2, stateM15832o, mutableState, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new SwitchKt$Switch$1$1(anchoredDraggableState, stateM15832o2, stateM15832o, mutableState, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                EffectsKt.m15220e(anchoredDraggableState, (Function2) objMo14909L3, composerMo14944y, 0);
                Boolean boolValueOf113 = Boolean.valueOf(z2);
                Boolean boolValueOf114 = Boolean.valueOf(m10276b(mutableState));
                if (i11 == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zMo14935p2 = z7 | composerMo14944y.mo14935p(anchoredDraggableState);
                objMo14909L4 = composerMo14944y.mo14909L();
                if (zMo14935p2) {
                    objMo14909L4 = new SwitchKt$Switch$2$1(z2, anchoredDraggableState, 0);
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new SwitchKt$Switch$2$1(z2, anchoredDraggableState, 0);
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                EffectsKt.m15219d(boolValueOf113, boolValueOf114, (Function2) objMo14909L4, composerMo14944y, i11);
                if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (function1 != null) {
                    modifierM6843a = ToggleableKt.m6843a(Modifier.INSTANCE, z2, mutableInteractionSource5, null, z6, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                } else {
                    modifierM6843a = Modifier.INSTANCE;
                }
                if (function1 != null) {
                    modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                } else {
                    modifierM9728c = Modifier.INSTANCE;
                }
                Modifier modifierMo2732j11 = modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6843a);
                Orientation orientation12 = Orientation.Horizontal;
                if (z6) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                Modifier modifierM9050d12 = AnchoredDraggableKt.m9050d(modifierMo2732j11, anchoredDraggableState, orientation12, z9, z8, mutableInteractionSource5, false);
                Alignment.Companion companion114 = Alignment.INSTANCE;
                Modifier modifierM5470p12 = SizeKt.m5470p(PaddingKt.m5391i(SizeKt.m5452E(modifierM9050d12, companion114.m16913e(), false, 2, 0), f14721e), f14722f, f14723g);
                MeasurePolicy measurePolicyM5080h12 = BoxKt.m5080h(companion114.m16923o(), false);
                composer2 = composerMo14944y;
                iM14891a = ComposablesKt.m14891a(composer2, 0);
                CompositionLocalMap compositionLocalMapMo14923d12 = composer2.mo14923d();
                Modifier modifierM16934e12 = ComposedModifierKt.m16934e(composer2, modifierM5470p12);
                ComposeUiNode.Companion companion115 = ComposeUiNode.INSTANCE;
                function0M19969a = companion115.m19969a();
                if (!(composer2.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composer2.mo14928i();
                if (composer2.mo14943x()) {
                    composer2.mo14915R(function0M19969a);
                } else {
                    composer2.mo14924e();
                }
                composerM15873a = Updater.m15873a(composer2);
                Updater.m15877e(composerM15873a, measurePolicyM5080h12, companion115.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d12, companion115.m19973e());
                function2M19970b = companion115.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e12, companion115.m19972d());
                BoxScopeInstance boxScopeInstance12 = BoxScopeInstance.f7298a;
                boolean zBooleanValue12 = ((Boolean) anchoredDraggableState.m9094x()).booleanValue();
                zMo14935p3 = composer2.mo14935p(anchoredDraggableState);
                objMo14909L5 = composer2.mo14909L();
                if (zMo14935p3) {
                    objMo14909L5 = new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$3$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(anchoredDraggableState.m9080A());
                        }
                    };
                    composer2.mo14902E(objMo14909L5);
                } else {
                    objMo14909L5 = new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$3$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(anchoredDraggableState.m9080A());
                        }
                    };
                    composer2.mo14902E(objMo14909L5);
                }
                Modifier modifier17 = modifier4;
                m10280f(boxScopeInstance12, zBooleanValue12, z6, switchColorsM10274a, (Function0) objMo14909L5, mutableInteractionSource5, composer2, (i115 & 896) | 6 | ((i10 >> 6) & 7168));
                composer2.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier5 = modifier17;
                z10 = z6;
                mutableInteractionSource6 = mutableInteractionSource4;
                switchColors3 = switchColorsM10274a;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        z6 = z5;
                        modifier4 = modifier3;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        switchColorsM10274a = SwitchDefaults.f14716a.m10274a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                        i10 = i5 & (-458753);
                    } else {
                        z6 = z5;
                        i10 = i5;
                        modifier4 = modifier3;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        switchColorsM10274a = switchColors2;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        z6 = z5;
                        modifier4 = modifier3;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        switchColorsM10274a = SwitchDefaults.f14716a.m10274a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                        i10 = i5 & (-458753);
                    } else {
                        z6 = z5;
                        i10 = i5;
                        modifier4 = modifier3;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        switchColorsM10274a = switchColors2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(25866825, i10, -1, "androidx.compose.material.Switch (Switch.kt:99)");
                }
                if (mutableInteractionSource4 == null) {
                    composerMo14944y.mo14936q(-1604953567);
                    objMo14909L6 = composerMo14944y.mo14909L();
                    if (objMo14909L6 == Composer.INSTANCE.m14946a()) {
                        objMo14909L6 = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L6);
                    }
                    composerMo14944y.mo14933n();
                    mutableInteractionSource5 = (MutableInteractionSource) objMo14909L6;
                } else {
                    composerMo14944y.mo14936q(779510646);
                    composerMo14944y.mo14933n();
                    mutableInteractionSource5 = mutableInteractionSource4;
                }
                fMo4383D1 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f14724h);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, r15, 2, r15);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                fMo4383D2 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f14728l);
                zMo14939t = composerMo14944y.mo14939t(fMo4383D1) | composerMo14944y.mo14939t(fMo4383D2);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14939t) {
                    final float f116 = 0.0f;
                    objMo14909L2 = new AnchoredDraggableState(Boolean.valueOf(z2), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<Boolean>, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10296b(DraggableAnchorsConfig draggableAnchorsConfig) {
                            draggableAnchorsConfig.m9545a(Boolean.FALSE, f116);
                            draggableAnchorsConfig.m9545a(Boolean.TRUE, fMo4383D1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m10296b((DraggableAnchorsConfig) obj);
                            return Unit.f175455a;
                        }
                    }), new Function1<Float, Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$2
                        /* JADX INFO: renamed from: b */
                        public final Float m10297b(float f117) {
                            return Float.valueOf(f117 * 0.7f);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m10297b(((Number) obj).floatValue());
                        }
                    }, new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(fMo4383D2);
                        }
                    }, f14725i, null, 32, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    final float f117 = 0.0f;
                    objMo14909L2 = new AnchoredDraggableState(Boolean.valueOf(z2), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<Boolean>, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10296b(DraggableAnchorsConfig draggableAnchorsConfig) {
                            draggableAnchorsConfig.m9545a(Boolean.FALSE, f117);
                            draggableAnchorsConfig.m9545a(Boolean.TRUE, fMo4383D1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m10296b((DraggableAnchorsConfig) obj);
                            return Unit.f175455a;
                        }
                    }), new Function1<Float, Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$2
                        /* JADX INFO: renamed from: b */
                        public final Float m10297b(float f118) {
                            return Float.valueOf(f118 * 0.7f);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return m10297b(((Number) obj).floatValue());
                        }
                    }, new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(fMo4383D2);
                        }
                    }, f14725i, null, 32, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                anchoredDraggableState = (AnchoredDraggableState) objMo14909L2;
                int i116 = i10 >> 3;
                stateM15832o = SnapshotStateKt.m15832o(function1, composerMo14944y, i116 & 14);
                i11 = i10 & 14;
                stateM15832o2 = SnapshotStateKt.m15832o(Boolean.valueOf(z2), composerMo14944y, i11);
                zMo14935p = composerMo14944y.mo14935p(anchoredDraggableState) | composerMo14944y.mo14935p(stateM15832o2) | composerMo14944y.mo14935p(stateM15832o);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = new SwitchKt$Switch$1$1(anchoredDraggableState, stateM15832o2, stateM15832o, mutableState, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new SwitchKt$Switch$1$1(anchoredDraggableState, stateM15832o2, stateM15832o, mutableState, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                EffectsKt.m15220e(anchoredDraggableState, (Function2) objMo14909L3, composerMo14944y, 0);
                Boolean boolValueOf115 = Boolean.valueOf(z2);
                Boolean boolValueOf116 = Boolean.valueOf(m10276b(mutableState));
                if (i11 == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zMo14935p2 = z7 | composerMo14944y.mo14935p(anchoredDraggableState);
                objMo14909L4 = composerMo14944y.mo14909L();
                if (zMo14935p2) {
                    objMo14909L4 = new SwitchKt$Switch$2$1(z2, anchoredDraggableState, 0);
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new SwitchKt$Switch$2$1(z2, anchoredDraggableState, 0);
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                EffectsKt.m15219d(boolValueOf115, boolValueOf116, (Function2) objMo14909L4, composerMo14944y, i11);
                if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (function1 != null) {
                    modifierM6843a = ToggleableKt.m6843a(Modifier.INSTANCE, z2, mutableInteractionSource5, null, z6, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                } else {
                    modifierM6843a = Modifier.INSTANCE;
                }
                if (function1 != null) {
                    modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                } else {
                    modifierM9728c = Modifier.INSTANCE;
                }
                Modifier modifierMo2732j12 = modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6843a);
                Orientation orientation13 = Orientation.Horizontal;
                if (z6) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                Modifier modifierM9050d13 = AnchoredDraggableKt.m9050d(modifierMo2732j12, anchoredDraggableState, orientation13, z9, z8, mutableInteractionSource5, false);
                Alignment.Companion companion116 = Alignment.INSTANCE;
                Modifier modifierM5470p13 = SizeKt.m5470p(PaddingKt.m5391i(SizeKt.m5452E(modifierM9050d13, companion116.m16913e(), false, 2, 0), f14721e), f14722f, f14723g);
                MeasurePolicy measurePolicyM5080h13 = BoxKt.m5080h(companion116.m16923o(), false);
                composer2 = composerMo14944y;
                iM14891a = ComposablesKt.m14891a(composer2, 0);
                CompositionLocalMap compositionLocalMapMo14923d13 = composer2.mo14923d();
                Modifier modifierM16934e13 = ComposedModifierKt.m16934e(composer2, modifierM5470p13);
                ComposeUiNode.Companion companion117 = ComposeUiNode.INSTANCE;
                function0M19969a = companion117.m19969a();
                if (!(composer2.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composer2.mo14928i();
                if (composer2.mo14943x()) {
                    composer2.mo14915R(function0M19969a);
                } else {
                    composer2.mo14924e();
                }
                composerM15873a = Updater.m15873a(composer2);
                Updater.m15877e(composerM15873a, measurePolicyM5080h13, companion117.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d13, companion117.m19973e());
                function2M19970b = companion117.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e13, companion117.m19972d());
                BoxScopeInstance boxScopeInstance13 = BoxScopeInstance.f7298a;
                boolean zBooleanValue13 = ((Boolean) anchoredDraggableState.m9094x()).booleanValue();
                zMo14935p3 = composer2.mo14935p(anchoredDraggableState);
                objMo14909L5 = composer2.mo14909L();
                if (zMo14935p3) {
                    objMo14909L5 = new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$3$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(anchoredDraggableState.m9080A());
                        }
                    };
                    composer2.mo14902E(objMo14909L5);
                } else {
                    objMo14909L5 = new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$3$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return Float.valueOf(anchoredDraggableState.m9080A());
                        }
                    };
                    composer2.mo14902E(objMo14909L5);
                }
                Modifier modifier18 = modifier4;
                m10280f(boxScopeInstance13, zBooleanValue13, z6, switchColorsM10274a, (Function0) objMo14909L5, mutableInteractionSource5, composer2, (i116 & 896) | 6 | ((i10 >> 6) & 7168));
                composer2.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier5 = modifier18;
                z10 = z6;
                mutableInteractionSource6 = mutableInteractionSource4;
                switchColors3 = switchColorsM10274a;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10295b(Composer composer3, int i117) {
                        SwitchKt.m10275a(z2, function1, modifier5, z10, mutableInteractionSource6, switchColors3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10295b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        mutableInteractionSource2 = mutableInteractionSource;
        if ((196608 & i3) == 0) {
            if ((i4 & 32) == 0) {
                switchColors2 = switchColors;
                if (composerMo14944y.mo14935p(switchColors2)) {
                }
                i5 |= i13;
            } else {
                switchColors2 = switchColors;
            }
            i5 |= i13;
        } else {
            switchColors2 = switchColors;
        }
        if ((74899 & i5) == 74898) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                if (i8 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if ((i4 & 32) != 0) {
                    z6 = z5;
                    modifier4 = modifier3;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    switchColorsM10274a = SwitchDefaults.f14716a.m10274a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                    i10 = i5 & (-458753);
                } else {
                    z6 = z5;
                    i10 = i5;
                    modifier4 = modifier3;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    switchColorsM10274a = switchColors2;
                }
            } else {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                if (i8 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if ((i4 & 32) != 0) {
                    z6 = z5;
                    modifier4 = modifier3;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    switchColorsM10274a = SwitchDefaults.f14716a.m10274a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                    i10 = i5 & (-458753);
                } else {
                    z6 = z5;
                    i10 = i5;
                    modifier4 = modifier3;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    switchColorsM10274a = switchColors2;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(25866825, i10, -1, "androidx.compose.material.Switch (Switch.kt:99)");
            }
            if (mutableInteractionSource4 == null) {
                composerMo14944y.mo14936q(-1604953567);
                objMo14909L6 = composerMo14944y.mo14909L();
                if (objMo14909L6 == Composer.INSTANCE.m14946a()) {
                    objMo14909L6 = InteractionSourceKt.m4968a();
                    composerMo14944y.mo14902E(objMo14909L6);
                }
                composerMo14944y.mo14933n();
                mutableInteractionSource5 = (MutableInteractionSource) objMo14909L6;
            } else {
                composerMo14944y.mo14936q(779510646);
                composerMo14944y.mo14933n();
                mutableInteractionSource5 = mutableInteractionSource4;
            }
            fMo4383D1 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f14724h);
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, r15, 2, r15);
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableState = (MutableState) objMo14909L;
            fMo4383D2 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f14728l);
            zMo14939t = composerMo14944y.mo14939t(fMo4383D1) | composerMo14944y.mo14939t(fMo4383D2);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14939t) {
                final float f118 = 0.0f;
                objMo14909L2 = new AnchoredDraggableState(Boolean.valueOf(z2), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<Boolean>, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10296b(DraggableAnchorsConfig draggableAnchorsConfig) {
                        draggableAnchorsConfig.m9545a(Boolean.FALSE, f118);
                        draggableAnchorsConfig.m9545a(Boolean.TRUE, fMo4383D1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m10296b((DraggableAnchorsConfig) obj);
                        return Unit.f175455a;
                    }
                }), new Function1<Float, Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$2
                    /* JADX INFO: renamed from: b */
                    public final Float m10297b(float f119) {
                        return Float.valueOf(f119 * 0.7f);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m10297b(((Number) obj).floatValue());
                    }
                }, new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return Float.valueOf(fMo4383D2);
                    }
                }, f14725i, null, 32, null);
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                final float f119 = 0.0f;
                objMo14909L2 = new AnchoredDraggableState(Boolean.valueOf(z2), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<Boolean>, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10296b(DraggableAnchorsConfig draggableAnchorsConfig) {
                        draggableAnchorsConfig.m9545a(Boolean.FALSE, f119);
                        draggableAnchorsConfig.m9545a(Boolean.TRUE, fMo4383D1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m10296b((DraggableAnchorsConfig) obj);
                        return Unit.f175455a;
                    }
                }), new Function1<Float, Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$2
                    /* JADX INFO: renamed from: b */
                    public final Float m10297b(float f1110) {
                        return Float.valueOf(f1110 * 0.7f);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m10297b(((Number) obj).floatValue());
                    }
                }, new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return Float.valueOf(fMo4383D2);
                    }
                }, f14725i, null, 32, null);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            anchoredDraggableState = (AnchoredDraggableState) objMo14909L2;
            int i117 = i10 >> 3;
            stateM15832o = SnapshotStateKt.m15832o(function1, composerMo14944y, i117 & 14);
            i11 = i10 & 14;
            stateM15832o2 = SnapshotStateKt.m15832o(Boolean.valueOf(z2), composerMo14944y, i11);
            zMo14935p = composerMo14944y.mo14935p(anchoredDraggableState) | composerMo14944y.mo14935p(stateM15832o2) | composerMo14944y.mo14935p(stateM15832o);
            objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L3 = new SwitchKt$Switch$1$1(anchoredDraggableState, stateM15832o2, stateM15832o, mutableState, null);
                composerMo14944y.mo14902E(objMo14909L3);
            } else {
                objMo14909L3 = new SwitchKt$Switch$1$1(anchoredDraggableState, stateM15832o2, stateM15832o, mutableState, null);
                composerMo14944y.mo14902E(objMo14909L3);
            }
            EffectsKt.m15220e(anchoredDraggableState, (Function2) objMo14909L3, composerMo14944y, 0);
            Boolean boolValueOf117 = Boolean.valueOf(z2);
            Boolean boolValueOf118 = Boolean.valueOf(m10276b(mutableState));
            if (i11 == 4) {
                z7 = true;
            } else {
                z7 = false;
            }
            zMo14935p2 = z7 | composerMo14944y.mo14935p(anchoredDraggableState);
            objMo14909L4 = composerMo14944y.mo14909L();
            if (zMo14935p2) {
                objMo14909L4 = new SwitchKt$Switch$2$1(z2, anchoredDraggableState, 0);
                composerMo14944y.mo14902E(objMo14909L4);
            } else {
                objMo14909L4 = new SwitchKt$Switch$2$1(z2, anchoredDraggableState, 0);
                composerMo14944y.mo14902E(objMo14909L4);
            }
            EffectsKt.m15219d(boolValueOf117, boolValueOf118, (Function2) objMo14909L4, composerMo14944y, i11);
            if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (function1 != null) {
                modifierM6843a = ToggleableKt.m6843a(Modifier.INSTANCE, z2, mutableInteractionSource5, null, z6, Role.m21687h(Role.INSTANCE.m21699f()), function1);
            } else {
                modifierM6843a = Modifier.INSTANCE;
            }
            if (function1 != null) {
                modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
            } else {
                modifierM9728c = Modifier.INSTANCE;
            }
            Modifier modifierMo2732j13 = modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6843a);
            Orientation orientation14 = Orientation.Horizontal;
            if (z6) {
                z9 = false;
            } else {
                z9 = false;
            }
            Modifier modifierM9050d14 = AnchoredDraggableKt.m9050d(modifierMo2732j13, anchoredDraggableState, orientation14, z9, z8, mutableInteractionSource5, false);
            Alignment.Companion companion118 = Alignment.INSTANCE;
            Modifier modifierM5470p14 = SizeKt.m5470p(PaddingKt.m5391i(SizeKt.m5452E(modifierM9050d14, companion118.m16913e(), false, 2, 0), f14721e), f14722f, f14723g);
            MeasurePolicy measurePolicyM5080h14 = BoxKt.m5080h(companion118.m16923o(), false);
            composer2 = composerMo14944y;
            iM14891a = ComposablesKt.m14891a(composer2, 0);
            CompositionLocalMap compositionLocalMapMo14923d14 = composer2.mo14923d();
            Modifier modifierM16934e14 = ComposedModifierKt.m16934e(composer2, modifierM5470p14);
            ComposeUiNode.Companion companion119 = ComposeUiNode.INSTANCE;
            function0M19969a = companion119.m19969a();
            if (!(composer2.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composer2.mo14928i();
            if (composer2.mo14943x()) {
                composer2.mo14915R(function0M19969a);
            } else {
                composer2.mo14924e();
            }
            composerM15873a = Updater.m15873a(composer2);
            Updater.m15877e(composerM15873a, measurePolicyM5080h14, companion119.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d14, companion119.m19973e());
            function2M19970b = companion119.m19970b();
            if (composerM15873a.mo14943x()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e14, companion119.m19972d());
            BoxScopeInstance boxScopeInstance14 = BoxScopeInstance.f7298a;
            boolean zBooleanValue14 = ((Boolean) anchoredDraggableState.m9094x()).booleanValue();
            zMo14935p3 = composer2.mo14935p(anchoredDraggableState);
            objMo14909L5 = composer2.mo14909L();
            if (zMo14935p3) {
                objMo14909L5 = new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$3$1$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return Float.valueOf(anchoredDraggableState.m9080A());
                    }
                };
                composer2.mo14902E(objMo14909L5);
            } else {
                objMo14909L5 = new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$3$1$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return Float.valueOf(anchoredDraggableState.m9080A());
                    }
                };
                composer2.mo14902E(objMo14909L5);
            }
            Modifier modifier19 = modifier4;
            m10280f(boxScopeInstance14, zBooleanValue14, z6, switchColorsM10274a, (Function0) objMo14909L5, mutableInteractionSource5, composer2, (i117 & 896) | 6 | ((i10 >> 6) & 7168));
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier5 = modifier19;
            z10 = z6;
            mutableInteractionSource6 = mutableInteractionSource4;
            switchColors3 = switchColorsM10274a;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                if (i8 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if ((i4 & 32) != 0) {
                    z6 = z5;
                    modifier4 = modifier3;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    switchColorsM10274a = SwitchDefaults.f14716a.m10274a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                    i10 = i5 & (-458753);
                } else {
                    z6 = z5;
                    i10 = i5;
                    modifier4 = modifier3;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    switchColorsM10274a = switchColors2;
                }
            } else {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                if (i8 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if ((i4 & 32) != 0) {
                    z6 = z5;
                    modifier4 = modifier3;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    switchColorsM10274a = SwitchDefaults.f14716a.m10274a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerMo14944y, 0, 6, 1023);
                    i10 = i5 & (-458753);
                } else {
                    z6 = z5;
                    i10 = i5;
                    modifier4 = modifier3;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    switchColorsM10274a = switchColors2;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(25866825, i10, -1, "androidx.compose.material.Switch (Switch.kt:99)");
            }
            if (mutableInteractionSource4 == null) {
                composerMo14944y.mo14936q(-1604953567);
                objMo14909L6 = composerMo14944y.mo14909L();
                if (objMo14909L6 == Composer.INSTANCE.m14946a()) {
                    objMo14909L6 = InteractionSourceKt.m4968a();
                    composerMo14944y.mo14902E(objMo14909L6);
                }
                composerMo14944y.mo14933n();
                mutableInteractionSource5 = (MutableInteractionSource) objMo14909L6;
            } else {
                composerMo14944y.mo14936q(779510646);
                composerMo14944y.mo14933n();
                mutableInteractionSource5 = mutableInteractionSource4;
            }
            fMo4383D1 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f14724h);
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, r15, 2, r15);
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableState = (MutableState) objMo14909L;
            fMo4383D2 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f14728l);
            zMo14939t = composerMo14944y.mo14939t(fMo4383D1) | composerMo14944y.mo14939t(fMo4383D2);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14939t) {
                final float f1110 = 0.0f;
                objMo14909L2 = new AnchoredDraggableState(Boolean.valueOf(z2), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<Boolean>, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10296b(DraggableAnchorsConfig draggableAnchorsConfig) {
                        draggableAnchorsConfig.m9545a(Boolean.FALSE, f1110);
                        draggableAnchorsConfig.m9545a(Boolean.TRUE, fMo4383D1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m10296b((DraggableAnchorsConfig) obj);
                        return Unit.f175455a;
                    }
                }), new Function1<Float, Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$2
                    /* JADX INFO: renamed from: b */
                    public final Float m10297b(float f1111) {
                        return Float.valueOf(f1111 * 0.7f);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m10297b(((Number) obj).floatValue());
                    }
                }, new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return Float.valueOf(fMo4383D2);
                    }
                }, f14725i, null, 32, null);
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                final float f1111 = 0.0f;
                objMo14909L2 = new AnchoredDraggableState(Boolean.valueOf(z2), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<Boolean>, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10296b(DraggableAnchorsConfig draggableAnchorsConfig) {
                        draggableAnchorsConfig.m9545a(Boolean.FALSE, f1111);
                        draggableAnchorsConfig.m9545a(Boolean.TRUE, fMo4383D1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m10296b((DraggableAnchorsConfig) obj);
                        return Unit.f175455a;
                    }
                }), new Function1<Float, Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$2
                    /* JADX INFO: renamed from: b */
                    public final Float m10297b(float f1112) {
                        return Float.valueOf(f1112 * 0.7f);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return m10297b(((Number) obj).floatValue());
                    }
                }, new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$anchoredDraggableState$1$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return Float.valueOf(fMo4383D2);
                    }
                }, f14725i, null, 32, null);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            anchoredDraggableState = (AnchoredDraggableState) objMo14909L2;
            int i118 = i10 >> 3;
            stateM15832o = SnapshotStateKt.m15832o(function1, composerMo14944y, i118 & 14);
            i11 = i10 & 14;
            stateM15832o2 = SnapshotStateKt.m15832o(Boolean.valueOf(z2), composerMo14944y, i11);
            zMo14935p = composerMo14944y.mo14935p(anchoredDraggableState) | composerMo14944y.mo14935p(stateM15832o2) | composerMo14944y.mo14935p(stateM15832o);
            objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L3 = new SwitchKt$Switch$1$1(anchoredDraggableState, stateM15832o2, stateM15832o, mutableState, null);
                composerMo14944y.mo14902E(objMo14909L3);
            } else {
                objMo14909L3 = new SwitchKt$Switch$1$1(anchoredDraggableState, stateM15832o2, stateM15832o, mutableState, null);
                composerMo14944y.mo14902E(objMo14909L3);
            }
            EffectsKt.m15220e(anchoredDraggableState, (Function2) objMo14909L3, composerMo14944y, 0);
            Boolean boolValueOf119 = Boolean.valueOf(z2);
            Boolean boolValueOf1110 = Boolean.valueOf(m10276b(mutableState));
            if (i11 == 4) {
                z7 = true;
            } else {
                z7 = false;
            }
            zMo14935p2 = z7 | composerMo14944y.mo14935p(anchoredDraggableState);
            objMo14909L4 = composerMo14944y.mo14909L();
            if (zMo14935p2) {
                objMo14909L4 = new SwitchKt$Switch$2$1(z2, anchoredDraggableState, 0);
                composerMo14944y.mo14902E(objMo14909L4);
            } else {
                objMo14909L4 = new SwitchKt$Switch$2$1(z2, anchoredDraggableState, 0);
                composerMo14944y.mo14902E(objMo14909L4);
            }
            EffectsKt.m15219d(boolValueOf119, boolValueOf1110, (Function2) objMo14909L4, composerMo14944y, i11);
            if (composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (function1 != null) {
                modifierM6843a = ToggleableKt.m6843a(Modifier.INSTANCE, z2, mutableInteractionSource5, null, z6, Role.m21687h(Role.INSTANCE.m21699f()), function1);
            } else {
                modifierM6843a = Modifier.INSTANCE;
            }
            if (function1 != null) {
                modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
            } else {
                modifierM9728c = Modifier.INSTANCE;
            }
            Modifier modifierMo2732j14 = modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6843a);
            Orientation orientation15 = Orientation.Horizontal;
            if (z6) {
                z9 = false;
            } else {
                z9 = false;
            }
            Modifier modifierM9050d15 = AnchoredDraggableKt.m9050d(modifierMo2732j14, anchoredDraggableState, orientation15, z9, z8, mutableInteractionSource5, false);
            Alignment.Companion companion1110 = Alignment.INSTANCE;
            Modifier modifierM5470p15 = SizeKt.m5470p(PaddingKt.m5391i(SizeKt.m5452E(modifierM9050d15, companion1110.m16913e(), false, 2, 0), f14721e), f14722f, f14723g);
            MeasurePolicy measurePolicyM5080h15 = BoxKt.m5080h(companion1110.m16923o(), false);
            composer2 = composerMo14944y;
            iM14891a = ComposablesKt.m14891a(composer2, 0);
            CompositionLocalMap compositionLocalMapMo14923d15 = composer2.mo14923d();
            Modifier modifierM16934e15 = ComposedModifierKt.m16934e(composer2, modifierM5470p15);
            ComposeUiNode.Companion companion1111 = ComposeUiNode.INSTANCE;
            function0M19969a = companion1111.m19969a();
            if (!(composer2.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composer2.mo14928i();
            if (composer2.mo14943x()) {
                composer2.mo14915R(function0M19969a);
            } else {
                composer2.mo14924e();
            }
            composerM15873a = Updater.m15873a(composer2);
            Updater.m15877e(composerM15873a, measurePolicyM5080h15, companion1111.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d15, companion1111.m19973e());
            function2M19970b = companion1111.m19970b();
            if (composerM15873a.mo14943x()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e15, companion1111.m19972d());
            BoxScopeInstance boxScopeInstance15 = BoxScopeInstance.f7298a;
            boolean zBooleanValue15 = ((Boolean) anchoredDraggableState.m9094x()).booleanValue();
            zMo14935p3 = composer2.mo14935p(anchoredDraggableState);
            objMo14909L5 = composer2.mo14909L();
            if (zMo14935p3) {
                objMo14909L5 = new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$3$1$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return Float.valueOf(anchoredDraggableState.m9080A());
                    }
                };
                composer2.mo14902E(objMo14909L5);
            } else {
                objMo14909L5 = new Function0<Float>() { // from class: androidx.compose.material.SwitchKt$Switch$3$1$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return Float.valueOf(anchoredDraggableState.m9080A());
                    }
                };
                composer2.mo14902E(objMo14909L5);
            }
            Modifier modifier110 = modifier4;
            m10280f(boxScopeInstance15, zBooleanValue15, z6, switchColorsM10274a, (Function0) objMo14909L5, mutableInteractionSource5, composer2, (i118 & 896) | 6 | ((i10 >> 6) & 7168));
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier5 = modifier110;
            z10 = z6;
            mutableInteractionSource6 = mutableInteractionSource4;
            switchColors3 = switchColorsM10274a;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SwitchKt$Switch$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10295b(Composer composer3, int i119) {
                    SwitchKt.m10275a(z2, function1, modifier5, z10, mutableInteractionSource6, switchColors3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10295b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final boolean m10276b(MutableState mutableState) {
        return ((Boolean) mutableState.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m10277c(MutableState mutableState, boolean z2) {
        mutableState.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final Function1 m10278d(State state) {
        return (Function1) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final boolean m10279e(State state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m10280f(final BoxScope boxScope, final boolean z2, final boolean z3, final SwitchColors switchColors, final Function0 function0, final InteractionSource interactionSource, Composer composer, final int i3) {
        int i4;
        Modifier.Companion companion;
        long jM10282h;
        Composer composer2;
        Composer composerMo14944y = composer.mo14944y(70908914);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(boxScope) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14938s(z2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14938s(z3) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerMo14944y.mo14935p(switchColors) ? C13781a.f101803n : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerMo14944y.mo14911N(function0) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i3) == 0) {
            i4 |= composerMo14944y.mo14935p(interactionSource) ? 131072 : 65536;
        }
        int i5 = i4;
        if ((74899 & i5) == 74898 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            composer2 = composerMo14944y;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(70908914, i5, -1, "androidx.compose.material.SwitchImpl (Switch.kt:220)");
            }
            Object objMo14909L = composerMo14944y.mo14909L();
            Composer.Companion companion2 = Composer.INSTANCE;
            if (objMo14909L == companion2.m14946a()) {
                objMo14909L = SnapshotStateKt.m15823f();
                composerMo14944y.mo14902E(objMo14909L);
            }
            SnapshotStateList snapshotStateList = (SnapshotStateList) objMo14909L;
            boolean z4 = (458752 & i5) == 131072;
            Object objMo14909L2 = composerMo14944y.mo14909L();
            if (z4 || objMo14909L2 == companion2.m14946a()) {
                objMo14909L2 = new SwitchKt$SwitchImpl$1$1(interactionSource, snapshotStateList, null);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            EffectsKt.m15220e(interactionSource, (Function2) objMo14909L2, composerMo14944y, (i5 >> 15) & 14);
            float f3 = !snapshotStateList.isEmpty() ? f14727k : f14726j;
            int i6 = ((i5 >> 6) & 14) | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i5 >> 3) & 896);
            final State stateMo9504a = switchColors.mo9504a(z3, z2, composerMo14944y, i6);
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Alignment.Companion companion4 = Alignment.INSTANCE;
            Modifier modifierM5460f = SizeKt.m5460f(boxScope.mo5089a(companion3, companion4.m16913e()), 0.0f, 1, null);
            boolean zMo14935p = composerMo14944y.mo14935p(stateMo9504a);
            Object objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14935p || objMo14909L3 == companion2.m14946a()) {
                objMo14909L3 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.SwitchKt$SwitchImpl$2$1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10300b(DrawScope drawScope) {
                        SwitchKt.m10291q(drawScope, SwitchKt.m10281g(stateMo9504a), drawScope.mo4383D1(SwitchKt.m10293s()), drawScope.mo4383D1(SwitchKt.m10292r()));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m10300b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            }
            CanvasKt.m3938b(modifierM5460f, (Function1) objMo14909L3, composerMo14944y, 0);
            State stateMo9505b = switchColors.mo9505b(z3, z2, composerMo14944y, i6);
            ElevationOverlay elevationOverlay = (ElevationOverlay) composerMo14944y.mo14900C(ElevationOverlayKt.m9638d());
            float fM23553h = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f3);
            if (!Color.m17828n(m10282h(stateMo9505b), MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n()) || elevationOverlay == null) {
                companion = companion3;
                composerMo14944y.mo14936q(1478489190);
                composerMo14944y.mo14933n();
                jM10282h = m10282h(stateMo9505b);
            } else {
                composerMo14944y.mo14936q(1478408187);
                companion = companion3;
                jM10282h = elevationOverlay.mo9489a(m10282h(stateMo9505b), fM23553h, composerMo14944y, 0);
                composerMo14944y.mo14933n();
            }
            composer2 = composerMo14944y;
            State stateM3128a = SingleValueAnimationKt.m3128a(jM10282h, null, null, null, composerMo14944y, 0, 14);
            Modifier modifierMo5089a = boxScope.mo5089a(companion, companion4.m16916h());
            boolean z5 = (i5 & 57344) == 16384;
            Object objMo14909L4 = composer2.mo14909L();
            if (z5 || objMo14909L4 == companion2.m14946a()) {
                objMo14909L4 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.SwitchKt$SwitchImpl$3$1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final long m10301b(Density density) {
                        return IntOffsetKt.m23610a(MathKt.m151831d(((Number) function0.invoke()).floatValue()), 0);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return IntOffset.m23595b(m10301b((Density) obj));
                    }
                };
                composer2.mo14902E(objMo14909L4);
            }
            SpacerKt.m5502a(BackgroundKt.m3851a(ShadowKt.m17183b(SizeKt.m5469o(IndicationKt.m4097b(OffsetKt.m5350a(modifierMo5089a, (Function1) objMo14909L4), interactionSource, RippleKt.m9987f(false, f14720d, 0L, composer2, 54, 4)), f14719c), f3, RoundedCornerShapeKt.m6881f(), false, 0L, 0L, 24, null), m10283i(stateM3128a), RoundedCornerShapeKt.m6881f()), composer2, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SwitchKt$SwitchImpl$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10302b(Composer composer3, int i7) {
                    SwitchKt.m10280f(boxScope, z2, z3, switchColors, function0, interactionSource, composer3, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10302b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final long m10281g(State state) {
        return ((Color) state.getValue()).getValue();
    }

    /* JADX INFO: renamed from: h */
    private static final long m10282h(State state) {
        return ((Color) state.getValue()).getValue();
    }

    /* JADX INFO: renamed from: i */
    private static final long m10283i(State state) {
        return ((Color) state.getValue()).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final void m10291q(DrawScope drawScope, long j3, float f3, float f4) {
        float f5 = f4 / 2;
        DrawScope.CC.m18468j(drawScope, j3, androidx.compose.p005ui.geometry.OffsetKt.m17475a(f5, Offset.m17463n(drawScope.mo18411E0())), androidx.compose.p005ui.geometry.OffsetKt.m17475a(f3 - f5, Offset.m17463n(drawScope.mo18411E0())), f4, StrokeCap.INSTANCE.m18177b(), null, 0.0f, null, 0, 480, null);
    }

    /* JADX INFO: renamed from: r */
    public static final float m10292r() {
        return f14718b;
    }

    /* JADX INFO: renamed from: s */
    public static final float m10293s() {
        return f14717a;
    }
}
