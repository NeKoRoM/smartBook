package androidx.compose.material3;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.internal.ProvideContentColorTextStyleKt;
import androidx.compose.material3.tokens.ExtendedFabPrimaryTokens;
import androidx.compose.material3.tokens.FabPrimaryLargeTokens;
import androidx.compose.material3.tokens.FabPrimarySmallTokens;
import androidx.compose.material3.tokens.FabPrimaryTokens;
import androidx.compose.material3.tokens.MotionTokens;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.semantics.Role;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.unity3d.services.UnityAdsConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aq\u0010\u0010\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001aq\u0010\u0012\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0011\u001aq\u0010\u0013\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0011\u001a|\u0010\u0017\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00010\u0014¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u0016H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u008e\u0001\u0010\u001d\u001a\u00020\u00012\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u000e2\u0011\u0010\u001a\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u000e2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\"\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010 \"\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010 \"\u0014\u0010#\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010 \"\u0014\u0010$\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010 \"\u0014\u0010'\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010&\"\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006,"}, m150671d2 = {"Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/Shape;", "shape", "Landroidx/compose/ui/graphics/Color;", "containerColor", "contentColor", "Landroidx/compose/material3/FloatingActionButtonElevation;", "elevation", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "Landroidx/compose/runtime/Composable;", "content", "c", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJLandroidx/compose/material3/FloatingActionButtonElevation;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "Lkotlin/ExtensionFunctionType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJLandroidx/compose/material3/FloatingActionButtonElevation;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "text", "icon", "", MRAIDCommunicatorUtil.STATES_EXPANDED, "a", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;JJLandroidx/compose/material3/FloatingActionButtonElevation;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/unit/Dp;", "F", "ExtendedFabStartIconPadding", "ExtendedFabEndIconPadding", "ExtendedFabTextPadding", "ExtendedFabMinimumWidth", "Landroidx/compose/animation/ExitTransition;", "Landroidx/compose/animation/ExitTransition;", "ExtendedFabCollapseAnimation", "Landroidx/compose/animation/EnterTransition;", "f", "Landroidx/compose/animation/EnterTransition;", "ExtendedFabExpandAnimation", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FloatingActionButtonKt {

    /* JADX INFO: renamed from: a */
    private static final float f18092a = C1840Dp.m23553h(16);

    /* JADX INFO: renamed from: b */
    private static final float f18093b = C1840Dp.m23553h(12);

    /* JADX INFO: renamed from: c */
    private static final float f18094c = C1840Dp.m23553h(20);

    /* JADX INFO: renamed from: d */
    private static final float f18095d = C1840Dp.m23553h(80);

    /* JADX INFO: renamed from: e */
    private static final ExitTransition f18096e;

    /* JADX INFO: renamed from: f */
    private static final EnterTransition f18097f;

    static {
        MotionTokens motionTokens = MotionTokens.f23564a;
        ExitTransition exitTransitionM2869q = EnterExitTransitionKt.m2869q(AnimationSpecKt.m3258n(100, 0, motionTokens.m14363c(), 2, null), 0.0f, 2, null);
        TweenSpec tweenSpecM3258n = AnimationSpecKt.m3258n(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE, 0, motionTokens.m14361a(), 2, null);
        Alignment.Companion companion = Alignment.INSTANCE;
        f18096e = exitTransitionM2869q.m2939c(EnterExitTransitionKt.m2873u(tweenSpecM3258n, companion.m16919k(), false, null, 12, null));
        f18097f = EnterExitTransitionKt.m2867o(AnimationSpecKt.m3257m(200, 100, motionTokens.m14363c()), 0.0f, 2, null).m2935c(EnterExitTransitionKt.m2861i(AnimationSpecKt.m3258n(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE, 0, motionTokens.m14361a(), 2, null), companion.m16919k(), false, null, 12, null));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0108  */
    /* JADX WARN: Code duplicated, block: B:103:0x010c  */
    /* JADX WARN: Code duplicated, block: B:105:0x010f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0117  */
    /* JADX WARN: Code duplicated, block: B:108:0x011a  */
    /* JADX WARN: Code duplicated, block: B:112:0x0128  */
    /* JADX WARN: Code duplicated, block: B:116:0x013f  */
    /* JADX WARN: Code duplicated, block: B:118:0x014f  */
    /* JADX WARN: Code duplicated, block: B:134:0x017d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x017f  */
    /* JADX WARN: Code duplicated, block: B:136:0x0182  */
    /* JADX WARN: Code duplicated, block: B:138:0x0185  */
    /* JADX WARN: Code duplicated, block: B:141:0x018b  */
    /* JADX WARN: Code duplicated, block: B:142:0x0194  */
    /* JADX WARN: Code duplicated, block: B:145:0x0199  */
    /* JADX WARN: Code duplicated, block: B:146:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:149:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:150:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:153:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:154:0x01df  */
    /* JADX WARN: Code duplicated, block: B:156:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:157:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:160:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:163:0x0246  */
    /* JADX WARN: Code duplicated, block: B:167:0x0255  */
    /* JADX WARN: Code duplicated, block: B:169:? A[RETURN, SYNTHETIC] */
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
    /* JADX WARN: Code duplicated, block: B:58:0x0095  */
    /* JADX WARN: Code duplicated, block: B:60:0x0099  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:77:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:85:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:90:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:92:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:94:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:95:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:98:0x0100  */
    /* JADX INFO: renamed from: a */
    public static final void m11812a(final Function2 function2, final Function2 function3, final Function0 function0, Modifier modifier, boolean z2, Shape shape, long j3, long j4, FloatingActionButtonElevation floatingActionButtonElevation, MutableInteractionSource mutableInteractionSource, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        Modifier modifier2;
        int i7;
        int i8;
        final boolean z3;
        int i9;
        Shape shape2;
        long j5;
        FloatingActionButtonElevation floatingActionButtonElevation2;
        int i10;
        int i11;
        Modifier modifier3;
        final Shape shapeM11794c;
        final long jM11793b;
        long jM11247c;
        FloatingActionButtonElevation floatingActionButtonElevationM11792a;
        MutableInteractionSource mutableInteractionSource2;
        final boolean z4;
        final Modifier modifier4;
        final long j6;
        final FloatingActionButtonElevation floatingActionButtonElevation3;
        final MutableInteractionSource mutableInteractionSource3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i12;
        Composer composerMo14944y = composer.mo14944y(-1387401842);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(function2) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(function3) ? 32 : 16;
        }
        if ((i4 & 4) == 0) {
            if ((i3 & 384) == 0) {
                i5 |= composerMo14944y.mo14911N(function0) ? 256 : 128;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    modifier2 = modifier;
                    if (composerMo14944y.mo14935p(modifier2)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 16;
                if (i8 != 0) {
                    if ((i3 & 24576) == 0) {
                        z3 = z2;
                        if (composerMo14944y.mo14938s(z3)) {
                            i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i9 = Segment.SIZE;
                        }
                        i5 |= i9;
                    }
                    if ((196608 & i3) == 0) {
                        if ((i4 & 32) == 0) {
                            shape2 = shape;
                            int i13 = composerMo14944y.mo14935p(shape2) ? 131072 : 65536;
                            i5 |= i13;
                        } else {
                            shape2 = shape;
                        }
                        i5 |= i13;
                    } else {
                        shape2 = shape;
                    }
                    if ((1572864 & i3) == 0) {
                        if ((i4 & 64) == 0) {
                            j5 = j3;
                            int i14 = composerMo14944y.mo14941v(j5) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
                            i5 |= i14;
                        } else {
                            j5 = j3;
                        }
                        i5 |= i14;
                    } else {
                        j5 = j3;
                    }
                    if ((i3 & 12582912) != 0) {
                        if ((i4 & 128) == 0 || !composerMo14944y.mo14941v(j4)) {
                            i12 = 4194304;
                        } else {
                            i12 = 8388608;
                        }
                        i5 |= i12;
                    }
                    if ((i3 & 100663296) == 0) {
                        if ((i4 & 256) == 0) {
                            floatingActionButtonElevation2 = floatingActionButtonElevation;
                            int i15 = composerMo14944y.mo14935p(floatingActionButtonElevation2) ? 67108864 : 33554432;
                            i5 |= i15;
                        } else {
                            floatingActionButtonElevation2 = floatingActionButtonElevation;
                        }
                        i5 |= i15;
                    } else {
                        floatingActionButtonElevation2 = floatingActionButtonElevation;
                    }
                    i10 = i4 & 512;
                    if (i10 != 0) {
                        if ((805306368 & i3) == 0) {
                            if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                                i11 = DriveFile.MODE_WRITE_ONLY;
                            } else {
                                i11 = DriveFile.MODE_READ_ONLY;
                            }
                            i5 |= i11;
                        }
                        if ((i5 & 306783379) == 306783378 || !composerMo14944y.mo14921b()) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                                if (i6 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier2;
                                }
                                if (i8 != 0) {
                                    z3 = true;
                                }
                                if ((i4 & 32) != 0) {
                                    shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                                    i5 &= -458753;
                                } else {
                                    shapeM11794c = shape2;
                                }
                                if ((i4 & 64) != 0) {
                                    jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                                    i5 &= -3670017;
                                } else {
                                    jM11793b = j5;
                                }
                                if ((i4 & 128) != 0) {
                                    jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                                    i5 &= -29360129;
                                } else {
                                    jM11247c = j4;
                                }
                                if ((i4 & 256) != 0) {
                                    floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                    i5 &= -234881025;
                                } else {
                                    floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                                }
                                if (i10 != 0) {
                                    mutableInteractionSource2 = null;
                                } else {
                                    mutableInteractionSource2 = mutableInteractionSource;
                                }
                            } else {
                                composerMo14944y.mo14930k();
                                if ((i4 & 32) != 0) {
                                    i5 &= -458753;
                                }
                                if ((i4 & 64) != 0) {
                                    i5 &= -3670017;
                                }
                                if ((i4 & 128) != 0) {
                                    i5 &= -29360129;
                                }
                                if ((i4 & 256) != 0) {
                                    i5 &= -234881025;
                                }
                                mutableInteractionSource2 = mutableInteractionSource;
                                modifier3 = modifier2;
                                shapeM11794c = shape2;
                                jM11793b = j5;
                                floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                                jM11247c = j4;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1387401842, i5, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:364)");
                            }
                            boolean z5 = z3;
                            int i16 = i5 >> 6;
                            int i17 = i5 >> 9;
                            m11814c(function0, modifier3, shapeM11794c, jM11793b, jM11247c, floatingActionButtonElevationM11792a, mutableInteractionSource2, ComposableLambdaKt.m16516e(1172118032, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11825b(Composer composer2, int i18) {
                                    if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1172118032, i18, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:374)");
                                    }
                                    Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5478x(Modifier.INSTANCE, z3 ? FloatingActionButtonKt.f18095d : FabPrimaryTokens.f23089a.m14182e(), 0.0f, 0.0f, 0.0f, 14, null), z3 ? FloatingActionButtonKt.f18092a : C1840Dp.m23553h(0), 0.0f, z3 ? FloatingActionButtonKt.f18094c : C1840Dp.m23553h(0), 0.0f, 10, null);
                                    Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                                    Arrangement.Horizontal horizontalM5026g = z3 ? Arrangement.f7231a.m5026g() : Arrangement.f7231a.m5021b();
                                    Function2 function4 = function3;
                                    boolean z6 = z3;
                                    final Function2 function5 = function2;
                                    MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, verticalM16917i, composer2, 48);
                                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a = companion.m19969a();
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
                                    Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                                    Function2 function2M19970b = companion.m19970b();
                                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                    }
                                    Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                                    RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                                    function4.invoke(composer2, 0);
                                    AnimatedVisibilityKt.m2756i(rowScopeInstance, z6, null, FloatingActionButtonKt.f18097f, FloatingActionButtonKt.f18096e, null, ComposableLambdaKt.m16516e(176242764, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1
                                        {
                                            super(3);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11826b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i19) {
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(176242764, i19, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:394)");
                                            }
                                            Modifier.Companion companion2 = Modifier.INSTANCE;
                                            Modifier modifierM21745a = SemanticsModifierKt.m21745a(companion2, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1.1
                                                /* JADX INFO: renamed from: b */
                                                public final void m11827b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                    m11827b((SemanticsPropertyReceiver) obj);
                                                    return Unit.f175455a;
                                                }
                                            });
                                            Function2 function6 = function5;
                                            MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l(), composer3, 0);
                                            int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                            CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierM21745a);
                                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                            Function0 function0M19969a2 = companion3.m19969a();
                                            if (!(composer3.getApplier() instanceof Applier)) {
                                                ComposablesKt.m14893c();
                                            }
                                            composer3.mo14928i();
                                            if (composer3.getInserting()) {
                                                composer3.mo14915R(function0M19969a2);
                                            } else {
                                                composer3.mo14924e();
                                            }
                                            Composer composerM15873a2 = Updater.m15873a(composer3);
                                            Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion3.m19971c());
                                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                                            Function2 function2M19970b2 = companion3.m19970b();
                                            if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                            }
                                            Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                                            RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                                            SpacerKt.m5502a(SizeKt.m5479y(companion2, FloatingActionButtonKt.f18093b), composer3, 6);
                                            function6.invoke(composer3, 0);
                                            composer3.mo14926g();
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                            m11826b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer2, 54), composer2, 1600518, 18);
                                    composer2.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11825b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, (i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i16 & 14) | 12582912 | (i17 & 896) | (i17 & 7168) | (57344 & i17) | (458752 & i17) | (i17 & 3670016), 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            z4 = z5;
                            modifier4 = modifier3;
                            j6 = jM11247c;
                            floatingActionButtonElevation3 = floatingActionButtonElevationM11792a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                        } else {
                            composerMo14944y.mo14930k();
                            modifier4 = modifier2;
                            z4 = z3;
                            shapeM11794c = shape2;
                            jM11793b = j5;
                            floatingActionButtonElevation3 = floatingActionButtonElevation2;
                            j6 = j4;
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$4
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11828b(Composer composer2, int i18) {
                                    FloatingActionButtonKt.m11812a(function2, function3, function0, modifier4, z4, shapeM11794c, jM11793b, j6, floatingActionButtonElevation3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11828b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= DriveFile.MODE_READ_WRITE;
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i8 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 32) != 0) {
                                shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                                i5 &= -458753;
                            } else {
                                shapeM11794c = shape2;
                            }
                            if ((i4 & 64) != 0) {
                                jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                jM11793b = j5;
                            }
                            if ((i4 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM11247c = j4;
                            }
                            if ((i4 & 256) != 0) {
                                floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                i5 &= -234881025;
                            } else {
                                floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                            }
                            if (i10 != 0) {
                                mutableInteractionSource2 = null;
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        } else {
                            if (i6 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i8 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 32) != 0) {
                                shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                                i5 &= -458753;
                            } else {
                                shapeM11794c = shape2;
                            }
                            if ((i4 & 64) != 0) {
                                jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                jM11793b = j5;
                            }
                            if ((i4 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM11247c = j4;
                            }
                            if ((i4 & 256) != 0) {
                                floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                i5 &= -234881025;
                            } else {
                                floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                            }
                            if (i10 != 0) {
                                mutableInteractionSource2 = null;
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1387401842, i5, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:364)");
                        }
                        boolean z6 = z3;
                        int i18 = i5 >> 6;
                        int i19 = i5 >> 9;
                        m11814c(function0, modifier3, shapeM11794c, jM11793b, jM11247c, floatingActionButtonElevationM11792a, mutableInteractionSource2, ComposableLambdaKt.m16516e(1172118032, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11825b(Composer composer2, int i110) {
                                if ((i110 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1172118032, i110, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:374)");
                                }
                                Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5478x(Modifier.INSTANCE, z3 ? FloatingActionButtonKt.f18095d : FabPrimaryTokens.f23089a.m14182e(), 0.0f, 0.0f, 0.0f, 14, null), z3 ? FloatingActionButtonKt.f18092a : C1840Dp.m23553h(0), 0.0f, z3 ? FloatingActionButtonKt.f18094c : C1840Dp.m23553h(0), 0.0f, 10, null);
                                Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                                Arrangement.Horizontal horizontalM5026g = z3 ? Arrangement.f7231a.m5026g() : Arrangement.f7231a.m5021b();
                                Function2 function4 = function3;
                                boolean z7 = z3;
                                final Function2 function5 = function2;
                                MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, verticalM16917i, composer2, 48);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion.m19969a();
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
                                Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                                Function2 function2M19970b = companion.m19970b();
                                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                                RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                                function4.invoke(composer2, 0);
                                AnimatedVisibilityKt.m2756i(rowScopeInstance, z7, null, FloatingActionButtonKt.f18097f, FloatingActionButtonKt.f18096e, null, ComposableLambdaKt.m16516e(176242764, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1
                                    {
                                        super(3);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11826b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i111) {
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(176242764, i111, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:394)");
                                        }
                                        Modifier.Companion companion2 = Modifier.INSTANCE;
                                        Modifier modifierM21745a = SemanticsModifierKt.m21745a(companion2, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1.1
                                            /* JADX INFO: renamed from: b */
                                            public final void m11827b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m11827b((SemanticsPropertyReceiver) obj);
                                                return Unit.f175455a;
                                            }
                                        });
                                        Function2 function6 = function5;
                                        MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l(), composer3, 0);
                                        int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                        CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierM21745a);
                                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                        Function0 function0M19969a2 = companion3.m19969a();
                                        if (!(composer3.getApplier() instanceof Applier)) {
                                            ComposablesKt.m14893c();
                                        }
                                        composer3.mo14928i();
                                        if (composer3.getInserting()) {
                                            composer3.mo14915R(function0M19969a2);
                                        } else {
                                            composer3.mo14924e();
                                        }
                                        Composer composerM15873a2 = Updater.m15873a(composer3);
                                        Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion3.m19971c());
                                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                                        Function2 function2M19970b2 = companion3.m19970b();
                                        if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                        }
                                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                                        SpacerKt.m5502a(SizeKt.m5479y(companion2, FloatingActionButtonKt.f18093b), composer3, 6);
                                        function6.invoke(composer3, 0);
                                        composer3.mo14926g();
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                        m11826b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, 1600518, 18);
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11825b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i18 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i18 & 14) | 12582912 | (i19 & 896) | (i19 & 7168) | (57344 & i19) | (458752 & i19) | (i19 & 3670016), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z4 = z6;
                        modifier4 = modifier3;
                        j6 = jM11247c;
                        floatingActionButtonElevation3 = floatingActionButtonElevationM11792a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i8 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 32) != 0) {
                                shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                                i5 &= -458753;
                            } else {
                                shapeM11794c = shape2;
                            }
                            if ((i4 & 64) != 0) {
                                jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                jM11793b = j5;
                            }
                            if ((i4 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM11247c = j4;
                            }
                            if ((i4 & 256) != 0) {
                                floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                i5 &= -234881025;
                            } else {
                                floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                            }
                            if (i10 != 0) {
                                mutableInteractionSource2 = null;
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        } else {
                            if (i6 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i8 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 32) != 0) {
                                shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                                i5 &= -458753;
                            } else {
                                shapeM11794c = shape2;
                            }
                            if ((i4 & 64) != 0) {
                                jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                jM11793b = j5;
                            }
                            if ((i4 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM11247c = j4;
                            }
                            if ((i4 & 256) != 0) {
                                floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                i5 &= -234881025;
                            } else {
                                floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                            }
                            if (i10 != 0) {
                                mutableInteractionSource2 = null;
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1387401842, i5, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:364)");
                        }
                        boolean z7 = z3;
                        int i110 = i5 >> 6;
                        int i111 = i5 >> 9;
                        m11814c(function0, modifier3, shapeM11794c, jM11793b, jM11247c, floatingActionButtonElevationM11792a, mutableInteractionSource2, ComposableLambdaKt.m16516e(1172118032, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11825b(Composer composer2, int i112) {
                                if ((i112 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1172118032, i112, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:374)");
                                }
                                Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5478x(Modifier.INSTANCE, z3 ? FloatingActionButtonKt.f18095d : FabPrimaryTokens.f23089a.m14182e(), 0.0f, 0.0f, 0.0f, 14, null), z3 ? FloatingActionButtonKt.f18092a : C1840Dp.m23553h(0), 0.0f, z3 ? FloatingActionButtonKt.f18094c : C1840Dp.m23553h(0), 0.0f, 10, null);
                                Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                                Arrangement.Horizontal horizontalM5026g = z3 ? Arrangement.f7231a.m5026g() : Arrangement.f7231a.m5021b();
                                Function2 function4 = function3;
                                boolean z8 = z3;
                                final Function2 function5 = function2;
                                MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, verticalM16917i, composer2, 48);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion.m19969a();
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
                                Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                                Function2 function2M19970b = companion.m19970b();
                                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                                RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                                function4.invoke(composer2, 0);
                                AnimatedVisibilityKt.m2756i(rowScopeInstance, z8, null, FloatingActionButtonKt.f18097f, FloatingActionButtonKt.f18096e, null, ComposableLambdaKt.m16516e(176242764, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1
                                    {
                                        super(3);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11826b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i113) {
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(176242764, i113, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:394)");
                                        }
                                        Modifier.Companion companion2 = Modifier.INSTANCE;
                                        Modifier modifierM21745a = SemanticsModifierKt.m21745a(companion2, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1.1
                                            /* JADX INFO: renamed from: b */
                                            public final void m11827b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m11827b((SemanticsPropertyReceiver) obj);
                                                return Unit.f175455a;
                                            }
                                        });
                                        Function2 function6 = function5;
                                        MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l(), composer3, 0);
                                        int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                        CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierM21745a);
                                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                        Function0 function0M19969a2 = companion3.m19969a();
                                        if (!(composer3.getApplier() instanceof Applier)) {
                                            ComposablesKt.m14893c();
                                        }
                                        composer3.mo14928i();
                                        if (composer3.getInserting()) {
                                            composer3.mo14915R(function0M19969a2);
                                        } else {
                                            composer3.mo14924e();
                                        }
                                        Composer composerM15873a2 = Updater.m15873a(composer3);
                                        Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion3.m19971c());
                                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                                        Function2 function2M19970b2 = companion3.m19970b();
                                        if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                        }
                                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                                        SpacerKt.m5502a(SizeKt.m5479y(companion2, FloatingActionButtonKt.f18093b), composer3, 6);
                                        function6.invoke(composer3, 0);
                                        composer3.mo14926g();
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                        m11826b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, 1600518, 18);
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11825b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i110 & 14) | 12582912 | (i111 & 896) | (i111 & 7168) | (57344 & i111) | (458752 & i111) | (i111 & 3670016), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z4 = z7;
                        modifier4 = modifier3;
                        j6 = jM11247c;
                        floatingActionButtonElevation3 = floatingActionButtonElevationM11792a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11828b(Composer composer2, int i112) {
                                FloatingActionButtonKt.m11812a(function2, function3, function0, modifier4, z4, shapeM11794c, jM11793b, j6, floatingActionButtonElevation3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11828b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                z3 = z2;
                if ((196608 & i3) == 0) {
                    if ((i4 & 32) == 0) {
                        shape2 = shape;
                        if (composerMo14944y.mo14935p(shape2)) {
                        }
                        i5 |= i13;
                    } else {
                        shape2 = shape;
                    }
                    i5 |= i13;
                } else {
                    shape2 = shape;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        j5 = j3;
                        if (composerMo14944y.mo14941v(j5)) {
                        }
                        i5 |= i14;
                    } else {
                        j5 = j3;
                    }
                    i5 |= i14;
                } else {
                    j5 = j3;
                }
                if ((i3 & 12582912) != 0) {
                    if ((i4 & 128) == 0) {
                        i12 = 4194304;
                    } else {
                        i12 = 4194304;
                    }
                    i5 |= i12;
                }
                if ((i3 & 100663296) == 0) {
                    if ((i4 & 256) == 0) {
                        floatingActionButtonElevation2 = floatingActionButtonElevation;
                        if (composerMo14944y.mo14935p(floatingActionButtonElevation2)) {
                        }
                        i5 |= i15;
                    } else {
                        floatingActionButtonElevation2 = floatingActionButtonElevation;
                    }
                    i5 |= i15;
                } else {
                    floatingActionButtonElevation2 = floatingActionButtonElevation;
                }
                i10 = i4 & 512;
                if (i10 != 0) {
                    if ((805306368 & i3) == 0) {
                        if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                            i11 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i11 = DriveFile.MODE_READ_ONLY;
                        }
                        i5 |= i11;
                    }
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i8 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 32) != 0) {
                                shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                                i5 &= -458753;
                            } else {
                                shapeM11794c = shape2;
                            }
                            if ((i4 & 64) != 0) {
                                jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                jM11793b = j5;
                            }
                            if ((i4 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM11247c = j4;
                            }
                            if ((i4 & 256) != 0) {
                                floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                i5 &= -234881025;
                            } else {
                                floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                            }
                            if (i10 != 0) {
                                mutableInteractionSource2 = null;
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        } else {
                            if (i6 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i8 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 32) != 0) {
                                shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                                i5 &= -458753;
                            } else {
                                shapeM11794c = shape2;
                            }
                            if ((i4 & 64) != 0) {
                                jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                jM11793b = j5;
                            }
                            if ((i4 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM11247c = j4;
                            }
                            if ((i4 & 256) != 0) {
                                floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                i5 &= -234881025;
                            } else {
                                floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                            }
                            if (i10 != 0) {
                                mutableInteractionSource2 = null;
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1387401842, i5, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:364)");
                        }
                        boolean z8 = z3;
                        int i112 = i5 >> 6;
                        int i113 = i5 >> 9;
                        m11814c(function0, modifier3, shapeM11794c, jM11793b, jM11247c, floatingActionButtonElevationM11792a, mutableInteractionSource2, ComposableLambdaKt.m16516e(1172118032, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11825b(Composer composer2, int i114) {
                                if ((i114 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1172118032, i114, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:374)");
                                }
                                Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5478x(Modifier.INSTANCE, z3 ? FloatingActionButtonKt.f18095d : FabPrimaryTokens.f23089a.m14182e(), 0.0f, 0.0f, 0.0f, 14, null), z3 ? FloatingActionButtonKt.f18092a : C1840Dp.m23553h(0), 0.0f, z3 ? FloatingActionButtonKt.f18094c : C1840Dp.m23553h(0), 0.0f, 10, null);
                                Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                                Arrangement.Horizontal horizontalM5026g = z3 ? Arrangement.f7231a.m5026g() : Arrangement.f7231a.m5021b();
                                Function2 function4 = function3;
                                boolean z9 = z3;
                                final Function2 function5 = function2;
                                MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, verticalM16917i, composer2, 48);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion.m19969a();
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
                                Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                                Function2 function2M19970b = companion.m19970b();
                                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                                RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                                function4.invoke(composer2, 0);
                                AnimatedVisibilityKt.m2756i(rowScopeInstance, z9, null, FloatingActionButtonKt.f18097f, FloatingActionButtonKt.f18096e, null, ComposableLambdaKt.m16516e(176242764, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1
                                    {
                                        super(3);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11826b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i115) {
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(176242764, i115, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:394)");
                                        }
                                        Modifier.Companion companion2 = Modifier.INSTANCE;
                                        Modifier modifierM21745a = SemanticsModifierKt.m21745a(companion2, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1.1
                                            /* JADX INFO: renamed from: b */
                                            public final void m11827b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m11827b((SemanticsPropertyReceiver) obj);
                                                return Unit.f175455a;
                                            }
                                        });
                                        Function2 function6 = function5;
                                        MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l(), composer3, 0);
                                        int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                        CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierM21745a);
                                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                        Function0 function0M19969a2 = companion3.m19969a();
                                        if (!(composer3.getApplier() instanceof Applier)) {
                                            ComposablesKt.m14893c();
                                        }
                                        composer3.mo14928i();
                                        if (composer3.getInserting()) {
                                            composer3.mo14915R(function0M19969a2);
                                        } else {
                                            composer3.mo14924e();
                                        }
                                        Composer composerM15873a2 = Updater.m15873a(composer3);
                                        Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion3.m19971c());
                                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                                        Function2 function2M19970b2 = companion3.m19970b();
                                        if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                        }
                                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                                        SpacerKt.m5502a(SizeKt.m5479y(companion2, FloatingActionButtonKt.f18093b), composer3, 6);
                                        function6.invoke(composer3, 0);
                                        composer3.mo14926g();
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                        m11826b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, 1600518, 18);
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11825b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i112 & 14) | 12582912 | (i113 & 896) | (i113 & 7168) | (57344 & i113) | (458752 & i113) | (i113 & 3670016), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z4 = z8;
                        modifier4 = modifier3;
                        j6 = jM11247c;
                        floatingActionButtonElevation3 = floatingActionButtonElevationM11792a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i8 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 32) != 0) {
                                shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                                i5 &= -458753;
                            } else {
                                shapeM11794c = shape2;
                            }
                            if ((i4 & 64) != 0) {
                                jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                jM11793b = j5;
                            }
                            if ((i4 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM11247c = j4;
                            }
                            if ((i4 & 256) != 0) {
                                floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                i5 &= -234881025;
                            } else {
                                floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                            }
                            if (i10 != 0) {
                                mutableInteractionSource2 = null;
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        } else {
                            if (i6 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i8 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 32) != 0) {
                                shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                                i5 &= -458753;
                            } else {
                                shapeM11794c = shape2;
                            }
                            if ((i4 & 64) != 0) {
                                jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                jM11793b = j5;
                            }
                            if ((i4 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM11247c = j4;
                            }
                            if ((i4 & 256) != 0) {
                                floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                i5 &= -234881025;
                            } else {
                                floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                            }
                            if (i10 != 0) {
                                mutableInteractionSource2 = null;
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1387401842, i5, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:364)");
                        }
                        boolean z9 = z3;
                        int i114 = i5 >> 6;
                        int i115 = i5 >> 9;
                        m11814c(function0, modifier3, shapeM11794c, jM11793b, jM11247c, floatingActionButtonElevationM11792a, mutableInteractionSource2, ComposableLambdaKt.m16516e(1172118032, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11825b(Composer composer2, int i116) {
                                if ((i116 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1172118032, i116, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:374)");
                                }
                                Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5478x(Modifier.INSTANCE, z3 ? FloatingActionButtonKt.f18095d : FabPrimaryTokens.f23089a.m14182e(), 0.0f, 0.0f, 0.0f, 14, null), z3 ? FloatingActionButtonKt.f18092a : C1840Dp.m23553h(0), 0.0f, z3 ? FloatingActionButtonKt.f18094c : C1840Dp.m23553h(0), 0.0f, 10, null);
                                Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                                Arrangement.Horizontal horizontalM5026g = z3 ? Arrangement.f7231a.m5026g() : Arrangement.f7231a.m5021b();
                                Function2 function4 = function3;
                                boolean z10 = z3;
                                final Function2 function5 = function2;
                                MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, verticalM16917i, composer2, 48);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion.m19969a();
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
                                Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                                Function2 function2M19970b = companion.m19970b();
                                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                                RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                                function4.invoke(composer2, 0);
                                AnimatedVisibilityKt.m2756i(rowScopeInstance, z10, null, FloatingActionButtonKt.f18097f, FloatingActionButtonKt.f18096e, null, ComposableLambdaKt.m16516e(176242764, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1
                                    {
                                        super(3);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11826b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i117) {
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(176242764, i117, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:394)");
                                        }
                                        Modifier.Companion companion2 = Modifier.INSTANCE;
                                        Modifier modifierM21745a = SemanticsModifierKt.m21745a(companion2, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1.1
                                            /* JADX INFO: renamed from: b */
                                            public final void m11827b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m11827b((SemanticsPropertyReceiver) obj);
                                                return Unit.f175455a;
                                            }
                                        });
                                        Function2 function6 = function5;
                                        MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l(), composer3, 0);
                                        int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                        CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierM21745a);
                                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                        Function0 function0M19969a2 = companion3.m19969a();
                                        if (!(composer3.getApplier() instanceof Applier)) {
                                            ComposablesKt.m14893c();
                                        }
                                        composer3.mo14928i();
                                        if (composer3.getInserting()) {
                                            composer3.mo14915R(function0M19969a2);
                                        } else {
                                            composer3.mo14924e();
                                        }
                                        Composer composerM15873a2 = Updater.m15873a(composer3);
                                        Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion3.m19971c());
                                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                                        Function2 function2M19970b2 = companion3.m19970b();
                                        if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                        }
                                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                                        SpacerKt.m5502a(SizeKt.m5479y(companion2, FloatingActionButtonKt.f18093b), composer3, 6);
                                        function6.invoke(composer3, 0);
                                        composer3.mo14926g();
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                        m11826b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, 1600518, 18);
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11825b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i114 & 14) | 12582912 | (i115 & 896) | (i115 & 7168) | (57344 & i115) | (458752 & i115) | (i115 & 3670016), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z4 = z9;
                        modifier4 = modifier3;
                        j6 = jM11247c;
                        floatingActionButtonElevation3 = floatingActionButtonElevationM11792a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11828b(Composer composer2, int i116) {
                                FloatingActionButtonKt.m11812a(function2, function3, function0, modifier4, z4, shapeM11794c, jM11793b, j6, floatingActionButtonElevation3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11828b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= DriveFile.MODE_READ_WRITE;
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 32) != 0) {
                            shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                            i5 &= -458753;
                        } else {
                            shapeM11794c = shape2;
                        }
                        if ((i4 & 64) != 0) {
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM11793b = j5;
                        }
                        if ((i4 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM11247c = j4;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 32) != 0) {
                            shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                            i5 &= -458753;
                        } else {
                            shapeM11794c = shape2;
                        }
                        if ((i4 & 64) != 0) {
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM11793b = j5;
                        }
                        if ((i4 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM11247c = j4;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1387401842, i5, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:364)");
                    }
                    boolean z10 = z3;
                    int i116 = i5 >> 6;
                    int i117 = i5 >> 9;
                    m11814c(function0, modifier3, shapeM11794c, jM11793b, jM11247c, floatingActionButtonElevationM11792a, mutableInteractionSource2, ComposableLambdaKt.m16516e(1172118032, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11825b(Composer composer2, int i118) {
                            if ((i118 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1172118032, i118, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:374)");
                            }
                            Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5478x(Modifier.INSTANCE, z3 ? FloatingActionButtonKt.f18095d : FabPrimaryTokens.f23089a.m14182e(), 0.0f, 0.0f, 0.0f, 14, null), z3 ? FloatingActionButtonKt.f18092a : C1840Dp.m23553h(0), 0.0f, z3 ? FloatingActionButtonKt.f18094c : C1840Dp.m23553h(0), 0.0f, 10, null);
                            Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                            Arrangement.Horizontal horizontalM5026g = z3 ? Arrangement.f7231a.m5026g() : Arrangement.f7231a.m5021b();
                            Function2 function4 = function3;
                            boolean z11 = z3;
                            final Function2 function5 = function2;
                            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, verticalM16917i, composer2, 48);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion.m19969a();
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
                            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                            Function2 function2M19970b = companion.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                            function4.invoke(composer2, 0);
                            AnimatedVisibilityKt.m2756i(rowScopeInstance, z11, null, FloatingActionButtonKt.f18097f, FloatingActionButtonKt.f18096e, null, ComposableLambdaKt.m16516e(176242764, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11826b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i119) {
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(176242764, i119, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:394)");
                                    }
                                    Modifier.Companion companion2 = Modifier.INSTANCE;
                                    Modifier modifierM21745a = SemanticsModifierKt.m21745a(companion2, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1.1
                                        /* JADX INFO: renamed from: b */
                                        public final void m11827b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11827b((SemanticsPropertyReceiver) obj);
                                            return Unit.f175455a;
                                        }
                                    });
                                    Function2 function6 = function5;
                                    MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l(), composer3, 0);
                                    int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierM21745a);
                                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a2 = companion3.m19969a();
                                    if (!(composer3.getApplier() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.getInserting()) {
                                        composer3.mo14915R(function0M19969a2);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a2 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion3.m19971c());
                                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                                    Function2 function2M19970b2 = companion3.m19970b();
                                    if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                    }
                                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                                    SpacerKt.m5502a(SizeKt.m5479y(companion2, FloatingActionButtonKt.f18093b), composer3, 6);
                                    function6.invoke(composer3, 0);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m11826b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 1600518, 18);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11825b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i116 & 14) | 12582912 | (i117 & 896) | (i117 & 7168) | (57344 & i117) | (458752 & i117) | (i117 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z4 = z10;
                    modifier4 = modifier3;
                    j6 = jM11247c;
                    floatingActionButtonElevation3 = floatingActionButtonElevationM11792a;
                    mutableInteractionSource3 = mutableInteractionSource2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 32) != 0) {
                            shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                            i5 &= -458753;
                        } else {
                            shapeM11794c = shape2;
                        }
                        if ((i4 & 64) != 0) {
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM11793b = j5;
                        }
                        if ((i4 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM11247c = j4;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 32) != 0) {
                            shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                            i5 &= -458753;
                        } else {
                            shapeM11794c = shape2;
                        }
                        if ((i4 & 64) != 0) {
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM11793b = j5;
                        }
                        if ((i4 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM11247c = j4;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1387401842, i5, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:364)");
                    }
                    boolean z11 = z3;
                    int i118 = i5 >> 6;
                    int i119 = i5 >> 9;
                    m11814c(function0, modifier3, shapeM11794c, jM11793b, jM11247c, floatingActionButtonElevationM11792a, mutableInteractionSource2, ComposableLambdaKt.m16516e(1172118032, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11825b(Composer composer2, int i1110) {
                            if ((i1110 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1172118032, i1110, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:374)");
                            }
                            Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5478x(Modifier.INSTANCE, z3 ? FloatingActionButtonKt.f18095d : FabPrimaryTokens.f23089a.m14182e(), 0.0f, 0.0f, 0.0f, 14, null), z3 ? FloatingActionButtonKt.f18092a : C1840Dp.m23553h(0), 0.0f, z3 ? FloatingActionButtonKt.f18094c : C1840Dp.m23553h(0), 0.0f, 10, null);
                            Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                            Arrangement.Horizontal horizontalM5026g = z3 ? Arrangement.f7231a.m5026g() : Arrangement.f7231a.m5021b();
                            Function2 function4 = function3;
                            boolean z12 = z3;
                            final Function2 function5 = function2;
                            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, verticalM16917i, composer2, 48);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion.m19969a();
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
                            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                            Function2 function2M19970b = companion.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                            function4.invoke(composer2, 0);
                            AnimatedVisibilityKt.m2756i(rowScopeInstance, z12, null, FloatingActionButtonKt.f18097f, FloatingActionButtonKt.f18096e, null, ComposableLambdaKt.m16516e(176242764, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11826b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i1111) {
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(176242764, i1111, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:394)");
                                    }
                                    Modifier.Companion companion2 = Modifier.INSTANCE;
                                    Modifier modifierM21745a = SemanticsModifierKt.m21745a(companion2, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1.1
                                        /* JADX INFO: renamed from: b */
                                        public final void m11827b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11827b((SemanticsPropertyReceiver) obj);
                                            return Unit.f175455a;
                                        }
                                    });
                                    Function2 function6 = function5;
                                    MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l(), composer3, 0);
                                    int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierM21745a);
                                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a2 = companion3.m19969a();
                                    if (!(composer3.getApplier() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.getInserting()) {
                                        composer3.mo14915R(function0M19969a2);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a2 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion3.m19971c());
                                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                                    Function2 function2M19970b2 = companion3.m19970b();
                                    if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                    }
                                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                                    SpacerKt.m5502a(SizeKt.m5479y(companion2, FloatingActionButtonKt.f18093b), composer3, 6);
                                    function6.invoke(composer3, 0);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m11826b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 1600518, 18);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11825b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i118 & 14) | 12582912 | (i119 & 896) | (i119 & 7168) | (57344 & i119) | (458752 & i119) | (i119 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z4 = z11;
                    modifier4 = modifier3;
                    j6 = jM11247c;
                    floatingActionButtonElevation3 = floatingActionButtonElevationM11792a;
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11828b(Composer composer2, int i1110) {
                            FloatingActionButtonKt.m11812a(function2, function3, function0, modifier4, z4, shapeM11794c, jM11793b, j6, floatingActionButtonElevation3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11828b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            modifier2 = modifier;
            i8 = i4 & 16;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                if ((196608 & i3) == 0) {
                    if ((i4 & 32) == 0) {
                        shape2 = shape;
                        if (composerMo14944y.mo14935p(shape2)) {
                        }
                        i5 |= i13;
                    } else {
                        shape2 = shape;
                    }
                    i5 |= i13;
                } else {
                    shape2 = shape;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        j5 = j3;
                        if (composerMo14944y.mo14941v(j5)) {
                        }
                        i5 |= i14;
                    } else {
                        j5 = j3;
                    }
                    i5 |= i14;
                } else {
                    j5 = j3;
                }
                if ((i3 & 12582912) != 0) {
                    if ((i4 & 128) == 0) {
                        i12 = 4194304;
                    } else {
                        i12 = 4194304;
                    }
                    i5 |= i12;
                }
                if ((i3 & 100663296) == 0) {
                    if ((i4 & 256) == 0) {
                        floatingActionButtonElevation2 = floatingActionButtonElevation;
                        if (composerMo14944y.mo14935p(floatingActionButtonElevation2)) {
                        }
                        i5 |= i15;
                    } else {
                        floatingActionButtonElevation2 = floatingActionButtonElevation;
                    }
                    i5 |= i15;
                } else {
                    floatingActionButtonElevation2 = floatingActionButtonElevation;
                }
                i10 = i4 & 512;
                if (i10 != 0) {
                    if ((805306368 & i3) == 0) {
                        if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                            i11 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i11 = DriveFile.MODE_READ_ONLY;
                        }
                        i5 |= i11;
                    }
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i8 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 32) != 0) {
                                shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                                i5 &= -458753;
                            } else {
                                shapeM11794c = shape2;
                            }
                            if ((i4 & 64) != 0) {
                                jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                jM11793b = j5;
                            }
                            if ((i4 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM11247c = j4;
                            }
                            if ((i4 & 256) != 0) {
                                floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                i5 &= -234881025;
                            } else {
                                floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                            }
                            if (i10 != 0) {
                                mutableInteractionSource2 = null;
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        } else {
                            if (i6 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i8 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 32) != 0) {
                                shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                                i5 &= -458753;
                            } else {
                                shapeM11794c = shape2;
                            }
                            if ((i4 & 64) != 0) {
                                jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                jM11793b = j5;
                            }
                            if ((i4 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM11247c = j4;
                            }
                            if ((i4 & 256) != 0) {
                                floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                i5 &= -234881025;
                            } else {
                                floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                            }
                            if (i10 != 0) {
                                mutableInteractionSource2 = null;
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1387401842, i5, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:364)");
                        }
                        boolean z12 = z3;
                        int i1110 = i5 >> 6;
                        int i1111 = i5 >> 9;
                        m11814c(function0, modifier3, shapeM11794c, jM11793b, jM11247c, floatingActionButtonElevationM11792a, mutableInteractionSource2, ComposableLambdaKt.m16516e(1172118032, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11825b(Composer composer2, int i1112) {
                                if ((i1112 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1172118032, i1112, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:374)");
                                }
                                Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5478x(Modifier.INSTANCE, z3 ? FloatingActionButtonKt.f18095d : FabPrimaryTokens.f23089a.m14182e(), 0.0f, 0.0f, 0.0f, 14, null), z3 ? FloatingActionButtonKt.f18092a : C1840Dp.m23553h(0), 0.0f, z3 ? FloatingActionButtonKt.f18094c : C1840Dp.m23553h(0), 0.0f, 10, null);
                                Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                                Arrangement.Horizontal horizontalM5026g = z3 ? Arrangement.f7231a.m5026g() : Arrangement.f7231a.m5021b();
                                Function2 function4 = function3;
                                boolean z13 = z3;
                                final Function2 function5 = function2;
                                MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, verticalM16917i, composer2, 48);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion.m19969a();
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
                                Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                                Function2 function2M19970b = companion.m19970b();
                                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                                RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                                function4.invoke(composer2, 0);
                                AnimatedVisibilityKt.m2756i(rowScopeInstance, z13, null, FloatingActionButtonKt.f18097f, FloatingActionButtonKt.f18096e, null, ComposableLambdaKt.m16516e(176242764, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1
                                    {
                                        super(3);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11826b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i1113) {
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(176242764, i1113, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:394)");
                                        }
                                        Modifier.Companion companion2 = Modifier.INSTANCE;
                                        Modifier modifierM21745a = SemanticsModifierKt.m21745a(companion2, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1.1
                                            /* JADX INFO: renamed from: b */
                                            public final void m11827b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m11827b((SemanticsPropertyReceiver) obj);
                                                return Unit.f175455a;
                                            }
                                        });
                                        Function2 function6 = function5;
                                        MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l(), composer3, 0);
                                        int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                        CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierM21745a);
                                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                        Function0 function0M19969a2 = companion3.m19969a();
                                        if (!(composer3.getApplier() instanceof Applier)) {
                                            ComposablesKt.m14893c();
                                        }
                                        composer3.mo14928i();
                                        if (composer3.getInserting()) {
                                            composer3.mo14915R(function0M19969a2);
                                        } else {
                                            composer3.mo14924e();
                                        }
                                        Composer composerM15873a2 = Updater.m15873a(composer3);
                                        Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion3.m19971c());
                                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                                        Function2 function2M19970b2 = companion3.m19970b();
                                        if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                        }
                                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                                        SpacerKt.m5502a(SizeKt.m5479y(companion2, FloatingActionButtonKt.f18093b), composer3, 6);
                                        function6.invoke(composer3, 0);
                                        composer3.mo14926g();
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                        m11826b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, 1600518, 18);
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11825b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i1110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1110 & 14) | 12582912 | (i1111 & 896) | (i1111 & 7168) | (57344 & i1111) | (458752 & i1111) | (i1111 & 3670016), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z4 = z12;
                        modifier4 = modifier3;
                        j6 = jM11247c;
                        floatingActionButtonElevation3 = floatingActionButtonElevationM11792a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i8 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 32) != 0) {
                                shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                                i5 &= -458753;
                            } else {
                                shapeM11794c = shape2;
                            }
                            if ((i4 & 64) != 0) {
                                jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                jM11793b = j5;
                            }
                            if ((i4 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM11247c = j4;
                            }
                            if ((i4 & 256) != 0) {
                                floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                i5 &= -234881025;
                            } else {
                                floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                            }
                            if (i10 != 0) {
                                mutableInteractionSource2 = null;
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        } else {
                            if (i6 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i8 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 32) != 0) {
                                shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                                i5 &= -458753;
                            } else {
                                shapeM11794c = shape2;
                            }
                            if ((i4 & 64) != 0) {
                                jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                jM11793b = j5;
                            }
                            if ((i4 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM11247c = j4;
                            }
                            if ((i4 & 256) != 0) {
                                floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                i5 &= -234881025;
                            } else {
                                floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                            }
                            if (i10 != 0) {
                                mutableInteractionSource2 = null;
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1387401842, i5, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:364)");
                        }
                        boolean z13 = z3;
                        int i1112 = i5 >> 6;
                        int i1113 = i5 >> 9;
                        m11814c(function0, modifier3, shapeM11794c, jM11793b, jM11247c, floatingActionButtonElevationM11792a, mutableInteractionSource2, ComposableLambdaKt.m16516e(1172118032, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11825b(Composer composer2, int i1114) {
                                if ((i1114 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1172118032, i1114, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:374)");
                                }
                                Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5478x(Modifier.INSTANCE, z3 ? FloatingActionButtonKt.f18095d : FabPrimaryTokens.f23089a.m14182e(), 0.0f, 0.0f, 0.0f, 14, null), z3 ? FloatingActionButtonKt.f18092a : C1840Dp.m23553h(0), 0.0f, z3 ? FloatingActionButtonKt.f18094c : C1840Dp.m23553h(0), 0.0f, 10, null);
                                Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                                Arrangement.Horizontal horizontalM5026g = z3 ? Arrangement.f7231a.m5026g() : Arrangement.f7231a.m5021b();
                                Function2 function4 = function3;
                                boolean z14 = z3;
                                final Function2 function5 = function2;
                                MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, verticalM16917i, composer2, 48);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion.m19969a();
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
                                Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                                Function2 function2M19970b = companion.m19970b();
                                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                                RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                                function4.invoke(composer2, 0);
                                AnimatedVisibilityKt.m2756i(rowScopeInstance, z14, null, FloatingActionButtonKt.f18097f, FloatingActionButtonKt.f18096e, null, ComposableLambdaKt.m16516e(176242764, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1
                                    {
                                        super(3);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11826b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i1115) {
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(176242764, i1115, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:394)");
                                        }
                                        Modifier.Companion companion2 = Modifier.INSTANCE;
                                        Modifier modifierM21745a = SemanticsModifierKt.m21745a(companion2, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1.1
                                            /* JADX INFO: renamed from: b */
                                            public final void m11827b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m11827b((SemanticsPropertyReceiver) obj);
                                                return Unit.f175455a;
                                            }
                                        });
                                        Function2 function6 = function5;
                                        MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l(), composer3, 0);
                                        int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                        CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierM21745a);
                                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                        Function0 function0M19969a2 = companion3.m19969a();
                                        if (!(composer3.getApplier() instanceof Applier)) {
                                            ComposablesKt.m14893c();
                                        }
                                        composer3.mo14928i();
                                        if (composer3.getInserting()) {
                                            composer3.mo14915R(function0M19969a2);
                                        } else {
                                            composer3.mo14924e();
                                        }
                                        Composer composerM15873a2 = Updater.m15873a(composer3);
                                        Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion3.m19971c());
                                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                                        Function2 function2M19970b2 = companion3.m19970b();
                                        if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                        }
                                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                                        SpacerKt.m5502a(SizeKt.m5479y(companion2, FloatingActionButtonKt.f18093b), composer3, 6);
                                        function6.invoke(composer3, 0);
                                        composer3.mo14926g();
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                        m11826b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, 1600518, 18);
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11825b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i1112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1112 & 14) | 12582912 | (i1113 & 896) | (i1113 & 7168) | (57344 & i1113) | (458752 & i1113) | (i1113 & 3670016), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z4 = z13;
                        modifier4 = modifier3;
                        j6 = jM11247c;
                        floatingActionButtonElevation3 = floatingActionButtonElevationM11792a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11828b(Composer composer2, int i1114) {
                                FloatingActionButtonKt.m11812a(function2, function3, function0, modifier4, z4, shapeM11794c, jM11793b, j6, floatingActionButtonElevation3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11828b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= DriveFile.MODE_READ_WRITE;
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 32) != 0) {
                            shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                            i5 &= -458753;
                        } else {
                            shapeM11794c = shape2;
                        }
                        if ((i4 & 64) != 0) {
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM11793b = j5;
                        }
                        if ((i4 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM11247c = j4;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 32) != 0) {
                            shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                            i5 &= -458753;
                        } else {
                            shapeM11794c = shape2;
                        }
                        if ((i4 & 64) != 0) {
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM11793b = j5;
                        }
                        if ((i4 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM11247c = j4;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1387401842, i5, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:364)");
                    }
                    boolean z14 = z3;
                    int i1114 = i5 >> 6;
                    int i1115 = i5 >> 9;
                    m11814c(function0, modifier3, shapeM11794c, jM11793b, jM11247c, floatingActionButtonElevationM11792a, mutableInteractionSource2, ComposableLambdaKt.m16516e(1172118032, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11825b(Composer composer2, int i1116) {
                            if ((i1116 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1172118032, i1116, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:374)");
                            }
                            Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5478x(Modifier.INSTANCE, z3 ? FloatingActionButtonKt.f18095d : FabPrimaryTokens.f23089a.m14182e(), 0.0f, 0.0f, 0.0f, 14, null), z3 ? FloatingActionButtonKt.f18092a : C1840Dp.m23553h(0), 0.0f, z3 ? FloatingActionButtonKt.f18094c : C1840Dp.m23553h(0), 0.0f, 10, null);
                            Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                            Arrangement.Horizontal horizontalM5026g = z3 ? Arrangement.f7231a.m5026g() : Arrangement.f7231a.m5021b();
                            Function2 function4 = function3;
                            boolean z15 = z3;
                            final Function2 function5 = function2;
                            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, verticalM16917i, composer2, 48);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion.m19969a();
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
                            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                            Function2 function2M19970b = companion.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                            function4.invoke(composer2, 0);
                            AnimatedVisibilityKt.m2756i(rowScopeInstance, z15, null, FloatingActionButtonKt.f18097f, FloatingActionButtonKt.f18096e, null, ComposableLambdaKt.m16516e(176242764, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11826b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i1117) {
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(176242764, i1117, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:394)");
                                    }
                                    Modifier.Companion companion2 = Modifier.INSTANCE;
                                    Modifier modifierM21745a = SemanticsModifierKt.m21745a(companion2, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1.1
                                        /* JADX INFO: renamed from: b */
                                        public final void m11827b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11827b((SemanticsPropertyReceiver) obj);
                                            return Unit.f175455a;
                                        }
                                    });
                                    Function2 function6 = function5;
                                    MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l(), composer3, 0);
                                    int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierM21745a);
                                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a2 = companion3.m19969a();
                                    if (!(composer3.getApplier() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.getInserting()) {
                                        composer3.mo14915R(function0M19969a2);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a2 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion3.m19971c());
                                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                                    Function2 function2M19970b2 = companion3.m19970b();
                                    if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                    }
                                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                                    SpacerKt.m5502a(SizeKt.m5479y(companion2, FloatingActionButtonKt.f18093b), composer3, 6);
                                    function6.invoke(composer3, 0);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m11826b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 1600518, 18);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11825b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i1114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1114 & 14) | 12582912 | (i1115 & 896) | (i1115 & 7168) | (57344 & i1115) | (458752 & i1115) | (i1115 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z4 = z14;
                    modifier4 = modifier3;
                    j6 = jM11247c;
                    floatingActionButtonElevation3 = floatingActionButtonElevationM11792a;
                    mutableInteractionSource3 = mutableInteractionSource2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 32) != 0) {
                            shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                            i5 &= -458753;
                        } else {
                            shapeM11794c = shape2;
                        }
                        if ((i4 & 64) != 0) {
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM11793b = j5;
                        }
                        if ((i4 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM11247c = j4;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 32) != 0) {
                            shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                            i5 &= -458753;
                        } else {
                            shapeM11794c = shape2;
                        }
                        if ((i4 & 64) != 0) {
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM11793b = j5;
                        }
                        if ((i4 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM11247c = j4;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1387401842, i5, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:364)");
                    }
                    boolean z15 = z3;
                    int i1116 = i5 >> 6;
                    int i1117 = i5 >> 9;
                    m11814c(function0, modifier3, shapeM11794c, jM11793b, jM11247c, floatingActionButtonElevationM11792a, mutableInteractionSource2, ComposableLambdaKt.m16516e(1172118032, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11825b(Composer composer2, int i1118) {
                            if ((i1118 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1172118032, i1118, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:374)");
                            }
                            Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5478x(Modifier.INSTANCE, z3 ? FloatingActionButtonKt.f18095d : FabPrimaryTokens.f23089a.m14182e(), 0.0f, 0.0f, 0.0f, 14, null), z3 ? FloatingActionButtonKt.f18092a : C1840Dp.m23553h(0), 0.0f, z3 ? FloatingActionButtonKt.f18094c : C1840Dp.m23553h(0), 0.0f, 10, null);
                            Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                            Arrangement.Horizontal horizontalM5026g = z3 ? Arrangement.f7231a.m5026g() : Arrangement.f7231a.m5021b();
                            Function2 function4 = function3;
                            boolean z16 = z3;
                            final Function2 function5 = function2;
                            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, verticalM16917i, composer2, 48);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion.m19969a();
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
                            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                            Function2 function2M19970b = companion.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                            function4.invoke(composer2, 0);
                            AnimatedVisibilityKt.m2756i(rowScopeInstance, z16, null, FloatingActionButtonKt.f18097f, FloatingActionButtonKt.f18096e, null, ComposableLambdaKt.m16516e(176242764, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11826b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i1119) {
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(176242764, i1119, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:394)");
                                    }
                                    Modifier.Companion companion2 = Modifier.INSTANCE;
                                    Modifier modifierM21745a = SemanticsModifierKt.m21745a(companion2, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1.1
                                        /* JADX INFO: renamed from: b */
                                        public final void m11827b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11827b((SemanticsPropertyReceiver) obj);
                                            return Unit.f175455a;
                                        }
                                    });
                                    Function2 function6 = function5;
                                    MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l(), composer3, 0);
                                    int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierM21745a);
                                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a2 = companion3.m19969a();
                                    if (!(composer3.getApplier() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.getInserting()) {
                                        composer3.mo14915R(function0M19969a2);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a2 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion3.m19971c());
                                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                                    Function2 function2M19970b2 = companion3.m19970b();
                                    if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                    }
                                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                                    SpacerKt.m5502a(SizeKt.m5479y(companion2, FloatingActionButtonKt.f18093b), composer3, 6);
                                    function6.invoke(composer3, 0);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m11826b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 1600518, 18);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11825b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i1116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1116 & 14) | 12582912 | (i1117 & 896) | (i1117 & 7168) | (57344 & i1117) | (458752 & i1117) | (i1117 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z4 = z15;
                    modifier4 = modifier3;
                    j6 = jM11247c;
                    floatingActionButtonElevation3 = floatingActionButtonElevationM11792a;
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11828b(Composer composer2, int i1118) {
                            FloatingActionButtonKt.m11812a(function2, function3, function0, modifier4, z4, shapeM11794c, jM11793b, j6, floatingActionButtonElevation3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11828b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            z3 = z2;
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    shape2 = shape;
                    if (composerMo14944y.mo14935p(shape2)) {
                    }
                    i5 |= i13;
                } else {
                    shape2 = shape;
                }
                i5 |= i13;
            } else {
                shape2 = shape;
            }
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    j5 = j3;
                    if (composerMo14944y.mo14941v(j5)) {
                    }
                    i5 |= i14;
                } else {
                    j5 = j3;
                }
                i5 |= i14;
            } else {
                j5 = j3;
            }
            if ((i3 & 12582912) != 0) {
                if ((i4 & 128) == 0) {
                    i12 = 4194304;
                } else {
                    i12 = 4194304;
                }
                i5 |= i12;
            }
            if ((i3 & 100663296) == 0) {
                if ((i4 & 256) == 0) {
                    floatingActionButtonElevation2 = floatingActionButtonElevation;
                    if (composerMo14944y.mo14935p(floatingActionButtonElevation2)) {
                    }
                    i5 |= i15;
                } else {
                    floatingActionButtonElevation2 = floatingActionButtonElevation;
                }
                i5 |= i15;
            } else {
                floatingActionButtonElevation2 = floatingActionButtonElevation;
            }
            i10 = i4 & 512;
            if (i10 != 0) {
                if ((805306368 & i3) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i11 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i11 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i11;
                }
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 32) != 0) {
                            shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                            i5 &= -458753;
                        } else {
                            shapeM11794c = shape2;
                        }
                        if ((i4 & 64) != 0) {
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM11793b = j5;
                        }
                        if ((i4 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM11247c = j4;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 32) != 0) {
                            shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                            i5 &= -458753;
                        } else {
                            shapeM11794c = shape2;
                        }
                        if ((i4 & 64) != 0) {
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM11793b = j5;
                        }
                        if ((i4 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM11247c = j4;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1387401842, i5, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:364)");
                    }
                    boolean z16 = z3;
                    int i1118 = i5 >> 6;
                    int i1119 = i5 >> 9;
                    m11814c(function0, modifier3, shapeM11794c, jM11793b, jM11247c, floatingActionButtonElevationM11792a, mutableInteractionSource2, ComposableLambdaKt.m16516e(1172118032, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11825b(Composer composer2, int i11110) {
                            if ((i11110 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1172118032, i11110, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:374)");
                            }
                            Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5478x(Modifier.INSTANCE, z3 ? FloatingActionButtonKt.f18095d : FabPrimaryTokens.f23089a.m14182e(), 0.0f, 0.0f, 0.0f, 14, null), z3 ? FloatingActionButtonKt.f18092a : C1840Dp.m23553h(0), 0.0f, z3 ? FloatingActionButtonKt.f18094c : C1840Dp.m23553h(0), 0.0f, 10, null);
                            Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                            Arrangement.Horizontal horizontalM5026g = z3 ? Arrangement.f7231a.m5026g() : Arrangement.f7231a.m5021b();
                            Function2 function4 = function3;
                            boolean z17 = z3;
                            final Function2 function5 = function2;
                            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, verticalM16917i, composer2, 48);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion.m19969a();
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
                            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                            Function2 function2M19970b = companion.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                            function4.invoke(composer2, 0);
                            AnimatedVisibilityKt.m2756i(rowScopeInstance, z17, null, FloatingActionButtonKt.f18097f, FloatingActionButtonKt.f18096e, null, ComposableLambdaKt.m16516e(176242764, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11826b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i11111) {
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(176242764, i11111, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:394)");
                                    }
                                    Modifier.Companion companion2 = Modifier.INSTANCE;
                                    Modifier modifierM21745a = SemanticsModifierKt.m21745a(companion2, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1.1
                                        /* JADX INFO: renamed from: b */
                                        public final void m11827b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11827b((SemanticsPropertyReceiver) obj);
                                            return Unit.f175455a;
                                        }
                                    });
                                    Function2 function6 = function5;
                                    MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l(), composer3, 0);
                                    int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierM21745a);
                                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a2 = companion3.m19969a();
                                    if (!(composer3.getApplier() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.getInserting()) {
                                        composer3.mo14915R(function0M19969a2);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a2 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion3.m19971c());
                                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                                    Function2 function2M19970b2 = companion3.m19970b();
                                    if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                    }
                                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                                    SpacerKt.m5502a(SizeKt.m5479y(companion2, FloatingActionButtonKt.f18093b), composer3, 6);
                                    function6.invoke(composer3, 0);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m11826b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 1600518, 18);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11825b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i1118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1118 & 14) | 12582912 | (i1119 & 896) | (i1119 & 7168) | (57344 & i1119) | (458752 & i1119) | (i1119 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z4 = z16;
                    modifier4 = modifier3;
                    j6 = jM11247c;
                    floatingActionButtonElevation3 = floatingActionButtonElevationM11792a;
                    mutableInteractionSource3 = mutableInteractionSource2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 32) != 0) {
                            shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                            i5 &= -458753;
                        } else {
                            shapeM11794c = shape2;
                        }
                        if ((i4 & 64) != 0) {
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM11793b = j5;
                        }
                        if ((i4 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM11247c = j4;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 32) != 0) {
                            shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                            i5 &= -458753;
                        } else {
                            shapeM11794c = shape2;
                        }
                        if ((i4 & 64) != 0) {
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM11793b = j5;
                        }
                        if ((i4 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM11247c = j4;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1387401842, i5, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:364)");
                    }
                    boolean z17 = z3;
                    int i11110 = i5 >> 6;
                    int i11111 = i5 >> 9;
                    m11814c(function0, modifier3, shapeM11794c, jM11793b, jM11247c, floatingActionButtonElevationM11792a, mutableInteractionSource2, ComposableLambdaKt.m16516e(1172118032, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11825b(Composer composer2, int i11112) {
                            if ((i11112 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1172118032, i11112, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:374)");
                            }
                            Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5478x(Modifier.INSTANCE, z3 ? FloatingActionButtonKt.f18095d : FabPrimaryTokens.f23089a.m14182e(), 0.0f, 0.0f, 0.0f, 14, null), z3 ? FloatingActionButtonKt.f18092a : C1840Dp.m23553h(0), 0.0f, z3 ? FloatingActionButtonKt.f18094c : C1840Dp.m23553h(0), 0.0f, 10, null);
                            Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                            Arrangement.Horizontal horizontalM5026g = z3 ? Arrangement.f7231a.m5026g() : Arrangement.f7231a.m5021b();
                            Function2 function4 = function3;
                            boolean z18 = z3;
                            final Function2 function5 = function2;
                            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, verticalM16917i, composer2, 48);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion.m19969a();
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
                            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                            Function2 function2M19970b = companion.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                            function4.invoke(composer2, 0);
                            AnimatedVisibilityKt.m2756i(rowScopeInstance, z18, null, FloatingActionButtonKt.f18097f, FloatingActionButtonKt.f18096e, null, ComposableLambdaKt.m16516e(176242764, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11826b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i11113) {
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(176242764, i11113, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:394)");
                                    }
                                    Modifier.Companion companion2 = Modifier.INSTANCE;
                                    Modifier modifierM21745a = SemanticsModifierKt.m21745a(companion2, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1.1
                                        /* JADX INFO: renamed from: b */
                                        public final void m11827b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11827b((SemanticsPropertyReceiver) obj);
                                            return Unit.f175455a;
                                        }
                                    });
                                    Function2 function6 = function5;
                                    MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l(), composer3, 0);
                                    int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierM21745a);
                                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a2 = companion3.m19969a();
                                    if (!(composer3.getApplier() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.getInserting()) {
                                        composer3.mo14915R(function0M19969a2);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a2 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion3.m19971c());
                                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                                    Function2 function2M19970b2 = companion3.m19970b();
                                    if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                    }
                                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                                    SpacerKt.m5502a(SizeKt.m5479y(companion2, FloatingActionButtonKt.f18093b), composer3, 6);
                                    function6.invoke(composer3, 0);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m11826b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 1600518, 18);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11825b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i11110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11110 & 14) | 12582912 | (i11111 & 896) | (i11111 & 7168) | (57344 & i11111) | (458752 & i11111) | (i11111 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z4 = z17;
                    modifier4 = modifier3;
                    j6 = jM11247c;
                    floatingActionButtonElevation3 = floatingActionButtonElevationM11792a;
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11828b(Composer composer2, int i11112) {
                            FloatingActionButtonKt.m11812a(function2, function3, function0, modifier4, z4, shapeM11794c, jM11793b, j6, floatingActionButtonElevation3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11828b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= DriveFile.MODE_READ_WRITE;
            if ((i5 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 32) != 0) {
                        shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                        i5 &= -458753;
                    } else {
                        shapeM11794c = shape2;
                    }
                    if ((i4 & 64) != 0) {
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM11793b = j5;
                    }
                    if ((i4 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM11247c = j4;
                    }
                    if ((i4 & 256) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i5 &= -234881025;
                    } else {
                        floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 32) != 0) {
                        shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                        i5 &= -458753;
                    } else {
                        shapeM11794c = shape2;
                    }
                    if ((i4 & 64) != 0) {
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM11793b = j5;
                    }
                    if ((i4 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM11247c = j4;
                    }
                    if ((i4 & 256) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i5 &= -234881025;
                    } else {
                        floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1387401842, i5, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:364)");
                }
                boolean z18 = z3;
                int i11112 = i5 >> 6;
                int i11113 = i5 >> 9;
                m11814c(function0, modifier3, shapeM11794c, jM11793b, jM11247c, floatingActionButtonElevationM11792a, mutableInteractionSource2, ComposableLambdaKt.m16516e(1172118032, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11825b(Composer composer2, int i11114) {
                        if ((i11114 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1172118032, i11114, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:374)");
                        }
                        Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5478x(Modifier.INSTANCE, z3 ? FloatingActionButtonKt.f18095d : FabPrimaryTokens.f23089a.m14182e(), 0.0f, 0.0f, 0.0f, 14, null), z3 ? FloatingActionButtonKt.f18092a : C1840Dp.m23553h(0), 0.0f, z3 ? FloatingActionButtonKt.f18094c : C1840Dp.m23553h(0), 0.0f, 10, null);
                        Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                        Arrangement.Horizontal horizontalM5026g = z3 ? Arrangement.f7231a.m5026g() : Arrangement.f7231a.m5021b();
                        Function2 function4 = function3;
                        boolean z19 = z3;
                        final Function2 function5 = function2;
                        MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, verticalM16917i, composer2, 48);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion.m19969a();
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
                        Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                        Function2 function2M19970b = companion.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                        RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                        function4.invoke(composer2, 0);
                        AnimatedVisibilityKt.m2756i(rowScopeInstance, z19, null, FloatingActionButtonKt.f18097f, FloatingActionButtonKt.f18096e, null, ComposableLambdaKt.m16516e(176242764, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11826b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i11115) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(176242764, i11115, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:394)");
                                }
                                Modifier.Companion companion2 = Modifier.INSTANCE;
                                Modifier modifierM21745a = SemanticsModifierKt.m21745a(companion2, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1.1
                                    /* JADX INFO: renamed from: b */
                                    public final void m11827b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11827b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                });
                                Function2 function6 = function5;
                                MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l(), composer3, 0);
                                int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierM21745a);
                                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a2 = companion3.m19969a();
                                if (!(composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer3.mo14928i();
                                if (composer3.getInserting()) {
                                    composer3.mo14915R(function0M19969a2);
                                } else {
                                    composer3.mo14924e();
                                }
                                Composer composerM15873a2 = Updater.m15873a(composer3);
                                Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion3.m19971c());
                                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                                Function2 function2M19970b2 = companion3.m19970b();
                                if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                }
                                Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                                RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                                SpacerKt.m5502a(SizeKt.m5479y(companion2, FloatingActionButtonKt.f18093b), composer3, 6);
                                function6.invoke(composer3, 0);
                                composer3.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m11826b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 1600518, 18);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11825b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i11112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11112 & 14) | 12582912 | (i11113 & 896) | (i11113 & 7168) | (57344 & i11113) | (458752 & i11113) | (i11113 & 3670016), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z4 = z18;
                modifier4 = modifier3;
                j6 = jM11247c;
                floatingActionButtonElevation3 = floatingActionButtonElevationM11792a;
                mutableInteractionSource3 = mutableInteractionSource2;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 32) != 0) {
                        shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                        i5 &= -458753;
                    } else {
                        shapeM11794c = shape2;
                    }
                    if ((i4 & 64) != 0) {
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM11793b = j5;
                    }
                    if ((i4 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM11247c = j4;
                    }
                    if ((i4 & 256) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i5 &= -234881025;
                    } else {
                        floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 32) != 0) {
                        shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                        i5 &= -458753;
                    } else {
                        shapeM11794c = shape2;
                    }
                    if ((i4 & 64) != 0) {
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM11793b = j5;
                    }
                    if ((i4 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM11247c = j4;
                    }
                    if ((i4 & 256) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i5 &= -234881025;
                    } else {
                        floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1387401842, i5, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:364)");
                }
                boolean z19 = z3;
                int i11114 = i5 >> 6;
                int i11115 = i5 >> 9;
                m11814c(function0, modifier3, shapeM11794c, jM11793b, jM11247c, floatingActionButtonElevationM11792a, mutableInteractionSource2, ComposableLambdaKt.m16516e(1172118032, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11825b(Composer composer2, int i11116) {
                        if ((i11116 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1172118032, i11116, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:374)");
                        }
                        Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5478x(Modifier.INSTANCE, z3 ? FloatingActionButtonKt.f18095d : FabPrimaryTokens.f23089a.m14182e(), 0.0f, 0.0f, 0.0f, 14, null), z3 ? FloatingActionButtonKt.f18092a : C1840Dp.m23553h(0), 0.0f, z3 ? FloatingActionButtonKt.f18094c : C1840Dp.m23553h(0), 0.0f, 10, null);
                        Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                        Arrangement.Horizontal horizontalM5026g = z3 ? Arrangement.f7231a.m5026g() : Arrangement.f7231a.m5021b();
                        Function2 function4 = function3;
                        boolean z110 = z3;
                        final Function2 function5 = function2;
                        MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, verticalM16917i, composer2, 48);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion.m19969a();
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
                        Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                        Function2 function2M19970b = companion.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                        RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                        function4.invoke(composer2, 0);
                        AnimatedVisibilityKt.m2756i(rowScopeInstance, z110, null, FloatingActionButtonKt.f18097f, FloatingActionButtonKt.f18096e, null, ComposableLambdaKt.m16516e(176242764, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11826b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i11117) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(176242764, i11117, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:394)");
                                }
                                Modifier.Companion companion2 = Modifier.INSTANCE;
                                Modifier modifierM21745a = SemanticsModifierKt.m21745a(companion2, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1.1
                                    /* JADX INFO: renamed from: b */
                                    public final void m11827b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11827b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                });
                                Function2 function6 = function5;
                                MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l(), composer3, 0);
                                int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierM21745a);
                                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a2 = companion3.m19969a();
                                if (!(composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer3.mo14928i();
                                if (composer3.getInserting()) {
                                    composer3.mo14915R(function0M19969a2);
                                } else {
                                    composer3.mo14924e();
                                }
                                Composer composerM15873a2 = Updater.m15873a(composer3);
                                Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion3.m19971c());
                                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                                Function2 function2M19970b2 = companion3.m19970b();
                                if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                }
                                Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                                RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                                SpacerKt.m5502a(SizeKt.m5479y(companion2, FloatingActionButtonKt.f18093b), composer3, 6);
                                function6.invoke(composer3, 0);
                                composer3.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m11826b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 1600518, 18);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11825b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i11114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11114 & 14) | 12582912 | (i11115 & 896) | (i11115 & 7168) | (57344 & i11115) | (458752 & i11115) | (i11115 & 3670016), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z4 = z19;
                modifier4 = modifier3;
                j6 = jM11247c;
                floatingActionButtonElevation3 = floatingActionButtonElevationM11792a;
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11828b(Composer composer2, int i11116) {
                        FloatingActionButtonKt.m11812a(function2, function3, function0, modifier4, z4, shapeM11794c, jM11793b, j6, floatingActionButtonElevation3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11828b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                modifier2 = modifier;
                if (composerMo14944y.mo14935p(modifier2)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            i8 = i4 & 16;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                if ((196608 & i3) == 0) {
                    if ((i4 & 32) == 0) {
                        shape2 = shape;
                        if (composerMo14944y.mo14935p(shape2)) {
                        }
                        i5 |= i13;
                    } else {
                        shape2 = shape;
                    }
                    i5 |= i13;
                } else {
                    shape2 = shape;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        j5 = j3;
                        if (composerMo14944y.mo14941v(j5)) {
                        }
                        i5 |= i14;
                    } else {
                        j5 = j3;
                    }
                    i5 |= i14;
                } else {
                    j5 = j3;
                }
                if ((i3 & 12582912) != 0) {
                    if ((i4 & 128) == 0) {
                        i12 = 4194304;
                    } else {
                        i12 = 4194304;
                    }
                    i5 |= i12;
                }
                if ((i3 & 100663296) == 0) {
                    if ((i4 & 256) == 0) {
                        floatingActionButtonElevation2 = floatingActionButtonElevation;
                        if (composerMo14944y.mo14935p(floatingActionButtonElevation2)) {
                        }
                        i5 |= i15;
                    } else {
                        floatingActionButtonElevation2 = floatingActionButtonElevation;
                    }
                    i5 |= i15;
                } else {
                    floatingActionButtonElevation2 = floatingActionButtonElevation;
                }
                i10 = i4 & 512;
                if (i10 != 0) {
                    if ((805306368 & i3) == 0) {
                        if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                            i11 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i11 = DriveFile.MODE_READ_ONLY;
                        }
                        i5 |= i11;
                    }
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i8 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 32) != 0) {
                                shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                                i5 &= -458753;
                            } else {
                                shapeM11794c = shape2;
                            }
                            if ((i4 & 64) != 0) {
                                jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                jM11793b = j5;
                            }
                            if ((i4 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM11247c = j4;
                            }
                            if ((i4 & 256) != 0) {
                                floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                i5 &= -234881025;
                            } else {
                                floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                            }
                            if (i10 != 0) {
                                mutableInteractionSource2 = null;
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        } else {
                            if (i6 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i8 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 32) != 0) {
                                shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                                i5 &= -458753;
                            } else {
                                shapeM11794c = shape2;
                            }
                            if ((i4 & 64) != 0) {
                                jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                jM11793b = j5;
                            }
                            if ((i4 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM11247c = j4;
                            }
                            if ((i4 & 256) != 0) {
                                floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                i5 &= -234881025;
                            } else {
                                floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                            }
                            if (i10 != 0) {
                                mutableInteractionSource2 = null;
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1387401842, i5, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:364)");
                        }
                        boolean z110 = z3;
                        int i11116 = i5 >> 6;
                        int i11117 = i5 >> 9;
                        m11814c(function0, modifier3, shapeM11794c, jM11793b, jM11247c, floatingActionButtonElevationM11792a, mutableInteractionSource2, ComposableLambdaKt.m16516e(1172118032, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11825b(Composer composer2, int i11118) {
                                if ((i11118 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1172118032, i11118, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:374)");
                                }
                                Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5478x(Modifier.INSTANCE, z3 ? FloatingActionButtonKt.f18095d : FabPrimaryTokens.f23089a.m14182e(), 0.0f, 0.0f, 0.0f, 14, null), z3 ? FloatingActionButtonKt.f18092a : C1840Dp.m23553h(0), 0.0f, z3 ? FloatingActionButtonKt.f18094c : C1840Dp.m23553h(0), 0.0f, 10, null);
                                Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                                Arrangement.Horizontal horizontalM5026g = z3 ? Arrangement.f7231a.m5026g() : Arrangement.f7231a.m5021b();
                                Function2 function4 = function3;
                                boolean z111 = z3;
                                final Function2 function5 = function2;
                                MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, verticalM16917i, composer2, 48);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion.m19969a();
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
                                Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                                Function2 function2M19970b = companion.m19970b();
                                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                                RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                                function4.invoke(composer2, 0);
                                AnimatedVisibilityKt.m2756i(rowScopeInstance, z111, null, FloatingActionButtonKt.f18097f, FloatingActionButtonKt.f18096e, null, ComposableLambdaKt.m16516e(176242764, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1
                                    {
                                        super(3);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11826b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i11119) {
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(176242764, i11119, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:394)");
                                        }
                                        Modifier.Companion companion2 = Modifier.INSTANCE;
                                        Modifier modifierM21745a = SemanticsModifierKt.m21745a(companion2, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1.1
                                            /* JADX INFO: renamed from: b */
                                            public final void m11827b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m11827b((SemanticsPropertyReceiver) obj);
                                                return Unit.f175455a;
                                            }
                                        });
                                        Function2 function6 = function5;
                                        MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l(), composer3, 0);
                                        int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                        CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierM21745a);
                                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                        Function0 function0M19969a2 = companion3.m19969a();
                                        if (!(composer3.getApplier() instanceof Applier)) {
                                            ComposablesKt.m14893c();
                                        }
                                        composer3.mo14928i();
                                        if (composer3.getInserting()) {
                                            composer3.mo14915R(function0M19969a2);
                                        } else {
                                            composer3.mo14924e();
                                        }
                                        Composer composerM15873a2 = Updater.m15873a(composer3);
                                        Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion3.m19971c());
                                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                                        Function2 function2M19970b2 = companion3.m19970b();
                                        if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                        }
                                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                                        SpacerKt.m5502a(SizeKt.m5479y(companion2, FloatingActionButtonKt.f18093b), composer3, 6);
                                        function6.invoke(composer3, 0);
                                        composer3.mo14926g();
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                        m11826b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, 1600518, 18);
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11825b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i11116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11116 & 14) | 12582912 | (i11117 & 896) | (i11117 & 7168) | (57344 & i11117) | (458752 & i11117) | (i11117 & 3670016), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z4 = z110;
                        modifier4 = modifier3;
                        j6 = jM11247c;
                        floatingActionButtonElevation3 = floatingActionButtonElevationM11792a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i6 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i8 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 32) != 0) {
                                shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                                i5 &= -458753;
                            } else {
                                shapeM11794c = shape2;
                            }
                            if ((i4 & 64) != 0) {
                                jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                jM11793b = j5;
                            }
                            if ((i4 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM11247c = j4;
                            }
                            if ((i4 & 256) != 0) {
                                floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                i5 &= -234881025;
                            } else {
                                floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                            }
                            if (i10 != 0) {
                                mutableInteractionSource2 = null;
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        } else {
                            if (i6 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i8 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 32) != 0) {
                                shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                                i5 &= -458753;
                            } else {
                                shapeM11794c = shape2;
                            }
                            if ((i4 & 64) != 0) {
                                jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                jM11793b = j5;
                            }
                            if ((i4 & 128) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                                i5 &= -29360129;
                            } else {
                                jM11247c = j4;
                            }
                            if ((i4 & 256) != 0) {
                                floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                i5 &= -234881025;
                            } else {
                                floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                            }
                            if (i10 != 0) {
                                mutableInteractionSource2 = null;
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1387401842, i5, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:364)");
                        }
                        boolean z111 = z3;
                        int i11118 = i5 >> 6;
                        int i11119 = i5 >> 9;
                        m11814c(function0, modifier3, shapeM11794c, jM11793b, jM11247c, floatingActionButtonElevationM11792a, mutableInteractionSource2, ComposableLambdaKt.m16516e(1172118032, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11825b(Composer composer2, int i111110) {
                                if ((i111110 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1172118032, i111110, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:374)");
                                }
                                Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5478x(Modifier.INSTANCE, z3 ? FloatingActionButtonKt.f18095d : FabPrimaryTokens.f23089a.m14182e(), 0.0f, 0.0f, 0.0f, 14, null), z3 ? FloatingActionButtonKt.f18092a : C1840Dp.m23553h(0), 0.0f, z3 ? FloatingActionButtonKt.f18094c : C1840Dp.m23553h(0), 0.0f, 10, null);
                                Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                                Arrangement.Horizontal horizontalM5026g = z3 ? Arrangement.f7231a.m5026g() : Arrangement.f7231a.m5021b();
                                Function2 function4 = function3;
                                boolean z112 = z3;
                                final Function2 function5 = function2;
                                MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, verticalM16917i, composer2, 48);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion.m19969a();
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
                                Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                                Function2 function2M19970b = companion.m19970b();
                                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                                RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                                function4.invoke(composer2, 0);
                                AnimatedVisibilityKt.m2756i(rowScopeInstance, z112, null, FloatingActionButtonKt.f18097f, FloatingActionButtonKt.f18096e, null, ComposableLambdaKt.m16516e(176242764, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1
                                    {
                                        super(3);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11826b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i111111) {
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(176242764, i111111, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:394)");
                                        }
                                        Modifier.Companion companion2 = Modifier.INSTANCE;
                                        Modifier modifierM21745a = SemanticsModifierKt.m21745a(companion2, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1.1
                                            /* JADX INFO: renamed from: b */
                                            public final void m11827b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m11827b((SemanticsPropertyReceiver) obj);
                                                return Unit.f175455a;
                                            }
                                        });
                                        Function2 function6 = function5;
                                        MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l(), composer3, 0);
                                        int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                        CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierM21745a);
                                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                        Function0 function0M19969a2 = companion3.m19969a();
                                        if (!(composer3.getApplier() instanceof Applier)) {
                                            ComposablesKt.m14893c();
                                        }
                                        composer3.mo14928i();
                                        if (composer3.getInserting()) {
                                            composer3.mo14915R(function0M19969a2);
                                        } else {
                                            composer3.mo14924e();
                                        }
                                        Composer composerM15873a2 = Updater.m15873a(composer3);
                                        Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion3.m19971c());
                                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                                        Function2 function2M19970b2 = companion3.m19970b();
                                        if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                        }
                                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                                        SpacerKt.m5502a(SizeKt.m5479y(companion2, FloatingActionButtonKt.f18093b), composer3, 6);
                                        function6.invoke(composer3, 0);
                                        composer3.mo14926g();
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                        m11826b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, 1600518, 18);
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11825b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i11118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11118 & 14) | 12582912 | (i11119 & 896) | (i11119 & 7168) | (57344 & i11119) | (458752 & i11119) | (i11119 & 3670016), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z4 = z111;
                        modifier4 = modifier3;
                        j6 = jM11247c;
                        floatingActionButtonElevation3 = floatingActionButtonElevationM11792a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11828b(Composer composer2, int i111110) {
                                FloatingActionButtonKt.m11812a(function2, function3, function0, modifier4, z4, shapeM11794c, jM11793b, j6, floatingActionButtonElevation3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11828b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= DriveFile.MODE_READ_WRITE;
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 32) != 0) {
                            shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                            i5 &= -458753;
                        } else {
                            shapeM11794c = shape2;
                        }
                        if ((i4 & 64) != 0) {
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM11793b = j5;
                        }
                        if ((i4 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM11247c = j4;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 32) != 0) {
                            shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                            i5 &= -458753;
                        } else {
                            shapeM11794c = shape2;
                        }
                        if ((i4 & 64) != 0) {
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM11793b = j5;
                        }
                        if ((i4 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM11247c = j4;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1387401842, i5, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:364)");
                    }
                    boolean z112 = z3;
                    int i111110 = i5 >> 6;
                    int i111111 = i5 >> 9;
                    m11814c(function0, modifier3, shapeM11794c, jM11793b, jM11247c, floatingActionButtonElevationM11792a, mutableInteractionSource2, ComposableLambdaKt.m16516e(1172118032, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11825b(Composer composer2, int i111112) {
                            if ((i111112 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1172118032, i111112, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:374)");
                            }
                            Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5478x(Modifier.INSTANCE, z3 ? FloatingActionButtonKt.f18095d : FabPrimaryTokens.f23089a.m14182e(), 0.0f, 0.0f, 0.0f, 14, null), z3 ? FloatingActionButtonKt.f18092a : C1840Dp.m23553h(0), 0.0f, z3 ? FloatingActionButtonKt.f18094c : C1840Dp.m23553h(0), 0.0f, 10, null);
                            Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                            Arrangement.Horizontal horizontalM5026g = z3 ? Arrangement.f7231a.m5026g() : Arrangement.f7231a.m5021b();
                            Function2 function4 = function3;
                            boolean z113 = z3;
                            final Function2 function5 = function2;
                            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, verticalM16917i, composer2, 48);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion.m19969a();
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
                            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                            Function2 function2M19970b = companion.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                            function4.invoke(composer2, 0);
                            AnimatedVisibilityKt.m2756i(rowScopeInstance, z113, null, FloatingActionButtonKt.f18097f, FloatingActionButtonKt.f18096e, null, ComposableLambdaKt.m16516e(176242764, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11826b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i111113) {
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(176242764, i111113, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:394)");
                                    }
                                    Modifier.Companion companion2 = Modifier.INSTANCE;
                                    Modifier modifierM21745a = SemanticsModifierKt.m21745a(companion2, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1.1
                                        /* JADX INFO: renamed from: b */
                                        public final void m11827b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11827b((SemanticsPropertyReceiver) obj);
                                            return Unit.f175455a;
                                        }
                                    });
                                    Function2 function6 = function5;
                                    MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l(), composer3, 0);
                                    int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierM21745a);
                                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a2 = companion3.m19969a();
                                    if (!(composer3.getApplier() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.getInserting()) {
                                        composer3.mo14915R(function0M19969a2);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a2 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion3.m19971c());
                                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                                    Function2 function2M19970b2 = companion3.m19970b();
                                    if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                    }
                                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                                    SpacerKt.m5502a(SizeKt.m5479y(companion2, FloatingActionButtonKt.f18093b), composer3, 6);
                                    function6.invoke(composer3, 0);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m11826b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 1600518, 18);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11825b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i111110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111110 & 14) | 12582912 | (i111111 & 896) | (i111111 & 7168) | (57344 & i111111) | (458752 & i111111) | (i111111 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z4 = z112;
                    modifier4 = modifier3;
                    j6 = jM11247c;
                    floatingActionButtonElevation3 = floatingActionButtonElevationM11792a;
                    mutableInteractionSource3 = mutableInteractionSource2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 32) != 0) {
                            shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                            i5 &= -458753;
                        } else {
                            shapeM11794c = shape2;
                        }
                        if ((i4 & 64) != 0) {
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM11793b = j5;
                        }
                        if ((i4 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM11247c = j4;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 32) != 0) {
                            shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                            i5 &= -458753;
                        } else {
                            shapeM11794c = shape2;
                        }
                        if ((i4 & 64) != 0) {
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM11793b = j5;
                        }
                        if ((i4 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM11247c = j4;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1387401842, i5, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:364)");
                    }
                    boolean z113 = z3;
                    int i111112 = i5 >> 6;
                    int i111113 = i5 >> 9;
                    m11814c(function0, modifier3, shapeM11794c, jM11793b, jM11247c, floatingActionButtonElevationM11792a, mutableInteractionSource2, ComposableLambdaKt.m16516e(1172118032, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11825b(Composer composer2, int i111114) {
                            if ((i111114 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1172118032, i111114, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:374)");
                            }
                            Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5478x(Modifier.INSTANCE, z3 ? FloatingActionButtonKt.f18095d : FabPrimaryTokens.f23089a.m14182e(), 0.0f, 0.0f, 0.0f, 14, null), z3 ? FloatingActionButtonKt.f18092a : C1840Dp.m23553h(0), 0.0f, z3 ? FloatingActionButtonKt.f18094c : C1840Dp.m23553h(0), 0.0f, 10, null);
                            Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                            Arrangement.Horizontal horizontalM5026g = z3 ? Arrangement.f7231a.m5026g() : Arrangement.f7231a.m5021b();
                            Function2 function4 = function3;
                            boolean z114 = z3;
                            final Function2 function5 = function2;
                            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, verticalM16917i, composer2, 48);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion.m19969a();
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
                            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                            Function2 function2M19970b = companion.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                            function4.invoke(composer2, 0);
                            AnimatedVisibilityKt.m2756i(rowScopeInstance, z114, null, FloatingActionButtonKt.f18097f, FloatingActionButtonKt.f18096e, null, ComposableLambdaKt.m16516e(176242764, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11826b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i111115) {
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(176242764, i111115, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:394)");
                                    }
                                    Modifier.Companion companion2 = Modifier.INSTANCE;
                                    Modifier modifierM21745a = SemanticsModifierKt.m21745a(companion2, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1.1
                                        /* JADX INFO: renamed from: b */
                                        public final void m11827b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11827b((SemanticsPropertyReceiver) obj);
                                            return Unit.f175455a;
                                        }
                                    });
                                    Function2 function6 = function5;
                                    MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l(), composer3, 0);
                                    int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierM21745a);
                                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a2 = companion3.m19969a();
                                    if (!(composer3.getApplier() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.getInserting()) {
                                        composer3.mo14915R(function0M19969a2);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a2 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion3.m19971c());
                                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                                    Function2 function2M19970b2 = companion3.m19970b();
                                    if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                    }
                                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                                    SpacerKt.m5502a(SizeKt.m5479y(companion2, FloatingActionButtonKt.f18093b), composer3, 6);
                                    function6.invoke(composer3, 0);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m11826b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 1600518, 18);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11825b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i111112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111112 & 14) | 12582912 | (i111113 & 896) | (i111113 & 7168) | (57344 & i111113) | (458752 & i111113) | (i111113 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z4 = z113;
                    modifier4 = modifier3;
                    j6 = jM11247c;
                    floatingActionButtonElevation3 = floatingActionButtonElevationM11792a;
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11828b(Composer composer2, int i111114) {
                            FloatingActionButtonKt.m11812a(function2, function3, function0, modifier4, z4, shapeM11794c, jM11793b, j6, floatingActionButtonElevation3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11828b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            z3 = z2;
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    shape2 = shape;
                    if (composerMo14944y.mo14935p(shape2)) {
                    }
                    i5 |= i13;
                } else {
                    shape2 = shape;
                }
                i5 |= i13;
            } else {
                shape2 = shape;
            }
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    j5 = j3;
                    if (composerMo14944y.mo14941v(j5)) {
                    }
                    i5 |= i14;
                } else {
                    j5 = j3;
                }
                i5 |= i14;
            } else {
                j5 = j3;
            }
            if ((i3 & 12582912) != 0) {
                if ((i4 & 128) == 0) {
                    i12 = 4194304;
                } else {
                    i12 = 4194304;
                }
                i5 |= i12;
            }
            if ((i3 & 100663296) == 0) {
                if ((i4 & 256) == 0) {
                    floatingActionButtonElevation2 = floatingActionButtonElevation;
                    if (composerMo14944y.mo14935p(floatingActionButtonElevation2)) {
                    }
                    i5 |= i15;
                } else {
                    floatingActionButtonElevation2 = floatingActionButtonElevation;
                }
                i5 |= i15;
            } else {
                floatingActionButtonElevation2 = floatingActionButtonElevation;
            }
            i10 = i4 & 512;
            if (i10 != 0) {
                if ((805306368 & i3) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i11 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i11 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i11;
                }
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 32) != 0) {
                            shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                            i5 &= -458753;
                        } else {
                            shapeM11794c = shape2;
                        }
                        if ((i4 & 64) != 0) {
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM11793b = j5;
                        }
                        if ((i4 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM11247c = j4;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 32) != 0) {
                            shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                            i5 &= -458753;
                        } else {
                            shapeM11794c = shape2;
                        }
                        if ((i4 & 64) != 0) {
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM11793b = j5;
                        }
                        if ((i4 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM11247c = j4;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1387401842, i5, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:364)");
                    }
                    boolean z114 = z3;
                    int i111114 = i5 >> 6;
                    int i111115 = i5 >> 9;
                    m11814c(function0, modifier3, shapeM11794c, jM11793b, jM11247c, floatingActionButtonElevationM11792a, mutableInteractionSource2, ComposableLambdaKt.m16516e(1172118032, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11825b(Composer composer2, int i111116) {
                            if ((i111116 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1172118032, i111116, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:374)");
                            }
                            Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5478x(Modifier.INSTANCE, z3 ? FloatingActionButtonKt.f18095d : FabPrimaryTokens.f23089a.m14182e(), 0.0f, 0.0f, 0.0f, 14, null), z3 ? FloatingActionButtonKt.f18092a : C1840Dp.m23553h(0), 0.0f, z3 ? FloatingActionButtonKt.f18094c : C1840Dp.m23553h(0), 0.0f, 10, null);
                            Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                            Arrangement.Horizontal horizontalM5026g = z3 ? Arrangement.f7231a.m5026g() : Arrangement.f7231a.m5021b();
                            Function2 function4 = function3;
                            boolean z115 = z3;
                            final Function2 function5 = function2;
                            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, verticalM16917i, composer2, 48);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion.m19969a();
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
                            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                            Function2 function2M19970b = companion.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                            function4.invoke(composer2, 0);
                            AnimatedVisibilityKt.m2756i(rowScopeInstance, z115, null, FloatingActionButtonKt.f18097f, FloatingActionButtonKt.f18096e, null, ComposableLambdaKt.m16516e(176242764, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11826b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i111117) {
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(176242764, i111117, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:394)");
                                    }
                                    Modifier.Companion companion2 = Modifier.INSTANCE;
                                    Modifier modifierM21745a = SemanticsModifierKt.m21745a(companion2, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1.1
                                        /* JADX INFO: renamed from: b */
                                        public final void m11827b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11827b((SemanticsPropertyReceiver) obj);
                                            return Unit.f175455a;
                                        }
                                    });
                                    Function2 function6 = function5;
                                    MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l(), composer3, 0);
                                    int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierM21745a);
                                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a2 = companion3.m19969a();
                                    if (!(composer3.getApplier() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.getInserting()) {
                                        composer3.mo14915R(function0M19969a2);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a2 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion3.m19971c());
                                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                                    Function2 function2M19970b2 = companion3.m19970b();
                                    if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                    }
                                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                                    SpacerKt.m5502a(SizeKt.m5479y(companion2, FloatingActionButtonKt.f18093b), composer3, 6);
                                    function6.invoke(composer3, 0);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m11826b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 1600518, 18);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11825b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i111114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111114 & 14) | 12582912 | (i111115 & 896) | (i111115 & 7168) | (57344 & i111115) | (458752 & i111115) | (i111115 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z4 = z114;
                    modifier4 = modifier3;
                    j6 = jM11247c;
                    floatingActionButtonElevation3 = floatingActionButtonElevationM11792a;
                    mutableInteractionSource3 = mutableInteractionSource2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 32) != 0) {
                            shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                            i5 &= -458753;
                        } else {
                            shapeM11794c = shape2;
                        }
                        if ((i4 & 64) != 0) {
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM11793b = j5;
                        }
                        if ((i4 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM11247c = j4;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 32) != 0) {
                            shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                            i5 &= -458753;
                        } else {
                            shapeM11794c = shape2;
                        }
                        if ((i4 & 64) != 0) {
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM11793b = j5;
                        }
                        if ((i4 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM11247c = j4;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1387401842, i5, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:364)");
                    }
                    boolean z115 = z3;
                    int i111116 = i5 >> 6;
                    int i111117 = i5 >> 9;
                    m11814c(function0, modifier3, shapeM11794c, jM11793b, jM11247c, floatingActionButtonElevationM11792a, mutableInteractionSource2, ComposableLambdaKt.m16516e(1172118032, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11825b(Composer composer2, int i111118) {
                            if ((i111118 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1172118032, i111118, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:374)");
                            }
                            Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5478x(Modifier.INSTANCE, z3 ? FloatingActionButtonKt.f18095d : FabPrimaryTokens.f23089a.m14182e(), 0.0f, 0.0f, 0.0f, 14, null), z3 ? FloatingActionButtonKt.f18092a : C1840Dp.m23553h(0), 0.0f, z3 ? FloatingActionButtonKt.f18094c : C1840Dp.m23553h(0), 0.0f, 10, null);
                            Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                            Arrangement.Horizontal horizontalM5026g = z3 ? Arrangement.f7231a.m5026g() : Arrangement.f7231a.m5021b();
                            Function2 function4 = function3;
                            boolean z116 = z3;
                            final Function2 function5 = function2;
                            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, verticalM16917i, composer2, 48);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion.m19969a();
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
                            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                            Function2 function2M19970b = companion.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                            function4.invoke(composer2, 0);
                            AnimatedVisibilityKt.m2756i(rowScopeInstance, z116, null, FloatingActionButtonKt.f18097f, FloatingActionButtonKt.f18096e, null, ComposableLambdaKt.m16516e(176242764, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11826b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i111119) {
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(176242764, i111119, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:394)");
                                    }
                                    Modifier.Companion companion2 = Modifier.INSTANCE;
                                    Modifier modifierM21745a = SemanticsModifierKt.m21745a(companion2, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1.1
                                        /* JADX INFO: renamed from: b */
                                        public final void m11827b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11827b((SemanticsPropertyReceiver) obj);
                                            return Unit.f175455a;
                                        }
                                    });
                                    Function2 function6 = function5;
                                    MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l(), composer3, 0);
                                    int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierM21745a);
                                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a2 = companion3.m19969a();
                                    if (!(composer3.getApplier() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.getInserting()) {
                                        composer3.mo14915R(function0M19969a2);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a2 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion3.m19971c());
                                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                                    Function2 function2M19970b2 = companion3.m19970b();
                                    if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                    }
                                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                                    SpacerKt.m5502a(SizeKt.m5479y(companion2, FloatingActionButtonKt.f18093b), composer3, 6);
                                    function6.invoke(composer3, 0);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m11826b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 1600518, 18);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11825b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111116 & 14) | 12582912 | (i111117 & 896) | (i111117 & 7168) | (57344 & i111117) | (458752 & i111117) | (i111117 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z4 = z115;
                    modifier4 = modifier3;
                    j6 = jM11247c;
                    floatingActionButtonElevation3 = floatingActionButtonElevationM11792a;
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11828b(Composer composer2, int i111118) {
                            FloatingActionButtonKt.m11812a(function2, function3, function0, modifier4, z4, shapeM11794c, jM11793b, j6, floatingActionButtonElevation3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11828b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= DriveFile.MODE_READ_WRITE;
            if ((i5 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 32) != 0) {
                        shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                        i5 &= -458753;
                    } else {
                        shapeM11794c = shape2;
                    }
                    if ((i4 & 64) != 0) {
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM11793b = j5;
                    }
                    if ((i4 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM11247c = j4;
                    }
                    if ((i4 & 256) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i5 &= -234881025;
                    } else {
                        floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 32) != 0) {
                        shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                        i5 &= -458753;
                    } else {
                        shapeM11794c = shape2;
                    }
                    if ((i4 & 64) != 0) {
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM11793b = j5;
                    }
                    if ((i4 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM11247c = j4;
                    }
                    if ((i4 & 256) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i5 &= -234881025;
                    } else {
                        floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1387401842, i5, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:364)");
                }
                boolean z116 = z3;
                int i111118 = i5 >> 6;
                int i111119 = i5 >> 9;
                m11814c(function0, modifier3, shapeM11794c, jM11793b, jM11247c, floatingActionButtonElevationM11792a, mutableInteractionSource2, ComposableLambdaKt.m16516e(1172118032, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11825b(Composer composer2, int i1111110) {
                        if ((i1111110 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1172118032, i1111110, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:374)");
                        }
                        Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5478x(Modifier.INSTANCE, z3 ? FloatingActionButtonKt.f18095d : FabPrimaryTokens.f23089a.m14182e(), 0.0f, 0.0f, 0.0f, 14, null), z3 ? FloatingActionButtonKt.f18092a : C1840Dp.m23553h(0), 0.0f, z3 ? FloatingActionButtonKt.f18094c : C1840Dp.m23553h(0), 0.0f, 10, null);
                        Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                        Arrangement.Horizontal horizontalM5026g = z3 ? Arrangement.f7231a.m5026g() : Arrangement.f7231a.m5021b();
                        Function2 function4 = function3;
                        boolean z117 = z3;
                        final Function2 function5 = function2;
                        MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, verticalM16917i, composer2, 48);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion.m19969a();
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
                        Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                        Function2 function2M19970b = companion.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                        RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                        function4.invoke(composer2, 0);
                        AnimatedVisibilityKt.m2756i(rowScopeInstance, z117, null, FloatingActionButtonKt.f18097f, FloatingActionButtonKt.f18096e, null, ComposableLambdaKt.m16516e(176242764, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11826b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i1111111) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(176242764, i1111111, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:394)");
                                }
                                Modifier.Companion companion2 = Modifier.INSTANCE;
                                Modifier modifierM21745a = SemanticsModifierKt.m21745a(companion2, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1.1
                                    /* JADX INFO: renamed from: b */
                                    public final void m11827b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11827b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                });
                                Function2 function6 = function5;
                                MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l(), composer3, 0);
                                int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierM21745a);
                                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a2 = companion3.m19969a();
                                if (!(composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer3.mo14928i();
                                if (composer3.getInserting()) {
                                    composer3.mo14915R(function0M19969a2);
                                } else {
                                    composer3.mo14924e();
                                }
                                Composer composerM15873a2 = Updater.m15873a(composer3);
                                Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion3.m19971c());
                                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                                Function2 function2M19970b2 = companion3.m19970b();
                                if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                }
                                Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                                RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                                SpacerKt.m5502a(SizeKt.m5479y(companion2, FloatingActionButtonKt.f18093b), composer3, 6);
                                function6.invoke(composer3, 0);
                                composer3.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m11826b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 1600518, 18);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11825b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i111118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111118 & 14) | 12582912 | (i111119 & 896) | (i111119 & 7168) | (57344 & i111119) | (458752 & i111119) | (i111119 & 3670016), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z4 = z116;
                modifier4 = modifier3;
                j6 = jM11247c;
                floatingActionButtonElevation3 = floatingActionButtonElevationM11792a;
                mutableInteractionSource3 = mutableInteractionSource2;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 32) != 0) {
                        shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                        i5 &= -458753;
                    } else {
                        shapeM11794c = shape2;
                    }
                    if ((i4 & 64) != 0) {
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM11793b = j5;
                    }
                    if ((i4 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM11247c = j4;
                    }
                    if ((i4 & 256) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i5 &= -234881025;
                    } else {
                        floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 32) != 0) {
                        shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                        i5 &= -458753;
                    } else {
                        shapeM11794c = shape2;
                    }
                    if ((i4 & 64) != 0) {
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM11793b = j5;
                    }
                    if ((i4 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM11247c = j4;
                    }
                    if ((i4 & 256) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i5 &= -234881025;
                    } else {
                        floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1387401842, i5, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:364)");
                }
                boolean z117 = z3;
                int i1111110 = i5 >> 6;
                int i1111111 = i5 >> 9;
                m11814c(function0, modifier3, shapeM11794c, jM11793b, jM11247c, floatingActionButtonElevationM11792a, mutableInteractionSource2, ComposableLambdaKt.m16516e(1172118032, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11825b(Composer composer2, int i1111112) {
                        if ((i1111112 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1172118032, i1111112, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:374)");
                        }
                        Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5478x(Modifier.INSTANCE, z3 ? FloatingActionButtonKt.f18095d : FabPrimaryTokens.f23089a.m14182e(), 0.0f, 0.0f, 0.0f, 14, null), z3 ? FloatingActionButtonKt.f18092a : C1840Dp.m23553h(0), 0.0f, z3 ? FloatingActionButtonKt.f18094c : C1840Dp.m23553h(0), 0.0f, 10, null);
                        Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                        Arrangement.Horizontal horizontalM5026g = z3 ? Arrangement.f7231a.m5026g() : Arrangement.f7231a.m5021b();
                        Function2 function4 = function3;
                        boolean z118 = z3;
                        final Function2 function5 = function2;
                        MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, verticalM16917i, composer2, 48);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion.m19969a();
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
                        Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                        Function2 function2M19970b = companion.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                        RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                        function4.invoke(composer2, 0);
                        AnimatedVisibilityKt.m2756i(rowScopeInstance, z118, null, FloatingActionButtonKt.f18097f, FloatingActionButtonKt.f18096e, null, ComposableLambdaKt.m16516e(176242764, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11826b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i1111113) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(176242764, i1111113, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:394)");
                                }
                                Modifier.Companion companion2 = Modifier.INSTANCE;
                                Modifier modifierM21745a = SemanticsModifierKt.m21745a(companion2, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1.1
                                    /* JADX INFO: renamed from: b */
                                    public final void m11827b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11827b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                });
                                Function2 function6 = function5;
                                MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l(), composer3, 0);
                                int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierM21745a);
                                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a2 = companion3.m19969a();
                                if (!(composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer3.mo14928i();
                                if (composer3.getInserting()) {
                                    composer3.mo14915R(function0M19969a2);
                                } else {
                                    composer3.mo14924e();
                                }
                                Composer composerM15873a2 = Updater.m15873a(composer3);
                                Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion3.m19971c());
                                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                                Function2 function2M19970b2 = companion3.m19970b();
                                if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                }
                                Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                                RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                                SpacerKt.m5502a(SizeKt.m5479y(companion2, FloatingActionButtonKt.f18093b), composer3, 6);
                                function6.invoke(composer3, 0);
                                composer3.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m11826b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 1600518, 18);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11825b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i1111110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111110 & 14) | 12582912 | (i1111111 & 896) | (i1111111 & 7168) | (57344 & i1111111) | (458752 & i1111111) | (i1111111 & 3670016), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z4 = z117;
                modifier4 = modifier3;
                j6 = jM11247c;
                floatingActionButtonElevation3 = floatingActionButtonElevationM11792a;
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11828b(Composer composer2, int i1111112) {
                        FloatingActionButtonKt.m11812a(function2, function3, function0, modifier4, z4, shapeM11794c, jM11793b, j6, floatingActionButtonElevation3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11828b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        modifier2 = modifier;
        i8 = i4 & 16;
        if (i8 != 0) {
            if ((i3 & 24576) == 0) {
                z3 = z2;
                if (composerMo14944y.mo14938s(z3)) {
                    i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i9 = Segment.SIZE;
                }
                i5 |= i9;
            }
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    shape2 = shape;
                    if (composerMo14944y.mo14935p(shape2)) {
                    }
                    i5 |= i13;
                } else {
                    shape2 = shape;
                }
                i5 |= i13;
            } else {
                shape2 = shape;
            }
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    j5 = j3;
                    if (composerMo14944y.mo14941v(j5)) {
                    }
                    i5 |= i14;
                } else {
                    j5 = j3;
                }
                i5 |= i14;
            } else {
                j5 = j3;
            }
            if ((i3 & 12582912) != 0) {
                if ((i4 & 128) == 0) {
                    i12 = 4194304;
                } else {
                    i12 = 4194304;
                }
                i5 |= i12;
            }
            if ((i3 & 100663296) == 0) {
                if ((i4 & 256) == 0) {
                    floatingActionButtonElevation2 = floatingActionButtonElevation;
                    if (composerMo14944y.mo14935p(floatingActionButtonElevation2)) {
                    }
                    i5 |= i15;
                } else {
                    floatingActionButtonElevation2 = floatingActionButtonElevation;
                }
                i5 |= i15;
            } else {
                floatingActionButtonElevation2 = floatingActionButtonElevation;
            }
            i10 = i4 & 512;
            if (i10 != 0) {
                if ((805306368 & i3) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i11 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i11 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i11;
                }
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 32) != 0) {
                            shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                            i5 &= -458753;
                        } else {
                            shapeM11794c = shape2;
                        }
                        if ((i4 & 64) != 0) {
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM11793b = j5;
                        }
                        if ((i4 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM11247c = j4;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 32) != 0) {
                            shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                            i5 &= -458753;
                        } else {
                            shapeM11794c = shape2;
                        }
                        if ((i4 & 64) != 0) {
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM11793b = j5;
                        }
                        if ((i4 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM11247c = j4;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1387401842, i5, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:364)");
                    }
                    boolean z118 = z3;
                    int i1111112 = i5 >> 6;
                    int i1111113 = i5 >> 9;
                    m11814c(function0, modifier3, shapeM11794c, jM11793b, jM11247c, floatingActionButtonElevationM11792a, mutableInteractionSource2, ComposableLambdaKt.m16516e(1172118032, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11825b(Composer composer2, int i1111114) {
                            if ((i1111114 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1172118032, i1111114, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:374)");
                            }
                            Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5478x(Modifier.INSTANCE, z3 ? FloatingActionButtonKt.f18095d : FabPrimaryTokens.f23089a.m14182e(), 0.0f, 0.0f, 0.0f, 14, null), z3 ? FloatingActionButtonKt.f18092a : C1840Dp.m23553h(0), 0.0f, z3 ? FloatingActionButtonKt.f18094c : C1840Dp.m23553h(0), 0.0f, 10, null);
                            Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                            Arrangement.Horizontal horizontalM5026g = z3 ? Arrangement.f7231a.m5026g() : Arrangement.f7231a.m5021b();
                            Function2 function4 = function3;
                            boolean z119 = z3;
                            final Function2 function5 = function2;
                            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, verticalM16917i, composer2, 48);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion.m19969a();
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
                            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                            Function2 function2M19970b = companion.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                            function4.invoke(composer2, 0);
                            AnimatedVisibilityKt.m2756i(rowScopeInstance, z119, null, FloatingActionButtonKt.f18097f, FloatingActionButtonKt.f18096e, null, ComposableLambdaKt.m16516e(176242764, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11826b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i1111115) {
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(176242764, i1111115, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:394)");
                                    }
                                    Modifier.Companion companion2 = Modifier.INSTANCE;
                                    Modifier modifierM21745a = SemanticsModifierKt.m21745a(companion2, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1.1
                                        /* JADX INFO: renamed from: b */
                                        public final void m11827b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11827b((SemanticsPropertyReceiver) obj);
                                            return Unit.f175455a;
                                        }
                                    });
                                    Function2 function6 = function5;
                                    MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l(), composer3, 0);
                                    int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierM21745a);
                                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a2 = companion3.m19969a();
                                    if (!(composer3.getApplier() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.getInserting()) {
                                        composer3.mo14915R(function0M19969a2);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a2 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion3.m19971c());
                                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                                    Function2 function2M19970b2 = companion3.m19970b();
                                    if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                    }
                                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                                    SpacerKt.m5502a(SizeKt.m5479y(companion2, FloatingActionButtonKt.f18093b), composer3, 6);
                                    function6.invoke(composer3, 0);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m11826b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 1600518, 18);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11825b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i1111112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111112 & 14) | 12582912 | (i1111113 & 896) | (i1111113 & 7168) | (57344 & i1111113) | (458752 & i1111113) | (i1111113 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z4 = z118;
                    modifier4 = modifier3;
                    j6 = jM11247c;
                    floatingActionButtonElevation3 = floatingActionButtonElevationM11792a;
                    mutableInteractionSource3 = mutableInteractionSource2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 32) != 0) {
                            shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                            i5 &= -458753;
                        } else {
                            shapeM11794c = shape2;
                        }
                        if ((i4 & 64) != 0) {
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM11793b = j5;
                        }
                        if ((i4 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM11247c = j4;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 32) != 0) {
                            shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                            i5 &= -458753;
                        } else {
                            shapeM11794c = shape2;
                        }
                        if ((i4 & 64) != 0) {
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM11793b = j5;
                        }
                        if ((i4 & 128) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                            i5 &= -29360129;
                        } else {
                            jM11247c = j4;
                        }
                        if ((i4 & 256) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i5 &= -234881025;
                        } else {
                            floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                        }
                        if (i10 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1387401842, i5, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:364)");
                    }
                    boolean z119 = z3;
                    int i1111114 = i5 >> 6;
                    int i1111115 = i5 >> 9;
                    m11814c(function0, modifier3, shapeM11794c, jM11793b, jM11247c, floatingActionButtonElevationM11792a, mutableInteractionSource2, ComposableLambdaKt.m16516e(1172118032, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11825b(Composer composer2, int i1111116) {
                            if ((i1111116 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1172118032, i1111116, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:374)");
                            }
                            Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5478x(Modifier.INSTANCE, z3 ? FloatingActionButtonKt.f18095d : FabPrimaryTokens.f23089a.m14182e(), 0.0f, 0.0f, 0.0f, 14, null), z3 ? FloatingActionButtonKt.f18092a : C1840Dp.m23553h(0), 0.0f, z3 ? FloatingActionButtonKt.f18094c : C1840Dp.m23553h(0), 0.0f, 10, null);
                            Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                            Arrangement.Horizontal horizontalM5026g = z3 ? Arrangement.f7231a.m5026g() : Arrangement.f7231a.m5021b();
                            Function2 function4 = function3;
                            boolean z1110 = z3;
                            final Function2 function5 = function2;
                            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, verticalM16917i, composer2, 48);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion.m19969a();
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
                            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                            Function2 function2M19970b = companion.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                            function4.invoke(composer2, 0);
                            AnimatedVisibilityKt.m2756i(rowScopeInstance, z1110, null, FloatingActionButtonKt.f18097f, FloatingActionButtonKt.f18096e, null, ComposableLambdaKt.m16516e(176242764, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11826b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i1111117) {
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(176242764, i1111117, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:394)");
                                    }
                                    Modifier.Companion companion2 = Modifier.INSTANCE;
                                    Modifier modifierM21745a = SemanticsModifierKt.m21745a(companion2, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1.1
                                        /* JADX INFO: renamed from: b */
                                        public final void m11827b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11827b((SemanticsPropertyReceiver) obj);
                                            return Unit.f175455a;
                                        }
                                    });
                                    Function2 function6 = function5;
                                    MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l(), composer3, 0);
                                    int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierM21745a);
                                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a2 = companion3.m19969a();
                                    if (!(composer3.getApplier() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.getInserting()) {
                                        composer3.mo14915R(function0M19969a2);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a2 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion3.m19971c());
                                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                                    Function2 function2M19970b2 = companion3.m19970b();
                                    if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                    }
                                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                                    SpacerKt.m5502a(SizeKt.m5479y(companion2, FloatingActionButtonKt.f18093b), composer3, 6);
                                    function6.invoke(composer3, 0);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m11826b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 1600518, 18);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11825b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i1111114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111114 & 14) | 12582912 | (i1111115 & 896) | (i1111115 & 7168) | (57344 & i1111115) | (458752 & i1111115) | (i1111115 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z4 = z119;
                    modifier4 = modifier3;
                    j6 = jM11247c;
                    floatingActionButtonElevation3 = floatingActionButtonElevationM11792a;
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11828b(Composer composer2, int i1111116) {
                            FloatingActionButtonKt.m11812a(function2, function3, function0, modifier4, z4, shapeM11794c, jM11793b, j6, floatingActionButtonElevation3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11828b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= DriveFile.MODE_READ_WRITE;
            if ((i5 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 32) != 0) {
                        shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                        i5 &= -458753;
                    } else {
                        shapeM11794c = shape2;
                    }
                    if ((i4 & 64) != 0) {
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM11793b = j5;
                    }
                    if ((i4 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM11247c = j4;
                    }
                    if ((i4 & 256) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i5 &= -234881025;
                    } else {
                        floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 32) != 0) {
                        shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                        i5 &= -458753;
                    } else {
                        shapeM11794c = shape2;
                    }
                    if ((i4 & 64) != 0) {
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM11793b = j5;
                    }
                    if ((i4 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM11247c = j4;
                    }
                    if ((i4 & 256) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i5 &= -234881025;
                    } else {
                        floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1387401842, i5, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:364)");
                }
                boolean z1110 = z3;
                int i1111116 = i5 >> 6;
                int i1111117 = i5 >> 9;
                m11814c(function0, modifier3, shapeM11794c, jM11793b, jM11247c, floatingActionButtonElevationM11792a, mutableInteractionSource2, ComposableLambdaKt.m16516e(1172118032, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11825b(Composer composer2, int i1111118) {
                        if ((i1111118 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1172118032, i1111118, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:374)");
                        }
                        Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5478x(Modifier.INSTANCE, z3 ? FloatingActionButtonKt.f18095d : FabPrimaryTokens.f23089a.m14182e(), 0.0f, 0.0f, 0.0f, 14, null), z3 ? FloatingActionButtonKt.f18092a : C1840Dp.m23553h(0), 0.0f, z3 ? FloatingActionButtonKt.f18094c : C1840Dp.m23553h(0), 0.0f, 10, null);
                        Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                        Arrangement.Horizontal horizontalM5026g = z3 ? Arrangement.f7231a.m5026g() : Arrangement.f7231a.m5021b();
                        Function2 function4 = function3;
                        boolean z1111 = z3;
                        final Function2 function5 = function2;
                        MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, verticalM16917i, composer2, 48);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion.m19969a();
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
                        Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                        Function2 function2M19970b = companion.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                        RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                        function4.invoke(composer2, 0);
                        AnimatedVisibilityKt.m2756i(rowScopeInstance, z1111, null, FloatingActionButtonKt.f18097f, FloatingActionButtonKt.f18096e, null, ComposableLambdaKt.m16516e(176242764, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11826b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i1111119) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(176242764, i1111119, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:394)");
                                }
                                Modifier.Companion companion2 = Modifier.INSTANCE;
                                Modifier modifierM21745a = SemanticsModifierKt.m21745a(companion2, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1.1
                                    /* JADX INFO: renamed from: b */
                                    public final void m11827b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11827b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                });
                                Function2 function6 = function5;
                                MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l(), composer3, 0);
                                int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierM21745a);
                                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a2 = companion3.m19969a();
                                if (!(composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer3.mo14928i();
                                if (composer3.getInserting()) {
                                    composer3.mo14915R(function0M19969a2);
                                } else {
                                    composer3.mo14924e();
                                }
                                Composer composerM15873a2 = Updater.m15873a(composer3);
                                Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion3.m19971c());
                                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                                Function2 function2M19970b2 = companion3.m19970b();
                                if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                }
                                Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                                RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                                SpacerKt.m5502a(SizeKt.m5479y(companion2, FloatingActionButtonKt.f18093b), composer3, 6);
                                function6.invoke(composer3, 0);
                                composer3.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m11826b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 1600518, 18);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11825b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i1111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111116 & 14) | 12582912 | (i1111117 & 896) | (i1111117 & 7168) | (57344 & i1111117) | (458752 & i1111117) | (i1111117 & 3670016), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z4 = z1110;
                modifier4 = modifier3;
                j6 = jM11247c;
                floatingActionButtonElevation3 = floatingActionButtonElevationM11792a;
                mutableInteractionSource3 = mutableInteractionSource2;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 32) != 0) {
                        shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                        i5 &= -458753;
                    } else {
                        shapeM11794c = shape2;
                    }
                    if ((i4 & 64) != 0) {
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM11793b = j5;
                    }
                    if ((i4 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM11247c = j4;
                    }
                    if ((i4 & 256) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i5 &= -234881025;
                    } else {
                        floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 32) != 0) {
                        shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                        i5 &= -458753;
                    } else {
                        shapeM11794c = shape2;
                    }
                    if ((i4 & 64) != 0) {
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM11793b = j5;
                    }
                    if ((i4 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM11247c = j4;
                    }
                    if ((i4 & 256) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i5 &= -234881025;
                    } else {
                        floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1387401842, i5, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:364)");
                }
                boolean z1111 = z3;
                int i1111118 = i5 >> 6;
                int i1111119 = i5 >> 9;
                m11814c(function0, modifier3, shapeM11794c, jM11793b, jM11247c, floatingActionButtonElevationM11792a, mutableInteractionSource2, ComposableLambdaKt.m16516e(1172118032, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11825b(Composer composer2, int i11111110) {
                        if ((i11111110 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1172118032, i11111110, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:374)");
                        }
                        Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5478x(Modifier.INSTANCE, z3 ? FloatingActionButtonKt.f18095d : FabPrimaryTokens.f23089a.m14182e(), 0.0f, 0.0f, 0.0f, 14, null), z3 ? FloatingActionButtonKt.f18092a : C1840Dp.m23553h(0), 0.0f, z3 ? FloatingActionButtonKt.f18094c : C1840Dp.m23553h(0), 0.0f, 10, null);
                        Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                        Arrangement.Horizontal horizontalM5026g = z3 ? Arrangement.f7231a.m5026g() : Arrangement.f7231a.m5021b();
                        Function2 function4 = function3;
                        boolean z1112 = z3;
                        final Function2 function5 = function2;
                        MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, verticalM16917i, composer2, 48);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion.m19969a();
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
                        Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                        Function2 function2M19970b = companion.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                        RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                        function4.invoke(composer2, 0);
                        AnimatedVisibilityKt.m2756i(rowScopeInstance, z1112, null, FloatingActionButtonKt.f18097f, FloatingActionButtonKt.f18096e, null, ComposableLambdaKt.m16516e(176242764, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11826b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i11111111) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(176242764, i11111111, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:394)");
                                }
                                Modifier.Companion companion2 = Modifier.INSTANCE;
                                Modifier modifierM21745a = SemanticsModifierKt.m21745a(companion2, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1.1
                                    /* JADX INFO: renamed from: b */
                                    public final void m11827b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11827b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                });
                                Function2 function6 = function5;
                                MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l(), composer3, 0);
                                int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierM21745a);
                                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a2 = companion3.m19969a();
                                if (!(composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer3.mo14928i();
                                if (composer3.getInserting()) {
                                    composer3.mo14915R(function0M19969a2);
                                } else {
                                    composer3.mo14924e();
                                }
                                Composer composerM15873a2 = Updater.m15873a(composer3);
                                Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion3.m19971c());
                                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                                Function2 function2M19970b2 = companion3.m19970b();
                                if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                }
                                Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                                RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                                SpacerKt.m5502a(SizeKt.m5479y(companion2, FloatingActionButtonKt.f18093b), composer3, 6);
                                function6.invoke(composer3, 0);
                                composer3.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m11826b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 1600518, 18);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11825b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i1111118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111118 & 14) | 12582912 | (i1111119 & 896) | (i1111119 & 7168) | (57344 & i1111119) | (458752 & i1111119) | (i1111119 & 3670016), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z4 = z1111;
                modifier4 = modifier3;
                j6 = jM11247c;
                floatingActionButtonElevation3 = floatingActionButtonElevationM11792a;
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11828b(Composer composer2, int i11111110) {
                        FloatingActionButtonKt.m11812a(function2, function3, function0, modifier4, z4, shapeM11794c, jM11793b, j6, floatingActionButtonElevation3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11828b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        z3 = z2;
        if ((196608 & i3) == 0) {
            if ((i4 & 32) == 0) {
                shape2 = shape;
                if (composerMo14944y.mo14935p(shape2)) {
                }
                i5 |= i13;
            } else {
                shape2 = shape;
            }
            i5 |= i13;
        } else {
            shape2 = shape;
        }
        if ((1572864 & i3) == 0) {
            if ((i4 & 64) == 0) {
                j5 = j3;
                if (composerMo14944y.mo14941v(j5)) {
                }
                i5 |= i14;
            } else {
                j5 = j3;
            }
            i5 |= i14;
        } else {
            j5 = j3;
        }
        if ((i3 & 12582912) != 0) {
            if ((i4 & 128) == 0) {
                i12 = 4194304;
            } else {
                i12 = 4194304;
            }
            i5 |= i12;
        }
        if ((i3 & 100663296) == 0) {
            if ((i4 & 256) == 0) {
                floatingActionButtonElevation2 = floatingActionButtonElevation;
                if (composerMo14944y.mo14935p(floatingActionButtonElevation2)) {
                }
                i5 |= i15;
            } else {
                floatingActionButtonElevation2 = floatingActionButtonElevation;
            }
            i5 |= i15;
        } else {
            floatingActionButtonElevation2 = floatingActionButtonElevation;
        }
        i10 = i4 & 512;
        if (i10 != 0) {
            if ((805306368 & i3) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i11 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i11 = DriveFile.MODE_READ_ONLY;
                }
                i5 |= i11;
            }
            if ((i5 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 32) != 0) {
                        shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                        i5 &= -458753;
                    } else {
                        shapeM11794c = shape2;
                    }
                    if ((i4 & 64) != 0) {
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM11793b = j5;
                    }
                    if ((i4 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM11247c = j4;
                    }
                    if ((i4 & 256) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i5 &= -234881025;
                    } else {
                        floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 32) != 0) {
                        shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                        i5 &= -458753;
                    } else {
                        shapeM11794c = shape2;
                    }
                    if ((i4 & 64) != 0) {
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM11793b = j5;
                    }
                    if ((i4 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM11247c = j4;
                    }
                    if ((i4 & 256) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i5 &= -234881025;
                    } else {
                        floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1387401842, i5, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:364)");
                }
                boolean z1112 = z3;
                int i11111110 = i5 >> 6;
                int i11111111 = i5 >> 9;
                m11814c(function0, modifier3, shapeM11794c, jM11793b, jM11247c, floatingActionButtonElevationM11792a, mutableInteractionSource2, ComposableLambdaKt.m16516e(1172118032, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11825b(Composer composer2, int i11111112) {
                        if ((i11111112 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1172118032, i11111112, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:374)");
                        }
                        Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5478x(Modifier.INSTANCE, z3 ? FloatingActionButtonKt.f18095d : FabPrimaryTokens.f23089a.m14182e(), 0.0f, 0.0f, 0.0f, 14, null), z3 ? FloatingActionButtonKt.f18092a : C1840Dp.m23553h(0), 0.0f, z3 ? FloatingActionButtonKt.f18094c : C1840Dp.m23553h(0), 0.0f, 10, null);
                        Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                        Arrangement.Horizontal horizontalM5026g = z3 ? Arrangement.f7231a.m5026g() : Arrangement.f7231a.m5021b();
                        Function2 function4 = function3;
                        boolean z1113 = z3;
                        final Function2 function5 = function2;
                        MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, verticalM16917i, composer2, 48);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion.m19969a();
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
                        Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                        Function2 function2M19970b = companion.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                        RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                        function4.invoke(composer2, 0);
                        AnimatedVisibilityKt.m2756i(rowScopeInstance, z1113, null, FloatingActionButtonKt.f18097f, FloatingActionButtonKt.f18096e, null, ComposableLambdaKt.m16516e(176242764, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11826b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i11111113) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(176242764, i11111113, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:394)");
                                }
                                Modifier.Companion companion2 = Modifier.INSTANCE;
                                Modifier modifierM21745a = SemanticsModifierKt.m21745a(companion2, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1.1
                                    /* JADX INFO: renamed from: b */
                                    public final void m11827b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11827b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                });
                                Function2 function6 = function5;
                                MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l(), composer3, 0);
                                int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierM21745a);
                                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a2 = companion3.m19969a();
                                if (!(composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer3.mo14928i();
                                if (composer3.getInserting()) {
                                    composer3.mo14915R(function0M19969a2);
                                } else {
                                    composer3.mo14924e();
                                }
                                Composer composerM15873a2 = Updater.m15873a(composer3);
                                Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion3.m19971c());
                                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                                Function2 function2M19970b2 = companion3.m19970b();
                                if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                }
                                Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                                RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                                SpacerKt.m5502a(SizeKt.m5479y(companion2, FloatingActionButtonKt.f18093b), composer3, 6);
                                function6.invoke(composer3, 0);
                                composer3.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m11826b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 1600518, 18);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11825b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i11111110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11111110 & 14) | 12582912 | (i11111111 & 896) | (i11111111 & 7168) | (57344 & i11111111) | (458752 & i11111111) | (i11111111 & 3670016), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z4 = z1112;
                modifier4 = modifier3;
                j6 = jM11247c;
                floatingActionButtonElevation3 = floatingActionButtonElevationM11792a;
                mutableInteractionSource3 = mutableInteractionSource2;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 32) != 0) {
                        shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                        i5 &= -458753;
                    } else {
                        shapeM11794c = shape2;
                    }
                    if ((i4 & 64) != 0) {
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM11793b = j5;
                    }
                    if ((i4 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM11247c = j4;
                    }
                    if ((i4 & 256) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i5 &= -234881025;
                    } else {
                        floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 32) != 0) {
                        shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                        i5 &= -458753;
                    } else {
                        shapeM11794c = shape2;
                    }
                    if ((i4 & 64) != 0) {
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM11793b = j5;
                    }
                    if ((i4 & 128) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                        i5 &= -29360129;
                    } else {
                        jM11247c = j4;
                    }
                    if ((i4 & 256) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i5 &= -234881025;
                    } else {
                        floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                    }
                    if (i10 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1387401842, i5, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:364)");
                }
                boolean z1113 = z3;
                int i11111112 = i5 >> 6;
                int i11111113 = i5 >> 9;
                m11814c(function0, modifier3, shapeM11794c, jM11793b, jM11247c, floatingActionButtonElevationM11792a, mutableInteractionSource2, ComposableLambdaKt.m16516e(1172118032, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11825b(Composer composer2, int i11111114) {
                        if ((i11111114 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1172118032, i11111114, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:374)");
                        }
                        Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5478x(Modifier.INSTANCE, z3 ? FloatingActionButtonKt.f18095d : FabPrimaryTokens.f23089a.m14182e(), 0.0f, 0.0f, 0.0f, 14, null), z3 ? FloatingActionButtonKt.f18092a : C1840Dp.m23553h(0), 0.0f, z3 ? FloatingActionButtonKt.f18094c : C1840Dp.m23553h(0), 0.0f, 10, null);
                        Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                        Arrangement.Horizontal horizontalM5026g = z3 ? Arrangement.f7231a.m5026g() : Arrangement.f7231a.m5021b();
                        Function2 function4 = function3;
                        boolean z1114 = z3;
                        final Function2 function5 = function2;
                        MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, verticalM16917i, composer2, 48);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion.m19969a();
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
                        Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                        Function2 function2M19970b = companion.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                        RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                        function4.invoke(composer2, 0);
                        AnimatedVisibilityKt.m2756i(rowScopeInstance, z1114, null, FloatingActionButtonKt.f18097f, FloatingActionButtonKt.f18096e, null, ComposableLambdaKt.m16516e(176242764, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11826b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i11111115) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(176242764, i11111115, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:394)");
                                }
                                Modifier.Companion companion2 = Modifier.INSTANCE;
                                Modifier modifierM21745a = SemanticsModifierKt.m21745a(companion2, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1.1
                                    /* JADX INFO: renamed from: b */
                                    public final void m11827b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11827b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                });
                                Function2 function6 = function5;
                                MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l(), composer3, 0);
                                int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierM21745a);
                                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a2 = companion3.m19969a();
                                if (!(composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer3.mo14928i();
                                if (composer3.getInserting()) {
                                    composer3.mo14915R(function0M19969a2);
                                } else {
                                    composer3.mo14924e();
                                }
                                Composer composerM15873a2 = Updater.m15873a(composer3);
                                Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion3.m19971c());
                                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                                Function2 function2M19970b2 = companion3.m19970b();
                                if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                }
                                Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                                RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                                SpacerKt.m5502a(SizeKt.m5479y(companion2, FloatingActionButtonKt.f18093b), composer3, 6);
                                function6.invoke(composer3, 0);
                                composer3.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m11826b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 1600518, 18);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11825b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i11111112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11111112 & 14) | 12582912 | (i11111113 & 896) | (i11111113 & 7168) | (57344 & i11111113) | (458752 & i11111113) | (i11111113 & 3670016), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z4 = z1113;
                modifier4 = modifier3;
                j6 = jM11247c;
                floatingActionButtonElevation3 = floatingActionButtonElevationM11792a;
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11828b(Composer composer2, int i11111114) {
                        FloatingActionButtonKt.m11812a(function2, function3, function0, modifier4, z4, shapeM11794c, jM11793b, j6, floatingActionButtonElevation3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11828b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= DriveFile.MODE_READ_WRITE;
        if ((i5 & 306783379) == 306783378) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    z3 = true;
                }
                if ((i4 & 32) != 0) {
                    shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                    i5 &= -458753;
                } else {
                    shapeM11794c = shape2;
                }
                if ((i4 & 64) != 0) {
                    jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                    i5 &= -3670017;
                } else {
                    jM11793b = j5;
                }
                if ((i4 & 128) != 0) {
                    jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                    i5 &= -29360129;
                } else {
                    jM11247c = j4;
                }
                if ((i4 & 256) != 0) {
                    floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                    i5 &= -234881025;
                } else {
                    floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                }
                if (i10 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
            } else {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    z3 = true;
                }
                if ((i4 & 32) != 0) {
                    shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                    i5 &= -458753;
                } else {
                    shapeM11794c = shape2;
                }
                if ((i4 & 64) != 0) {
                    jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                    i5 &= -3670017;
                } else {
                    jM11793b = j5;
                }
                if ((i4 & 128) != 0) {
                    jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                    i5 &= -29360129;
                } else {
                    jM11247c = j4;
                }
                if ((i4 & 256) != 0) {
                    floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                    i5 &= -234881025;
                } else {
                    floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                }
                if (i10 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1387401842, i5, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:364)");
            }
            boolean z1114 = z3;
            int i11111114 = i5 >> 6;
            int i11111115 = i5 >> 9;
            m11814c(function0, modifier3, shapeM11794c, jM11793b, jM11247c, floatingActionButtonElevationM11792a, mutableInteractionSource2, ComposableLambdaKt.m16516e(1172118032, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11825b(Composer composer2, int i11111116) {
                    if ((i11111116 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1172118032, i11111116, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:374)");
                    }
                    Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5478x(Modifier.INSTANCE, z3 ? FloatingActionButtonKt.f18095d : FabPrimaryTokens.f23089a.m14182e(), 0.0f, 0.0f, 0.0f, 14, null), z3 ? FloatingActionButtonKt.f18092a : C1840Dp.m23553h(0), 0.0f, z3 ? FloatingActionButtonKt.f18094c : C1840Dp.m23553h(0), 0.0f, 10, null);
                    Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                    Arrangement.Horizontal horizontalM5026g = z3 ? Arrangement.f7231a.m5026g() : Arrangement.f7231a.m5021b();
                    Function2 function4 = function3;
                    boolean z1115 = z3;
                    final Function2 function5 = function2;
                    MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, verticalM16917i, composer2, 48);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a = companion.m19969a();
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
                    Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                    Function2 function2M19970b = companion.m19970b();
                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                    RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                    function4.invoke(composer2, 0);
                    AnimatedVisibilityKt.m2756i(rowScopeInstance, z1115, null, FloatingActionButtonKt.f18097f, FloatingActionButtonKt.f18096e, null, ComposableLambdaKt.m16516e(176242764, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11826b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i11111117) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(176242764, i11111117, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:394)");
                            }
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            Modifier modifierM21745a = SemanticsModifierKt.m21745a(companion2, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m11827b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11827b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            });
                            Function2 function6 = function5;
                            MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l(), composer3, 0);
                            int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                            CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierM21745a);
                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a2 = companion3.m19969a();
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer3.mo14928i();
                            if (composer3.getInserting()) {
                                composer3.mo14915R(function0M19969a2);
                            } else {
                                composer3.mo14924e();
                            }
                            Composer composerM15873a2 = Updater.m15873a(composer3);
                            Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion3.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                            Function2 function2M19970b2 = companion3.m19970b();
                            if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                            RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                            SpacerKt.m5502a(SizeKt.m5479y(companion2, FloatingActionButtonKt.f18093b), composer3, 6);
                            function6.invoke(composer3, 0);
                            composer3.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m11826b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, 1600518, 18);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11825b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i11111114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11111114 & 14) | 12582912 | (i11111115 & 896) | (i11111115 & 7168) | (57344 & i11111115) | (458752 & i11111115) | (i11111115 & 3670016), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z4 = z1114;
            modifier4 = modifier3;
            j6 = jM11247c;
            floatingActionButtonElevation3 = floatingActionButtonElevationM11792a;
            mutableInteractionSource3 = mutableInteractionSource2;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    z3 = true;
                }
                if ((i4 & 32) != 0) {
                    shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                    i5 &= -458753;
                } else {
                    shapeM11794c = shape2;
                }
                if ((i4 & 64) != 0) {
                    jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                    i5 &= -3670017;
                } else {
                    jM11793b = j5;
                }
                if ((i4 & 128) != 0) {
                    jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                    i5 &= -29360129;
                } else {
                    jM11247c = j4;
                }
                if ((i4 & 256) != 0) {
                    floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                    i5 &= -234881025;
                } else {
                    floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                }
                if (i10 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
            } else {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    z3 = true;
                }
                if ((i4 & 32) != 0) {
                    shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                    i5 &= -458753;
                } else {
                    shapeM11794c = shape2;
                }
                if ((i4 & 64) != 0) {
                    jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                    i5 &= -3670017;
                } else {
                    jM11793b = j5;
                }
                if ((i4 & 128) != 0) {
                    jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 18) & 14);
                    i5 &= -29360129;
                } else {
                    jM11247c = j4;
                }
                if ((i4 & 256) != 0) {
                    floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                    i5 &= -234881025;
                } else {
                    floatingActionButtonElevationM11792a = floatingActionButtonElevation2;
                }
                if (i10 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1387401842, i5, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:364)");
            }
            boolean z1115 = z3;
            int i11111116 = i5 >> 6;
            int i11111117 = i5 >> 9;
            m11814c(function0, modifier3, shapeM11794c, jM11793b, jM11247c, floatingActionButtonElevationM11792a, mutableInteractionSource2, ComposableLambdaKt.m16516e(1172118032, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11825b(Composer composer2, int i11111118) {
                    if ((i11111118 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1172118032, i11111118, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:374)");
                    }
                    Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5478x(Modifier.INSTANCE, z3 ? FloatingActionButtonKt.f18095d : FabPrimaryTokens.f23089a.m14182e(), 0.0f, 0.0f, 0.0f, 14, null), z3 ? FloatingActionButtonKt.f18092a : C1840Dp.m23553h(0), 0.0f, z3 ? FloatingActionButtonKt.f18094c : C1840Dp.m23553h(0), 0.0f, 10, null);
                    Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                    Arrangement.Horizontal horizontalM5026g = z3 ? Arrangement.f7231a.m5026g() : Arrangement.f7231a.m5021b();
                    Function2 function4 = function3;
                    boolean z1116 = z3;
                    final Function2 function5 = function2;
                    MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, verticalM16917i, composer2, 48);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a = companion.m19969a();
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
                    Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                    Function2 function2M19970b = companion.m19970b();
                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                    RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                    function4.invoke(composer2, 0);
                    AnimatedVisibilityKt.m2756i(rowScopeInstance, z1116, null, FloatingActionButtonKt.f18097f, FloatingActionButtonKt.f18096e, null, ComposableLambdaKt.m16516e(176242764, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11826b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i11111119) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(176242764, i11111119, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:394)");
                            }
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            Modifier modifierM21745a = SemanticsModifierKt.m21745a(companion2, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3$1$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m11827b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11827b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            });
                            Function2 function6 = function5;
                            MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l(), composer3, 0);
                            int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                            CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierM21745a);
                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a2 = companion3.m19969a();
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer3.mo14928i();
                            if (composer3.getInserting()) {
                                composer3.mo14915R(function0M19969a2);
                            } else {
                                composer3.mo14924e();
                            }
                            Composer composerM15873a2 = Updater.m15873a(composer3);
                            Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion3.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                            Function2 function2M19970b2 = companion3.m19970b();
                            if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                            RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                            SpacerKt.m5502a(SizeKt.m5479y(companion2, FloatingActionButtonKt.f18093b), composer3, 6);
                            function6.invoke(composer3, 0);
                            composer3.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m11826b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, 1600518, 18);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11825b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i11111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11111116 & 14) | 12582912 | (i11111117 & 896) | (i11111117 & 7168) | (57344 & i11111117) | (458752 & i11111117) | (i11111117 & 3670016), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z4 = z1115;
            modifier4 = modifier3;
            j6 = jM11247c;
            floatingActionButtonElevation3 = floatingActionButtonElevationM11792a;
            mutableInteractionSource3 = mutableInteractionSource2;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11828b(Composer composer2, int i11111118) {
                    FloatingActionButtonKt.m11812a(function2, function3, function0, modifier4, z4, shapeM11794c, jM11793b, j6, floatingActionButtonElevation3, mutableInteractionSource3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11828b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x013c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x013e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0141  */
    /* JADX WARN: Code duplicated, block: B:117:0x0148  */
    /* JADX WARN: Code duplicated, block: B:118:0x0153  */
    /* JADX WARN: Code duplicated, block: B:121:0x0159  */
    /* JADX WARN: Code duplicated, block: B:124:0x0166  */
    /* JADX WARN: Code duplicated, block: B:125:0x0177  */
    /* JADX WARN: Code duplicated, block: B:128:0x017f  */
    /* JADX WARN: Code duplicated, block: B:129:0x0196  */
    /* JADX WARN: Code duplicated, block: B:131:0x019c  */
    /* JADX WARN: Code duplicated, block: B:133:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:136:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:139:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:143:0x020d  */
    /* JADX WARN: Code duplicated, block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Code duplicated, block: B:34:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073  */
    /* JADX WARN: Code duplicated, block: B:45:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:61:0x009f  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:83:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:94:0x0106  */
    /* JADX WARN: Code duplicated, block: B:96:0x0113  */
    /* JADX INFO: renamed from: b */
    public static final void m11813b(final Function0 function0, Modifier modifier, Shape shape, long j3, long j4, FloatingActionButtonElevation floatingActionButtonElevation, MutableInteractionSource mutableInteractionSource, final Function3 function3, Composer composer, final int i3, final int i4) {
        int i5;
        Shape shape2;
        long jM11793b;
        long j5;
        FloatingActionButtonElevation floatingActionButtonElevationM11792a;
        int i6;
        int i7;
        int i8;
        Modifier modifier2;
        Shape shapeM11794c;
        int i9;
        long jM11247c;
        int i10;
        MutableInteractionSource mutableInteractionSource2;
        int i11;
        FloatingActionButtonElevation floatingActionButtonElevation2;
        MutableInteractionSource mutableInteractionSource3;
        final Shape shape3;
        final long j6;
        final long j7;
        final Modifier modifier3;
        final FloatingActionButtonElevation floatingActionButtonElevation3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i12;
        Composer composerMo14944y = composer.mo14944y(-326283107);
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
                i5 |= composerMo14944y.mo14935p(modifier) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                if ((i4 & 4) == 0) {
                    shape2 = shape;
                    int i14 = composerMo14944y.mo14935p(shape2) ? 256 : 128;
                    i5 |= i14;
                } else {
                    shape2 = shape;
                }
                i5 |= i14;
            } else {
                shape2 = shape;
            }
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    jM11793b = j3;
                    int i15 = composerMo14944y.mo14941v(jM11793b) ? C13781a.f101803n : 1024;
                    i5 |= i15;
                } else {
                    jM11793b = j3;
                }
                i5 |= i15;
            } else {
                jM11793b = j3;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    j5 = j4;
                    if (composerMo14944y.mo14941v(j5)) {
                        i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i12;
                } else {
                    j5 = j4;
                }
                i12 = Segment.SIZE;
                i5 |= i12;
            } else {
                j5 = j4;
            }
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    floatingActionButtonElevationM11792a = floatingActionButtonElevation;
                    int i16 = composerMo14944y.mo14935p(floatingActionButtonElevationM11792a) ? 131072 : 65536;
                    i5 |= i16;
                } else {
                    floatingActionButtonElevationM11792a = floatingActionButtonElevation;
                }
                i5 |= i16;
            } else {
                floatingActionButtonElevationM11792a = floatingActionButtonElevation;
            }
            i6 = i4 & 64;
            if (i6 != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i7 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i7 = 524288;
                }
                i5 |= i7;
            }
            if ((i4 & 128) != 0) {
                i5 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i8 = 8388608;
                } else {
                    i8 = 4194304;
                }
                i5 |= i8;
            }
            if ((4793491 & i5) == 4793490 || !composerMo14944y.mo14921b()) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                    } else {
                        shapeM11794c = shape2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i9 = i5 & (-57345);
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                    } else {
                        i9 = i5;
                        jM11247c = j5;
                    }
                    if ((i4 & 32) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i10 = i9 & (-458753);
                    } else {
                        i10 = i9;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    i11 = i10;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
                    shape2 = shapeM11794c;
                    j5 = jM11247c;
                    jM11793b = jM11793b;
                } else {
                    composerMo14944y.mo14930k();
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                    }
                    modifier2 = modifier;
                    mutableInteractionSource2 = mutableInteractionSource;
                    i11 = i5;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-326283107, i11, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:291)");
                }
                m11814c(function0, modifier2, shape2, jM11793b, j5, floatingActionButtonElevation2, mutableInteractionSource2, ComposableLambdaKt.m16516e(398457247, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11823b(Composer composer2, int i17) {
                        if ((i17 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(398457247, i17, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:301)");
                        }
                        Modifier modifierM5393k = PaddingKt.m5393k(SizeKt.m5478x(Modifier.INSTANCE, FloatingActionButtonKt.f18095d, 0.0f, 0.0f, 0.0f, 14, null), FloatingActionButtonKt.f18094c, 0.0f, 2, null);
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM5021b = Arrangement.f7231a.m5021b();
                        Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                        Function3 function4 = function3;
                        MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalOrVerticalM5021b, verticalM16917i, composer2, 54);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5393k);
                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion.m19969a();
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
                        Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                        Function2 function2M19970b = companion.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                        function4.invoke(RowScopeInstance.f7721a, composer2, 6);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11823b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (i11 & 3670016), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                mutableInteractionSource3 = mutableInteractionSource2;
                shape3 = shape2;
                j6 = jM11793b;
                j7 = j5;
                modifier3 = modifier2;
                floatingActionButtonElevation3 = floatingActionButtonElevation2;
            } else {
                composerMo14944y.mo14930k();
                modifier3 = modifier;
                mutableInteractionSource3 = mutableInteractionSource;
                shape3 = shape2;
                j6 = jM11793b;
                j7 = j5;
                floatingActionButtonElevation3 = floatingActionButtonElevationM11792a;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource3;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11824b(Composer composer2, int i17) {
                        FloatingActionButtonKt.m11813b(function0, modifier3, shape3, j6, j7, floatingActionButtonElevation3, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11824b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        if ((i3 & 384) == 0) {
            if ((i4 & 4) == 0) {
                shape2 = shape;
                if (composerMo14944y.mo14935p(shape2)) {
                }
                i5 |= i14;
            } else {
                shape2 = shape;
            }
            i5 |= i14;
        } else {
            shape2 = shape;
        }
        if ((i3 & 3072) == 0) {
            if ((i4 & 8) == 0) {
                jM11793b = j3;
                if (composerMo14944y.mo14941v(jM11793b)) {
                }
                i5 |= i15;
            } else {
                jM11793b = j3;
            }
            i5 |= i15;
        } else {
            jM11793b = j3;
        }
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                j5 = j4;
                if (composerMo14944y.mo14941v(j5)) {
                    i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i12;
            } else {
                j5 = j4;
            }
            i12 = Segment.SIZE;
            i5 |= i12;
        } else {
            j5 = j4;
        }
        if ((196608 & i3) == 0) {
            if ((i4 & 32) == 0) {
                floatingActionButtonElevationM11792a = floatingActionButtonElevation;
                if (composerMo14944y.mo14935p(floatingActionButtonElevationM11792a)) {
                }
                i5 |= i16;
            } else {
                floatingActionButtonElevationM11792a = floatingActionButtonElevation;
            }
            i5 |= i16;
        } else {
            floatingActionButtonElevationM11792a = floatingActionButtonElevation;
        }
        i6 = i4 & 64;
        if (i6 != 0) {
            i5 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                i7 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i7 = 524288;
            }
            i5 |= i7;
        }
        if ((i4 & 128) != 0) {
            i5 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i8 = 8388608;
            } else {
                i8 = 4194304;
            }
            i5 |= i8;
        }
        if ((4793491 & i5) == 4793490) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                    shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                } else {
                    shapeM11794c = shape2;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                }
                if ((i4 & 16) != 0) {
                    i9 = i5 & (-57345);
                    jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                } else {
                    i9 = i5;
                    jM11247c = j5;
                }
                if ((i4 & 32) != 0) {
                    floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                    i10 = i9 & (-458753);
                } else {
                    i10 = i9;
                }
                if (i6 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                i11 = i10;
                floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
                shape2 = shapeM11794c;
                j5 = jM11247c;
                jM11793b = jM11793b;
            } else {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                    shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                } else {
                    shapeM11794c = shape2;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                }
                if ((i4 & 16) != 0) {
                    i9 = i5 & (-57345);
                    jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                } else {
                    i9 = i5;
                    jM11247c = j5;
                }
                if ((i4 & 32) != 0) {
                    floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                    i10 = i9 & (-458753);
                } else {
                    i10 = i9;
                }
                if (i6 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                i11 = i10;
                floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
                shape2 = shapeM11794c;
                j5 = jM11247c;
                jM11793b = jM11793b;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-326283107, i11, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:291)");
            }
            m11814c(function0, modifier2, shape2, jM11793b, j5, floatingActionButtonElevation2, mutableInteractionSource2, ComposableLambdaKt.m16516e(398457247, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11823b(Composer composer2, int i17) {
                    if ((i17 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(398457247, i17, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:301)");
                    }
                    Modifier modifierM5393k = PaddingKt.m5393k(SizeKt.m5478x(Modifier.INSTANCE, FloatingActionButtonKt.f18095d, 0.0f, 0.0f, 0.0f, 14, null), FloatingActionButtonKt.f18094c, 0.0f, 2, null);
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM5021b = Arrangement.f7231a.m5021b();
                    Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                    Function3 function4 = function3;
                    MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalOrVerticalM5021b, verticalM16917i, composer2, 54);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5393k);
                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a = companion.m19969a();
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
                    Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                    Function2 function2M19970b = companion.m19970b();
                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                    function4.invoke(RowScopeInstance.f7721a, composer2, 6);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11823b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (i11 & 3670016), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            mutableInteractionSource3 = mutableInteractionSource2;
            shape3 = shape2;
            j6 = jM11793b;
            j7 = j5;
            modifier3 = modifier2;
            floatingActionButtonElevation3 = floatingActionButtonElevation2;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                    shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                } else {
                    shapeM11794c = shape2;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                }
                if ((i4 & 16) != 0) {
                    i9 = i5 & (-57345);
                    jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                } else {
                    i9 = i5;
                    jM11247c = j5;
                }
                if ((i4 & 32) != 0) {
                    floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                    i10 = i9 & (-458753);
                } else {
                    i10 = i9;
                }
                if (i6 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                i11 = i10;
                floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
                shape2 = shapeM11794c;
                j5 = jM11247c;
                jM11793b = jM11793b;
            } else {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                    shapeM11794c = FloatingActionButtonDefaults.f18057a.m11794c(composerMo14944y, 6);
                } else {
                    shapeM11794c = shape2;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                }
                if ((i4 & 16) != 0) {
                    i9 = i5 & (-57345);
                    jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                } else {
                    i9 = i5;
                    jM11247c = j5;
                }
                if ((i4 & 32) != 0) {
                    floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                    i10 = i9 & (-458753);
                } else {
                    i10 = i9;
                }
                if (i6 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                i11 = i10;
                floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
                shape2 = shapeM11794c;
                j5 = jM11247c;
                jM11793b = jM11793b;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-326283107, i11, -1, "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:291)");
            }
            m11814c(function0, modifier2, shape2, jM11793b, j5, floatingActionButtonElevation2, mutableInteractionSource2, ComposableLambdaKt.m16516e(398457247, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$1
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11823b(Composer composer2, int i17) {
                    if ((i17 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(398457247, i17, -1, "androidx.compose.material3.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:301)");
                    }
                    Modifier modifierM5393k = PaddingKt.m5393k(SizeKt.m5478x(Modifier.INSTANCE, FloatingActionButtonKt.f18095d, 0.0f, 0.0f, 0.0f, 14, null), FloatingActionButtonKt.f18094c, 0.0f, 2, null);
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM5021b = Arrangement.f7231a.m5021b();
                    Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                    Function3 function4 = function3;
                    MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalOrVerticalM5021b, verticalM16917i, composer2, 54);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5393k);
                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a = companion.m19969a();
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
                    Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                    Function2 function2M19970b = companion.m19970b();
                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                    function4.invoke(RowScopeInstance.f7721a, composer2, 6);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11823b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i11 & 14) | 12582912 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (i11 & 3670016), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            mutableInteractionSource3 = mutableInteractionSource2;
            shape3 = shape2;
            j6 = jM11793b;
            j7 = j5;
            modifier3 = modifier2;
            floatingActionButtonElevation3 = floatingActionButtonElevation2;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final MutableInteractionSource mutableInteractionSource5 = mutableInteractionSource3;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11824b(Composer composer2, int i17) {
                    FloatingActionButtonKt.m11813b(function0, modifier3, shape3, j6, j7, floatingActionButtonElevation3, mutableInteractionSource5, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11824b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x013d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x013f  */
    /* JADX WARN: Code duplicated, block: B:114:0x0142  */
    /* JADX WARN: Code duplicated, block: B:117:0x0149  */
    /* JADX WARN: Code duplicated, block: B:118:0x0154  */
    /* JADX WARN: Code duplicated, block: B:121:0x015a  */
    /* JADX WARN: Code duplicated, block: B:124:0x0167  */
    /* JADX WARN: Code duplicated, block: B:125:0x0176  */
    /* JADX WARN: Code duplicated, block: B:128:0x017e  */
    /* JADX WARN: Code duplicated, block: B:129:0x0195  */
    /* JADX WARN: Code duplicated, block: B:131:0x019b  */
    /* JADX WARN: Code duplicated, block: B:132:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:135:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:138:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:140:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:142:0x01df  */
    /* JADX WARN: Code duplicated, block: B:145:0x0241  */
    /* JADX WARN: Code duplicated, block: B:149:0x0252  */
    /* JADX WARN: Code duplicated, block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Code duplicated, block: B:34:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073  */
    /* JADX WARN: Code duplicated, block: B:45:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:61:0x009f  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:83:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:94:0x0106  */
    /* JADX WARN: Code duplicated, block: B:96:0x0113  */
    /* JADX INFO: renamed from: c */
    public static final void m11814c(final Function0 function0, Modifier modifier, Shape shape, long j3, long j4, FloatingActionButtonElevation floatingActionButtonElevation, MutableInteractionSource mutableInteractionSource, final Function2 function2, Composer composer, final int i3, final int i4) {
        int i5;
        Shape shape2;
        long jM11793b;
        final long j5;
        FloatingActionButtonElevation floatingActionButtonElevationM11792a;
        int i6;
        int i7;
        int i8;
        Modifier modifier2;
        Shape shapeM11796e;
        int i9;
        long jM11247c;
        int i10;
        MutableInteractionSource mutableInteractionSource2;
        int i11;
        FloatingActionButtonElevation floatingActionButtonElevation2;
        MutableInteractionSource mutableInteractionSource3;
        MutableInteractionSource mutableInteractionSource4;
        final Shape shape3;
        final long j6;
        final long j7;
        final Modifier modifier3;
        final FloatingActionButtonElevation floatingActionButtonElevation3;
        Object objMo14909L;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i12;
        Composer composerMo14944y = composer.mo14944y(-731723913);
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
                i5 |= composerMo14944y.mo14935p(modifier) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                if ((i4 & 4) == 0) {
                    shape2 = shape;
                    int i14 = composerMo14944y.mo14935p(shape2) ? 256 : 128;
                    i5 |= i14;
                } else {
                    shape2 = shape;
                }
                i5 |= i14;
            } else {
                shape2 = shape;
            }
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    jM11793b = j3;
                    int i15 = composerMo14944y.mo14941v(jM11793b) ? C13781a.f101803n : 1024;
                    i5 |= i15;
                } else {
                    jM11793b = j3;
                }
                i5 |= i15;
            } else {
                jM11793b = j3;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    j5 = j4;
                    if (composerMo14944y.mo14941v(j5)) {
                        i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i12;
                } else {
                    j5 = j4;
                }
                i12 = Segment.SIZE;
                i5 |= i12;
            } else {
                j5 = j4;
            }
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    floatingActionButtonElevationM11792a = floatingActionButtonElevation;
                    int i16 = composerMo14944y.mo14935p(floatingActionButtonElevationM11792a) ? 131072 : 65536;
                    i5 |= i16;
                } else {
                    floatingActionButtonElevationM11792a = floatingActionButtonElevation;
                }
                i5 |= i16;
            } else {
                floatingActionButtonElevationM11792a = floatingActionButtonElevation;
            }
            i6 = i4 & 64;
            if (i6 != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i7 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i7 = 524288;
                }
                i5 |= i7;
            }
            if ((i4 & 128) != 0) {
                i5 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i8 = 8388608;
                } else {
                    i8 = 4194304;
                }
                i5 |= i8;
            }
            if ((4793491 & i5) == 4793490 || !composerMo14944y.mo14921b()) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        shapeM11796e = FloatingActionButtonDefaults.f18057a.m11796e(composerMo14944y, 6);
                    } else {
                        shapeM11796e = shape2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i9 = i5 & (-57345);
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                    } else {
                        i9 = i5;
                        jM11247c = j5;
                    }
                    if ((i4 & 32) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i10 = i9 & (-458753);
                    } else {
                        i10 = i9;
                    }
                    if (i6 != 0) {
                        i11 = i10;
                        floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
                        shape2 = shapeM11796e;
                        j5 = jM11247c;
                        jM11793b = jM11793b;
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                        i11 = i10;
                        floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
                        shape2 = shapeM11796e;
                        j5 = jM11247c;
                        jM11793b = jM11793b;
                    }
                } else {
                    composerMo14944y.mo14930k();
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                    }
                    modifier2 = modifier;
                    mutableInteractionSource2 = mutableInteractionSource;
                    i11 = i5;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-731723913, i11, -1, "androidx.compose.material3.FloatingActionButton (FloatingActionButton.kt:106)");
                }
                composerMo14944y.mo14936q(519755085);
                if (mutableInteractionSource2 == null) {
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableInteractionSource3 = (MutableInteractionSource) objMo14909L;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                composerMo14944y.mo14933n();
                MutableInteractionSource mutableInteractionSource5 = mutableInteractionSource2;
                Modifier modifier4 = modifier2;
                int i17 = i11 << 3;
                SurfaceKt.m12943d(function0, SemanticsModifierKt.m21748d(modifier2, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$1
                    /* JADX INFO: renamed from: b */
                    public final void m11829b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21694a());
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m11829b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                }, 1, null), false, shape2, jM11793b, j5, floatingActionButtonElevation2.getDefaultElevation(), ((C1840Dp) floatingActionButtonElevation2.m11803f(mutableInteractionSource3, composerMo14944y, (i11 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED).getValue()).getValue(), null, mutableInteractionSource3, ComposableLambdaKt.m16516e(1249316354, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11830b(Composer composer2, int i18) {
                        if ((i18 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1249316354, i18, -1, "androidx.compose.material3.FloatingActionButton.<anonymous> (FloatingActionButton.kt:119)");
                        }
                        long j8 = j5;
                        TextStyle textStyleM13460c = TypographyKt.m13460c(ExtendedFabPrimaryTokens.f23031a.m14170b(), composer2, 6);
                        final Function2 function3 = function2;
                        ProvideContentColorTextStyleKt.m13848a(j8, textStyleM13460c, ComposableLambdaKt.m16516e(-1771489750, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$2.1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11831b(Composer composer3, int i19) {
                                if ((i19 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1771489750, i19, -1, "androidx.compose.material3.FloatingActionButton.<anonymous>.<anonymous> (FloatingActionButton.kt:123)");
                                }
                                Modifier.Companion companion = Modifier.INSTANCE;
                                FabPrimaryTokens fabPrimaryTokens = FabPrimaryTokens.f23089a;
                                Modifier modifierM5455a = SizeKt.m5455a(companion, fabPrimaryTokens.m14182e(), fabPrimaryTokens.m14180c());
                                Alignment alignmentM16913e = Alignment.INSTANCE.m16913e();
                                Function2 function4 = function3;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(alignmentM16913e, false);
                                int iM14891a = ComposablesKt.m14891a(composer3, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer3.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer3, modifierM5455a);
                                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion2.m19969a();
                                if (!(composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer3.mo14928i();
                                if (composer3.getInserting()) {
                                    composer3.mo14915R(function0M19969a);
                                } else {
                                    composer3.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer3);
                                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                                Function2 function2M19970b = companion2.m19970b();
                                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                function4.invoke(composer3, 0);
                                composer3.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11831b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 384);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11830b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i11 & 14) | (i17 & 7168) | (57344 & i17) | (i17 & 458752), 6, 260);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                mutableInteractionSource4 = mutableInteractionSource5;
                shape3 = shape2;
                j6 = jM11793b;
                j7 = j5;
                modifier3 = modifier4;
                floatingActionButtonElevation3 = floatingActionButtonElevation2;
            } else {
                composerMo14944y.mo14930k();
                modifier3 = modifier;
                mutableInteractionSource4 = mutableInteractionSource;
                shape3 = shape2;
                j6 = jM11793b;
                j7 = j5;
                floatingActionButtonElevation3 = floatingActionButtonElevationM11792a;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final MutableInteractionSource mutableInteractionSource6 = mutableInteractionSource4;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11832b(Composer composer2, int i18) {
                        FloatingActionButtonKt.m11814c(function0, modifier3, shape3, j6, j7, floatingActionButtonElevation3, mutableInteractionSource6, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11832b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        if ((i3 & 384) == 0) {
            if ((i4 & 4) == 0) {
                shape2 = shape;
                if (composerMo14944y.mo14935p(shape2)) {
                }
                i5 |= i14;
            } else {
                shape2 = shape;
            }
            i5 |= i14;
        } else {
            shape2 = shape;
        }
        if ((i3 & 3072) == 0) {
            if ((i4 & 8) == 0) {
                jM11793b = j3;
                if (composerMo14944y.mo14941v(jM11793b)) {
                }
                i5 |= i15;
            } else {
                jM11793b = j3;
            }
            i5 |= i15;
        } else {
            jM11793b = j3;
        }
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                j5 = j4;
                if (composerMo14944y.mo14941v(j5)) {
                    i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i12;
            } else {
                j5 = j4;
            }
            i12 = Segment.SIZE;
            i5 |= i12;
        } else {
            j5 = j4;
        }
        if ((196608 & i3) == 0) {
            if ((i4 & 32) == 0) {
                floatingActionButtonElevationM11792a = floatingActionButtonElevation;
                if (composerMo14944y.mo14935p(floatingActionButtonElevationM11792a)) {
                }
                i5 |= i16;
            } else {
                floatingActionButtonElevationM11792a = floatingActionButtonElevation;
            }
            i5 |= i16;
        } else {
            floatingActionButtonElevationM11792a = floatingActionButtonElevation;
        }
        i6 = i4 & 64;
        if (i6 != 0) {
            i5 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                i7 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i7 = 524288;
            }
            i5 |= i7;
        }
        if ((i4 & 128) != 0) {
            i5 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            if (composerMo14944y.mo14911N(function2)) {
                i8 = 8388608;
            } else {
                i8 = 4194304;
            }
            i5 |= i8;
        }
        if ((4793491 & i5) == 4793490) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                    shapeM11796e = FloatingActionButtonDefaults.f18057a.m11796e(composerMo14944y, 6);
                } else {
                    shapeM11796e = shape2;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                }
                if ((i4 & 16) != 0) {
                    i9 = i5 & (-57345);
                    jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                } else {
                    i9 = i5;
                    jM11247c = j5;
                }
                if ((i4 & 32) != 0) {
                    floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                    i10 = i9 & (-458753);
                } else {
                    i10 = i9;
                }
                if (i6 != 0) {
                    i11 = i10;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
                    shape2 = shapeM11796e;
                    j5 = jM11247c;
                    jM11793b = jM11793b;
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                    i11 = i10;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
                    shape2 = shapeM11796e;
                    j5 = jM11247c;
                    jM11793b = jM11793b;
                }
            } else {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                    shapeM11796e = FloatingActionButtonDefaults.f18057a.m11796e(composerMo14944y, 6);
                } else {
                    shapeM11796e = shape2;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                }
                if ((i4 & 16) != 0) {
                    i9 = i5 & (-57345);
                    jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                } else {
                    i9 = i5;
                    jM11247c = j5;
                }
                if ((i4 & 32) != 0) {
                    floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                    i10 = i9 & (-458753);
                } else {
                    i10 = i9;
                }
                if (i6 != 0) {
                    i11 = i10;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
                    shape2 = shapeM11796e;
                    j5 = jM11247c;
                    jM11793b = jM11793b;
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                    i11 = i10;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
                    shape2 = shapeM11796e;
                    j5 = jM11247c;
                    jM11793b = jM11793b;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-731723913, i11, -1, "androidx.compose.material3.FloatingActionButton (FloatingActionButton.kt:106)");
            }
            composerMo14944y.mo14936q(519755085);
            if (mutableInteractionSource2 == null) {
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    objMo14909L = InteractionSourceKt.m4968a();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableInteractionSource3 = (MutableInteractionSource) objMo14909L;
            } else {
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            composerMo14944y.mo14933n();
            MutableInteractionSource mutableInteractionSource7 = mutableInteractionSource2;
            Modifier modifier5 = modifier2;
            int i18 = i11 << 3;
            SurfaceKt.m12943d(function0, SemanticsModifierKt.m21748d(modifier2, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$1
                /* JADX INFO: renamed from: b */
                public final void m11829b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21694a());
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m11829b((SemanticsPropertyReceiver) obj);
                    return Unit.f175455a;
                }
            }, 1, null), false, shape2, jM11793b, j5, floatingActionButtonElevation2.getDefaultElevation(), ((C1840Dp) floatingActionButtonElevation2.m11803f(mutableInteractionSource3, composerMo14944y, (i11 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED).getValue()).getValue(), null, mutableInteractionSource3, ComposableLambdaKt.m16516e(1249316354, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11830b(Composer composer2, int i19) {
                    if ((i19 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1249316354, i19, -1, "androidx.compose.material3.FloatingActionButton.<anonymous> (FloatingActionButton.kt:119)");
                    }
                    long j8 = j5;
                    TextStyle textStyleM13460c = TypographyKt.m13460c(ExtendedFabPrimaryTokens.f23031a.m14170b(), composer2, 6);
                    final Function2 function3 = function2;
                    ProvideContentColorTextStyleKt.m13848a(j8, textStyleM13460c, ComposableLambdaKt.m16516e(-1771489750, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$2.1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11831b(Composer composer3, int i110) {
                            if ((i110 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1771489750, i110, -1, "androidx.compose.material3.FloatingActionButton.<anonymous>.<anonymous> (FloatingActionButton.kt:123)");
                            }
                            Modifier.Companion companion = Modifier.INSTANCE;
                            FabPrimaryTokens fabPrimaryTokens = FabPrimaryTokens.f23089a;
                            Modifier modifierM5455a = SizeKt.m5455a(companion, fabPrimaryTokens.m14182e(), fabPrimaryTokens.m14180c());
                            Alignment alignmentM16913e = Alignment.INSTANCE.m16913e();
                            Function2 function4 = function3;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(alignmentM16913e, false);
                            int iM14891a = ComposablesKt.m14891a(composer3, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer3.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer3, modifierM5455a);
                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion2.m19969a();
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer3.mo14928i();
                            if (composer3.getInserting()) {
                                composer3.mo14915R(function0M19969a);
                            } else {
                                composer3.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer3);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                            Function2 function2M19970b = companion2.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            function4.invoke(composer3, 0);
                            composer3.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11831b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, 384);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11830b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i11 & 14) | (i18 & 7168) | (57344 & i18) | (i18 & 458752), 6, 260);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            mutableInteractionSource4 = mutableInteractionSource7;
            shape3 = shape2;
            j6 = jM11793b;
            j7 = j5;
            modifier3 = modifier5;
            floatingActionButtonElevation3 = floatingActionButtonElevation2;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                    shapeM11796e = FloatingActionButtonDefaults.f18057a.m11796e(composerMo14944y, 6);
                } else {
                    shapeM11796e = shape2;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                }
                if ((i4 & 16) != 0) {
                    i9 = i5 & (-57345);
                    jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                } else {
                    i9 = i5;
                    jM11247c = j5;
                }
                if ((i4 & 32) != 0) {
                    floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                    i10 = i9 & (-458753);
                } else {
                    i10 = i9;
                }
                if (i6 != 0) {
                    i11 = i10;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
                    shape2 = shapeM11796e;
                    j5 = jM11247c;
                    jM11793b = jM11793b;
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                    i11 = i10;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
                    shape2 = shapeM11796e;
                    j5 = jM11247c;
                    jM11793b = jM11793b;
                }
            } else {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                    shapeM11796e = FloatingActionButtonDefaults.f18057a.m11796e(composerMo14944y, 6);
                } else {
                    shapeM11796e = shape2;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                }
                if ((i4 & 16) != 0) {
                    i9 = i5 & (-57345);
                    jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                } else {
                    i9 = i5;
                    jM11247c = j5;
                }
                if ((i4 & 32) != 0) {
                    floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                    i10 = i9 & (-458753);
                } else {
                    i10 = i9;
                }
                if (i6 != 0) {
                    i11 = i10;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
                    shape2 = shapeM11796e;
                    j5 = jM11247c;
                    jM11793b = jM11793b;
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                    i11 = i10;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
                    shape2 = shapeM11796e;
                    j5 = jM11247c;
                    jM11793b = jM11793b;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-731723913, i11, -1, "androidx.compose.material3.FloatingActionButton (FloatingActionButton.kt:106)");
            }
            composerMo14944y.mo14936q(519755085);
            if (mutableInteractionSource2 == null) {
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    objMo14909L = InteractionSourceKt.m4968a();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableInteractionSource3 = (MutableInteractionSource) objMo14909L;
            } else {
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            composerMo14944y.mo14933n();
            MutableInteractionSource mutableInteractionSource8 = mutableInteractionSource2;
            Modifier modifier6 = modifier2;
            int i19 = i11 << 3;
            SurfaceKt.m12943d(function0, SemanticsModifierKt.m21748d(modifier2, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$1
                /* JADX INFO: renamed from: b */
                public final void m11829b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21694a());
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m11829b((SemanticsPropertyReceiver) obj);
                    return Unit.f175455a;
                }
            }, 1, null), false, shape2, jM11793b, j5, floatingActionButtonElevation2.getDefaultElevation(), ((C1840Dp) floatingActionButtonElevation2.m11803f(mutableInteractionSource3, composerMo14944y, (i11 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED).getValue()).getValue(), null, mutableInteractionSource3, ComposableLambdaKt.m16516e(1249316354, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11830b(Composer composer2, int i110) {
                    if ((i110 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1249316354, i110, -1, "androidx.compose.material3.FloatingActionButton.<anonymous> (FloatingActionButton.kt:119)");
                    }
                    long j8 = j5;
                    TextStyle textStyleM13460c = TypographyKt.m13460c(ExtendedFabPrimaryTokens.f23031a.m14170b(), composer2, 6);
                    final Function2 function3 = function2;
                    ProvideContentColorTextStyleKt.m13848a(j8, textStyleM13460c, ComposableLambdaKt.m16516e(-1771489750, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$2.1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11831b(Composer composer3, int i111) {
                            if ((i111 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1771489750, i111, -1, "androidx.compose.material3.FloatingActionButton.<anonymous>.<anonymous> (FloatingActionButton.kt:123)");
                            }
                            Modifier.Companion companion = Modifier.INSTANCE;
                            FabPrimaryTokens fabPrimaryTokens = FabPrimaryTokens.f23089a;
                            Modifier modifierM5455a = SizeKt.m5455a(companion, fabPrimaryTokens.m14182e(), fabPrimaryTokens.m14180c());
                            Alignment alignmentM16913e = Alignment.INSTANCE.m16913e();
                            Function2 function4 = function3;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(alignmentM16913e, false);
                            int iM14891a = ComposablesKt.m14891a(composer3, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer3.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer3, modifierM5455a);
                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion2.m19969a();
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer3.mo14928i();
                            if (composer3.getInserting()) {
                                composer3.mo14915R(function0M19969a);
                            } else {
                                composer3.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer3);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                            Function2 function2M19970b = companion2.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            function4.invoke(composer3, 0);
                            composer3.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11831b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, 384);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11830b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i11 & 14) | (i19 & 7168) | (57344 & i19) | (i19 & 458752), 6, 260);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            mutableInteractionSource4 = mutableInteractionSource8;
            shape3 = shape2;
            j6 = jM11793b;
            j7 = j5;
            modifier3 = modifier6;
            floatingActionButtonElevation3 = floatingActionButtonElevation2;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final MutableInteractionSource mutableInteractionSource9 = mutableInteractionSource4;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11832b(Composer composer2, int i110) {
                    FloatingActionButtonKt.m11814c(function0, modifier3, shape3, j6, j7, floatingActionButtonElevation3, mutableInteractionSource9, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11832b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x013b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x013d  */
    /* JADX WARN: Code duplicated, block: B:116:0x0140  */
    /* JADX WARN: Code duplicated, block: B:119:0x0147  */
    /* JADX WARN: Code duplicated, block: B:120:0x0152  */
    /* JADX WARN: Code duplicated, block: B:123:0x0158  */
    /* JADX WARN: Code duplicated, block: B:126:0x0165  */
    /* JADX WARN: Code duplicated, block: B:127:0x0176  */
    /* JADX WARN: Code duplicated, block: B:130:0x017e  */
    /* JADX WARN: Code duplicated, block: B:131:0x0195  */
    /* JADX WARN: Code duplicated, block: B:133:0x019b  */
    /* JADX WARN: Code duplicated, block: B:135:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:138:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:141:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:145:0x020d  */
    /* JADX WARN: Code duplicated, block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:28:0x004b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x0066  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0071  */
    /* JADX WARN: Code duplicated, block: B:45:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0081  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:53:0x008c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0092  */
    /* JADX WARN: Code duplicated, block: B:59:0x0099  */
    /* JADX WARN: Code duplicated, block: B:61:0x009d  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:74:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:77:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:83:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:85:0x00db  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:88:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:96:0x0106  */
    /* JADX WARN: Code duplicated, block: B:98:0x0113  */
    /* JADX INFO: renamed from: d */
    public static final void m11815d(final Function0 function0, Modifier modifier, Shape shape, long j3, long j4, FloatingActionButtonElevation floatingActionButtonElevation, MutableInteractionSource mutableInteractionSource, final Function2 function2, Composer composer, final int i3, final int i4) {
        int i5;
        Shape shape2;
        long jM11793b;
        long j5;
        FloatingActionButtonElevation floatingActionButtonElevationM11792a;
        int i6;
        MutableInteractionSource mutableInteractionSource2;
        int i7;
        int i8;
        Modifier modifier2;
        Shape shapeM11795d;
        int i9;
        long jM11247c;
        int i10;
        MutableInteractionSource mutableInteractionSource3;
        final Shape shape3;
        final long j6;
        final long j7;
        final Modifier modifier3;
        final FloatingActionButtonElevation floatingActionButtonElevation2;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i11;
        Composer composerMo14944y = composer.mo14944y(-1650866856);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(function0) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i12 = i4 & 2;
        if (i12 == 0) {
            if ((i3 & 48) == 0) {
                i5 |= composerMo14944y.mo14935p(modifier) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                if ((i4 & 4) == 0) {
                    shape2 = shape;
                    int i13 = composerMo14944y.mo14935p(shape2) ? 256 : 128;
                    i5 |= i13;
                } else {
                    shape2 = shape;
                }
                i5 |= i13;
            } else {
                shape2 = shape;
            }
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    jM11793b = j3;
                    int i14 = composerMo14944y.mo14941v(jM11793b) ? C13781a.f101803n : 1024;
                    i5 |= i14;
                } else {
                    jM11793b = j3;
                }
                i5 |= i14;
            } else {
                jM11793b = j3;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    j5 = j4;
                    if (composerMo14944y.mo14941v(j5)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i11;
                } else {
                    j5 = j4;
                }
                i11 = Segment.SIZE;
                i5 |= i11;
            } else {
                j5 = j4;
            }
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    floatingActionButtonElevationM11792a = floatingActionButtonElevation;
                    int i15 = composerMo14944y.mo14935p(floatingActionButtonElevationM11792a) ? 131072 : 65536;
                    i5 |= i15;
                } else {
                    floatingActionButtonElevationM11792a = floatingActionButtonElevation;
                }
                i5 |= i15;
            } else {
                floatingActionButtonElevationM11792a = floatingActionButtonElevation;
            }
            i6 = i4 & 64;
            if (i6 != 0) {
                if ((1572864 & i3) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                        i7 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i7 = 524288;
                    }
                    i5 |= i7;
                }
                if ((i4 & 128) != 0) {
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function2)) {
                            i8 = 8388608;
                        } else {
                            i8 = 4194304;
                        }
                        i5 |= i8;
                    }
                    if ((i5 & 4793491) == 4793490 || !composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i12 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                i5 &= -897;
                                shapeM11795d = FloatingActionButtonDefaults.f18057a.m11795d(composerMo14944y, 6);
                            } else {
                                shapeM11795d = shape2;
                            }
                            if ((i4 & 8) != 0) {
                                i5 &= -7169;
                                jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                            }
                            if ((i4 & 16) != 0) {
                                i9 = i5 & (-57345);
                                jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                            } else {
                                i9 = i5;
                                jM11247c = j5;
                            }
                            if ((i4 & 32) != 0) {
                                floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                i10 = i9 & (-458753);
                            } else {
                                i10 = i9;
                            }
                            if (i6 != 0) {
                                mutableInteractionSource3 = null;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource2;
                            }
                            shape2 = shapeM11795d;
                            j5 = jM11247c;
                            jM11793b = jM11793b;
                        } else {
                            composerMo14944y.mo14930k();
                            if ((i4 & 4) != 0) {
                                i5 &= -897;
                            }
                            if ((i4 & 8) != 0) {
                                i5 &= -7169;
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                            }
                            if ((i4 & 32) != 0) {
                                i5 &= -458753;
                            }
                            modifier2 = modifier;
                            i10 = i5;
                            floatingActionButtonElevationM11792a = floatingActionButtonElevationM11792a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1650866856, i10, -1, "androidx.compose.material3.LargeFloatingActionButton (FloatingActionButton.kt:232)");
                        }
                        FabPrimaryLargeTokens fabPrimaryLargeTokens = FabPrimaryLargeTokens.f23053a;
                        m11814c(function0, SizeKt.m5478x(modifier2, fabPrimaryLargeTokens.m14173c(), fabPrimaryLargeTokens.m14171a(), 0.0f, 0.0f, 12, null), shape2, jM11793b, j5, floatingActionButtonElevationM11792a, mutableInteractionSource3, function2, composerMo14944y, i10 & 33554318, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        mutableInteractionSource2 = mutableInteractionSource3;
                        shape3 = shape2;
                        j6 = jM11793b;
                        j7 = j5;
                        modifier3 = modifier2;
                        floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
                    } else {
                        composerMo14944y.mo14930k();
                        modifier3 = modifier;
                        shape3 = shape2;
                        j6 = jM11793b;
                        j7 = j5;
                        floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$LargeFloatingActionButton$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11833b(Composer composer2, int i16) {
                                FloatingActionButtonKt.m11815d(function0, modifier3, shape3, j6, j7, floatingActionButtonElevation2, mutableInteractionSource4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11833b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 12582912;
                if ((i5 & 4793491) == 4793490) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                            shapeM11795d = FloatingActionButtonDefaults.f18057a.m11795d(composerMo14944y, 6);
                        } else {
                            shapeM11795d = shape2;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i9 = i5 & (-57345);
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                        } else {
                            i9 = i5;
                            jM11247c = j5;
                        }
                        if ((i4 & 32) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i10 = i9 & (-458753);
                        } else {
                            i10 = i9;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        shape2 = shapeM11795d;
                        j5 = jM11247c;
                        jM11793b = jM11793b;
                    } else {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                            shapeM11795d = FloatingActionButtonDefaults.f18057a.m11795d(composerMo14944y, 6);
                        } else {
                            shapeM11795d = shape2;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i9 = i5 & (-57345);
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                        } else {
                            i9 = i5;
                            jM11247c = j5;
                        }
                        if ((i4 & 32) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i10 = i9 & (-458753);
                        } else {
                            i10 = i9;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        shape2 = shapeM11795d;
                        j5 = jM11247c;
                        jM11793b = jM11793b;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1650866856, i10, -1, "androidx.compose.material3.LargeFloatingActionButton (FloatingActionButton.kt:232)");
                    }
                    FabPrimaryLargeTokens fabPrimaryLargeTokens2 = FabPrimaryLargeTokens.f23053a;
                    m11814c(function0, SizeKt.m5478x(modifier2, fabPrimaryLargeTokens2.m14173c(), fabPrimaryLargeTokens2.m14171a(), 0.0f, 0.0f, 12, null), shape2, jM11793b, j5, floatingActionButtonElevationM11792a, mutableInteractionSource3, function2, composerMo14944y, i10 & 33554318, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    mutableInteractionSource2 = mutableInteractionSource3;
                    shape3 = shape2;
                    j6 = jM11793b;
                    j7 = j5;
                    modifier3 = modifier2;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                            shapeM11795d = FloatingActionButtonDefaults.f18057a.m11795d(composerMo14944y, 6);
                        } else {
                            shapeM11795d = shape2;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i9 = i5 & (-57345);
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                        } else {
                            i9 = i5;
                            jM11247c = j5;
                        }
                        if ((i4 & 32) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i10 = i9 & (-458753);
                        } else {
                            i10 = i9;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        shape2 = shapeM11795d;
                        j5 = jM11247c;
                        jM11793b = jM11793b;
                    } else {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                            shapeM11795d = FloatingActionButtonDefaults.f18057a.m11795d(composerMo14944y, 6);
                        } else {
                            shapeM11795d = shape2;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i9 = i5 & (-57345);
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                        } else {
                            i9 = i5;
                            jM11247c = j5;
                        }
                        if ((i4 & 32) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i10 = i9 & (-458753);
                        } else {
                            i10 = i9;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        shape2 = shapeM11795d;
                        j5 = jM11247c;
                        jM11793b = jM11793b;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1650866856, i10, -1, "androidx.compose.material3.LargeFloatingActionButton (FloatingActionButton.kt:232)");
                    }
                    FabPrimaryLargeTokens fabPrimaryLargeTokens3 = FabPrimaryLargeTokens.f23053a;
                    m11814c(function0, SizeKt.m5478x(modifier2, fabPrimaryLargeTokens3.m14173c(), fabPrimaryLargeTokens3.m14171a(), 0.0f, 0.0f, 12, null), shape2, jM11793b, j5, floatingActionButtonElevationM11792a, mutableInteractionSource3, function2, composerMo14944y, i10 & 33554318, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    mutableInteractionSource2 = mutableInteractionSource3;
                    shape3 = shape2;
                    j6 = jM11793b;
                    j7 = j5;
                    modifier3 = modifier2;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final MutableInteractionSource mutableInteractionSource5 = mutableInteractionSource2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$LargeFloatingActionButton$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11833b(Composer composer2, int i16) {
                            FloatingActionButtonKt.m11815d(function0, modifier3, shape3, j6, j7, floatingActionButtonElevation2, mutableInteractionSource5, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11833b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 1572864;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((i4 & 128) != 0) {
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i8 = 8388608;
                    } else {
                        i8 = 4194304;
                    }
                    i5 |= i8;
                }
                if ((i5 & 4793491) == 4793490) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                            shapeM11795d = FloatingActionButtonDefaults.f18057a.m11795d(composerMo14944y, 6);
                        } else {
                            shapeM11795d = shape2;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i9 = i5 & (-57345);
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                        } else {
                            i9 = i5;
                            jM11247c = j5;
                        }
                        if ((i4 & 32) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i10 = i9 & (-458753);
                        } else {
                            i10 = i9;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        shape2 = shapeM11795d;
                        j5 = jM11247c;
                        jM11793b = jM11793b;
                    } else {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                            shapeM11795d = FloatingActionButtonDefaults.f18057a.m11795d(composerMo14944y, 6);
                        } else {
                            shapeM11795d = shape2;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i9 = i5 & (-57345);
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                        } else {
                            i9 = i5;
                            jM11247c = j5;
                        }
                        if ((i4 & 32) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i10 = i9 & (-458753);
                        } else {
                            i10 = i9;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        shape2 = shapeM11795d;
                        j5 = jM11247c;
                        jM11793b = jM11793b;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1650866856, i10, -1, "androidx.compose.material3.LargeFloatingActionButton (FloatingActionButton.kt:232)");
                    }
                    FabPrimaryLargeTokens fabPrimaryLargeTokens4 = FabPrimaryLargeTokens.f23053a;
                    m11814c(function0, SizeKt.m5478x(modifier2, fabPrimaryLargeTokens4.m14173c(), fabPrimaryLargeTokens4.m14171a(), 0.0f, 0.0f, 12, null), shape2, jM11793b, j5, floatingActionButtonElevationM11792a, mutableInteractionSource3, function2, composerMo14944y, i10 & 33554318, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    mutableInteractionSource2 = mutableInteractionSource3;
                    shape3 = shape2;
                    j6 = jM11793b;
                    j7 = j5;
                    modifier3 = modifier2;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                            shapeM11795d = FloatingActionButtonDefaults.f18057a.m11795d(composerMo14944y, 6);
                        } else {
                            shapeM11795d = shape2;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i9 = i5 & (-57345);
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                        } else {
                            i9 = i5;
                            jM11247c = j5;
                        }
                        if ((i4 & 32) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i10 = i9 & (-458753);
                        } else {
                            i10 = i9;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        shape2 = shapeM11795d;
                        j5 = jM11247c;
                        jM11793b = jM11793b;
                    } else {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                            shapeM11795d = FloatingActionButtonDefaults.f18057a.m11795d(composerMo14944y, 6);
                        } else {
                            shapeM11795d = shape2;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i9 = i5 & (-57345);
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                        } else {
                            i9 = i5;
                            jM11247c = j5;
                        }
                        if ((i4 & 32) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i10 = i9 & (-458753);
                        } else {
                            i10 = i9;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        shape2 = shapeM11795d;
                        j5 = jM11247c;
                        jM11793b = jM11793b;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1650866856, i10, -1, "androidx.compose.material3.LargeFloatingActionButton (FloatingActionButton.kt:232)");
                    }
                    FabPrimaryLargeTokens fabPrimaryLargeTokens5 = FabPrimaryLargeTokens.f23053a;
                    m11814c(function0, SizeKt.m5478x(modifier2, fabPrimaryLargeTokens5.m14173c(), fabPrimaryLargeTokens5.m14171a(), 0.0f, 0.0f, 12, null), shape2, jM11793b, j5, floatingActionButtonElevationM11792a, mutableInteractionSource3, function2, composerMo14944y, i10 & 33554318, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    mutableInteractionSource2 = mutableInteractionSource3;
                    shape3 = shape2;
                    j6 = jM11793b;
                    j7 = j5;
                    modifier3 = modifier2;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final MutableInteractionSource mutableInteractionSource6 = mutableInteractionSource2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$LargeFloatingActionButton$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11833b(Composer composer2, int i16) {
                            FloatingActionButtonKt.m11815d(function0, modifier3, shape3, j6, j7, floatingActionButtonElevation2, mutableInteractionSource6, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11833b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 12582912;
            if ((i5 & 4793491) == 4793490) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        shapeM11795d = FloatingActionButtonDefaults.f18057a.m11795d(composerMo14944y, 6);
                    } else {
                        shapeM11795d = shape2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i9 = i5 & (-57345);
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                    } else {
                        i9 = i5;
                        jM11247c = j5;
                    }
                    if ((i4 & 32) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i10 = i9 & (-458753);
                    } else {
                        i10 = i9;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    shape2 = shapeM11795d;
                    j5 = jM11247c;
                    jM11793b = jM11793b;
                } else {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        shapeM11795d = FloatingActionButtonDefaults.f18057a.m11795d(composerMo14944y, 6);
                    } else {
                        shapeM11795d = shape2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i9 = i5 & (-57345);
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                    } else {
                        i9 = i5;
                        jM11247c = j5;
                    }
                    if ((i4 & 32) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i10 = i9 & (-458753);
                    } else {
                        i10 = i9;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    shape2 = shapeM11795d;
                    j5 = jM11247c;
                    jM11793b = jM11793b;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1650866856, i10, -1, "androidx.compose.material3.LargeFloatingActionButton (FloatingActionButton.kt:232)");
                }
                FabPrimaryLargeTokens fabPrimaryLargeTokens6 = FabPrimaryLargeTokens.f23053a;
                m11814c(function0, SizeKt.m5478x(modifier2, fabPrimaryLargeTokens6.m14173c(), fabPrimaryLargeTokens6.m14171a(), 0.0f, 0.0f, 12, null), shape2, jM11793b, j5, floatingActionButtonElevationM11792a, mutableInteractionSource3, function2, composerMo14944y, i10 & 33554318, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                mutableInteractionSource2 = mutableInteractionSource3;
                shape3 = shape2;
                j6 = jM11793b;
                j7 = j5;
                modifier3 = modifier2;
                floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        shapeM11795d = FloatingActionButtonDefaults.f18057a.m11795d(composerMo14944y, 6);
                    } else {
                        shapeM11795d = shape2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i9 = i5 & (-57345);
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                    } else {
                        i9 = i5;
                        jM11247c = j5;
                    }
                    if ((i4 & 32) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i10 = i9 & (-458753);
                    } else {
                        i10 = i9;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    shape2 = shapeM11795d;
                    j5 = jM11247c;
                    jM11793b = jM11793b;
                } else {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        shapeM11795d = FloatingActionButtonDefaults.f18057a.m11795d(composerMo14944y, 6);
                    } else {
                        shapeM11795d = shape2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i9 = i5 & (-57345);
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                    } else {
                        i9 = i5;
                        jM11247c = j5;
                    }
                    if ((i4 & 32) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i10 = i9 & (-458753);
                    } else {
                        i10 = i9;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    shape2 = shapeM11795d;
                    j5 = jM11247c;
                    jM11793b = jM11793b;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1650866856, i10, -1, "androidx.compose.material3.LargeFloatingActionButton (FloatingActionButton.kt:232)");
                }
                FabPrimaryLargeTokens fabPrimaryLargeTokens7 = FabPrimaryLargeTokens.f23053a;
                m11814c(function0, SizeKt.m5478x(modifier2, fabPrimaryLargeTokens7.m14173c(), fabPrimaryLargeTokens7.m14171a(), 0.0f, 0.0f, 12, null), shape2, jM11793b, j5, floatingActionButtonElevationM11792a, mutableInteractionSource3, function2, composerMo14944y, i10 & 33554318, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                mutableInteractionSource2 = mutableInteractionSource3;
                shape3 = shape2;
                j6 = jM11793b;
                j7 = j5;
                modifier3 = modifier2;
                floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final MutableInteractionSource mutableInteractionSource7 = mutableInteractionSource2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$LargeFloatingActionButton$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11833b(Composer composer2, int i16) {
                        FloatingActionButtonKt.m11815d(function0, modifier3, shape3, j6, j7, floatingActionButtonElevation2, mutableInteractionSource7, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11833b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        if ((i3 & 384) == 0) {
            if ((i4 & 4) == 0) {
                shape2 = shape;
                if (composerMo14944y.mo14935p(shape2)) {
                }
                i5 |= i13;
            } else {
                shape2 = shape;
            }
            i5 |= i13;
        } else {
            shape2 = shape;
        }
        if ((i3 & 3072) == 0) {
            if ((i4 & 8) == 0) {
                jM11793b = j3;
                if (composerMo14944y.mo14941v(jM11793b)) {
                }
                i5 |= i14;
            } else {
                jM11793b = j3;
            }
            i5 |= i14;
        } else {
            jM11793b = j3;
        }
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                j5 = j4;
                if (composerMo14944y.mo14941v(j5)) {
                    i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i11;
            } else {
                j5 = j4;
            }
            i11 = Segment.SIZE;
            i5 |= i11;
        } else {
            j5 = j4;
        }
        if ((196608 & i3) == 0) {
            if ((i4 & 32) == 0) {
                floatingActionButtonElevationM11792a = floatingActionButtonElevation;
                if (composerMo14944y.mo14935p(floatingActionButtonElevationM11792a)) {
                }
                i5 |= i15;
            } else {
                floatingActionButtonElevationM11792a = floatingActionButtonElevation;
            }
            i5 |= i15;
        } else {
            floatingActionButtonElevationM11792a = floatingActionButtonElevation;
        }
        i6 = i4 & 64;
        if (i6 != 0) {
            if ((1572864 & i3) == 0) {
                mutableInteractionSource2 = mutableInteractionSource;
                if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                    i7 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i7 = 524288;
                }
                i5 |= i7;
            }
            if ((i4 & 128) != 0) {
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i8 = 8388608;
                    } else {
                        i8 = 4194304;
                    }
                    i5 |= i8;
                }
                if ((i5 & 4793491) == 4793490) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                            shapeM11795d = FloatingActionButtonDefaults.f18057a.m11795d(composerMo14944y, 6);
                        } else {
                            shapeM11795d = shape2;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i9 = i5 & (-57345);
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                        } else {
                            i9 = i5;
                            jM11247c = j5;
                        }
                        if ((i4 & 32) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i10 = i9 & (-458753);
                        } else {
                            i10 = i9;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        shape2 = shapeM11795d;
                        j5 = jM11247c;
                        jM11793b = jM11793b;
                    } else {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                            shapeM11795d = FloatingActionButtonDefaults.f18057a.m11795d(composerMo14944y, 6);
                        } else {
                            shapeM11795d = shape2;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i9 = i5 & (-57345);
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                        } else {
                            i9 = i5;
                            jM11247c = j5;
                        }
                        if ((i4 & 32) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i10 = i9 & (-458753);
                        } else {
                            i10 = i9;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        shape2 = shapeM11795d;
                        j5 = jM11247c;
                        jM11793b = jM11793b;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1650866856, i10, -1, "androidx.compose.material3.LargeFloatingActionButton (FloatingActionButton.kt:232)");
                    }
                    FabPrimaryLargeTokens fabPrimaryLargeTokens8 = FabPrimaryLargeTokens.f23053a;
                    m11814c(function0, SizeKt.m5478x(modifier2, fabPrimaryLargeTokens8.m14173c(), fabPrimaryLargeTokens8.m14171a(), 0.0f, 0.0f, 12, null), shape2, jM11793b, j5, floatingActionButtonElevationM11792a, mutableInteractionSource3, function2, composerMo14944y, i10 & 33554318, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    mutableInteractionSource2 = mutableInteractionSource3;
                    shape3 = shape2;
                    j6 = jM11793b;
                    j7 = j5;
                    modifier3 = modifier2;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                            shapeM11795d = FloatingActionButtonDefaults.f18057a.m11795d(composerMo14944y, 6);
                        } else {
                            shapeM11795d = shape2;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i9 = i5 & (-57345);
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                        } else {
                            i9 = i5;
                            jM11247c = j5;
                        }
                        if ((i4 & 32) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i10 = i9 & (-458753);
                        } else {
                            i10 = i9;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        shape2 = shapeM11795d;
                        j5 = jM11247c;
                        jM11793b = jM11793b;
                    } else {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                            shapeM11795d = FloatingActionButtonDefaults.f18057a.m11795d(composerMo14944y, 6);
                        } else {
                            shapeM11795d = shape2;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i9 = i5 & (-57345);
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                        } else {
                            i9 = i5;
                            jM11247c = j5;
                        }
                        if ((i4 & 32) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i10 = i9 & (-458753);
                        } else {
                            i10 = i9;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        shape2 = shapeM11795d;
                        j5 = jM11247c;
                        jM11793b = jM11793b;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1650866856, i10, -1, "androidx.compose.material3.LargeFloatingActionButton (FloatingActionButton.kt:232)");
                    }
                    FabPrimaryLargeTokens fabPrimaryLargeTokens9 = FabPrimaryLargeTokens.f23053a;
                    m11814c(function0, SizeKt.m5478x(modifier2, fabPrimaryLargeTokens9.m14173c(), fabPrimaryLargeTokens9.m14171a(), 0.0f, 0.0f, 12, null), shape2, jM11793b, j5, floatingActionButtonElevationM11792a, mutableInteractionSource3, function2, composerMo14944y, i10 & 33554318, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    mutableInteractionSource2 = mutableInteractionSource3;
                    shape3 = shape2;
                    j6 = jM11793b;
                    j7 = j5;
                    modifier3 = modifier2;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final MutableInteractionSource mutableInteractionSource8 = mutableInteractionSource2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$LargeFloatingActionButton$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11833b(Composer composer2, int i16) {
                            FloatingActionButtonKt.m11815d(function0, modifier3, shape3, j6, j7, floatingActionButtonElevation2, mutableInteractionSource8, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11833b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 12582912;
            if ((i5 & 4793491) == 4793490) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        shapeM11795d = FloatingActionButtonDefaults.f18057a.m11795d(composerMo14944y, 6);
                    } else {
                        shapeM11795d = shape2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i9 = i5 & (-57345);
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                    } else {
                        i9 = i5;
                        jM11247c = j5;
                    }
                    if ((i4 & 32) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i10 = i9 & (-458753);
                    } else {
                        i10 = i9;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    shape2 = shapeM11795d;
                    j5 = jM11247c;
                    jM11793b = jM11793b;
                } else {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        shapeM11795d = FloatingActionButtonDefaults.f18057a.m11795d(composerMo14944y, 6);
                    } else {
                        shapeM11795d = shape2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i9 = i5 & (-57345);
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                    } else {
                        i9 = i5;
                        jM11247c = j5;
                    }
                    if ((i4 & 32) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i10 = i9 & (-458753);
                    } else {
                        i10 = i9;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    shape2 = shapeM11795d;
                    j5 = jM11247c;
                    jM11793b = jM11793b;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1650866856, i10, -1, "androidx.compose.material3.LargeFloatingActionButton (FloatingActionButton.kt:232)");
                }
                FabPrimaryLargeTokens fabPrimaryLargeTokens10 = FabPrimaryLargeTokens.f23053a;
                m11814c(function0, SizeKt.m5478x(modifier2, fabPrimaryLargeTokens10.m14173c(), fabPrimaryLargeTokens10.m14171a(), 0.0f, 0.0f, 12, null), shape2, jM11793b, j5, floatingActionButtonElevationM11792a, mutableInteractionSource3, function2, composerMo14944y, i10 & 33554318, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                mutableInteractionSource2 = mutableInteractionSource3;
                shape3 = shape2;
                j6 = jM11793b;
                j7 = j5;
                modifier3 = modifier2;
                floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        shapeM11795d = FloatingActionButtonDefaults.f18057a.m11795d(composerMo14944y, 6);
                    } else {
                        shapeM11795d = shape2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i9 = i5 & (-57345);
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                    } else {
                        i9 = i5;
                        jM11247c = j5;
                    }
                    if ((i4 & 32) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i10 = i9 & (-458753);
                    } else {
                        i10 = i9;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    shape2 = shapeM11795d;
                    j5 = jM11247c;
                    jM11793b = jM11793b;
                } else {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        shapeM11795d = FloatingActionButtonDefaults.f18057a.m11795d(composerMo14944y, 6);
                    } else {
                        shapeM11795d = shape2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i9 = i5 & (-57345);
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                    } else {
                        i9 = i5;
                        jM11247c = j5;
                    }
                    if ((i4 & 32) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i10 = i9 & (-458753);
                    } else {
                        i10 = i9;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    shape2 = shapeM11795d;
                    j5 = jM11247c;
                    jM11793b = jM11793b;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1650866856, i10, -1, "androidx.compose.material3.LargeFloatingActionButton (FloatingActionButton.kt:232)");
                }
                FabPrimaryLargeTokens fabPrimaryLargeTokens11 = FabPrimaryLargeTokens.f23053a;
                m11814c(function0, SizeKt.m5478x(modifier2, fabPrimaryLargeTokens11.m14173c(), fabPrimaryLargeTokens11.m14171a(), 0.0f, 0.0f, 12, null), shape2, jM11793b, j5, floatingActionButtonElevationM11792a, mutableInteractionSource3, function2, composerMo14944y, i10 & 33554318, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                mutableInteractionSource2 = mutableInteractionSource3;
                shape3 = shape2;
                j6 = jM11793b;
                j7 = j5;
                modifier3 = modifier2;
                floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final MutableInteractionSource mutableInteractionSource9 = mutableInteractionSource2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$LargeFloatingActionButton$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11833b(Composer composer2, int i16) {
                        FloatingActionButtonKt.m11815d(function0, modifier3, shape3, j6, j7, floatingActionButtonElevation2, mutableInteractionSource9, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11833b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 1572864;
        mutableInteractionSource2 = mutableInteractionSource;
        if ((i4 & 128) != 0) {
            if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i8 = 8388608;
                } else {
                    i8 = 4194304;
                }
                i5 |= i8;
            }
            if ((i5 & 4793491) == 4793490) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        shapeM11795d = FloatingActionButtonDefaults.f18057a.m11795d(composerMo14944y, 6);
                    } else {
                        shapeM11795d = shape2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i9 = i5 & (-57345);
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                    } else {
                        i9 = i5;
                        jM11247c = j5;
                    }
                    if ((i4 & 32) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i10 = i9 & (-458753);
                    } else {
                        i10 = i9;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    shape2 = shapeM11795d;
                    j5 = jM11247c;
                    jM11793b = jM11793b;
                } else {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        shapeM11795d = FloatingActionButtonDefaults.f18057a.m11795d(composerMo14944y, 6);
                    } else {
                        shapeM11795d = shape2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i9 = i5 & (-57345);
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                    } else {
                        i9 = i5;
                        jM11247c = j5;
                    }
                    if ((i4 & 32) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i10 = i9 & (-458753);
                    } else {
                        i10 = i9;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    shape2 = shapeM11795d;
                    j5 = jM11247c;
                    jM11793b = jM11793b;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1650866856, i10, -1, "androidx.compose.material3.LargeFloatingActionButton (FloatingActionButton.kt:232)");
                }
                FabPrimaryLargeTokens fabPrimaryLargeTokens12 = FabPrimaryLargeTokens.f23053a;
                m11814c(function0, SizeKt.m5478x(modifier2, fabPrimaryLargeTokens12.m14173c(), fabPrimaryLargeTokens12.m14171a(), 0.0f, 0.0f, 12, null), shape2, jM11793b, j5, floatingActionButtonElevationM11792a, mutableInteractionSource3, function2, composerMo14944y, i10 & 33554318, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                mutableInteractionSource2 = mutableInteractionSource3;
                shape3 = shape2;
                j6 = jM11793b;
                j7 = j5;
                modifier3 = modifier2;
                floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        shapeM11795d = FloatingActionButtonDefaults.f18057a.m11795d(composerMo14944y, 6);
                    } else {
                        shapeM11795d = shape2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i9 = i5 & (-57345);
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                    } else {
                        i9 = i5;
                        jM11247c = j5;
                    }
                    if ((i4 & 32) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i10 = i9 & (-458753);
                    } else {
                        i10 = i9;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    shape2 = shapeM11795d;
                    j5 = jM11247c;
                    jM11793b = jM11793b;
                } else {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        shapeM11795d = FloatingActionButtonDefaults.f18057a.m11795d(composerMo14944y, 6);
                    } else {
                        shapeM11795d = shape2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i9 = i5 & (-57345);
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                    } else {
                        i9 = i5;
                        jM11247c = j5;
                    }
                    if ((i4 & 32) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i10 = i9 & (-458753);
                    } else {
                        i10 = i9;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    shape2 = shapeM11795d;
                    j5 = jM11247c;
                    jM11793b = jM11793b;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1650866856, i10, -1, "androidx.compose.material3.LargeFloatingActionButton (FloatingActionButton.kt:232)");
                }
                FabPrimaryLargeTokens fabPrimaryLargeTokens13 = FabPrimaryLargeTokens.f23053a;
                m11814c(function0, SizeKt.m5478x(modifier2, fabPrimaryLargeTokens13.m14173c(), fabPrimaryLargeTokens13.m14171a(), 0.0f, 0.0f, 12, null), shape2, jM11793b, j5, floatingActionButtonElevationM11792a, mutableInteractionSource3, function2, composerMo14944y, i10 & 33554318, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                mutableInteractionSource2 = mutableInteractionSource3;
                shape3 = shape2;
                j6 = jM11793b;
                j7 = j5;
                modifier3 = modifier2;
                floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final MutableInteractionSource mutableInteractionSource10 = mutableInteractionSource2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$LargeFloatingActionButton$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11833b(Composer composer2, int i16) {
                        FloatingActionButtonKt.m11815d(function0, modifier3, shape3, j6, j7, floatingActionButtonElevation2, mutableInteractionSource10, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11833b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 12582912;
        if ((i5 & 4793491) == 4793490) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i12 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                    shapeM11795d = FloatingActionButtonDefaults.f18057a.m11795d(composerMo14944y, 6);
                } else {
                    shapeM11795d = shape2;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                }
                if ((i4 & 16) != 0) {
                    i9 = i5 & (-57345);
                    jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                } else {
                    i9 = i5;
                    jM11247c = j5;
                }
                if ((i4 & 32) != 0) {
                    floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                    i10 = i9 & (-458753);
                } else {
                    i10 = i9;
                }
                if (i6 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                shape2 = shapeM11795d;
                j5 = jM11247c;
                jM11793b = jM11793b;
            } else {
                if (i12 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                    shapeM11795d = FloatingActionButtonDefaults.f18057a.m11795d(composerMo14944y, 6);
                } else {
                    shapeM11795d = shape2;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                }
                if ((i4 & 16) != 0) {
                    i9 = i5 & (-57345);
                    jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                } else {
                    i9 = i5;
                    jM11247c = j5;
                }
                if ((i4 & 32) != 0) {
                    floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                    i10 = i9 & (-458753);
                } else {
                    i10 = i9;
                }
                if (i6 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                shape2 = shapeM11795d;
                j5 = jM11247c;
                jM11793b = jM11793b;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1650866856, i10, -1, "androidx.compose.material3.LargeFloatingActionButton (FloatingActionButton.kt:232)");
            }
            FabPrimaryLargeTokens fabPrimaryLargeTokens14 = FabPrimaryLargeTokens.f23053a;
            m11814c(function0, SizeKt.m5478x(modifier2, fabPrimaryLargeTokens14.m14173c(), fabPrimaryLargeTokens14.m14171a(), 0.0f, 0.0f, 12, null), shape2, jM11793b, j5, floatingActionButtonElevationM11792a, mutableInteractionSource3, function2, composerMo14944y, i10 & 33554318, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            mutableInteractionSource2 = mutableInteractionSource3;
            shape3 = shape2;
            j6 = jM11793b;
            j7 = j5;
            modifier3 = modifier2;
            floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i12 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                    shapeM11795d = FloatingActionButtonDefaults.f18057a.m11795d(composerMo14944y, 6);
                } else {
                    shapeM11795d = shape2;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                }
                if ((i4 & 16) != 0) {
                    i9 = i5 & (-57345);
                    jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                } else {
                    i9 = i5;
                    jM11247c = j5;
                }
                if ((i4 & 32) != 0) {
                    floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                    i10 = i9 & (-458753);
                } else {
                    i10 = i9;
                }
                if (i6 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                shape2 = shapeM11795d;
                j5 = jM11247c;
                jM11793b = jM11793b;
            } else {
                if (i12 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                    shapeM11795d = FloatingActionButtonDefaults.f18057a.m11795d(composerMo14944y, 6);
                } else {
                    shapeM11795d = shape2;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                }
                if ((i4 & 16) != 0) {
                    i9 = i5 & (-57345);
                    jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                } else {
                    i9 = i5;
                    jM11247c = j5;
                }
                if ((i4 & 32) != 0) {
                    floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                    i10 = i9 & (-458753);
                } else {
                    i10 = i9;
                }
                if (i6 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                shape2 = shapeM11795d;
                j5 = jM11247c;
                jM11793b = jM11793b;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1650866856, i10, -1, "androidx.compose.material3.LargeFloatingActionButton (FloatingActionButton.kt:232)");
            }
            FabPrimaryLargeTokens fabPrimaryLargeTokens15 = FabPrimaryLargeTokens.f23053a;
            m11814c(function0, SizeKt.m5478x(modifier2, fabPrimaryLargeTokens15.m14173c(), fabPrimaryLargeTokens15.m14171a(), 0.0f, 0.0f, 12, null), shape2, jM11793b, j5, floatingActionButtonElevationM11792a, mutableInteractionSource3, function2, composerMo14944y, i10 & 33554318, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            mutableInteractionSource2 = mutableInteractionSource3;
            shape3 = shape2;
            j6 = jM11793b;
            j7 = j5;
            modifier3 = modifier2;
            floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final MutableInteractionSource mutableInteractionSource11 = mutableInteractionSource2;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$LargeFloatingActionButton$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11833b(Composer composer2, int i16) {
                    FloatingActionButtonKt.m11815d(function0, modifier3, shape3, j6, j7, floatingActionButtonElevation2, mutableInteractionSource11, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11833b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x013b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x013d  */
    /* JADX WARN: Code duplicated, block: B:116:0x0140  */
    /* JADX WARN: Code duplicated, block: B:119:0x0147  */
    /* JADX WARN: Code duplicated, block: B:120:0x0152  */
    /* JADX WARN: Code duplicated, block: B:123:0x0158  */
    /* JADX WARN: Code duplicated, block: B:126:0x0165  */
    /* JADX WARN: Code duplicated, block: B:127:0x0176  */
    /* JADX WARN: Code duplicated, block: B:130:0x017e  */
    /* JADX WARN: Code duplicated, block: B:131:0x0195  */
    /* JADX WARN: Code duplicated, block: B:133:0x019b  */
    /* JADX WARN: Code duplicated, block: B:135:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:138:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:141:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:145:0x020d  */
    /* JADX WARN: Code duplicated, block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:28:0x004b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x0066  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0071  */
    /* JADX WARN: Code duplicated, block: B:45:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0081  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:53:0x008c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0092  */
    /* JADX WARN: Code duplicated, block: B:59:0x0099  */
    /* JADX WARN: Code duplicated, block: B:61:0x009d  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:74:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:77:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:83:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:85:0x00db  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:88:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:96:0x0106  */
    /* JADX WARN: Code duplicated, block: B:98:0x0113  */
    /* JADX INFO: renamed from: e */
    public static final void m11816e(final Function0 function0, Modifier modifier, Shape shape, long j3, long j4, FloatingActionButtonElevation floatingActionButtonElevation, MutableInteractionSource mutableInteractionSource, final Function2 function2, Composer composer, final int i3, final int i4) {
        int i5;
        Shape shape2;
        long jM11793b;
        long j5;
        FloatingActionButtonElevation floatingActionButtonElevationM11792a;
        int i6;
        MutableInteractionSource mutableInteractionSource2;
        int i7;
        int i8;
        Modifier modifier2;
        Shape shapeM11797f;
        int i9;
        long jM11247c;
        int i10;
        MutableInteractionSource mutableInteractionSource3;
        final Shape shape3;
        final long j6;
        final long j7;
        final Modifier modifier3;
        final FloatingActionButtonElevation floatingActionButtonElevation2;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i11;
        Composer composerMo14944y = composer.mo14944y(1444748300);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(function0) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i12 = i4 & 2;
        if (i12 == 0) {
            if ((i3 & 48) == 0) {
                i5 |= composerMo14944y.mo14935p(modifier) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                if ((i4 & 4) == 0) {
                    shape2 = shape;
                    int i13 = composerMo14944y.mo14935p(shape2) ? 256 : 128;
                    i5 |= i13;
                } else {
                    shape2 = shape;
                }
                i5 |= i13;
            } else {
                shape2 = shape;
            }
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    jM11793b = j3;
                    int i14 = composerMo14944y.mo14941v(jM11793b) ? C13781a.f101803n : 1024;
                    i5 |= i14;
                } else {
                    jM11793b = j3;
                }
                i5 |= i14;
            } else {
                jM11793b = j3;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    j5 = j4;
                    if (composerMo14944y.mo14941v(j5)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i11;
                } else {
                    j5 = j4;
                }
                i11 = Segment.SIZE;
                i5 |= i11;
            } else {
                j5 = j4;
            }
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    floatingActionButtonElevationM11792a = floatingActionButtonElevation;
                    int i15 = composerMo14944y.mo14935p(floatingActionButtonElevationM11792a) ? 131072 : 65536;
                    i5 |= i15;
                } else {
                    floatingActionButtonElevationM11792a = floatingActionButtonElevation;
                }
                i5 |= i15;
            } else {
                floatingActionButtonElevationM11792a = floatingActionButtonElevation;
            }
            i6 = i4 & 64;
            if (i6 != 0) {
                if ((1572864 & i3) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                        i7 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i7 = 524288;
                    }
                    i5 |= i7;
                }
                if ((i4 & 128) != 0) {
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function2)) {
                            i8 = 8388608;
                        } else {
                            i8 = 4194304;
                        }
                        i5 |= i8;
                    }
                    if ((i5 & 4793491) == 4793490 || !composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i12 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if ((i4 & 4) != 0) {
                                i5 &= -897;
                                shapeM11797f = FloatingActionButtonDefaults.f18057a.m11797f(composerMo14944y, 6);
                            } else {
                                shapeM11797f = shape2;
                            }
                            if ((i4 & 8) != 0) {
                                i5 &= -7169;
                                jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                            }
                            if ((i4 & 16) != 0) {
                                i9 = i5 & (-57345);
                                jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                            } else {
                                i9 = i5;
                                jM11247c = j5;
                            }
                            if ((i4 & 32) != 0) {
                                floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                                i10 = i9 & (-458753);
                            } else {
                                i10 = i9;
                            }
                            if (i6 != 0) {
                                mutableInteractionSource3 = null;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource2;
                            }
                            shape2 = shapeM11797f;
                            j5 = jM11247c;
                            jM11793b = jM11793b;
                        } else {
                            composerMo14944y.mo14930k();
                            if ((i4 & 4) != 0) {
                                i5 &= -897;
                            }
                            if ((i4 & 8) != 0) {
                                i5 &= -7169;
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                            }
                            if ((i4 & 32) != 0) {
                                i5 &= -458753;
                            }
                            modifier2 = modifier;
                            i10 = i5;
                            floatingActionButtonElevationM11792a = floatingActionButtonElevationM11792a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1444748300, i10, -1, "androidx.compose.material3.SmallFloatingActionButton (FloatingActionButton.kt:176)");
                        }
                        FabPrimarySmallTokens fabPrimarySmallTokens = FabPrimarySmallTokens.f23071a;
                        m11814c(function0, SizeKt.m5478x(modifier2, fabPrimarySmallTokens.m14177c(), fabPrimarySmallTokens.m14175a(), 0.0f, 0.0f, 12, null), shape2, jM11793b, j5, floatingActionButtonElevationM11792a, mutableInteractionSource3, function2, composerMo14944y, i10 & 33554318, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        mutableInteractionSource2 = mutableInteractionSource3;
                        shape3 = shape2;
                        j6 = jM11793b;
                        j7 = j5;
                        modifier3 = modifier2;
                        floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
                    } else {
                        composerMo14944y.mo14930k();
                        modifier3 = modifier;
                        shape3 = shape2;
                        j6 = jM11793b;
                        j7 = j5;
                        floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$SmallFloatingActionButton$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11834b(Composer composer2, int i16) {
                                FloatingActionButtonKt.m11816e(function0, modifier3, shape3, j6, j7, floatingActionButtonElevation2, mutableInteractionSource4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11834b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 12582912;
                if ((i5 & 4793491) == 4793490) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                            shapeM11797f = FloatingActionButtonDefaults.f18057a.m11797f(composerMo14944y, 6);
                        } else {
                            shapeM11797f = shape2;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i9 = i5 & (-57345);
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                        } else {
                            i9 = i5;
                            jM11247c = j5;
                        }
                        if ((i4 & 32) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i10 = i9 & (-458753);
                        } else {
                            i10 = i9;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        shape2 = shapeM11797f;
                        j5 = jM11247c;
                        jM11793b = jM11793b;
                    } else {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                            shapeM11797f = FloatingActionButtonDefaults.f18057a.m11797f(composerMo14944y, 6);
                        } else {
                            shapeM11797f = shape2;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i9 = i5 & (-57345);
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                        } else {
                            i9 = i5;
                            jM11247c = j5;
                        }
                        if ((i4 & 32) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i10 = i9 & (-458753);
                        } else {
                            i10 = i9;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        shape2 = shapeM11797f;
                        j5 = jM11247c;
                        jM11793b = jM11793b;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1444748300, i10, -1, "androidx.compose.material3.SmallFloatingActionButton (FloatingActionButton.kt:176)");
                    }
                    FabPrimarySmallTokens fabPrimarySmallTokens2 = FabPrimarySmallTokens.f23071a;
                    m11814c(function0, SizeKt.m5478x(modifier2, fabPrimarySmallTokens2.m14177c(), fabPrimarySmallTokens2.m14175a(), 0.0f, 0.0f, 12, null), shape2, jM11793b, j5, floatingActionButtonElevationM11792a, mutableInteractionSource3, function2, composerMo14944y, i10 & 33554318, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    mutableInteractionSource2 = mutableInteractionSource3;
                    shape3 = shape2;
                    j6 = jM11793b;
                    j7 = j5;
                    modifier3 = modifier2;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                            shapeM11797f = FloatingActionButtonDefaults.f18057a.m11797f(composerMo14944y, 6);
                        } else {
                            shapeM11797f = shape2;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i9 = i5 & (-57345);
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                        } else {
                            i9 = i5;
                            jM11247c = j5;
                        }
                        if ((i4 & 32) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i10 = i9 & (-458753);
                        } else {
                            i10 = i9;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        shape2 = shapeM11797f;
                        j5 = jM11247c;
                        jM11793b = jM11793b;
                    } else {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                            shapeM11797f = FloatingActionButtonDefaults.f18057a.m11797f(composerMo14944y, 6);
                        } else {
                            shapeM11797f = shape2;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i9 = i5 & (-57345);
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                        } else {
                            i9 = i5;
                            jM11247c = j5;
                        }
                        if ((i4 & 32) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i10 = i9 & (-458753);
                        } else {
                            i10 = i9;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        shape2 = shapeM11797f;
                        j5 = jM11247c;
                        jM11793b = jM11793b;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1444748300, i10, -1, "androidx.compose.material3.SmallFloatingActionButton (FloatingActionButton.kt:176)");
                    }
                    FabPrimarySmallTokens fabPrimarySmallTokens3 = FabPrimarySmallTokens.f23071a;
                    m11814c(function0, SizeKt.m5478x(modifier2, fabPrimarySmallTokens3.m14177c(), fabPrimarySmallTokens3.m14175a(), 0.0f, 0.0f, 12, null), shape2, jM11793b, j5, floatingActionButtonElevationM11792a, mutableInteractionSource3, function2, composerMo14944y, i10 & 33554318, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    mutableInteractionSource2 = mutableInteractionSource3;
                    shape3 = shape2;
                    j6 = jM11793b;
                    j7 = j5;
                    modifier3 = modifier2;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final MutableInteractionSource mutableInteractionSource5 = mutableInteractionSource2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$SmallFloatingActionButton$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11834b(Composer composer2, int i16) {
                            FloatingActionButtonKt.m11816e(function0, modifier3, shape3, j6, j7, floatingActionButtonElevation2, mutableInteractionSource5, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11834b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 1572864;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((i4 & 128) != 0) {
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i8 = 8388608;
                    } else {
                        i8 = 4194304;
                    }
                    i5 |= i8;
                }
                if ((i5 & 4793491) == 4793490) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                            shapeM11797f = FloatingActionButtonDefaults.f18057a.m11797f(composerMo14944y, 6);
                        } else {
                            shapeM11797f = shape2;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i9 = i5 & (-57345);
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                        } else {
                            i9 = i5;
                            jM11247c = j5;
                        }
                        if ((i4 & 32) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i10 = i9 & (-458753);
                        } else {
                            i10 = i9;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        shape2 = shapeM11797f;
                        j5 = jM11247c;
                        jM11793b = jM11793b;
                    } else {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                            shapeM11797f = FloatingActionButtonDefaults.f18057a.m11797f(composerMo14944y, 6);
                        } else {
                            shapeM11797f = shape2;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i9 = i5 & (-57345);
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                        } else {
                            i9 = i5;
                            jM11247c = j5;
                        }
                        if ((i4 & 32) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i10 = i9 & (-458753);
                        } else {
                            i10 = i9;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        shape2 = shapeM11797f;
                        j5 = jM11247c;
                        jM11793b = jM11793b;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1444748300, i10, -1, "androidx.compose.material3.SmallFloatingActionButton (FloatingActionButton.kt:176)");
                    }
                    FabPrimarySmallTokens fabPrimarySmallTokens4 = FabPrimarySmallTokens.f23071a;
                    m11814c(function0, SizeKt.m5478x(modifier2, fabPrimarySmallTokens4.m14177c(), fabPrimarySmallTokens4.m14175a(), 0.0f, 0.0f, 12, null), shape2, jM11793b, j5, floatingActionButtonElevationM11792a, mutableInteractionSource3, function2, composerMo14944y, i10 & 33554318, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    mutableInteractionSource2 = mutableInteractionSource3;
                    shape3 = shape2;
                    j6 = jM11793b;
                    j7 = j5;
                    modifier3 = modifier2;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                            shapeM11797f = FloatingActionButtonDefaults.f18057a.m11797f(composerMo14944y, 6);
                        } else {
                            shapeM11797f = shape2;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i9 = i5 & (-57345);
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                        } else {
                            i9 = i5;
                            jM11247c = j5;
                        }
                        if ((i4 & 32) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i10 = i9 & (-458753);
                        } else {
                            i10 = i9;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        shape2 = shapeM11797f;
                        j5 = jM11247c;
                        jM11793b = jM11793b;
                    } else {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                            shapeM11797f = FloatingActionButtonDefaults.f18057a.m11797f(composerMo14944y, 6);
                        } else {
                            shapeM11797f = shape2;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i9 = i5 & (-57345);
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                        } else {
                            i9 = i5;
                            jM11247c = j5;
                        }
                        if ((i4 & 32) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i10 = i9 & (-458753);
                        } else {
                            i10 = i9;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        shape2 = shapeM11797f;
                        j5 = jM11247c;
                        jM11793b = jM11793b;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1444748300, i10, -1, "androidx.compose.material3.SmallFloatingActionButton (FloatingActionButton.kt:176)");
                    }
                    FabPrimarySmallTokens fabPrimarySmallTokens5 = FabPrimarySmallTokens.f23071a;
                    m11814c(function0, SizeKt.m5478x(modifier2, fabPrimarySmallTokens5.m14177c(), fabPrimarySmallTokens5.m14175a(), 0.0f, 0.0f, 12, null), shape2, jM11793b, j5, floatingActionButtonElevationM11792a, mutableInteractionSource3, function2, composerMo14944y, i10 & 33554318, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    mutableInteractionSource2 = mutableInteractionSource3;
                    shape3 = shape2;
                    j6 = jM11793b;
                    j7 = j5;
                    modifier3 = modifier2;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final MutableInteractionSource mutableInteractionSource6 = mutableInteractionSource2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$SmallFloatingActionButton$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11834b(Composer composer2, int i16) {
                            FloatingActionButtonKt.m11816e(function0, modifier3, shape3, j6, j7, floatingActionButtonElevation2, mutableInteractionSource6, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11834b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 12582912;
            if ((i5 & 4793491) == 4793490) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        shapeM11797f = FloatingActionButtonDefaults.f18057a.m11797f(composerMo14944y, 6);
                    } else {
                        shapeM11797f = shape2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i9 = i5 & (-57345);
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                    } else {
                        i9 = i5;
                        jM11247c = j5;
                    }
                    if ((i4 & 32) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i10 = i9 & (-458753);
                    } else {
                        i10 = i9;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    shape2 = shapeM11797f;
                    j5 = jM11247c;
                    jM11793b = jM11793b;
                } else {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        shapeM11797f = FloatingActionButtonDefaults.f18057a.m11797f(composerMo14944y, 6);
                    } else {
                        shapeM11797f = shape2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i9 = i5 & (-57345);
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                    } else {
                        i9 = i5;
                        jM11247c = j5;
                    }
                    if ((i4 & 32) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i10 = i9 & (-458753);
                    } else {
                        i10 = i9;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    shape2 = shapeM11797f;
                    j5 = jM11247c;
                    jM11793b = jM11793b;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1444748300, i10, -1, "androidx.compose.material3.SmallFloatingActionButton (FloatingActionButton.kt:176)");
                }
                FabPrimarySmallTokens fabPrimarySmallTokens6 = FabPrimarySmallTokens.f23071a;
                m11814c(function0, SizeKt.m5478x(modifier2, fabPrimarySmallTokens6.m14177c(), fabPrimarySmallTokens6.m14175a(), 0.0f, 0.0f, 12, null), shape2, jM11793b, j5, floatingActionButtonElevationM11792a, mutableInteractionSource3, function2, composerMo14944y, i10 & 33554318, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                mutableInteractionSource2 = mutableInteractionSource3;
                shape3 = shape2;
                j6 = jM11793b;
                j7 = j5;
                modifier3 = modifier2;
                floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        shapeM11797f = FloatingActionButtonDefaults.f18057a.m11797f(composerMo14944y, 6);
                    } else {
                        shapeM11797f = shape2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i9 = i5 & (-57345);
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                    } else {
                        i9 = i5;
                        jM11247c = j5;
                    }
                    if ((i4 & 32) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i10 = i9 & (-458753);
                    } else {
                        i10 = i9;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    shape2 = shapeM11797f;
                    j5 = jM11247c;
                    jM11793b = jM11793b;
                } else {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        shapeM11797f = FloatingActionButtonDefaults.f18057a.m11797f(composerMo14944y, 6);
                    } else {
                        shapeM11797f = shape2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i9 = i5 & (-57345);
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                    } else {
                        i9 = i5;
                        jM11247c = j5;
                    }
                    if ((i4 & 32) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i10 = i9 & (-458753);
                    } else {
                        i10 = i9;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    shape2 = shapeM11797f;
                    j5 = jM11247c;
                    jM11793b = jM11793b;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1444748300, i10, -1, "androidx.compose.material3.SmallFloatingActionButton (FloatingActionButton.kt:176)");
                }
                FabPrimarySmallTokens fabPrimarySmallTokens7 = FabPrimarySmallTokens.f23071a;
                m11814c(function0, SizeKt.m5478x(modifier2, fabPrimarySmallTokens7.m14177c(), fabPrimarySmallTokens7.m14175a(), 0.0f, 0.0f, 12, null), shape2, jM11793b, j5, floatingActionButtonElevationM11792a, mutableInteractionSource3, function2, composerMo14944y, i10 & 33554318, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                mutableInteractionSource2 = mutableInteractionSource3;
                shape3 = shape2;
                j6 = jM11793b;
                j7 = j5;
                modifier3 = modifier2;
                floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final MutableInteractionSource mutableInteractionSource7 = mutableInteractionSource2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$SmallFloatingActionButton$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11834b(Composer composer2, int i16) {
                        FloatingActionButtonKt.m11816e(function0, modifier3, shape3, j6, j7, floatingActionButtonElevation2, mutableInteractionSource7, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11834b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        if ((i3 & 384) == 0) {
            if ((i4 & 4) == 0) {
                shape2 = shape;
                if (composerMo14944y.mo14935p(shape2)) {
                }
                i5 |= i13;
            } else {
                shape2 = shape;
            }
            i5 |= i13;
        } else {
            shape2 = shape;
        }
        if ((i3 & 3072) == 0) {
            if ((i4 & 8) == 0) {
                jM11793b = j3;
                if (composerMo14944y.mo14941v(jM11793b)) {
                }
                i5 |= i14;
            } else {
                jM11793b = j3;
            }
            i5 |= i14;
        } else {
            jM11793b = j3;
        }
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                j5 = j4;
                if (composerMo14944y.mo14941v(j5)) {
                    i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i11;
            } else {
                j5 = j4;
            }
            i11 = Segment.SIZE;
            i5 |= i11;
        } else {
            j5 = j4;
        }
        if ((196608 & i3) == 0) {
            if ((i4 & 32) == 0) {
                floatingActionButtonElevationM11792a = floatingActionButtonElevation;
                if (composerMo14944y.mo14935p(floatingActionButtonElevationM11792a)) {
                }
                i5 |= i15;
            } else {
                floatingActionButtonElevationM11792a = floatingActionButtonElevation;
            }
            i5 |= i15;
        } else {
            floatingActionButtonElevationM11792a = floatingActionButtonElevation;
        }
        i6 = i4 & 64;
        if (i6 != 0) {
            if ((1572864 & i3) == 0) {
                mutableInteractionSource2 = mutableInteractionSource;
                if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                    i7 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i7 = 524288;
                }
                i5 |= i7;
            }
            if ((i4 & 128) != 0) {
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i8 = 8388608;
                    } else {
                        i8 = 4194304;
                    }
                    i5 |= i8;
                }
                if ((i5 & 4793491) == 4793490) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                            shapeM11797f = FloatingActionButtonDefaults.f18057a.m11797f(composerMo14944y, 6);
                        } else {
                            shapeM11797f = shape2;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i9 = i5 & (-57345);
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                        } else {
                            i9 = i5;
                            jM11247c = j5;
                        }
                        if ((i4 & 32) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i10 = i9 & (-458753);
                        } else {
                            i10 = i9;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        shape2 = shapeM11797f;
                        j5 = jM11247c;
                        jM11793b = jM11793b;
                    } else {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                            shapeM11797f = FloatingActionButtonDefaults.f18057a.m11797f(composerMo14944y, 6);
                        } else {
                            shapeM11797f = shape2;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i9 = i5 & (-57345);
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                        } else {
                            i9 = i5;
                            jM11247c = j5;
                        }
                        if ((i4 & 32) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i10 = i9 & (-458753);
                        } else {
                            i10 = i9;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        shape2 = shapeM11797f;
                        j5 = jM11247c;
                        jM11793b = jM11793b;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1444748300, i10, -1, "androidx.compose.material3.SmallFloatingActionButton (FloatingActionButton.kt:176)");
                    }
                    FabPrimarySmallTokens fabPrimarySmallTokens8 = FabPrimarySmallTokens.f23071a;
                    m11814c(function0, SizeKt.m5478x(modifier2, fabPrimarySmallTokens8.m14177c(), fabPrimarySmallTokens8.m14175a(), 0.0f, 0.0f, 12, null), shape2, jM11793b, j5, floatingActionButtonElevationM11792a, mutableInteractionSource3, function2, composerMo14944y, i10 & 33554318, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    mutableInteractionSource2 = mutableInteractionSource3;
                    shape3 = shape2;
                    j6 = jM11793b;
                    j7 = j5;
                    modifier3 = modifier2;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                            shapeM11797f = FloatingActionButtonDefaults.f18057a.m11797f(composerMo14944y, 6);
                        } else {
                            shapeM11797f = shape2;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i9 = i5 & (-57345);
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                        } else {
                            i9 = i5;
                            jM11247c = j5;
                        }
                        if ((i4 & 32) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i10 = i9 & (-458753);
                        } else {
                            i10 = i9;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        shape2 = shapeM11797f;
                        j5 = jM11247c;
                        jM11793b = jM11793b;
                    } else {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                            shapeM11797f = FloatingActionButtonDefaults.f18057a.m11797f(composerMo14944y, 6);
                        } else {
                            shapeM11797f = shape2;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i9 = i5 & (-57345);
                            jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                        } else {
                            i9 = i5;
                            jM11247c = j5;
                        }
                        if ((i4 & 32) != 0) {
                            floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                            i10 = i9 & (-458753);
                        } else {
                            i10 = i9;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        shape2 = shapeM11797f;
                        j5 = jM11247c;
                        jM11793b = jM11793b;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1444748300, i10, -1, "androidx.compose.material3.SmallFloatingActionButton (FloatingActionButton.kt:176)");
                    }
                    FabPrimarySmallTokens fabPrimarySmallTokens9 = FabPrimarySmallTokens.f23071a;
                    m11814c(function0, SizeKt.m5478x(modifier2, fabPrimarySmallTokens9.m14177c(), fabPrimarySmallTokens9.m14175a(), 0.0f, 0.0f, 12, null), shape2, jM11793b, j5, floatingActionButtonElevationM11792a, mutableInteractionSource3, function2, composerMo14944y, i10 & 33554318, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    mutableInteractionSource2 = mutableInteractionSource3;
                    shape3 = shape2;
                    j6 = jM11793b;
                    j7 = j5;
                    modifier3 = modifier2;
                    floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final MutableInteractionSource mutableInteractionSource8 = mutableInteractionSource2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$SmallFloatingActionButton$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11834b(Composer composer2, int i16) {
                            FloatingActionButtonKt.m11816e(function0, modifier3, shape3, j6, j7, floatingActionButtonElevation2, mutableInteractionSource8, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11834b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 12582912;
            if ((i5 & 4793491) == 4793490) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        shapeM11797f = FloatingActionButtonDefaults.f18057a.m11797f(composerMo14944y, 6);
                    } else {
                        shapeM11797f = shape2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i9 = i5 & (-57345);
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                    } else {
                        i9 = i5;
                        jM11247c = j5;
                    }
                    if ((i4 & 32) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i10 = i9 & (-458753);
                    } else {
                        i10 = i9;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    shape2 = shapeM11797f;
                    j5 = jM11247c;
                    jM11793b = jM11793b;
                } else {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        shapeM11797f = FloatingActionButtonDefaults.f18057a.m11797f(composerMo14944y, 6);
                    } else {
                        shapeM11797f = shape2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i9 = i5 & (-57345);
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                    } else {
                        i9 = i5;
                        jM11247c = j5;
                    }
                    if ((i4 & 32) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i10 = i9 & (-458753);
                    } else {
                        i10 = i9;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    shape2 = shapeM11797f;
                    j5 = jM11247c;
                    jM11793b = jM11793b;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1444748300, i10, -1, "androidx.compose.material3.SmallFloatingActionButton (FloatingActionButton.kt:176)");
                }
                FabPrimarySmallTokens fabPrimarySmallTokens10 = FabPrimarySmallTokens.f23071a;
                m11814c(function0, SizeKt.m5478x(modifier2, fabPrimarySmallTokens10.m14177c(), fabPrimarySmallTokens10.m14175a(), 0.0f, 0.0f, 12, null), shape2, jM11793b, j5, floatingActionButtonElevationM11792a, mutableInteractionSource3, function2, composerMo14944y, i10 & 33554318, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                mutableInteractionSource2 = mutableInteractionSource3;
                shape3 = shape2;
                j6 = jM11793b;
                j7 = j5;
                modifier3 = modifier2;
                floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        shapeM11797f = FloatingActionButtonDefaults.f18057a.m11797f(composerMo14944y, 6);
                    } else {
                        shapeM11797f = shape2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i9 = i5 & (-57345);
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                    } else {
                        i9 = i5;
                        jM11247c = j5;
                    }
                    if ((i4 & 32) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i10 = i9 & (-458753);
                    } else {
                        i10 = i9;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    shape2 = shapeM11797f;
                    j5 = jM11247c;
                    jM11793b = jM11793b;
                } else {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        shapeM11797f = FloatingActionButtonDefaults.f18057a.m11797f(composerMo14944y, 6);
                    } else {
                        shapeM11797f = shape2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i9 = i5 & (-57345);
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                    } else {
                        i9 = i5;
                        jM11247c = j5;
                    }
                    if ((i4 & 32) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i10 = i9 & (-458753);
                    } else {
                        i10 = i9;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    shape2 = shapeM11797f;
                    j5 = jM11247c;
                    jM11793b = jM11793b;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1444748300, i10, -1, "androidx.compose.material3.SmallFloatingActionButton (FloatingActionButton.kt:176)");
                }
                FabPrimarySmallTokens fabPrimarySmallTokens11 = FabPrimarySmallTokens.f23071a;
                m11814c(function0, SizeKt.m5478x(modifier2, fabPrimarySmallTokens11.m14177c(), fabPrimarySmallTokens11.m14175a(), 0.0f, 0.0f, 12, null), shape2, jM11793b, j5, floatingActionButtonElevationM11792a, mutableInteractionSource3, function2, composerMo14944y, i10 & 33554318, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                mutableInteractionSource2 = mutableInteractionSource3;
                shape3 = shape2;
                j6 = jM11793b;
                j7 = j5;
                modifier3 = modifier2;
                floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final MutableInteractionSource mutableInteractionSource9 = mutableInteractionSource2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$SmallFloatingActionButton$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11834b(Composer composer2, int i16) {
                        FloatingActionButtonKt.m11816e(function0, modifier3, shape3, j6, j7, floatingActionButtonElevation2, mutableInteractionSource9, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11834b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 1572864;
        mutableInteractionSource2 = mutableInteractionSource;
        if ((i4 & 128) != 0) {
            if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i8 = 8388608;
                } else {
                    i8 = 4194304;
                }
                i5 |= i8;
            }
            if ((i5 & 4793491) == 4793490) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        shapeM11797f = FloatingActionButtonDefaults.f18057a.m11797f(composerMo14944y, 6);
                    } else {
                        shapeM11797f = shape2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i9 = i5 & (-57345);
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                    } else {
                        i9 = i5;
                        jM11247c = j5;
                    }
                    if ((i4 & 32) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i10 = i9 & (-458753);
                    } else {
                        i10 = i9;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    shape2 = shapeM11797f;
                    j5 = jM11247c;
                    jM11793b = jM11793b;
                } else {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        shapeM11797f = FloatingActionButtonDefaults.f18057a.m11797f(composerMo14944y, 6);
                    } else {
                        shapeM11797f = shape2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i9 = i5 & (-57345);
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                    } else {
                        i9 = i5;
                        jM11247c = j5;
                    }
                    if ((i4 & 32) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i10 = i9 & (-458753);
                    } else {
                        i10 = i9;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    shape2 = shapeM11797f;
                    j5 = jM11247c;
                    jM11793b = jM11793b;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1444748300, i10, -1, "androidx.compose.material3.SmallFloatingActionButton (FloatingActionButton.kt:176)");
                }
                FabPrimarySmallTokens fabPrimarySmallTokens12 = FabPrimarySmallTokens.f23071a;
                m11814c(function0, SizeKt.m5478x(modifier2, fabPrimarySmallTokens12.m14177c(), fabPrimarySmallTokens12.m14175a(), 0.0f, 0.0f, 12, null), shape2, jM11793b, j5, floatingActionButtonElevationM11792a, mutableInteractionSource3, function2, composerMo14944y, i10 & 33554318, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                mutableInteractionSource2 = mutableInteractionSource3;
                shape3 = shape2;
                j6 = jM11793b;
                j7 = j5;
                modifier3 = modifier2;
                floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        shapeM11797f = FloatingActionButtonDefaults.f18057a.m11797f(composerMo14944y, 6);
                    } else {
                        shapeM11797f = shape2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i9 = i5 & (-57345);
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                    } else {
                        i9 = i5;
                        jM11247c = j5;
                    }
                    if ((i4 & 32) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i10 = i9 & (-458753);
                    } else {
                        i10 = i9;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    shape2 = shapeM11797f;
                    j5 = jM11247c;
                    jM11793b = jM11793b;
                } else {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        shapeM11797f = FloatingActionButtonDefaults.f18057a.m11797f(composerMo14944y, 6);
                    } else {
                        shapeM11797f = shape2;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i9 = i5 & (-57345);
                        jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                    } else {
                        i9 = i5;
                        jM11247c = j5;
                    }
                    if ((i4 & 32) != 0) {
                        floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                        i10 = i9 & (-458753);
                    } else {
                        i10 = i9;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    shape2 = shapeM11797f;
                    j5 = jM11247c;
                    jM11793b = jM11793b;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1444748300, i10, -1, "androidx.compose.material3.SmallFloatingActionButton (FloatingActionButton.kt:176)");
                }
                FabPrimarySmallTokens fabPrimarySmallTokens13 = FabPrimarySmallTokens.f23071a;
                m11814c(function0, SizeKt.m5478x(modifier2, fabPrimarySmallTokens13.m14177c(), fabPrimarySmallTokens13.m14175a(), 0.0f, 0.0f, 12, null), shape2, jM11793b, j5, floatingActionButtonElevationM11792a, mutableInteractionSource3, function2, composerMo14944y, i10 & 33554318, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                mutableInteractionSource2 = mutableInteractionSource3;
                shape3 = shape2;
                j6 = jM11793b;
                j7 = j5;
                modifier3 = modifier2;
                floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final MutableInteractionSource mutableInteractionSource10 = mutableInteractionSource2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$SmallFloatingActionButton$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11834b(Composer composer2, int i16) {
                        FloatingActionButtonKt.m11816e(function0, modifier3, shape3, j6, j7, floatingActionButtonElevation2, mutableInteractionSource10, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11834b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 12582912;
        if ((i5 & 4793491) == 4793490) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i12 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                    shapeM11797f = FloatingActionButtonDefaults.f18057a.m11797f(composerMo14944y, 6);
                } else {
                    shapeM11797f = shape2;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                }
                if ((i4 & 16) != 0) {
                    i9 = i5 & (-57345);
                    jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                } else {
                    i9 = i5;
                    jM11247c = j5;
                }
                if ((i4 & 32) != 0) {
                    floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                    i10 = i9 & (-458753);
                } else {
                    i10 = i9;
                }
                if (i6 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                shape2 = shapeM11797f;
                j5 = jM11247c;
                jM11793b = jM11793b;
            } else {
                if (i12 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                    shapeM11797f = FloatingActionButtonDefaults.f18057a.m11797f(composerMo14944y, 6);
                } else {
                    shapeM11797f = shape2;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                }
                if ((i4 & 16) != 0) {
                    i9 = i5 & (-57345);
                    jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                } else {
                    i9 = i5;
                    jM11247c = j5;
                }
                if ((i4 & 32) != 0) {
                    floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                    i10 = i9 & (-458753);
                } else {
                    i10 = i9;
                }
                if (i6 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                shape2 = shapeM11797f;
                j5 = jM11247c;
                jM11793b = jM11793b;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1444748300, i10, -1, "androidx.compose.material3.SmallFloatingActionButton (FloatingActionButton.kt:176)");
            }
            FabPrimarySmallTokens fabPrimarySmallTokens14 = FabPrimarySmallTokens.f23071a;
            m11814c(function0, SizeKt.m5478x(modifier2, fabPrimarySmallTokens14.m14177c(), fabPrimarySmallTokens14.m14175a(), 0.0f, 0.0f, 12, null), shape2, jM11793b, j5, floatingActionButtonElevationM11792a, mutableInteractionSource3, function2, composerMo14944y, i10 & 33554318, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            mutableInteractionSource2 = mutableInteractionSource3;
            shape3 = shape2;
            j6 = jM11793b;
            j7 = j5;
            modifier3 = modifier2;
            floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i12 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                    shapeM11797f = FloatingActionButtonDefaults.f18057a.m11797f(composerMo14944y, 6);
                } else {
                    shapeM11797f = shape2;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                }
                if ((i4 & 16) != 0) {
                    i9 = i5 & (-57345);
                    jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                } else {
                    i9 = i5;
                    jM11247c = j5;
                }
                if ((i4 & 32) != 0) {
                    floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                    i10 = i9 & (-458753);
                } else {
                    i10 = i9;
                }
                if (i6 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                shape2 = shapeM11797f;
                j5 = jM11247c;
                jM11793b = jM11793b;
            } else {
                if (i12 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                    shapeM11797f = FloatingActionButtonDefaults.f18057a.m11797f(composerMo14944y, 6);
                } else {
                    shapeM11797f = shape2;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    jM11793b = FloatingActionButtonDefaults.f18057a.m11793b(composerMo14944y, 6);
                }
                if ((i4 & 16) != 0) {
                    i9 = i5 & (-57345);
                    jM11247c = ColorSchemeKt.m11247c(jM11793b, composerMo14944y, (i5 >> 9) & 14);
                } else {
                    i9 = i5;
                    jM11247c = j5;
                }
                if ((i4 & 32) != 0) {
                    floatingActionButtonElevationM11792a = FloatingActionButtonDefaults.f18057a.m11792a(0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 24576, 15);
                    i10 = i9 & (-458753);
                } else {
                    i10 = i9;
                }
                if (i6 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                shape2 = shapeM11797f;
                j5 = jM11247c;
                jM11793b = jM11793b;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1444748300, i10, -1, "androidx.compose.material3.SmallFloatingActionButton (FloatingActionButton.kt:176)");
            }
            FabPrimarySmallTokens fabPrimarySmallTokens15 = FabPrimarySmallTokens.f23071a;
            m11814c(function0, SizeKt.m5478x(modifier2, fabPrimarySmallTokens15.m14177c(), fabPrimarySmallTokens15.m14175a(), 0.0f, 0.0f, 12, null), shape2, jM11793b, j5, floatingActionButtonElevationM11792a, mutableInteractionSource3, function2, composerMo14944y, i10 & 33554318, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            mutableInteractionSource2 = mutableInteractionSource3;
            shape3 = shape2;
            j6 = jM11793b;
            j7 = j5;
            modifier3 = modifier2;
            floatingActionButtonElevation2 = floatingActionButtonElevationM11792a;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final MutableInteractionSource mutableInteractionSource11 = mutableInteractionSource2;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.FloatingActionButtonKt$SmallFloatingActionButton$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11834b(Composer composer2, int i16) {
                    FloatingActionButtonKt.m11816e(function0, modifier3, shape3, j6, j7, floatingActionButtonElevation2, mutableInteractionSource11, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11834b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
