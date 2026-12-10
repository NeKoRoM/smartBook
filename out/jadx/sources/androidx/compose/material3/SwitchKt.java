package androidx.compose.material3;

import androidx.compose.animation.core.SnapSpec;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.selection.ToggleableKt;
import androidx.compose.material3.tokens.SwitchTokens;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.semantics.Role;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001an\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0015\b\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\u0002\b\b2\b\b\u0002\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001aT\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0013\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\u0002\b\b2\u0006\u0010\u000e\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\"\u001a\u0010\u001a\u001a\u00020\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u001a\u0010\u001c\u001a\u00020\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019\"\u0014\u0010\u001e\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0017\"\u0014\u0010 \u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0017\"\u0014\u0010\"\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0017\"\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&\"\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020$0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, m150671d2 = {"", "checked", "Lkotlin/Function1;", "", "onCheckedChange", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "thumbContent", "enabled", "Landroidx/compose/material3/SwitchColors;", "colors", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "a", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/SwitchColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/foundation/interaction/InteractionSource;", "Landroidx/compose/ui/graphics/Shape;", "thumbShape", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/Modifier;ZZLandroidx/compose/material3/SwitchColors;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/unit/Dp;", "F", "i", "()F", "ThumbDiameter", "j", "UncheckedThumbDiameter", "c", "SwitchWidth", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "SwitchHeight", "e", "ThumbPadding", "Landroidx/compose/animation/core/SnapSpec;", "", "f", "Landroidx/compose/animation/core/SnapSpec;", "SnapSpec", "Landroidx/compose/animation/core/TweenSpec;", "g", "Landroidx/compose/animation/core/TweenSpec;", "AnimationSpec", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SwitchKt {

    /* JADX INFO: renamed from: a */
    private static final float f20775a;

    /* JADX INFO: renamed from: b */
    private static final float f20776b;

    /* JADX INFO: renamed from: c */
    private static final float f20777c;

    /* JADX INFO: renamed from: d */
    private static final float f20778d;

    /* JADX INFO: renamed from: e */
    private static final float f20779e;

    /* JADX INFO: renamed from: f */
    private static final SnapSpec f20780f;

    /* JADX INFO: renamed from: g */
    private static final TweenSpec f20781g;

    static {
        SwitchTokens switchTokens = SwitchTokens.f24263a;
        float fM14665p = switchTokens.m14665p();
        f20775a = fM14665p;
        f20776b = switchTokens.m14675z();
        f20777c = switchTokens.m14672w();
        float fM14669t = switchTokens.m14669t();
        f20778d = fM14669t;
        f20779e = C1840Dp.m23553h(C1840Dp.m23553h(fM14669t - fM14665p) / 2);
        f20780f = new SnapSpec(0, 1, null);
        f20781g = new TweenSpec(100, 0, null, 6, null);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x011a  */
    /* JADX WARN: Code duplicated, block: B:104:0x0124  */
    /* JADX WARN: Code duplicated, block: B:105:0x012f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0142  */
    /* JADX WARN: Code duplicated, block: B:111:0x0153  */
    /* JADX WARN: Code duplicated, block: B:113:0x015f  */
    /* JADX WARN: Code duplicated, block: B:115:0x016b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0172  */
    /* JADX WARN: Code duplicated, block: B:119:0x0193  */
    /* JADX WARN: Code duplicated, block: B:122:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:126:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:128:? A[RETURN, SYNTHETIC] */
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
    /* JADX WARN: Code duplicated, block: B:69:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:93:0x0108 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x010a  */
    /* JADX WARN: Code duplicated, block: B:95:0x010d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0111  */
    /* JADX WARN: Code duplicated, block: B:99:0x0114  */
    /* JADX INFO: renamed from: a */
    public static final void m12980a(final boolean z2, final Function1 function1, Modifier modifier, Function2 function2, boolean z3, SwitchColors switchColors, MutableInteractionSource mutableInteractionSource, Composer composer, final int i3, final int i4) {
        int i5;
        final Modifier modifier2;
        int i6;
        Function2 function3;
        int i7;
        int i8;
        boolean z4;
        int i9;
        SwitchColors switchColorsM12977a;
        int i10;
        MutableInteractionSource mutableInteractionSource2;
        int i11;
        Modifier modifier3;
        int i12;
        Function2 function4;
        boolean z5;
        SwitchColors switchColors2;
        MutableInteractionSource mutableInteractionSource3;
        Modifier modifier4;
        MutableInteractionSource mutableInteractionSource4;
        Object obj;
        int i13;
        Modifier modifierM6843a;
        Composer composer2;
        final Function2 function5;
        final boolean z6;
        final SwitchColors switchColors3;
        Object objMo14909L;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(1580463220);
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
        int i14 = i4 & 4;
        if (i14 == 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 256 : 128;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    function3 = function2;
                    if (composerMo14944y.mo14911N(function3)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 16;
                if (i8 != 0) {
                    if ((i3 & 24576) == 0) {
                        z4 = z3;
                        if (composerMo14944y.mo14938s(z4)) {
                            i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i9 = Segment.SIZE;
                        }
                        i5 |= i9;
                    }
                    if ((196608 & i3) == 0) {
                        if ((i4 & 32) == 0) {
                            switchColorsM12977a = switchColors;
                            int i15 = composerMo14944y.mo14935p(switchColorsM12977a) ? 131072 : 65536;
                            i5 |= i15;
                        } else {
                            switchColorsM12977a = switchColors;
                        }
                        i5 |= i15;
                    } else {
                        switchColorsM12977a = switchColors;
                    }
                    i10 = i4 & 64;
                    if (i10 != 0) {
                        if ((1572864 & i3) == 0) {
                            mutableInteractionSource2 = mutableInteractionSource;
                            if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                                i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i11 = 524288;
                            }
                            i5 |= i11;
                        }
                        if ((i5 & 599187) == 599186 || !composerMo14944y.mo14921b()) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                                if (i14 != 0) {
                                    modifier3 = Modifier.INSTANCE;
                                } else {
                                    modifier3 = modifier;
                                }
                                if (i6 != 0) {
                                    function3 = null;
                                }
                                if (i8 != 0) {
                                    z4 = true;
                                }
                                if ((i4 & 32) != 0) {
                                    i5 &= -458753;
                                    switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                                }
                                if (i10 != 0) {
                                    modifier4 = modifier3;
                                    i12 = i5;
                                    function4 = function3;
                                    z5 = z4;
                                    switchColors2 = switchColorsM12977a;
                                    mutableInteractionSource3 = null;
                                } else {
                                    i12 = i5;
                                    function4 = function3;
                                    z5 = z4;
                                    switchColors2 = switchColorsM12977a;
                                    mutableInteractionSource3 = mutableInteractionSource2;
                                    modifier4 = modifier3;
                                }
                            } else {
                                composerMo14944y.mo14930k();
                                if ((i4 & 32) != 0) {
                                    i5 &= -458753;
                                }
                                i12 = i5;
                                function4 = function3;
                                z5 = z4;
                                switchColors2 = switchColorsM12977a;
                                mutableInteractionSource3 = mutableInteractionSource2;
                                modifier4 = modifier;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1580463220, i12, -1, "androidx.compose.material3.Switch (Switch.kt:99)");
                            }
                            composerMo14944y.mo14936q(783532531);
                            if (mutableInteractionSource3 == null) {
                                objMo14909L = composerMo14944y.mo14909L();
                                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                    objMo14909L = InteractionSourceKt.m4968a();
                                    composerMo14944y.mo14902E(objMo14909L);
                                }
                                mutableInteractionSource4 = (MutableInteractionSource) objMo14909L;
                            } else {
                                mutableInteractionSource4 = mutableInteractionSource3;
                            }
                            composerMo14944y.mo14933n();
                            if (function1 != null) {
                                obj = null;
                                i13 = 6;
                                modifierM6843a = ToggleableKt.m6843a(InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE), z2, mutableInteractionSource4, null, z5, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                            } else {
                                obj = null;
                                i13 = 6;
                                modifierM6843a = Modifier.INSTANCE;
                            }
                            Modifier modifierM5470p = SizeKt.m5470p(SizeKt.m5452E(modifier4.mo2732j0(modifierM6843a), Alignment.INSTANCE.m16913e(), false, 2, obj), f20777c, f20778d);
                            Shape shapeM12687e = ShapesKt.m12687e(SwitchTokens.f24263a.m14662m(), composerMo14944y, i13);
                            int i16 = i12 << 3;
                            int i17 = i12 >> 6;
                            int i18 = (i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i17 & 896) | (i17 & 7168) | (i16 & 57344);
                            Modifier modifier5 = modifier4;
                            composer2 = composerMo14944y;
                            m12981b(modifierM5470p, z2, z5, switchColors2, function4, mutableInteractionSource4, shapeM12687e, composer2, i18);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier2 = modifier5;
                            function5 = function4;
                            z6 = z5;
                            switchColors3 = switchColors2;
                            mutableInteractionSource2 = mutableInteractionSource3;
                        } else {
                            composerMo14944y.mo14930k();
                            function5 = function3;
                            z6 = z4;
                            switchColors3 = switchColorsM12977a;
                            composer2 = composerMo14944y;
                        }
                        scopeUpdateScopeMo14898A = composer2.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final MutableInteractionSource mutableInteractionSource5 = mutableInteractionSource2;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SwitchKt$Switch$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12990b(Composer composer3, int i19) {
                                    SwitchKt.m12980a(z2, function1, modifier2, function5, z6, switchColors3, mutableInteractionSource5, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m12990b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= 1572864;
                    mutableInteractionSource2 = mutableInteractionSource;
                    if ((i5 & 599187) == 599186) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i14 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i6 != 0) {
                                function3 = null;
                            }
                            if (i8 != 0) {
                                z4 = true;
                            }
                            if ((i4 & 32) != 0) {
                                i5 &= -458753;
                                switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                            }
                            if (i10 != 0) {
                                modifier4 = modifier3;
                                i12 = i5;
                                function4 = function3;
                                z5 = z4;
                                switchColors2 = switchColorsM12977a;
                                mutableInteractionSource3 = null;
                            } else {
                                i12 = i5;
                                function4 = function3;
                                z5 = z4;
                                switchColors2 = switchColorsM12977a;
                                mutableInteractionSource3 = mutableInteractionSource2;
                                modifier4 = modifier3;
                            }
                        } else {
                            if (i14 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i6 != 0) {
                                function3 = null;
                            }
                            if (i8 != 0) {
                                z4 = true;
                            }
                            if ((i4 & 32) != 0) {
                                i5 &= -458753;
                                switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                            }
                            if (i10 != 0) {
                                modifier4 = modifier3;
                                i12 = i5;
                                function4 = function3;
                                z5 = z4;
                                switchColors2 = switchColorsM12977a;
                                mutableInteractionSource3 = null;
                            } else {
                                i12 = i5;
                                function4 = function3;
                                z5 = z4;
                                switchColors2 = switchColorsM12977a;
                                mutableInteractionSource3 = mutableInteractionSource2;
                                modifier4 = modifier3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1580463220, i12, -1, "androidx.compose.material3.Switch (Switch.kt:99)");
                        }
                        composerMo14944y.mo14936q(783532531);
                        if (mutableInteractionSource3 == null) {
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = InteractionSourceKt.m4968a();
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            mutableInteractionSource4 = (MutableInteractionSource) objMo14909L;
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource3;
                        }
                        composerMo14944y.mo14933n();
                        if (function1 != null) {
                            obj = null;
                            i13 = 6;
                            modifierM6843a = ToggleableKt.m6843a(InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE), z2, mutableInteractionSource4, null, z5, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                        } else {
                            obj = null;
                            i13 = 6;
                            modifierM6843a = Modifier.INSTANCE;
                        }
                        Modifier modifierM5470p2 = SizeKt.m5470p(SizeKt.m5452E(modifier4.mo2732j0(modifierM6843a), Alignment.INSTANCE.m16913e(), false, 2, obj), f20777c, f20778d);
                        Shape shapeM12687e2 = ShapesKt.m12687e(SwitchTokens.f24263a.m14662m(), composerMo14944y, i13);
                        int i19 = i12 << 3;
                        int i110 = i12 >> 6;
                        int i111 = (i19 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i110 & 896) | (i110 & 7168) | (i19 & 57344);
                        Modifier modifier6 = modifier4;
                        composer2 = composerMo14944y;
                        m12981b(modifierM5470p2, z2, z5, switchColors2, function4, mutableInteractionSource4, shapeM12687e2, composer2, i111);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier2 = modifier6;
                        function5 = function4;
                        z6 = z5;
                        switchColors3 = switchColors2;
                        mutableInteractionSource2 = mutableInteractionSource3;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i14 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i6 != 0) {
                                function3 = null;
                            }
                            if (i8 != 0) {
                                z4 = true;
                            }
                            if ((i4 & 32) != 0) {
                                i5 &= -458753;
                                switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                            }
                            if (i10 != 0) {
                                modifier4 = modifier3;
                                i12 = i5;
                                function4 = function3;
                                z5 = z4;
                                switchColors2 = switchColorsM12977a;
                                mutableInteractionSource3 = null;
                            } else {
                                i12 = i5;
                                function4 = function3;
                                z5 = z4;
                                switchColors2 = switchColorsM12977a;
                                mutableInteractionSource3 = mutableInteractionSource2;
                                modifier4 = modifier3;
                            }
                        } else {
                            if (i14 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i6 != 0) {
                                function3 = null;
                            }
                            if (i8 != 0) {
                                z4 = true;
                            }
                            if ((i4 & 32) != 0) {
                                i5 &= -458753;
                                switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                            }
                            if (i10 != 0) {
                                modifier4 = modifier3;
                                i12 = i5;
                                function4 = function3;
                                z5 = z4;
                                switchColors2 = switchColorsM12977a;
                                mutableInteractionSource3 = null;
                            } else {
                                i12 = i5;
                                function4 = function3;
                                z5 = z4;
                                switchColors2 = switchColorsM12977a;
                                mutableInteractionSource3 = mutableInteractionSource2;
                                modifier4 = modifier3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1580463220, i12, -1, "androidx.compose.material3.Switch (Switch.kt:99)");
                        }
                        composerMo14944y.mo14936q(783532531);
                        if (mutableInteractionSource3 == null) {
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = InteractionSourceKt.m4968a();
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            mutableInteractionSource4 = (MutableInteractionSource) objMo14909L;
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource3;
                        }
                        composerMo14944y.mo14933n();
                        if (function1 != null) {
                            obj = null;
                            i13 = 6;
                            modifierM6843a = ToggleableKt.m6843a(InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE), z2, mutableInteractionSource4, null, z5, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                        } else {
                            obj = null;
                            i13 = 6;
                            modifierM6843a = Modifier.INSTANCE;
                        }
                        Modifier modifierM5470p3 = SizeKt.m5470p(SizeKt.m5452E(modifier4.mo2732j0(modifierM6843a), Alignment.INSTANCE.m16913e(), false, 2, obj), f20777c, f20778d);
                        Shape shapeM12687e3 = ShapesKt.m12687e(SwitchTokens.f24263a.m14662m(), composerMo14944y, i13);
                        int i112 = i12 << 3;
                        int i113 = i12 >> 6;
                        int i114 = (i112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i113 & 896) | (i113 & 7168) | (i112 & 57344);
                        Modifier modifier7 = modifier4;
                        composer2 = composerMo14944y;
                        m12981b(modifierM5470p3, z2, z5, switchColors2, function4, mutableInteractionSource4, shapeM12687e3, composer2, i114);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier2 = modifier7;
                        function5 = function4;
                        z6 = z5;
                        switchColors3 = switchColors2;
                        mutableInteractionSource2 = mutableInteractionSource3;
                    }
                    scopeUpdateScopeMo14898A = composer2.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final MutableInteractionSource mutableInteractionSource6 = mutableInteractionSource2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SwitchKt$Switch$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12990b(Composer composer3, int i115) {
                                SwitchKt.m12980a(z2, function1, modifier2, function5, z6, switchColors3, mutableInteractionSource6, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m12990b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                z4 = z3;
                if ((196608 & i3) == 0) {
                    if ((i4 & 32) == 0) {
                        switchColorsM12977a = switchColors;
                        if (composerMo14944y.mo14935p(switchColorsM12977a)) {
                        }
                        i5 |= i15;
                    } else {
                        switchColorsM12977a = switchColors;
                    }
                    i5 |= i15;
                } else {
                    switchColorsM12977a = switchColors;
                }
                i10 = i4 & 64;
                if (i10 != 0) {
                    if ((1572864 & i3) == 0) {
                        mutableInteractionSource2 = mutableInteractionSource;
                        if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                            i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i11 = 524288;
                        }
                        i5 |= i11;
                    }
                    if ((i5 & 599187) == 599186) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i14 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i6 != 0) {
                                function3 = null;
                            }
                            if (i8 != 0) {
                                z4 = true;
                            }
                            if ((i4 & 32) != 0) {
                                i5 &= -458753;
                                switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                            }
                            if (i10 != 0) {
                                modifier4 = modifier3;
                                i12 = i5;
                                function4 = function3;
                                z5 = z4;
                                switchColors2 = switchColorsM12977a;
                                mutableInteractionSource3 = null;
                            } else {
                                i12 = i5;
                                function4 = function3;
                                z5 = z4;
                                switchColors2 = switchColorsM12977a;
                                mutableInteractionSource3 = mutableInteractionSource2;
                                modifier4 = modifier3;
                            }
                        } else {
                            if (i14 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i6 != 0) {
                                function3 = null;
                            }
                            if (i8 != 0) {
                                z4 = true;
                            }
                            if ((i4 & 32) != 0) {
                                i5 &= -458753;
                                switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                            }
                            if (i10 != 0) {
                                modifier4 = modifier3;
                                i12 = i5;
                                function4 = function3;
                                z5 = z4;
                                switchColors2 = switchColorsM12977a;
                                mutableInteractionSource3 = null;
                            } else {
                                i12 = i5;
                                function4 = function3;
                                z5 = z4;
                                switchColors2 = switchColorsM12977a;
                                mutableInteractionSource3 = mutableInteractionSource2;
                                modifier4 = modifier3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1580463220, i12, -1, "androidx.compose.material3.Switch (Switch.kt:99)");
                        }
                        composerMo14944y.mo14936q(783532531);
                        if (mutableInteractionSource3 == null) {
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = InteractionSourceKt.m4968a();
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            mutableInteractionSource4 = (MutableInteractionSource) objMo14909L;
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource3;
                        }
                        composerMo14944y.mo14933n();
                        if (function1 != null) {
                            obj = null;
                            i13 = 6;
                            modifierM6843a = ToggleableKt.m6843a(InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE), z2, mutableInteractionSource4, null, z5, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                        } else {
                            obj = null;
                            i13 = 6;
                            modifierM6843a = Modifier.INSTANCE;
                        }
                        Modifier modifierM5470p4 = SizeKt.m5470p(SizeKt.m5452E(modifier4.mo2732j0(modifierM6843a), Alignment.INSTANCE.m16913e(), false, 2, obj), f20777c, f20778d);
                        Shape shapeM12687e4 = ShapesKt.m12687e(SwitchTokens.f24263a.m14662m(), composerMo14944y, i13);
                        int i115 = i12 << 3;
                        int i116 = i12 >> 6;
                        int i117 = (i115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i116 & 896) | (i116 & 7168) | (i115 & 57344);
                        Modifier modifier8 = modifier4;
                        composer2 = composerMo14944y;
                        m12981b(modifierM5470p4, z2, z5, switchColors2, function4, mutableInteractionSource4, shapeM12687e4, composer2, i117);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier2 = modifier8;
                        function5 = function4;
                        z6 = z5;
                        switchColors3 = switchColors2;
                        mutableInteractionSource2 = mutableInteractionSource3;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i14 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i6 != 0) {
                                function3 = null;
                            }
                            if (i8 != 0) {
                                z4 = true;
                            }
                            if ((i4 & 32) != 0) {
                                i5 &= -458753;
                                switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                            }
                            if (i10 != 0) {
                                modifier4 = modifier3;
                                i12 = i5;
                                function4 = function3;
                                z5 = z4;
                                switchColors2 = switchColorsM12977a;
                                mutableInteractionSource3 = null;
                            } else {
                                i12 = i5;
                                function4 = function3;
                                z5 = z4;
                                switchColors2 = switchColorsM12977a;
                                mutableInteractionSource3 = mutableInteractionSource2;
                                modifier4 = modifier3;
                            }
                        } else {
                            if (i14 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i6 != 0) {
                                function3 = null;
                            }
                            if (i8 != 0) {
                                z4 = true;
                            }
                            if ((i4 & 32) != 0) {
                                i5 &= -458753;
                                switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                            }
                            if (i10 != 0) {
                                modifier4 = modifier3;
                                i12 = i5;
                                function4 = function3;
                                z5 = z4;
                                switchColors2 = switchColorsM12977a;
                                mutableInteractionSource3 = null;
                            } else {
                                i12 = i5;
                                function4 = function3;
                                z5 = z4;
                                switchColors2 = switchColorsM12977a;
                                mutableInteractionSource3 = mutableInteractionSource2;
                                modifier4 = modifier3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1580463220, i12, -1, "androidx.compose.material3.Switch (Switch.kt:99)");
                        }
                        composerMo14944y.mo14936q(783532531);
                        if (mutableInteractionSource3 == null) {
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = InteractionSourceKt.m4968a();
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            mutableInteractionSource4 = (MutableInteractionSource) objMo14909L;
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource3;
                        }
                        composerMo14944y.mo14933n();
                        if (function1 != null) {
                            obj = null;
                            i13 = 6;
                            modifierM6843a = ToggleableKt.m6843a(InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE), z2, mutableInteractionSource4, null, z5, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                        } else {
                            obj = null;
                            i13 = 6;
                            modifierM6843a = Modifier.INSTANCE;
                        }
                        Modifier modifierM5470p5 = SizeKt.m5470p(SizeKt.m5452E(modifier4.mo2732j0(modifierM6843a), Alignment.INSTANCE.m16913e(), false, 2, obj), f20777c, f20778d);
                        Shape shapeM12687e5 = ShapesKt.m12687e(SwitchTokens.f24263a.m14662m(), composerMo14944y, i13);
                        int i118 = i12 << 3;
                        int i119 = i12 >> 6;
                        int i1110 = (i118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i119 & 896) | (i119 & 7168) | (i118 & 57344);
                        Modifier modifier9 = modifier4;
                        composer2 = composerMo14944y;
                        m12981b(modifierM5470p5, z2, z5, switchColors2, function4, mutableInteractionSource4, shapeM12687e5, composer2, i1110);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier2 = modifier9;
                        function5 = function4;
                        z6 = z5;
                        switchColors3 = switchColors2;
                        mutableInteractionSource2 = mutableInteractionSource3;
                    }
                    scopeUpdateScopeMo14898A = composer2.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final MutableInteractionSource mutableInteractionSource7 = mutableInteractionSource2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SwitchKt$Switch$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12990b(Composer composer3, int i1111) {
                                SwitchKt.m12980a(z2, function1, modifier2, function5, z6, switchColors3, mutableInteractionSource7, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m12990b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 1572864;
                mutableInteractionSource2 = mutableInteractionSource;
                if ((i5 & 599187) == 599186) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i6 != 0) {
                            function3 = null;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                        }
                        if (i10 != 0) {
                            modifier4 = modifier3;
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = null;
                        } else {
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            modifier4 = modifier3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i6 != 0) {
                            function3 = null;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                        }
                        if (i10 != 0) {
                            modifier4 = modifier3;
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = null;
                        } else {
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            modifier4 = modifier3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1580463220, i12, -1, "androidx.compose.material3.Switch (Switch.kt:99)");
                    }
                    composerMo14944y.mo14936q(783532531);
                    if (mutableInteractionSource3 == null) {
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableInteractionSource4 = (MutableInteractionSource) objMo14909L;
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource3;
                    }
                    composerMo14944y.mo14933n();
                    if (function1 != null) {
                        obj = null;
                        i13 = 6;
                        modifierM6843a = ToggleableKt.m6843a(InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE), z2, mutableInteractionSource4, null, z5, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                    } else {
                        obj = null;
                        i13 = 6;
                        modifierM6843a = Modifier.INSTANCE;
                    }
                    Modifier modifierM5470p6 = SizeKt.m5470p(SizeKt.m5452E(modifier4.mo2732j0(modifierM6843a), Alignment.INSTANCE.m16913e(), false, 2, obj), f20777c, f20778d);
                    Shape shapeM12687e6 = ShapesKt.m12687e(SwitchTokens.f24263a.m14662m(), composerMo14944y, i13);
                    int i1111 = i12 << 3;
                    int i1112 = i12 >> 6;
                    int i1113 = (i1111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1112 & 896) | (i1112 & 7168) | (i1111 & 57344);
                    Modifier modifier10 = modifier4;
                    composer2 = composerMo14944y;
                    m12981b(modifierM5470p6, z2, z5, switchColors2, function4, mutableInteractionSource4, shapeM12687e6, composer2, i1113);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier10;
                    function5 = function4;
                    z6 = z5;
                    switchColors3 = switchColors2;
                    mutableInteractionSource2 = mutableInteractionSource3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i6 != 0) {
                            function3 = null;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                        }
                        if (i10 != 0) {
                            modifier4 = modifier3;
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = null;
                        } else {
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            modifier4 = modifier3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i6 != 0) {
                            function3 = null;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                        }
                        if (i10 != 0) {
                            modifier4 = modifier3;
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = null;
                        } else {
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            modifier4 = modifier3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1580463220, i12, -1, "androidx.compose.material3.Switch (Switch.kt:99)");
                    }
                    composerMo14944y.mo14936q(783532531);
                    if (mutableInteractionSource3 == null) {
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableInteractionSource4 = (MutableInteractionSource) objMo14909L;
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource3;
                    }
                    composerMo14944y.mo14933n();
                    if (function1 != null) {
                        obj = null;
                        i13 = 6;
                        modifierM6843a = ToggleableKt.m6843a(InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE), z2, mutableInteractionSource4, null, z5, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                    } else {
                        obj = null;
                        i13 = 6;
                        modifierM6843a = Modifier.INSTANCE;
                    }
                    Modifier modifierM5470p7 = SizeKt.m5470p(SizeKt.m5452E(modifier4.mo2732j0(modifierM6843a), Alignment.INSTANCE.m16913e(), false, 2, obj), f20777c, f20778d);
                    Shape shapeM12687e7 = ShapesKt.m12687e(SwitchTokens.f24263a.m14662m(), composerMo14944y, i13);
                    int i1114 = i12 << 3;
                    int i1115 = i12 >> 6;
                    int i1116 = (i1114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1115 & 896) | (i1115 & 7168) | (i1114 & 57344);
                    Modifier modifier11 = modifier4;
                    composer2 = composerMo14944y;
                    m12981b(modifierM5470p7, z2, z5, switchColors2, function4, mutableInteractionSource4, shapeM12687e7, composer2, i1116);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier11;
                    function5 = function4;
                    z6 = z5;
                    switchColors3 = switchColors2;
                    mutableInteractionSource2 = mutableInteractionSource3;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final MutableInteractionSource mutableInteractionSource8 = mutableInteractionSource2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SwitchKt$Switch$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12990b(Composer composer3, int i1117) {
                            SwitchKt.m12980a(z2, function1, modifier2, function5, z6, switchColors3, mutableInteractionSource8, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m12990b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            function3 = function2;
            i8 = i4 & 16;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    z4 = z3;
                    if (composerMo14944y.mo14938s(z4)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                if ((196608 & i3) == 0) {
                    if ((i4 & 32) == 0) {
                        switchColorsM12977a = switchColors;
                        if (composerMo14944y.mo14935p(switchColorsM12977a)) {
                        }
                        i5 |= i15;
                    } else {
                        switchColorsM12977a = switchColors;
                    }
                    i5 |= i15;
                } else {
                    switchColorsM12977a = switchColors;
                }
                i10 = i4 & 64;
                if (i10 != 0) {
                    if ((1572864 & i3) == 0) {
                        mutableInteractionSource2 = mutableInteractionSource;
                        if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                            i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i11 = 524288;
                        }
                        i5 |= i11;
                    }
                    if ((i5 & 599187) == 599186) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i14 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i6 != 0) {
                                function3 = null;
                            }
                            if (i8 != 0) {
                                z4 = true;
                            }
                            if ((i4 & 32) != 0) {
                                i5 &= -458753;
                                switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                            }
                            if (i10 != 0) {
                                modifier4 = modifier3;
                                i12 = i5;
                                function4 = function3;
                                z5 = z4;
                                switchColors2 = switchColorsM12977a;
                                mutableInteractionSource3 = null;
                            } else {
                                i12 = i5;
                                function4 = function3;
                                z5 = z4;
                                switchColors2 = switchColorsM12977a;
                                mutableInteractionSource3 = mutableInteractionSource2;
                                modifier4 = modifier3;
                            }
                        } else {
                            if (i14 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i6 != 0) {
                                function3 = null;
                            }
                            if (i8 != 0) {
                                z4 = true;
                            }
                            if ((i4 & 32) != 0) {
                                i5 &= -458753;
                                switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                            }
                            if (i10 != 0) {
                                modifier4 = modifier3;
                                i12 = i5;
                                function4 = function3;
                                z5 = z4;
                                switchColors2 = switchColorsM12977a;
                                mutableInteractionSource3 = null;
                            } else {
                                i12 = i5;
                                function4 = function3;
                                z5 = z4;
                                switchColors2 = switchColorsM12977a;
                                mutableInteractionSource3 = mutableInteractionSource2;
                                modifier4 = modifier3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1580463220, i12, -1, "androidx.compose.material3.Switch (Switch.kt:99)");
                        }
                        composerMo14944y.mo14936q(783532531);
                        if (mutableInteractionSource3 == null) {
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = InteractionSourceKt.m4968a();
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            mutableInteractionSource4 = (MutableInteractionSource) objMo14909L;
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource3;
                        }
                        composerMo14944y.mo14933n();
                        if (function1 != null) {
                            obj = null;
                            i13 = 6;
                            modifierM6843a = ToggleableKt.m6843a(InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE), z2, mutableInteractionSource4, null, z5, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                        } else {
                            obj = null;
                            i13 = 6;
                            modifierM6843a = Modifier.INSTANCE;
                        }
                        Modifier modifierM5470p8 = SizeKt.m5470p(SizeKt.m5452E(modifier4.mo2732j0(modifierM6843a), Alignment.INSTANCE.m16913e(), false, 2, obj), f20777c, f20778d);
                        Shape shapeM12687e8 = ShapesKt.m12687e(SwitchTokens.f24263a.m14662m(), composerMo14944y, i13);
                        int i1117 = i12 << 3;
                        int i1118 = i12 >> 6;
                        int i1119 = (i1117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1118 & 896) | (i1118 & 7168) | (i1117 & 57344);
                        Modifier modifier12 = modifier4;
                        composer2 = composerMo14944y;
                        m12981b(modifierM5470p8, z2, z5, switchColors2, function4, mutableInteractionSource4, shapeM12687e8, composer2, i1119);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier2 = modifier12;
                        function5 = function4;
                        z6 = z5;
                        switchColors3 = switchColors2;
                        mutableInteractionSource2 = mutableInteractionSource3;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i14 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i6 != 0) {
                                function3 = null;
                            }
                            if (i8 != 0) {
                                z4 = true;
                            }
                            if ((i4 & 32) != 0) {
                                i5 &= -458753;
                                switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                            }
                            if (i10 != 0) {
                                modifier4 = modifier3;
                                i12 = i5;
                                function4 = function3;
                                z5 = z4;
                                switchColors2 = switchColorsM12977a;
                                mutableInteractionSource3 = null;
                            } else {
                                i12 = i5;
                                function4 = function3;
                                z5 = z4;
                                switchColors2 = switchColorsM12977a;
                                mutableInteractionSource3 = mutableInteractionSource2;
                                modifier4 = modifier3;
                            }
                        } else {
                            if (i14 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i6 != 0) {
                                function3 = null;
                            }
                            if (i8 != 0) {
                                z4 = true;
                            }
                            if ((i4 & 32) != 0) {
                                i5 &= -458753;
                                switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                            }
                            if (i10 != 0) {
                                modifier4 = modifier3;
                                i12 = i5;
                                function4 = function3;
                                z5 = z4;
                                switchColors2 = switchColorsM12977a;
                                mutableInteractionSource3 = null;
                            } else {
                                i12 = i5;
                                function4 = function3;
                                z5 = z4;
                                switchColors2 = switchColorsM12977a;
                                mutableInteractionSource3 = mutableInteractionSource2;
                                modifier4 = modifier3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1580463220, i12, -1, "androidx.compose.material3.Switch (Switch.kt:99)");
                        }
                        composerMo14944y.mo14936q(783532531);
                        if (mutableInteractionSource3 == null) {
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = InteractionSourceKt.m4968a();
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            mutableInteractionSource4 = (MutableInteractionSource) objMo14909L;
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource3;
                        }
                        composerMo14944y.mo14933n();
                        if (function1 != null) {
                            obj = null;
                            i13 = 6;
                            modifierM6843a = ToggleableKt.m6843a(InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE), z2, mutableInteractionSource4, null, z5, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                        } else {
                            obj = null;
                            i13 = 6;
                            modifierM6843a = Modifier.INSTANCE;
                        }
                        Modifier modifierM5470p9 = SizeKt.m5470p(SizeKt.m5452E(modifier4.mo2732j0(modifierM6843a), Alignment.INSTANCE.m16913e(), false, 2, obj), f20777c, f20778d);
                        Shape shapeM12687e9 = ShapesKt.m12687e(SwitchTokens.f24263a.m14662m(), composerMo14944y, i13);
                        int i11110 = i12 << 3;
                        int i11111 = i12 >> 6;
                        int i11112 = (i11110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11111 & 896) | (i11111 & 7168) | (i11110 & 57344);
                        Modifier modifier13 = modifier4;
                        composer2 = composerMo14944y;
                        m12981b(modifierM5470p9, z2, z5, switchColors2, function4, mutableInteractionSource4, shapeM12687e9, composer2, i11112);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier2 = modifier13;
                        function5 = function4;
                        z6 = z5;
                        switchColors3 = switchColors2;
                        mutableInteractionSource2 = mutableInteractionSource3;
                    }
                    scopeUpdateScopeMo14898A = composer2.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final MutableInteractionSource mutableInteractionSource9 = mutableInteractionSource2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SwitchKt$Switch$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12990b(Composer composer3, int i11113) {
                                SwitchKt.m12980a(z2, function1, modifier2, function5, z6, switchColors3, mutableInteractionSource9, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m12990b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 1572864;
                mutableInteractionSource2 = mutableInteractionSource;
                if ((i5 & 599187) == 599186) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i6 != 0) {
                            function3 = null;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                        }
                        if (i10 != 0) {
                            modifier4 = modifier3;
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = null;
                        } else {
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            modifier4 = modifier3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i6 != 0) {
                            function3 = null;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                        }
                        if (i10 != 0) {
                            modifier4 = modifier3;
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = null;
                        } else {
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            modifier4 = modifier3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1580463220, i12, -1, "androidx.compose.material3.Switch (Switch.kt:99)");
                    }
                    composerMo14944y.mo14936q(783532531);
                    if (mutableInteractionSource3 == null) {
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableInteractionSource4 = (MutableInteractionSource) objMo14909L;
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource3;
                    }
                    composerMo14944y.mo14933n();
                    if (function1 != null) {
                        obj = null;
                        i13 = 6;
                        modifierM6843a = ToggleableKt.m6843a(InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE), z2, mutableInteractionSource4, null, z5, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                    } else {
                        obj = null;
                        i13 = 6;
                        modifierM6843a = Modifier.INSTANCE;
                    }
                    Modifier modifierM5470p10 = SizeKt.m5470p(SizeKt.m5452E(modifier4.mo2732j0(modifierM6843a), Alignment.INSTANCE.m16913e(), false, 2, obj), f20777c, f20778d);
                    Shape shapeM12687e10 = ShapesKt.m12687e(SwitchTokens.f24263a.m14662m(), composerMo14944y, i13);
                    int i11113 = i12 << 3;
                    int i11114 = i12 >> 6;
                    int i11115 = (i11113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11114 & 896) | (i11114 & 7168) | (i11113 & 57344);
                    Modifier modifier14 = modifier4;
                    composer2 = composerMo14944y;
                    m12981b(modifierM5470p10, z2, z5, switchColors2, function4, mutableInteractionSource4, shapeM12687e10, composer2, i11115);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier14;
                    function5 = function4;
                    z6 = z5;
                    switchColors3 = switchColors2;
                    mutableInteractionSource2 = mutableInteractionSource3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i6 != 0) {
                            function3 = null;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                        }
                        if (i10 != 0) {
                            modifier4 = modifier3;
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = null;
                        } else {
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            modifier4 = modifier3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i6 != 0) {
                            function3 = null;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                        }
                        if (i10 != 0) {
                            modifier4 = modifier3;
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = null;
                        } else {
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            modifier4 = modifier3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1580463220, i12, -1, "androidx.compose.material3.Switch (Switch.kt:99)");
                    }
                    composerMo14944y.mo14936q(783532531);
                    if (mutableInteractionSource3 == null) {
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableInteractionSource4 = (MutableInteractionSource) objMo14909L;
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource3;
                    }
                    composerMo14944y.mo14933n();
                    if (function1 != null) {
                        obj = null;
                        i13 = 6;
                        modifierM6843a = ToggleableKt.m6843a(InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE), z2, mutableInteractionSource4, null, z5, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                    } else {
                        obj = null;
                        i13 = 6;
                        modifierM6843a = Modifier.INSTANCE;
                    }
                    Modifier modifierM5470p11 = SizeKt.m5470p(SizeKt.m5452E(modifier4.mo2732j0(modifierM6843a), Alignment.INSTANCE.m16913e(), false, 2, obj), f20777c, f20778d);
                    Shape shapeM12687e11 = ShapesKt.m12687e(SwitchTokens.f24263a.m14662m(), composerMo14944y, i13);
                    int i11116 = i12 << 3;
                    int i11117 = i12 >> 6;
                    int i11118 = (i11116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11117 & 896) | (i11117 & 7168) | (i11116 & 57344);
                    Modifier modifier15 = modifier4;
                    composer2 = composerMo14944y;
                    m12981b(modifierM5470p11, z2, z5, switchColors2, function4, mutableInteractionSource4, shapeM12687e11, composer2, i11118);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier15;
                    function5 = function4;
                    z6 = z5;
                    switchColors3 = switchColors2;
                    mutableInteractionSource2 = mutableInteractionSource3;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final MutableInteractionSource mutableInteractionSource10 = mutableInteractionSource2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SwitchKt$Switch$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12990b(Composer composer3, int i11119) {
                            SwitchKt.m12980a(z2, function1, modifier2, function5, z6, switchColors3, mutableInteractionSource10, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m12990b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            z4 = z3;
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    switchColorsM12977a = switchColors;
                    if (composerMo14944y.mo14935p(switchColorsM12977a)) {
                    }
                    i5 |= i15;
                } else {
                    switchColorsM12977a = switchColors;
                }
                i5 |= i15;
            } else {
                switchColorsM12977a = switchColors;
            }
            i10 = i4 & 64;
            if (i10 != 0) {
                if ((1572864 & i3) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                        i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i11 = 524288;
                    }
                    i5 |= i11;
                }
                if ((i5 & 599187) == 599186) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i6 != 0) {
                            function3 = null;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                        }
                        if (i10 != 0) {
                            modifier4 = modifier3;
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = null;
                        } else {
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            modifier4 = modifier3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i6 != 0) {
                            function3 = null;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                        }
                        if (i10 != 0) {
                            modifier4 = modifier3;
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = null;
                        } else {
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            modifier4 = modifier3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1580463220, i12, -1, "androidx.compose.material3.Switch (Switch.kt:99)");
                    }
                    composerMo14944y.mo14936q(783532531);
                    if (mutableInteractionSource3 == null) {
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableInteractionSource4 = (MutableInteractionSource) objMo14909L;
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource3;
                    }
                    composerMo14944y.mo14933n();
                    if (function1 != null) {
                        obj = null;
                        i13 = 6;
                        modifierM6843a = ToggleableKt.m6843a(InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE), z2, mutableInteractionSource4, null, z5, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                    } else {
                        obj = null;
                        i13 = 6;
                        modifierM6843a = Modifier.INSTANCE;
                    }
                    Modifier modifierM5470p12 = SizeKt.m5470p(SizeKt.m5452E(modifier4.mo2732j0(modifierM6843a), Alignment.INSTANCE.m16913e(), false, 2, obj), f20777c, f20778d);
                    Shape shapeM12687e12 = ShapesKt.m12687e(SwitchTokens.f24263a.m14662m(), composerMo14944y, i13);
                    int i11119 = i12 << 3;
                    int i111110 = i12 >> 6;
                    int i111111 = (i11119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111110 & 896) | (i111110 & 7168) | (i11119 & 57344);
                    Modifier modifier16 = modifier4;
                    composer2 = composerMo14944y;
                    m12981b(modifierM5470p12, z2, z5, switchColors2, function4, mutableInteractionSource4, shapeM12687e12, composer2, i111111);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier16;
                    function5 = function4;
                    z6 = z5;
                    switchColors3 = switchColors2;
                    mutableInteractionSource2 = mutableInteractionSource3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i6 != 0) {
                            function3 = null;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                        }
                        if (i10 != 0) {
                            modifier4 = modifier3;
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = null;
                        } else {
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            modifier4 = modifier3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i6 != 0) {
                            function3 = null;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                        }
                        if (i10 != 0) {
                            modifier4 = modifier3;
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = null;
                        } else {
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            modifier4 = modifier3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1580463220, i12, -1, "androidx.compose.material3.Switch (Switch.kt:99)");
                    }
                    composerMo14944y.mo14936q(783532531);
                    if (mutableInteractionSource3 == null) {
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableInteractionSource4 = (MutableInteractionSource) objMo14909L;
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource3;
                    }
                    composerMo14944y.mo14933n();
                    if (function1 != null) {
                        obj = null;
                        i13 = 6;
                        modifierM6843a = ToggleableKt.m6843a(InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE), z2, mutableInteractionSource4, null, z5, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                    } else {
                        obj = null;
                        i13 = 6;
                        modifierM6843a = Modifier.INSTANCE;
                    }
                    Modifier modifierM5470p13 = SizeKt.m5470p(SizeKt.m5452E(modifier4.mo2732j0(modifierM6843a), Alignment.INSTANCE.m16913e(), false, 2, obj), f20777c, f20778d);
                    Shape shapeM12687e13 = ShapesKt.m12687e(SwitchTokens.f24263a.m14662m(), composerMo14944y, i13);
                    int i111112 = i12 << 3;
                    int i111113 = i12 >> 6;
                    int i111114 = (i111112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111113 & 896) | (i111113 & 7168) | (i111112 & 57344);
                    Modifier modifier17 = modifier4;
                    composer2 = composerMo14944y;
                    m12981b(modifierM5470p13, z2, z5, switchColors2, function4, mutableInteractionSource4, shapeM12687e13, composer2, i111114);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier17;
                    function5 = function4;
                    z6 = z5;
                    switchColors3 = switchColors2;
                    mutableInteractionSource2 = mutableInteractionSource3;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final MutableInteractionSource mutableInteractionSource11 = mutableInteractionSource2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SwitchKt$Switch$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12990b(Composer composer3, int i111115) {
                            SwitchKt.m12980a(z2, function1, modifier2, function5, z6, switchColors3, mutableInteractionSource11, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m12990b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 1572864;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((i5 & 599187) == 599186) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i6 != 0) {
                        function3 = null;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                    }
                    if (i10 != 0) {
                        modifier4 = modifier3;
                        i12 = i5;
                        function4 = function3;
                        z5 = z4;
                        switchColors2 = switchColorsM12977a;
                        mutableInteractionSource3 = null;
                    } else {
                        i12 = i5;
                        function4 = function3;
                        z5 = z4;
                        switchColors2 = switchColorsM12977a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        modifier4 = modifier3;
                    }
                } else {
                    if (i14 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i6 != 0) {
                        function3 = null;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                    }
                    if (i10 != 0) {
                        modifier4 = modifier3;
                        i12 = i5;
                        function4 = function3;
                        z5 = z4;
                        switchColors2 = switchColorsM12977a;
                        mutableInteractionSource3 = null;
                    } else {
                        i12 = i5;
                        function4 = function3;
                        z5 = z4;
                        switchColors2 = switchColorsM12977a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        modifier4 = modifier3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1580463220, i12, -1, "androidx.compose.material3.Switch (Switch.kt:99)");
                }
                composerMo14944y.mo14936q(783532531);
                if (mutableInteractionSource3 == null) {
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableInteractionSource4 = (MutableInteractionSource) objMo14909L;
                } else {
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                composerMo14944y.mo14933n();
                if (function1 != null) {
                    obj = null;
                    i13 = 6;
                    modifierM6843a = ToggleableKt.m6843a(InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE), z2, mutableInteractionSource4, null, z5, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                } else {
                    obj = null;
                    i13 = 6;
                    modifierM6843a = Modifier.INSTANCE;
                }
                Modifier modifierM5470p14 = SizeKt.m5470p(SizeKt.m5452E(modifier4.mo2732j0(modifierM6843a), Alignment.INSTANCE.m16913e(), false, 2, obj), f20777c, f20778d);
                Shape shapeM12687e14 = ShapesKt.m12687e(SwitchTokens.f24263a.m14662m(), composerMo14944y, i13);
                int i111115 = i12 << 3;
                int i111116 = i12 >> 6;
                int i111117 = (i111115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111116 & 896) | (i111116 & 7168) | (i111115 & 57344);
                Modifier modifier18 = modifier4;
                composer2 = composerMo14944y;
                m12981b(modifierM5470p14, z2, z5, switchColors2, function4, mutableInteractionSource4, shapeM12687e14, composer2, i111117);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier18;
                function5 = function4;
                z6 = z5;
                switchColors3 = switchColors2;
                mutableInteractionSource2 = mutableInteractionSource3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i6 != 0) {
                        function3 = null;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                    }
                    if (i10 != 0) {
                        modifier4 = modifier3;
                        i12 = i5;
                        function4 = function3;
                        z5 = z4;
                        switchColors2 = switchColorsM12977a;
                        mutableInteractionSource3 = null;
                    } else {
                        i12 = i5;
                        function4 = function3;
                        z5 = z4;
                        switchColors2 = switchColorsM12977a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        modifier4 = modifier3;
                    }
                } else {
                    if (i14 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i6 != 0) {
                        function3 = null;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                    }
                    if (i10 != 0) {
                        modifier4 = modifier3;
                        i12 = i5;
                        function4 = function3;
                        z5 = z4;
                        switchColors2 = switchColorsM12977a;
                        mutableInteractionSource3 = null;
                    } else {
                        i12 = i5;
                        function4 = function3;
                        z5 = z4;
                        switchColors2 = switchColorsM12977a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        modifier4 = modifier3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1580463220, i12, -1, "androidx.compose.material3.Switch (Switch.kt:99)");
                }
                composerMo14944y.mo14936q(783532531);
                if (mutableInteractionSource3 == null) {
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableInteractionSource4 = (MutableInteractionSource) objMo14909L;
                } else {
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                composerMo14944y.mo14933n();
                if (function1 != null) {
                    obj = null;
                    i13 = 6;
                    modifierM6843a = ToggleableKt.m6843a(InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE), z2, mutableInteractionSource4, null, z5, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                } else {
                    obj = null;
                    i13 = 6;
                    modifierM6843a = Modifier.INSTANCE;
                }
                Modifier modifierM5470p15 = SizeKt.m5470p(SizeKt.m5452E(modifier4.mo2732j0(modifierM6843a), Alignment.INSTANCE.m16913e(), false, 2, obj), f20777c, f20778d);
                Shape shapeM12687e15 = ShapesKt.m12687e(SwitchTokens.f24263a.m14662m(), composerMo14944y, i13);
                int i111118 = i12 << 3;
                int i111119 = i12 >> 6;
                int i1111110 = (i111118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111119 & 896) | (i111119 & 7168) | (i111118 & 57344);
                Modifier modifier19 = modifier4;
                composer2 = composerMo14944y;
                m12981b(modifierM5470p15, z2, z5, switchColors2, function4, mutableInteractionSource4, shapeM12687e15, composer2, i1111110);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier19;
                function5 = function4;
                z6 = z5;
                switchColors3 = switchColors2;
                mutableInteractionSource2 = mutableInteractionSource3;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final MutableInteractionSource mutableInteractionSource12 = mutableInteractionSource2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SwitchKt$Switch$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12990b(Composer composer3, int i1111111) {
                        SwitchKt.m12980a(z2, function1, modifier2, function5, z6, switchColors3, mutableInteractionSource12, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m12990b((Composer) obj2, ((Number) obj3).intValue());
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
                function3 = function2;
                if (composerMo14944y.mo14911N(function3)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            i8 = i4 & 16;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    z4 = z3;
                    if (composerMo14944y.mo14938s(z4)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                if ((196608 & i3) == 0) {
                    if ((i4 & 32) == 0) {
                        switchColorsM12977a = switchColors;
                        if (composerMo14944y.mo14935p(switchColorsM12977a)) {
                        }
                        i5 |= i15;
                    } else {
                        switchColorsM12977a = switchColors;
                    }
                    i5 |= i15;
                } else {
                    switchColorsM12977a = switchColors;
                }
                i10 = i4 & 64;
                if (i10 != 0) {
                    if ((1572864 & i3) == 0) {
                        mutableInteractionSource2 = mutableInteractionSource;
                        if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                            i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i11 = 524288;
                        }
                        i5 |= i11;
                    }
                    if ((i5 & 599187) == 599186) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i14 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i6 != 0) {
                                function3 = null;
                            }
                            if (i8 != 0) {
                                z4 = true;
                            }
                            if ((i4 & 32) != 0) {
                                i5 &= -458753;
                                switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                            }
                            if (i10 != 0) {
                                modifier4 = modifier3;
                                i12 = i5;
                                function4 = function3;
                                z5 = z4;
                                switchColors2 = switchColorsM12977a;
                                mutableInteractionSource3 = null;
                            } else {
                                i12 = i5;
                                function4 = function3;
                                z5 = z4;
                                switchColors2 = switchColorsM12977a;
                                mutableInteractionSource3 = mutableInteractionSource2;
                                modifier4 = modifier3;
                            }
                        } else {
                            if (i14 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i6 != 0) {
                                function3 = null;
                            }
                            if (i8 != 0) {
                                z4 = true;
                            }
                            if ((i4 & 32) != 0) {
                                i5 &= -458753;
                                switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                            }
                            if (i10 != 0) {
                                modifier4 = modifier3;
                                i12 = i5;
                                function4 = function3;
                                z5 = z4;
                                switchColors2 = switchColorsM12977a;
                                mutableInteractionSource3 = null;
                            } else {
                                i12 = i5;
                                function4 = function3;
                                z5 = z4;
                                switchColors2 = switchColorsM12977a;
                                mutableInteractionSource3 = mutableInteractionSource2;
                                modifier4 = modifier3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1580463220, i12, -1, "androidx.compose.material3.Switch (Switch.kt:99)");
                        }
                        composerMo14944y.mo14936q(783532531);
                        if (mutableInteractionSource3 == null) {
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = InteractionSourceKt.m4968a();
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            mutableInteractionSource4 = (MutableInteractionSource) objMo14909L;
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource3;
                        }
                        composerMo14944y.mo14933n();
                        if (function1 != null) {
                            obj = null;
                            i13 = 6;
                            modifierM6843a = ToggleableKt.m6843a(InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE), z2, mutableInteractionSource4, null, z5, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                        } else {
                            obj = null;
                            i13 = 6;
                            modifierM6843a = Modifier.INSTANCE;
                        }
                        Modifier modifierM5470p16 = SizeKt.m5470p(SizeKt.m5452E(modifier4.mo2732j0(modifierM6843a), Alignment.INSTANCE.m16913e(), false, 2, obj), f20777c, f20778d);
                        Shape shapeM12687e16 = ShapesKt.m12687e(SwitchTokens.f24263a.m14662m(), composerMo14944y, i13);
                        int i1111111 = i12 << 3;
                        int i1111112 = i12 >> 6;
                        int i1111113 = (i1111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111112 & 896) | (i1111112 & 7168) | (i1111111 & 57344);
                        Modifier modifier110 = modifier4;
                        composer2 = composerMo14944y;
                        m12981b(modifierM5470p16, z2, z5, switchColors2, function4, mutableInteractionSource4, shapeM12687e16, composer2, i1111113);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier2 = modifier110;
                        function5 = function4;
                        z6 = z5;
                        switchColors3 = switchColors2;
                        mutableInteractionSource2 = mutableInteractionSource3;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i14 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i6 != 0) {
                                function3 = null;
                            }
                            if (i8 != 0) {
                                z4 = true;
                            }
                            if ((i4 & 32) != 0) {
                                i5 &= -458753;
                                switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                            }
                            if (i10 != 0) {
                                modifier4 = modifier3;
                                i12 = i5;
                                function4 = function3;
                                z5 = z4;
                                switchColors2 = switchColorsM12977a;
                                mutableInteractionSource3 = null;
                            } else {
                                i12 = i5;
                                function4 = function3;
                                z5 = z4;
                                switchColors2 = switchColorsM12977a;
                                mutableInteractionSource3 = mutableInteractionSource2;
                                modifier4 = modifier3;
                            }
                        } else {
                            if (i14 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i6 != 0) {
                                function3 = null;
                            }
                            if (i8 != 0) {
                                z4 = true;
                            }
                            if ((i4 & 32) != 0) {
                                i5 &= -458753;
                                switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                            }
                            if (i10 != 0) {
                                modifier4 = modifier3;
                                i12 = i5;
                                function4 = function3;
                                z5 = z4;
                                switchColors2 = switchColorsM12977a;
                                mutableInteractionSource3 = null;
                            } else {
                                i12 = i5;
                                function4 = function3;
                                z5 = z4;
                                switchColors2 = switchColorsM12977a;
                                mutableInteractionSource3 = mutableInteractionSource2;
                                modifier4 = modifier3;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1580463220, i12, -1, "androidx.compose.material3.Switch (Switch.kt:99)");
                        }
                        composerMo14944y.mo14936q(783532531);
                        if (mutableInteractionSource3 == null) {
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = InteractionSourceKt.m4968a();
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            mutableInteractionSource4 = (MutableInteractionSource) objMo14909L;
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource3;
                        }
                        composerMo14944y.mo14933n();
                        if (function1 != null) {
                            obj = null;
                            i13 = 6;
                            modifierM6843a = ToggleableKt.m6843a(InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE), z2, mutableInteractionSource4, null, z5, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                        } else {
                            obj = null;
                            i13 = 6;
                            modifierM6843a = Modifier.INSTANCE;
                        }
                        Modifier modifierM5470p17 = SizeKt.m5470p(SizeKt.m5452E(modifier4.mo2732j0(modifierM6843a), Alignment.INSTANCE.m16913e(), false, 2, obj), f20777c, f20778d);
                        Shape shapeM12687e17 = ShapesKt.m12687e(SwitchTokens.f24263a.m14662m(), composerMo14944y, i13);
                        int i1111114 = i12 << 3;
                        int i1111115 = i12 >> 6;
                        int i1111116 = (i1111114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111115 & 896) | (i1111115 & 7168) | (i1111114 & 57344);
                        Modifier modifier111 = modifier4;
                        composer2 = composerMo14944y;
                        m12981b(modifierM5470p17, z2, z5, switchColors2, function4, mutableInteractionSource4, shapeM12687e17, composer2, i1111116);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier2 = modifier111;
                        function5 = function4;
                        z6 = z5;
                        switchColors3 = switchColors2;
                        mutableInteractionSource2 = mutableInteractionSource3;
                    }
                    scopeUpdateScopeMo14898A = composer2.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final MutableInteractionSource mutableInteractionSource13 = mutableInteractionSource2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SwitchKt$Switch$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12990b(Composer composer3, int i1111117) {
                                SwitchKt.m12980a(z2, function1, modifier2, function5, z6, switchColors3, mutableInteractionSource13, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m12990b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 1572864;
                mutableInteractionSource2 = mutableInteractionSource;
                if ((i5 & 599187) == 599186) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i6 != 0) {
                            function3 = null;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                        }
                        if (i10 != 0) {
                            modifier4 = modifier3;
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = null;
                        } else {
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            modifier4 = modifier3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i6 != 0) {
                            function3 = null;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                        }
                        if (i10 != 0) {
                            modifier4 = modifier3;
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = null;
                        } else {
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            modifier4 = modifier3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1580463220, i12, -1, "androidx.compose.material3.Switch (Switch.kt:99)");
                    }
                    composerMo14944y.mo14936q(783532531);
                    if (mutableInteractionSource3 == null) {
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableInteractionSource4 = (MutableInteractionSource) objMo14909L;
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource3;
                    }
                    composerMo14944y.mo14933n();
                    if (function1 != null) {
                        obj = null;
                        i13 = 6;
                        modifierM6843a = ToggleableKt.m6843a(InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE), z2, mutableInteractionSource4, null, z5, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                    } else {
                        obj = null;
                        i13 = 6;
                        modifierM6843a = Modifier.INSTANCE;
                    }
                    Modifier modifierM5470p18 = SizeKt.m5470p(SizeKt.m5452E(modifier4.mo2732j0(modifierM6843a), Alignment.INSTANCE.m16913e(), false, 2, obj), f20777c, f20778d);
                    Shape shapeM12687e18 = ShapesKt.m12687e(SwitchTokens.f24263a.m14662m(), composerMo14944y, i13);
                    int i1111117 = i12 << 3;
                    int i1111118 = i12 >> 6;
                    int i1111119 = (i1111117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111118 & 896) | (i1111118 & 7168) | (i1111117 & 57344);
                    Modifier modifier112 = modifier4;
                    composer2 = composerMo14944y;
                    m12981b(modifierM5470p18, z2, z5, switchColors2, function4, mutableInteractionSource4, shapeM12687e18, composer2, i1111119);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier112;
                    function5 = function4;
                    z6 = z5;
                    switchColors3 = switchColors2;
                    mutableInteractionSource2 = mutableInteractionSource3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i6 != 0) {
                            function3 = null;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                        }
                        if (i10 != 0) {
                            modifier4 = modifier3;
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = null;
                        } else {
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            modifier4 = modifier3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i6 != 0) {
                            function3 = null;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                        }
                        if (i10 != 0) {
                            modifier4 = modifier3;
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = null;
                        } else {
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            modifier4 = modifier3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1580463220, i12, -1, "androidx.compose.material3.Switch (Switch.kt:99)");
                    }
                    composerMo14944y.mo14936q(783532531);
                    if (mutableInteractionSource3 == null) {
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableInteractionSource4 = (MutableInteractionSource) objMo14909L;
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource3;
                    }
                    composerMo14944y.mo14933n();
                    if (function1 != null) {
                        obj = null;
                        i13 = 6;
                        modifierM6843a = ToggleableKt.m6843a(InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE), z2, mutableInteractionSource4, null, z5, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                    } else {
                        obj = null;
                        i13 = 6;
                        modifierM6843a = Modifier.INSTANCE;
                    }
                    Modifier modifierM5470p19 = SizeKt.m5470p(SizeKt.m5452E(modifier4.mo2732j0(modifierM6843a), Alignment.INSTANCE.m16913e(), false, 2, obj), f20777c, f20778d);
                    Shape shapeM12687e19 = ShapesKt.m12687e(SwitchTokens.f24263a.m14662m(), composerMo14944y, i13);
                    int i11111110 = i12 << 3;
                    int i11111111 = i12 >> 6;
                    int i11111112 = (i11111110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11111111 & 896) | (i11111111 & 7168) | (i11111110 & 57344);
                    Modifier modifier113 = modifier4;
                    composer2 = composerMo14944y;
                    m12981b(modifierM5470p19, z2, z5, switchColors2, function4, mutableInteractionSource4, shapeM12687e19, composer2, i11111112);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier113;
                    function5 = function4;
                    z6 = z5;
                    switchColors3 = switchColors2;
                    mutableInteractionSource2 = mutableInteractionSource3;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final MutableInteractionSource mutableInteractionSource14 = mutableInteractionSource2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SwitchKt$Switch$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12990b(Composer composer3, int i11111113) {
                            SwitchKt.m12980a(z2, function1, modifier2, function5, z6, switchColors3, mutableInteractionSource14, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m12990b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            z4 = z3;
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    switchColorsM12977a = switchColors;
                    if (composerMo14944y.mo14935p(switchColorsM12977a)) {
                    }
                    i5 |= i15;
                } else {
                    switchColorsM12977a = switchColors;
                }
                i5 |= i15;
            } else {
                switchColorsM12977a = switchColors;
            }
            i10 = i4 & 64;
            if (i10 != 0) {
                if ((1572864 & i3) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                        i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i11 = 524288;
                    }
                    i5 |= i11;
                }
                if ((i5 & 599187) == 599186) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i6 != 0) {
                            function3 = null;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                        }
                        if (i10 != 0) {
                            modifier4 = modifier3;
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = null;
                        } else {
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            modifier4 = modifier3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i6 != 0) {
                            function3 = null;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                        }
                        if (i10 != 0) {
                            modifier4 = modifier3;
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = null;
                        } else {
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            modifier4 = modifier3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1580463220, i12, -1, "androidx.compose.material3.Switch (Switch.kt:99)");
                    }
                    composerMo14944y.mo14936q(783532531);
                    if (mutableInteractionSource3 == null) {
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableInteractionSource4 = (MutableInteractionSource) objMo14909L;
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource3;
                    }
                    composerMo14944y.mo14933n();
                    if (function1 != null) {
                        obj = null;
                        i13 = 6;
                        modifierM6843a = ToggleableKt.m6843a(InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE), z2, mutableInteractionSource4, null, z5, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                    } else {
                        obj = null;
                        i13 = 6;
                        modifierM6843a = Modifier.INSTANCE;
                    }
                    Modifier modifierM5470p110 = SizeKt.m5470p(SizeKt.m5452E(modifier4.mo2732j0(modifierM6843a), Alignment.INSTANCE.m16913e(), false, 2, obj), f20777c, f20778d);
                    Shape shapeM12687e110 = ShapesKt.m12687e(SwitchTokens.f24263a.m14662m(), composerMo14944y, i13);
                    int i11111113 = i12 << 3;
                    int i11111114 = i12 >> 6;
                    int i11111115 = (i11111113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11111114 & 896) | (i11111114 & 7168) | (i11111113 & 57344);
                    Modifier modifier114 = modifier4;
                    composer2 = composerMo14944y;
                    m12981b(modifierM5470p110, z2, z5, switchColors2, function4, mutableInteractionSource4, shapeM12687e110, composer2, i11111115);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier114;
                    function5 = function4;
                    z6 = z5;
                    switchColors3 = switchColors2;
                    mutableInteractionSource2 = mutableInteractionSource3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i6 != 0) {
                            function3 = null;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                        }
                        if (i10 != 0) {
                            modifier4 = modifier3;
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = null;
                        } else {
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            modifier4 = modifier3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i6 != 0) {
                            function3 = null;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                        }
                        if (i10 != 0) {
                            modifier4 = modifier3;
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = null;
                        } else {
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            modifier4 = modifier3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1580463220, i12, -1, "androidx.compose.material3.Switch (Switch.kt:99)");
                    }
                    composerMo14944y.mo14936q(783532531);
                    if (mutableInteractionSource3 == null) {
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableInteractionSource4 = (MutableInteractionSource) objMo14909L;
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource3;
                    }
                    composerMo14944y.mo14933n();
                    if (function1 != null) {
                        obj = null;
                        i13 = 6;
                        modifierM6843a = ToggleableKt.m6843a(InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE), z2, mutableInteractionSource4, null, z5, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                    } else {
                        obj = null;
                        i13 = 6;
                        modifierM6843a = Modifier.INSTANCE;
                    }
                    Modifier modifierM5470p111 = SizeKt.m5470p(SizeKt.m5452E(modifier4.mo2732j0(modifierM6843a), Alignment.INSTANCE.m16913e(), false, 2, obj), f20777c, f20778d);
                    Shape shapeM12687e111 = ShapesKt.m12687e(SwitchTokens.f24263a.m14662m(), composerMo14944y, i13);
                    int i11111116 = i12 << 3;
                    int i11111117 = i12 >> 6;
                    int i11111118 = (i11111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11111117 & 896) | (i11111117 & 7168) | (i11111116 & 57344);
                    Modifier modifier115 = modifier4;
                    composer2 = composerMo14944y;
                    m12981b(modifierM5470p111, z2, z5, switchColors2, function4, mutableInteractionSource4, shapeM12687e111, composer2, i11111118);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier115;
                    function5 = function4;
                    z6 = z5;
                    switchColors3 = switchColors2;
                    mutableInteractionSource2 = mutableInteractionSource3;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final MutableInteractionSource mutableInteractionSource15 = mutableInteractionSource2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SwitchKt$Switch$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12990b(Composer composer3, int i11111119) {
                            SwitchKt.m12980a(z2, function1, modifier2, function5, z6, switchColors3, mutableInteractionSource15, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m12990b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 1572864;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((i5 & 599187) == 599186) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i6 != 0) {
                        function3 = null;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                    }
                    if (i10 != 0) {
                        modifier4 = modifier3;
                        i12 = i5;
                        function4 = function3;
                        z5 = z4;
                        switchColors2 = switchColorsM12977a;
                        mutableInteractionSource3 = null;
                    } else {
                        i12 = i5;
                        function4 = function3;
                        z5 = z4;
                        switchColors2 = switchColorsM12977a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        modifier4 = modifier3;
                    }
                } else {
                    if (i14 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i6 != 0) {
                        function3 = null;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                    }
                    if (i10 != 0) {
                        modifier4 = modifier3;
                        i12 = i5;
                        function4 = function3;
                        z5 = z4;
                        switchColors2 = switchColorsM12977a;
                        mutableInteractionSource3 = null;
                    } else {
                        i12 = i5;
                        function4 = function3;
                        z5 = z4;
                        switchColors2 = switchColorsM12977a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        modifier4 = modifier3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1580463220, i12, -1, "androidx.compose.material3.Switch (Switch.kt:99)");
                }
                composerMo14944y.mo14936q(783532531);
                if (mutableInteractionSource3 == null) {
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableInteractionSource4 = (MutableInteractionSource) objMo14909L;
                } else {
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                composerMo14944y.mo14933n();
                if (function1 != null) {
                    obj = null;
                    i13 = 6;
                    modifierM6843a = ToggleableKt.m6843a(InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE), z2, mutableInteractionSource4, null, z5, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                } else {
                    obj = null;
                    i13 = 6;
                    modifierM6843a = Modifier.INSTANCE;
                }
                Modifier modifierM5470p112 = SizeKt.m5470p(SizeKt.m5452E(modifier4.mo2732j0(modifierM6843a), Alignment.INSTANCE.m16913e(), false, 2, obj), f20777c, f20778d);
                Shape shapeM12687e112 = ShapesKt.m12687e(SwitchTokens.f24263a.m14662m(), composerMo14944y, i13);
                int i11111119 = i12 << 3;
                int i111111110 = i12 >> 6;
                int i111111111 = (i11111119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111111110 & 896) | (i111111110 & 7168) | (i11111119 & 57344);
                Modifier modifier116 = modifier4;
                composer2 = composerMo14944y;
                m12981b(modifierM5470p112, z2, z5, switchColors2, function4, mutableInteractionSource4, shapeM12687e112, composer2, i111111111);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier116;
                function5 = function4;
                z6 = z5;
                switchColors3 = switchColors2;
                mutableInteractionSource2 = mutableInteractionSource3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i6 != 0) {
                        function3 = null;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                    }
                    if (i10 != 0) {
                        modifier4 = modifier3;
                        i12 = i5;
                        function4 = function3;
                        z5 = z4;
                        switchColors2 = switchColorsM12977a;
                        mutableInteractionSource3 = null;
                    } else {
                        i12 = i5;
                        function4 = function3;
                        z5 = z4;
                        switchColors2 = switchColorsM12977a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        modifier4 = modifier3;
                    }
                } else {
                    if (i14 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i6 != 0) {
                        function3 = null;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                    }
                    if (i10 != 0) {
                        modifier4 = modifier3;
                        i12 = i5;
                        function4 = function3;
                        z5 = z4;
                        switchColors2 = switchColorsM12977a;
                        mutableInteractionSource3 = null;
                    } else {
                        i12 = i5;
                        function4 = function3;
                        z5 = z4;
                        switchColors2 = switchColorsM12977a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        modifier4 = modifier3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1580463220, i12, -1, "androidx.compose.material3.Switch (Switch.kt:99)");
                }
                composerMo14944y.mo14936q(783532531);
                if (mutableInteractionSource3 == null) {
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableInteractionSource4 = (MutableInteractionSource) objMo14909L;
                } else {
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                composerMo14944y.mo14933n();
                if (function1 != null) {
                    obj = null;
                    i13 = 6;
                    modifierM6843a = ToggleableKt.m6843a(InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE), z2, mutableInteractionSource4, null, z5, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                } else {
                    obj = null;
                    i13 = 6;
                    modifierM6843a = Modifier.INSTANCE;
                }
                Modifier modifierM5470p113 = SizeKt.m5470p(SizeKt.m5452E(modifier4.mo2732j0(modifierM6843a), Alignment.INSTANCE.m16913e(), false, 2, obj), f20777c, f20778d);
                Shape shapeM12687e113 = ShapesKt.m12687e(SwitchTokens.f24263a.m14662m(), composerMo14944y, i13);
                int i111111112 = i12 << 3;
                int i111111113 = i12 >> 6;
                int i111111114 = (i111111112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111111113 & 896) | (i111111113 & 7168) | (i111111112 & 57344);
                Modifier modifier117 = modifier4;
                composer2 = composerMo14944y;
                m12981b(modifierM5470p113, z2, z5, switchColors2, function4, mutableInteractionSource4, shapeM12687e113, composer2, i111111114);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier117;
                function5 = function4;
                z6 = z5;
                switchColors3 = switchColors2;
                mutableInteractionSource2 = mutableInteractionSource3;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final MutableInteractionSource mutableInteractionSource16 = mutableInteractionSource2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SwitchKt$Switch$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12990b(Composer composer3, int i111111115) {
                        SwitchKt.m12980a(z2, function1, modifier2, function5, z6, switchColors3, mutableInteractionSource16, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m12990b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        function3 = function2;
        i8 = i4 & 16;
        if (i8 != 0) {
            if ((i3 & 24576) == 0) {
                z4 = z3;
                if (composerMo14944y.mo14938s(z4)) {
                    i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i9 = Segment.SIZE;
                }
                i5 |= i9;
            }
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    switchColorsM12977a = switchColors;
                    if (composerMo14944y.mo14935p(switchColorsM12977a)) {
                    }
                    i5 |= i15;
                } else {
                    switchColorsM12977a = switchColors;
                }
                i5 |= i15;
            } else {
                switchColorsM12977a = switchColors;
            }
            i10 = i4 & 64;
            if (i10 != 0) {
                if ((1572864 & i3) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                        i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i11 = 524288;
                    }
                    i5 |= i11;
                }
                if ((i5 & 599187) == 599186) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i6 != 0) {
                            function3 = null;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                        }
                        if (i10 != 0) {
                            modifier4 = modifier3;
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = null;
                        } else {
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            modifier4 = modifier3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i6 != 0) {
                            function3 = null;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                        }
                        if (i10 != 0) {
                            modifier4 = modifier3;
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = null;
                        } else {
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            modifier4 = modifier3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1580463220, i12, -1, "androidx.compose.material3.Switch (Switch.kt:99)");
                    }
                    composerMo14944y.mo14936q(783532531);
                    if (mutableInteractionSource3 == null) {
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableInteractionSource4 = (MutableInteractionSource) objMo14909L;
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource3;
                    }
                    composerMo14944y.mo14933n();
                    if (function1 != null) {
                        obj = null;
                        i13 = 6;
                        modifierM6843a = ToggleableKt.m6843a(InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE), z2, mutableInteractionSource4, null, z5, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                    } else {
                        obj = null;
                        i13 = 6;
                        modifierM6843a = Modifier.INSTANCE;
                    }
                    Modifier modifierM5470p114 = SizeKt.m5470p(SizeKt.m5452E(modifier4.mo2732j0(modifierM6843a), Alignment.INSTANCE.m16913e(), false, 2, obj), f20777c, f20778d);
                    Shape shapeM12687e114 = ShapesKt.m12687e(SwitchTokens.f24263a.m14662m(), composerMo14944y, i13);
                    int i111111115 = i12 << 3;
                    int i111111116 = i12 >> 6;
                    int i111111117 = (i111111115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111111116 & 896) | (i111111116 & 7168) | (i111111115 & 57344);
                    Modifier modifier118 = modifier4;
                    composer2 = composerMo14944y;
                    m12981b(modifierM5470p114, z2, z5, switchColors2, function4, mutableInteractionSource4, shapeM12687e114, composer2, i111111117);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier118;
                    function5 = function4;
                    z6 = z5;
                    switchColors3 = switchColors2;
                    mutableInteractionSource2 = mutableInteractionSource3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i6 != 0) {
                            function3 = null;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                        }
                        if (i10 != 0) {
                            modifier4 = modifier3;
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = null;
                        } else {
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            modifier4 = modifier3;
                        }
                    } else {
                        if (i14 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i6 != 0) {
                            function3 = null;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                        }
                        if (i10 != 0) {
                            modifier4 = modifier3;
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = null;
                        } else {
                            i12 = i5;
                            function4 = function3;
                            z5 = z4;
                            switchColors2 = switchColorsM12977a;
                            mutableInteractionSource3 = mutableInteractionSource2;
                            modifier4 = modifier3;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1580463220, i12, -1, "androidx.compose.material3.Switch (Switch.kt:99)");
                    }
                    composerMo14944y.mo14936q(783532531);
                    if (mutableInteractionSource3 == null) {
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableInteractionSource4 = (MutableInteractionSource) objMo14909L;
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource3;
                    }
                    composerMo14944y.mo14933n();
                    if (function1 != null) {
                        obj = null;
                        i13 = 6;
                        modifierM6843a = ToggleableKt.m6843a(InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE), z2, mutableInteractionSource4, null, z5, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                    } else {
                        obj = null;
                        i13 = 6;
                        modifierM6843a = Modifier.INSTANCE;
                    }
                    Modifier modifierM5470p115 = SizeKt.m5470p(SizeKt.m5452E(modifier4.mo2732j0(modifierM6843a), Alignment.INSTANCE.m16913e(), false, 2, obj), f20777c, f20778d);
                    Shape shapeM12687e115 = ShapesKt.m12687e(SwitchTokens.f24263a.m14662m(), composerMo14944y, i13);
                    int i111111118 = i12 << 3;
                    int i111111119 = i12 >> 6;
                    int i1111111110 = (i111111118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111111119 & 896) | (i111111119 & 7168) | (i111111118 & 57344);
                    Modifier modifier119 = modifier4;
                    composer2 = composerMo14944y;
                    m12981b(modifierM5470p115, z2, z5, switchColors2, function4, mutableInteractionSource4, shapeM12687e115, composer2, i1111111110);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier2 = modifier119;
                    function5 = function4;
                    z6 = z5;
                    switchColors3 = switchColors2;
                    mutableInteractionSource2 = mutableInteractionSource3;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final MutableInteractionSource mutableInteractionSource17 = mutableInteractionSource2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SwitchKt$Switch$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12990b(Composer composer3, int i1111111111) {
                            SwitchKt.m12980a(z2, function1, modifier2, function5, z6, switchColors3, mutableInteractionSource17, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m12990b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 1572864;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((i5 & 599187) == 599186) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i6 != 0) {
                        function3 = null;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                    }
                    if (i10 != 0) {
                        modifier4 = modifier3;
                        i12 = i5;
                        function4 = function3;
                        z5 = z4;
                        switchColors2 = switchColorsM12977a;
                        mutableInteractionSource3 = null;
                    } else {
                        i12 = i5;
                        function4 = function3;
                        z5 = z4;
                        switchColors2 = switchColorsM12977a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        modifier4 = modifier3;
                    }
                } else {
                    if (i14 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i6 != 0) {
                        function3 = null;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                    }
                    if (i10 != 0) {
                        modifier4 = modifier3;
                        i12 = i5;
                        function4 = function3;
                        z5 = z4;
                        switchColors2 = switchColorsM12977a;
                        mutableInteractionSource3 = null;
                    } else {
                        i12 = i5;
                        function4 = function3;
                        z5 = z4;
                        switchColors2 = switchColorsM12977a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        modifier4 = modifier3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1580463220, i12, -1, "androidx.compose.material3.Switch (Switch.kt:99)");
                }
                composerMo14944y.mo14936q(783532531);
                if (mutableInteractionSource3 == null) {
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableInteractionSource4 = (MutableInteractionSource) objMo14909L;
                } else {
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                composerMo14944y.mo14933n();
                if (function1 != null) {
                    obj = null;
                    i13 = 6;
                    modifierM6843a = ToggleableKt.m6843a(InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE), z2, mutableInteractionSource4, null, z5, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                } else {
                    obj = null;
                    i13 = 6;
                    modifierM6843a = Modifier.INSTANCE;
                }
                Modifier modifierM5470p116 = SizeKt.m5470p(SizeKt.m5452E(modifier4.mo2732j0(modifierM6843a), Alignment.INSTANCE.m16913e(), false, 2, obj), f20777c, f20778d);
                Shape shapeM12687e116 = ShapesKt.m12687e(SwitchTokens.f24263a.m14662m(), composerMo14944y, i13);
                int i1111111111 = i12 << 3;
                int i1111111112 = i12 >> 6;
                int i1111111113 = (i1111111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111111112 & 896) | (i1111111112 & 7168) | (i1111111111 & 57344);
                Modifier modifier1110 = modifier4;
                composer2 = composerMo14944y;
                m12981b(modifierM5470p116, z2, z5, switchColors2, function4, mutableInteractionSource4, shapeM12687e116, composer2, i1111111113);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier1110;
                function5 = function4;
                z6 = z5;
                switchColors3 = switchColors2;
                mutableInteractionSource2 = mutableInteractionSource3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i6 != 0) {
                        function3 = null;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                    }
                    if (i10 != 0) {
                        modifier4 = modifier3;
                        i12 = i5;
                        function4 = function3;
                        z5 = z4;
                        switchColors2 = switchColorsM12977a;
                        mutableInteractionSource3 = null;
                    } else {
                        i12 = i5;
                        function4 = function3;
                        z5 = z4;
                        switchColors2 = switchColorsM12977a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        modifier4 = modifier3;
                    }
                } else {
                    if (i14 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i6 != 0) {
                        function3 = null;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                    }
                    if (i10 != 0) {
                        modifier4 = modifier3;
                        i12 = i5;
                        function4 = function3;
                        z5 = z4;
                        switchColors2 = switchColorsM12977a;
                        mutableInteractionSource3 = null;
                    } else {
                        i12 = i5;
                        function4 = function3;
                        z5 = z4;
                        switchColors2 = switchColorsM12977a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        modifier4 = modifier3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1580463220, i12, -1, "androidx.compose.material3.Switch (Switch.kt:99)");
                }
                composerMo14944y.mo14936q(783532531);
                if (mutableInteractionSource3 == null) {
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableInteractionSource4 = (MutableInteractionSource) objMo14909L;
                } else {
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                composerMo14944y.mo14933n();
                if (function1 != null) {
                    obj = null;
                    i13 = 6;
                    modifierM6843a = ToggleableKt.m6843a(InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE), z2, mutableInteractionSource4, null, z5, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                } else {
                    obj = null;
                    i13 = 6;
                    modifierM6843a = Modifier.INSTANCE;
                }
                Modifier modifierM5470p117 = SizeKt.m5470p(SizeKt.m5452E(modifier4.mo2732j0(modifierM6843a), Alignment.INSTANCE.m16913e(), false, 2, obj), f20777c, f20778d);
                Shape shapeM12687e117 = ShapesKt.m12687e(SwitchTokens.f24263a.m14662m(), composerMo14944y, i13);
                int i1111111114 = i12 << 3;
                int i1111111115 = i12 >> 6;
                int i1111111116 = (i1111111114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111111115 & 896) | (i1111111115 & 7168) | (i1111111114 & 57344);
                Modifier modifier1111 = modifier4;
                composer2 = composerMo14944y;
                m12981b(modifierM5470p117, z2, z5, switchColors2, function4, mutableInteractionSource4, shapeM12687e117, composer2, i1111111116);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier1111;
                function5 = function4;
                z6 = z5;
                switchColors3 = switchColors2;
                mutableInteractionSource2 = mutableInteractionSource3;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final MutableInteractionSource mutableInteractionSource18 = mutableInteractionSource2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SwitchKt$Switch$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12990b(Composer composer3, int i1111111117) {
                        SwitchKt.m12980a(z2, function1, modifier2, function5, z6, switchColors3, mutableInteractionSource18, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m12990b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        z4 = z3;
        if ((196608 & i3) == 0) {
            if ((i4 & 32) == 0) {
                switchColorsM12977a = switchColors;
                if (composerMo14944y.mo14935p(switchColorsM12977a)) {
                }
                i5 |= i15;
            } else {
                switchColorsM12977a = switchColors;
            }
            i5 |= i15;
        } else {
            switchColorsM12977a = switchColors;
        }
        i10 = i4 & 64;
        if (i10 != 0) {
            if ((1572864 & i3) == 0) {
                mutableInteractionSource2 = mutableInteractionSource;
                if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                    i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i11 = 524288;
                }
                i5 |= i11;
            }
            if ((i5 & 599187) == 599186) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i6 != 0) {
                        function3 = null;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                    }
                    if (i10 != 0) {
                        modifier4 = modifier3;
                        i12 = i5;
                        function4 = function3;
                        z5 = z4;
                        switchColors2 = switchColorsM12977a;
                        mutableInteractionSource3 = null;
                    } else {
                        i12 = i5;
                        function4 = function3;
                        z5 = z4;
                        switchColors2 = switchColorsM12977a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        modifier4 = modifier3;
                    }
                } else {
                    if (i14 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i6 != 0) {
                        function3 = null;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                    }
                    if (i10 != 0) {
                        modifier4 = modifier3;
                        i12 = i5;
                        function4 = function3;
                        z5 = z4;
                        switchColors2 = switchColorsM12977a;
                        mutableInteractionSource3 = null;
                    } else {
                        i12 = i5;
                        function4 = function3;
                        z5 = z4;
                        switchColors2 = switchColorsM12977a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        modifier4 = modifier3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1580463220, i12, -1, "androidx.compose.material3.Switch (Switch.kt:99)");
                }
                composerMo14944y.mo14936q(783532531);
                if (mutableInteractionSource3 == null) {
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableInteractionSource4 = (MutableInteractionSource) objMo14909L;
                } else {
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                composerMo14944y.mo14933n();
                if (function1 != null) {
                    obj = null;
                    i13 = 6;
                    modifierM6843a = ToggleableKt.m6843a(InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE), z2, mutableInteractionSource4, null, z5, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                } else {
                    obj = null;
                    i13 = 6;
                    modifierM6843a = Modifier.INSTANCE;
                }
                Modifier modifierM5470p118 = SizeKt.m5470p(SizeKt.m5452E(modifier4.mo2732j0(modifierM6843a), Alignment.INSTANCE.m16913e(), false, 2, obj), f20777c, f20778d);
                Shape shapeM12687e118 = ShapesKt.m12687e(SwitchTokens.f24263a.m14662m(), composerMo14944y, i13);
                int i1111111117 = i12 << 3;
                int i1111111118 = i12 >> 6;
                int i1111111119 = (i1111111117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111111118 & 896) | (i1111111118 & 7168) | (i1111111117 & 57344);
                Modifier modifier1112 = modifier4;
                composer2 = composerMo14944y;
                m12981b(modifierM5470p118, z2, z5, switchColors2, function4, mutableInteractionSource4, shapeM12687e118, composer2, i1111111119);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier1112;
                function5 = function4;
                z6 = z5;
                switchColors3 = switchColors2;
                mutableInteractionSource2 = mutableInteractionSource3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i6 != 0) {
                        function3 = null;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                    }
                    if (i10 != 0) {
                        modifier4 = modifier3;
                        i12 = i5;
                        function4 = function3;
                        z5 = z4;
                        switchColors2 = switchColorsM12977a;
                        mutableInteractionSource3 = null;
                    } else {
                        i12 = i5;
                        function4 = function3;
                        z5 = z4;
                        switchColors2 = switchColorsM12977a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        modifier4 = modifier3;
                    }
                } else {
                    if (i14 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i6 != 0) {
                        function3 = null;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                    }
                    if (i10 != 0) {
                        modifier4 = modifier3;
                        i12 = i5;
                        function4 = function3;
                        z5 = z4;
                        switchColors2 = switchColorsM12977a;
                        mutableInteractionSource3 = null;
                    } else {
                        i12 = i5;
                        function4 = function3;
                        z5 = z4;
                        switchColors2 = switchColorsM12977a;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        modifier4 = modifier3;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1580463220, i12, -1, "androidx.compose.material3.Switch (Switch.kt:99)");
                }
                composerMo14944y.mo14936q(783532531);
                if (mutableInteractionSource3 == null) {
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableInteractionSource4 = (MutableInteractionSource) objMo14909L;
                } else {
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                composerMo14944y.mo14933n();
                if (function1 != null) {
                    obj = null;
                    i13 = 6;
                    modifierM6843a = ToggleableKt.m6843a(InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE), z2, mutableInteractionSource4, null, z5, Role.m21687h(Role.INSTANCE.m21699f()), function1);
                } else {
                    obj = null;
                    i13 = 6;
                    modifierM6843a = Modifier.INSTANCE;
                }
                Modifier modifierM5470p119 = SizeKt.m5470p(SizeKt.m5452E(modifier4.mo2732j0(modifierM6843a), Alignment.INSTANCE.m16913e(), false, 2, obj), f20777c, f20778d);
                Shape shapeM12687e119 = ShapesKt.m12687e(SwitchTokens.f24263a.m14662m(), composerMo14944y, i13);
                int i11111111110 = i12 << 3;
                int i11111111111 = i12 >> 6;
                int i11111111112 = (i11111111110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11111111111 & 896) | (i11111111111 & 7168) | (i11111111110 & 57344);
                Modifier modifier1113 = modifier4;
                composer2 = composerMo14944y;
                m12981b(modifierM5470p119, z2, z5, switchColors2, function4, mutableInteractionSource4, shapeM12687e119, composer2, i11111111112);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier1113;
                function5 = function4;
                z6 = z5;
                switchColors3 = switchColors2;
                mutableInteractionSource2 = mutableInteractionSource3;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final MutableInteractionSource mutableInteractionSource19 = mutableInteractionSource2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SwitchKt$Switch$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12990b(Composer composer3, int i11111111113) {
                        SwitchKt.m12980a(z2, function1, modifier2, function5, z6, switchColors3, mutableInteractionSource19, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m12990b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 1572864;
        mutableInteractionSource2 = mutableInteractionSource;
        if ((i5 & 599187) == 599186) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i14 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i6 != 0) {
                    function3 = null;
                }
                if (i8 != 0) {
                    z4 = true;
                }
                if ((i4 & 32) != 0) {
                    i5 &= -458753;
                    switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                }
                if (i10 != 0) {
                    modifier4 = modifier3;
                    i12 = i5;
                    function4 = function3;
                    z5 = z4;
                    switchColors2 = switchColorsM12977a;
                    mutableInteractionSource3 = null;
                } else {
                    i12 = i5;
                    function4 = function3;
                    z5 = z4;
                    switchColors2 = switchColorsM12977a;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    modifier4 = modifier3;
                }
            } else {
                if (i14 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i6 != 0) {
                    function3 = null;
                }
                if (i8 != 0) {
                    z4 = true;
                }
                if ((i4 & 32) != 0) {
                    i5 &= -458753;
                    switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                }
                if (i10 != 0) {
                    modifier4 = modifier3;
                    i12 = i5;
                    function4 = function3;
                    z5 = z4;
                    switchColors2 = switchColorsM12977a;
                    mutableInteractionSource3 = null;
                } else {
                    i12 = i5;
                    function4 = function3;
                    z5 = z4;
                    switchColors2 = switchColorsM12977a;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    modifier4 = modifier3;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1580463220, i12, -1, "androidx.compose.material3.Switch (Switch.kt:99)");
            }
            composerMo14944y.mo14936q(783532531);
            if (mutableInteractionSource3 == null) {
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    objMo14909L = InteractionSourceKt.m4968a();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableInteractionSource4 = (MutableInteractionSource) objMo14909L;
            } else {
                mutableInteractionSource4 = mutableInteractionSource3;
            }
            composerMo14944y.mo14933n();
            if (function1 != null) {
                obj = null;
                i13 = 6;
                modifierM6843a = ToggleableKt.m6843a(InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE), z2, mutableInteractionSource4, null, z5, Role.m21687h(Role.INSTANCE.m21699f()), function1);
            } else {
                obj = null;
                i13 = 6;
                modifierM6843a = Modifier.INSTANCE;
            }
            Modifier modifierM5470p1110 = SizeKt.m5470p(SizeKt.m5452E(modifier4.mo2732j0(modifierM6843a), Alignment.INSTANCE.m16913e(), false, 2, obj), f20777c, f20778d);
            Shape shapeM12687e1110 = ShapesKt.m12687e(SwitchTokens.f24263a.m14662m(), composerMo14944y, i13);
            int i11111111113 = i12 << 3;
            int i11111111114 = i12 >> 6;
            int i11111111115 = (i11111111113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11111111114 & 896) | (i11111111114 & 7168) | (i11111111113 & 57344);
            Modifier modifier1114 = modifier4;
            composer2 = composerMo14944y;
            m12981b(modifierM5470p1110, z2, z5, switchColors2, function4, mutableInteractionSource4, shapeM12687e1110, composer2, i11111111115);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier2 = modifier1114;
            function5 = function4;
            z6 = z5;
            switchColors3 = switchColors2;
            mutableInteractionSource2 = mutableInteractionSource3;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i14 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i6 != 0) {
                    function3 = null;
                }
                if (i8 != 0) {
                    z4 = true;
                }
                if ((i4 & 32) != 0) {
                    i5 &= -458753;
                    switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                }
                if (i10 != 0) {
                    modifier4 = modifier3;
                    i12 = i5;
                    function4 = function3;
                    z5 = z4;
                    switchColors2 = switchColorsM12977a;
                    mutableInteractionSource3 = null;
                } else {
                    i12 = i5;
                    function4 = function3;
                    z5 = z4;
                    switchColors2 = switchColorsM12977a;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    modifier4 = modifier3;
                }
            } else {
                if (i14 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i6 != 0) {
                    function3 = null;
                }
                if (i8 != 0) {
                    z4 = true;
                }
                if ((i4 & 32) != 0) {
                    i5 &= -458753;
                    switchColorsM12977a = SwitchDefaults.f20772a.m12977a(composerMo14944y, 6);
                }
                if (i10 != 0) {
                    modifier4 = modifier3;
                    i12 = i5;
                    function4 = function3;
                    z5 = z4;
                    switchColors2 = switchColorsM12977a;
                    mutableInteractionSource3 = null;
                } else {
                    i12 = i5;
                    function4 = function3;
                    z5 = z4;
                    switchColors2 = switchColorsM12977a;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    modifier4 = modifier3;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1580463220, i12, -1, "androidx.compose.material3.Switch (Switch.kt:99)");
            }
            composerMo14944y.mo14936q(783532531);
            if (mutableInteractionSource3 == null) {
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    objMo14909L = InteractionSourceKt.m4968a();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableInteractionSource4 = (MutableInteractionSource) objMo14909L;
            } else {
                mutableInteractionSource4 = mutableInteractionSource3;
            }
            composerMo14944y.mo14933n();
            if (function1 != null) {
                obj = null;
                i13 = 6;
                modifierM6843a = ToggleableKt.m6843a(InteractiveComponentSizeKt.m11928b(Modifier.INSTANCE), z2, mutableInteractionSource4, null, z5, Role.m21687h(Role.INSTANCE.m21699f()), function1);
            } else {
                obj = null;
                i13 = 6;
                modifierM6843a = Modifier.INSTANCE;
            }
            Modifier modifierM5470p1111 = SizeKt.m5470p(SizeKt.m5452E(modifier4.mo2732j0(modifierM6843a), Alignment.INSTANCE.m16913e(), false, 2, obj), f20777c, f20778d);
            Shape shapeM12687e1111 = ShapesKt.m12687e(SwitchTokens.f24263a.m14662m(), composerMo14944y, i13);
            int i11111111116 = i12 << 3;
            int i11111111117 = i12 >> 6;
            int i11111111118 = (i11111111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11111111117 & 896) | (i11111111117 & 7168) | (i11111111116 & 57344);
            Modifier modifier1115 = modifier4;
            composer2 = composerMo14944y;
            m12981b(modifierM5470p1111, z2, z5, switchColors2, function4, mutableInteractionSource4, shapeM12687e1111, composer2, i11111111118);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier2 = modifier1115;
            function5 = function4;
            z6 = z5;
            switchColors3 = switchColors2;
            mutableInteractionSource2 = mutableInteractionSource3;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final MutableInteractionSource mutableInteractionSource110 = mutableInteractionSource2;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SwitchKt$Switch$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12990b(Composer composer3, int i11111111119) {
                    SwitchKt.m12980a(z2, function1, modifier2, function5, z6, switchColors3, mutableInteractionSource110, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    m12990b((Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m12981b(final Modifier modifier, final boolean z2, final boolean z3, final SwitchColors switchColors, final Function2 function2, final InteractionSource interactionSource, final Shape shape, Composer composer, final int i3) {
        int i4;
        Composer composer2;
        Composer composerMo14944y = composer.mo14944y(-1594099146);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i3;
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
            i4 |= composerMo14944y.mo14911N(function2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i3) == 0) {
            i4 |= composerMo14944y.mo14935p(interactionSource) ? 131072 : 65536;
        }
        if ((1572864 & i3) == 0) {
            i4 |= composerMo14944y.mo14935p(shape) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        int i5 = i4;
        if ((599187 & i5) == 599186 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            composer2 = composerMo14944y;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1594099146, i5, -1, "androidx.compose.material3.SwitchImpl (Switch.kt:144)");
            }
            long jM12976d = switchColors.m12976d(z3, z2);
            long jM12975c = switchColors.m12975c(z3, z2);
            SwitchTokens switchTokens = SwitchTokens.f24263a;
            Shape shapeM12687e = ShapesKt.m12687e(switchTokens.m14671v(), composerMo14944y, 6);
            Modifier modifierM3851a = BackgroundKt.m3851a(BorderKt.m3908f(modifier, switchTokens.m14670u(), switchColors.m12973a(z3, z2), shapeM12687e), jM12976d, shapeM12687e);
            Alignment.Companion companion = Alignment.INSTANCE;
            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion.m16923o(), false);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM3851a);
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion2.m19969a();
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
            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
            Function2 function2M19970b = companion2.m19970b();
            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
            Modifier modifierMo2732j0 = BoxScopeInstance.f7298a.mo5089a(Modifier.INSTANCE, companion.m16916h()).mo2732j0(new ThumbElement(interactionSource, z2));
            float fM23553h = C1840Dp.m23553h(switchTokens.m14668s() / 2);
            composer2 = composerMo14944y;
            Modifier modifierM3851a2 = BackgroundKt.m3851a(IndicationKt.m4097b(modifierMo2732j0, interactionSource, RippleKt.m12530d(false, fM23553h, 0L, composerMo14944y, 54, 4)), jM12975c, shape);
            MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion.m16913e(), false);
            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
            CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierM3851a2);
            Function0 function0M19969a2 = companion2.m19969a();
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
            Updater.m15877e(composerM15873a2, measurePolicyM5080h2, companion2.m19971c());
            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion2.m19973e());
            Function2 function2M19970b2 = companion2.m19970b();
            if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            }
            Updater.m15877e(composerM15873a2, modifierM16934e2, companion2.m19972d());
            composer2.mo14936q(1163457794);
            if (function2 != null) {
                CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(switchColors.m12974b(z3, z2))), function2, composer2, ProvidedValue.f24868i | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
            }
            composer2.mo14933n();
            composer2.mo14926g();
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SwitchKt$SwitchImpl$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12991b(Composer composer3, int i6) {
                    SwitchKt.m12981b(modifier, z2, z3, switchColors, function2, interactionSource, shape, composer3, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12991b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: i */
    public static final float m12988i() {
        return f20775a;
    }

    /* JADX INFO: renamed from: j */
    public static final float m12989j() {
        return f20776b;
    }
}
