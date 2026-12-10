package androidx.compose.material;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.AbstractC1629g;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.LayoutKt;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.MultiContentMeasurePolicy;
import androidx.compose.p005ui.layout.MultiContentMeasurePolicyKt;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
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
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a=\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0080\u0002\u0010,\u001a\u00020\u00122\u001c\u0010\u0015\u001a\u0018\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0005¢\u0006\u0002\b\u0013¢\u0006\u0002\b\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u000e2\u0015\b\u0002\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0019¢\u0006\u0002\b\u00132\u0019\b\u0002\u0010\u001b\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00120\u0005¢\u0006\u0002\b\u00132\u0015\b\u0002\u0010\u001c\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0019¢\u0006\u0002\b\u00132\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\u00062\b\b\u0002\u0010!\u001a\u00020 2\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010%\u001a\u00020$2\b\b\u0002\u0010&\u001a\u00020$2\b\b\u0002\u0010'\u001a\u00020\"2\b\b\u0002\u0010(\u001a\u00020$2\b\b\u0002\u0010)\u001a\u00020$2\u0017\u0010+\u001a\u0013\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u00120\u0005¢\u0006\u0002\b\u0013H\u0007ø\u0001\u0000¢\u0006\u0004\b,\u0010-\u001ar\u0010/\u001a\u00020\u00122\u0006\u0010.\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$2\u0006\u0010'\u001a\u00020\"2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\u001c\u0010+\u001a\u0018\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0005¢\u0006\u0002\b\u0013¢\u0006\u0002\b\u0014H\u0003ø\u0001\u0000¢\u0006\u0004\b/\u00100\u001a\u009b\u0001\u00105\u001a\u00020\u00122\u0013\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0019¢\u0006\u0002\b\u00132\u0011\u00101\u001a\r\u0012\u0004\u0012\u00020\u00120\u0019¢\u0006\u0002\b\u00132\u0011\u00102\u001a\r\u0012\u0004\u0012\u00020\u00120\u0019¢\u0006\u0002\b\u00132\u0013\u0010\u001c\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0019¢\u0006\u0002\b\u00132\u0011\u0010\u001b\u001a\r\u0012\u0004\u0012\u00020\u00120\u0019¢\u0006\u0002\b\u00132\u0006\u0010'\u001a\u00020\"2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00030\u00192\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u00104\u001a\u00020\bH\u0003ø\u0001\u0000¢\u0006\u0004\b5\u00106\u001a#\u0010;\u001a\u00020:2\n\u0010.\u001a\u0006\u0012\u0002\b\u0003072\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b;\u0010<\"\u0014\u0010>\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010=\"\u0014\u0010?\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010=\"\u0014\u0010@\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010=\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006A"}, m150671d2 = {"Landroidx/compose/material/BottomSheetValue;", "initialValue", "Landroidx/compose/animation/core/AnimationSpec;", "", "animationSpec", "Lkotlin/Function1;", "", "confirmStateChange", "Landroidx/compose/material/BottomSheetState;", "l", "(Landroidx/compose/material/BottomSheetValue;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material/BottomSheetState;", "bottomSheetState", "Landroidx/compose/material/SnackbarHostState;", "snackbarHostState", "Landroidx/compose/material/BottomSheetScaffoldState;", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/material/BottomSheetState;Landroidx/compose/material/SnackbarHostState;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material/BottomSheetScaffoldState;", "Landroidx/compose/foundation/layout/ColumnScope;", "", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "sheetContent", "Landroidx/compose/ui/Modifier;", "modifier", "scaffoldState", "Lkotlin/Function0;", "topBar", "snackbarHost", "floatingActionButton", "Landroidx/compose/material/FabPosition;", "floatingActionButtonPosition", "sheetGesturesEnabled", "Landroidx/compose/ui/graphics/Shape;", "sheetShape", "Landroidx/compose/ui/unit/Dp;", "sheetElevation", "Landroidx/compose/ui/graphics/Color;", "sheetBackgroundColor", "sheetContentColor", "sheetPeekHeight", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "contentColor", "Landroidx/compose/foundation/layout/PaddingValues;", "content", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Landroidx/compose/material/BottomSheetScaffoldState;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;IZLandroidx/compose/ui/graphics/Shape;FJJFJJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "state", "a", "(Landroidx/compose/material/BottomSheetState;ZLandroidx/compose/ui/graphics/Shape;FJJFLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "body", "bottomSheet", "sheetOffset", "sheetState", "c", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;FLkotlin/jvm/functions/Function0;ILandroidx/compose/material/BottomSheetState;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/material/AnchoredDraggableState;", "Landroidx/compose/foundation/gestures/Orientation;", "orientation", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/material/AnchoredDraggableState;Landroidx/compose/foundation/gestures/Orientation;)Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "F", "FabSpacing", "BottomSheetScaffoldPositionalThreshold", "BottomSheetScaffoldVelocityThreshold", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BottomSheetScaffoldKt {

    /* JADX INFO: renamed from: a */
    private static final float f12489a = C1840Dp.m23553h(16);

    /* JADX INFO: renamed from: b */
    private static final float f12490b = C1840Dp.m23553h(56);

    /* JADX INFO: renamed from: c */
    private static final float f12491c = C1840Dp.m23553h(125);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:102:0x0116 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x0118  */
    /* JADX WARN: Code duplicated, block: B:106:0x0121  */
    /* JADX WARN: Code duplicated, block: B:109:0x0136  */
    /* JADX WARN: Code duplicated, block: B:112:0x0168  */
    /* JADX WARN: Code duplicated, block: B:113:0x016a  */
    /* JADX WARN: Code duplicated, block: B:116:0x0173  */
    /* JADX WARN: Code duplicated, block: B:118:0x0179  */
    /* JADX WARN: Code duplicated, block: B:121:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:122:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:125:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:127:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:130:0x0202  */
    /* JADX WARN: Code duplicated, block: B:133:0x020b  */
    /* JADX WARN: Code duplicated, block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0084  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0090  */
    /* JADX WARN: Code duplicated, block: B:54:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x009c  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:64:0x00af  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:71:0x00be  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00db  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:94:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:98:0x010a  */
    /* JADX INFO: renamed from: a */
    public static final void m9281a(final BottomSheetState bottomSheetState, final boolean z2, final Shape shape, final float f3, final long j3, final long j4, final float f4, Modifier modifier, final Function3 function3, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        final Modifier modifier2;
        int i12;
        int i13;
        Object objMo14909L;
        Composer.Companion companion;
        final CoroutineScope coroutineScope;
        final float fMo4383D1;
        int i14;
        boolean z3;
        boolean z4;
        Object objMo14909L2;
        boolean z5;
        boolean zMo14911N;
        Object objMo14909L3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-412323066);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(bottomSheetState) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) == 0) {
            if ((i3 & 48) == 0) {
                i5 |= composerMo14944y.mo14938s(z2) ? 32 : 16;
            }
            if ((i4 & 4) != 0) {
                if ((i3 & 384) == 0) {
                    if (composerMo14944y.mo14935p(shape)) {
                        i6 = 256;
                    } else {
                        i6 = 128;
                    }
                    i5 |= i6;
                }
                if ((i4 & 8) != 0) {
                    if ((i3 & 3072) == 0) {
                        if (composerMo14944y.mo14939t(f3)) {
                            i7 = C13781a.f101803n;
                        } else {
                            i7 = 1024;
                        }
                        i5 |= i7;
                    }
                    if ((i4 & 16) != 0) {
                        i5 |= 24576;
                    } else if ((i3 & 24576) == 0) {
                        if (composerMo14944y.mo14941v(j3)) {
                            i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i8 = Segment.SIZE;
                        }
                        i5 |= i8;
                    }
                    if ((i4 & 32) != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14941v(j4)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i5 |= i9;
                    }
                    if ((i4 & 64) != 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14939t(f4)) {
                            i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i10 = 524288;
                        }
                        i5 |= i10;
                    }
                    i11 = i4 & 128;
                    if (i11 != 0) {
                        i5 |= 12582912;
                        modifier2 = modifier;
                    } else {
                        modifier2 = modifier;
                        if ((i3 & 12582912) == 0) {
                            if (composerMo14944y.mo14935p(modifier2)) {
                                i12 = 8388608;
                            } else {
                                i12 = 4194304;
                            }
                            i5 |= i12;
                        }
                    }
                    if ((i4 & 256) != 0) {
                        i5 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i13 = 67108864;
                        } else {
                            i13 = 33554432;
                        }
                        i5 |= i13;
                    }
                    if ((38347923 & i5) == 38347922 || !composerMo14944y.mo14921b()) {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-412323066, i5, -1, "androidx.compose.material.BottomSheet (BottomSheetScaffold.kt:408)");
                        }
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                            composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller);
                            objMo14909L = compositionScopedCoroutineScopeCanceller;
                        }
                        coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                        fMo4383D1 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f4);
                        AnchoredDraggableState anchoredDraggableState = bottomSheetState.getAnchoredDraggableState();
                        Orientation orientation = Orientation.Vertical;
                        boolean zMo14939t = composerMo14944y.mo14939t(fMo4383D1);
                        i14 = i5 & 14;
                        if (i14 == 4) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = zMo14939t | z3;
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z4 || objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<BottomSheetValue>, ? extends BottomSheetValue>>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1

                                /* JADX INFO: loaded from: classes.dex */
                                @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                public /* synthetic */ class WhenMappings {

                                    /* JADX INFO: renamed from: a */
                                    public static final /* synthetic */ int[] f12494a;

                                    static {
                                        int[] iArr = new int[BottomSheetValue.values().length];
                                        try {
                                            iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                                        } catch (NoSuchFieldError unused) {
                                        }
                                        try {
                                            iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                                        } catch (NoSuchFieldError unused2) {
                                        }
                                        f12494a = iArr;
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final Pair m9293b(long j5, long j6) {
                                    BottomSheetValue bottomSheetValue;
                                    final int iM23517k = Constraints.m23517k(j6);
                                    final float fM23636f = IntSize.m23636f(j5);
                                    final float f5 = fMo4383D1;
                                    DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomSheetValue>, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1$newAnchors$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9294b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                            draggableAnchorsConfig.m9545a(BottomSheetValue.Collapsed, iM23517k - f5);
                                            float f6 = fM23636f;
                                            if (f6 <= 0.0f || f6 == f5) {
                                                return;
                                            }
                                            draggableAnchorsConfig.m9545a(BottomSheetValue.Expanded, iM23517k - f6);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m9294b((DraggableAnchorsConfig) obj);
                                            return Unit.f175455a;
                                        }
                                    });
                                    int i15 = WhenMappings.f12494a[((BottomSheetValue) bottomSheetState.getAnchoredDraggableState().m9094x()).ordinal()];
                                    if (i15 == 1) {
                                        bottomSheetValue = BottomSheetValue.Collapsed;
                                    } else {
                                        if (i15 != 2) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        bottomSheetValue = BottomSheetValue.Expanded;
                                        if (!draggableAnchorsM9047a.mo9541c(bottomSheetValue)) {
                                            bottomSheetValue = BottomSheetValue.Collapsed;
                                        }
                                    }
                                    return TuplesKt.m150704a(draggableAnchorsM9047a, bottomSheetValue);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    return m9293b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        Modifier modifierM9051e = AnchoredDraggableKt.m9051e(AnchoredDraggableKt.m9054h(modifier2, anchoredDraggableState, orientation, (Function2) objMo14909L2), bottomSheetState.getAnchoredDraggableState(), orientation, z2, false, null, false, 56, null);
                        if (i14 == 4) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        zMo14911N = z5 | composerMo14944y.mo14911N(coroutineScope);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14911N || objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9295b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    if (bottomSheetState.getAnchoredDraggableState().m9086o().getSize() > 1) {
                                        if (bottomSheetState.m9317e()) {
                                            final BottomSheetState bottomSheetState2 = bottomSheetState;
                                            final CoroutineScope coroutineScope2 = coroutineScope;
                                            SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.1

                                                /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1, reason: invalid class name */
                                                /* JADX INFO: loaded from: classes12.dex */
                                                @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                                @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1", m151441f = "BottomSheetScaffold.kt", m151442l = {445}, m151443m = "invokeSuspend")
                                                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                    /* JADX INFO: renamed from: l */
                                                    int f12502l;

                                                    /* JADX INFO: renamed from: m */
                                                    final /* synthetic */ BottomSheetState f12503m;

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                        super(2, continuation);
                                                        this.f12503m = bottomSheetState;
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Continuation create(Object obj, Continuation continuation) {
                                                        return new AnonymousClass1(this.f12503m, continuation);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                        return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Object invokeSuspend(Object obj) {
                                                        Object objF = IntrinsicsKt.m151432f();
                                                        int i3 = this.f12502l;
                                                        if (i3 == 0) {
                                                            ResultKt.m150695b(obj);
                                                            BottomSheetState bottomSheetState = this.f12503m;
                                                            this.f12502l = 1;
                                                            if (bottomSheetState.m9314b(this) == objF) {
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
                                                    if (((Boolean) bottomSheetState2.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Expanded)).booleanValue()) {
                                                        BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(bottomSheetState2, null), 3, null);
                                                    }
                                                    return Boolean.TRUE;
                                                }
                                            }, 1, null);
                                        } else {
                                            final BottomSheetState bottomSheetState3 = bottomSheetState;
                                            final CoroutineScope coroutineScope3 = coroutineScope;
                                            SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.2

                                                /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1, reason: invalid class name */
                                                /* JADX INFO: loaded from: classes8.dex */
                                                @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                                @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1", m151441f = "BottomSheetScaffold.kt", m151442l = {452}, m151443m = "invokeSuspend")
                                                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                    /* JADX INFO: renamed from: l */
                                                    int f12506l;

                                                    /* JADX INFO: renamed from: m */
                                                    final /* synthetic */ BottomSheetState f12507m;

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                        super(2, continuation);
                                                        this.f12507m = bottomSheetState;
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Continuation create(Object obj, Continuation continuation) {
                                                        return new AnonymousClass1(this.f12507m, continuation);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                        return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Object invokeSuspend(Object obj) {
                                                        Object objF = IntrinsicsKt.m151432f();
                                                        int i3 = this.f12506l;
                                                        if (i3 == 0) {
                                                            ResultKt.m150695b(obj);
                                                            BottomSheetState bottomSheetState = this.f12507m;
                                                            this.f12506l = 1;
                                                            if (bottomSheetState.m9313a(this) == objF) {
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
                                                    if (((Boolean) bottomSheetState3.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Collapsed)).booleanValue()) {
                                                        BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(bottomSheetState3, null), 3, null);
                                                    }
                                                    return Boolean.TRUE;
                                                }
                                            }, 1, null);
                                        }
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m9295b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        int i15 = i5 >> 6;
                        SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM9051e, false, (Function1) objMo14909L3, 1, null), shape, j3, j4, null, f3, ComposableLambdaKt.m16516e(2055704138, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$3
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9296b(Composer composer2, int i16) {
                                if ((i16 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2055704138, i16, -1, "androidx.compose.material.BottomSheet.<anonymous> (BottomSheetScaffold.kt:462)");
                                }
                                Function3 function4 = function3;
                                Modifier.Companion companion2 = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion2);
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
                                Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                                Function2 function2M19970b = companion3.m19970b();
                                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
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
                                m9296b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, ((i5 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864 | (i15 & 896) | (i15 & 7168) | ((i5 << 6) & 458752), 16);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    } else {
                        composerMo14944y.mo14930k();
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9297b(Composer composer2, int i16) {
                                BottomSheetScaffoldKt.m9281a(bottomSheetState, z2, shape, f3, j3, j4, f4, modifier2, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9297b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 3072;
                if ((i4 & 16) != 0) {
                    i5 |= 24576;
                } else if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14941v(j3)) {
                        i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i8 = Segment.SIZE;
                    }
                    i5 |= i8;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14941v(j4)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((i4 & 64) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14939t(f4)) {
                        i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i10 = 524288;
                    }
                    i5 |= i10;
                }
                i11 = i4 & 128;
                if (i11 != 0) {
                    i5 |= 12582912;
                    modifier2 = modifier;
                } else {
                    modifier2 = modifier;
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14935p(modifier2)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i5 |= i12;
                    }
                }
                if ((i4 & 256) != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i5 |= i13;
                }
                if ((38347923 & i5) == 38347922) {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-412323066, i5, -1, "androidx.compose.material.BottomSheet (BottomSheetScaffold.kt:408)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller2 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller2);
                        objMo14909L = compositionScopedCoroutineScopeCanceller2;
                    }
                    coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    fMo4383D1 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f4);
                    AnchoredDraggableState anchoredDraggableState2 = bottomSheetState.getAnchoredDraggableState();
                    Orientation orientation2 = Orientation.Vertical;
                    boolean zMo14939t2 = composerMo14944y.mo14939t(fMo4383D1);
                    i14 = i5 & 14;
                    if (i14 == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = zMo14939t2 | z3;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z4) {
                        objMo14909L2 = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<BottomSheetValue>, ? extends BottomSheetValue>>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1

                            /* JADX INFO: loaded from: classes.dex */
                            @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                            public /* synthetic */ class WhenMappings {

                                /* JADX INFO: renamed from: a */
                                public static final /* synthetic */ int[] f12494a;

                                static {
                                    int[] iArr = new int[BottomSheetValue.values().length];
                                    try {
                                        iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                                    } catch (NoSuchFieldError unused) {
                                    }
                                    try {
                                        iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                                    } catch (NoSuchFieldError unused2) {
                                    }
                                    f12494a = iArr;
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final Pair m9293b(long j5, long j6) {
                                BottomSheetValue bottomSheetValue;
                                final int iM23517k = Constraints.m23517k(j6);
                                final float fM23636f = IntSize.m23636f(j5);
                                final float f5 = fMo4383D1;
                                DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomSheetValue>, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1$newAnchors$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9294b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                        draggableAnchorsConfig.m9545a(BottomSheetValue.Collapsed, iM23517k - f5);
                                        float f6 = fM23636f;
                                        if (f6 <= 0.0f || f6 == f5) {
                                            return;
                                        }
                                        draggableAnchorsConfig.m9545a(BottomSheetValue.Expanded, iM23517k - f6);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m9294b((DraggableAnchorsConfig) obj);
                                        return Unit.f175455a;
                                    }
                                });
                                int i16 = WhenMappings.f12494a[((BottomSheetValue) bottomSheetState.getAnchoredDraggableState().m9094x()).ordinal()];
                                if (i16 == 1) {
                                    bottomSheetValue = BottomSheetValue.Collapsed;
                                } else {
                                    if (i16 != 2) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    bottomSheetValue = BottomSheetValue.Expanded;
                                    if (!draggableAnchorsM9047a.mo9541c(bottomSheetValue)) {
                                        bottomSheetValue = BottomSheetValue.Collapsed;
                                    }
                                }
                                return TuplesKt.m150704a(draggableAnchorsM9047a, bottomSheetValue);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m9293b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<BottomSheetValue>, ? extends BottomSheetValue>>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1

                            /* JADX INFO: loaded from: classes.dex */
                            @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                            public /* synthetic */ class WhenMappings {

                                /* JADX INFO: renamed from: a */
                                public static final /* synthetic */ int[] f12494a;

                                static {
                                    int[] iArr = new int[BottomSheetValue.values().length];
                                    try {
                                        iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                                    } catch (NoSuchFieldError unused) {
                                    }
                                    try {
                                        iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                                    } catch (NoSuchFieldError unused2) {
                                    }
                                    f12494a = iArr;
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final Pair m9293b(long j5, long j6) {
                                BottomSheetValue bottomSheetValue;
                                final int iM23517k = Constraints.m23517k(j6);
                                final float fM23636f = IntSize.m23636f(j5);
                                final float f5 = fMo4383D1;
                                DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomSheetValue>, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1$newAnchors$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9294b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                        draggableAnchorsConfig.m9545a(BottomSheetValue.Collapsed, iM23517k - f5);
                                        float f6 = fM23636f;
                                        if (f6 <= 0.0f || f6 == f5) {
                                            return;
                                        }
                                        draggableAnchorsConfig.m9545a(BottomSheetValue.Expanded, iM23517k - f6);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m9294b((DraggableAnchorsConfig) obj);
                                        return Unit.f175455a;
                                    }
                                });
                                int i16 = WhenMappings.f12494a[((BottomSheetValue) bottomSheetState.getAnchoredDraggableState().m9094x()).ordinal()];
                                if (i16 == 1) {
                                    bottomSheetValue = BottomSheetValue.Collapsed;
                                } else {
                                    if (i16 != 2) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    bottomSheetValue = BottomSheetValue.Expanded;
                                    if (!draggableAnchorsM9047a.mo9541c(bottomSheetValue)) {
                                        bottomSheetValue = BottomSheetValue.Collapsed;
                                    }
                                }
                                return TuplesKt.m150704a(draggableAnchorsM9047a, bottomSheetValue);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m9293b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    Modifier modifierM9051e2 = AnchoredDraggableKt.m9051e(AnchoredDraggableKt.m9054h(modifier2, anchoredDraggableState2, orientation2, (Function2) objMo14909L2), bottomSheetState.getAnchoredDraggableState(), orientation2, z2, false, null, false, 56, null);
                    if (i14 == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    zMo14911N = z5 | composerMo14944y.mo14911N(coroutineScope);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14911N) {
                        objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9295b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                if (bottomSheetState.getAnchoredDraggableState().m9086o().getSize() > 1) {
                                    if (bottomSheetState.m9317e()) {
                                        final BottomSheetState bottomSheetState2 = bottomSheetState;
                                        final CoroutineScope coroutineScope2 = coroutineScope;
                                        SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.1

                                            /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes12.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1", m151441f = "BottomSheetScaffold.kt", m151442l = {445}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f12502l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ BottomSheetState f12503m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f12503m = bottomSheetState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f12503m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f12502l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        BottomSheetState bottomSheetState = this.f12503m;
                                                        this.f12502l = 1;
                                                        if (bottomSheetState.m9314b(this) == objF) {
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
                                                if (((Boolean) bottomSheetState2.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Expanded)).booleanValue()) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(bottomSheetState2, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    } else {
                                        final BottomSheetState bottomSheetState3 = bottomSheetState;
                                        final CoroutineScope coroutineScope3 = coroutineScope;
                                        SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.2

                                            /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes8.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1", m151441f = "BottomSheetScaffold.kt", m151442l = {452}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f12506l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ BottomSheetState f12507m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f12507m = bottomSheetState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f12507m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f12506l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        BottomSheetState bottomSheetState = this.f12507m;
                                                        this.f12506l = 1;
                                                        if (bottomSheetState.m9313a(this) == objF) {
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
                                                if (((Boolean) bottomSheetState3.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Collapsed)).booleanValue()) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(bottomSheetState3, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    }
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9295b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9295b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                if (bottomSheetState.getAnchoredDraggableState().m9086o().getSize() > 1) {
                                    if (bottomSheetState.m9317e()) {
                                        final BottomSheetState bottomSheetState2 = bottomSheetState;
                                        final CoroutineScope coroutineScope2 = coroutineScope;
                                        SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.1

                                            /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes12.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1", m151441f = "BottomSheetScaffold.kt", m151442l = {445}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f12502l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ BottomSheetState f12503m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f12503m = bottomSheetState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f12503m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f12502l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        BottomSheetState bottomSheetState = this.f12503m;
                                                        this.f12502l = 1;
                                                        if (bottomSheetState.m9314b(this) == objF) {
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
                                                if (((Boolean) bottomSheetState2.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Expanded)).booleanValue()) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(bottomSheetState2, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    } else {
                                        final BottomSheetState bottomSheetState3 = bottomSheetState;
                                        final CoroutineScope coroutineScope3 = coroutineScope;
                                        SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.2

                                            /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes8.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1", m151441f = "BottomSheetScaffold.kt", m151442l = {452}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f12506l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ BottomSheetState f12507m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f12507m = bottomSheetState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f12507m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f12506l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        BottomSheetState bottomSheetState = this.f12507m;
                                                        this.f12506l = 1;
                                                        if (bottomSheetState.m9313a(this) == objF) {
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
                                                if (((Boolean) bottomSheetState3.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Collapsed)).booleanValue()) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(bottomSheetState3, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    }
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9295b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    int i16 = i5 >> 6;
                    SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM9051e2, false, (Function1) objMo14909L3, 1, null), shape, j3, j4, null, f3, ComposableLambdaKt.m16516e(2055704138, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$3
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9296b(Composer composer2, int i17) {
                            if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2055704138, i17, -1, "androidx.compose.material.BottomSheet.<anonymous> (BottomSheetScaffold.kt:462)");
                            }
                            Function3 function4 = function3;
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion2);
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
                            Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                            Function2 function2M19970b = companion3.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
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
                            m9296b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i5 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864 | (i16 & 896) | (i16 & 7168) | ((i5 << 6) & 458752), 16);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                } else {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-412323066, i5, -1, "androidx.compose.material.BottomSheet (BottomSheetScaffold.kt:408)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller3 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller3);
                        objMo14909L = compositionScopedCoroutineScopeCanceller3;
                    }
                    coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    fMo4383D1 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f4);
                    AnchoredDraggableState anchoredDraggableState3 = bottomSheetState.getAnchoredDraggableState();
                    Orientation orientation3 = Orientation.Vertical;
                    boolean zMo14939t3 = composerMo14944y.mo14939t(fMo4383D1);
                    i14 = i5 & 14;
                    if (i14 == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = zMo14939t3 | z3;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z4) {
                        objMo14909L2 = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<BottomSheetValue>, ? extends BottomSheetValue>>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1

                            /* JADX INFO: loaded from: classes.dex */
                            @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                            public /* synthetic */ class WhenMappings {

                                /* JADX INFO: renamed from: a */
                                public static final /* synthetic */ int[] f12494a;

                                static {
                                    int[] iArr = new int[BottomSheetValue.values().length];
                                    try {
                                        iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                                    } catch (NoSuchFieldError unused) {
                                    }
                                    try {
                                        iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                                    } catch (NoSuchFieldError unused2) {
                                    }
                                    f12494a = iArr;
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final Pair m9293b(long j5, long j6) {
                                BottomSheetValue bottomSheetValue;
                                final int iM23517k = Constraints.m23517k(j6);
                                final float fM23636f = IntSize.m23636f(j5);
                                final float f5 = fMo4383D1;
                                DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomSheetValue>, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1$newAnchors$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9294b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                        draggableAnchorsConfig.m9545a(BottomSheetValue.Collapsed, iM23517k - f5);
                                        float f6 = fM23636f;
                                        if (f6 <= 0.0f || f6 == f5) {
                                            return;
                                        }
                                        draggableAnchorsConfig.m9545a(BottomSheetValue.Expanded, iM23517k - f6);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m9294b((DraggableAnchorsConfig) obj);
                                        return Unit.f175455a;
                                    }
                                });
                                int i17 = WhenMappings.f12494a[((BottomSheetValue) bottomSheetState.getAnchoredDraggableState().m9094x()).ordinal()];
                                if (i17 == 1) {
                                    bottomSheetValue = BottomSheetValue.Collapsed;
                                } else {
                                    if (i17 != 2) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    bottomSheetValue = BottomSheetValue.Expanded;
                                    if (!draggableAnchorsM9047a.mo9541c(bottomSheetValue)) {
                                        bottomSheetValue = BottomSheetValue.Collapsed;
                                    }
                                }
                                return TuplesKt.m150704a(draggableAnchorsM9047a, bottomSheetValue);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m9293b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<BottomSheetValue>, ? extends BottomSheetValue>>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1

                            /* JADX INFO: loaded from: classes.dex */
                            @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                            public /* synthetic */ class WhenMappings {

                                /* JADX INFO: renamed from: a */
                                public static final /* synthetic */ int[] f12494a;

                                static {
                                    int[] iArr = new int[BottomSheetValue.values().length];
                                    try {
                                        iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                                    } catch (NoSuchFieldError unused) {
                                    }
                                    try {
                                        iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                                    } catch (NoSuchFieldError unused2) {
                                    }
                                    f12494a = iArr;
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final Pair m9293b(long j5, long j6) {
                                BottomSheetValue bottomSheetValue;
                                final int iM23517k = Constraints.m23517k(j6);
                                final float fM23636f = IntSize.m23636f(j5);
                                final float f5 = fMo4383D1;
                                DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomSheetValue>, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1$newAnchors$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9294b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                        draggableAnchorsConfig.m9545a(BottomSheetValue.Collapsed, iM23517k - f5);
                                        float f6 = fM23636f;
                                        if (f6 <= 0.0f || f6 == f5) {
                                            return;
                                        }
                                        draggableAnchorsConfig.m9545a(BottomSheetValue.Expanded, iM23517k - f6);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m9294b((DraggableAnchorsConfig) obj);
                                        return Unit.f175455a;
                                    }
                                });
                                int i17 = WhenMappings.f12494a[((BottomSheetValue) bottomSheetState.getAnchoredDraggableState().m9094x()).ordinal()];
                                if (i17 == 1) {
                                    bottomSheetValue = BottomSheetValue.Collapsed;
                                } else {
                                    if (i17 != 2) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    bottomSheetValue = BottomSheetValue.Expanded;
                                    if (!draggableAnchorsM9047a.mo9541c(bottomSheetValue)) {
                                        bottomSheetValue = BottomSheetValue.Collapsed;
                                    }
                                }
                                return TuplesKt.m150704a(draggableAnchorsM9047a, bottomSheetValue);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m9293b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    Modifier modifierM9051e3 = AnchoredDraggableKt.m9051e(AnchoredDraggableKt.m9054h(modifier2, anchoredDraggableState3, orientation3, (Function2) objMo14909L2), bottomSheetState.getAnchoredDraggableState(), orientation3, z2, false, null, false, 56, null);
                    if (i14 == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    zMo14911N = z5 | composerMo14944y.mo14911N(coroutineScope);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14911N) {
                        objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9295b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                if (bottomSheetState.getAnchoredDraggableState().m9086o().getSize() > 1) {
                                    if (bottomSheetState.m9317e()) {
                                        final BottomSheetState bottomSheetState2 = bottomSheetState;
                                        final CoroutineScope coroutineScope2 = coroutineScope;
                                        SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.1

                                            /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes12.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1", m151441f = "BottomSheetScaffold.kt", m151442l = {445}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f12502l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ BottomSheetState f12503m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f12503m = bottomSheetState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f12503m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f12502l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        BottomSheetState bottomSheetState = this.f12503m;
                                                        this.f12502l = 1;
                                                        if (bottomSheetState.m9314b(this) == objF) {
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
                                                if (((Boolean) bottomSheetState2.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Expanded)).booleanValue()) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(bottomSheetState2, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    } else {
                                        final BottomSheetState bottomSheetState3 = bottomSheetState;
                                        final CoroutineScope coroutineScope3 = coroutineScope;
                                        SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.2

                                            /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes8.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1", m151441f = "BottomSheetScaffold.kt", m151442l = {452}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f12506l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ BottomSheetState f12507m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f12507m = bottomSheetState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f12507m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f12506l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        BottomSheetState bottomSheetState = this.f12507m;
                                                        this.f12506l = 1;
                                                        if (bottomSheetState.m9313a(this) == objF) {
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
                                                if (((Boolean) bottomSheetState3.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Collapsed)).booleanValue()) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(bottomSheetState3, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    }
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9295b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9295b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                if (bottomSheetState.getAnchoredDraggableState().m9086o().getSize() > 1) {
                                    if (bottomSheetState.m9317e()) {
                                        final BottomSheetState bottomSheetState2 = bottomSheetState;
                                        final CoroutineScope coroutineScope2 = coroutineScope;
                                        SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.1

                                            /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes12.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1", m151441f = "BottomSheetScaffold.kt", m151442l = {445}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f12502l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ BottomSheetState f12503m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f12503m = bottomSheetState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f12503m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f12502l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        BottomSheetState bottomSheetState = this.f12503m;
                                                        this.f12502l = 1;
                                                        if (bottomSheetState.m9314b(this) == objF) {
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
                                                if (((Boolean) bottomSheetState2.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Expanded)).booleanValue()) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(bottomSheetState2, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    } else {
                                        final BottomSheetState bottomSheetState3 = bottomSheetState;
                                        final CoroutineScope coroutineScope3 = coroutineScope;
                                        SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.2

                                            /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes8.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1", m151441f = "BottomSheetScaffold.kt", m151442l = {452}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f12506l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ BottomSheetState f12507m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f12507m = bottomSheetState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f12507m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f12506l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        BottomSheetState bottomSheetState = this.f12507m;
                                                        this.f12506l = 1;
                                                        if (bottomSheetState.m9313a(this) == objF) {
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
                                                if (((Boolean) bottomSheetState3.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Collapsed)).booleanValue()) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(bottomSheetState3, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    }
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9295b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    int i17 = i5 >> 6;
                    SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM9051e3, false, (Function1) objMo14909L3, 1, null), shape, j3, j4, null, f3, ComposableLambdaKt.m16516e(2055704138, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$3
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9296b(Composer composer2, int i18) {
                            if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2055704138, i18, -1, "androidx.compose.material.BottomSheet.<anonymous> (BottomSheetScaffold.kt:462)");
                            }
                            Function3 function4 = function3;
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion2);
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
                            Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                            Function2 function2M19970b = companion3.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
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
                            m9296b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i5 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864 | (i17 & 896) | (i17 & 7168) | ((i5 << 6) & 458752), 16);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9297b(Composer composer2, int i18) {
                            BottomSheetScaffoldKt.m9281a(bottomSheetState, z2, shape, f3, j3, j4, f4, modifier2, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9297b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            if ((i4 & 8) != 0) {
                if ((i3 & 3072) == 0) {
                    if (composerMo14944y.mo14939t(f3)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                if ((i4 & 16) != 0) {
                    i5 |= 24576;
                } else if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14941v(j3)) {
                        i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i8 = Segment.SIZE;
                    }
                    i5 |= i8;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14941v(j4)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((i4 & 64) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14939t(f4)) {
                        i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i10 = 524288;
                    }
                    i5 |= i10;
                }
                i11 = i4 & 128;
                if (i11 != 0) {
                    i5 |= 12582912;
                    modifier2 = modifier;
                } else {
                    modifier2 = modifier;
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14935p(modifier2)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i5 |= i12;
                    }
                }
                if ((i4 & 256) != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i5 |= i13;
                }
                if ((38347923 & i5) == 38347922) {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-412323066, i5, -1, "androidx.compose.material.BottomSheet (BottomSheetScaffold.kt:408)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller4 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller4);
                        objMo14909L = compositionScopedCoroutineScopeCanceller4;
                    }
                    coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    fMo4383D1 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f4);
                    AnchoredDraggableState anchoredDraggableState4 = bottomSheetState.getAnchoredDraggableState();
                    Orientation orientation4 = Orientation.Vertical;
                    boolean zMo14939t4 = composerMo14944y.mo14939t(fMo4383D1);
                    i14 = i5 & 14;
                    if (i14 == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = zMo14939t4 | z3;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z4) {
                        objMo14909L2 = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<BottomSheetValue>, ? extends BottomSheetValue>>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1

                            /* JADX INFO: loaded from: classes.dex */
                            @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                            public /* synthetic */ class WhenMappings {

                                /* JADX INFO: renamed from: a */
                                public static final /* synthetic */ int[] f12494a;

                                static {
                                    int[] iArr = new int[BottomSheetValue.values().length];
                                    try {
                                        iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                                    } catch (NoSuchFieldError unused) {
                                    }
                                    try {
                                        iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                                    } catch (NoSuchFieldError unused2) {
                                    }
                                    f12494a = iArr;
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final Pair m9293b(long j5, long j6) {
                                BottomSheetValue bottomSheetValue;
                                final int iM23517k = Constraints.m23517k(j6);
                                final float fM23636f = IntSize.m23636f(j5);
                                final float f5 = fMo4383D1;
                                DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomSheetValue>, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1$newAnchors$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9294b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                        draggableAnchorsConfig.m9545a(BottomSheetValue.Collapsed, iM23517k - f5);
                                        float f6 = fM23636f;
                                        if (f6 <= 0.0f || f6 == f5) {
                                            return;
                                        }
                                        draggableAnchorsConfig.m9545a(BottomSheetValue.Expanded, iM23517k - f6);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m9294b((DraggableAnchorsConfig) obj);
                                        return Unit.f175455a;
                                    }
                                });
                                int i18 = WhenMappings.f12494a[((BottomSheetValue) bottomSheetState.getAnchoredDraggableState().m9094x()).ordinal()];
                                if (i18 == 1) {
                                    bottomSheetValue = BottomSheetValue.Collapsed;
                                } else {
                                    if (i18 != 2) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    bottomSheetValue = BottomSheetValue.Expanded;
                                    if (!draggableAnchorsM9047a.mo9541c(bottomSheetValue)) {
                                        bottomSheetValue = BottomSheetValue.Collapsed;
                                    }
                                }
                                return TuplesKt.m150704a(draggableAnchorsM9047a, bottomSheetValue);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m9293b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<BottomSheetValue>, ? extends BottomSheetValue>>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1

                            /* JADX INFO: loaded from: classes.dex */
                            @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                            public /* synthetic */ class WhenMappings {

                                /* JADX INFO: renamed from: a */
                                public static final /* synthetic */ int[] f12494a;

                                static {
                                    int[] iArr = new int[BottomSheetValue.values().length];
                                    try {
                                        iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                                    } catch (NoSuchFieldError unused) {
                                    }
                                    try {
                                        iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                                    } catch (NoSuchFieldError unused2) {
                                    }
                                    f12494a = iArr;
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final Pair m9293b(long j5, long j6) {
                                BottomSheetValue bottomSheetValue;
                                final int iM23517k = Constraints.m23517k(j6);
                                final float fM23636f = IntSize.m23636f(j5);
                                final float f5 = fMo4383D1;
                                DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomSheetValue>, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1$newAnchors$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9294b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                        draggableAnchorsConfig.m9545a(BottomSheetValue.Collapsed, iM23517k - f5);
                                        float f6 = fM23636f;
                                        if (f6 <= 0.0f || f6 == f5) {
                                            return;
                                        }
                                        draggableAnchorsConfig.m9545a(BottomSheetValue.Expanded, iM23517k - f6);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m9294b((DraggableAnchorsConfig) obj);
                                        return Unit.f175455a;
                                    }
                                });
                                int i18 = WhenMappings.f12494a[((BottomSheetValue) bottomSheetState.getAnchoredDraggableState().m9094x()).ordinal()];
                                if (i18 == 1) {
                                    bottomSheetValue = BottomSheetValue.Collapsed;
                                } else {
                                    if (i18 != 2) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    bottomSheetValue = BottomSheetValue.Expanded;
                                    if (!draggableAnchorsM9047a.mo9541c(bottomSheetValue)) {
                                        bottomSheetValue = BottomSheetValue.Collapsed;
                                    }
                                }
                                return TuplesKt.m150704a(draggableAnchorsM9047a, bottomSheetValue);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m9293b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    Modifier modifierM9051e4 = AnchoredDraggableKt.m9051e(AnchoredDraggableKt.m9054h(modifier2, anchoredDraggableState4, orientation4, (Function2) objMo14909L2), bottomSheetState.getAnchoredDraggableState(), orientation4, z2, false, null, false, 56, null);
                    if (i14 == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    zMo14911N = z5 | composerMo14944y.mo14911N(coroutineScope);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14911N) {
                        objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9295b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                if (bottomSheetState.getAnchoredDraggableState().m9086o().getSize() > 1) {
                                    if (bottomSheetState.m9317e()) {
                                        final BottomSheetState bottomSheetState2 = bottomSheetState;
                                        final CoroutineScope coroutineScope2 = coroutineScope;
                                        SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.1

                                            /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes12.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1", m151441f = "BottomSheetScaffold.kt", m151442l = {445}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f12502l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ BottomSheetState f12503m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f12503m = bottomSheetState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f12503m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f12502l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        BottomSheetState bottomSheetState = this.f12503m;
                                                        this.f12502l = 1;
                                                        if (bottomSheetState.m9314b(this) == objF) {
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
                                                if (((Boolean) bottomSheetState2.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Expanded)).booleanValue()) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(bottomSheetState2, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    } else {
                                        final BottomSheetState bottomSheetState3 = bottomSheetState;
                                        final CoroutineScope coroutineScope3 = coroutineScope;
                                        SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.2

                                            /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes8.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1", m151441f = "BottomSheetScaffold.kt", m151442l = {452}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f12506l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ BottomSheetState f12507m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f12507m = bottomSheetState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f12507m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f12506l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        BottomSheetState bottomSheetState = this.f12507m;
                                                        this.f12506l = 1;
                                                        if (bottomSheetState.m9313a(this) == objF) {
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
                                                if (((Boolean) bottomSheetState3.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Collapsed)).booleanValue()) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(bottomSheetState3, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    }
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9295b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9295b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                if (bottomSheetState.getAnchoredDraggableState().m9086o().getSize() > 1) {
                                    if (bottomSheetState.m9317e()) {
                                        final BottomSheetState bottomSheetState2 = bottomSheetState;
                                        final CoroutineScope coroutineScope2 = coroutineScope;
                                        SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.1

                                            /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes12.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1", m151441f = "BottomSheetScaffold.kt", m151442l = {445}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f12502l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ BottomSheetState f12503m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f12503m = bottomSheetState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f12503m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f12502l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        BottomSheetState bottomSheetState = this.f12503m;
                                                        this.f12502l = 1;
                                                        if (bottomSheetState.m9314b(this) == objF) {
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
                                                if (((Boolean) bottomSheetState2.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Expanded)).booleanValue()) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(bottomSheetState2, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    } else {
                                        final BottomSheetState bottomSheetState3 = bottomSheetState;
                                        final CoroutineScope coroutineScope3 = coroutineScope;
                                        SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.2

                                            /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes8.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1", m151441f = "BottomSheetScaffold.kt", m151442l = {452}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f12506l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ BottomSheetState f12507m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f12507m = bottomSheetState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f12507m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f12506l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        BottomSheetState bottomSheetState = this.f12507m;
                                                        this.f12506l = 1;
                                                        if (bottomSheetState.m9313a(this) == objF) {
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
                                                if (((Boolean) bottomSheetState3.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Collapsed)).booleanValue()) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(bottomSheetState3, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    }
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9295b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    int i18 = i5 >> 6;
                    SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM9051e4, false, (Function1) objMo14909L3, 1, null), shape, j3, j4, null, f3, ComposableLambdaKt.m16516e(2055704138, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$3
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9296b(Composer composer2, int i19) {
                            if ((i19 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2055704138, i19, -1, "androidx.compose.material.BottomSheet.<anonymous> (BottomSheetScaffold.kt:462)");
                            }
                            Function3 function4 = function3;
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion2);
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
                            Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                            Function2 function2M19970b = companion3.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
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
                            m9296b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i5 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864 | (i18 & 896) | (i18 & 7168) | ((i5 << 6) & 458752), 16);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                } else {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-412323066, i5, -1, "androidx.compose.material.BottomSheet (BottomSheetScaffold.kt:408)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller5 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller5);
                        objMo14909L = compositionScopedCoroutineScopeCanceller5;
                    }
                    coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    fMo4383D1 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f4);
                    AnchoredDraggableState anchoredDraggableState5 = bottomSheetState.getAnchoredDraggableState();
                    Orientation orientation5 = Orientation.Vertical;
                    boolean zMo14939t5 = composerMo14944y.mo14939t(fMo4383D1);
                    i14 = i5 & 14;
                    if (i14 == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = zMo14939t5 | z3;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z4) {
                        objMo14909L2 = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<BottomSheetValue>, ? extends BottomSheetValue>>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1

                            /* JADX INFO: loaded from: classes.dex */
                            @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                            public /* synthetic */ class WhenMappings {

                                /* JADX INFO: renamed from: a */
                                public static final /* synthetic */ int[] f12494a;

                                static {
                                    int[] iArr = new int[BottomSheetValue.values().length];
                                    try {
                                        iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                                    } catch (NoSuchFieldError unused) {
                                    }
                                    try {
                                        iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                                    } catch (NoSuchFieldError unused2) {
                                    }
                                    f12494a = iArr;
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final Pair m9293b(long j5, long j6) {
                                BottomSheetValue bottomSheetValue;
                                final int iM23517k = Constraints.m23517k(j6);
                                final float fM23636f = IntSize.m23636f(j5);
                                final float f5 = fMo4383D1;
                                DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomSheetValue>, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1$newAnchors$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9294b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                        draggableAnchorsConfig.m9545a(BottomSheetValue.Collapsed, iM23517k - f5);
                                        float f6 = fM23636f;
                                        if (f6 <= 0.0f || f6 == f5) {
                                            return;
                                        }
                                        draggableAnchorsConfig.m9545a(BottomSheetValue.Expanded, iM23517k - f6);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m9294b((DraggableAnchorsConfig) obj);
                                        return Unit.f175455a;
                                    }
                                });
                                int i19 = WhenMappings.f12494a[((BottomSheetValue) bottomSheetState.getAnchoredDraggableState().m9094x()).ordinal()];
                                if (i19 == 1) {
                                    bottomSheetValue = BottomSheetValue.Collapsed;
                                } else {
                                    if (i19 != 2) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    bottomSheetValue = BottomSheetValue.Expanded;
                                    if (!draggableAnchorsM9047a.mo9541c(bottomSheetValue)) {
                                        bottomSheetValue = BottomSheetValue.Collapsed;
                                    }
                                }
                                return TuplesKt.m150704a(draggableAnchorsM9047a, bottomSheetValue);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m9293b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<BottomSheetValue>, ? extends BottomSheetValue>>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1

                            /* JADX INFO: loaded from: classes.dex */
                            @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                            public /* synthetic */ class WhenMappings {

                                /* JADX INFO: renamed from: a */
                                public static final /* synthetic */ int[] f12494a;

                                static {
                                    int[] iArr = new int[BottomSheetValue.values().length];
                                    try {
                                        iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                                    } catch (NoSuchFieldError unused) {
                                    }
                                    try {
                                        iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                                    } catch (NoSuchFieldError unused2) {
                                    }
                                    f12494a = iArr;
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final Pair m9293b(long j5, long j6) {
                                BottomSheetValue bottomSheetValue;
                                final int iM23517k = Constraints.m23517k(j6);
                                final float fM23636f = IntSize.m23636f(j5);
                                final float f5 = fMo4383D1;
                                DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomSheetValue>, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1$newAnchors$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9294b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                        draggableAnchorsConfig.m9545a(BottomSheetValue.Collapsed, iM23517k - f5);
                                        float f6 = fM23636f;
                                        if (f6 <= 0.0f || f6 == f5) {
                                            return;
                                        }
                                        draggableAnchorsConfig.m9545a(BottomSheetValue.Expanded, iM23517k - f6);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m9294b((DraggableAnchorsConfig) obj);
                                        return Unit.f175455a;
                                    }
                                });
                                int i19 = WhenMappings.f12494a[((BottomSheetValue) bottomSheetState.getAnchoredDraggableState().m9094x()).ordinal()];
                                if (i19 == 1) {
                                    bottomSheetValue = BottomSheetValue.Collapsed;
                                } else {
                                    if (i19 != 2) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    bottomSheetValue = BottomSheetValue.Expanded;
                                    if (!draggableAnchorsM9047a.mo9541c(bottomSheetValue)) {
                                        bottomSheetValue = BottomSheetValue.Collapsed;
                                    }
                                }
                                return TuplesKt.m150704a(draggableAnchorsM9047a, bottomSheetValue);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m9293b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    Modifier modifierM9051e5 = AnchoredDraggableKt.m9051e(AnchoredDraggableKt.m9054h(modifier2, anchoredDraggableState5, orientation5, (Function2) objMo14909L2), bottomSheetState.getAnchoredDraggableState(), orientation5, z2, false, null, false, 56, null);
                    if (i14 == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    zMo14911N = z5 | composerMo14944y.mo14911N(coroutineScope);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14911N) {
                        objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9295b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                if (bottomSheetState.getAnchoredDraggableState().m9086o().getSize() > 1) {
                                    if (bottomSheetState.m9317e()) {
                                        final BottomSheetState bottomSheetState2 = bottomSheetState;
                                        final CoroutineScope coroutineScope2 = coroutineScope;
                                        SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.1

                                            /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes12.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1", m151441f = "BottomSheetScaffold.kt", m151442l = {445}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f12502l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ BottomSheetState f12503m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f12503m = bottomSheetState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f12503m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f12502l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        BottomSheetState bottomSheetState = this.f12503m;
                                                        this.f12502l = 1;
                                                        if (bottomSheetState.m9314b(this) == objF) {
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
                                                if (((Boolean) bottomSheetState2.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Expanded)).booleanValue()) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(bottomSheetState2, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    } else {
                                        final BottomSheetState bottomSheetState3 = bottomSheetState;
                                        final CoroutineScope coroutineScope3 = coroutineScope;
                                        SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.2

                                            /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes8.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1", m151441f = "BottomSheetScaffold.kt", m151442l = {452}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f12506l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ BottomSheetState f12507m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f12507m = bottomSheetState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f12507m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f12506l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        BottomSheetState bottomSheetState = this.f12507m;
                                                        this.f12506l = 1;
                                                        if (bottomSheetState.m9313a(this) == objF) {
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
                                                if (((Boolean) bottomSheetState3.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Collapsed)).booleanValue()) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(bottomSheetState3, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    }
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9295b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9295b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                if (bottomSheetState.getAnchoredDraggableState().m9086o().getSize() > 1) {
                                    if (bottomSheetState.m9317e()) {
                                        final BottomSheetState bottomSheetState2 = bottomSheetState;
                                        final CoroutineScope coroutineScope2 = coroutineScope;
                                        SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.1

                                            /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes12.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1", m151441f = "BottomSheetScaffold.kt", m151442l = {445}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f12502l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ BottomSheetState f12503m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f12503m = bottomSheetState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f12503m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f12502l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        BottomSheetState bottomSheetState = this.f12503m;
                                                        this.f12502l = 1;
                                                        if (bottomSheetState.m9314b(this) == objF) {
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
                                                if (((Boolean) bottomSheetState2.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Expanded)).booleanValue()) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(bottomSheetState2, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    } else {
                                        final BottomSheetState bottomSheetState3 = bottomSheetState;
                                        final CoroutineScope coroutineScope3 = coroutineScope;
                                        SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.2

                                            /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes8.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1", m151441f = "BottomSheetScaffold.kt", m151442l = {452}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f12506l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ BottomSheetState f12507m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f12507m = bottomSheetState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f12507m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f12506l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        BottomSheetState bottomSheetState = this.f12507m;
                                                        this.f12506l = 1;
                                                        if (bottomSheetState.m9313a(this) == objF) {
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
                                                if (((Boolean) bottomSheetState3.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Collapsed)).booleanValue()) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(bottomSheetState3, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    }
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9295b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    int i19 = i5 >> 6;
                    SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM9051e5, false, (Function1) objMo14909L3, 1, null), shape, j3, j4, null, f3, ComposableLambdaKt.m16516e(2055704138, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$3
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9296b(Composer composer2, int i110) {
                            if ((i110 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2055704138, i110, -1, "androidx.compose.material.BottomSheet.<anonymous> (BottomSheetScaffold.kt:462)");
                            }
                            Function3 function4 = function3;
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion2);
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
                            Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                            Function2 function2M19970b = companion3.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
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
                            m9296b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i5 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864 | (i19 & 896) | (i19 & 7168) | ((i5 << 6) & 458752), 16);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9297b(Composer composer2, int i110) {
                            BottomSheetScaffoldKt.m9281a(bottomSheetState, z2, shape, f3, j3, j4, f4, modifier2, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9297b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            if ((i4 & 16) != 0) {
                i5 |= 24576;
            } else if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14941v(j3)) {
                    i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i8 = Segment.SIZE;
                }
                i5 |= i8;
            }
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14941v(j4)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i5 |= i9;
            }
            if ((i4 & 64) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14939t(f4)) {
                    i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i10 = 524288;
                }
                i5 |= i10;
            }
            i11 = i4 & 128;
            if (i11 != 0) {
                i5 |= 12582912;
                modifier2 = modifier;
            } else {
                modifier2 = modifier;
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(modifier2)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i5 |= i12;
                }
            }
            if ((i4 & 256) != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i5 |= i13;
            }
            if ((38347923 & i5) == 38347922) {
                if (i11 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-412323066, i5, -1, "androidx.compose.material.BottomSheet (BottomSheetScaffold.kt:408)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller6 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller6);
                    objMo14909L = compositionScopedCoroutineScopeCanceller6;
                }
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                fMo4383D1 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f4);
                AnchoredDraggableState anchoredDraggableState6 = bottomSheetState.getAnchoredDraggableState();
                Orientation orientation6 = Orientation.Vertical;
                boolean zMo14939t6 = composerMo14944y.mo14939t(fMo4383D1);
                i14 = i5 & 14;
                if (i14 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zMo14939t6 | z3;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z4) {
                    objMo14909L2 = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<BottomSheetValue>, ? extends BottomSheetValue>>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1

                        /* JADX INFO: loaded from: classes.dex */
                        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                        public /* synthetic */ class WhenMappings {

                            /* JADX INFO: renamed from: a */
                            public static final /* synthetic */ int[] f12494a;

                            static {
                                int[] iArr = new int[BottomSheetValue.values().length];
                                try {
                                    iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                                } catch (NoSuchFieldError unused) {
                                }
                                try {
                                    iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                                } catch (NoSuchFieldError unused2) {
                                }
                                f12494a = iArr;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final Pair m9293b(long j5, long j6) {
                            BottomSheetValue bottomSheetValue;
                            final int iM23517k = Constraints.m23517k(j6);
                            final float fM23636f = IntSize.m23636f(j5);
                            final float f5 = fMo4383D1;
                            DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomSheetValue>, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1$newAnchors$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9294b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                    draggableAnchorsConfig.m9545a(BottomSheetValue.Collapsed, iM23517k - f5);
                                    float f6 = fM23636f;
                                    if (f6 <= 0.0f || f6 == f5) {
                                        return;
                                    }
                                    draggableAnchorsConfig.m9545a(BottomSheetValue.Expanded, iM23517k - f6);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m9294b((DraggableAnchorsConfig) obj);
                                    return Unit.f175455a;
                                }
                            });
                            int i110 = WhenMappings.f12494a[((BottomSheetValue) bottomSheetState.getAnchoredDraggableState().m9094x()).ordinal()];
                            if (i110 == 1) {
                                bottomSheetValue = BottomSheetValue.Collapsed;
                            } else {
                                if (i110 != 2) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                bottomSheetValue = BottomSheetValue.Expanded;
                                if (!draggableAnchorsM9047a.mo9541c(bottomSheetValue)) {
                                    bottomSheetValue = BottomSheetValue.Collapsed;
                                }
                            }
                            return TuplesKt.m150704a(draggableAnchorsM9047a, bottomSheetValue);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m9293b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<BottomSheetValue>, ? extends BottomSheetValue>>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1

                        /* JADX INFO: loaded from: classes.dex */
                        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                        public /* synthetic */ class WhenMappings {

                            /* JADX INFO: renamed from: a */
                            public static final /* synthetic */ int[] f12494a;

                            static {
                                int[] iArr = new int[BottomSheetValue.values().length];
                                try {
                                    iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                                } catch (NoSuchFieldError unused) {
                                }
                                try {
                                    iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                                } catch (NoSuchFieldError unused2) {
                                }
                                f12494a = iArr;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final Pair m9293b(long j5, long j6) {
                            BottomSheetValue bottomSheetValue;
                            final int iM23517k = Constraints.m23517k(j6);
                            final float fM23636f = IntSize.m23636f(j5);
                            final float f5 = fMo4383D1;
                            DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomSheetValue>, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1$newAnchors$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9294b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                    draggableAnchorsConfig.m9545a(BottomSheetValue.Collapsed, iM23517k - f5);
                                    float f6 = fM23636f;
                                    if (f6 <= 0.0f || f6 == f5) {
                                        return;
                                    }
                                    draggableAnchorsConfig.m9545a(BottomSheetValue.Expanded, iM23517k - f6);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m9294b((DraggableAnchorsConfig) obj);
                                    return Unit.f175455a;
                                }
                            });
                            int i110 = WhenMappings.f12494a[((BottomSheetValue) bottomSheetState.getAnchoredDraggableState().m9094x()).ordinal()];
                            if (i110 == 1) {
                                bottomSheetValue = BottomSheetValue.Collapsed;
                            } else {
                                if (i110 != 2) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                bottomSheetValue = BottomSheetValue.Expanded;
                                if (!draggableAnchorsM9047a.mo9541c(bottomSheetValue)) {
                                    bottomSheetValue = BottomSheetValue.Collapsed;
                                }
                            }
                            return TuplesKt.m150704a(draggableAnchorsM9047a, bottomSheetValue);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m9293b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                Modifier modifierM9051e6 = AnchoredDraggableKt.m9051e(AnchoredDraggableKt.m9054h(modifier2, anchoredDraggableState6, orientation6, (Function2) objMo14909L2), bottomSheetState.getAnchoredDraggableState(), orientation6, z2, false, null, false, 56, null);
                if (i14 == 4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zMo14911N = z5 | composerMo14944y.mo14911N(coroutineScope);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14911N) {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9295b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            if (bottomSheetState.getAnchoredDraggableState().m9086o().getSize() > 1) {
                                if (bottomSheetState.m9317e()) {
                                    final BottomSheetState bottomSheetState2 = bottomSheetState;
                                    final CoroutineScope coroutineScope2 = coroutineScope;
                                    SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.1

                                        /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes12.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1", m151441f = "BottomSheetScaffold.kt", m151442l = {445}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f12502l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ BottomSheetState f12503m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f12503m = bottomSheetState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f12503m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f12502l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    BottomSheetState bottomSheetState = this.f12503m;
                                                    this.f12502l = 1;
                                                    if (bottomSheetState.m9314b(this) == objF) {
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
                                            if (((Boolean) bottomSheetState2.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Expanded)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(bottomSheetState2, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                } else {
                                    final BottomSheetState bottomSheetState3 = bottomSheetState;
                                    final CoroutineScope coroutineScope3 = coroutineScope;
                                    SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.2

                                        /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes8.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1", m151441f = "BottomSheetScaffold.kt", m151442l = {452}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f12506l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ BottomSheetState f12507m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f12507m = bottomSheetState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f12507m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f12506l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    BottomSheetState bottomSheetState = this.f12507m;
                                                    this.f12506l = 1;
                                                    if (bottomSheetState.m9313a(this) == objF) {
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
                                            if (((Boolean) bottomSheetState3.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Collapsed)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(bottomSheetState3, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                }
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9295b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9295b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            if (bottomSheetState.getAnchoredDraggableState().m9086o().getSize() > 1) {
                                if (bottomSheetState.m9317e()) {
                                    final BottomSheetState bottomSheetState2 = bottomSheetState;
                                    final CoroutineScope coroutineScope2 = coroutineScope;
                                    SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.1

                                        /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes12.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1", m151441f = "BottomSheetScaffold.kt", m151442l = {445}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f12502l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ BottomSheetState f12503m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f12503m = bottomSheetState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f12503m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f12502l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    BottomSheetState bottomSheetState = this.f12503m;
                                                    this.f12502l = 1;
                                                    if (bottomSheetState.m9314b(this) == objF) {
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
                                            if (((Boolean) bottomSheetState2.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Expanded)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(bottomSheetState2, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                } else {
                                    final BottomSheetState bottomSheetState3 = bottomSheetState;
                                    final CoroutineScope coroutineScope3 = coroutineScope;
                                    SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.2

                                        /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes8.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1", m151441f = "BottomSheetScaffold.kt", m151442l = {452}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f12506l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ BottomSheetState f12507m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f12507m = bottomSheetState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f12507m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f12506l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    BottomSheetState bottomSheetState = this.f12507m;
                                                    this.f12506l = 1;
                                                    if (bottomSheetState.m9313a(this) == objF) {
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
                                            if (((Boolean) bottomSheetState3.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Collapsed)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(bottomSheetState3, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                }
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9295b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                int i110 = i5 >> 6;
                SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM9051e6, false, (Function1) objMo14909L3, 1, null), shape, j3, j4, null, f3, ComposableLambdaKt.m16516e(2055704138, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$3
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9296b(Composer composer2, int i111) {
                        if ((i111 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2055704138, i111, -1, "androidx.compose.material.BottomSheet.<anonymous> (BottomSheetScaffold.kt:462)");
                        }
                        Function3 function4 = function3;
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion2);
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
                        Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                        Function2 function2M19970b = companion3.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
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
                        m9296b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i5 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864 | (i110 & 896) | (i110 & 7168) | ((i5 << 6) & 458752), 16);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                if (i11 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-412323066, i5, -1, "androidx.compose.material.BottomSheet (BottomSheetScaffold.kt:408)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller7 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller7);
                    objMo14909L = compositionScopedCoroutineScopeCanceller7;
                }
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                fMo4383D1 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f4);
                AnchoredDraggableState anchoredDraggableState7 = bottomSheetState.getAnchoredDraggableState();
                Orientation orientation7 = Orientation.Vertical;
                boolean zMo14939t7 = composerMo14944y.mo14939t(fMo4383D1);
                i14 = i5 & 14;
                if (i14 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zMo14939t7 | z3;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z4) {
                    objMo14909L2 = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<BottomSheetValue>, ? extends BottomSheetValue>>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1

                        /* JADX INFO: loaded from: classes.dex */
                        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                        public /* synthetic */ class WhenMappings {

                            /* JADX INFO: renamed from: a */
                            public static final /* synthetic */ int[] f12494a;

                            static {
                                int[] iArr = new int[BottomSheetValue.values().length];
                                try {
                                    iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                                } catch (NoSuchFieldError unused) {
                                }
                                try {
                                    iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                                } catch (NoSuchFieldError unused2) {
                                }
                                f12494a = iArr;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final Pair m9293b(long j5, long j6) {
                            BottomSheetValue bottomSheetValue;
                            final int iM23517k = Constraints.m23517k(j6);
                            final float fM23636f = IntSize.m23636f(j5);
                            final float f5 = fMo4383D1;
                            DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomSheetValue>, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1$newAnchors$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9294b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                    draggableAnchorsConfig.m9545a(BottomSheetValue.Collapsed, iM23517k - f5);
                                    float f6 = fM23636f;
                                    if (f6 <= 0.0f || f6 == f5) {
                                        return;
                                    }
                                    draggableAnchorsConfig.m9545a(BottomSheetValue.Expanded, iM23517k - f6);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m9294b((DraggableAnchorsConfig) obj);
                                    return Unit.f175455a;
                                }
                            });
                            int i111 = WhenMappings.f12494a[((BottomSheetValue) bottomSheetState.getAnchoredDraggableState().m9094x()).ordinal()];
                            if (i111 == 1) {
                                bottomSheetValue = BottomSheetValue.Collapsed;
                            } else {
                                if (i111 != 2) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                bottomSheetValue = BottomSheetValue.Expanded;
                                if (!draggableAnchorsM9047a.mo9541c(bottomSheetValue)) {
                                    bottomSheetValue = BottomSheetValue.Collapsed;
                                }
                            }
                            return TuplesKt.m150704a(draggableAnchorsM9047a, bottomSheetValue);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m9293b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<BottomSheetValue>, ? extends BottomSheetValue>>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1

                        /* JADX INFO: loaded from: classes.dex */
                        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                        public /* synthetic */ class WhenMappings {

                            /* JADX INFO: renamed from: a */
                            public static final /* synthetic */ int[] f12494a;

                            static {
                                int[] iArr = new int[BottomSheetValue.values().length];
                                try {
                                    iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                                } catch (NoSuchFieldError unused) {
                                }
                                try {
                                    iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                                } catch (NoSuchFieldError unused2) {
                                }
                                f12494a = iArr;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final Pair m9293b(long j5, long j6) {
                            BottomSheetValue bottomSheetValue;
                            final int iM23517k = Constraints.m23517k(j6);
                            final float fM23636f = IntSize.m23636f(j5);
                            final float f5 = fMo4383D1;
                            DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomSheetValue>, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1$newAnchors$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9294b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                    draggableAnchorsConfig.m9545a(BottomSheetValue.Collapsed, iM23517k - f5);
                                    float f6 = fM23636f;
                                    if (f6 <= 0.0f || f6 == f5) {
                                        return;
                                    }
                                    draggableAnchorsConfig.m9545a(BottomSheetValue.Expanded, iM23517k - f6);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m9294b((DraggableAnchorsConfig) obj);
                                    return Unit.f175455a;
                                }
                            });
                            int i111 = WhenMappings.f12494a[((BottomSheetValue) bottomSheetState.getAnchoredDraggableState().m9094x()).ordinal()];
                            if (i111 == 1) {
                                bottomSheetValue = BottomSheetValue.Collapsed;
                            } else {
                                if (i111 != 2) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                bottomSheetValue = BottomSheetValue.Expanded;
                                if (!draggableAnchorsM9047a.mo9541c(bottomSheetValue)) {
                                    bottomSheetValue = BottomSheetValue.Collapsed;
                                }
                            }
                            return TuplesKt.m150704a(draggableAnchorsM9047a, bottomSheetValue);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m9293b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                Modifier modifierM9051e7 = AnchoredDraggableKt.m9051e(AnchoredDraggableKt.m9054h(modifier2, anchoredDraggableState7, orientation7, (Function2) objMo14909L2), bottomSheetState.getAnchoredDraggableState(), orientation7, z2, false, null, false, 56, null);
                if (i14 == 4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zMo14911N = z5 | composerMo14944y.mo14911N(coroutineScope);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14911N) {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9295b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            if (bottomSheetState.getAnchoredDraggableState().m9086o().getSize() > 1) {
                                if (bottomSheetState.m9317e()) {
                                    final BottomSheetState bottomSheetState2 = bottomSheetState;
                                    final CoroutineScope coroutineScope2 = coroutineScope;
                                    SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.1

                                        /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes12.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1", m151441f = "BottomSheetScaffold.kt", m151442l = {445}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f12502l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ BottomSheetState f12503m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f12503m = bottomSheetState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f12503m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f12502l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    BottomSheetState bottomSheetState = this.f12503m;
                                                    this.f12502l = 1;
                                                    if (bottomSheetState.m9314b(this) == objF) {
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
                                            if (((Boolean) bottomSheetState2.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Expanded)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(bottomSheetState2, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                } else {
                                    final BottomSheetState bottomSheetState3 = bottomSheetState;
                                    final CoroutineScope coroutineScope3 = coroutineScope;
                                    SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.2

                                        /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes8.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1", m151441f = "BottomSheetScaffold.kt", m151442l = {452}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f12506l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ BottomSheetState f12507m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f12507m = bottomSheetState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f12507m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f12506l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    BottomSheetState bottomSheetState = this.f12507m;
                                                    this.f12506l = 1;
                                                    if (bottomSheetState.m9313a(this) == objF) {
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
                                            if (((Boolean) bottomSheetState3.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Collapsed)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(bottomSheetState3, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                }
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9295b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9295b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            if (bottomSheetState.getAnchoredDraggableState().m9086o().getSize() > 1) {
                                if (bottomSheetState.m9317e()) {
                                    final BottomSheetState bottomSheetState2 = bottomSheetState;
                                    final CoroutineScope coroutineScope2 = coroutineScope;
                                    SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.1

                                        /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes12.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1", m151441f = "BottomSheetScaffold.kt", m151442l = {445}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f12502l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ BottomSheetState f12503m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f12503m = bottomSheetState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f12503m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f12502l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    BottomSheetState bottomSheetState = this.f12503m;
                                                    this.f12502l = 1;
                                                    if (bottomSheetState.m9314b(this) == objF) {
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
                                            if (((Boolean) bottomSheetState2.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Expanded)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(bottomSheetState2, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                } else {
                                    final BottomSheetState bottomSheetState3 = bottomSheetState;
                                    final CoroutineScope coroutineScope3 = coroutineScope;
                                    SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.2

                                        /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes8.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1", m151441f = "BottomSheetScaffold.kt", m151442l = {452}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f12506l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ BottomSheetState f12507m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f12507m = bottomSheetState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f12507m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f12506l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    BottomSheetState bottomSheetState = this.f12507m;
                                                    this.f12506l = 1;
                                                    if (bottomSheetState.m9313a(this) == objF) {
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
                                            if (((Boolean) bottomSheetState3.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Collapsed)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(bottomSheetState3, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                }
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9295b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                int i111 = i5 >> 6;
                SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM9051e7, false, (Function1) objMo14909L3, 1, null), shape, j3, j4, null, f3, ComposableLambdaKt.m16516e(2055704138, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$3
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9296b(Composer composer2, int i112) {
                        if ((i112 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2055704138, i112, -1, "androidx.compose.material.BottomSheet.<anonymous> (BottomSheetScaffold.kt:462)");
                        }
                        Function3 function4 = function3;
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion2);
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
                        Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                        Function2 function2M19970b = companion3.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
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
                        m9296b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i5 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864 | (i111 & 896) | (i111 & 7168) | ((i5 << 6) & 458752), 16);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9297b(Composer composer2, int i112) {
                        BottomSheetScaffoldKt.m9281a(bottomSheetState, z2, shape, f3, j3, j4, f4, modifier2, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9297b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        if ((i4 & 4) != 0) {
            if ((i3 & 384) == 0) {
                if (composerMo14944y.mo14935p(shape)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i5 |= i6;
            }
            if ((i4 & 8) != 0) {
                if ((i3 & 3072) == 0) {
                    if (composerMo14944y.mo14939t(f3)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                if ((i4 & 16) != 0) {
                    i5 |= 24576;
                } else if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14941v(j3)) {
                        i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i8 = Segment.SIZE;
                    }
                    i5 |= i8;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14941v(j4)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((i4 & 64) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14939t(f4)) {
                        i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i10 = 524288;
                    }
                    i5 |= i10;
                }
                i11 = i4 & 128;
                if (i11 != 0) {
                    i5 |= 12582912;
                    modifier2 = modifier;
                } else {
                    modifier2 = modifier;
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14935p(modifier2)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i5 |= i12;
                    }
                }
                if ((i4 & 256) != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i5 |= i13;
                }
                if ((38347923 & i5) == 38347922) {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-412323066, i5, -1, "androidx.compose.material.BottomSheet (BottomSheetScaffold.kt:408)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller8 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller8);
                        objMo14909L = compositionScopedCoroutineScopeCanceller8;
                    }
                    coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    fMo4383D1 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f4);
                    AnchoredDraggableState anchoredDraggableState8 = bottomSheetState.getAnchoredDraggableState();
                    Orientation orientation8 = Orientation.Vertical;
                    boolean zMo14939t8 = composerMo14944y.mo14939t(fMo4383D1);
                    i14 = i5 & 14;
                    if (i14 == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = zMo14939t8 | z3;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z4) {
                        objMo14909L2 = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<BottomSheetValue>, ? extends BottomSheetValue>>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1

                            /* JADX INFO: loaded from: classes.dex */
                            @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                            public /* synthetic */ class WhenMappings {

                                /* JADX INFO: renamed from: a */
                                public static final /* synthetic */ int[] f12494a;

                                static {
                                    int[] iArr = new int[BottomSheetValue.values().length];
                                    try {
                                        iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                                    } catch (NoSuchFieldError unused) {
                                    }
                                    try {
                                        iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                                    } catch (NoSuchFieldError unused2) {
                                    }
                                    f12494a = iArr;
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final Pair m9293b(long j5, long j6) {
                                BottomSheetValue bottomSheetValue;
                                final int iM23517k = Constraints.m23517k(j6);
                                final float fM23636f = IntSize.m23636f(j5);
                                final float f5 = fMo4383D1;
                                DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomSheetValue>, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1$newAnchors$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9294b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                        draggableAnchorsConfig.m9545a(BottomSheetValue.Collapsed, iM23517k - f5);
                                        float f6 = fM23636f;
                                        if (f6 <= 0.0f || f6 == f5) {
                                            return;
                                        }
                                        draggableAnchorsConfig.m9545a(BottomSheetValue.Expanded, iM23517k - f6);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m9294b((DraggableAnchorsConfig) obj);
                                        return Unit.f175455a;
                                    }
                                });
                                int i112 = WhenMappings.f12494a[((BottomSheetValue) bottomSheetState.getAnchoredDraggableState().m9094x()).ordinal()];
                                if (i112 == 1) {
                                    bottomSheetValue = BottomSheetValue.Collapsed;
                                } else {
                                    if (i112 != 2) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    bottomSheetValue = BottomSheetValue.Expanded;
                                    if (!draggableAnchorsM9047a.mo9541c(bottomSheetValue)) {
                                        bottomSheetValue = BottomSheetValue.Collapsed;
                                    }
                                }
                                return TuplesKt.m150704a(draggableAnchorsM9047a, bottomSheetValue);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m9293b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<BottomSheetValue>, ? extends BottomSheetValue>>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1

                            /* JADX INFO: loaded from: classes.dex */
                            @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                            public /* synthetic */ class WhenMappings {

                                /* JADX INFO: renamed from: a */
                                public static final /* synthetic */ int[] f12494a;

                                static {
                                    int[] iArr = new int[BottomSheetValue.values().length];
                                    try {
                                        iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                                    } catch (NoSuchFieldError unused) {
                                    }
                                    try {
                                        iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                                    } catch (NoSuchFieldError unused2) {
                                    }
                                    f12494a = iArr;
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final Pair m9293b(long j5, long j6) {
                                BottomSheetValue bottomSheetValue;
                                final int iM23517k = Constraints.m23517k(j6);
                                final float fM23636f = IntSize.m23636f(j5);
                                final float f5 = fMo4383D1;
                                DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomSheetValue>, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1$newAnchors$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9294b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                        draggableAnchorsConfig.m9545a(BottomSheetValue.Collapsed, iM23517k - f5);
                                        float f6 = fM23636f;
                                        if (f6 <= 0.0f || f6 == f5) {
                                            return;
                                        }
                                        draggableAnchorsConfig.m9545a(BottomSheetValue.Expanded, iM23517k - f6);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m9294b((DraggableAnchorsConfig) obj);
                                        return Unit.f175455a;
                                    }
                                });
                                int i112 = WhenMappings.f12494a[((BottomSheetValue) bottomSheetState.getAnchoredDraggableState().m9094x()).ordinal()];
                                if (i112 == 1) {
                                    bottomSheetValue = BottomSheetValue.Collapsed;
                                } else {
                                    if (i112 != 2) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    bottomSheetValue = BottomSheetValue.Expanded;
                                    if (!draggableAnchorsM9047a.mo9541c(bottomSheetValue)) {
                                        bottomSheetValue = BottomSheetValue.Collapsed;
                                    }
                                }
                                return TuplesKt.m150704a(draggableAnchorsM9047a, bottomSheetValue);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m9293b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    Modifier modifierM9051e8 = AnchoredDraggableKt.m9051e(AnchoredDraggableKt.m9054h(modifier2, anchoredDraggableState8, orientation8, (Function2) objMo14909L2), bottomSheetState.getAnchoredDraggableState(), orientation8, z2, false, null, false, 56, null);
                    if (i14 == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    zMo14911N = z5 | composerMo14944y.mo14911N(coroutineScope);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14911N) {
                        objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9295b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                if (bottomSheetState.getAnchoredDraggableState().m9086o().getSize() > 1) {
                                    if (bottomSheetState.m9317e()) {
                                        final BottomSheetState bottomSheetState2 = bottomSheetState;
                                        final CoroutineScope coroutineScope2 = coroutineScope;
                                        SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.1

                                            /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes12.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1", m151441f = "BottomSheetScaffold.kt", m151442l = {445}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f12502l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ BottomSheetState f12503m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f12503m = bottomSheetState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f12503m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f12502l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        BottomSheetState bottomSheetState = this.f12503m;
                                                        this.f12502l = 1;
                                                        if (bottomSheetState.m9314b(this) == objF) {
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
                                                if (((Boolean) bottomSheetState2.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Expanded)).booleanValue()) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(bottomSheetState2, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    } else {
                                        final BottomSheetState bottomSheetState3 = bottomSheetState;
                                        final CoroutineScope coroutineScope3 = coroutineScope;
                                        SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.2

                                            /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes8.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1", m151441f = "BottomSheetScaffold.kt", m151442l = {452}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f12506l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ BottomSheetState f12507m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f12507m = bottomSheetState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f12507m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f12506l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        BottomSheetState bottomSheetState = this.f12507m;
                                                        this.f12506l = 1;
                                                        if (bottomSheetState.m9313a(this) == objF) {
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
                                                if (((Boolean) bottomSheetState3.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Collapsed)).booleanValue()) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(bottomSheetState3, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    }
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9295b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9295b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                if (bottomSheetState.getAnchoredDraggableState().m9086o().getSize() > 1) {
                                    if (bottomSheetState.m9317e()) {
                                        final BottomSheetState bottomSheetState2 = bottomSheetState;
                                        final CoroutineScope coroutineScope2 = coroutineScope;
                                        SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.1

                                            /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes12.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1", m151441f = "BottomSheetScaffold.kt", m151442l = {445}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f12502l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ BottomSheetState f12503m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f12503m = bottomSheetState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f12503m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f12502l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        BottomSheetState bottomSheetState = this.f12503m;
                                                        this.f12502l = 1;
                                                        if (bottomSheetState.m9314b(this) == objF) {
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
                                                if (((Boolean) bottomSheetState2.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Expanded)).booleanValue()) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(bottomSheetState2, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    } else {
                                        final BottomSheetState bottomSheetState3 = bottomSheetState;
                                        final CoroutineScope coroutineScope3 = coroutineScope;
                                        SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.2

                                            /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes8.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1", m151441f = "BottomSheetScaffold.kt", m151442l = {452}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f12506l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ BottomSheetState f12507m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f12507m = bottomSheetState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f12507m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f12506l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        BottomSheetState bottomSheetState = this.f12507m;
                                                        this.f12506l = 1;
                                                        if (bottomSheetState.m9313a(this) == objF) {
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
                                                if (((Boolean) bottomSheetState3.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Collapsed)).booleanValue()) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(bottomSheetState3, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    }
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9295b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    int i112 = i5 >> 6;
                    SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM9051e8, false, (Function1) objMo14909L3, 1, null), shape, j3, j4, null, f3, ComposableLambdaKt.m16516e(2055704138, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$3
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9296b(Composer composer2, int i113) {
                            if ((i113 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2055704138, i113, -1, "androidx.compose.material.BottomSheet.<anonymous> (BottomSheetScaffold.kt:462)");
                            }
                            Function3 function4 = function3;
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion2);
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
                            Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                            Function2 function2M19970b = companion3.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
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
                            m9296b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i5 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864 | (i112 & 896) | (i112 & 7168) | ((i5 << 6) & 458752), 16);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                } else {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-412323066, i5, -1, "androidx.compose.material.BottomSheet (BottomSheetScaffold.kt:408)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller9 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller9);
                        objMo14909L = compositionScopedCoroutineScopeCanceller9;
                    }
                    coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    fMo4383D1 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f4);
                    AnchoredDraggableState anchoredDraggableState9 = bottomSheetState.getAnchoredDraggableState();
                    Orientation orientation9 = Orientation.Vertical;
                    boolean zMo14939t9 = composerMo14944y.mo14939t(fMo4383D1);
                    i14 = i5 & 14;
                    if (i14 == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = zMo14939t9 | z3;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z4) {
                        objMo14909L2 = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<BottomSheetValue>, ? extends BottomSheetValue>>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1

                            /* JADX INFO: loaded from: classes.dex */
                            @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                            public /* synthetic */ class WhenMappings {

                                /* JADX INFO: renamed from: a */
                                public static final /* synthetic */ int[] f12494a;

                                static {
                                    int[] iArr = new int[BottomSheetValue.values().length];
                                    try {
                                        iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                                    } catch (NoSuchFieldError unused) {
                                    }
                                    try {
                                        iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                                    } catch (NoSuchFieldError unused2) {
                                    }
                                    f12494a = iArr;
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final Pair m9293b(long j5, long j6) {
                                BottomSheetValue bottomSheetValue;
                                final int iM23517k = Constraints.m23517k(j6);
                                final float fM23636f = IntSize.m23636f(j5);
                                final float f5 = fMo4383D1;
                                DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomSheetValue>, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1$newAnchors$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9294b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                        draggableAnchorsConfig.m9545a(BottomSheetValue.Collapsed, iM23517k - f5);
                                        float f6 = fM23636f;
                                        if (f6 <= 0.0f || f6 == f5) {
                                            return;
                                        }
                                        draggableAnchorsConfig.m9545a(BottomSheetValue.Expanded, iM23517k - f6);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m9294b((DraggableAnchorsConfig) obj);
                                        return Unit.f175455a;
                                    }
                                });
                                int i113 = WhenMappings.f12494a[((BottomSheetValue) bottomSheetState.getAnchoredDraggableState().m9094x()).ordinal()];
                                if (i113 == 1) {
                                    bottomSheetValue = BottomSheetValue.Collapsed;
                                } else {
                                    if (i113 != 2) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    bottomSheetValue = BottomSheetValue.Expanded;
                                    if (!draggableAnchorsM9047a.mo9541c(bottomSheetValue)) {
                                        bottomSheetValue = BottomSheetValue.Collapsed;
                                    }
                                }
                                return TuplesKt.m150704a(draggableAnchorsM9047a, bottomSheetValue);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m9293b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<BottomSheetValue>, ? extends BottomSheetValue>>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1

                            /* JADX INFO: loaded from: classes.dex */
                            @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                            public /* synthetic */ class WhenMappings {

                                /* JADX INFO: renamed from: a */
                                public static final /* synthetic */ int[] f12494a;

                                static {
                                    int[] iArr = new int[BottomSheetValue.values().length];
                                    try {
                                        iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                                    } catch (NoSuchFieldError unused) {
                                    }
                                    try {
                                        iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                                    } catch (NoSuchFieldError unused2) {
                                    }
                                    f12494a = iArr;
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final Pair m9293b(long j5, long j6) {
                                BottomSheetValue bottomSheetValue;
                                final int iM23517k = Constraints.m23517k(j6);
                                final float fM23636f = IntSize.m23636f(j5);
                                final float f5 = fMo4383D1;
                                DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomSheetValue>, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1$newAnchors$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9294b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                        draggableAnchorsConfig.m9545a(BottomSheetValue.Collapsed, iM23517k - f5);
                                        float f6 = fM23636f;
                                        if (f6 <= 0.0f || f6 == f5) {
                                            return;
                                        }
                                        draggableAnchorsConfig.m9545a(BottomSheetValue.Expanded, iM23517k - f6);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m9294b((DraggableAnchorsConfig) obj);
                                        return Unit.f175455a;
                                    }
                                });
                                int i113 = WhenMappings.f12494a[((BottomSheetValue) bottomSheetState.getAnchoredDraggableState().m9094x()).ordinal()];
                                if (i113 == 1) {
                                    bottomSheetValue = BottomSheetValue.Collapsed;
                                } else {
                                    if (i113 != 2) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    bottomSheetValue = BottomSheetValue.Expanded;
                                    if (!draggableAnchorsM9047a.mo9541c(bottomSheetValue)) {
                                        bottomSheetValue = BottomSheetValue.Collapsed;
                                    }
                                }
                                return TuplesKt.m150704a(draggableAnchorsM9047a, bottomSheetValue);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m9293b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    Modifier modifierM9051e9 = AnchoredDraggableKt.m9051e(AnchoredDraggableKt.m9054h(modifier2, anchoredDraggableState9, orientation9, (Function2) objMo14909L2), bottomSheetState.getAnchoredDraggableState(), orientation9, z2, false, null, false, 56, null);
                    if (i14 == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    zMo14911N = z5 | composerMo14944y.mo14911N(coroutineScope);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14911N) {
                        objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9295b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                if (bottomSheetState.getAnchoredDraggableState().m9086o().getSize() > 1) {
                                    if (bottomSheetState.m9317e()) {
                                        final BottomSheetState bottomSheetState2 = bottomSheetState;
                                        final CoroutineScope coroutineScope2 = coroutineScope;
                                        SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.1

                                            /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes12.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1", m151441f = "BottomSheetScaffold.kt", m151442l = {445}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f12502l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ BottomSheetState f12503m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f12503m = bottomSheetState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f12503m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f12502l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        BottomSheetState bottomSheetState = this.f12503m;
                                                        this.f12502l = 1;
                                                        if (bottomSheetState.m9314b(this) == objF) {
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
                                                if (((Boolean) bottomSheetState2.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Expanded)).booleanValue()) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(bottomSheetState2, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    } else {
                                        final BottomSheetState bottomSheetState3 = bottomSheetState;
                                        final CoroutineScope coroutineScope3 = coroutineScope;
                                        SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.2

                                            /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes8.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1", m151441f = "BottomSheetScaffold.kt", m151442l = {452}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f12506l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ BottomSheetState f12507m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f12507m = bottomSheetState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f12507m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f12506l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        BottomSheetState bottomSheetState = this.f12507m;
                                                        this.f12506l = 1;
                                                        if (bottomSheetState.m9313a(this) == objF) {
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
                                                if (((Boolean) bottomSheetState3.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Collapsed)).booleanValue()) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(bottomSheetState3, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    }
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9295b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9295b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                if (bottomSheetState.getAnchoredDraggableState().m9086o().getSize() > 1) {
                                    if (bottomSheetState.m9317e()) {
                                        final BottomSheetState bottomSheetState2 = bottomSheetState;
                                        final CoroutineScope coroutineScope2 = coroutineScope;
                                        SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.1

                                            /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes12.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1", m151441f = "BottomSheetScaffold.kt", m151442l = {445}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f12502l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ BottomSheetState f12503m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f12503m = bottomSheetState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f12503m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f12502l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        BottomSheetState bottomSheetState = this.f12503m;
                                                        this.f12502l = 1;
                                                        if (bottomSheetState.m9314b(this) == objF) {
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
                                                if (((Boolean) bottomSheetState2.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Expanded)).booleanValue()) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(bottomSheetState2, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    } else {
                                        final BottomSheetState bottomSheetState3 = bottomSheetState;
                                        final CoroutineScope coroutineScope3 = coroutineScope;
                                        SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.2

                                            /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes8.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1", m151441f = "BottomSheetScaffold.kt", m151442l = {452}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f12506l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ BottomSheetState f12507m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f12507m = bottomSheetState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f12507m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f12506l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        BottomSheetState bottomSheetState = this.f12507m;
                                                        this.f12506l = 1;
                                                        if (bottomSheetState.m9313a(this) == objF) {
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
                                                if (((Boolean) bottomSheetState3.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Collapsed)).booleanValue()) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(bottomSheetState3, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    }
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9295b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    int i113 = i5 >> 6;
                    SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM9051e9, false, (Function1) objMo14909L3, 1, null), shape, j3, j4, null, f3, ComposableLambdaKt.m16516e(2055704138, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$3
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9296b(Composer composer2, int i114) {
                            if ((i114 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2055704138, i114, -1, "androidx.compose.material.BottomSheet.<anonymous> (BottomSheetScaffold.kt:462)");
                            }
                            Function3 function4 = function3;
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion2);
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
                            Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                            Function2 function2M19970b = companion3.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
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
                            m9296b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i5 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864 | (i113 & 896) | (i113 & 7168) | ((i5 << 6) & 458752), 16);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9297b(Composer composer2, int i114) {
                            BottomSheetScaffoldKt.m9281a(bottomSheetState, z2, shape, f3, j3, j4, f4, modifier2, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9297b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            if ((i4 & 16) != 0) {
                i5 |= 24576;
            } else if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14941v(j3)) {
                    i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i8 = Segment.SIZE;
                }
                i5 |= i8;
            }
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14941v(j4)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i5 |= i9;
            }
            if ((i4 & 64) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14939t(f4)) {
                    i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i10 = 524288;
                }
                i5 |= i10;
            }
            i11 = i4 & 128;
            if (i11 != 0) {
                i5 |= 12582912;
                modifier2 = modifier;
            } else {
                modifier2 = modifier;
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(modifier2)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i5 |= i12;
                }
            }
            if ((i4 & 256) != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i5 |= i13;
            }
            if ((38347923 & i5) == 38347922) {
                if (i11 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-412323066, i5, -1, "androidx.compose.material.BottomSheet (BottomSheetScaffold.kt:408)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller10 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller10);
                    objMo14909L = compositionScopedCoroutineScopeCanceller10;
                }
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                fMo4383D1 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f4);
                AnchoredDraggableState anchoredDraggableState10 = bottomSheetState.getAnchoredDraggableState();
                Orientation orientation10 = Orientation.Vertical;
                boolean zMo14939t10 = composerMo14944y.mo14939t(fMo4383D1);
                i14 = i5 & 14;
                if (i14 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zMo14939t10 | z3;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z4) {
                    objMo14909L2 = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<BottomSheetValue>, ? extends BottomSheetValue>>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1

                        /* JADX INFO: loaded from: classes.dex */
                        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                        public /* synthetic */ class WhenMappings {

                            /* JADX INFO: renamed from: a */
                            public static final /* synthetic */ int[] f12494a;

                            static {
                                int[] iArr = new int[BottomSheetValue.values().length];
                                try {
                                    iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                                } catch (NoSuchFieldError unused) {
                                }
                                try {
                                    iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                                } catch (NoSuchFieldError unused2) {
                                }
                                f12494a = iArr;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final Pair m9293b(long j5, long j6) {
                            BottomSheetValue bottomSheetValue;
                            final int iM23517k = Constraints.m23517k(j6);
                            final float fM23636f = IntSize.m23636f(j5);
                            final float f5 = fMo4383D1;
                            DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomSheetValue>, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1$newAnchors$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9294b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                    draggableAnchorsConfig.m9545a(BottomSheetValue.Collapsed, iM23517k - f5);
                                    float f6 = fM23636f;
                                    if (f6 <= 0.0f || f6 == f5) {
                                        return;
                                    }
                                    draggableAnchorsConfig.m9545a(BottomSheetValue.Expanded, iM23517k - f6);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m9294b((DraggableAnchorsConfig) obj);
                                    return Unit.f175455a;
                                }
                            });
                            int i114 = WhenMappings.f12494a[((BottomSheetValue) bottomSheetState.getAnchoredDraggableState().m9094x()).ordinal()];
                            if (i114 == 1) {
                                bottomSheetValue = BottomSheetValue.Collapsed;
                            } else {
                                if (i114 != 2) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                bottomSheetValue = BottomSheetValue.Expanded;
                                if (!draggableAnchorsM9047a.mo9541c(bottomSheetValue)) {
                                    bottomSheetValue = BottomSheetValue.Collapsed;
                                }
                            }
                            return TuplesKt.m150704a(draggableAnchorsM9047a, bottomSheetValue);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m9293b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<BottomSheetValue>, ? extends BottomSheetValue>>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1

                        /* JADX INFO: loaded from: classes.dex */
                        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                        public /* synthetic */ class WhenMappings {

                            /* JADX INFO: renamed from: a */
                            public static final /* synthetic */ int[] f12494a;

                            static {
                                int[] iArr = new int[BottomSheetValue.values().length];
                                try {
                                    iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                                } catch (NoSuchFieldError unused) {
                                }
                                try {
                                    iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                                } catch (NoSuchFieldError unused2) {
                                }
                                f12494a = iArr;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final Pair m9293b(long j5, long j6) {
                            BottomSheetValue bottomSheetValue;
                            final int iM23517k = Constraints.m23517k(j6);
                            final float fM23636f = IntSize.m23636f(j5);
                            final float f5 = fMo4383D1;
                            DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomSheetValue>, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1$newAnchors$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9294b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                    draggableAnchorsConfig.m9545a(BottomSheetValue.Collapsed, iM23517k - f5);
                                    float f6 = fM23636f;
                                    if (f6 <= 0.0f || f6 == f5) {
                                        return;
                                    }
                                    draggableAnchorsConfig.m9545a(BottomSheetValue.Expanded, iM23517k - f6);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m9294b((DraggableAnchorsConfig) obj);
                                    return Unit.f175455a;
                                }
                            });
                            int i114 = WhenMappings.f12494a[((BottomSheetValue) bottomSheetState.getAnchoredDraggableState().m9094x()).ordinal()];
                            if (i114 == 1) {
                                bottomSheetValue = BottomSheetValue.Collapsed;
                            } else {
                                if (i114 != 2) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                bottomSheetValue = BottomSheetValue.Expanded;
                                if (!draggableAnchorsM9047a.mo9541c(bottomSheetValue)) {
                                    bottomSheetValue = BottomSheetValue.Collapsed;
                                }
                            }
                            return TuplesKt.m150704a(draggableAnchorsM9047a, bottomSheetValue);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m9293b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                Modifier modifierM9051e10 = AnchoredDraggableKt.m9051e(AnchoredDraggableKt.m9054h(modifier2, anchoredDraggableState10, orientation10, (Function2) objMo14909L2), bottomSheetState.getAnchoredDraggableState(), orientation10, z2, false, null, false, 56, null);
                if (i14 == 4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zMo14911N = z5 | composerMo14944y.mo14911N(coroutineScope);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14911N) {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9295b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            if (bottomSheetState.getAnchoredDraggableState().m9086o().getSize() > 1) {
                                if (bottomSheetState.m9317e()) {
                                    final BottomSheetState bottomSheetState2 = bottomSheetState;
                                    final CoroutineScope coroutineScope2 = coroutineScope;
                                    SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.1

                                        /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes12.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1", m151441f = "BottomSheetScaffold.kt", m151442l = {445}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f12502l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ BottomSheetState f12503m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f12503m = bottomSheetState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f12503m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f12502l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    BottomSheetState bottomSheetState = this.f12503m;
                                                    this.f12502l = 1;
                                                    if (bottomSheetState.m9314b(this) == objF) {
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
                                            if (((Boolean) bottomSheetState2.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Expanded)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(bottomSheetState2, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                } else {
                                    final BottomSheetState bottomSheetState3 = bottomSheetState;
                                    final CoroutineScope coroutineScope3 = coroutineScope;
                                    SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.2

                                        /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes8.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1", m151441f = "BottomSheetScaffold.kt", m151442l = {452}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f12506l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ BottomSheetState f12507m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f12507m = bottomSheetState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f12507m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f12506l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    BottomSheetState bottomSheetState = this.f12507m;
                                                    this.f12506l = 1;
                                                    if (bottomSheetState.m9313a(this) == objF) {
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
                                            if (((Boolean) bottomSheetState3.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Collapsed)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(bottomSheetState3, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                }
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9295b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9295b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            if (bottomSheetState.getAnchoredDraggableState().m9086o().getSize() > 1) {
                                if (bottomSheetState.m9317e()) {
                                    final BottomSheetState bottomSheetState2 = bottomSheetState;
                                    final CoroutineScope coroutineScope2 = coroutineScope;
                                    SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.1

                                        /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes12.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1", m151441f = "BottomSheetScaffold.kt", m151442l = {445}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f12502l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ BottomSheetState f12503m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f12503m = bottomSheetState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f12503m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f12502l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    BottomSheetState bottomSheetState = this.f12503m;
                                                    this.f12502l = 1;
                                                    if (bottomSheetState.m9314b(this) == objF) {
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
                                            if (((Boolean) bottomSheetState2.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Expanded)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(bottomSheetState2, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                } else {
                                    final BottomSheetState bottomSheetState3 = bottomSheetState;
                                    final CoroutineScope coroutineScope3 = coroutineScope;
                                    SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.2

                                        /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes8.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1", m151441f = "BottomSheetScaffold.kt", m151442l = {452}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f12506l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ BottomSheetState f12507m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f12507m = bottomSheetState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f12507m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f12506l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    BottomSheetState bottomSheetState = this.f12507m;
                                                    this.f12506l = 1;
                                                    if (bottomSheetState.m9313a(this) == objF) {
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
                                            if (((Boolean) bottomSheetState3.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Collapsed)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(bottomSheetState3, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                }
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9295b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                int i114 = i5 >> 6;
                SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM9051e10, false, (Function1) objMo14909L3, 1, null), shape, j3, j4, null, f3, ComposableLambdaKt.m16516e(2055704138, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$3
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9296b(Composer composer2, int i115) {
                        if ((i115 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2055704138, i115, -1, "androidx.compose.material.BottomSheet.<anonymous> (BottomSheetScaffold.kt:462)");
                        }
                        Function3 function4 = function3;
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion2);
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
                        Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                        Function2 function2M19970b = companion3.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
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
                        m9296b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i5 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864 | (i114 & 896) | (i114 & 7168) | ((i5 << 6) & 458752), 16);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                if (i11 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-412323066, i5, -1, "androidx.compose.material.BottomSheet (BottomSheetScaffold.kt:408)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller11 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller11);
                    objMo14909L = compositionScopedCoroutineScopeCanceller11;
                }
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                fMo4383D1 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f4);
                AnchoredDraggableState anchoredDraggableState11 = bottomSheetState.getAnchoredDraggableState();
                Orientation orientation11 = Orientation.Vertical;
                boolean zMo14939t11 = composerMo14944y.mo14939t(fMo4383D1);
                i14 = i5 & 14;
                if (i14 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zMo14939t11 | z3;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z4) {
                    objMo14909L2 = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<BottomSheetValue>, ? extends BottomSheetValue>>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1

                        /* JADX INFO: loaded from: classes.dex */
                        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                        public /* synthetic */ class WhenMappings {

                            /* JADX INFO: renamed from: a */
                            public static final /* synthetic */ int[] f12494a;

                            static {
                                int[] iArr = new int[BottomSheetValue.values().length];
                                try {
                                    iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                                } catch (NoSuchFieldError unused) {
                                }
                                try {
                                    iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                                } catch (NoSuchFieldError unused2) {
                                }
                                f12494a = iArr;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final Pair m9293b(long j5, long j6) {
                            BottomSheetValue bottomSheetValue;
                            final int iM23517k = Constraints.m23517k(j6);
                            final float fM23636f = IntSize.m23636f(j5);
                            final float f5 = fMo4383D1;
                            DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomSheetValue>, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1$newAnchors$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9294b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                    draggableAnchorsConfig.m9545a(BottomSheetValue.Collapsed, iM23517k - f5);
                                    float f6 = fM23636f;
                                    if (f6 <= 0.0f || f6 == f5) {
                                        return;
                                    }
                                    draggableAnchorsConfig.m9545a(BottomSheetValue.Expanded, iM23517k - f6);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m9294b((DraggableAnchorsConfig) obj);
                                    return Unit.f175455a;
                                }
                            });
                            int i115 = WhenMappings.f12494a[((BottomSheetValue) bottomSheetState.getAnchoredDraggableState().m9094x()).ordinal()];
                            if (i115 == 1) {
                                bottomSheetValue = BottomSheetValue.Collapsed;
                            } else {
                                if (i115 != 2) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                bottomSheetValue = BottomSheetValue.Expanded;
                                if (!draggableAnchorsM9047a.mo9541c(bottomSheetValue)) {
                                    bottomSheetValue = BottomSheetValue.Collapsed;
                                }
                            }
                            return TuplesKt.m150704a(draggableAnchorsM9047a, bottomSheetValue);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m9293b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<BottomSheetValue>, ? extends BottomSheetValue>>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1

                        /* JADX INFO: loaded from: classes.dex */
                        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                        public /* synthetic */ class WhenMappings {

                            /* JADX INFO: renamed from: a */
                            public static final /* synthetic */ int[] f12494a;

                            static {
                                int[] iArr = new int[BottomSheetValue.values().length];
                                try {
                                    iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                                } catch (NoSuchFieldError unused) {
                                }
                                try {
                                    iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                                } catch (NoSuchFieldError unused2) {
                                }
                                f12494a = iArr;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final Pair m9293b(long j5, long j6) {
                            BottomSheetValue bottomSheetValue;
                            final int iM23517k = Constraints.m23517k(j6);
                            final float fM23636f = IntSize.m23636f(j5);
                            final float f5 = fMo4383D1;
                            DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomSheetValue>, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1$newAnchors$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9294b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                    draggableAnchorsConfig.m9545a(BottomSheetValue.Collapsed, iM23517k - f5);
                                    float f6 = fM23636f;
                                    if (f6 <= 0.0f || f6 == f5) {
                                        return;
                                    }
                                    draggableAnchorsConfig.m9545a(BottomSheetValue.Expanded, iM23517k - f6);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m9294b((DraggableAnchorsConfig) obj);
                                    return Unit.f175455a;
                                }
                            });
                            int i115 = WhenMappings.f12494a[((BottomSheetValue) bottomSheetState.getAnchoredDraggableState().m9094x()).ordinal()];
                            if (i115 == 1) {
                                bottomSheetValue = BottomSheetValue.Collapsed;
                            } else {
                                if (i115 != 2) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                bottomSheetValue = BottomSheetValue.Expanded;
                                if (!draggableAnchorsM9047a.mo9541c(bottomSheetValue)) {
                                    bottomSheetValue = BottomSheetValue.Collapsed;
                                }
                            }
                            return TuplesKt.m150704a(draggableAnchorsM9047a, bottomSheetValue);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m9293b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                Modifier modifierM9051e11 = AnchoredDraggableKt.m9051e(AnchoredDraggableKt.m9054h(modifier2, anchoredDraggableState11, orientation11, (Function2) objMo14909L2), bottomSheetState.getAnchoredDraggableState(), orientation11, z2, false, null, false, 56, null);
                if (i14 == 4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zMo14911N = z5 | composerMo14944y.mo14911N(coroutineScope);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14911N) {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9295b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            if (bottomSheetState.getAnchoredDraggableState().m9086o().getSize() > 1) {
                                if (bottomSheetState.m9317e()) {
                                    final BottomSheetState bottomSheetState2 = bottomSheetState;
                                    final CoroutineScope coroutineScope2 = coroutineScope;
                                    SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.1

                                        /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes12.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1", m151441f = "BottomSheetScaffold.kt", m151442l = {445}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f12502l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ BottomSheetState f12503m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f12503m = bottomSheetState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f12503m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f12502l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    BottomSheetState bottomSheetState = this.f12503m;
                                                    this.f12502l = 1;
                                                    if (bottomSheetState.m9314b(this) == objF) {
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
                                            if (((Boolean) bottomSheetState2.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Expanded)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(bottomSheetState2, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                } else {
                                    final BottomSheetState bottomSheetState3 = bottomSheetState;
                                    final CoroutineScope coroutineScope3 = coroutineScope;
                                    SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.2

                                        /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes8.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1", m151441f = "BottomSheetScaffold.kt", m151442l = {452}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f12506l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ BottomSheetState f12507m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f12507m = bottomSheetState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f12507m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f12506l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    BottomSheetState bottomSheetState = this.f12507m;
                                                    this.f12506l = 1;
                                                    if (bottomSheetState.m9313a(this) == objF) {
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
                                            if (((Boolean) bottomSheetState3.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Collapsed)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(bottomSheetState3, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                }
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9295b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9295b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            if (bottomSheetState.getAnchoredDraggableState().m9086o().getSize() > 1) {
                                if (bottomSheetState.m9317e()) {
                                    final BottomSheetState bottomSheetState2 = bottomSheetState;
                                    final CoroutineScope coroutineScope2 = coroutineScope;
                                    SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.1

                                        /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes12.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1", m151441f = "BottomSheetScaffold.kt", m151442l = {445}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f12502l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ BottomSheetState f12503m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f12503m = bottomSheetState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f12503m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f12502l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    BottomSheetState bottomSheetState = this.f12503m;
                                                    this.f12502l = 1;
                                                    if (bottomSheetState.m9314b(this) == objF) {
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
                                            if (((Boolean) bottomSheetState2.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Expanded)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(bottomSheetState2, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                } else {
                                    final BottomSheetState bottomSheetState3 = bottomSheetState;
                                    final CoroutineScope coroutineScope3 = coroutineScope;
                                    SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.2

                                        /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes8.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1", m151441f = "BottomSheetScaffold.kt", m151442l = {452}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f12506l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ BottomSheetState f12507m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f12507m = bottomSheetState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f12507m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f12506l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    BottomSheetState bottomSheetState = this.f12507m;
                                                    this.f12506l = 1;
                                                    if (bottomSheetState.m9313a(this) == objF) {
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
                                            if (((Boolean) bottomSheetState3.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Collapsed)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(bottomSheetState3, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                }
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9295b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                int i115 = i5 >> 6;
                SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM9051e11, false, (Function1) objMo14909L3, 1, null), shape, j3, j4, null, f3, ComposableLambdaKt.m16516e(2055704138, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$3
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9296b(Composer composer2, int i116) {
                        if ((i116 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2055704138, i116, -1, "androidx.compose.material.BottomSheet.<anonymous> (BottomSheetScaffold.kt:462)");
                        }
                        Function3 function4 = function3;
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion2);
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
                        Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                        Function2 function2M19970b = companion3.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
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
                        m9296b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i5 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864 | (i115 & 896) | (i115 & 7168) | ((i5 << 6) & 458752), 16);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9297b(Composer composer2, int i116) {
                        BottomSheetScaffoldKt.m9281a(bottomSheetState, z2, shape, f3, j3, j4, f4, modifier2, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9297b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        if ((i4 & 8) != 0) {
            if ((i3 & 3072) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            if ((i4 & 16) != 0) {
                i5 |= 24576;
            } else if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14941v(j3)) {
                    i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i8 = Segment.SIZE;
                }
                i5 |= i8;
            }
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14941v(j4)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i5 |= i9;
            }
            if ((i4 & 64) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14939t(f4)) {
                    i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i10 = 524288;
                }
                i5 |= i10;
            }
            i11 = i4 & 128;
            if (i11 != 0) {
                i5 |= 12582912;
                modifier2 = modifier;
            } else {
                modifier2 = modifier;
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(modifier2)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i5 |= i12;
                }
            }
            if ((i4 & 256) != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i5 |= i13;
            }
            if ((38347923 & i5) == 38347922) {
                if (i11 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-412323066, i5, -1, "androidx.compose.material.BottomSheet (BottomSheetScaffold.kt:408)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller12 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller12);
                    objMo14909L = compositionScopedCoroutineScopeCanceller12;
                }
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                fMo4383D1 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f4);
                AnchoredDraggableState anchoredDraggableState12 = bottomSheetState.getAnchoredDraggableState();
                Orientation orientation12 = Orientation.Vertical;
                boolean zMo14939t12 = composerMo14944y.mo14939t(fMo4383D1);
                i14 = i5 & 14;
                if (i14 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zMo14939t12 | z3;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z4) {
                    objMo14909L2 = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<BottomSheetValue>, ? extends BottomSheetValue>>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1

                        /* JADX INFO: loaded from: classes.dex */
                        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                        public /* synthetic */ class WhenMappings {

                            /* JADX INFO: renamed from: a */
                            public static final /* synthetic */ int[] f12494a;

                            static {
                                int[] iArr = new int[BottomSheetValue.values().length];
                                try {
                                    iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                                } catch (NoSuchFieldError unused) {
                                }
                                try {
                                    iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                                } catch (NoSuchFieldError unused2) {
                                }
                                f12494a = iArr;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final Pair m9293b(long j5, long j6) {
                            BottomSheetValue bottomSheetValue;
                            final int iM23517k = Constraints.m23517k(j6);
                            final float fM23636f = IntSize.m23636f(j5);
                            final float f5 = fMo4383D1;
                            DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomSheetValue>, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1$newAnchors$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9294b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                    draggableAnchorsConfig.m9545a(BottomSheetValue.Collapsed, iM23517k - f5);
                                    float f6 = fM23636f;
                                    if (f6 <= 0.0f || f6 == f5) {
                                        return;
                                    }
                                    draggableAnchorsConfig.m9545a(BottomSheetValue.Expanded, iM23517k - f6);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m9294b((DraggableAnchorsConfig) obj);
                                    return Unit.f175455a;
                                }
                            });
                            int i116 = WhenMappings.f12494a[((BottomSheetValue) bottomSheetState.getAnchoredDraggableState().m9094x()).ordinal()];
                            if (i116 == 1) {
                                bottomSheetValue = BottomSheetValue.Collapsed;
                            } else {
                                if (i116 != 2) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                bottomSheetValue = BottomSheetValue.Expanded;
                                if (!draggableAnchorsM9047a.mo9541c(bottomSheetValue)) {
                                    bottomSheetValue = BottomSheetValue.Collapsed;
                                }
                            }
                            return TuplesKt.m150704a(draggableAnchorsM9047a, bottomSheetValue);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m9293b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<BottomSheetValue>, ? extends BottomSheetValue>>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1

                        /* JADX INFO: loaded from: classes.dex */
                        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                        public /* synthetic */ class WhenMappings {

                            /* JADX INFO: renamed from: a */
                            public static final /* synthetic */ int[] f12494a;

                            static {
                                int[] iArr = new int[BottomSheetValue.values().length];
                                try {
                                    iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                                } catch (NoSuchFieldError unused) {
                                }
                                try {
                                    iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                                } catch (NoSuchFieldError unused2) {
                                }
                                f12494a = iArr;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final Pair m9293b(long j5, long j6) {
                            BottomSheetValue bottomSheetValue;
                            final int iM23517k = Constraints.m23517k(j6);
                            final float fM23636f = IntSize.m23636f(j5);
                            final float f5 = fMo4383D1;
                            DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomSheetValue>, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1$newAnchors$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9294b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                    draggableAnchorsConfig.m9545a(BottomSheetValue.Collapsed, iM23517k - f5);
                                    float f6 = fM23636f;
                                    if (f6 <= 0.0f || f6 == f5) {
                                        return;
                                    }
                                    draggableAnchorsConfig.m9545a(BottomSheetValue.Expanded, iM23517k - f6);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m9294b((DraggableAnchorsConfig) obj);
                                    return Unit.f175455a;
                                }
                            });
                            int i116 = WhenMappings.f12494a[((BottomSheetValue) bottomSheetState.getAnchoredDraggableState().m9094x()).ordinal()];
                            if (i116 == 1) {
                                bottomSheetValue = BottomSheetValue.Collapsed;
                            } else {
                                if (i116 != 2) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                bottomSheetValue = BottomSheetValue.Expanded;
                                if (!draggableAnchorsM9047a.mo9541c(bottomSheetValue)) {
                                    bottomSheetValue = BottomSheetValue.Collapsed;
                                }
                            }
                            return TuplesKt.m150704a(draggableAnchorsM9047a, bottomSheetValue);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m9293b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                Modifier modifierM9051e12 = AnchoredDraggableKt.m9051e(AnchoredDraggableKt.m9054h(modifier2, anchoredDraggableState12, orientation12, (Function2) objMo14909L2), bottomSheetState.getAnchoredDraggableState(), orientation12, z2, false, null, false, 56, null);
                if (i14 == 4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zMo14911N = z5 | composerMo14944y.mo14911N(coroutineScope);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14911N) {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9295b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            if (bottomSheetState.getAnchoredDraggableState().m9086o().getSize() > 1) {
                                if (bottomSheetState.m9317e()) {
                                    final BottomSheetState bottomSheetState2 = bottomSheetState;
                                    final CoroutineScope coroutineScope2 = coroutineScope;
                                    SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.1

                                        /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes12.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1", m151441f = "BottomSheetScaffold.kt", m151442l = {445}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f12502l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ BottomSheetState f12503m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f12503m = bottomSheetState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f12503m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f12502l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    BottomSheetState bottomSheetState = this.f12503m;
                                                    this.f12502l = 1;
                                                    if (bottomSheetState.m9314b(this) == objF) {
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
                                            if (((Boolean) bottomSheetState2.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Expanded)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(bottomSheetState2, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                } else {
                                    final BottomSheetState bottomSheetState3 = bottomSheetState;
                                    final CoroutineScope coroutineScope3 = coroutineScope;
                                    SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.2

                                        /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes8.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1", m151441f = "BottomSheetScaffold.kt", m151442l = {452}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f12506l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ BottomSheetState f12507m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f12507m = bottomSheetState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f12507m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f12506l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    BottomSheetState bottomSheetState = this.f12507m;
                                                    this.f12506l = 1;
                                                    if (bottomSheetState.m9313a(this) == objF) {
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
                                            if (((Boolean) bottomSheetState3.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Collapsed)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(bottomSheetState3, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                }
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9295b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9295b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            if (bottomSheetState.getAnchoredDraggableState().m9086o().getSize() > 1) {
                                if (bottomSheetState.m9317e()) {
                                    final BottomSheetState bottomSheetState2 = bottomSheetState;
                                    final CoroutineScope coroutineScope2 = coroutineScope;
                                    SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.1

                                        /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes12.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1", m151441f = "BottomSheetScaffold.kt", m151442l = {445}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f12502l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ BottomSheetState f12503m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f12503m = bottomSheetState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f12503m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f12502l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    BottomSheetState bottomSheetState = this.f12503m;
                                                    this.f12502l = 1;
                                                    if (bottomSheetState.m9314b(this) == objF) {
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
                                            if (((Boolean) bottomSheetState2.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Expanded)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(bottomSheetState2, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                } else {
                                    final BottomSheetState bottomSheetState3 = bottomSheetState;
                                    final CoroutineScope coroutineScope3 = coroutineScope;
                                    SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.2

                                        /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes8.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1", m151441f = "BottomSheetScaffold.kt", m151442l = {452}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f12506l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ BottomSheetState f12507m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f12507m = bottomSheetState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f12507m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f12506l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    BottomSheetState bottomSheetState = this.f12507m;
                                                    this.f12506l = 1;
                                                    if (bottomSheetState.m9313a(this) == objF) {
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
                                            if (((Boolean) bottomSheetState3.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Collapsed)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(bottomSheetState3, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                }
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9295b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                int i116 = i5 >> 6;
                SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM9051e12, false, (Function1) objMo14909L3, 1, null), shape, j3, j4, null, f3, ComposableLambdaKt.m16516e(2055704138, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$3
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9296b(Composer composer2, int i117) {
                        if ((i117 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2055704138, i117, -1, "androidx.compose.material.BottomSheet.<anonymous> (BottomSheetScaffold.kt:462)");
                        }
                        Function3 function4 = function3;
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion2);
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
                        Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                        Function2 function2M19970b = companion3.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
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
                        m9296b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i5 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864 | (i116 & 896) | (i116 & 7168) | ((i5 << 6) & 458752), 16);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                if (i11 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-412323066, i5, -1, "androidx.compose.material.BottomSheet (BottomSheetScaffold.kt:408)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller13 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller13);
                    objMo14909L = compositionScopedCoroutineScopeCanceller13;
                }
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                fMo4383D1 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f4);
                AnchoredDraggableState anchoredDraggableState13 = bottomSheetState.getAnchoredDraggableState();
                Orientation orientation13 = Orientation.Vertical;
                boolean zMo14939t13 = composerMo14944y.mo14939t(fMo4383D1);
                i14 = i5 & 14;
                if (i14 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zMo14939t13 | z3;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z4) {
                    objMo14909L2 = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<BottomSheetValue>, ? extends BottomSheetValue>>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1

                        /* JADX INFO: loaded from: classes.dex */
                        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                        public /* synthetic */ class WhenMappings {

                            /* JADX INFO: renamed from: a */
                            public static final /* synthetic */ int[] f12494a;

                            static {
                                int[] iArr = new int[BottomSheetValue.values().length];
                                try {
                                    iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                                } catch (NoSuchFieldError unused) {
                                }
                                try {
                                    iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                                } catch (NoSuchFieldError unused2) {
                                }
                                f12494a = iArr;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final Pair m9293b(long j5, long j6) {
                            BottomSheetValue bottomSheetValue;
                            final int iM23517k = Constraints.m23517k(j6);
                            final float fM23636f = IntSize.m23636f(j5);
                            final float f5 = fMo4383D1;
                            DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomSheetValue>, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1$newAnchors$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9294b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                    draggableAnchorsConfig.m9545a(BottomSheetValue.Collapsed, iM23517k - f5);
                                    float f6 = fM23636f;
                                    if (f6 <= 0.0f || f6 == f5) {
                                        return;
                                    }
                                    draggableAnchorsConfig.m9545a(BottomSheetValue.Expanded, iM23517k - f6);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m9294b((DraggableAnchorsConfig) obj);
                                    return Unit.f175455a;
                                }
                            });
                            int i117 = WhenMappings.f12494a[((BottomSheetValue) bottomSheetState.getAnchoredDraggableState().m9094x()).ordinal()];
                            if (i117 == 1) {
                                bottomSheetValue = BottomSheetValue.Collapsed;
                            } else {
                                if (i117 != 2) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                bottomSheetValue = BottomSheetValue.Expanded;
                                if (!draggableAnchorsM9047a.mo9541c(bottomSheetValue)) {
                                    bottomSheetValue = BottomSheetValue.Collapsed;
                                }
                            }
                            return TuplesKt.m150704a(draggableAnchorsM9047a, bottomSheetValue);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m9293b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<BottomSheetValue>, ? extends BottomSheetValue>>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1

                        /* JADX INFO: loaded from: classes.dex */
                        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                        public /* synthetic */ class WhenMappings {

                            /* JADX INFO: renamed from: a */
                            public static final /* synthetic */ int[] f12494a;

                            static {
                                int[] iArr = new int[BottomSheetValue.values().length];
                                try {
                                    iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                                } catch (NoSuchFieldError unused) {
                                }
                                try {
                                    iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                                } catch (NoSuchFieldError unused2) {
                                }
                                f12494a = iArr;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final Pair m9293b(long j5, long j6) {
                            BottomSheetValue bottomSheetValue;
                            final int iM23517k = Constraints.m23517k(j6);
                            final float fM23636f = IntSize.m23636f(j5);
                            final float f5 = fMo4383D1;
                            DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomSheetValue>, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1$newAnchors$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9294b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                    draggableAnchorsConfig.m9545a(BottomSheetValue.Collapsed, iM23517k - f5);
                                    float f6 = fM23636f;
                                    if (f6 <= 0.0f || f6 == f5) {
                                        return;
                                    }
                                    draggableAnchorsConfig.m9545a(BottomSheetValue.Expanded, iM23517k - f6);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m9294b((DraggableAnchorsConfig) obj);
                                    return Unit.f175455a;
                                }
                            });
                            int i117 = WhenMappings.f12494a[((BottomSheetValue) bottomSheetState.getAnchoredDraggableState().m9094x()).ordinal()];
                            if (i117 == 1) {
                                bottomSheetValue = BottomSheetValue.Collapsed;
                            } else {
                                if (i117 != 2) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                bottomSheetValue = BottomSheetValue.Expanded;
                                if (!draggableAnchorsM9047a.mo9541c(bottomSheetValue)) {
                                    bottomSheetValue = BottomSheetValue.Collapsed;
                                }
                            }
                            return TuplesKt.m150704a(draggableAnchorsM9047a, bottomSheetValue);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m9293b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                Modifier modifierM9051e13 = AnchoredDraggableKt.m9051e(AnchoredDraggableKt.m9054h(modifier2, anchoredDraggableState13, orientation13, (Function2) objMo14909L2), bottomSheetState.getAnchoredDraggableState(), orientation13, z2, false, null, false, 56, null);
                if (i14 == 4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zMo14911N = z5 | composerMo14944y.mo14911N(coroutineScope);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14911N) {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9295b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            if (bottomSheetState.getAnchoredDraggableState().m9086o().getSize() > 1) {
                                if (bottomSheetState.m9317e()) {
                                    final BottomSheetState bottomSheetState2 = bottomSheetState;
                                    final CoroutineScope coroutineScope2 = coroutineScope;
                                    SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.1

                                        /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes12.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1", m151441f = "BottomSheetScaffold.kt", m151442l = {445}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f12502l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ BottomSheetState f12503m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f12503m = bottomSheetState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f12503m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f12502l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    BottomSheetState bottomSheetState = this.f12503m;
                                                    this.f12502l = 1;
                                                    if (bottomSheetState.m9314b(this) == objF) {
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
                                            if (((Boolean) bottomSheetState2.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Expanded)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(bottomSheetState2, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                } else {
                                    final BottomSheetState bottomSheetState3 = bottomSheetState;
                                    final CoroutineScope coroutineScope3 = coroutineScope;
                                    SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.2

                                        /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes8.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1", m151441f = "BottomSheetScaffold.kt", m151442l = {452}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f12506l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ BottomSheetState f12507m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f12507m = bottomSheetState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f12507m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f12506l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    BottomSheetState bottomSheetState = this.f12507m;
                                                    this.f12506l = 1;
                                                    if (bottomSheetState.m9313a(this) == objF) {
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
                                            if (((Boolean) bottomSheetState3.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Collapsed)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(bottomSheetState3, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                }
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9295b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9295b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            if (bottomSheetState.getAnchoredDraggableState().m9086o().getSize() > 1) {
                                if (bottomSheetState.m9317e()) {
                                    final BottomSheetState bottomSheetState2 = bottomSheetState;
                                    final CoroutineScope coroutineScope2 = coroutineScope;
                                    SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.1

                                        /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes12.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1", m151441f = "BottomSheetScaffold.kt", m151442l = {445}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f12502l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ BottomSheetState f12503m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f12503m = bottomSheetState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f12503m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f12502l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    BottomSheetState bottomSheetState = this.f12503m;
                                                    this.f12502l = 1;
                                                    if (bottomSheetState.m9314b(this) == objF) {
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
                                            if (((Boolean) bottomSheetState2.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Expanded)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(bottomSheetState2, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                } else {
                                    final BottomSheetState bottomSheetState3 = bottomSheetState;
                                    final CoroutineScope coroutineScope3 = coroutineScope;
                                    SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.2

                                        /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes8.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1", m151441f = "BottomSheetScaffold.kt", m151442l = {452}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f12506l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ BottomSheetState f12507m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f12507m = bottomSheetState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f12507m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f12506l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    BottomSheetState bottomSheetState = this.f12507m;
                                                    this.f12506l = 1;
                                                    if (bottomSheetState.m9313a(this) == objF) {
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
                                            if (((Boolean) bottomSheetState3.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Collapsed)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(bottomSheetState3, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                }
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9295b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                int i117 = i5 >> 6;
                SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM9051e13, false, (Function1) objMo14909L3, 1, null), shape, j3, j4, null, f3, ComposableLambdaKt.m16516e(2055704138, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$3
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9296b(Composer composer2, int i118) {
                        if ((i118 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2055704138, i118, -1, "androidx.compose.material.BottomSheet.<anonymous> (BottomSheetScaffold.kt:462)");
                        }
                        Function3 function4 = function3;
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion2);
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
                        Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                        Function2 function2M19970b = companion3.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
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
                        m9296b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i5 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864 | (i117 & 896) | (i117 & 7168) | ((i5 << 6) & 458752), 16);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9297b(Composer composer2, int i118) {
                        BottomSheetScaffoldKt.m9281a(bottomSheetState, z2, shape, f3, j3, j4, f4, modifier2, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9297b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        if ((i4 & 16) != 0) {
            i5 |= 24576;
        } else if ((i3 & 24576) == 0) {
            if (composerMo14944y.mo14941v(j3)) {
                i8 = Http2.INITIAL_MAX_FRAME_SIZE;
            } else {
                i8 = Segment.SIZE;
            }
            i5 |= i8;
        }
        if ((i4 & 32) != 0) {
            i5 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (composerMo14944y.mo14941v(j4)) {
                i9 = 131072;
            } else {
                i9 = 65536;
            }
            i5 |= i9;
        }
        if ((i4 & 64) != 0) {
            i5 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (composerMo14944y.mo14939t(f4)) {
                i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i10 = 524288;
            }
            i5 |= i10;
        }
        i11 = i4 & 128;
        if (i11 != 0) {
            i5 |= 12582912;
            modifier2 = modifier;
        } else {
            modifier2 = modifier;
            if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14935p(modifier2)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i5 |= i12;
            }
        }
        if ((i4 & 256) != 0) {
            i5 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i13 = 67108864;
            } else {
                i13 = 33554432;
            }
            i5 |= i13;
        }
        if ((38347923 & i5) == 38347922) {
            if (i11 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-412323066, i5, -1, "androidx.compose.material.BottomSheet (BottomSheetScaffold.kt:408)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller14 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller14);
                objMo14909L = compositionScopedCoroutineScopeCanceller14;
            }
            coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
            fMo4383D1 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f4);
            AnchoredDraggableState anchoredDraggableState14 = bottomSheetState.getAnchoredDraggableState();
            Orientation orientation14 = Orientation.Vertical;
            boolean zMo14939t14 = composerMo14944y.mo14939t(fMo4383D1);
            i14 = i5 & 14;
            if (i14 == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = zMo14939t14 | z3;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (z4) {
                objMo14909L2 = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<BottomSheetValue>, ? extends BottomSheetValue>>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1

                    /* JADX INFO: loaded from: classes.dex */
                    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                    public /* synthetic */ class WhenMappings {

                        /* JADX INFO: renamed from: a */
                        public static final /* synthetic */ int[] f12494a;

                        static {
                            int[] iArr = new int[BottomSheetValue.values().length];
                            try {
                                iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            try {
                                iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                            } catch (NoSuchFieldError unused2) {
                            }
                            f12494a = iArr;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final Pair m9293b(long j5, long j6) {
                        BottomSheetValue bottomSheetValue;
                        final int iM23517k = Constraints.m23517k(j6);
                        final float fM23636f = IntSize.m23636f(j5);
                        final float f5 = fMo4383D1;
                        DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomSheetValue>, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1$newAnchors$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9294b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                draggableAnchorsConfig.m9545a(BottomSheetValue.Collapsed, iM23517k - f5);
                                float f6 = fM23636f;
                                if (f6 <= 0.0f || f6 == f5) {
                                    return;
                                }
                                draggableAnchorsConfig.m9545a(BottomSheetValue.Expanded, iM23517k - f6);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9294b((DraggableAnchorsConfig) obj);
                                return Unit.f175455a;
                            }
                        });
                        int i118 = WhenMappings.f12494a[((BottomSheetValue) bottomSheetState.getAnchoredDraggableState().m9094x()).ordinal()];
                        if (i118 == 1) {
                            bottomSheetValue = BottomSheetValue.Collapsed;
                        } else {
                            if (i118 != 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            bottomSheetValue = BottomSheetValue.Expanded;
                            if (!draggableAnchorsM9047a.mo9541c(bottomSheetValue)) {
                                bottomSheetValue = BottomSheetValue.Collapsed;
                            }
                        }
                        return TuplesKt.m150704a(draggableAnchorsM9047a, bottomSheetValue);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m9293b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<BottomSheetValue>, ? extends BottomSheetValue>>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1

                    /* JADX INFO: loaded from: classes.dex */
                    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                    public /* synthetic */ class WhenMappings {

                        /* JADX INFO: renamed from: a */
                        public static final /* synthetic */ int[] f12494a;

                        static {
                            int[] iArr = new int[BottomSheetValue.values().length];
                            try {
                                iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            try {
                                iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                            } catch (NoSuchFieldError unused2) {
                            }
                            f12494a = iArr;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final Pair m9293b(long j5, long j6) {
                        BottomSheetValue bottomSheetValue;
                        final int iM23517k = Constraints.m23517k(j6);
                        final float fM23636f = IntSize.m23636f(j5);
                        final float f5 = fMo4383D1;
                        DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomSheetValue>, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1$newAnchors$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9294b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                draggableAnchorsConfig.m9545a(BottomSheetValue.Collapsed, iM23517k - f5);
                                float f6 = fM23636f;
                                if (f6 <= 0.0f || f6 == f5) {
                                    return;
                                }
                                draggableAnchorsConfig.m9545a(BottomSheetValue.Expanded, iM23517k - f6);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9294b((DraggableAnchorsConfig) obj);
                                return Unit.f175455a;
                            }
                        });
                        int i118 = WhenMappings.f12494a[((BottomSheetValue) bottomSheetState.getAnchoredDraggableState().m9094x()).ordinal()];
                        if (i118 == 1) {
                            bottomSheetValue = BottomSheetValue.Collapsed;
                        } else {
                            if (i118 != 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            bottomSheetValue = BottomSheetValue.Expanded;
                            if (!draggableAnchorsM9047a.mo9541c(bottomSheetValue)) {
                                bottomSheetValue = BottomSheetValue.Collapsed;
                            }
                        }
                        return TuplesKt.m150704a(draggableAnchorsM9047a, bottomSheetValue);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m9293b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            Modifier modifierM9051e14 = AnchoredDraggableKt.m9051e(AnchoredDraggableKt.m9054h(modifier2, anchoredDraggableState14, orientation14, (Function2) objMo14909L2), bottomSheetState.getAnchoredDraggableState(), orientation14, z2, false, null, false, 56, null);
            if (i14 == 4) {
                z5 = true;
            } else {
                z5 = false;
            }
            zMo14911N = z5 | composerMo14944y.mo14911N(coroutineScope);
            objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14911N) {
                objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9295b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        if (bottomSheetState.getAnchoredDraggableState().m9086o().getSize() > 1) {
                            if (bottomSheetState.m9317e()) {
                                final BottomSheetState bottomSheetState2 = bottomSheetState;
                                final CoroutineScope coroutineScope2 = coroutineScope;
                                SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.1

                                    /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1, reason: invalid class name */
                                    /* JADX INFO: loaded from: classes12.dex */
                                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                    @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1", m151441f = "BottomSheetScaffold.kt", m151442l = {445}, m151443m = "invokeSuspend")
                                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                        /* JADX INFO: renamed from: l */
                                        int f12502l;

                                        /* JADX INFO: renamed from: m */
                                        final /* synthetic */ BottomSheetState f12503m;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                            super(2, continuation);
                                            this.f12503m = bottomSheetState;
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Continuation create(Object obj, Continuation continuation) {
                                            return new AnonymousClass1(this.f12503m, continuation);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object obj) {
                                            Object objF = IntrinsicsKt.m151432f();
                                            int i3 = this.f12502l;
                                            if (i3 == 0) {
                                                ResultKt.m150695b(obj);
                                                BottomSheetState bottomSheetState = this.f12503m;
                                                this.f12502l = 1;
                                                if (bottomSheetState.m9314b(this) == objF) {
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
                                        if (((Boolean) bottomSheetState2.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Expanded)).booleanValue()) {
                                            BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(bottomSheetState2, null), 3, null);
                                        }
                                        return Boolean.TRUE;
                                    }
                                }, 1, null);
                            } else {
                                final BottomSheetState bottomSheetState3 = bottomSheetState;
                                final CoroutineScope coroutineScope3 = coroutineScope;
                                SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.2

                                    /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1, reason: invalid class name */
                                    /* JADX INFO: loaded from: classes8.dex */
                                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                    @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1", m151441f = "BottomSheetScaffold.kt", m151442l = {452}, m151443m = "invokeSuspend")
                                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                        /* JADX INFO: renamed from: l */
                                        int f12506l;

                                        /* JADX INFO: renamed from: m */
                                        final /* synthetic */ BottomSheetState f12507m;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                            super(2, continuation);
                                            this.f12507m = bottomSheetState;
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Continuation create(Object obj, Continuation continuation) {
                                            return new AnonymousClass1(this.f12507m, continuation);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object obj) {
                                            Object objF = IntrinsicsKt.m151432f();
                                            int i3 = this.f12506l;
                                            if (i3 == 0) {
                                                ResultKt.m150695b(obj);
                                                BottomSheetState bottomSheetState = this.f12507m;
                                                this.f12506l = 1;
                                                if (bottomSheetState.m9313a(this) == objF) {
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
                                        if (((Boolean) bottomSheetState3.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Collapsed)).booleanValue()) {
                                            BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(bottomSheetState3, null), 3, null);
                                        }
                                        return Boolean.TRUE;
                                    }
                                }, 1, null);
                            }
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9295b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            } else {
                objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9295b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        if (bottomSheetState.getAnchoredDraggableState().m9086o().getSize() > 1) {
                            if (bottomSheetState.m9317e()) {
                                final BottomSheetState bottomSheetState2 = bottomSheetState;
                                final CoroutineScope coroutineScope2 = coroutineScope;
                                SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.1

                                    /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1, reason: invalid class name */
                                    /* JADX INFO: loaded from: classes12.dex */
                                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                    @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1", m151441f = "BottomSheetScaffold.kt", m151442l = {445}, m151443m = "invokeSuspend")
                                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                        /* JADX INFO: renamed from: l */
                                        int f12502l;

                                        /* JADX INFO: renamed from: m */
                                        final /* synthetic */ BottomSheetState f12503m;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                            super(2, continuation);
                                            this.f12503m = bottomSheetState;
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Continuation create(Object obj, Continuation continuation) {
                                            return new AnonymousClass1(this.f12503m, continuation);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object obj) {
                                            Object objF = IntrinsicsKt.m151432f();
                                            int i3 = this.f12502l;
                                            if (i3 == 0) {
                                                ResultKt.m150695b(obj);
                                                BottomSheetState bottomSheetState = this.f12503m;
                                                this.f12502l = 1;
                                                if (bottomSheetState.m9314b(this) == objF) {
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
                                        if (((Boolean) bottomSheetState2.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Expanded)).booleanValue()) {
                                            BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(bottomSheetState2, null), 3, null);
                                        }
                                        return Boolean.TRUE;
                                    }
                                }, 1, null);
                            } else {
                                final BottomSheetState bottomSheetState3 = bottomSheetState;
                                final CoroutineScope coroutineScope3 = coroutineScope;
                                SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.2

                                    /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1, reason: invalid class name */
                                    /* JADX INFO: loaded from: classes8.dex */
                                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                    @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1", m151441f = "BottomSheetScaffold.kt", m151442l = {452}, m151443m = "invokeSuspend")
                                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                        /* JADX INFO: renamed from: l */
                                        int f12506l;

                                        /* JADX INFO: renamed from: m */
                                        final /* synthetic */ BottomSheetState f12507m;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                            super(2, continuation);
                                            this.f12507m = bottomSheetState;
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Continuation create(Object obj, Continuation continuation) {
                                            return new AnonymousClass1(this.f12507m, continuation);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object obj) {
                                            Object objF = IntrinsicsKt.m151432f();
                                            int i3 = this.f12506l;
                                            if (i3 == 0) {
                                                ResultKt.m150695b(obj);
                                                BottomSheetState bottomSheetState = this.f12507m;
                                                this.f12506l = 1;
                                                if (bottomSheetState.m9313a(this) == objF) {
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
                                        if (((Boolean) bottomSheetState3.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Collapsed)).booleanValue()) {
                                            BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(bottomSheetState3, null), 3, null);
                                        }
                                        return Boolean.TRUE;
                                    }
                                }, 1, null);
                            }
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9295b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            }
            int i118 = i5 >> 6;
            SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM9051e14, false, (Function1) objMo14909L3, 1, null), shape, j3, j4, null, f3, ComposableLambdaKt.m16516e(2055704138, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$3
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9296b(Composer composer2, int i119) {
                    if ((i119 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2055704138, i119, -1, "androidx.compose.material.BottomSheet.<anonymous> (BottomSheetScaffold.kt:462)");
                    }
                    Function3 function4 = function3;
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion2);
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
                    Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                    Function2 function2M19970b = companion3.m19970b();
                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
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
                    m9296b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, ((i5 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864 | (i118 & 896) | (i118 & 7168) | ((i5 << 6) & 458752), 16);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        } else {
            if (i11 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-412323066, i5, -1, "androidx.compose.material.BottomSheet (BottomSheetScaffold.kt:408)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller15 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller15);
                objMo14909L = compositionScopedCoroutineScopeCanceller15;
            }
            coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
            fMo4383D1 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f4);
            AnchoredDraggableState anchoredDraggableState15 = bottomSheetState.getAnchoredDraggableState();
            Orientation orientation15 = Orientation.Vertical;
            boolean zMo14939t15 = composerMo14944y.mo14939t(fMo4383D1);
            i14 = i5 & 14;
            if (i14 == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = zMo14939t15 | z3;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (z4) {
                objMo14909L2 = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<BottomSheetValue>, ? extends BottomSheetValue>>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1

                    /* JADX INFO: loaded from: classes.dex */
                    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                    public /* synthetic */ class WhenMappings {

                        /* JADX INFO: renamed from: a */
                        public static final /* synthetic */ int[] f12494a;

                        static {
                            int[] iArr = new int[BottomSheetValue.values().length];
                            try {
                                iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            try {
                                iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                            } catch (NoSuchFieldError unused2) {
                            }
                            f12494a = iArr;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final Pair m9293b(long j5, long j6) {
                        BottomSheetValue bottomSheetValue;
                        final int iM23517k = Constraints.m23517k(j6);
                        final float fM23636f = IntSize.m23636f(j5);
                        final float f5 = fMo4383D1;
                        DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomSheetValue>, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1$newAnchors$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9294b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                draggableAnchorsConfig.m9545a(BottomSheetValue.Collapsed, iM23517k - f5);
                                float f6 = fM23636f;
                                if (f6 <= 0.0f || f6 == f5) {
                                    return;
                                }
                                draggableAnchorsConfig.m9545a(BottomSheetValue.Expanded, iM23517k - f6);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9294b((DraggableAnchorsConfig) obj);
                                return Unit.f175455a;
                            }
                        });
                        int i119 = WhenMappings.f12494a[((BottomSheetValue) bottomSheetState.getAnchoredDraggableState().m9094x()).ordinal()];
                        if (i119 == 1) {
                            bottomSheetValue = BottomSheetValue.Collapsed;
                        } else {
                            if (i119 != 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            bottomSheetValue = BottomSheetValue.Expanded;
                            if (!draggableAnchorsM9047a.mo9541c(bottomSheetValue)) {
                                bottomSheetValue = BottomSheetValue.Collapsed;
                            }
                        }
                        return TuplesKt.m150704a(draggableAnchorsM9047a, bottomSheetValue);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m9293b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<BottomSheetValue>, ? extends BottomSheetValue>>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1

                    /* JADX INFO: loaded from: classes.dex */
                    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                    public /* synthetic */ class WhenMappings {

                        /* JADX INFO: renamed from: a */
                        public static final /* synthetic */ int[] f12494a;

                        static {
                            int[] iArr = new int[BottomSheetValue.values().length];
                            try {
                                iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            try {
                                iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                            } catch (NoSuchFieldError unused2) {
                            }
                            f12494a = iArr;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final Pair m9293b(long j5, long j6) {
                        BottomSheetValue bottomSheetValue;
                        final int iM23517k = Constraints.m23517k(j6);
                        final float fM23636f = IntSize.m23636f(j5);
                        final float f5 = fMo4383D1;
                        DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<BottomSheetValue>, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$1$1$newAnchors$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9294b(DraggableAnchorsConfig draggableAnchorsConfig) {
                                draggableAnchorsConfig.m9545a(BottomSheetValue.Collapsed, iM23517k - f5);
                                float f6 = fM23636f;
                                if (f6 <= 0.0f || f6 == f5) {
                                    return;
                                }
                                draggableAnchorsConfig.m9545a(BottomSheetValue.Expanded, iM23517k - f6);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9294b((DraggableAnchorsConfig) obj);
                                return Unit.f175455a;
                            }
                        });
                        int i119 = WhenMappings.f12494a[((BottomSheetValue) bottomSheetState.getAnchoredDraggableState().m9094x()).ordinal()];
                        if (i119 == 1) {
                            bottomSheetValue = BottomSheetValue.Collapsed;
                        } else {
                            if (i119 != 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            bottomSheetValue = BottomSheetValue.Expanded;
                            if (!draggableAnchorsM9047a.mo9541c(bottomSheetValue)) {
                                bottomSheetValue = BottomSheetValue.Collapsed;
                            }
                        }
                        return TuplesKt.m150704a(draggableAnchorsM9047a, bottomSheetValue);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m9293b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            Modifier modifierM9051e15 = AnchoredDraggableKt.m9051e(AnchoredDraggableKt.m9054h(modifier2, anchoredDraggableState15, orientation15, (Function2) objMo14909L2), bottomSheetState.getAnchoredDraggableState(), orientation15, z2, false, null, false, 56, null);
            if (i14 == 4) {
                z5 = true;
            } else {
                z5 = false;
            }
            zMo14911N = z5 | composerMo14944y.mo14911N(coroutineScope);
            objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14911N) {
                objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9295b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        if (bottomSheetState.getAnchoredDraggableState().m9086o().getSize() > 1) {
                            if (bottomSheetState.m9317e()) {
                                final BottomSheetState bottomSheetState2 = bottomSheetState;
                                final CoroutineScope coroutineScope2 = coroutineScope;
                                SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.1

                                    /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1, reason: invalid class name */
                                    /* JADX INFO: loaded from: classes12.dex */
                                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                    @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1", m151441f = "BottomSheetScaffold.kt", m151442l = {445}, m151443m = "invokeSuspend")
                                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                        /* JADX INFO: renamed from: l */
                                        int f12502l;

                                        /* JADX INFO: renamed from: m */
                                        final /* synthetic */ BottomSheetState f12503m;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                            super(2, continuation);
                                            this.f12503m = bottomSheetState;
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Continuation create(Object obj, Continuation continuation) {
                                            return new AnonymousClass1(this.f12503m, continuation);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object obj) {
                                            Object objF = IntrinsicsKt.m151432f();
                                            int i3 = this.f12502l;
                                            if (i3 == 0) {
                                                ResultKt.m150695b(obj);
                                                BottomSheetState bottomSheetState = this.f12503m;
                                                this.f12502l = 1;
                                                if (bottomSheetState.m9314b(this) == objF) {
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
                                        if (((Boolean) bottomSheetState2.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Expanded)).booleanValue()) {
                                            BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(bottomSheetState2, null), 3, null);
                                        }
                                        return Boolean.TRUE;
                                    }
                                }, 1, null);
                            } else {
                                final BottomSheetState bottomSheetState3 = bottomSheetState;
                                final CoroutineScope coroutineScope3 = coroutineScope;
                                SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.2

                                    /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1, reason: invalid class name */
                                    /* JADX INFO: loaded from: classes8.dex */
                                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                    @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1", m151441f = "BottomSheetScaffold.kt", m151442l = {452}, m151443m = "invokeSuspend")
                                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                        /* JADX INFO: renamed from: l */
                                        int f12506l;

                                        /* JADX INFO: renamed from: m */
                                        final /* synthetic */ BottomSheetState f12507m;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                            super(2, continuation);
                                            this.f12507m = bottomSheetState;
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Continuation create(Object obj, Continuation continuation) {
                                            return new AnonymousClass1(this.f12507m, continuation);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object obj) {
                                            Object objF = IntrinsicsKt.m151432f();
                                            int i3 = this.f12506l;
                                            if (i3 == 0) {
                                                ResultKt.m150695b(obj);
                                                BottomSheetState bottomSheetState = this.f12507m;
                                                this.f12506l = 1;
                                                if (bottomSheetState.m9313a(this) == objF) {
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
                                        if (((Boolean) bottomSheetState3.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Collapsed)).booleanValue()) {
                                            BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(bottomSheetState3, null), 3, null);
                                        }
                                        return Boolean.TRUE;
                                    }
                                }, 1, null);
                            }
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9295b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            } else {
                objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9295b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        if (bottomSheetState.getAnchoredDraggableState().m9086o().getSize() > 1) {
                            if (bottomSheetState.m9317e()) {
                                final BottomSheetState bottomSheetState2 = bottomSheetState;
                                final CoroutineScope coroutineScope2 = coroutineScope;
                                SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.1

                                    /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1, reason: invalid class name */
                                    /* JADX INFO: loaded from: classes12.dex */
                                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                    @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1", m151441f = "BottomSheetScaffold.kt", m151442l = {445}, m151443m = "invokeSuspend")
                                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                        /* JADX INFO: renamed from: l */
                                        int f12502l;

                                        /* JADX INFO: renamed from: m */
                                        final /* synthetic */ BottomSheetState f12503m;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                            super(2, continuation);
                                            this.f12503m = bottomSheetState;
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Continuation create(Object obj, Continuation continuation) {
                                            return new AnonymousClass1(this.f12503m, continuation);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object obj) {
                                            Object objF = IntrinsicsKt.m151432f();
                                            int i3 = this.f12502l;
                                            if (i3 == 0) {
                                                ResultKt.m150695b(obj);
                                                BottomSheetState bottomSheetState = this.f12503m;
                                                this.f12502l = 1;
                                                if (bottomSheetState.m9314b(this) == objF) {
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
                                        if (((Boolean) bottomSheetState2.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Expanded)).booleanValue()) {
                                            BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(bottomSheetState2, null), 3, null);
                                        }
                                        return Boolean.TRUE;
                                    }
                                }, 1, null);
                            } else {
                                final BottomSheetState bottomSheetState3 = bottomSheetState;
                                final CoroutineScope coroutineScope3 = coroutineScope;
                                SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1.2

                                    /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1, reason: invalid class name */
                                    /* JADX INFO: loaded from: classes8.dex */
                                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                    @DebugMetadata(m151440c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1", m151441f = "BottomSheetScaffold.kt", m151442l = {452}, m151443m = "invokeSuspend")
                                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                        /* JADX INFO: renamed from: l */
                                        int f12506l;

                                        /* JADX INFO: renamed from: m */
                                        final /* synthetic */ BottomSheetState f12507m;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        AnonymousClass1(BottomSheetState bottomSheetState, Continuation continuation) {
                                            super(2, continuation);
                                            this.f12507m = bottomSheetState;
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Continuation create(Object obj, Continuation continuation) {
                                            return new AnonymousClass1(this.f12507m, continuation);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object obj) {
                                            Object objF = IntrinsicsKt.m151432f();
                                            int i3 = this.f12506l;
                                            if (i3 == 0) {
                                                ResultKt.m150695b(obj);
                                                BottomSheetState bottomSheetState = this.f12507m;
                                                this.f12506l = 1;
                                                if (bottomSheetState.m9313a(this) == objF) {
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
                                        if (((Boolean) bottomSheetState3.getAnchoredDraggableState().getConfirmValueChange().invoke(BottomSheetValue.Collapsed)).booleanValue()) {
                                            BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(bottomSheetState3, null), 3, null);
                                        }
                                        return Boolean.TRUE;
                                    }
                                }, 1, null);
                            }
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9295b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            }
            int i119 = i5 >> 6;
            SurfaceKt.m10177a(SemanticsModifierKt.m21748d(modifierM9051e15, false, (Function1) objMo14909L3, 1, null), shape, j3, j4, null, f3, ComposableLambdaKt.m16516e(2055704138, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$3
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9296b(Composer composer2, int i1110) {
                    if ((i1110 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2055704138, i1110, -1, "androidx.compose.material.BottomSheet.<anonymous> (BottomSheetScaffold.kt:462)");
                    }
                    Function3 function4 = function3;
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion2);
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
                    Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                    Function2 function2M19970b = companion3.m19970b();
                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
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
                    m9296b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, ((i5 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864 | (i119 & 896) | (i119 & 7168) | ((i5 << 6) & 458752), 16);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9297b(Composer composer2, int i1110) {
                    BottomSheetScaffoldKt.m9281a(bottomSheetState, z2, shape, f3, j3, j4, f4, modifier2, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9297b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0122  */
    /* JADX WARN: Code duplicated, block: B:102:0x0126  */
    /* JADX WARN: Code duplicated, block: B:105:0x0131 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:108:0x0138  */
    /* JADX WARN: Code duplicated, block: B:111:0x013e  */
    /* JADX WARN: Code duplicated, block: B:113:0x0144  */
    /* JADX WARN: Code duplicated, block: B:116:0x014d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0152  */
    /* JADX WARN: Code duplicated, block: B:121:0x0159  */
    /* JADX WARN: Code duplicated, block: B:123:0x015d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0168 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:129:0x016f  */
    /* JADX WARN: Code duplicated, block: B:132:0x0175  */
    /* JADX WARN: Code duplicated, block: B:134:0x0179  */
    /* JADX WARN: Code duplicated, block: B:137:0x0184 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:140:0x018b  */
    /* JADX WARN: Code duplicated, block: B:143:0x0191  */
    /* JADX WARN: Code duplicated, block: B:145:0x0195  */
    /* JADX WARN: Code duplicated, block: B:148:0x01a0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:150:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:153:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:155:0x01af  */
    /* JADX WARN: Code duplicated, block: B:158:0x01ba A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:160:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:163:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:164:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:166:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:168:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:169:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:173:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:179:0x0215  */
    /* JADX WARN: Code duplicated, block: B:181:0x021c  */
    /* JADX WARN: Code duplicated, block: B:209:0x026f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:210:0x0271  */
    /* JADX WARN: Code duplicated, block: B:213:0x0278  */
    /* JADX WARN: Code duplicated, block: B:215:0x0284  */
    /* JADX WARN: Code duplicated, block: B:216:0x0286  */
    /* JADX WARN: Code duplicated, block: B:218:0x028a  */
    /* JADX WARN: Code duplicated, block: B:220:0x0292  */
    /* JADX WARN: Code duplicated, block: B:222:0x0295  */
    /* JADX WARN: Code duplicated, block: B:224:0x029e  */
    /* JADX WARN: Code duplicated, block: B:227:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:228:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:231:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:232:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:235:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:236:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:239:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:240:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:243:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:244:0x0302  */
    /* JADX WARN: Code duplicated, block: B:247:0x030a  */
    /* JADX WARN: Code duplicated, block: B:248:0x0318  */
    /* JADX WARN: Code duplicated, block: B:251:0x0320  */
    /* JADX WARN: Code duplicated, block: B:253:0x0338  */
    /* JADX WARN: Code duplicated, block: B:256:0x0346  */
    /* JADX WARN: Code duplicated, block: B:259:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:263:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:265:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0050  */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:31:0x005b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:43:0x007d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x008c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0091  */
    /* JADX WARN: Code duplicated, block: B:52:0x0095  */
    /* JADX WARN: Code duplicated, block: B:54:0x009d  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:60:0x00af  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:65:0x00be  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:75:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:80:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:89:0x0104  */
    /* JADX WARN: Code duplicated, block: B:91:0x0108  */
    /* JADX WARN: Code duplicated, block: B:94:0x0113 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:97:0x011a  */
    /* JADX INFO: renamed from: b */
    public static final void m9282b(final Function3 function3, Modifier modifier, BottomSheetScaffoldState bottomSheetScaffoldState, Function2 function2, Function3 function4, Function2 function5, int i3, boolean z2, Shape shape, float f3, long j3, long j4, float f4, long j5, long j6, final Function3 function6, Composer composer, final int i4, final int i5, final int i6) {
        int i7;
        Modifier modifier2;
        BottomSheetScaffoldState bottomSheetScaffoldStateM9291k;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        Function3 function3M9449a;
        int i13;
        int i14;
        Function2 function7;
        int i15;
        int i16;
        int iM9685b;
        int i17;
        int i18;
        boolean z3;
        int i19;
        int i20;
        int i21;
        Function2 function8;
        Shape large;
        float fM9279b;
        long jM9420n;
        long jM9434b;
        float fM9280c;
        long j7;
        long jM9409c;
        long j8;
        long j9;
        float f5;
        int i22;
        Function2 function9;
        final Function3 function10;
        final Modifier modifier3;
        final BottomSheetScaffoldState bottomSheetScaffoldState2;
        float f6;
        final long j10;
        final Function2 function11;
        final float f7;
        final Shape shape2;
        final Function2 function12;
        final int i23;
        final boolean z4;
        final long j11;
        final long j12;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i24;
        Composer composerMo14944y = composer.mo14944y(-423121424);
        if ((i6 & 1) != 0) {
            i7 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i7 = (composerMo14944y.mo14911N(function3) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        int i25 = i6 & 2;
        if (i25 == 0) {
            if ((i4 & 48) == 0) {
                modifier2 = modifier;
                i7 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            if ((i4 & 384) == 0) {
                if ((i6 & 4) == 0) {
                    bottomSheetScaffoldStateM9291k = bottomSheetScaffoldState;
                    int i26 = composerMo14944y.mo14935p(bottomSheetScaffoldStateM9291k) ? 256 : 128;
                    i7 |= i26;
                } else {
                    bottomSheetScaffoldStateM9291k = bottomSheetScaffoldState;
                }
                i7 |= i26;
            } else {
                bottomSheetScaffoldStateM9291k = bottomSheetScaffoldState;
            }
            i8 = i6 & 8;
            i9 = 1024;
            if (i8 != 0) {
                if ((i4 & 3072) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i10 = C13781a.f101803n;
                    } else {
                        i10 = 1024;
                    }
                    i7 |= i10;
                }
                i11 = i6 & 16;
                i12 = Segment.SIZE;
                if (i11 != 0) {
                    if ((i4 & 24576) == 0) {
                        function3M9449a = function4;
                        if (composerMo14944y.mo14911N(function3M9449a)) {
                            i13 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i13 = Segment.SIZE;
                        }
                        i7 |= i13;
                    }
                    i14 = i6 & 32;
                    if (i14 != 0) {
                        i7 |= 196608;
                        function7 = function5;
                    } else {
                        function7 = function5;
                        if ((i4 & 196608) == 0) {
                            if (composerMo14944y.mo14911N(function7)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i7 |= i15;
                        }
                    }
                    i16 = i6 & 64;
                    if (i16 != 0) {
                        i7 |= 1572864;
                        iM9685b = i3;
                    } else {
                        iM9685b = i3;
                        if ((i4 & 1572864) == 0) {
                            if (composerMo14944y.mo14940u(iM9685b)) {
                                i17 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i17 = 524288;
                            }
                            i7 |= i17;
                        }
                    }
                    i18 = i6 & 128;
                    if (i18 != 0) {
                        i7 |= 12582912;
                        z3 = z2;
                    } else {
                        z3 = z2;
                        if ((i4 & 12582912) == 0) {
                            if (composerMo14944y.mo14938s(z3)) {
                                i19 = 8388608;
                            } else {
                                i19 = 4194304;
                            }
                            i7 |= i19;
                        }
                    }
                    if ((i4 & 100663296) != 0) {
                        i7 |= ((i6 & 256) == 0 || !composerMo14944y.mo14935p(shape)) ? 33554432 : 67108864;
                    }
                    if ((i4 & DriveFile.MODE_READ_WRITE) != 0) {
                        i7 |= ((i6 & 512) == 0 || !composerMo14944y.mo14939t(f3)) ? DriveFile.MODE_READ_ONLY : DriveFile.MODE_WRITE_ONLY;
                    }
                    if ((i5 & 6) == 0) {
                        if ((i6 & 1024) == 0 || !composerMo14944y.mo14941v(j3)) {
                            i24 = 2;
                        } else {
                            i24 = 4;
                        }
                        i20 = i5 | i24;
                    } else {
                        i20 = i5;
                    }
                    if ((i5 & 48) != 0) {
                        i20 |= ((i6 & C13781a.f101803n) == 0 || !composerMo14944y.mo14941v(j4)) ? 16 : 32;
                    }
                    if ((i5 & 384) != 0) {
                        i20 |= ((i6 & 4096) == 0 || !composerMo14944y.mo14939t(f4)) ? 128 : 256;
                    }
                    if ((i5 & 3072) != 0) {
                        if ((i6 & Segment.SIZE) == 0 && composerMo14944y.mo14941v(j5)) {
                            i9 = C13781a.f101803n;
                        }
                        i20 |= i9;
                    }
                    if ((i5 & 24576) != 0) {
                        if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) == 0 && composerMo14944y.mo14941v(j6)) {
                            i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i20 |= i12;
                    }
                    if ((i6 & 32768) != 0) {
                        i20 |= 196608;
                    } else if ((i5 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function6)) {
                            i21 = 131072;
                        } else {
                            i21 = 65536;
                        }
                        i20 |= i21;
                    }
                    if ((i7 & 306783379) != 306783378 && (74899 & i20) == 74898 && composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14930k();
                        j10 = j4;
                        f6 = f4;
                        j9 = j5;
                        j12 = j6;
                        function10 = function3M9449a;
                        function12 = function7;
                        i23 = iM9685b;
                        modifier3 = modifier2;
                        bottomSheetScaffoldState2 = bottomSheetScaffoldStateM9291k;
                        z4 = z3;
                        function11 = function2;
                        shape2 = shape;
                        f7 = f3;
                        j11 = j3;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i4 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i25 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i6 & 4) != 0) {
                                i7 &= -897;
                                bottomSheetScaffoldStateM9291k = m9291k(null, null, composerMo14944y, 0, 3);
                            }
                            if (i8 != 0) {
                                function8 = null;
                            } else {
                                function8 = function2;
                            }
                            if (i11 != 0) {
                                function3M9449a = ComposableSingletons$BottomSheetScaffoldKt.f12797a.m9449a();
                            }
                            if (i14 != 0) {
                                function7 = null;
                            }
                            if (i16 != 0) {
                                iM9685b = FabPosition.INSTANCE.m9685b();
                            }
                            if (i18 != 0) {
                                z3 = true;
                            }
                            if ((i6 & 256) != 0) {
                                large = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getLarge();
                                i7 &= -234881025;
                            } else {
                                large = shape;
                            }
                            if ((i6 & 512) != 0) {
                                fM9279b = BottomSheetScaffoldDefaults.f12484a.m9279b();
                                i7 &= -1879048193;
                            } else {
                                fM9279b = f3;
                            }
                            if ((i6 & 1024) != 0) {
                                i20 &= -15;
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            } else {
                                jM9420n = j3;
                            }
                            if ((i6 & C13781a.f101803n) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, i20 & 14);
                                i20 &= -113;
                            } else {
                                jM9434b = j4;
                            }
                            if ((i6 & 4096) != 0) {
                                fM9280c = BottomSheetScaffoldDefaults.f12484a.m9280c();
                                i20 &= -897;
                            } else {
                                fM9280c = f4;
                            }
                            j7 = jM9420n;
                            if ((i6 & Segment.SIZE) != 0) {
                                jM9409c = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9409c();
                                i20 &= -7169;
                            } else {
                                jM9409c = j5;
                            }
                            function3M9449a = function3M9449a;
                            if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                long jM9434b2 = ColorsKt.m9434b(jM9409c, composerMo14944y, (i20 >> 9) & 14);
                                i20 &= -57345;
                                j8 = jM9434b2;
                            } else {
                                j8 = j6;
                            }
                            j9 = jM9409c;
                            f5 = fM9279b;
                            i22 = i20;
                            function9 = function8;
                        } else {
                            composerMo14944y.mo14930k();
                            if ((i6 & 4) != 0) {
                                i7 &= -897;
                            }
                            if ((i6 & 256) != 0) {
                                i7 &= -234881025;
                            }
                            if ((i6 & 512) != 0) {
                                i7 &= -1879048193;
                            }
                            if ((i6 & 1024) != 0) {
                                i20 &= -15;
                            }
                            if ((i6 & C13781a.f101803n) != 0) {
                                i20 &= -113;
                            }
                            if ((i6 & 4096) != 0) {
                                i20 &= -897;
                            }
                            if ((i6 & Segment.SIZE) != 0) {
                                i20 &= -7169;
                            }
                            if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                i20 &= -57345;
                            }
                            large = shape;
                            f5 = f3;
                            j7 = j3;
                            jM9434b = j4;
                            fM9280c = f4;
                            j9 = j5;
                            j8 = j6;
                            i22 = i20;
                            function9 = function2;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-423121424, i7, i22, "androidx.compose.material.BottomSheetScaffold (BottomSheetScaffold.kt:348)");
                        }
                        Modifier modifierM5460f = SizeKt.m5460f(modifier2, 0.0f, 1, null);
                        final BottomSheetScaffoldState bottomSheetScaffoldState3 = bottomSheetScaffoldStateM9291k;
                        final Function2 function13 = function9;
                        final Function2 function14 = function7;
                        final float f8 = fM9280c;
                        final int i27 = iM9685b;
                        final boolean z5 = z3;
                        final Shape shape3 = large;
                        final float f9 = f5;
                        final long j13 = j7;
                        final long j14 = jM9434b;
                        final Function3 function15 = function3M9449a;
                        Function2<Composer, Integer, Unit> function16 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9298b(Composer composer2, int i28) {
                                if ((i28 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-131096268, i28, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous> (BottomSheetScaffold.kt:355)");
                                }
                                BottomSheetState bottomSheetState = bottomSheetScaffoldState3.getBottomSheetState();
                                Function2 function17 = function13;
                                final Function3 function18 = function6;
                                final float f10 = f8;
                                ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(1143451324, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9299b(Composer composer3, int i29) {
                                        if ((i29 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(1143451324, i29, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:357)");
                                        }
                                        function18.invoke(PaddingKt.m5387e(0.0f, 0.0f, 0.0f, f10, 7, null), composer3, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9299b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                                final boolean z6 = z5;
                                final BottomSheetScaffoldState bottomSheetScaffoldState4 = bottomSheetScaffoldState3;
                                final float f11 = f8;
                                final Shape shape4 = shape3;
                                final float f12 = f9;
                                final long j15 = j13;
                                final long j16 = j14;
                                final Function3 function19 = function3;
                                ComposableLambda composableLambdaM16516e2 = ComposableLambdaKt.m16516e(1856649243, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9300b(Composer composer3, int i29) {
                                        Modifier modifierM19235b;
                                        if ((i29 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(1856649243, i29, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:359)");
                                        }
                                        if (z6) {
                                            composer3.mo14936q(981693420);
                                            Modifier.Companion companion = Modifier.INSTANCE;
                                            boolean zMo14935p = composer3.mo14935p(bottomSheetScaffoldState4.getBottomSheetState().getAnchoredDraggableState());
                                            BottomSheetScaffoldState bottomSheetScaffoldState5 = bottomSheetScaffoldState4;
                                            Object objMo14909L = composer3.mo14909L();
                                            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                                objMo14909L = BottomSheetScaffoldKt.m9284d(bottomSheetScaffoldState5.getBottomSheetState().getAnchoredDraggableState(), Orientation.Vertical);
                                                composer3.mo14902E(objMo14909L);
                                            }
                                            modifierM19235b = NestedScrollModifierKt.m19235b(companion, (NestedScrollConnection) objMo14909L, null, 2, null);
                                            composer3.mo14933n();
                                        } else {
                                            composer3.mo14936q(447326218);
                                            composer3.mo14933n();
                                            modifierM19235b = Modifier.INSTANCE;
                                        }
                                        BottomSheetScaffoldKt.m9281a(bottomSheetScaffoldState4.getBottomSheetState(), z6, shape4, f12, j15, j16, f11, SizeKt.m5468n(SizeKt.m5462h(modifierM19235b, 0.0f, 1, null), f11, 0.0f, 2, null), function19, composer3, 0, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9300b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                                Function2 function20 = function14;
                                final Function3 function21 = function15;
                                final BottomSheetScaffoldState bottomSheetScaffoldState5 = bottomSheetScaffoldState3;
                                ComposableLambda composableLambdaM16516e3 = ComposableLambdaKt.m16516e(-1011922215, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9301b(Composer composer3, int i29) {
                                        if ((i29 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1011922215, i29, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:386)");
                                        }
                                        function21.invoke(bottomSheetScaffoldState5.getSnackbarHostState(), composer3, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9301b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                                float f13 = f8;
                                boolean zMo14935p = composer2.mo14935p(bottomSheetScaffoldState3);
                                final BottomSheetScaffoldState bottomSheetScaffoldState6 = bottomSheetScaffoldState3;
                                Object objMo14909L = composer2.mo14909L();
                                if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                    objMo14909L = new Function0<Float>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1$4$1
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Float invoke() {
                                            return Float.valueOf(bottomSheetScaffoldState6.getBottomSheetState().m9318f());
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L);
                                }
                                BottomSheetScaffoldKt.m9283c(function17, composableLambdaM16516e, composableLambdaM16516e2, function20, composableLambdaM16516e3, f13, (Function0) objMo14909L, i27, bottomSheetState, composer2, 25008);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9298b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        };
                        Function2 function17 = function9;
                        float f10 = f5;
                        int i28 = i22 >> 3;
                        SurfaceKt.m10177a(modifierM5460f, null, j9, j8, null, 0.0f, ComposableLambdaKt.m16516e(-131096268, true, function16, composerMo14944y, 54), composerMo14944y, (i28 & 7168) | (i28 & 896) | 1572864, 50);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function10 = function3M9449a;
                        modifier3 = modifier2;
                        bottomSheetScaffoldState2 = bottomSheetScaffoldStateM9291k;
                        f6 = fM9280c;
                        j10 = jM9434b;
                        function11 = function17;
                        f7 = f10;
                        shape2 = large;
                        function12 = function7;
                        i23 = iM9685b;
                        z4 = z3;
                        j11 = j7;
                        j12 = j8;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final float f11 = f6;
                        final long j15 = j9;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9303b(Composer composer2, int i29) {
                                BottomSheetScaffoldKt.m9282b(function3, modifier3, bottomSheetScaffoldState2, function11, function10, function12, i23, z4, shape2, f7, j11, j10, f11, j15, j12, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9303b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i7 |= 24576;
                function3M9449a = function4;
                i14 = i6 & 32;
                if (i14 != 0) {
                    i7 |= 196608;
                    function7 = function5;
                } else {
                    function7 = function5;
                    if ((i4 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function7)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i7 |= i15;
                    }
                }
                i16 = i6 & 64;
                if (i16 != 0) {
                    i7 |= 1572864;
                    iM9685b = i3;
                } else {
                    iM9685b = i3;
                    if ((i4 & 1572864) == 0) {
                        if (composerMo14944y.mo14940u(iM9685b)) {
                            i17 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i17 = 524288;
                        }
                        i7 |= i17;
                    }
                }
                i18 = i6 & 128;
                if (i18 != 0) {
                    i7 |= 12582912;
                    z3 = z2;
                } else {
                    z3 = z2;
                    if ((i4 & 12582912) == 0) {
                        if (composerMo14944y.mo14938s(z3)) {
                            i19 = 8388608;
                        } else {
                            i19 = 4194304;
                        }
                        i7 |= i19;
                    }
                }
                if ((i4 & 100663296) != 0) {
                    i7 |= ((i6 & 256) == 0 || !composerMo14944y.mo14935p(shape)) ? 33554432 : 67108864;
                }
                if ((i4 & DriveFile.MODE_READ_WRITE) != 0) {
                    i7 |= ((i6 & 512) == 0 || !composerMo14944y.mo14939t(f3)) ? DriveFile.MODE_READ_ONLY : DriveFile.MODE_WRITE_ONLY;
                }
                if ((i5 & 6) == 0) {
                    if ((i6 & 1024) == 0) {
                        i24 = 2;
                    } else {
                        i24 = 2;
                    }
                    i20 = i5 | i24;
                } else {
                    i20 = i5;
                }
                if ((i5 & 48) != 0) {
                    i20 |= ((i6 & C13781a.f101803n) == 0 || !composerMo14944y.mo14941v(j4)) ? 16 : 32;
                }
                if ((i5 & 384) != 0) {
                    i20 |= ((i6 & 4096) == 0 || !composerMo14944y.mo14939t(f4)) ? 128 : 256;
                }
                if ((i5 & 3072) != 0) {
                    if ((i6 & Segment.SIZE) == 0) {
                        i9 = C13781a.f101803n;
                    }
                    i20 |= i9;
                }
                if ((i5 & 24576) != 0) {
                    if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                        i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i20 |= i12;
                }
                if ((i6 & 32768) != 0) {
                    i20 |= 196608;
                } else if ((i5 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function6)) {
                        i21 = 131072;
                    } else {
                        i21 = 65536;
                    }
                    i20 |= i21;
                }
                if ((i7 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i25 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i6 & 4) != 0) {
                            i7 &= -897;
                            bottomSheetScaffoldStateM9291k = m9291k(null, null, composerMo14944y, 0, 3);
                        }
                        if (i8 != 0) {
                            function8 = null;
                        } else {
                            function8 = function2;
                        }
                        if (i11 != 0) {
                            function3M9449a = ComposableSingletons$BottomSheetScaffoldKt.f12797a.m9449a();
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            iM9685b = FabPosition.INSTANCE.m9685b();
                        }
                        if (i18 != 0) {
                            z3 = true;
                        }
                        if ((i6 & 256) != 0) {
                            large = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getLarge();
                            i7 &= -234881025;
                        } else {
                            large = shape;
                        }
                        if ((i6 & 512) != 0) {
                            fM9279b = BottomSheetScaffoldDefaults.f12484a.m9279b();
                            i7 &= -1879048193;
                        } else {
                            fM9279b = f3;
                        }
                        if ((i6 & 1024) != 0) {
                            i20 &= -15;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i6 & C13781a.f101803n) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, i20 & 14);
                            i20 &= -113;
                        } else {
                            jM9434b = j4;
                        }
                        if ((i6 & 4096) != 0) {
                            fM9280c = BottomSheetScaffoldDefaults.f12484a.m9280c();
                            i20 &= -897;
                        } else {
                            fM9280c = f4;
                        }
                        j7 = jM9420n;
                        if ((i6 & Segment.SIZE) != 0) {
                            jM9409c = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9409c();
                            i20 &= -7169;
                        } else {
                            jM9409c = j5;
                        }
                        function3M9449a = function3M9449a;
                        if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            long jM9434b3 = ColorsKt.m9434b(jM9409c, composerMo14944y, (i20 >> 9) & 14);
                            i20 &= -57345;
                            j8 = jM9434b3;
                        } else {
                            j8 = j6;
                        }
                        j9 = jM9409c;
                        f5 = fM9279b;
                        i22 = i20;
                        function9 = function8;
                    } else {
                        if (i25 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i6 & 4) != 0) {
                            i7 &= -897;
                            bottomSheetScaffoldStateM9291k = m9291k(null, null, composerMo14944y, 0, 3);
                        }
                        if (i8 != 0) {
                            function8 = null;
                        } else {
                            function8 = function2;
                        }
                        if (i11 != 0) {
                            function3M9449a = ComposableSingletons$BottomSheetScaffoldKt.f12797a.m9449a();
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            iM9685b = FabPosition.INSTANCE.m9685b();
                        }
                        if (i18 != 0) {
                            z3 = true;
                        }
                        if ((i6 & 256) != 0) {
                            large = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getLarge();
                            i7 &= -234881025;
                        } else {
                            large = shape;
                        }
                        if ((i6 & 512) != 0) {
                            fM9279b = BottomSheetScaffoldDefaults.f12484a.m9279b();
                            i7 &= -1879048193;
                        } else {
                            fM9279b = f3;
                        }
                        if ((i6 & 1024) != 0) {
                            i20 &= -15;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i6 & C13781a.f101803n) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, i20 & 14);
                            i20 &= -113;
                        } else {
                            jM9434b = j4;
                        }
                        if ((i6 & 4096) != 0) {
                            fM9280c = BottomSheetScaffoldDefaults.f12484a.m9280c();
                            i20 &= -897;
                        } else {
                            fM9280c = f4;
                        }
                        j7 = jM9420n;
                        if ((i6 & Segment.SIZE) != 0) {
                            jM9409c = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9409c();
                            i20 &= -7169;
                        } else {
                            jM9409c = j5;
                        }
                        function3M9449a = function3M9449a;
                        if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            long jM9434b4 = ColorsKt.m9434b(jM9409c, composerMo14944y, (i20 >> 9) & 14);
                            i20 &= -57345;
                            j8 = jM9434b4;
                        } else {
                            j8 = j6;
                        }
                        j9 = jM9409c;
                        f5 = fM9279b;
                        i22 = i20;
                        function9 = function8;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-423121424, i7, i22, "androidx.compose.material.BottomSheetScaffold (BottomSheetScaffold.kt:348)");
                    }
                    Modifier modifierM5460f2 = SizeKt.m5460f(modifier2, 0.0f, 1, null);
                    final BottomSheetScaffoldState bottomSheetScaffoldState4 = bottomSheetScaffoldStateM9291k;
                    final Function2 function18 = function9;
                    final Function2 function19 = function7;
                    final float f12 = fM9280c;
                    final int i29 = iM9685b;
                    final boolean z6 = z3;
                    final Shape shape4 = large;
                    final float f13 = f5;
                    final long j16 = j7;
                    final long j17 = jM9434b;
                    final Function3 function110 = function3M9449a;
                    Function2<Composer, Integer, Unit> function111 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9298b(Composer composer2, int i210) {
                            if ((i210 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-131096268, i210, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous> (BottomSheetScaffold.kt:355)");
                            }
                            BottomSheetState bottomSheetState = bottomSheetScaffoldState4.getBottomSheetState();
                            Function2 function112 = function18;
                            final Function3 function113 = function6;
                            final float f14 = f12;
                            ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(1143451324, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9299b(Composer composer3, int i211) {
                                    if ((i211 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1143451324, i211, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:357)");
                                    }
                                    function113.invoke(PaddingKt.m5387e(0.0f, 0.0f, 0.0f, f14, 7, null), composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9299b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            final boolean z7 = z6;
                            final BottomSheetScaffoldState bottomSheetScaffoldState5 = bottomSheetScaffoldState4;
                            final float f15 = f12;
                            final Shape shape5 = shape4;
                            final float f16 = f13;
                            final long j18 = j16;
                            final long j19 = j17;
                            final Function3 function114 = function3;
                            ComposableLambda composableLambdaM16516e2 = ComposableLambdaKt.m16516e(1856649243, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9300b(Composer composer3, int i211) {
                                    Modifier modifierM19235b;
                                    if ((i211 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1856649243, i211, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:359)");
                                    }
                                    if (z7) {
                                        composer3.mo14936q(981693420);
                                        Modifier.Companion companion = Modifier.INSTANCE;
                                        boolean zMo14935p = composer3.mo14935p(bottomSheetScaffoldState5.getBottomSheetState().getAnchoredDraggableState());
                                        BottomSheetScaffoldState bottomSheetScaffoldState6 = bottomSheetScaffoldState5;
                                        Object objMo14909L = composer3.mo14909L();
                                        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                            objMo14909L = BottomSheetScaffoldKt.m9284d(bottomSheetScaffoldState6.getBottomSheetState().getAnchoredDraggableState(), Orientation.Vertical);
                                            composer3.mo14902E(objMo14909L);
                                        }
                                        modifierM19235b = NestedScrollModifierKt.m19235b(companion, (NestedScrollConnection) objMo14909L, null, 2, null);
                                        composer3.mo14933n();
                                    } else {
                                        composer3.mo14936q(447326218);
                                        composer3.mo14933n();
                                        modifierM19235b = Modifier.INSTANCE;
                                    }
                                    BottomSheetScaffoldKt.m9281a(bottomSheetScaffoldState5.getBottomSheetState(), z7, shape5, f16, j18, j19, f15, SizeKt.m5468n(SizeKt.m5462h(modifierM19235b, 0.0f, 1, null), f15, 0.0f, 2, null), function114, composer3, 0, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9300b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            Function2 function20 = function19;
                            final Function3 function21 = function110;
                            final BottomSheetScaffoldState bottomSheetScaffoldState6 = bottomSheetScaffoldState4;
                            ComposableLambda composableLambdaM16516e3 = ComposableLambdaKt.m16516e(-1011922215, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9301b(Composer composer3, int i211) {
                                    if ((i211 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1011922215, i211, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:386)");
                                    }
                                    function21.invoke(bottomSheetScaffoldState6.getSnackbarHostState(), composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9301b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            float f17 = f12;
                            boolean zMo14935p = composer2.mo14935p(bottomSheetScaffoldState4);
                            final BottomSheetScaffoldState bottomSheetScaffoldState7 = bottomSheetScaffoldState4;
                            Object objMo14909L = composer2.mo14909L();
                            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new Function0<Float>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1$4$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Float invoke() {
                                        return Float.valueOf(bottomSheetScaffoldState7.getBottomSheetState().m9318f());
                                    }
                                };
                                composer2.mo14902E(objMo14909L);
                            }
                            BottomSheetScaffoldKt.m9283c(function112, composableLambdaM16516e, composableLambdaM16516e2, function20, composableLambdaM16516e3, f17, (Function0) objMo14909L, i29, bottomSheetState, composer2, 25008);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9298b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    };
                    Function2 function112 = function9;
                    float f14 = f5;
                    int i210 = i22 >> 3;
                    SurfaceKt.m10177a(modifierM5460f2, null, j9, j8, null, 0.0f, ComposableLambdaKt.m16516e(-131096268, true, function111, composerMo14944y, 54), composerMo14944y, (i210 & 7168) | (i210 & 896) | 1572864, 50);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function10 = function3M9449a;
                    modifier3 = modifier2;
                    bottomSheetScaffoldState2 = bottomSheetScaffoldStateM9291k;
                    f6 = fM9280c;
                    j10 = jM9434b;
                    function11 = function112;
                    f7 = f14;
                    shape2 = large;
                    function12 = function7;
                    i23 = iM9685b;
                    z4 = z3;
                    j11 = j7;
                    j12 = j8;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i25 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i6 & 4) != 0) {
                            i7 &= -897;
                            bottomSheetScaffoldStateM9291k = m9291k(null, null, composerMo14944y, 0, 3);
                        }
                        if (i8 != 0) {
                            function8 = null;
                        } else {
                            function8 = function2;
                        }
                        if (i11 != 0) {
                            function3M9449a = ComposableSingletons$BottomSheetScaffoldKt.f12797a.m9449a();
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            iM9685b = FabPosition.INSTANCE.m9685b();
                        }
                        if (i18 != 0) {
                            z3 = true;
                        }
                        if ((i6 & 256) != 0) {
                            large = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getLarge();
                            i7 &= -234881025;
                        } else {
                            large = shape;
                        }
                        if ((i6 & 512) != 0) {
                            fM9279b = BottomSheetScaffoldDefaults.f12484a.m9279b();
                            i7 &= -1879048193;
                        } else {
                            fM9279b = f3;
                        }
                        if ((i6 & 1024) != 0) {
                            i20 &= -15;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i6 & C13781a.f101803n) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, i20 & 14);
                            i20 &= -113;
                        } else {
                            jM9434b = j4;
                        }
                        if ((i6 & 4096) != 0) {
                            fM9280c = BottomSheetScaffoldDefaults.f12484a.m9280c();
                            i20 &= -897;
                        } else {
                            fM9280c = f4;
                        }
                        j7 = jM9420n;
                        if ((i6 & Segment.SIZE) != 0) {
                            jM9409c = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9409c();
                            i20 &= -7169;
                        } else {
                            jM9409c = j5;
                        }
                        function3M9449a = function3M9449a;
                        if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            long jM9434b5 = ColorsKt.m9434b(jM9409c, composerMo14944y, (i20 >> 9) & 14);
                            i20 &= -57345;
                            j8 = jM9434b5;
                        } else {
                            j8 = j6;
                        }
                        j9 = jM9409c;
                        f5 = fM9279b;
                        i22 = i20;
                        function9 = function8;
                    } else {
                        if (i25 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i6 & 4) != 0) {
                            i7 &= -897;
                            bottomSheetScaffoldStateM9291k = m9291k(null, null, composerMo14944y, 0, 3);
                        }
                        if (i8 != 0) {
                            function8 = null;
                        } else {
                            function8 = function2;
                        }
                        if (i11 != 0) {
                            function3M9449a = ComposableSingletons$BottomSheetScaffoldKt.f12797a.m9449a();
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            iM9685b = FabPosition.INSTANCE.m9685b();
                        }
                        if (i18 != 0) {
                            z3 = true;
                        }
                        if ((i6 & 256) != 0) {
                            large = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getLarge();
                            i7 &= -234881025;
                        } else {
                            large = shape;
                        }
                        if ((i6 & 512) != 0) {
                            fM9279b = BottomSheetScaffoldDefaults.f12484a.m9279b();
                            i7 &= -1879048193;
                        } else {
                            fM9279b = f3;
                        }
                        if ((i6 & 1024) != 0) {
                            i20 &= -15;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i6 & C13781a.f101803n) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, i20 & 14);
                            i20 &= -113;
                        } else {
                            jM9434b = j4;
                        }
                        if ((i6 & 4096) != 0) {
                            fM9280c = BottomSheetScaffoldDefaults.f12484a.m9280c();
                            i20 &= -897;
                        } else {
                            fM9280c = f4;
                        }
                        j7 = jM9420n;
                        if ((i6 & Segment.SIZE) != 0) {
                            jM9409c = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9409c();
                            i20 &= -7169;
                        } else {
                            jM9409c = j5;
                        }
                        function3M9449a = function3M9449a;
                        if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            long jM9434b6 = ColorsKt.m9434b(jM9409c, composerMo14944y, (i20 >> 9) & 14);
                            i20 &= -57345;
                            j8 = jM9434b6;
                        } else {
                            j8 = j6;
                        }
                        j9 = jM9409c;
                        f5 = fM9279b;
                        i22 = i20;
                        function9 = function8;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-423121424, i7, i22, "androidx.compose.material.BottomSheetScaffold (BottomSheetScaffold.kt:348)");
                    }
                    Modifier modifierM5460f3 = SizeKt.m5460f(modifier2, 0.0f, 1, null);
                    final BottomSheetScaffoldState bottomSheetScaffoldState5 = bottomSheetScaffoldStateM9291k;
                    final Function2 function113 = function9;
                    final Function2 function114 = function7;
                    final float f15 = fM9280c;
                    final int i211 = iM9685b;
                    final boolean z7 = z3;
                    final Shape shape5 = large;
                    final float f16 = f5;
                    final long j18 = j7;
                    final long j19 = jM9434b;
                    final Function3 function115 = function3M9449a;
                    Function2<Composer, Integer, Unit> function116 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9298b(Composer composer2, int i212) {
                            if ((i212 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-131096268, i212, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous> (BottomSheetScaffold.kt:355)");
                            }
                            BottomSheetState bottomSheetState = bottomSheetScaffoldState5.getBottomSheetState();
                            Function2 function117 = function113;
                            final Function3 function118 = function6;
                            final float f17 = f15;
                            ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(1143451324, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9299b(Composer composer3, int i213) {
                                    if ((i213 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1143451324, i213, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:357)");
                                    }
                                    function118.invoke(PaddingKt.m5387e(0.0f, 0.0f, 0.0f, f17, 7, null), composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9299b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            final boolean z8 = z7;
                            final BottomSheetScaffoldState bottomSheetScaffoldState6 = bottomSheetScaffoldState5;
                            final float f18 = f15;
                            final Shape shape6 = shape5;
                            final float f19 = f16;
                            final long j110 = j18;
                            final long j111 = j19;
                            final Function3 function119 = function3;
                            ComposableLambda composableLambdaM16516e2 = ComposableLambdaKt.m16516e(1856649243, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9300b(Composer composer3, int i213) {
                                    Modifier modifierM19235b;
                                    if ((i213 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1856649243, i213, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:359)");
                                    }
                                    if (z8) {
                                        composer3.mo14936q(981693420);
                                        Modifier.Companion companion = Modifier.INSTANCE;
                                        boolean zMo14935p = composer3.mo14935p(bottomSheetScaffoldState6.getBottomSheetState().getAnchoredDraggableState());
                                        BottomSheetScaffoldState bottomSheetScaffoldState7 = bottomSheetScaffoldState6;
                                        Object objMo14909L = composer3.mo14909L();
                                        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                            objMo14909L = BottomSheetScaffoldKt.m9284d(bottomSheetScaffoldState7.getBottomSheetState().getAnchoredDraggableState(), Orientation.Vertical);
                                            composer3.mo14902E(objMo14909L);
                                        }
                                        modifierM19235b = NestedScrollModifierKt.m19235b(companion, (NestedScrollConnection) objMo14909L, null, 2, null);
                                        composer3.mo14933n();
                                    } else {
                                        composer3.mo14936q(447326218);
                                        composer3.mo14933n();
                                        modifierM19235b = Modifier.INSTANCE;
                                    }
                                    BottomSheetScaffoldKt.m9281a(bottomSheetScaffoldState6.getBottomSheetState(), z8, shape6, f19, j110, j111, f18, SizeKt.m5468n(SizeKt.m5462h(modifierM19235b, 0.0f, 1, null), f18, 0.0f, 2, null), function119, composer3, 0, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9300b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            Function2 function20 = function114;
                            final Function3 function21 = function115;
                            final BottomSheetScaffoldState bottomSheetScaffoldState7 = bottomSheetScaffoldState5;
                            ComposableLambda composableLambdaM16516e3 = ComposableLambdaKt.m16516e(-1011922215, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9301b(Composer composer3, int i213) {
                                    if ((i213 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1011922215, i213, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:386)");
                                    }
                                    function21.invoke(bottomSheetScaffoldState7.getSnackbarHostState(), composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9301b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            float f110 = f15;
                            boolean zMo14935p = composer2.mo14935p(bottomSheetScaffoldState5);
                            final BottomSheetScaffoldState bottomSheetScaffoldState8 = bottomSheetScaffoldState5;
                            Object objMo14909L = composer2.mo14909L();
                            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new Function0<Float>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1$4$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Float invoke() {
                                        return Float.valueOf(bottomSheetScaffoldState8.getBottomSheetState().m9318f());
                                    }
                                };
                                composer2.mo14902E(objMo14909L);
                            }
                            BottomSheetScaffoldKt.m9283c(function117, composableLambdaM16516e, composableLambdaM16516e2, function20, composableLambdaM16516e3, f110, (Function0) objMo14909L, i211, bottomSheetState, composer2, 25008);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9298b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    };
                    Function2 function117 = function9;
                    float f17 = f5;
                    int i212 = i22 >> 3;
                    SurfaceKt.m10177a(modifierM5460f3, null, j9, j8, null, 0.0f, ComposableLambdaKt.m16516e(-131096268, true, function116, composerMo14944y, 54), composerMo14944y, (i212 & 7168) | (i212 & 896) | 1572864, 50);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function10 = function3M9449a;
                    modifier3 = modifier2;
                    bottomSheetScaffoldState2 = bottomSheetScaffoldStateM9291k;
                    f6 = fM9280c;
                    j10 = jM9434b;
                    function11 = function117;
                    f7 = f17;
                    shape2 = large;
                    function12 = function7;
                    i23 = iM9685b;
                    z4 = z3;
                    j11 = j7;
                    j12 = j8;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final float f18 = f6;
                    final long j110 = j9;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9303b(Composer composer2, int i213) {
                            BottomSheetScaffoldKt.m9282b(function3, modifier3, bottomSheetScaffoldState2, function11, function10, function12, i23, z4, shape2, f7, j11, j10, f18, j110, j12, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9303b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 3072;
            i11 = i6 & 16;
            i12 = Segment.SIZE;
            if (i11 != 0) {
                if ((i4 & 24576) == 0) {
                    function3M9449a = function4;
                    if (composerMo14944y.mo14911N(function3M9449a)) {
                        i13 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i13 = Segment.SIZE;
                    }
                    i7 |= i13;
                }
                i14 = i6 & 32;
                if (i14 != 0) {
                    i7 |= 196608;
                    function7 = function5;
                } else {
                    function7 = function5;
                    if ((i4 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function7)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i7 |= i15;
                    }
                }
                i16 = i6 & 64;
                if (i16 != 0) {
                    i7 |= 1572864;
                    iM9685b = i3;
                } else {
                    iM9685b = i3;
                    if ((i4 & 1572864) == 0) {
                        if (composerMo14944y.mo14940u(iM9685b)) {
                            i17 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i17 = 524288;
                        }
                        i7 |= i17;
                    }
                }
                i18 = i6 & 128;
                if (i18 != 0) {
                    i7 |= 12582912;
                    z3 = z2;
                } else {
                    z3 = z2;
                    if ((i4 & 12582912) == 0) {
                        if (composerMo14944y.mo14938s(z3)) {
                            i19 = 8388608;
                        } else {
                            i19 = 4194304;
                        }
                        i7 |= i19;
                    }
                }
                if ((i4 & 100663296) != 0) {
                    i7 |= ((i6 & 256) == 0 || !composerMo14944y.mo14935p(shape)) ? 33554432 : 67108864;
                }
                if ((i4 & DriveFile.MODE_READ_WRITE) != 0) {
                    i7 |= ((i6 & 512) == 0 || !composerMo14944y.mo14939t(f3)) ? DriveFile.MODE_READ_ONLY : DriveFile.MODE_WRITE_ONLY;
                }
                if ((i5 & 6) == 0) {
                    if ((i6 & 1024) == 0) {
                        i24 = 2;
                    } else {
                        i24 = 2;
                    }
                    i20 = i5 | i24;
                } else {
                    i20 = i5;
                }
                if ((i5 & 48) != 0) {
                    i20 |= ((i6 & C13781a.f101803n) == 0 || !composerMo14944y.mo14941v(j4)) ? 16 : 32;
                }
                if ((i5 & 384) != 0) {
                    i20 |= ((i6 & 4096) == 0 || !composerMo14944y.mo14939t(f4)) ? 128 : 256;
                }
                if ((i5 & 3072) != 0) {
                    if ((i6 & Segment.SIZE) == 0) {
                        i9 = C13781a.f101803n;
                    }
                    i20 |= i9;
                }
                if ((i5 & 24576) != 0) {
                    if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                        i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i20 |= i12;
                }
                if ((i6 & 32768) != 0) {
                    i20 |= 196608;
                } else if ((i5 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function6)) {
                        i21 = 131072;
                    } else {
                        i21 = 65536;
                    }
                    i20 |= i21;
                }
                if ((i7 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i25 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i6 & 4) != 0) {
                            i7 &= -897;
                            bottomSheetScaffoldStateM9291k = m9291k(null, null, composerMo14944y, 0, 3);
                        }
                        if (i8 != 0) {
                            function8 = null;
                        } else {
                            function8 = function2;
                        }
                        if (i11 != 0) {
                            function3M9449a = ComposableSingletons$BottomSheetScaffoldKt.f12797a.m9449a();
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            iM9685b = FabPosition.INSTANCE.m9685b();
                        }
                        if (i18 != 0) {
                            z3 = true;
                        }
                        if ((i6 & 256) != 0) {
                            large = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getLarge();
                            i7 &= -234881025;
                        } else {
                            large = shape;
                        }
                        if ((i6 & 512) != 0) {
                            fM9279b = BottomSheetScaffoldDefaults.f12484a.m9279b();
                            i7 &= -1879048193;
                        } else {
                            fM9279b = f3;
                        }
                        if ((i6 & 1024) != 0) {
                            i20 &= -15;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i6 & C13781a.f101803n) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, i20 & 14);
                            i20 &= -113;
                        } else {
                            jM9434b = j4;
                        }
                        if ((i6 & 4096) != 0) {
                            fM9280c = BottomSheetScaffoldDefaults.f12484a.m9280c();
                            i20 &= -897;
                        } else {
                            fM9280c = f4;
                        }
                        j7 = jM9420n;
                        if ((i6 & Segment.SIZE) != 0) {
                            jM9409c = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9409c();
                            i20 &= -7169;
                        } else {
                            jM9409c = j5;
                        }
                        function3M9449a = function3M9449a;
                        if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            long jM9434b7 = ColorsKt.m9434b(jM9409c, composerMo14944y, (i20 >> 9) & 14);
                            i20 &= -57345;
                            j8 = jM9434b7;
                        } else {
                            j8 = j6;
                        }
                        j9 = jM9409c;
                        f5 = fM9279b;
                        i22 = i20;
                        function9 = function8;
                    } else {
                        if (i25 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i6 & 4) != 0) {
                            i7 &= -897;
                            bottomSheetScaffoldStateM9291k = m9291k(null, null, composerMo14944y, 0, 3);
                        }
                        if (i8 != 0) {
                            function8 = null;
                        } else {
                            function8 = function2;
                        }
                        if (i11 != 0) {
                            function3M9449a = ComposableSingletons$BottomSheetScaffoldKt.f12797a.m9449a();
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            iM9685b = FabPosition.INSTANCE.m9685b();
                        }
                        if (i18 != 0) {
                            z3 = true;
                        }
                        if ((i6 & 256) != 0) {
                            large = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getLarge();
                            i7 &= -234881025;
                        } else {
                            large = shape;
                        }
                        if ((i6 & 512) != 0) {
                            fM9279b = BottomSheetScaffoldDefaults.f12484a.m9279b();
                            i7 &= -1879048193;
                        } else {
                            fM9279b = f3;
                        }
                        if ((i6 & 1024) != 0) {
                            i20 &= -15;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i6 & C13781a.f101803n) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, i20 & 14);
                            i20 &= -113;
                        } else {
                            jM9434b = j4;
                        }
                        if ((i6 & 4096) != 0) {
                            fM9280c = BottomSheetScaffoldDefaults.f12484a.m9280c();
                            i20 &= -897;
                        } else {
                            fM9280c = f4;
                        }
                        j7 = jM9420n;
                        if ((i6 & Segment.SIZE) != 0) {
                            jM9409c = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9409c();
                            i20 &= -7169;
                        } else {
                            jM9409c = j5;
                        }
                        function3M9449a = function3M9449a;
                        if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            long jM9434b8 = ColorsKt.m9434b(jM9409c, composerMo14944y, (i20 >> 9) & 14);
                            i20 &= -57345;
                            j8 = jM9434b8;
                        } else {
                            j8 = j6;
                        }
                        j9 = jM9409c;
                        f5 = fM9279b;
                        i22 = i20;
                        function9 = function8;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-423121424, i7, i22, "androidx.compose.material.BottomSheetScaffold (BottomSheetScaffold.kt:348)");
                    }
                    Modifier modifierM5460f4 = SizeKt.m5460f(modifier2, 0.0f, 1, null);
                    final BottomSheetScaffoldState bottomSheetScaffoldState6 = bottomSheetScaffoldStateM9291k;
                    final Function2 function118 = function9;
                    final Function2 function119 = function7;
                    final float f19 = fM9280c;
                    final int i213 = iM9685b;
                    final boolean z8 = z3;
                    final Shape shape6 = large;
                    final float f110 = f5;
                    final long j111 = j7;
                    final long j112 = jM9434b;
                    final Function3 function1110 = function3M9449a;
                    Function2<Composer, Integer, Unit> function1111 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9298b(Composer composer2, int i214) {
                            if ((i214 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-131096268, i214, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous> (BottomSheetScaffold.kt:355)");
                            }
                            BottomSheetState bottomSheetState = bottomSheetScaffoldState6.getBottomSheetState();
                            Function2 function1112 = function118;
                            final Function3 function1113 = function6;
                            final float f111 = f19;
                            ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(1143451324, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9299b(Composer composer3, int i215) {
                                    if ((i215 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1143451324, i215, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:357)");
                                    }
                                    function1113.invoke(PaddingKt.m5387e(0.0f, 0.0f, 0.0f, f111, 7, null), composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9299b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            final boolean z9 = z8;
                            final BottomSheetScaffoldState bottomSheetScaffoldState7 = bottomSheetScaffoldState6;
                            final float f112 = f19;
                            final Shape shape7 = shape6;
                            final float f113 = f110;
                            final long j113 = j111;
                            final long j114 = j112;
                            final Function3 function1114 = function3;
                            ComposableLambda composableLambdaM16516e2 = ComposableLambdaKt.m16516e(1856649243, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9300b(Composer composer3, int i215) {
                                    Modifier modifierM19235b;
                                    if ((i215 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1856649243, i215, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:359)");
                                    }
                                    if (z9) {
                                        composer3.mo14936q(981693420);
                                        Modifier.Companion companion = Modifier.INSTANCE;
                                        boolean zMo14935p = composer3.mo14935p(bottomSheetScaffoldState7.getBottomSheetState().getAnchoredDraggableState());
                                        BottomSheetScaffoldState bottomSheetScaffoldState8 = bottomSheetScaffoldState7;
                                        Object objMo14909L = composer3.mo14909L();
                                        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                            objMo14909L = BottomSheetScaffoldKt.m9284d(bottomSheetScaffoldState8.getBottomSheetState().getAnchoredDraggableState(), Orientation.Vertical);
                                            composer3.mo14902E(objMo14909L);
                                        }
                                        modifierM19235b = NestedScrollModifierKt.m19235b(companion, (NestedScrollConnection) objMo14909L, null, 2, null);
                                        composer3.mo14933n();
                                    } else {
                                        composer3.mo14936q(447326218);
                                        composer3.mo14933n();
                                        modifierM19235b = Modifier.INSTANCE;
                                    }
                                    BottomSheetScaffoldKt.m9281a(bottomSheetScaffoldState7.getBottomSheetState(), z9, shape7, f113, j113, j114, f112, SizeKt.m5468n(SizeKt.m5462h(modifierM19235b, 0.0f, 1, null), f112, 0.0f, 2, null), function1114, composer3, 0, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9300b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            Function2 function20 = function119;
                            final Function3 function21 = function1110;
                            final BottomSheetScaffoldState bottomSheetScaffoldState8 = bottomSheetScaffoldState6;
                            ComposableLambda composableLambdaM16516e3 = ComposableLambdaKt.m16516e(-1011922215, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9301b(Composer composer3, int i215) {
                                    if ((i215 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1011922215, i215, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:386)");
                                    }
                                    function21.invoke(bottomSheetScaffoldState8.getSnackbarHostState(), composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9301b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            float f114 = f19;
                            boolean zMo14935p = composer2.mo14935p(bottomSheetScaffoldState6);
                            final BottomSheetScaffoldState bottomSheetScaffoldState9 = bottomSheetScaffoldState6;
                            Object objMo14909L = composer2.mo14909L();
                            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new Function0<Float>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1$4$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Float invoke() {
                                        return Float.valueOf(bottomSheetScaffoldState9.getBottomSheetState().m9318f());
                                    }
                                };
                                composer2.mo14902E(objMo14909L);
                            }
                            BottomSheetScaffoldKt.m9283c(function1112, composableLambdaM16516e, composableLambdaM16516e2, function20, composableLambdaM16516e3, f114, (Function0) objMo14909L, i213, bottomSheetState, composer2, 25008);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9298b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    };
                    Function2 function1112 = function9;
                    float f111 = f5;
                    int i214 = i22 >> 3;
                    SurfaceKt.m10177a(modifierM5460f4, null, j9, j8, null, 0.0f, ComposableLambdaKt.m16516e(-131096268, true, function1111, composerMo14944y, 54), composerMo14944y, (i214 & 7168) | (i214 & 896) | 1572864, 50);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function10 = function3M9449a;
                    modifier3 = modifier2;
                    bottomSheetScaffoldState2 = bottomSheetScaffoldStateM9291k;
                    f6 = fM9280c;
                    j10 = jM9434b;
                    function11 = function1112;
                    f7 = f111;
                    shape2 = large;
                    function12 = function7;
                    i23 = iM9685b;
                    z4 = z3;
                    j11 = j7;
                    j12 = j8;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i25 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i6 & 4) != 0) {
                            i7 &= -897;
                            bottomSheetScaffoldStateM9291k = m9291k(null, null, composerMo14944y, 0, 3);
                        }
                        if (i8 != 0) {
                            function8 = null;
                        } else {
                            function8 = function2;
                        }
                        if (i11 != 0) {
                            function3M9449a = ComposableSingletons$BottomSheetScaffoldKt.f12797a.m9449a();
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            iM9685b = FabPosition.INSTANCE.m9685b();
                        }
                        if (i18 != 0) {
                            z3 = true;
                        }
                        if ((i6 & 256) != 0) {
                            large = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getLarge();
                            i7 &= -234881025;
                        } else {
                            large = shape;
                        }
                        if ((i6 & 512) != 0) {
                            fM9279b = BottomSheetScaffoldDefaults.f12484a.m9279b();
                            i7 &= -1879048193;
                        } else {
                            fM9279b = f3;
                        }
                        if ((i6 & 1024) != 0) {
                            i20 &= -15;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i6 & C13781a.f101803n) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, i20 & 14);
                            i20 &= -113;
                        } else {
                            jM9434b = j4;
                        }
                        if ((i6 & 4096) != 0) {
                            fM9280c = BottomSheetScaffoldDefaults.f12484a.m9280c();
                            i20 &= -897;
                        } else {
                            fM9280c = f4;
                        }
                        j7 = jM9420n;
                        if ((i6 & Segment.SIZE) != 0) {
                            jM9409c = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9409c();
                            i20 &= -7169;
                        } else {
                            jM9409c = j5;
                        }
                        function3M9449a = function3M9449a;
                        if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            long jM9434b9 = ColorsKt.m9434b(jM9409c, composerMo14944y, (i20 >> 9) & 14);
                            i20 &= -57345;
                            j8 = jM9434b9;
                        } else {
                            j8 = j6;
                        }
                        j9 = jM9409c;
                        f5 = fM9279b;
                        i22 = i20;
                        function9 = function8;
                    } else {
                        if (i25 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i6 & 4) != 0) {
                            i7 &= -897;
                            bottomSheetScaffoldStateM9291k = m9291k(null, null, composerMo14944y, 0, 3);
                        }
                        if (i8 != 0) {
                            function8 = null;
                        } else {
                            function8 = function2;
                        }
                        if (i11 != 0) {
                            function3M9449a = ComposableSingletons$BottomSheetScaffoldKt.f12797a.m9449a();
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            iM9685b = FabPosition.INSTANCE.m9685b();
                        }
                        if (i18 != 0) {
                            z3 = true;
                        }
                        if ((i6 & 256) != 0) {
                            large = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getLarge();
                            i7 &= -234881025;
                        } else {
                            large = shape;
                        }
                        if ((i6 & 512) != 0) {
                            fM9279b = BottomSheetScaffoldDefaults.f12484a.m9279b();
                            i7 &= -1879048193;
                        } else {
                            fM9279b = f3;
                        }
                        if ((i6 & 1024) != 0) {
                            i20 &= -15;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i6 & C13781a.f101803n) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, i20 & 14);
                            i20 &= -113;
                        } else {
                            jM9434b = j4;
                        }
                        if ((i6 & 4096) != 0) {
                            fM9280c = BottomSheetScaffoldDefaults.f12484a.m9280c();
                            i20 &= -897;
                        } else {
                            fM9280c = f4;
                        }
                        j7 = jM9420n;
                        if ((i6 & Segment.SIZE) != 0) {
                            jM9409c = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9409c();
                            i20 &= -7169;
                        } else {
                            jM9409c = j5;
                        }
                        function3M9449a = function3M9449a;
                        if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            long jM9434b10 = ColorsKt.m9434b(jM9409c, composerMo14944y, (i20 >> 9) & 14);
                            i20 &= -57345;
                            j8 = jM9434b10;
                        } else {
                            j8 = j6;
                        }
                        j9 = jM9409c;
                        f5 = fM9279b;
                        i22 = i20;
                        function9 = function8;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-423121424, i7, i22, "androidx.compose.material.BottomSheetScaffold (BottomSheetScaffold.kt:348)");
                    }
                    Modifier modifierM5460f5 = SizeKt.m5460f(modifier2, 0.0f, 1, null);
                    final BottomSheetScaffoldState bottomSheetScaffoldState7 = bottomSheetScaffoldStateM9291k;
                    final Function2 function1113 = function9;
                    final Function2 function1114 = function7;
                    final float f112 = fM9280c;
                    final int i215 = iM9685b;
                    final boolean z9 = z3;
                    final Shape shape7 = large;
                    final float f113 = f5;
                    final long j113 = j7;
                    final long j114 = jM9434b;
                    final Function3 function1115 = function3M9449a;
                    Function2<Composer, Integer, Unit> function1116 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9298b(Composer composer2, int i216) {
                            if ((i216 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-131096268, i216, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous> (BottomSheetScaffold.kt:355)");
                            }
                            BottomSheetState bottomSheetState = bottomSheetScaffoldState7.getBottomSheetState();
                            Function2 function1117 = function1113;
                            final Function3 function1118 = function6;
                            final float f114 = f112;
                            ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(1143451324, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9299b(Composer composer3, int i217) {
                                    if ((i217 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1143451324, i217, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:357)");
                                    }
                                    function1118.invoke(PaddingKt.m5387e(0.0f, 0.0f, 0.0f, f114, 7, null), composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9299b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            final boolean z10 = z9;
                            final BottomSheetScaffoldState bottomSheetScaffoldState8 = bottomSheetScaffoldState7;
                            final float f115 = f112;
                            final Shape shape8 = shape7;
                            final float f116 = f113;
                            final long j115 = j113;
                            final long j116 = j114;
                            final Function3 function1119 = function3;
                            ComposableLambda composableLambdaM16516e2 = ComposableLambdaKt.m16516e(1856649243, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9300b(Composer composer3, int i217) {
                                    Modifier modifierM19235b;
                                    if ((i217 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1856649243, i217, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:359)");
                                    }
                                    if (z10) {
                                        composer3.mo14936q(981693420);
                                        Modifier.Companion companion = Modifier.INSTANCE;
                                        boolean zMo14935p = composer3.mo14935p(bottomSheetScaffoldState8.getBottomSheetState().getAnchoredDraggableState());
                                        BottomSheetScaffoldState bottomSheetScaffoldState9 = bottomSheetScaffoldState8;
                                        Object objMo14909L = composer3.mo14909L();
                                        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                            objMo14909L = BottomSheetScaffoldKt.m9284d(bottomSheetScaffoldState9.getBottomSheetState().getAnchoredDraggableState(), Orientation.Vertical);
                                            composer3.mo14902E(objMo14909L);
                                        }
                                        modifierM19235b = NestedScrollModifierKt.m19235b(companion, (NestedScrollConnection) objMo14909L, null, 2, null);
                                        composer3.mo14933n();
                                    } else {
                                        composer3.mo14936q(447326218);
                                        composer3.mo14933n();
                                        modifierM19235b = Modifier.INSTANCE;
                                    }
                                    BottomSheetScaffoldKt.m9281a(bottomSheetScaffoldState8.getBottomSheetState(), z10, shape8, f116, j115, j116, f115, SizeKt.m5468n(SizeKt.m5462h(modifierM19235b, 0.0f, 1, null), f115, 0.0f, 2, null), function1119, composer3, 0, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9300b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            Function2 function20 = function1114;
                            final Function3 function21 = function1115;
                            final BottomSheetScaffoldState bottomSheetScaffoldState9 = bottomSheetScaffoldState7;
                            ComposableLambda composableLambdaM16516e3 = ComposableLambdaKt.m16516e(-1011922215, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9301b(Composer composer3, int i217) {
                                    if ((i217 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1011922215, i217, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:386)");
                                    }
                                    function21.invoke(bottomSheetScaffoldState9.getSnackbarHostState(), composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9301b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            float f117 = f112;
                            boolean zMo14935p = composer2.mo14935p(bottomSheetScaffoldState7);
                            final BottomSheetScaffoldState bottomSheetScaffoldState10 = bottomSheetScaffoldState7;
                            Object objMo14909L = composer2.mo14909L();
                            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new Function0<Float>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1$4$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Float invoke() {
                                        return Float.valueOf(bottomSheetScaffoldState10.getBottomSheetState().m9318f());
                                    }
                                };
                                composer2.mo14902E(objMo14909L);
                            }
                            BottomSheetScaffoldKt.m9283c(function1117, composableLambdaM16516e, composableLambdaM16516e2, function20, composableLambdaM16516e3, f117, (Function0) objMo14909L, i215, bottomSheetState, composer2, 25008);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9298b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    };
                    Function2 function1117 = function9;
                    float f114 = f5;
                    int i216 = i22 >> 3;
                    SurfaceKt.m10177a(modifierM5460f5, null, j9, j8, null, 0.0f, ComposableLambdaKt.m16516e(-131096268, true, function1116, composerMo14944y, 54), composerMo14944y, (i216 & 7168) | (i216 & 896) | 1572864, 50);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function10 = function3M9449a;
                    modifier3 = modifier2;
                    bottomSheetScaffoldState2 = bottomSheetScaffoldStateM9291k;
                    f6 = fM9280c;
                    j10 = jM9434b;
                    function11 = function1117;
                    f7 = f114;
                    shape2 = large;
                    function12 = function7;
                    i23 = iM9685b;
                    z4 = z3;
                    j11 = j7;
                    j12 = j8;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final float f115 = f6;
                    final long j115 = j9;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9303b(Composer composer2, int i217) {
                            BottomSheetScaffoldKt.m9282b(function3, modifier3, bottomSheetScaffoldState2, function11, function10, function12, i23, z4, shape2, f7, j11, j10, f115, j115, j12, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9303b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 24576;
            function3M9449a = function4;
            i14 = i6 & 32;
            if (i14 != 0) {
                i7 |= 196608;
                function7 = function5;
            } else {
                function7 = function5;
                if ((i4 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function7)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i7 |= i15;
                }
            }
            i16 = i6 & 64;
            if (i16 != 0) {
                i7 |= 1572864;
                iM9685b = i3;
            } else {
                iM9685b = i3;
                if ((i4 & 1572864) == 0) {
                    if (composerMo14944y.mo14940u(iM9685b)) {
                        i17 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i17 = 524288;
                    }
                    i7 |= i17;
                }
            }
            i18 = i6 & 128;
            if (i18 != 0) {
                i7 |= 12582912;
                z3 = z2;
            } else {
                z3 = z2;
                if ((i4 & 12582912) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i19 = 8388608;
                    } else {
                        i19 = 4194304;
                    }
                    i7 |= i19;
                }
            }
            if ((i4 & 100663296) != 0) {
                i7 |= ((i6 & 256) == 0 || !composerMo14944y.mo14935p(shape)) ? 33554432 : 67108864;
            }
            if ((i4 & DriveFile.MODE_READ_WRITE) != 0) {
                i7 |= ((i6 & 512) == 0 || !composerMo14944y.mo14939t(f3)) ? DriveFile.MODE_READ_ONLY : DriveFile.MODE_WRITE_ONLY;
            }
            if ((i5 & 6) == 0) {
                if ((i6 & 1024) == 0) {
                    i24 = 2;
                } else {
                    i24 = 2;
                }
                i20 = i5 | i24;
            } else {
                i20 = i5;
            }
            if ((i5 & 48) != 0) {
                i20 |= ((i6 & C13781a.f101803n) == 0 || !composerMo14944y.mo14941v(j4)) ? 16 : 32;
            }
            if ((i5 & 384) != 0) {
                i20 |= ((i6 & 4096) == 0 || !composerMo14944y.mo14939t(f4)) ? 128 : 256;
            }
            if ((i5 & 3072) != 0) {
                if ((i6 & Segment.SIZE) == 0) {
                    i9 = C13781a.f101803n;
                }
                i20 |= i9;
            }
            if ((i5 & 24576) != 0) {
                if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                    i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i20 |= i12;
            }
            if ((i6 & 32768) != 0) {
                i20 |= 196608;
            } else if ((i5 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function6)) {
                    i21 = 131072;
                } else {
                    i21 = 65536;
                }
                i20 |= i21;
            }
            if ((i7 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i6 & 4) != 0) {
                        i7 &= -897;
                        bottomSheetScaffoldStateM9291k = m9291k(null, null, composerMo14944y, 0, 3);
                    }
                    if (i8 != 0) {
                        function8 = null;
                    } else {
                        function8 = function2;
                    }
                    if (i11 != 0) {
                        function3M9449a = ComposableSingletons$BottomSheetScaffoldKt.f12797a.m9449a();
                    }
                    if (i14 != 0) {
                        function7 = null;
                    }
                    if (i16 != 0) {
                        iM9685b = FabPosition.INSTANCE.m9685b();
                    }
                    if (i18 != 0) {
                        z3 = true;
                    }
                    if ((i6 & 256) != 0) {
                        large = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getLarge();
                        i7 &= -234881025;
                    } else {
                        large = shape;
                    }
                    if ((i6 & 512) != 0) {
                        fM9279b = BottomSheetScaffoldDefaults.f12484a.m9279b();
                        i7 &= -1879048193;
                    } else {
                        fM9279b = f3;
                    }
                    if ((i6 & 1024) != 0) {
                        i20 &= -15;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i6 & C13781a.f101803n) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, i20 & 14);
                        i20 &= -113;
                    } else {
                        jM9434b = j4;
                    }
                    if ((i6 & 4096) != 0) {
                        fM9280c = BottomSheetScaffoldDefaults.f12484a.m9280c();
                        i20 &= -897;
                    } else {
                        fM9280c = f4;
                    }
                    j7 = jM9420n;
                    if ((i6 & Segment.SIZE) != 0) {
                        jM9409c = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9409c();
                        i20 &= -7169;
                    } else {
                        jM9409c = j5;
                    }
                    function3M9449a = function3M9449a;
                    if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        long jM9434b11 = ColorsKt.m9434b(jM9409c, composerMo14944y, (i20 >> 9) & 14);
                        i20 &= -57345;
                        j8 = jM9434b11;
                    } else {
                        j8 = j6;
                    }
                    j9 = jM9409c;
                    f5 = fM9279b;
                    i22 = i20;
                    function9 = function8;
                } else {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i6 & 4) != 0) {
                        i7 &= -897;
                        bottomSheetScaffoldStateM9291k = m9291k(null, null, composerMo14944y, 0, 3);
                    }
                    if (i8 != 0) {
                        function8 = null;
                    } else {
                        function8 = function2;
                    }
                    if (i11 != 0) {
                        function3M9449a = ComposableSingletons$BottomSheetScaffoldKt.f12797a.m9449a();
                    }
                    if (i14 != 0) {
                        function7 = null;
                    }
                    if (i16 != 0) {
                        iM9685b = FabPosition.INSTANCE.m9685b();
                    }
                    if (i18 != 0) {
                        z3 = true;
                    }
                    if ((i6 & 256) != 0) {
                        large = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getLarge();
                        i7 &= -234881025;
                    } else {
                        large = shape;
                    }
                    if ((i6 & 512) != 0) {
                        fM9279b = BottomSheetScaffoldDefaults.f12484a.m9279b();
                        i7 &= -1879048193;
                    } else {
                        fM9279b = f3;
                    }
                    if ((i6 & 1024) != 0) {
                        i20 &= -15;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i6 & C13781a.f101803n) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, i20 & 14);
                        i20 &= -113;
                    } else {
                        jM9434b = j4;
                    }
                    if ((i6 & 4096) != 0) {
                        fM9280c = BottomSheetScaffoldDefaults.f12484a.m9280c();
                        i20 &= -897;
                    } else {
                        fM9280c = f4;
                    }
                    j7 = jM9420n;
                    if ((i6 & Segment.SIZE) != 0) {
                        jM9409c = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9409c();
                        i20 &= -7169;
                    } else {
                        jM9409c = j5;
                    }
                    function3M9449a = function3M9449a;
                    if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        long jM9434b12 = ColorsKt.m9434b(jM9409c, composerMo14944y, (i20 >> 9) & 14);
                        i20 &= -57345;
                        j8 = jM9434b12;
                    } else {
                        j8 = j6;
                    }
                    j9 = jM9409c;
                    f5 = fM9279b;
                    i22 = i20;
                    function9 = function8;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-423121424, i7, i22, "androidx.compose.material.BottomSheetScaffold (BottomSheetScaffold.kt:348)");
                }
                Modifier modifierM5460f6 = SizeKt.m5460f(modifier2, 0.0f, 1, null);
                final BottomSheetScaffoldState bottomSheetScaffoldState8 = bottomSheetScaffoldStateM9291k;
                final Function2 function1118 = function9;
                final Function2 function1119 = function7;
                final float f116 = fM9280c;
                final int i217 = iM9685b;
                final boolean z10 = z3;
                final Shape shape8 = large;
                final float f117 = f5;
                final long j116 = j7;
                final long j117 = jM9434b;
                final Function3 function11110 = function3M9449a;
                Function2<Composer, Integer, Unit> function11111 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9298b(Composer composer2, int i218) {
                        if ((i218 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-131096268, i218, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous> (BottomSheetScaffold.kt:355)");
                        }
                        BottomSheetState bottomSheetState = bottomSheetScaffoldState8.getBottomSheetState();
                        Function2 function11112 = function1118;
                        final Function3 function11113 = function6;
                        final float f118 = f116;
                        ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(1143451324, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9299b(Composer composer3, int i219) {
                                if ((i219 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1143451324, i219, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:357)");
                                }
                                function11113.invoke(PaddingKt.m5387e(0.0f, 0.0f, 0.0f, f118, 7, null), composer3, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9299b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54);
                        final boolean z11 = z10;
                        final BottomSheetScaffoldState bottomSheetScaffoldState9 = bottomSheetScaffoldState8;
                        final float f119 = f116;
                        final Shape shape9 = shape8;
                        final float f1110 = f117;
                        final long j118 = j116;
                        final long j119 = j117;
                        final Function3 function11114 = function3;
                        ComposableLambda composableLambdaM16516e2 = ComposableLambdaKt.m16516e(1856649243, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9300b(Composer composer3, int i219) {
                                Modifier modifierM19235b;
                                if ((i219 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1856649243, i219, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:359)");
                                }
                                if (z11) {
                                    composer3.mo14936q(981693420);
                                    Modifier.Companion companion = Modifier.INSTANCE;
                                    boolean zMo14935p = composer3.mo14935p(bottomSheetScaffoldState9.getBottomSheetState().getAnchoredDraggableState());
                                    BottomSheetScaffoldState bottomSheetScaffoldState10 = bottomSheetScaffoldState9;
                                    Object objMo14909L = composer3.mo14909L();
                                    if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                        objMo14909L = BottomSheetScaffoldKt.m9284d(bottomSheetScaffoldState10.getBottomSheetState().getAnchoredDraggableState(), Orientation.Vertical);
                                        composer3.mo14902E(objMo14909L);
                                    }
                                    modifierM19235b = NestedScrollModifierKt.m19235b(companion, (NestedScrollConnection) objMo14909L, null, 2, null);
                                    composer3.mo14933n();
                                } else {
                                    composer3.mo14936q(447326218);
                                    composer3.mo14933n();
                                    modifierM19235b = Modifier.INSTANCE;
                                }
                                BottomSheetScaffoldKt.m9281a(bottomSheetScaffoldState9.getBottomSheetState(), z11, shape9, f1110, j118, j119, f119, SizeKt.m5468n(SizeKt.m5462h(modifierM19235b, 0.0f, 1, null), f119, 0.0f, 2, null), function11114, composer3, 0, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9300b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54);
                        Function2 function20 = function1119;
                        final Function3 function21 = function11110;
                        final BottomSheetScaffoldState bottomSheetScaffoldState10 = bottomSheetScaffoldState8;
                        ComposableLambda composableLambdaM16516e3 = ComposableLambdaKt.m16516e(-1011922215, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9301b(Composer composer3, int i219) {
                                if ((i219 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1011922215, i219, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:386)");
                                }
                                function21.invoke(bottomSheetScaffoldState10.getSnackbarHostState(), composer3, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9301b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54);
                        float f1111 = f116;
                        boolean zMo14935p = composer2.mo14935p(bottomSheetScaffoldState8);
                        final BottomSheetScaffoldState bottomSheetScaffoldState11 = bottomSheetScaffoldState8;
                        Object objMo14909L = composer2.mo14909L();
                        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = new Function0<Float>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1$4$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Float invoke() {
                                    return Float.valueOf(bottomSheetScaffoldState11.getBottomSheetState().m9318f());
                                }
                            };
                            composer2.mo14902E(objMo14909L);
                        }
                        BottomSheetScaffoldKt.m9283c(function11112, composableLambdaM16516e, composableLambdaM16516e2, function20, composableLambdaM16516e3, f1111, (Function0) objMo14909L, i217, bottomSheetState, composer2, 25008);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9298b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                };
                Function2 function11112 = function9;
                float f118 = f5;
                int i218 = i22 >> 3;
                SurfaceKt.m10177a(modifierM5460f6, null, j9, j8, null, 0.0f, ComposableLambdaKt.m16516e(-131096268, true, function11111, composerMo14944y, 54), composerMo14944y, (i218 & 7168) | (i218 & 896) | 1572864, 50);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function10 = function3M9449a;
                modifier3 = modifier2;
                bottomSheetScaffoldState2 = bottomSheetScaffoldStateM9291k;
                f6 = fM9280c;
                j10 = jM9434b;
                function11 = function11112;
                f7 = f118;
                shape2 = large;
                function12 = function7;
                i23 = iM9685b;
                z4 = z3;
                j11 = j7;
                j12 = j8;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i6 & 4) != 0) {
                        i7 &= -897;
                        bottomSheetScaffoldStateM9291k = m9291k(null, null, composerMo14944y, 0, 3);
                    }
                    if (i8 != 0) {
                        function8 = null;
                    } else {
                        function8 = function2;
                    }
                    if (i11 != 0) {
                        function3M9449a = ComposableSingletons$BottomSheetScaffoldKt.f12797a.m9449a();
                    }
                    if (i14 != 0) {
                        function7 = null;
                    }
                    if (i16 != 0) {
                        iM9685b = FabPosition.INSTANCE.m9685b();
                    }
                    if (i18 != 0) {
                        z3 = true;
                    }
                    if ((i6 & 256) != 0) {
                        large = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getLarge();
                        i7 &= -234881025;
                    } else {
                        large = shape;
                    }
                    if ((i6 & 512) != 0) {
                        fM9279b = BottomSheetScaffoldDefaults.f12484a.m9279b();
                        i7 &= -1879048193;
                    } else {
                        fM9279b = f3;
                    }
                    if ((i6 & 1024) != 0) {
                        i20 &= -15;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i6 & C13781a.f101803n) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, i20 & 14);
                        i20 &= -113;
                    } else {
                        jM9434b = j4;
                    }
                    if ((i6 & 4096) != 0) {
                        fM9280c = BottomSheetScaffoldDefaults.f12484a.m9280c();
                        i20 &= -897;
                    } else {
                        fM9280c = f4;
                    }
                    j7 = jM9420n;
                    if ((i6 & Segment.SIZE) != 0) {
                        jM9409c = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9409c();
                        i20 &= -7169;
                    } else {
                        jM9409c = j5;
                    }
                    function3M9449a = function3M9449a;
                    if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        long jM9434b13 = ColorsKt.m9434b(jM9409c, composerMo14944y, (i20 >> 9) & 14);
                        i20 &= -57345;
                        j8 = jM9434b13;
                    } else {
                        j8 = j6;
                    }
                    j9 = jM9409c;
                    f5 = fM9279b;
                    i22 = i20;
                    function9 = function8;
                } else {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i6 & 4) != 0) {
                        i7 &= -897;
                        bottomSheetScaffoldStateM9291k = m9291k(null, null, composerMo14944y, 0, 3);
                    }
                    if (i8 != 0) {
                        function8 = null;
                    } else {
                        function8 = function2;
                    }
                    if (i11 != 0) {
                        function3M9449a = ComposableSingletons$BottomSheetScaffoldKt.f12797a.m9449a();
                    }
                    if (i14 != 0) {
                        function7 = null;
                    }
                    if (i16 != 0) {
                        iM9685b = FabPosition.INSTANCE.m9685b();
                    }
                    if (i18 != 0) {
                        z3 = true;
                    }
                    if ((i6 & 256) != 0) {
                        large = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getLarge();
                        i7 &= -234881025;
                    } else {
                        large = shape;
                    }
                    if ((i6 & 512) != 0) {
                        fM9279b = BottomSheetScaffoldDefaults.f12484a.m9279b();
                        i7 &= -1879048193;
                    } else {
                        fM9279b = f3;
                    }
                    if ((i6 & 1024) != 0) {
                        i20 &= -15;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i6 & C13781a.f101803n) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, i20 & 14);
                        i20 &= -113;
                    } else {
                        jM9434b = j4;
                    }
                    if ((i6 & 4096) != 0) {
                        fM9280c = BottomSheetScaffoldDefaults.f12484a.m9280c();
                        i20 &= -897;
                    } else {
                        fM9280c = f4;
                    }
                    j7 = jM9420n;
                    if ((i6 & Segment.SIZE) != 0) {
                        jM9409c = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9409c();
                        i20 &= -7169;
                    } else {
                        jM9409c = j5;
                    }
                    function3M9449a = function3M9449a;
                    if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        long jM9434b14 = ColorsKt.m9434b(jM9409c, composerMo14944y, (i20 >> 9) & 14);
                        i20 &= -57345;
                        j8 = jM9434b14;
                    } else {
                        j8 = j6;
                    }
                    j9 = jM9409c;
                    f5 = fM9279b;
                    i22 = i20;
                    function9 = function8;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-423121424, i7, i22, "androidx.compose.material.BottomSheetScaffold (BottomSheetScaffold.kt:348)");
                }
                Modifier modifierM5460f7 = SizeKt.m5460f(modifier2, 0.0f, 1, null);
                final BottomSheetScaffoldState bottomSheetScaffoldState9 = bottomSheetScaffoldStateM9291k;
                final Function2 function11113 = function9;
                final Function2 function11114 = function7;
                final float f119 = fM9280c;
                final int i219 = iM9685b;
                final boolean z11 = z3;
                final Shape shape9 = large;
                final float f1110 = f5;
                final long j118 = j7;
                final long j119 = jM9434b;
                final Function3 function11115 = function3M9449a;
                Function2<Composer, Integer, Unit> function11116 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9298b(Composer composer2, int i2110) {
                        if ((i2110 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-131096268, i2110, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous> (BottomSheetScaffold.kt:355)");
                        }
                        BottomSheetState bottomSheetState = bottomSheetScaffoldState9.getBottomSheetState();
                        Function2 function11117 = function11113;
                        final Function3 function11118 = function6;
                        final float f1111 = f119;
                        ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(1143451324, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9299b(Composer composer3, int i2111) {
                                if ((i2111 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1143451324, i2111, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:357)");
                                }
                                function11118.invoke(PaddingKt.m5387e(0.0f, 0.0f, 0.0f, f1111, 7, null), composer3, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9299b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54);
                        final boolean z12 = z11;
                        final BottomSheetScaffoldState bottomSheetScaffoldState10 = bottomSheetScaffoldState9;
                        final float f1112 = f119;
                        final Shape shape10 = shape9;
                        final float f1113 = f1110;
                        final long j1110 = j118;
                        final long j1111 = j119;
                        final Function3 function11119 = function3;
                        ComposableLambda composableLambdaM16516e2 = ComposableLambdaKt.m16516e(1856649243, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9300b(Composer composer3, int i2111) {
                                Modifier modifierM19235b;
                                if ((i2111 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1856649243, i2111, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:359)");
                                }
                                if (z12) {
                                    composer3.mo14936q(981693420);
                                    Modifier.Companion companion = Modifier.INSTANCE;
                                    boolean zMo14935p = composer3.mo14935p(bottomSheetScaffoldState10.getBottomSheetState().getAnchoredDraggableState());
                                    BottomSheetScaffoldState bottomSheetScaffoldState11 = bottomSheetScaffoldState10;
                                    Object objMo14909L = composer3.mo14909L();
                                    if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                        objMo14909L = BottomSheetScaffoldKt.m9284d(bottomSheetScaffoldState11.getBottomSheetState().getAnchoredDraggableState(), Orientation.Vertical);
                                        composer3.mo14902E(objMo14909L);
                                    }
                                    modifierM19235b = NestedScrollModifierKt.m19235b(companion, (NestedScrollConnection) objMo14909L, null, 2, null);
                                    composer3.mo14933n();
                                } else {
                                    composer3.mo14936q(447326218);
                                    composer3.mo14933n();
                                    modifierM19235b = Modifier.INSTANCE;
                                }
                                BottomSheetScaffoldKt.m9281a(bottomSheetScaffoldState10.getBottomSheetState(), z12, shape10, f1113, j1110, j1111, f1112, SizeKt.m5468n(SizeKt.m5462h(modifierM19235b, 0.0f, 1, null), f1112, 0.0f, 2, null), function11119, composer3, 0, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9300b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54);
                        Function2 function20 = function11114;
                        final Function3 function21 = function11115;
                        final BottomSheetScaffoldState bottomSheetScaffoldState11 = bottomSheetScaffoldState9;
                        ComposableLambda composableLambdaM16516e3 = ComposableLambdaKt.m16516e(-1011922215, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9301b(Composer composer3, int i2111) {
                                if ((i2111 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1011922215, i2111, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:386)");
                                }
                                function21.invoke(bottomSheetScaffoldState11.getSnackbarHostState(), composer3, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9301b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54);
                        float f1114 = f119;
                        boolean zMo14935p = composer2.mo14935p(bottomSheetScaffoldState9);
                        final BottomSheetScaffoldState bottomSheetScaffoldState12 = bottomSheetScaffoldState9;
                        Object objMo14909L = composer2.mo14909L();
                        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = new Function0<Float>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1$4$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Float invoke() {
                                    return Float.valueOf(bottomSheetScaffoldState12.getBottomSheetState().m9318f());
                                }
                            };
                            composer2.mo14902E(objMo14909L);
                        }
                        BottomSheetScaffoldKt.m9283c(function11117, composableLambdaM16516e, composableLambdaM16516e2, function20, composableLambdaM16516e3, f1114, (Function0) objMo14909L, i219, bottomSheetState, composer2, 25008);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9298b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                };
                Function2 function11117 = function9;
                float f1111 = f5;
                int i2110 = i22 >> 3;
                SurfaceKt.m10177a(modifierM5460f7, null, j9, j8, null, 0.0f, ComposableLambdaKt.m16516e(-131096268, true, function11116, composerMo14944y, 54), composerMo14944y, (i2110 & 7168) | (i2110 & 896) | 1572864, 50);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function10 = function3M9449a;
                modifier3 = modifier2;
                bottomSheetScaffoldState2 = bottomSheetScaffoldStateM9291k;
                f6 = fM9280c;
                j10 = jM9434b;
                function11 = function11117;
                f7 = f1111;
                shape2 = large;
                function12 = function7;
                i23 = iM9685b;
                z4 = z3;
                j11 = j7;
                j12 = j8;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final float f1112 = f6;
                final long j1110 = j9;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9303b(Composer composer2, int i2111) {
                        BottomSheetScaffoldKt.m9282b(function3, modifier3, bottomSheetScaffoldState2, function11, function10, function12, i23, z4, shape2, f7, j11, j10, f1112, j1110, j12, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9303b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i7 |= 48;
        modifier2 = modifier;
        if ((i4 & 384) == 0) {
            if ((i6 & 4) == 0) {
                bottomSheetScaffoldStateM9291k = bottomSheetScaffoldState;
                if (composerMo14944y.mo14935p(bottomSheetScaffoldStateM9291k)) {
                }
                i7 |= i26;
            } else {
                bottomSheetScaffoldStateM9291k = bottomSheetScaffoldState;
            }
            i7 |= i26;
        } else {
            bottomSheetScaffoldStateM9291k = bottomSheetScaffoldState;
        }
        i8 = i6 & 8;
        i9 = 1024;
        if (i8 != 0) {
            if ((i4 & 3072) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i10 = C13781a.f101803n;
                } else {
                    i10 = 1024;
                }
                i7 |= i10;
            }
            i11 = i6 & 16;
            i12 = Segment.SIZE;
            if (i11 != 0) {
                if ((i4 & 24576) == 0) {
                    function3M9449a = function4;
                    if (composerMo14944y.mo14911N(function3M9449a)) {
                        i13 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i13 = Segment.SIZE;
                    }
                    i7 |= i13;
                }
                i14 = i6 & 32;
                if (i14 != 0) {
                    i7 |= 196608;
                    function7 = function5;
                } else {
                    function7 = function5;
                    if ((i4 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function7)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i7 |= i15;
                    }
                }
                i16 = i6 & 64;
                if (i16 != 0) {
                    i7 |= 1572864;
                    iM9685b = i3;
                } else {
                    iM9685b = i3;
                    if ((i4 & 1572864) == 0) {
                        if (composerMo14944y.mo14940u(iM9685b)) {
                            i17 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i17 = 524288;
                        }
                        i7 |= i17;
                    }
                }
                i18 = i6 & 128;
                if (i18 != 0) {
                    i7 |= 12582912;
                    z3 = z2;
                } else {
                    z3 = z2;
                    if ((i4 & 12582912) == 0) {
                        if (composerMo14944y.mo14938s(z3)) {
                            i19 = 8388608;
                        } else {
                            i19 = 4194304;
                        }
                        i7 |= i19;
                    }
                }
                if ((i4 & 100663296) != 0) {
                    i7 |= ((i6 & 256) == 0 || !composerMo14944y.mo14935p(shape)) ? 33554432 : 67108864;
                }
                if ((i4 & DriveFile.MODE_READ_WRITE) != 0) {
                    i7 |= ((i6 & 512) == 0 || !composerMo14944y.mo14939t(f3)) ? DriveFile.MODE_READ_ONLY : DriveFile.MODE_WRITE_ONLY;
                }
                if ((i5 & 6) == 0) {
                    if ((i6 & 1024) == 0) {
                        i24 = 2;
                    } else {
                        i24 = 2;
                    }
                    i20 = i5 | i24;
                } else {
                    i20 = i5;
                }
                if ((i5 & 48) != 0) {
                    i20 |= ((i6 & C13781a.f101803n) == 0 || !composerMo14944y.mo14941v(j4)) ? 16 : 32;
                }
                if ((i5 & 384) != 0) {
                    i20 |= ((i6 & 4096) == 0 || !composerMo14944y.mo14939t(f4)) ? 128 : 256;
                }
                if ((i5 & 3072) != 0) {
                    if ((i6 & Segment.SIZE) == 0) {
                        i9 = C13781a.f101803n;
                    }
                    i20 |= i9;
                }
                if ((i5 & 24576) != 0) {
                    if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                        i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i20 |= i12;
                }
                if ((i6 & 32768) != 0) {
                    i20 |= 196608;
                } else if ((i5 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function6)) {
                        i21 = 131072;
                    } else {
                        i21 = 65536;
                    }
                    i20 |= i21;
                }
                if ((i7 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i25 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i6 & 4) != 0) {
                            i7 &= -897;
                            bottomSheetScaffoldStateM9291k = m9291k(null, null, composerMo14944y, 0, 3);
                        }
                        if (i8 != 0) {
                            function8 = null;
                        } else {
                            function8 = function2;
                        }
                        if (i11 != 0) {
                            function3M9449a = ComposableSingletons$BottomSheetScaffoldKt.f12797a.m9449a();
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            iM9685b = FabPosition.INSTANCE.m9685b();
                        }
                        if (i18 != 0) {
                            z3 = true;
                        }
                        if ((i6 & 256) != 0) {
                            large = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getLarge();
                            i7 &= -234881025;
                        } else {
                            large = shape;
                        }
                        if ((i6 & 512) != 0) {
                            fM9279b = BottomSheetScaffoldDefaults.f12484a.m9279b();
                            i7 &= -1879048193;
                        } else {
                            fM9279b = f3;
                        }
                        if ((i6 & 1024) != 0) {
                            i20 &= -15;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i6 & C13781a.f101803n) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, i20 & 14);
                            i20 &= -113;
                        } else {
                            jM9434b = j4;
                        }
                        if ((i6 & 4096) != 0) {
                            fM9280c = BottomSheetScaffoldDefaults.f12484a.m9280c();
                            i20 &= -897;
                        } else {
                            fM9280c = f4;
                        }
                        j7 = jM9420n;
                        if ((i6 & Segment.SIZE) != 0) {
                            jM9409c = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9409c();
                            i20 &= -7169;
                        } else {
                            jM9409c = j5;
                        }
                        function3M9449a = function3M9449a;
                        if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            long jM9434b15 = ColorsKt.m9434b(jM9409c, composerMo14944y, (i20 >> 9) & 14);
                            i20 &= -57345;
                            j8 = jM9434b15;
                        } else {
                            j8 = j6;
                        }
                        j9 = jM9409c;
                        f5 = fM9279b;
                        i22 = i20;
                        function9 = function8;
                    } else {
                        if (i25 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i6 & 4) != 0) {
                            i7 &= -897;
                            bottomSheetScaffoldStateM9291k = m9291k(null, null, composerMo14944y, 0, 3);
                        }
                        if (i8 != 0) {
                            function8 = null;
                        } else {
                            function8 = function2;
                        }
                        if (i11 != 0) {
                            function3M9449a = ComposableSingletons$BottomSheetScaffoldKt.f12797a.m9449a();
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            iM9685b = FabPosition.INSTANCE.m9685b();
                        }
                        if (i18 != 0) {
                            z3 = true;
                        }
                        if ((i6 & 256) != 0) {
                            large = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getLarge();
                            i7 &= -234881025;
                        } else {
                            large = shape;
                        }
                        if ((i6 & 512) != 0) {
                            fM9279b = BottomSheetScaffoldDefaults.f12484a.m9279b();
                            i7 &= -1879048193;
                        } else {
                            fM9279b = f3;
                        }
                        if ((i6 & 1024) != 0) {
                            i20 &= -15;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i6 & C13781a.f101803n) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, i20 & 14);
                            i20 &= -113;
                        } else {
                            jM9434b = j4;
                        }
                        if ((i6 & 4096) != 0) {
                            fM9280c = BottomSheetScaffoldDefaults.f12484a.m9280c();
                            i20 &= -897;
                        } else {
                            fM9280c = f4;
                        }
                        j7 = jM9420n;
                        if ((i6 & Segment.SIZE) != 0) {
                            jM9409c = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9409c();
                            i20 &= -7169;
                        } else {
                            jM9409c = j5;
                        }
                        function3M9449a = function3M9449a;
                        if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            long jM9434b16 = ColorsKt.m9434b(jM9409c, composerMo14944y, (i20 >> 9) & 14);
                            i20 &= -57345;
                            j8 = jM9434b16;
                        } else {
                            j8 = j6;
                        }
                        j9 = jM9409c;
                        f5 = fM9279b;
                        i22 = i20;
                        function9 = function8;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-423121424, i7, i22, "androidx.compose.material.BottomSheetScaffold (BottomSheetScaffold.kt:348)");
                    }
                    Modifier modifierM5460f8 = SizeKt.m5460f(modifier2, 0.0f, 1, null);
                    final BottomSheetScaffoldState bottomSheetScaffoldState10 = bottomSheetScaffoldStateM9291k;
                    final Function2 function11118 = function9;
                    final Function2 function11119 = function7;
                    final float f1113 = fM9280c;
                    final int i2111 = iM9685b;
                    final boolean z12 = z3;
                    final Shape shape10 = large;
                    final float f1114 = f5;
                    final long j1111 = j7;
                    final long j1112 = jM9434b;
                    final Function3 function111110 = function3M9449a;
                    Function2<Composer, Integer, Unit> function111111 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9298b(Composer composer2, int i2112) {
                            if ((i2112 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-131096268, i2112, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous> (BottomSheetScaffold.kt:355)");
                            }
                            BottomSheetState bottomSheetState = bottomSheetScaffoldState10.getBottomSheetState();
                            Function2 function111112 = function11118;
                            final Function3 function111113 = function6;
                            final float f1115 = f1113;
                            ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(1143451324, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9299b(Composer composer3, int i2113) {
                                    if ((i2113 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1143451324, i2113, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:357)");
                                    }
                                    function111113.invoke(PaddingKt.m5387e(0.0f, 0.0f, 0.0f, f1115, 7, null), composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9299b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            final boolean z13 = z12;
                            final BottomSheetScaffoldState bottomSheetScaffoldState11 = bottomSheetScaffoldState10;
                            final float f1116 = f1113;
                            final Shape shape11 = shape10;
                            final float f1117 = f1114;
                            final long j1113 = j1111;
                            final long j1114 = j1112;
                            final Function3 function111114 = function3;
                            ComposableLambda composableLambdaM16516e2 = ComposableLambdaKt.m16516e(1856649243, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9300b(Composer composer3, int i2113) {
                                    Modifier modifierM19235b;
                                    if ((i2113 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1856649243, i2113, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:359)");
                                    }
                                    if (z13) {
                                        composer3.mo14936q(981693420);
                                        Modifier.Companion companion = Modifier.INSTANCE;
                                        boolean zMo14935p = composer3.mo14935p(bottomSheetScaffoldState11.getBottomSheetState().getAnchoredDraggableState());
                                        BottomSheetScaffoldState bottomSheetScaffoldState12 = bottomSheetScaffoldState11;
                                        Object objMo14909L = composer3.mo14909L();
                                        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                            objMo14909L = BottomSheetScaffoldKt.m9284d(bottomSheetScaffoldState12.getBottomSheetState().getAnchoredDraggableState(), Orientation.Vertical);
                                            composer3.mo14902E(objMo14909L);
                                        }
                                        modifierM19235b = NestedScrollModifierKt.m19235b(companion, (NestedScrollConnection) objMo14909L, null, 2, null);
                                        composer3.mo14933n();
                                    } else {
                                        composer3.mo14936q(447326218);
                                        composer3.mo14933n();
                                        modifierM19235b = Modifier.INSTANCE;
                                    }
                                    BottomSheetScaffoldKt.m9281a(bottomSheetScaffoldState11.getBottomSheetState(), z13, shape11, f1117, j1113, j1114, f1116, SizeKt.m5468n(SizeKt.m5462h(modifierM19235b, 0.0f, 1, null), f1116, 0.0f, 2, null), function111114, composer3, 0, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9300b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            Function2 function20 = function11119;
                            final Function3 function21 = function111110;
                            final BottomSheetScaffoldState bottomSheetScaffoldState12 = bottomSheetScaffoldState10;
                            ComposableLambda composableLambdaM16516e3 = ComposableLambdaKt.m16516e(-1011922215, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9301b(Composer composer3, int i2113) {
                                    if ((i2113 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1011922215, i2113, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:386)");
                                    }
                                    function21.invoke(bottomSheetScaffoldState12.getSnackbarHostState(), composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9301b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            float f1118 = f1113;
                            boolean zMo14935p = composer2.mo14935p(bottomSheetScaffoldState10);
                            final BottomSheetScaffoldState bottomSheetScaffoldState13 = bottomSheetScaffoldState10;
                            Object objMo14909L = composer2.mo14909L();
                            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new Function0<Float>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1$4$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Float invoke() {
                                        return Float.valueOf(bottomSheetScaffoldState13.getBottomSheetState().m9318f());
                                    }
                                };
                                composer2.mo14902E(objMo14909L);
                            }
                            BottomSheetScaffoldKt.m9283c(function111112, composableLambdaM16516e, composableLambdaM16516e2, function20, composableLambdaM16516e3, f1118, (Function0) objMo14909L, i2111, bottomSheetState, composer2, 25008);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9298b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    };
                    Function2 function111112 = function9;
                    float f1115 = f5;
                    int i2112 = i22 >> 3;
                    SurfaceKt.m10177a(modifierM5460f8, null, j9, j8, null, 0.0f, ComposableLambdaKt.m16516e(-131096268, true, function111111, composerMo14944y, 54), composerMo14944y, (i2112 & 7168) | (i2112 & 896) | 1572864, 50);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function10 = function3M9449a;
                    modifier3 = modifier2;
                    bottomSheetScaffoldState2 = bottomSheetScaffoldStateM9291k;
                    f6 = fM9280c;
                    j10 = jM9434b;
                    function11 = function111112;
                    f7 = f1115;
                    shape2 = large;
                    function12 = function7;
                    i23 = iM9685b;
                    z4 = z3;
                    j11 = j7;
                    j12 = j8;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i25 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i6 & 4) != 0) {
                            i7 &= -897;
                            bottomSheetScaffoldStateM9291k = m9291k(null, null, composerMo14944y, 0, 3);
                        }
                        if (i8 != 0) {
                            function8 = null;
                        } else {
                            function8 = function2;
                        }
                        if (i11 != 0) {
                            function3M9449a = ComposableSingletons$BottomSheetScaffoldKt.f12797a.m9449a();
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            iM9685b = FabPosition.INSTANCE.m9685b();
                        }
                        if (i18 != 0) {
                            z3 = true;
                        }
                        if ((i6 & 256) != 0) {
                            large = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getLarge();
                            i7 &= -234881025;
                        } else {
                            large = shape;
                        }
                        if ((i6 & 512) != 0) {
                            fM9279b = BottomSheetScaffoldDefaults.f12484a.m9279b();
                            i7 &= -1879048193;
                        } else {
                            fM9279b = f3;
                        }
                        if ((i6 & 1024) != 0) {
                            i20 &= -15;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i6 & C13781a.f101803n) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, i20 & 14);
                            i20 &= -113;
                        } else {
                            jM9434b = j4;
                        }
                        if ((i6 & 4096) != 0) {
                            fM9280c = BottomSheetScaffoldDefaults.f12484a.m9280c();
                            i20 &= -897;
                        } else {
                            fM9280c = f4;
                        }
                        j7 = jM9420n;
                        if ((i6 & Segment.SIZE) != 0) {
                            jM9409c = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9409c();
                            i20 &= -7169;
                        } else {
                            jM9409c = j5;
                        }
                        function3M9449a = function3M9449a;
                        if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            long jM9434b17 = ColorsKt.m9434b(jM9409c, composerMo14944y, (i20 >> 9) & 14);
                            i20 &= -57345;
                            j8 = jM9434b17;
                        } else {
                            j8 = j6;
                        }
                        j9 = jM9409c;
                        f5 = fM9279b;
                        i22 = i20;
                        function9 = function8;
                    } else {
                        if (i25 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i6 & 4) != 0) {
                            i7 &= -897;
                            bottomSheetScaffoldStateM9291k = m9291k(null, null, composerMo14944y, 0, 3);
                        }
                        if (i8 != 0) {
                            function8 = null;
                        } else {
                            function8 = function2;
                        }
                        if (i11 != 0) {
                            function3M9449a = ComposableSingletons$BottomSheetScaffoldKt.f12797a.m9449a();
                        }
                        if (i14 != 0) {
                            function7 = null;
                        }
                        if (i16 != 0) {
                            iM9685b = FabPosition.INSTANCE.m9685b();
                        }
                        if (i18 != 0) {
                            z3 = true;
                        }
                        if ((i6 & 256) != 0) {
                            large = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getLarge();
                            i7 &= -234881025;
                        } else {
                            large = shape;
                        }
                        if ((i6 & 512) != 0) {
                            fM9279b = BottomSheetScaffoldDefaults.f12484a.m9279b();
                            i7 &= -1879048193;
                        } else {
                            fM9279b = f3;
                        }
                        if ((i6 & 1024) != 0) {
                            i20 &= -15;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i6 & C13781a.f101803n) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, i20 & 14);
                            i20 &= -113;
                        } else {
                            jM9434b = j4;
                        }
                        if ((i6 & 4096) != 0) {
                            fM9280c = BottomSheetScaffoldDefaults.f12484a.m9280c();
                            i20 &= -897;
                        } else {
                            fM9280c = f4;
                        }
                        j7 = jM9420n;
                        if ((i6 & Segment.SIZE) != 0) {
                            jM9409c = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9409c();
                            i20 &= -7169;
                        } else {
                            jM9409c = j5;
                        }
                        function3M9449a = function3M9449a;
                        if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            long jM9434b18 = ColorsKt.m9434b(jM9409c, composerMo14944y, (i20 >> 9) & 14);
                            i20 &= -57345;
                            j8 = jM9434b18;
                        } else {
                            j8 = j6;
                        }
                        j9 = jM9409c;
                        f5 = fM9279b;
                        i22 = i20;
                        function9 = function8;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-423121424, i7, i22, "androidx.compose.material.BottomSheetScaffold (BottomSheetScaffold.kt:348)");
                    }
                    Modifier modifierM5460f9 = SizeKt.m5460f(modifier2, 0.0f, 1, null);
                    final BottomSheetScaffoldState bottomSheetScaffoldState11 = bottomSheetScaffoldStateM9291k;
                    final Function2 function111113 = function9;
                    final Function2 function111114 = function7;
                    final float f1116 = fM9280c;
                    final int i2113 = iM9685b;
                    final boolean z13 = z3;
                    final Shape shape11 = large;
                    final float f1117 = f5;
                    final long j1113 = j7;
                    final long j1114 = jM9434b;
                    final Function3 function111115 = function3M9449a;
                    Function2<Composer, Integer, Unit> function111116 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9298b(Composer composer2, int i2114) {
                            if ((i2114 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-131096268, i2114, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous> (BottomSheetScaffold.kt:355)");
                            }
                            BottomSheetState bottomSheetState = bottomSheetScaffoldState11.getBottomSheetState();
                            Function2 function111117 = function111113;
                            final Function3 function111118 = function6;
                            final float f1118 = f1116;
                            ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(1143451324, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9299b(Composer composer3, int i2115) {
                                    if ((i2115 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1143451324, i2115, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:357)");
                                    }
                                    function111118.invoke(PaddingKt.m5387e(0.0f, 0.0f, 0.0f, f1118, 7, null), composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9299b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            final boolean z14 = z13;
                            final BottomSheetScaffoldState bottomSheetScaffoldState12 = bottomSheetScaffoldState11;
                            final float f1119 = f1116;
                            final Shape shape12 = shape11;
                            final float f11110 = f1117;
                            final long j1115 = j1113;
                            final long j1116 = j1114;
                            final Function3 function111119 = function3;
                            ComposableLambda composableLambdaM16516e2 = ComposableLambdaKt.m16516e(1856649243, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9300b(Composer composer3, int i2115) {
                                    Modifier modifierM19235b;
                                    if ((i2115 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1856649243, i2115, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:359)");
                                    }
                                    if (z14) {
                                        composer3.mo14936q(981693420);
                                        Modifier.Companion companion = Modifier.INSTANCE;
                                        boolean zMo14935p = composer3.mo14935p(bottomSheetScaffoldState12.getBottomSheetState().getAnchoredDraggableState());
                                        BottomSheetScaffoldState bottomSheetScaffoldState13 = bottomSheetScaffoldState12;
                                        Object objMo14909L = composer3.mo14909L();
                                        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                            objMo14909L = BottomSheetScaffoldKt.m9284d(bottomSheetScaffoldState13.getBottomSheetState().getAnchoredDraggableState(), Orientation.Vertical);
                                            composer3.mo14902E(objMo14909L);
                                        }
                                        modifierM19235b = NestedScrollModifierKt.m19235b(companion, (NestedScrollConnection) objMo14909L, null, 2, null);
                                        composer3.mo14933n();
                                    } else {
                                        composer3.mo14936q(447326218);
                                        composer3.mo14933n();
                                        modifierM19235b = Modifier.INSTANCE;
                                    }
                                    BottomSheetScaffoldKt.m9281a(bottomSheetScaffoldState12.getBottomSheetState(), z14, shape12, f11110, j1115, j1116, f1119, SizeKt.m5468n(SizeKt.m5462h(modifierM19235b, 0.0f, 1, null), f1119, 0.0f, 2, null), function111119, composer3, 0, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9300b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            Function2 function20 = function111114;
                            final Function3 function21 = function111115;
                            final BottomSheetScaffoldState bottomSheetScaffoldState13 = bottomSheetScaffoldState11;
                            ComposableLambda composableLambdaM16516e3 = ComposableLambdaKt.m16516e(-1011922215, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9301b(Composer composer3, int i2115) {
                                    if ((i2115 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1011922215, i2115, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:386)");
                                    }
                                    function21.invoke(bottomSheetScaffoldState13.getSnackbarHostState(), composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9301b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            float f11111 = f1116;
                            boolean zMo14935p = composer2.mo14935p(bottomSheetScaffoldState11);
                            final BottomSheetScaffoldState bottomSheetScaffoldState14 = bottomSheetScaffoldState11;
                            Object objMo14909L = composer2.mo14909L();
                            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new Function0<Float>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1$4$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Float invoke() {
                                        return Float.valueOf(bottomSheetScaffoldState14.getBottomSheetState().m9318f());
                                    }
                                };
                                composer2.mo14902E(objMo14909L);
                            }
                            BottomSheetScaffoldKt.m9283c(function111117, composableLambdaM16516e, composableLambdaM16516e2, function20, composableLambdaM16516e3, f11111, (Function0) objMo14909L, i2113, bottomSheetState, composer2, 25008);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9298b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    };
                    Function2 function111117 = function9;
                    float f1118 = f5;
                    int i2114 = i22 >> 3;
                    SurfaceKt.m10177a(modifierM5460f9, null, j9, j8, null, 0.0f, ComposableLambdaKt.m16516e(-131096268, true, function111116, composerMo14944y, 54), composerMo14944y, (i2114 & 7168) | (i2114 & 896) | 1572864, 50);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function10 = function3M9449a;
                    modifier3 = modifier2;
                    bottomSheetScaffoldState2 = bottomSheetScaffoldStateM9291k;
                    f6 = fM9280c;
                    j10 = jM9434b;
                    function11 = function111117;
                    f7 = f1118;
                    shape2 = large;
                    function12 = function7;
                    i23 = iM9685b;
                    z4 = z3;
                    j11 = j7;
                    j12 = j8;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final float f1119 = f6;
                    final long j1115 = j9;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9303b(Composer composer2, int i2115) {
                            BottomSheetScaffoldKt.m9282b(function3, modifier3, bottomSheetScaffoldState2, function11, function10, function12, i23, z4, shape2, f7, j11, j10, f1119, j1115, j12, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9303b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 24576;
            function3M9449a = function4;
            i14 = i6 & 32;
            if (i14 != 0) {
                i7 |= 196608;
                function7 = function5;
            } else {
                function7 = function5;
                if ((i4 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function7)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i7 |= i15;
                }
            }
            i16 = i6 & 64;
            if (i16 != 0) {
                i7 |= 1572864;
                iM9685b = i3;
            } else {
                iM9685b = i3;
                if ((i4 & 1572864) == 0) {
                    if (composerMo14944y.mo14940u(iM9685b)) {
                        i17 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i17 = 524288;
                    }
                    i7 |= i17;
                }
            }
            i18 = i6 & 128;
            if (i18 != 0) {
                i7 |= 12582912;
                z3 = z2;
            } else {
                z3 = z2;
                if ((i4 & 12582912) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i19 = 8388608;
                    } else {
                        i19 = 4194304;
                    }
                    i7 |= i19;
                }
            }
            if ((i4 & 100663296) != 0) {
                i7 |= ((i6 & 256) == 0 || !composerMo14944y.mo14935p(shape)) ? 33554432 : 67108864;
            }
            if ((i4 & DriveFile.MODE_READ_WRITE) != 0) {
                i7 |= ((i6 & 512) == 0 || !composerMo14944y.mo14939t(f3)) ? DriveFile.MODE_READ_ONLY : DriveFile.MODE_WRITE_ONLY;
            }
            if ((i5 & 6) == 0) {
                if ((i6 & 1024) == 0) {
                    i24 = 2;
                } else {
                    i24 = 2;
                }
                i20 = i5 | i24;
            } else {
                i20 = i5;
            }
            if ((i5 & 48) != 0) {
                i20 |= ((i6 & C13781a.f101803n) == 0 || !composerMo14944y.mo14941v(j4)) ? 16 : 32;
            }
            if ((i5 & 384) != 0) {
                i20 |= ((i6 & 4096) == 0 || !composerMo14944y.mo14939t(f4)) ? 128 : 256;
            }
            if ((i5 & 3072) != 0) {
                if ((i6 & Segment.SIZE) == 0) {
                    i9 = C13781a.f101803n;
                }
                i20 |= i9;
            }
            if ((i5 & 24576) != 0) {
                if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                    i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i20 |= i12;
            }
            if ((i6 & 32768) != 0) {
                i20 |= 196608;
            } else if ((i5 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function6)) {
                    i21 = 131072;
                } else {
                    i21 = 65536;
                }
                i20 |= i21;
            }
            if ((i7 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i6 & 4) != 0) {
                        i7 &= -897;
                        bottomSheetScaffoldStateM9291k = m9291k(null, null, composerMo14944y, 0, 3);
                    }
                    if (i8 != 0) {
                        function8 = null;
                    } else {
                        function8 = function2;
                    }
                    if (i11 != 0) {
                        function3M9449a = ComposableSingletons$BottomSheetScaffoldKt.f12797a.m9449a();
                    }
                    if (i14 != 0) {
                        function7 = null;
                    }
                    if (i16 != 0) {
                        iM9685b = FabPosition.INSTANCE.m9685b();
                    }
                    if (i18 != 0) {
                        z3 = true;
                    }
                    if ((i6 & 256) != 0) {
                        large = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getLarge();
                        i7 &= -234881025;
                    } else {
                        large = shape;
                    }
                    if ((i6 & 512) != 0) {
                        fM9279b = BottomSheetScaffoldDefaults.f12484a.m9279b();
                        i7 &= -1879048193;
                    } else {
                        fM9279b = f3;
                    }
                    if ((i6 & 1024) != 0) {
                        i20 &= -15;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i6 & C13781a.f101803n) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, i20 & 14);
                        i20 &= -113;
                    } else {
                        jM9434b = j4;
                    }
                    if ((i6 & 4096) != 0) {
                        fM9280c = BottomSheetScaffoldDefaults.f12484a.m9280c();
                        i20 &= -897;
                    } else {
                        fM9280c = f4;
                    }
                    j7 = jM9420n;
                    if ((i6 & Segment.SIZE) != 0) {
                        jM9409c = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9409c();
                        i20 &= -7169;
                    } else {
                        jM9409c = j5;
                    }
                    function3M9449a = function3M9449a;
                    if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        long jM9434b19 = ColorsKt.m9434b(jM9409c, composerMo14944y, (i20 >> 9) & 14);
                        i20 &= -57345;
                        j8 = jM9434b19;
                    } else {
                        j8 = j6;
                    }
                    j9 = jM9409c;
                    f5 = fM9279b;
                    i22 = i20;
                    function9 = function8;
                } else {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i6 & 4) != 0) {
                        i7 &= -897;
                        bottomSheetScaffoldStateM9291k = m9291k(null, null, composerMo14944y, 0, 3);
                    }
                    if (i8 != 0) {
                        function8 = null;
                    } else {
                        function8 = function2;
                    }
                    if (i11 != 0) {
                        function3M9449a = ComposableSingletons$BottomSheetScaffoldKt.f12797a.m9449a();
                    }
                    if (i14 != 0) {
                        function7 = null;
                    }
                    if (i16 != 0) {
                        iM9685b = FabPosition.INSTANCE.m9685b();
                    }
                    if (i18 != 0) {
                        z3 = true;
                    }
                    if ((i6 & 256) != 0) {
                        large = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getLarge();
                        i7 &= -234881025;
                    } else {
                        large = shape;
                    }
                    if ((i6 & 512) != 0) {
                        fM9279b = BottomSheetScaffoldDefaults.f12484a.m9279b();
                        i7 &= -1879048193;
                    } else {
                        fM9279b = f3;
                    }
                    if ((i6 & 1024) != 0) {
                        i20 &= -15;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i6 & C13781a.f101803n) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, i20 & 14);
                        i20 &= -113;
                    } else {
                        jM9434b = j4;
                    }
                    if ((i6 & 4096) != 0) {
                        fM9280c = BottomSheetScaffoldDefaults.f12484a.m9280c();
                        i20 &= -897;
                    } else {
                        fM9280c = f4;
                    }
                    j7 = jM9420n;
                    if ((i6 & Segment.SIZE) != 0) {
                        jM9409c = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9409c();
                        i20 &= -7169;
                    } else {
                        jM9409c = j5;
                    }
                    function3M9449a = function3M9449a;
                    if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        long jM9434b110 = ColorsKt.m9434b(jM9409c, composerMo14944y, (i20 >> 9) & 14);
                        i20 &= -57345;
                        j8 = jM9434b110;
                    } else {
                        j8 = j6;
                    }
                    j9 = jM9409c;
                    f5 = fM9279b;
                    i22 = i20;
                    function9 = function8;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-423121424, i7, i22, "androidx.compose.material.BottomSheetScaffold (BottomSheetScaffold.kt:348)");
                }
                Modifier modifierM5460f10 = SizeKt.m5460f(modifier2, 0.0f, 1, null);
                final BottomSheetScaffoldState bottomSheetScaffoldState12 = bottomSheetScaffoldStateM9291k;
                final Function2 function111118 = function9;
                final Function2 function111119 = function7;
                final float f11110 = fM9280c;
                final int i2115 = iM9685b;
                final boolean z14 = z3;
                final Shape shape12 = large;
                final float f11111 = f5;
                final long j1116 = j7;
                final long j1117 = jM9434b;
                final Function3 function1111110 = function3M9449a;
                Function2<Composer, Integer, Unit> function1111111 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9298b(Composer composer2, int i2116) {
                        if ((i2116 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-131096268, i2116, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous> (BottomSheetScaffold.kt:355)");
                        }
                        BottomSheetState bottomSheetState = bottomSheetScaffoldState12.getBottomSheetState();
                        Function2 function1111112 = function111118;
                        final Function3 function1111113 = function6;
                        final float f11112 = f11110;
                        ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(1143451324, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9299b(Composer composer3, int i2117) {
                                if ((i2117 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1143451324, i2117, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:357)");
                                }
                                function1111113.invoke(PaddingKt.m5387e(0.0f, 0.0f, 0.0f, f11112, 7, null), composer3, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9299b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54);
                        final boolean z15 = z14;
                        final BottomSheetScaffoldState bottomSheetScaffoldState13 = bottomSheetScaffoldState12;
                        final float f11113 = f11110;
                        final Shape shape13 = shape12;
                        final float f11114 = f11111;
                        final long j1118 = j1116;
                        final long j1119 = j1117;
                        final Function3 function1111114 = function3;
                        ComposableLambda composableLambdaM16516e2 = ComposableLambdaKt.m16516e(1856649243, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9300b(Composer composer3, int i2117) {
                                Modifier modifierM19235b;
                                if ((i2117 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1856649243, i2117, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:359)");
                                }
                                if (z15) {
                                    composer3.mo14936q(981693420);
                                    Modifier.Companion companion = Modifier.INSTANCE;
                                    boolean zMo14935p = composer3.mo14935p(bottomSheetScaffoldState13.getBottomSheetState().getAnchoredDraggableState());
                                    BottomSheetScaffoldState bottomSheetScaffoldState14 = bottomSheetScaffoldState13;
                                    Object objMo14909L = composer3.mo14909L();
                                    if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                        objMo14909L = BottomSheetScaffoldKt.m9284d(bottomSheetScaffoldState14.getBottomSheetState().getAnchoredDraggableState(), Orientation.Vertical);
                                        composer3.mo14902E(objMo14909L);
                                    }
                                    modifierM19235b = NestedScrollModifierKt.m19235b(companion, (NestedScrollConnection) objMo14909L, null, 2, null);
                                    composer3.mo14933n();
                                } else {
                                    composer3.mo14936q(447326218);
                                    composer3.mo14933n();
                                    modifierM19235b = Modifier.INSTANCE;
                                }
                                BottomSheetScaffoldKt.m9281a(bottomSheetScaffoldState13.getBottomSheetState(), z15, shape13, f11114, j1118, j1119, f11113, SizeKt.m5468n(SizeKt.m5462h(modifierM19235b, 0.0f, 1, null), f11113, 0.0f, 2, null), function1111114, composer3, 0, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9300b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54);
                        Function2 function20 = function111119;
                        final Function3 function21 = function1111110;
                        final BottomSheetScaffoldState bottomSheetScaffoldState14 = bottomSheetScaffoldState12;
                        ComposableLambda composableLambdaM16516e3 = ComposableLambdaKt.m16516e(-1011922215, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9301b(Composer composer3, int i2117) {
                                if ((i2117 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1011922215, i2117, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:386)");
                                }
                                function21.invoke(bottomSheetScaffoldState14.getSnackbarHostState(), composer3, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9301b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54);
                        float f11115 = f11110;
                        boolean zMo14935p = composer2.mo14935p(bottomSheetScaffoldState12);
                        final BottomSheetScaffoldState bottomSheetScaffoldState15 = bottomSheetScaffoldState12;
                        Object objMo14909L = composer2.mo14909L();
                        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = new Function0<Float>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1$4$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Float invoke() {
                                    return Float.valueOf(bottomSheetScaffoldState15.getBottomSheetState().m9318f());
                                }
                            };
                            composer2.mo14902E(objMo14909L);
                        }
                        BottomSheetScaffoldKt.m9283c(function1111112, composableLambdaM16516e, composableLambdaM16516e2, function20, composableLambdaM16516e3, f11115, (Function0) objMo14909L, i2115, bottomSheetState, composer2, 25008);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9298b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                };
                Function2 function1111112 = function9;
                float f11112 = f5;
                int i2116 = i22 >> 3;
                SurfaceKt.m10177a(modifierM5460f10, null, j9, j8, null, 0.0f, ComposableLambdaKt.m16516e(-131096268, true, function1111111, composerMo14944y, 54), composerMo14944y, (i2116 & 7168) | (i2116 & 896) | 1572864, 50);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function10 = function3M9449a;
                modifier3 = modifier2;
                bottomSheetScaffoldState2 = bottomSheetScaffoldStateM9291k;
                f6 = fM9280c;
                j10 = jM9434b;
                function11 = function1111112;
                f7 = f11112;
                shape2 = large;
                function12 = function7;
                i23 = iM9685b;
                z4 = z3;
                j11 = j7;
                j12 = j8;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i6 & 4) != 0) {
                        i7 &= -897;
                        bottomSheetScaffoldStateM9291k = m9291k(null, null, composerMo14944y, 0, 3);
                    }
                    if (i8 != 0) {
                        function8 = null;
                    } else {
                        function8 = function2;
                    }
                    if (i11 != 0) {
                        function3M9449a = ComposableSingletons$BottomSheetScaffoldKt.f12797a.m9449a();
                    }
                    if (i14 != 0) {
                        function7 = null;
                    }
                    if (i16 != 0) {
                        iM9685b = FabPosition.INSTANCE.m9685b();
                    }
                    if (i18 != 0) {
                        z3 = true;
                    }
                    if ((i6 & 256) != 0) {
                        large = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getLarge();
                        i7 &= -234881025;
                    } else {
                        large = shape;
                    }
                    if ((i6 & 512) != 0) {
                        fM9279b = BottomSheetScaffoldDefaults.f12484a.m9279b();
                        i7 &= -1879048193;
                    } else {
                        fM9279b = f3;
                    }
                    if ((i6 & 1024) != 0) {
                        i20 &= -15;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i6 & C13781a.f101803n) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, i20 & 14);
                        i20 &= -113;
                    } else {
                        jM9434b = j4;
                    }
                    if ((i6 & 4096) != 0) {
                        fM9280c = BottomSheetScaffoldDefaults.f12484a.m9280c();
                        i20 &= -897;
                    } else {
                        fM9280c = f4;
                    }
                    j7 = jM9420n;
                    if ((i6 & Segment.SIZE) != 0) {
                        jM9409c = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9409c();
                        i20 &= -7169;
                    } else {
                        jM9409c = j5;
                    }
                    function3M9449a = function3M9449a;
                    if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        long jM9434b111 = ColorsKt.m9434b(jM9409c, composerMo14944y, (i20 >> 9) & 14);
                        i20 &= -57345;
                        j8 = jM9434b111;
                    } else {
                        j8 = j6;
                    }
                    j9 = jM9409c;
                    f5 = fM9279b;
                    i22 = i20;
                    function9 = function8;
                } else {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i6 & 4) != 0) {
                        i7 &= -897;
                        bottomSheetScaffoldStateM9291k = m9291k(null, null, composerMo14944y, 0, 3);
                    }
                    if (i8 != 0) {
                        function8 = null;
                    } else {
                        function8 = function2;
                    }
                    if (i11 != 0) {
                        function3M9449a = ComposableSingletons$BottomSheetScaffoldKt.f12797a.m9449a();
                    }
                    if (i14 != 0) {
                        function7 = null;
                    }
                    if (i16 != 0) {
                        iM9685b = FabPosition.INSTANCE.m9685b();
                    }
                    if (i18 != 0) {
                        z3 = true;
                    }
                    if ((i6 & 256) != 0) {
                        large = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getLarge();
                        i7 &= -234881025;
                    } else {
                        large = shape;
                    }
                    if ((i6 & 512) != 0) {
                        fM9279b = BottomSheetScaffoldDefaults.f12484a.m9279b();
                        i7 &= -1879048193;
                    } else {
                        fM9279b = f3;
                    }
                    if ((i6 & 1024) != 0) {
                        i20 &= -15;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i6 & C13781a.f101803n) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, i20 & 14);
                        i20 &= -113;
                    } else {
                        jM9434b = j4;
                    }
                    if ((i6 & 4096) != 0) {
                        fM9280c = BottomSheetScaffoldDefaults.f12484a.m9280c();
                        i20 &= -897;
                    } else {
                        fM9280c = f4;
                    }
                    j7 = jM9420n;
                    if ((i6 & Segment.SIZE) != 0) {
                        jM9409c = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9409c();
                        i20 &= -7169;
                    } else {
                        jM9409c = j5;
                    }
                    function3M9449a = function3M9449a;
                    if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        long jM9434b112 = ColorsKt.m9434b(jM9409c, composerMo14944y, (i20 >> 9) & 14);
                        i20 &= -57345;
                        j8 = jM9434b112;
                    } else {
                        j8 = j6;
                    }
                    j9 = jM9409c;
                    f5 = fM9279b;
                    i22 = i20;
                    function9 = function8;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-423121424, i7, i22, "androidx.compose.material.BottomSheetScaffold (BottomSheetScaffold.kt:348)");
                }
                Modifier modifierM5460f11 = SizeKt.m5460f(modifier2, 0.0f, 1, null);
                final BottomSheetScaffoldState bottomSheetScaffoldState13 = bottomSheetScaffoldStateM9291k;
                final Function2 function1111113 = function9;
                final Function2 function1111114 = function7;
                final float f11113 = fM9280c;
                final int i2117 = iM9685b;
                final boolean z15 = z3;
                final Shape shape13 = large;
                final float f11114 = f5;
                final long j1118 = j7;
                final long j1119 = jM9434b;
                final Function3 function1111115 = function3M9449a;
                Function2<Composer, Integer, Unit> function1111116 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9298b(Composer composer2, int i2118) {
                        if ((i2118 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-131096268, i2118, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous> (BottomSheetScaffold.kt:355)");
                        }
                        BottomSheetState bottomSheetState = bottomSheetScaffoldState13.getBottomSheetState();
                        Function2 function1111117 = function1111113;
                        final Function3 function1111118 = function6;
                        final float f11115 = f11113;
                        ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(1143451324, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9299b(Composer composer3, int i2119) {
                                if ((i2119 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1143451324, i2119, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:357)");
                                }
                                function1111118.invoke(PaddingKt.m5387e(0.0f, 0.0f, 0.0f, f11115, 7, null), composer3, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9299b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54);
                        final boolean z16 = z15;
                        final BottomSheetScaffoldState bottomSheetScaffoldState14 = bottomSheetScaffoldState13;
                        final float f11116 = f11113;
                        final Shape shape14 = shape13;
                        final float f11117 = f11114;
                        final long j11110 = j1118;
                        final long j11111 = j1119;
                        final Function3 function1111119 = function3;
                        ComposableLambda composableLambdaM16516e2 = ComposableLambdaKt.m16516e(1856649243, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9300b(Composer composer3, int i2119) {
                                Modifier modifierM19235b;
                                if ((i2119 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1856649243, i2119, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:359)");
                                }
                                if (z16) {
                                    composer3.mo14936q(981693420);
                                    Modifier.Companion companion = Modifier.INSTANCE;
                                    boolean zMo14935p = composer3.mo14935p(bottomSheetScaffoldState14.getBottomSheetState().getAnchoredDraggableState());
                                    BottomSheetScaffoldState bottomSheetScaffoldState15 = bottomSheetScaffoldState14;
                                    Object objMo14909L = composer3.mo14909L();
                                    if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                        objMo14909L = BottomSheetScaffoldKt.m9284d(bottomSheetScaffoldState15.getBottomSheetState().getAnchoredDraggableState(), Orientation.Vertical);
                                        composer3.mo14902E(objMo14909L);
                                    }
                                    modifierM19235b = NestedScrollModifierKt.m19235b(companion, (NestedScrollConnection) objMo14909L, null, 2, null);
                                    composer3.mo14933n();
                                } else {
                                    composer3.mo14936q(447326218);
                                    composer3.mo14933n();
                                    modifierM19235b = Modifier.INSTANCE;
                                }
                                BottomSheetScaffoldKt.m9281a(bottomSheetScaffoldState14.getBottomSheetState(), z16, shape14, f11117, j11110, j11111, f11116, SizeKt.m5468n(SizeKt.m5462h(modifierM19235b, 0.0f, 1, null), f11116, 0.0f, 2, null), function1111119, composer3, 0, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9300b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54);
                        Function2 function20 = function1111114;
                        final Function3 function21 = function1111115;
                        final BottomSheetScaffoldState bottomSheetScaffoldState15 = bottomSheetScaffoldState13;
                        ComposableLambda composableLambdaM16516e3 = ComposableLambdaKt.m16516e(-1011922215, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9301b(Composer composer3, int i2119) {
                                if ((i2119 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1011922215, i2119, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:386)");
                                }
                                function21.invoke(bottomSheetScaffoldState15.getSnackbarHostState(), composer3, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9301b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54);
                        float f11118 = f11113;
                        boolean zMo14935p = composer2.mo14935p(bottomSheetScaffoldState13);
                        final BottomSheetScaffoldState bottomSheetScaffoldState16 = bottomSheetScaffoldState13;
                        Object objMo14909L = composer2.mo14909L();
                        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = new Function0<Float>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1$4$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Float invoke() {
                                    return Float.valueOf(bottomSheetScaffoldState16.getBottomSheetState().m9318f());
                                }
                            };
                            composer2.mo14902E(objMo14909L);
                        }
                        BottomSheetScaffoldKt.m9283c(function1111117, composableLambdaM16516e, composableLambdaM16516e2, function20, composableLambdaM16516e3, f11118, (Function0) objMo14909L, i2117, bottomSheetState, composer2, 25008);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9298b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                };
                Function2 function1111117 = function9;
                float f11115 = f5;
                int i2118 = i22 >> 3;
                SurfaceKt.m10177a(modifierM5460f11, null, j9, j8, null, 0.0f, ComposableLambdaKt.m16516e(-131096268, true, function1111116, composerMo14944y, 54), composerMo14944y, (i2118 & 7168) | (i2118 & 896) | 1572864, 50);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function10 = function3M9449a;
                modifier3 = modifier2;
                bottomSheetScaffoldState2 = bottomSheetScaffoldStateM9291k;
                f6 = fM9280c;
                j10 = jM9434b;
                function11 = function1111117;
                f7 = f11115;
                shape2 = large;
                function12 = function7;
                i23 = iM9685b;
                z4 = z3;
                j11 = j7;
                j12 = j8;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final float f11116 = f6;
                final long j11110 = j9;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9303b(Composer composer2, int i2119) {
                        BottomSheetScaffoldKt.m9282b(function3, modifier3, bottomSheetScaffoldState2, function11, function10, function12, i23, z4, shape2, f7, j11, j10, f11116, j11110, j12, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9303b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i7 |= 3072;
        i11 = i6 & 16;
        i12 = Segment.SIZE;
        if (i11 != 0) {
            if ((i4 & 24576) == 0) {
                function3M9449a = function4;
                if (composerMo14944y.mo14911N(function3M9449a)) {
                    i13 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i13 = Segment.SIZE;
                }
                i7 |= i13;
            }
            i14 = i6 & 32;
            if (i14 != 0) {
                i7 |= 196608;
                function7 = function5;
            } else {
                function7 = function5;
                if ((i4 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function7)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i7 |= i15;
                }
            }
            i16 = i6 & 64;
            if (i16 != 0) {
                i7 |= 1572864;
                iM9685b = i3;
            } else {
                iM9685b = i3;
                if ((i4 & 1572864) == 0) {
                    if (composerMo14944y.mo14940u(iM9685b)) {
                        i17 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i17 = 524288;
                    }
                    i7 |= i17;
                }
            }
            i18 = i6 & 128;
            if (i18 != 0) {
                i7 |= 12582912;
                z3 = z2;
            } else {
                z3 = z2;
                if ((i4 & 12582912) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i19 = 8388608;
                    } else {
                        i19 = 4194304;
                    }
                    i7 |= i19;
                }
            }
            if ((i4 & 100663296) != 0) {
                i7 |= ((i6 & 256) == 0 || !composerMo14944y.mo14935p(shape)) ? 33554432 : 67108864;
            }
            if ((i4 & DriveFile.MODE_READ_WRITE) != 0) {
                i7 |= ((i6 & 512) == 0 || !composerMo14944y.mo14939t(f3)) ? DriveFile.MODE_READ_ONLY : DriveFile.MODE_WRITE_ONLY;
            }
            if ((i5 & 6) == 0) {
                if ((i6 & 1024) == 0) {
                    i24 = 2;
                } else {
                    i24 = 2;
                }
                i20 = i5 | i24;
            } else {
                i20 = i5;
            }
            if ((i5 & 48) != 0) {
                i20 |= ((i6 & C13781a.f101803n) == 0 || !composerMo14944y.mo14941v(j4)) ? 16 : 32;
            }
            if ((i5 & 384) != 0) {
                i20 |= ((i6 & 4096) == 0 || !composerMo14944y.mo14939t(f4)) ? 128 : 256;
            }
            if ((i5 & 3072) != 0) {
                if ((i6 & Segment.SIZE) == 0) {
                    i9 = C13781a.f101803n;
                }
                i20 |= i9;
            }
            if ((i5 & 24576) != 0) {
                if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                    i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i20 |= i12;
            }
            if ((i6 & 32768) != 0) {
                i20 |= 196608;
            } else if ((i5 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function6)) {
                    i21 = 131072;
                } else {
                    i21 = 65536;
                }
                i20 |= i21;
            }
            if ((i7 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i6 & 4) != 0) {
                        i7 &= -897;
                        bottomSheetScaffoldStateM9291k = m9291k(null, null, composerMo14944y, 0, 3);
                    }
                    if (i8 != 0) {
                        function8 = null;
                    } else {
                        function8 = function2;
                    }
                    if (i11 != 0) {
                        function3M9449a = ComposableSingletons$BottomSheetScaffoldKt.f12797a.m9449a();
                    }
                    if (i14 != 0) {
                        function7 = null;
                    }
                    if (i16 != 0) {
                        iM9685b = FabPosition.INSTANCE.m9685b();
                    }
                    if (i18 != 0) {
                        z3 = true;
                    }
                    if ((i6 & 256) != 0) {
                        large = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getLarge();
                        i7 &= -234881025;
                    } else {
                        large = shape;
                    }
                    if ((i6 & 512) != 0) {
                        fM9279b = BottomSheetScaffoldDefaults.f12484a.m9279b();
                        i7 &= -1879048193;
                    } else {
                        fM9279b = f3;
                    }
                    if ((i6 & 1024) != 0) {
                        i20 &= -15;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i6 & C13781a.f101803n) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, i20 & 14);
                        i20 &= -113;
                    } else {
                        jM9434b = j4;
                    }
                    if ((i6 & 4096) != 0) {
                        fM9280c = BottomSheetScaffoldDefaults.f12484a.m9280c();
                        i20 &= -897;
                    } else {
                        fM9280c = f4;
                    }
                    j7 = jM9420n;
                    if ((i6 & Segment.SIZE) != 0) {
                        jM9409c = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9409c();
                        i20 &= -7169;
                    } else {
                        jM9409c = j5;
                    }
                    function3M9449a = function3M9449a;
                    if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        long jM9434b113 = ColorsKt.m9434b(jM9409c, composerMo14944y, (i20 >> 9) & 14);
                        i20 &= -57345;
                        j8 = jM9434b113;
                    } else {
                        j8 = j6;
                    }
                    j9 = jM9409c;
                    f5 = fM9279b;
                    i22 = i20;
                    function9 = function8;
                } else {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i6 & 4) != 0) {
                        i7 &= -897;
                        bottomSheetScaffoldStateM9291k = m9291k(null, null, composerMo14944y, 0, 3);
                    }
                    if (i8 != 0) {
                        function8 = null;
                    } else {
                        function8 = function2;
                    }
                    if (i11 != 0) {
                        function3M9449a = ComposableSingletons$BottomSheetScaffoldKt.f12797a.m9449a();
                    }
                    if (i14 != 0) {
                        function7 = null;
                    }
                    if (i16 != 0) {
                        iM9685b = FabPosition.INSTANCE.m9685b();
                    }
                    if (i18 != 0) {
                        z3 = true;
                    }
                    if ((i6 & 256) != 0) {
                        large = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getLarge();
                        i7 &= -234881025;
                    } else {
                        large = shape;
                    }
                    if ((i6 & 512) != 0) {
                        fM9279b = BottomSheetScaffoldDefaults.f12484a.m9279b();
                        i7 &= -1879048193;
                    } else {
                        fM9279b = f3;
                    }
                    if ((i6 & 1024) != 0) {
                        i20 &= -15;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i6 & C13781a.f101803n) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, i20 & 14);
                        i20 &= -113;
                    } else {
                        jM9434b = j4;
                    }
                    if ((i6 & 4096) != 0) {
                        fM9280c = BottomSheetScaffoldDefaults.f12484a.m9280c();
                        i20 &= -897;
                    } else {
                        fM9280c = f4;
                    }
                    j7 = jM9420n;
                    if ((i6 & Segment.SIZE) != 0) {
                        jM9409c = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9409c();
                        i20 &= -7169;
                    } else {
                        jM9409c = j5;
                    }
                    function3M9449a = function3M9449a;
                    if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        long jM9434b114 = ColorsKt.m9434b(jM9409c, composerMo14944y, (i20 >> 9) & 14);
                        i20 &= -57345;
                        j8 = jM9434b114;
                    } else {
                        j8 = j6;
                    }
                    j9 = jM9409c;
                    f5 = fM9279b;
                    i22 = i20;
                    function9 = function8;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-423121424, i7, i22, "androidx.compose.material.BottomSheetScaffold (BottomSheetScaffold.kt:348)");
                }
                Modifier modifierM5460f12 = SizeKt.m5460f(modifier2, 0.0f, 1, null);
                final BottomSheetScaffoldState bottomSheetScaffoldState14 = bottomSheetScaffoldStateM9291k;
                final Function2 function1111118 = function9;
                final Function2 function1111119 = function7;
                final float f11117 = fM9280c;
                final int i2119 = iM9685b;
                final boolean z16 = z3;
                final Shape shape14 = large;
                final float f11118 = f5;
                final long j11111 = j7;
                final long j11112 = jM9434b;
                final Function3 function11111110 = function3M9449a;
                Function2<Composer, Integer, Unit> function11111111 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9298b(Composer composer2, int i21110) {
                        if ((i21110 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-131096268, i21110, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous> (BottomSheetScaffold.kt:355)");
                        }
                        BottomSheetState bottomSheetState = bottomSheetScaffoldState14.getBottomSheetState();
                        Function2 function11111112 = function1111118;
                        final Function3 function11111113 = function6;
                        final float f11119 = f11117;
                        ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(1143451324, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9299b(Composer composer3, int i21111) {
                                if ((i21111 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1143451324, i21111, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:357)");
                                }
                                function11111113.invoke(PaddingKt.m5387e(0.0f, 0.0f, 0.0f, f11119, 7, null), composer3, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9299b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54);
                        final boolean z17 = z16;
                        final BottomSheetScaffoldState bottomSheetScaffoldState15 = bottomSheetScaffoldState14;
                        final float f111110 = f11117;
                        final Shape shape15 = shape14;
                        final float f111111 = f11118;
                        final long j11113 = j11111;
                        final long j11114 = j11112;
                        final Function3 function11111114 = function3;
                        ComposableLambda composableLambdaM16516e2 = ComposableLambdaKt.m16516e(1856649243, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9300b(Composer composer3, int i21111) {
                                Modifier modifierM19235b;
                                if ((i21111 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1856649243, i21111, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:359)");
                                }
                                if (z17) {
                                    composer3.mo14936q(981693420);
                                    Modifier.Companion companion = Modifier.INSTANCE;
                                    boolean zMo14935p = composer3.mo14935p(bottomSheetScaffoldState15.getBottomSheetState().getAnchoredDraggableState());
                                    BottomSheetScaffoldState bottomSheetScaffoldState16 = bottomSheetScaffoldState15;
                                    Object objMo14909L = composer3.mo14909L();
                                    if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                        objMo14909L = BottomSheetScaffoldKt.m9284d(bottomSheetScaffoldState16.getBottomSheetState().getAnchoredDraggableState(), Orientation.Vertical);
                                        composer3.mo14902E(objMo14909L);
                                    }
                                    modifierM19235b = NestedScrollModifierKt.m19235b(companion, (NestedScrollConnection) objMo14909L, null, 2, null);
                                    composer3.mo14933n();
                                } else {
                                    composer3.mo14936q(447326218);
                                    composer3.mo14933n();
                                    modifierM19235b = Modifier.INSTANCE;
                                }
                                BottomSheetScaffoldKt.m9281a(bottomSheetScaffoldState15.getBottomSheetState(), z17, shape15, f111111, j11113, j11114, f111110, SizeKt.m5468n(SizeKt.m5462h(modifierM19235b, 0.0f, 1, null), f111110, 0.0f, 2, null), function11111114, composer3, 0, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9300b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54);
                        Function2 function20 = function1111119;
                        final Function3 function21 = function11111110;
                        final BottomSheetScaffoldState bottomSheetScaffoldState16 = bottomSheetScaffoldState14;
                        ComposableLambda composableLambdaM16516e3 = ComposableLambdaKt.m16516e(-1011922215, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9301b(Composer composer3, int i21111) {
                                if ((i21111 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1011922215, i21111, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:386)");
                                }
                                function21.invoke(bottomSheetScaffoldState16.getSnackbarHostState(), composer3, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9301b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54);
                        float f111112 = f11117;
                        boolean zMo14935p = composer2.mo14935p(bottomSheetScaffoldState14);
                        final BottomSheetScaffoldState bottomSheetScaffoldState17 = bottomSheetScaffoldState14;
                        Object objMo14909L = composer2.mo14909L();
                        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = new Function0<Float>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1$4$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Float invoke() {
                                    return Float.valueOf(bottomSheetScaffoldState17.getBottomSheetState().m9318f());
                                }
                            };
                            composer2.mo14902E(objMo14909L);
                        }
                        BottomSheetScaffoldKt.m9283c(function11111112, composableLambdaM16516e, composableLambdaM16516e2, function20, composableLambdaM16516e3, f111112, (Function0) objMo14909L, i2119, bottomSheetState, composer2, 25008);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9298b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                };
                Function2 function11111112 = function9;
                float f11119 = f5;
                int i21110 = i22 >> 3;
                SurfaceKt.m10177a(modifierM5460f12, null, j9, j8, null, 0.0f, ComposableLambdaKt.m16516e(-131096268, true, function11111111, composerMo14944y, 54), composerMo14944y, (i21110 & 7168) | (i21110 & 896) | 1572864, 50);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function10 = function3M9449a;
                modifier3 = modifier2;
                bottomSheetScaffoldState2 = bottomSheetScaffoldStateM9291k;
                f6 = fM9280c;
                j10 = jM9434b;
                function11 = function11111112;
                f7 = f11119;
                shape2 = large;
                function12 = function7;
                i23 = iM9685b;
                z4 = z3;
                j11 = j7;
                j12 = j8;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i6 & 4) != 0) {
                        i7 &= -897;
                        bottomSheetScaffoldStateM9291k = m9291k(null, null, composerMo14944y, 0, 3);
                    }
                    if (i8 != 0) {
                        function8 = null;
                    } else {
                        function8 = function2;
                    }
                    if (i11 != 0) {
                        function3M9449a = ComposableSingletons$BottomSheetScaffoldKt.f12797a.m9449a();
                    }
                    if (i14 != 0) {
                        function7 = null;
                    }
                    if (i16 != 0) {
                        iM9685b = FabPosition.INSTANCE.m9685b();
                    }
                    if (i18 != 0) {
                        z3 = true;
                    }
                    if ((i6 & 256) != 0) {
                        large = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getLarge();
                        i7 &= -234881025;
                    } else {
                        large = shape;
                    }
                    if ((i6 & 512) != 0) {
                        fM9279b = BottomSheetScaffoldDefaults.f12484a.m9279b();
                        i7 &= -1879048193;
                    } else {
                        fM9279b = f3;
                    }
                    if ((i6 & 1024) != 0) {
                        i20 &= -15;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i6 & C13781a.f101803n) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, i20 & 14);
                        i20 &= -113;
                    } else {
                        jM9434b = j4;
                    }
                    if ((i6 & 4096) != 0) {
                        fM9280c = BottomSheetScaffoldDefaults.f12484a.m9280c();
                        i20 &= -897;
                    } else {
                        fM9280c = f4;
                    }
                    j7 = jM9420n;
                    if ((i6 & Segment.SIZE) != 0) {
                        jM9409c = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9409c();
                        i20 &= -7169;
                    } else {
                        jM9409c = j5;
                    }
                    function3M9449a = function3M9449a;
                    if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        long jM9434b115 = ColorsKt.m9434b(jM9409c, composerMo14944y, (i20 >> 9) & 14);
                        i20 &= -57345;
                        j8 = jM9434b115;
                    } else {
                        j8 = j6;
                    }
                    j9 = jM9409c;
                    f5 = fM9279b;
                    i22 = i20;
                    function9 = function8;
                } else {
                    if (i25 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i6 & 4) != 0) {
                        i7 &= -897;
                        bottomSheetScaffoldStateM9291k = m9291k(null, null, composerMo14944y, 0, 3);
                    }
                    if (i8 != 0) {
                        function8 = null;
                    } else {
                        function8 = function2;
                    }
                    if (i11 != 0) {
                        function3M9449a = ComposableSingletons$BottomSheetScaffoldKt.f12797a.m9449a();
                    }
                    if (i14 != 0) {
                        function7 = null;
                    }
                    if (i16 != 0) {
                        iM9685b = FabPosition.INSTANCE.m9685b();
                    }
                    if (i18 != 0) {
                        z3 = true;
                    }
                    if ((i6 & 256) != 0) {
                        large = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getLarge();
                        i7 &= -234881025;
                    } else {
                        large = shape;
                    }
                    if ((i6 & 512) != 0) {
                        fM9279b = BottomSheetScaffoldDefaults.f12484a.m9279b();
                        i7 &= -1879048193;
                    } else {
                        fM9279b = f3;
                    }
                    if ((i6 & 1024) != 0) {
                        i20 &= -15;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i6 & C13781a.f101803n) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, i20 & 14);
                        i20 &= -113;
                    } else {
                        jM9434b = j4;
                    }
                    if ((i6 & 4096) != 0) {
                        fM9280c = BottomSheetScaffoldDefaults.f12484a.m9280c();
                        i20 &= -897;
                    } else {
                        fM9280c = f4;
                    }
                    j7 = jM9420n;
                    if ((i6 & Segment.SIZE) != 0) {
                        jM9409c = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9409c();
                        i20 &= -7169;
                    } else {
                        jM9409c = j5;
                    }
                    function3M9449a = function3M9449a;
                    if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        long jM9434b116 = ColorsKt.m9434b(jM9409c, composerMo14944y, (i20 >> 9) & 14);
                        i20 &= -57345;
                        j8 = jM9434b116;
                    } else {
                        j8 = j6;
                    }
                    j9 = jM9409c;
                    f5 = fM9279b;
                    i22 = i20;
                    function9 = function8;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-423121424, i7, i22, "androidx.compose.material.BottomSheetScaffold (BottomSheetScaffold.kt:348)");
                }
                Modifier modifierM5460f13 = SizeKt.m5460f(modifier2, 0.0f, 1, null);
                final BottomSheetScaffoldState bottomSheetScaffoldState15 = bottomSheetScaffoldStateM9291k;
                final Function2 function11111113 = function9;
                final Function2 function11111114 = function7;
                final float f111110 = fM9280c;
                final int i21111 = iM9685b;
                final boolean z17 = z3;
                final Shape shape15 = large;
                final float f111111 = f5;
                final long j11113 = j7;
                final long j11114 = jM9434b;
                final Function3 function11111115 = function3M9449a;
                Function2<Composer, Integer, Unit> function11111116 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9298b(Composer composer2, int i21112) {
                        if ((i21112 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-131096268, i21112, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous> (BottomSheetScaffold.kt:355)");
                        }
                        BottomSheetState bottomSheetState = bottomSheetScaffoldState15.getBottomSheetState();
                        Function2 function11111117 = function11111113;
                        final Function3 function11111118 = function6;
                        final float f111112 = f111110;
                        ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(1143451324, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9299b(Composer composer3, int i21113) {
                                if ((i21113 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1143451324, i21113, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:357)");
                                }
                                function11111118.invoke(PaddingKt.m5387e(0.0f, 0.0f, 0.0f, f111112, 7, null), composer3, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9299b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54);
                        final boolean z18 = z17;
                        final BottomSheetScaffoldState bottomSheetScaffoldState16 = bottomSheetScaffoldState15;
                        final float f111113 = f111110;
                        final Shape shape16 = shape15;
                        final float f111114 = f111111;
                        final long j11115 = j11113;
                        final long j11116 = j11114;
                        final Function3 function11111119 = function3;
                        ComposableLambda composableLambdaM16516e2 = ComposableLambdaKt.m16516e(1856649243, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9300b(Composer composer3, int i21113) {
                                Modifier modifierM19235b;
                                if ((i21113 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1856649243, i21113, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:359)");
                                }
                                if (z18) {
                                    composer3.mo14936q(981693420);
                                    Modifier.Companion companion = Modifier.INSTANCE;
                                    boolean zMo14935p = composer3.mo14935p(bottomSheetScaffoldState16.getBottomSheetState().getAnchoredDraggableState());
                                    BottomSheetScaffoldState bottomSheetScaffoldState17 = bottomSheetScaffoldState16;
                                    Object objMo14909L = composer3.mo14909L();
                                    if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                        objMo14909L = BottomSheetScaffoldKt.m9284d(bottomSheetScaffoldState17.getBottomSheetState().getAnchoredDraggableState(), Orientation.Vertical);
                                        composer3.mo14902E(objMo14909L);
                                    }
                                    modifierM19235b = NestedScrollModifierKt.m19235b(companion, (NestedScrollConnection) objMo14909L, null, 2, null);
                                    composer3.mo14933n();
                                } else {
                                    composer3.mo14936q(447326218);
                                    composer3.mo14933n();
                                    modifierM19235b = Modifier.INSTANCE;
                                }
                                BottomSheetScaffoldKt.m9281a(bottomSheetScaffoldState16.getBottomSheetState(), z18, shape16, f111114, j11115, j11116, f111113, SizeKt.m5468n(SizeKt.m5462h(modifierM19235b, 0.0f, 1, null), f111113, 0.0f, 2, null), function11111119, composer3, 0, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9300b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54);
                        Function2 function20 = function11111114;
                        final Function3 function21 = function11111115;
                        final BottomSheetScaffoldState bottomSheetScaffoldState17 = bottomSheetScaffoldState15;
                        ComposableLambda composableLambdaM16516e3 = ComposableLambdaKt.m16516e(-1011922215, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9301b(Composer composer3, int i21113) {
                                if ((i21113 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1011922215, i21113, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:386)");
                                }
                                function21.invoke(bottomSheetScaffoldState17.getSnackbarHostState(), composer3, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9301b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54);
                        float f111115 = f111110;
                        boolean zMo14935p = composer2.mo14935p(bottomSheetScaffoldState15);
                        final BottomSheetScaffoldState bottomSheetScaffoldState18 = bottomSheetScaffoldState15;
                        Object objMo14909L = composer2.mo14909L();
                        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = new Function0<Float>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1$4$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Float invoke() {
                                    return Float.valueOf(bottomSheetScaffoldState18.getBottomSheetState().m9318f());
                                }
                            };
                            composer2.mo14902E(objMo14909L);
                        }
                        BottomSheetScaffoldKt.m9283c(function11111117, composableLambdaM16516e, composableLambdaM16516e2, function20, composableLambdaM16516e3, f111115, (Function0) objMo14909L, i21111, bottomSheetState, composer2, 25008);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9298b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                };
                Function2 function11111117 = function9;
                float f111112 = f5;
                int i21112 = i22 >> 3;
                SurfaceKt.m10177a(modifierM5460f13, null, j9, j8, null, 0.0f, ComposableLambdaKt.m16516e(-131096268, true, function11111116, composerMo14944y, 54), composerMo14944y, (i21112 & 7168) | (i21112 & 896) | 1572864, 50);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function10 = function3M9449a;
                modifier3 = modifier2;
                bottomSheetScaffoldState2 = bottomSheetScaffoldStateM9291k;
                f6 = fM9280c;
                j10 = jM9434b;
                function11 = function11111117;
                f7 = f111112;
                shape2 = large;
                function12 = function7;
                i23 = iM9685b;
                z4 = z3;
                j11 = j7;
                j12 = j8;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final float f111113 = f6;
                final long j11115 = j9;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9303b(Composer composer2, int i21113) {
                        BottomSheetScaffoldKt.m9282b(function3, modifier3, bottomSheetScaffoldState2, function11, function10, function12, i23, z4, shape2, f7, j11, j10, f111113, j11115, j12, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9303b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i7 |= 24576;
        function3M9449a = function4;
        i14 = i6 & 32;
        if (i14 != 0) {
            i7 |= 196608;
            function7 = function5;
        } else {
            function7 = function5;
            if ((i4 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function7)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i7 |= i15;
            }
        }
        i16 = i6 & 64;
        if (i16 != 0) {
            i7 |= 1572864;
            iM9685b = i3;
        } else {
            iM9685b = i3;
            if ((i4 & 1572864) == 0) {
                if (composerMo14944y.mo14940u(iM9685b)) {
                    i17 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i17 = 524288;
                }
                i7 |= i17;
            }
        }
        i18 = i6 & 128;
        if (i18 != 0) {
            i7 |= 12582912;
            z3 = z2;
        } else {
            z3 = z2;
            if ((i4 & 12582912) == 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i19 = 8388608;
                } else {
                    i19 = 4194304;
                }
                i7 |= i19;
            }
        }
        if ((i4 & 100663296) != 0) {
            i7 |= ((i6 & 256) == 0 || !composerMo14944y.mo14935p(shape)) ? 33554432 : 67108864;
        }
        if ((i4 & DriveFile.MODE_READ_WRITE) != 0) {
            i7 |= ((i6 & 512) == 0 || !composerMo14944y.mo14939t(f3)) ? DriveFile.MODE_READ_ONLY : DriveFile.MODE_WRITE_ONLY;
        }
        if ((i5 & 6) == 0) {
            if ((i6 & 1024) == 0) {
                i24 = 2;
            } else {
                i24 = 2;
            }
            i20 = i5 | i24;
        } else {
            i20 = i5;
        }
        if ((i5 & 48) != 0) {
            i20 |= ((i6 & C13781a.f101803n) == 0 || !composerMo14944y.mo14941v(j4)) ? 16 : 32;
        }
        if ((i5 & 384) != 0) {
            i20 |= ((i6 & 4096) == 0 || !composerMo14944y.mo14939t(f4)) ? 128 : 256;
        }
        if ((i5 & 3072) != 0) {
            if ((i6 & Segment.SIZE) == 0) {
                i9 = C13781a.f101803n;
            }
            i20 |= i9;
        }
        if ((i5 & 24576) != 0) {
            if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                i12 = Http2.INITIAL_MAX_FRAME_SIZE;
            }
            i20 |= i12;
        }
        if ((i6 & 32768) != 0) {
            i20 |= 196608;
        } else if ((i5 & 196608) == 0) {
            if (composerMo14944y.mo14911N(function6)) {
                i21 = 131072;
            } else {
                i21 = 65536;
            }
            i20 |= i21;
        }
        if ((i7 & 306783379) != 306783378) {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i25 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i6 & 4) != 0) {
                    i7 &= -897;
                    bottomSheetScaffoldStateM9291k = m9291k(null, null, composerMo14944y, 0, 3);
                }
                if (i8 != 0) {
                    function8 = null;
                } else {
                    function8 = function2;
                }
                if (i11 != 0) {
                    function3M9449a = ComposableSingletons$BottomSheetScaffoldKt.f12797a.m9449a();
                }
                if (i14 != 0) {
                    function7 = null;
                }
                if (i16 != 0) {
                    iM9685b = FabPosition.INSTANCE.m9685b();
                }
                if (i18 != 0) {
                    z3 = true;
                }
                if ((i6 & 256) != 0) {
                    large = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getLarge();
                    i7 &= -234881025;
                } else {
                    large = shape;
                }
                if ((i6 & 512) != 0) {
                    fM9279b = BottomSheetScaffoldDefaults.f12484a.m9279b();
                    i7 &= -1879048193;
                } else {
                    fM9279b = f3;
                }
                if ((i6 & 1024) != 0) {
                    i20 &= -15;
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                } else {
                    jM9420n = j3;
                }
                if ((i6 & C13781a.f101803n) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, i20 & 14);
                    i20 &= -113;
                } else {
                    jM9434b = j4;
                }
                if ((i6 & 4096) != 0) {
                    fM9280c = BottomSheetScaffoldDefaults.f12484a.m9280c();
                    i20 &= -897;
                } else {
                    fM9280c = f4;
                }
                j7 = jM9420n;
                if ((i6 & Segment.SIZE) != 0) {
                    jM9409c = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9409c();
                    i20 &= -7169;
                } else {
                    jM9409c = j5;
                }
                function3M9449a = function3M9449a;
                if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                    long jM9434b117 = ColorsKt.m9434b(jM9409c, composerMo14944y, (i20 >> 9) & 14);
                    i20 &= -57345;
                    j8 = jM9434b117;
                } else {
                    j8 = j6;
                }
                j9 = jM9409c;
                f5 = fM9279b;
                i22 = i20;
                function9 = function8;
            } else {
                if (i25 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i6 & 4) != 0) {
                    i7 &= -897;
                    bottomSheetScaffoldStateM9291k = m9291k(null, null, composerMo14944y, 0, 3);
                }
                if (i8 != 0) {
                    function8 = null;
                } else {
                    function8 = function2;
                }
                if (i11 != 0) {
                    function3M9449a = ComposableSingletons$BottomSheetScaffoldKt.f12797a.m9449a();
                }
                if (i14 != 0) {
                    function7 = null;
                }
                if (i16 != 0) {
                    iM9685b = FabPosition.INSTANCE.m9685b();
                }
                if (i18 != 0) {
                    z3 = true;
                }
                if ((i6 & 256) != 0) {
                    large = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getLarge();
                    i7 &= -234881025;
                } else {
                    large = shape;
                }
                if ((i6 & 512) != 0) {
                    fM9279b = BottomSheetScaffoldDefaults.f12484a.m9279b();
                    i7 &= -1879048193;
                } else {
                    fM9279b = f3;
                }
                if ((i6 & 1024) != 0) {
                    i20 &= -15;
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                } else {
                    jM9420n = j3;
                }
                if ((i6 & C13781a.f101803n) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, i20 & 14);
                    i20 &= -113;
                } else {
                    jM9434b = j4;
                }
                if ((i6 & 4096) != 0) {
                    fM9280c = BottomSheetScaffoldDefaults.f12484a.m9280c();
                    i20 &= -897;
                } else {
                    fM9280c = f4;
                }
                j7 = jM9420n;
                if ((i6 & Segment.SIZE) != 0) {
                    jM9409c = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9409c();
                    i20 &= -7169;
                } else {
                    jM9409c = j5;
                }
                function3M9449a = function3M9449a;
                if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                    long jM9434b118 = ColorsKt.m9434b(jM9409c, composerMo14944y, (i20 >> 9) & 14);
                    i20 &= -57345;
                    j8 = jM9434b118;
                } else {
                    j8 = j6;
                }
                j9 = jM9409c;
                f5 = fM9279b;
                i22 = i20;
                function9 = function8;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-423121424, i7, i22, "androidx.compose.material.BottomSheetScaffold (BottomSheetScaffold.kt:348)");
            }
            Modifier modifierM5460f14 = SizeKt.m5460f(modifier2, 0.0f, 1, null);
            final BottomSheetScaffoldState bottomSheetScaffoldState16 = bottomSheetScaffoldStateM9291k;
            final Function2 function11111118 = function9;
            final Function2 function11111119 = function7;
            final float f111114 = fM9280c;
            final int i21113 = iM9685b;
            final boolean z18 = z3;
            final Shape shape16 = large;
            final float f111115 = f5;
            final long j11116 = j7;
            final long j11117 = jM9434b;
            final Function3 function111111110 = function3M9449a;
            Function2<Composer, Integer, Unit> function111111111 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9298b(Composer composer2, int i21114) {
                    if ((i21114 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-131096268, i21114, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous> (BottomSheetScaffold.kt:355)");
                    }
                    BottomSheetState bottomSheetState = bottomSheetScaffoldState16.getBottomSheetState();
                    Function2 function111111112 = function11111118;
                    final Function3 function111111113 = function6;
                    final float f111116 = f111114;
                    ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(1143451324, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9299b(Composer composer3, int i21115) {
                            if ((i21115 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1143451324, i21115, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:357)");
                            }
                            function111111113.invoke(PaddingKt.m5387e(0.0f, 0.0f, 0.0f, f111116, 7, null), composer3, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9299b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54);
                    final boolean z19 = z18;
                    final BottomSheetScaffoldState bottomSheetScaffoldState17 = bottomSheetScaffoldState16;
                    final float f111117 = f111114;
                    final Shape shape17 = shape16;
                    final float f111118 = f111115;
                    final long j11118 = j11116;
                    final long j11119 = j11117;
                    final Function3 function111111114 = function3;
                    ComposableLambda composableLambdaM16516e2 = ComposableLambdaKt.m16516e(1856649243, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9300b(Composer composer3, int i21115) {
                            Modifier modifierM19235b;
                            if ((i21115 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1856649243, i21115, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:359)");
                            }
                            if (z19) {
                                composer3.mo14936q(981693420);
                                Modifier.Companion companion = Modifier.INSTANCE;
                                boolean zMo14935p = composer3.mo14935p(bottomSheetScaffoldState17.getBottomSheetState().getAnchoredDraggableState());
                                BottomSheetScaffoldState bottomSheetScaffoldState18 = bottomSheetScaffoldState17;
                                Object objMo14909L = composer3.mo14909L();
                                if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                    objMo14909L = BottomSheetScaffoldKt.m9284d(bottomSheetScaffoldState18.getBottomSheetState().getAnchoredDraggableState(), Orientation.Vertical);
                                    composer3.mo14902E(objMo14909L);
                                }
                                modifierM19235b = NestedScrollModifierKt.m19235b(companion, (NestedScrollConnection) objMo14909L, null, 2, null);
                                composer3.mo14933n();
                            } else {
                                composer3.mo14936q(447326218);
                                composer3.mo14933n();
                                modifierM19235b = Modifier.INSTANCE;
                            }
                            BottomSheetScaffoldKt.m9281a(bottomSheetScaffoldState17.getBottomSheetState(), z19, shape17, f111118, j11118, j11119, f111117, SizeKt.m5468n(SizeKt.m5462h(modifierM19235b, 0.0f, 1, null), f111117, 0.0f, 2, null), function111111114, composer3, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9300b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54);
                    Function2 function20 = function11111119;
                    final Function3 function21 = function111111110;
                    final BottomSheetScaffoldState bottomSheetScaffoldState18 = bottomSheetScaffoldState16;
                    ComposableLambda composableLambdaM16516e3 = ComposableLambdaKt.m16516e(-1011922215, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9301b(Composer composer3, int i21115) {
                            if ((i21115 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1011922215, i21115, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:386)");
                            }
                            function21.invoke(bottomSheetScaffoldState18.getSnackbarHostState(), composer3, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9301b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54);
                    float f111119 = f111114;
                    boolean zMo14935p = composer2.mo14935p(bottomSheetScaffoldState16);
                    final BottomSheetScaffoldState bottomSheetScaffoldState19 = bottomSheetScaffoldState16;
                    Object objMo14909L = composer2.mo14909L();
                    if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = new Function0<Float>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1$4$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(bottomSheetScaffoldState19.getBottomSheetState().m9318f());
                            }
                        };
                        composer2.mo14902E(objMo14909L);
                    }
                    BottomSheetScaffoldKt.m9283c(function111111112, composableLambdaM16516e, composableLambdaM16516e2, function20, composableLambdaM16516e3, f111119, (Function0) objMo14909L, i21113, bottomSheetState, composer2, 25008);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9298b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            };
            Function2 function111111112 = function9;
            float f111116 = f5;
            int i21114 = i22 >> 3;
            SurfaceKt.m10177a(modifierM5460f14, null, j9, j8, null, 0.0f, ComposableLambdaKt.m16516e(-131096268, true, function111111111, composerMo14944y, 54), composerMo14944y, (i21114 & 7168) | (i21114 & 896) | 1572864, 50);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            function10 = function3M9449a;
            modifier3 = modifier2;
            bottomSheetScaffoldState2 = bottomSheetScaffoldStateM9291k;
            f6 = fM9280c;
            j10 = jM9434b;
            function11 = function111111112;
            f7 = f111116;
            shape2 = large;
            function12 = function7;
            i23 = iM9685b;
            z4 = z3;
            j11 = j7;
            j12 = j8;
        } else {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i25 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i6 & 4) != 0) {
                    i7 &= -897;
                    bottomSheetScaffoldStateM9291k = m9291k(null, null, composerMo14944y, 0, 3);
                }
                if (i8 != 0) {
                    function8 = null;
                } else {
                    function8 = function2;
                }
                if (i11 != 0) {
                    function3M9449a = ComposableSingletons$BottomSheetScaffoldKt.f12797a.m9449a();
                }
                if (i14 != 0) {
                    function7 = null;
                }
                if (i16 != 0) {
                    iM9685b = FabPosition.INSTANCE.m9685b();
                }
                if (i18 != 0) {
                    z3 = true;
                }
                if ((i6 & 256) != 0) {
                    large = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getLarge();
                    i7 &= -234881025;
                } else {
                    large = shape;
                }
                if ((i6 & 512) != 0) {
                    fM9279b = BottomSheetScaffoldDefaults.f12484a.m9279b();
                    i7 &= -1879048193;
                } else {
                    fM9279b = f3;
                }
                if ((i6 & 1024) != 0) {
                    i20 &= -15;
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                } else {
                    jM9420n = j3;
                }
                if ((i6 & C13781a.f101803n) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, i20 & 14);
                    i20 &= -113;
                } else {
                    jM9434b = j4;
                }
                if ((i6 & 4096) != 0) {
                    fM9280c = BottomSheetScaffoldDefaults.f12484a.m9280c();
                    i20 &= -897;
                } else {
                    fM9280c = f4;
                }
                j7 = jM9420n;
                if ((i6 & Segment.SIZE) != 0) {
                    jM9409c = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9409c();
                    i20 &= -7169;
                } else {
                    jM9409c = j5;
                }
                function3M9449a = function3M9449a;
                if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                    long jM9434b119 = ColorsKt.m9434b(jM9409c, composerMo14944y, (i20 >> 9) & 14);
                    i20 &= -57345;
                    j8 = jM9434b119;
                } else {
                    j8 = j6;
                }
                j9 = jM9409c;
                f5 = fM9279b;
                i22 = i20;
                function9 = function8;
            } else {
                if (i25 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i6 & 4) != 0) {
                    i7 &= -897;
                    bottomSheetScaffoldStateM9291k = m9291k(null, null, composerMo14944y, 0, 3);
                }
                if (i8 != 0) {
                    function8 = null;
                } else {
                    function8 = function2;
                }
                if (i11 != 0) {
                    function3M9449a = ComposableSingletons$BottomSheetScaffoldKt.f12797a.m9449a();
                }
                if (i14 != 0) {
                    function7 = null;
                }
                if (i16 != 0) {
                    iM9685b = FabPosition.INSTANCE.m9685b();
                }
                if (i18 != 0) {
                    z3 = true;
                }
                if ((i6 & 256) != 0) {
                    large = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getLarge();
                    i7 &= -234881025;
                } else {
                    large = shape;
                }
                if ((i6 & 512) != 0) {
                    fM9279b = BottomSheetScaffoldDefaults.f12484a.m9279b();
                    i7 &= -1879048193;
                } else {
                    fM9279b = f3;
                }
                if ((i6 & 1024) != 0) {
                    i20 &= -15;
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                } else {
                    jM9420n = j3;
                }
                if ((i6 & C13781a.f101803n) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, i20 & 14);
                    i20 &= -113;
                } else {
                    jM9434b = j4;
                }
                if ((i6 & 4096) != 0) {
                    fM9280c = BottomSheetScaffoldDefaults.f12484a.m9280c();
                    i20 &= -897;
                } else {
                    fM9280c = f4;
                }
                j7 = jM9420n;
                if ((i6 & Segment.SIZE) != 0) {
                    jM9409c = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9409c();
                    i20 &= -7169;
                } else {
                    jM9409c = j5;
                }
                function3M9449a = function3M9449a;
                if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                    long jM9434b1110 = ColorsKt.m9434b(jM9409c, composerMo14944y, (i20 >> 9) & 14);
                    i20 &= -57345;
                    j8 = jM9434b1110;
                } else {
                    j8 = j6;
                }
                j9 = jM9409c;
                f5 = fM9279b;
                i22 = i20;
                function9 = function8;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-423121424, i7, i22, "androidx.compose.material.BottomSheetScaffold (BottomSheetScaffold.kt:348)");
            }
            Modifier modifierM5460f15 = SizeKt.m5460f(modifier2, 0.0f, 1, null);
            final BottomSheetScaffoldState bottomSheetScaffoldState17 = bottomSheetScaffoldStateM9291k;
            final Function2 function111111113 = function9;
            final Function2 function111111114 = function7;
            final float f111117 = fM9280c;
            final int i21115 = iM9685b;
            final boolean z19 = z3;
            final Shape shape17 = large;
            final float f111118 = f5;
            final long j11118 = j7;
            final long j11119 = jM9434b;
            final Function3 function111111115 = function3M9449a;
            Function2<Composer, Integer, Unit> function111111116 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9298b(Composer composer2, int i21116) {
                    if ((i21116 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-131096268, i21116, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous> (BottomSheetScaffold.kt:355)");
                    }
                    BottomSheetState bottomSheetState = bottomSheetScaffoldState17.getBottomSheetState();
                    Function2 function111111117 = function111111113;
                    final Function3 function111111118 = function6;
                    final float f111119 = f111117;
                    ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(1143451324, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9299b(Composer composer3, int i21117) {
                            if ((i21117 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1143451324, i21117, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:357)");
                            }
                            function111111118.invoke(PaddingKt.m5387e(0.0f, 0.0f, 0.0f, f111119, 7, null), composer3, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9299b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54);
                    final boolean z110 = z19;
                    final BottomSheetScaffoldState bottomSheetScaffoldState18 = bottomSheetScaffoldState17;
                    final float f1111110 = f111117;
                    final Shape shape18 = shape17;
                    final float f1111111 = f111118;
                    final long j111110 = j11118;
                    final long j111111 = j11119;
                    final Function3 function111111119 = function3;
                    ComposableLambda composableLambdaM16516e2 = ComposableLambdaKt.m16516e(1856649243, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9300b(Composer composer3, int i21117) {
                            Modifier modifierM19235b;
                            if ((i21117 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1856649243, i21117, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:359)");
                            }
                            if (z110) {
                                composer3.mo14936q(981693420);
                                Modifier.Companion companion = Modifier.INSTANCE;
                                boolean zMo14935p = composer3.mo14935p(bottomSheetScaffoldState18.getBottomSheetState().getAnchoredDraggableState());
                                BottomSheetScaffoldState bottomSheetScaffoldState19 = bottomSheetScaffoldState18;
                                Object objMo14909L = composer3.mo14909L();
                                if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                    objMo14909L = BottomSheetScaffoldKt.m9284d(bottomSheetScaffoldState19.getBottomSheetState().getAnchoredDraggableState(), Orientation.Vertical);
                                    composer3.mo14902E(objMo14909L);
                                }
                                modifierM19235b = NestedScrollModifierKt.m19235b(companion, (NestedScrollConnection) objMo14909L, null, 2, null);
                                composer3.mo14933n();
                            } else {
                                composer3.mo14936q(447326218);
                                composer3.mo14933n();
                                modifierM19235b = Modifier.INSTANCE;
                            }
                            BottomSheetScaffoldKt.m9281a(bottomSheetScaffoldState18.getBottomSheetState(), z110, shape18, f1111111, j111110, j111111, f1111110, SizeKt.m5468n(SizeKt.m5462h(modifierM19235b, 0.0f, 1, null), f1111110, 0.0f, 2, null), function111111119, composer3, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9300b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54);
                    Function2 function20 = function111111114;
                    final Function3 function21 = function111111115;
                    final BottomSheetScaffoldState bottomSheetScaffoldState19 = bottomSheetScaffoldState17;
                    ComposableLambda composableLambdaM16516e3 = ComposableLambdaKt.m16516e(-1011922215, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9301b(Composer composer3, int i21117) {
                            if ((i21117 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1011922215, i21117, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:386)");
                            }
                            function21.invoke(bottomSheetScaffoldState19.getSnackbarHostState(), composer3, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9301b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54);
                    float f1111112 = f111117;
                    boolean zMo14935p = composer2.mo14935p(bottomSheetScaffoldState17);
                    final BottomSheetScaffoldState bottomSheetScaffoldState110 = bottomSheetScaffoldState17;
                    Object objMo14909L = composer2.mo14909L();
                    if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = new Function0<Float>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$1$4$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return Float.valueOf(bottomSheetScaffoldState110.getBottomSheetState().m9318f());
                            }
                        };
                        composer2.mo14902E(objMo14909L);
                    }
                    BottomSheetScaffoldKt.m9283c(function111111117, composableLambdaM16516e, composableLambdaM16516e2, function20, composableLambdaM16516e3, f1111112, (Function0) objMo14909L, i21115, bottomSheetState, composer2, 25008);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9298b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            };
            Function2 function111111117 = function9;
            float f111119 = f5;
            int i21116 = i22 >> 3;
            SurfaceKt.m10177a(modifierM5460f15, null, j9, j8, null, 0.0f, ComposableLambdaKt.m16516e(-131096268, true, function111111116, composerMo14944y, 54), composerMo14944y, (i21116 & 7168) | (i21116 & 896) | 1572864, 50);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            function10 = function3M9449a;
            modifier3 = modifier2;
            bottomSheetScaffoldState2 = bottomSheetScaffoldStateM9291k;
            f6 = fM9280c;
            j10 = jM9434b;
            function11 = function111111117;
            f7 = f111119;
            shape2 = large;
            function12 = function7;
            i23 = iM9685b;
            z4 = z3;
            j11 = j7;
            j12 = j8;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final float f1111110 = f6;
            final long j111110 = j9;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9303b(Composer composer2, int i21117) {
                    BottomSheetScaffoldKt.m9282b(function3, modifier3, bottomSheetScaffoldState2, function11, function10, function12, i23, z4, shape2, f7, j11, j10, f1111110, j111110, j12, function6, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5), i6);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9303b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m9283c(final Function2 function2, final Function2 function3, final Function2 function4, final Function2 function5, final Function2 function6, final float f3, final Function0 function0, final int i3, final BottomSheetState bottomSheetState, Composer composer, final int i4) {
        int i5;
        Composer composerMo14944y = composer.mo14944y(1411837005);
        if ((i4 & 6) == 0) {
            i5 = i4 | (composerMo14944y.mo14911N(function2) ? 4 : 2);
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(function3) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= composerMo14944y.mo14911N(function4) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= composerMo14944y.mo14911N(function5) ? C13781a.f101803n : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= composerMo14944y.mo14911N(function6) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i4) == 0) {
            i5 |= composerMo14944y.mo14939t(f3) ? 131072 : 65536;
        }
        if ((1572864 & i4) == 0) {
            i5 |= composerMo14944y.mo14911N(function0) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((12582912 & i4) == 0) {
            i5 |= composerMo14944y.mo14940u(i3) ? 8388608 : 4194304;
        }
        if ((100663296 & i4) == 0) {
            i5 |= composerMo14944y.mo14935p(bottomSheetState) ? 67108864 : 33554432;
        }
        int i6 = i5;
        if ((i6 & 38347923) == 38347922 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1411837005, i6, -1, "androidx.compose.material.BottomSheetScaffoldLayout (BottomSheetScaffold.kt:501)");
            }
            List listQ = CollectionsKt.m151045q(function2 == null ? ComposableSingletons$BottomSheetScaffoldKt.f12797a.m9450b() : function2, function3, function4, function5 == null ? ComposableSingletons$BottomSheetScaffoldKt.f12797a.m9451c() : function5, function6);
            boolean z2 = ((3670016 & i6) == 1048576) | ((29360128 & i6) == 8388608) | ((458752 & i6) == 131072) | ((234881024 & i6) == 67108864);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new MultiContentMeasurePolicy() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1
                    @Override // androidx.compose.p005ui.layout.MultiContentMeasurePolicy
                    /* JADX INFO: renamed from: a */
                    public final MeasureResult mo5263a(final MeasureScope measureScope, List list, long j3) {
                        Object obj;
                        Object obj2;
                        Object obj3;
                        Object obj4;
                        Object obj5;
                        List list2 = (List) list.get(0);
                        List list3 = (List) list.get(1);
                        List list4 = (List) list.get(2);
                        List list5 = (List) list.get(3);
                        List list6 = (List) list.get(4);
                        final int iM23518l = Constraints.m23518l(j3);
                        final int iM23517k = Constraints.m23517k(j3);
                        long jM23510d = Constraints.m23510d(j3, 0, 0, 0, 0, 10, null);
                        final ArrayList arrayList = new ArrayList(list4.size());
                        int size = list4.size();
                        for (int i7 = 0; i7 < size; i7++) {
                            arrayList.add(((Measurable) list4.get(i7)).mo19637f0(jM23510d));
                        }
                        final ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i8 = 0; i8 < size2; i8++) {
                            arrayList2.add(((Measurable) list2.get(i8)).mo19637f0(jM23510d));
                        }
                        if (!arrayList2.isEmpty()) {
                            obj = arrayList2.get(0);
                            int height = ((Placeable) obj).getHeight();
                            int iP = CollectionsKt.m151044p(arrayList2);
                            if (1 <= iP) {
                                int i9 = 1;
                                while (true) {
                                    Object obj6 = arrayList2.get(i9);
                                    int height2 = ((Placeable) obj6).getHeight();
                                    if (height < height2) {
                                        height = height2;
                                        obj = obj6;
                                    }
                                    if (i9 == iP) {
                                        break;
                                    }
                                    i9++;
                                }
                            }
                        } else {
                            obj = null;
                        }
                        Placeable placeable = (Placeable) obj;
                        final int height3 = placeable != null ? placeable.getHeight() : 0;
                        long jM23510d2 = Constraints.m23510d(jM23510d, 0, 0, 0, iM23517k - height3, 7, null);
                        final ArrayList arrayList3 = new ArrayList(list3.size());
                        int size3 = list3.size();
                        for (int i10 = 0; i10 < size3; i10++) {
                            arrayList3.add(((Measurable) list3.get(i10)).mo19637f0(jM23510d2));
                        }
                        final ArrayList arrayList4 = new ArrayList(list5.size());
                        int size4 = list5.size();
                        for (int i11 = 0; i11 < size4; i11++) {
                            arrayList4.add(((Measurable) list5.get(i11)).mo19637f0(jM23510d));
                        }
                        if (!arrayList4.isEmpty()) {
                            obj2 = arrayList4.get(0);
                            int width = ((Placeable) obj2).getWidth();
                            int iP2 = CollectionsKt.m151044p(arrayList4);
                            if (1 <= iP2) {
                                int i12 = 1;
                                while (true) {
                                    Object obj7 = arrayList4.get(i12);
                                    int width2 = ((Placeable) obj7).getWidth();
                                    if (width < width2) {
                                        obj2 = obj7;
                                        width = width2;
                                    }
                                    if (i12 == iP2) {
                                        break;
                                    }
                                    i12++;
                                }
                            }
                        } else {
                            obj2 = null;
                        }
                        Placeable placeable2 = (Placeable) obj2;
                        final int width3 = placeable2 != null ? placeable2.getWidth() : 0;
                        if (!arrayList4.isEmpty()) {
                            obj3 = arrayList4.get(0);
                            int height4 = ((Placeable) obj3).getHeight();
                            int iP3 = CollectionsKt.m151044p(arrayList4);
                            if (1 <= iP3) {
                                int i13 = 1;
                                while (true) {
                                    Object obj8 = arrayList4.get(i13);
                                    int height5 = ((Placeable) obj8).getHeight();
                                    if (height4 < height5) {
                                        height4 = height5;
                                        obj3 = obj8;
                                    }
                                    if (i13 == iP3) {
                                        break;
                                    }
                                    i13++;
                                }
                            }
                        } else {
                            obj3 = null;
                        }
                        Placeable placeable3 = (Placeable) obj3;
                        int height6 = placeable3 != null ? placeable3.getHeight() : 0;
                        final ArrayList arrayList5 = new ArrayList(list6.size());
                        int size5 = list6.size();
                        for (int i14 = 0; i14 < size5; i14++) {
                            arrayList5.add(((Measurable) list6.get(i14)).mo19637f0(jM23510d));
                        }
                        if (!arrayList5.isEmpty()) {
                            obj4 = arrayList5.get(0);
                            int width4 = ((Placeable) obj4).getWidth();
                            int iP4 = CollectionsKt.m151044p(arrayList5);
                            if (1 <= iP4) {
                                int i15 = 1;
                                while (true) {
                                    Object obj9 = arrayList5.get(i15);
                                    int width5 = ((Placeable) obj9).getWidth();
                                    if (width4 < width5) {
                                        obj4 = obj9;
                                        width4 = width5;
                                    }
                                    if (i15 == iP4) {
                                        break;
                                    }
                                    i15++;
                                }
                            }
                        } else {
                            obj4 = null;
                        }
                        Placeable placeable4 = (Placeable) obj4;
                        final int width6 = placeable4 != null ? placeable4.getWidth() : 0;
                        if (arrayList5.isEmpty()) {
                            obj5 = null;
                        } else {
                            Object obj10 = arrayList5.get(0);
                            int height7 = ((Placeable) obj10).getHeight();
                            int iP5 = CollectionsKt.m151044p(arrayList5);
                            int i16 = 1;
                            if (1 <= iP5) {
                                while (true) {
                                    Object obj11 = arrayList5.get(i16);
                                    int height8 = ((Placeable) obj11).getHeight();
                                    if (height7 < height8) {
                                        obj10 = obj11;
                                        height7 = height8;
                                    }
                                    if (i16 == iP5) {
                                        break;
                                    }
                                    i16++;
                                }
                            }
                            obj5 = obj10;
                        }
                        Placeable placeable5 = (Placeable) obj5;
                        final int height9 = placeable5 != null ? placeable5.getHeight() : 0;
                        final Function0 function1 = function0;
                        final int i17 = i3;
                        final float f4 = f3;
                        final BottomSheetState bottomSheetState2 = bottomSheetState;
                        final int i18 = height6;
                        return AbstractC1627e.m19872b(measureScope, iM23518l, iM23517k, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1.1

                            /* JADX INFO: renamed from: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1$1$WhenMappings */
                            /* JADX INFO: loaded from: classes.dex */
                            @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                            public /* synthetic */ class WhenMappings {

                                /* JADX INFO: renamed from: a */
                                public static final /* synthetic */ int[] f12586a;

                                static {
                                    int[] iArr = new int[BottomSheetValue.values().length];
                                    try {
                                        iArr[BottomSheetValue.Collapsed.ordinal()] = 1;
                                    } catch (NoSuchFieldError unused) {
                                    }
                                    try {
                                        iArr[BottomSheetValue.Expanded.ordinal()] = 2;
                                    } catch (NoSuchFieldError unused2) {
                                    }
                                    f12586a = iArr;
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9304b(Placeable.PlacementScope placementScope) {
                                int i19;
                                int iD = MathKt.m151831d(((Number) function1.invoke()).floatValue());
                                int i20 = i17;
                                FabPosition.Companion companion = FabPosition.INSTANCE;
                                int iMo4391b1 = FabPosition.m9680f(i20, companion.m9686c()) ? measureScope.mo4391b1(BottomSheetScaffoldKt.f12489a) : FabPosition.m9680f(i20, companion.m9684a()) ? (iM23518l - width3) / 2 : (iM23518l - width3) - measureScope.mo4391b1(BottomSheetScaffoldKt.f12489a);
                                float fMo4383D1 = measureScope.mo4383D1(f4);
                                int i21 = i18;
                                int iMo4391b2 = fMo4383D1 < ((float) (i21 / 2)) ? (iD - i21) - measureScope.mo4391b1(BottomSheetScaffoldKt.f12489a) : iD - (i21 / 2);
                                int i22 = (iM23518l - width6) / 2;
                                int i23 = WhenMappings.f12586a[bottomSheetState2.m9316d().ordinal()];
                                if (i23 == 1) {
                                    i19 = iMo4391b2 - height9;
                                } else {
                                    if (i23 != 2) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    i19 = iM23517k - height9;
                                }
                                List list7 = arrayList3;
                                int i24 = height3;
                                int size6 = list7.size();
                                for (int i25 = 0; i25 < size6; i25++) {
                                    Placeable.PlacementScope.m19800m(placementScope, (Placeable) list7.get(i25), 0, i24, 0.0f, 4, null);
                                }
                                List list8 = arrayList2;
                                int size7 = list8.size();
                                for (int i26 = 0; i26 < size7; i26++) {
                                    Placeable.PlacementScope.m19800m(placementScope, (Placeable) list8.get(i26), 0, 0, 0.0f, 4, null);
                                }
                                List list9 = arrayList;
                                int size8 = list9.size();
                                for (int i27 = 0; i27 < size8; i27++) {
                                    Placeable.PlacementScope.m19800m(placementScope, (Placeable) list9.get(i27), 0, 0, 0.0f, 4, null);
                                }
                                List list10 = arrayList4;
                                int size9 = list10.size();
                                for (int i28 = 0; i28 < size9; i28++) {
                                    Placeable.PlacementScope.m19800m(placementScope, (Placeable) list10.get(i28), iMo4391b1, iMo4391b2, 0.0f, 4, null);
                                }
                                List list11 = arrayList5;
                                int size10 = list11.size();
                                for (int i29 = 0; i29 < size10; i29++) {
                                    Placeable.PlacementScope.m19800m(placementScope, (Placeable) list11.get(i29), i22, i19, 0.0f, 4, null);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj12) {
                                m9304b((Placeable.PlacementScope) obj12);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                    }

                    @Override // androidx.compose.p005ui.layout.MultiContentMeasurePolicy
                    /* JADX INFO: renamed from: b */
                    public /* synthetic */ int mo5264b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i7) {
                        return AbstractC1629g.m19876c(this, intrinsicMeasureScope, list, i7);
                    }

                    @Override // androidx.compose.p005ui.layout.MultiContentMeasurePolicy
                    /* JADX INFO: renamed from: c */
                    public /* synthetic */ int mo5265c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i7) {
                        return AbstractC1629g.m19877d(this, intrinsicMeasureScope, list, i7);
                    }

                    @Override // androidx.compose.p005ui.layout.MultiContentMeasurePolicy
                    /* JADX INFO: renamed from: d */
                    public /* synthetic */ int mo5266d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i7) {
                        return AbstractC1629g.m19874a(this, intrinsicMeasureScope, list, i7);
                    }

                    @Override // androidx.compose.p005ui.layout.MultiContentMeasurePolicy
                    /* JADX INFO: renamed from: g */
                    public /* synthetic */ int mo5267g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i7) {
                        return AbstractC1629g.m19875b(this, intrinsicMeasureScope, list, i7);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            MultiContentMeasurePolicy multiContentMeasurePolicy = (MultiContentMeasurePolicy) objMo14909L;
            Modifier.Companion companion = Modifier.INSTANCE;
            Function2 function2M19673b = LayoutKt.m19673b(listQ);
            boolean zMo14935p = composerMo14944y.mo14935p(multiContentMeasurePolicy);
            Object objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14935p || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                objMo14909L2 = MultiContentMeasurePolicyKt.m19762a(multiContentMeasurePolicy);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) objMo14909L2;
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, companion);
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion2.m19969a();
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
            Updater.m15877e(composerM15873a, measurePolicy, companion2.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
            Function2 function2M19970b = companion2.m19970b();
            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
            function2M19673b.invoke(composerMo14944y, 0);
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffoldLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9305b(Composer composer2, int i7) {
                    BottomSheetScaffoldKt.m9283c(function2, function3, function4, function5, function6, f3, function0, i3, bottomSheetState, composer2, RecomposeScopeImplKt.m15433a(i4 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9305b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final NestedScrollConnection m9284d(AnchoredDraggableState anchoredDraggableState, Orientation orientation) {
        return new C1037x7deaba9e(anchoredDraggableState, orientation);
    }

    /* JADX INFO: renamed from: k */
    public static final BottomSheetScaffoldState m9291k(BottomSheetState bottomSheetState, SnackbarHostState snackbarHostState, Composer composer, int i3, int i4) {
        if ((i4 & 1) != 0) {
            bottomSheetState = m9292l(BottomSheetValue.Collapsed, null, null, composer, 6, 6);
        }
        if ((i4 & 2) != 0) {
            Object objMo14909L = composer.mo14909L();
            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new SnackbarHostState();
                composer.mo14902E(objMo14909L);
            }
            snackbarHostState = (SnackbarHostState) objMo14909L;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1022285988, i3, -1, "androidx.compose.material.rememberBottomSheetScaffoldState (BottomSheetScaffold.kt:277)");
        }
        boolean z2 = ((((i3 & 14) ^ 6) > 4 && composer.mo14935p(bottomSheetState)) || (i3 & 6) == 4) | ((((i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composer.mo14935p(snackbarHostState)) || (i3 & 48) == 32);
        Object objMo14909L2 = composer.mo14909L();
        if (z2 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
            objMo14909L2 = new BottomSheetScaffoldState(bottomSheetState, snackbarHostState);
            composer.mo14902E(objMo14909L2);
        }
        BottomSheetScaffoldState bottomSheetScaffoldState = (BottomSheetScaffoldState) objMo14909L2;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return bottomSheetScaffoldState;
    }

    /* JADX INFO: renamed from: l */
    public static final BottomSheetState m9292l(final BottomSheetValue bottomSheetValue, final AnimationSpec animationSpec, final Function1 function1, Composer composer, int i3, int i4) {
        if ((i4 & 2) != 0) {
            animationSpec = BottomSheetScaffoldDefaults.f12484a.m9278a();
        }
        if ((i4 & 4) != 0) {
            function1 = new Function1<BottomSheetValue, Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$rememberBottomSheetState$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(BottomSheetValue bottomSheetValue2) {
                    return Boolean.TRUE;
                }
            };
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1808153344, i3, -1, "androidx.compose.material.rememberBottomSheetState (BottomSheetScaffold.kt:236)");
        }
        final Density density = (Density) composer.mo14900C(CompositionLocalsKt.m21159e());
        Object[] objArr = {animationSpec};
        Saver saverM9320a = BottomSheetState.INSTANCE.m9320a(animationSpec, function1, density);
        boolean zMo14935p = ((((i3 & 14) ^ 6) > 4 && composer.mo14935p(bottomSheetValue)) || (i3 & 6) == 4) | composer.mo14935p(density) | composer.mo14911N(animationSpec) | ((((i3 & 896) ^ 384) > 256 && composer.mo14935p(function1)) || (i3 & 384) == 256);
        Object objMo14909L = composer.mo14909L();
        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new Function0<BottomSheetState>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$rememberBottomSheetState$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final BottomSheetState invoke() {
                    return new BottomSheetState(bottomSheetValue, density, animationSpec, function1);
                }
            };
            composer.mo14902E(objMo14909L);
        }
        BottomSheetState bottomSheetState = (BottomSheetState) RememberSaveableKt.m16555e(objArr, saverM9320a, null, (Function0) objMo14909L, composer, 0, 4);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return bottomSheetState;
    }
}
