package androidx.compose.material;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.selection.ToggleableKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.CornerRadiusKt;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.StrokeCap;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.graphics.drawscope.Fill;
import androidx.compose.p005ui.graphics.drawscope.Stroke;
import androidx.compose.p005ui.semantics.Role;
import androidx.compose.p005ui.state.ToggleableState;
import androidx.compose.p005ui.state.ToggleableStateKt;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.util.MathHelpersKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p420ws.WebSocketProtocol;
import okio.Segment;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u001aW\u0010\f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001aQ\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00102\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a/\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a6\u0010\u001e\u001a\u00020\u0003*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0002ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a>\u0010&\u001a\u00020\u0003*\u00020\u00172\u0006\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020$H\u0002ø\u0001\u0000¢\u0006\u0004\b&\u0010'\"\u0014\u0010*\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010)\"\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010)\"\u0014\u0010-\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010)\"\u0014\u0010/\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010)\"\u0014\u00101\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010)\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00064²\u0006\f\u00102\u001a\u00020\u001b8\nX\u008a\u0084\u0002²\u0006\f\u00103\u001a\u00020\u001b8\nX\u008a\u0084\u0002²\u0006\f\u0010 \u001a\u00020\u00188\nX\u008a\u0084\u0002²\u0006\f\u0010\u0019\u001a\u00020\u00188\nX\u008a\u0084\u0002²\u0006\f\u0010\u001a\u001a\u00020\u00188\nX\u008a\u0084\u0002"}, m150671d2 = {"", "checked", "Lkotlin/Function1;", "", "onCheckedChange", "Landroidx/compose/ui/Modifier;", "modifier", "enabled", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "Landroidx/compose/material/CheckboxColors;", "colors", "a", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/material/CheckboxColors;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/state/ToggleableState;", "state", "Lkotlin/Function0;", "onClick", "h", "(Landroidx/compose/ui/state/ToggleableState;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/material/CheckboxColors;Landroidx/compose/runtime/Composer;II)V", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ZLandroidx/compose/ui/state/ToggleableState;Landroidx/compose/ui/Modifier;Landroidx/compose/material/CheckboxColors;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Landroidx/compose/ui/graphics/Color;", "boxColor", "borderColor", "", "radius", "strokeWidth", "s", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JJFF)V", "checkColor", "checkFraction", "crossCenterGravitation", "strokeWidthPx", "Landroidx/compose/material/CheckDrawingCache;", "drawingCache", "t", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFFFLandroidx/compose/material/CheckDrawingCache;)V", "Landroidx/compose/ui/unit/Dp;", "F", "CheckboxRippleRadius", "CheckboxDefaultPadding", "c", "CheckboxSize", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "StrokeWidth", "e", "RadiusSize", "checkDrawFraction", "checkCenterGravitationShiftFraction", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class CheckboxKt {

    /* JADX INFO: renamed from: b */
    private static final float f12662b;

    /* JADX INFO: renamed from: d */
    private static final float f12664d;

    /* JADX INFO: renamed from: e */
    private static final float f12665e;

    /* JADX INFO: renamed from: a */
    private static final float f12661a = C1840Dp.m23553h(24);

    /* JADX INFO: renamed from: c */
    private static final float f12663c = C1840Dp.m23553h(20);

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f12697a;

        static {
            int[] iArr = new int[ToggleableState.values().length];
            try {
                iArr[ToggleableState.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ToggleableState.Off.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ToggleableState.Indeterminate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f12697a = iArr;
        }
    }

    static {
        float f3 = 2;
        f12662b = C1840Dp.m23553h(f3);
        f12664d = C1840Dp.m23553h(f3);
        f12665e = C1840Dp.m23553h(f3);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0136  */
    /* JADX WARN: Code duplicated, block: B:102:0x0141  */
    /* JADX WARN: Code duplicated, block: B:103:0x0143  */
    /* JADX WARN: Code duplicated, block: B:107:0x014a  */
    /* JADX WARN: Code duplicated, block: B:110:0x0154  */
    /* JADX WARN: Code duplicated, block: B:112:0x015c  */
    /* JADX WARN: Code duplicated, block: B:114:0x016a  */
    /* JADX WARN: Code duplicated, block: B:117:0x018d  */
    /* JADX WARN: Code duplicated, block: B:121:0x019c  */
    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x005c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0061  */
    /* JADX WARN: Code duplicated, block: B:40:0x0065  */
    /* JADX WARN: Code duplicated, block: B:42:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0070  */
    /* JADX WARN: Code duplicated, block: B:47:0x0077  */
    /* JADX WARN: Code duplicated, block: B:49:0x007c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0080  */
    /* JADX WARN: Code duplicated, block: B:53:0x0088  */
    /* JADX WARN: Code duplicated, block: B:54:0x008b  */
    /* JADX WARN: Code duplicated, block: B:58:0x0093  */
    /* JADX WARN: Code duplicated, block: B:60:0x0097  */
    /* JADX WARN: Code duplicated, block: B:62:0x009f  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e5 A[PHI: r4 r6 r25 r26
      0x00e5: PHI (r4v22 int) = (r4v17 int), (r4v24 int) binds: [B:93:0x0100, B:81:0x00e0] A[DONT_GENERATE, DONT_INLINE]
      0x00e5: PHI (r6v12 androidx.compose.ui.Modifier) = (r6v8 androidx.compose.ui.Modifier), (r6v14 androidx.compose.ui.Modifier) binds: [B:93:0x0100, B:81:0x00e0] A[DONT_GENERATE, DONT_INLINE]
      0x00e5: PHI (r25v4 boolean) = (r25v1 boolean), (r25v5 boolean) binds: [B:93:0x0100, B:81:0x00e0] A[DONT_GENERATE, DONT_INLINE]
      0x00e5: PHI (r26v4 androidx.compose.foundation.interaction.MutableInteractionSource) = 
      (r26v1 androidx.compose.foundation.interaction.MutableInteractionSource)
      (r26v5 androidx.compose.foundation.interaction.MutableInteractionSource)
     binds: [B:93:0x0100, B:81:0x00e0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:83:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:94:0x0102  */
    /* JADX WARN: Code duplicated, block: B:97:0x012a  */
    /* JADX WARN: Instruction removed from duplicated block: B:73:0x00c2, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public static final void m9353a(final boolean z2, final Function1 function1, Modifier modifier, boolean z3, MutableInteractionSource mutableInteractionSource, CheckboxColors checkboxColors, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        boolean z4;
        int i7;
        int i8;
        MutableInteractionSource mutableInteractionSource2;
        int i9;
        CheckboxColors checkboxColors2;
        Modifier modifier3;
        boolean z5;
        MutableInteractionSource mutableInteractionSource3;
        int i10;
        int i11;
        CheckboxColors checkboxColorsM9352a;
        Function0 function0;
        final MutableInteractionSource mutableInteractionSource4;
        final CheckboxColors checkboxColors3;
        final boolean z6;
        boolean z7;
        boolean z8;
        Object objMo14909L;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-2118660998);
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
                            checkboxColors2 = checkboxColors;
                            int i13 = composerMo14944y.mo14935p(checkboxColors2) ? 131072 : 65536;
                            i5 |= i13;
                        } else {
                            checkboxColors2 = checkboxColors;
                        }
                        i5 |= i13;
                    } else {
                        checkboxColors2 = checkboxColors;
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
                                i10 = 32;
                                i11 = i5 & (-458753);
                                checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-2118660998, i11, -1, "androidx.compose.material.Checkbox (Checkbox.kt:91)");
                            }
                            ToggleableState toggleableStateM21933a = ToggleableStateKt.m21933a(z2);
                            if (function1 != null) {
                                composerMo14944y.mo14936q(-1450357672);
                                if ((i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == i10) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                z8 = z7 | ((i11 & 14) == 4);
                                objMo14909L = composerMo14944y.mo14909L();
                                if (z8 || objMo14909L == Composer.INSTANCE.m14946a()) {
                                    objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m168175invoke();
                                            return Unit.f175455a;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m168175invoke() {
                                            function1.invoke(Boolean.valueOf(!z2));
                                        }
                                    };
                                    composerMo14944y.mo14902E(objMo14909L);
                                }
                                function0 = (Function0) objMo14909L;
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(-1450319884);
                                composerMo14944y.mo14933n();
                                function0 = null;
                            }
                            m9360h(toggleableStateM21933a, function0, modifier3, z5, mutableInteractionSource3, checkboxColorsM9352a, composerMo14944y, i11 & 524160, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier2 = modifier3;
                            mutableInteractionSource4 = mutableInteractionSource3;
                            checkboxColors3 = checkboxColorsM9352a;
                            z6 = z5;
                        } else {
                            composerMo14944y.mo14930k();
                            if ((i4 & 32) != 0) {
                                i5 &= -458753;
                            }
                            modifier3 = modifier2;
                            z5 = z4;
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        i10 = 32;
                        i11 = i5;
                        checkboxColorsM9352a = checkboxColors2;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2118660998, i11, -1, "androidx.compose.material.Checkbox (Checkbox.kt:91)");
                        }
                        ToggleableState toggleableStateM21933a2 = ToggleableStateKt.m21933a(z2);
                        if (function1 != null) {
                            composerMo14944y.mo14936q(-1450357672);
                            if ((i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == i10) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            z8 = z7 | ((i11 & 14) == 4);
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z8) {
                                objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168175invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168175invoke() {
                                        function1.invoke(Boolean.valueOf(!z2));
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168175invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168175invoke() {
                                        function1.invoke(Boolean.valueOf(!z2));
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            function0 = (Function0) objMo14909L;
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(-1450319884);
                            composerMo14944y.mo14933n();
                            function0 = null;
                        }
                        m9360h(toggleableStateM21933a2, function0, modifier3, z5, mutableInteractionSource3, checkboxColorsM9352a, composerMo14944y, i11 & 524160, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier2 = modifier3;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        checkboxColors3 = checkboxColorsM9352a;
                        z6 = z5;
                    } else {
                        composerMo14944y.mo14930k();
                        z6 = z4;
                        mutableInteractionSource4 = mutableInteractionSource2;
                        checkboxColors3 = checkboxColors2;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier4 = modifier2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9373b(Composer composer2, int i14) {
                                CheckboxKt.m9353a(z2, function1, modifier4, z6, mutableInteractionSource4, checkboxColors3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9373b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                mutableInteractionSource2 = mutableInteractionSource;
                if ((196608 & i3) == 0) {
                    if ((i4 & 32) == 0) {
                        checkboxColors2 = checkboxColors;
                        if (composerMo14944y.mo14935p(checkboxColors2)) {
                        }
                        i5 |= i13;
                    } else {
                        checkboxColors2 = checkboxColors;
                    }
                    i5 |= i13;
                } else {
                    checkboxColors2 = checkboxColors;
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
                            i10 = 32;
                            i11 = i5 & (-458753);
                            checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                        } else {
                            i10 = 32;
                            i11 = i5;
                            checkboxColorsM9352a = checkboxColors2;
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
                            i10 = 32;
                            i11 = i5 & (-458753);
                            checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                        } else {
                            i10 = 32;
                            i11 = i5;
                            checkboxColorsM9352a = checkboxColors2;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-2118660998, i11, -1, "androidx.compose.material.Checkbox (Checkbox.kt:91)");
                    }
                    ToggleableState toggleableStateM21933a3 = ToggleableStateKt.m21933a(z2);
                    if (function1 != null) {
                        composerMo14944y.mo14936q(-1450357672);
                        if ((i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == i10) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z8 = z7 | ((i11 & 14) == 4);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z8) {
                            objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168175invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168175invoke() {
                                    function1.invoke(Boolean.valueOf(!z2));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168175invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168175invoke() {
                                    function1.invoke(Boolean.valueOf(!z2));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function0 = (Function0) objMo14909L;
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(-1450319884);
                        composerMo14944y.mo14933n();
                        function0 = null;
                    }
                    m9360h(toggleableStateM21933a3, function0, modifier3, z5, mutableInteractionSource3, checkboxColorsM9352a, composerMo14944y, i11 & 524160, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier3;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    checkboxColors3 = checkboxColorsM9352a;
                    z6 = z5;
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
                            i10 = 32;
                            i11 = i5 & (-458753);
                            checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                        } else {
                            i10 = 32;
                            i11 = i5;
                            checkboxColorsM9352a = checkboxColors2;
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
                            i10 = 32;
                            i11 = i5 & (-458753);
                            checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                        } else {
                            i10 = 32;
                            i11 = i5;
                            checkboxColorsM9352a = checkboxColors2;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-2118660998, i11, -1, "androidx.compose.material.Checkbox (Checkbox.kt:91)");
                    }
                    ToggleableState toggleableStateM21933a4 = ToggleableStateKt.m21933a(z2);
                    if (function1 != null) {
                        composerMo14944y.mo14936q(-1450357672);
                        if ((i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == i10) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z8 = z7 | ((i11 & 14) == 4);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z8) {
                            objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168175invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168175invoke() {
                                    function1.invoke(Boolean.valueOf(!z2));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168175invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168175invoke() {
                                    function1.invoke(Boolean.valueOf(!z2));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function0 = (Function0) objMo14909L;
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(-1450319884);
                        composerMo14944y.mo14933n();
                        function0 = null;
                    }
                    m9360h(toggleableStateM21933a4, function0, modifier3, z5, mutableInteractionSource3, checkboxColorsM9352a, composerMo14944y, i11 & 524160, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier3;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    checkboxColors3 = checkboxColorsM9352a;
                    z6 = z5;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier5 = modifier2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9373b(Composer composer2, int i14) {
                            CheckboxKt.m9353a(z2, function1, modifier5, z6, mutableInteractionSource4, checkboxColors3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9373b((Composer) obj, ((Number) obj2).intValue());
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
                        checkboxColors2 = checkboxColors;
                        if (composerMo14944y.mo14935p(checkboxColors2)) {
                        }
                        i5 |= i13;
                    } else {
                        checkboxColors2 = checkboxColors;
                    }
                    i5 |= i13;
                } else {
                    checkboxColors2 = checkboxColors;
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
                            i10 = 32;
                            i11 = i5 & (-458753);
                            checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                        } else {
                            i10 = 32;
                            i11 = i5;
                            checkboxColorsM9352a = checkboxColors2;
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
                            i10 = 32;
                            i11 = i5 & (-458753);
                            checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                        } else {
                            i10 = 32;
                            i11 = i5;
                            checkboxColorsM9352a = checkboxColors2;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-2118660998, i11, -1, "androidx.compose.material.Checkbox (Checkbox.kt:91)");
                    }
                    ToggleableState toggleableStateM21933a5 = ToggleableStateKt.m21933a(z2);
                    if (function1 != null) {
                        composerMo14944y.mo14936q(-1450357672);
                        if ((i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == i10) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z8 = z7 | ((i11 & 14) == 4);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z8) {
                            objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168175invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168175invoke() {
                                    function1.invoke(Boolean.valueOf(!z2));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168175invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168175invoke() {
                                    function1.invoke(Boolean.valueOf(!z2));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function0 = (Function0) objMo14909L;
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(-1450319884);
                        composerMo14944y.mo14933n();
                        function0 = null;
                    }
                    m9360h(toggleableStateM21933a5, function0, modifier3, z5, mutableInteractionSource3, checkboxColorsM9352a, composerMo14944y, i11 & 524160, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier3;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    checkboxColors3 = checkboxColorsM9352a;
                    z6 = z5;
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
                            i10 = 32;
                            i11 = i5 & (-458753);
                            checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                        } else {
                            i10 = 32;
                            i11 = i5;
                            checkboxColorsM9352a = checkboxColors2;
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
                            i10 = 32;
                            i11 = i5 & (-458753);
                            checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                        } else {
                            i10 = 32;
                            i11 = i5;
                            checkboxColorsM9352a = checkboxColors2;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-2118660998, i11, -1, "androidx.compose.material.Checkbox (Checkbox.kt:91)");
                    }
                    ToggleableState toggleableStateM21933a6 = ToggleableStateKt.m21933a(z2);
                    if (function1 != null) {
                        composerMo14944y.mo14936q(-1450357672);
                        if ((i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == i10) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z8 = z7 | ((i11 & 14) == 4);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z8) {
                            objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168175invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168175invoke() {
                                    function1.invoke(Boolean.valueOf(!z2));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168175invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168175invoke() {
                                    function1.invoke(Boolean.valueOf(!z2));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function0 = (Function0) objMo14909L;
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(-1450319884);
                        composerMo14944y.mo14933n();
                        function0 = null;
                    }
                    m9360h(toggleableStateM21933a6, function0, modifier3, z5, mutableInteractionSource3, checkboxColorsM9352a, composerMo14944y, i11 & 524160, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier3;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    checkboxColors3 = checkboxColorsM9352a;
                    z6 = z5;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier6 = modifier2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9373b(Composer composer2, int i14) {
                            CheckboxKt.m9353a(z2, function1, modifier6, z6, mutableInteractionSource4, checkboxColors3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9373b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    checkboxColors2 = checkboxColors;
                    if (composerMo14944y.mo14935p(checkboxColors2)) {
                    }
                    i5 |= i13;
                } else {
                    checkboxColors2 = checkboxColors;
                }
                i5 |= i13;
            } else {
                checkboxColors2 = checkboxColors;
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
                        i10 = 32;
                        i11 = i5 & (-458753);
                        checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                    } else {
                        i10 = 32;
                        i11 = i5;
                        checkboxColorsM9352a = checkboxColors2;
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
                        i10 = 32;
                        i11 = i5 & (-458753);
                        checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                    } else {
                        i10 = 32;
                        i11 = i5;
                        checkboxColorsM9352a = checkboxColors2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-2118660998, i11, -1, "androidx.compose.material.Checkbox (Checkbox.kt:91)");
                }
                ToggleableState toggleableStateM21933a7 = ToggleableStateKt.m21933a(z2);
                if (function1 != null) {
                    composerMo14944y.mo14936q(-1450357672);
                    if ((i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == i10) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z7 | ((i11 & 14) == 4);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z8) {
                        objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168175invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168175invoke() {
                                function1.invoke(Boolean.valueOf(!z2));
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168175invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168175invoke() {
                                function1.invoke(Boolean.valueOf(!z2));
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    function0 = (Function0) objMo14909L;
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(-1450319884);
                    composerMo14944y.mo14933n();
                    function0 = null;
                }
                m9360h(toggleableStateM21933a7, function0, modifier3, z5, mutableInteractionSource3, checkboxColorsM9352a, composerMo14944y, i11 & 524160, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier3;
                mutableInteractionSource4 = mutableInteractionSource3;
                checkboxColors3 = checkboxColorsM9352a;
                z6 = z5;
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
                        i10 = 32;
                        i11 = i5 & (-458753);
                        checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                    } else {
                        i10 = 32;
                        i11 = i5;
                        checkboxColorsM9352a = checkboxColors2;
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
                        i10 = 32;
                        i11 = i5 & (-458753);
                        checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                    } else {
                        i10 = 32;
                        i11 = i5;
                        checkboxColorsM9352a = checkboxColors2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-2118660998, i11, -1, "androidx.compose.material.Checkbox (Checkbox.kt:91)");
                }
                ToggleableState toggleableStateM21933a8 = ToggleableStateKt.m21933a(z2);
                if (function1 != null) {
                    composerMo14944y.mo14936q(-1450357672);
                    if ((i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == i10) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z7 | ((i11 & 14) == 4);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z8) {
                        objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168175invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168175invoke() {
                                function1.invoke(Boolean.valueOf(!z2));
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168175invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168175invoke() {
                                function1.invoke(Boolean.valueOf(!z2));
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    function0 = (Function0) objMo14909L;
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(-1450319884);
                    composerMo14944y.mo14933n();
                    function0 = null;
                }
                m9360h(toggleableStateM21933a8, function0, modifier3, z5, mutableInteractionSource3, checkboxColorsM9352a, composerMo14944y, i11 & 524160, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier3;
                mutableInteractionSource4 = mutableInteractionSource3;
                checkboxColors3 = checkboxColorsM9352a;
                z6 = z5;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier7 = modifier2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9373b(Composer composer2, int i14) {
                        CheckboxKt.m9353a(z2, function1, modifier7, z6, mutableInteractionSource4, checkboxColors3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9373b((Composer) obj, ((Number) obj2).intValue());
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
                        checkboxColors2 = checkboxColors;
                        if (composerMo14944y.mo14935p(checkboxColors2)) {
                        }
                        i5 |= i13;
                    } else {
                        checkboxColors2 = checkboxColors;
                    }
                    i5 |= i13;
                } else {
                    checkboxColors2 = checkboxColors;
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
                            i10 = 32;
                            i11 = i5 & (-458753);
                            checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                        } else {
                            i10 = 32;
                            i11 = i5;
                            checkboxColorsM9352a = checkboxColors2;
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
                            i10 = 32;
                            i11 = i5 & (-458753);
                            checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                        } else {
                            i10 = 32;
                            i11 = i5;
                            checkboxColorsM9352a = checkboxColors2;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-2118660998, i11, -1, "androidx.compose.material.Checkbox (Checkbox.kt:91)");
                    }
                    ToggleableState toggleableStateM21933a9 = ToggleableStateKt.m21933a(z2);
                    if (function1 != null) {
                        composerMo14944y.mo14936q(-1450357672);
                        if ((i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == i10) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z8 = z7 | ((i11 & 14) == 4);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z8) {
                            objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168175invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168175invoke() {
                                    function1.invoke(Boolean.valueOf(!z2));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168175invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168175invoke() {
                                    function1.invoke(Boolean.valueOf(!z2));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function0 = (Function0) objMo14909L;
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(-1450319884);
                        composerMo14944y.mo14933n();
                        function0 = null;
                    }
                    m9360h(toggleableStateM21933a9, function0, modifier3, z5, mutableInteractionSource3, checkboxColorsM9352a, composerMo14944y, i11 & 524160, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier3;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    checkboxColors3 = checkboxColorsM9352a;
                    z6 = z5;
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
                            i10 = 32;
                            i11 = i5 & (-458753);
                            checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                        } else {
                            i10 = 32;
                            i11 = i5;
                            checkboxColorsM9352a = checkboxColors2;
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
                            i10 = 32;
                            i11 = i5 & (-458753);
                            checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                        } else {
                            i10 = 32;
                            i11 = i5;
                            checkboxColorsM9352a = checkboxColors2;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-2118660998, i11, -1, "androidx.compose.material.Checkbox (Checkbox.kt:91)");
                    }
                    ToggleableState toggleableStateM21933a10 = ToggleableStateKt.m21933a(z2);
                    if (function1 != null) {
                        composerMo14944y.mo14936q(-1450357672);
                        if ((i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == i10) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z8 = z7 | ((i11 & 14) == 4);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z8) {
                            objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168175invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168175invoke() {
                                    function1.invoke(Boolean.valueOf(!z2));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168175invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168175invoke() {
                                    function1.invoke(Boolean.valueOf(!z2));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function0 = (Function0) objMo14909L;
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(-1450319884);
                        composerMo14944y.mo14933n();
                        function0 = null;
                    }
                    m9360h(toggleableStateM21933a10, function0, modifier3, z5, mutableInteractionSource3, checkboxColorsM9352a, composerMo14944y, i11 & 524160, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier3;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    checkboxColors3 = checkboxColorsM9352a;
                    z6 = z5;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier8 = modifier2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9373b(Composer composer2, int i14) {
                            CheckboxKt.m9353a(z2, function1, modifier8, z6, mutableInteractionSource4, checkboxColors3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9373b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    checkboxColors2 = checkboxColors;
                    if (composerMo14944y.mo14935p(checkboxColors2)) {
                    }
                    i5 |= i13;
                } else {
                    checkboxColors2 = checkboxColors;
                }
                i5 |= i13;
            } else {
                checkboxColors2 = checkboxColors;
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
                        i10 = 32;
                        i11 = i5 & (-458753);
                        checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                    } else {
                        i10 = 32;
                        i11 = i5;
                        checkboxColorsM9352a = checkboxColors2;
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
                        i10 = 32;
                        i11 = i5 & (-458753);
                        checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                    } else {
                        i10 = 32;
                        i11 = i5;
                        checkboxColorsM9352a = checkboxColors2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-2118660998, i11, -1, "androidx.compose.material.Checkbox (Checkbox.kt:91)");
                }
                ToggleableState toggleableStateM21933a11 = ToggleableStateKt.m21933a(z2);
                if (function1 != null) {
                    composerMo14944y.mo14936q(-1450357672);
                    if ((i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == i10) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z7 | ((i11 & 14) == 4);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z8) {
                        objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168175invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168175invoke() {
                                function1.invoke(Boolean.valueOf(!z2));
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168175invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168175invoke() {
                                function1.invoke(Boolean.valueOf(!z2));
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    function0 = (Function0) objMo14909L;
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(-1450319884);
                    composerMo14944y.mo14933n();
                    function0 = null;
                }
                m9360h(toggleableStateM21933a11, function0, modifier3, z5, mutableInteractionSource3, checkboxColorsM9352a, composerMo14944y, i11 & 524160, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier3;
                mutableInteractionSource4 = mutableInteractionSource3;
                checkboxColors3 = checkboxColorsM9352a;
                z6 = z5;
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
                        i10 = 32;
                        i11 = i5 & (-458753);
                        checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                    } else {
                        i10 = 32;
                        i11 = i5;
                        checkboxColorsM9352a = checkboxColors2;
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
                        i10 = 32;
                        i11 = i5 & (-458753);
                        checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                    } else {
                        i10 = 32;
                        i11 = i5;
                        checkboxColorsM9352a = checkboxColors2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-2118660998, i11, -1, "androidx.compose.material.Checkbox (Checkbox.kt:91)");
                }
                ToggleableState toggleableStateM21933a12 = ToggleableStateKt.m21933a(z2);
                if (function1 != null) {
                    composerMo14944y.mo14936q(-1450357672);
                    if ((i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == i10) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z7 | ((i11 & 14) == 4);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z8) {
                        objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168175invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168175invoke() {
                                function1.invoke(Boolean.valueOf(!z2));
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168175invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168175invoke() {
                                function1.invoke(Boolean.valueOf(!z2));
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    function0 = (Function0) objMo14909L;
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(-1450319884);
                    composerMo14944y.mo14933n();
                    function0 = null;
                }
                m9360h(toggleableStateM21933a12, function0, modifier3, z5, mutableInteractionSource3, checkboxColorsM9352a, composerMo14944y, i11 & 524160, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier3;
                mutableInteractionSource4 = mutableInteractionSource3;
                checkboxColors3 = checkboxColorsM9352a;
                z6 = z5;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier9 = modifier2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9373b(Composer composer2, int i14) {
                        CheckboxKt.m9353a(z2, function1, modifier9, z6, mutableInteractionSource4, checkboxColors3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9373b((Composer) obj, ((Number) obj2).intValue());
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
                    checkboxColors2 = checkboxColors;
                    if (composerMo14944y.mo14935p(checkboxColors2)) {
                    }
                    i5 |= i13;
                } else {
                    checkboxColors2 = checkboxColors;
                }
                i5 |= i13;
            } else {
                checkboxColors2 = checkboxColors;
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
                        i10 = 32;
                        i11 = i5 & (-458753);
                        checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                    } else {
                        i10 = 32;
                        i11 = i5;
                        checkboxColorsM9352a = checkboxColors2;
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
                        i10 = 32;
                        i11 = i5 & (-458753);
                        checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                    } else {
                        i10 = 32;
                        i11 = i5;
                        checkboxColorsM9352a = checkboxColors2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-2118660998, i11, -1, "androidx.compose.material.Checkbox (Checkbox.kt:91)");
                }
                ToggleableState toggleableStateM21933a13 = ToggleableStateKt.m21933a(z2);
                if (function1 != null) {
                    composerMo14944y.mo14936q(-1450357672);
                    if ((i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == i10) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z7 | ((i11 & 14) == 4);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z8) {
                        objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168175invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168175invoke() {
                                function1.invoke(Boolean.valueOf(!z2));
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168175invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168175invoke() {
                                function1.invoke(Boolean.valueOf(!z2));
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    function0 = (Function0) objMo14909L;
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(-1450319884);
                    composerMo14944y.mo14933n();
                    function0 = null;
                }
                m9360h(toggleableStateM21933a13, function0, modifier3, z5, mutableInteractionSource3, checkboxColorsM9352a, composerMo14944y, i11 & 524160, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier3;
                mutableInteractionSource4 = mutableInteractionSource3;
                checkboxColors3 = checkboxColorsM9352a;
                z6 = z5;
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
                        i10 = 32;
                        i11 = i5 & (-458753);
                        checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                    } else {
                        i10 = 32;
                        i11 = i5;
                        checkboxColorsM9352a = checkboxColors2;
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
                        i10 = 32;
                        i11 = i5 & (-458753);
                        checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                    } else {
                        i10 = 32;
                        i11 = i5;
                        checkboxColorsM9352a = checkboxColors2;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-2118660998, i11, -1, "androidx.compose.material.Checkbox (Checkbox.kt:91)");
                }
                ToggleableState toggleableStateM21933a14 = ToggleableStateKt.m21933a(z2);
                if (function1 != null) {
                    composerMo14944y.mo14936q(-1450357672);
                    if ((i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == i10) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z7 | ((i11 & 14) == 4);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z8) {
                        objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168175invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168175invoke() {
                                function1.invoke(Boolean.valueOf(!z2));
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168175invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168175invoke() {
                                function1.invoke(Boolean.valueOf(!z2));
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    function0 = (Function0) objMo14909L;
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(-1450319884);
                    composerMo14944y.mo14933n();
                    function0 = null;
                }
                m9360h(toggleableStateM21933a14, function0, modifier3, z5, mutableInteractionSource3, checkboxColorsM9352a, composerMo14944y, i11 & 524160, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier3;
                mutableInteractionSource4 = mutableInteractionSource3;
                checkboxColors3 = checkboxColorsM9352a;
                z6 = z5;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier10 = modifier2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9373b(Composer composer2, int i14) {
                        CheckboxKt.m9353a(z2, function1, modifier10, z6, mutableInteractionSource4, checkboxColors3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9373b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        mutableInteractionSource2 = mutableInteractionSource;
        if ((196608 & i3) == 0) {
            if ((i4 & 32) == 0) {
                checkboxColors2 = checkboxColors;
                if (composerMo14944y.mo14935p(checkboxColors2)) {
                }
                i5 |= i13;
            } else {
                checkboxColors2 = checkboxColors;
            }
            i5 |= i13;
        } else {
            checkboxColors2 = checkboxColors;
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
                    i10 = 32;
                    i11 = i5 & (-458753);
                    checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                } else {
                    i10 = 32;
                    i11 = i5;
                    checkboxColorsM9352a = checkboxColors2;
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
                    i10 = 32;
                    i11 = i5 & (-458753);
                    checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                } else {
                    i10 = 32;
                    i11 = i5;
                    checkboxColorsM9352a = checkboxColors2;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-2118660998, i11, -1, "androidx.compose.material.Checkbox (Checkbox.kt:91)");
            }
            ToggleableState toggleableStateM21933a15 = ToggleableStateKt.m21933a(z2);
            if (function1 != null) {
                composerMo14944y.mo14936q(-1450357672);
                if ((i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == i10) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z7 | ((i11 & 14) == 4);
                objMo14909L = composerMo14944y.mo14909L();
                if (z8) {
                    objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168175invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168175invoke() {
                            function1.invoke(Boolean.valueOf(!z2));
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168175invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168175invoke() {
                            function1.invoke(Boolean.valueOf(!z2));
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                function0 = (Function0) objMo14909L;
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(-1450319884);
                composerMo14944y.mo14933n();
                function0 = null;
            }
            m9360h(toggleableStateM21933a15, function0, modifier3, z5, mutableInteractionSource3, checkboxColorsM9352a, composerMo14944y, i11 & 524160, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier2 = modifier3;
            mutableInteractionSource4 = mutableInteractionSource3;
            checkboxColors3 = checkboxColorsM9352a;
            z6 = z5;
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
                    i10 = 32;
                    i11 = i5 & (-458753);
                    checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                } else {
                    i10 = 32;
                    i11 = i5;
                    checkboxColorsM9352a = checkboxColors2;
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
                    i10 = 32;
                    i11 = i5 & (-458753);
                    checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                } else {
                    i10 = 32;
                    i11 = i5;
                    checkboxColorsM9352a = checkboxColors2;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-2118660998, i11, -1, "androidx.compose.material.Checkbox (Checkbox.kt:91)");
            }
            ToggleableState toggleableStateM21933a16 = ToggleableStateKt.m21933a(z2);
            if (function1 != null) {
                composerMo14944y.mo14936q(-1450357672);
                if ((i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == i10) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z7 | ((i11 & 14) == 4);
                objMo14909L = composerMo14944y.mo14909L();
                if (z8) {
                    objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168175invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168175invoke() {
                            function1.invoke(Boolean.valueOf(!z2));
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168175invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168175invoke() {
                            function1.invoke(Boolean.valueOf(!z2));
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                function0 = (Function0) objMo14909L;
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(-1450319884);
                composerMo14944y.mo14933n();
                function0 = null;
            }
            m9360h(toggleableStateM21933a16, function0, modifier3, z5, mutableInteractionSource3, checkboxColorsM9352a, composerMo14944y, i11 & 524160, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier2 = modifier3;
            mutableInteractionSource4 = mutableInteractionSource3;
            checkboxColors3 = checkboxColorsM9352a;
            z6 = z5;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier11 = modifier2;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.CheckboxKt$Checkbox$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9373b(Composer composer2, int i14) {
                    CheckboxKt.m9353a(z2, function1, modifier11, z6, mutableInteractionSource4, checkboxColors3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9373b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:102:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:107:0x023e  */
    /* JADX WARN: Code duplicated, block: B:110:0x025d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0100  */
    /* JADX WARN: Code duplicated, block: B:72:0x014c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0167  */
    /* JADX WARN: Code duplicated, block: B:85:0x016f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0188  */
    /* JADX WARN: Code duplicated, block: B:94:0x0199  */
    /* JADX WARN: Code duplicated, block: B:95:0x019c  */
    /* JADX WARN: Code duplicated, block: B:99:0x01a8  */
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
    public static final void m9354b(final boolean z2, final ToggleableState toggleableState, final Modifier modifier, final CheckboxColors checkboxColors, Composer composer, final int i3) {
        int i4;
        float f3;
        float f4;
        final State stateM3661d;
        int i5;
        int i6;
        float f5;
        int i7;
        final State stateM3661d2;
        Object objMo14909L;
        Composer.Companion companion;
        final CheckDrawingCache checkDrawingCache;
        final State stateMo9349a;
        final State stateMo9350b;
        final State stateMo9351c;
        boolean zMo14935p;
        Object objMo14909L2;
        Composer composerMo14944y = composer.mo14944y(-2118895727);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14938s(z2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14935p(toggleableState) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14935p(modifier) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerMo14944y.mo14935p(checkboxColors) ? C13781a.f101803n : 1024;
        }
        int i8 = i4;
        if ((i8 & 1171) == 1170 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-2118895727, i8, -1, "androidx.compose.material.CheckboxImpl (Checkbox.kt:262)");
            }
            int i9 = i8 >> 3;
            int i10 = i9 & 14;
            Transition transitionM3665h = TransitionKt.m3665h(toggleableState, null, composerMo14944y, i10, 2);
            CheckboxKt$CheckboxImpl$checkDrawFraction$2 checkboxKt$CheckboxImpl$checkDrawFraction$2 = new Function3<Transition.Segment<ToggleableState>, Composer, Integer, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.material.CheckboxKt$CheckboxImpl$checkDrawFraction$2
                /* JADX INFO: renamed from: b */
                public final FiniteAnimationSpec m9377b(Transition.Segment segment, Composer composer2, int i11) {
                    FiniteAnimationSpec finiteAnimationSpecM3253i;
                    composer2.mo14936q(-1707702900);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1707702900, i11, -1, "androidx.compose.material.CheckboxImpl.<anonymous> (Checkbox.kt:266)");
                    }
                    Object initialState = segment.getInitialState();
                    ToggleableState toggleableState2 = ToggleableState.Off;
                    if (initialState == toggleableState2) {
                        finiteAnimationSpecM3253i = AnimationSpecKt.m3258n(100, 0, null, 6, null);
                    } else {
                        finiteAnimationSpecM3253i = segment.getTargetState() == toggleableState2 ? AnimationSpecKt.m3253i(100) : AnimationSpecKt.m3256l(0.0f, 0.0f, null, 7, null);
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer2.mo14933n();
                    return finiteAnimationSpecM3253i;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m9377b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            };
            FloatCompanionObject floatCompanionObject = FloatCompanionObject.f175956a;
            TwoWayConverter twoWayConverterM3696i = VectorConvertersKt.m3696i(floatCompanionObject);
            ToggleableState toggleableState2 = (ToggleableState) transitionM3665h.m3604i();
            composerMo14944y.mo14936q(-1798345588);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1798345588, 0, -1, "androidx.compose.material.CheckboxImpl.<anonymous> (Checkbox.kt:273)");
            }
            int[] iArr = WhenMappings.f12697a;
            int i11 = iArr[toggleableState2.ordinal()];
            float f6 = 0.0f;
            if (i11 == 1) {
                f3 = 1.0f;
            } else if (i11 != 2) {
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            Float fValueOf = Float.valueOf(f3);
            ToggleableState toggleableState3 = (ToggleableState) transitionM3665h.m3612q();
            composerMo14944y.mo14936q(-1798345588);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1798345588, 0, -1, "androidx.compose.material.CheckboxImpl.<anonymous> (Checkbox.kt:273)");
            }
            int i12 = iArr[toggleableState3.ordinal()];
            if (i12 != 1) {
                if (i12 == 2) {
                    f4 = 0.0f;
                } else if (i12 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composerMo14944y.mo14933n();
                stateM3661d = TransitionKt.m3661d(transitionM3665h, fValueOf, Float.valueOf(f4), (FiniteAnimationSpec) checkboxKt$CheckboxImpl$checkDrawFraction$2.invoke(transitionM3665h.m3610o(), composerMo14944y, 0), twoWayConverterM3696i, "FloatAnimation", composerMo14944y, 0);
                CheckboxKt$CheckboxImpl$checkCenterGravitationShiftFraction$2 checkboxKt$CheckboxImpl$checkCenterGravitationShiftFraction$2 = new Function3<Transition.Segment<ToggleableState>, Composer, Integer, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.material.CheckboxKt$CheckboxImpl$checkCenterGravitationShiftFraction$2
                    /* JADX INFO: renamed from: b */
                    public final FiniteAnimationSpec m9376b(Transition.Segment segment, Composer composer2, int i13) {
                        FiniteAnimationSpec finiteAnimationSpecM3253i;
                        composer2.mo14936q(1075283605);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1075283605, i13, -1, "androidx.compose.material.CheckboxImpl.<anonymous> (Checkbox.kt:282)");
                        }
                        Object initialState = segment.getInitialState();
                        ToggleableState toggleableState4 = ToggleableState.Off;
                        if (initialState == toggleableState4) {
                            finiteAnimationSpecM3253i = AnimationSpecKt.m3254j(0, 1, null);
                        } else {
                            finiteAnimationSpecM3253i = segment.getTargetState() == toggleableState4 ? AnimationSpecKt.m3253i(100) : AnimationSpecKt.m3258n(100, 0, null, 6, null);
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        composer2.mo14933n();
                        return finiteAnimationSpecM3253i;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return m9376b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                    }
                };
                TwoWayConverter twoWayConverterM3696i2 = VectorConvertersKt.m3696i(floatCompanionObject);
                ToggleableState toggleableState4 = (ToggleableState) transitionM3665h.m3604i();
                composerMo14944y.mo14936q(-2098942571);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-2098942571, 0, -1, "androidx.compose.material.CheckboxImpl.<anonymous> (Checkbox.kt:289)");
                }
                i5 = iArr[toggleableState4.ordinal()];
                if (i5 != 1 || i5 == 2) {
                    i6 = 3;
                    f5 = 0.0f;
                } else {
                    i6 = 3;
                    if (i5 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    f5 = 1.0f;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composerMo14944y.mo14933n();
                Float fValueOf2 = Float.valueOf(f5);
                ToggleableState toggleableState5 = (ToggleableState) transitionM3665h.m3612q();
                composerMo14944y.mo14936q(-2098942571);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-2098942571, 0, -1, "androidx.compose.material.CheckboxImpl.<anonymous> (Checkbox.kt:289)");
                }
                i7 = iArr[toggleableState5.ordinal()];
                if (i7 != 1 && i7 != 2) {
                    if (i7 == i6) {
                        throw new NoWhenBranchMatchedException();
                    }
                    f6 = 1.0f;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composerMo14944y.mo14933n();
                stateM3661d2 = TransitionKt.m3661d(transitionM3665h, fValueOf2, Float.valueOf(f6), (FiniteAnimationSpec) checkboxKt$CheckboxImpl$checkCenterGravitationShiftFraction$2.invoke(transitionM3665h.m3610o(), composerMo14944y, 0), twoWayConverterM3696i2, "FloatAnimation", composerMo14944y, 0);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = new CheckDrawingCache(null, null, null, 7, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                checkDrawingCache = (CheckDrawingCache) objMo14909L;
                stateMo9349a = checkboxColors.mo9349a(toggleableState, composerMo14944y, i10 | ((i8 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                int i13 = (i9 & 896) | (i8 & WebSocketProtocol.PAYLOAD_SHORT);
                stateMo9350b = checkboxColors.mo9350b(z2, toggleableState, composerMo14944y, i13);
                stateMo9351c = checkboxColors.mo9351c(z2, toggleableState, composerMo14944y, i13);
                Modifier modifierM5469o = SizeKt.m5469o(SizeKt.m5452E(modifier, Alignment.INSTANCE.m16913e(), false, 2, null), f12663c);
                zMo14935p = composerMo14944y.mo14935p(stateMo9350b) | composerMo14944y.mo14935p(stateMo9351c) | composerMo14944y.mo14935p(stateMo9349a) | composerMo14944y.mo14935p(stateM3661d) | composerMo14944y.mo14935p(stateM3661d2);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p || objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.CheckboxKt$CheckboxImpl$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9374b(DrawScope drawScope) {
                            float fFloor = (float) Math.floor(drawScope.mo4383D1(CheckboxKt.f12664d));
                            CheckboxKt.m9371s(drawScope, CheckboxKt.m9358f(stateMo9350b), CheckboxKt.m9359g(stateMo9351c), drawScope.mo4383D1(CheckboxKt.f12665e), fFloor);
                            CheckboxKt.m9372t(drawScope, CheckboxKt.m9357e(stateMo9349a), CheckboxKt.m9355c(stateM3661d), CheckboxKt.m9356d(stateM3661d2), fFloor, checkDrawingCache);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m9374b((DrawScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                CanvasKt.m3938b(modifierM5469o, (Function1) objMo14909L2, composerMo14944y, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }
            f4 = 1.0f;
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            stateM3661d = TransitionKt.m3661d(transitionM3665h, fValueOf, Float.valueOf(f4), (FiniteAnimationSpec) checkboxKt$CheckboxImpl$checkDrawFraction$2.invoke(transitionM3665h.m3610o(), composerMo14944y, 0), twoWayConverterM3696i, "FloatAnimation", composerMo14944y, 0);
            CheckboxKt$CheckboxImpl$checkCenterGravitationShiftFraction$2 checkboxKt$CheckboxImpl$checkCenterGravitationShiftFraction$3 = new Function3<Transition.Segment<ToggleableState>, Composer, Integer, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.material.CheckboxKt$CheckboxImpl$checkCenterGravitationShiftFraction$2
                /* JADX INFO: renamed from: b */
                public final FiniteAnimationSpec m9376b(Transition.Segment segment, Composer composer2, int i14) {
                    FiniteAnimationSpec finiteAnimationSpecM3253i;
                    composer2.mo14936q(1075283605);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1075283605, i14, -1, "androidx.compose.material.CheckboxImpl.<anonymous> (Checkbox.kt:282)");
                    }
                    Object initialState = segment.getInitialState();
                    ToggleableState toggleableState6 = ToggleableState.Off;
                    if (initialState == toggleableState6) {
                        finiteAnimationSpecM3253i = AnimationSpecKt.m3254j(0, 1, null);
                    } else {
                        finiteAnimationSpecM3253i = segment.getTargetState() == toggleableState6 ? AnimationSpecKt.m3253i(100) : AnimationSpecKt.m3258n(100, 0, null, 6, null);
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer2.mo14933n();
                    return finiteAnimationSpecM3253i;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m9376b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            };
            TwoWayConverter twoWayConverterM3696i3 = VectorConvertersKt.m3696i(floatCompanionObject);
            ToggleableState toggleableState6 = (ToggleableState) transitionM3665h.m3604i();
            composerMo14944y.mo14936q(-2098942571);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-2098942571, 0, -1, "androidx.compose.material.CheckboxImpl.<anonymous> (Checkbox.kt:289)");
            }
            i5 = iArr[toggleableState6.ordinal()];
            if (i5 != 1) {
                i6 = 3;
                f5 = 0.0f;
            } else {
                i6 = 3;
                f5 = 0.0f;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            Float fValueOf3 = Float.valueOf(f5);
            ToggleableState toggleableState7 = (ToggleableState) transitionM3665h.m3612q();
            composerMo14944y.mo14936q(-2098942571);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-2098942571, 0, -1, "androidx.compose.material.CheckboxImpl.<anonymous> (Checkbox.kt:289)");
            }
            i7 = iArr[toggleableState7.ordinal()];
            if (i7 != 1) {
                if (i7 == i6) {
                    throw new NoWhenBranchMatchedException();
                }
                f6 = 1.0f;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            stateM3661d2 = TransitionKt.m3661d(transitionM3665h, fValueOf3, Float.valueOf(f6), (FiniteAnimationSpec) checkboxKt$CheckboxImpl$checkCenterGravitationShiftFraction$3.invoke(transitionM3665h.m3610o(), composerMo14944y, 0), twoWayConverterM3696i3, "FloatAnimation", composerMo14944y, 0);
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = new CheckDrawingCache(null, null, null, 7, null);
                composerMo14944y.mo14902E(objMo14909L);
            }
            checkDrawingCache = (CheckDrawingCache) objMo14909L;
            stateMo9349a = checkboxColors.mo9349a(toggleableState, composerMo14944y, i10 | ((i8 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
            int i14 = (i9 & 896) | (i8 & WebSocketProtocol.PAYLOAD_SHORT);
            stateMo9350b = checkboxColors.mo9350b(z2, toggleableState, composerMo14944y, i14);
            stateMo9351c = checkboxColors.mo9351c(z2, toggleableState, composerMo14944y, i14);
            Modifier modifierM5469o2 = SizeKt.m5469o(SizeKt.m5452E(modifier, Alignment.INSTANCE.m16913e(), false, 2, null), f12663c);
            zMo14935p = composerMo14944y.mo14935p(stateMo9350b) | composerMo14944y.mo14935p(stateMo9351c) | composerMo14944y.mo14935p(stateMo9349a) | composerMo14944y.mo14935p(stateM3661d) | composerMo14944y.mo14935p(stateM3661d2);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.CheckboxKt$CheckboxImpl$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9374b(DrawScope drawScope) {
                        float fFloor = (float) Math.floor(drawScope.mo4383D1(CheckboxKt.f12664d));
                        CheckboxKt.m9371s(drawScope, CheckboxKt.m9358f(stateMo9350b), CheckboxKt.m9359g(stateMo9351c), drawScope.mo4383D1(CheckboxKt.f12665e), fFloor);
                        CheckboxKt.m9372t(drawScope, CheckboxKt.m9357e(stateMo9349a), CheckboxKt.m9355c(stateM3661d), CheckboxKt.m9356d(stateM3661d2), fFloor, checkDrawingCache);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9374b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material.CheckboxKt$CheckboxImpl$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9374b(DrawScope drawScope) {
                        float fFloor = (float) Math.floor(drawScope.mo4383D1(CheckboxKt.f12664d));
                        CheckboxKt.m9371s(drawScope, CheckboxKt.m9358f(stateMo9350b), CheckboxKt.m9359g(stateMo9351c), drawScope.mo4383D1(CheckboxKt.f12665e), fFloor);
                        CheckboxKt.m9372t(drawScope, CheckboxKt.m9357e(stateMo9349a), CheckboxKt.m9355c(stateM3661d), CheckboxKt.m9356d(stateM3661d2), fFloor, checkDrawingCache);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m9374b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            CanvasKt.m3938b(modifierM5469o2, (Function1) objMo14909L2, composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.CheckboxKt$CheckboxImpl$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9375b(Composer composer2, int i15) {
                    CheckboxKt.m9354b(z2, toggleableState, modifier, checkboxColors, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9375b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final float m9355c(State state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final float m9356d(State state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final long m9357e(State state) {
        return ((Color) state.getValue()).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final long m9358f(State state) {
        return ((Color) state.getValue()).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final long m9359g(State state) {
        return ((Color) state.getValue()).getValue();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0135  */
    /* JADX WARN: Code duplicated, block: B:101:0x0169  */
    /* JADX WARN: Code duplicated, block: B:103:0x0179  */
    /* JADX WARN: Code duplicated, block: B:104:0x0180  */
    /* JADX WARN: Code duplicated, block: B:107:0x01af  */
    /* JADX WARN: Code duplicated, block: B:111:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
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
    /* JADX WARN: Code duplicated, block: B:69:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:95:0x011d  */
    /* JADX WARN: Code duplicated, block: B:98:0x012d  */
    /* JADX INFO: renamed from: h */
    public static final void m9360h(final ToggleableState toggleableState, final Function0 function0, Modifier modifier, boolean z2, MutableInteractionSource mutableInteractionSource, CheckboxColors checkboxColors, Composer composer, final int i3, final int i4) {
        int i5;
        final Modifier modifier2;
        int i6;
        boolean z3;
        int i7;
        int i8;
        MutableInteractionSource mutableInteractionSource2;
        int i9;
        CheckboxColors checkboxColors2;
        Modifier modifier3;
        boolean z4;
        MutableInteractionSource mutableInteractionSource3;
        CheckboxColors checkboxColorsM9352a;
        int i10;
        Modifier modifier4;
        Composer composer2;
        Modifier modifierM6847e;
        Modifier modifierM9728c;
        final boolean z5;
        final MutableInteractionSource mutableInteractionSource4;
        final CheckboxColors checkboxColors3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(2031255194);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(toggleableState) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(function0) ? 32 : 16;
        }
        int i11 = i4 & 4;
        if (i11 == 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 256 : 128;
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
                            checkboxColors2 = checkboxColors;
                            int i12 = composerMo14944y.mo14935p(checkboxColors2) ? 131072 : 65536;
                            i5 |= i12;
                        } else {
                            checkboxColors2 = checkboxColors;
                        }
                        i5 |= i12;
                    } else {
                        checkboxColors2 = checkboxColors;
                    }
                    if ((74899 & i5) == 74898 || !composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i11 != 0) {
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
                                mutableInteractionSource3 = null;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource2;
                            }
                            if ((i4 & 32) != 0) {
                                i5 &= -458753;
                                checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                            } else {
                                checkboxColorsM9352a = checkboxColors2;
                            }
                            i10 = i5;
                            modifier4 = modifier3;
                        } else {
                            composerMo14944y.mo14930k();
                            if ((i4 & 32) != 0) {
                                i5 &= -458753;
                            }
                            modifier4 = modifier2;
                            z4 = z3;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            checkboxColorsM9352a = checkboxColors2;
                            i10 = i5;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2031255194, i10, -1, "androidx.compose.material.TriStateCheckbox (Checkbox.kt:137)");
                        }
                        if (function0 != null) {
                            composerMo14944y.mo14936q(1923882473);
                            composer2 = composerMo14944y;
                            modifierM6847e = ToggleableKt.m6847e(Modifier.INSTANCE, toggleableState, mutableInteractionSource3, RippleKt.m9987f(false, f12661a, 0L, composerMo14944y, 54, 4), z4, Role.m21687h(Role.INSTANCE.m21695b()), function0);
                            composer2.mo14933n();
                        } else {
                            composer2 = composerMo14944y;
                            composer2.mo14936q(1924298803);
                            composer2.mo14933n();
                            modifierM6847e = Modifier.INSTANCE;
                        }
                        if (function0 != null) {
                            modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                        } else {
                            modifierM9728c = Modifier.INSTANCE;
                        }
                        m9354b(z4, toggleableState, PaddingKt.m5391i(modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6847e), f12662b), checkboxColorsM9352a, composer2, ((i10 >> 9) & 14) | ((i10 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i10 >> 6) & 7168));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier2 = modifier4;
                        z5 = z4;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        checkboxColors3 = checkboxColorsM9352a;
                    } else {
                        composerMo14944y.mo14930k();
                        composer2 = composerMo14944y;
                        z5 = z3;
                        mutableInteractionSource4 = mutableInteractionSource2;
                        checkboxColors3 = checkboxColors2;
                    }
                    scopeUpdateScopeMo14898A = composer2.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.CheckboxKt$TriStateCheckbox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9378b(Composer composer3, int i13) {
                                CheckboxKt.m9360h(toggleableState, function0, modifier2, z5, mutableInteractionSource4, checkboxColors3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9378b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                mutableInteractionSource2 = mutableInteractionSource;
                if ((196608 & i3) == 0) {
                    if ((i4 & 32) == 0) {
                        checkboxColors2 = checkboxColors;
                        if (composerMo14944y.mo14935p(checkboxColors2)) {
                        }
                        i5 |= i12;
                    } else {
                        checkboxColors2 = checkboxColors;
                    }
                    i5 |= i12;
                } else {
                    checkboxColors2 = checkboxColors;
                }
                if ((74899 & i5) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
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
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                        } else {
                            checkboxColorsM9352a = checkboxColors2;
                        }
                        i10 = i5;
                        modifier4 = modifier3;
                    } else {
                        if (i11 != 0) {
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
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                        } else {
                            checkboxColorsM9352a = checkboxColors2;
                        }
                        i10 = i5;
                        modifier4 = modifier3;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2031255194, i10, -1, "androidx.compose.material.TriStateCheckbox (Checkbox.kt:137)");
                    }
                    if (function0 != null) {
                        composerMo14944y.mo14936q(1923882473);
                        composer2 = composerMo14944y;
                        modifierM6847e = ToggleableKt.m6847e(Modifier.INSTANCE, toggleableState, mutableInteractionSource3, RippleKt.m9987f(false, f12661a, 0L, composerMo14944y, 54, 4), z4, Role.m21687h(Role.INSTANCE.m21695b()), function0);
                        composer2.mo14933n();
                    } else {
                        composer2 = composerMo14944y;
                        composer2.mo14936q(1924298803);
                        composer2.mo14933n();
                        modifierM6847e = Modifier.INSTANCE;
                    }
                    if (function0 != null) {
                        modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                    } else {
                        modifierM9728c = Modifier.INSTANCE;
                    }
                    m9354b(z4, toggleableState, PaddingKt.m5391i(modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6847e), f12662b), checkboxColorsM9352a, composer2, ((i10 >> 9) & 14) | ((i10 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i10 >> 6) & 7168));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier4;
                    z5 = z4;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    checkboxColors3 = checkboxColorsM9352a;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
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
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                        } else {
                            checkboxColorsM9352a = checkboxColors2;
                        }
                        i10 = i5;
                        modifier4 = modifier3;
                    } else {
                        if (i11 != 0) {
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
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                        } else {
                            checkboxColorsM9352a = checkboxColors2;
                        }
                        i10 = i5;
                        modifier4 = modifier3;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2031255194, i10, -1, "androidx.compose.material.TriStateCheckbox (Checkbox.kt:137)");
                    }
                    if (function0 != null) {
                        composerMo14944y.mo14936q(1923882473);
                        composer2 = composerMo14944y;
                        modifierM6847e = ToggleableKt.m6847e(Modifier.INSTANCE, toggleableState, mutableInteractionSource3, RippleKt.m9987f(false, f12661a, 0L, composerMo14944y, 54, 4), z4, Role.m21687h(Role.INSTANCE.m21695b()), function0);
                        composer2.mo14933n();
                    } else {
                        composer2 = composerMo14944y;
                        composer2.mo14936q(1924298803);
                        composer2.mo14933n();
                        modifierM6847e = Modifier.INSTANCE;
                    }
                    if (function0 != null) {
                        modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                    } else {
                        modifierM9728c = Modifier.INSTANCE;
                    }
                    m9354b(z4, toggleableState, PaddingKt.m5391i(modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6847e), f12662b), checkboxColorsM9352a, composer2, ((i10 >> 9) & 14) | ((i10 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i10 >> 6) & 7168));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier4;
                    z5 = z4;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    checkboxColors3 = checkboxColorsM9352a;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.CheckboxKt$TriStateCheckbox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9378b(Composer composer3, int i13) {
                            CheckboxKt.m9360h(toggleableState, function0, modifier2, z5, mutableInteractionSource4, checkboxColors3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9378b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            z3 = z2;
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
                        checkboxColors2 = checkboxColors;
                        if (composerMo14944y.mo14935p(checkboxColors2)) {
                        }
                        i5 |= i12;
                    } else {
                        checkboxColors2 = checkboxColors;
                    }
                    i5 |= i12;
                } else {
                    checkboxColors2 = checkboxColors;
                }
                if ((74899 & i5) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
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
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                        } else {
                            checkboxColorsM9352a = checkboxColors2;
                        }
                        i10 = i5;
                        modifier4 = modifier3;
                    } else {
                        if (i11 != 0) {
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
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                        } else {
                            checkboxColorsM9352a = checkboxColors2;
                        }
                        i10 = i5;
                        modifier4 = modifier3;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2031255194, i10, -1, "androidx.compose.material.TriStateCheckbox (Checkbox.kt:137)");
                    }
                    if (function0 != null) {
                        composerMo14944y.mo14936q(1923882473);
                        composer2 = composerMo14944y;
                        modifierM6847e = ToggleableKt.m6847e(Modifier.INSTANCE, toggleableState, mutableInteractionSource3, RippleKt.m9987f(false, f12661a, 0L, composerMo14944y, 54, 4), z4, Role.m21687h(Role.INSTANCE.m21695b()), function0);
                        composer2.mo14933n();
                    } else {
                        composer2 = composerMo14944y;
                        composer2.mo14936q(1924298803);
                        composer2.mo14933n();
                        modifierM6847e = Modifier.INSTANCE;
                    }
                    if (function0 != null) {
                        modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                    } else {
                        modifierM9728c = Modifier.INSTANCE;
                    }
                    m9354b(z4, toggleableState, PaddingKt.m5391i(modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6847e), f12662b), checkboxColorsM9352a, composer2, ((i10 >> 9) & 14) | ((i10 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i10 >> 6) & 7168));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier4;
                    z5 = z4;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    checkboxColors3 = checkboxColorsM9352a;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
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
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                        } else {
                            checkboxColorsM9352a = checkboxColors2;
                        }
                        i10 = i5;
                        modifier4 = modifier3;
                    } else {
                        if (i11 != 0) {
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
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                        } else {
                            checkboxColorsM9352a = checkboxColors2;
                        }
                        i10 = i5;
                        modifier4 = modifier3;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2031255194, i10, -1, "androidx.compose.material.TriStateCheckbox (Checkbox.kt:137)");
                    }
                    if (function0 != null) {
                        composerMo14944y.mo14936q(1923882473);
                        composer2 = composerMo14944y;
                        modifierM6847e = ToggleableKt.m6847e(Modifier.INSTANCE, toggleableState, mutableInteractionSource3, RippleKt.m9987f(false, f12661a, 0L, composerMo14944y, 54, 4), z4, Role.m21687h(Role.INSTANCE.m21695b()), function0);
                        composer2.mo14933n();
                    } else {
                        composer2 = composerMo14944y;
                        composer2.mo14936q(1924298803);
                        composer2.mo14933n();
                        modifierM6847e = Modifier.INSTANCE;
                    }
                    if (function0 != null) {
                        modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                    } else {
                        modifierM9728c = Modifier.INSTANCE;
                    }
                    m9354b(z4, toggleableState, PaddingKt.m5391i(modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6847e), f12662b), checkboxColorsM9352a, composer2, ((i10 >> 9) & 14) | ((i10 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i10 >> 6) & 7168));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier4;
                    z5 = z4;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    checkboxColors3 = checkboxColorsM9352a;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.CheckboxKt$TriStateCheckbox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9378b(Composer composer3, int i13) {
                            CheckboxKt.m9360h(toggleableState, function0, modifier2, z5, mutableInteractionSource4, checkboxColors3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9378b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    checkboxColors2 = checkboxColors;
                    if (composerMo14944y.mo14935p(checkboxColors2)) {
                    }
                    i5 |= i12;
                } else {
                    checkboxColors2 = checkboxColors;
                }
                i5 |= i12;
            } else {
                checkboxColors2 = checkboxColors;
            }
            if ((74899 & i5) == 74898) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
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
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                    } else {
                        checkboxColorsM9352a = checkboxColors2;
                    }
                    i10 = i5;
                    modifier4 = modifier3;
                } else {
                    if (i11 != 0) {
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
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                    } else {
                        checkboxColorsM9352a = checkboxColors2;
                    }
                    i10 = i5;
                    modifier4 = modifier3;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(2031255194, i10, -1, "androidx.compose.material.TriStateCheckbox (Checkbox.kt:137)");
                }
                if (function0 != null) {
                    composerMo14944y.mo14936q(1923882473);
                    composer2 = composerMo14944y;
                    modifierM6847e = ToggleableKt.m6847e(Modifier.INSTANCE, toggleableState, mutableInteractionSource3, RippleKt.m9987f(false, f12661a, 0L, composerMo14944y, 54, 4), z4, Role.m21687h(Role.INSTANCE.m21695b()), function0);
                    composer2.mo14933n();
                } else {
                    composer2 = composerMo14944y;
                    composer2.mo14936q(1924298803);
                    composer2.mo14933n();
                    modifierM6847e = Modifier.INSTANCE;
                }
                if (function0 != null) {
                    modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                } else {
                    modifierM9728c = Modifier.INSTANCE;
                }
                m9354b(z4, toggleableState, PaddingKt.m5391i(modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6847e), f12662b), checkboxColorsM9352a, composer2, ((i10 >> 9) & 14) | ((i10 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i10 >> 6) & 7168));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier4;
                z5 = z4;
                mutableInteractionSource4 = mutableInteractionSource3;
                checkboxColors3 = checkboxColorsM9352a;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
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
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                    } else {
                        checkboxColorsM9352a = checkboxColors2;
                    }
                    i10 = i5;
                    modifier4 = modifier3;
                } else {
                    if (i11 != 0) {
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
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                    } else {
                        checkboxColorsM9352a = checkboxColors2;
                    }
                    i10 = i5;
                    modifier4 = modifier3;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(2031255194, i10, -1, "androidx.compose.material.TriStateCheckbox (Checkbox.kt:137)");
                }
                if (function0 != null) {
                    composerMo14944y.mo14936q(1923882473);
                    composer2 = composerMo14944y;
                    modifierM6847e = ToggleableKt.m6847e(Modifier.INSTANCE, toggleableState, mutableInteractionSource3, RippleKt.m9987f(false, f12661a, 0L, composerMo14944y, 54, 4), z4, Role.m21687h(Role.INSTANCE.m21695b()), function0);
                    composer2.mo14933n();
                } else {
                    composer2 = composerMo14944y;
                    composer2.mo14936q(1924298803);
                    composer2.mo14933n();
                    modifierM6847e = Modifier.INSTANCE;
                }
                if (function0 != null) {
                    modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                } else {
                    modifierM9728c = Modifier.INSTANCE;
                }
                m9354b(z4, toggleableState, PaddingKt.m5391i(modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6847e), f12662b), checkboxColorsM9352a, composer2, ((i10 >> 9) & 14) | ((i10 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i10 >> 6) & 7168));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier4;
                z5 = z4;
                mutableInteractionSource4 = mutableInteractionSource3;
                checkboxColors3 = checkboxColorsM9352a;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.CheckboxKt$TriStateCheckbox$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9378b(Composer composer3, int i13) {
                        CheckboxKt.m9360h(toggleableState, function0, modifier2, z5, mutableInteractionSource4, checkboxColors3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9378b((Composer) obj, ((Number) obj2).intValue());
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
                z3 = z2;
                if (composerMo14944y.mo14938s(z3)) {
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
                        checkboxColors2 = checkboxColors;
                        if (composerMo14944y.mo14935p(checkboxColors2)) {
                        }
                        i5 |= i12;
                    } else {
                        checkboxColors2 = checkboxColors;
                    }
                    i5 |= i12;
                } else {
                    checkboxColors2 = checkboxColors;
                }
                if ((74899 & i5) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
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
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                        } else {
                            checkboxColorsM9352a = checkboxColors2;
                        }
                        i10 = i5;
                        modifier4 = modifier3;
                    } else {
                        if (i11 != 0) {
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
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                        } else {
                            checkboxColorsM9352a = checkboxColors2;
                        }
                        i10 = i5;
                        modifier4 = modifier3;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2031255194, i10, -1, "androidx.compose.material.TriStateCheckbox (Checkbox.kt:137)");
                    }
                    if (function0 != null) {
                        composerMo14944y.mo14936q(1923882473);
                        composer2 = composerMo14944y;
                        modifierM6847e = ToggleableKt.m6847e(Modifier.INSTANCE, toggleableState, mutableInteractionSource3, RippleKt.m9987f(false, f12661a, 0L, composerMo14944y, 54, 4), z4, Role.m21687h(Role.INSTANCE.m21695b()), function0);
                        composer2.mo14933n();
                    } else {
                        composer2 = composerMo14944y;
                        composer2.mo14936q(1924298803);
                        composer2.mo14933n();
                        modifierM6847e = Modifier.INSTANCE;
                    }
                    if (function0 != null) {
                        modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                    } else {
                        modifierM9728c = Modifier.INSTANCE;
                    }
                    m9354b(z4, toggleableState, PaddingKt.m5391i(modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6847e), f12662b), checkboxColorsM9352a, composer2, ((i10 >> 9) & 14) | ((i10 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i10 >> 6) & 7168));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier4;
                    z5 = z4;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    checkboxColors3 = checkboxColorsM9352a;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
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
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                        } else {
                            checkboxColorsM9352a = checkboxColors2;
                        }
                        i10 = i5;
                        modifier4 = modifier3;
                    } else {
                        if (i11 != 0) {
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
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                        } else {
                            checkboxColorsM9352a = checkboxColors2;
                        }
                        i10 = i5;
                        modifier4 = modifier3;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2031255194, i10, -1, "androidx.compose.material.TriStateCheckbox (Checkbox.kt:137)");
                    }
                    if (function0 != null) {
                        composerMo14944y.mo14936q(1923882473);
                        composer2 = composerMo14944y;
                        modifierM6847e = ToggleableKt.m6847e(Modifier.INSTANCE, toggleableState, mutableInteractionSource3, RippleKt.m9987f(false, f12661a, 0L, composerMo14944y, 54, 4), z4, Role.m21687h(Role.INSTANCE.m21695b()), function0);
                        composer2.mo14933n();
                    } else {
                        composer2 = composerMo14944y;
                        composer2.mo14936q(1924298803);
                        composer2.mo14933n();
                        modifierM6847e = Modifier.INSTANCE;
                    }
                    if (function0 != null) {
                        modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                    } else {
                        modifierM9728c = Modifier.INSTANCE;
                    }
                    m9354b(z4, toggleableState, PaddingKt.m5391i(modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6847e), f12662b), checkboxColorsM9352a, composer2, ((i10 >> 9) & 14) | ((i10 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i10 >> 6) & 7168));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier4;
                    z5 = z4;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    checkboxColors3 = checkboxColorsM9352a;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.CheckboxKt$TriStateCheckbox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9378b(Composer composer3, int i13) {
                            CheckboxKt.m9360h(toggleableState, function0, modifier2, z5, mutableInteractionSource4, checkboxColors3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9378b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    checkboxColors2 = checkboxColors;
                    if (composerMo14944y.mo14935p(checkboxColors2)) {
                    }
                    i5 |= i12;
                } else {
                    checkboxColors2 = checkboxColors;
                }
                i5 |= i12;
            } else {
                checkboxColors2 = checkboxColors;
            }
            if ((74899 & i5) == 74898) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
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
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                    } else {
                        checkboxColorsM9352a = checkboxColors2;
                    }
                    i10 = i5;
                    modifier4 = modifier3;
                } else {
                    if (i11 != 0) {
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
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                    } else {
                        checkboxColorsM9352a = checkboxColors2;
                    }
                    i10 = i5;
                    modifier4 = modifier3;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(2031255194, i10, -1, "androidx.compose.material.TriStateCheckbox (Checkbox.kt:137)");
                }
                if (function0 != null) {
                    composerMo14944y.mo14936q(1923882473);
                    composer2 = composerMo14944y;
                    modifierM6847e = ToggleableKt.m6847e(Modifier.INSTANCE, toggleableState, mutableInteractionSource3, RippleKt.m9987f(false, f12661a, 0L, composerMo14944y, 54, 4), z4, Role.m21687h(Role.INSTANCE.m21695b()), function0);
                    composer2.mo14933n();
                } else {
                    composer2 = composerMo14944y;
                    composer2.mo14936q(1924298803);
                    composer2.mo14933n();
                    modifierM6847e = Modifier.INSTANCE;
                }
                if (function0 != null) {
                    modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                } else {
                    modifierM9728c = Modifier.INSTANCE;
                }
                m9354b(z4, toggleableState, PaddingKt.m5391i(modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6847e), f12662b), checkboxColorsM9352a, composer2, ((i10 >> 9) & 14) | ((i10 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i10 >> 6) & 7168));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier4;
                z5 = z4;
                mutableInteractionSource4 = mutableInteractionSource3;
                checkboxColors3 = checkboxColorsM9352a;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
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
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                    } else {
                        checkboxColorsM9352a = checkboxColors2;
                    }
                    i10 = i5;
                    modifier4 = modifier3;
                } else {
                    if (i11 != 0) {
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
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                    } else {
                        checkboxColorsM9352a = checkboxColors2;
                    }
                    i10 = i5;
                    modifier4 = modifier3;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(2031255194, i10, -1, "androidx.compose.material.TriStateCheckbox (Checkbox.kt:137)");
                }
                if (function0 != null) {
                    composerMo14944y.mo14936q(1923882473);
                    composer2 = composerMo14944y;
                    modifierM6847e = ToggleableKt.m6847e(Modifier.INSTANCE, toggleableState, mutableInteractionSource3, RippleKt.m9987f(false, f12661a, 0L, composerMo14944y, 54, 4), z4, Role.m21687h(Role.INSTANCE.m21695b()), function0);
                    composer2.mo14933n();
                } else {
                    composer2 = composerMo14944y;
                    composer2.mo14936q(1924298803);
                    composer2.mo14933n();
                    modifierM6847e = Modifier.INSTANCE;
                }
                if (function0 != null) {
                    modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                } else {
                    modifierM9728c = Modifier.INSTANCE;
                }
                m9354b(z4, toggleableState, PaddingKt.m5391i(modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6847e), f12662b), checkboxColorsM9352a, composer2, ((i10 >> 9) & 14) | ((i10 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i10 >> 6) & 7168));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier4;
                z5 = z4;
                mutableInteractionSource4 = mutableInteractionSource3;
                checkboxColors3 = checkboxColorsM9352a;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.CheckboxKt$TriStateCheckbox$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9378b(Composer composer3, int i13) {
                        CheckboxKt.m9360h(toggleableState, function0, modifier2, z5, mutableInteractionSource4, checkboxColors3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9378b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        z3 = z2;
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
                    checkboxColors2 = checkboxColors;
                    if (composerMo14944y.mo14935p(checkboxColors2)) {
                    }
                    i5 |= i12;
                } else {
                    checkboxColors2 = checkboxColors;
                }
                i5 |= i12;
            } else {
                checkboxColors2 = checkboxColors;
            }
            if ((74899 & i5) == 74898) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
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
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                    } else {
                        checkboxColorsM9352a = checkboxColors2;
                    }
                    i10 = i5;
                    modifier4 = modifier3;
                } else {
                    if (i11 != 0) {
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
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                    } else {
                        checkboxColorsM9352a = checkboxColors2;
                    }
                    i10 = i5;
                    modifier4 = modifier3;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(2031255194, i10, -1, "androidx.compose.material.TriStateCheckbox (Checkbox.kt:137)");
                }
                if (function0 != null) {
                    composerMo14944y.mo14936q(1923882473);
                    composer2 = composerMo14944y;
                    modifierM6847e = ToggleableKt.m6847e(Modifier.INSTANCE, toggleableState, mutableInteractionSource3, RippleKt.m9987f(false, f12661a, 0L, composerMo14944y, 54, 4), z4, Role.m21687h(Role.INSTANCE.m21695b()), function0);
                    composer2.mo14933n();
                } else {
                    composer2 = composerMo14944y;
                    composer2.mo14936q(1924298803);
                    composer2.mo14933n();
                    modifierM6847e = Modifier.INSTANCE;
                }
                if (function0 != null) {
                    modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                } else {
                    modifierM9728c = Modifier.INSTANCE;
                }
                m9354b(z4, toggleableState, PaddingKt.m5391i(modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6847e), f12662b), checkboxColorsM9352a, composer2, ((i10 >> 9) & 14) | ((i10 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i10 >> 6) & 7168));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier4;
                z5 = z4;
                mutableInteractionSource4 = mutableInteractionSource3;
                checkboxColors3 = checkboxColorsM9352a;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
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
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                    } else {
                        checkboxColorsM9352a = checkboxColors2;
                    }
                    i10 = i5;
                    modifier4 = modifier3;
                } else {
                    if (i11 != 0) {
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
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                    } else {
                        checkboxColorsM9352a = checkboxColors2;
                    }
                    i10 = i5;
                    modifier4 = modifier3;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(2031255194, i10, -1, "androidx.compose.material.TriStateCheckbox (Checkbox.kt:137)");
                }
                if (function0 != null) {
                    composerMo14944y.mo14936q(1923882473);
                    composer2 = composerMo14944y;
                    modifierM6847e = ToggleableKt.m6847e(Modifier.INSTANCE, toggleableState, mutableInteractionSource3, RippleKt.m9987f(false, f12661a, 0L, composerMo14944y, 54, 4), z4, Role.m21687h(Role.INSTANCE.m21695b()), function0);
                    composer2.mo14933n();
                } else {
                    composer2 = composerMo14944y;
                    composer2.mo14936q(1924298803);
                    composer2.mo14933n();
                    modifierM6847e = Modifier.INSTANCE;
                }
                if (function0 != null) {
                    modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
                } else {
                    modifierM9728c = Modifier.INSTANCE;
                }
                m9354b(z4, toggleableState, PaddingKt.m5391i(modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6847e), f12662b), checkboxColorsM9352a, composer2, ((i10 >> 9) & 14) | ((i10 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i10 >> 6) & 7168));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier4;
                z5 = z4;
                mutableInteractionSource4 = mutableInteractionSource3;
                checkboxColors3 = checkboxColorsM9352a;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.CheckboxKt$TriStateCheckbox$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9378b(Composer composer3, int i13) {
                        CheckboxKt.m9360h(toggleableState, function0, modifier2, z5, mutableInteractionSource4, checkboxColors3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9378b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        mutableInteractionSource2 = mutableInteractionSource;
        if ((196608 & i3) == 0) {
            if ((i4 & 32) == 0) {
                checkboxColors2 = checkboxColors;
                if (composerMo14944y.mo14935p(checkboxColors2)) {
                }
                i5 |= i12;
            } else {
                checkboxColors2 = checkboxColors;
            }
            i5 |= i12;
        } else {
            checkboxColors2 = checkboxColors;
        }
        if ((74899 & i5) == 74898) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i11 != 0) {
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
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if ((i4 & 32) != 0) {
                    i5 &= -458753;
                    checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                } else {
                    checkboxColorsM9352a = checkboxColors2;
                }
                i10 = i5;
                modifier4 = modifier3;
            } else {
                if (i11 != 0) {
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
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if ((i4 & 32) != 0) {
                    i5 &= -458753;
                    checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                } else {
                    checkboxColorsM9352a = checkboxColors2;
                }
                i10 = i5;
                modifier4 = modifier3;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(2031255194, i10, -1, "androidx.compose.material.TriStateCheckbox (Checkbox.kt:137)");
            }
            if (function0 != null) {
                composerMo14944y.mo14936q(1923882473);
                composer2 = composerMo14944y;
                modifierM6847e = ToggleableKt.m6847e(Modifier.INSTANCE, toggleableState, mutableInteractionSource3, RippleKt.m9987f(false, f12661a, 0L, composerMo14944y, 54, 4), z4, Role.m21687h(Role.INSTANCE.m21695b()), function0);
                composer2.mo14933n();
            } else {
                composer2 = composerMo14944y;
                composer2.mo14936q(1924298803);
                composer2.mo14933n();
                modifierM6847e = Modifier.INSTANCE;
            }
            if (function0 != null) {
                modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
            } else {
                modifierM9728c = Modifier.INSTANCE;
            }
            m9354b(z4, toggleableState, PaddingKt.m5391i(modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6847e), f12662b), checkboxColorsM9352a, composer2, ((i10 >> 9) & 14) | ((i10 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i10 >> 6) & 7168));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier2 = modifier4;
            z5 = z4;
            mutableInteractionSource4 = mutableInteractionSource3;
            checkboxColors3 = checkboxColorsM9352a;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i11 != 0) {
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
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if ((i4 & 32) != 0) {
                    i5 &= -458753;
                    checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                } else {
                    checkboxColorsM9352a = checkboxColors2;
                }
                i10 = i5;
                modifier4 = modifier3;
            } else {
                if (i11 != 0) {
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
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                if ((i4 & 32) != 0) {
                    i5 &= -458753;
                    checkboxColorsM9352a = CheckboxDefaults.f12660a.m9352a(0L, 0L, 0L, 0L, 0L, composerMo14944y, 196608, 31);
                } else {
                    checkboxColorsM9352a = checkboxColors2;
                }
                i10 = i5;
                modifier4 = modifier3;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(2031255194, i10, -1, "androidx.compose.material.TriStateCheckbox (Checkbox.kt:137)");
            }
            if (function0 != null) {
                composerMo14944y.mo14936q(1923882473);
                composer2 = composerMo14944y;
                modifierM6847e = ToggleableKt.m6847e(Modifier.INSTANCE, toggleableState, mutableInteractionSource3, RippleKt.m9987f(false, f12661a, 0L, composerMo14944y, 54, 4), z4, Role.m21687h(Role.INSTANCE.m21695b()), function0);
                composer2.mo14933n();
            } else {
                composer2 = composerMo14944y;
                composer2.mo14936q(1924298803);
                composer2.mo14933n();
                modifierM6847e = Modifier.INSTANCE;
            }
            if (function0 != null) {
                modifierM9728c = InteractiveComponentSizeKt.m9728c(Modifier.INSTANCE);
            } else {
                modifierM9728c = Modifier.INSTANCE;
            }
            m9354b(z4, toggleableState, PaddingKt.m5391i(modifier4.mo2732j0(modifierM9728c).mo2732j0(modifierM6847e), f12662b), checkboxColorsM9352a, composer2, ((i10 >> 9) & 14) | ((i10 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i10 >> 6) & 7168));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier2 = modifier4;
            z5 = z4;
            mutableInteractionSource4 = mutableInteractionSource3;
            checkboxColors3 = checkboxColorsM9352a;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.CheckboxKt$TriStateCheckbox$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9378b(Composer composer3, int i13) {
                    CheckboxKt.m9360h(toggleableState, function0, modifier2, z5, mutableInteractionSource4, checkboxColors3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9378b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final void m9371s(DrawScope drawScope, long j3, long j4, float f3, float f4) {
        float f5 = f4 / 2.0f;
        Stroke stroke = new Stroke(f4, 0.0f, 0, 0, null, 30, null);
        float fM17537i = Size.m17537i(drawScope.mo18415b());
        if (Color.m17828n(j3, j4)) {
            DrawScope.CC.m18475q(drawScope, j3, 0L, androidx.compose.p005ui.geometry.SizeKt.m17544a(fM17537i, fM17537i), CornerRadiusKt.m17435b(f3, 0.0f, 2, null), Fill.f26874a, 0.0f, null, 0, 226, null);
            return;
        }
        float f6 = fM17537i - (2 * f4);
        DrawScope.CC.m18475q(drawScope, j3, OffsetKt.m17475a(f4, f4), androidx.compose.p005ui.geometry.SizeKt.m17544a(f6, f6), CornerRadiusKt.m17435b(Math.max(0.0f, f3 - f4), 0.0f, 2, null), Fill.f26874a, 0.0f, null, 0, 224, null);
        float f7 = fM17537i - f4;
        DrawScope.CC.m18475q(drawScope, j4, OffsetKt.m17475a(f5, f5), androidx.compose.p005ui.geometry.SizeKt.m17544a(f7, f7), CornerRadiusKt.m17435b(f3 - f5, 0.0f, 2, null), stroke, 0.0f, null, 0, 224, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final void m9372t(DrawScope drawScope, long j3, float f3, float f4, float f5, CheckDrawingCache checkDrawingCache) {
        Stroke stroke = new Stroke(f5, 0.0f, StrokeCap.INSTANCE.m18178c(), 0, null, 26, null);
        float fM17537i = Size.m17537i(drawScope.mo18415b());
        float fM23731b = MathHelpersKt.m23731b(0.4f, 0.5f, f4);
        float fM23731b2 = MathHelpersKt.m23731b(0.7f, 0.5f, f4);
        float fM23731b3 = MathHelpersKt.m23731b(0.5f, 0.5f, f4);
        float fM23731b4 = MathHelpersKt.m23731b(0.3f, 0.5f, f4);
        checkDrawingCache.getCheckPath().reset();
        checkDrawingCache.getCheckPath().mo17656a(0.2f * fM17537i, fM23731b3 * fM17537i);
        checkDrawingCache.getCheckPath().mo17657b(fM23731b * fM17537i, fM23731b2 * fM17537i);
        checkDrawingCache.getCheckPath().mo17657b(0.8f * fM17537i, fM17537i * fM23731b4);
        checkDrawingCache.getPathMeasure().mo17684b(checkDrawingCache.getCheckPath(), false);
        checkDrawingCache.getPathToDraw().reset();
        checkDrawingCache.getPathMeasure().mo17683a(0.0f, checkDrawingCache.getPathMeasure().getLength() * f3, checkDrawingCache.getPathToDraw(), true);
        DrawScope.CC.m18470l(drawScope, checkDrawingCache.getPathToDraw(), j3, 0.0f, stroke, null, 0, 52, null);
    }
}
