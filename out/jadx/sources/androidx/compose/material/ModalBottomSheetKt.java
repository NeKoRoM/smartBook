package androidx.compose.material;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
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
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001aG\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0093\u0001\u0010\u001f\u001a\u00020\r2\u001c\u0010\u0010\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u0005¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u00062\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u00192\u0011\u0010\u001e\u001a\r\u0012\u0004\u0012\u00020\r0\u001d¢\u0006\u0002\b\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 \u001a\u001b\u0010!\u001a\u00020\u0011*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b!\u0010\"\u001a0\u0010&\u001a\u00020\r2\u0006\u0010#\u001a\u00020\u00192\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\r0\u001d2\u0006\u0010%\u001a\u00020\u0006H\u0003ø\u0001\u0000¢\u0006\u0004\b&\u0010'\u001a#\u0010-\u001a\u00020,2\n\u0010)\u001a\u0006\u0012\u0002\b\u00030(2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b-\u0010.\"\u0014\u00100\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010/\"\u0014\u00101\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010/\"\u0014\u00102\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010/\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00064²\u0006\f\u00103\u001a\u00020\u00038\nX\u008a\u0084\u0002"}, m150671d2 = {"Landroidx/compose/material/ModalBottomSheetValue;", "initialValue", "Landroidx/compose/animation/core/AnimationSpec;", "", "animationSpec", "Lkotlin/Function1;", "", "confirmValueChange", "skipHalfExpanded", "Landroidx/compose/material/ModalBottomSheetState;", "j", "(Landroidx/compose/material/ModalBottomSheetValue;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/Composer;II)Landroidx/compose/material/ModalBottomSheetState;", "Landroidx/compose/foundation/layout/ColumnScope;", "", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "sheetContent", "Landroidx/compose/ui/Modifier;", "modifier", "sheetState", "sheetGesturesEnabled", "Landroidx/compose/ui/graphics/Shape;", "sheetShape", "Landroidx/compose/ui/unit/Dp;", "sheetElevation", "Landroidx/compose/ui/graphics/Color;", "sheetBackgroundColor", "sheetContentColor", "scrimColor", "Lkotlin/Function0;", "content", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Landroidx/compose/material/ModalBottomSheetState;ZLandroidx/compose/ui/graphics/Shape;FJJJLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "i", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material/ModalBottomSheetState;)Landroidx/compose/ui/Modifier;", "color", "onDismiss", "visible", "c", "(JLkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;I)V", "Landroidx/compose/material/AnchoredDraggableState;", "state", "Landroidx/compose/foundation/gestures/Orientation;", "orientation", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "a", "(Landroidx/compose/material/AnchoredDraggableState;Landroidx/compose/foundation/gestures/Orientation;)Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "F", "ModalBottomSheetPositionalThreshold", "ModalBottomSheetVelocityThreshold", "MaxModalBottomSheetWidth", "alpha", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ModalBottomSheetKt {

    /* JADX INFO: renamed from: a */
    private static final float f13452a = C1840Dp.m23553h(56);

    /* JADX INFO: renamed from: b */
    private static final float f13453b = C1840Dp.m23553h(125);

    /* JADX INFO: renamed from: c */
    private static final float f13454c = C1840Dp.m23553h(640);

    /* JADX INFO: renamed from: a */
    private static final NestedScrollConnection m9791a(AnchoredDraggableState anchoredDraggableState, Orientation orientation) {
        return new C1076x58e3e91b(anchoredDraggableState, orientation);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x010d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0113  */
    /* JADX WARN: Code duplicated, block: B:104:0x0116  */
    /* JADX WARN: Code duplicated, block: B:112:0x013b  */
    /* JADX WARN: Code duplicated, block: B:114:0x014d  */
    /* JADX WARN: Code duplicated, block: B:136:0x018b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x018d  */
    /* JADX WARN: Code duplicated, block: B:138:0x0190  */
    /* JADX WARN: Code duplicated, block: B:141:0x0195  */
    /* JADX WARN: Code duplicated, block: B:142:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:144:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:147:0x01be  */
    /* JADX WARN: Code duplicated, block: B:148:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:151:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:152:0x01da  */
    /* JADX WARN: Code duplicated, block: B:155:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:156:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:159:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:162:0x0206  */
    /* JADX WARN: Code duplicated, block: B:164:0x0217  */
    /* JADX WARN: Code duplicated, block: B:167:0x0225  */
    /* JADX WARN: Code duplicated, block: B:170:0x023a  */
    /* JADX WARN: Code duplicated, block: B:173:0x027e  */
    /* JADX WARN: Code duplicated, block: B:176:0x028a  */
    /* JADX WARN: Code duplicated, block: B:177:0x028e  */
    /* JADX WARN: Code duplicated, block: B:180:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:182:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:185:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:188:0x030a  */
    /* JADX WARN: Code duplicated, block: B:189:0x030e  */
    /* JADX WARN: Code duplicated, block: B:192:0x032d  */
    /* JADX WARN: Code duplicated, block: B:194:0x033b  */
    /* JADX WARN: Code duplicated, block: B:197:0x036a  */
    /* JADX WARN: Code duplicated, block: B:199:0x0370  */
    /* JADX WARN: Code duplicated, block: B:202:0x0387  */
    /* JADX WARN: Code duplicated, block: B:203:0x0389  */
    /* JADX WARN: Code duplicated, block: B:206:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:208:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:210:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:212:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:215:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:218:0x040a  */
    /* JADX WARN: Code duplicated, block: B:221:0x042a  */
    /* JADX WARN: Code duplicated, block: B:223:0x043f  */
    /* JADX WARN: Code duplicated, block: B:225:0x0445  */
    /* JADX WARN: Code duplicated, block: B:227:0x045a  */
    /* JADX WARN: Code duplicated, block: B:230:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:234:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:236:? A[RETURN, SYNTHETIC] */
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
    /* JADX WARN: Code duplicated, block: B:57:0x0097  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:82:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:94:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:97:0x0105  */
    /* JADX WARN: Code duplicated, block: B:99:0x0109  */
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
    /* JADX INFO: renamed from: b */
    public static final void m9792b(final Function3 function3, Modifier modifier, ModalBottomSheetState modalBottomSheetState, boolean z2, Shape shape, float f3, long j3, long j4, long j5, final Function2 function2, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        ModalBottomSheetState modalBottomSheetState2;
        int i6;
        boolean z3;
        int i7;
        long jM9434b;
        long j6;
        int i8;
        int i9;
        Modifier modifier3;
        final ModalBottomSheetState modalBottomSheetStateM9800j;
        Shape large;
        float fM9789b;
        long jM9420n;
        long jM9790c;
        Object objMo14909L;
        Composer.Companion companion;
        final CoroutineScope coroutineScope;
        Orientation orientation;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        Modifier modifierM21748d;
        int iM14891a2;
        Function0 function0M19969a2;
        Shape shape2;
        Composer composerM15873a2;
        Function2 function2M19970b2;
        boolean zMo14911N;
        Object objMo14909L2;
        Object objM9094x;
        ModalBottomSheetValue modalBottomSheetValue;
        boolean z4;
        Modifier modifierM19235b;
        boolean z5;
        final float f4;
        final boolean z6;
        final long j7;
        final Modifier modifier4;
        boolean zMo14911N2;
        Object objMo14909L3;
        boolean zMo14935p;
        Object objMo14909L4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        Composer composerMo14944y = composer.mo14944y(-92970288);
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
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                if ((i4 & 4) == 0) {
                    modalBottomSheetState2 = modalBottomSheetState;
                    int i16 = composerMo14944y.mo14911N(modalBottomSheetState2) ? 256 : 128;
                    i5 |= i16;
                } else {
                    modalBottomSheetState2 = modalBottomSheetState;
                }
                i5 |= i16;
            } else {
                modalBottomSheetState2 = modalBottomSheetState;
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
            if ((i3 & 24576) != 0) {
                if ((i4 & 16) == 0 || !composerMo14944y.mo14935p(shape)) {
                    i14 = Segment.SIZE;
                } else {
                    i14 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i14;
            }
            if ((196608 & i3) != 0) {
                if ((i4 & 32) == 0 || !composerMo14944y.mo14939t(f3)) {
                    i13 = 65536;
                } else {
                    i13 = 131072;
                }
                i5 |= i13;
            }
            if ((i3 & 1572864) != 0) {
                if ((i4 & 64) == 0 || !composerMo14944y.mo14941v(j3)) {
                    i12 = 524288;
                } else {
                    i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                }
                i5 |= i12;
            }
            if ((12582912 & i3) == 0) {
                jM9434b = j4;
                if ((i4 & 128) == 0 || !composerMo14944y.mo14941v(jM9434b)) {
                    i11 = 4194304;
                } else {
                    i11 = 8388608;
                }
                i5 |= i11;
            } else {
                jM9434b = j4;
            }
            if ((100663296 & i3) == 0) {
                j6 = j5;
                if ((i4 & 256) == 0 || !composerMo14944y.mo14941v(j6)) {
                    i10 = 33554432;
                } else {
                    i10 = 67108864;
                }
                i5 |= i10;
            } else {
                j6 = j5;
            }
            if ((i4 & 512) != 0) {
                i5 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i8 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i8 = DriveFile.MODE_READ_ONLY;
                }
                i5 |= i8;
            }
            i9 = i5;
            if ((306783379 & i9) == 306783378 || !composerMo14944y.mo14921b()) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                    if (i15 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        modalBottomSheetStateM9800j = m9800j(ModalBottomSheetValue.Hidden, null, null, false, composerMo14944y, 6, 14);
                        i9 &= -897;
                    } else {
                        modalBottomSheetStateM9800j = modalBottomSheetState2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        large = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getLarge();
                        i9 &= -57345;
                    } else {
                        large = shape;
                    }
                    if ((i4 & 32) != 0) {
                        fM9789b = ModalBottomSheetDefaults.f13448a.m9789b();
                        i9 &= -458753;
                    } else {
                        fM9789b = f3;
                    }
                    if ((i4 & 64) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i9 &= -3670017;
                    } else {
                        jM9420n = j3;
                    }
                    if ((i4 & 128) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i9 >> 18) & 14);
                        i9 = (-29360129) & i9;
                    }
                    if ((i4 & 256) != 0) {
                        i9 &= -234881025;
                        jM9790c = ModalBottomSheetDefaults.f13448a.m9790c(composerMo14944y, 0);
                    } else {
                        jM9790c = j5;
                    }
                    modifier2 = modifier3;
                } else {
                    composerMo14944y.mo14930k();
                    if ((i4 & 4) != 0) {
                        i9 &= -897;
                    }
                    if ((i4 & 16) != 0) {
                        i9 &= -57345;
                    }
                    if ((i4 & 32) != 0) {
                        i9 &= -458753;
                    }
                    if ((i4 & 64) != 0) {
                        i9 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        i9 &= -29360129;
                    }
                    if ((i4 & 256) != 0) {
                        i9 &= -234881025;
                    }
                    large = shape;
                    fM9789b = f3;
                    jM9420n = j3;
                    jM9790c = j5;
                    modalBottomSheetStateM9800j = modalBottomSheetState2;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-92970288, i9, -1, "androidx.compose.material.ModalBottomSheetLayout (ModalBottomSheet.kt:361)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller);
                    objMo14909L = compositionScopedCoroutineScopeCanceller;
                }
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                orientation = Orientation.Vertical;
                Alignment.Companion companion2 = Alignment.INSTANCE;
                float f5 = fM9789b;
                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                long j8 = jM9434b;
                Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                Modifier modifier5 = modifier2;
                function0M19969a = companion3.m19969a();
                long j9 = jM9420n;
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
                modifierM21748d = Modifier.INSTANCE;
                Modifier modifierM5460f = SizeKt.m5460f(modifierM21748d, 0.0f, 1, null);
                MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion2.m16923o(), false);
                iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5460f);
                function0M19969a2 = companion3.m19969a();
                shape2 = large;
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
                Updater.m15877e(composerM15873a2, measurePolicyM5080h2, companion3.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                function2M19970b2 = companion3.m19970b();
                if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                function2.invoke(composerMo14944y, Integer.valueOf((i9 >> 27) & 14));
                zMo14911N = composerMo14944y.mo14911N(modalBottomSheetStateM9800j) | composerMo14944y.mo14911N(coroutineScope);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14911N || objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$1$1$1

                        /* JADX INFO: renamed from: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$1$1$1$1 */
                        /* JADX INFO: loaded from: classes12.dex */
                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                        @DebugMetadata(m151440c = "androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$1$1$1$1", m151441f = "ModalBottomSheet.kt", m151442l = {372}, m151443m = "invokeSuspend")
                        static final class C10791 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                            /* JADX INFO: renamed from: l */
                            int f13467l;

                            /* JADX INFO: renamed from: m */
                            final /* synthetic */ ModalBottomSheetState f13468m;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            C10791(ModalBottomSheetState modalBottomSheetState, Continuation continuation) {
                                super(2, continuation);
                                this.f13468m = modalBottomSheetState;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation create(Object obj, Continuation continuation) {
                                return new C10791(this.f13468m, continuation);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                return ((C10791) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                Object objF = IntrinsicsKt.m151432f();
                                int i3 = this.f13467l;
                                if (i3 == 0) {
                                    ResultKt.m150695b(obj);
                                    ModalBottomSheetState modalBottomSheetState = this.f13468m;
                                    this.f13467l = 1;
                                    if (modalBottomSheetState.m9824i(this) == objF) {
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
                            m168184invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168184invoke() {
                            if (((Boolean) modalBottomSheetStateM9800j.getAnchoredDraggableState().getConfirmValueChange().invoke(ModalBottomSheetValue.Hidden)).booleanValue()) {
                                BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C10791(modalBottomSheetStateM9800j, null), 3, null);
                            }
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                Function0 function0 = (Function0) objMo14909L2;
                objM9094x = modalBottomSheetStateM9800j.getAnchoredDraggableState().m9094x();
                modalBottomSheetValue = ModalBottomSheetValue.Hidden;
                if (objM9094x != modalBottomSheetValue) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                m9793c(jM9790c, function0, z4, composerMo14944y, (i9 >> 24) & 14);
                composerMo14944y.mo14926g();
                Modifier modifierM5462h = SizeKt.m5462h(SizeKt.m5448A(boxScopeInstance.mo5089a(modifierM21748d, companion2.m16921m()), 0.0f, f13454c, 1, null), 0.0f, 1, null);
                if (z3) {
                    composerMo14944y.mo14936q(-893004563);
                    zMo14935p = composerMo14944y.mo14935p(modalBottomSheetStateM9800j.getAnchoredDraggableState());
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (zMo14935p || objMo14909L4 == companion.m14946a()) {
                        objMo14909L4 = m9791a(modalBottomSheetStateM9800j.getAnchoredDraggableState(), orientation);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    modifierM19235b = NestedScrollModifierKt.m19235b(modifierM21748d, (NestedScrollConnection) objMo14909L4, null, 2, null);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(-167338882);
                    composerMo14944y.mo14933n();
                    modifierM19235b = modifierM21748d;
                }
                Modifier modifierM9799i = m9799i(modifierM5462h.mo2732j0(modifierM19235b), modalBottomSheetStateM9800j);
                AnchoredDraggableState anchoredDraggableState = modalBottomSheetStateM9800j.getAnchoredDraggableState();
                if (z3 || modalBottomSheetStateM9800j.getAnchoredDraggableState().m9090s() == modalBottomSheetValue) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                Modifier modifierM9051e = AnchoredDraggableKt.m9051e(modifierM9799i, anchoredDraggableState, orientation, z5, false, null, false, 56, null);
                if (z3) {
                    composerMo14944y.mo14936q(-892034697);
                    zMo14911N2 = composerMo14944y.mo14911N(modalBottomSheetStateM9800j) | composerMo14944y.mo14911N(coroutineScope);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14911N2 || objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9804b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                if (modalBottomSheetStateM9800j.m9826k()) {
                                    final ModalBottomSheetState modalBottomSheetState3 = modalBottomSheetStateM9800j;
                                    final CoroutineScope coroutineScope2 = coroutineScope;
                                    SemanticsPropertiesKt.m21900n(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1.1

                                        /* JADX INFO: renamed from: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$1$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes6.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$1$1", m151441f = "ModalBottomSheet.kt", m151442l = {410}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f13473l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ ModalBottomSheetState f13474m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(ModalBottomSheetState modalBottomSheetState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f13474m = modalBottomSheetState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f13474m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f13473l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    ModalBottomSheetState modalBottomSheetState = this.f13474m;
                                                    this.f13473l = 1;
                                                    if (modalBottomSheetState.m9824i(this) == objF) {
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
                                            if (((Boolean) modalBottomSheetState3.getAnchoredDraggableState().getConfirmValueChange().invoke(ModalBottomSheetValue.Hidden)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(modalBottomSheetState3, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                    if (modalBottomSheetStateM9800j.getAnchoredDraggableState().m9090s() == ModalBottomSheetValue.HalfExpanded) {
                                        final ModalBottomSheetState modalBottomSheetState4 = modalBottomSheetStateM9800j;
                                        final CoroutineScope coroutineScope3 = coroutineScope;
                                        SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1.2

                                            /* JADX INFO: renamed from: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$2$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes10.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$2$1", m151441f = "ModalBottomSheet.kt", m151442l = {422}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f13477l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ ModalBottomSheetState f13478m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(ModalBottomSheetState modalBottomSheetState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f13478m = modalBottomSheetState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f13478m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f13477l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        ModalBottomSheetState modalBottomSheetState = this.f13478m;
                                                        this.f13477l = 1;
                                                        if (modalBottomSheetState.m9818c(this) == objF) {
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
                                                if (((Boolean) modalBottomSheetState4.getAnchoredDraggableState().getConfirmValueChange().invoke(ModalBottomSheetValue.Expanded)).booleanValue()) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(modalBottomSheetState4, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    } else if (modalBottomSheetStateM9800j.m9821f()) {
                                        final ModalBottomSheetState modalBottomSheetState5 = modalBottomSheetStateM9800j;
                                        final CoroutineScope coroutineScope4 = coroutineScope;
                                        SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1.3

                                            /* JADX INFO: renamed from: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$3$1, reason: invalid class name */
                                            /* JADX INFO: loaded from: classes13.dex */
                                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                            @DebugMetadata(m151440c = "androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$3$1", m151441f = "ModalBottomSheet.kt", m151442l = {432}, m151443m = "invokeSuspend")
                                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                                /* JADX INFO: renamed from: l */
                                                int f13481l;

                                                /* JADX INFO: renamed from: m */
                                                final /* synthetic */ ModalBottomSheetState f13482m;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                AnonymousClass1(ModalBottomSheetState modalBottomSheetState, Continuation continuation) {
                                                    super(2, continuation);
                                                    this.f13482m = modalBottomSheetState;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation create(Object obj, Continuation continuation) {
                                                    return new AnonymousClass1(this.f13482m, continuation);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object obj) {
                                                    Object objF = IntrinsicsKt.m151432f();
                                                    int i3 = this.f13481l;
                                                    if (i3 == 0) {
                                                        ResultKt.m150695b(obj);
                                                        ModalBottomSheetState modalBottomSheetState = this.f13482m;
                                                        this.f13481l = 1;
                                                        if (modalBottomSheetState.m9823h(this) == objF) {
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
                                                if (((Boolean) modalBottomSheetState5.getAnchoredDraggableState().getConfirmValueChange().invoke(ModalBottomSheetValue.HalfExpanded)).booleanValue()) {
                                                    BuildersKt__Builders_commonKt.m158294d(coroutineScope4, null, null, new AnonymousClass1(modalBottomSheetState5, null), 3, null);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    }
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9804b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    modifierM21748d = SemanticsModifierKt.m21748d(modifierM21748d, false, (Function1) objMo14909L3, 1, null);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(-167264258);
                    composerMo14944y.mo14933n();
                }
                int i17 = i9 >> 12;
                SurfaceKt.m10177a(modifierM9051e.mo2732j0(modifierM21748d), shape2, j9, j8, null, f5, ComposableLambdaKt.m16516e(17396558, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$4
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9805b(Composer composer2, int i18) {
                        if ((i18 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(17396558, i18, -1, "androidx.compose.material.ModalBottomSheetLayout.<anonymous>.<anonymous> (ModalBottomSheet.kt:445)");
                        }
                        Function3 function4 = function3;
                        Modifier.Companion companion4 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                        int iM14891a3 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d3 = composer2.mo14923d();
                        Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer2, companion4);
                        ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a3 = companion5.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a3);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a3 = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a3, measurePolicyM5098a, companion5.m19971c());
                        Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion5.m19973e());
                        Function2 function2M19970b3 = companion5.m19970b();
                        if (composerM15873a3.getInserting() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                            composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                            composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                        }
                        Updater.m15877e(composerM15873a3, modifierM16934e3, companion5.m19972d());
                        function4.invoke(ColumnScopeInstance.f7322a, composer2, 6);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9805b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i9 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864 | (i17 & 896) | (i17 & 7168) | (458752 & i9), 16);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                f4 = f5;
                modalBottomSheetState2 = modalBottomSheetStateM9800j;
                z6 = z3;
                jM9434b = j8;
                j7 = j9;
                modifier4 = modifier5;
            } else {
                composerMo14944y.mo14930k();
                shape2 = shape;
                f4 = f3;
                modifier4 = modifier2;
                jM9790c = j6;
                z6 = z3;
                j7 = j3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final ModalBottomSheetState modalBottomSheetState3 = modalBottomSheetState2;
                final Shape shape3 = shape2;
                final long j10 = jM9434b;
                final long j11 = jM9790c;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9806b(Composer composer2, int i18) {
                        ModalBottomSheetKt.m9792b(function3, modifier4, modalBottomSheetState3, z6, shape3, f4, j7, j10, j11, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9806b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        if ((i3 & 384) == 0) {
            if ((i4 & 4) == 0) {
                modalBottomSheetState2 = modalBottomSheetState;
                if (composerMo14944y.mo14911N(modalBottomSheetState2)) {
                }
                i5 |= i16;
            } else {
                modalBottomSheetState2 = modalBottomSheetState;
            }
            i5 |= i16;
        } else {
            modalBottomSheetState2 = modalBottomSheetState;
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
        if ((i3 & 24576) != 0) {
            if ((i4 & 16) == 0) {
                i14 = Segment.SIZE;
            } else {
                i14 = Segment.SIZE;
            }
            i5 |= i14;
        }
        if ((196608 & i3) != 0) {
            if ((i4 & 32) == 0) {
                i13 = 65536;
            } else {
                i13 = 65536;
            }
            i5 |= i13;
        }
        if ((i3 & 1572864) != 0) {
            if ((i4 & 64) == 0) {
                i12 = 524288;
            } else {
                i12 = 524288;
            }
            i5 |= i12;
        }
        if ((12582912 & i3) == 0) {
            jM9434b = j4;
            if ((i4 & 128) == 0) {
                i11 = 4194304;
            } else {
                i11 = 4194304;
            }
            i5 |= i11;
        } else {
            jM9434b = j4;
        }
        if ((100663296 & i3) == 0) {
            j6 = j5;
            if ((i4 & 256) == 0) {
                i10 = 33554432;
            } else {
                i10 = 33554432;
            }
            i5 |= i10;
        } else {
            j6 = j5;
        }
        if ((i4 & 512) != 0) {
            i5 |= DriveFile.MODE_READ_WRITE;
        } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
            if (composerMo14944y.mo14911N(function2)) {
                i8 = DriveFile.MODE_WRITE_ONLY;
            } else {
                i8 = DriveFile.MODE_READ_ONLY;
            }
            i5 |= i8;
        }
        i9 = i5;
        if ((306783379 & i9) == 306783378) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i15 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    modalBottomSheetStateM9800j = m9800j(ModalBottomSheetValue.Hidden, null, null, false, composerMo14944y, 6, 14);
                    i9 &= -897;
                } else {
                    modalBottomSheetStateM9800j = modalBottomSheetState2;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 16) != 0) {
                    large = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getLarge();
                    i9 &= -57345;
                } else {
                    large = shape;
                }
                if ((i4 & 32) != 0) {
                    fM9789b = ModalBottomSheetDefaults.f13448a.m9789b();
                    i9 &= -458753;
                } else {
                    fM9789b = f3;
                }
                if ((i4 & 64) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i9 &= -3670017;
                } else {
                    jM9420n = j3;
                }
                if ((i4 & 128) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i9 >> 18) & 14);
                    i9 = (-29360129) & i9;
                }
                if ((i4 & 256) != 0) {
                    i9 &= -234881025;
                    jM9790c = ModalBottomSheetDefaults.f13448a.m9790c(composerMo14944y, 0);
                } else {
                    jM9790c = j5;
                }
                modifier2 = modifier3;
            } else {
                if (i15 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    modalBottomSheetStateM9800j = m9800j(ModalBottomSheetValue.Hidden, null, null, false, composerMo14944y, 6, 14);
                    i9 &= -897;
                } else {
                    modalBottomSheetStateM9800j = modalBottomSheetState2;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 16) != 0) {
                    large = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getLarge();
                    i9 &= -57345;
                } else {
                    large = shape;
                }
                if ((i4 & 32) != 0) {
                    fM9789b = ModalBottomSheetDefaults.f13448a.m9789b();
                    i9 &= -458753;
                } else {
                    fM9789b = f3;
                }
                if ((i4 & 64) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i9 &= -3670017;
                } else {
                    jM9420n = j3;
                }
                if ((i4 & 128) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i9 >> 18) & 14);
                    i9 = (-29360129) & i9;
                }
                if ((i4 & 256) != 0) {
                    i9 &= -234881025;
                    jM9790c = ModalBottomSheetDefaults.f13448a.m9790c(composerMo14944y, 0);
                } else {
                    jM9790c = j5;
                }
                modifier2 = modifier3;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-92970288, i9, -1, "androidx.compose.material.ModalBottomSheetLayout (ModalBottomSheet.kt:361)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller2 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller2);
                objMo14909L = compositionScopedCoroutineScopeCanceller2;
            }
            coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
            orientation = Orientation.Vertical;
            Alignment.Companion companion4 = Alignment.INSTANCE;
            float f6 = fM9789b;
            MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(companion4.m16923o(), false);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
            long j12 = jM9434b;
            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
            ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
            Modifier modifier6 = modifier2;
            function0M19969a = companion5.m19969a();
            long j13 = jM9420n;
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
            Updater.m15877e(composerM15873a, measurePolicyM5080h3, companion5.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d3, companion5.m19973e());
            function2M19970b = companion5.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e3, companion5.m19972d());
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
            modifierM21748d = Modifier.INSTANCE;
            Modifier modifierM5460f2 = SizeKt.m5460f(modifierM21748d, 0.0f, 1, null);
            MeasurePolicy measurePolicyM5080h4 = BoxKt.m5080h(companion4.m16923o(), false);
            iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
            Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5460f2);
            function0M19969a2 = companion5.m19969a();
            shape2 = large;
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
            Updater.m15877e(composerM15873a2, measurePolicyM5080h4, companion5.m19971c());
            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d4, companion5.m19973e());
            function2M19970b2 = companion5.m19970b();
            if (composerM15873a2.getInserting()) {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            } else {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            }
            Updater.m15877e(composerM15873a2, modifierM16934e4, companion5.m19972d());
            function2.invoke(composerMo14944y, Integer.valueOf((i9 >> 27) & 14));
            zMo14911N = composerMo14944y.mo14911N(modalBottomSheetStateM9800j) | composerMo14944y.mo14911N(coroutineScope);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14911N) {
                objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$1$1$1

                    /* JADX INFO: renamed from: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$1$1$1$1 */
                    /* JADX INFO: loaded from: classes12.dex */
                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                    @DebugMetadata(m151440c = "androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$1$1$1$1", m151441f = "ModalBottomSheet.kt", m151442l = {372}, m151443m = "invokeSuspend")
                    static final class C10791 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                        /* JADX INFO: renamed from: l */
                        int f13467l;

                        /* JADX INFO: renamed from: m */
                        final /* synthetic */ ModalBottomSheetState f13468m;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        C10791(ModalBottomSheetState modalBottomSheetState, Continuation continuation) {
                            super(2, continuation);
                            this.f13468m = modalBottomSheetState;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new C10791(this.f13468m, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                            return ((C10791) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            Object objF = IntrinsicsKt.m151432f();
                            int i3 = this.f13467l;
                            if (i3 == 0) {
                                ResultKt.m150695b(obj);
                                ModalBottomSheetState modalBottomSheetState = this.f13468m;
                                this.f13467l = 1;
                                if (modalBottomSheetState.m9824i(this) == objF) {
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
                        m168184invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168184invoke() {
                        if (((Boolean) modalBottomSheetStateM9800j.getAnchoredDraggableState().getConfirmValueChange().invoke(ModalBottomSheetValue.Hidden)).booleanValue()) {
                            BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C10791(modalBottomSheetStateM9800j, null), 3, null);
                        }
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$1$1$1

                    /* JADX INFO: renamed from: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$1$1$1$1 */
                    /* JADX INFO: loaded from: classes12.dex */
                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                    @DebugMetadata(m151440c = "androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$1$1$1$1", m151441f = "ModalBottomSheet.kt", m151442l = {372}, m151443m = "invokeSuspend")
                    static final class C10791 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                        /* JADX INFO: renamed from: l */
                        int f13467l;

                        /* JADX INFO: renamed from: m */
                        final /* synthetic */ ModalBottomSheetState f13468m;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        C10791(ModalBottomSheetState modalBottomSheetState, Continuation continuation) {
                            super(2, continuation);
                            this.f13468m = modalBottomSheetState;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new C10791(this.f13468m, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                            return ((C10791) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            Object objF = IntrinsicsKt.m151432f();
                            int i3 = this.f13467l;
                            if (i3 == 0) {
                                ResultKt.m150695b(obj);
                                ModalBottomSheetState modalBottomSheetState = this.f13468m;
                                this.f13467l = 1;
                                if (modalBottomSheetState.m9824i(this) == objF) {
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
                        m168184invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168184invoke() {
                        if (((Boolean) modalBottomSheetStateM9800j.getAnchoredDraggableState().getConfirmValueChange().invoke(ModalBottomSheetValue.Hidden)).booleanValue()) {
                            BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C10791(modalBottomSheetStateM9800j, null), 3, null);
                        }
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            Function0 function1 = (Function0) objMo14909L2;
            objM9094x = modalBottomSheetStateM9800j.getAnchoredDraggableState().m9094x();
            modalBottomSheetValue = ModalBottomSheetValue.Hidden;
            if (objM9094x != modalBottomSheetValue) {
                z4 = true;
            } else {
                z4 = false;
            }
            m9793c(jM9790c, function1, z4, composerMo14944y, (i9 >> 24) & 14);
            composerMo14944y.mo14926g();
            Modifier modifierM5462h2 = SizeKt.m5462h(SizeKt.m5448A(boxScopeInstance2.mo5089a(modifierM21748d, companion4.m16921m()), 0.0f, f13454c, 1, null), 0.0f, 1, null);
            if (z3) {
                composerMo14944y.mo14936q(-893004563);
                zMo14935p = composerMo14944y.mo14935p(modalBottomSheetStateM9800j.getAnchoredDraggableState());
                objMo14909L4 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L4 = m9791a(modalBottomSheetStateM9800j.getAnchoredDraggableState(), orientation);
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = m9791a(modalBottomSheetStateM9800j.getAnchoredDraggableState(), orientation);
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                modifierM19235b = NestedScrollModifierKt.m19235b(modifierM21748d, (NestedScrollConnection) objMo14909L4, null, 2, null);
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(-167338882);
                composerMo14944y.mo14933n();
                modifierM19235b = modifierM21748d;
            }
            Modifier modifierM9799i2 = m9799i(modifierM5462h2.mo2732j0(modifierM19235b), modalBottomSheetStateM9800j);
            AnchoredDraggableState anchoredDraggableState2 = modalBottomSheetStateM9800j.getAnchoredDraggableState();
            if (z3) {
                z5 = false;
            } else {
                z5 = false;
            }
            Modifier modifierM9051e2 = AnchoredDraggableKt.m9051e(modifierM9799i2, anchoredDraggableState2, orientation, z5, false, null, false, 56, null);
            if (z3) {
                composerMo14944y.mo14936q(-892034697);
                zMo14911N2 = composerMo14944y.mo14911N(modalBottomSheetStateM9800j) | composerMo14944y.mo14911N(coroutineScope);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14911N2) {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9804b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            if (modalBottomSheetStateM9800j.m9826k()) {
                                final ModalBottomSheetState modalBottomSheetState4 = modalBottomSheetStateM9800j;
                                final CoroutineScope coroutineScope2 = coroutineScope;
                                SemanticsPropertiesKt.m21900n(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1.1

                                    /* JADX INFO: renamed from: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$1$1, reason: invalid class name */
                                    /* JADX INFO: loaded from: classes6.dex */
                                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                    @DebugMetadata(m151440c = "androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$1$1", m151441f = "ModalBottomSheet.kt", m151442l = {410}, m151443m = "invokeSuspend")
                                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                        /* JADX INFO: renamed from: l */
                                        int f13473l;

                                        /* JADX INFO: renamed from: m */
                                        final /* synthetic */ ModalBottomSheetState f13474m;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        AnonymousClass1(ModalBottomSheetState modalBottomSheetState, Continuation continuation) {
                                            super(2, continuation);
                                            this.f13474m = modalBottomSheetState;
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Continuation create(Object obj, Continuation continuation) {
                                            return new AnonymousClass1(this.f13474m, continuation);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object obj) {
                                            Object objF = IntrinsicsKt.m151432f();
                                            int i3 = this.f13473l;
                                            if (i3 == 0) {
                                                ResultKt.m150695b(obj);
                                                ModalBottomSheetState modalBottomSheetState = this.f13474m;
                                                this.f13473l = 1;
                                                if (modalBottomSheetState.m9824i(this) == objF) {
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
                                        if (((Boolean) modalBottomSheetState4.getAnchoredDraggableState().getConfirmValueChange().invoke(ModalBottomSheetValue.Hidden)).booleanValue()) {
                                            BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(modalBottomSheetState4, null), 3, null);
                                        }
                                        return Boolean.TRUE;
                                    }
                                }, 1, null);
                                if (modalBottomSheetStateM9800j.getAnchoredDraggableState().m9090s() == ModalBottomSheetValue.HalfExpanded) {
                                    final ModalBottomSheetState modalBottomSheetState5 = modalBottomSheetStateM9800j;
                                    final CoroutineScope coroutineScope3 = coroutineScope;
                                    SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1.2

                                        /* JADX INFO: renamed from: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$2$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes10.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$2$1", m151441f = "ModalBottomSheet.kt", m151442l = {422}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f13477l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ ModalBottomSheetState f13478m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(ModalBottomSheetState modalBottomSheetState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f13478m = modalBottomSheetState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f13478m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f13477l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    ModalBottomSheetState modalBottomSheetState = this.f13478m;
                                                    this.f13477l = 1;
                                                    if (modalBottomSheetState.m9818c(this) == objF) {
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
                                            if (((Boolean) modalBottomSheetState5.getAnchoredDraggableState().getConfirmValueChange().invoke(ModalBottomSheetValue.Expanded)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(modalBottomSheetState5, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                } else if (modalBottomSheetStateM9800j.m9821f()) {
                                    final ModalBottomSheetState modalBottomSheetState6 = modalBottomSheetStateM9800j;
                                    final CoroutineScope coroutineScope4 = coroutineScope;
                                    SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1.3

                                        /* JADX INFO: renamed from: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$3$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes13.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$3$1", m151441f = "ModalBottomSheet.kt", m151442l = {432}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f13481l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ ModalBottomSheetState f13482m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(ModalBottomSheetState modalBottomSheetState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f13482m = modalBottomSheetState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f13482m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f13481l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    ModalBottomSheetState modalBottomSheetState = this.f13482m;
                                                    this.f13481l = 1;
                                                    if (modalBottomSheetState.m9823h(this) == objF) {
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
                                            if (((Boolean) modalBottomSheetState6.getAnchoredDraggableState().getConfirmValueChange().invoke(ModalBottomSheetValue.HalfExpanded)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope4, null, null, new AnonymousClass1(modalBottomSheetState6, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                }
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9804b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9804b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            if (modalBottomSheetStateM9800j.m9826k()) {
                                final ModalBottomSheetState modalBottomSheetState4 = modalBottomSheetStateM9800j;
                                final CoroutineScope coroutineScope2 = coroutineScope;
                                SemanticsPropertiesKt.m21900n(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1.1

                                    /* JADX INFO: renamed from: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$1$1, reason: invalid class name */
                                    /* JADX INFO: loaded from: classes6.dex */
                                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                    @DebugMetadata(m151440c = "androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$1$1", m151441f = "ModalBottomSheet.kt", m151442l = {410}, m151443m = "invokeSuspend")
                                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                        /* JADX INFO: renamed from: l */
                                        int f13473l;

                                        /* JADX INFO: renamed from: m */
                                        final /* synthetic */ ModalBottomSheetState f13474m;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        AnonymousClass1(ModalBottomSheetState modalBottomSheetState, Continuation continuation) {
                                            super(2, continuation);
                                            this.f13474m = modalBottomSheetState;
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Continuation create(Object obj, Continuation continuation) {
                                            return new AnonymousClass1(this.f13474m, continuation);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object obj) {
                                            Object objF = IntrinsicsKt.m151432f();
                                            int i3 = this.f13473l;
                                            if (i3 == 0) {
                                                ResultKt.m150695b(obj);
                                                ModalBottomSheetState modalBottomSheetState = this.f13474m;
                                                this.f13473l = 1;
                                                if (modalBottomSheetState.m9824i(this) == objF) {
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
                                        if (((Boolean) modalBottomSheetState4.getAnchoredDraggableState().getConfirmValueChange().invoke(ModalBottomSheetValue.Hidden)).booleanValue()) {
                                            BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(modalBottomSheetState4, null), 3, null);
                                        }
                                        return Boolean.TRUE;
                                    }
                                }, 1, null);
                                if (modalBottomSheetStateM9800j.getAnchoredDraggableState().m9090s() == ModalBottomSheetValue.HalfExpanded) {
                                    final ModalBottomSheetState modalBottomSheetState5 = modalBottomSheetStateM9800j;
                                    final CoroutineScope coroutineScope3 = coroutineScope;
                                    SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1.2

                                        /* JADX INFO: renamed from: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$2$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes10.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$2$1", m151441f = "ModalBottomSheet.kt", m151442l = {422}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f13477l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ ModalBottomSheetState f13478m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(ModalBottomSheetState modalBottomSheetState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f13478m = modalBottomSheetState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f13478m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f13477l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    ModalBottomSheetState modalBottomSheetState = this.f13478m;
                                                    this.f13477l = 1;
                                                    if (modalBottomSheetState.m9818c(this) == objF) {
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
                                            if (((Boolean) modalBottomSheetState5.getAnchoredDraggableState().getConfirmValueChange().invoke(ModalBottomSheetValue.Expanded)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(modalBottomSheetState5, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                } else if (modalBottomSheetStateM9800j.m9821f()) {
                                    final ModalBottomSheetState modalBottomSheetState6 = modalBottomSheetStateM9800j;
                                    final CoroutineScope coroutineScope4 = coroutineScope;
                                    SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1.3

                                        /* JADX INFO: renamed from: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$3$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes13.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$3$1", m151441f = "ModalBottomSheet.kt", m151442l = {432}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f13481l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ ModalBottomSheetState f13482m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(ModalBottomSheetState modalBottomSheetState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f13482m = modalBottomSheetState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f13482m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f13481l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    ModalBottomSheetState modalBottomSheetState = this.f13482m;
                                                    this.f13481l = 1;
                                                    if (modalBottomSheetState.m9823h(this) == objF) {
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
                                            if (((Boolean) modalBottomSheetState6.getAnchoredDraggableState().getConfirmValueChange().invoke(ModalBottomSheetValue.HalfExpanded)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope4, null, null, new AnonymousClass1(modalBottomSheetState6, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                }
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9804b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                modifierM21748d = SemanticsModifierKt.m21748d(modifierM21748d, false, (Function1) objMo14909L3, 1, null);
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(-167264258);
                composerMo14944y.mo14933n();
            }
            int i18 = i9 >> 12;
            SurfaceKt.m10177a(modifierM9051e2.mo2732j0(modifierM21748d), shape2, j13, j12, null, f6, ComposableLambdaKt.m16516e(17396558, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$4
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9805b(Composer composer2, int i19) {
                    if ((i19 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(17396558, i19, -1, "androidx.compose.material.ModalBottomSheetLayout.<anonymous>.<anonymous> (ModalBottomSheet.kt:445)");
                    }
                    Function3 function4 = function3;
                    Modifier.Companion companion6 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                    int iM14891a3 = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d5 = composer2.mo14923d();
                    Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composer2, companion6);
                    ComposeUiNode.Companion companion7 = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a3 = companion7.m19969a();
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer2.mo14928i();
                    if (composer2.getInserting()) {
                        composer2.mo14915R(function0M19969a3);
                    } else {
                        composer2.mo14924e();
                    }
                    Composer composerM15873a3 = Updater.m15873a(composer2);
                    Updater.m15877e(composerM15873a3, measurePolicyM5098a, companion7.m19971c());
                    Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d5, companion7.m19973e());
                    Function2 function2M19970b3 = companion7.m19970b();
                    if (composerM15873a3.getInserting() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                        composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                        composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                    }
                    Updater.m15877e(composerM15873a3, modifierM16934e5, companion7.m19972d());
                    function4.invoke(ColumnScopeInstance.f7322a, composer2, 6);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9805b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, ((i9 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864 | (i18 & 896) | (i18 & 7168) | (458752 & i9), 16);
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            f4 = f6;
            modalBottomSheetState2 = modalBottomSheetStateM9800j;
            z6 = z3;
            jM9434b = j12;
            j7 = j13;
            modifier4 = modifier6;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i15 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    modalBottomSheetStateM9800j = m9800j(ModalBottomSheetValue.Hidden, null, null, false, composerMo14944y, 6, 14);
                    i9 &= -897;
                } else {
                    modalBottomSheetStateM9800j = modalBottomSheetState2;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 16) != 0) {
                    large = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getLarge();
                    i9 &= -57345;
                } else {
                    large = shape;
                }
                if ((i4 & 32) != 0) {
                    fM9789b = ModalBottomSheetDefaults.f13448a.m9789b();
                    i9 &= -458753;
                } else {
                    fM9789b = f3;
                }
                if ((i4 & 64) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i9 &= -3670017;
                } else {
                    jM9420n = j3;
                }
                if ((i4 & 128) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i9 >> 18) & 14);
                    i9 = (-29360129) & i9;
                }
                if ((i4 & 256) != 0) {
                    i9 &= -234881025;
                    jM9790c = ModalBottomSheetDefaults.f13448a.m9790c(composerMo14944y, 0);
                } else {
                    jM9790c = j5;
                }
                modifier2 = modifier3;
            } else {
                if (i15 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    modalBottomSheetStateM9800j = m9800j(ModalBottomSheetValue.Hidden, null, null, false, composerMo14944y, 6, 14);
                    i9 &= -897;
                } else {
                    modalBottomSheetStateM9800j = modalBottomSheetState2;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 16) != 0) {
                    large = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getLarge();
                    i9 &= -57345;
                } else {
                    large = shape;
                }
                if ((i4 & 32) != 0) {
                    fM9789b = ModalBottomSheetDefaults.f13448a.m9789b();
                    i9 &= -458753;
                } else {
                    fM9789b = f3;
                }
                if ((i4 & 64) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i9 &= -3670017;
                } else {
                    jM9420n = j3;
                }
                if ((i4 & 128) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i9 >> 18) & 14);
                    i9 = (-29360129) & i9;
                }
                if ((i4 & 256) != 0) {
                    i9 &= -234881025;
                    jM9790c = ModalBottomSheetDefaults.f13448a.m9790c(composerMo14944y, 0);
                } else {
                    jM9790c = j5;
                }
                modifier2 = modifier3;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-92970288, i9, -1, "androidx.compose.material.ModalBottomSheetLayout (ModalBottomSheet.kt:361)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller3 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller3);
                objMo14909L = compositionScopedCoroutineScopeCanceller3;
            }
            coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
            orientation = Orientation.Vertical;
            Alignment.Companion companion6 = Alignment.INSTANCE;
            float f7 = fM9789b;
            MeasurePolicy measurePolicyM5080h5 = BoxKt.m5080h(companion6.m16923o(), false);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d5 = composerMo14944y.mo14923d();
            long j14 = jM9434b;
            Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
            ComposeUiNode.Companion companion7 = ComposeUiNode.INSTANCE;
            Modifier modifier7 = modifier2;
            function0M19969a = companion7.m19969a();
            long j15 = jM9420n;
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
            Updater.m15877e(composerM15873a, measurePolicyM5080h5, companion7.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d5, companion7.m19973e());
            function2M19970b = companion7.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e5, companion7.m19972d());
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.f7298a;
            modifierM21748d = Modifier.INSTANCE;
            Modifier modifierM5460f3 = SizeKt.m5460f(modifierM21748d, 0.0f, 1, null);
            MeasurePolicy measurePolicyM5080h6 = BoxKt.m5080h(companion6.m16923o(), false);
            iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d6 = composerMo14944y.mo14923d();
            Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5460f3);
            function0M19969a2 = companion7.m19969a();
            shape2 = large;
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
            Updater.m15877e(composerM15873a2, measurePolicyM5080h6, companion7.m19971c());
            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d6, companion7.m19973e());
            function2M19970b2 = companion7.m19970b();
            if (composerM15873a2.getInserting()) {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            } else {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            }
            Updater.m15877e(composerM15873a2, modifierM16934e6, companion7.m19972d());
            function2.invoke(composerMo14944y, Integer.valueOf((i9 >> 27) & 14));
            zMo14911N = composerMo14944y.mo14911N(modalBottomSheetStateM9800j) | composerMo14944y.mo14911N(coroutineScope);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14911N) {
                objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$1$1$1

                    /* JADX INFO: renamed from: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$1$1$1$1 */
                    /* JADX INFO: loaded from: classes12.dex */
                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                    @DebugMetadata(m151440c = "androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$1$1$1$1", m151441f = "ModalBottomSheet.kt", m151442l = {372}, m151443m = "invokeSuspend")
                    static final class C10791 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                        /* JADX INFO: renamed from: l */
                        int f13467l;

                        /* JADX INFO: renamed from: m */
                        final /* synthetic */ ModalBottomSheetState f13468m;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        C10791(ModalBottomSheetState modalBottomSheetState, Continuation continuation) {
                            super(2, continuation);
                            this.f13468m = modalBottomSheetState;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new C10791(this.f13468m, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                            return ((C10791) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            Object objF = IntrinsicsKt.m151432f();
                            int i3 = this.f13467l;
                            if (i3 == 0) {
                                ResultKt.m150695b(obj);
                                ModalBottomSheetState modalBottomSheetState = this.f13468m;
                                this.f13467l = 1;
                                if (modalBottomSheetState.m9824i(this) == objF) {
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
                        m168184invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168184invoke() {
                        if (((Boolean) modalBottomSheetStateM9800j.getAnchoredDraggableState().getConfirmValueChange().invoke(ModalBottomSheetValue.Hidden)).booleanValue()) {
                            BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C10791(modalBottomSheetStateM9800j, null), 3, null);
                        }
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$1$1$1

                    /* JADX INFO: renamed from: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$1$1$1$1 */
                    /* JADX INFO: loaded from: classes12.dex */
                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                    @DebugMetadata(m151440c = "androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$1$1$1$1", m151441f = "ModalBottomSheet.kt", m151442l = {372}, m151443m = "invokeSuspend")
                    static final class C10791 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                        /* JADX INFO: renamed from: l */
                        int f13467l;

                        /* JADX INFO: renamed from: m */
                        final /* synthetic */ ModalBottomSheetState f13468m;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        C10791(ModalBottomSheetState modalBottomSheetState, Continuation continuation) {
                            super(2, continuation);
                            this.f13468m = modalBottomSheetState;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new C10791(this.f13468m, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                            return ((C10791) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            Object objF = IntrinsicsKt.m151432f();
                            int i3 = this.f13467l;
                            if (i3 == 0) {
                                ResultKt.m150695b(obj);
                                ModalBottomSheetState modalBottomSheetState = this.f13468m;
                                this.f13467l = 1;
                                if (modalBottomSheetState.m9824i(this) == objF) {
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
                        m168184invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168184invoke() {
                        if (((Boolean) modalBottomSheetStateM9800j.getAnchoredDraggableState().getConfirmValueChange().invoke(ModalBottomSheetValue.Hidden)).booleanValue()) {
                            BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C10791(modalBottomSheetStateM9800j, null), 3, null);
                        }
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            Function0 function4 = (Function0) objMo14909L2;
            objM9094x = modalBottomSheetStateM9800j.getAnchoredDraggableState().m9094x();
            modalBottomSheetValue = ModalBottomSheetValue.Hidden;
            if (objM9094x != modalBottomSheetValue) {
                z4 = true;
            } else {
                z4 = false;
            }
            m9793c(jM9790c, function4, z4, composerMo14944y, (i9 >> 24) & 14);
            composerMo14944y.mo14926g();
            Modifier modifierM5462h3 = SizeKt.m5462h(SizeKt.m5448A(boxScopeInstance3.mo5089a(modifierM21748d, companion6.m16921m()), 0.0f, f13454c, 1, null), 0.0f, 1, null);
            if (z3) {
                composerMo14944y.mo14936q(-893004563);
                zMo14935p = composerMo14944y.mo14935p(modalBottomSheetStateM9800j.getAnchoredDraggableState());
                objMo14909L4 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L4 = m9791a(modalBottomSheetStateM9800j.getAnchoredDraggableState(), orientation);
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = m9791a(modalBottomSheetStateM9800j.getAnchoredDraggableState(), orientation);
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                modifierM19235b = NestedScrollModifierKt.m19235b(modifierM21748d, (NestedScrollConnection) objMo14909L4, null, 2, null);
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(-167338882);
                composerMo14944y.mo14933n();
                modifierM19235b = modifierM21748d;
            }
            Modifier modifierM9799i3 = m9799i(modifierM5462h3.mo2732j0(modifierM19235b), modalBottomSheetStateM9800j);
            AnchoredDraggableState anchoredDraggableState3 = modalBottomSheetStateM9800j.getAnchoredDraggableState();
            if (z3) {
                z5 = false;
            } else {
                z5 = false;
            }
            Modifier modifierM9051e3 = AnchoredDraggableKt.m9051e(modifierM9799i3, anchoredDraggableState3, orientation, z5, false, null, false, 56, null);
            if (z3) {
                composerMo14944y.mo14936q(-892034697);
                zMo14911N2 = composerMo14944y.mo14911N(modalBottomSheetStateM9800j) | composerMo14944y.mo14911N(coroutineScope);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14911N2) {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9804b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            if (modalBottomSheetStateM9800j.m9826k()) {
                                final ModalBottomSheetState modalBottomSheetState4 = modalBottomSheetStateM9800j;
                                final CoroutineScope coroutineScope2 = coroutineScope;
                                SemanticsPropertiesKt.m21900n(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1.1

                                    /* JADX INFO: renamed from: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$1$1, reason: invalid class name */
                                    /* JADX INFO: loaded from: classes6.dex */
                                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                    @DebugMetadata(m151440c = "androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$1$1", m151441f = "ModalBottomSheet.kt", m151442l = {410}, m151443m = "invokeSuspend")
                                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                        /* JADX INFO: renamed from: l */
                                        int f13473l;

                                        /* JADX INFO: renamed from: m */
                                        final /* synthetic */ ModalBottomSheetState f13474m;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        AnonymousClass1(ModalBottomSheetState modalBottomSheetState, Continuation continuation) {
                                            super(2, continuation);
                                            this.f13474m = modalBottomSheetState;
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Continuation create(Object obj, Continuation continuation) {
                                            return new AnonymousClass1(this.f13474m, continuation);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object obj) {
                                            Object objF = IntrinsicsKt.m151432f();
                                            int i3 = this.f13473l;
                                            if (i3 == 0) {
                                                ResultKt.m150695b(obj);
                                                ModalBottomSheetState modalBottomSheetState = this.f13474m;
                                                this.f13473l = 1;
                                                if (modalBottomSheetState.m9824i(this) == objF) {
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
                                        if (((Boolean) modalBottomSheetState4.getAnchoredDraggableState().getConfirmValueChange().invoke(ModalBottomSheetValue.Hidden)).booleanValue()) {
                                            BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(modalBottomSheetState4, null), 3, null);
                                        }
                                        return Boolean.TRUE;
                                    }
                                }, 1, null);
                                if (modalBottomSheetStateM9800j.getAnchoredDraggableState().m9090s() == ModalBottomSheetValue.HalfExpanded) {
                                    final ModalBottomSheetState modalBottomSheetState5 = modalBottomSheetStateM9800j;
                                    final CoroutineScope coroutineScope3 = coroutineScope;
                                    SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1.2

                                        /* JADX INFO: renamed from: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$2$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes10.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$2$1", m151441f = "ModalBottomSheet.kt", m151442l = {422}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f13477l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ ModalBottomSheetState f13478m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(ModalBottomSheetState modalBottomSheetState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f13478m = modalBottomSheetState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f13478m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f13477l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    ModalBottomSheetState modalBottomSheetState = this.f13478m;
                                                    this.f13477l = 1;
                                                    if (modalBottomSheetState.m9818c(this) == objF) {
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
                                            if (((Boolean) modalBottomSheetState5.getAnchoredDraggableState().getConfirmValueChange().invoke(ModalBottomSheetValue.Expanded)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(modalBottomSheetState5, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                } else if (modalBottomSheetStateM9800j.m9821f()) {
                                    final ModalBottomSheetState modalBottomSheetState6 = modalBottomSheetStateM9800j;
                                    final CoroutineScope coroutineScope4 = coroutineScope;
                                    SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1.3

                                        /* JADX INFO: renamed from: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$3$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes13.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$3$1", m151441f = "ModalBottomSheet.kt", m151442l = {432}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f13481l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ ModalBottomSheetState f13482m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(ModalBottomSheetState modalBottomSheetState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f13482m = modalBottomSheetState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f13482m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f13481l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    ModalBottomSheetState modalBottomSheetState = this.f13482m;
                                                    this.f13481l = 1;
                                                    if (modalBottomSheetState.m9823h(this) == objF) {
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
                                            if (((Boolean) modalBottomSheetState6.getAnchoredDraggableState().getConfirmValueChange().invoke(ModalBottomSheetValue.HalfExpanded)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope4, null, null, new AnonymousClass1(modalBottomSheetState6, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                }
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9804b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9804b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            if (modalBottomSheetStateM9800j.m9826k()) {
                                final ModalBottomSheetState modalBottomSheetState4 = modalBottomSheetStateM9800j;
                                final CoroutineScope coroutineScope2 = coroutineScope;
                                SemanticsPropertiesKt.m21900n(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1.1

                                    /* JADX INFO: renamed from: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$1$1, reason: invalid class name */
                                    /* JADX INFO: loaded from: classes6.dex */
                                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                    @DebugMetadata(m151440c = "androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$1$1", m151441f = "ModalBottomSheet.kt", m151442l = {410}, m151443m = "invokeSuspend")
                                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                        /* JADX INFO: renamed from: l */
                                        int f13473l;

                                        /* JADX INFO: renamed from: m */
                                        final /* synthetic */ ModalBottomSheetState f13474m;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        AnonymousClass1(ModalBottomSheetState modalBottomSheetState, Continuation continuation) {
                                            super(2, continuation);
                                            this.f13474m = modalBottomSheetState;
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Continuation create(Object obj, Continuation continuation) {
                                            return new AnonymousClass1(this.f13474m, continuation);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object obj) {
                                            Object objF = IntrinsicsKt.m151432f();
                                            int i3 = this.f13473l;
                                            if (i3 == 0) {
                                                ResultKt.m150695b(obj);
                                                ModalBottomSheetState modalBottomSheetState = this.f13474m;
                                                this.f13473l = 1;
                                                if (modalBottomSheetState.m9824i(this) == objF) {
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
                                        if (((Boolean) modalBottomSheetState4.getAnchoredDraggableState().getConfirmValueChange().invoke(ModalBottomSheetValue.Hidden)).booleanValue()) {
                                            BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(modalBottomSheetState4, null), 3, null);
                                        }
                                        return Boolean.TRUE;
                                    }
                                }, 1, null);
                                if (modalBottomSheetStateM9800j.getAnchoredDraggableState().m9090s() == ModalBottomSheetValue.HalfExpanded) {
                                    final ModalBottomSheetState modalBottomSheetState5 = modalBottomSheetStateM9800j;
                                    final CoroutineScope coroutineScope3 = coroutineScope;
                                    SemanticsPropertiesKt.m21906q(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1.2

                                        /* JADX INFO: renamed from: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$2$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes10.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$2$1", m151441f = "ModalBottomSheet.kt", m151442l = {422}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f13477l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ ModalBottomSheetState f13478m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(ModalBottomSheetState modalBottomSheetState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f13478m = modalBottomSheetState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f13478m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f13477l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    ModalBottomSheetState modalBottomSheetState = this.f13478m;
                                                    this.f13477l = 1;
                                                    if (modalBottomSheetState.m9818c(this) == objF) {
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
                                            if (((Boolean) modalBottomSheetState5.getAnchoredDraggableState().getConfirmValueChange().invoke(ModalBottomSheetValue.Expanded)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new AnonymousClass1(modalBottomSheetState5, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                } else if (modalBottomSheetStateM9800j.m9821f()) {
                                    final ModalBottomSheetState modalBottomSheetState6 = modalBottomSheetStateM9800j;
                                    final CoroutineScope coroutineScope4 = coroutineScope;
                                    SemanticsPropertiesKt.m21884f(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1.3

                                        /* JADX INFO: renamed from: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$3$1, reason: invalid class name */
                                        /* JADX INFO: loaded from: classes13.dex */
                                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                                        @DebugMetadata(m151440c = "androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$3$1", m151441f = "ModalBottomSheet.kt", m151442l = {432}, m151443m = "invokeSuspend")
                                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                            /* JADX INFO: renamed from: l */
                                            int f13481l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ ModalBottomSheetState f13482m;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(ModalBottomSheetState modalBottomSheetState, Continuation continuation) {
                                                super(2, continuation);
                                                this.f13482m = modalBottomSheetState;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation create(Object obj, Continuation continuation) {
                                                return new AnonymousClass1(this.f13482m, continuation);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                Object objF = IntrinsicsKt.m151432f();
                                                int i3 = this.f13481l;
                                                if (i3 == 0) {
                                                    ResultKt.m150695b(obj);
                                                    ModalBottomSheetState modalBottomSheetState = this.f13482m;
                                                    this.f13481l = 1;
                                                    if (modalBottomSheetState.m9823h(this) == objF) {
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
                                            if (((Boolean) modalBottomSheetState6.getAnchoredDraggableState().getConfirmValueChange().invoke(ModalBottomSheetValue.HalfExpanded)).booleanValue()) {
                                                BuildersKt__Builders_commonKt.m158294d(coroutineScope4, null, null, new AnonymousClass1(modalBottomSheetState6, null), 3, null);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }, 1, null);
                                }
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9804b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                modifierM21748d = SemanticsModifierKt.m21748d(modifierM21748d, false, (Function1) objMo14909L3, 1, null);
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(-167264258);
                composerMo14944y.mo14933n();
            }
            int i19 = i9 >> 12;
            SurfaceKt.m10177a(modifierM9051e3.mo2732j0(modifierM21748d), shape2, j15, j14, null, f7, ComposableLambdaKt.m16516e(17396558, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$4
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9805b(Composer composer2, int i110) {
                    if ((i110 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(17396558, i110, -1, "androidx.compose.material.ModalBottomSheetLayout.<anonymous>.<anonymous> (ModalBottomSheet.kt:445)");
                    }
                    Function3 function5 = function3;
                    Modifier.Companion companion8 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                    int iM14891a3 = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d7 = composer2.mo14923d();
                    Modifier modifierM16934e7 = ComposedModifierKt.m16934e(composer2, companion8);
                    ComposeUiNode.Companion companion9 = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a3 = companion9.m19969a();
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer2.mo14928i();
                    if (composer2.getInserting()) {
                        composer2.mo14915R(function0M19969a3);
                    } else {
                        composer2.mo14924e();
                    }
                    Composer composerM15873a3 = Updater.m15873a(composer2);
                    Updater.m15877e(composerM15873a3, measurePolicyM5098a, companion9.m19971c());
                    Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d7, companion9.m19973e());
                    Function2 function2M19970b3 = companion9.m19970b();
                    if (composerM15873a3.getInserting() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                        composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                        composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                    }
                    Updater.m15877e(composerM15873a3, modifierM16934e7, companion9.m19972d());
                    function5.invoke(ColumnScopeInstance.f7322a, composer2, 6);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9805b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, ((i9 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1572864 | (i19 & 896) | (i19 & 7168) | (458752 & i9), 16);
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            f4 = f7;
            modalBottomSheetState2 = modalBottomSheetStateM9800j;
            z6 = z3;
            jM9434b = j14;
            j7 = j15;
            modifier4 = modifier7;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final ModalBottomSheetState modalBottomSheetState4 = modalBottomSheetState2;
            final Shape shape4 = shape2;
            final long j16 = jM9434b;
            final long j17 = jM9790c;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9806b(Composer composer2, int i110) {
                    ModalBottomSheetKt.m9792b(function3, modifier4, modalBottomSheetState4, z6, shape4, f4, j7, j16, j17, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9806b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m9793c(final long j3, final Function0 function0, final boolean z2, Composer composer, final int i3) {
        int i4;
        Modifier modifierM21747c;
        Composer composerMo14944y = composer.mo14944y(-526532668);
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
                ComposerKt.m15078S(-526532668, i5, -1, "androidx.compose.material.Scrim (ModalBottomSheet.kt:496)");
            }
            if (j3 != 16) {
                composerMo14944y.mo14936q(477285297);
                final State stateM3212d = AnimateAsStateKt.m3212d(z2 ? 1.0f : 0.0f, new TweenSpec(0, 0, null, 7, null), 0.0f, null, null, composerMo14944y, 48, 28);
                final String strM10176a = Strings_androidKt.m10176a(Strings.INSTANCE.m10170b(), composerMo14944y, 6);
                if (z2) {
                    composerMo14944y.mo14936q(477511845);
                    Modifier.Companion companion = Modifier.INSTANCE;
                    int i6 = i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                    boolean z3 = i6 == 32;
                    Object objMo14909L = composerMo14944y.mo14909L();
                    if (z3 || objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = new ModalBottomSheetKt$Scrim$dismissModifier$1$1(function0, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Modifier modifierM19501d = SuspendingPointerInputFilterKt.m19501d(companion, function0, (Function2) objMo14909L);
                    boolean zMo14935p = composerMo14944y.mo14935p(strM10176a) | (i6 == 32);
                    Object objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        objMo14909L2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.ModalBottomSheetKt$Scrim$dismissModifier$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9811b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM10176a);
                                final Function0 function1 = function0;
                                SemanticsPropertiesKt.m21924z(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material.ModalBottomSheetKt$Scrim$dismissModifier$2$1.1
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
                                m9811b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    modifierM21747c = SemanticsModifierKt.m21747c(modifierM19501d, true, (Function1) objMo14909L2);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(477792674);
                    composerMo14944y.mo14933n();
                    modifierM21747c = Modifier.INSTANCE;
                }
                Modifier modifierMo2732j0 = SizeKt.m5460f(Modifier.INSTANCE, 0.0f, 1, null).mo2732j0(modifierM21747c);
                boolean zMo14935p2 = composerMo14944y.mo14935p(stateM3212d) | ((i5 & 14) == 4);
                Object objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                    objMo14909L3 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.ModalBottomSheetKt$Scrim$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9807b(DrawScope drawScope) {
                            DrawScope.CC.m18473o(drawScope, j3, 0L, 0L, ModalBottomSheetKt.m9794d(stateM3212d), null, null, 0, 118, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9807b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                CanvasKt.m3938b(modifierMo2732j0, (Function1) objMo14909L3, composerMo14944y, 0);
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(478008930);
                composerMo14944y.mo14933n();
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ModalBottomSheetKt$Scrim$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9808b(Composer composer2, int i7) {
                    ModalBottomSheetKt.m9793c(j3, function0, z2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9808b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final float m9794d(State state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX INFO: renamed from: i */
    private static final Modifier m9799i(Modifier modifier, final ModalBottomSheetState modalBottomSheetState) {
        return AnchoredDraggableKt.m9054h(modifier, modalBottomSheetState.getAnchoredDraggableState(), Orientation.Vertical, new Function2<IntSize, Constraints, Pair<? extends DraggableAnchors<ModalBottomSheetValue>, ? extends ModalBottomSheetValue>>() { // from class: androidx.compose.material.ModalBottomSheetKt$modalBottomSheetAnchors$1

            /* JADX INFO: loaded from: classes13.dex */
            @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            public /* synthetic */ class WhenMappings {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f13510a;

                static {
                    int[] iArr = new int[ModalBottomSheetValue.values().length];
                    try {
                        iArr[ModalBottomSheetValue.Hidden.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[ModalBottomSheetValue.HalfExpanded.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[ModalBottomSheetValue.Expanded.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f13510a = iArr;
                }
            }

            {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final Pair m9812b(final long j3, long j4) {
                final float fM23517k = Constraints.m23517k(j4);
                final ModalBottomSheetState modalBottomSheetState2 = modalBottomSheetState;
                DraggableAnchors draggableAnchorsM9047a = AnchoredDraggableKt.m9047a(new Function1<DraggableAnchorsConfig<ModalBottomSheetValue>, Unit>() { // from class: androidx.compose.material.ModalBottomSheetKt$modalBottomSheetAnchors$1$newAnchors$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9813b(DraggableAnchorsConfig draggableAnchorsConfig) {
                        draggableAnchorsConfig.m9545a(ModalBottomSheetValue.Hidden, fM23517k);
                        float f3 = fM23517k / 2.0f;
                        if (!modalBottomSheetState2.getIsSkipHalfExpanded() && IntSize.m23636f(j3) > f3) {
                            draggableAnchorsConfig.m9545a(ModalBottomSheetValue.HalfExpanded, f3);
                        }
                        if (IntSize.m23636f(j3) != 0) {
                            draggableAnchorsConfig.m9545a(ModalBottomSheetValue.Expanded, Math.max(0.0f, fM23517k - IntSize.m23636f(j3)));
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9813b((DraggableAnchorsConfig) obj);
                        return Unit.f175455a;
                    }
                });
                boolean z2 = modalBottomSheetState.getAnchoredDraggableState().m9086o().getSize() > 0;
                ModalBottomSheetValue modalBottomSheetValueM9820e = modalBottomSheetState.m9820e();
                if (z2 || !draggableAnchorsM9047a.mo9541c(modalBottomSheetValueM9820e)) {
                    int i3 = WhenMappings.f13510a[modalBottomSheetState.m9822g().ordinal()];
                    if (i3 == 1) {
                        modalBottomSheetValueM9820e = ModalBottomSheetValue.Hidden;
                    } else {
                        if (i3 != 2 && i3 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        ModalBottomSheetValue modalBottomSheetValue = ModalBottomSheetValue.HalfExpanded;
                        if (!draggableAnchorsM9047a.mo9541c(modalBottomSheetValue)) {
                            modalBottomSheetValue = ModalBottomSheetValue.Expanded;
                            if (!draggableAnchorsM9047a.mo9541c(modalBottomSheetValue)) {
                                modalBottomSheetValue = ModalBottomSheetValue.Hidden;
                            }
                        }
                        modalBottomSheetValueM9820e = modalBottomSheetValue;
                    }
                }
                return TuplesKt.m150704a(draggableAnchorsM9047a, modalBottomSheetValueM9820e);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return m9812b(((IntSize) obj).getPackedValue(), ((Constraints) obj2).getValue());
            }
        });
    }

    /* JADX INFO: renamed from: j */
    public static final ModalBottomSheetState m9800j(final ModalBottomSheetValue modalBottomSheetValue, AnimationSpec animationSpec, Function1 function1, boolean z2, Composer composer, int i3, int i4) {
        boolean z3 = true;
        AnimationSpec animationSpecM9788a = (i4 & 2) != 0 ? ModalBottomSheetDefaults.f13448a.m9788a() : animationSpec;
        Function1 function2 = (i4 & 4) != 0 ? new Function1<ModalBottomSheetValue, Boolean>() { // from class: androidx.compose.material.ModalBottomSheetKt$rememberModalBottomSheetState$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(ModalBottomSheetValue modalBottomSheetValue2) {
                return Boolean.TRUE;
            }
        } : function1;
        boolean z4 = (i4 & 8) != 0 ? false : z2;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-126412120, i3, -1, "androidx.compose.material.rememberModalBottomSheetState (ModalBottomSheet.kt:291)");
        }
        final Density density = (Density) composer.mo14900C(CompositionLocalsKt.m21159e());
        composer.mo14913P(976450751, modalBottomSheetValue);
        Object[] objArr = {modalBottomSheetValue, animationSpecM9788a, Boolean.valueOf(z4), function2, density};
        Saver saverM9828a = ModalBottomSheetState.INSTANCE.m9828a(animationSpecM9788a, function2, z4, density);
        boolean zMo14935p = ((((i3 & 14) ^ 6) > 4 && composer.mo14935p(modalBottomSheetValue)) || (i3 & 6) == 4) | composer.mo14935p(density) | ((((i3 & 896) ^ 384) > 256 && composer.mo14935p(function2)) || (i3 & 384) == 256) | composer.mo14911N(animationSpecM9788a);
        if ((((i3 & 7168) ^ 3072) <= 2048 || !composer.mo14938s(z4)) && (i3 & 3072) != 2048) {
            z3 = false;
        }
        boolean z5 = zMo14935p | z3;
        Object objMo14909L = composer.mo14909L();
        if (z5 || objMo14909L == Composer.INSTANCE.m14946a()) {
            final Function1 function3 = function2;
            final AnimationSpec animationSpec2 = animationSpecM9788a;
            final boolean z6 = z4;
            Object obj = new Function0<ModalBottomSheetState>() { // from class: androidx.compose.material.ModalBottomSheetKt$rememberModalBottomSheetState$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final ModalBottomSheetState invoke() {
                    return new ModalBottomSheetState(modalBottomSheetValue, density, function3, animationSpec2, z6);
                }
            };
            composer.mo14902E(obj);
            objMo14909L = obj;
        }
        ModalBottomSheetState modalBottomSheetState = (ModalBottomSheetState) RememberSaveableKt.m16555e(objArr, saverM9828a, null, (Function0) objMo14909L, composer, 0, 4);
        composer.mo14918U();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return modalBottomSheetState;
    }
}
