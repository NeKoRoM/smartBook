package androidx.compose.material3;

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
import androidx.compose.material3.tokens.CheckboxTokens;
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
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aW\u0010\f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001aQ\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00102\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a/\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a6\u0010\u001e\u001a\u00020\u0003*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0002ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a>\u0010&\u001a\u00020\u0003*\u00020\u00172\u0006\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020$H\u0002ø\u0001\u0000¢\u0006\u0004\b&\u0010'\"\u0014\u0010*\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010)\"\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010)\"\u0014\u0010,\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010)\"\u0014\u0010.\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010)\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006/"}, m150671d2 = {"", "checked", "Lkotlin/Function1;", "", "onCheckedChange", "Landroidx/compose/ui/Modifier;", "modifier", "enabled", "Landroidx/compose/material3/CheckboxColors;", "colors", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "a", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/CheckboxColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/state/ToggleableState;", "state", "Lkotlin/Function0;", "onClick", "c", "(Landroidx/compose/ui/state/ToggleableState;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/CheckboxColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ZLandroidx/compose/ui/state/ToggleableState;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/CheckboxColors;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Landroidx/compose/ui/graphics/Color;", "boxColor", "borderColor", "", "radius", "strokeWidth", "i", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JJFF)V", "checkColor", "checkFraction", "crossCenterGravitation", "strokeWidthPx", "Landroidx/compose/material3/CheckDrawingCache;", "drawingCache", "j", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFFFLandroidx/compose/material3/CheckDrawingCache;)V", "Landroidx/compose/ui/unit/Dp;", "F", "CheckboxDefaultPadding", "CheckboxSize", "StrokeWidth", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "RadiusSize", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class CheckboxKt {

    /* JADX INFO: renamed from: a */
    private static final float f16557a;

    /* JADX INFO: renamed from: b */
    private static final float f16558b = C1840Dp.m23553h(20);

    /* JADX INFO: renamed from: c */
    private static final float f16559c;

    /* JADX INFO: renamed from: d */
    private static final float f16560d;

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f16592a;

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
            f16592a = iArr;
        }
    }

    static {
        float f3 = 2;
        f16557a = C1840Dp.m23553h(f3);
        f16559c = C1840Dp.m23553h(f3);
        f16560d = C1840Dp.m23553h(f3);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0129  */
    /* JADX WARN: Code duplicated, block: B:104:0x0130  */
    /* JADX WARN: Code duplicated, block: B:107:0x013a  */
    /* JADX WARN: Code duplicated, block: B:109:0x0142  */
    /* JADX WARN: Code duplicated, block: B:111:0x014d  */
    /* JADX WARN: Code duplicated, block: B:114:0x0169  */
    /* JADX WARN: Code duplicated, block: B:118:0x0177  */
    /* JADX WARN: Code duplicated, block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x005e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0063  */
    /* JADX WARN: Code duplicated, block: B:40:0x0067  */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0072  */
    /* JADX WARN: Code duplicated, block: B:47:0x0079  */
    /* JADX WARN: Code duplicated, block: B:49:0x007d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088  */
    /* JADX WARN: Code duplicated, block: B:55:0x008e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0096  */
    /* JADX WARN: Code duplicated, block: B:60:0x009a  */
    /* JADX WARN: Code duplicated, block: B:62:0x009d  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e0 A[PHI: r4 r9 r11 r12
      0x00e0: PHI (r4v23 int) = (r4v18 int), (r4v17 int), (r4v24 int) binds: [B:90:0x0100, B:79:0x00dc, B:80:0x00de] A[DONT_GENERATE, DONT_INLINE]
      0x00e0: PHI (r9v9 androidx.compose.ui.Modifier) = (r9v3 androidx.compose.ui.Modifier), (r9v2 androidx.compose.ui.Modifier), (r9v2 androidx.compose.ui.Modifier) binds: [B:90:0x0100, B:79:0x00dc, B:80:0x00de] A[DONT_GENERATE, DONT_INLINE]
      0x00e0: PHI (r11v8 boolean) = (r11v3 boolean), (r11v2 boolean), (r11v2 boolean) binds: [B:90:0x0100, B:79:0x00dc, B:80:0x00de] A[DONT_GENERATE, DONT_INLINE]
      0x00e0: PHI (r12v11 androidx.compose.material3.CheckboxColors) = 
      (r12v7 androidx.compose.material3.CheckboxColors)
      (r12v6 androidx.compose.material3.CheckboxColors)
      (r12v6 androidx.compose.material3.CheckboxColors)
     binds: [B:90:0x0100, B:79:0x00dc, B:80:0x00de] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:83:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:91:0x0102  */
    /* JADX WARN: Code duplicated, block: B:94:0x0110  */
    /* JADX WARN: Code duplicated, block: B:97:0x0122  */
    /* JADX WARN: Code duplicated, block: B:99:0x0127  */
    /* JADX WARN: Instruction removed from duplicated block: B:73:0x00c3, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public static final void m11040a(final boolean z2, final Function1 function1, Modifier modifier, boolean z3, CheckboxColors checkboxColors, MutableInteractionSource mutableInteractionSource, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        boolean z4;
        int i7;
        CheckboxColors checkboxColorsM11037a;
        int i8;
        MutableInteractionSource mutableInteractionSource2;
        int i9;
        boolean z5;
        CheckboxColors checkboxColors2;
        MutableInteractionSource mutableInteractionSource3;
        int i10;
        Function0 function0;
        final boolean z6;
        final CheckboxColors checkboxColors3;
        final MutableInteractionSource mutableInteractionSource4;
        boolean z7;
        boolean z8;
        Object objMo14909L;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i11;
        Composer composerMo14944y = composer.mo14944y(-1406741137);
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
                if ((i3 & 24576) == 0) {
                    if ((i4 & 16) == 0) {
                        checkboxColorsM11037a = checkboxColors;
                        if (composerMo14944y.mo14935p(checkboxColorsM11037a)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i5 |= i11;
                    } else {
                        checkboxColorsM11037a = checkboxColors;
                    }
                    i11 = Segment.SIZE;
                    i5 |= i11;
                } else {
                    checkboxColorsM11037a = checkboxColors;
                }
                i8 = i4 & 32;
                if (i8 != 0) {
                    if ((196608 & i3) == 0) {
                        mutableInteractionSource2 = mutableInteractionSource;
                        if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i5 |= i9;
                    }
                    if ((74899 & i5) == 74898 || !composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i12 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i6 != 0) {
                                z4 = true;
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                            }
                            if (i8 != 0) {
                                z5 = z4;
                                checkboxColors2 = checkboxColorsM11037a;
                                mutableInteractionSource3 = null;
                            }
                            Modifier modifier3 = modifier2;
                            i10 = i5;
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1406741137, i10, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:98)");
                            }
                            ToggleableState toggleableStateM21933a = ToggleableStateKt.m21933a(z2);
                            composerMo14944y.mo14936q(1046936362);
                            if (function1 != null) {
                                if ((i10 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                z8 = z7 | ((i10 & 14) == 4);
                                objMo14909L = composerMo14944y.mo14909L();
                                if (z8 || objMo14909L == Composer.INSTANCE.m14946a()) {
                                    objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m168197invoke();
                                            return Unit.f175455a;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m168197invoke() {
                                            function1.invoke(Boolean.valueOf(!z2));
                                        }
                                    };
                                    composerMo14944y.mo14902E(objMo14909L);
                                }
                                function0 = (Function0) objMo14909L;
                            } else {
                                function0 = null;
                            }
                            composerMo14944y.mo14933n();
                            m11042c(toggleableStateM21933a, function0, modifier3, z5, checkboxColors2, mutableInteractionSource3, composerMo14944y, i10 & 524160, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier2 = modifier3;
                            z6 = z5;
                            checkboxColors3 = checkboxColors2;
                            mutableInteractionSource4 = mutableInteractionSource3;
                        } else {
                            composerMo14944y.mo14930k();
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                            }
                        }
                        z5 = z4;
                        checkboxColors2 = checkboxColorsM11037a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        Modifier modifier4 = modifier2;
                        i10 = i5;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1406741137, i10, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:98)");
                        }
                        ToggleableState toggleableStateM21933a2 = ToggleableStateKt.m21933a(z2);
                        composerMo14944y.mo14936q(1046936362);
                        if (function1 != null) {
                            if ((i10 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            z8 = z7 | ((i10 & 14) == 4);
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z8) {
                                objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168197invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168197invoke() {
                                        function1.invoke(Boolean.valueOf(!z2));
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            } else {
                                objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168197invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168197invoke() {
                                        function1.invoke(Boolean.valueOf(!z2));
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            function0 = (Function0) objMo14909L;
                        } else {
                            function0 = null;
                        }
                        composerMo14944y.mo14933n();
                        m11042c(toggleableStateM21933a2, function0, modifier4, z5, checkboxColors2, mutableInteractionSource3, composerMo14944y, i10 & 524160, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier2 = modifier4;
                        z6 = z5;
                        checkboxColors3 = checkboxColors2;
                        mutableInteractionSource4 = mutableInteractionSource3;
                    } else {
                        composerMo14944y.mo14930k();
                        z6 = z4;
                        checkboxColors3 = checkboxColorsM11037a;
                        mutableInteractionSource4 = mutableInteractionSource2;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier5 = modifier2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11050b(Composer composer2, int i13) {
                                CheckboxKt.m11040a(z2, function1, modifier5, z6, checkboxColors3, mutableInteractionSource4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11050b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                mutableInteractionSource2 = mutableInteractionSource;
                if ((74899 & i5) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            z5 = z4;
                            checkboxColors2 = checkboxColorsM11037a;
                            mutableInteractionSource3 = null;
                        } else {
                            z5 = z4;
                            checkboxColors2 = checkboxColorsM11037a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            z5 = z4;
                            checkboxColors2 = checkboxColorsM11037a;
                            mutableInteractionSource3 = null;
                        } else {
                            z5 = z4;
                            checkboxColors2 = checkboxColorsM11037a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                    }
                    Modifier modifier6 = modifier2;
                    i10 = i5;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1406741137, i10, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:98)");
                    }
                    ToggleableState toggleableStateM21933a3 = ToggleableStateKt.m21933a(z2);
                    composerMo14944y.mo14936q(1046936362);
                    if (function1 != null) {
                        if ((i10 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z8 = z7 | ((i10 & 14) == 4);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z8) {
                            objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168197invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168197invoke() {
                                    function1.invoke(Boolean.valueOf(!z2));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168197invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168197invoke() {
                                    function1.invoke(Boolean.valueOf(!z2));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function0 = (Function0) objMo14909L;
                    } else {
                        function0 = null;
                    }
                    composerMo14944y.mo14933n();
                    m11042c(toggleableStateM21933a3, function0, modifier6, z5, checkboxColors2, mutableInteractionSource3, composerMo14944y, i10 & 524160, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier6;
                    z6 = z5;
                    checkboxColors3 = checkboxColors2;
                    mutableInteractionSource4 = mutableInteractionSource3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            z5 = z4;
                            checkboxColors2 = checkboxColorsM11037a;
                            mutableInteractionSource3 = null;
                        } else {
                            z5 = z4;
                            checkboxColors2 = checkboxColorsM11037a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            z5 = z4;
                            checkboxColors2 = checkboxColorsM11037a;
                            mutableInteractionSource3 = null;
                        } else {
                            z5 = z4;
                            checkboxColors2 = checkboxColorsM11037a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                    }
                    Modifier modifier7 = modifier2;
                    i10 = i5;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1406741137, i10, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:98)");
                    }
                    ToggleableState toggleableStateM21933a4 = ToggleableStateKt.m21933a(z2);
                    composerMo14944y.mo14936q(1046936362);
                    if (function1 != null) {
                        if ((i10 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z8 = z7 | ((i10 & 14) == 4);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z8) {
                            objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168197invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168197invoke() {
                                    function1.invoke(Boolean.valueOf(!z2));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168197invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168197invoke() {
                                    function1.invoke(Boolean.valueOf(!z2));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function0 = (Function0) objMo14909L;
                    } else {
                        function0 = null;
                    }
                    composerMo14944y.mo14933n();
                    m11042c(toggleableStateM21933a4, function0, modifier7, z5, checkboxColors2, mutableInteractionSource3, composerMo14944y, i10 & 524160, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier7;
                    z6 = z5;
                    checkboxColors3 = checkboxColors2;
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier8 = modifier2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11050b(Composer composer2, int i13) {
                            CheckboxKt.m11040a(z2, function1, modifier8, z6, checkboxColors3, mutableInteractionSource4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11050b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            z4 = z3;
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    checkboxColorsM11037a = checkboxColors;
                    if (composerMo14944y.mo14935p(checkboxColorsM11037a)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i11;
                } else {
                    checkboxColorsM11037a = checkboxColors;
                }
                i11 = Segment.SIZE;
                i5 |= i11;
            } else {
                checkboxColorsM11037a = checkboxColors;
            }
            i8 = i4 & 32;
            if (i8 != 0) {
                if ((196608 & i3) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((74899 & i5) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            z5 = z4;
                            checkboxColors2 = checkboxColorsM11037a;
                            mutableInteractionSource3 = null;
                        } else {
                            z5 = z4;
                            checkboxColors2 = checkboxColorsM11037a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            z5 = z4;
                            checkboxColors2 = checkboxColorsM11037a;
                            mutableInteractionSource3 = null;
                        } else {
                            z5 = z4;
                            checkboxColors2 = checkboxColorsM11037a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                    }
                    Modifier modifier9 = modifier2;
                    i10 = i5;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1406741137, i10, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:98)");
                    }
                    ToggleableState toggleableStateM21933a5 = ToggleableStateKt.m21933a(z2);
                    composerMo14944y.mo14936q(1046936362);
                    if (function1 != null) {
                        if ((i10 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z8 = z7 | ((i10 & 14) == 4);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z8) {
                            objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168197invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168197invoke() {
                                    function1.invoke(Boolean.valueOf(!z2));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168197invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168197invoke() {
                                    function1.invoke(Boolean.valueOf(!z2));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function0 = (Function0) objMo14909L;
                    } else {
                        function0 = null;
                    }
                    composerMo14944y.mo14933n();
                    m11042c(toggleableStateM21933a5, function0, modifier9, z5, checkboxColors2, mutableInteractionSource3, composerMo14944y, i10 & 524160, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier9;
                    z6 = z5;
                    checkboxColors3 = checkboxColors2;
                    mutableInteractionSource4 = mutableInteractionSource3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            z5 = z4;
                            checkboxColors2 = checkboxColorsM11037a;
                            mutableInteractionSource3 = null;
                        } else {
                            z5 = z4;
                            checkboxColors2 = checkboxColorsM11037a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            z5 = z4;
                            checkboxColors2 = checkboxColorsM11037a;
                            mutableInteractionSource3 = null;
                        } else {
                            z5 = z4;
                            checkboxColors2 = checkboxColorsM11037a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                    }
                    Modifier modifier10 = modifier2;
                    i10 = i5;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1406741137, i10, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:98)");
                    }
                    ToggleableState toggleableStateM21933a6 = ToggleableStateKt.m21933a(z2);
                    composerMo14944y.mo14936q(1046936362);
                    if (function1 != null) {
                        if ((i10 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z8 = z7 | ((i10 & 14) == 4);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z8) {
                            objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168197invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168197invoke() {
                                    function1.invoke(Boolean.valueOf(!z2));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168197invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168197invoke() {
                                    function1.invoke(Boolean.valueOf(!z2));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function0 = (Function0) objMo14909L;
                    } else {
                        function0 = null;
                    }
                    composerMo14944y.mo14933n();
                    m11042c(toggleableStateM21933a6, function0, modifier10, z5, checkboxColors2, mutableInteractionSource3, composerMo14944y, i10 & 524160, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier10;
                    z6 = z5;
                    checkboxColors3 = checkboxColors2;
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier11 = modifier2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11050b(Composer composer2, int i13) {
                            CheckboxKt.m11040a(z2, function1, modifier11, z6, checkboxColors3, mutableInteractionSource4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11050b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((74899 & i5) == 74898) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        z5 = z4;
                        checkboxColors2 = checkboxColorsM11037a;
                        mutableInteractionSource3 = null;
                    } else {
                        z5 = z4;
                        checkboxColors2 = checkboxColorsM11037a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                } else {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        z5 = z4;
                        checkboxColors2 = checkboxColorsM11037a;
                        mutableInteractionSource3 = null;
                    } else {
                        z5 = z4;
                        checkboxColors2 = checkboxColorsM11037a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                }
                Modifier modifier12 = modifier2;
                i10 = i5;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1406741137, i10, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:98)");
                }
                ToggleableState toggleableStateM21933a7 = ToggleableStateKt.m21933a(z2);
                composerMo14944y.mo14936q(1046936362);
                if (function1 != null) {
                    if ((i10 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z7 | ((i10 & 14) == 4);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z8) {
                        objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168197invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168197invoke() {
                                function1.invoke(Boolean.valueOf(!z2));
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168197invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168197invoke() {
                                function1.invoke(Boolean.valueOf(!z2));
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    function0 = (Function0) objMo14909L;
                } else {
                    function0 = null;
                }
                composerMo14944y.mo14933n();
                m11042c(toggleableStateM21933a7, function0, modifier12, z5, checkboxColors2, mutableInteractionSource3, composerMo14944y, i10 & 524160, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier12;
                z6 = z5;
                checkboxColors3 = checkboxColors2;
                mutableInteractionSource4 = mutableInteractionSource3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        z5 = z4;
                        checkboxColors2 = checkboxColorsM11037a;
                        mutableInteractionSource3 = null;
                    } else {
                        z5 = z4;
                        checkboxColors2 = checkboxColorsM11037a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                } else {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        z5 = z4;
                        checkboxColors2 = checkboxColorsM11037a;
                        mutableInteractionSource3 = null;
                    } else {
                        z5 = z4;
                        checkboxColors2 = checkboxColorsM11037a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                }
                Modifier modifier13 = modifier2;
                i10 = i5;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1406741137, i10, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:98)");
                }
                ToggleableState toggleableStateM21933a8 = ToggleableStateKt.m21933a(z2);
                composerMo14944y.mo14936q(1046936362);
                if (function1 != null) {
                    if ((i10 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z7 | ((i10 & 14) == 4);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z8) {
                        objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168197invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168197invoke() {
                                function1.invoke(Boolean.valueOf(!z2));
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168197invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168197invoke() {
                                function1.invoke(Boolean.valueOf(!z2));
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    function0 = (Function0) objMo14909L;
                } else {
                    function0 = null;
                }
                composerMo14944y.mo14933n();
                m11042c(toggleableStateM21933a8, function0, modifier13, z5, checkboxColors2, mutableInteractionSource3, composerMo14944y, i10 & 524160, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier13;
                z6 = z5;
                checkboxColors3 = checkboxColors2;
                mutableInteractionSource4 = mutableInteractionSource3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier14 = modifier2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11050b(Composer composer2, int i13) {
                        CheckboxKt.m11040a(z2, function1, modifier14, z6, checkboxColors3, mutableInteractionSource4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11050b((Composer) obj, ((Number) obj2).intValue());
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
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    checkboxColorsM11037a = checkboxColors;
                    if (composerMo14944y.mo14935p(checkboxColorsM11037a)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i11;
                } else {
                    checkboxColorsM11037a = checkboxColors;
                }
                i11 = Segment.SIZE;
                i5 |= i11;
            } else {
                checkboxColorsM11037a = checkboxColors;
            }
            i8 = i4 & 32;
            if (i8 != 0) {
                if ((196608 & i3) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((74899 & i5) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            z5 = z4;
                            checkboxColors2 = checkboxColorsM11037a;
                            mutableInteractionSource3 = null;
                        } else {
                            z5 = z4;
                            checkboxColors2 = checkboxColorsM11037a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            z5 = z4;
                            checkboxColors2 = checkboxColorsM11037a;
                            mutableInteractionSource3 = null;
                        } else {
                            z5 = z4;
                            checkboxColors2 = checkboxColorsM11037a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                    }
                    Modifier modifier15 = modifier2;
                    i10 = i5;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1406741137, i10, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:98)");
                    }
                    ToggleableState toggleableStateM21933a9 = ToggleableStateKt.m21933a(z2);
                    composerMo14944y.mo14936q(1046936362);
                    if (function1 != null) {
                        if ((i10 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z8 = z7 | ((i10 & 14) == 4);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z8) {
                            objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168197invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168197invoke() {
                                    function1.invoke(Boolean.valueOf(!z2));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168197invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168197invoke() {
                                    function1.invoke(Boolean.valueOf(!z2));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function0 = (Function0) objMo14909L;
                    } else {
                        function0 = null;
                    }
                    composerMo14944y.mo14933n();
                    m11042c(toggleableStateM21933a9, function0, modifier15, z5, checkboxColors2, mutableInteractionSource3, composerMo14944y, i10 & 524160, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier15;
                    z6 = z5;
                    checkboxColors3 = checkboxColors2;
                    mutableInteractionSource4 = mutableInteractionSource3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            z5 = z4;
                            checkboxColors2 = checkboxColorsM11037a;
                            mutableInteractionSource3 = null;
                        } else {
                            z5 = z4;
                            checkboxColors2 = checkboxColorsM11037a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            z5 = z4;
                            checkboxColors2 = checkboxColorsM11037a;
                            mutableInteractionSource3 = null;
                        } else {
                            z5 = z4;
                            checkboxColors2 = checkboxColorsM11037a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                    }
                    Modifier modifier16 = modifier2;
                    i10 = i5;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1406741137, i10, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:98)");
                    }
                    ToggleableState toggleableStateM21933a10 = ToggleableStateKt.m21933a(z2);
                    composerMo14944y.mo14936q(1046936362);
                    if (function1 != null) {
                        if ((i10 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z8 = z7 | ((i10 & 14) == 4);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z8) {
                            objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168197invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168197invoke() {
                                    function1.invoke(Boolean.valueOf(!z2));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168197invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168197invoke() {
                                    function1.invoke(Boolean.valueOf(!z2));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        function0 = (Function0) objMo14909L;
                    } else {
                        function0 = null;
                    }
                    composerMo14944y.mo14933n();
                    m11042c(toggleableStateM21933a10, function0, modifier16, z5, checkboxColors2, mutableInteractionSource3, composerMo14944y, i10 & 524160, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier16;
                    z6 = z5;
                    checkboxColors3 = checkboxColors2;
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier17 = modifier2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11050b(Composer composer2, int i13) {
                            CheckboxKt.m11040a(z2, function1, modifier17, z6, checkboxColors3, mutableInteractionSource4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11050b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((74899 & i5) == 74898) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        z5 = z4;
                        checkboxColors2 = checkboxColorsM11037a;
                        mutableInteractionSource3 = null;
                    } else {
                        z5 = z4;
                        checkboxColors2 = checkboxColorsM11037a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                } else {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        z5 = z4;
                        checkboxColors2 = checkboxColorsM11037a;
                        mutableInteractionSource3 = null;
                    } else {
                        z5 = z4;
                        checkboxColors2 = checkboxColorsM11037a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                }
                Modifier modifier18 = modifier2;
                i10 = i5;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1406741137, i10, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:98)");
                }
                ToggleableState toggleableStateM21933a11 = ToggleableStateKt.m21933a(z2);
                composerMo14944y.mo14936q(1046936362);
                if (function1 != null) {
                    if ((i10 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z7 | ((i10 & 14) == 4);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z8) {
                        objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168197invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168197invoke() {
                                function1.invoke(Boolean.valueOf(!z2));
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168197invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168197invoke() {
                                function1.invoke(Boolean.valueOf(!z2));
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    function0 = (Function0) objMo14909L;
                } else {
                    function0 = null;
                }
                composerMo14944y.mo14933n();
                m11042c(toggleableStateM21933a11, function0, modifier18, z5, checkboxColors2, mutableInteractionSource3, composerMo14944y, i10 & 524160, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier18;
                z6 = z5;
                checkboxColors3 = checkboxColors2;
                mutableInteractionSource4 = mutableInteractionSource3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        z5 = z4;
                        checkboxColors2 = checkboxColorsM11037a;
                        mutableInteractionSource3 = null;
                    } else {
                        z5 = z4;
                        checkboxColors2 = checkboxColorsM11037a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                } else {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        z5 = z4;
                        checkboxColors2 = checkboxColorsM11037a;
                        mutableInteractionSource3 = null;
                    } else {
                        z5 = z4;
                        checkboxColors2 = checkboxColorsM11037a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                }
                Modifier modifier19 = modifier2;
                i10 = i5;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1406741137, i10, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:98)");
                }
                ToggleableState toggleableStateM21933a12 = ToggleableStateKt.m21933a(z2);
                composerMo14944y.mo14936q(1046936362);
                if (function1 != null) {
                    if ((i10 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z7 | ((i10 & 14) == 4);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z8) {
                        objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168197invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168197invoke() {
                                function1.invoke(Boolean.valueOf(!z2));
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168197invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168197invoke() {
                                function1.invoke(Boolean.valueOf(!z2));
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    function0 = (Function0) objMo14909L;
                } else {
                    function0 = null;
                }
                composerMo14944y.mo14933n();
                m11042c(toggleableStateM21933a12, function0, modifier19, z5, checkboxColors2, mutableInteractionSource3, composerMo14944y, i10 & 524160, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier19;
                z6 = z5;
                checkboxColors3 = checkboxColors2;
                mutableInteractionSource4 = mutableInteractionSource3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier110 = modifier2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11050b(Composer composer2, int i13) {
                        CheckboxKt.m11040a(z2, function1, modifier110, z6, checkboxColors3, mutableInteractionSource4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11050b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        z4 = z3;
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                checkboxColorsM11037a = checkboxColors;
                if (composerMo14944y.mo14935p(checkboxColorsM11037a)) {
                    i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i11;
            } else {
                checkboxColorsM11037a = checkboxColors;
            }
            i11 = Segment.SIZE;
            i5 |= i11;
        } else {
            checkboxColorsM11037a = checkboxColors;
        }
        i8 = i4 & 32;
        if (i8 != 0) {
            if ((196608 & i3) == 0) {
                mutableInteractionSource2 = mutableInteractionSource;
                if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i5 |= i9;
            }
            if ((74899 & i5) == 74898) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        z5 = z4;
                        checkboxColors2 = checkboxColorsM11037a;
                        mutableInteractionSource3 = null;
                    } else {
                        z5 = z4;
                        checkboxColors2 = checkboxColorsM11037a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                } else {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        z5 = z4;
                        checkboxColors2 = checkboxColorsM11037a;
                        mutableInteractionSource3 = null;
                    } else {
                        z5 = z4;
                        checkboxColors2 = checkboxColorsM11037a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                }
                Modifier modifier111 = modifier2;
                i10 = i5;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1406741137, i10, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:98)");
                }
                ToggleableState toggleableStateM21933a13 = ToggleableStateKt.m21933a(z2);
                composerMo14944y.mo14936q(1046936362);
                if (function1 != null) {
                    if ((i10 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z7 | ((i10 & 14) == 4);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z8) {
                        objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168197invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168197invoke() {
                                function1.invoke(Boolean.valueOf(!z2));
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168197invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168197invoke() {
                                function1.invoke(Boolean.valueOf(!z2));
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    function0 = (Function0) objMo14909L;
                } else {
                    function0 = null;
                }
                composerMo14944y.mo14933n();
                m11042c(toggleableStateM21933a13, function0, modifier111, z5, checkboxColors2, mutableInteractionSource3, composerMo14944y, i10 & 524160, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier111;
                z6 = z5;
                checkboxColors3 = checkboxColors2;
                mutableInteractionSource4 = mutableInteractionSource3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        z5 = z4;
                        checkboxColors2 = checkboxColorsM11037a;
                        mutableInteractionSource3 = null;
                    } else {
                        z5 = z4;
                        checkboxColors2 = checkboxColorsM11037a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                } else {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        z5 = z4;
                        checkboxColors2 = checkboxColorsM11037a;
                        mutableInteractionSource3 = null;
                    } else {
                        z5 = z4;
                        checkboxColors2 = checkboxColorsM11037a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                }
                Modifier modifier112 = modifier2;
                i10 = i5;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1406741137, i10, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:98)");
                }
                ToggleableState toggleableStateM21933a14 = ToggleableStateKt.m21933a(z2);
                composerMo14944y.mo14936q(1046936362);
                if (function1 != null) {
                    if ((i10 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z7 | ((i10 & 14) == 4);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z8) {
                        objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168197invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168197invoke() {
                                function1.invoke(Boolean.valueOf(!z2));
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168197invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168197invoke() {
                                function1.invoke(Boolean.valueOf(!z2));
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    function0 = (Function0) objMo14909L;
                } else {
                    function0 = null;
                }
                composerMo14944y.mo14933n();
                m11042c(toggleableStateM21933a14, function0, modifier112, z5, checkboxColors2, mutableInteractionSource3, composerMo14944y, i10 & 524160, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier112;
                z6 = z5;
                checkboxColors3 = checkboxColors2;
                mutableInteractionSource4 = mutableInteractionSource3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier113 = modifier2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11050b(Composer composer2, int i13) {
                        CheckboxKt.m11040a(z2, function1, modifier113, z6, checkboxColors3, mutableInteractionSource4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11050b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 196608;
        mutableInteractionSource2 = mutableInteractionSource;
        if ((74899 & i5) == 74898) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i12 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    z4 = true;
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                }
                if (i8 != 0) {
                    z5 = z4;
                    checkboxColors2 = checkboxColorsM11037a;
                    mutableInteractionSource3 = null;
                } else {
                    z5 = z4;
                    checkboxColors2 = checkboxColorsM11037a;
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
            } else {
                if (i12 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    z4 = true;
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                }
                if (i8 != 0) {
                    z5 = z4;
                    checkboxColors2 = checkboxColorsM11037a;
                    mutableInteractionSource3 = null;
                } else {
                    z5 = z4;
                    checkboxColors2 = checkboxColorsM11037a;
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
            }
            Modifier modifier114 = modifier2;
            i10 = i5;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1406741137, i10, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:98)");
            }
            ToggleableState toggleableStateM21933a15 = ToggleableStateKt.m21933a(z2);
            composerMo14944y.mo14936q(1046936362);
            if (function1 != null) {
                if ((i10 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z7 | ((i10 & 14) == 4);
                objMo14909L = composerMo14944y.mo14909L();
                if (z8) {
                    objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168197invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168197invoke() {
                            function1.invoke(Boolean.valueOf(!z2));
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168197invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168197invoke() {
                            function1.invoke(Boolean.valueOf(!z2));
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                function0 = (Function0) objMo14909L;
            } else {
                function0 = null;
            }
            composerMo14944y.mo14933n();
            m11042c(toggleableStateM21933a15, function0, modifier114, z5, checkboxColors2, mutableInteractionSource3, composerMo14944y, i10 & 524160, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier2 = modifier114;
            z6 = z5;
            checkboxColors3 = checkboxColors2;
            mutableInteractionSource4 = mutableInteractionSource3;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i12 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    z4 = true;
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                }
                if (i8 != 0) {
                    z5 = z4;
                    checkboxColors2 = checkboxColorsM11037a;
                    mutableInteractionSource3 = null;
                } else {
                    z5 = z4;
                    checkboxColors2 = checkboxColorsM11037a;
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
            } else {
                if (i12 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    z4 = true;
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                }
                if (i8 != 0) {
                    z5 = z4;
                    checkboxColors2 = checkboxColorsM11037a;
                    mutableInteractionSource3 = null;
                } else {
                    z5 = z4;
                    checkboxColors2 = checkboxColorsM11037a;
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
            }
            Modifier modifier115 = modifier2;
            i10 = i5;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1406741137, i10, -1, "androidx.compose.material3.Checkbox (Checkbox.kt:98)");
            }
            ToggleableState toggleableStateM21933a16 = ToggleableStateKt.m21933a(z2);
            composerMo14944y.mo14936q(1046936362);
            if (function1 != null) {
                if ((i10 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z7 | ((i10 & 14) == 4);
                objMo14909L = composerMo14944y.mo14909L();
                if (z8) {
                    objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168197invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168197invoke() {
                            function1.invoke(Boolean.valueOf(!z2));
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168197invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168197invoke() {
                            function1.invoke(Boolean.valueOf(!z2));
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                function0 = (Function0) objMo14909L;
            } else {
                function0 = null;
            }
            composerMo14944y.mo14933n();
            m11042c(toggleableStateM21933a16, function0, modifier115, z5, checkboxColors2, mutableInteractionSource3, composerMo14944y, i10 & 524160, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier2 = modifier115;
            z6 = z5;
            checkboxColors3 = checkboxColors2;
            mutableInteractionSource4 = mutableInteractionSource3;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier116 = modifier2;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CheckboxKt$Checkbox$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11050b(Composer composer2, int i13) {
                    CheckboxKt.m11040a(z2, function1, modifier116, z6, checkboxColors3, mutableInteractionSource4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11050b((Composer) obj, ((Number) obj2).intValue());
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
    public static final void m11041b(final boolean z2, final ToggleableState toggleableState, final Modifier modifier, final CheckboxColors checkboxColors, Composer composer, final int i3) {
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
        final State stateM11035c;
        final State stateM11034b;
        final State stateM11033a;
        boolean zMo14935p;
        Object objMo14909L2;
        Composer composerMo14944y = composer.mo14944y(2007131616);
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
                ComposerKt.m15078S(2007131616, i8, -1, "androidx.compose.material3.CheckboxImpl (Checkbox.kt:271)");
            }
            int i9 = i8 >> 3;
            int i10 = i9 & 14;
            Transition transitionM3665h = TransitionKt.m3665h(toggleableState, null, composerMo14944y, i10, 2);
            CheckboxKt$CheckboxImpl$checkDrawFraction$1 checkboxKt$CheckboxImpl$checkDrawFraction$1 = new Function3<Transition.Segment<ToggleableState>, Composer, Integer, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.material3.CheckboxKt$CheckboxImpl$checkDrawFraction$1
                /* JADX INFO: renamed from: b */
                public final FiniteAnimationSpec m11054b(Transition.Segment segment, Composer composer2, int i11) {
                    FiniteAnimationSpec finiteAnimationSpecM3253i;
                    composer2.mo14936q(1373301606);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1373301606, i11, -1, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:276)");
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
                    return m11054b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            };
            FloatCompanionObject floatCompanionObject = FloatCompanionObject.f175956a;
            TwoWayConverter twoWayConverterM3696i = VectorConvertersKt.m3696i(floatCompanionObject);
            ToggleableState toggleableState2 = (ToggleableState) transitionM3665h.m3604i();
            composerMo14944y.mo14936q(1800065638);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1800065638, 0, -1, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:283)");
            }
            int[] iArr = WhenMappings.f16592a;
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
            composerMo14944y.mo14936q(1800065638);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1800065638, 0, -1, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:283)");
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
                stateM3661d = TransitionKt.m3661d(transitionM3665h, fValueOf, Float.valueOf(f4), (FiniteAnimationSpec) checkboxKt$CheckboxImpl$checkDrawFraction$1.invoke(transitionM3665h.m3610o(), composerMo14944y, 0), twoWayConverterM3696i, "FloatAnimation", composerMo14944y, 0);
                CheckboxKt$CheckboxImpl$checkCenterGravitationShiftFraction$1 checkboxKt$CheckboxImpl$checkCenterGravitationShiftFraction$1 = new Function3<Transition.Segment<ToggleableState>, Composer, Integer, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.material3.CheckboxKt$CheckboxImpl$checkCenterGravitationShiftFraction$1
                    /* JADX INFO: renamed from: b */
                    public final FiniteAnimationSpec m11053b(Transition.Segment segment, Composer composer2, int i13) {
                        FiniteAnimationSpec finiteAnimationSpecM3253i;
                        composer2.mo14936q(-1324481169);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1324481169, i13, -1, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:293)");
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
                        return m11053b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                    }
                };
                TwoWayConverter twoWayConverterM3696i2 = VectorConvertersKt.m3696i(floatCompanionObject);
                ToggleableState toggleableState4 = (ToggleableState) transitionM3665h.m3604i();
                composerMo14944y.mo14936q(-1426969489);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1426969489, 0, -1, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:300)");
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
                composerMo14944y.mo14936q(-1426969489);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1426969489, 0, -1, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:300)");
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
                stateM3661d2 = TransitionKt.m3661d(transitionM3665h, fValueOf2, Float.valueOf(f6), (FiniteAnimationSpec) checkboxKt$CheckboxImpl$checkCenterGravitationShiftFraction$1.invoke(transitionM3665h.m3610o(), composerMo14944y, 0), twoWayConverterM3696i2, "FloatAnimation", composerMo14944y, 0);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = new CheckDrawingCache(null, null, null, 7, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                checkDrawingCache = (CheckDrawingCache) objMo14909L;
                stateM11035c = checkboxColors.m11035c(toggleableState, composerMo14944y, i10 | ((i8 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                int i13 = (i9 & 896) | (i8 & WebSocketProtocol.PAYLOAD_SHORT);
                stateM11034b = checkboxColors.m11034b(z2, toggleableState, composerMo14944y, i13);
                stateM11033a = checkboxColors.m11033a(z2, toggleableState, composerMo14944y, i13);
                Modifier modifierM5469o = SizeKt.m5469o(SizeKt.m5452E(modifier, Alignment.INSTANCE.m16913e(), false, 2, null), f16558b);
                zMo14935p = composerMo14944y.mo14935p(stateM11034b) | composerMo14944y.mo14935p(stateM11033a) | composerMo14944y.mo14935p(stateM11035c) | composerMo14944y.mo14935p(stateM3661d) | composerMo14944y.mo14935p(stateM3661d2);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p || objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.CheckboxKt$CheckboxImpl$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11051b(DrawScope drawScope) {
                            float fFloor = (float) Math.floor(drawScope.mo4383D1(CheckboxKt.f16559c));
                            CheckboxKt.m11048i(drawScope, ((Color) stateM11034b.getValue()).getValue(), ((Color) stateM11033a.getValue()).getValue(), drawScope.mo4383D1(CheckboxKt.f16560d), fFloor);
                            CheckboxKt.m11049j(drawScope, ((Color) stateM11035c.getValue()).getValue(), ((Number) stateM3661d.getValue()).floatValue(), ((Number) stateM3661d2.getValue()).floatValue(), fFloor, checkDrawingCache);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m11051b((DrawScope) obj);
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
            stateM3661d = TransitionKt.m3661d(transitionM3665h, fValueOf, Float.valueOf(f4), (FiniteAnimationSpec) checkboxKt$CheckboxImpl$checkDrawFraction$1.invoke(transitionM3665h.m3610o(), composerMo14944y, 0), twoWayConverterM3696i, "FloatAnimation", composerMo14944y, 0);
            CheckboxKt$CheckboxImpl$checkCenterGravitationShiftFraction$1 checkboxKt$CheckboxImpl$checkCenterGravitationShiftFraction$2 = new Function3<Transition.Segment<ToggleableState>, Composer, Integer, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.material3.CheckboxKt$CheckboxImpl$checkCenterGravitationShiftFraction$1
                /* JADX INFO: renamed from: b */
                public final FiniteAnimationSpec m11053b(Transition.Segment segment, Composer composer2, int i14) {
                    FiniteAnimationSpec finiteAnimationSpecM3253i;
                    composer2.mo14936q(-1324481169);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1324481169, i14, -1, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:293)");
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
                    return m11053b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            };
            TwoWayConverter twoWayConverterM3696i3 = VectorConvertersKt.m3696i(floatCompanionObject);
            ToggleableState toggleableState6 = (ToggleableState) transitionM3665h.m3604i();
            composerMo14944y.mo14936q(-1426969489);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1426969489, 0, -1, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:300)");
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
            composerMo14944y.mo14936q(-1426969489);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1426969489, 0, -1, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:300)");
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
            stateM3661d2 = TransitionKt.m3661d(transitionM3665h, fValueOf3, Float.valueOf(f6), (FiniteAnimationSpec) checkboxKt$CheckboxImpl$checkCenterGravitationShiftFraction$2.invoke(transitionM3665h.m3610o(), composerMo14944y, 0), twoWayConverterM3696i3, "FloatAnimation", composerMo14944y, 0);
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = new CheckDrawingCache(null, null, null, 7, null);
                composerMo14944y.mo14902E(objMo14909L);
            }
            checkDrawingCache = (CheckDrawingCache) objMo14909L;
            stateM11035c = checkboxColors.m11035c(toggleableState, composerMo14944y, i10 | ((i8 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
            int i14 = (i9 & 896) | (i8 & WebSocketProtocol.PAYLOAD_SHORT);
            stateM11034b = checkboxColors.m11034b(z2, toggleableState, composerMo14944y, i14);
            stateM11033a = checkboxColors.m11033a(z2, toggleableState, composerMo14944y, i14);
            Modifier modifierM5469o2 = SizeKt.m5469o(SizeKt.m5452E(modifier, Alignment.INSTANCE.m16913e(), false, 2, null), f16558b);
            zMo14935p = composerMo14944y.mo14935p(stateM11034b) | composerMo14944y.mo14935p(stateM11033a) | composerMo14944y.mo14935p(stateM11035c) | composerMo14944y.mo14935p(stateM3661d) | composerMo14944y.mo14935p(stateM3661d2);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.CheckboxKt$CheckboxImpl$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11051b(DrawScope drawScope) {
                        float fFloor = (float) Math.floor(drawScope.mo4383D1(CheckboxKt.f16559c));
                        CheckboxKt.m11048i(drawScope, ((Color) stateM11034b.getValue()).getValue(), ((Color) stateM11033a.getValue()).getValue(), drawScope.mo4383D1(CheckboxKt.f16560d), fFloor);
                        CheckboxKt.m11049j(drawScope, ((Color) stateM11035c.getValue()).getValue(), ((Number) stateM3661d.getValue()).floatValue(), ((Number) stateM3661d2.getValue()).floatValue(), fFloor, checkDrawingCache);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m11051b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.CheckboxKt$CheckboxImpl$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11051b(DrawScope drawScope) {
                        float fFloor = (float) Math.floor(drawScope.mo4383D1(CheckboxKt.f16559c));
                        CheckboxKt.m11048i(drawScope, ((Color) stateM11034b.getValue()).getValue(), ((Color) stateM11033a.getValue()).getValue(), drawScope.mo4383D1(CheckboxKt.f16560d), fFloor);
                        CheckboxKt.m11049j(drawScope, ((Color) stateM11035c.getValue()).getValue(), ((Number) stateM3661d.getValue()).floatValue(), ((Number) stateM3661d2.getValue()).floatValue(), fFloor, checkDrawingCache);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m11051b((DrawScope) obj);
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
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CheckboxKt$CheckboxImpl$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11052b(Composer composer2, int i15) {
                    CheckboxKt.m11041b(z2, toggleableState, modifier, checkboxColors, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11052b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x015e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0168  */
    /* JADX WARN: Code duplicated, block: B:104:0x016f  */
    /* JADX WARN: Code duplicated, block: B:107:0x019e  */
    /* JADX WARN: Code duplicated, block: B:111:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x005f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0064  */
    /* JADX WARN: Code duplicated, block: B:40:0x0068  */
    /* JADX WARN: Code duplicated, block: B:42:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:47:0x007a  */
    /* JADX WARN: Code duplicated, block: B:49:0x007e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:55:0x008f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0097  */
    /* JADX WARN: Code duplicated, block: B:60:0x009b  */
    /* JADX WARN: Code duplicated, block: B:62:0x009e  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:91:0x0100  */
    /* JADX WARN: Code duplicated, block: B:93:0x010a  */
    /* JADX WARN: Code duplicated, block: B:96:0x011b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0129  */
    /* JADX INFO: renamed from: c */
    public static final void m11042c(final ToggleableState toggleableState, final Function0 function0, Modifier modifier, boolean z2, CheckboxColors checkboxColors, MutableInteractionSource mutableInteractionSource, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        boolean z3;
        int i7;
        CheckboxColors checkboxColorsM11037a;
        int i8;
        MutableInteractionSource mutableInteractionSource2;
        int i9;
        MutableInteractionSource mutableInteractionSource3;
        int i10;
        Modifier modifierM6847e;
        Modifier modifierM11928b;
        final Modifier modifier3;
        final boolean z4;
        final CheckboxColors checkboxColors2;
        final MutableInteractionSource mutableInteractionSource4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i11;
        Composer composerMo14944y = composer.mo14944y(-1608358065);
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
        int i12 = i4 & 4;
        if (i12 == 0) {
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
                if ((i3 & 24576) == 0) {
                    if ((i4 & 16) == 0) {
                        checkboxColorsM11037a = checkboxColors;
                        if (composerMo14944y.mo14935p(checkboxColorsM11037a)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i5 |= i11;
                    } else {
                        checkboxColorsM11037a = checkboxColors;
                    }
                    i11 = Segment.SIZE;
                    i5 |= i11;
                } else {
                    checkboxColorsM11037a = checkboxColors;
                }
                i8 = i4 & 32;
                if (i8 != 0) {
                    if ((196608 & i3) == 0) {
                        mutableInteractionSource2 = mutableInteractionSource;
                        if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i5 |= i9;
                    }
                    if ((74899 & i5) == 74898 || !composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i12 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier2;
                            }
                            if (i6 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                            }
                            if (i8 != 0) {
                                mutableInteractionSource3 = null;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource2;
                            }
                            i10 = i5;
                        } else {
                            composerMo14944y.mo14930k();
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                            }
                            i10 = i5;
                            z3 = z3;
                            checkboxColorsM11037a = checkboxColorsM11037a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1608358065, i10, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:151)");
                        }
                        composerMo14944y.mo14936q(-97239746);
                        if (function0 != null) {
                            modifierM6847e = ToggleableKt.m6847e(Modifier.INSTANCE, toggleableState, mutableInteractionSource3, RippleKt.m12530d(false, C1840Dp.m23553h(CheckboxTokens.f22734a.m14058d() / 2), 0L, composerMo14944y, 54, 4), z3, Role.m21687h(Role.INSTANCE.m21695b()), function0);
                        } else {
                            modifierM6847e = Modifier.INSTANCE;
                        }
                        composerMo14944y.mo14933n();
                        if (function0 != null) {
                            modifierM11928b = InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE);
                        } else {
                            modifierM11928b = Modifier.INSTANCE;
                        }
                        m11041b(z3, toggleableState, PaddingKt.m5391i(modifier2.mo2732j0(modifierM11928b).mo2732j0(modifierM6847e), f16557a), checkboxColorsM11037a, composerMo14944y, ((i10 >> 9) & 14) | ((i10 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i10 >> 3) & 7168));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        z4 = z3;
                        checkboxColors2 = checkboxColorsM11037a;
                        mutableInteractionSource4 = mutableInteractionSource3;
                    } else {
                        composerMo14944y.mo14930k();
                        modifier3 = modifier2;
                        z4 = z3;
                        checkboxColors2 = checkboxColorsM11037a;
                        composerMo14944y = composerMo14944y;
                        mutableInteractionSource4 = mutableInteractionSource2;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CheckboxKt$TriStateCheckbox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11055b(Composer composer2, int i13) {
                                CheckboxKt.m11042c(toggleableState, function0, modifier3, z4, checkboxColors2, mutableInteractionSource4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11055b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                mutableInteractionSource2 = mutableInteractionSource;
                if ((74899 & i5) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        i10 = i5;
                    } else {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        i10 = i5;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1608358065, i10, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:151)");
                    }
                    composerMo14944y.mo14936q(-97239746);
                    if (function0 != null) {
                        modifierM6847e = ToggleableKt.m6847e(Modifier.INSTANCE, toggleableState, mutableInteractionSource3, RippleKt.m12530d(false, C1840Dp.m23553h(CheckboxTokens.f22734a.m14058d() / 2), 0L, composerMo14944y, 54, 4), z3, Role.m21687h(Role.INSTANCE.m21695b()), function0);
                    } else {
                        modifierM6847e = Modifier.INSTANCE;
                    }
                    composerMo14944y.mo14933n();
                    if (function0 != null) {
                        modifierM11928b = InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE);
                    } else {
                        modifierM11928b = Modifier.INSTANCE;
                    }
                    m11041b(z3, toggleableState, PaddingKt.m5391i(modifier2.mo2732j0(modifierM11928b).mo2732j0(modifierM6847e), f16557a), checkboxColorsM11037a, composerMo14944y, ((i10 >> 9) & 14) | ((i10 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i10 >> 3) & 7168));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z4 = z3;
                    checkboxColors2 = checkboxColorsM11037a;
                    mutableInteractionSource4 = mutableInteractionSource3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        i10 = i5;
                    } else {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        i10 = i5;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1608358065, i10, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:151)");
                    }
                    composerMo14944y.mo14936q(-97239746);
                    if (function0 != null) {
                        modifierM6847e = ToggleableKt.m6847e(Modifier.INSTANCE, toggleableState, mutableInteractionSource3, RippleKt.m12530d(false, C1840Dp.m23553h(CheckboxTokens.f22734a.m14058d() / 2), 0L, composerMo14944y, 54, 4), z3, Role.m21687h(Role.INSTANCE.m21695b()), function0);
                    } else {
                        modifierM6847e = Modifier.INSTANCE;
                    }
                    composerMo14944y.mo14933n();
                    if (function0 != null) {
                        modifierM11928b = InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE);
                    } else {
                        modifierM11928b = Modifier.INSTANCE;
                    }
                    m11041b(z3, toggleableState, PaddingKt.m5391i(modifier2.mo2732j0(modifierM11928b).mo2732j0(modifierM6847e), f16557a), checkboxColorsM11037a, composerMo14944y, ((i10 >> 9) & 14) | ((i10 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i10 >> 3) & 7168));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z4 = z3;
                    checkboxColors2 = checkboxColorsM11037a;
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CheckboxKt$TriStateCheckbox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11055b(Composer composer2, int i13) {
                            CheckboxKt.m11042c(toggleableState, function0, modifier3, z4, checkboxColors2, mutableInteractionSource4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11055b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            z3 = z2;
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    checkboxColorsM11037a = checkboxColors;
                    if (composerMo14944y.mo14935p(checkboxColorsM11037a)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i11;
                } else {
                    checkboxColorsM11037a = checkboxColors;
                }
                i11 = Segment.SIZE;
                i5 |= i11;
            } else {
                checkboxColorsM11037a = checkboxColors;
            }
            i8 = i4 & 32;
            if (i8 != 0) {
                if ((196608 & i3) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((74899 & i5) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        i10 = i5;
                    } else {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        i10 = i5;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1608358065, i10, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:151)");
                    }
                    composerMo14944y.mo14936q(-97239746);
                    if (function0 != null) {
                        modifierM6847e = ToggleableKt.m6847e(Modifier.INSTANCE, toggleableState, mutableInteractionSource3, RippleKt.m12530d(false, C1840Dp.m23553h(CheckboxTokens.f22734a.m14058d() / 2), 0L, composerMo14944y, 54, 4), z3, Role.m21687h(Role.INSTANCE.m21695b()), function0);
                    } else {
                        modifierM6847e = Modifier.INSTANCE;
                    }
                    composerMo14944y.mo14933n();
                    if (function0 != null) {
                        modifierM11928b = InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE);
                    } else {
                        modifierM11928b = Modifier.INSTANCE;
                    }
                    m11041b(z3, toggleableState, PaddingKt.m5391i(modifier2.mo2732j0(modifierM11928b).mo2732j0(modifierM6847e), f16557a), checkboxColorsM11037a, composerMo14944y, ((i10 >> 9) & 14) | ((i10 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i10 >> 3) & 7168));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z4 = z3;
                    checkboxColors2 = checkboxColorsM11037a;
                    mutableInteractionSource4 = mutableInteractionSource3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        i10 = i5;
                    } else {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        i10 = i5;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1608358065, i10, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:151)");
                    }
                    composerMo14944y.mo14936q(-97239746);
                    if (function0 != null) {
                        modifierM6847e = ToggleableKt.m6847e(Modifier.INSTANCE, toggleableState, mutableInteractionSource3, RippleKt.m12530d(false, C1840Dp.m23553h(CheckboxTokens.f22734a.m14058d() / 2), 0L, composerMo14944y, 54, 4), z3, Role.m21687h(Role.INSTANCE.m21695b()), function0);
                    } else {
                        modifierM6847e = Modifier.INSTANCE;
                    }
                    composerMo14944y.mo14933n();
                    if (function0 != null) {
                        modifierM11928b = InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE);
                    } else {
                        modifierM11928b = Modifier.INSTANCE;
                    }
                    m11041b(z3, toggleableState, PaddingKt.m5391i(modifier2.mo2732j0(modifierM11928b).mo2732j0(modifierM6847e), f16557a), checkboxColorsM11037a, composerMo14944y, ((i10 >> 9) & 14) | ((i10 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i10 >> 3) & 7168));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z4 = z3;
                    checkboxColors2 = checkboxColorsM11037a;
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CheckboxKt$TriStateCheckbox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11055b(Composer composer2, int i13) {
                            CheckboxKt.m11042c(toggleableState, function0, modifier3, z4, checkboxColors2, mutableInteractionSource4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11055b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((74899 & i5) == 74898) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    i10 = i5;
                } else {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    i10 = i5;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1608358065, i10, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:151)");
                }
                composerMo14944y.mo14936q(-97239746);
                if (function0 != null) {
                    modifierM6847e = ToggleableKt.m6847e(Modifier.INSTANCE, toggleableState, mutableInteractionSource3, RippleKt.m12530d(false, C1840Dp.m23553h(CheckboxTokens.f22734a.m14058d() / 2), 0L, composerMo14944y, 54, 4), z3, Role.m21687h(Role.INSTANCE.m21695b()), function0);
                } else {
                    modifierM6847e = Modifier.INSTANCE;
                }
                composerMo14944y.mo14933n();
                if (function0 != null) {
                    modifierM11928b = InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE);
                } else {
                    modifierM11928b = Modifier.INSTANCE;
                }
                m11041b(z3, toggleableState, PaddingKt.m5391i(modifier2.mo2732j0(modifierM11928b).mo2732j0(modifierM6847e), f16557a), checkboxColorsM11037a, composerMo14944y, ((i10 >> 9) & 14) | ((i10 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i10 >> 3) & 7168));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                z4 = z3;
                checkboxColors2 = checkboxColorsM11037a;
                mutableInteractionSource4 = mutableInteractionSource3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    i10 = i5;
                } else {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    i10 = i5;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1608358065, i10, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:151)");
                }
                composerMo14944y.mo14936q(-97239746);
                if (function0 != null) {
                    modifierM6847e = ToggleableKt.m6847e(Modifier.INSTANCE, toggleableState, mutableInteractionSource3, RippleKt.m12530d(false, C1840Dp.m23553h(CheckboxTokens.f22734a.m14058d() / 2), 0L, composerMo14944y, 54, 4), z3, Role.m21687h(Role.INSTANCE.m21695b()), function0);
                } else {
                    modifierM6847e = Modifier.INSTANCE;
                }
                composerMo14944y.mo14933n();
                if (function0 != null) {
                    modifierM11928b = InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE);
                } else {
                    modifierM11928b = Modifier.INSTANCE;
                }
                m11041b(z3, toggleableState, PaddingKt.m5391i(modifier2.mo2732j0(modifierM11928b).mo2732j0(modifierM6847e), f16557a), checkboxColorsM11037a, composerMo14944y, ((i10 >> 9) & 14) | ((i10 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i10 >> 3) & 7168));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                z4 = z3;
                checkboxColors2 = checkboxColorsM11037a;
                mutableInteractionSource4 = mutableInteractionSource3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CheckboxKt$TriStateCheckbox$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11055b(Composer composer2, int i13) {
                        CheckboxKt.m11042c(toggleableState, function0, modifier3, z4, checkboxColors2, mutableInteractionSource4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11055b((Composer) obj, ((Number) obj2).intValue());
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
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    checkboxColorsM11037a = checkboxColors;
                    if (composerMo14944y.mo14935p(checkboxColorsM11037a)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i11;
                } else {
                    checkboxColorsM11037a = checkboxColors;
                }
                i11 = Segment.SIZE;
                i5 |= i11;
            } else {
                checkboxColorsM11037a = checkboxColors;
            }
            i8 = i4 & 32;
            if (i8 != 0) {
                if ((196608 & i3) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((74899 & i5) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        i10 = i5;
                    } else {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        i10 = i5;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1608358065, i10, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:151)");
                    }
                    composerMo14944y.mo14936q(-97239746);
                    if (function0 != null) {
                        modifierM6847e = ToggleableKt.m6847e(Modifier.INSTANCE, toggleableState, mutableInteractionSource3, RippleKt.m12530d(false, C1840Dp.m23553h(CheckboxTokens.f22734a.m14058d() / 2), 0L, composerMo14944y, 54, 4), z3, Role.m21687h(Role.INSTANCE.m21695b()), function0);
                    } else {
                        modifierM6847e = Modifier.INSTANCE;
                    }
                    composerMo14944y.mo14933n();
                    if (function0 != null) {
                        modifierM11928b = InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE);
                    } else {
                        modifierM11928b = Modifier.INSTANCE;
                    }
                    m11041b(z3, toggleableState, PaddingKt.m5391i(modifier2.mo2732j0(modifierM11928b).mo2732j0(modifierM6847e), f16557a), checkboxColorsM11037a, composerMo14944y, ((i10 >> 9) & 14) | ((i10 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i10 >> 3) & 7168));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z4 = z3;
                    checkboxColors2 = checkboxColorsM11037a;
                    mutableInteractionSource4 = mutableInteractionSource3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        i10 = i5;
                    } else {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier2;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        i10 = i5;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1608358065, i10, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:151)");
                    }
                    composerMo14944y.mo14936q(-97239746);
                    if (function0 != null) {
                        modifierM6847e = ToggleableKt.m6847e(Modifier.INSTANCE, toggleableState, mutableInteractionSource3, RippleKt.m12530d(false, C1840Dp.m23553h(CheckboxTokens.f22734a.m14058d() / 2), 0L, composerMo14944y, 54, 4), z3, Role.m21687h(Role.INSTANCE.m21695b()), function0);
                    } else {
                        modifierM6847e = Modifier.INSTANCE;
                    }
                    composerMo14944y.mo14933n();
                    if (function0 != null) {
                        modifierM11928b = InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE);
                    } else {
                        modifierM11928b = Modifier.INSTANCE;
                    }
                    m11041b(z3, toggleableState, PaddingKt.m5391i(modifier2.mo2732j0(modifierM11928b).mo2732j0(modifierM6847e), f16557a), checkboxColorsM11037a, composerMo14944y, ((i10 >> 9) & 14) | ((i10 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i10 >> 3) & 7168));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z4 = z3;
                    checkboxColors2 = checkboxColorsM11037a;
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CheckboxKt$TriStateCheckbox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11055b(Composer composer2, int i13) {
                            CheckboxKt.m11042c(toggleableState, function0, modifier3, z4, checkboxColors2, mutableInteractionSource4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11055b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((74899 & i5) == 74898) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    i10 = i5;
                } else {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    i10 = i5;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1608358065, i10, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:151)");
                }
                composerMo14944y.mo14936q(-97239746);
                if (function0 != null) {
                    modifierM6847e = ToggleableKt.m6847e(Modifier.INSTANCE, toggleableState, mutableInteractionSource3, RippleKt.m12530d(false, C1840Dp.m23553h(CheckboxTokens.f22734a.m14058d() / 2), 0L, composerMo14944y, 54, 4), z3, Role.m21687h(Role.INSTANCE.m21695b()), function0);
                } else {
                    modifierM6847e = Modifier.INSTANCE;
                }
                composerMo14944y.mo14933n();
                if (function0 != null) {
                    modifierM11928b = InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE);
                } else {
                    modifierM11928b = Modifier.INSTANCE;
                }
                m11041b(z3, toggleableState, PaddingKt.m5391i(modifier2.mo2732j0(modifierM11928b).mo2732j0(modifierM6847e), f16557a), checkboxColorsM11037a, composerMo14944y, ((i10 >> 9) & 14) | ((i10 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i10 >> 3) & 7168));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                z4 = z3;
                checkboxColors2 = checkboxColorsM11037a;
                mutableInteractionSource4 = mutableInteractionSource3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    i10 = i5;
                } else {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    i10 = i5;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1608358065, i10, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:151)");
                }
                composerMo14944y.mo14936q(-97239746);
                if (function0 != null) {
                    modifierM6847e = ToggleableKt.m6847e(Modifier.INSTANCE, toggleableState, mutableInteractionSource3, RippleKt.m12530d(false, C1840Dp.m23553h(CheckboxTokens.f22734a.m14058d() / 2), 0L, composerMo14944y, 54, 4), z3, Role.m21687h(Role.INSTANCE.m21695b()), function0);
                } else {
                    modifierM6847e = Modifier.INSTANCE;
                }
                composerMo14944y.mo14933n();
                if (function0 != null) {
                    modifierM11928b = InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE);
                } else {
                    modifierM11928b = Modifier.INSTANCE;
                }
                m11041b(z3, toggleableState, PaddingKt.m5391i(modifier2.mo2732j0(modifierM11928b).mo2732j0(modifierM6847e), f16557a), checkboxColorsM11037a, composerMo14944y, ((i10 >> 9) & 14) | ((i10 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i10 >> 3) & 7168));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                z4 = z3;
                checkboxColors2 = checkboxColorsM11037a;
                mutableInteractionSource4 = mutableInteractionSource3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CheckboxKt$TriStateCheckbox$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11055b(Composer composer2, int i13) {
                        CheckboxKt.m11042c(toggleableState, function0, modifier3, z4, checkboxColors2, mutableInteractionSource4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11055b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        z3 = z2;
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                checkboxColorsM11037a = checkboxColors;
                if (composerMo14944y.mo14935p(checkboxColorsM11037a)) {
                    i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i11;
            } else {
                checkboxColorsM11037a = checkboxColors;
            }
            i11 = Segment.SIZE;
            i5 |= i11;
        } else {
            checkboxColorsM11037a = checkboxColors;
        }
        i8 = i4 & 32;
        if (i8 != 0) {
            if ((196608 & i3) == 0) {
                mutableInteractionSource2 = mutableInteractionSource;
                if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i5 |= i9;
            }
            if ((74899 & i5) == 74898) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    i10 = i5;
                } else {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    i10 = i5;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1608358065, i10, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:151)");
                }
                composerMo14944y.mo14936q(-97239746);
                if (function0 != null) {
                    modifierM6847e = ToggleableKt.m6847e(Modifier.INSTANCE, toggleableState, mutableInteractionSource3, RippleKt.m12530d(false, C1840Dp.m23553h(CheckboxTokens.f22734a.m14058d() / 2), 0L, composerMo14944y, 54, 4), z3, Role.m21687h(Role.INSTANCE.m21695b()), function0);
                } else {
                    modifierM6847e = Modifier.INSTANCE;
                }
                composerMo14944y.mo14933n();
                if (function0 != null) {
                    modifierM11928b = InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE);
                } else {
                    modifierM11928b = Modifier.INSTANCE;
                }
                m11041b(z3, toggleableState, PaddingKt.m5391i(modifier2.mo2732j0(modifierM11928b).mo2732j0(modifierM6847e), f16557a), checkboxColorsM11037a, composerMo14944y, ((i10 >> 9) & 14) | ((i10 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i10 >> 3) & 7168));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                z4 = z3;
                checkboxColors2 = checkboxColorsM11037a;
                mutableInteractionSource4 = mutableInteractionSource3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    i10 = i5;
                } else {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier2;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    i10 = i5;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1608358065, i10, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:151)");
                }
                composerMo14944y.mo14936q(-97239746);
                if (function0 != null) {
                    modifierM6847e = ToggleableKt.m6847e(Modifier.INSTANCE, toggleableState, mutableInteractionSource3, RippleKt.m12530d(false, C1840Dp.m23553h(CheckboxTokens.f22734a.m14058d() / 2), 0L, composerMo14944y, 54, 4), z3, Role.m21687h(Role.INSTANCE.m21695b()), function0);
                } else {
                    modifierM6847e = Modifier.INSTANCE;
                }
                composerMo14944y.mo14933n();
                if (function0 != null) {
                    modifierM11928b = InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE);
                } else {
                    modifierM11928b = Modifier.INSTANCE;
                }
                m11041b(z3, toggleableState, PaddingKt.m5391i(modifier2.mo2732j0(modifierM11928b).mo2732j0(modifierM6847e), f16557a), checkboxColorsM11037a, composerMo14944y, ((i10 >> 9) & 14) | ((i10 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i10 >> 3) & 7168));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                z4 = z3;
                checkboxColors2 = checkboxColorsM11037a;
                mutableInteractionSource4 = mutableInteractionSource3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CheckboxKt$TriStateCheckbox$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11055b(Composer composer2, int i13) {
                        CheckboxKt.m11042c(toggleableState, function0, modifier3, z4, checkboxColors2, mutableInteractionSource4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11055b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 196608;
        mutableInteractionSource2 = mutableInteractionSource;
        if ((74899 & i5) == 74898) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i12 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier2;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                }
                if (i8 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                i10 = i5;
            } else {
                if (i12 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier2;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                }
                if (i8 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                i10 = i5;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1608358065, i10, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:151)");
            }
            composerMo14944y.mo14936q(-97239746);
            if (function0 != null) {
                modifierM6847e = ToggleableKt.m6847e(Modifier.INSTANCE, toggleableState, mutableInteractionSource3, RippleKt.m12530d(false, C1840Dp.m23553h(CheckboxTokens.f22734a.m14058d() / 2), 0L, composerMo14944y, 54, 4), z3, Role.m21687h(Role.INSTANCE.m21695b()), function0);
            } else {
                modifierM6847e = Modifier.INSTANCE;
            }
            composerMo14944y.mo14933n();
            if (function0 != null) {
                modifierM11928b = InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE);
            } else {
                modifierM11928b = Modifier.INSTANCE;
            }
            m11041b(z3, toggleableState, PaddingKt.m5391i(modifier2.mo2732j0(modifierM11928b).mo2732j0(modifierM6847e), f16557a), checkboxColorsM11037a, composerMo14944y, ((i10 >> 9) & 14) | ((i10 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i10 >> 3) & 7168));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier2;
            z4 = z3;
            checkboxColors2 = checkboxColorsM11037a;
            mutableInteractionSource4 = mutableInteractionSource3;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i12 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier2;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                }
                if (i8 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                i10 = i5;
            } else {
                if (i12 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier2;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    checkboxColorsM11037a = CheckboxDefaults.f16555a.m11037a(composerMo14944y, 6);
                }
                if (i8 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                i10 = i5;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1608358065, i10, -1, "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:151)");
            }
            composerMo14944y.mo14936q(-97239746);
            if (function0 != null) {
                modifierM6847e = ToggleableKt.m6847e(Modifier.INSTANCE, toggleableState, mutableInteractionSource3, RippleKt.m12530d(false, C1840Dp.m23553h(CheckboxTokens.f22734a.m14058d() / 2), 0L, composerMo14944y, 54, 4), z3, Role.m21687h(Role.INSTANCE.m21695b()), function0);
            } else {
                modifierM6847e = Modifier.INSTANCE;
            }
            composerMo14944y.mo14933n();
            if (function0 != null) {
                modifierM11928b = InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE);
            } else {
                modifierM11928b = Modifier.INSTANCE;
            }
            m11041b(z3, toggleableState, PaddingKt.m5391i(modifier2.mo2732j0(modifierM11928b).mo2732j0(modifierM6847e), f16557a), checkboxColorsM11037a, composerMo14944y, ((i10 >> 9) & 14) | ((i10 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i10 >> 3) & 7168));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier2;
            z4 = z3;
            checkboxColors2 = checkboxColorsM11037a;
            mutableInteractionSource4 = mutableInteractionSource3;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CheckboxKt$TriStateCheckbox$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11055b(Composer composer2, int i13) {
                    CheckboxKt.m11042c(toggleableState, function0, modifier3, z4, checkboxColors2, mutableInteractionSource4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11055b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m11048i(DrawScope drawScope, long j3, long j4, float f3, float f4) {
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
    /* JADX INFO: renamed from: j */
    public static final void m11049j(DrawScope drawScope, long j3, float f3, float f4, float f5, CheckDrawingCache checkDrawingCache) {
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
