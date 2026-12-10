package androidx.compose.material3;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.p005ui.window.SecureFlagPolicy;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a¹\u0001\u0010\u001a\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\u0015\b\u0002\u0010\u0011\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u001c\u0010\u0019\u001a\u0018\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u0016¢\u0006\u0002\b\u0010¢\u0006\u0002\b\u0018H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001aL\u0010 \u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u001c2\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u0010H\u0001¢\u0006\u0004\b \u0010!\u001a\u0013\u0010$\u001a\u00020#*\u00020\"H\u0000¢\u0006\u0004\b$\u0010%\u001a\u001b\u0010(\u001a\u00020#*\u00020&2\u0006\u0010'\u001a\u00020#H\u0002¢\u0006\u0004\b(\u0010)\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006+²\u0006\u0017\u0010*\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00108\nX\u008a\u0084\u0002"}, m150671d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/material3/SheetState;", "sheetState", "Landroidx/compose/ui/unit/Dp;", "sheetMaxWidth", "Landroidx/compose/ui/graphics/Shape;", "shape", "Landroidx/compose/ui/graphics/Color;", "containerColor", "contentColor", "tonalElevation", "scrimColor", "Landroidx/compose/runtime/Composable;", "dragHandle", "Landroidx/compose/foundation/layout/WindowInsets;", "windowInsets", "Landroidx/compose/material3/ModalBottomSheetProperties;", "properties", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "content", "a", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/SheetState;FLandroidx/compose/ui/graphics/Shape;JJFJLkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/ModalBottomSheetProperties;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "Landroidx/compose/animation/core/Animatable;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "predictiveBackProgress", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/ModalBottomSheetProperties;Landroidx/compose/animation/core/Animatable;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroid/view/View;", "", "f", "(Landroid/view/View;)Z", "Landroidx/compose/ui/window/SecureFlagPolicy;", "isSecureFlagSetOnParent", "g", "(Landroidx/compose/ui/window/SecureFlagPolicy;Z)Z", "currentContent", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ModalBottomSheet_androidKt {

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f18696a;

        static {
            int[] iArr = new int[SecureFlagPolicy.values().length];
            try {
                iArr[SecureFlagPolicy.SecureOff.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SecureFlagPolicy.SecureOn.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SecureFlagPolicy.Inherit.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f18696a = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0116  */
    /* JADX WARN: Code duplicated, block: B:102:0x011a  */
    /* JADX WARN: Code duplicated, block: B:104:0x011d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0125  */
    /* JADX WARN: Code duplicated, block: B:107:0x0128  */
    /* JADX WARN: Code duplicated, block: B:111:0x0130  */
    /* JADX WARN: Code duplicated, block: B:113:0x0134  */
    /* JADX WARN: Code duplicated, block: B:116:0x013f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:119:0x0146  */
    /* JADX WARN: Code duplicated, block: B:122:0x014e  */
    /* JADX WARN: Code duplicated, block: B:124:0x0153  */
    /* JADX WARN: Code duplicated, block: B:126:0x0159  */
    /* JADX WARN: Code duplicated, block: B:128:0x015f  */
    /* JADX WARN: Code duplicated, block: B:129:0x0162  */
    /* JADX WARN: Code duplicated, block: B:133:0x016b  */
    /* JADX WARN: Code duplicated, block: B:134:0x0170  */
    /* JADX WARN: Code duplicated, block: B:136:0x0176  */
    /* JADX WARN: Code duplicated, block: B:138:0x017c  */
    /* JADX WARN: Code duplicated, block: B:139:0x017f  */
    /* JADX WARN: Code duplicated, block: B:143:0x018c  */
    /* JADX WARN: Code duplicated, block: B:149:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:151:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:173:0x0207 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:174:0x0209  */
    /* JADX WARN: Code duplicated, block: B:175:0x020c  */
    /* JADX WARN: Code duplicated, block: B:178:0x0212  */
    /* JADX WARN: Code duplicated, block: B:179:0x021b  */
    /* JADX WARN: Code duplicated, block: B:181:0x021e  */
    /* JADX WARN: Code duplicated, block: B:182:0x0225  */
    /* JADX WARN: Code duplicated, block: B:185:0x022c  */
    /* JADX WARN: Code duplicated, block: B:186:0x0235  */
    /* JADX WARN: Code duplicated, block: B:189:0x023b  */
    /* JADX WARN: Code duplicated, block: B:190:0x024a  */
    /* JADX WARN: Code duplicated, block: B:193:0x0254  */
    /* JADX WARN: Code duplicated, block: B:195:0x0263  */
    /* JADX WARN: Code duplicated, block: B:196:0x026a  */
    /* JADX WARN: Code duplicated, block: B:199:0x0270  */
    /* JADX WARN: Code duplicated, block: B:200:0x027f  */
    /* JADX WARN: Code duplicated, block: B:202:0x0287  */
    /* JADX WARN: Code duplicated, block: B:203:0x028e  */
    /* JADX WARN: Code duplicated, block: B:206:0x0294  */
    /* JADX WARN: Code duplicated, block: B:207:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:209:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:211:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:214:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:215:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:218:0x030d  */
    /* JADX WARN: Code duplicated, block: B:222:0x0326  */
    /* JADX WARN: Code duplicated, block: B:224:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0050  */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:31:0x005b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x006d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:43:0x0079  */
    /* JADX WARN: Code duplicated, block: B:44:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0084  */
    /* JADX WARN: Code duplicated, block: B:50:0x0088  */
    /* JADX WARN: Code duplicated, block: B:53:0x0093 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:56:0x009a  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00be  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00da  */
    /* JADX WARN: Code duplicated, block: B:80:0x00df  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:84:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:94:0x0107 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:97:0x010e  */
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m12119a(final Function0 function0, Modifier modifier, SheetState sheetState, float f3, Shape shape, long j3, long j4, float f4, long j5, Function2 function2, WindowInsets windowInsets, ModalBottomSheetProperties modalBottomSheetProperties, final Function3 function3, Composer composer, final int i3, final int i4, final int i5) {
        int i6;
        Modifier modifier2;
        SheetState sheetState2;
        int i7;
        int i8;
        long jM11247c;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        Modifier modifier3;
        SheetState sheetStateM12095l;
        float fM10909f;
        Shape shapeM10907d;
        int i18;
        long jM10905b;
        float fM23553h;
        long jM10908e;
        int i19;
        Function2 function2M11320a;
        final WindowInsets windowInsetsM10911h;
        ModalBottomSheetProperties modalBottomSheetPropertiesM12065a;
        int i20;
        float f5;
        Function2 function4;
        long j6;
        Composer composer2;
        final float f6;
        final WindowInsets windowInsets2;
        final ModalBottomSheetProperties modalBottomSheetProperties2;
        final Function2 function5;
        final float f7;
        final SheetState sheetState3;
        final long j7;
        final Shape shape2;
        final Modifier modifier4;
        final long j8;
        final long j9;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i21;
        int i22;
        Composer composerMo14944y = composer.mo14944y(944867294);
        if ((i5 & 1) != 0) {
            i6 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i6 = (composerMo14944y.mo14911N(function0) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        int i23 = i5 & 2;
        if (i23 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i6 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                if ((i5 & 4) == 0) {
                    sheetState2 = sheetState;
                    int i24 = composerMo14944y.mo14935p(sheetState2) ? 256 : 128;
                    i6 |= i24;
                } else {
                    sheetState2 = sheetState;
                }
                i6 |= i24;
            } else {
                sheetState2 = sheetState;
            }
            i7 = i5 & 8;
            if (i7 != 0) {
                if ((i3 & 3072) == 0) {
                    if (composerMo14944y.mo14939t(f3)) {
                        i8 = C13781a.f101803n;
                    } else {
                        i8 = 1024;
                    }
                    i6 |= i8;
                }
                if ((i3 & 24576) != 0) {
                    i6 |= ((i5 & 16) == 0 || !composerMo14944y.mo14935p(shape)) ? Segment.SIZE : Http2.INITIAL_MAX_FRAME_SIZE;
                }
                if ((i3 & 196608) != 0) {
                    if ((i5 & 32) == 0 || !composerMo14944y.mo14941v(j3)) {
                        i22 = 65536;
                    } else {
                        i22 = 131072;
                    }
                    i6 |= i22;
                }
                if ((i3 & 1572864) == 0) {
                    jM11247c = j4;
                    if ((i5 & 64) == 0 || !composerMo14944y.mo14941v(jM11247c)) {
                        i21 = 524288;
                    } else {
                        i21 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    }
                    i6 |= i21;
                } else {
                    jM11247c = j4;
                }
                i9 = i5 & 128;
                if (i9 != 0) {
                    i6 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14939t(f4)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i6 |= i10;
                }
                if ((i3 & 100663296) != 0) {
                    i6 |= ((i5 & 256) == 0 || !composerMo14944y.mo14941v(j5)) ? 33554432 : 67108864;
                }
                i11 = i5 & 512;
                if (i11 != 0) {
                    if ((805306368 & i3) == 0) {
                        if (composerMo14944y.mo14911N(function2)) {
                            i12 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i12 = DriveFile.MODE_READ_ONLY;
                        }
                        i6 |= i12;
                    }
                    if ((i4 & 6) == 0) {
                        i13 = i4 | (((i5 & 1024) == 0 || !composerMo14944y.mo14935p(windowInsets)) ? 2 : 4);
                    } else {
                        i13 = i4;
                    }
                    i14 = i5 & C13781a.f101803n;
                    if (i14 != 0) {
                        i13 |= 48;
                    } else if ((i4 & 48) == 0) {
                        if (composerMo14944y.mo14935p(modalBottomSheetProperties)) {
                            i15 = 32;
                        } else {
                            i15 = 16;
                        }
                        i13 |= i15;
                    }
                    i16 = i13;
                    if ((i5 & 4096) != 0) {
                        i16 |= 384;
                    } else if ((i4 & 384) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i17 = 256;
                        } else {
                            i17 = 128;
                        }
                        i16 |= i17;
                    }
                    if ((306783379 & i6) != 306783378 && (i16 & 147) == 146 && composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14930k();
                        f6 = f3;
                        shape2 = shape;
                        j7 = j3;
                        function5 = function2;
                        windowInsets2 = windowInsets;
                        modalBottomSheetProperties2 = modalBottomSheetProperties;
                        composer2 = composerMo14944y;
                        modifier4 = modifier2;
                        sheetState3 = sheetState2;
                        j8 = jM11247c;
                        f7 = f4;
                        j9 = j5;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i23 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if ((i5 & 4) != 0) {
                                sheetStateM12095l = ModalBottomSheetKt.m12095l(false, null, composerMo14944y, 0, 3);
                                i6 &= -897;
                            } else {
                                sheetStateM12095l = sheetState2;
                            }
                            if (i7 != 0) {
                                fM10909f = BottomSheetDefaults.f16226a.m10909f();
                            } else {
                                fM10909f = f3;
                            }
                            if ((i5 & 16) != 0) {
                                shapeM10907d = BottomSheetDefaults.f16226a.m10907d(composerMo14944y, 6);
                                i6 &= -57345;
                            } else {
                                shapeM10907d = shape;
                            }
                            if ((i5 & 32) != 0) {
                                i18 = i6 & (-458753);
                                jM10905b = BottomSheetDefaults.f16226a.m10905b(composerMo14944y, 6);
                            } else {
                                i18 = i6;
                                jM10905b = j3;
                            }
                            if ((i5 & 64) != 0) {
                                jM11247c = ColorSchemeKt.m11247c(jM10905b, composerMo14944y, (i18 >> 15) & 14);
                                i18 &= -3670017;
                            }
                            if (i9 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if ((i5 & 256) != 0) {
                                jM10908e = BottomSheetDefaults.f16226a.m10908e(composerMo14944y, 6);
                                i19 = i18 & (-234881025);
                            } else {
                                jM10908e = j5;
                                i19 = i18;
                            }
                            if (i11 != 0) {
                                function2M11320a = ComposableSingletons$ModalBottomSheet_androidKt.f17049a.m11320a();
                            } else {
                                function2M11320a = function2;
                            }
                            if ((i5 & 1024) != 0) {
                                windowInsetsM10911h = BottomSheetDefaults.f16226a.m10911h(composerMo14944y, 6);
                                i16 &= -15;
                            } else {
                                windowInsetsM10911h = windowInsets;
                            }
                            if (i14 != 0) {
                                modalBottomSheetPropertiesM12065a = ModalBottomSheetDefaults.f18499a.m12065a();
                            } else {
                                modalBottomSheetPropertiesM12065a = modalBottomSheetProperties;
                            }
                            i20 = i16;
                            modifier2 = modifier3;
                            f5 = fM23553h;
                            function4 = function2M11320a;
                            j6 = jM10908e;
                        } else {
                            composerMo14944y.mo14930k();
                            if ((i5 & 4) != 0) {
                                i6 &= -897;
                            }
                            if ((i5 & 16) != 0) {
                                i6 &= -57345;
                            }
                            if ((i5 & 32) != 0) {
                                i6 &= -458753;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                            }
                            if ((i5 & 256) != 0) {
                                i6 &= -234881025;
                            }
                            if ((i5 & 1024) != 0) {
                                i16 &= -15;
                            }
                            shapeM10907d = shape;
                            f5 = f4;
                            j6 = j5;
                            windowInsetsM10911h = windowInsets;
                            modalBottomSheetPropertiesM12065a = modalBottomSheetProperties;
                            i20 = i16;
                            i19 = i6;
                            sheetStateM12095l = sheetState2;
                            fM10909f = f3;
                            jM10905b = j3;
                            function4 = function2;
                        }
                        composerMo14944y.mo14903F();
                        composer2 = composerMo14944y;
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(944867294, i19, i20, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.android.kt:247)");
                        }
                        ModalBottomSheetKt.m12084a(function0, modifier2, sheetStateM12095l, fM10909f, shapeM10907d, jM10905b, jM11247c, f5, j6, function4, new Function2<Composer, Integer, WindowInsets>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final WindowInsets m12126b(Composer composer3, int i25) {
                                composer3.mo14936q(-2061903609);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-2061903609, i25, -1, "androidx.compose.material3.ModalBottomSheet.<anonymous> (ModalBottomSheet.android.kt:258)");
                                }
                                WindowInsets windowInsets3 = windowInsetsM10911h;
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                                composer3.mo14933n();
                                return windowInsets3;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m12126b((Composer) obj, ((Number) obj2).intValue());
                            }
                        }, modalBottomSheetPropertiesM12065a, function3, composer2, i19 & 2147483646, i20 & 1008, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        f6 = fM10909f;
                        windowInsets2 = windowInsetsM10911h;
                        modalBottomSheetProperties2 = modalBottomSheetPropertiesM12065a;
                        function5 = function4;
                        f7 = f5;
                        long j10 = j6;
                        sheetState3 = sheetStateM12095l;
                        j7 = jM10905b;
                        shape2 = shapeM10907d;
                        modifier4 = modifier2;
                        j8 = jM11247c;
                        j9 = j10;
                    }
                    scopeUpdateScopeMo14898A = composer2.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12127b(Composer composer3, int i25) {
                                ModalBottomSheet_androidKt.m12119a(function0, modifier4, sheetState3, f6, shape2, j7, j8, f7, j9, function5, windowInsets2, modalBottomSheetProperties2, function3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12127b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i6 |= DriveFile.MODE_READ_WRITE;
                if ((i4 & 6) == 0) {
                    i13 = i4 | (((i5 & 1024) == 0 || !composerMo14944y.mo14935p(windowInsets)) ? 2 : 4);
                } else {
                    i13 = i4;
                }
                i14 = i5 & C13781a.f101803n;
                if (i14 != 0) {
                    i13 |= 48;
                } else if ((i4 & 48) == 0) {
                    if (composerMo14944y.mo14935p(modalBottomSheetProperties)) {
                        i15 = 32;
                    } else {
                        i15 = 16;
                    }
                    i13 |= i15;
                }
                i16 = i13;
                if ((i5 & 4096) != 0) {
                    i16 |= 384;
                } else if ((i4 & 384) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i17 = 256;
                    } else {
                        i17 = 128;
                    }
                    i16 |= i17;
                }
                if ((306783379 & i6) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i23 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 4) != 0) {
                            sheetStateM12095l = ModalBottomSheetKt.m12095l(false, null, composerMo14944y, 0, 3);
                            i6 &= -897;
                        } else {
                            sheetStateM12095l = sheetState2;
                        }
                        if (i7 != 0) {
                            fM10909f = BottomSheetDefaults.f16226a.m10909f();
                        } else {
                            fM10909f = f3;
                        }
                        if ((i5 & 16) != 0) {
                            shapeM10907d = BottomSheetDefaults.f16226a.m10907d(composerMo14944y, 6);
                            i6 &= -57345;
                        } else {
                            shapeM10907d = shape;
                        }
                        if ((i5 & 32) != 0) {
                            i18 = i6 & (-458753);
                            jM10905b = BottomSheetDefaults.f16226a.m10905b(composerMo14944y, 6);
                        } else {
                            i18 = i6;
                            jM10905b = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM10905b, composerMo14944y, (i18 >> 15) & 14);
                            i18 &= -3670017;
                        }
                        if (i9 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if ((i5 & 256) != 0) {
                            jM10908e = BottomSheetDefaults.f16226a.m10908e(composerMo14944y, 6);
                            i19 = i18 & (-234881025);
                        } else {
                            jM10908e = j5;
                            i19 = i18;
                        }
                        if (i11 != 0) {
                            function2M11320a = ComposableSingletons$ModalBottomSheet_androidKt.f17049a.m11320a();
                        } else {
                            function2M11320a = function2;
                        }
                        if ((i5 & 1024) != 0) {
                            windowInsetsM10911h = BottomSheetDefaults.f16226a.m10911h(composerMo14944y, 6);
                            i16 &= -15;
                        } else {
                            windowInsetsM10911h = windowInsets;
                        }
                        if (i14 != 0) {
                            modalBottomSheetPropertiesM12065a = ModalBottomSheetDefaults.f18499a.m12065a();
                        } else {
                            modalBottomSheetPropertiesM12065a = modalBottomSheetProperties;
                        }
                        i20 = i16;
                        modifier2 = modifier3;
                        f5 = fM23553h;
                        function4 = function2M11320a;
                        j6 = jM10908e;
                    } else {
                        if (i23 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 4) != 0) {
                            sheetStateM12095l = ModalBottomSheetKt.m12095l(false, null, composerMo14944y, 0, 3);
                            i6 &= -897;
                        } else {
                            sheetStateM12095l = sheetState2;
                        }
                        if (i7 != 0) {
                            fM10909f = BottomSheetDefaults.f16226a.m10909f();
                        } else {
                            fM10909f = f3;
                        }
                        if ((i5 & 16) != 0) {
                            shapeM10907d = BottomSheetDefaults.f16226a.m10907d(composerMo14944y, 6);
                            i6 &= -57345;
                        } else {
                            shapeM10907d = shape;
                        }
                        if ((i5 & 32) != 0) {
                            i18 = i6 & (-458753);
                            jM10905b = BottomSheetDefaults.f16226a.m10905b(composerMo14944y, 6);
                        } else {
                            i18 = i6;
                            jM10905b = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM10905b, composerMo14944y, (i18 >> 15) & 14);
                            i18 &= -3670017;
                        }
                        if (i9 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if ((i5 & 256) != 0) {
                            jM10908e = BottomSheetDefaults.f16226a.m10908e(composerMo14944y, 6);
                            i19 = i18 & (-234881025);
                        } else {
                            jM10908e = j5;
                            i19 = i18;
                        }
                        if (i11 != 0) {
                            function2M11320a = ComposableSingletons$ModalBottomSheet_androidKt.f17049a.m11320a();
                        } else {
                            function2M11320a = function2;
                        }
                        if ((i5 & 1024) != 0) {
                            windowInsetsM10911h = BottomSheetDefaults.f16226a.m10911h(composerMo14944y, 6);
                            i16 &= -15;
                        } else {
                            windowInsetsM10911h = windowInsets;
                        }
                        if (i14 != 0) {
                            modalBottomSheetPropertiesM12065a = ModalBottomSheetDefaults.f18499a.m12065a();
                        } else {
                            modalBottomSheetPropertiesM12065a = modalBottomSheetProperties;
                        }
                        i20 = i16;
                        modifier2 = modifier3;
                        f5 = fM23553h;
                        function4 = function2M11320a;
                        j6 = jM10908e;
                    }
                    composerMo14944y.mo14903F();
                    composer2 = composerMo14944y;
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(944867294, i19, i20, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.android.kt:247)");
                    }
                    ModalBottomSheetKt.m12084a(function0, modifier2, sheetStateM12095l, fM10909f, shapeM10907d, jM10905b, jM11247c, f5, j6, function4, new Function2<Composer, Integer, WindowInsets>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final WindowInsets m12126b(Composer composer3, int i25) {
                            composer3.mo14936q(-2061903609);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-2061903609, i25, -1, "androidx.compose.material3.ModalBottomSheet.<anonymous> (ModalBottomSheet.android.kt:258)");
                            }
                            WindowInsets windowInsets3 = windowInsetsM10911h;
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            composer3.mo14933n();
                            return windowInsets3;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m12126b((Composer) obj, ((Number) obj2).intValue());
                        }
                    }, modalBottomSheetPropertiesM12065a, function3, composer2, i19 & 2147483646, i20 & 1008, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    f6 = fM10909f;
                    windowInsets2 = windowInsetsM10911h;
                    modalBottomSheetProperties2 = modalBottomSheetPropertiesM12065a;
                    function5 = function4;
                    f7 = f5;
                    long j11 = j6;
                    sheetState3 = sheetStateM12095l;
                    j7 = jM10905b;
                    shape2 = shapeM10907d;
                    modifier4 = modifier2;
                    j8 = jM11247c;
                    j9 = j11;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i23 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 4) != 0) {
                            sheetStateM12095l = ModalBottomSheetKt.m12095l(false, null, composerMo14944y, 0, 3);
                            i6 &= -897;
                        } else {
                            sheetStateM12095l = sheetState2;
                        }
                        if (i7 != 0) {
                            fM10909f = BottomSheetDefaults.f16226a.m10909f();
                        } else {
                            fM10909f = f3;
                        }
                        if ((i5 & 16) != 0) {
                            shapeM10907d = BottomSheetDefaults.f16226a.m10907d(composerMo14944y, 6);
                            i6 &= -57345;
                        } else {
                            shapeM10907d = shape;
                        }
                        if ((i5 & 32) != 0) {
                            i18 = i6 & (-458753);
                            jM10905b = BottomSheetDefaults.f16226a.m10905b(composerMo14944y, 6);
                        } else {
                            i18 = i6;
                            jM10905b = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM10905b, composerMo14944y, (i18 >> 15) & 14);
                            i18 &= -3670017;
                        }
                        if (i9 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if ((i5 & 256) != 0) {
                            jM10908e = BottomSheetDefaults.f16226a.m10908e(composerMo14944y, 6);
                            i19 = i18 & (-234881025);
                        } else {
                            jM10908e = j5;
                            i19 = i18;
                        }
                        if (i11 != 0) {
                            function2M11320a = ComposableSingletons$ModalBottomSheet_androidKt.f17049a.m11320a();
                        } else {
                            function2M11320a = function2;
                        }
                        if ((i5 & 1024) != 0) {
                            windowInsetsM10911h = BottomSheetDefaults.f16226a.m10911h(composerMo14944y, 6);
                            i16 &= -15;
                        } else {
                            windowInsetsM10911h = windowInsets;
                        }
                        if (i14 != 0) {
                            modalBottomSheetPropertiesM12065a = ModalBottomSheetDefaults.f18499a.m12065a();
                        } else {
                            modalBottomSheetPropertiesM12065a = modalBottomSheetProperties;
                        }
                        i20 = i16;
                        modifier2 = modifier3;
                        f5 = fM23553h;
                        function4 = function2M11320a;
                        j6 = jM10908e;
                    } else {
                        if (i23 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 4) != 0) {
                            sheetStateM12095l = ModalBottomSheetKt.m12095l(false, null, composerMo14944y, 0, 3);
                            i6 &= -897;
                        } else {
                            sheetStateM12095l = sheetState2;
                        }
                        if (i7 != 0) {
                            fM10909f = BottomSheetDefaults.f16226a.m10909f();
                        } else {
                            fM10909f = f3;
                        }
                        if ((i5 & 16) != 0) {
                            shapeM10907d = BottomSheetDefaults.f16226a.m10907d(composerMo14944y, 6);
                            i6 &= -57345;
                        } else {
                            shapeM10907d = shape;
                        }
                        if ((i5 & 32) != 0) {
                            i18 = i6 & (-458753);
                            jM10905b = BottomSheetDefaults.f16226a.m10905b(composerMo14944y, 6);
                        } else {
                            i18 = i6;
                            jM10905b = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM10905b, composerMo14944y, (i18 >> 15) & 14);
                            i18 &= -3670017;
                        }
                        if (i9 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if ((i5 & 256) != 0) {
                            jM10908e = BottomSheetDefaults.f16226a.m10908e(composerMo14944y, 6);
                            i19 = i18 & (-234881025);
                        } else {
                            jM10908e = j5;
                            i19 = i18;
                        }
                        if (i11 != 0) {
                            function2M11320a = ComposableSingletons$ModalBottomSheet_androidKt.f17049a.m11320a();
                        } else {
                            function2M11320a = function2;
                        }
                        if ((i5 & 1024) != 0) {
                            windowInsetsM10911h = BottomSheetDefaults.f16226a.m10911h(composerMo14944y, 6);
                            i16 &= -15;
                        } else {
                            windowInsetsM10911h = windowInsets;
                        }
                        if (i14 != 0) {
                            modalBottomSheetPropertiesM12065a = ModalBottomSheetDefaults.f18499a.m12065a();
                        } else {
                            modalBottomSheetPropertiesM12065a = modalBottomSheetProperties;
                        }
                        i20 = i16;
                        modifier2 = modifier3;
                        f5 = fM23553h;
                        function4 = function2M11320a;
                        j6 = jM10908e;
                    }
                    composerMo14944y.mo14903F();
                    composer2 = composerMo14944y;
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(944867294, i19, i20, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.android.kt:247)");
                    }
                    ModalBottomSheetKt.m12084a(function0, modifier2, sheetStateM12095l, fM10909f, shapeM10907d, jM10905b, jM11247c, f5, j6, function4, new Function2<Composer, Integer, WindowInsets>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final WindowInsets m12126b(Composer composer3, int i25) {
                            composer3.mo14936q(-2061903609);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-2061903609, i25, -1, "androidx.compose.material3.ModalBottomSheet.<anonymous> (ModalBottomSheet.android.kt:258)");
                            }
                            WindowInsets windowInsets3 = windowInsetsM10911h;
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            composer3.mo14933n();
                            return windowInsets3;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m12126b((Composer) obj, ((Number) obj2).intValue());
                        }
                    }, modalBottomSheetPropertiesM12065a, function3, composer2, i19 & 2147483646, i20 & 1008, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    f6 = fM10909f;
                    windowInsets2 = windowInsetsM10911h;
                    modalBottomSheetProperties2 = modalBottomSheetPropertiesM12065a;
                    function5 = function4;
                    f7 = f5;
                    long j12 = j6;
                    sheetState3 = sheetStateM12095l;
                    j7 = jM10905b;
                    shape2 = shapeM10907d;
                    modifier4 = modifier2;
                    j8 = jM11247c;
                    j9 = j12;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12127b(Composer composer3, int i25) {
                            ModalBottomSheet_androidKt.m12119a(function0, modifier4, sheetState3, f6, shape2, j7, j8, f7, j9, function5, windowInsets2, modalBottomSheetProperties2, function3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12127b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 3072;
            if ((i3 & 24576) != 0) {
                i6 |= ((i5 & 16) == 0 || !composerMo14944y.mo14935p(shape)) ? Segment.SIZE : Http2.INITIAL_MAX_FRAME_SIZE;
            }
            if ((i3 & 196608) != 0) {
                if ((i5 & 32) == 0) {
                    i22 = 65536;
                } else {
                    i22 = 65536;
                }
                i6 |= i22;
            }
            if ((i3 & 1572864) == 0) {
                jM11247c = j4;
                if ((i5 & 64) == 0) {
                    i21 = 524288;
                } else {
                    i21 = 524288;
                }
                i6 |= i21;
            } else {
                jM11247c = j4;
            }
            i9 = i5 & 128;
            if (i9 != 0) {
                i6 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14939t(f4)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i6 |= i10;
            }
            if ((i3 & 100663296) != 0) {
                i6 |= ((i5 & 256) == 0 || !composerMo14944y.mo14941v(j5)) ? 33554432 : 67108864;
            }
            i11 = i5 & 512;
            if (i11 != 0) {
                if ((805306368 & i3) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i12 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i12 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i12;
                }
                if ((i4 & 6) == 0) {
                    i13 = i4 | (((i5 & 1024) == 0 || !composerMo14944y.mo14935p(windowInsets)) ? 2 : 4);
                } else {
                    i13 = i4;
                }
                i14 = i5 & C13781a.f101803n;
                if (i14 != 0) {
                    i13 |= 48;
                } else if ((i4 & 48) == 0) {
                    if (composerMo14944y.mo14935p(modalBottomSheetProperties)) {
                        i15 = 32;
                    } else {
                        i15 = 16;
                    }
                    i13 |= i15;
                }
                i16 = i13;
                if ((i5 & 4096) != 0) {
                    i16 |= 384;
                } else if ((i4 & 384) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i17 = 256;
                    } else {
                        i17 = 128;
                    }
                    i16 |= i17;
                }
                if ((306783379 & i6) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i23 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 4) != 0) {
                            sheetStateM12095l = ModalBottomSheetKt.m12095l(false, null, composerMo14944y, 0, 3);
                            i6 &= -897;
                        } else {
                            sheetStateM12095l = sheetState2;
                        }
                        if (i7 != 0) {
                            fM10909f = BottomSheetDefaults.f16226a.m10909f();
                        } else {
                            fM10909f = f3;
                        }
                        if ((i5 & 16) != 0) {
                            shapeM10907d = BottomSheetDefaults.f16226a.m10907d(composerMo14944y, 6);
                            i6 &= -57345;
                        } else {
                            shapeM10907d = shape;
                        }
                        if ((i5 & 32) != 0) {
                            i18 = i6 & (-458753);
                            jM10905b = BottomSheetDefaults.f16226a.m10905b(composerMo14944y, 6);
                        } else {
                            i18 = i6;
                            jM10905b = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM10905b, composerMo14944y, (i18 >> 15) & 14);
                            i18 &= -3670017;
                        }
                        if (i9 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if ((i5 & 256) != 0) {
                            jM10908e = BottomSheetDefaults.f16226a.m10908e(composerMo14944y, 6);
                            i19 = i18 & (-234881025);
                        } else {
                            jM10908e = j5;
                            i19 = i18;
                        }
                        if (i11 != 0) {
                            function2M11320a = ComposableSingletons$ModalBottomSheet_androidKt.f17049a.m11320a();
                        } else {
                            function2M11320a = function2;
                        }
                        if ((i5 & 1024) != 0) {
                            windowInsetsM10911h = BottomSheetDefaults.f16226a.m10911h(composerMo14944y, 6);
                            i16 &= -15;
                        } else {
                            windowInsetsM10911h = windowInsets;
                        }
                        if (i14 != 0) {
                            modalBottomSheetPropertiesM12065a = ModalBottomSheetDefaults.f18499a.m12065a();
                        } else {
                            modalBottomSheetPropertiesM12065a = modalBottomSheetProperties;
                        }
                        i20 = i16;
                        modifier2 = modifier3;
                        f5 = fM23553h;
                        function4 = function2M11320a;
                        j6 = jM10908e;
                    } else {
                        if (i23 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 4) != 0) {
                            sheetStateM12095l = ModalBottomSheetKt.m12095l(false, null, composerMo14944y, 0, 3);
                            i6 &= -897;
                        } else {
                            sheetStateM12095l = sheetState2;
                        }
                        if (i7 != 0) {
                            fM10909f = BottomSheetDefaults.f16226a.m10909f();
                        } else {
                            fM10909f = f3;
                        }
                        if ((i5 & 16) != 0) {
                            shapeM10907d = BottomSheetDefaults.f16226a.m10907d(composerMo14944y, 6);
                            i6 &= -57345;
                        } else {
                            shapeM10907d = shape;
                        }
                        if ((i5 & 32) != 0) {
                            i18 = i6 & (-458753);
                            jM10905b = BottomSheetDefaults.f16226a.m10905b(composerMo14944y, 6);
                        } else {
                            i18 = i6;
                            jM10905b = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM10905b, composerMo14944y, (i18 >> 15) & 14);
                            i18 &= -3670017;
                        }
                        if (i9 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if ((i5 & 256) != 0) {
                            jM10908e = BottomSheetDefaults.f16226a.m10908e(composerMo14944y, 6);
                            i19 = i18 & (-234881025);
                        } else {
                            jM10908e = j5;
                            i19 = i18;
                        }
                        if (i11 != 0) {
                            function2M11320a = ComposableSingletons$ModalBottomSheet_androidKt.f17049a.m11320a();
                        } else {
                            function2M11320a = function2;
                        }
                        if ((i5 & 1024) != 0) {
                            windowInsetsM10911h = BottomSheetDefaults.f16226a.m10911h(composerMo14944y, 6);
                            i16 &= -15;
                        } else {
                            windowInsetsM10911h = windowInsets;
                        }
                        if (i14 != 0) {
                            modalBottomSheetPropertiesM12065a = ModalBottomSheetDefaults.f18499a.m12065a();
                        } else {
                            modalBottomSheetPropertiesM12065a = modalBottomSheetProperties;
                        }
                        i20 = i16;
                        modifier2 = modifier3;
                        f5 = fM23553h;
                        function4 = function2M11320a;
                        j6 = jM10908e;
                    }
                    composerMo14944y.mo14903F();
                    composer2 = composerMo14944y;
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(944867294, i19, i20, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.android.kt:247)");
                    }
                    ModalBottomSheetKt.m12084a(function0, modifier2, sheetStateM12095l, fM10909f, shapeM10907d, jM10905b, jM11247c, f5, j6, function4, new Function2<Composer, Integer, WindowInsets>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final WindowInsets m12126b(Composer composer3, int i25) {
                            composer3.mo14936q(-2061903609);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-2061903609, i25, -1, "androidx.compose.material3.ModalBottomSheet.<anonymous> (ModalBottomSheet.android.kt:258)");
                            }
                            WindowInsets windowInsets3 = windowInsetsM10911h;
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            composer3.mo14933n();
                            return windowInsets3;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m12126b((Composer) obj, ((Number) obj2).intValue());
                        }
                    }, modalBottomSheetPropertiesM12065a, function3, composer2, i19 & 2147483646, i20 & 1008, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    f6 = fM10909f;
                    windowInsets2 = windowInsetsM10911h;
                    modalBottomSheetProperties2 = modalBottomSheetPropertiesM12065a;
                    function5 = function4;
                    f7 = f5;
                    long j13 = j6;
                    sheetState3 = sheetStateM12095l;
                    j7 = jM10905b;
                    shape2 = shapeM10907d;
                    modifier4 = modifier2;
                    j8 = jM11247c;
                    j9 = j13;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i23 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 4) != 0) {
                            sheetStateM12095l = ModalBottomSheetKt.m12095l(false, null, composerMo14944y, 0, 3);
                            i6 &= -897;
                        } else {
                            sheetStateM12095l = sheetState2;
                        }
                        if (i7 != 0) {
                            fM10909f = BottomSheetDefaults.f16226a.m10909f();
                        } else {
                            fM10909f = f3;
                        }
                        if ((i5 & 16) != 0) {
                            shapeM10907d = BottomSheetDefaults.f16226a.m10907d(composerMo14944y, 6);
                            i6 &= -57345;
                        } else {
                            shapeM10907d = shape;
                        }
                        if ((i5 & 32) != 0) {
                            i18 = i6 & (-458753);
                            jM10905b = BottomSheetDefaults.f16226a.m10905b(composerMo14944y, 6);
                        } else {
                            i18 = i6;
                            jM10905b = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM10905b, composerMo14944y, (i18 >> 15) & 14);
                            i18 &= -3670017;
                        }
                        if (i9 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if ((i5 & 256) != 0) {
                            jM10908e = BottomSheetDefaults.f16226a.m10908e(composerMo14944y, 6);
                            i19 = i18 & (-234881025);
                        } else {
                            jM10908e = j5;
                            i19 = i18;
                        }
                        if (i11 != 0) {
                            function2M11320a = ComposableSingletons$ModalBottomSheet_androidKt.f17049a.m11320a();
                        } else {
                            function2M11320a = function2;
                        }
                        if ((i5 & 1024) != 0) {
                            windowInsetsM10911h = BottomSheetDefaults.f16226a.m10911h(composerMo14944y, 6);
                            i16 &= -15;
                        } else {
                            windowInsetsM10911h = windowInsets;
                        }
                        if (i14 != 0) {
                            modalBottomSheetPropertiesM12065a = ModalBottomSheetDefaults.f18499a.m12065a();
                        } else {
                            modalBottomSheetPropertiesM12065a = modalBottomSheetProperties;
                        }
                        i20 = i16;
                        modifier2 = modifier3;
                        f5 = fM23553h;
                        function4 = function2M11320a;
                        j6 = jM10908e;
                    } else {
                        if (i23 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 4) != 0) {
                            sheetStateM12095l = ModalBottomSheetKt.m12095l(false, null, composerMo14944y, 0, 3);
                            i6 &= -897;
                        } else {
                            sheetStateM12095l = sheetState2;
                        }
                        if (i7 != 0) {
                            fM10909f = BottomSheetDefaults.f16226a.m10909f();
                        } else {
                            fM10909f = f3;
                        }
                        if ((i5 & 16) != 0) {
                            shapeM10907d = BottomSheetDefaults.f16226a.m10907d(composerMo14944y, 6);
                            i6 &= -57345;
                        } else {
                            shapeM10907d = shape;
                        }
                        if ((i5 & 32) != 0) {
                            i18 = i6 & (-458753);
                            jM10905b = BottomSheetDefaults.f16226a.m10905b(composerMo14944y, 6);
                        } else {
                            i18 = i6;
                            jM10905b = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM10905b, composerMo14944y, (i18 >> 15) & 14);
                            i18 &= -3670017;
                        }
                        if (i9 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if ((i5 & 256) != 0) {
                            jM10908e = BottomSheetDefaults.f16226a.m10908e(composerMo14944y, 6);
                            i19 = i18 & (-234881025);
                        } else {
                            jM10908e = j5;
                            i19 = i18;
                        }
                        if (i11 != 0) {
                            function2M11320a = ComposableSingletons$ModalBottomSheet_androidKt.f17049a.m11320a();
                        } else {
                            function2M11320a = function2;
                        }
                        if ((i5 & 1024) != 0) {
                            windowInsetsM10911h = BottomSheetDefaults.f16226a.m10911h(composerMo14944y, 6);
                            i16 &= -15;
                        } else {
                            windowInsetsM10911h = windowInsets;
                        }
                        if (i14 != 0) {
                            modalBottomSheetPropertiesM12065a = ModalBottomSheetDefaults.f18499a.m12065a();
                        } else {
                            modalBottomSheetPropertiesM12065a = modalBottomSheetProperties;
                        }
                        i20 = i16;
                        modifier2 = modifier3;
                        f5 = fM23553h;
                        function4 = function2M11320a;
                        j6 = jM10908e;
                    }
                    composerMo14944y.mo14903F();
                    composer2 = composerMo14944y;
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(944867294, i19, i20, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.android.kt:247)");
                    }
                    ModalBottomSheetKt.m12084a(function0, modifier2, sheetStateM12095l, fM10909f, shapeM10907d, jM10905b, jM11247c, f5, j6, function4, new Function2<Composer, Integer, WindowInsets>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final WindowInsets m12126b(Composer composer3, int i25) {
                            composer3.mo14936q(-2061903609);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-2061903609, i25, -1, "androidx.compose.material3.ModalBottomSheet.<anonymous> (ModalBottomSheet.android.kt:258)");
                            }
                            WindowInsets windowInsets3 = windowInsetsM10911h;
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            composer3.mo14933n();
                            return windowInsets3;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m12126b((Composer) obj, ((Number) obj2).intValue());
                        }
                    }, modalBottomSheetPropertiesM12065a, function3, composer2, i19 & 2147483646, i20 & 1008, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    f6 = fM10909f;
                    windowInsets2 = windowInsetsM10911h;
                    modalBottomSheetProperties2 = modalBottomSheetPropertiesM12065a;
                    function5 = function4;
                    f7 = f5;
                    long j14 = j6;
                    sheetState3 = sheetStateM12095l;
                    j7 = jM10905b;
                    shape2 = shapeM10907d;
                    modifier4 = modifier2;
                    j8 = jM11247c;
                    j9 = j14;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12127b(Composer composer3, int i25) {
                            ModalBottomSheet_androidKt.m12119a(function0, modifier4, sheetState3, f6, shape2, j7, j8, f7, j9, function5, windowInsets2, modalBottomSheetProperties2, function3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12127b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= DriveFile.MODE_READ_WRITE;
            if ((i4 & 6) == 0) {
                i13 = i4 | (((i5 & 1024) == 0 || !composerMo14944y.mo14935p(windowInsets)) ? 2 : 4);
            } else {
                i13 = i4;
            }
            i14 = i5 & C13781a.f101803n;
            if (i14 != 0) {
                i13 |= 48;
            } else if ((i4 & 48) == 0) {
                if (composerMo14944y.mo14935p(modalBottomSheetProperties)) {
                    i15 = 32;
                } else {
                    i15 = 16;
                }
                i13 |= i15;
            }
            i16 = i13;
            if ((i5 & 4096) != 0) {
                i16 |= 384;
            } else if ((i4 & 384) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i17 = 256;
                } else {
                    i17 = 128;
                }
                i16 |= i17;
            }
            if ((306783379 & i6) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i23 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 4) != 0) {
                        sheetStateM12095l = ModalBottomSheetKt.m12095l(false, null, composerMo14944y, 0, 3);
                        i6 &= -897;
                    } else {
                        sheetStateM12095l = sheetState2;
                    }
                    if (i7 != 0) {
                        fM10909f = BottomSheetDefaults.f16226a.m10909f();
                    } else {
                        fM10909f = f3;
                    }
                    if ((i5 & 16) != 0) {
                        shapeM10907d = BottomSheetDefaults.f16226a.m10907d(composerMo14944y, 6);
                        i6 &= -57345;
                    } else {
                        shapeM10907d = shape;
                    }
                    if ((i5 & 32) != 0) {
                        i18 = i6 & (-458753);
                        jM10905b = BottomSheetDefaults.f16226a.m10905b(composerMo14944y, 6);
                    } else {
                        i18 = i6;
                        jM10905b = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(jM10905b, composerMo14944y, (i18 >> 15) & 14);
                        i18 &= -3670017;
                    }
                    if (i9 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if ((i5 & 256) != 0) {
                        jM10908e = BottomSheetDefaults.f16226a.m10908e(composerMo14944y, 6);
                        i19 = i18 & (-234881025);
                    } else {
                        jM10908e = j5;
                        i19 = i18;
                    }
                    if (i11 != 0) {
                        function2M11320a = ComposableSingletons$ModalBottomSheet_androidKt.f17049a.m11320a();
                    } else {
                        function2M11320a = function2;
                    }
                    if ((i5 & 1024) != 0) {
                        windowInsetsM10911h = BottomSheetDefaults.f16226a.m10911h(composerMo14944y, 6);
                        i16 &= -15;
                    } else {
                        windowInsetsM10911h = windowInsets;
                    }
                    if (i14 != 0) {
                        modalBottomSheetPropertiesM12065a = ModalBottomSheetDefaults.f18499a.m12065a();
                    } else {
                        modalBottomSheetPropertiesM12065a = modalBottomSheetProperties;
                    }
                    i20 = i16;
                    modifier2 = modifier3;
                    f5 = fM23553h;
                    function4 = function2M11320a;
                    j6 = jM10908e;
                } else {
                    if (i23 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 4) != 0) {
                        sheetStateM12095l = ModalBottomSheetKt.m12095l(false, null, composerMo14944y, 0, 3);
                        i6 &= -897;
                    } else {
                        sheetStateM12095l = sheetState2;
                    }
                    if (i7 != 0) {
                        fM10909f = BottomSheetDefaults.f16226a.m10909f();
                    } else {
                        fM10909f = f3;
                    }
                    if ((i5 & 16) != 0) {
                        shapeM10907d = BottomSheetDefaults.f16226a.m10907d(composerMo14944y, 6);
                        i6 &= -57345;
                    } else {
                        shapeM10907d = shape;
                    }
                    if ((i5 & 32) != 0) {
                        i18 = i6 & (-458753);
                        jM10905b = BottomSheetDefaults.f16226a.m10905b(composerMo14944y, 6);
                    } else {
                        i18 = i6;
                        jM10905b = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(jM10905b, composerMo14944y, (i18 >> 15) & 14);
                        i18 &= -3670017;
                    }
                    if (i9 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if ((i5 & 256) != 0) {
                        jM10908e = BottomSheetDefaults.f16226a.m10908e(composerMo14944y, 6);
                        i19 = i18 & (-234881025);
                    } else {
                        jM10908e = j5;
                        i19 = i18;
                    }
                    if (i11 != 0) {
                        function2M11320a = ComposableSingletons$ModalBottomSheet_androidKt.f17049a.m11320a();
                    } else {
                        function2M11320a = function2;
                    }
                    if ((i5 & 1024) != 0) {
                        windowInsetsM10911h = BottomSheetDefaults.f16226a.m10911h(composerMo14944y, 6);
                        i16 &= -15;
                    } else {
                        windowInsetsM10911h = windowInsets;
                    }
                    if (i14 != 0) {
                        modalBottomSheetPropertiesM12065a = ModalBottomSheetDefaults.f18499a.m12065a();
                    } else {
                        modalBottomSheetPropertiesM12065a = modalBottomSheetProperties;
                    }
                    i20 = i16;
                    modifier2 = modifier3;
                    f5 = fM23553h;
                    function4 = function2M11320a;
                    j6 = jM10908e;
                }
                composerMo14944y.mo14903F();
                composer2 = composerMo14944y;
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(944867294, i19, i20, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.android.kt:247)");
                }
                ModalBottomSheetKt.m12084a(function0, modifier2, sheetStateM12095l, fM10909f, shapeM10907d, jM10905b, jM11247c, f5, j6, function4, new Function2<Composer, Integer, WindowInsets>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$1
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final WindowInsets m12126b(Composer composer3, int i25) {
                        composer3.mo14936q(-2061903609);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2061903609, i25, -1, "androidx.compose.material3.ModalBottomSheet.<anonymous> (ModalBottomSheet.android.kt:258)");
                        }
                        WindowInsets windowInsets3 = windowInsetsM10911h;
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        composer3.mo14933n();
                        return windowInsets3;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m12126b((Composer) obj, ((Number) obj2).intValue());
                    }
                }, modalBottomSheetPropertiesM12065a, function3, composer2, i19 & 2147483646, i20 & 1008, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                f6 = fM10909f;
                windowInsets2 = windowInsetsM10911h;
                modalBottomSheetProperties2 = modalBottomSheetPropertiesM12065a;
                function5 = function4;
                f7 = f5;
                long j15 = j6;
                sheetState3 = sheetStateM12095l;
                j7 = jM10905b;
                shape2 = shapeM10907d;
                modifier4 = modifier2;
                j8 = jM11247c;
                j9 = j15;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i23 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 4) != 0) {
                        sheetStateM12095l = ModalBottomSheetKt.m12095l(false, null, composerMo14944y, 0, 3);
                        i6 &= -897;
                    } else {
                        sheetStateM12095l = sheetState2;
                    }
                    if (i7 != 0) {
                        fM10909f = BottomSheetDefaults.f16226a.m10909f();
                    } else {
                        fM10909f = f3;
                    }
                    if ((i5 & 16) != 0) {
                        shapeM10907d = BottomSheetDefaults.f16226a.m10907d(composerMo14944y, 6);
                        i6 &= -57345;
                    } else {
                        shapeM10907d = shape;
                    }
                    if ((i5 & 32) != 0) {
                        i18 = i6 & (-458753);
                        jM10905b = BottomSheetDefaults.f16226a.m10905b(composerMo14944y, 6);
                    } else {
                        i18 = i6;
                        jM10905b = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(jM10905b, composerMo14944y, (i18 >> 15) & 14);
                        i18 &= -3670017;
                    }
                    if (i9 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if ((i5 & 256) != 0) {
                        jM10908e = BottomSheetDefaults.f16226a.m10908e(composerMo14944y, 6);
                        i19 = i18 & (-234881025);
                    } else {
                        jM10908e = j5;
                        i19 = i18;
                    }
                    if (i11 != 0) {
                        function2M11320a = ComposableSingletons$ModalBottomSheet_androidKt.f17049a.m11320a();
                    } else {
                        function2M11320a = function2;
                    }
                    if ((i5 & 1024) != 0) {
                        windowInsetsM10911h = BottomSheetDefaults.f16226a.m10911h(composerMo14944y, 6);
                        i16 &= -15;
                    } else {
                        windowInsetsM10911h = windowInsets;
                    }
                    if (i14 != 0) {
                        modalBottomSheetPropertiesM12065a = ModalBottomSheetDefaults.f18499a.m12065a();
                    } else {
                        modalBottomSheetPropertiesM12065a = modalBottomSheetProperties;
                    }
                    i20 = i16;
                    modifier2 = modifier3;
                    f5 = fM23553h;
                    function4 = function2M11320a;
                    j6 = jM10908e;
                } else {
                    if (i23 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 4) != 0) {
                        sheetStateM12095l = ModalBottomSheetKt.m12095l(false, null, composerMo14944y, 0, 3);
                        i6 &= -897;
                    } else {
                        sheetStateM12095l = sheetState2;
                    }
                    if (i7 != 0) {
                        fM10909f = BottomSheetDefaults.f16226a.m10909f();
                    } else {
                        fM10909f = f3;
                    }
                    if ((i5 & 16) != 0) {
                        shapeM10907d = BottomSheetDefaults.f16226a.m10907d(composerMo14944y, 6);
                        i6 &= -57345;
                    } else {
                        shapeM10907d = shape;
                    }
                    if ((i5 & 32) != 0) {
                        i18 = i6 & (-458753);
                        jM10905b = BottomSheetDefaults.f16226a.m10905b(composerMo14944y, 6);
                    } else {
                        i18 = i6;
                        jM10905b = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(jM10905b, composerMo14944y, (i18 >> 15) & 14);
                        i18 &= -3670017;
                    }
                    if (i9 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if ((i5 & 256) != 0) {
                        jM10908e = BottomSheetDefaults.f16226a.m10908e(composerMo14944y, 6);
                        i19 = i18 & (-234881025);
                    } else {
                        jM10908e = j5;
                        i19 = i18;
                    }
                    if (i11 != 0) {
                        function2M11320a = ComposableSingletons$ModalBottomSheet_androidKt.f17049a.m11320a();
                    } else {
                        function2M11320a = function2;
                    }
                    if ((i5 & 1024) != 0) {
                        windowInsetsM10911h = BottomSheetDefaults.f16226a.m10911h(composerMo14944y, 6);
                        i16 &= -15;
                    } else {
                        windowInsetsM10911h = windowInsets;
                    }
                    if (i14 != 0) {
                        modalBottomSheetPropertiesM12065a = ModalBottomSheetDefaults.f18499a.m12065a();
                    } else {
                        modalBottomSheetPropertiesM12065a = modalBottomSheetProperties;
                    }
                    i20 = i16;
                    modifier2 = modifier3;
                    f5 = fM23553h;
                    function4 = function2M11320a;
                    j6 = jM10908e;
                }
                composerMo14944y.mo14903F();
                composer2 = composerMo14944y;
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(944867294, i19, i20, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.android.kt:247)");
                }
                ModalBottomSheetKt.m12084a(function0, modifier2, sheetStateM12095l, fM10909f, shapeM10907d, jM10905b, jM11247c, f5, j6, function4, new Function2<Composer, Integer, WindowInsets>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$1
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final WindowInsets m12126b(Composer composer3, int i25) {
                        composer3.mo14936q(-2061903609);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2061903609, i25, -1, "androidx.compose.material3.ModalBottomSheet.<anonymous> (ModalBottomSheet.android.kt:258)");
                        }
                        WindowInsets windowInsets3 = windowInsetsM10911h;
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        composer3.mo14933n();
                        return windowInsets3;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m12126b((Composer) obj, ((Number) obj2).intValue());
                    }
                }, modalBottomSheetPropertiesM12065a, function3, composer2, i19 & 2147483646, i20 & 1008, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                f6 = fM10909f;
                windowInsets2 = windowInsetsM10911h;
                modalBottomSheetProperties2 = modalBottomSheetPropertiesM12065a;
                function5 = function4;
                f7 = f5;
                long j16 = j6;
                sheetState3 = sheetStateM12095l;
                j7 = jM10905b;
                shape2 = shapeM10907d;
                modifier4 = modifier2;
                j8 = jM11247c;
                j9 = j16;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12127b(Composer composer3, int i25) {
                        ModalBottomSheet_androidKt.m12119a(function0, modifier4, sheetState3, f6, shape2, j7, j8, f7, j9, function5, windowInsets2, modalBottomSheetProperties2, function3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12127b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 48;
        modifier2 = modifier;
        if ((i3 & 384) == 0) {
            if ((i5 & 4) == 0) {
                sheetState2 = sheetState;
                if (composerMo14944y.mo14935p(sheetState2)) {
                }
                i6 |= i24;
            } else {
                sheetState2 = sheetState;
            }
            i6 |= i24;
        } else {
            sheetState2 = sheetState;
        }
        i7 = i5 & 8;
        if (i7 != 0) {
            if ((i3 & 3072) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i8 = C13781a.f101803n;
                } else {
                    i8 = 1024;
                }
                i6 |= i8;
            }
            if ((i3 & 24576) != 0) {
                i6 |= ((i5 & 16) == 0 || !composerMo14944y.mo14935p(shape)) ? Segment.SIZE : Http2.INITIAL_MAX_FRAME_SIZE;
            }
            if ((i3 & 196608) != 0) {
                if ((i5 & 32) == 0) {
                    i22 = 65536;
                } else {
                    i22 = 65536;
                }
                i6 |= i22;
            }
            if ((i3 & 1572864) == 0) {
                jM11247c = j4;
                if ((i5 & 64) == 0) {
                    i21 = 524288;
                } else {
                    i21 = 524288;
                }
                i6 |= i21;
            } else {
                jM11247c = j4;
            }
            i9 = i5 & 128;
            if (i9 != 0) {
                i6 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14939t(f4)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i6 |= i10;
            }
            if ((i3 & 100663296) != 0) {
                i6 |= ((i5 & 256) == 0 || !composerMo14944y.mo14941v(j5)) ? 33554432 : 67108864;
            }
            i11 = i5 & 512;
            if (i11 != 0) {
                if ((805306368 & i3) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i12 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i12 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i12;
                }
                if ((i4 & 6) == 0) {
                    i13 = i4 | (((i5 & 1024) == 0 || !composerMo14944y.mo14935p(windowInsets)) ? 2 : 4);
                } else {
                    i13 = i4;
                }
                i14 = i5 & C13781a.f101803n;
                if (i14 != 0) {
                    i13 |= 48;
                } else if ((i4 & 48) == 0) {
                    if (composerMo14944y.mo14935p(modalBottomSheetProperties)) {
                        i15 = 32;
                    } else {
                        i15 = 16;
                    }
                    i13 |= i15;
                }
                i16 = i13;
                if ((i5 & 4096) != 0) {
                    i16 |= 384;
                } else if ((i4 & 384) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i17 = 256;
                    } else {
                        i17 = 128;
                    }
                    i16 |= i17;
                }
                if ((306783379 & i6) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i23 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 4) != 0) {
                            sheetStateM12095l = ModalBottomSheetKt.m12095l(false, null, composerMo14944y, 0, 3);
                            i6 &= -897;
                        } else {
                            sheetStateM12095l = sheetState2;
                        }
                        if (i7 != 0) {
                            fM10909f = BottomSheetDefaults.f16226a.m10909f();
                        } else {
                            fM10909f = f3;
                        }
                        if ((i5 & 16) != 0) {
                            shapeM10907d = BottomSheetDefaults.f16226a.m10907d(composerMo14944y, 6);
                            i6 &= -57345;
                        } else {
                            shapeM10907d = shape;
                        }
                        if ((i5 & 32) != 0) {
                            i18 = i6 & (-458753);
                            jM10905b = BottomSheetDefaults.f16226a.m10905b(composerMo14944y, 6);
                        } else {
                            i18 = i6;
                            jM10905b = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM10905b, composerMo14944y, (i18 >> 15) & 14);
                            i18 &= -3670017;
                        }
                        if (i9 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if ((i5 & 256) != 0) {
                            jM10908e = BottomSheetDefaults.f16226a.m10908e(composerMo14944y, 6);
                            i19 = i18 & (-234881025);
                        } else {
                            jM10908e = j5;
                            i19 = i18;
                        }
                        if (i11 != 0) {
                            function2M11320a = ComposableSingletons$ModalBottomSheet_androidKt.f17049a.m11320a();
                        } else {
                            function2M11320a = function2;
                        }
                        if ((i5 & 1024) != 0) {
                            windowInsetsM10911h = BottomSheetDefaults.f16226a.m10911h(composerMo14944y, 6);
                            i16 &= -15;
                        } else {
                            windowInsetsM10911h = windowInsets;
                        }
                        if (i14 != 0) {
                            modalBottomSheetPropertiesM12065a = ModalBottomSheetDefaults.f18499a.m12065a();
                        } else {
                            modalBottomSheetPropertiesM12065a = modalBottomSheetProperties;
                        }
                        i20 = i16;
                        modifier2 = modifier3;
                        f5 = fM23553h;
                        function4 = function2M11320a;
                        j6 = jM10908e;
                    } else {
                        if (i23 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 4) != 0) {
                            sheetStateM12095l = ModalBottomSheetKt.m12095l(false, null, composerMo14944y, 0, 3);
                            i6 &= -897;
                        } else {
                            sheetStateM12095l = sheetState2;
                        }
                        if (i7 != 0) {
                            fM10909f = BottomSheetDefaults.f16226a.m10909f();
                        } else {
                            fM10909f = f3;
                        }
                        if ((i5 & 16) != 0) {
                            shapeM10907d = BottomSheetDefaults.f16226a.m10907d(composerMo14944y, 6);
                            i6 &= -57345;
                        } else {
                            shapeM10907d = shape;
                        }
                        if ((i5 & 32) != 0) {
                            i18 = i6 & (-458753);
                            jM10905b = BottomSheetDefaults.f16226a.m10905b(composerMo14944y, 6);
                        } else {
                            i18 = i6;
                            jM10905b = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM10905b, composerMo14944y, (i18 >> 15) & 14);
                            i18 &= -3670017;
                        }
                        if (i9 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if ((i5 & 256) != 0) {
                            jM10908e = BottomSheetDefaults.f16226a.m10908e(composerMo14944y, 6);
                            i19 = i18 & (-234881025);
                        } else {
                            jM10908e = j5;
                            i19 = i18;
                        }
                        if (i11 != 0) {
                            function2M11320a = ComposableSingletons$ModalBottomSheet_androidKt.f17049a.m11320a();
                        } else {
                            function2M11320a = function2;
                        }
                        if ((i5 & 1024) != 0) {
                            windowInsetsM10911h = BottomSheetDefaults.f16226a.m10911h(composerMo14944y, 6);
                            i16 &= -15;
                        } else {
                            windowInsetsM10911h = windowInsets;
                        }
                        if (i14 != 0) {
                            modalBottomSheetPropertiesM12065a = ModalBottomSheetDefaults.f18499a.m12065a();
                        } else {
                            modalBottomSheetPropertiesM12065a = modalBottomSheetProperties;
                        }
                        i20 = i16;
                        modifier2 = modifier3;
                        f5 = fM23553h;
                        function4 = function2M11320a;
                        j6 = jM10908e;
                    }
                    composerMo14944y.mo14903F();
                    composer2 = composerMo14944y;
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(944867294, i19, i20, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.android.kt:247)");
                    }
                    ModalBottomSheetKt.m12084a(function0, modifier2, sheetStateM12095l, fM10909f, shapeM10907d, jM10905b, jM11247c, f5, j6, function4, new Function2<Composer, Integer, WindowInsets>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final WindowInsets m12126b(Composer composer3, int i25) {
                            composer3.mo14936q(-2061903609);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-2061903609, i25, -1, "androidx.compose.material3.ModalBottomSheet.<anonymous> (ModalBottomSheet.android.kt:258)");
                            }
                            WindowInsets windowInsets3 = windowInsetsM10911h;
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            composer3.mo14933n();
                            return windowInsets3;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m12126b((Composer) obj, ((Number) obj2).intValue());
                        }
                    }, modalBottomSheetPropertiesM12065a, function3, composer2, i19 & 2147483646, i20 & 1008, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    f6 = fM10909f;
                    windowInsets2 = windowInsetsM10911h;
                    modalBottomSheetProperties2 = modalBottomSheetPropertiesM12065a;
                    function5 = function4;
                    f7 = f5;
                    long j17 = j6;
                    sheetState3 = sheetStateM12095l;
                    j7 = jM10905b;
                    shape2 = shapeM10907d;
                    modifier4 = modifier2;
                    j8 = jM11247c;
                    j9 = j17;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i23 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 4) != 0) {
                            sheetStateM12095l = ModalBottomSheetKt.m12095l(false, null, composerMo14944y, 0, 3);
                            i6 &= -897;
                        } else {
                            sheetStateM12095l = sheetState2;
                        }
                        if (i7 != 0) {
                            fM10909f = BottomSheetDefaults.f16226a.m10909f();
                        } else {
                            fM10909f = f3;
                        }
                        if ((i5 & 16) != 0) {
                            shapeM10907d = BottomSheetDefaults.f16226a.m10907d(composerMo14944y, 6);
                            i6 &= -57345;
                        } else {
                            shapeM10907d = shape;
                        }
                        if ((i5 & 32) != 0) {
                            i18 = i6 & (-458753);
                            jM10905b = BottomSheetDefaults.f16226a.m10905b(composerMo14944y, 6);
                        } else {
                            i18 = i6;
                            jM10905b = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM10905b, composerMo14944y, (i18 >> 15) & 14);
                            i18 &= -3670017;
                        }
                        if (i9 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if ((i5 & 256) != 0) {
                            jM10908e = BottomSheetDefaults.f16226a.m10908e(composerMo14944y, 6);
                            i19 = i18 & (-234881025);
                        } else {
                            jM10908e = j5;
                            i19 = i18;
                        }
                        if (i11 != 0) {
                            function2M11320a = ComposableSingletons$ModalBottomSheet_androidKt.f17049a.m11320a();
                        } else {
                            function2M11320a = function2;
                        }
                        if ((i5 & 1024) != 0) {
                            windowInsetsM10911h = BottomSheetDefaults.f16226a.m10911h(composerMo14944y, 6);
                            i16 &= -15;
                        } else {
                            windowInsetsM10911h = windowInsets;
                        }
                        if (i14 != 0) {
                            modalBottomSheetPropertiesM12065a = ModalBottomSheetDefaults.f18499a.m12065a();
                        } else {
                            modalBottomSheetPropertiesM12065a = modalBottomSheetProperties;
                        }
                        i20 = i16;
                        modifier2 = modifier3;
                        f5 = fM23553h;
                        function4 = function2M11320a;
                        j6 = jM10908e;
                    } else {
                        if (i23 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i5 & 4) != 0) {
                            sheetStateM12095l = ModalBottomSheetKt.m12095l(false, null, composerMo14944y, 0, 3);
                            i6 &= -897;
                        } else {
                            sheetStateM12095l = sheetState2;
                        }
                        if (i7 != 0) {
                            fM10909f = BottomSheetDefaults.f16226a.m10909f();
                        } else {
                            fM10909f = f3;
                        }
                        if ((i5 & 16) != 0) {
                            shapeM10907d = BottomSheetDefaults.f16226a.m10907d(composerMo14944y, 6);
                            i6 &= -57345;
                        } else {
                            shapeM10907d = shape;
                        }
                        if ((i5 & 32) != 0) {
                            i18 = i6 & (-458753);
                            jM10905b = BottomSheetDefaults.f16226a.m10905b(composerMo14944y, 6);
                        } else {
                            i18 = i6;
                            jM10905b = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM11247c = ColorSchemeKt.m11247c(jM10905b, composerMo14944y, (i18 >> 15) & 14);
                            i18 &= -3670017;
                        }
                        if (i9 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if ((i5 & 256) != 0) {
                            jM10908e = BottomSheetDefaults.f16226a.m10908e(composerMo14944y, 6);
                            i19 = i18 & (-234881025);
                        } else {
                            jM10908e = j5;
                            i19 = i18;
                        }
                        if (i11 != 0) {
                            function2M11320a = ComposableSingletons$ModalBottomSheet_androidKt.f17049a.m11320a();
                        } else {
                            function2M11320a = function2;
                        }
                        if ((i5 & 1024) != 0) {
                            windowInsetsM10911h = BottomSheetDefaults.f16226a.m10911h(composerMo14944y, 6);
                            i16 &= -15;
                        } else {
                            windowInsetsM10911h = windowInsets;
                        }
                        if (i14 != 0) {
                            modalBottomSheetPropertiesM12065a = ModalBottomSheetDefaults.f18499a.m12065a();
                        } else {
                            modalBottomSheetPropertiesM12065a = modalBottomSheetProperties;
                        }
                        i20 = i16;
                        modifier2 = modifier3;
                        f5 = fM23553h;
                        function4 = function2M11320a;
                        j6 = jM10908e;
                    }
                    composerMo14944y.mo14903F();
                    composer2 = composerMo14944y;
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(944867294, i19, i20, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.android.kt:247)");
                    }
                    ModalBottomSheetKt.m12084a(function0, modifier2, sheetStateM12095l, fM10909f, shapeM10907d, jM10905b, jM11247c, f5, j6, function4, new Function2<Composer, Integer, WindowInsets>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final WindowInsets m12126b(Composer composer3, int i25) {
                            composer3.mo14936q(-2061903609);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-2061903609, i25, -1, "androidx.compose.material3.ModalBottomSheet.<anonymous> (ModalBottomSheet.android.kt:258)");
                            }
                            WindowInsets windowInsets3 = windowInsetsM10911h;
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            composer3.mo14933n();
                            return windowInsets3;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return m12126b((Composer) obj, ((Number) obj2).intValue());
                        }
                    }, modalBottomSheetPropertiesM12065a, function3, composer2, i19 & 2147483646, i20 & 1008, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    f6 = fM10909f;
                    windowInsets2 = windowInsetsM10911h;
                    modalBottomSheetProperties2 = modalBottomSheetPropertiesM12065a;
                    function5 = function4;
                    f7 = f5;
                    long j18 = j6;
                    sheetState3 = sheetStateM12095l;
                    j7 = jM10905b;
                    shape2 = shapeM10907d;
                    modifier4 = modifier2;
                    j8 = jM11247c;
                    j9 = j18;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12127b(Composer composer3, int i25) {
                            ModalBottomSheet_androidKt.m12119a(function0, modifier4, sheetState3, f6, shape2, j7, j8, f7, j9, function5, windowInsets2, modalBottomSheetProperties2, function3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12127b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= DriveFile.MODE_READ_WRITE;
            if ((i4 & 6) == 0) {
                i13 = i4 | (((i5 & 1024) == 0 || !composerMo14944y.mo14935p(windowInsets)) ? 2 : 4);
            } else {
                i13 = i4;
            }
            i14 = i5 & C13781a.f101803n;
            if (i14 != 0) {
                i13 |= 48;
            } else if ((i4 & 48) == 0) {
                if (composerMo14944y.mo14935p(modalBottomSheetProperties)) {
                    i15 = 32;
                } else {
                    i15 = 16;
                }
                i13 |= i15;
            }
            i16 = i13;
            if ((i5 & 4096) != 0) {
                i16 |= 384;
            } else if ((i4 & 384) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i17 = 256;
                } else {
                    i17 = 128;
                }
                i16 |= i17;
            }
            if ((306783379 & i6) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i23 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 4) != 0) {
                        sheetStateM12095l = ModalBottomSheetKt.m12095l(false, null, composerMo14944y, 0, 3);
                        i6 &= -897;
                    } else {
                        sheetStateM12095l = sheetState2;
                    }
                    if (i7 != 0) {
                        fM10909f = BottomSheetDefaults.f16226a.m10909f();
                    } else {
                        fM10909f = f3;
                    }
                    if ((i5 & 16) != 0) {
                        shapeM10907d = BottomSheetDefaults.f16226a.m10907d(composerMo14944y, 6);
                        i6 &= -57345;
                    } else {
                        shapeM10907d = shape;
                    }
                    if ((i5 & 32) != 0) {
                        i18 = i6 & (-458753);
                        jM10905b = BottomSheetDefaults.f16226a.m10905b(composerMo14944y, 6);
                    } else {
                        i18 = i6;
                        jM10905b = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(jM10905b, composerMo14944y, (i18 >> 15) & 14);
                        i18 &= -3670017;
                    }
                    if (i9 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if ((i5 & 256) != 0) {
                        jM10908e = BottomSheetDefaults.f16226a.m10908e(composerMo14944y, 6);
                        i19 = i18 & (-234881025);
                    } else {
                        jM10908e = j5;
                        i19 = i18;
                    }
                    if (i11 != 0) {
                        function2M11320a = ComposableSingletons$ModalBottomSheet_androidKt.f17049a.m11320a();
                    } else {
                        function2M11320a = function2;
                    }
                    if ((i5 & 1024) != 0) {
                        windowInsetsM10911h = BottomSheetDefaults.f16226a.m10911h(composerMo14944y, 6);
                        i16 &= -15;
                    } else {
                        windowInsetsM10911h = windowInsets;
                    }
                    if (i14 != 0) {
                        modalBottomSheetPropertiesM12065a = ModalBottomSheetDefaults.f18499a.m12065a();
                    } else {
                        modalBottomSheetPropertiesM12065a = modalBottomSheetProperties;
                    }
                    i20 = i16;
                    modifier2 = modifier3;
                    f5 = fM23553h;
                    function4 = function2M11320a;
                    j6 = jM10908e;
                } else {
                    if (i23 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 4) != 0) {
                        sheetStateM12095l = ModalBottomSheetKt.m12095l(false, null, composerMo14944y, 0, 3);
                        i6 &= -897;
                    } else {
                        sheetStateM12095l = sheetState2;
                    }
                    if (i7 != 0) {
                        fM10909f = BottomSheetDefaults.f16226a.m10909f();
                    } else {
                        fM10909f = f3;
                    }
                    if ((i5 & 16) != 0) {
                        shapeM10907d = BottomSheetDefaults.f16226a.m10907d(composerMo14944y, 6);
                        i6 &= -57345;
                    } else {
                        shapeM10907d = shape;
                    }
                    if ((i5 & 32) != 0) {
                        i18 = i6 & (-458753);
                        jM10905b = BottomSheetDefaults.f16226a.m10905b(composerMo14944y, 6);
                    } else {
                        i18 = i6;
                        jM10905b = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(jM10905b, composerMo14944y, (i18 >> 15) & 14);
                        i18 &= -3670017;
                    }
                    if (i9 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if ((i5 & 256) != 0) {
                        jM10908e = BottomSheetDefaults.f16226a.m10908e(composerMo14944y, 6);
                        i19 = i18 & (-234881025);
                    } else {
                        jM10908e = j5;
                        i19 = i18;
                    }
                    if (i11 != 0) {
                        function2M11320a = ComposableSingletons$ModalBottomSheet_androidKt.f17049a.m11320a();
                    } else {
                        function2M11320a = function2;
                    }
                    if ((i5 & 1024) != 0) {
                        windowInsetsM10911h = BottomSheetDefaults.f16226a.m10911h(composerMo14944y, 6);
                        i16 &= -15;
                    } else {
                        windowInsetsM10911h = windowInsets;
                    }
                    if (i14 != 0) {
                        modalBottomSheetPropertiesM12065a = ModalBottomSheetDefaults.f18499a.m12065a();
                    } else {
                        modalBottomSheetPropertiesM12065a = modalBottomSheetProperties;
                    }
                    i20 = i16;
                    modifier2 = modifier3;
                    f5 = fM23553h;
                    function4 = function2M11320a;
                    j6 = jM10908e;
                }
                composerMo14944y.mo14903F();
                composer2 = composerMo14944y;
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(944867294, i19, i20, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.android.kt:247)");
                }
                ModalBottomSheetKt.m12084a(function0, modifier2, sheetStateM12095l, fM10909f, shapeM10907d, jM10905b, jM11247c, f5, j6, function4, new Function2<Composer, Integer, WindowInsets>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$1
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final WindowInsets m12126b(Composer composer3, int i25) {
                        composer3.mo14936q(-2061903609);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2061903609, i25, -1, "androidx.compose.material3.ModalBottomSheet.<anonymous> (ModalBottomSheet.android.kt:258)");
                        }
                        WindowInsets windowInsets3 = windowInsetsM10911h;
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        composer3.mo14933n();
                        return windowInsets3;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m12126b((Composer) obj, ((Number) obj2).intValue());
                    }
                }, modalBottomSheetPropertiesM12065a, function3, composer2, i19 & 2147483646, i20 & 1008, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                f6 = fM10909f;
                windowInsets2 = windowInsetsM10911h;
                modalBottomSheetProperties2 = modalBottomSheetPropertiesM12065a;
                function5 = function4;
                f7 = f5;
                long j19 = j6;
                sheetState3 = sheetStateM12095l;
                j7 = jM10905b;
                shape2 = shapeM10907d;
                modifier4 = modifier2;
                j8 = jM11247c;
                j9 = j19;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i23 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 4) != 0) {
                        sheetStateM12095l = ModalBottomSheetKt.m12095l(false, null, composerMo14944y, 0, 3);
                        i6 &= -897;
                    } else {
                        sheetStateM12095l = sheetState2;
                    }
                    if (i7 != 0) {
                        fM10909f = BottomSheetDefaults.f16226a.m10909f();
                    } else {
                        fM10909f = f3;
                    }
                    if ((i5 & 16) != 0) {
                        shapeM10907d = BottomSheetDefaults.f16226a.m10907d(composerMo14944y, 6);
                        i6 &= -57345;
                    } else {
                        shapeM10907d = shape;
                    }
                    if ((i5 & 32) != 0) {
                        i18 = i6 & (-458753);
                        jM10905b = BottomSheetDefaults.f16226a.m10905b(composerMo14944y, 6);
                    } else {
                        i18 = i6;
                        jM10905b = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(jM10905b, composerMo14944y, (i18 >> 15) & 14);
                        i18 &= -3670017;
                    }
                    if (i9 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if ((i5 & 256) != 0) {
                        jM10908e = BottomSheetDefaults.f16226a.m10908e(composerMo14944y, 6);
                        i19 = i18 & (-234881025);
                    } else {
                        jM10908e = j5;
                        i19 = i18;
                    }
                    if (i11 != 0) {
                        function2M11320a = ComposableSingletons$ModalBottomSheet_androidKt.f17049a.m11320a();
                    } else {
                        function2M11320a = function2;
                    }
                    if ((i5 & 1024) != 0) {
                        windowInsetsM10911h = BottomSheetDefaults.f16226a.m10911h(composerMo14944y, 6);
                        i16 &= -15;
                    } else {
                        windowInsetsM10911h = windowInsets;
                    }
                    if (i14 != 0) {
                        modalBottomSheetPropertiesM12065a = ModalBottomSheetDefaults.f18499a.m12065a();
                    } else {
                        modalBottomSheetPropertiesM12065a = modalBottomSheetProperties;
                    }
                    i20 = i16;
                    modifier2 = modifier3;
                    f5 = fM23553h;
                    function4 = function2M11320a;
                    j6 = jM10908e;
                } else {
                    if (i23 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 4) != 0) {
                        sheetStateM12095l = ModalBottomSheetKt.m12095l(false, null, composerMo14944y, 0, 3);
                        i6 &= -897;
                    } else {
                        sheetStateM12095l = sheetState2;
                    }
                    if (i7 != 0) {
                        fM10909f = BottomSheetDefaults.f16226a.m10909f();
                    } else {
                        fM10909f = f3;
                    }
                    if ((i5 & 16) != 0) {
                        shapeM10907d = BottomSheetDefaults.f16226a.m10907d(composerMo14944y, 6);
                        i6 &= -57345;
                    } else {
                        shapeM10907d = shape;
                    }
                    if ((i5 & 32) != 0) {
                        i18 = i6 & (-458753);
                        jM10905b = BottomSheetDefaults.f16226a.m10905b(composerMo14944y, 6);
                    } else {
                        i18 = i6;
                        jM10905b = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(jM10905b, composerMo14944y, (i18 >> 15) & 14);
                        i18 &= -3670017;
                    }
                    if (i9 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if ((i5 & 256) != 0) {
                        jM10908e = BottomSheetDefaults.f16226a.m10908e(composerMo14944y, 6);
                        i19 = i18 & (-234881025);
                    } else {
                        jM10908e = j5;
                        i19 = i18;
                    }
                    if (i11 != 0) {
                        function2M11320a = ComposableSingletons$ModalBottomSheet_androidKt.f17049a.m11320a();
                    } else {
                        function2M11320a = function2;
                    }
                    if ((i5 & 1024) != 0) {
                        windowInsetsM10911h = BottomSheetDefaults.f16226a.m10911h(composerMo14944y, 6);
                        i16 &= -15;
                    } else {
                        windowInsetsM10911h = windowInsets;
                    }
                    if (i14 != 0) {
                        modalBottomSheetPropertiesM12065a = ModalBottomSheetDefaults.f18499a.m12065a();
                    } else {
                        modalBottomSheetPropertiesM12065a = modalBottomSheetProperties;
                    }
                    i20 = i16;
                    modifier2 = modifier3;
                    f5 = fM23553h;
                    function4 = function2M11320a;
                    j6 = jM10908e;
                }
                composerMo14944y.mo14903F();
                composer2 = composerMo14944y;
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(944867294, i19, i20, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.android.kt:247)");
                }
                ModalBottomSheetKt.m12084a(function0, modifier2, sheetStateM12095l, fM10909f, shapeM10907d, jM10905b, jM11247c, f5, j6, function4, new Function2<Composer, Integer, WindowInsets>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$1
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final WindowInsets m12126b(Composer composer3, int i25) {
                        composer3.mo14936q(-2061903609);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2061903609, i25, -1, "androidx.compose.material3.ModalBottomSheet.<anonymous> (ModalBottomSheet.android.kt:258)");
                        }
                        WindowInsets windowInsets3 = windowInsetsM10911h;
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        composer3.mo14933n();
                        return windowInsets3;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m12126b((Composer) obj, ((Number) obj2).intValue());
                    }
                }, modalBottomSheetPropertiesM12065a, function3, composer2, i19 & 2147483646, i20 & 1008, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                f6 = fM10909f;
                windowInsets2 = windowInsetsM10911h;
                modalBottomSheetProperties2 = modalBottomSheetPropertiesM12065a;
                function5 = function4;
                f7 = f5;
                long j110 = j6;
                sheetState3 = sheetStateM12095l;
                j7 = jM10905b;
                shape2 = shapeM10907d;
                modifier4 = modifier2;
                j8 = jM11247c;
                j9 = j110;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12127b(Composer composer3, int i25) {
                        ModalBottomSheet_androidKt.m12119a(function0, modifier4, sheetState3, f6, shape2, j7, j8, f7, j9, function5, windowInsets2, modalBottomSheetProperties2, function3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12127b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 3072;
        if ((i3 & 24576) != 0) {
            i6 |= ((i5 & 16) == 0 || !composerMo14944y.mo14935p(shape)) ? Segment.SIZE : Http2.INITIAL_MAX_FRAME_SIZE;
        }
        if ((i3 & 196608) != 0) {
            if ((i5 & 32) == 0) {
                i22 = 65536;
            } else {
                i22 = 65536;
            }
            i6 |= i22;
        }
        if ((i3 & 1572864) == 0) {
            jM11247c = j4;
            if ((i5 & 64) == 0) {
                i21 = 524288;
            } else {
                i21 = 524288;
            }
            i6 |= i21;
        } else {
            jM11247c = j4;
        }
        i9 = i5 & 128;
        if (i9 != 0) {
            i6 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            if (composerMo14944y.mo14939t(f4)) {
                i10 = 8388608;
            } else {
                i10 = 4194304;
            }
            i6 |= i10;
        }
        if ((i3 & 100663296) != 0) {
            i6 |= ((i5 & 256) == 0 || !composerMo14944y.mo14941v(j5)) ? 33554432 : 67108864;
        }
        i11 = i5 & 512;
        if (i11 != 0) {
            if ((805306368 & i3) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i12 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i12 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i12;
            }
            if ((i4 & 6) == 0) {
                i13 = i4 | (((i5 & 1024) == 0 || !composerMo14944y.mo14935p(windowInsets)) ? 2 : 4);
            } else {
                i13 = i4;
            }
            i14 = i5 & C13781a.f101803n;
            if (i14 != 0) {
                i13 |= 48;
            } else if ((i4 & 48) == 0) {
                if (composerMo14944y.mo14935p(modalBottomSheetProperties)) {
                    i15 = 32;
                } else {
                    i15 = 16;
                }
                i13 |= i15;
            }
            i16 = i13;
            if ((i5 & 4096) != 0) {
                i16 |= 384;
            } else if ((i4 & 384) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i17 = 256;
                } else {
                    i17 = 128;
                }
                i16 |= i17;
            }
            if ((306783379 & i6) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i23 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 4) != 0) {
                        sheetStateM12095l = ModalBottomSheetKt.m12095l(false, null, composerMo14944y, 0, 3);
                        i6 &= -897;
                    } else {
                        sheetStateM12095l = sheetState2;
                    }
                    if (i7 != 0) {
                        fM10909f = BottomSheetDefaults.f16226a.m10909f();
                    } else {
                        fM10909f = f3;
                    }
                    if ((i5 & 16) != 0) {
                        shapeM10907d = BottomSheetDefaults.f16226a.m10907d(composerMo14944y, 6);
                        i6 &= -57345;
                    } else {
                        shapeM10907d = shape;
                    }
                    if ((i5 & 32) != 0) {
                        i18 = i6 & (-458753);
                        jM10905b = BottomSheetDefaults.f16226a.m10905b(composerMo14944y, 6);
                    } else {
                        i18 = i6;
                        jM10905b = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(jM10905b, composerMo14944y, (i18 >> 15) & 14);
                        i18 &= -3670017;
                    }
                    if (i9 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if ((i5 & 256) != 0) {
                        jM10908e = BottomSheetDefaults.f16226a.m10908e(composerMo14944y, 6);
                        i19 = i18 & (-234881025);
                    } else {
                        jM10908e = j5;
                        i19 = i18;
                    }
                    if (i11 != 0) {
                        function2M11320a = ComposableSingletons$ModalBottomSheet_androidKt.f17049a.m11320a();
                    } else {
                        function2M11320a = function2;
                    }
                    if ((i5 & 1024) != 0) {
                        windowInsetsM10911h = BottomSheetDefaults.f16226a.m10911h(composerMo14944y, 6);
                        i16 &= -15;
                    } else {
                        windowInsetsM10911h = windowInsets;
                    }
                    if (i14 != 0) {
                        modalBottomSheetPropertiesM12065a = ModalBottomSheetDefaults.f18499a.m12065a();
                    } else {
                        modalBottomSheetPropertiesM12065a = modalBottomSheetProperties;
                    }
                    i20 = i16;
                    modifier2 = modifier3;
                    f5 = fM23553h;
                    function4 = function2M11320a;
                    j6 = jM10908e;
                } else {
                    if (i23 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 4) != 0) {
                        sheetStateM12095l = ModalBottomSheetKt.m12095l(false, null, composerMo14944y, 0, 3);
                        i6 &= -897;
                    } else {
                        sheetStateM12095l = sheetState2;
                    }
                    if (i7 != 0) {
                        fM10909f = BottomSheetDefaults.f16226a.m10909f();
                    } else {
                        fM10909f = f3;
                    }
                    if ((i5 & 16) != 0) {
                        shapeM10907d = BottomSheetDefaults.f16226a.m10907d(composerMo14944y, 6);
                        i6 &= -57345;
                    } else {
                        shapeM10907d = shape;
                    }
                    if ((i5 & 32) != 0) {
                        i18 = i6 & (-458753);
                        jM10905b = BottomSheetDefaults.f16226a.m10905b(composerMo14944y, 6);
                    } else {
                        i18 = i6;
                        jM10905b = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(jM10905b, composerMo14944y, (i18 >> 15) & 14);
                        i18 &= -3670017;
                    }
                    if (i9 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if ((i5 & 256) != 0) {
                        jM10908e = BottomSheetDefaults.f16226a.m10908e(composerMo14944y, 6);
                        i19 = i18 & (-234881025);
                    } else {
                        jM10908e = j5;
                        i19 = i18;
                    }
                    if (i11 != 0) {
                        function2M11320a = ComposableSingletons$ModalBottomSheet_androidKt.f17049a.m11320a();
                    } else {
                        function2M11320a = function2;
                    }
                    if ((i5 & 1024) != 0) {
                        windowInsetsM10911h = BottomSheetDefaults.f16226a.m10911h(composerMo14944y, 6);
                        i16 &= -15;
                    } else {
                        windowInsetsM10911h = windowInsets;
                    }
                    if (i14 != 0) {
                        modalBottomSheetPropertiesM12065a = ModalBottomSheetDefaults.f18499a.m12065a();
                    } else {
                        modalBottomSheetPropertiesM12065a = modalBottomSheetProperties;
                    }
                    i20 = i16;
                    modifier2 = modifier3;
                    f5 = fM23553h;
                    function4 = function2M11320a;
                    j6 = jM10908e;
                }
                composerMo14944y.mo14903F();
                composer2 = composerMo14944y;
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(944867294, i19, i20, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.android.kt:247)");
                }
                ModalBottomSheetKt.m12084a(function0, modifier2, sheetStateM12095l, fM10909f, shapeM10907d, jM10905b, jM11247c, f5, j6, function4, new Function2<Composer, Integer, WindowInsets>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$1
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final WindowInsets m12126b(Composer composer3, int i25) {
                        composer3.mo14936q(-2061903609);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2061903609, i25, -1, "androidx.compose.material3.ModalBottomSheet.<anonymous> (ModalBottomSheet.android.kt:258)");
                        }
                        WindowInsets windowInsets3 = windowInsetsM10911h;
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        composer3.mo14933n();
                        return windowInsets3;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m12126b((Composer) obj, ((Number) obj2).intValue());
                    }
                }, modalBottomSheetPropertiesM12065a, function3, composer2, i19 & 2147483646, i20 & 1008, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                f6 = fM10909f;
                windowInsets2 = windowInsetsM10911h;
                modalBottomSheetProperties2 = modalBottomSheetPropertiesM12065a;
                function5 = function4;
                f7 = f5;
                long j111 = j6;
                sheetState3 = sheetStateM12095l;
                j7 = jM10905b;
                shape2 = shapeM10907d;
                modifier4 = modifier2;
                j8 = jM11247c;
                j9 = j111;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i23 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 4) != 0) {
                        sheetStateM12095l = ModalBottomSheetKt.m12095l(false, null, composerMo14944y, 0, 3);
                        i6 &= -897;
                    } else {
                        sheetStateM12095l = sheetState2;
                    }
                    if (i7 != 0) {
                        fM10909f = BottomSheetDefaults.f16226a.m10909f();
                    } else {
                        fM10909f = f3;
                    }
                    if ((i5 & 16) != 0) {
                        shapeM10907d = BottomSheetDefaults.f16226a.m10907d(composerMo14944y, 6);
                        i6 &= -57345;
                    } else {
                        shapeM10907d = shape;
                    }
                    if ((i5 & 32) != 0) {
                        i18 = i6 & (-458753);
                        jM10905b = BottomSheetDefaults.f16226a.m10905b(composerMo14944y, 6);
                    } else {
                        i18 = i6;
                        jM10905b = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(jM10905b, composerMo14944y, (i18 >> 15) & 14);
                        i18 &= -3670017;
                    }
                    if (i9 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if ((i5 & 256) != 0) {
                        jM10908e = BottomSheetDefaults.f16226a.m10908e(composerMo14944y, 6);
                        i19 = i18 & (-234881025);
                    } else {
                        jM10908e = j5;
                        i19 = i18;
                    }
                    if (i11 != 0) {
                        function2M11320a = ComposableSingletons$ModalBottomSheet_androidKt.f17049a.m11320a();
                    } else {
                        function2M11320a = function2;
                    }
                    if ((i5 & 1024) != 0) {
                        windowInsetsM10911h = BottomSheetDefaults.f16226a.m10911h(composerMo14944y, 6);
                        i16 &= -15;
                    } else {
                        windowInsetsM10911h = windowInsets;
                    }
                    if (i14 != 0) {
                        modalBottomSheetPropertiesM12065a = ModalBottomSheetDefaults.f18499a.m12065a();
                    } else {
                        modalBottomSheetPropertiesM12065a = modalBottomSheetProperties;
                    }
                    i20 = i16;
                    modifier2 = modifier3;
                    f5 = fM23553h;
                    function4 = function2M11320a;
                    j6 = jM10908e;
                } else {
                    if (i23 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i5 & 4) != 0) {
                        sheetStateM12095l = ModalBottomSheetKt.m12095l(false, null, composerMo14944y, 0, 3);
                        i6 &= -897;
                    } else {
                        sheetStateM12095l = sheetState2;
                    }
                    if (i7 != 0) {
                        fM10909f = BottomSheetDefaults.f16226a.m10909f();
                    } else {
                        fM10909f = f3;
                    }
                    if ((i5 & 16) != 0) {
                        shapeM10907d = BottomSheetDefaults.f16226a.m10907d(composerMo14944y, 6);
                        i6 &= -57345;
                    } else {
                        shapeM10907d = shape;
                    }
                    if ((i5 & 32) != 0) {
                        i18 = i6 & (-458753);
                        jM10905b = BottomSheetDefaults.f16226a.m10905b(composerMo14944y, 6);
                    } else {
                        i18 = i6;
                        jM10905b = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(jM10905b, composerMo14944y, (i18 >> 15) & 14);
                        i18 &= -3670017;
                    }
                    if (i9 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if ((i5 & 256) != 0) {
                        jM10908e = BottomSheetDefaults.f16226a.m10908e(composerMo14944y, 6);
                        i19 = i18 & (-234881025);
                    } else {
                        jM10908e = j5;
                        i19 = i18;
                    }
                    if (i11 != 0) {
                        function2M11320a = ComposableSingletons$ModalBottomSheet_androidKt.f17049a.m11320a();
                    } else {
                        function2M11320a = function2;
                    }
                    if ((i5 & 1024) != 0) {
                        windowInsetsM10911h = BottomSheetDefaults.f16226a.m10911h(composerMo14944y, 6);
                        i16 &= -15;
                    } else {
                        windowInsetsM10911h = windowInsets;
                    }
                    if (i14 != 0) {
                        modalBottomSheetPropertiesM12065a = ModalBottomSheetDefaults.f18499a.m12065a();
                    } else {
                        modalBottomSheetPropertiesM12065a = modalBottomSheetProperties;
                    }
                    i20 = i16;
                    modifier2 = modifier3;
                    f5 = fM23553h;
                    function4 = function2M11320a;
                    j6 = jM10908e;
                }
                composerMo14944y.mo14903F();
                composer2 = composerMo14944y;
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(944867294, i19, i20, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.android.kt:247)");
                }
                ModalBottomSheetKt.m12084a(function0, modifier2, sheetStateM12095l, fM10909f, shapeM10907d, jM10905b, jM11247c, f5, j6, function4, new Function2<Composer, Integer, WindowInsets>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$1
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final WindowInsets m12126b(Composer composer3, int i25) {
                        composer3.mo14936q(-2061903609);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2061903609, i25, -1, "androidx.compose.material3.ModalBottomSheet.<anonymous> (ModalBottomSheet.android.kt:258)");
                        }
                        WindowInsets windowInsets3 = windowInsetsM10911h;
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        composer3.mo14933n();
                        return windowInsets3;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m12126b((Composer) obj, ((Number) obj2).intValue());
                    }
                }, modalBottomSheetPropertiesM12065a, function3, composer2, i19 & 2147483646, i20 & 1008, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                f6 = fM10909f;
                windowInsets2 = windowInsetsM10911h;
                modalBottomSheetProperties2 = modalBottomSheetPropertiesM12065a;
                function5 = function4;
                f7 = f5;
                long j112 = j6;
                sheetState3 = sheetStateM12095l;
                j7 = jM10905b;
                shape2 = shapeM10907d;
                modifier4 = modifier2;
                j8 = jM11247c;
                j9 = j112;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12127b(Composer composer3, int i25) {
                        ModalBottomSheet_androidKt.m12119a(function0, modifier4, sheetState3, f6, shape2, j7, j8, f7, j9, function5, windowInsets2, modalBottomSheetProperties2, function3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12127b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= DriveFile.MODE_READ_WRITE;
        if ((i4 & 6) == 0) {
            i13 = i4 | (((i5 & 1024) == 0 || !composerMo14944y.mo14935p(windowInsets)) ? 2 : 4);
        } else {
            i13 = i4;
        }
        i14 = i5 & C13781a.f101803n;
        if (i14 != 0) {
            i13 |= 48;
        } else if ((i4 & 48) == 0) {
            if (composerMo14944y.mo14935p(modalBottomSheetProperties)) {
                i15 = 32;
            } else {
                i15 = 16;
            }
            i13 |= i15;
        }
        i16 = i13;
        if ((i5 & 4096) != 0) {
            i16 |= 384;
        } else if ((i4 & 384) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i17 = 256;
            } else {
                i17 = 128;
            }
            i16 |= i17;
        }
        if ((306783379 & i6) != 306783378) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i23 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 4) != 0) {
                    sheetStateM12095l = ModalBottomSheetKt.m12095l(false, null, composerMo14944y, 0, 3);
                    i6 &= -897;
                } else {
                    sheetStateM12095l = sheetState2;
                }
                if (i7 != 0) {
                    fM10909f = BottomSheetDefaults.f16226a.m10909f();
                } else {
                    fM10909f = f3;
                }
                if ((i5 & 16) != 0) {
                    shapeM10907d = BottomSheetDefaults.f16226a.m10907d(composerMo14944y, 6);
                    i6 &= -57345;
                } else {
                    shapeM10907d = shape;
                }
                if ((i5 & 32) != 0) {
                    i18 = i6 & (-458753);
                    jM10905b = BottomSheetDefaults.f16226a.m10905b(composerMo14944y, 6);
                } else {
                    i18 = i6;
                    jM10905b = j3;
                }
                if ((i5 & 64) != 0) {
                    jM11247c = ColorSchemeKt.m11247c(jM10905b, composerMo14944y, (i18 >> 15) & 14);
                    i18 &= -3670017;
                }
                if (i9 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f4;
                }
                if ((i5 & 256) != 0) {
                    jM10908e = BottomSheetDefaults.f16226a.m10908e(composerMo14944y, 6);
                    i19 = i18 & (-234881025);
                } else {
                    jM10908e = j5;
                    i19 = i18;
                }
                if (i11 != 0) {
                    function2M11320a = ComposableSingletons$ModalBottomSheet_androidKt.f17049a.m11320a();
                } else {
                    function2M11320a = function2;
                }
                if ((i5 & 1024) != 0) {
                    windowInsetsM10911h = BottomSheetDefaults.f16226a.m10911h(composerMo14944y, 6);
                    i16 &= -15;
                } else {
                    windowInsetsM10911h = windowInsets;
                }
                if (i14 != 0) {
                    modalBottomSheetPropertiesM12065a = ModalBottomSheetDefaults.f18499a.m12065a();
                } else {
                    modalBottomSheetPropertiesM12065a = modalBottomSheetProperties;
                }
                i20 = i16;
                modifier2 = modifier3;
                f5 = fM23553h;
                function4 = function2M11320a;
                j6 = jM10908e;
            } else {
                if (i23 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 4) != 0) {
                    sheetStateM12095l = ModalBottomSheetKt.m12095l(false, null, composerMo14944y, 0, 3);
                    i6 &= -897;
                } else {
                    sheetStateM12095l = sheetState2;
                }
                if (i7 != 0) {
                    fM10909f = BottomSheetDefaults.f16226a.m10909f();
                } else {
                    fM10909f = f3;
                }
                if ((i5 & 16) != 0) {
                    shapeM10907d = BottomSheetDefaults.f16226a.m10907d(composerMo14944y, 6);
                    i6 &= -57345;
                } else {
                    shapeM10907d = shape;
                }
                if ((i5 & 32) != 0) {
                    i18 = i6 & (-458753);
                    jM10905b = BottomSheetDefaults.f16226a.m10905b(composerMo14944y, 6);
                } else {
                    i18 = i6;
                    jM10905b = j3;
                }
                if ((i5 & 64) != 0) {
                    jM11247c = ColorSchemeKt.m11247c(jM10905b, composerMo14944y, (i18 >> 15) & 14);
                    i18 &= -3670017;
                }
                if (i9 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f4;
                }
                if ((i5 & 256) != 0) {
                    jM10908e = BottomSheetDefaults.f16226a.m10908e(composerMo14944y, 6);
                    i19 = i18 & (-234881025);
                } else {
                    jM10908e = j5;
                    i19 = i18;
                }
                if (i11 != 0) {
                    function2M11320a = ComposableSingletons$ModalBottomSheet_androidKt.f17049a.m11320a();
                } else {
                    function2M11320a = function2;
                }
                if ((i5 & 1024) != 0) {
                    windowInsetsM10911h = BottomSheetDefaults.f16226a.m10911h(composerMo14944y, 6);
                    i16 &= -15;
                } else {
                    windowInsetsM10911h = windowInsets;
                }
                if (i14 != 0) {
                    modalBottomSheetPropertiesM12065a = ModalBottomSheetDefaults.f18499a.m12065a();
                } else {
                    modalBottomSheetPropertiesM12065a = modalBottomSheetProperties;
                }
                i20 = i16;
                modifier2 = modifier3;
                f5 = fM23553h;
                function4 = function2M11320a;
                j6 = jM10908e;
            }
            composerMo14944y.mo14903F();
            composer2 = composerMo14944y;
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(944867294, i19, i20, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.android.kt:247)");
            }
            ModalBottomSheetKt.m12084a(function0, modifier2, sheetStateM12095l, fM10909f, shapeM10907d, jM10905b, jM11247c, f5, j6, function4, new Function2<Composer, Integer, WindowInsets>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$1
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final WindowInsets m12126b(Composer composer3, int i25) {
                    composer3.mo14936q(-2061903609);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-2061903609, i25, -1, "androidx.compose.material3.ModalBottomSheet.<anonymous> (ModalBottomSheet.android.kt:258)");
                    }
                    WindowInsets windowInsets3 = windowInsetsM10911h;
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer3.mo14933n();
                    return windowInsets3;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return m12126b((Composer) obj, ((Number) obj2).intValue());
                }
            }, modalBottomSheetPropertiesM12065a, function3, composer2, i19 & 2147483646, i20 & 1008, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            f6 = fM10909f;
            windowInsets2 = windowInsetsM10911h;
            modalBottomSheetProperties2 = modalBottomSheetPropertiesM12065a;
            function5 = function4;
            f7 = f5;
            long j113 = j6;
            sheetState3 = sheetStateM12095l;
            j7 = jM10905b;
            shape2 = shapeM10907d;
            modifier4 = modifier2;
            j8 = jM11247c;
            j9 = j113;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i23 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 4) != 0) {
                    sheetStateM12095l = ModalBottomSheetKt.m12095l(false, null, composerMo14944y, 0, 3);
                    i6 &= -897;
                } else {
                    sheetStateM12095l = sheetState2;
                }
                if (i7 != 0) {
                    fM10909f = BottomSheetDefaults.f16226a.m10909f();
                } else {
                    fM10909f = f3;
                }
                if ((i5 & 16) != 0) {
                    shapeM10907d = BottomSheetDefaults.f16226a.m10907d(composerMo14944y, 6);
                    i6 &= -57345;
                } else {
                    shapeM10907d = shape;
                }
                if ((i5 & 32) != 0) {
                    i18 = i6 & (-458753);
                    jM10905b = BottomSheetDefaults.f16226a.m10905b(composerMo14944y, 6);
                } else {
                    i18 = i6;
                    jM10905b = j3;
                }
                if ((i5 & 64) != 0) {
                    jM11247c = ColorSchemeKt.m11247c(jM10905b, composerMo14944y, (i18 >> 15) & 14);
                    i18 &= -3670017;
                }
                if (i9 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f4;
                }
                if ((i5 & 256) != 0) {
                    jM10908e = BottomSheetDefaults.f16226a.m10908e(composerMo14944y, 6);
                    i19 = i18 & (-234881025);
                } else {
                    jM10908e = j5;
                    i19 = i18;
                }
                if (i11 != 0) {
                    function2M11320a = ComposableSingletons$ModalBottomSheet_androidKt.f17049a.m11320a();
                } else {
                    function2M11320a = function2;
                }
                if ((i5 & 1024) != 0) {
                    windowInsetsM10911h = BottomSheetDefaults.f16226a.m10911h(composerMo14944y, 6);
                    i16 &= -15;
                } else {
                    windowInsetsM10911h = windowInsets;
                }
                if (i14 != 0) {
                    modalBottomSheetPropertiesM12065a = ModalBottomSheetDefaults.f18499a.m12065a();
                } else {
                    modalBottomSheetPropertiesM12065a = modalBottomSheetProperties;
                }
                i20 = i16;
                modifier2 = modifier3;
                f5 = fM23553h;
                function4 = function2M11320a;
                j6 = jM10908e;
            } else {
                if (i23 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i5 & 4) != 0) {
                    sheetStateM12095l = ModalBottomSheetKt.m12095l(false, null, composerMo14944y, 0, 3);
                    i6 &= -897;
                } else {
                    sheetStateM12095l = sheetState2;
                }
                if (i7 != 0) {
                    fM10909f = BottomSheetDefaults.f16226a.m10909f();
                } else {
                    fM10909f = f3;
                }
                if ((i5 & 16) != 0) {
                    shapeM10907d = BottomSheetDefaults.f16226a.m10907d(composerMo14944y, 6);
                    i6 &= -57345;
                } else {
                    shapeM10907d = shape;
                }
                if ((i5 & 32) != 0) {
                    i18 = i6 & (-458753);
                    jM10905b = BottomSheetDefaults.f16226a.m10905b(composerMo14944y, 6);
                } else {
                    i18 = i6;
                    jM10905b = j3;
                }
                if ((i5 & 64) != 0) {
                    jM11247c = ColorSchemeKt.m11247c(jM10905b, composerMo14944y, (i18 >> 15) & 14);
                    i18 &= -3670017;
                }
                if (i9 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f4;
                }
                if ((i5 & 256) != 0) {
                    jM10908e = BottomSheetDefaults.f16226a.m10908e(composerMo14944y, 6);
                    i19 = i18 & (-234881025);
                } else {
                    jM10908e = j5;
                    i19 = i18;
                }
                if (i11 != 0) {
                    function2M11320a = ComposableSingletons$ModalBottomSheet_androidKt.f17049a.m11320a();
                } else {
                    function2M11320a = function2;
                }
                if ((i5 & 1024) != 0) {
                    windowInsetsM10911h = BottomSheetDefaults.f16226a.m10911h(composerMo14944y, 6);
                    i16 &= -15;
                } else {
                    windowInsetsM10911h = windowInsets;
                }
                if (i14 != 0) {
                    modalBottomSheetPropertiesM12065a = ModalBottomSheetDefaults.f18499a.m12065a();
                } else {
                    modalBottomSheetPropertiesM12065a = modalBottomSheetProperties;
                }
                i20 = i16;
                modifier2 = modifier3;
                f5 = fM23553h;
                function4 = function2M11320a;
                j6 = jM10908e;
            }
            composerMo14944y.mo14903F();
            composer2 = composerMo14944y;
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(944867294, i19, i20, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.android.kt:247)");
            }
            ModalBottomSheetKt.m12084a(function0, modifier2, sheetStateM12095l, fM10909f, shapeM10907d, jM10905b, jM11247c, f5, j6, function4, new Function2<Composer, Integer, WindowInsets>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$1
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final WindowInsets m12126b(Composer composer3, int i25) {
                    composer3.mo14936q(-2061903609);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-2061903609, i25, -1, "androidx.compose.material3.ModalBottomSheet.<anonymous> (ModalBottomSheet.android.kt:258)");
                    }
                    WindowInsets windowInsets3 = windowInsetsM10911h;
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer3.mo14933n();
                    return windowInsets3;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return m12126b((Composer) obj, ((Number) obj2).intValue());
                }
            }, modalBottomSheetPropertiesM12065a, function3, composer2, i19 & 2147483646, i20 & 1008, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            f6 = fM10909f;
            windowInsets2 = windowInsetsM10911h;
            modalBottomSheetProperties2 = modalBottomSheetPropertiesM12065a;
            function5 = function4;
            f7 = f5;
            long j114 = j6;
            sheetState3 = sheetStateM12095l;
            j7 = jM10905b;
            shape2 = shapeM10907d;
            modifier4 = modifier2;
            j8 = jM11247c;
            j9 = j114;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12127b(Composer composer3, int i25) {
                    ModalBottomSheet_androidKt.m12119a(function0, modifier4, sheetState3, f6, shape2, j7, j8, f7, j9, function5, windowInsets2, modalBottomSheetProperties2, function3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12127b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m12120b(final Function0 function0, final ModalBottomSheetProperties modalBottomSheetProperties, final Animatable animatable, final Function2 function2, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(1254951810);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14911N(function0) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14935p(modalBottomSheetProperties) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= (i3 & 512) == 0 ? composerMo14944y.mo14935p(animatable) : composerMo14944y.mo14911N(animatable) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerMo14944y.mo14911N(function2) ? C13781a.f101803n : 1024;
        }
        int i5 = i4;
        if ((i5 & 1171) == 1170 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1254951810, i5, -1, "androidx.compose.material3.ModalBottomSheetDialog (ModalBottomSheet.android.kt:272)");
            }
            View view = (View) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
            Density density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
            final LayoutDirection layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
            CompositionContext compositionContextM14894d = ComposablesKt.m14894d(composerMo14944y, 0);
            final State stateM15832o = SnapshotStateKt.m15832o(function2, composerMo14944y, (i5 >> 9) & 14);
            UUID uuid = (UUID) RememberSaveableKt.m16555e(new Object[0], null, null, new Function0<UUID>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheetDialog$dialogId$1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final UUID invoke() {
                    return UUID.randomUUID();
                }
            }, composerMo14944y, 3072, 6);
            Object objMo14909L = composerMo14944y.mo14909L();
            Composer.Companion companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller);
                objMo14909L = compositionScopedCoroutineScopeCanceller;
            }
            CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
            boolean zM3990a = DarkThemeKt.m3990a(composerMo14944y, 0);
            boolean zMo14935p = composerMo14944y.mo14935p(view) | composerMo14944y.mo14935p(density);
            Object objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14935p || objMo14909L2 == companion.m14946a()) {
                ModalBottomSheetDialogWrapper modalBottomSheetDialogWrapper = new ModalBottomSheetDialogWrapper(function0, modalBottomSheetProperties, view, layoutDirection, density, uuid, animatable, coroutineScope, zM3990a);
                modalBottomSheetDialogWrapper.m12081g(compositionContextM14894d, ComposableLambdaKt.m16514c(-1560960657, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheetDialog$dialog$1$1$1
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12130b(Composer composer2, int i6) {
                        if ((i6 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1560960657, i6, -1, "androidx.compose.material3.ModalBottomSheetDialog.<anonymous>.<anonymous>.<anonymous> (ModalBottomSheet.android.kt:296)");
                        }
                        Modifier modifierM21748d = SemanticsModifierKt.m21748d(Modifier.INSTANCE, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheetDialog$dialog$1$1$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m12131b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21894k(semanticsPropertyReceiver);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12131b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        }, 1, null);
                        State state = stateM15832o;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM21748d);
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion2.m19969a();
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
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                        Function2 function2M19970b = companion2.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        ModalBottomSheet_androidKt.m12121c(state).invoke(composer2, 0);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12130b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }));
                composerMo14944y.mo14902E(modalBottomSheetDialogWrapper);
                objMo14909L2 = modalBottomSheetDialogWrapper;
            }
            final ModalBottomSheetDialogWrapper modalBottomSheetDialogWrapper2 = (ModalBottomSheetDialogWrapper) objMo14909L2;
            boolean zMo14911N = composerMo14944y.mo14911N(modalBottomSheetDialogWrapper2);
            Object objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14911N || objMo14909L3 == companion.m14946a()) {
                objMo14909L3 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheetDialog$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                        modalBottomSheetDialogWrapper2.show();
                        final ModalBottomSheetDialogWrapper modalBottomSheetDialogWrapper3 = modalBottomSheetDialogWrapper2;
                        return new DisposableEffectResult() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheetDialog$1$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                                modalBottomSheetDialogWrapper3.dismiss();
                                modalBottomSheetDialogWrapper3.m12080f();
                            }
                        };
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            }
            EffectsKt.m15217b(modalBottomSheetDialogWrapper2, (Function1) objMo14909L3, composerMo14944y, 0);
            boolean zMo14911N2 = composerMo14944y.mo14911N(modalBottomSheetDialogWrapper2) | ((i5 & 14) == 4) | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) | composerMo14944y.mo14935p(layoutDirection);
            Object objMo14909L4 = composerMo14944y.mo14909L();
            if (zMo14911N2 || objMo14909L4 == companion.m14946a()) {
                objMo14909L4 = new Function0<Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheetDialog$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168214invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168214invoke() {
                        modalBottomSheetDialogWrapper2.m12082j(function0, modalBottomSheetProperties, layoutDirection);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L4);
            }
            EffectsKt.m15222g((Function0) objMo14909L4, composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheetDialog$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12129b(Composer composer2, int i6) {
                    ModalBottomSheet_androidKt.m12120b(function0, modalBottomSheetProperties, animatable, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12129b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Function2 m12121c(State state) {
        return (Function2) state.getValue();
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m12124f(View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & Segment.SIZE) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final boolean m12125g(SecureFlagPolicy secureFlagPolicy, boolean z2) {
        int i3 = WhenMappings.f18696a[secureFlagPolicy.ordinal()];
        if (i3 == 1) {
            return false;
        }
        if (i3 == 2) {
            return true;
        }
        if (i3 == 3) {
            return z2;
        }
        throw new NoWhenBranchMatchedException();
    }
}
