package androidx.compose.material;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.p005ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.OnRemeasuredModifierKt;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntOffsetKt;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a=\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\b2\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0093\u0001\u0010\"\u001a\u00020\u00102\u001c\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u0002¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001c2\u0011\u0010!\u001a\r\u0012\u0004\u0012\u00020\u00100 ¢\u0006\u0002\b\u0011H\u0007ø\u0001\u0000¢\u0006\u0004\b\"\u0010#\u001a\u0093\u0001\u0010$\u001a\u00020\u00102\u001c\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u0002¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\f2\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001c2\u0011\u0010!\u001a\r\u0012\u0004\u0012\u00020\u00100 ¢\u0006\u0002\b\u0011H\u0007ø\u0001\u0000¢\u0006\u0004\b$\u0010%\u001a'\u0010(\u001a\u00020\n2\u0006\u0010$\u001a\u00020\n2\u0006\u0010&\u001a\u00020\n2\u0006\u0010'\u001a\u00020\nH\u0002¢\u0006\u0004\b(\u0010)\u001a0\u0010&\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u001c2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00100 2\u0006\u0010,\u001a\u00020\u0003H\u0003ø\u0001\u0000¢\u0006\u0004\b&\u0010-\u001a>\u00101\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u00032\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00100 2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\n0 2\u0006\u0010*\u001a\u00020\u001cH\u0003ø\u0001\u0000¢\u0006\u0004\b1\u00102\u001a\u001b\u00106\u001a\u0002052\n\u00104\u001a\u0006\u0012\u0002\b\u000303H\u0002¢\u0006\u0004\b6\u00107\"\u0014\u00109\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u00108\"\u0014\u0010:\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00108\"\u0014\u0010<\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00108\"\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\n0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010>\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006A²\u0006\f\u0010@\u001a\u00020\n8\nX\u008a\u0084\u0002"}, m150671d2 = {"Landroidx/compose/material/DrawerValue;", "initialValue", "Lkotlin/Function1;", "", "confirmStateChange", "Landroidx/compose/material/DrawerState;", "r", "(Landroidx/compose/material/DrawerValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material/DrawerState;", "Landroidx/compose/material/BottomDrawerValue;", "Landroidx/compose/animation/core/AnimationSpec;", "", "animationSpec", "Landroidx/compose/material/BottomDrawerState;", CampaignEx.JSON_KEY_AD_Q, "(Landroidx/compose/material/BottomDrawerValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/AnimationSpec;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material/BottomDrawerState;", "Landroidx/compose/foundation/layout/ColumnScope;", "", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "drawerContent", "Landroidx/compose/ui/Modifier;", "modifier", "drawerState", "gesturesEnabled", "Landroidx/compose/ui/graphics/Shape;", "drawerShape", "Landroidx/compose/ui/unit/Dp;", "drawerElevation", "Landroidx/compose/ui/graphics/Color;", "drawerBackgroundColor", "drawerContentColor", "scrimColor", "Lkotlin/Function0;", "content", "e", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Landroidx/compose/material/DrawerState;ZLandroidx/compose/ui/graphics/Shape;FJJJLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "a", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Landroidx/compose/material/BottomDrawerState;ZLandroidx/compose/ui/graphics/Shape;FJJJLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "pos", TtmlNode.TAG_P, "(FFF)F", "color", "onDismiss", "visible", "(JLkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;I)V", "open", "onClose", "fraction", "f", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;JLandroidx/compose/runtime/Composer;I)V", "Landroidx/compose/material/AnchoredDraggableState;", "state", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/material/AnchoredDraggableState;)Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "F", "EndDrawerPadding", "DrawerPositionalThreshold", "c", "DrawerVelocityThreshold", "Landroidx/compose/animation/core/TweenSpec;", "Landroidx/compose/animation/core/TweenSpec;", "AnimationSpec", "alpha", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DrawerKt {

    /* JADX INFO: renamed from: a */
    private static final float f13014a;

    /* JADX INFO: renamed from: b */
    private static final float f13015b;

    /* JADX INFO: renamed from: c */
    private static final float f13016c = C1840Dp.m23553h(CommonGatewayClient.CODE_400);

    /* JADX INFO: renamed from: d */
    private static final TweenSpec f13017d = new TweenSpec(256, 0, null, 6, null);

    static {
        float f3 = 56;
        f13014a = C1840Dp.m23553h(f3);
        f13015b = C1840Dp.m23553h(f3);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x010a  */
    /* JADX WARN: Code duplicated, block: B:102:0x010e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0116  */
    /* JADX WARN: Code duplicated, block: B:105:0x0119  */
    /* JADX WARN: Code duplicated, block: B:109:0x0127  */
    /* JADX WARN: Code duplicated, block: B:113:0x013f  */
    /* JADX WARN: Code duplicated, block: B:115:0x0153  */
    /* JADX WARN: Code duplicated, block: B:134:0x0189 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x018b  */
    /* JADX WARN: Code duplicated, block: B:136:0x018e  */
    /* JADX WARN: Code duplicated, block: B:139:0x0194  */
    /* JADX WARN: Code duplicated, block: B:140:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:142:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:145:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:146:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:148:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:149:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:152:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:153:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:156:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:157:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:160:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:161:0x0201  */
    /* JADX WARN: Code duplicated, block: B:164:0x020e  */
    /* JADX WARN: Code duplicated, block: B:167:0x0223  */
    /* JADX WARN: Code duplicated, block: B:170:0x027e  */
    /* JADX WARN: Code duplicated, block: B:174:0x028e  */
    /* JADX WARN: Code duplicated, block: B:176:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:28:0x004b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    /* JADX WARN: Code duplicated, block: B:40:0x006d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:47:0x007d  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0090  */
    /* JADX WARN: Code duplicated, block: B:57:0x0098  */
    /* JADX WARN: Code duplicated, block: B:58:0x009c  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:83:0x00df  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:93:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:95:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:98:0x0105  */
    /* JADX INFO: renamed from: a */
    public static final void m9564a(final Function3 function3, Modifier modifier, BottomDrawerState bottomDrawerState, boolean z2, Shape shape, float f3, long j3, long j4, long j5, final Function2 function2, Composer composer, final int i3, final int i4) {
        int i5;
        BottomDrawerState bottomDrawerState2;
        int i6;
        boolean z3;
        int i7;
        Shape shape2;
        int i8;
        float f4;
        int i9;
        long j6;
        int i10;
        Modifier modifier2;
        int i11;
        BottomDrawerState bottomDrawerStateM9580q;
        Shape shapeM9563e;
        float fM9561c;
        long jM9560b;
        long jM9434b;
        long jM9562d;
        long j7;
        Object objMo14909L;
        final Modifier modifier3;
        final float f5;
        final boolean z4;
        final long j8;
        final Shape shape3;
        final BottomDrawerState bottomDrawerState3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i12;
        int i13;
        int i14;
        Composer composerMo14944y = composer.mo14944y(625649286);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(function3) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i15 = i4 & 2;
        if (i15 == 0) {
            if ((i3 & 48) == 0) {
                i5 |= composerMo14944y.mo14935p(modifier) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                if ((i4 & 4) == 0) {
                    bottomDrawerState2 = bottomDrawerState;
                    int i16 = composerMo14944y.mo14911N(bottomDrawerState2) ? 256 : 128;
                    i5 |= i16;
                } else {
                    bottomDrawerState2 = bottomDrawerState;
                }
                i5 |= i16;
            } else {
                bottomDrawerState2 = bottomDrawerState;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                i5 |= 3072;
                z3 = z2;
            } else {
                z3 = z2;
                if ((i3 & 3072) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
            }
            if ((i3 & 24576) == 0) {
                shape2 = shape;
                if ((i4 & 16) == 0 || !composerMo14944y.mo14935p(shape2)) {
                    i14 = Segment.SIZE;
                } else {
                    i14 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i14;
            } else {
                shape2 = shape;
            }
            i8 = i4 & 32;
            if (i8 != 0) {
                i5 |= 196608;
                f4 = f3;
            } else {
                f4 = f3;
                if ((196608 & i3) == 0) {
                    if (composerMo14944y.mo14939t(f4)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
            }
            if ((1572864 & i3) != 0) {
                i5 |= ((i4 & 64) == 0 || !composerMo14944y.mo14941v(j3)) ? 524288 : ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            }
            if ((i3 & 12582912) != 0) {
                if ((i4 & 128) == 0 || !composerMo14944y.mo14941v(j4)) {
                    i13 = 4194304;
                } else {
                    i13 = 8388608;
                }
                i5 |= i13;
            }
            if ((100663296 & i3) == 0) {
                j6 = j5;
                if ((i4 & 256) == 0 || !composerMo14944y.mo14941v(j6)) {
                    i12 = 33554432;
                } else {
                    i12 = 67108864;
                }
                i5 |= i12;
            } else {
                j6 = j5;
            }
            if ((i4 & 512) != 0) {
                if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i10 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i10 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i10;
                }
                if ((i5 & 306783379) == 306783378 || !composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if ((i4 & 4) != 0) {
                            int i17 = i5;
                            bottomDrawerStateM9580q = m9580q(BottomDrawerValue.Closed, null, null, composerMo14944y, 6, 6);
                            i11 = i17 & (-897);
                        } else {
                            i11 = i5;
                            bottomDrawerStateM9580q = bottomDrawerState2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                            i11 &= -57345;
                        } else {
                            shapeM9563e = shape2;
                        }
                        if (i8 != 0) {
                            fM9561c = DrawerDefaults.f13011a.m9561c();
                        } else {
                            fM9561c = f4;
                        }
                        if ((i4 & 64) != 0) {
                            jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                            i11 &= -3670017;
                        } else {
                            jM9560b = j3;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i11 >> 18) & 14);
                            i11 &= -29360129;
                        } else {
                            jM9434b = j4;
                        }
                        if ((i4 & 256) != 0) {
                            i11 &= -234881025;
                            j7 = jM9434b;
                            jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                        } else {
                            jM9562d = j5;
                            j7 = jM9434b;
                        }
                    } else {
                        composerMo14944y.mo14930k();
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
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
                        modifier2 = modifier;
                        j7 = j4;
                        i11 = i5;
                        bottomDrawerStateM9580q = bottomDrawerState2;
                        jM9562d = j6;
                        shapeM9563e = shape2;
                        fM9561c = f4;
                        jM9560b = j3;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(625649286, i11, -1, "androidx.compose.material.BottomDrawer (Drawer.kt:633)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller);
                        objMo14909L = compositionScopedCoroutineScopeCanceller;
                    }
                    final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    final boolean z5 = z3;
                    final BottomDrawerState bottomDrawerState4 = bottomDrawerStateM9580q;
                    final long j9 = jM9562d;
                    final Shape shape4 = shapeM9563e;
                    final long j10 = jM9560b;
                    final long j11 = j7;
                    final float f6 = fM9561c;
                    BoxWithConstraintsKt.m5093a(SizeKt.m5460f(modifier2, 0.0f, 1, null), null, false, ComposableLambdaKt.m16516e(1220102512, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9582b(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i18) {
                            int i19;
                            if ((i18 & 6) == 0) {
                                i19 = i18 | (composer2.mo14935p(boxWithConstraintsScope) ? 4 : 2);
                            } else {
                                i19 = i18;
                            }
                            if ((i19 & 19) == 18 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1220102512, i19, -1, "androidx.compose.material.BottomDrawer.<anonymous> (Drawer.kt:636)");
                            }
                            final float fM23517k = Constraints.m23517k(boxWithConstraintsScope.getConstraints());
                            final boolean z6 = Constraints.m23518l(boxWithConstraintsScope.getConstraints()) > Constraints.m23517k(boxWithConstraintsScope.getConstraints());
                            Density density = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM5478x = SizeKt.m5478x(companion, 0.0f, 0.0f, density.mo4394w(Constraints.m23518l(boxWithConstraintsScope.getConstraints())), density.mo4394w(Constraints.m23517k(boxWithConstraintsScope.getConstraints())), 3, null);
                            Modifier modifierM9051e = AnchoredDraggableKt.m9051e(companion.mo2732j0(z5 ? NestedScrollModifierKt.m19235b(companion, bottomDrawerState4.m9241e(), null, 2, null) : companion), bottomDrawerState4.m9239c(), Orientation.Vertical, z5, composer2.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl, null, false, 48, null);
                            Function2 function4 = function2;
                            long j12 = j9;
                            final boolean z7 = z5;
                            final BottomDrawerState bottomDrawerState5 = bottomDrawerState4;
                            final CoroutineScope coroutineScope2 = coroutineScope;
                            Shape shape5 = shape4;
                            long j13 = j10;
                            long j14 = j11;
                            float f7 = f6;
                            final Function3 function5 = function3;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM9051e);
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
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                            Function2 function2M19970b = companion2.m19970b();
                            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            function4.invoke(composer2, 0);
                            boolean zMo14938s = composer2.mo14938s(z7) | composer2.mo14911N(bottomDrawerState5) | composer2.mo14911N(coroutineScope2);
                            Object objMo14909L2 = composer2.mo14909L();
                            if (zMo14938s || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$1$1

                                    /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$BottomDrawer$1$1$1$1$1 */
                                    /* JADX INFO: loaded from: classes10.dex */
                                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                    @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$BottomDrawer$1$1$1$1$1", m151441f = "Drawer.kt", m151442l = {670}, m151443m = "invokeSuspend")
                                    static final class C10501 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                        /* JADX INFO: renamed from: l */
                                        int f13031l;

                                        /* JADX INFO: renamed from: m */
                                        final /* synthetic */ BottomDrawerState f13032m;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        C10501(BottomDrawerState bottomDrawerState, Continuation continuation) {
                                            super(2, continuation);
                                            this.f13032m = bottomDrawerState;
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Continuation create(Object obj, Continuation continuation) {
                                            return new C10501(this.f13032m, continuation);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                            return ((C10501) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object obj) {
                                            Object objF = IntrinsicsKt.m151432f();
                                            int i3 = this.f13031l;
                                            if (i3 == 0) {
                                                ResultKt.m150695b(obj);
                                                BottomDrawerState bottomDrawerState = this.f13032m;
                                                this.f13031l = 1;
                                                if (bottomDrawerState.m9237a(this) == objF) {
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
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168177invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168177invoke() {
                                        if (z7 && bottomDrawerState5.m9238b(BottomDrawerValue.Closed)) {
                                            BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new C10501(bottomDrawerState5, null), 3, null);
                                        }
                                    }
                                };
                                composer2.mo14902E(objMo14909L2);
                            }
                            DrawerKt.m9565b(j12, (Function0) objMo14909L2, bottomDrawerState5.m9242f() != BottomDrawerValue.Closed, composer2, 0);
                            final String strM10176a = Strings_androidKt.m10176a(Strings.INSTANCE.m10173e(), composer2, 6);
                            boolean zMo14939t = composer2.mo14939t(fM23517k) | composer2.mo14938s(z6) | composer2.mo14911N(bottomDrawerState5);
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14939t || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<IntSize, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$2$1

                                    /* JADX INFO: loaded from: classes.dex */
                                    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                    public /* synthetic */ class WhenMappings {

                                        /* JADX INFO: renamed from: a */
                                        public static final /* synthetic */ int[] f13036a;

                                        static {
                                            int[] iArr = new int[BottomDrawerValue.values().length];
                                            try {
                                                iArr[BottomDrawerValue.Closed.ordinal()] = 1;
                                            } catch (NoSuchFieldError unused) {
                                            }
                                            try {
                                                iArr[BottomDrawerValue.Open.ordinal()] = 2;
                                            } catch (NoSuchFieldError unused2) {
                                            }
                                            try {
                                                iArr[BottomDrawerValue.Expanded.ordinal()] = 3;
                                            } catch (NoSuchFieldError unused3) {
                                            }
                                            f13036a = iArr;
                                        }
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9583b(long j15) {
                                        BottomDrawerValue bottomDrawerValueM9240d;
                                        final float fM23636f = IntSize.m23636f(j15);
                                        final float f8 = fM23517k;
                                        final boolean z8 = z6;
                                        DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomDrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$2$1$newAnchors$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m9584b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                                draggableAnchorsConfig.m9545a(BottomDrawerValue.Closed, f8);
                                                float f9 = f8 * 0.5f;
                                                if (fM23636f > f9 || z8) {
                                                    draggableAnchorsConfig.m9545a(BottomDrawerValue.Open, f9);
                                                }
                                                float f10 = fM23636f;
                                                if (f10 > 0.0f) {
                                                    draggableAnchorsConfig.m9545a(BottomDrawerValue.Expanded, Math.max(0.0f, f8 - f10));
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m9584b((DraggableAnchorsConfig) obj);
                                                return Unit.f175455a;
                                            }
                                        });
                                        if (bottomDrawerState5.m9239c().m9086o().getSize() <= 0 && draggableAnchorsM9047a.mo9541c(bottomDrawerState5.m9240d())) {
                                            bottomDrawerValueM9240d = bottomDrawerState5.m9240d();
                                        } else {
                                            int i20 = WhenMappings.f13036a[bottomDrawerState5.m9242f().ordinal()];
                                            if (i20 == 1) {
                                                bottomDrawerValueM9240d = BottomDrawerValue.Closed;
                                            } else {
                                                if (i20 != 2 && i20 != 3) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                bottomDrawerValueM9240d = BottomDrawerValue.Open;
                                                if (!draggableAnchorsM9047a.mo9541c(bottomDrawerValueM9240d)) {
                                                    bottomDrawerValueM9240d = BottomDrawerValue.Expanded;
                                                    if (!draggableAnchorsM9047a.mo9541c(bottomDrawerValueM9240d)) {
                                                        bottomDrawerValueM9240d = BottomDrawerValue.Closed;
                                                    }
                                                }
                                            }
                                        }
                                        bottomDrawerState5.m9239c().m9082I(draggableAnchorsM9047a, bottomDrawerValueM9240d);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m9583b(((IntSize) obj).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Modifier modifierM19773a = OnRemeasuredModifierKt.m19773a(modifierM5478x, (Function1) objMo14909L3);
                            boolean zMo14911N = composer2.mo14911N(bottomDrawerState5);
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14911N || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                objMo14909L4 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$3$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final long m9585b(Density density2) {
                                        return IntOffsetKt.m23610a(0, MathKt.m151831d(bottomDrawerState5.m9244h()));
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        return IntOffset.m23595b(m9585b((Density) obj));
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            Modifier modifierM5350a = OffsetKt.m5350a(modifierM19773a, (Function1) objMo14909L4);
                            boolean zMo14935p = composer2.mo14935p(strM10176a) | composer2.mo14911N(bottomDrawerState5) | composer2.mo14911N(coroutineScope2);
                            Object objMo14909L5 = composer2.mo14909L();
                            if (zMo14935p || objMo14909L5 == Composer.INSTANCE.m14946a()) {
                                objMo14909L5 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$4$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9586b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.m21891i0(semanticsPropertyReceiver, strM10176a);
                                        if (bottomDrawerState5.m9243g()) {
                                            final BottomDrawerState bottomDrawerState6 = bottomDrawerState5;
                                            final CoroutineScope coroutineScope3 = coroutineScope2;
                                            SemanticsPropertiesKt.m21900n(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$4$1.1

                                                /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$BottomDrawer$1$1$4$1$1$1, reason: invalid class name */
                                                /* JADX INFO: loaded from: classes10.dex */
                                                @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                                @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$BottomDrawer$1$1$4$1$1$1", m151441f = "Drawer.kt", m151442l = {727}, m151443m = "invokeSuspend")
                                                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                    /* JADX INFO: renamed from: l */
                                                    int f13046l;

                                                    /* JADX INFO: renamed from: m */
                                                    final /* synthetic */ BottomDrawerState f13047m;

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    AnonymousClass1(BottomDrawerState bottomDrawerState, Continuation continuation) {
                                                        super(2, continuation);
                                                        this.f13047m = bottomDrawerState;
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Continuation create(Object obj, Continuation continuation) {
                                                        return new AnonymousClass1(this.f13047m, continuation);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                        return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Object invokeSuspend(Object obj) {
                                                        Object objF = IntrinsicsKt.m151432f();
                                                        int i3 = this.f13046l;
                                                        if (i3 == 0) {
                                                            ResultKt.m150695b(obj);
                                                            BottomDrawerState bottomDrawerState = this.f13047m;
                                                            this.f13046l = 1;
                                                            if (bottomDrawerState.m9237a(this) == objF) {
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
                                                    if (bottomDrawerState6.m9238b(BottomDrawerValue.Closed)) {
                                                        BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(bottomDrawerState6, null), 3, null);
                                                    }
                                                    return Boolean.TRUE;
                                                }
                                            }, 1, null);
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m9586b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L5);
                            }
                            SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM5350a, false, (Function1) objMo14909L5, 1, null), shape5, j13, j14, null, f7, ComposableLambdaKt.m16516e(457750254, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$5
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9587b(Composer composer3, int i20) {
                                    if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(457750254, i20, -1, "androidx.compose.material.BottomDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:736)");
                                    }
                                    Function3 function6 = function5;
                                    Modifier.Companion companion3 = Modifier.INSTANCE;
                                    MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer3, 0);
                                    int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, companion3);
                                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a2 = companion4.m19969a();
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
                                    Updater.m15877e(composerM15873a2, measurePolicyM5098a, companion4.m19971c());
                                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion4.m19973e());
                                    Function2 function2M19970b2 = companion4.m19970b();
                                    if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                    }
                                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion4.m19972d());
                                    function6.invoke(ColumnScopeInstance.f7322a, composer3, 6);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9587b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 1572864, 16);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m9582b((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 3072, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    f5 = fM9561c;
                    z4 = z3;
                    j8 = j7;
                    shape3 = shapeM9563e;
                    bottomDrawerState3 = bottomDrawerStateM9580q;
                } else {
                    composerMo14944y.mo14930k();
                    modifier3 = modifier;
                    bottomDrawerState3 = bottomDrawerState2;
                    jM9562d = j6;
                    z4 = z3;
                    shape3 = shape2;
                    f5 = f4;
                    jM9560b = j3;
                    j8 = j4;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final long j12 = jM9560b;
                    final long j13 = jM9562d;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9588b(Composer composer2, int i18) {
                            DrawerKt.m9564a(function3, modifier3, bottomDrawerState3, z4, shape3, f5, j12, j8, j13, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9588b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= DriveFile.MODE_READ_WRITE;
            if ((i5 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        int i18 = i5;
                        bottomDrawerStateM9580q = m9580q(BottomDrawerValue.Closed, null, null, composerMo14944y, 6, 6);
                        i11 = i18 & (-897);
                    } else {
                        i11 = i5;
                        bottomDrawerStateM9580q = bottomDrawerState2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                        i11 &= -57345;
                    } else {
                        shapeM9563e = shape2;
                    }
                    if (i8 != 0) {
                        fM9561c = DrawerDefaults.f13011a.m9561c();
                    } else {
                        fM9561c = f4;
                    }
                    if ((i4 & 64) != 0) {
                        jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                        i11 &= -3670017;
                    } else {
                        jM9560b = j3;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i11 >> 18) & 14);
                        i11 &= -29360129;
                    } else {
                        jM9434b = j4;
                    }
                    if ((i4 & 256) != 0) {
                        i11 &= -234881025;
                        j7 = jM9434b;
                        jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                    } else {
                        jM9562d = j5;
                        j7 = jM9434b;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        int i19 = i5;
                        bottomDrawerStateM9580q = m9580q(BottomDrawerValue.Closed, null, null, composerMo14944y, 6, 6);
                        i11 = i19 & (-897);
                    } else {
                        i11 = i5;
                        bottomDrawerStateM9580q = bottomDrawerState2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                        i11 &= -57345;
                    } else {
                        shapeM9563e = shape2;
                    }
                    if (i8 != 0) {
                        fM9561c = DrawerDefaults.f13011a.m9561c();
                    } else {
                        fM9561c = f4;
                    }
                    if ((i4 & 64) != 0) {
                        jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                        i11 &= -3670017;
                    } else {
                        jM9560b = j3;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i11 >> 18) & 14);
                        i11 &= -29360129;
                    } else {
                        jM9434b = j4;
                    }
                    if ((i4 & 256) != 0) {
                        i11 &= -234881025;
                        j7 = jM9434b;
                        jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                    } else {
                        jM9562d = j5;
                        j7 = jM9434b;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(625649286, i11, -1, "androidx.compose.material.BottomDrawer (Drawer.kt:633)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller2 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller2);
                    objMo14909L = compositionScopedCoroutineScopeCanceller2;
                }
                final CoroutineScope coroutineScope2 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                final boolean z6 = z3;
                final BottomDrawerState bottomDrawerState5 = bottomDrawerStateM9580q;
                final long j14 = jM9562d;
                final Shape shape5 = shapeM9563e;
                final long j15 = jM9560b;
                final long j16 = j7;
                final float f7 = fM9561c;
                BoxWithConstraintsKt.m5093a(SizeKt.m5460f(modifier2, 0.0f, 1, null), null, false, ComposableLambdaKt.m16516e(1220102512, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9582b(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i110) {
                        int i111;
                        if ((i110 & 6) == 0) {
                            i111 = i110 | (composer2.mo14935p(boxWithConstraintsScope) ? 4 : 2);
                        } else {
                            i111 = i110;
                        }
                        if ((i111 & 19) == 18 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1220102512, i111, -1, "androidx.compose.material.BottomDrawer.<anonymous> (Drawer.kt:636)");
                        }
                        final float fM23517k = Constraints.m23517k(boxWithConstraintsScope.getConstraints());
                        final boolean z7 = Constraints.m23518l(boxWithConstraintsScope.getConstraints()) > Constraints.m23517k(boxWithConstraintsScope.getConstraints());
                        Density density = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM5478x = SizeKt.m5478x(companion, 0.0f, 0.0f, density.mo4394w(Constraints.m23518l(boxWithConstraintsScope.getConstraints())), density.mo4394w(Constraints.m23517k(boxWithConstraintsScope.getConstraints())), 3, null);
                        Modifier modifierM9051e = AnchoredDraggableKt.m9051e(companion.mo2732j0(z6 ? NestedScrollModifierKt.m19235b(companion, bottomDrawerState5.m9241e(), null, 2, null) : companion), bottomDrawerState5.m9239c(), Orientation.Vertical, z6, composer2.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl, null, false, 48, null);
                        Function2 function4 = function2;
                        long j17 = j14;
                        final boolean z8 = z6;
                        final BottomDrawerState bottomDrawerState6 = bottomDrawerState5;
                        final CoroutineScope coroutineScope3 = coroutineScope2;
                        Shape shape6 = shape5;
                        long j18 = j15;
                        long j19 = j16;
                        float f8 = f7;
                        final Function3 function5 = function3;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM9051e);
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
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                        Function2 function2M19970b = companion2.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        function4.invoke(composer2, 0);
                        boolean zMo14938s = composer2.mo14938s(z8) | composer2.mo14911N(bottomDrawerState6) | composer2.mo14911N(coroutineScope3);
                        Object objMo14909L2 = composer2.mo14909L();
                        if (zMo14938s || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$1$1

                                /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$BottomDrawer$1$1$1$1$1 */
                                /* JADX INFO: loaded from: classes10.dex */
                                @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$BottomDrawer$1$1$1$1$1", m151441f = "Drawer.kt", m151442l = {670}, m151443m = "invokeSuspend")
                                static final class C10501 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                    /* JADX INFO: renamed from: l */
                                    int f13031l;

                                    /* JADX INFO: renamed from: m */
                                    final /* synthetic */ BottomDrawerState f13032m;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    C10501(BottomDrawerState bottomDrawerState, Continuation continuation) {
                                        super(2, continuation);
                                        this.f13032m = bottomDrawerState;
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Continuation create(Object obj, Continuation continuation) {
                                        return new C10501(this.f13032m, continuation);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                        return ((C10501) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        Object objF = IntrinsicsKt.m151432f();
                                        int i3 = this.f13031l;
                                        if (i3 == 0) {
                                            ResultKt.m150695b(obj);
                                            BottomDrawerState bottomDrawerState = this.f13032m;
                                            this.f13031l = 1;
                                            if (bottomDrawerState.m9237a(this) == objF) {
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
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168177invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168177invoke() {
                                    if (z8 && bottomDrawerState6.m9238b(BottomDrawerValue.Closed)) {
                                        BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new C10501(bottomDrawerState6, null), 3, null);
                                    }
                                }
                            };
                            composer2.mo14902E(objMo14909L2);
                        }
                        DrawerKt.m9565b(j17, (Function0) objMo14909L2, bottomDrawerState6.m9242f() != BottomDrawerValue.Closed, composer2, 0);
                        final String strM10176a = Strings_androidKt.m10176a(Strings.INSTANCE.m10173e(), composer2, 6);
                        boolean zMo14939t = composer2.mo14939t(fM23517k) | composer2.mo14938s(z7) | composer2.mo14911N(bottomDrawerState6);
                        Object objMo14909L3 = composer2.mo14909L();
                        if (zMo14939t || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function1<IntSize, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$2$1

                                /* JADX INFO: loaded from: classes.dex */
                                @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                public /* synthetic */ class WhenMappings {

                                    /* JADX INFO: renamed from: a */
                                    public static final /* synthetic */ int[] f13036a;

                                    static {
                                        int[] iArr = new int[BottomDrawerValue.values().length];
                                        try {
                                            iArr[BottomDrawerValue.Closed.ordinal()] = 1;
                                        } catch (NoSuchFieldError unused) {
                                        }
                                        try {
                                            iArr[BottomDrawerValue.Open.ordinal()] = 2;
                                        } catch (NoSuchFieldError unused2) {
                                        }
                                        try {
                                            iArr[BottomDrawerValue.Expanded.ordinal()] = 3;
                                        } catch (NoSuchFieldError unused3) {
                                        }
                                        f13036a = iArr;
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9583b(long j110) {
                                    BottomDrawerValue bottomDrawerValueM9240d;
                                    final float fM23636f = IntSize.m23636f(j110);
                                    final float f9 = fM23517k;
                                    final boolean z9 = z7;
                                    DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomDrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$2$1$newAnchors$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9584b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                            draggableAnchorsConfig.m9545a(BottomDrawerValue.Closed, f9);
                                            float f10 = f9 * 0.5f;
                                            if (fM23636f > f10 || z9) {
                                                draggableAnchorsConfig.m9545a(BottomDrawerValue.Open, f10);
                                            }
                                            float f11 = fM23636f;
                                            if (f11 > 0.0f) {
                                                draggableAnchorsConfig.m9545a(BottomDrawerValue.Expanded, Math.max(0.0f, f9 - f11));
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m9584b((DraggableAnchorsConfig) obj);
                                            return Unit.f175455a;
                                        }
                                    });
                                    if (bottomDrawerState6.m9239c().m9086o().getSize() <= 0 && draggableAnchorsM9047a.mo9541c(bottomDrawerState6.m9240d())) {
                                        bottomDrawerValueM9240d = bottomDrawerState6.m9240d();
                                    } else {
                                        int i20 = WhenMappings.f13036a[bottomDrawerState6.m9242f().ordinal()];
                                        if (i20 == 1) {
                                            bottomDrawerValueM9240d = BottomDrawerValue.Closed;
                                        } else {
                                            if (i20 != 2 && i20 != 3) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            bottomDrawerValueM9240d = BottomDrawerValue.Open;
                                            if (!draggableAnchorsM9047a.mo9541c(bottomDrawerValueM9240d)) {
                                                bottomDrawerValueM9240d = BottomDrawerValue.Expanded;
                                                if (!draggableAnchorsM9047a.mo9541c(bottomDrawerValueM9240d)) {
                                                    bottomDrawerValueM9240d = BottomDrawerValue.Closed;
                                                }
                                            }
                                        }
                                    }
                                    bottomDrawerState6.m9239c().m9082I(draggableAnchorsM9047a, bottomDrawerValueM9240d);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m9583b(((IntSize) obj).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        Modifier modifierM19773a = OnRemeasuredModifierKt.m19773a(modifierM5478x, (Function1) objMo14909L3);
                        boolean zMo14911N = composer2.mo14911N(bottomDrawerState6);
                        Object objMo14909L4 = composer2.mo14909L();
                        if (zMo14911N || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            objMo14909L4 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$3$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final long m9585b(Density density2) {
                                    return IntOffsetKt.m23610a(0, MathKt.m151831d(bottomDrawerState6.m9244h()));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    return IntOffset.m23595b(m9585b((Density) obj));
                                }
                            };
                            composer2.mo14902E(objMo14909L4);
                        }
                        Modifier modifierM5350a = OffsetKt.m5350a(modifierM19773a, (Function1) objMo14909L4);
                        boolean zMo14935p = composer2.mo14935p(strM10176a) | composer2.mo14911N(bottomDrawerState6) | composer2.mo14911N(coroutineScope3);
                        Object objMo14909L5 = composer2.mo14909L();
                        if (zMo14935p || objMo14909L5 == Composer.INSTANCE.m14946a()) {
                            objMo14909L5 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9586b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21891i0(semanticsPropertyReceiver, strM10176a);
                                    if (bottomDrawerState6.m9243g()) {
                                        final BottomDrawerState bottomDrawerState7 = bottomDrawerState6;
                                        final CoroutineScope coroutineScope4 = coroutineScope3;
                                        SemanticsPropertiesKt.m21900n(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$4$1.1

                                            /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$BottomDrawer$1$1$4$1$1$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes10.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$BottomDrawer$1$1$4$1$1$1", m151441f = "Drawer.kt", m151442l = {727}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f13046l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ BottomDrawerState f13047m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(BottomDrawerState bottomDrawerState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f13047m = bottomDrawerState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f13047m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f13046l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        BottomDrawerState bottomDrawerState = this.f13047m;
                                                        this.f13046l = 1;
                                                        if (bottomDrawerState.m9237a(this) == objF) {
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
                                                if (bottomDrawerState7.m9238b(BottomDrawerValue.Closed)) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope4, null, null, new AnonymousClass1(bottomDrawerState7, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m9586b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L5);
                        }
                        SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM5350a, false, (Function1) objMo14909L5, 1, null), shape6, j18, j19, null, f8, ComposableLambdaKt.m16516e(457750254, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$5
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9587b(Composer composer3, int i20) {
                                if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(457750254, i20, -1, "androidx.compose.material.BottomDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:736)");
                                }
                                Function3 function6 = function5;
                                Modifier.Companion companion3 = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer3, 0);
                                int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, companion3);
                                ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a2 = companion4.m19969a();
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
                                Updater.m15877e(composerM15873a2, measurePolicyM5098a, companion4.m19971c());
                                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion4.m19973e());
                                Function2 function2M19970b2 = companion4.m19970b();
                                if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                }
                                Updater.m15877e(composerM15873a2, modifierM16934e2, companion4.m19972d());
                                function6.invoke(ColumnScopeInstance.f7322a, composer3, 6);
                                composer3.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9587b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 1572864, 16);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m9582b((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 3072, 6);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                f5 = fM9561c;
                z4 = z3;
                j8 = j7;
                shape3 = shapeM9563e;
                bottomDrawerState3 = bottomDrawerStateM9580q;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        int i110 = i5;
                        bottomDrawerStateM9580q = m9580q(BottomDrawerValue.Closed, null, null, composerMo14944y, 6, 6);
                        i11 = i110 & (-897);
                    } else {
                        i11 = i5;
                        bottomDrawerStateM9580q = bottomDrawerState2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                        i11 &= -57345;
                    } else {
                        shapeM9563e = shape2;
                    }
                    if (i8 != 0) {
                        fM9561c = DrawerDefaults.f13011a.m9561c();
                    } else {
                        fM9561c = f4;
                    }
                    if ((i4 & 64) != 0) {
                        jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                        i11 &= -3670017;
                    } else {
                        jM9560b = j3;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i11 >> 18) & 14);
                        i11 &= -29360129;
                    } else {
                        jM9434b = j4;
                    }
                    if ((i4 & 256) != 0) {
                        i11 &= -234881025;
                        j7 = jM9434b;
                        jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                    } else {
                        jM9562d = j5;
                        j7 = jM9434b;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        int i111 = i5;
                        bottomDrawerStateM9580q = m9580q(BottomDrawerValue.Closed, null, null, composerMo14944y, 6, 6);
                        i11 = i111 & (-897);
                    } else {
                        i11 = i5;
                        bottomDrawerStateM9580q = bottomDrawerState2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                        i11 &= -57345;
                    } else {
                        shapeM9563e = shape2;
                    }
                    if (i8 != 0) {
                        fM9561c = DrawerDefaults.f13011a.m9561c();
                    } else {
                        fM9561c = f4;
                    }
                    if ((i4 & 64) != 0) {
                        jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                        i11 &= -3670017;
                    } else {
                        jM9560b = j3;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i11 >> 18) & 14);
                        i11 &= -29360129;
                    } else {
                        jM9434b = j4;
                    }
                    if ((i4 & 256) != 0) {
                        i11 &= -234881025;
                        j7 = jM9434b;
                        jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                    } else {
                        jM9562d = j5;
                        j7 = jM9434b;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(625649286, i11, -1, "androidx.compose.material.BottomDrawer (Drawer.kt:633)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller3 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller3);
                    objMo14909L = compositionScopedCoroutineScopeCanceller3;
                }
                final CoroutineScope coroutineScope3 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                final boolean z7 = z3;
                final BottomDrawerState bottomDrawerState6 = bottomDrawerStateM9580q;
                final long j17 = jM9562d;
                final Shape shape6 = shapeM9563e;
                final long j18 = jM9560b;
                final long j19 = j7;
                final float f8 = fM9561c;
                BoxWithConstraintsKt.m5093a(SizeKt.m5460f(modifier2, 0.0f, 1, null), null, false, ComposableLambdaKt.m16516e(1220102512, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9582b(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i112) {
                        int i113;
                        if ((i112 & 6) == 0) {
                            i113 = i112 | (composer2.mo14935p(boxWithConstraintsScope) ? 4 : 2);
                        } else {
                            i113 = i112;
                        }
                        if ((i113 & 19) == 18 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1220102512, i113, -1, "androidx.compose.material.BottomDrawer.<anonymous> (Drawer.kt:636)");
                        }
                        final float fM23517k = Constraints.m23517k(boxWithConstraintsScope.getConstraints());
                        final boolean z8 = Constraints.m23518l(boxWithConstraintsScope.getConstraints()) > Constraints.m23517k(boxWithConstraintsScope.getConstraints());
                        Density density = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM5478x = SizeKt.m5478x(companion, 0.0f, 0.0f, density.mo4394w(Constraints.m23518l(boxWithConstraintsScope.getConstraints())), density.mo4394w(Constraints.m23517k(boxWithConstraintsScope.getConstraints())), 3, null);
                        Modifier modifierM9051e = AnchoredDraggableKt.m9051e(companion.mo2732j0(z7 ? NestedScrollModifierKt.m19235b(companion, bottomDrawerState6.m9241e(), null, 2, null) : companion), bottomDrawerState6.m9239c(), Orientation.Vertical, z7, composer2.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl, null, false, 48, null);
                        Function2 function4 = function2;
                        long j110 = j17;
                        final boolean z9 = z7;
                        final BottomDrawerState bottomDrawerState7 = bottomDrawerState6;
                        final CoroutineScope coroutineScope4 = coroutineScope3;
                        Shape shape7 = shape6;
                        long j111 = j18;
                        long j112 = j19;
                        float f9 = f8;
                        final Function3 function5 = function3;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM9051e);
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
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                        Function2 function2M19970b = companion2.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        function4.invoke(composer2, 0);
                        boolean zMo14938s = composer2.mo14938s(z9) | composer2.mo14911N(bottomDrawerState7) | composer2.mo14911N(coroutineScope4);
                        Object objMo14909L2 = composer2.mo14909L();
                        if (zMo14938s || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$1$1

                                /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$BottomDrawer$1$1$1$1$1 */
                                /* JADX INFO: loaded from: classes10.dex */
                                @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$BottomDrawer$1$1$1$1$1", m151441f = "Drawer.kt", m151442l = {670}, m151443m = "invokeSuspend")
                                static final class C10501 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                    /* JADX INFO: renamed from: l */
                                    int f13031l;

                                    /* JADX INFO: renamed from: m */
                                    final /* synthetic */ BottomDrawerState f13032m;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    C10501(BottomDrawerState bottomDrawerState, Continuation continuation) {
                                        super(2, continuation);
                                        this.f13032m = bottomDrawerState;
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Continuation create(Object obj, Continuation continuation) {
                                        return new C10501(this.f13032m, continuation);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                        return ((C10501) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        Object objF = IntrinsicsKt.m151432f();
                                        int i3 = this.f13031l;
                                        if (i3 == 0) {
                                            ResultKt.m150695b(obj);
                                            BottomDrawerState bottomDrawerState = this.f13032m;
                                            this.f13031l = 1;
                                            if (bottomDrawerState.m9237a(this) == objF) {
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
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168177invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168177invoke() {
                                    if (z9 && bottomDrawerState7.m9238b(BottomDrawerValue.Closed)) {
                                        BuildersKt__Builders_commonKt.m158294d(coroutineScope4, null, null, new C10501(bottomDrawerState7, null), 3, null);
                                    }
                                }
                            };
                            composer2.mo14902E(objMo14909L2);
                        }
                        DrawerKt.m9565b(j110, (Function0) objMo14909L2, bottomDrawerState7.m9242f() != BottomDrawerValue.Closed, composer2, 0);
                        final String strM10176a = Strings_androidKt.m10176a(Strings.INSTANCE.m10173e(), composer2, 6);
                        boolean zMo14939t = composer2.mo14939t(fM23517k) | composer2.mo14938s(z8) | composer2.mo14911N(bottomDrawerState7);
                        Object objMo14909L3 = composer2.mo14909L();
                        if (zMo14939t || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function1<IntSize, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$2$1

                                /* JADX INFO: loaded from: classes.dex */
                                @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                public /* synthetic */ class WhenMappings {

                                    /* JADX INFO: renamed from: a */
                                    public static final /* synthetic */ int[] f13036a;

                                    static {
                                        int[] iArr = new int[BottomDrawerValue.values().length];
                                        try {
                                            iArr[BottomDrawerValue.Closed.ordinal()] = 1;
                                        } catch (NoSuchFieldError unused) {
                                        }
                                        try {
                                            iArr[BottomDrawerValue.Open.ordinal()] = 2;
                                        } catch (NoSuchFieldError unused2) {
                                        }
                                        try {
                                            iArr[BottomDrawerValue.Expanded.ordinal()] = 3;
                                        } catch (NoSuchFieldError unused3) {
                                        }
                                        f13036a = iArr;
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9583b(long j113) {
                                    BottomDrawerValue bottomDrawerValueM9240d;
                                    final float fM23636f = IntSize.m23636f(j113);
                                    final float f10 = fM23517k;
                                    final boolean z10 = z8;
                                    DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomDrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$2$1$newAnchors$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9584b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                            draggableAnchorsConfig.m9545a(BottomDrawerValue.Closed, f10);
                                            float f11 = f10 * 0.5f;
                                            if (fM23636f > f11 || z10) {
                                                draggableAnchorsConfig.m9545a(BottomDrawerValue.Open, f11);
                                            }
                                            float f12 = fM23636f;
                                            if (f12 > 0.0f) {
                                                draggableAnchorsConfig.m9545a(BottomDrawerValue.Expanded, Math.max(0.0f, f10 - f12));
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m9584b((DraggableAnchorsConfig) obj);
                                            return Unit.f175455a;
                                        }
                                    });
                                    if (bottomDrawerState7.m9239c().m9086o().getSize() <= 0 && draggableAnchorsM9047a.mo9541c(bottomDrawerState7.m9240d())) {
                                        bottomDrawerValueM9240d = bottomDrawerState7.m9240d();
                                    } else {
                                        int i20 = WhenMappings.f13036a[bottomDrawerState7.m9242f().ordinal()];
                                        if (i20 == 1) {
                                            bottomDrawerValueM9240d = BottomDrawerValue.Closed;
                                        } else {
                                            if (i20 != 2 && i20 != 3) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            bottomDrawerValueM9240d = BottomDrawerValue.Open;
                                            if (!draggableAnchorsM9047a.mo9541c(bottomDrawerValueM9240d)) {
                                                bottomDrawerValueM9240d = BottomDrawerValue.Expanded;
                                                if (!draggableAnchorsM9047a.mo9541c(bottomDrawerValueM9240d)) {
                                                    bottomDrawerValueM9240d = BottomDrawerValue.Closed;
                                                }
                                            }
                                        }
                                    }
                                    bottomDrawerState7.m9239c().m9082I(draggableAnchorsM9047a, bottomDrawerValueM9240d);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m9583b(((IntSize) obj).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        Modifier modifierM19773a = OnRemeasuredModifierKt.m19773a(modifierM5478x, (Function1) objMo14909L3);
                        boolean zMo14911N = composer2.mo14911N(bottomDrawerState7);
                        Object objMo14909L4 = composer2.mo14909L();
                        if (zMo14911N || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            objMo14909L4 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$3$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final long m9585b(Density density2) {
                                    return IntOffsetKt.m23610a(0, MathKt.m151831d(bottomDrawerState7.m9244h()));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    return IntOffset.m23595b(m9585b((Density) obj));
                                }
                            };
                            composer2.mo14902E(objMo14909L4);
                        }
                        Modifier modifierM5350a = OffsetKt.m5350a(modifierM19773a, (Function1) objMo14909L4);
                        boolean zMo14935p = composer2.mo14935p(strM10176a) | composer2.mo14911N(bottomDrawerState7) | composer2.mo14911N(coroutineScope4);
                        Object objMo14909L5 = composer2.mo14909L();
                        if (zMo14935p || objMo14909L5 == Composer.INSTANCE.m14946a()) {
                            objMo14909L5 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9586b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21891i0(semanticsPropertyReceiver, strM10176a);
                                    if (bottomDrawerState7.m9243g()) {
                                        final BottomDrawerState bottomDrawerState8 = bottomDrawerState7;
                                        final CoroutineScope coroutineScope5 = coroutineScope4;
                                        SemanticsPropertiesKt.m21900n(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$4$1.1

                                            /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$BottomDrawer$1$1$4$1$1$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes10.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$BottomDrawer$1$1$4$1$1$1", m151441f = "Drawer.kt", m151442l = {727}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f13046l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ BottomDrawerState f13047m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(BottomDrawerState bottomDrawerState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f13047m = bottomDrawerState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f13047m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f13046l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        BottomDrawerState bottomDrawerState = this.f13047m;
                                                        this.f13046l = 1;
                                                        if (bottomDrawerState.m9237a(this) == objF) {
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
                                                if (bottomDrawerState8.m9238b(BottomDrawerValue.Closed)) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope5, null, null, new AnonymousClass1(bottomDrawerState8, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m9586b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L5);
                        }
                        SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM5350a, false, (Function1) objMo14909L5, 1, null), shape7, j111, j112, null, f9, ComposableLambdaKt.m16516e(457750254, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$5
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9587b(Composer composer3, int i20) {
                                if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(457750254, i20, -1, "androidx.compose.material.BottomDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:736)");
                                }
                                Function3 function6 = function5;
                                Modifier.Companion companion3 = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer3, 0);
                                int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, companion3);
                                ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a2 = companion4.m19969a();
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
                                Updater.m15877e(composerM15873a2, measurePolicyM5098a, companion4.m19971c());
                                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion4.m19973e());
                                Function2 function2M19970b2 = companion4.m19970b();
                                if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                }
                                Updater.m15877e(composerM15873a2, modifierM16934e2, companion4.m19972d());
                                function6.invoke(ColumnScopeInstance.f7322a, composer3, 6);
                                composer3.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9587b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 1572864, 16);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m9582b((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 3072, 6);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                f5 = fM9561c;
                z4 = z3;
                j8 = j7;
                shape3 = shapeM9563e;
                bottomDrawerState3 = bottomDrawerStateM9580q;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final long j110 = jM9560b;
                final long j111 = jM9562d;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9588b(Composer composer2, int i112) {
                        DrawerKt.m9564a(function3, modifier3, bottomDrawerState3, z4, shape3, f5, j110, j8, j111, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9588b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        if ((i3 & 384) == 0) {
            if ((i4 & 4) == 0) {
                bottomDrawerState2 = bottomDrawerState;
                if (composerMo14944y.mo14911N(bottomDrawerState2)) {
                }
                i5 |= i16;
            } else {
                bottomDrawerState2 = bottomDrawerState;
            }
            i5 |= i16;
        } else {
            bottomDrawerState2 = bottomDrawerState;
        }
        i6 = i4 & 8;
        if (i6 != 0) {
            i5 |= 3072;
            z3 = z2;
        } else {
            z3 = z2;
            if ((i3 & 3072) == 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
        }
        if ((i3 & 24576) == 0) {
            shape2 = shape;
            if ((i4 & 16) == 0) {
                i14 = Segment.SIZE;
            } else {
                i14 = Segment.SIZE;
            }
            i5 |= i14;
        } else {
            shape2 = shape;
        }
        i8 = i4 & 32;
        if (i8 != 0) {
            i5 |= 196608;
            f4 = f3;
        } else {
            f4 = f3;
            if ((196608 & i3) == 0) {
                if (composerMo14944y.mo14939t(f4)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i5 |= i9;
            }
        }
        if ((1572864 & i3) != 0) {
            i5 |= ((i4 & 64) == 0 || !composerMo14944y.mo14941v(j3)) ? 524288 : ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
        }
        if ((i3 & 12582912) != 0) {
            if ((i4 & 128) == 0) {
                i13 = 4194304;
            } else {
                i13 = 4194304;
            }
            i5 |= i13;
        }
        if ((100663296 & i3) == 0) {
            j6 = j5;
            if ((i4 & 256) == 0) {
                i12 = 33554432;
            } else {
                i12 = 33554432;
            }
            i5 |= i12;
        } else {
            j6 = j5;
        }
        if ((i4 & 512) != 0) {
            if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i10 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i10 = DriveFile.MODE_READ_ONLY;
                }
                i5 |= i10;
            }
            if ((i5 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        int i112 = i5;
                        bottomDrawerStateM9580q = m9580q(BottomDrawerValue.Closed, null, null, composerMo14944y, 6, 6);
                        i11 = i112 & (-897);
                    } else {
                        i11 = i5;
                        bottomDrawerStateM9580q = bottomDrawerState2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                        i11 &= -57345;
                    } else {
                        shapeM9563e = shape2;
                    }
                    if (i8 != 0) {
                        fM9561c = DrawerDefaults.f13011a.m9561c();
                    } else {
                        fM9561c = f4;
                    }
                    if ((i4 & 64) != 0) {
                        jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                        i11 &= -3670017;
                    } else {
                        jM9560b = j3;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i11 >> 18) & 14);
                        i11 &= -29360129;
                    } else {
                        jM9434b = j4;
                    }
                    if ((i4 & 256) != 0) {
                        i11 &= -234881025;
                        j7 = jM9434b;
                        jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                    } else {
                        jM9562d = j5;
                        j7 = jM9434b;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        int i113 = i5;
                        bottomDrawerStateM9580q = m9580q(BottomDrawerValue.Closed, null, null, composerMo14944y, 6, 6);
                        i11 = i113 & (-897);
                    } else {
                        i11 = i5;
                        bottomDrawerStateM9580q = bottomDrawerState2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                        i11 &= -57345;
                    } else {
                        shapeM9563e = shape2;
                    }
                    if (i8 != 0) {
                        fM9561c = DrawerDefaults.f13011a.m9561c();
                    } else {
                        fM9561c = f4;
                    }
                    if ((i4 & 64) != 0) {
                        jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                        i11 &= -3670017;
                    } else {
                        jM9560b = j3;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i11 >> 18) & 14);
                        i11 &= -29360129;
                    } else {
                        jM9434b = j4;
                    }
                    if ((i4 & 256) != 0) {
                        i11 &= -234881025;
                        j7 = jM9434b;
                        jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                    } else {
                        jM9562d = j5;
                        j7 = jM9434b;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(625649286, i11, -1, "androidx.compose.material.BottomDrawer (Drawer.kt:633)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller4 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller4);
                    objMo14909L = compositionScopedCoroutineScopeCanceller4;
                }
                final CoroutineScope coroutineScope4 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                final boolean z8 = z3;
                final BottomDrawerState bottomDrawerState7 = bottomDrawerStateM9580q;
                final long j112 = jM9562d;
                final Shape shape7 = shapeM9563e;
                final long j113 = jM9560b;
                final long j114 = j7;
                final float f9 = fM9561c;
                BoxWithConstraintsKt.m5093a(SizeKt.m5460f(modifier2, 0.0f, 1, null), null, false, ComposableLambdaKt.m16516e(1220102512, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9582b(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i114) {
                        int i115;
                        if ((i114 & 6) == 0) {
                            i115 = i114 | (composer2.mo14935p(boxWithConstraintsScope) ? 4 : 2);
                        } else {
                            i115 = i114;
                        }
                        if ((i115 & 19) == 18 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1220102512, i115, -1, "androidx.compose.material.BottomDrawer.<anonymous> (Drawer.kt:636)");
                        }
                        final float fM23517k = Constraints.m23517k(boxWithConstraintsScope.getConstraints());
                        final boolean z9 = Constraints.m23518l(boxWithConstraintsScope.getConstraints()) > Constraints.m23517k(boxWithConstraintsScope.getConstraints());
                        Density density = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM5478x = SizeKt.m5478x(companion, 0.0f, 0.0f, density.mo4394w(Constraints.m23518l(boxWithConstraintsScope.getConstraints())), density.mo4394w(Constraints.m23517k(boxWithConstraintsScope.getConstraints())), 3, null);
                        Modifier modifierM9051e = AnchoredDraggableKt.m9051e(companion.mo2732j0(z8 ? NestedScrollModifierKt.m19235b(companion, bottomDrawerState7.m9241e(), null, 2, null) : companion), bottomDrawerState7.m9239c(), Orientation.Vertical, z8, composer2.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl, null, false, 48, null);
                        Function2 function4 = function2;
                        long j115 = j112;
                        final boolean z10 = z8;
                        final BottomDrawerState bottomDrawerState8 = bottomDrawerState7;
                        final CoroutineScope coroutineScope5 = coroutineScope4;
                        Shape shape8 = shape7;
                        long j116 = j113;
                        long j117 = j114;
                        float f10 = f9;
                        final Function3 function5 = function3;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM9051e);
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
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                        Function2 function2M19970b = companion2.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        function4.invoke(composer2, 0);
                        boolean zMo14938s = composer2.mo14938s(z10) | composer2.mo14911N(bottomDrawerState8) | composer2.mo14911N(coroutineScope5);
                        Object objMo14909L2 = composer2.mo14909L();
                        if (zMo14938s || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$1$1

                                /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$BottomDrawer$1$1$1$1$1 */
                                /* JADX INFO: loaded from: classes10.dex */
                                @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$BottomDrawer$1$1$1$1$1", m151441f = "Drawer.kt", m151442l = {670}, m151443m = "invokeSuspend")
                                static final class C10501 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                    /* JADX INFO: renamed from: l */
                                    int f13031l;

                                    /* JADX INFO: renamed from: m */
                                    final /* synthetic */ BottomDrawerState f13032m;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    C10501(BottomDrawerState bottomDrawerState, Continuation continuation) {
                                        super(2, continuation);
                                        this.f13032m = bottomDrawerState;
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Continuation create(Object obj, Continuation continuation) {
                                        return new C10501(this.f13032m, continuation);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                        return ((C10501) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        Object objF = IntrinsicsKt.m151432f();
                                        int i3 = this.f13031l;
                                        if (i3 == 0) {
                                            ResultKt.m150695b(obj);
                                            BottomDrawerState bottomDrawerState = this.f13032m;
                                            this.f13031l = 1;
                                            if (bottomDrawerState.m9237a(this) == objF) {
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
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168177invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168177invoke() {
                                    if (z10 && bottomDrawerState8.m9238b(BottomDrawerValue.Closed)) {
                                        BuildersKt__Builders_commonKt.m158294d(coroutineScope5, null, null, new C10501(bottomDrawerState8, null), 3, null);
                                    }
                                }
                            };
                            composer2.mo14902E(objMo14909L2);
                        }
                        DrawerKt.m9565b(j115, (Function0) objMo14909L2, bottomDrawerState8.m9242f() != BottomDrawerValue.Closed, composer2, 0);
                        final String strM10176a = Strings_androidKt.m10176a(Strings.INSTANCE.m10173e(), composer2, 6);
                        boolean zMo14939t = composer2.mo14939t(fM23517k) | composer2.mo14938s(z9) | composer2.mo14911N(bottomDrawerState8);
                        Object objMo14909L3 = composer2.mo14909L();
                        if (zMo14939t || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function1<IntSize, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$2$1

                                /* JADX INFO: loaded from: classes.dex */
                                @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                public /* synthetic */ class WhenMappings {

                                    /* JADX INFO: renamed from: a */
                                    public static final /* synthetic */ int[] f13036a;

                                    static {
                                        int[] iArr = new int[BottomDrawerValue.values().length];
                                        try {
                                            iArr[BottomDrawerValue.Closed.ordinal()] = 1;
                                        } catch (NoSuchFieldError unused) {
                                        }
                                        try {
                                            iArr[BottomDrawerValue.Open.ordinal()] = 2;
                                        } catch (NoSuchFieldError unused2) {
                                        }
                                        try {
                                            iArr[BottomDrawerValue.Expanded.ordinal()] = 3;
                                        } catch (NoSuchFieldError unused3) {
                                        }
                                        f13036a = iArr;
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9583b(long j118) {
                                    BottomDrawerValue bottomDrawerValueM9240d;
                                    final float fM23636f = IntSize.m23636f(j118);
                                    final float f11 = fM23517k;
                                    final boolean z11 = z9;
                                    DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomDrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$2$1$newAnchors$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9584b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                            draggableAnchorsConfig.m9545a(BottomDrawerValue.Closed, f11);
                                            float f12 = f11 * 0.5f;
                                            if (fM23636f > f12 || z11) {
                                                draggableAnchorsConfig.m9545a(BottomDrawerValue.Open, f12);
                                            }
                                            float f13 = fM23636f;
                                            if (f13 > 0.0f) {
                                                draggableAnchorsConfig.m9545a(BottomDrawerValue.Expanded, Math.max(0.0f, f11 - f13));
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m9584b((DraggableAnchorsConfig) obj);
                                            return Unit.f175455a;
                                        }
                                    });
                                    if (bottomDrawerState8.m9239c().m9086o().getSize() <= 0 && draggableAnchorsM9047a.mo9541c(bottomDrawerState8.m9240d())) {
                                        bottomDrawerValueM9240d = bottomDrawerState8.m9240d();
                                    } else {
                                        int i20 = WhenMappings.f13036a[bottomDrawerState8.m9242f().ordinal()];
                                        if (i20 == 1) {
                                            bottomDrawerValueM9240d = BottomDrawerValue.Closed;
                                        } else {
                                            if (i20 != 2 && i20 != 3) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            bottomDrawerValueM9240d = BottomDrawerValue.Open;
                                            if (!draggableAnchorsM9047a.mo9541c(bottomDrawerValueM9240d)) {
                                                bottomDrawerValueM9240d = BottomDrawerValue.Expanded;
                                                if (!draggableAnchorsM9047a.mo9541c(bottomDrawerValueM9240d)) {
                                                    bottomDrawerValueM9240d = BottomDrawerValue.Closed;
                                                }
                                            }
                                        }
                                    }
                                    bottomDrawerState8.m9239c().m9082I(draggableAnchorsM9047a, bottomDrawerValueM9240d);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m9583b(((IntSize) obj).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        Modifier modifierM19773a = OnRemeasuredModifierKt.m19773a(modifierM5478x, (Function1) objMo14909L3);
                        boolean zMo14911N = composer2.mo14911N(bottomDrawerState8);
                        Object objMo14909L4 = composer2.mo14909L();
                        if (zMo14911N || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            objMo14909L4 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$3$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final long m9585b(Density density2) {
                                    return IntOffsetKt.m23610a(0, MathKt.m151831d(bottomDrawerState8.m9244h()));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    return IntOffset.m23595b(m9585b((Density) obj));
                                }
                            };
                            composer2.mo14902E(objMo14909L4);
                        }
                        Modifier modifierM5350a = OffsetKt.m5350a(modifierM19773a, (Function1) objMo14909L4);
                        boolean zMo14935p = composer2.mo14935p(strM10176a) | composer2.mo14911N(bottomDrawerState8) | composer2.mo14911N(coroutineScope5);
                        Object objMo14909L5 = composer2.mo14909L();
                        if (zMo14935p || objMo14909L5 == Composer.INSTANCE.m14946a()) {
                            objMo14909L5 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9586b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21891i0(semanticsPropertyReceiver, strM10176a);
                                    if (bottomDrawerState8.m9243g()) {
                                        final BottomDrawerState bottomDrawerState9 = bottomDrawerState8;
                                        final CoroutineScope coroutineScope6 = coroutineScope5;
                                        SemanticsPropertiesKt.m21900n(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$4$1.1

                                            /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$BottomDrawer$1$1$4$1$1$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes10.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$BottomDrawer$1$1$4$1$1$1", m151441f = "Drawer.kt", m151442l = {727}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f13046l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ BottomDrawerState f13047m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(BottomDrawerState bottomDrawerState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f13047m = bottomDrawerState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f13047m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f13046l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        BottomDrawerState bottomDrawerState = this.f13047m;
                                                        this.f13046l = 1;
                                                        if (bottomDrawerState.m9237a(this) == objF) {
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
                                                if (bottomDrawerState9.m9238b(BottomDrawerValue.Closed)) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope6, null, null, new AnonymousClass1(bottomDrawerState9, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m9586b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L5);
                        }
                        SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM5350a, false, (Function1) objMo14909L5, 1, null), shape8, j116, j117, null, f10, ComposableLambdaKt.m16516e(457750254, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$5
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9587b(Composer composer3, int i20) {
                                if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(457750254, i20, -1, "androidx.compose.material.BottomDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:736)");
                                }
                                Function3 function6 = function5;
                                Modifier.Companion companion3 = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer3, 0);
                                int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, companion3);
                                ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a2 = companion4.m19969a();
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
                                Updater.m15877e(composerM15873a2, measurePolicyM5098a, companion4.m19971c());
                                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion4.m19973e());
                                Function2 function2M19970b2 = companion4.m19970b();
                                if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                }
                                Updater.m15877e(composerM15873a2, modifierM16934e2, companion4.m19972d());
                                function6.invoke(ColumnScopeInstance.f7322a, composer3, 6);
                                composer3.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9587b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 1572864, 16);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m9582b((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 3072, 6);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                f5 = fM9561c;
                z4 = z3;
                j8 = j7;
                shape3 = shapeM9563e;
                bottomDrawerState3 = bottomDrawerStateM9580q;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        int i114 = i5;
                        bottomDrawerStateM9580q = m9580q(BottomDrawerValue.Closed, null, null, composerMo14944y, 6, 6);
                        i11 = i114 & (-897);
                    } else {
                        i11 = i5;
                        bottomDrawerStateM9580q = bottomDrawerState2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                        i11 &= -57345;
                    } else {
                        shapeM9563e = shape2;
                    }
                    if (i8 != 0) {
                        fM9561c = DrawerDefaults.f13011a.m9561c();
                    } else {
                        fM9561c = f4;
                    }
                    if ((i4 & 64) != 0) {
                        jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                        i11 &= -3670017;
                    } else {
                        jM9560b = j3;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i11 >> 18) & 14);
                        i11 &= -29360129;
                    } else {
                        jM9434b = j4;
                    }
                    if ((i4 & 256) != 0) {
                        i11 &= -234881025;
                        j7 = jM9434b;
                        jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                    } else {
                        jM9562d = j5;
                        j7 = jM9434b;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if ((i4 & 4) != 0) {
                        int i115 = i5;
                        bottomDrawerStateM9580q = m9580q(BottomDrawerValue.Closed, null, null, composerMo14944y, 6, 6);
                        i11 = i115 & (-897);
                    } else {
                        i11 = i5;
                        bottomDrawerStateM9580q = bottomDrawerState2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                        i11 &= -57345;
                    } else {
                        shapeM9563e = shape2;
                    }
                    if (i8 != 0) {
                        fM9561c = DrawerDefaults.f13011a.m9561c();
                    } else {
                        fM9561c = f4;
                    }
                    if ((i4 & 64) != 0) {
                        jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                        i11 &= -3670017;
                    } else {
                        jM9560b = j3;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i11 >> 18) & 14);
                        i11 &= -29360129;
                    } else {
                        jM9434b = j4;
                    }
                    if ((i4 & 256) != 0) {
                        i11 &= -234881025;
                        j7 = jM9434b;
                        jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                    } else {
                        jM9562d = j5;
                        j7 = jM9434b;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(625649286, i11, -1, "androidx.compose.material.BottomDrawer (Drawer.kt:633)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller5 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller5);
                    objMo14909L = compositionScopedCoroutineScopeCanceller5;
                }
                final CoroutineScope coroutineScope5 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                final boolean z9 = z3;
                final BottomDrawerState bottomDrawerState8 = bottomDrawerStateM9580q;
                final long j115 = jM9562d;
                final Shape shape8 = shapeM9563e;
                final long j116 = jM9560b;
                final long j117 = j7;
                final float f10 = fM9561c;
                BoxWithConstraintsKt.m5093a(SizeKt.m5460f(modifier2, 0.0f, 1, null), null, false, ComposableLambdaKt.m16516e(1220102512, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9582b(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i116) {
                        int i117;
                        if ((i116 & 6) == 0) {
                            i117 = i116 | (composer2.mo14935p(boxWithConstraintsScope) ? 4 : 2);
                        } else {
                            i117 = i116;
                        }
                        if ((i117 & 19) == 18 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1220102512, i117, -1, "androidx.compose.material.BottomDrawer.<anonymous> (Drawer.kt:636)");
                        }
                        final float fM23517k = Constraints.m23517k(boxWithConstraintsScope.getConstraints());
                        final boolean z10 = Constraints.m23518l(boxWithConstraintsScope.getConstraints()) > Constraints.m23517k(boxWithConstraintsScope.getConstraints());
                        Density density = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM5478x = SizeKt.m5478x(companion, 0.0f, 0.0f, density.mo4394w(Constraints.m23518l(boxWithConstraintsScope.getConstraints())), density.mo4394w(Constraints.m23517k(boxWithConstraintsScope.getConstraints())), 3, null);
                        Modifier modifierM9051e = AnchoredDraggableKt.m9051e(companion.mo2732j0(z9 ? NestedScrollModifierKt.m19235b(companion, bottomDrawerState8.m9241e(), null, 2, null) : companion), bottomDrawerState8.m9239c(), Orientation.Vertical, z9, composer2.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl, null, false, 48, null);
                        Function2 function4 = function2;
                        long j118 = j115;
                        final boolean z11 = z9;
                        final BottomDrawerState bottomDrawerState9 = bottomDrawerState8;
                        final CoroutineScope coroutineScope6 = coroutineScope5;
                        Shape shape9 = shape8;
                        long j119 = j116;
                        long j1110 = j117;
                        float f11 = f10;
                        final Function3 function5 = function3;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM9051e);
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
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                        Function2 function2M19970b = companion2.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        function4.invoke(composer2, 0);
                        boolean zMo14938s = composer2.mo14938s(z11) | composer2.mo14911N(bottomDrawerState9) | composer2.mo14911N(coroutineScope6);
                        Object objMo14909L2 = composer2.mo14909L();
                        if (zMo14938s || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$1$1

                                /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$BottomDrawer$1$1$1$1$1 */
                                /* JADX INFO: loaded from: classes10.dex */
                                @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$BottomDrawer$1$1$1$1$1", m151441f = "Drawer.kt", m151442l = {670}, m151443m = "invokeSuspend")
                                static final class C10501 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                    /* JADX INFO: renamed from: l */
                                    int f13031l;

                                    /* JADX INFO: renamed from: m */
                                    final /* synthetic */ BottomDrawerState f13032m;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    C10501(BottomDrawerState bottomDrawerState, Continuation continuation) {
                                        super(2, continuation);
                                        this.f13032m = bottomDrawerState;
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Continuation create(Object obj, Continuation continuation) {
                                        return new C10501(this.f13032m, continuation);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                        return ((C10501) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        Object objF = IntrinsicsKt.m151432f();
                                        int i3 = this.f13031l;
                                        if (i3 == 0) {
                                            ResultKt.m150695b(obj);
                                            BottomDrawerState bottomDrawerState = this.f13032m;
                                            this.f13031l = 1;
                                            if (bottomDrawerState.m9237a(this) == objF) {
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
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168177invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168177invoke() {
                                    if (z11 && bottomDrawerState9.m9238b(BottomDrawerValue.Closed)) {
                                        BuildersKt__Builders_commonKt.m158294d(coroutineScope6, null, null, new C10501(bottomDrawerState9, null), 3, null);
                                    }
                                }
                            };
                            composer2.mo14902E(objMo14909L2);
                        }
                        DrawerKt.m9565b(j118, (Function0) objMo14909L2, bottomDrawerState9.m9242f() != BottomDrawerValue.Closed, composer2, 0);
                        final String strM10176a = Strings_androidKt.m10176a(Strings.INSTANCE.m10173e(), composer2, 6);
                        boolean zMo14939t = composer2.mo14939t(fM23517k) | composer2.mo14938s(z10) | composer2.mo14911N(bottomDrawerState9);
                        Object objMo14909L3 = composer2.mo14909L();
                        if (zMo14939t || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function1<IntSize, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$2$1

                                /* JADX INFO: loaded from: classes.dex */
                                @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                public /* synthetic */ class WhenMappings {

                                    /* JADX INFO: renamed from: a */
                                    public static final /* synthetic */ int[] f13036a;

                                    static {
                                        int[] iArr = new int[BottomDrawerValue.values().length];
                                        try {
                                            iArr[BottomDrawerValue.Closed.ordinal()] = 1;
                                        } catch (NoSuchFieldError unused) {
                                        }
                                        try {
                                            iArr[BottomDrawerValue.Open.ordinal()] = 2;
                                        } catch (NoSuchFieldError unused2) {
                                        }
                                        try {
                                            iArr[BottomDrawerValue.Expanded.ordinal()] = 3;
                                        } catch (NoSuchFieldError unused3) {
                                        }
                                        f13036a = iArr;
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9583b(long j1111) {
                                    BottomDrawerValue bottomDrawerValueM9240d;
                                    final float fM23636f = IntSize.m23636f(j1111);
                                    final float f12 = fM23517k;
                                    final boolean z12 = z10;
                                    DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomDrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$2$1$newAnchors$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9584b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                            draggableAnchorsConfig.m9545a(BottomDrawerValue.Closed, f12);
                                            float f13 = f12 * 0.5f;
                                            if (fM23636f > f13 || z12) {
                                                draggableAnchorsConfig.m9545a(BottomDrawerValue.Open, f13);
                                            }
                                            float f14 = fM23636f;
                                            if (f14 > 0.0f) {
                                                draggableAnchorsConfig.m9545a(BottomDrawerValue.Expanded, Math.max(0.0f, f12 - f14));
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m9584b((DraggableAnchorsConfig) obj);
                                            return Unit.f175455a;
                                        }
                                    });
                                    if (bottomDrawerState9.m9239c().m9086o().getSize() <= 0 && draggableAnchorsM9047a.mo9541c(bottomDrawerState9.m9240d())) {
                                        bottomDrawerValueM9240d = bottomDrawerState9.m9240d();
                                    } else {
                                        int i20 = WhenMappings.f13036a[bottomDrawerState9.m9242f().ordinal()];
                                        if (i20 == 1) {
                                            bottomDrawerValueM9240d = BottomDrawerValue.Closed;
                                        } else {
                                            if (i20 != 2 && i20 != 3) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            bottomDrawerValueM9240d = BottomDrawerValue.Open;
                                            if (!draggableAnchorsM9047a.mo9541c(bottomDrawerValueM9240d)) {
                                                bottomDrawerValueM9240d = BottomDrawerValue.Expanded;
                                                if (!draggableAnchorsM9047a.mo9541c(bottomDrawerValueM9240d)) {
                                                    bottomDrawerValueM9240d = BottomDrawerValue.Closed;
                                                }
                                            }
                                        }
                                    }
                                    bottomDrawerState9.m9239c().m9082I(draggableAnchorsM9047a, bottomDrawerValueM9240d);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m9583b(((IntSize) obj).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        Modifier modifierM19773a = OnRemeasuredModifierKt.m19773a(modifierM5478x, (Function1) objMo14909L3);
                        boolean zMo14911N = composer2.mo14911N(bottomDrawerState9);
                        Object objMo14909L4 = composer2.mo14909L();
                        if (zMo14911N || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            objMo14909L4 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$3$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final long m9585b(Density density2) {
                                    return IntOffsetKt.m23610a(0, MathKt.m151831d(bottomDrawerState9.m9244h()));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    return IntOffset.m23595b(m9585b((Density) obj));
                                }
                            };
                            composer2.mo14902E(objMo14909L4);
                        }
                        Modifier modifierM5350a = OffsetKt.m5350a(modifierM19773a, (Function1) objMo14909L4);
                        boolean zMo14935p = composer2.mo14935p(strM10176a) | composer2.mo14911N(bottomDrawerState9) | composer2.mo14911N(coroutineScope6);
                        Object objMo14909L5 = composer2.mo14909L();
                        if (zMo14935p || objMo14909L5 == Composer.INSTANCE.m14946a()) {
                            objMo14909L5 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9586b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21891i0(semanticsPropertyReceiver, strM10176a);
                                    if (bottomDrawerState9.m9243g()) {
                                        final BottomDrawerState bottomDrawerState10 = bottomDrawerState9;
                                        final CoroutineScope coroutineScope7 = coroutineScope6;
                                        SemanticsPropertiesKt.m21900n(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$4$1.1

                                            /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$BottomDrawer$1$1$4$1$1$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes10.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$BottomDrawer$1$1$4$1$1$1", m151441f = "Drawer.kt", m151442l = {727}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f13046l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ BottomDrawerState f13047m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(BottomDrawerState bottomDrawerState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f13047m = bottomDrawerState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f13047m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f13046l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        BottomDrawerState bottomDrawerState = this.f13047m;
                                                        this.f13046l = 1;
                                                        if (bottomDrawerState.m9237a(this) == objF) {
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
                                                if (bottomDrawerState10.m9238b(BottomDrawerValue.Closed)) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope7, null, null, new AnonymousClass1(bottomDrawerState10, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m9586b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L5);
                        }
                        SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM5350a, false, (Function1) objMo14909L5, 1, null), shape9, j119, j1110, null, f11, ComposableLambdaKt.m16516e(457750254, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$5
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9587b(Composer composer3, int i20) {
                                if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(457750254, i20, -1, "androidx.compose.material.BottomDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:736)");
                                }
                                Function3 function6 = function5;
                                Modifier.Companion companion3 = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer3, 0);
                                int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, companion3);
                                ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a2 = companion4.m19969a();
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
                                Updater.m15877e(composerM15873a2, measurePolicyM5098a, companion4.m19971c());
                                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion4.m19973e());
                                Function2 function2M19970b2 = companion4.m19970b();
                                if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                }
                                Updater.m15877e(composerM15873a2, modifierM16934e2, companion4.m19972d());
                                function6.invoke(ColumnScopeInstance.f7322a, composer3, 6);
                                composer3.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9587b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 1572864, 16);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m9582b((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 3072, 6);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                f5 = fM9561c;
                z4 = z3;
                j8 = j7;
                shape3 = shapeM9563e;
                bottomDrawerState3 = bottomDrawerStateM9580q;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final long j118 = jM9560b;
                final long j119 = jM9562d;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9588b(Composer composer2, int i116) {
                        DrawerKt.m9564a(function3, modifier3, bottomDrawerState3, z4, shape3, f5, j118, j8, j119, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9588b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= DriveFile.MODE_READ_WRITE;
        if ((i5 & 306783379) == 306783378) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    int i116 = i5;
                    bottomDrawerStateM9580q = m9580q(BottomDrawerValue.Closed, null, null, composerMo14944y, 6, 6);
                    i11 = i116 & (-897);
                } else {
                    i11 = i5;
                    bottomDrawerStateM9580q = bottomDrawerState2;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 16) != 0) {
                    shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                    i11 &= -57345;
                } else {
                    shapeM9563e = shape2;
                }
                if (i8 != 0) {
                    fM9561c = DrawerDefaults.f13011a.m9561c();
                } else {
                    fM9561c = f4;
                }
                if ((i4 & 64) != 0) {
                    jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                    i11 &= -3670017;
                } else {
                    jM9560b = j3;
                }
                if ((i4 & 128) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i11 >> 18) & 14);
                    i11 &= -29360129;
                } else {
                    jM9434b = j4;
                }
                if ((i4 & 256) != 0) {
                    i11 &= -234881025;
                    j7 = jM9434b;
                    jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                } else {
                    jM9562d = j5;
                    j7 = jM9434b;
                }
            } else {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    int i117 = i5;
                    bottomDrawerStateM9580q = m9580q(BottomDrawerValue.Closed, null, null, composerMo14944y, 6, 6);
                    i11 = i117 & (-897);
                } else {
                    i11 = i5;
                    bottomDrawerStateM9580q = bottomDrawerState2;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 16) != 0) {
                    shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                    i11 &= -57345;
                } else {
                    shapeM9563e = shape2;
                }
                if (i8 != 0) {
                    fM9561c = DrawerDefaults.f13011a.m9561c();
                } else {
                    fM9561c = f4;
                }
                if ((i4 & 64) != 0) {
                    jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                    i11 &= -3670017;
                } else {
                    jM9560b = j3;
                }
                if ((i4 & 128) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i11 >> 18) & 14);
                    i11 &= -29360129;
                } else {
                    jM9434b = j4;
                }
                if ((i4 & 256) != 0) {
                    i11 &= -234881025;
                    j7 = jM9434b;
                    jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                } else {
                    jM9562d = j5;
                    j7 = jM9434b;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(625649286, i11, -1, "androidx.compose.material.BottomDrawer (Drawer.kt:633)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller6 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller6);
                objMo14909L = compositionScopedCoroutineScopeCanceller6;
            }
            final CoroutineScope coroutineScope6 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
            final boolean z10 = z3;
            final BottomDrawerState bottomDrawerState9 = bottomDrawerStateM9580q;
            final long j1110 = jM9562d;
            final Shape shape9 = shapeM9563e;
            final long j1111 = jM9560b;
            final long j1112 = j7;
            final float f11 = fM9561c;
            BoxWithConstraintsKt.m5093a(SizeKt.m5460f(modifier2, 0.0f, 1, null), null, false, ComposableLambdaKt.m16516e(1220102512, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX INFO: renamed from: b */
                public final void m9582b(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i118) {
                    int i119;
                    if ((i118 & 6) == 0) {
                        i119 = i118 | (composer2.mo14935p(boxWithConstraintsScope) ? 4 : 2);
                    } else {
                        i119 = i118;
                    }
                    if ((i119 & 19) == 18 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1220102512, i119, -1, "androidx.compose.material.BottomDrawer.<anonymous> (Drawer.kt:636)");
                    }
                    final float fM23517k = Constraints.m23517k(boxWithConstraintsScope.getConstraints());
                    final boolean z11 = Constraints.m23518l(boxWithConstraintsScope.getConstraints()) > Constraints.m23517k(boxWithConstraintsScope.getConstraints());
                    Density density = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                    Modifier.Companion companion = Modifier.INSTANCE;
                    Modifier modifierM5478x = SizeKt.m5478x(companion, 0.0f, 0.0f, density.mo4394w(Constraints.m23518l(boxWithConstraintsScope.getConstraints())), density.mo4394w(Constraints.m23517k(boxWithConstraintsScope.getConstraints())), 3, null);
                    Modifier modifierM9051e = AnchoredDraggableKt.m9051e(companion.mo2732j0(z10 ? NestedScrollModifierKt.m19235b(companion, bottomDrawerState9.m9241e(), null, 2, null) : companion), bottomDrawerState9.m9239c(), Orientation.Vertical, z10, composer2.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl, null, false, 48, null);
                    Function2 function4 = function2;
                    long j1113 = j1110;
                    final boolean z12 = z10;
                    final BottomDrawerState bottomDrawerState10 = bottomDrawerState9;
                    final CoroutineScope coroutineScope7 = coroutineScope6;
                    Shape shape10 = shape9;
                    long j1114 = j1111;
                    long j1115 = j1112;
                    float f12 = f11;
                    final Function3 function5 = function3;
                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM9051e);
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
                    Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                    Function2 function2M19970b = companion2.m19970b();
                    if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                    function4.invoke(composer2, 0);
                    boolean zMo14938s = composer2.mo14938s(z12) | composer2.mo14911N(bottomDrawerState10) | composer2.mo14911N(coroutineScope7);
                    Object objMo14909L2 = composer2.mo14909L();
                    if (zMo14938s || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$1$1

                            /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$BottomDrawer$1$1$1$1$1 */
                            /* JADX INFO: loaded from: classes10.dex */
                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                            @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$BottomDrawer$1$1$1$1$1", m151441f = "Drawer.kt", m151442l = {670}, m151443m = "invokeSuspend")
                            static final class C10501 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                /* JADX INFO: renamed from: l */
                                int f13031l;

                                /* JADX INFO: renamed from: m */
                                final /* synthetic */ BottomDrawerState f13032m;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                C10501(BottomDrawerState bottomDrawerState, Continuation continuation) {
                                    super(2, continuation);
                                    this.f13032m = bottomDrawerState;
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Continuation create(Object obj, Continuation continuation) {
                                    return new C10501(this.f13032m, continuation);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                    return ((C10501) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    Object objF = IntrinsicsKt.m151432f();
                                    int i3 = this.f13031l;
                                    if (i3 == 0) {
                                        ResultKt.m150695b(obj);
                                        BottomDrawerState bottomDrawerState = this.f13032m;
                                        this.f13031l = 1;
                                        if (bottomDrawerState.m9237a(this) == objF) {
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
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168177invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168177invoke() {
                                if (z12 && bottomDrawerState10.m9238b(BottomDrawerValue.Closed)) {
                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope7, null, null, new C10501(bottomDrawerState10, null), 3, null);
                                }
                            }
                        };
                        composer2.mo14902E(objMo14909L2);
                    }
                    DrawerKt.m9565b(j1113, (Function0) objMo14909L2, bottomDrawerState10.m9242f() != BottomDrawerValue.Closed, composer2, 0);
                    final String strM10176a = Strings_androidKt.m10176a(Strings.INSTANCE.m10173e(), composer2, 6);
                    boolean zMo14939t = composer2.mo14939t(fM23517k) | composer2.mo14938s(z11) | composer2.mo14911N(bottomDrawerState10);
                    Object objMo14909L3 = composer2.mo14909L();
                    if (zMo14939t || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                        objMo14909L3 = new Function1<IntSize, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$2$1

                            /* JADX INFO: loaded from: classes.dex */
                            @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                            public /* synthetic */ class WhenMappings {

                                /* JADX INFO: renamed from: a */
                                public static final /* synthetic */ int[] f13036a;

                                static {
                                    int[] iArr = new int[BottomDrawerValue.values().length];
                                    try {
                                        iArr[BottomDrawerValue.Closed.ordinal()] = 1;
                                    } catch (NoSuchFieldError unused) {
                                    }
                                    try {
                                        iArr[BottomDrawerValue.Open.ordinal()] = 2;
                                    } catch (NoSuchFieldError unused2) {
                                    }
                                    try {
                                        iArr[BottomDrawerValue.Expanded.ordinal()] = 3;
                                    } catch (NoSuchFieldError unused3) {
                                    }
                                    f13036a = iArr;
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9583b(long j1116) {
                                BottomDrawerValue bottomDrawerValueM9240d;
                                final float fM23636f = IntSize.m23636f(j1116);
                                final float f13 = fM23517k;
                                final boolean z13 = z11;
                                DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomDrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$2$1$newAnchors$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9584b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                        draggableAnchorsConfig.m9545a(BottomDrawerValue.Closed, f13);
                                        float f14 = f13 * 0.5f;
                                        if (fM23636f > f14 || z13) {
                                            draggableAnchorsConfig.m9545a(BottomDrawerValue.Open, f14);
                                        }
                                        float f15 = fM23636f;
                                        if (f15 > 0.0f) {
                                            draggableAnchorsConfig.m9545a(BottomDrawerValue.Expanded, Math.max(0.0f, f13 - f15));
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m9584b((DraggableAnchorsConfig) obj);
                                        return Unit.f175455a;
                                    }
                                });
                                if (bottomDrawerState10.m9239c().m9086o().getSize() <= 0 && draggableAnchorsM9047a.mo9541c(bottomDrawerState10.m9240d())) {
                                    bottomDrawerValueM9240d = bottomDrawerState10.m9240d();
                                } else {
                                    int i20 = WhenMappings.f13036a[bottomDrawerState10.m9242f().ordinal()];
                                    if (i20 == 1) {
                                        bottomDrawerValueM9240d = BottomDrawerValue.Closed;
                                    } else {
                                        if (i20 != 2 && i20 != 3) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        bottomDrawerValueM9240d = BottomDrawerValue.Open;
                                        if (!draggableAnchorsM9047a.mo9541c(bottomDrawerValueM9240d)) {
                                            bottomDrawerValueM9240d = BottomDrawerValue.Expanded;
                                            if (!draggableAnchorsM9047a.mo9541c(bottomDrawerValueM9240d)) {
                                                bottomDrawerValueM9240d = BottomDrawerValue.Closed;
                                            }
                                        }
                                    }
                                }
                                bottomDrawerState10.m9239c().m9082I(draggableAnchorsM9047a, bottomDrawerValueM9240d);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9583b(((IntSize) obj).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L3);
                    }
                    Modifier modifierM19773a = OnRemeasuredModifierKt.m19773a(modifierM5478x, (Function1) objMo14909L3);
                    boolean zMo14911N = composer2.mo14911N(bottomDrawerState10);
                    Object objMo14909L4 = composer2.mo14909L();
                    if (zMo14911N || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                        objMo14909L4 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$3$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final long m9585b(Density density2) {
                                return IntOffsetKt.m23610a(0, MathKt.m151831d(bottomDrawerState10.m9244h()));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return IntOffset.m23595b(m9585b((Density) obj));
                            }
                        };
                        composer2.mo14902E(objMo14909L4);
                    }
                    Modifier modifierM5350a = OffsetKt.m5350a(modifierM19773a, (Function1) objMo14909L4);
                    boolean zMo14935p = composer2.mo14935p(strM10176a) | composer2.mo14911N(bottomDrawerState10) | composer2.mo14911N(coroutineScope7);
                    Object objMo14909L5 = composer2.mo14909L();
                    if (zMo14935p || objMo14909L5 == Composer.INSTANCE.m14946a()) {
                        objMo14909L5 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9586b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21891i0(semanticsPropertyReceiver, strM10176a);
                                if (bottomDrawerState10.m9243g()) {
                                    final BottomDrawerState bottomDrawerState11 = bottomDrawerState10;
                                    final CoroutineScope coroutineScope8 = coroutineScope7;
                                    SemanticsPropertiesKt.m21900n(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$4$1.1

                                        /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$BottomDrawer$1$1$4$1$1$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes10.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$BottomDrawer$1$1$4$1$1$1", m151441f = "Drawer.kt", m151442l = {727}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f13046l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ BottomDrawerState f13047m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(BottomDrawerState bottomDrawerState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f13047m = bottomDrawerState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f13047m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f13046l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    BottomDrawerState bottomDrawerState = this.f13047m;
                                                    this.f13046l = 1;
                                                    if (bottomDrawerState.m9237a(this) == objF) {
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
                                            if (bottomDrawerState11.m9238b(BottomDrawerValue.Closed)) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope8, null, null, new AnonymousClass1(bottomDrawerState11, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9586b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L5);
                    }
                    SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM5350a, false, (Function1) objMo14909L5, 1, null), shape10, j1114, j1115, null, f12, ComposableLambdaKt.m16516e(457750254, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$5
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9587b(Composer composer3, int i20) {
                            if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(457750254, i20, -1, "androidx.compose.material.BottomDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:736)");
                            }
                            Function3 function6 = function5;
                            Modifier.Companion companion3 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer3, 0);
                            int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                            CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, companion3);
                            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a2 = companion4.m19969a();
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
                            Updater.m15877e(composerM15873a2, measurePolicyM5098a, companion4.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion4.m19973e());
                            Function2 function2M19970b2 = companion4.m19970b();
                            if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e2, companion4.m19972d());
                            function6.invoke(ColumnScopeInstance.f7322a, composer3, 6);
                            composer3.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9587b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, 1572864, 16);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    m9582b((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, 3072, 6);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier2;
            f5 = fM9561c;
            z4 = z3;
            j8 = j7;
            shape3 = shapeM9563e;
            bottomDrawerState3 = bottomDrawerStateM9580q;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    int i118 = i5;
                    bottomDrawerStateM9580q = m9580q(BottomDrawerValue.Closed, null, null, composerMo14944y, 6, 6);
                    i11 = i118 & (-897);
                } else {
                    i11 = i5;
                    bottomDrawerStateM9580q = bottomDrawerState2;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 16) != 0) {
                    shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                    i11 &= -57345;
                } else {
                    shapeM9563e = shape2;
                }
                if (i8 != 0) {
                    fM9561c = DrawerDefaults.f13011a.m9561c();
                } else {
                    fM9561c = f4;
                }
                if ((i4 & 64) != 0) {
                    jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                    i11 &= -3670017;
                } else {
                    jM9560b = j3;
                }
                if ((i4 & 128) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i11 >> 18) & 14);
                    i11 &= -29360129;
                } else {
                    jM9434b = j4;
                }
                if ((i4 & 256) != 0) {
                    i11 &= -234881025;
                    j7 = jM9434b;
                    jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                } else {
                    jM9562d = j5;
                    j7 = jM9434b;
                }
            } else {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if ((i4 & 4) != 0) {
                    int i119 = i5;
                    bottomDrawerStateM9580q = m9580q(BottomDrawerValue.Closed, null, null, composerMo14944y, 6, 6);
                    i11 = i119 & (-897);
                } else {
                    i11 = i5;
                    bottomDrawerStateM9580q = bottomDrawerState2;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 16) != 0) {
                    shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                    i11 &= -57345;
                } else {
                    shapeM9563e = shape2;
                }
                if (i8 != 0) {
                    fM9561c = DrawerDefaults.f13011a.m9561c();
                } else {
                    fM9561c = f4;
                }
                if ((i4 & 64) != 0) {
                    jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                    i11 &= -3670017;
                } else {
                    jM9560b = j3;
                }
                if ((i4 & 128) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i11 >> 18) & 14);
                    i11 &= -29360129;
                } else {
                    jM9434b = j4;
                }
                if ((i4 & 256) != 0) {
                    i11 &= -234881025;
                    j7 = jM9434b;
                    jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                } else {
                    jM9562d = j5;
                    j7 = jM9434b;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(625649286, i11, -1, "androidx.compose.material.BottomDrawer (Drawer.kt:633)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller7 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller7);
                objMo14909L = compositionScopedCoroutineScopeCanceller7;
            }
            final CoroutineScope coroutineScope7 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
            final boolean z11 = z3;
            final BottomDrawerState bottomDrawerState10 = bottomDrawerStateM9580q;
            final long j1113 = jM9562d;
            final Shape shape10 = shapeM9563e;
            final long j1114 = jM9560b;
            final long j1115 = j7;
            final float f12 = fM9561c;
            BoxWithConstraintsKt.m5093a(SizeKt.m5460f(modifier2, 0.0f, 1, null), null, false, ComposableLambdaKt.m16516e(1220102512, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX INFO: renamed from: b */
                public final void m9582b(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i1110) {
                    int i1111;
                    if ((i1110 & 6) == 0) {
                        i1111 = i1110 | (composer2.mo14935p(boxWithConstraintsScope) ? 4 : 2);
                    } else {
                        i1111 = i1110;
                    }
                    if ((i1111 & 19) == 18 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1220102512, i1111, -1, "androidx.compose.material.BottomDrawer.<anonymous> (Drawer.kt:636)");
                    }
                    final float fM23517k = Constraints.m23517k(boxWithConstraintsScope.getConstraints());
                    final boolean z12 = Constraints.m23518l(boxWithConstraintsScope.getConstraints()) > Constraints.m23517k(boxWithConstraintsScope.getConstraints());
                    Density density = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                    Modifier.Companion companion = Modifier.INSTANCE;
                    Modifier modifierM5478x = SizeKt.m5478x(companion, 0.0f, 0.0f, density.mo4394w(Constraints.m23518l(boxWithConstraintsScope.getConstraints())), density.mo4394w(Constraints.m23517k(boxWithConstraintsScope.getConstraints())), 3, null);
                    Modifier modifierM9051e = AnchoredDraggableKt.m9051e(companion.mo2732j0(z11 ? NestedScrollModifierKt.m19235b(companion, bottomDrawerState10.m9241e(), null, 2, null) : companion), bottomDrawerState10.m9239c(), Orientation.Vertical, z11, composer2.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl, null, false, 48, null);
                    Function2 function4 = function2;
                    long j1116 = j1113;
                    final boolean z13 = z11;
                    final BottomDrawerState bottomDrawerState11 = bottomDrawerState10;
                    final CoroutineScope coroutineScope8 = coroutineScope7;
                    Shape shape11 = shape10;
                    long j1117 = j1114;
                    long j1118 = j1115;
                    float f13 = f12;
                    final Function3 function5 = function3;
                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM9051e);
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
                    Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                    Function2 function2M19970b = companion2.m19970b();
                    if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                    function4.invoke(composer2, 0);
                    boolean zMo14938s = composer2.mo14938s(z13) | composer2.mo14911N(bottomDrawerState11) | composer2.mo14911N(coroutineScope8);
                    Object objMo14909L2 = composer2.mo14909L();
                    if (zMo14938s || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$1$1

                            /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$BottomDrawer$1$1$1$1$1 */
                            /* JADX INFO: loaded from: classes10.dex */
                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                            @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$BottomDrawer$1$1$1$1$1", m151441f = "Drawer.kt", m151442l = {670}, m151443m = "invokeSuspend")
                            static final class C10501 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                /* JADX INFO: renamed from: l */
                                int f13031l;

                                /* JADX INFO: renamed from: m */
                                final /* synthetic */ BottomDrawerState f13032m;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                C10501(BottomDrawerState bottomDrawerState, Continuation continuation) {
                                    super(2, continuation);
                                    this.f13032m = bottomDrawerState;
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Continuation create(Object obj, Continuation continuation) {
                                    return new C10501(this.f13032m, continuation);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                    return ((C10501) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    Object objF = IntrinsicsKt.m151432f();
                                    int i3 = this.f13031l;
                                    if (i3 == 0) {
                                        ResultKt.m150695b(obj);
                                        BottomDrawerState bottomDrawerState = this.f13032m;
                                        this.f13031l = 1;
                                        if (bottomDrawerState.m9237a(this) == objF) {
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
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168177invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168177invoke() {
                                if (z13 && bottomDrawerState11.m9238b(BottomDrawerValue.Closed)) {
                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope8, null, null, new C10501(bottomDrawerState11, null), 3, null);
                                }
                            }
                        };
                        composer2.mo14902E(objMo14909L2);
                    }
                    DrawerKt.m9565b(j1116, (Function0) objMo14909L2, bottomDrawerState11.m9242f() != BottomDrawerValue.Closed, composer2, 0);
                    final String strM10176a = Strings_androidKt.m10176a(Strings.INSTANCE.m10173e(), composer2, 6);
                    boolean zMo14939t = composer2.mo14939t(fM23517k) | composer2.mo14938s(z12) | composer2.mo14911N(bottomDrawerState11);
                    Object objMo14909L3 = composer2.mo14909L();
                    if (zMo14939t || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                        objMo14909L3 = new Function1<IntSize, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$2$1

                            /* JADX INFO: loaded from: classes.dex */
                            @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                            public /* synthetic */ class WhenMappings {

                                /* JADX INFO: renamed from: a */
                                public static final /* synthetic */ int[] f13036a;

                                static {
                                    int[] iArr = new int[BottomDrawerValue.values().length];
                                    try {
                                        iArr[BottomDrawerValue.Closed.ordinal()] = 1;
                                    } catch (NoSuchFieldError unused) {
                                    }
                                    try {
                                        iArr[BottomDrawerValue.Open.ordinal()] = 2;
                                    } catch (NoSuchFieldError unused2) {
                                    }
                                    try {
                                        iArr[BottomDrawerValue.Expanded.ordinal()] = 3;
                                    } catch (NoSuchFieldError unused3) {
                                    }
                                    f13036a = iArr;
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9583b(long j1119) {
                                BottomDrawerValue bottomDrawerValueM9240d;
                                final float fM23636f = IntSize.m23636f(j1119);
                                final float f14 = fM23517k;
                                final boolean z14 = z12;
                                DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomDrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$2$1$newAnchors$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9584b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                        draggableAnchorsConfig.m9545a(BottomDrawerValue.Closed, f14);
                                        float f15 = f14 * 0.5f;
                                        if (fM23636f > f15 || z14) {
                                            draggableAnchorsConfig.m9545a(BottomDrawerValue.Open, f15);
                                        }
                                        float f16 = fM23636f;
                                        if (f16 > 0.0f) {
                                            draggableAnchorsConfig.m9545a(BottomDrawerValue.Expanded, Math.max(0.0f, f14 - f16));
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m9584b((DraggableAnchorsConfig) obj);
                                        return Unit.f175455a;
                                    }
                                });
                                if (bottomDrawerState11.m9239c().m9086o().getSize() <= 0 && draggableAnchorsM9047a.mo9541c(bottomDrawerState11.m9240d())) {
                                    bottomDrawerValueM9240d = bottomDrawerState11.m9240d();
                                } else {
                                    int i20 = WhenMappings.f13036a[bottomDrawerState11.m9242f().ordinal()];
                                    if (i20 == 1) {
                                        bottomDrawerValueM9240d = BottomDrawerValue.Closed;
                                    } else {
                                        if (i20 != 2 && i20 != 3) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        bottomDrawerValueM9240d = BottomDrawerValue.Open;
                                        if (!draggableAnchorsM9047a.mo9541c(bottomDrawerValueM9240d)) {
                                            bottomDrawerValueM9240d = BottomDrawerValue.Expanded;
                                            if (!draggableAnchorsM9047a.mo9541c(bottomDrawerValueM9240d)) {
                                                bottomDrawerValueM9240d = BottomDrawerValue.Closed;
                                            }
                                        }
                                    }
                                }
                                bottomDrawerState11.m9239c().m9082I(draggableAnchorsM9047a, bottomDrawerValueM9240d);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9583b(((IntSize) obj).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L3);
                    }
                    Modifier modifierM19773a = OnRemeasuredModifierKt.m19773a(modifierM5478x, (Function1) objMo14909L3);
                    boolean zMo14911N = composer2.mo14911N(bottomDrawerState11);
                    Object objMo14909L4 = composer2.mo14909L();
                    if (zMo14911N || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                        objMo14909L4 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$3$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final long m9585b(Density density2) {
                                return IntOffsetKt.m23610a(0, MathKt.m151831d(bottomDrawerState11.m9244h()));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return IntOffset.m23595b(m9585b((Density) obj));
                            }
                        };
                        composer2.mo14902E(objMo14909L4);
                    }
                    Modifier modifierM5350a = OffsetKt.m5350a(modifierM19773a, (Function1) objMo14909L4);
                    boolean zMo14935p = composer2.mo14935p(strM10176a) | composer2.mo14911N(bottomDrawerState11) | composer2.mo14911N(coroutineScope8);
                    Object objMo14909L5 = composer2.mo14909L();
                    if (zMo14935p || objMo14909L5 == Composer.INSTANCE.m14946a()) {
                        objMo14909L5 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9586b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21891i0(semanticsPropertyReceiver, strM10176a);
                                if (bottomDrawerState11.m9243g()) {
                                    final BottomDrawerState bottomDrawerState12 = bottomDrawerState11;
                                    final CoroutineScope coroutineScope9 = coroutineScope8;
                                    SemanticsPropertiesKt.m21900n(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$4$1.1

                                        /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$BottomDrawer$1$1$4$1$1$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes10.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$BottomDrawer$1$1$4$1$1$1", m151441f = "Drawer.kt", m151442l = {727}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f13046l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ BottomDrawerState f13047m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(BottomDrawerState bottomDrawerState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f13047m = bottomDrawerState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f13047m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f13046l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    BottomDrawerState bottomDrawerState = this.f13047m;
                                                    this.f13046l = 1;
                                                    if (bottomDrawerState.m9237a(this) == objF) {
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
                                            if (bottomDrawerState12.m9238b(BottomDrawerValue.Closed)) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope9, null, null, new AnonymousClass1(bottomDrawerState12, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9586b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L5);
                    }
                    SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM5350a, false, (Function1) objMo14909L5, 1, null), shape11, j1117, j1118, null, f13, ComposableLambdaKt.m16516e(457750254, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$1$1$5
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9587b(Composer composer3, int i20) {
                            if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(457750254, i20, -1, "androidx.compose.material.BottomDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:736)");
                            }
                            Function3 function6 = function5;
                            Modifier.Companion companion3 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer3, 0);
                            int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                            CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, companion3);
                            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a2 = companion4.m19969a();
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
                            Updater.m15877e(composerM15873a2, measurePolicyM5098a, companion4.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion4.m19973e());
                            Function2 function2M19970b2 = companion4.m19970b();
                            if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e2, companion4.m19972d());
                            function6.invoke(ColumnScopeInstance.f7322a, composer3, 6);
                            composer3.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9587b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, 1572864, 16);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    m9582b((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, 3072, 6);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier2;
            f5 = fM9561c;
            z4 = z3;
            j8 = j7;
            shape3 = shapeM9563e;
            bottomDrawerState3 = bottomDrawerStateM9580q;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final long j1116 = jM9560b;
            final long j1117 = jM9562d;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawer$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9588b(Composer composer2, int i1110) {
                    DrawerKt.m9564a(function3, modifier3, bottomDrawerState3, z4, shape3, f5, j1116, j8, j1117, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9588b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m9565b(final long j3, final Function0 function0, final boolean z2, Composer composer, final int i3) {
        int i4;
        Modifier modifierM21747c;
        Composer composerMo14944y = composer.mo14944y(-513067266);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14941v(j3) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14911N(function0) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14938s(z2) ? 256 : 128;
        }
        int i5 = i4;
        if ((i5 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-513067266, i5, -1, "androidx.compose.material.BottomDrawerScrim (Drawer.kt:793)");
            }
            if (j3 != 16) {
                composerMo14944y.mo14936q(1552753222);
                final State stateM3212d = AnimateAsStateKt.m3212d(z2 ? 1.0f : 0.0f, new TweenSpec(0, 0, null, 7, null), 0.0f, null, null, composerMo14944y, 48, 28);
                final String strM10176a = Strings_androidKt.m10176a(Strings.INSTANCE.m10169a(), composerMo14944y, 6);
                if (z2) {
                    composerMo14944y.mo14936q(1552981692);
                    Modifier.Companion companion = Modifier.INSTANCE;
                    int i6 = i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                    boolean z3 = i6 == 32;
                    Object objMo14909L = composerMo14944y.mo14909L();
                    if (z3 || objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = new DrawerKt$BottomDrawerScrim$dismissModifier$1$1(function0, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Modifier modifierM19501d = SuspendingPointerInputFilterKt.m19501d(companion, function0, (Function2) objMo14909L);
                    boolean zMo14935p = composerMo14944y.mo14935p(strM10176a) | (i6 == 32);
                    Object objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        objMo14909L2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawerScrim$dismissModifier$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9593b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM10176a);
                                final Function0 function1 = function0;
                                SemanticsPropertiesKt.m21924z(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$BottomDrawerScrim$dismissModifier$2$1.1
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
                                m9593b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    modifierM21747c = SemanticsModifierKt.m21747c(modifierM19501d, true, (Function1) objMo14909L2);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(1553298078);
                    composerMo14944y.mo14933n();
                    modifierM21747c = Modifier.INSTANCE;
                }
                Modifier modifierMo2732j0 = SizeKt.m5460f(Modifier.INSTANCE, 0.0f, 1, null).mo2732j0(modifierM21747c);
                boolean zMo14935p2 = composerMo14944y.mo14935p(stateM3212d) | ((i5 & 14) == 4);
                Object objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                    objMo14909L3 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawerScrim$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9589b(DrawScope drawScope) {
                            DrawScope.CC.m18473o(drawScope, j3, 0L, 0L, DrawerKt.m9566c(stateM3212d), null, null, 0, 118, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9589b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                CanvasKt.m3938b(modifierMo2732j0, (Function1) objMo14909L3, composerMo14944y, 0);
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(1553514334);
                composerMo14944y.mo14933n();
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$BottomDrawerScrim$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9590b(Composer composer2, int i7) {
                    DrawerKt.m9565b(j3, function0, z2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9590b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final float m9566c(State state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final NestedScrollConnection m9567d(AnchoredDraggableState anchoredDraggableState) {
        return new C1054xfccf8785(anchoredDraggableState);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x010d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0111  */
    /* JADX WARN: Code duplicated, block: B:104:0x0117  */
    /* JADX WARN: Code duplicated, block: B:106:0x011d  */
    /* JADX WARN: Code duplicated, block: B:107:0x0120  */
    /* JADX WARN: Code duplicated, block: B:111:0x012c  */
    /* JADX WARN: Code duplicated, block: B:115:0x0143  */
    /* JADX WARN: Code duplicated, block: B:117:0x0156  */
    /* JADX WARN: Code duplicated, block: B:136:0x018a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x018c  */
    /* JADX WARN: Code duplicated, block: B:138:0x018f  */
    /* JADX WARN: Code duplicated, block: B:141:0x0195  */
    /* JADX WARN: Code duplicated, block: B:142:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:144:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:147:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:148:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:150:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:151:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:154:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:155:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:158:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:159:0x01db  */
    /* JADX WARN: Code duplicated, block: B:162:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:163:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:166:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:169:0x0211  */
    /* JADX WARN: Code duplicated, block: B:172:0x026f  */
    /* JADX WARN: Code duplicated, block: B:176:0x0282  */
    /* JADX WARN: Code duplicated, block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0095  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:66:0x00af  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:83:0x00de  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:88:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:93:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:96:0x0101  */
    /* JADX WARN: Code duplicated, block: B:98:0x0105  */
    /* JADX INFO: renamed from: e */
    public static final void m9568e(final Function3 function3, Modifier modifier, DrawerState drawerState, boolean z2, Shape shape, float f3, long j3, long j4, long j5, final Function2 function2, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        DrawerState drawerState2;
        int i6;
        boolean z3;
        int i7;
        Shape shape2;
        int i8;
        float f4;
        int i9;
        int i10;
        int i11;
        Modifier modifier3;
        DrawerState drawerStateM9581r;
        Shape shapeM9563e;
        float fM9561c;
        long jM9560b;
        long jM9434b;
        long jM9562d;
        int i12;
        long j6;
        Object objMo14909L;
        final DrawerState drawerState3;
        final float f5;
        final boolean z4;
        final long j7;
        final long j8;
        final long j9;
        final Shape shape3;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i13;
        int i14;
        int i15;
        int i16;
        Composer composerMo14944y = composer.mo14944y(1305806945);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(function3) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i17 = i4 & 2;
        if (i17 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                if ((i4 & 4) == 0) {
                    drawerState2 = drawerState;
                    int i18 = composerMo14944y.mo14935p(drawerState2) ? 256 : 128;
                    i5 |= i18;
                } else {
                    drawerState2 = drawerState;
                }
                i5 |= i18;
            } else {
                drawerState2 = drawerState;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                if ((i3 & 24576) == 0) {
                    if ((i4 & 16) == 0) {
                        shape2 = shape;
                        if (composerMo14944y.mo14935p(shape2)) {
                            i16 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i5 |= i16;
                    } else {
                        shape2 = shape;
                    }
                    i16 = Segment.SIZE;
                    i5 |= i16;
                } else {
                    shape2 = shape;
                }
                i8 = i4 & 32;
                if (i8 != 0) {
                    if ((196608 & i3) == 0) {
                        f4 = f3;
                        if (composerMo14944y.mo14939t(f4)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i5 |= i9;
                    }
                    if ((1572864 & i3) == 0) {
                        if ((i4 & 64) == 0) {
                            i15 = i5;
                            int i19 = composerMo14944y.mo14941v(j3) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
                            i10 = i15 | i19;
                        } else {
                            i15 = i5;
                        }
                        i10 = i15 | i19;
                    } else {
                        i10 = i5;
                    }
                    if ((i3 & 12582912) != 0) {
                        if ((i4 & 128) == 0 || !composerMo14944y.mo14941v(j4)) {
                            i14 = 4194304;
                        } else {
                            i14 = 8388608;
                        }
                        i10 |= i14;
                    }
                    if ((100663296 & i3) != 0) {
                        if ((i4 & 256) == 0 || !composerMo14944y.mo14941v(j5)) {
                            i13 = 33554432;
                        } else {
                            i13 = 67108864;
                        }
                        i10 |= i13;
                    }
                    if ((i4 & 512) != 0) {
                        i10 |= DriveFile.MODE_READ_WRITE;
                    } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14911N(function2)) {
                            i11 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i11 = DriveFile.MODE_READ_ONLY;
                        }
                        i10 |= i11;
                    }
                    if ((306783379 & i10) == 306783378 || !composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i17 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if ((i4 & 4) != 0) {
                                drawerStateM9581r = m9581r(DrawerValue.Closed, null, composerMo14944y, 6, 2);
                                i10 &= -897;
                            } else {
                                drawerStateM9581r = drawerState2;
                            }
                            if (i6 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 16) != 0) {
                                shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                                i10 &= -57345;
                            } else {
                                shapeM9563e = shape2;
                            }
                            if (i8 != 0) {
                                fM9561c = DrawerDefaults.f13011a.m9561c();
                            } else {
                                fM9561c = f4;
                            }
                            if ((i4 & 64) != 0) {
                                jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                                i10 &= -3670017;
                            } else {
                                jM9560b = j3;
                            }
                            if ((i4 & 128) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i10 >> 18) & 14);
                                i10 &= -29360129;
                            } else {
                                jM9434b = j4;
                            }
                            if ((i4 & 256) != 0) {
                                i12 = i10 & (-234881025);
                                j6 = jM9434b;
                                jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                            } else {
                                jM9562d = j5;
                                i12 = i10;
                                j6 = jM9434b;
                            }
                        } else {
                            composerMo14944y.mo14930k();
                            if ((i4 & 4) != 0) {
                                i10 &= -897;
                            }
                            if ((i4 & 16) != 0) {
                                i10 &= -57345;
                            }
                            if ((i4 & 64) != 0) {
                                i10 &= -3670017;
                            }
                            if ((i4 & 128) != 0) {
                                i10 &= -29360129;
                            }
                            if ((i4 & 256) != 0) {
                                i10 &= -234881025;
                            }
                            jM9562d = j5;
                            modifier3 = modifier2;
                            drawerStateM9581r = drawerState2;
                            shapeM9563e = shape2;
                            fM9561c = f4;
                            i12 = i10;
                            jM9560b = j3;
                            j6 = j4;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1305806945, i12, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                            composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller);
                            objMo14909L = compositionScopedCoroutineScopeCanceller;
                        }
                        final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                        final DrawerState drawerState4 = drawerStateM9581r;
                        final boolean z5 = z3;
                        final long j10 = jM9562d;
                        final Shape shape4 = shapeM9563e;
                        final long j11 = jM9560b;
                        final long j12 = j6;
                        final float f6 = fM9561c;
                        Modifier modifier5 = modifier3;
                        BoxWithConstraintsKt.m5093a(SizeKt.m5460f(modifier3, 0.0f, 1, null), null, false, ComposableLambdaKt.m16516e(816674999, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9597b(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i20) {
                                int i21;
                                if ((i20 & 6) == 0) {
                                    i21 = i20 | (composer2.mo14935p(boxWithConstraintsScope) ? 4 : 2);
                                } else {
                                    i21 = i20;
                                }
                                if ((i21 & 19) == 18 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(816674999, i21, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:503)");
                                }
                                long constraints = boxWithConstraintsScope.getConstraints();
                                if (!Constraints.m23514h(constraints)) {
                                    throw new IllegalStateException("Drawer shouldn't have infinite width");
                                }
                                final float f7 = -Constraints.m23518l(constraints);
                                final Density density = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                                boolean zMo14935p = composer2.mo14935p(drawerState4) | composer2.mo14935p(density) | composer2.mo14939t(f7);
                                final DrawerState drawerState5 = drawerState4;
                                Object objMo14909L2 = composer2.mo14909L();
                                final float f8 = 0.0f;
                                if (zMo14935p || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m168178invoke();
                                            return Unit.f175455a;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m168178invoke() {
                                            drawerState5.m9620h(density);
                                            final float f9 = f7;
                                            final float f10 = f8;
                                            AnchoredDraggableState.m9067J(drawerState5.getAnchoredDraggableState(), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<DrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1$anchors$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(1);
                                                }

                                                /* JADX INFO: renamed from: b */
                                                public final void m9598b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                                    draggableAnchorsConfig.m9545a(DrawerValue.Closed, f9);
                                                    draggableAnchorsConfig.m9545a(DrawerValue.Open, f10);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                    m9598b((DraggableAnchorsConfig) obj);
                                                    return Unit.f175455a;
                                                }
                                            }), null, 2, null);
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L2);
                                }
                                EffectsKt.m15222g((Function0) objMo14909L2, composer2, 0);
                                boolean z6 = composer2.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl;
                                Modifier.Companion companion = Modifier.INSTANCE;
                                Modifier modifierM9051e = AnchoredDraggableKt.m9051e(companion, drawerState4.getAnchoredDraggableState(), Orientation.Horizontal, z5, z6, null, false, 48, null);
                                final DrawerState drawerState6 = drawerState4;
                                final boolean z7 = z5;
                                final CoroutineScope coroutineScope2 = coroutineScope;
                                long j13 = j10;
                                Shape shape5 = shape4;
                                long j14 = j11;
                                long j15 = j12;
                                float f9 = f6;
                                Function2 function4 = function2;
                                final Function3 function5 = function3;
                                Alignment.Companion companion2 = Alignment.INSTANCE;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM9051e);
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
                                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                                Function2 function2M19970b = companion3.m19970b();
                                if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion2.m16923o(), false);
                                int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, companion);
                                Function0 function0M19969a2 = companion3.m19969a();
                                if (!(composer2.mo14945z() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.mo14943x()) {
                                    composer2.mo14915R(function0M19969a2);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a2 = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a2, measurePolicyM5080h2, companion3.m19971c());
                                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                                Function2 function2M19970b2 = companion3.m19970b();
                                if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                }
                                Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                                function4.invoke(composer2, 0);
                                composer2.mo14926g();
                                boolean zM9618e = drawerState6.m9618e();
                                boolean zMo14938s = composer2.mo14938s(z7) | composer2.mo14935p(drawerState6) | composer2.mo14911N(coroutineScope2);
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14938s || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1

                                        /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1 */
                                        /* JADX INFO: loaded from: classes8.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1", m151441f = "Drawer.kt", m151442l = {542}, m151443m = "invokeSuspend")
                                        static final class C10571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f13103l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ DrawerState f13104m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            C10571(DrawerState drawerState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f13104m = drawerState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new C10571(this.f13104m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((C10571) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f13103l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    DrawerState drawerState = this.f13104m;
                                                    this.f13103l = 1;
                                                    if (drawerState.m9615b(this) == objF) {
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
                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m168179invoke();
                                            return Unit.f175455a;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m168179invoke() {
                                            if (z7 && ((Boolean) drawerState6.getAnchoredDraggableState().getConfirmValueChange().invoke(DrawerValue.Closed)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new C10571(drawerState6, null), 3, null);
                                            }
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                Function0 function0 = (Function0) objMo14909L3;
                                boolean zMo14939t = composer2.mo14939t(f7) | composer2.mo14935p(drawerState6);
                                Object objMo14909L4 = composer2.mo14909L();
                                if (zMo14939t || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                    final float f10 = 0.0f;
                                    objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$3$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Float invoke() {
                                            return Float.valueOf(DrawerKt.m9579p(f7, f10, drawerState6.m9619g()));
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L4);
                                }
                                DrawerKt.m9569f(zM9618e, function0, (Function0) objMo14909L4, j13, composer2, 0);
                                final String strM10176a = Strings_androidKt.m10176a(Strings.INSTANCE.m10173e(), composer2, 6);
                                Density density2 = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                                Modifier modifierM5477w = SizeKt.m5477w(companion, density2.mo4394w(Constraints.m23520n(constraints)), density2.mo4394w(Constraints.m23519m(constraints)), density2.mo4394w(Constraints.m23518l(constraints)), density2.mo4394w(Constraints.m23517k(constraints)));
                                boolean zMo14935p2 = composer2.mo14935p(drawerState6);
                                Object objMo14909L5 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L5 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L5 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$5$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final long m9600b(Density density3) {
                                            return IntOffsetKt.m23610a(MathKt.m151831d(drawerState6.m9619g()), 0);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            return IntOffset.m23595b(m9600b((Density) obj));
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L5);
                                }
                                Modifier modifierM5395m = PaddingKt.m5395m(OffsetKt.m5350a(modifierM5477w, (Function1) objMo14909L5), 0.0f, 0.0f, DrawerKt.f13014a, 0.0f, 11, null);
                                boolean zMo14935p3 = composer2.mo14935p(strM10176a) | composer2.mo14935p(drawerState6) | composer2.mo14911N(coroutineScope2);
                                Object objMo14909L6 = composer2.mo14909L();
                                if (zMo14935p3 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L6 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9601b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                            SemanticsPropertiesKt.m21891i0(semanticsPropertyReceiver, strM10176a);
                                            if (drawerState6.m9618e()) {
                                                final DrawerState drawerState7 = drawerState6;
                                                final CoroutineScope coroutineScope3 = coroutineScope2;
                                                SemanticsPropertiesKt.m21900n(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1.1

                                                    /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1, reason: invalid class name */
                                                    /* JADX INFO: loaded from: classes.dex */
                                                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                                    @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1", m151441f = "Drawer.kt", m151442l = {577}, m151443m = "invokeSuspend")
                                                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                        /* JADX INFO: renamed from: l */
                                                        int f13114l;

                                                        /* JADX INFO: renamed from: m */
                                                        final /* synthetic */ DrawerState f13115m;

                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        AnonymousClass1(DrawerState drawerState, Continuation continuation) {
                                                            super(2, continuation);
                                                            this.f13115m = drawerState;
                                                        }

                                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                        public final Continuation create(Object obj, Continuation continuation) {
                                                            return new AnonymousClass1(this.f13115m, continuation);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function2
                                                        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                        }

                                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                        public final Object invokeSuspend(Object obj) {
                                                            Object objF = IntrinsicsKt.m151432f();
                                                            int i3 = this.f13114l;
                                                            if (i3 == 0) {
                                                                ResultKt.m150695b(obj);
                                                                DrawerState drawerState = this.f13115m;
                                                                this.f13114l = 1;
                                                                if (drawerState.m9615b(this) == objF) {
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
                                                        if (((Boolean) drawerState7.getAnchoredDraggableState().getConfirmValueChange().invoke(DrawerValue.Closed)).booleanValue()) {
                                                            BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(drawerState7, null), 3, null);
                                                        }
                                                        return Boolean.TRUE;
                                                    }
                                                }, 1, null);
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m9601b((SemanticsPropertyReceiver) obj);
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L6);
                                }
                                SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM5395m, false, (Function1) objMo14909L6, 1, null), shape5, j14, j15, null, f9, ComposableLambdaKt.m16516e(-1941234439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$7
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9602b(Composer composer3, int i22) {
                                        if ((i22 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1941234439, i22, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:586)");
                                        }
                                        Modifier modifierM5460f = SizeKt.m5460f(Modifier.INSTANCE, 0.0f, 1, null);
                                        Function3 function6 = function5;
                                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer3, 0);
                                        int iM14891a3 = ComposablesKt.m14891a(composer3, 0);
                                        CompositionLocalMap compositionLocalMapMo14923d3 = composer3.mo14923d();
                                        Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer3, modifierM5460f);
                                        ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                        Function0 function0M19969a3 = companion4.m19969a();
                                        if (!(composer3.mo14945z() instanceof Applier)) {
                                            ComposablesKt.m14893c();
                                        }
                                        composer3.mo14928i();
                                        if (composer3.mo14943x()) {
                                            composer3.mo14915R(function0M19969a3);
                                        } else {
                                            composer3.mo14924e();
                                        }
                                        Composer composerM15873a3 = Updater.m15873a(composer3);
                                        Updater.m15877e(composerM15873a3, measurePolicyM5098a, companion4.m19971c());
                                        Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion4.m19973e());
                                        Function2 function2M19970b3 = companion4.m19970b();
                                        if (composerM15873a3.mo14943x() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                                            composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                                            composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                                        }
                                        Updater.m15877e(composerM15873a3, modifierM16934e3, companion4.m19972d());
                                        function6.invoke(ColumnScopeInstance.f7322a, composer3, 6);
                                        composer3.mo14926g();
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9602b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, 1572864, 16);
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m9597b((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 3072, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        drawerState3 = drawerStateM9581r;
                        f5 = fM9561c;
                        z4 = z3;
                        j7 = jM9560b;
                        j8 = j6;
                        j9 = jM9562d;
                        shape3 = shapeM9563e;
                        modifier4 = modifier5;
                    } else {
                        composerMo14944y.mo14930k();
                        modifier4 = modifier2;
                        drawerState3 = drawerState2;
                        z4 = z3;
                        shape3 = shape2;
                        f5 = f4;
                        j7 = j3;
                        j8 = j4;
                        j9 = j5;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9603b(Composer composer2, int i20) {
                                DrawerKt.m9568e(function3, modifier4, drawerState3, z4, shape3, f5, j7, j8, j9, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9603b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                f4 = f3;
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        i15 = i5;
                        if (composerMo14944y.mo14941v(j3)) {
                        }
                        i10 = i15 | i19;
                    } else {
                        i15 = i5;
                    }
                    i10 = i15 | i19;
                } else {
                    i10 = i5;
                }
                if ((i3 & 12582912) != 0) {
                    if ((i4 & 128) == 0) {
                        i14 = 4194304;
                    } else {
                        i14 = 4194304;
                    }
                    i10 |= i14;
                }
                if ((100663296 & i3) != 0) {
                    if ((i4 & 256) == 0) {
                        i13 = 33554432;
                    } else {
                        i13 = 33554432;
                    }
                    i10 |= i13;
                }
                if ((i4 & 512) != 0) {
                    i10 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i11 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i11 = DriveFile.MODE_READ_ONLY;
                    }
                    i10 |= i11;
                }
                if ((306783379 & i10) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 4) != 0) {
                            drawerStateM9581r = m9581r(DrawerValue.Closed, null, composerMo14944y, 6, 2);
                            i10 &= -897;
                        } else {
                            drawerStateM9581r = drawerState2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                            i10 &= -57345;
                        } else {
                            shapeM9563e = shape2;
                        }
                        if (i8 != 0) {
                            fM9561c = DrawerDefaults.f13011a.m9561c();
                        } else {
                            fM9561c = f4;
                        }
                        if ((i4 & 64) != 0) {
                            jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                            i10 &= -3670017;
                        } else {
                            jM9560b = j3;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i10 >> 18) & 14);
                            i10 &= -29360129;
                        } else {
                            jM9434b = j4;
                        }
                        if ((i4 & 256) != 0) {
                            i12 = i10 & (-234881025);
                            j6 = jM9434b;
                            jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                        } else {
                            jM9562d = j5;
                            i12 = i10;
                            j6 = jM9434b;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 4) != 0) {
                            drawerStateM9581r = m9581r(DrawerValue.Closed, null, composerMo14944y, 6, 2);
                            i10 &= -897;
                        } else {
                            drawerStateM9581r = drawerState2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                            i10 &= -57345;
                        } else {
                            shapeM9563e = shape2;
                        }
                        if (i8 != 0) {
                            fM9561c = DrawerDefaults.f13011a.m9561c();
                        } else {
                            fM9561c = f4;
                        }
                        if ((i4 & 64) != 0) {
                            jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                            i10 &= -3670017;
                        } else {
                            jM9560b = j3;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i10 >> 18) & 14);
                            i10 &= -29360129;
                        } else {
                            jM9434b = j4;
                        }
                        if ((i4 & 256) != 0) {
                            i12 = i10 & (-234881025);
                            j6 = jM9434b;
                            jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                        } else {
                            jM9562d = j5;
                            i12 = i10;
                            j6 = jM9434b;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1305806945, i12, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller2 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller2);
                        objMo14909L = compositionScopedCoroutineScopeCanceller2;
                    }
                    final CoroutineScope coroutineScope2 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    final DrawerState drawerState5 = drawerStateM9581r;
                    final boolean z6 = z3;
                    final long j13 = jM9562d;
                    final Shape shape5 = shapeM9563e;
                    final long j14 = jM9560b;
                    final long j15 = j6;
                    final float f7 = fM9561c;
                    Modifier modifier6 = modifier3;
                    BoxWithConstraintsKt.m5093a(SizeKt.m5460f(modifier3, 0.0f, 1, null), null, false, ComposableLambdaKt.m16516e(816674999, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9597b(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i20) {
                            int i21;
                            if ((i20 & 6) == 0) {
                                i21 = i20 | (composer2.mo14935p(boxWithConstraintsScope) ? 4 : 2);
                            } else {
                                i21 = i20;
                            }
                            if ((i21 & 19) == 18 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(816674999, i21, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:503)");
                            }
                            long constraints = boxWithConstraintsScope.getConstraints();
                            if (!Constraints.m23514h(constraints)) {
                                throw new IllegalStateException("Drawer shouldn't have infinite width");
                            }
                            final float f8 = -Constraints.m23518l(constraints);
                            final Density density = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                            boolean zMo14935p = composer2.mo14935p(drawerState5) | composer2.mo14935p(density) | composer2.mo14939t(f8);
                            final DrawerState drawerState6 = drawerState5;
                            Object objMo14909L2 = composer2.mo14909L();
                            final float f9 = 0.0f;
                            if (zMo14935p || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168178invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168178invoke() {
                                        drawerState6.m9620h(density);
                                        final float f10 = f8;
                                        final float f11 = f9;
                                        AnchoredDraggableState.m9067J(drawerState6.getAnchoredDraggableState(), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<DrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1$anchors$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m9598b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                                draggableAnchorsConfig.m9545a(DrawerValue.Closed, f10);
                                                draggableAnchorsConfig.m9545a(DrawerValue.Open, f11);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m9598b((DraggableAnchorsConfig) obj);
                                                return Unit.f175455a;
                                            }
                                        }), null, 2, null);
                                    }
                                };
                                composer2.mo14902E(objMo14909L2);
                            }
                            EffectsKt.m15222g((Function0) objMo14909L2, composer2, 0);
                            boolean z7 = composer2.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM9051e = AnchoredDraggableKt.m9051e(companion, drawerState5.getAnchoredDraggableState(), Orientation.Horizontal, z6, z7, null, false, 48, null);
                            final DrawerState drawerState7 = drawerState5;
                            final boolean z8 = z6;
                            final CoroutineScope coroutineScope3 = coroutineScope2;
                            long j16 = j13;
                            Shape shape6 = shape5;
                            long j17 = j14;
                            long j18 = j15;
                            float f10 = f7;
                            Function2 function4 = function2;
                            final Function3 function5 = function3;
                            Alignment.Companion companion2 = Alignment.INSTANCE;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM9051e);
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
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                            Function2 function2M19970b = companion3.m19970b();
                            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion2.m16923o(), false);
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, companion);
                            Function0 function0M19969a2 = companion3.m19969a();
                            if (!(composer2.mo14945z() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.mo14943x()) {
                                composer2.mo14915R(function0M19969a2);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a2 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a2, measurePolicyM5080h2, companion3.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                            Function2 function2M19970b2 = companion3.m19970b();
                            if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                            function4.invoke(composer2, 0);
                            composer2.mo14926g();
                            boolean zM9618e = drawerState7.m9618e();
                            boolean zMo14938s = composer2.mo14938s(z8) | composer2.mo14935p(drawerState7) | composer2.mo14911N(coroutineScope3);
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14938s || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1

                                    /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1 */
                                    /* JADX INFO: loaded from: classes8.dex */
                                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                    @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1", m151441f = "Drawer.kt", m151442l = {542}, m151443m = "invokeSuspend")
                                    static final class C10571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                        /* JADX INFO: renamed from: l */
                                        int f13103l;

                                        /* JADX INFO: renamed from: m */
                                        final /* synthetic */ DrawerState f13104m;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        C10571(DrawerState drawerState, Continuation continuation) {
                                            super(2, continuation);
                                            this.f13104m = drawerState;
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Continuation create(Object obj, Continuation continuation) {
                                            return new C10571(this.f13104m, continuation);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                            return ((C10571) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object obj) {
                                            Object objF = IntrinsicsKt.m151432f();
                                            int i3 = this.f13103l;
                                            if (i3 == 0) {
                                                ResultKt.m150695b(obj);
                                                DrawerState drawerState = this.f13104m;
                                                this.f13103l = 1;
                                                if (drawerState.m9615b(this) == objF) {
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
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168179invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168179invoke() {
                                        if (z8 && ((Boolean) drawerState7.getAnchoredDraggableState().getConfirmValueChange().invoke(DrawerValue.Closed)).booleanValue()) {
                                            BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new C10571(drawerState7, null), 3, null);
                                        }
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Function0 function0 = (Function0) objMo14909L3;
                            boolean zMo14939t = composer2.mo14939t(f8) | composer2.mo14935p(drawerState7);
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14939t || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                final float f11 = 0.0f;
                                objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$3$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Float invoke() {
                                        return Float.valueOf(DrawerKt.m9579p(f8, f11, drawerState7.m9619g()));
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            DrawerKt.m9569f(zM9618e, function0, (Function0) objMo14909L4, j16, composer2, 0);
                            final String strM10176a = Strings_androidKt.m10176a(Strings.INSTANCE.m10173e(), composer2, 6);
                            Density density2 = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                            Modifier modifierM5477w = SizeKt.m5477w(companion, density2.mo4394w(Constraints.m23520n(constraints)), density2.mo4394w(Constraints.m23519m(constraints)), density2.mo4394w(Constraints.m23518l(constraints)), density2.mo4394w(Constraints.m23517k(constraints)));
                            boolean zMo14935p2 = composer2.mo14935p(drawerState7);
                            Object objMo14909L5 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L5 == Composer.INSTANCE.m14946a()) {
                                objMo14909L5 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$5$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final long m9600b(Density density3) {
                                        return IntOffsetKt.m23610a(MathKt.m151831d(drawerState7.m9619g()), 0);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        return IntOffset.m23595b(m9600b((Density) obj));
                                    }
                                };
                                composer2.mo14902E(objMo14909L5);
                            }
                            Modifier modifierM5395m = PaddingKt.m5395m(OffsetKt.m5350a(modifierM5477w, (Function1) objMo14909L5), 0.0f, 0.0f, DrawerKt.f13014a, 0.0f, 11, null);
                            boolean zMo14935p3 = composer2.mo14935p(strM10176a) | composer2.mo14935p(drawerState7) | composer2.mo14911N(coroutineScope3);
                            Object objMo14909L6 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
                                objMo14909L6 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9601b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.m21891i0(semanticsPropertyReceiver, strM10176a);
                                        if (drawerState7.m9618e()) {
                                            final DrawerState drawerState8 = drawerState7;
                                            final CoroutineScope coroutineScope4 = coroutineScope3;
                                            SemanticsPropertiesKt.m21900n(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1.1

                                                /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1, reason: invalid class name */
                                                /* JADX INFO: loaded from: classes.dex */
                                                @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                                @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1", m151441f = "Drawer.kt", m151442l = {577}, m151443m = "invokeSuspend")
                                                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                    /* JADX INFO: renamed from: l */
                                                    int f13114l;

                                                    /* JADX INFO: renamed from: m */
                                                    final /* synthetic */ DrawerState f13115m;

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    AnonymousClass1(DrawerState drawerState, Continuation continuation) {
                                                        super(2, continuation);
                                                        this.f13115m = drawerState;
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Continuation create(Object obj, Continuation continuation) {
                                                        return new AnonymousClass1(this.f13115m, continuation);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                        return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Object invokeSuspend(Object obj) {
                                                        Object objF = IntrinsicsKt.m151432f();
                                                        int i3 = this.f13114l;
                                                        if (i3 == 0) {
                                                            ResultKt.m150695b(obj);
                                                            DrawerState drawerState = this.f13115m;
                                                            this.f13114l = 1;
                                                            if (drawerState.m9615b(this) == objF) {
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
                                                    if (((Boolean) drawerState8.getAnchoredDraggableState().getConfirmValueChange().invoke(DrawerValue.Closed)).booleanValue()) {
                                                        BuildersKt__Builders_commonKt.m158294d(coroutineScope4, null, null, new AnonymousClass1(drawerState8, null), 3, null);
                                                    }
                                                    return Boolean.TRUE;
                                                }
                                            }, 1, null);
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m9601b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L6);
                            }
                            SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM5395m, false, (Function1) objMo14909L6, 1, null), shape6, j17, j18, null, f10, ComposableLambdaKt.m16516e(-1941234439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$7
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9602b(Composer composer3, int i22) {
                                    if ((i22 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1941234439, i22, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:586)");
                                    }
                                    Modifier modifierM5460f = SizeKt.m5460f(Modifier.INSTANCE, 0.0f, 1, null);
                                    Function3 function6 = function5;
                                    MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer3, 0);
                                    int iM14891a3 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d3 = composer3.mo14923d();
                                    Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer3, modifierM5460f);
                                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a3 = companion4.m19969a();
                                    if (!(composer3.mo14945z() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.mo14943x()) {
                                        composer3.mo14915R(function0M19969a3);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a3 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a3, measurePolicyM5098a, companion4.m19971c());
                                    Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion4.m19973e());
                                    Function2 function2M19970b3 = companion4.m19970b();
                                    if (composerM15873a3.mo14943x() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                                        composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                                        composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                                    }
                                    Updater.m15877e(composerM15873a3, modifierM16934e3, companion4.m19972d());
                                    function6.invoke(ColumnScopeInstance.f7322a, composer3, 6);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9602b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 1572864, 16);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m9597b((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 3072, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    drawerState3 = drawerStateM9581r;
                    f5 = fM9561c;
                    z4 = z3;
                    j7 = jM9560b;
                    j8 = j6;
                    j9 = jM9562d;
                    shape3 = shapeM9563e;
                    modifier4 = modifier6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 4) != 0) {
                            drawerStateM9581r = m9581r(DrawerValue.Closed, null, composerMo14944y, 6, 2);
                            i10 &= -897;
                        } else {
                            drawerStateM9581r = drawerState2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                            i10 &= -57345;
                        } else {
                            shapeM9563e = shape2;
                        }
                        if (i8 != 0) {
                            fM9561c = DrawerDefaults.f13011a.m9561c();
                        } else {
                            fM9561c = f4;
                        }
                        if ((i4 & 64) != 0) {
                            jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                            i10 &= -3670017;
                        } else {
                            jM9560b = j3;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i10 >> 18) & 14);
                            i10 &= -29360129;
                        } else {
                            jM9434b = j4;
                        }
                        if ((i4 & 256) != 0) {
                            i12 = i10 & (-234881025);
                            j6 = jM9434b;
                            jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                        } else {
                            jM9562d = j5;
                            i12 = i10;
                            j6 = jM9434b;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 4) != 0) {
                            drawerStateM9581r = m9581r(DrawerValue.Closed, null, composerMo14944y, 6, 2);
                            i10 &= -897;
                        } else {
                            drawerStateM9581r = drawerState2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                            i10 &= -57345;
                        } else {
                            shapeM9563e = shape2;
                        }
                        if (i8 != 0) {
                            fM9561c = DrawerDefaults.f13011a.m9561c();
                        } else {
                            fM9561c = f4;
                        }
                        if ((i4 & 64) != 0) {
                            jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                            i10 &= -3670017;
                        } else {
                            jM9560b = j3;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i10 >> 18) & 14);
                            i10 &= -29360129;
                        } else {
                            jM9434b = j4;
                        }
                        if ((i4 & 256) != 0) {
                            i12 = i10 & (-234881025);
                            j6 = jM9434b;
                            jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                        } else {
                            jM9562d = j5;
                            i12 = i10;
                            j6 = jM9434b;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1305806945, i12, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller3 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller3);
                        objMo14909L = compositionScopedCoroutineScopeCanceller3;
                    }
                    final CoroutineScope coroutineScope3 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    final DrawerState drawerState6 = drawerStateM9581r;
                    final boolean z7 = z3;
                    final long j16 = jM9562d;
                    final Shape shape6 = shapeM9563e;
                    final long j17 = jM9560b;
                    final long j18 = j6;
                    final float f8 = fM9561c;
                    Modifier modifier7 = modifier3;
                    BoxWithConstraintsKt.m5093a(SizeKt.m5460f(modifier3, 0.0f, 1, null), null, false, ComposableLambdaKt.m16516e(816674999, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9597b(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i20) {
                            int i21;
                            if ((i20 & 6) == 0) {
                                i21 = i20 | (composer2.mo14935p(boxWithConstraintsScope) ? 4 : 2);
                            } else {
                                i21 = i20;
                            }
                            if ((i21 & 19) == 18 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(816674999, i21, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:503)");
                            }
                            long constraints = boxWithConstraintsScope.getConstraints();
                            if (!Constraints.m23514h(constraints)) {
                                throw new IllegalStateException("Drawer shouldn't have infinite width");
                            }
                            final float f9 = -Constraints.m23518l(constraints);
                            final Density density = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                            boolean zMo14935p = composer2.mo14935p(drawerState6) | composer2.mo14935p(density) | composer2.mo14939t(f9);
                            final DrawerState drawerState7 = drawerState6;
                            Object objMo14909L2 = composer2.mo14909L();
                            final float f10 = 0.0f;
                            if (zMo14935p || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168178invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168178invoke() {
                                        drawerState7.m9620h(density);
                                        final float f11 = f9;
                                        final float f12 = f10;
                                        AnchoredDraggableState.m9067J(drawerState7.getAnchoredDraggableState(), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<DrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1$anchors$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m9598b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                                draggableAnchorsConfig.m9545a(DrawerValue.Closed, f11);
                                                draggableAnchorsConfig.m9545a(DrawerValue.Open, f12);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m9598b((DraggableAnchorsConfig) obj);
                                                return Unit.f175455a;
                                            }
                                        }), null, 2, null);
                                    }
                                };
                                composer2.mo14902E(objMo14909L2);
                            }
                            EffectsKt.m15222g((Function0) objMo14909L2, composer2, 0);
                            boolean z8 = composer2.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM9051e = AnchoredDraggableKt.m9051e(companion, drawerState6.getAnchoredDraggableState(), Orientation.Horizontal, z7, z8, null, false, 48, null);
                            final DrawerState drawerState8 = drawerState6;
                            final boolean z9 = z7;
                            final CoroutineScope coroutineScope4 = coroutineScope3;
                            long j19 = j16;
                            Shape shape7 = shape6;
                            long j110 = j17;
                            long j111 = j18;
                            float f11 = f8;
                            Function2 function4 = function2;
                            final Function3 function5 = function3;
                            Alignment.Companion companion2 = Alignment.INSTANCE;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM9051e);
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
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                            Function2 function2M19970b = companion3.m19970b();
                            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion2.m16923o(), false);
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, companion);
                            Function0 function0M19969a2 = companion3.m19969a();
                            if (!(composer2.mo14945z() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.mo14943x()) {
                                composer2.mo14915R(function0M19969a2);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a2 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a2, measurePolicyM5080h2, companion3.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                            Function2 function2M19970b2 = companion3.m19970b();
                            if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                            function4.invoke(composer2, 0);
                            composer2.mo14926g();
                            boolean zM9618e = drawerState8.m9618e();
                            boolean zMo14938s = composer2.mo14938s(z9) | composer2.mo14935p(drawerState8) | composer2.mo14911N(coroutineScope4);
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14938s || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1

                                    /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1 */
                                    /* JADX INFO: loaded from: classes8.dex */
                                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                    @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1", m151441f = "Drawer.kt", m151442l = {542}, m151443m = "invokeSuspend")
                                    static final class C10571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                        /* JADX INFO: renamed from: l */
                                        int f13103l;

                                        /* JADX INFO: renamed from: m */
                                        final /* synthetic */ DrawerState f13104m;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        C10571(DrawerState drawerState, Continuation continuation) {
                                            super(2, continuation);
                                            this.f13104m = drawerState;
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Continuation create(Object obj, Continuation continuation) {
                                            return new C10571(this.f13104m, continuation);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                            return ((C10571) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object obj) {
                                            Object objF = IntrinsicsKt.m151432f();
                                            int i3 = this.f13103l;
                                            if (i3 == 0) {
                                                ResultKt.m150695b(obj);
                                                DrawerState drawerState = this.f13104m;
                                                this.f13103l = 1;
                                                if (drawerState.m9615b(this) == objF) {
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
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168179invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168179invoke() {
                                        if (z9 && ((Boolean) drawerState8.getAnchoredDraggableState().getConfirmValueChange().invoke(DrawerValue.Closed)).booleanValue()) {
                                            BuildersKt__Builders_commonKt.m158294d(coroutineScope4, null, null, new C10571(drawerState8, null), 3, null);
                                        }
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Function0 function0 = (Function0) objMo14909L3;
                            boolean zMo14939t = composer2.mo14939t(f9) | composer2.mo14935p(drawerState8);
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14939t || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                final float f12 = 0.0f;
                                objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$3$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Float invoke() {
                                        return Float.valueOf(DrawerKt.m9579p(f9, f12, drawerState8.m9619g()));
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            DrawerKt.m9569f(zM9618e, function0, (Function0) objMo14909L4, j19, composer2, 0);
                            final String strM10176a = Strings_androidKt.m10176a(Strings.INSTANCE.m10173e(), composer2, 6);
                            Density density2 = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                            Modifier modifierM5477w = SizeKt.m5477w(companion, density2.mo4394w(Constraints.m23520n(constraints)), density2.mo4394w(Constraints.m23519m(constraints)), density2.mo4394w(Constraints.m23518l(constraints)), density2.mo4394w(Constraints.m23517k(constraints)));
                            boolean zMo14935p2 = composer2.mo14935p(drawerState8);
                            Object objMo14909L5 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L5 == Composer.INSTANCE.m14946a()) {
                                objMo14909L5 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$5$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final long m9600b(Density density3) {
                                        return IntOffsetKt.m23610a(MathKt.m151831d(drawerState8.m9619g()), 0);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        return IntOffset.m23595b(m9600b((Density) obj));
                                    }
                                };
                                composer2.mo14902E(objMo14909L5);
                            }
                            Modifier modifierM5395m = PaddingKt.m5395m(OffsetKt.m5350a(modifierM5477w, (Function1) objMo14909L5), 0.0f, 0.0f, DrawerKt.f13014a, 0.0f, 11, null);
                            boolean zMo14935p3 = composer2.mo14935p(strM10176a) | composer2.mo14935p(drawerState8) | composer2.mo14911N(coroutineScope4);
                            Object objMo14909L6 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
                                objMo14909L6 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9601b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.m21891i0(semanticsPropertyReceiver, strM10176a);
                                        if (drawerState8.m9618e()) {
                                            final DrawerState drawerState9 = drawerState8;
                                            final CoroutineScope coroutineScope5 = coroutineScope4;
                                            SemanticsPropertiesKt.m21900n(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1.1

                                                /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1, reason: invalid class name */
                                                /* JADX INFO: loaded from: classes.dex */
                                                @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                                @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1", m151441f = "Drawer.kt", m151442l = {577}, m151443m = "invokeSuspend")
                                                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                    /* JADX INFO: renamed from: l */
                                                    int f13114l;

                                                    /* JADX INFO: renamed from: m */
                                                    final /* synthetic */ DrawerState f13115m;

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    AnonymousClass1(DrawerState drawerState, Continuation continuation) {
                                                        super(2, continuation);
                                                        this.f13115m = drawerState;
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Continuation create(Object obj, Continuation continuation) {
                                                        return new AnonymousClass1(this.f13115m, continuation);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                        return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Object invokeSuspend(Object obj) {
                                                        Object objF = IntrinsicsKt.m151432f();
                                                        int i3 = this.f13114l;
                                                        if (i3 == 0) {
                                                            ResultKt.m150695b(obj);
                                                            DrawerState drawerState = this.f13115m;
                                                            this.f13114l = 1;
                                                            if (drawerState.m9615b(this) == objF) {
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
                                                    if (((Boolean) drawerState9.getAnchoredDraggableState().getConfirmValueChange().invoke(DrawerValue.Closed)).booleanValue()) {
                                                        BuildersKt__Builders_commonKt.m158294d(coroutineScope5, null, null, new AnonymousClass1(drawerState9, null), 3, null);
                                                    }
                                                    return Boolean.TRUE;
                                                }
                                            }, 1, null);
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m9601b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L6);
                            }
                            SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM5395m, false, (Function1) objMo14909L6, 1, null), shape7, j110, j111, null, f11, ComposableLambdaKt.m16516e(-1941234439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$7
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9602b(Composer composer3, int i22) {
                                    if ((i22 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1941234439, i22, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:586)");
                                    }
                                    Modifier modifierM5460f = SizeKt.m5460f(Modifier.INSTANCE, 0.0f, 1, null);
                                    Function3 function6 = function5;
                                    MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer3, 0);
                                    int iM14891a3 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d3 = composer3.mo14923d();
                                    Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer3, modifierM5460f);
                                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a3 = companion4.m19969a();
                                    if (!(composer3.mo14945z() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.mo14943x()) {
                                        composer3.mo14915R(function0M19969a3);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a3 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a3, measurePolicyM5098a, companion4.m19971c());
                                    Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion4.m19973e());
                                    Function2 function2M19970b3 = companion4.m19970b();
                                    if (composerM15873a3.mo14943x() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                                        composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                                        composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                                    }
                                    Updater.m15877e(composerM15873a3, modifierM16934e3, companion4.m19972d());
                                    function6.invoke(ColumnScopeInstance.f7322a, composer3, 6);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9602b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 1572864, 16);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m9597b((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 3072, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    drawerState3 = drawerStateM9581r;
                    f5 = fM9561c;
                    z4 = z3;
                    j7 = jM9560b;
                    j8 = j6;
                    j9 = jM9562d;
                    shape3 = shapeM9563e;
                    modifier4 = modifier7;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9603b(Composer composer2, int i20) {
                            DrawerKt.m9568e(function3, modifier4, drawerState3, z4, shape3, f5, j7, j8, j9, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9603b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            z3 = z2;
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    shape2 = shape;
                    if (composerMo14944y.mo14935p(shape2)) {
                        i16 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i16;
                } else {
                    shape2 = shape;
                }
                i16 = Segment.SIZE;
                i5 |= i16;
            } else {
                shape2 = shape;
            }
            i8 = i4 & 32;
            if (i8 != 0) {
                if ((196608 & i3) == 0) {
                    f4 = f3;
                    if (composerMo14944y.mo14939t(f4)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        i15 = i5;
                        if (composerMo14944y.mo14941v(j3)) {
                        }
                        i10 = i15 | i19;
                    } else {
                        i15 = i5;
                    }
                    i10 = i15 | i19;
                } else {
                    i10 = i5;
                }
                if ((i3 & 12582912) != 0) {
                    if ((i4 & 128) == 0) {
                        i14 = 4194304;
                    } else {
                        i14 = 4194304;
                    }
                    i10 |= i14;
                }
                if ((100663296 & i3) != 0) {
                    if ((i4 & 256) == 0) {
                        i13 = 33554432;
                    } else {
                        i13 = 33554432;
                    }
                    i10 |= i13;
                }
                if ((i4 & 512) != 0) {
                    i10 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i11 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i11 = DriveFile.MODE_READ_ONLY;
                    }
                    i10 |= i11;
                }
                if ((306783379 & i10) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 4) != 0) {
                            drawerStateM9581r = m9581r(DrawerValue.Closed, null, composerMo14944y, 6, 2);
                            i10 &= -897;
                        } else {
                            drawerStateM9581r = drawerState2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                            i10 &= -57345;
                        } else {
                            shapeM9563e = shape2;
                        }
                        if (i8 != 0) {
                            fM9561c = DrawerDefaults.f13011a.m9561c();
                        } else {
                            fM9561c = f4;
                        }
                        if ((i4 & 64) != 0) {
                            jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                            i10 &= -3670017;
                        } else {
                            jM9560b = j3;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i10 >> 18) & 14);
                            i10 &= -29360129;
                        } else {
                            jM9434b = j4;
                        }
                        if ((i4 & 256) != 0) {
                            i12 = i10 & (-234881025);
                            j6 = jM9434b;
                            jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                        } else {
                            jM9562d = j5;
                            i12 = i10;
                            j6 = jM9434b;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 4) != 0) {
                            drawerStateM9581r = m9581r(DrawerValue.Closed, null, composerMo14944y, 6, 2);
                            i10 &= -897;
                        } else {
                            drawerStateM9581r = drawerState2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                            i10 &= -57345;
                        } else {
                            shapeM9563e = shape2;
                        }
                        if (i8 != 0) {
                            fM9561c = DrawerDefaults.f13011a.m9561c();
                        } else {
                            fM9561c = f4;
                        }
                        if ((i4 & 64) != 0) {
                            jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                            i10 &= -3670017;
                        } else {
                            jM9560b = j3;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i10 >> 18) & 14);
                            i10 &= -29360129;
                        } else {
                            jM9434b = j4;
                        }
                        if ((i4 & 256) != 0) {
                            i12 = i10 & (-234881025);
                            j6 = jM9434b;
                            jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                        } else {
                            jM9562d = j5;
                            i12 = i10;
                            j6 = jM9434b;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1305806945, i12, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller4 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller4);
                        objMo14909L = compositionScopedCoroutineScopeCanceller4;
                    }
                    final CoroutineScope coroutineScope4 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    final DrawerState drawerState7 = drawerStateM9581r;
                    final boolean z8 = z3;
                    final long j19 = jM9562d;
                    final Shape shape7 = shapeM9563e;
                    final long j110 = jM9560b;
                    final long j111 = j6;
                    final float f9 = fM9561c;
                    Modifier modifier8 = modifier3;
                    BoxWithConstraintsKt.m5093a(SizeKt.m5460f(modifier3, 0.0f, 1, null), null, false, ComposableLambdaKt.m16516e(816674999, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9597b(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i20) {
                            int i21;
                            if ((i20 & 6) == 0) {
                                i21 = i20 | (composer2.mo14935p(boxWithConstraintsScope) ? 4 : 2);
                            } else {
                                i21 = i20;
                            }
                            if ((i21 & 19) == 18 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(816674999, i21, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:503)");
                            }
                            long constraints = boxWithConstraintsScope.getConstraints();
                            if (!Constraints.m23514h(constraints)) {
                                throw new IllegalStateException("Drawer shouldn't have infinite width");
                            }
                            final float f10 = -Constraints.m23518l(constraints);
                            final Density density = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                            boolean zMo14935p = composer2.mo14935p(drawerState7) | composer2.mo14935p(density) | composer2.mo14939t(f10);
                            final DrawerState drawerState8 = drawerState7;
                            Object objMo14909L2 = composer2.mo14909L();
                            final float f11 = 0.0f;
                            if (zMo14935p || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168178invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168178invoke() {
                                        drawerState8.m9620h(density);
                                        final float f12 = f10;
                                        final float f13 = f11;
                                        AnchoredDraggableState.m9067J(drawerState8.getAnchoredDraggableState(), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<DrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1$anchors$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m9598b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                                draggableAnchorsConfig.m9545a(DrawerValue.Closed, f12);
                                                draggableAnchorsConfig.m9545a(DrawerValue.Open, f13);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m9598b((DraggableAnchorsConfig) obj);
                                                return Unit.f175455a;
                                            }
                                        }), null, 2, null);
                                    }
                                };
                                composer2.mo14902E(objMo14909L2);
                            }
                            EffectsKt.m15222g((Function0) objMo14909L2, composer2, 0);
                            boolean z9 = composer2.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM9051e = AnchoredDraggableKt.m9051e(companion, drawerState7.getAnchoredDraggableState(), Orientation.Horizontal, z8, z9, null, false, 48, null);
                            final DrawerState drawerState9 = drawerState7;
                            final boolean z10 = z8;
                            final CoroutineScope coroutineScope5 = coroutineScope4;
                            long j112 = j19;
                            Shape shape8 = shape7;
                            long j113 = j110;
                            long j114 = j111;
                            float f12 = f9;
                            Function2 function4 = function2;
                            final Function3 function5 = function3;
                            Alignment.Companion companion2 = Alignment.INSTANCE;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM9051e);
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
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                            Function2 function2M19970b = companion3.m19970b();
                            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion2.m16923o(), false);
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, companion);
                            Function0 function0M19969a2 = companion3.m19969a();
                            if (!(composer2.mo14945z() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.mo14943x()) {
                                composer2.mo14915R(function0M19969a2);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a2 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a2, measurePolicyM5080h2, companion3.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                            Function2 function2M19970b2 = companion3.m19970b();
                            if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                            function4.invoke(composer2, 0);
                            composer2.mo14926g();
                            boolean zM9618e = drawerState9.m9618e();
                            boolean zMo14938s = composer2.mo14938s(z10) | composer2.mo14935p(drawerState9) | composer2.mo14911N(coroutineScope5);
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14938s || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1

                                    /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1 */
                                    /* JADX INFO: loaded from: classes8.dex */
                                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                    @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1", m151441f = "Drawer.kt", m151442l = {542}, m151443m = "invokeSuspend")
                                    static final class C10571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                        /* JADX INFO: renamed from: l */
                                        int f13103l;

                                        /* JADX INFO: renamed from: m */
                                        final /* synthetic */ DrawerState f13104m;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        C10571(DrawerState drawerState, Continuation continuation) {
                                            super(2, continuation);
                                            this.f13104m = drawerState;
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Continuation create(Object obj, Continuation continuation) {
                                            return new C10571(this.f13104m, continuation);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                            return ((C10571) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object obj) {
                                            Object objF = IntrinsicsKt.m151432f();
                                            int i3 = this.f13103l;
                                            if (i3 == 0) {
                                                ResultKt.m150695b(obj);
                                                DrawerState drawerState = this.f13104m;
                                                this.f13103l = 1;
                                                if (drawerState.m9615b(this) == objF) {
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
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168179invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168179invoke() {
                                        if (z10 && ((Boolean) drawerState9.getAnchoredDraggableState().getConfirmValueChange().invoke(DrawerValue.Closed)).booleanValue()) {
                                            BuildersKt__Builders_commonKt.m158294d(coroutineScope5, null, null, new C10571(drawerState9, null), 3, null);
                                        }
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Function0 function0 = (Function0) objMo14909L3;
                            boolean zMo14939t = composer2.mo14939t(f10) | composer2.mo14935p(drawerState9);
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14939t || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                final float f13 = 0.0f;
                                objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$3$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Float invoke() {
                                        return Float.valueOf(DrawerKt.m9579p(f10, f13, drawerState9.m9619g()));
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            DrawerKt.m9569f(zM9618e, function0, (Function0) objMo14909L4, j112, composer2, 0);
                            final String strM10176a = Strings_androidKt.m10176a(Strings.INSTANCE.m10173e(), composer2, 6);
                            Density density2 = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                            Modifier modifierM5477w = SizeKt.m5477w(companion, density2.mo4394w(Constraints.m23520n(constraints)), density2.mo4394w(Constraints.m23519m(constraints)), density2.mo4394w(Constraints.m23518l(constraints)), density2.mo4394w(Constraints.m23517k(constraints)));
                            boolean zMo14935p2 = composer2.mo14935p(drawerState9);
                            Object objMo14909L5 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L5 == Composer.INSTANCE.m14946a()) {
                                objMo14909L5 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$5$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final long m9600b(Density density3) {
                                        return IntOffsetKt.m23610a(MathKt.m151831d(drawerState9.m9619g()), 0);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        return IntOffset.m23595b(m9600b((Density) obj));
                                    }
                                };
                                composer2.mo14902E(objMo14909L5);
                            }
                            Modifier modifierM5395m = PaddingKt.m5395m(OffsetKt.m5350a(modifierM5477w, (Function1) objMo14909L5), 0.0f, 0.0f, DrawerKt.f13014a, 0.0f, 11, null);
                            boolean zMo14935p3 = composer2.mo14935p(strM10176a) | composer2.mo14935p(drawerState9) | composer2.mo14911N(coroutineScope5);
                            Object objMo14909L6 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
                                objMo14909L6 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9601b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.m21891i0(semanticsPropertyReceiver, strM10176a);
                                        if (drawerState9.m9618e()) {
                                            final DrawerState drawerState10 = drawerState9;
                                            final CoroutineScope coroutineScope6 = coroutineScope5;
                                            SemanticsPropertiesKt.m21900n(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1.1

                                                /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1, reason: invalid class name */
                                                /* JADX INFO: loaded from: classes.dex */
                                                @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                                @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1", m151441f = "Drawer.kt", m151442l = {577}, m151443m = "invokeSuspend")
                                                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                    /* JADX INFO: renamed from: l */
                                                    int f13114l;

                                                    /* JADX INFO: renamed from: m */
                                                    final /* synthetic */ DrawerState f13115m;

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    AnonymousClass1(DrawerState drawerState, Continuation continuation) {
                                                        super(2, continuation);
                                                        this.f13115m = drawerState;
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Continuation create(Object obj, Continuation continuation) {
                                                        return new AnonymousClass1(this.f13115m, continuation);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                        return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Object invokeSuspend(Object obj) {
                                                        Object objF = IntrinsicsKt.m151432f();
                                                        int i3 = this.f13114l;
                                                        if (i3 == 0) {
                                                            ResultKt.m150695b(obj);
                                                            DrawerState drawerState = this.f13115m;
                                                            this.f13114l = 1;
                                                            if (drawerState.m9615b(this) == objF) {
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
                                                    if (((Boolean) drawerState10.getAnchoredDraggableState().getConfirmValueChange().invoke(DrawerValue.Closed)).booleanValue()) {
                                                        BuildersKt__Builders_commonKt.m158294d(coroutineScope6, null, null, new AnonymousClass1(drawerState10, null), 3, null);
                                                    }
                                                    return Boolean.TRUE;
                                                }
                                            }, 1, null);
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m9601b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L6);
                            }
                            SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM5395m, false, (Function1) objMo14909L6, 1, null), shape8, j113, j114, null, f12, ComposableLambdaKt.m16516e(-1941234439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$7
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9602b(Composer composer3, int i22) {
                                    if ((i22 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1941234439, i22, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:586)");
                                    }
                                    Modifier modifierM5460f = SizeKt.m5460f(Modifier.INSTANCE, 0.0f, 1, null);
                                    Function3 function6 = function5;
                                    MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer3, 0);
                                    int iM14891a3 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d3 = composer3.mo14923d();
                                    Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer3, modifierM5460f);
                                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a3 = companion4.m19969a();
                                    if (!(composer3.mo14945z() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.mo14943x()) {
                                        composer3.mo14915R(function0M19969a3);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a3 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a3, measurePolicyM5098a, companion4.m19971c());
                                    Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion4.m19973e());
                                    Function2 function2M19970b3 = companion4.m19970b();
                                    if (composerM15873a3.mo14943x() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                                        composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                                        composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                                    }
                                    Updater.m15877e(composerM15873a3, modifierM16934e3, companion4.m19972d());
                                    function6.invoke(ColumnScopeInstance.f7322a, composer3, 6);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9602b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 1572864, 16);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m9597b((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 3072, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    drawerState3 = drawerStateM9581r;
                    f5 = fM9561c;
                    z4 = z3;
                    j7 = jM9560b;
                    j8 = j6;
                    j9 = jM9562d;
                    shape3 = shapeM9563e;
                    modifier4 = modifier8;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 4) != 0) {
                            drawerStateM9581r = m9581r(DrawerValue.Closed, null, composerMo14944y, 6, 2);
                            i10 &= -897;
                        } else {
                            drawerStateM9581r = drawerState2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                            i10 &= -57345;
                        } else {
                            shapeM9563e = shape2;
                        }
                        if (i8 != 0) {
                            fM9561c = DrawerDefaults.f13011a.m9561c();
                        } else {
                            fM9561c = f4;
                        }
                        if ((i4 & 64) != 0) {
                            jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                            i10 &= -3670017;
                        } else {
                            jM9560b = j3;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i10 >> 18) & 14);
                            i10 &= -29360129;
                        } else {
                            jM9434b = j4;
                        }
                        if ((i4 & 256) != 0) {
                            i12 = i10 & (-234881025);
                            j6 = jM9434b;
                            jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                        } else {
                            jM9562d = j5;
                            i12 = i10;
                            j6 = jM9434b;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 4) != 0) {
                            drawerStateM9581r = m9581r(DrawerValue.Closed, null, composerMo14944y, 6, 2);
                            i10 &= -897;
                        } else {
                            drawerStateM9581r = drawerState2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                            i10 &= -57345;
                        } else {
                            shapeM9563e = shape2;
                        }
                        if (i8 != 0) {
                            fM9561c = DrawerDefaults.f13011a.m9561c();
                        } else {
                            fM9561c = f4;
                        }
                        if ((i4 & 64) != 0) {
                            jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                            i10 &= -3670017;
                        } else {
                            jM9560b = j3;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i10 >> 18) & 14);
                            i10 &= -29360129;
                        } else {
                            jM9434b = j4;
                        }
                        if ((i4 & 256) != 0) {
                            i12 = i10 & (-234881025);
                            j6 = jM9434b;
                            jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                        } else {
                            jM9562d = j5;
                            i12 = i10;
                            j6 = jM9434b;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1305806945, i12, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller5 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller5);
                        objMo14909L = compositionScopedCoroutineScopeCanceller5;
                    }
                    final CoroutineScope coroutineScope5 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    final DrawerState drawerState8 = drawerStateM9581r;
                    final boolean z9 = z3;
                    final long j112 = jM9562d;
                    final Shape shape8 = shapeM9563e;
                    final long j113 = jM9560b;
                    final long j114 = j6;
                    final float f10 = fM9561c;
                    Modifier modifier9 = modifier3;
                    BoxWithConstraintsKt.m5093a(SizeKt.m5460f(modifier3, 0.0f, 1, null), null, false, ComposableLambdaKt.m16516e(816674999, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9597b(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i20) {
                            int i21;
                            if ((i20 & 6) == 0) {
                                i21 = i20 | (composer2.mo14935p(boxWithConstraintsScope) ? 4 : 2);
                            } else {
                                i21 = i20;
                            }
                            if ((i21 & 19) == 18 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(816674999, i21, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:503)");
                            }
                            long constraints = boxWithConstraintsScope.getConstraints();
                            if (!Constraints.m23514h(constraints)) {
                                throw new IllegalStateException("Drawer shouldn't have infinite width");
                            }
                            final float f11 = -Constraints.m23518l(constraints);
                            final Density density = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                            boolean zMo14935p = composer2.mo14935p(drawerState8) | composer2.mo14935p(density) | composer2.mo14939t(f11);
                            final DrawerState drawerState9 = drawerState8;
                            Object objMo14909L2 = composer2.mo14909L();
                            final float f12 = 0.0f;
                            if (zMo14935p || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168178invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168178invoke() {
                                        drawerState9.m9620h(density);
                                        final float f13 = f11;
                                        final float f14 = f12;
                                        AnchoredDraggableState.m9067J(drawerState9.getAnchoredDraggableState(), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<DrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1$anchors$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m9598b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                                draggableAnchorsConfig.m9545a(DrawerValue.Closed, f13);
                                                draggableAnchorsConfig.m9545a(DrawerValue.Open, f14);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m9598b((DraggableAnchorsConfig) obj);
                                                return Unit.f175455a;
                                            }
                                        }), null, 2, null);
                                    }
                                };
                                composer2.mo14902E(objMo14909L2);
                            }
                            EffectsKt.m15222g((Function0) objMo14909L2, composer2, 0);
                            boolean z10 = composer2.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM9051e = AnchoredDraggableKt.m9051e(companion, drawerState8.getAnchoredDraggableState(), Orientation.Horizontal, z9, z10, null, false, 48, null);
                            final DrawerState drawerState10 = drawerState8;
                            final boolean z11 = z9;
                            final CoroutineScope coroutineScope6 = coroutineScope5;
                            long j115 = j112;
                            Shape shape9 = shape8;
                            long j116 = j113;
                            long j117 = j114;
                            float f13 = f10;
                            Function2 function4 = function2;
                            final Function3 function5 = function3;
                            Alignment.Companion companion2 = Alignment.INSTANCE;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM9051e);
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
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                            Function2 function2M19970b = companion3.m19970b();
                            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion2.m16923o(), false);
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, companion);
                            Function0 function0M19969a2 = companion3.m19969a();
                            if (!(composer2.mo14945z() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.mo14943x()) {
                                composer2.mo14915R(function0M19969a2);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a2 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a2, measurePolicyM5080h2, companion3.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                            Function2 function2M19970b2 = companion3.m19970b();
                            if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                            function4.invoke(composer2, 0);
                            composer2.mo14926g();
                            boolean zM9618e = drawerState10.m9618e();
                            boolean zMo14938s = composer2.mo14938s(z11) | composer2.mo14935p(drawerState10) | composer2.mo14911N(coroutineScope6);
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14938s || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1

                                    /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1 */
                                    /* JADX INFO: loaded from: classes8.dex */
                                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                    @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1", m151441f = "Drawer.kt", m151442l = {542}, m151443m = "invokeSuspend")
                                    static final class C10571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                        /* JADX INFO: renamed from: l */
                                        int f13103l;

                                        /* JADX INFO: renamed from: m */
                                        final /* synthetic */ DrawerState f13104m;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        C10571(DrawerState drawerState, Continuation continuation) {
                                            super(2, continuation);
                                            this.f13104m = drawerState;
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Continuation create(Object obj, Continuation continuation) {
                                            return new C10571(this.f13104m, continuation);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                            return ((C10571) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object obj) {
                                            Object objF = IntrinsicsKt.m151432f();
                                            int i3 = this.f13103l;
                                            if (i3 == 0) {
                                                ResultKt.m150695b(obj);
                                                DrawerState drawerState = this.f13104m;
                                                this.f13103l = 1;
                                                if (drawerState.m9615b(this) == objF) {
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
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168179invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168179invoke() {
                                        if (z11 && ((Boolean) drawerState10.getAnchoredDraggableState().getConfirmValueChange().invoke(DrawerValue.Closed)).booleanValue()) {
                                            BuildersKt__Builders_commonKt.m158294d(coroutineScope6, null, null, new C10571(drawerState10, null), 3, null);
                                        }
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Function0 function0 = (Function0) objMo14909L3;
                            boolean zMo14939t = composer2.mo14939t(f11) | composer2.mo14935p(drawerState10);
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14939t || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                final float f14 = 0.0f;
                                objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$3$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Float invoke() {
                                        return Float.valueOf(DrawerKt.m9579p(f11, f14, drawerState10.m9619g()));
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            DrawerKt.m9569f(zM9618e, function0, (Function0) objMo14909L4, j115, composer2, 0);
                            final String strM10176a = Strings_androidKt.m10176a(Strings.INSTANCE.m10173e(), composer2, 6);
                            Density density2 = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                            Modifier modifierM5477w = SizeKt.m5477w(companion, density2.mo4394w(Constraints.m23520n(constraints)), density2.mo4394w(Constraints.m23519m(constraints)), density2.mo4394w(Constraints.m23518l(constraints)), density2.mo4394w(Constraints.m23517k(constraints)));
                            boolean zMo14935p2 = composer2.mo14935p(drawerState10);
                            Object objMo14909L5 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L5 == Composer.INSTANCE.m14946a()) {
                                objMo14909L5 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$5$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final long m9600b(Density density3) {
                                        return IntOffsetKt.m23610a(MathKt.m151831d(drawerState10.m9619g()), 0);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        return IntOffset.m23595b(m9600b((Density) obj));
                                    }
                                };
                                composer2.mo14902E(objMo14909L5);
                            }
                            Modifier modifierM5395m = PaddingKt.m5395m(OffsetKt.m5350a(modifierM5477w, (Function1) objMo14909L5), 0.0f, 0.0f, DrawerKt.f13014a, 0.0f, 11, null);
                            boolean zMo14935p3 = composer2.mo14935p(strM10176a) | composer2.mo14935p(drawerState10) | composer2.mo14911N(coroutineScope6);
                            Object objMo14909L6 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
                                objMo14909L6 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9601b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.m21891i0(semanticsPropertyReceiver, strM10176a);
                                        if (drawerState10.m9618e()) {
                                            final DrawerState drawerState11 = drawerState10;
                                            final CoroutineScope coroutineScope7 = coroutineScope6;
                                            SemanticsPropertiesKt.m21900n(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1.1

                                                /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1, reason: invalid class name */
                                                /* JADX INFO: loaded from: classes.dex */
                                                @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                                @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1", m151441f = "Drawer.kt", m151442l = {577}, m151443m = "invokeSuspend")
                                                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                    /* JADX INFO: renamed from: l */
                                                    int f13114l;

                                                    /* JADX INFO: renamed from: m */
                                                    final /* synthetic */ DrawerState f13115m;

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    AnonymousClass1(DrawerState drawerState, Continuation continuation) {
                                                        super(2, continuation);
                                                        this.f13115m = drawerState;
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Continuation create(Object obj, Continuation continuation) {
                                                        return new AnonymousClass1(this.f13115m, continuation);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                        return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Object invokeSuspend(Object obj) {
                                                        Object objF = IntrinsicsKt.m151432f();
                                                        int i3 = this.f13114l;
                                                        if (i3 == 0) {
                                                            ResultKt.m150695b(obj);
                                                            DrawerState drawerState = this.f13115m;
                                                            this.f13114l = 1;
                                                            if (drawerState.m9615b(this) == objF) {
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
                                                    if (((Boolean) drawerState11.getAnchoredDraggableState().getConfirmValueChange().invoke(DrawerValue.Closed)).booleanValue()) {
                                                        BuildersKt__Builders_commonKt.m158294d(coroutineScope7, null, null, new AnonymousClass1(drawerState11, null), 3, null);
                                                    }
                                                    return Boolean.TRUE;
                                                }
                                            }, 1, null);
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m9601b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L6);
                            }
                            SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM5395m, false, (Function1) objMo14909L6, 1, null), shape9, j116, j117, null, f13, ComposableLambdaKt.m16516e(-1941234439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$7
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9602b(Composer composer3, int i22) {
                                    if ((i22 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1941234439, i22, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:586)");
                                    }
                                    Modifier modifierM5460f = SizeKt.m5460f(Modifier.INSTANCE, 0.0f, 1, null);
                                    Function3 function6 = function5;
                                    MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer3, 0);
                                    int iM14891a3 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d3 = composer3.mo14923d();
                                    Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer3, modifierM5460f);
                                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a3 = companion4.m19969a();
                                    if (!(composer3.mo14945z() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.mo14943x()) {
                                        composer3.mo14915R(function0M19969a3);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a3 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a3, measurePolicyM5098a, companion4.m19971c());
                                    Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion4.m19973e());
                                    Function2 function2M19970b3 = companion4.m19970b();
                                    if (composerM15873a3.mo14943x() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                                        composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                                        composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                                    }
                                    Updater.m15877e(composerM15873a3, modifierM16934e3, companion4.m19972d());
                                    function6.invoke(ColumnScopeInstance.f7322a, composer3, 6);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9602b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 1572864, 16);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m9597b((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 3072, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    drawerState3 = drawerStateM9581r;
                    f5 = fM9561c;
                    z4 = z3;
                    j7 = jM9560b;
                    j8 = j6;
                    j9 = jM9562d;
                    shape3 = shapeM9563e;
                    modifier4 = modifier9;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9603b(Composer composer2, int i20) {
                            DrawerKt.m9568e(function3, modifier4, drawerState3, z4, shape3, f5, j7, j8, j9, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9603b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            f4 = f3;
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    i15 = i5;
                    if (composerMo14944y.mo14941v(j3)) {
                    }
                    i10 = i15 | i19;
                } else {
                    i15 = i5;
                }
                i10 = i15 | i19;
            } else {
                i10 = i5;
            }
            if ((i3 & 12582912) != 0) {
                if ((i4 & 128) == 0) {
                    i14 = 4194304;
                } else {
                    i14 = 4194304;
                }
                i10 |= i14;
            }
            if ((100663296 & i3) != 0) {
                if ((i4 & 256) == 0) {
                    i13 = 33554432;
                } else {
                    i13 = 33554432;
                }
                i10 |= i13;
            }
            if ((i4 & 512) != 0) {
                i10 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i11 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i11 = DriveFile.MODE_READ_ONLY;
                }
                i10 |= i11;
            }
            if ((306783379 & i10) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        drawerStateM9581r = m9581r(DrawerValue.Closed, null, composerMo14944y, 6, 2);
                        i10 &= -897;
                    } else {
                        drawerStateM9581r = drawerState2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                        i10 &= -57345;
                    } else {
                        shapeM9563e = shape2;
                    }
                    if (i8 != 0) {
                        fM9561c = DrawerDefaults.f13011a.m9561c();
                    } else {
                        fM9561c = f4;
                    }
                    if ((i4 & 64) != 0) {
                        jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                        i10 &= -3670017;
                    } else {
                        jM9560b = j3;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i10 >> 18) & 14);
                        i10 &= -29360129;
                    } else {
                        jM9434b = j4;
                    }
                    if ((i4 & 256) != 0) {
                        i12 = i10 & (-234881025);
                        j6 = jM9434b;
                        jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                    } else {
                        jM9562d = j5;
                        i12 = i10;
                        j6 = jM9434b;
                    }
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        drawerStateM9581r = m9581r(DrawerValue.Closed, null, composerMo14944y, 6, 2);
                        i10 &= -897;
                    } else {
                        drawerStateM9581r = drawerState2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                        i10 &= -57345;
                    } else {
                        shapeM9563e = shape2;
                    }
                    if (i8 != 0) {
                        fM9561c = DrawerDefaults.f13011a.m9561c();
                    } else {
                        fM9561c = f4;
                    }
                    if ((i4 & 64) != 0) {
                        jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                        i10 &= -3670017;
                    } else {
                        jM9560b = j3;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i10 >> 18) & 14);
                        i10 &= -29360129;
                    } else {
                        jM9434b = j4;
                    }
                    if ((i4 & 256) != 0) {
                        i12 = i10 & (-234881025);
                        j6 = jM9434b;
                        jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                    } else {
                        jM9562d = j5;
                        i12 = i10;
                        j6 = jM9434b;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1305806945, i12, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller6 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller6);
                    objMo14909L = compositionScopedCoroutineScopeCanceller6;
                }
                final CoroutineScope coroutineScope6 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                final DrawerState drawerState9 = drawerStateM9581r;
                final boolean z10 = z3;
                final long j115 = jM9562d;
                final Shape shape9 = shapeM9563e;
                final long j116 = jM9560b;
                final long j117 = j6;
                final float f11 = fM9561c;
                Modifier modifier10 = modifier3;
                BoxWithConstraintsKt.m5093a(SizeKt.m5460f(modifier3, 0.0f, 1, null), null, false, ComposableLambdaKt.m16516e(816674999, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9597b(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i20) {
                        int i21;
                        if ((i20 & 6) == 0) {
                            i21 = i20 | (composer2.mo14935p(boxWithConstraintsScope) ? 4 : 2);
                        } else {
                            i21 = i20;
                        }
                        if ((i21 & 19) == 18 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(816674999, i21, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:503)");
                        }
                        long constraints = boxWithConstraintsScope.getConstraints();
                        if (!Constraints.m23514h(constraints)) {
                            throw new IllegalStateException("Drawer shouldn't have infinite width");
                        }
                        final float f12 = -Constraints.m23518l(constraints);
                        final Density density = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                        boolean zMo14935p = composer2.mo14935p(drawerState9) | composer2.mo14935p(density) | composer2.mo14939t(f12);
                        final DrawerState drawerState10 = drawerState9;
                        Object objMo14909L2 = composer2.mo14909L();
                        final float f13 = 0.0f;
                        if (zMo14935p || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168178invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168178invoke() {
                                    drawerState10.m9620h(density);
                                    final float f14 = f12;
                                    final float f15 = f13;
                                    AnchoredDraggableState.m9067J(drawerState10.getAnchoredDraggableState(), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<DrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1$anchors$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9598b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                            draggableAnchorsConfig.m9545a(DrawerValue.Closed, f14);
                                            draggableAnchorsConfig.m9545a(DrawerValue.Open, f15);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m9598b((DraggableAnchorsConfig) obj);
                                            return Unit.f175455a;
                                        }
                                    }), null, 2, null);
                                }
                            };
                            composer2.mo14902E(objMo14909L2);
                        }
                        EffectsKt.m15222g((Function0) objMo14909L2, composer2, 0);
                        boolean z11 = composer2.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM9051e = AnchoredDraggableKt.m9051e(companion, drawerState9.getAnchoredDraggableState(), Orientation.Horizontal, z10, z11, null, false, 48, null);
                        final DrawerState drawerState11 = drawerState9;
                        final boolean z12 = z10;
                        final CoroutineScope coroutineScope7 = coroutineScope6;
                        long j118 = j115;
                        Shape shape10 = shape9;
                        long j119 = j116;
                        long j1110 = j117;
                        float f14 = f11;
                        Function2 function4 = function2;
                        final Function3 function5 = function3;
                        Alignment.Companion companion2 = Alignment.INSTANCE;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM9051e);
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
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                        Function2 function2M19970b = companion3.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion2.m16923o(), false);
                        int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, companion);
                        Function0 function0M19969a2 = companion3.m19969a();
                        if (!(composer2.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.mo14943x()) {
                            composer2.mo14915R(function0M19969a2);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a2 = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a2, measurePolicyM5080h2, companion3.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                        Function2 function2M19970b2 = companion3.m19970b();
                        if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                        function4.invoke(composer2, 0);
                        composer2.mo14926g();
                        boolean zM9618e = drawerState11.m9618e();
                        boolean zMo14938s = composer2.mo14938s(z12) | composer2.mo14935p(drawerState11) | composer2.mo14911N(coroutineScope7);
                        Object objMo14909L3 = composer2.mo14909L();
                        if (zMo14938s || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1

                                /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1 */
                                /* JADX INFO: loaded from: classes8.dex */
                                @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1", m151441f = "Drawer.kt", m151442l = {542}, m151443m = "invokeSuspend")
                                static final class C10571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                    /* JADX INFO: renamed from: l */
                                    int f13103l;

                                    /* JADX INFO: renamed from: m */
                                    final /* synthetic */ DrawerState f13104m;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    C10571(DrawerState drawerState, Continuation continuation) {
                                        super(2, continuation);
                                        this.f13104m = drawerState;
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Continuation create(Object obj, Continuation continuation) {
                                        return new C10571(this.f13104m, continuation);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                        return ((C10571) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        Object objF = IntrinsicsKt.m151432f();
                                        int i3 = this.f13103l;
                                        if (i3 == 0) {
                                            ResultKt.m150695b(obj);
                                            DrawerState drawerState = this.f13104m;
                                            this.f13103l = 1;
                                            if (drawerState.m9615b(this) == objF) {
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
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168179invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168179invoke() {
                                    if (z12 && ((Boolean) drawerState11.getAnchoredDraggableState().getConfirmValueChange().invoke(DrawerValue.Closed)).booleanValue()) {
                                        BuildersKt__Builders_commonKt.m158294d(coroutineScope7, null, null, new C10571(drawerState11, null), 3, null);
                                    }
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        Function0 function0 = (Function0) objMo14909L3;
                        boolean zMo14939t = composer2.mo14939t(f12) | composer2.mo14935p(drawerState11);
                        Object objMo14909L4 = composer2.mo14909L();
                        if (zMo14939t || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            final float f15 = 0.0f;
                            objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Float invoke() {
                                    return Float.valueOf(DrawerKt.m9579p(f12, f15, drawerState11.m9619g()));
                                }
                            };
                            composer2.mo14902E(objMo14909L4);
                        }
                        DrawerKt.m9569f(zM9618e, function0, (Function0) objMo14909L4, j118, composer2, 0);
                        final String strM10176a = Strings_androidKt.m10176a(Strings.INSTANCE.m10173e(), composer2, 6);
                        Density density2 = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                        Modifier modifierM5477w = SizeKt.m5477w(companion, density2.mo4394w(Constraints.m23520n(constraints)), density2.mo4394w(Constraints.m23519m(constraints)), density2.mo4394w(Constraints.m23518l(constraints)), density2.mo4394w(Constraints.m23517k(constraints)));
                        boolean zMo14935p2 = composer2.mo14935p(drawerState11);
                        Object objMo14909L5 = composer2.mo14909L();
                        if (zMo14935p2 || objMo14909L5 == Composer.INSTANCE.m14946a()) {
                            objMo14909L5 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$5$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final long m9600b(Density density3) {
                                    return IntOffsetKt.m23610a(MathKt.m151831d(drawerState11.m9619g()), 0);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    return IntOffset.m23595b(m9600b((Density) obj));
                                }
                            };
                            composer2.mo14902E(objMo14909L5);
                        }
                        Modifier modifierM5395m = PaddingKt.m5395m(OffsetKt.m5350a(modifierM5477w, (Function1) objMo14909L5), 0.0f, 0.0f, DrawerKt.f13014a, 0.0f, 11, null);
                        boolean zMo14935p3 = composer2.mo14935p(strM10176a) | composer2.mo14935p(drawerState11) | composer2.mo14911N(coroutineScope7);
                        Object objMo14909L6 = composer2.mo14909L();
                        if (zMo14935p3 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
                            objMo14909L6 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9601b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21891i0(semanticsPropertyReceiver, strM10176a);
                                    if (drawerState11.m9618e()) {
                                        final DrawerState drawerState12 = drawerState11;
                                        final CoroutineScope coroutineScope8 = coroutineScope7;
                                        SemanticsPropertiesKt.m21900n(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1.1

                                            /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1", m151441f = "Drawer.kt", m151442l = {577}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f13114l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ DrawerState f13115m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(DrawerState drawerState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f13115m = drawerState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f13115m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f13114l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        DrawerState drawerState = this.f13115m;
                                                        this.f13114l = 1;
                                                        if (drawerState.m9615b(this) == objF) {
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
                                                if (((Boolean) drawerState12.getAnchoredDraggableState().getConfirmValueChange().invoke(DrawerValue.Closed)).booleanValue()) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope8, null, null, new AnonymousClass1(drawerState12, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m9601b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L6);
                        }
                        SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM5395m, false, (Function1) objMo14909L6, 1, null), shape10, j119, j1110, null, f14, ComposableLambdaKt.m16516e(-1941234439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$7
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9602b(Composer composer3, int i22) {
                                if ((i22 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1941234439, i22, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:586)");
                                }
                                Modifier modifierM5460f = SizeKt.m5460f(Modifier.INSTANCE, 0.0f, 1, null);
                                Function3 function6 = function5;
                                MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer3, 0);
                                int iM14891a3 = ComposablesKt.m14891a(composer3, 0);
                                CompositionLocalMap compositionLocalMapMo14923d3 = composer3.mo14923d();
                                Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer3, modifierM5460f);
                                ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a3 = companion4.m19969a();
                                if (!(composer3.mo14945z() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer3.mo14928i();
                                if (composer3.mo14943x()) {
                                    composer3.mo14915R(function0M19969a3);
                                } else {
                                    composer3.mo14924e();
                                }
                                Composer composerM15873a3 = Updater.m15873a(composer3);
                                Updater.m15877e(composerM15873a3, measurePolicyM5098a, companion4.m19971c());
                                Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion4.m19973e());
                                Function2 function2M19970b3 = companion4.m19970b();
                                if (composerM15873a3.mo14943x() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                                    composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                                    composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                                }
                                Updater.m15877e(composerM15873a3, modifierM16934e3, companion4.m19972d());
                                function6.invoke(ColumnScopeInstance.f7322a, composer3, 6);
                                composer3.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9602b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 1572864, 16);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m9597b((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 3072, 6);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                drawerState3 = drawerStateM9581r;
                f5 = fM9561c;
                z4 = z3;
                j7 = jM9560b;
                j8 = j6;
                j9 = jM9562d;
                shape3 = shapeM9563e;
                modifier4 = modifier10;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        drawerStateM9581r = m9581r(DrawerValue.Closed, null, composerMo14944y, 6, 2);
                        i10 &= -897;
                    } else {
                        drawerStateM9581r = drawerState2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                        i10 &= -57345;
                    } else {
                        shapeM9563e = shape2;
                    }
                    if (i8 != 0) {
                        fM9561c = DrawerDefaults.f13011a.m9561c();
                    } else {
                        fM9561c = f4;
                    }
                    if ((i4 & 64) != 0) {
                        jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                        i10 &= -3670017;
                    } else {
                        jM9560b = j3;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i10 >> 18) & 14);
                        i10 &= -29360129;
                    } else {
                        jM9434b = j4;
                    }
                    if ((i4 & 256) != 0) {
                        i12 = i10 & (-234881025);
                        j6 = jM9434b;
                        jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                    } else {
                        jM9562d = j5;
                        i12 = i10;
                        j6 = jM9434b;
                    }
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        drawerStateM9581r = m9581r(DrawerValue.Closed, null, composerMo14944y, 6, 2);
                        i10 &= -897;
                    } else {
                        drawerStateM9581r = drawerState2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                        i10 &= -57345;
                    } else {
                        shapeM9563e = shape2;
                    }
                    if (i8 != 0) {
                        fM9561c = DrawerDefaults.f13011a.m9561c();
                    } else {
                        fM9561c = f4;
                    }
                    if ((i4 & 64) != 0) {
                        jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                        i10 &= -3670017;
                    } else {
                        jM9560b = j3;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i10 >> 18) & 14);
                        i10 &= -29360129;
                    } else {
                        jM9434b = j4;
                    }
                    if ((i4 & 256) != 0) {
                        i12 = i10 & (-234881025);
                        j6 = jM9434b;
                        jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                    } else {
                        jM9562d = j5;
                        i12 = i10;
                        j6 = jM9434b;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1305806945, i12, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller7 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller7);
                    objMo14909L = compositionScopedCoroutineScopeCanceller7;
                }
                final CoroutineScope coroutineScope7 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                final DrawerState drawerState10 = drawerStateM9581r;
                final boolean z11 = z3;
                final long j118 = jM9562d;
                final Shape shape10 = shapeM9563e;
                final long j119 = jM9560b;
                final long j1110 = j6;
                final float f12 = fM9561c;
                Modifier modifier11 = modifier3;
                BoxWithConstraintsKt.m5093a(SizeKt.m5460f(modifier3, 0.0f, 1, null), null, false, ComposableLambdaKt.m16516e(816674999, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9597b(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i20) {
                        int i21;
                        if ((i20 & 6) == 0) {
                            i21 = i20 | (composer2.mo14935p(boxWithConstraintsScope) ? 4 : 2);
                        } else {
                            i21 = i20;
                        }
                        if ((i21 & 19) == 18 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(816674999, i21, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:503)");
                        }
                        long constraints = boxWithConstraintsScope.getConstraints();
                        if (!Constraints.m23514h(constraints)) {
                            throw new IllegalStateException("Drawer shouldn't have infinite width");
                        }
                        final float f13 = -Constraints.m23518l(constraints);
                        final Density density = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                        boolean zMo14935p = composer2.mo14935p(drawerState10) | composer2.mo14935p(density) | composer2.mo14939t(f13);
                        final DrawerState drawerState11 = drawerState10;
                        Object objMo14909L2 = composer2.mo14909L();
                        final float f14 = 0.0f;
                        if (zMo14935p || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168178invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168178invoke() {
                                    drawerState11.m9620h(density);
                                    final float f15 = f13;
                                    final float f16 = f14;
                                    AnchoredDraggableState.m9067J(drawerState11.getAnchoredDraggableState(), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<DrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1$anchors$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9598b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                            draggableAnchorsConfig.m9545a(DrawerValue.Closed, f15);
                                            draggableAnchorsConfig.m9545a(DrawerValue.Open, f16);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m9598b((DraggableAnchorsConfig) obj);
                                            return Unit.f175455a;
                                        }
                                    }), null, 2, null);
                                }
                            };
                            composer2.mo14902E(objMo14909L2);
                        }
                        EffectsKt.m15222g((Function0) objMo14909L2, composer2, 0);
                        boolean z12 = composer2.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM9051e = AnchoredDraggableKt.m9051e(companion, drawerState10.getAnchoredDraggableState(), Orientation.Horizontal, z11, z12, null, false, 48, null);
                        final DrawerState drawerState12 = drawerState10;
                        final boolean z13 = z11;
                        final CoroutineScope coroutineScope8 = coroutineScope7;
                        long j1111 = j118;
                        Shape shape11 = shape10;
                        long j1112 = j119;
                        long j1113 = j1110;
                        float f15 = f12;
                        Function2 function4 = function2;
                        final Function3 function5 = function3;
                        Alignment.Companion companion2 = Alignment.INSTANCE;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM9051e);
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
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                        Function2 function2M19970b = companion3.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion2.m16923o(), false);
                        int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, companion);
                        Function0 function0M19969a2 = companion3.m19969a();
                        if (!(composer2.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.mo14943x()) {
                            composer2.mo14915R(function0M19969a2);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a2 = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a2, measurePolicyM5080h2, companion3.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                        Function2 function2M19970b2 = companion3.m19970b();
                        if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                        function4.invoke(composer2, 0);
                        composer2.mo14926g();
                        boolean zM9618e = drawerState12.m9618e();
                        boolean zMo14938s = composer2.mo14938s(z13) | composer2.mo14935p(drawerState12) | composer2.mo14911N(coroutineScope8);
                        Object objMo14909L3 = composer2.mo14909L();
                        if (zMo14938s || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1

                                /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1 */
                                /* JADX INFO: loaded from: classes8.dex */
                                @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1", m151441f = "Drawer.kt", m151442l = {542}, m151443m = "invokeSuspend")
                                static final class C10571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                    /* JADX INFO: renamed from: l */
                                    int f13103l;

                                    /* JADX INFO: renamed from: m */
                                    final /* synthetic */ DrawerState f13104m;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    C10571(DrawerState drawerState, Continuation continuation) {
                                        super(2, continuation);
                                        this.f13104m = drawerState;
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Continuation create(Object obj, Continuation continuation) {
                                        return new C10571(this.f13104m, continuation);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                        return ((C10571) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        Object objF = IntrinsicsKt.m151432f();
                                        int i3 = this.f13103l;
                                        if (i3 == 0) {
                                            ResultKt.m150695b(obj);
                                            DrawerState drawerState = this.f13104m;
                                            this.f13103l = 1;
                                            if (drawerState.m9615b(this) == objF) {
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
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168179invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168179invoke() {
                                    if (z13 && ((Boolean) drawerState12.getAnchoredDraggableState().getConfirmValueChange().invoke(DrawerValue.Closed)).booleanValue()) {
                                        BuildersKt__Builders_commonKt.m158294d(coroutineScope8, null, null, new C10571(drawerState12, null), 3, null);
                                    }
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        Function0 function0 = (Function0) objMo14909L3;
                        boolean zMo14939t = composer2.mo14939t(f13) | composer2.mo14935p(drawerState12);
                        Object objMo14909L4 = composer2.mo14909L();
                        if (zMo14939t || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            final float f16 = 0.0f;
                            objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Float invoke() {
                                    return Float.valueOf(DrawerKt.m9579p(f13, f16, drawerState12.m9619g()));
                                }
                            };
                            composer2.mo14902E(objMo14909L4);
                        }
                        DrawerKt.m9569f(zM9618e, function0, (Function0) objMo14909L4, j1111, composer2, 0);
                        final String strM10176a = Strings_androidKt.m10176a(Strings.INSTANCE.m10173e(), composer2, 6);
                        Density density2 = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                        Modifier modifierM5477w = SizeKt.m5477w(companion, density2.mo4394w(Constraints.m23520n(constraints)), density2.mo4394w(Constraints.m23519m(constraints)), density2.mo4394w(Constraints.m23518l(constraints)), density2.mo4394w(Constraints.m23517k(constraints)));
                        boolean zMo14935p2 = composer2.mo14935p(drawerState12);
                        Object objMo14909L5 = composer2.mo14909L();
                        if (zMo14935p2 || objMo14909L5 == Composer.INSTANCE.m14946a()) {
                            objMo14909L5 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$5$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final long m9600b(Density density3) {
                                    return IntOffsetKt.m23610a(MathKt.m151831d(drawerState12.m9619g()), 0);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    return IntOffset.m23595b(m9600b((Density) obj));
                                }
                            };
                            composer2.mo14902E(objMo14909L5);
                        }
                        Modifier modifierM5395m = PaddingKt.m5395m(OffsetKt.m5350a(modifierM5477w, (Function1) objMo14909L5), 0.0f, 0.0f, DrawerKt.f13014a, 0.0f, 11, null);
                        boolean zMo14935p3 = composer2.mo14935p(strM10176a) | composer2.mo14935p(drawerState12) | composer2.mo14911N(coroutineScope8);
                        Object objMo14909L6 = composer2.mo14909L();
                        if (zMo14935p3 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
                            objMo14909L6 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9601b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21891i0(semanticsPropertyReceiver, strM10176a);
                                    if (drawerState12.m9618e()) {
                                        final DrawerState drawerState13 = drawerState12;
                                        final CoroutineScope coroutineScope9 = coroutineScope8;
                                        SemanticsPropertiesKt.m21900n(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1.1

                                            /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1", m151441f = "Drawer.kt", m151442l = {577}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f13114l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ DrawerState f13115m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(DrawerState drawerState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f13115m = drawerState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f13115m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f13114l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        DrawerState drawerState = this.f13115m;
                                                        this.f13114l = 1;
                                                        if (drawerState.m9615b(this) == objF) {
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
                                                if (((Boolean) drawerState13.getAnchoredDraggableState().getConfirmValueChange().invoke(DrawerValue.Closed)).booleanValue()) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope9, null, null, new AnonymousClass1(drawerState13, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m9601b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L6);
                        }
                        SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM5395m, false, (Function1) objMo14909L6, 1, null), shape11, j1112, j1113, null, f15, ComposableLambdaKt.m16516e(-1941234439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$7
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9602b(Composer composer3, int i22) {
                                if ((i22 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1941234439, i22, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:586)");
                                }
                                Modifier modifierM5460f = SizeKt.m5460f(Modifier.INSTANCE, 0.0f, 1, null);
                                Function3 function6 = function5;
                                MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer3, 0);
                                int iM14891a3 = ComposablesKt.m14891a(composer3, 0);
                                CompositionLocalMap compositionLocalMapMo14923d3 = composer3.mo14923d();
                                Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer3, modifierM5460f);
                                ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a3 = companion4.m19969a();
                                if (!(composer3.mo14945z() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer3.mo14928i();
                                if (composer3.mo14943x()) {
                                    composer3.mo14915R(function0M19969a3);
                                } else {
                                    composer3.mo14924e();
                                }
                                Composer composerM15873a3 = Updater.m15873a(composer3);
                                Updater.m15877e(composerM15873a3, measurePolicyM5098a, companion4.m19971c());
                                Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion4.m19973e());
                                Function2 function2M19970b3 = companion4.m19970b();
                                if (composerM15873a3.mo14943x() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                                    composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                                    composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                                }
                                Updater.m15877e(composerM15873a3, modifierM16934e3, companion4.m19972d());
                                function6.invoke(ColumnScopeInstance.f7322a, composer3, 6);
                                composer3.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9602b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 1572864, 16);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m9597b((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 3072, 6);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                drawerState3 = drawerStateM9581r;
                f5 = fM9561c;
                z4 = z3;
                j7 = jM9560b;
                j8 = j6;
                j9 = jM9562d;
                shape3 = shapeM9563e;
                modifier4 = modifier11;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9603b(Composer composer2, int i20) {
                        DrawerKt.m9568e(function3, modifier4, drawerState3, z4, shape3, f5, j7, j8, j9, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9603b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        if ((i3 & 384) == 0) {
            if ((i4 & 4) == 0) {
                drawerState2 = drawerState;
                if (composerMo14944y.mo14935p(drawerState2)) {
                }
                i5 |= i18;
            } else {
                drawerState2 = drawerState;
            }
            i5 |= i18;
        } else {
            drawerState2 = drawerState;
        }
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                z3 = z2;
                if (composerMo14944y.mo14938s(z3)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    shape2 = shape;
                    if (composerMo14944y.mo14935p(shape2)) {
                        i16 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i16;
                } else {
                    shape2 = shape;
                }
                i16 = Segment.SIZE;
                i5 |= i16;
            } else {
                shape2 = shape;
            }
            i8 = i4 & 32;
            if (i8 != 0) {
                if ((196608 & i3) == 0) {
                    f4 = f3;
                    if (composerMo14944y.mo14939t(f4)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        i15 = i5;
                        if (composerMo14944y.mo14941v(j3)) {
                        }
                        i10 = i15 | i19;
                    } else {
                        i15 = i5;
                    }
                    i10 = i15 | i19;
                } else {
                    i10 = i5;
                }
                if ((i3 & 12582912) != 0) {
                    if ((i4 & 128) == 0) {
                        i14 = 4194304;
                    } else {
                        i14 = 4194304;
                    }
                    i10 |= i14;
                }
                if ((100663296 & i3) != 0) {
                    if ((i4 & 256) == 0) {
                        i13 = 33554432;
                    } else {
                        i13 = 33554432;
                    }
                    i10 |= i13;
                }
                if ((i4 & 512) != 0) {
                    i10 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i11 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i11 = DriveFile.MODE_READ_ONLY;
                    }
                    i10 |= i11;
                }
                if ((306783379 & i10) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 4) != 0) {
                            drawerStateM9581r = m9581r(DrawerValue.Closed, null, composerMo14944y, 6, 2);
                            i10 &= -897;
                        } else {
                            drawerStateM9581r = drawerState2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                            i10 &= -57345;
                        } else {
                            shapeM9563e = shape2;
                        }
                        if (i8 != 0) {
                            fM9561c = DrawerDefaults.f13011a.m9561c();
                        } else {
                            fM9561c = f4;
                        }
                        if ((i4 & 64) != 0) {
                            jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                            i10 &= -3670017;
                        } else {
                            jM9560b = j3;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i10 >> 18) & 14);
                            i10 &= -29360129;
                        } else {
                            jM9434b = j4;
                        }
                        if ((i4 & 256) != 0) {
                            i12 = i10 & (-234881025);
                            j6 = jM9434b;
                            jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                        } else {
                            jM9562d = j5;
                            i12 = i10;
                            j6 = jM9434b;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 4) != 0) {
                            drawerStateM9581r = m9581r(DrawerValue.Closed, null, composerMo14944y, 6, 2);
                            i10 &= -897;
                        } else {
                            drawerStateM9581r = drawerState2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                            i10 &= -57345;
                        } else {
                            shapeM9563e = shape2;
                        }
                        if (i8 != 0) {
                            fM9561c = DrawerDefaults.f13011a.m9561c();
                        } else {
                            fM9561c = f4;
                        }
                        if ((i4 & 64) != 0) {
                            jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                            i10 &= -3670017;
                        } else {
                            jM9560b = j3;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i10 >> 18) & 14);
                            i10 &= -29360129;
                        } else {
                            jM9434b = j4;
                        }
                        if ((i4 & 256) != 0) {
                            i12 = i10 & (-234881025);
                            j6 = jM9434b;
                            jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                        } else {
                            jM9562d = j5;
                            i12 = i10;
                            j6 = jM9434b;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1305806945, i12, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller8 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller8);
                        objMo14909L = compositionScopedCoroutineScopeCanceller8;
                    }
                    final CoroutineScope coroutineScope8 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    final DrawerState drawerState11 = drawerStateM9581r;
                    final boolean z12 = z3;
                    final long j1111 = jM9562d;
                    final Shape shape11 = shapeM9563e;
                    final long j1112 = jM9560b;
                    final long j1113 = j6;
                    final float f13 = fM9561c;
                    Modifier modifier12 = modifier3;
                    BoxWithConstraintsKt.m5093a(SizeKt.m5460f(modifier3, 0.0f, 1, null), null, false, ComposableLambdaKt.m16516e(816674999, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9597b(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i20) {
                            int i21;
                            if ((i20 & 6) == 0) {
                                i21 = i20 | (composer2.mo14935p(boxWithConstraintsScope) ? 4 : 2);
                            } else {
                                i21 = i20;
                            }
                            if ((i21 & 19) == 18 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(816674999, i21, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:503)");
                            }
                            long constraints = boxWithConstraintsScope.getConstraints();
                            if (!Constraints.m23514h(constraints)) {
                                throw new IllegalStateException("Drawer shouldn't have infinite width");
                            }
                            final float f14 = -Constraints.m23518l(constraints);
                            final Density density = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                            boolean zMo14935p = composer2.mo14935p(drawerState11) | composer2.mo14935p(density) | composer2.mo14939t(f14);
                            final DrawerState drawerState12 = drawerState11;
                            Object objMo14909L2 = composer2.mo14909L();
                            final float f15 = 0.0f;
                            if (zMo14935p || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168178invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168178invoke() {
                                        drawerState12.m9620h(density);
                                        final float f16 = f14;
                                        final float f17 = f15;
                                        AnchoredDraggableState.m9067J(drawerState12.getAnchoredDraggableState(), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<DrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1$anchors$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m9598b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                                draggableAnchorsConfig.m9545a(DrawerValue.Closed, f16);
                                                draggableAnchorsConfig.m9545a(DrawerValue.Open, f17);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m9598b((DraggableAnchorsConfig) obj);
                                                return Unit.f175455a;
                                            }
                                        }), null, 2, null);
                                    }
                                };
                                composer2.mo14902E(objMo14909L2);
                            }
                            EffectsKt.m15222g((Function0) objMo14909L2, composer2, 0);
                            boolean z13 = composer2.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM9051e = AnchoredDraggableKt.m9051e(companion, drawerState11.getAnchoredDraggableState(), Orientation.Horizontal, z12, z13, null, false, 48, null);
                            final DrawerState drawerState13 = drawerState11;
                            final boolean z14 = z12;
                            final CoroutineScope coroutineScope9 = coroutineScope8;
                            long j1114 = j1111;
                            Shape shape12 = shape11;
                            long j1115 = j1112;
                            long j1116 = j1113;
                            float f16 = f13;
                            Function2 function4 = function2;
                            final Function3 function5 = function3;
                            Alignment.Companion companion2 = Alignment.INSTANCE;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM9051e);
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
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                            Function2 function2M19970b = companion3.m19970b();
                            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion2.m16923o(), false);
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, companion);
                            Function0 function0M19969a2 = companion3.m19969a();
                            if (!(composer2.mo14945z() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.mo14943x()) {
                                composer2.mo14915R(function0M19969a2);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a2 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a2, measurePolicyM5080h2, companion3.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                            Function2 function2M19970b2 = companion3.m19970b();
                            if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                            function4.invoke(composer2, 0);
                            composer2.mo14926g();
                            boolean zM9618e = drawerState13.m9618e();
                            boolean zMo14938s = composer2.mo14938s(z14) | composer2.mo14935p(drawerState13) | composer2.mo14911N(coroutineScope9);
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14938s || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1

                                    /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1 */
                                    /* JADX INFO: loaded from: classes8.dex */
                                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                    @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1", m151441f = "Drawer.kt", m151442l = {542}, m151443m = "invokeSuspend")
                                    static final class C10571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                        /* JADX INFO: renamed from: l */
                                        int f13103l;

                                        /* JADX INFO: renamed from: m */
                                        final /* synthetic */ DrawerState f13104m;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        C10571(DrawerState drawerState, Continuation continuation) {
                                            super(2, continuation);
                                            this.f13104m = drawerState;
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Continuation create(Object obj, Continuation continuation) {
                                            return new C10571(this.f13104m, continuation);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                            return ((C10571) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object obj) {
                                            Object objF = IntrinsicsKt.m151432f();
                                            int i3 = this.f13103l;
                                            if (i3 == 0) {
                                                ResultKt.m150695b(obj);
                                                DrawerState drawerState = this.f13104m;
                                                this.f13103l = 1;
                                                if (drawerState.m9615b(this) == objF) {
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
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168179invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168179invoke() {
                                        if (z14 && ((Boolean) drawerState13.getAnchoredDraggableState().getConfirmValueChange().invoke(DrawerValue.Closed)).booleanValue()) {
                                            BuildersKt__Builders_commonKt.m158294d(coroutineScope9, null, null, new C10571(drawerState13, null), 3, null);
                                        }
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Function0 function0 = (Function0) objMo14909L3;
                            boolean zMo14939t = composer2.mo14939t(f14) | composer2.mo14935p(drawerState13);
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14939t || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                final float f17 = 0.0f;
                                objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$3$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Float invoke() {
                                        return Float.valueOf(DrawerKt.m9579p(f14, f17, drawerState13.m9619g()));
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            DrawerKt.m9569f(zM9618e, function0, (Function0) objMo14909L4, j1114, composer2, 0);
                            final String strM10176a = Strings_androidKt.m10176a(Strings.INSTANCE.m10173e(), composer2, 6);
                            Density density2 = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                            Modifier modifierM5477w = SizeKt.m5477w(companion, density2.mo4394w(Constraints.m23520n(constraints)), density2.mo4394w(Constraints.m23519m(constraints)), density2.mo4394w(Constraints.m23518l(constraints)), density2.mo4394w(Constraints.m23517k(constraints)));
                            boolean zMo14935p2 = composer2.mo14935p(drawerState13);
                            Object objMo14909L5 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L5 == Composer.INSTANCE.m14946a()) {
                                objMo14909L5 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$5$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final long m9600b(Density density3) {
                                        return IntOffsetKt.m23610a(MathKt.m151831d(drawerState13.m9619g()), 0);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        return IntOffset.m23595b(m9600b((Density) obj));
                                    }
                                };
                                composer2.mo14902E(objMo14909L5);
                            }
                            Modifier modifierM5395m = PaddingKt.m5395m(OffsetKt.m5350a(modifierM5477w, (Function1) objMo14909L5), 0.0f, 0.0f, DrawerKt.f13014a, 0.0f, 11, null);
                            boolean zMo14935p3 = composer2.mo14935p(strM10176a) | composer2.mo14935p(drawerState13) | composer2.mo14911N(coroutineScope9);
                            Object objMo14909L6 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
                                objMo14909L6 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9601b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.m21891i0(semanticsPropertyReceiver, strM10176a);
                                        if (drawerState13.m9618e()) {
                                            final DrawerState drawerState14 = drawerState13;
                                            final CoroutineScope coroutineScope10 = coroutineScope9;
                                            SemanticsPropertiesKt.m21900n(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1.1

                                                /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1, reason: invalid class name */
                                                /* JADX INFO: loaded from: classes.dex */
                                                @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                                @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1", m151441f = "Drawer.kt", m151442l = {577}, m151443m = "invokeSuspend")
                                                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                    /* JADX INFO: renamed from: l */
                                                    int f13114l;

                                                    /* JADX INFO: renamed from: m */
                                                    final /* synthetic */ DrawerState f13115m;

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    AnonymousClass1(DrawerState drawerState, Continuation continuation) {
                                                        super(2, continuation);
                                                        this.f13115m = drawerState;
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Continuation create(Object obj, Continuation continuation) {
                                                        return new AnonymousClass1(this.f13115m, continuation);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                        return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Object invokeSuspend(Object obj) {
                                                        Object objF = IntrinsicsKt.m151432f();
                                                        int i3 = this.f13114l;
                                                        if (i3 == 0) {
                                                            ResultKt.m150695b(obj);
                                                            DrawerState drawerState = this.f13115m;
                                                            this.f13114l = 1;
                                                            if (drawerState.m9615b(this) == objF) {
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
                                                    if (((Boolean) drawerState14.getAnchoredDraggableState().getConfirmValueChange().invoke(DrawerValue.Closed)).booleanValue()) {
                                                        BuildersKt__Builders_commonKt.m158294d(coroutineScope10, null, null, new AnonymousClass1(drawerState14, null), 3, null);
                                                    }
                                                    return Boolean.TRUE;
                                                }
                                            }, 1, null);
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m9601b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L6);
                            }
                            SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM5395m, false, (Function1) objMo14909L6, 1, null), shape12, j1115, j1116, null, f16, ComposableLambdaKt.m16516e(-1941234439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$7
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9602b(Composer composer3, int i22) {
                                    if ((i22 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1941234439, i22, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:586)");
                                    }
                                    Modifier modifierM5460f = SizeKt.m5460f(Modifier.INSTANCE, 0.0f, 1, null);
                                    Function3 function6 = function5;
                                    MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer3, 0);
                                    int iM14891a3 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d3 = composer3.mo14923d();
                                    Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer3, modifierM5460f);
                                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a3 = companion4.m19969a();
                                    if (!(composer3.mo14945z() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.mo14943x()) {
                                        composer3.mo14915R(function0M19969a3);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a3 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a3, measurePolicyM5098a, companion4.m19971c());
                                    Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion4.m19973e());
                                    Function2 function2M19970b3 = companion4.m19970b();
                                    if (composerM15873a3.mo14943x() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                                        composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                                        composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                                    }
                                    Updater.m15877e(composerM15873a3, modifierM16934e3, companion4.m19972d());
                                    function6.invoke(ColumnScopeInstance.f7322a, composer3, 6);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9602b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 1572864, 16);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m9597b((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 3072, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    drawerState3 = drawerStateM9581r;
                    f5 = fM9561c;
                    z4 = z3;
                    j7 = jM9560b;
                    j8 = j6;
                    j9 = jM9562d;
                    shape3 = shapeM9563e;
                    modifier4 = modifier12;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 4) != 0) {
                            drawerStateM9581r = m9581r(DrawerValue.Closed, null, composerMo14944y, 6, 2);
                            i10 &= -897;
                        } else {
                            drawerStateM9581r = drawerState2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                            i10 &= -57345;
                        } else {
                            shapeM9563e = shape2;
                        }
                        if (i8 != 0) {
                            fM9561c = DrawerDefaults.f13011a.m9561c();
                        } else {
                            fM9561c = f4;
                        }
                        if ((i4 & 64) != 0) {
                            jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                            i10 &= -3670017;
                        } else {
                            jM9560b = j3;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i10 >> 18) & 14);
                            i10 &= -29360129;
                        } else {
                            jM9434b = j4;
                        }
                        if ((i4 & 256) != 0) {
                            i12 = i10 & (-234881025);
                            j6 = jM9434b;
                            jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                        } else {
                            jM9562d = j5;
                            i12 = i10;
                            j6 = jM9434b;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 4) != 0) {
                            drawerStateM9581r = m9581r(DrawerValue.Closed, null, composerMo14944y, 6, 2);
                            i10 &= -897;
                        } else {
                            drawerStateM9581r = drawerState2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                            i10 &= -57345;
                        } else {
                            shapeM9563e = shape2;
                        }
                        if (i8 != 0) {
                            fM9561c = DrawerDefaults.f13011a.m9561c();
                        } else {
                            fM9561c = f4;
                        }
                        if ((i4 & 64) != 0) {
                            jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                            i10 &= -3670017;
                        } else {
                            jM9560b = j3;
                        }
                        if ((i4 & 128) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i10 >> 18) & 14);
                            i10 &= -29360129;
                        } else {
                            jM9434b = j4;
                        }
                        if ((i4 & 256) != 0) {
                            i12 = i10 & (-234881025);
                            j6 = jM9434b;
                            jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                        } else {
                            jM9562d = j5;
                            i12 = i10;
                            j6 = jM9434b;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1305806945, i12, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller9 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller9);
                        objMo14909L = compositionScopedCoroutineScopeCanceller9;
                    }
                    final CoroutineScope coroutineScope9 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    final DrawerState drawerState12 = drawerStateM9581r;
                    final boolean z13 = z3;
                    final long j1114 = jM9562d;
                    final Shape shape12 = shapeM9563e;
                    final long j1115 = jM9560b;
                    final long j1116 = j6;
                    final float f14 = fM9561c;
                    Modifier modifier13 = modifier3;
                    BoxWithConstraintsKt.m5093a(SizeKt.m5460f(modifier3, 0.0f, 1, null), null, false, ComposableLambdaKt.m16516e(816674999, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9597b(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i20) {
                            int i21;
                            if ((i20 & 6) == 0) {
                                i21 = i20 | (composer2.mo14935p(boxWithConstraintsScope) ? 4 : 2);
                            } else {
                                i21 = i20;
                            }
                            if ((i21 & 19) == 18 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(816674999, i21, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:503)");
                            }
                            long constraints = boxWithConstraintsScope.getConstraints();
                            if (!Constraints.m23514h(constraints)) {
                                throw new IllegalStateException("Drawer shouldn't have infinite width");
                            }
                            final float f15 = -Constraints.m23518l(constraints);
                            final Density density = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                            boolean zMo14935p = composer2.mo14935p(drawerState12) | composer2.mo14935p(density) | composer2.mo14939t(f15);
                            final DrawerState drawerState13 = drawerState12;
                            Object objMo14909L2 = composer2.mo14909L();
                            final float f16 = 0.0f;
                            if (zMo14935p || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168178invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168178invoke() {
                                        drawerState13.m9620h(density);
                                        final float f17 = f15;
                                        final float f18 = f16;
                                        AnchoredDraggableState.m9067J(drawerState13.getAnchoredDraggableState(), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<DrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1$anchors$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m9598b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                                draggableAnchorsConfig.m9545a(DrawerValue.Closed, f17);
                                                draggableAnchorsConfig.m9545a(DrawerValue.Open, f18);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m9598b((DraggableAnchorsConfig) obj);
                                                return Unit.f175455a;
                                            }
                                        }), null, 2, null);
                                    }
                                };
                                composer2.mo14902E(objMo14909L2);
                            }
                            EffectsKt.m15222g((Function0) objMo14909L2, composer2, 0);
                            boolean z14 = composer2.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM9051e = AnchoredDraggableKt.m9051e(companion, drawerState12.getAnchoredDraggableState(), Orientation.Horizontal, z13, z14, null, false, 48, null);
                            final DrawerState drawerState14 = drawerState12;
                            final boolean z15 = z13;
                            final CoroutineScope coroutineScope10 = coroutineScope9;
                            long j1117 = j1114;
                            Shape shape13 = shape12;
                            long j1118 = j1115;
                            long j1119 = j1116;
                            float f17 = f14;
                            Function2 function4 = function2;
                            final Function3 function5 = function3;
                            Alignment.Companion companion2 = Alignment.INSTANCE;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM9051e);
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
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                            Function2 function2M19970b = companion3.m19970b();
                            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion2.m16923o(), false);
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, companion);
                            Function0 function0M19969a2 = companion3.m19969a();
                            if (!(composer2.mo14945z() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.mo14943x()) {
                                composer2.mo14915R(function0M19969a2);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a2 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a2, measurePolicyM5080h2, companion3.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                            Function2 function2M19970b2 = companion3.m19970b();
                            if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                            function4.invoke(composer2, 0);
                            composer2.mo14926g();
                            boolean zM9618e = drawerState14.m9618e();
                            boolean zMo14938s = composer2.mo14938s(z15) | composer2.mo14935p(drawerState14) | composer2.mo14911N(coroutineScope10);
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14938s || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1

                                    /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1 */
                                    /* JADX INFO: loaded from: classes8.dex */
                                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                    @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1", m151441f = "Drawer.kt", m151442l = {542}, m151443m = "invokeSuspend")
                                    static final class C10571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                        /* JADX INFO: renamed from: l */
                                        int f13103l;

                                        /* JADX INFO: renamed from: m */
                                        final /* synthetic */ DrawerState f13104m;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        C10571(DrawerState drawerState, Continuation continuation) {
                                            super(2, continuation);
                                            this.f13104m = drawerState;
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Continuation create(Object obj, Continuation continuation) {
                                            return new C10571(this.f13104m, continuation);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                            return ((C10571) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object obj) {
                                            Object objF = IntrinsicsKt.m151432f();
                                            int i3 = this.f13103l;
                                            if (i3 == 0) {
                                                ResultKt.m150695b(obj);
                                                DrawerState drawerState = this.f13104m;
                                                this.f13103l = 1;
                                                if (drawerState.m9615b(this) == objF) {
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
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168179invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168179invoke() {
                                        if (z15 && ((Boolean) drawerState14.getAnchoredDraggableState().getConfirmValueChange().invoke(DrawerValue.Closed)).booleanValue()) {
                                            BuildersKt__Builders_commonKt.m158294d(coroutineScope10, null, null, new C10571(drawerState14, null), 3, null);
                                        }
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Function0 function0 = (Function0) objMo14909L3;
                            boolean zMo14939t = composer2.mo14939t(f15) | composer2.mo14935p(drawerState14);
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14939t || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                final float f18 = 0.0f;
                                objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$3$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Float invoke() {
                                        return Float.valueOf(DrawerKt.m9579p(f15, f18, drawerState14.m9619g()));
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            DrawerKt.m9569f(zM9618e, function0, (Function0) objMo14909L4, j1117, composer2, 0);
                            final String strM10176a = Strings_androidKt.m10176a(Strings.INSTANCE.m10173e(), composer2, 6);
                            Density density2 = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                            Modifier modifierM5477w = SizeKt.m5477w(companion, density2.mo4394w(Constraints.m23520n(constraints)), density2.mo4394w(Constraints.m23519m(constraints)), density2.mo4394w(Constraints.m23518l(constraints)), density2.mo4394w(Constraints.m23517k(constraints)));
                            boolean zMo14935p2 = composer2.mo14935p(drawerState14);
                            Object objMo14909L5 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L5 == Composer.INSTANCE.m14946a()) {
                                objMo14909L5 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$5$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final long m9600b(Density density3) {
                                        return IntOffsetKt.m23610a(MathKt.m151831d(drawerState14.m9619g()), 0);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        return IntOffset.m23595b(m9600b((Density) obj));
                                    }
                                };
                                composer2.mo14902E(objMo14909L5);
                            }
                            Modifier modifierM5395m = PaddingKt.m5395m(OffsetKt.m5350a(modifierM5477w, (Function1) objMo14909L5), 0.0f, 0.0f, DrawerKt.f13014a, 0.0f, 11, null);
                            boolean zMo14935p3 = composer2.mo14935p(strM10176a) | composer2.mo14935p(drawerState14) | composer2.mo14911N(coroutineScope10);
                            Object objMo14909L6 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
                                objMo14909L6 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9601b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.m21891i0(semanticsPropertyReceiver, strM10176a);
                                        if (drawerState14.m9618e()) {
                                            final DrawerState drawerState15 = drawerState14;
                                            final CoroutineScope coroutineScope11 = coroutineScope10;
                                            SemanticsPropertiesKt.m21900n(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1.1

                                                /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1, reason: invalid class name */
                                                /* JADX INFO: loaded from: classes.dex */
                                                @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                                @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1", m151441f = "Drawer.kt", m151442l = {577}, m151443m = "invokeSuspend")
                                                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                    /* JADX INFO: renamed from: l */
                                                    int f13114l;

                                                    /* JADX INFO: renamed from: m */
                                                    final /* synthetic */ DrawerState f13115m;

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    AnonymousClass1(DrawerState drawerState, Continuation continuation) {
                                                        super(2, continuation);
                                                        this.f13115m = drawerState;
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Continuation create(Object obj, Continuation continuation) {
                                                        return new AnonymousClass1(this.f13115m, continuation);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                        return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Object invokeSuspend(Object obj) {
                                                        Object objF = IntrinsicsKt.m151432f();
                                                        int i3 = this.f13114l;
                                                        if (i3 == 0) {
                                                            ResultKt.m150695b(obj);
                                                            DrawerState drawerState = this.f13115m;
                                                            this.f13114l = 1;
                                                            if (drawerState.m9615b(this) == objF) {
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
                                                    if (((Boolean) drawerState15.getAnchoredDraggableState().getConfirmValueChange().invoke(DrawerValue.Closed)).booleanValue()) {
                                                        BuildersKt__Builders_commonKt.m158294d(coroutineScope11, null, null, new AnonymousClass1(drawerState15, null), 3, null);
                                                    }
                                                    return Boolean.TRUE;
                                                }
                                            }, 1, null);
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m9601b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L6);
                            }
                            SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM5395m, false, (Function1) objMo14909L6, 1, null), shape13, j1118, j1119, null, f17, ComposableLambdaKt.m16516e(-1941234439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$7
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9602b(Composer composer3, int i22) {
                                    if ((i22 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1941234439, i22, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:586)");
                                    }
                                    Modifier modifierM5460f = SizeKt.m5460f(Modifier.INSTANCE, 0.0f, 1, null);
                                    Function3 function6 = function5;
                                    MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer3, 0);
                                    int iM14891a3 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d3 = composer3.mo14923d();
                                    Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer3, modifierM5460f);
                                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a3 = companion4.m19969a();
                                    if (!(composer3.mo14945z() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.mo14943x()) {
                                        composer3.mo14915R(function0M19969a3);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a3 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a3, measurePolicyM5098a, companion4.m19971c());
                                    Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion4.m19973e());
                                    Function2 function2M19970b3 = companion4.m19970b();
                                    if (composerM15873a3.mo14943x() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                                        composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                                        composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                                    }
                                    Updater.m15877e(composerM15873a3, modifierM16934e3, companion4.m19972d());
                                    function6.invoke(ColumnScopeInstance.f7322a, composer3, 6);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9602b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 1572864, 16);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m9597b((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 3072, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    drawerState3 = drawerStateM9581r;
                    f5 = fM9561c;
                    z4 = z3;
                    j7 = jM9560b;
                    j8 = j6;
                    j9 = jM9562d;
                    shape3 = shapeM9563e;
                    modifier4 = modifier13;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9603b(Composer composer2, int i20) {
                            DrawerKt.m9568e(function3, modifier4, drawerState3, z4, shape3, f5, j7, j8, j9, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9603b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            f4 = f3;
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    i15 = i5;
                    if (composerMo14944y.mo14941v(j3)) {
                    }
                    i10 = i15 | i19;
                } else {
                    i15 = i5;
                }
                i10 = i15 | i19;
            } else {
                i10 = i5;
            }
            if ((i3 & 12582912) != 0) {
                if ((i4 & 128) == 0) {
                    i14 = 4194304;
                } else {
                    i14 = 4194304;
                }
                i10 |= i14;
            }
            if ((100663296 & i3) != 0) {
                if ((i4 & 256) == 0) {
                    i13 = 33554432;
                } else {
                    i13 = 33554432;
                }
                i10 |= i13;
            }
            if ((i4 & 512) != 0) {
                i10 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i11 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i11 = DriveFile.MODE_READ_ONLY;
                }
                i10 |= i11;
            }
            if ((306783379 & i10) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        drawerStateM9581r = m9581r(DrawerValue.Closed, null, composerMo14944y, 6, 2);
                        i10 &= -897;
                    } else {
                        drawerStateM9581r = drawerState2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                        i10 &= -57345;
                    } else {
                        shapeM9563e = shape2;
                    }
                    if (i8 != 0) {
                        fM9561c = DrawerDefaults.f13011a.m9561c();
                    } else {
                        fM9561c = f4;
                    }
                    if ((i4 & 64) != 0) {
                        jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                        i10 &= -3670017;
                    } else {
                        jM9560b = j3;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i10 >> 18) & 14);
                        i10 &= -29360129;
                    } else {
                        jM9434b = j4;
                    }
                    if ((i4 & 256) != 0) {
                        i12 = i10 & (-234881025);
                        j6 = jM9434b;
                        jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                    } else {
                        jM9562d = j5;
                        i12 = i10;
                        j6 = jM9434b;
                    }
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        drawerStateM9581r = m9581r(DrawerValue.Closed, null, composerMo14944y, 6, 2);
                        i10 &= -897;
                    } else {
                        drawerStateM9581r = drawerState2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                        i10 &= -57345;
                    } else {
                        shapeM9563e = shape2;
                    }
                    if (i8 != 0) {
                        fM9561c = DrawerDefaults.f13011a.m9561c();
                    } else {
                        fM9561c = f4;
                    }
                    if ((i4 & 64) != 0) {
                        jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                        i10 &= -3670017;
                    } else {
                        jM9560b = j3;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i10 >> 18) & 14);
                        i10 &= -29360129;
                    } else {
                        jM9434b = j4;
                    }
                    if ((i4 & 256) != 0) {
                        i12 = i10 & (-234881025);
                        j6 = jM9434b;
                        jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                    } else {
                        jM9562d = j5;
                        i12 = i10;
                        j6 = jM9434b;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1305806945, i12, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller10 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller10);
                    objMo14909L = compositionScopedCoroutineScopeCanceller10;
                }
                final CoroutineScope coroutineScope10 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                final DrawerState drawerState13 = drawerStateM9581r;
                final boolean z14 = z3;
                final long j1117 = jM9562d;
                final Shape shape13 = shapeM9563e;
                final long j1118 = jM9560b;
                final long j1119 = j6;
                final float f15 = fM9561c;
                Modifier modifier14 = modifier3;
                BoxWithConstraintsKt.m5093a(SizeKt.m5460f(modifier3, 0.0f, 1, null), null, false, ComposableLambdaKt.m16516e(816674999, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9597b(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i20) {
                        int i21;
                        if ((i20 & 6) == 0) {
                            i21 = i20 | (composer2.mo14935p(boxWithConstraintsScope) ? 4 : 2);
                        } else {
                            i21 = i20;
                        }
                        if ((i21 & 19) == 18 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(816674999, i21, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:503)");
                        }
                        long constraints = boxWithConstraintsScope.getConstraints();
                        if (!Constraints.m23514h(constraints)) {
                            throw new IllegalStateException("Drawer shouldn't have infinite width");
                        }
                        final float f16 = -Constraints.m23518l(constraints);
                        final Density density = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                        boolean zMo14935p = composer2.mo14935p(drawerState13) | composer2.mo14935p(density) | composer2.mo14939t(f16);
                        final DrawerState drawerState14 = drawerState13;
                        Object objMo14909L2 = composer2.mo14909L();
                        final float f17 = 0.0f;
                        if (zMo14935p || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168178invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168178invoke() {
                                    drawerState14.m9620h(density);
                                    final float f18 = f16;
                                    final float f19 = f17;
                                    AnchoredDraggableState.m9067J(drawerState14.getAnchoredDraggableState(), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<DrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1$anchors$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9598b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                            draggableAnchorsConfig.m9545a(DrawerValue.Closed, f18);
                                            draggableAnchorsConfig.m9545a(DrawerValue.Open, f19);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m9598b((DraggableAnchorsConfig) obj);
                                            return Unit.f175455a;
                                        }
                                    }), null, 2, null);
                                }
                            };
                            composer2.mo14902E(objMo14909L2);
                        }
                        EffectsKt.m15222g((Function0) objMo14909L2, composer2, 0);
                        boolean z15 = composer2.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM9051e = AnchoredDraggableKt.m9051e(companion, drawerState13.getAnchoredDraggableState(), Orientation.Horizontal, z14, z15, null, false, 48, null);
                        final DrawerState drawerState15 = drawerState13;
                        final boolean z16 = z14;
                        final CoroutineScope coroutineScope11 = coroutineScope10;
                        long j11110 = j1117;
                        Shape shape14 = shape13;
                        long j11111 = j1118;
                        long j11112 = j1119;
                        float f18 = f15;
                        Function2 function4 = function2;
                        final Function3 function5 = function3;
                        Alignment.Companion companion2 = Alignment.INSTANCE;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM9051e);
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
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                        Function2 function2M19970b = companion3.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion2.m16923o(), false);
                        int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, companion);
                        Function0 function0M19969a2 = companion3.m19969a();
                        if (!(composer2.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.mo14943x()) {
                            composer2.mo14915R(function0M19969a2);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a2 = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a2, measurePolicyM5080h2, companion3.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                        Function2 function2M19970b2 = companion3.m19970b();
                        if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                        function4.invoke(composer2, 0);
                        composer2.mo14926g();
                        boolean zM9618e = drawerState15.m9618e();
                        boolean zMo14938s = composer2.mo14938s(z16) | composer2.mo14935p(drawerState15) | composer2.mo14911N(coroutineScope11);
                        Object objMo14909L3 = composer2.mo14909L();
                        if (zMo14938s || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1

                                /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1 */
                                /* JADX INFO: loaded from: classes8.dex */
                                @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1", m151441f = "Drawer.kt", m151442l = {542}, m151443m = "invokeSuspend")
                                static final class C10571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                    /* JADX INFO: renamed from: l */
                                    int f13103l;

                                    /* JADX INFO: renamed from: m */
                                    final /* synthetic */ DrawerState f13104m;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    C10571(DrawerState drawerState, Continuation continuation) {
                                        super(2, continuation);
                                        this.f13104m = drawerState;
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Continuation create(Object obj, Continuation continuation) {
                                        return new C10571(this.f13104m, continuation);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                        return ((C10571) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        Object objF = IntrinsicsKt.m151432f();
                                        int i3 = this.f13103l;
                                        if (i3 == 0) {
                                            ResultKt.m150695b(obj);
                                            DrawerState drawerState = this.f13104m;
                                            this.f13103l = 1;
                                            if (drawerState.m9615b(this) == objF) {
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
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168179invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168179invoke() {
                                    if (z16 && ((Boolean) drawerState15.getAnchoredDraggableState().getConfirmValueChange().invoke(DrawerValue.Closed)).booleanValue()) {
                                        BuildersKt__Builders_commonKt.m158294d(coroutineScope11, null, null, new C10571(drawerState15, null), 3, null);
                                    }
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        Function0 function0 = (Function0) objMo14909L3;
                        boolean zMo14939t = composer2.mo14939t(f16) | composer2.mo14935p(drawerState15);
                        Object objMo14909L4 = composer2.mo14909L();
                        if (zMo14939t || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            final float f19 = 0.0f;
                            objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Float invoke() {
                                    return Float.valueOf(DrawerKt.m9579p(f16, f19, drawerState15.m9619g()));
                                }
                            };
                            composer2.mo14902E(objMo14909L4);
                        }
                        DrawerKt.m9569f(zM9618e, function0, (Function0) objMo14909L4, j11110, composer2, 0);
                        final String strM10176a = Strings_androidKt.m10176a(Strings.INSTANCE.m10173e(), composer2, 6);
                        Density density2 = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                        Modifier modifierM5477w = SizeKt.m5477w(companion, density2.mo4394w(Constraints.m23520n(constraints)), density2.mo4394w(Constraints.m23519m(constraints)), density2.mo4394w(Constraints.m23518l(constraints)), density2.mo4394w(Constraints.m23517k(constraints)));
                        boolean zMo14935p2 = composer2.mo14935p(drawerState15);
                        Object objMo14909L5 = composer2.mo14909L();
                        if (zMo14935p2 || objMo14909L5 == Composer.INSTANCE.m14946a()) {
                            objMo14909L5 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$5$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final long m9600b(Density density3) {
                                    return IntOffsetKt.m23610a(MathKt.m151831d(drawerState15.m9619g()), 0);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    return IntOffset.m23595b(m9600b((Density) obj));
                                }
                            };
                            composer2.mo14902E(objMo14909L5);
                        }
                        Modifier modifierM5395m = PaddingKt.m5395m(OffsetKt.m5350a(modifierM5477w, (Function1) objMo14909L5), 0.0f, 0.0f, DrawerKt.f13014a, 0.0f, 11, null);
                        boolean zMo14935p3 = composer2.mo14935p(strM10176a) | composer2.mo14935p(drawerState15) | composer2.mo14911N(coroutineScope11);
                        Object objMo14909L6 = composer2.mo14909L();
                        if (zMo14935p3 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
                            objMo14909L6 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9601b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21891i0(semanticsPropertyReceiver, strM10176a);
                                    if (drawerState15.m9618e()) {
                                        final DrawerState drawerState16 = drawerState15;
                                        final CoroutineScope coroutineScope12 = coroutineScope11;
                                        SemanticsPropertiesKt.m21900n(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1.1

                                            /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1", m151441f = "Drawer.kt", m151442l = {577}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f13114l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ DrawerState f13115m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(DrawerState drawerState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f13115m = drawerState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f13115m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f13114l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        DrawerState drawerState = this.f13115m;
                                                        this.f13114l = 1;
                                                        if (drawerState.m9615b(this) == objF) {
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
                                                if (((Boolean) drawerState16.getAnchoredDraggableState().getConfirmValueChange().invoke(DrawerValue.Closed)).booleanValue()) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope12, null, null, new AnonymousClass1(drawerState16, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m9601b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L6);
                        }
                        SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM5395m, false, (Function1) objMo14909L6, 1, null), shape14, j11111, j11112, null, f18, ComposableLambdaKt.m16516e(-1941234439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$7
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9602b(Composer composer3, int i22) {
                                if ((i22 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1941234439, i22, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:586)");
                                }
                                Modifier modifierM5460f = SizeKt.m5460f(Modifier.INSTANCE, 0.0f, 1, null);
                                Function3 function6 = function5;
                                MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer3, 0);
                                int iM14891a3 = ComposablesKt.m14891a(composer3, 0);
                                CompositionLocalMap compositionLocalMapMo14923d3 = composer3.mo14923d();
                                Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer3, modifierM5460f);
                                ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a3 = companion4.m19969a();
                                if (!(composer3.mo14945z() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer3.mo14928i();
                                if (composer3.mo14943x()) {
                                    composer3.mo14915R(function0M19969a3);
                                } else {
                                    composer3.mo14924e();
                                }
                                Composer composerM15873a3 = Updater.m15873a(composer3);
                                Updater.m15877e(composerM15873a3, measurePolicyM5098a, companion4.m19971c());
                                Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion4.m19973e());
                                Function2 function2M19970b3 = companion4.m19970b();
                                if (composerM15873a3.mo14943x() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                                    composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                                    composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                                }
                                Updater.m15877e(composerM15873a3, modifierM16934e3, companion4.m19972d());
                                function6.invoke(ColumnScopeInstance.f7322a, composer3, 6);
                                composer3.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9602b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 1572864, 16);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m9597b((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 3072, 6);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                drawerState3 = drawerStateM9581r;
                f5 = fM9561c;
                z4 = z3;
                j7 = jM9560b;
                j8 = j6;
                j9 = jM9562d;
                shape3 = shapeM9563e;
                modifier4 = modifier14;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        drawerStateM9581r = m9581r(DrawerValue.Closed, null, composerMo14944y, 6, 2);
                        i10 &= -897;
                    } else {
                        drawerStateM9581r = drawerState2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                        i10 &= -57345;
                    } else {
                        shapeM9563e = shape2;
                    }
                    if (i8 != 0) {
                        fM9561c = DrawerDefaults.f13011a.m9561c();
                    } else {
                        fM9561c = f4;
                    }
                    if ((i4 & 64) != 0) {
                        jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                        i10 &= -3670017;
                    } else {
                        jM9560b = j3;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i10 >> 18) & 14);
                        i10 &= -29360129;
                    } else {
                        jM9434b = j4;
                    }
                    if ((i4 & 256) != 0) {
                        i12 = i10 & (-234881025);
                        j6 = jM9434b;
                        jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                    } else {
                        jM9562d = j5;
                        i12 = i10;
                        j6 = jM9434b;
                    }
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        drawerStateM9581r = m9581r(DrawerValue.Closed, null, composerMo14944y, 6, 2);
                        i10 &= -897;
                    } else {
                        drawerStateM9581r = drawerState2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                        i10 &= -57345;
                    } else {
                        shapeM9563e = shape2;
                    }
                    if (i8 != 0) {
                        fM9561c = DrawerDefaults.f13011a.m9561c();
                    } else {
                        fM9561c = f4;
                    }
                    if ((i4 & 64) != 0) {
                        jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                        i10 &= -3670017;
                    } else {
                        jM9560b = j3;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i10 >> 18) & 14);
                        i10 &= -29360129;
                    } else {
                        jM9434b = j4;
                    }
                    if ((i4 & 256) != 0) {
                        i12 = i10 & (-234881025);
                        j6 = jM9434b;
                        jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                    } else {
                        jM9562d = j5;
                        i12 = i10;
                        j6 = jM9434b;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1305806945, i12, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller11 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller11);
                    objMo14909L = compositionScopedCoroutineScopeCanceller11;
                }
                final CoroutineScope coroutineScope11 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                final DrawerState drawerState14 = drawerStateM9581r;
                final boolean z15 = z3;
                final long j11110 = jM9562d;
                final Shape shape14 = shapeM9563e;
                final long j11111 = jM9560b;
                final long j11112 = j6;
                final float f16 = fM9561c;
                Modifier modifier15 = modifier3;
                BoxWithConstraintsKt.m5093a(SizeKt.m5460f(modifier3, 0.0f, 1, null), null, false, ComposableLambdaKt.m16516e(816674999, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9597b(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i20) {
                        int i21;
                        if ((i20 & 6) == 0) {
                            i21 = i20 | (composer2.mo14935p(boxWithConstraintsScope) ? 4 : 2);
                        } else {
                            i21 = i20;
                        }
                        if ((i21 & 19) == 18 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(816674999, i21, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:503)");
                        }
                        long constraints = boxWithConstraintsScope.getConstraints();
                        if (!Constraints.m23514h(constraints)) {
                            throw new IllegalStateException("Drawer shouldn't have infinite width");
                        }
                        final float f17 = -Constraints.m23518l(constraints);
                        final Density density = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                        boolean zMo14935p = composer2.mo14935p(drawerState14) | composer2.mo14935p(density) | composer2.mo14939t(f17);
                        final DrawerState drawerState15 = drawerState14;
                        Object objMo14909L2 = composer2.mo14909L();
                        final float f18 = 0.0f;
                        if (zMo14935p || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168178invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168178invoke() {
                                    drawerState15.m9620h(density);
                                    final float f19 = f17;
                                    final float f110 = f18;
                                    AnchoredDraggableState.m9067J(drawerState15.getAnchoredDraggableState(), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<DrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1$anchors$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9598b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                            draggableAnchorsConfig.m9545a(DrawerValue.Closed, f19);
                                            draggableAnchorsConfig.m9545a(DrawerValue.Open, f110);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m9598b((DraggableAnchorsConfig) obj);
                                            return Unit.f175455a;
                                        }
                                    }), null, 2, null);
                                }
                            };
                            composer2.mo14902E(objMo14909L2);
                        }
                        EffectsKt.m15222g((Function0) objMo14909L2, composer2, 0);
                        boolean z16 = composer2.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM9051e = AnchoredDraggableKt.m9051e(companion, drawerState14.getAnchoredDraggableState(), Orientation.Horizontal, z15, z16, null, false, 48, null);
                        final DrawerState drawerState16 = drawerState14;
                        final boolean z17 = z15;
                        final CoroutineScope coroutineScope12 = coroutineScope11;
                        long j11113 = j11110;
                        Shape shape15 = shape14;
                        long j11114 = j11111;
                        long j11115 = j11112;
                        float f19 = f16;
                        Function2 function4 = function2;
                        final Function3 function5 = function3;
                        Alignment.Companion companion2 = Alignment.INSTANCE;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM9051e);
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
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                        Function2 function2M19970b = companion3.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion2.m16923o(), false);
                        int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, companion);
                        Function0 function0M19969a2 = companion3.m19969a();
                        if (!(composer2.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.mo14943x()) {
                            composer2.mo14915R(function0M19969a2);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a2 = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a2, measurePolicyM5080h2, companion3.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                        Function2 function2M19970b2 = companion3.m19970b();
                        if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                        function4.invoke(composer2, 0);
                        composer2.mo14926g();
                        boolean zM9618e = drawerState16.m9618e();
                        boolean zMo14938s = composer2.mo14938s(z17) | composer2.mo14935p(drawerState16) | composer2.mo14911N(coroutineScope12);
                        Object objMo14909L3 = composer2.mo14909L();
                        if (zMo14938s || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1

                                /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1 */
                                /* JADX INFO: loaded from: classes8.dex */
                                @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1", m151441f = "Drawer.kt", m151442l = {542}, m151443m = "invokeSuspend")
                                static final class C10571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                    /* JADX INFO: renamed from: l */
                                    int f13103l;

                                    /* JADX INFO: renamed from: m */
                                    final /* synthetic */ DrawerState f13104m;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    C10571(DrawerState drawerState, Continuation continuation) {
                                        super(2, continuation);
                                        this.f13104m = drawerState;
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Continuation create(Object obj, Continuation continuation) {
                                        return new C10571(this.f13104m, continuation);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                        return ((C10571) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        Object objF = IntrinsicsKt.m151432f();
                                        int i3 = this.f13103l;
                                        if (i3 == 0) {
                                            ResultKt.m150695b(obj);
                                            DrawerState drawerState = this.f13104m;
                                            this.f13103l = 1;
                                            if (drawerState.m9615b(this) == objF) {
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
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168179invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168179invoke() {
                                    if (z17 && ((Boolean) drawerState16.getAnchoredDraggableState().getConfirmValueChange().invoke(DrawerValue.Closed)).booleanValue()) {
                                        BuildersKt__Builders_commonKt.m158294d(coroutineScope12, null, null, new C10571(drawerState16, null), 3, null);
                                    }
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        Function0 function0 = (Function0) objMo14909L3;
                        boolean zMo14939t = composer2.mo14939t(f17) | composer2.mo14935p(drawerState16);
                        Object objMo14909L4 = composer2.mo14909L();
                        if (zMo14939t || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            final float f110 = 0.0f;
                            objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Float invoke() {
                                    return Float.valueOf(DrawerKt.m9579p(f17, f110, drawerState16.m9619g()));
                                }
                            };
                            composer2.mo14902E(objMo14909L4);
                        }
                        DrawerKt.m9569f(zM9618e, function0, (Function0) objMo14909L4, j11113, composer2, 0);
                        final String strM10176a = Strings_androidKt.m10176a(Strings.INSTANCE.m10173e(), composer2, 6);
                        Density density2 = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                        Modifier modifierM5477w = SizeKt.m5477w(companion, density2.mo4394w(Constraints.m23520n(constraints)), density2.mo4394w(Constraints.m23519m(constraints)), density2.mo4394w(Constraints.m23518l(constraints)), density2.mo4394w(Constraints.m23517k(constraints)));
                        boolean zMo14935p2 = composer2.mo14935p(drawerState16);
                        Object objMo14909L5 = composer2.mo14909L();
                        if (zMo14935p2 || objMo14909L5 == Composer.INSTANCE.m14946a()) {
                            objMo14909L5 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$5$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final long m9600b(Density density3) {
                                    return IntOffsetKt.m23610a(MathKt.m151831d(drawerState16.m9619g()), 0);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    return IntOffset.m23595b(m9600b((Density) obj));
                                }
                            };
                            composer2.mo14902E(objMo14909L5);
                        }
                        Modifier modifierM5395m = PaddingKt.m5395m(OffsetKt.m5350a(modifierM5477w, (Function1) objMo14909L5), 0.0f, 0.0f, DrawerKt.f13014a, 0.0f, 11, null);
                        boolean zMo14935p3 = composer2.mo14935p(strM10176a) | composer2.mo14935p(drawerState16) | composer2.mo14911N(coroutineScope12);
                        Object objMo14909L6 = composer2.mo14909L();
                        if (zMo14935p3 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
                            objMo14909L6 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9601b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21891i0(semanticsPropertyReceiver, strM10176a);
                                    if (drawerState16.m9618e()) {
                                        final DrawerState drawerState17 = drawerState16;
                                        final CoroutineScope coroutineScope13 = coroutineScope12;
                                        SemanticsPropertiesKt.m21900n(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1.1

                                            /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1", m151441f = "Drawer.kt", m151442l = {577}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f13114l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ DrawerState f13115m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(DrawerState drawerState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f13115m = drawerState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f13115m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f13114l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        DrawerState drawerState = this.f13115m;
                                                        this.f13114l = 1;
                                                        if (drawerState.m9615b(this) == objF) {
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
                                                if (((Boolean) drawerState17.getAnchoredDraggableState().getConfirmValueChange().invoke(DrawerValue.Closed)).booleanValue()) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope13, null, null, new AnonymousClass1(drawerState17, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m9601b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L6);
                        }
                        SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM5395m, false, (Function1) objMo14909L6, 1, null), shape15, j11114, j11115, null, f19, ComposableLambdaKt.m16516e(-1941234439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$7
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9602b(Composer composer3, int i22) {
                                if ((i22 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1941234439, i22, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:586)");
                                }
                                Modifier modifierM5460f = SizeKt.m5460f(Modifier.INSTANCE, 0.0f, 1, null);
                                Function3 function6 = function5;
                                MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer3, 0);
                                int iM14891a3 = ComposablesKt.m14891a(composer3, 0);
                                CompositionLocalMap compositionLocalMapMo14923d3 = composer3.mo14923d();
                                Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer3, modifierM5460f);
                                ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a3 = companion4.m19969a();
                                if (!(composer3.mo14945z() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer3.mo14928i();
                                if (composer3.mo14943x()) {
                                    composer3.mo14915R(function0M19969a3);
                                } else {
                                    composer3.mo14924e();
                                }
                                Composer composerM15873a3 = Updater.m15873a(composer3);
                                Updater.m15877e(composerM15873a3, measurePolicyM5098a, companion4.m19971c());
                                Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion4.m19973e());
                                Function2 function2M19970b3 = companion4.m19970b();
                                if (composerM15873a3.mo14943x() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                                    composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                                    composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                                }
                                Updater.m15877e(composerM15873a3, modifierM16934e3, companion4.m19972d());
                                function6.invoke(ColumnScopeInstance.f7322a, composer3, 6);
                                composer3.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9602b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 1572864, 16);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m9597b((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 3072, 6);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                drawerState3 = drawerStateM9581r;
                f5 = fM9561c;
                z4 = z3;
                j7 = jM9560b;
                j8 = j6;
                j9 = jM9562d;
                shape3 = shapeM9563e;
                modifier4 = modifier15;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9603b(Composer composer2, int i20) {
                        DrawerKt.m9568e(function3, modifier4, drawerState3, z4, shape3, f5, j7, j8, j9, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9603b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        z3 = z2;
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                shape2 = shape;
                if (composerMo14944y.mo14935p(shape2)) {
                    i16 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i16;
            } else {
                shape2 = shape;
            }
            i16 = Segment.SIZE;
            i5 |= i16;
        } else {
            shape2 = shape;
        }
        i8 = i4 & 32;
        if (i8 != 0) {
            if ((196608 & i3) == 0) {
                f4 = f3;
                if (composerMo14944y.mo14939t(f4)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i5 |= i9;
            }
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    i15 = i5;
                    if (composerMo14944y.mo14941v(j3)) {
                    }
                    i10 = i15 | i19;
                } else {
                    i15 = i5;
                }
                i10 = i15 | i19;
            } else {
                i10 = i5;
            }
            if ((i3 & 12582912) != 0) {
                if ((i4 & 128) == 0) {
                    i14 = 4194304;
                } else {
                    i14 = 4194304;
                }
                i10 |= i14;
            }
            if ((100663296 & i3) != 0) {
                if ((i4 & 256) == 0) {
                    i13 = 33554432;
                } else {
                    i13 = 33554432;
                }
                i10 |= i13;
            }
            if ((i4 & 512) != 0) {
                i10 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i11 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i11 = DriveFile.MODE_READ_ONLY;
                }
                i10 |= i11;
            }
            if ((306783379 & i10) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        drawerStateM9581r = m9581r(DrawerValue.Closed, null, composerMo14944y, 6, 2);
                        i10 &= -897;
                    } else {
                        drawerStateM9581r = drawerState2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                        i10 &= -57345;
                    } else {
                        shapeM9563e = shape2;
                    }
                    if (i8 != 0) {
                        fM9561c = DrawerDefaults.f13011a.m9561c();
                    } else {
                        fM9561c = f4;
                    }
                    if ((i4 & 64) != 0) {
                        jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                        i10 &= -3670017;
                    } else {
                        jM9560b = j3;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i10 >> 18) & 14);
                        i10 &= -29360129;
                    } else {
                        jM9434b = j4;
                    }
                    if ((i4 & 256) != 0) {
                        i12 = i10 & (-234881025);
                        j6 = jM9434b;
                        jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                    } else {
                        jM9562d = j5;
                        i12 = i10;
                        j6 = jM9434b;
                    }
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        drawerStateM9581r = m9581r(DrawerValue.Closed, null, composerMo14944y, 6, 2);
                        i10 &= -897;
                    } else {
                        drawerStateM9581r = drawerState2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                        i10 &= -57345;
                    } else {
                        shapeM9563e = shape2;
                    }
                    if (i8 != 0) {
                        fM9561c = DrawerDefaults.f13011a.m9561c();
                    } else {
                        fM9561c = f4;
                    }
                    if ((i4 & 64) != 0) {
                        jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                        i10 &= -3670017;
                    } else {
                        jM9560b = j3;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i10 >> 18) & 14);
                        i10 &= -29360129;
                    } else {
                        jM9434b = j4;
                    }
                    if ((i4 & 256) != 0) {
                        i12 = i10 & (-234881025);
                        j6 = jM9434b;
                        jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                    } else {
                        jM9562d = j5;
                        i12 = i10;
                        j6 = jM9434b;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1305806945, i12, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller12 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller12);
                    objMo14909L = compositionScopedCoroutineScopeCanceller12;
                }
                final CoroutineScope coroutineScope12 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                final DrawerState drawerState15 = drawerStateM9581r;
                final boolean z16 = z3;
                final long j11113 = jM9562d;
                final Shape shape15 = shapeM9563e;
                final long j11114 = jM9560b;
                final long j11115 = j6;
                final float f17 = fM9561c;
                Modifier modifier16 = modifier3;
                BoxWithConstraintsKt.m5093a(SizeKt.m5460f(modifier3, 0.0f, 1, null), null, false, ComposableLambdaKt.m16516e(816674999, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9597b(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i20) {
                        int i21;
                        if ((i20 & 6) == 0) {
                            i21 = i20 | (composer2.mo14935p(boxWithConstraintsScope) ? 4 : 2);
                        } else {
                            i21 = i20;
                        }
                        if ((i21 & 19) == 18 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(816674999, i21, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:503)");
                        }
                        long constraints = boxWithConstraintsScope.getConstraints();
                        if (!Constraints.m23514h(constraints)) {
                            throw new IllegalStateException("Drawer shouldn't have infinite width");
                        }
                        final float f18 = -Constraints.m23518l(constraints);
                        final Density density = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                        boolean zMo14935p = composer2.mo14935p(drawerState15) | composer2.mo14935p(density) | composer2.mo14939t(f18);
                        final DrawerState drawerState16 = drawerState15;
                        Object objMo14909L2 = composer2.mo14909L();
                        final float f19 = 0.0f;
                        if (zMo14935p || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168178invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168178invoke() {
                                    drawerState16.m9620h(density);
                                    final float f110 = f18;
                                    final float f111 = f19;
                                    AnchoredDraggableState.m9067J(drawerState16.getAnchoredDraggableState(), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<DrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1$anchors$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9598b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                            draggableAnchorsConfig.m9545a(DrawerValue.Closed, f110);
                                            draggableAnchorsConfig.m9545a(DrawerValue.Open, f111);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m9598b((DraggableAnchorsConfig) obj);
                                            return Unit.f175455a;
                                        }
                                    }), null, 2, null);
                                }
                            };
                            composer2.mo14902E(objMo14909L2);
                        }
                        EffectsKt.m15222g((Function0) objMo14909L2, composer2, 0);
                        boolean z17 = composer2.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM9051e = AnchoredDraggableKt.m9051e(companion, drawerState15.getAnchoredDraggableState(), Orientation.Horizontal, z16, z17, null, false, 48, null);
                        final DrawerState drawerState17 = drawerState15;
                        final boolean z18 = z16;
                        final CoroutineScope coroutineScope13 = coroutineScope12;
                        long j11116 = j11113;
                        Shape shape16 = shape15;
                        long j11117 = j11114;
                        long j11118 = j11115;
                        float f110 = f17;
                        Function2 function4 = function2;
                        final Function3 function5 = function3;
                        Alignment.Companion companion2 = Alignment.INSTANCE;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM9051e);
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
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                        Function2 function2M19970b = companion3.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion2.m16923o(), false);
                        int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, companion);
                        Function0 function0M19969a2 = companion3.m19969a();
                        if (!(composer2.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.mo14943x()) {
                            composer2.mo14915R(function0M19969a2);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a2 = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a2, measurePolicyM5080h2, companion3.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                        Function2 function2M19970b2 = companion3.m19970b();
                        if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                        function4.invoke(composer2, 0);
                        composer2.mo14926g();
                        boolean zM9618e = drawerState17.m9618e();
                        boolean zMo14938s = composer2.mo14938s(z18) | composer2.mo14935p(drawerState17) | composer2.mo14911N(coroutineScope13);
                        Object objMo14909L3 = composer2.mo14909L();
                        if (zMo14938s || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1

                                /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1 */
                                /* JADX INFO: loaded from: classes8.dex */
                                @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1", m151441f = "Drawer.kt", m151442l = {542}, m151443m = "invokeSuspend")
                                static final class C10571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                    /* JADX INFO: renamed from: l */
                                    int f13103l;

                                    /* JADX INFO: renamed from: m */
                                    final /* synthetic */ DrawerState f13104m;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    C10571(DrawerState drawerState, Continuation continuation) {
                                        super(2, continuation);
                                        this.f13104m = drawerState;
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Continuation create(Object obj, Continuation continuation) {
                                        return new C10571(this.f13104m, continuation);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                        return ((C10571) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        Object objF = IntrinsicsKt.m151432f();
                                        int i3 = this.f13103l;
                                        if (i3 == 0) {
                                            ResultKt.m150695b(obj);
                                            DrawerState drawerState = this.f13104m;
                                            this.f13103l = 1;
                                            if (drawerState.m9615b(this) == objF) {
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
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168179invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168179invoke() {
                                    if (z18 && ((Boolean) drawerState17.getAnchoredDraggableState().getConfirmValueChange().invoke(DrawerValue.Closed)).booleanValue()) {
                                        BuildersKt__Builders_commonKt.m158294d(coroutineScope13, null, null, new C10571(drawerState17, null), 3, null);
                                    }
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        Function0 function0 = (Function0) objMo14909L3;
                        boolean zMo14939t = composer2.mo14939t(f18) | composer2.mo14935p(drawerState17);
                        Object objMo14909L4 = composer2.mo14909L();
                        if (zMo14939t || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            final float f111 = 0.0f;
                            objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Float invoke() {
                                    return Float.valueOf(DrawerKt.m9579p(f18, f111, drawerState17.m9619g()));
                                }
                            };
                            composer2.mo14902E(objMo14909L4);
                        }
                        DrawerKt.m9569f(zM9618e, function0, (Function0) objMo14909L4, j11116, composer2, 0);
                        final String strM10176a = Strings_androidKt.m10176a(Strings.INSTANCE.m10173e(), composer2, 6);
                        Density density2 = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                        Modifier modifierM5477w = SizeKt.m5477w(companion, density2.mo4394w(Constraints.m23520n(constraints)), density2.mo4394w(Constraints.m23519m(constraints)), density2.mo4394w(Constraints.m23518l(constraints)), density2.mo4394w(Constraints.m23517k(constraints)));
                        boolean zMo14935p2 = composer2.mo14935p(drawerState17);
                        Object objMo14909L5 = composer2.mo14909L();
                        if (zMo14935p2 || objMo14909L5 == Composer.INSTANCE.m14946a()) {
                            objMo14909L5 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$5$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final long m9600b(Density density3) {
                                    return IntOffsetKt.m23610a(MathKt.m151831d(drawerState17.m9619g()), 0);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    return IntOffset.m23595b(m9600b((Density) obj));
                                }
                            };
                            composer2.mo14902E(objMo14909L5);
                        }
                        Modifier modifierM5395m = PaddingKt.m5395m(OffsetKt.m5350a(modifierM5477w, (Function1) objMo14909L5), 0.0f, 0.0f, DrawerKt.f13014a, 0.0f, 11, null);
                        boolean zMo14935p3 = composer2.mo14935p(strM10176a) | composer2.mo14935p(drawerState17) | composer2.mo14911N(coroutineScope13);
                        Object objMo14909L6 = composer2.mo14909L();
                        if (zMo14935p3 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
                            objMo14909L6 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9601b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21891i0(semanticsPropertyReceiver, strM10176a);
                                    if (drawerState17.m9618e()) {
                                        final DrawerState drawerState18 = drawerState17;
                                        final CoroutineScope coroutineScope14 = coroutineScope13;
                                        SemanticsPropertiesKt.m21900n(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1.1

                                            /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1", m151441f = "Drawer.kt", m151442l = {577}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f13114l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ DrawerState f13115m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(DrawerState drawerState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f13115m = drawerState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f13115m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f13114l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        DrawerState drawerState = this.f13115m;
                                                        this.f13114l = 1;
                                                        if (drawerState.m9615b(this) == objF) {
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
                                                if (((Boolean) drawerState18.getAnchoredDraggableState().getConfirmValueChange().invoke(DrawerValue.Closed)).booleanValue()) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope14, null, null, new AnonymousClass1(drawerState18, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m9601b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L6);
                        }
                        SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM5395m, false, (Function1) objMo14909L6, 1, null), shape16, j11117, j11118, null, f110, ComposableLambdaKt.m16516e(-1941234439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$7
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9602b(Composer composer3, int i22) {
                                if ((i22 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1941234439, i22, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:586)");
                                }
                                Modifier modifierM5460f = SizeKt.m5460f(Modifier.INSTANCE, 0.0f, 1, null);
                                Function3 function6 = function5;
                                MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer3, 0);
                                int iM14891a3 = ComposablesKt.m14891a(composer3, 0);
                                CompositionLocalMap compositionLocalMapMo14923d3 = composer3.mo14923d();
                                Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer3, modifierM5460f);
                                ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a3 = companion4.m19969a();
                                if (!(composer3.mo14945z() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer3.mo14928i();
                                if (composer3.mo14943x()) {
                                    composer3.mo14915R(function0M19969a3);
                                } else {
                                    composer3.mo14924e();
                                }
                                Composer composerM15873a3 = Updater.m15873a(composer3);
                                Updater.m15877e(composerM15873a3, measurePolicyM5098a, companion4.m19971c());
                                Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion4.m19973e());
                                Function2 function2M19970b3 = companion4.m19970b();
                                if (composerM15873a3.mo14943x() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                                    composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                                    composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                                }
                                Updater.m15877e(composerM15873a3, modifierM16934e3, companion4.m19972d());
                                function6.invoke(ColumnScopeInstance.f7322a, composer3, 6);
                                composer3.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9602b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 1572864, 16);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m9597b((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 3072, 6);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                drawerState3 = drawerStateM9581r;
                f5 = fM9561c;
                z4 = z3;
                j7 = jM9560b;
                j8 = j6;
                j9 = jM9562d;
                shape3 = shapeM9563e;
                modifier4 = modifier16;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        drawerStateM9581r = m9581r(DrawerValue.Closed, null, composerMo14944y, 6, 2);
                        i10 &= -897;
                    } else {
                        drawerStateM9581r = drawerState2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                        i10 &= -57345;
                    } else {
                        shapeM9563e = shape2;
                    }
                    if (i8 != 0) {
                        fM9561c = DrawerDefaults.f13011a.m9561c();
                    } else {
                        fM9561c = f4;
                    }
                    if ((i4 & 64) != 0) {
                        jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                        i10 &= -3670017;
                    } else {
                        jM9560b = j3;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i10 >> 18) & 14);
                        i10 &= -29360129;
                    } else {
                        jM9434b = j4;
                    }
                    if ((i4 & 256) != 0) {
                        i12 = i10 & (-234881025);
                        j6 = jM9434b;
                        jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                    } else {
                        jM9562d = j5;
                        i12 = i10;
                        j6 = jM9434b;
                    }
                } else {
                    if (i17 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        drawerStateM9581r = m9581r(DrawerValue.Closed, null, composerMo14944y, 6, 2);
                        i10 &= -897;
                    } else {
                        drawerStateM9581r = drawerState2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                        i10 &= -57345;
                    } else {
                        shapeM9563e = shape2;
                    }
                    if (i8 != 0) {
                        fM9561c = DrawerDefaults.f13011a.m9561c();
                    } else {
                        fM9561c = f4;
                    }
                    if ((i4 & 64) != 0) {
                        jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                        i10 &= -3670017;
                    } else {
                        jM9560b = j3;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i10 >> 18) & 14);
                        i10 &= -29360129;
                    } else {
                        jM9434b = j4;
                    }
                    if ((i4 & 256) != 0) {
                        i12 = i10 & (-234881025);
                        j6 = jM9434b;
                        jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                    } else {
                        jM9562d = j5;
                        i12 = i10;
                        j6 = jM9434b;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1305806945, i12, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller13 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller13);
                    objMo14909L = compositionScopedCoroutineScopeCanceller13;
                }
                final CoroutineScope coroutineScope13 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                final DrawerState drawerState16 = drawerStateM9581r;
                final boolean z17 = z3;
                final long j11116 = jM9562d;
                final Shape shape16 = shapeM9563e;
                final long j11117 = jM9560b;
                final long j11118 = j6;
                final float f18 = fM9561c;
                Modifier modifier17 = modifier3;
                BoxWithConstraintsKt.m5093a(SizeKt.m5460f(modifier3, 0.0f, 1, null), null, false, ComposableLambdaKt.m16516e(816674999, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9597b(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i20) {
                        int i21;
                        if ((i20 & 6) == 0) {
                            i21 = i20 | (composer2.mo14935p(boxWithConstraintsScope) ? 4 : 2);
                        } else {
                            i21 = i20;
                        }
                        if ((i21 & 19) == 18 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(816674999, i21, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:503)");
                        }
                        long constraints = boxWithConstraintsScope.getConstraints();
                        if (!Constraints.m23514h(constraints)) {
                            throw new IllegalStateException("Drawer shouldn't have infinite width");
                        }
                        final float f19 = -Constraints.m23518l(constraints);
                        final Density density = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                        boolean zMo14935p = composer2.mo14935p(drawerState16) | composer2.mo14935p(density) | composer2.mo14939t(f19);
                        final DrawerState drawerState17 = drawerState16;
                        Object objMo14909L2 = composer2.mo14909L();
                        final float f110 = 0.0f;
                        if (zMo14935p || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168178invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168178invoke() {
                                    drawerState17.m9620h(density);
                                    final float f111 = f19;
                                    final float f112 = f110;
                                    AnchoredDraggableState.m9067J(drawerState17.getAnchoredDraggableState(), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<DrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1$anchors$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9598b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                            draggableAnchorsConfig.m9545a(DrawerValue.Closed, f111);
                                            draggableAnchorsConfig.m9545a(DrawerValue.Open, f112);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m9598b((DraggableAnchorsConfig) obj);
                                            return Unit.f175455a;
                                        }
                                    }), null, 2, null);
                                }
                            };
                            composer2.mo14902E(objMo14909L2);
                        }
                        EffectsKt.m15222g((Function0) objMo14909L2, composer2, 0);
                        boolean z18 = composer2.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM9051e = AnchoredDraggableKt.m9051e(companion, drawerState16.getAnchoredDraggableState(), Orientation.Horizontal, z17, z18, null, false, 48, null);
                        final DrawerState drawerState18 = drawerState16;
                        final boolean z19 = z17;
                        final CoroutineScope coroutineScope14 = coroutineScope13;
                        long j11119 = j11116;
                        Shape shape17 = shape16;
                        long j111110 = j11117;
                        long j111111 = j11118;
                        float f111 = f18;
                        Function2 function4 = function2;
                        final Function3 function5 = function3;
                        Alignment.Companion companion2 = Alignment.INSTANCE;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM9051e);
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
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                        Function2 function2M19970b = companion3.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion2.m16923o(), false);
                        int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, companion);
                        Function0 function0M19969a2 = companion3.m19969a();
                        if (!(composer2.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.mo14943x()) {
                            composer2.mo14915R(function0M19969a2);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a2 = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a2, measurePolicyM5080h2, companion3.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                        Function2 function2M19970b2 = companion3.m19970b();
                        if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                        function4.invoke(composer2, 0);
                        composer2.mo14926g();
                        boolean zM9618e = drawerState18.m9618e();
                        boolean zMo14938s = composer2.mo14938s(z19) | composer2.mo14935p(drawerState18) | composer2.mo14911N(coroutineScope14);
                        Object objMo14909L3 = composer2.mo14909L();
                        if (zMo14938s || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1

                                /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1 */
                                /* JADX INFO: loaded from: classes8.dex */
                                @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1", m151441f = "Drawer.kt", m151442l = {542}, m151443m = "invokeSuspend")
                                static final class C10571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                    /* JADX INFO: renamed from: l */
                                    int f13103l;

                                    /* JADX INFO: renamed from: m */
                                    final /* synthetic */ DrawerState f13104m;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    C10571(DrawerState drawerState, Continuation continuation) {
                                        super(2, continuation);
                                        this.f13104m = drawerState;
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Continuation create(Object obj, Continuation continuation) {
                                        return new C10571(this.f13104m, continuation);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                        return ((C10571) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        Object objF = IntrinsicsKt.m151432f();
                                        int i3 = this.f13103l;
                                        if (i3 == 0) {
                                            ResultKt.m150695b(obj);
                                            DrawerState drawerState = this.f13104m;
                                            this.f13103l = 1;
                                            if (drawerState.m9615b(this) == objF) {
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
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168179invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168179invoke() {
                                    if (z19 && ((Boolean) drawerState18.getAnchoredDraggableState().getConfirmValueChange().invoke(DrawerValue.Closed)).booleanValue()) {
                                        BuildersKt__Builders_commonKt.m158294d(coroutineScope14, null, null, new C10571(drawerState18, null), 3, null);
                                    }
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        Function0 function0 = (Function0) objMo14909L3;
                        boolean zMo14939t = composer2.mo14939t(f19) | composer2.mo14935p(drawerState18);
                        Object objMo14909L4 = composer2.mo14909L();
                        if (zMo14939t || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            final float f112 = 0.0f;
                            objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Float invoke() {
                                    return Float.valueOf(DrawerKt.m9579p(f19, f112, drawerState18.m9619g()));
                                }
                            };
                            composer2.mo14902E(objMo14909L4);
                        }
                        DrawerKt.m9569f(zM9618e, function0, (Function0) objMo14909L4, j11119, composer2, 0);
                        final String strM10176a = Strings_androidKt.m10176a(Strings.INSTANCE.m10173e(), composer2, 6);
                        Density density2 = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                        Modifier modifierM5477w = SizeKt.m5477w(companion, density2.mo4394w(Constraints.m23520n(constraints)), density2.mo4394w(Constraints.m23519m(constraints)), density2.mo4394w(Constraints.m23518l(constraints)), density2.mo4394w(Constraints.m23517k(constraints)));
                        boolean zMo14935p2 = composer2.mo14935p(drawerState18);
                        Object objMo14909L5 = composer2.mo14909L();
                        if (zMo14935p2 || objMo14909L5 == Composer.INSTANCE.m14946a()) {
                            objMo14909L5 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$5$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final long m9600b(Density density3) {
                                    return IntOffsetKt.m23610a(MathKt.m151831d(drawerState18.m9619g()), 0);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    return IntOffset.m23595b(m9600b((Density) obj));
                                }
                            };
                            composer2.mo14902E(objMo14909L5);
                        }
                        Modifier modifierM5395m = PaddingKt.m5395m(OffsetKt.m5350a(modifierM5477w, (Function1) objMo14909L5), 0.0f, 0.0f, DrawerKt.f13014a, 0.0f, 11, null);
                        boolean zMo14935p3 = composer2.mo14935p(strM10176a) | composer2.mo14935p(drawerState18) | composer2.mo14911N(coroutineScope14);
                        Object objMo14909L6 = composer2.mo14909L();
                        if (zMo14935p3 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
                            objMo14909L6 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9601b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21891i0(semanticsPropertyReceiver, strM10176a);
                                    if (drawerState18.m9618e()) {
                                        final DrawerState drawerState19 = drawerState18;
                                        final CoroutineScope coroutineScope15 = coroutineScope14;
                                        SemanticsPropertiesKt.m21900n(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1.1

                                            /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1", m151441f = "Drawer.kt", m151442l = {577}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f13114l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ DrawerState f13115m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(DrawerState drawerState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f13115m = drawerState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f13115m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f13114l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        DrawerState drawerState = this.f13115m;
                                                        this.f13114l = 1;
                                                        if (drawerState.m9615b(this) == objF) {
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
                                                if (((Boolean) drawerState19.getAnchoredDraggableState().getConfirmValueChange().invoke(DrawerValue.Closed)).booleanValue()) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope15, null, null, new AnonymousClass1(drawerState19, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m9601b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L6);
                        }
                        SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM5395m, false, (Function1) objMo14909L6, 1, null), shape17, j111110, j111111, null, f111, ComposableLambdaKt.m16516e(-1941234439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$7
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9602b(Composer composer3, int i22) {
                                if ((i22 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1941234439, i22, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:586)");
                                }
                                Modifier modifierM5460f = SizeKt.m5460f(Modifier.INSTANCE, 0.0f, 1, null);
                                Function3 function6 = function5;
                                MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer3, 0);
                                int iM14891a3 = ComposablesKt.m14891a(composer3, 0);
                                CompositionLocalMap compositionLocalMapMo14923d3 = composer3.mo14923d();
                                Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer3, modifierM5460f);
                                ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a3 = companion4.m19969a();
                                if (!(composer3.mo14945z() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer3.mo14928i();
                                if (composer3.mo14943x()) {
                                    composer3.mo14915R(function0M19969a3);
                                } else {
                                    composer3.mo14924e();
                                }
                                Composer composerM15873a3 = Updater.m15873a(composer3);
                                Updater.m15877e(composerM15873a3, measurePolicyM5098a, companion4.m19971c());
                                Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion4.m19973e());
                                Function2 function2M19970b3 = companion4.m19970b();
                                if (composerM15873a3.mo14943x() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                                    composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                                    composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                                }
                                Updater.m15877e(composerM15873a3, modifierM16934e3, companion4.m19972d());
                                function6.invoke(ColumnScopeInstance.f7322a, composer3, 6);
                                composer3.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9602b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 1572864, 16);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m9597b((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 3072, 6);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                drawerState3 = drawerStateM9581r;
                f5 = fM9561c;
                z4 = z3;
                j7 = jM9560b;
                j8 = j6;
                j9 = jM9562d;
                shape3 = shapeM9563e;
                modifier4 = modifier17;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9603b(Composer composer2, int i20) {
                        DrawerKt.m9568e(function3, modifier4, drawerState3, z4, shape3, f5, j7, j8, j9, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9603b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 196608;
        f4 = f3;
        if ((1572864 & i3) == 0) {
            if ((i4 & 64) == 0) {
                i15 = i5;
                if (composerMo14944y.mo14941v(j3)) {
                }
                i10 = i15 | i19;
            } else {
                i15 = i5;
            }
            i10 = i15 | i19;
        } else {
            i10 = i5;
        }
        if ((i3 & 12582912) != 0) {
            if ((i4 & 128) == 0) {
                i14 = 4194304;
            } else {
                i14 = 4194304;
            }
            i10 |= i14;
        }
        if ((100663296 & i3) != 0) {
            if ((i4 & 256) == 0) {
                i13 = 33554432;
            } else {
                i13 = 33554432;
            }
            i10 |= i13;
        }
        if ((i4 & 512) != 0) {
            i10 |= DriveFile.MODE_READ_WRITE;
        } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
            if (composerMo14944y.mo14911N(function2)) {
                i11 = DriveFile.MODE_WRITE_ONLY;
            } else {
                i11 = DriveFile.MODE_READ_ONLY;
            }
            i10 |= i11;
        }
        if ((306783379 & i10) == 306783378) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i17 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    drawerStateM9581r = m9581r(DrawerValue.Closed, null, composerMo14944y, 6, 2);
                    i10 &= -897;
                } else {
                    drawerStateM9581r = drawerState2;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 16) != 0) {
                    shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                    i10 &= -57345;
                } else {
                    shapeM9563e = shape2;
                }
                if (i8 != 0) {
                    fM9561c = DrawerDefaults.f13011a.m9561c();
                } else {
                    fM9561c = f4;
                }
                if ((i4 & 64) != 0) {
                    jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                    i10 &= -3670017;
                } else {
                    jM9560b = j3;
                }
                if ((i4 & 128) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i10 >> 18) & 14);
                    i10 &= -29360129;
                } else {
                    jM9434b = j4;
                }
                if ((i4 & 256) != 0) {
                    i12 = i10 & (-234881025);
                    j6 = jM9434b;
                    jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                } else {
                    jM9562d = j5;
                    i12 = i10;
                    j6 = jM9434b;
                }
            } else {
                if (i17 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    drawerStateM9581r = m9581r(DrawerValue.Closed, null, composerMo14944y, 6, 2);
                    i10 &= -897;
                } else {
                    drawerStateM9581r = drawerState2;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 16) != 0) {
                    shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                    i10 &= -57345;
                } else {
                    shapeM9563e = shape2;
                }
                if (i8 != 0) {
                    fM9561c = DrawerDefaults.f13011a.m9561c();
                } else {
                    fM9561c = f4;
                }
                if ((i4 & 64) != 0) {
                    jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                    i10 &= -3670017;
                } else {
                    jM9560b = j3;
                }
                if ((i4 & 128) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i10 >> 18) & 14);
                    i10 &= -29360129;
                } else {
                    jM9434b = j4;
                }
                if ((i4 & 256) != 0) {
                    i12 = i10 & (-234881025);
                    j6 = jM9434b;
                    jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                } else {
                    jM9562d = j5;
                    i12 = i10;
                    j6 = jM9434b;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1305806945, i12, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller14 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller14);
                objMo14909L = compositionScopedCoroutineScopeCanceller14;
            }
            final CoroutineScope coroutineScope14 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
            final DrawerState drawerState17 = drawerStateM9581r;
            final boolean z18 = z3;
            final long j11119 = jM9562d;
            final Shape shape17 = shapeM9563e;
            final long j111110 = jM9560b;
            final long j111111 = j6;
            final float f19 = fM9561c;
            Modifier modifier18 = modifier3;
            BoxWithConstraintsKt.m5093a(SizeKt.m5460f(modifier3, 0.0f, 1, null), null, false, ComposableLambdaKt.m16516e(816674999, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX INFO: renamed from: b */
                public final void m9597b(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i20) {
                    int i21;
                    if ((i20 & 6) == 0) {
                        i21 = i20 | (composer2.mo14935p(boxWithConstraintsScope) ? 4 : 2);
                    } else {
                        i21 = i20;
                    }
                    if ((i21 & 19) == 18 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(816674999, i21, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:503)");
                    }
                    long constraints = boxWithConstraintsScope.getConstraints();
                    if (!Constraints.m23514h(constraints)) {
                        throw new IllegalStateException("Drawer shouldn't have infinite width");
                    }
                    final float f110 = -Constraints.m23518l(constraints);
                    final Density density = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                    boolean zMo14935p = composer2.mo14935p(drawerState17) | composer2.mo14935p(density) | composer2.mo14939t(f110);
                    final DrawerState drawerState18 = drawerState17;
                    Object objMo14909L2 = composer2.mo14909L();
                    final float f111 = 0.0f;
                    if (zMo14935p || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168178invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168178invoke() {
                                drawerState18.m9620h(density);
                                final float f112 = f110;
                                final float f113 = f111;
                                AnchoredDraggableState.m9067J(drawerState18.getAnchoredDraggableState(), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<DrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1$anchors$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9598b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                        draggableAnchorsConfig.m9545a(DrawerValue.Closed, f112);
                                        draggableAnchorsConfig.m9545a(DrawerValue.Open, f113);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m9598b((DraggableAnchorsConfig) obj);
                                        return Unit.f175455a;
                                    }
                                }), null, 2, null);
                            }
                        };
                        composer2.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15222g((Function0) objMo14909L2, composer2, 0);
                    boolean z19 = composer2.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl;
                    Modifier.Companion companion = Modifier.INSTANCE;
                    Modifier modifierM9051e = AnchoredDraggableKt.m9051e(companion, drawerState17.getAnchoredDraggableState(), Orientation.Horizontal, z18, z19, null, false, 48, null);
                    final DrawerState drawerState19 = drawerState17;
                    final boolean z110 = z18;
                    final CoroutineScope coroutineScope15 = coroutineScope14;
                    long j111112 = j11119;
                    Shape shape18 = shape17;
                    long j111113 = j111110;
                    long j111114 = j111111;
                    float f112 = f19;
                    Function2 function4 = function2;
                    final Function3 function5 = function3;
                    Alignment.Companion companion2 = Alignment.INSTANCE;
                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM9051e);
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
                    Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                    Function2 function2M19970b = companion3.m19970b();
                    if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                    MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion2.m16923o(), false);
                    int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, companion);
                    Function0 function0M19969a2 = companion3.m19969a();
                    if (!(composer2.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer2.mo14928i();
                    if (composer2.mo14943x()) {
                        composer2.mo14915R(function0M19969a2);
                    } else {
                        composer2.mo14924e();
                    }
                    Composer composerM15873a2 = Updater.m15873a(composer2);
                    Updater.m15877e(composerM15873a2, measurePolicyM5080h2, companion3.m19971c());
                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                    Function2 function2M19970b2 = companion3.m19970b();
                    if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    }
                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                    function4.invoke(composer2, 0);
                    composer2.mo14926g();
                    boolean zM9618e = drawerState19.m9618e();
                    boolean zMo14938s = composer2.mo14938s(z110) | composer2.mo14935p(drawerState19) | composer2.mo14911N(coroutineScope15);
                    Object objMo14909L3 = composer2.mo14909L();
                    if (zMo14938s || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                        objMo14909L3 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1

                            /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1 */
                            /* JADX INFO: loaded from: classes8.dex */
                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                            @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1", m151441f = "Drawer.kt", m151442l = {542}, m151443m = "invokeSuspend")
                            static final class C10571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                /* JADX INFO: renamed from: l */
                                int f13103l;

                                /* JADX INFO: renamed from: m */
                                final /* synthetic */ DrawerState f13104m;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                C10571(DrawerState drawerState, Continuation continuation) {
                                    super(2, continuation);
                                    this.f13104m = drawerState;
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Continuation create(Object obj, Continuation continuation) {
                                    return new C10571(this.f13104m, continuation);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                    return ((C10571) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    Object objF = IntrinsicsKt.m151432f();
                                    int i3 = this.f13103l;
                                    if (i3 == 0) {
                                        ResultKt.m150695b(obj);
                                        DrawerState drawerState = this.f13104m;
                                        this.f13103l = 1;
                                        if (drawerState.m9615b(this) == objF) {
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
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168179invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168179invoke() {
                                if (z110 && ((Boolean) drawerState19.getAnchoredDraggableState().getConfirmValueChange().invoke(DrawerValue.Closed)).booleanValue()) {
                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope15, null, null, new C10571(drawerState19, null), 3, null);
                                }
                            }
                        };
                        composer2.mo14902E(objMo14909L3);
                    }
                    Function0 function0 = (Function0) objMo14909L3;
                    boolean zMo14939t = composer2.mo14939t(f110) | composer2.mo14935p(drawerState19);
                    Object objMo14909L4 = composer2.mo14909L();
                    if (zMo14939t || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                        final float f113 = 0.0f;
                        objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(DrawerKt.m9579p(f110, f113, drawerState19.m9619g()));
                            }
                        };
                        composer2.mo14902E(objMo14909L4);
                    }
                    DrawerKt.m9569f(zM9618e, function0, (Function0) objMo14909L4, j111112, composer2, 0);
                    final String strM10176a = Strings_androidKt.m10176a(Strings.INSTANCE.m10173e(), composer2, 6);
                    Density density2 = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                    Modifier modifierM5477w = SizeKt.m5477w(companion, density2.mo4394w(Constraints.m23520n(constraints)), density2.mo4394w(Constraints.m23519m(constraints)), density2.mo4394w(Constraints.m23518l(constraints)), density2.mo4394w(Constraints.m23517k(constraints)));
                    boolean zMo14935p2 = composer2.mo14935p(drawerState19);
                    Object objMo14909L5 = composer2.mo14909L();
                    if (zMo14935p2 || objMo14909L5 == Composer.INSTANCE.m14946a()) {
                        objMo14909L5 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$5$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final long m9600b(Density density3) {
                                return IntOffsetKt.m23610a(MathKt.m151831d(drawerState19.m9619g()), 0);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return IntOffset.m23595b(m9600b((Density) obj));
                            }
                        };
                        composer2.mo14902E(objMo14909L5);
                    }
                    Modifier modifierM5395m = PaddingKt.m5395m(OffsetKt.m5350a(modifierM5477w, (Function1) objMo14909L5), 0.0f, 0.0f, DrawerKt.f13014a, 0.0f, 11, null);
                    boolean zMo14935p3 = composer2.mo14935p(strM10176a) | composer2.mo14935p(drawerState19) | composer2.mo14911N(coroutineScope15);
                    Object objMo14909L6 = composer2.mo14909L();
                    if (zMo14935p3 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
                        objMo14909L6 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9601b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21891i0(semanticsPropertyReceiver, strM10176a);
                                if (drawerState19.m9618e()) {
                                    final DrawerState drawerState110 = drawerState19;
                                    final CoroutineScope coroutineScope16 = coroutineScope15;
                                    SemanticsPropertiesKt.m21900n(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1.1

                                        /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1", m151441f = "Drawer.kt", m151442l = {577}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f13114l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ DrawerState f13115m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(DrawerState drawerState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f13115m = drawerState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f13115m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f13114l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    DrawerState drawerState = this.f13115m;
                                                    this.f13114l = 1;
                                                    if (drawerState.m9615b(this) == objF) {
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
                                            if (((Boolean) drawerState110.getAnchoredDraggableState().getConfirmValueChange().invoke(DrawerValue.Closed)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope16, null, null, new AnonymousClass1(drawerState110, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9601b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L6);
                    }
                    SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM5395m, false, (Function1) objMo14909L6, 1, null), shape18, j111113, j111114, null, f112, ComposableLambdaKt.m16516e(-1941234439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$7
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9602b(Composer composer3, int i22) {
                            if ((i22 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1941234439, i22, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:586)");
                            }
                            Modifier modifierM5460f = SizeKt.m5460f(Modifier.INSTANCE, 0.0f, 1, null);
                            Function3 function6 = function5;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer3, 0);
                            int iM14891a3 = ComposablesKt.m14891a(composer3, 0);
                            CompositionLocalMap compositionLocalMapMo14923d3 = composer3.mo14923d();
                            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer3, modifierM5460f);
                            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a3 = companion4.m19969a();
                            if (!(composer3.mo14945z() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer3.mo14928i();
                            if (composer3.mo14943x()) {
                                composer3.mo14915R(function0M19969a3);
                            } else {
                                composer3.mo14924e();
                            }
                            Composer composerM15873a3 = Updater.m15873a(composer3);
                            Updater.m15877e(composerM15873a3, measurePolicyM5098a, companion4.m19971c());
                            Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion4.m19973e());
                            Function2 function2M19970b3 = companion4.m19970b();
                            if (composerM15873a3.mo14943x() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                            }
                            Updater.m15877e(composerM15873a3, modifierM16934e3, companion4.m19972d());
                            function6.invoke(ColumnScopeInstance.f7322a, composer3, 6);
                            composer3.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9602b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, 1572864, 16);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    m9597b((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, 3072, 6);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            drawerState3 = drawerStateM9581r;
            f5 = fM9561c;
            z4 = z3;
            j7 = jM9560b;
            j8 = j6;
            j9 = jM9562d;
            shape3 = shapeM9563e;
            modifier4 = modifier18;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i17 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    drawerStateM9581r = m9581r(DrawerValue.Closed, null, composerMo14944y, 6, 2);
                    i10 &= -897;
                } else {
                    drawerStateM9581r = drawerState2;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 16) != 0) {
                    shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                    i10 &= -57345;
                } else {
                    shapeM9563e = shape2;
                }
                if (i8 != 0) {
                    fM9561c = DrawerDefaults.f13011a.m9561c();
                } else {
                    fM9561c = f4;
                }
                if ((i4 & 64) != 0) {
                    jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                    i10 &= -3670017;
                } else {
                    jM9560b = j3;
                }
                if ((i4 & 128) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i10 >> 18) & 14);
                    i10 &= -29360129;
                } else {
                    jM9434b = j4;
                }
                if ((i4 & 256) != 0) {
                    i12 = i10 & (-234881025);
                    j6 = jM9434b;
                    jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                } else {
                    jM9562d = j5;
                    i12 = i10;
                    j6 = jM9434b;
                }
            } else {
                if (i17 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    drawerStateM9581r = m9581r(DrawerValue.Closed, null, composerMo14944y, 6, 2);
                    i10 &= -897;
                } else {
                    drawerStateM9581r = drawerState2;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 16) != 0) {
                    shapeM9563e = DrawerDefaults.f13011a.m9563e(composerMo14944y, 6);
                    i10 &= -57345;
                } else {
                    shapeM9563e = shape2;
                }
                if (i8 != 0) {
                    fM9561c = DrawerDefaults.f13011a.m9561c();
                } else {
                    fM9561c = f4;
                }
                if ((i4 & 64) != 0) {
                    jM9560b = DrawerDefaults.f13011a.m9560b(composerMo14944y, 6);
                    i10 &= -3670017;
                } else {
                    jM9560b = j3;
                }
                if ((i4 & 128) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9560b, composerMo14944y, (i10 >> 18) & 14);
                    i10 &= -29360129;
                } else {
                    jM9434b = j4;
                }
                if ((i4 & 256) != 0) {
                    i12 = i10 & (-234881025);
                    j6 = jM9434b;
                    jM9562d = DrawerDefaults.f13011a.m9562d(composerMo14944y, 6);
                } else {
                    jM9562d = j5;
                    i12 = i10;
                    j6 = jM9434b;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1305806945, i12, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller15 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller15);
                objMo14909L = compositionScopedCoroutineScopeCanceller15;
            }
            final CoroutineScope coroutineScope15 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
            final DrawerState drawerState18 = drawerStateM9581r;
            final boolean z19 = z3;
            final long j111112 = jM9562d;
            final Shape shape18 = shapeM9563e;
            final long j111113 = jM9560b;
            final long j111114 = j6;
            final float f110 = fM9561c;
            Modifier modifier19 = modifier3;
            BoxWithConstraintsKt.m5093a(SizeKt.m5460f(modifier3, 0.0f, 1, null), null, false, ComposableLambdaKt.m16516e(816674999, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX INFO: renamed from: b */
                public final void m9597b(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, int i20) {
                    int i21;
                    if ((i20 & 6) == 0) {
                        i21 = i20 | (composer2.mo14935p(boxWithConstraintsScope) ? 4 : 2);
                    } else {
                        i21 = i20;
                    }
                    if ((i21 & 19) == 18 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(816674999, i21, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:503)");
                    }
                    long constraints = boxWithConstraintsScope.getConstraints();
                    if (!Constraints.m23514h(constraints)) {
                        throw new IllegalStateException("Drawer shouldn't have infinite width");
                    }
                    final float f111 = -Constraints.m23518l(constraints);
                    final Density density = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                    boolean zMo14935p = composer2.mo14935p(drawerState18) | composer2.mo14935p(density) | composer2.mo14939t(f111);
                    final DrawerState drawerState19 = drawerState18;
                    Object objMo14909L2 = composer2.mo14909L();
                    final float f112 = 0.0f;
                    if (zMo14935p || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168178invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168178invoke() {
                                drawerState19.m9620h(density);
                                final float f113 = f111;
                                final float f114 = f112;
                                AnchoredDraggableState.m9067J(drawerState19.getAnchoredDraggableState(), AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<DrawerValue>, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$1$1$anchors$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9598b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                        draggableAnchorsConfig.m9545a(DrawerValue.Closed, f113);
                                        draggableAnchorsConfig.m9545a(DrawerValue.Open, f114);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m9598b((DraggableAnchorsConfig) obj);
                                        return Unit.f175455a;
                                    }
                                }), null, 2, null);
                            }
                        };
                        composer2.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15222g((Function0) objMo14909L2, composer2, 0);
                    boolean z110 = composer2.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl;
                    Modifier.Companion companion = Modifier.INSTANCE;
                    Modifier modifierM9051e = AnchoredDraggableKt.m9051e(companion, drawerState18.getAnchoredDraggableState(), Orientation.Horizontal, z19, z110, null, false, 48, null);
                    final DrawerState drawerState110 = drawerState18;
                    final boolean z111 = z19;
                    final CoroutineScope coroutineScope16 = coroutineScope15;
                    long j111115 = j111112;
                    Shape shape19 = shape18;
                    long j111116 = j111113;
                    long j111117 = j111114;
                    float f113 = f110;
                    Function2 function4 = function2;
                    final Function3 function5 = function3;
                    Alignment.Companion companion2 = Alignment.INSTANCE;
                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM9051e);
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
                    Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                    Function2 function2M19970b = companion3.m19970b();
                    if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                    MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion2.m16923o(), false);
                    int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, companion);
                    Function0 function0M19969a2 = companion3.m19969a();
                    if (!(composer2.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer2.mo14928i();
                    if (composer2.mo14943x()) {
                        composer2.mo14915R(function0M19969a2);
                    } else {
                        composer2.mo14924e();
                    }
                    Composer composerM15873a2 = Updater.m15873a(composer2);
                    Updater.m15877e(composerM15873a2, measurePolicyM5080h2, companion3.m19971c());
                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                    Function2 function2M19970b2 = companion3.m19970b();
                    if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    }
                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                    function4.invoke(composer2, 0);
                    composer2.mo14926g();
                    boolean zM9618e = drawerState110.m9618e();
                    boolean zMo14938s = composer2.mo14938s(z111) | composer2.mo14935p(drawerState110) | composer2.mo14911N(coroutineScope16);
                    Object objMo14909L3 = composer2.mo14909L();
                    if (zMo14938s || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                        objMo14909L3 = new Function0<Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1

                            /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1 */
                            /* JADX INFO: loaded from: classes8.dex */
                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                            @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1", m151441f = "Drawer.kt", m151442l = {542}, m151443m = "invokeSuspend")
                            static final class C10571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                /* JADX INFO: renamed from: l */
                                int f13103l;

                                /* JADX INFO: renamed from: m */
                                final /* synthetic */ DrawerState f13104m;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                C10571(DrawerState drawerState, Continuation continuation) {
                                    super(2, continuation);
                                    this.f13104m = drawerState;
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Continuation create(Object obj, Continuation continuation) {
                                    return new C10571(this.f13104m, continuation);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                    return ((C10571) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    Object objF = IntrinsicsKt.m151432f();
                                    int i3 = this.f13103l;
                                    if (i3 == 0) {
                                        ResultKt.m150695b(obj);
                                        DrawerState drawerState = this.f13104m;
                                        this.f13103l = 1;
                                        if (drawerState.m9615b(this) == objF) {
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
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168179invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168179invoke() {
                                if (z111 && ((Boolean) drawerState110.getAnchoredDraggableState().getConfirmValueChange().invoke(DrawerValue.Closed)).booleanValue()) {
                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope16, null, null, new C10571(drawerState110, null), 3, null);
                                }
                            }
                        };
                        composer2.mo14902E(objMo14909L3);
                    }
                    Function0 function0 = (Function0) objMo14909L3;
                    boolean zMo14939t = composer2.mo14939t(f111) | composer2.mo14935p(drawerState110);
                    Object objMo14909L4 = composer2.mo14909L();
                    if (zMo14939t || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                        final float f114 = 0.0f;
                        objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(DrawerKt.m9579p(f111, f114, drawerState110.m9619g()));
                            }
                        };
                        composer2.mo14902E(objMo14909L4);
                    }
                    DrawerKt.m9569f(zM9618e, function0, (Function0) objMo14909L4, j111115, composer2, 0);
                    final String strM10176a = Strings_androidKt.m10176a(Strings.INSTANCE.m10173e(), composer2, 6);
                    Density density2 = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                    Modifier modifierM5477w = SizeKt.m5477w(companion, density2.mo4394w(Constraints.m23520n(constraints)), density2.mo4394w(Constraints.m23519m(constraints)), density2.mo4394w(Constraints.m23518l(constraints)), density2.mo4394w(Constraints.m23517k(constraints)));
                    boolean zMo14935p2 = composer2.mo14935p(drawerState110);
                    Object objMo14909L5 = composer2.mo14909L();
                    if (zMo14935p2 || objMo14909L5 == Composer.INSTANCE.m14946a()) {
                        objMo14909L5 = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$5$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final long m9600b(Density density3) {
                                return IntOffsetKt.m23610a(MathKt.m151831d(drawerState110.m9619g()), 0);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return IntOffset.m23595b(m9600b((Density) obj));
                            }
                        };
                        composer2.mo14902E(objMo14909L5);
                    }
                    Modifier modifierM5395m = PaddingKt.m5395m(OffsetKt.m5350a(modifierM5477w, (Function1) objMo14909L5), 0.0f, 0.0f, DrawerKt.f13014a, 0.0f, 11, null);
                    boolean zMo14935p3 = composer2.mo14935p(strM10176a) | composer2.mo14935p(drawerState110) | composer2.mo14911N(coroutineScope16);
                    Object objMo14909L6 = composer2.mo14909L();
                    if (zMo14935p3 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
                        objMo14909L6 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9601b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21891i0(semanticsPropertyReceiver, strM10176a);
                                if (drawerState110.m9618e()) {
                                    final DrawerState drawerState111 = drawerState110;
                                    final CoroutineScope coroutineScope17 = coroutineScope16;
                                    SemanticsPropertiesKt.m21900n(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1.1

                                        /* JADX INFO: renamed from: androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1", m151441f = "Drawer.kt", m151442l = {577}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f13114l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ DrawerState f13115m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(DrawerState drawerState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f13115m = drawerState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f13115m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f13114l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    DrawerState drawerState = this.f13115m;
                                                    this.f13114l = 1;
                                                    if (drawerState.m9615b(this) == objF) {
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
                                            if (((Boolean) drawerState111.getAnchoredDraggableState().getConfirmValueChange().invoke(DrawerValue.Closed)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope17, null, null, new AnonymousClass1(drawerState111, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9601b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L6);
                    }
                    SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM5395m, false, (Function1) objMo14909L6, 1, null), shape19, j111116, j111117, null, f113, ComposableLambdaKt.m16516e(-1941234439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$1$2$7
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9602b(Composer composer3, int i22) {
                            if ((i22 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1941234439, i22, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:586)");
                            }
                            Modifier modifierM5460f = SizeKt.m5460f(Modifier.INSTANCE, 0.0f, 1, null);
                            Function3 function6 = function5;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer3, 0);
                            int iM14891a3 = ComposablesKt.m14891a(composer3, 0);
                            CompositionLocalMap compositionLocalMapMo14923d3 = composer3.mo14923d();
                            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer3, modifierM5460f);
                            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a3 = companion4.m19969a();
                            if (!(composer3.mo14945z() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer3.mo14928i();
                            if (composer3.mo14943x()) {
                                composer3.mo14915R(function0M19969a3);
                            } else {
                                composer3.mo14924e();
                            }
                            Composer composerM15873a3 = Updater.m15873a(composer3);
                            Updater.m15877e(composerM15873a3, measurePolicyM5098a, companion4.m19971c());
                            Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion4.m19973e());
                            Function2 function2M19970b3 = companion4.m19970b();
                            if (composerM15873a3.mo14943x() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                            }
                            Updater.m15877e(composerM15873a3, modifierM16934e3, companion4.m19972d());
                            function6.invoke(ColumnScopeInstance.f7322a, composer3, 6);
                            composer3.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9602b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, 1572864, 16);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    m9597b((BoxWithConstraintsScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, 3072, 6);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            drawerState3 = drawerStateM9581r;
            f5 = fM9561c;
            z4 = z3;
            j7 = jM9560b;
            j8 = j6;
            j9 = jM9562d;
            shape3 = shapeM9563e;
            modifier4 = modifier19;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$ModalDrawer$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9603b(Composer composer2, int i20) {
                    DrawerKt.m9568e(function3, modifier4, drawerState3, z4, shape3, f5, j7, j8, j9, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9603b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m9569f(final boolean z2, final Function0 function0, final Function0 function1, final long j3, Composer composer, final int i3) {
        int i4;
        Modifier modifierM21747c;
        Composer composerMo14944y = composer.mo14944y(1983403750);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14938s(z2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14911N(function0) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14911N(function1) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerMo14944y.mo14941v(j3) ? C13781a.f101803n : 1024;
        }
        if ((i4 & 1171) == 1170 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1983403750, i4, -1, "androidx.compose.material.Scrim (Drawer.kt:829)");
            }
            final String strM10176a = Strings_androidKt.m10176a(Strings.INSTANCE.m10169a(), composerMo14944y, 6);
            if (z2) {
                composerMo14944y.mo14936q(487729414);
                Modifier.Companion companion = Modifier.INSTANCE;
                int i5 = i4 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                boolean z3 = i5 == 32;
                Object objMo14909L = composerMo14944y.mo14909L();
                if (z3 || objMo14909L == Composer.INSTANCE.m14946a()) {
                    objMo14909L = new DrawerKt$Scrim$dismissDrawer$1$1(function0, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Modifier modifierM19501d = SuspendingPointerInputFilterKt.m19501d(companion, function0, (Function2) objMo14909L);
                boolean zMo14935p = (i5 == 32) | composerMo14944y.mo14935p(strM10176a);
                Object objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                    objMo14909L2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.DrawerKt$Scrim$dismissDrawer$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9608b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM10176a);
                            final Function0 function2 = function0;
                            SemanticsPropertiesKt.m21924z(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.DrawerKt$Scrim$dismissDrawer$2$1.1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    function2.invoke();
                                    return Boolean.TRUE;
                                }
                            }, 1, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9608b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                modifierM21747c = SemanticsModifierKt.m21747c(modifierM19501d, true, (Function1) objMo14909L2);
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(487978282);
                composerMo14944y.mo14933n();
                modifierM21747c = Modifier.INSTANCE;
            }
            Modifier modifierMo2732j0 = SizeKt.m5460f(Modifier.INSTANCE, 0.0f, 1, null).mo2732j0(modifierM21747c);
            boolean z4 = ((i4 & 7168) == 2048) | ((i4 & 896) == 256);
            Object objMo14909L3 = composerMo14944y.mo14909L();
            if (z4 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                objMo14909L3 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.DrawerKt$Scrim$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9604b(DrawScope drawScope) {
                        DrawScope.CC.m18473o(drawScope, j3, 0L, 0L, ((Number) function1.invoke()).floatValue(), null, null, 0, 118, null);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9604b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            }
            CanvasKt.m3938b(modifierMo2732j0, (Function1) objMo14909L3, composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.DrawerKt$Scrim$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9605b(Composer composer2, int i6) {
                    DrawerKt.m9569f(z2, function0, function1, j3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9605b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final float m9579p(float f3, float f4, float f5) {
        float f6 = (f5 - f3) / (f4 - f3);
        if (f6 < 0.0f) {
            f6 = 0.0f;
        }
        if (f6 > 1.0f) {
            return 1.0f;
        }
        return f6;
    }

    /* JADX INFO: renamed from: q */
    public static final BottomDrawerState m9580q(final BottomDrawerValue bottomDrawerValue, final Function1 function1, final AnimationSpec animationSpec, Composer composer, int i3, int i4) {
        if ((i4 & 2) != 0) {
            function1 = new Function1<BottomDrawerValue, Boolean>() { // from class: androidx.compose.material.DrawerKt$rememberBottomDrawerState$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(BottomDrawerValue bottomDrawerValue2) {
                    return Boolean.TRUE;
                }
            };
        }
        if ((i4 & 4) != 0) {
            animationSpec = DrawerDefaults.f13011a.m9559a();
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1477366969, i3, -1, "androidx.compose.material.rememberBottomDrawerState (Drawer.kt:448)");
        }
        final Density density = (Density) composer.mo14900C(CompositionLocalsKt.m21159e());
        Object[] objArr = {density};
        Saver saverM9246a = BottomDrawerState.f12404c.m9246a(density, function1, animationSpec);
        boolean zMo14935p = ((((i3 & 14) ^ 6) > 4 && composer.mo14935p(bottomDrawerValue)) || (i3 & 6) == 4) | composer.mo14935p(density) | ((((i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composer.mo14935p(function1)) || (i3 & 48) == 32) | composer.mo14911N(animationSpec);
        Object objMo14909L = composer.mo14909L();
        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new Function0<BottomDrawerState>() { // from class: androidx.compose.material.DrawerKt$rememberBottomDrawerState$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final BottomDrawerState invoke() {
                    return new BottomDrawerState(bottomDrawerValue, density, function1, animationSpec);
                }
            };
            composer.mo14902E(objMo14909L);
        }
        BottomDrawerState bottomDrawerState = (BottomDrawerState) RememberSaveableKt.m16555e(objArr, saverM9246a, null, (Function0) objMo14909L, composer, 0, 4);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return bottomDrawerState;
    }

    /* JADX INFO: renamed from: r */
    public static final DrawerState m9581r(final DrawerValue drawerValue, final Function1 function1, Composer composer, int i3, int i4) {
        if ((i4 & 2) != 0) {
            function1 = new Function1<DrawerValue, Boolean>() { // from class: androidx.compose.material.DrawerKt$rememberDrawerState$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(DrawerValue drawerValue2) {
                    return Boolean.TRUE;
                }
            };
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1435874229, i3, -1, "androidx.compose.material.rememberDrawerState (Drawer.kt:429)");
        }
        Object[] objArr = new Object[0];
        Saver saverM9622a = DrawerState.INSTANCE.m9622a(function1);
        boolean z2 = ((((i3 & 14) ^ 6) > 4 && composer.mo14935p(drawerValue)) || (i3 & 6) == 4) | ((((i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composer.mo14935p(function1)) || (i3 & 48) == 32);
        Object objMo14909L = composer.mo14909L();
        if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new Function0<DrawerState>() { // from class: androidx.compose.material.DrawerKt$rememberDrawerState$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DrawerState invoke() {
                    return new DrawerState(drawerValue, function1);
                }
            };
            composer.mo14902E(objMo14909L);
        }
        DrawerState drawerState = (DrawerState) RememberSaveableKt.m16555e(objArr, saverM9622a, null, (Function0) objMo14909L, composer, 0, 4);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return drawerState;
    }
}
