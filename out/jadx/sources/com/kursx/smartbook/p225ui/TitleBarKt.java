package com.kursx.smartbook.p225ui;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TopAppBarColors;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.DrawModifierKt;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.graphics.vector.VectorPainter;
import androidx.compose.p005ui.graphics.vector.VectorPainterKt;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.text.font.FontWeight;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.TextUnitKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.json.mediationsdk.metadata.C13781a;
import com.kursx.smartbook.drawables.DrawableRes;
import com.kursx.smartbook.drawables.DrawableResKt;
import com.kursx.smartbook.strings.StringRes;
import com.kursx.smartbook.strings.StringResKt;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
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

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a]\u0010\u000e\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u001e\b\u0002\u0010\u000b\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\t¢\u0006\u0002\b\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lkotlin/Function0;", "", "onBackPressed", "Landroidx/compose/ui/Modifier;", "modifier", "", "title", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/runtime/Composable;", "actions", "Landroidx/compose/ui/graphics/Color;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "c", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function3;JLandroidx/compose/runtime/Composer;II)V", "ui_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TitleBarKt {
    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0082  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x008d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0093  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:63:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:86:0x0101  */
    /* JADX WARN: Code duplicated, block: B:89:0x015b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0163  */
    /* JADX WARN: Code duplicated, block: B:94:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:98:0x01b2  */
    /* JADX INFO: renamed from: c */
    public static final void m111143c(final Function0 onBackPressed, Modifier modifier, String str, Function3 function3, long j3, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        String str2;
        int i7;
        int i8;
        Function3 function3M111031a;
        int i9;
        long j4;
        Modifier modifier3;
        int i10;
        long actionBar;
        Function3 function4;
        final String str3;
        final Colors colors;
        boolean zMo14935p;
        Object objMo14909L;
        final long j5;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i11;
        Intrinsics.m151744j(onBackPressed, "onBackPressed");
        Composer composerMo14944y = composer.mo14944y(-1397051569);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(onBackPressed) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i12 = i4 & 2;
        if (i12 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 384) == 0) {
                    str2 = str;
                    if (composerMo14944y.mo14935p(str2)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 8;
                if (i8 != 0) {
                    if ((i3 & 3072) == 0) {
                        function3M111031a = function3;
                        if (composerMo14944y.mo14911N(function3M111031a)) {
                            i9 = C13781a.f101803n;
                        } else {
                            i9 = 1024;
                        }
                        i5 |= i9;
                    }
                    if ((i3 & 24576) == 0) {
                        if ((i4 & 16) == 0) {
                            j4 = j3;
                            if (composerMo14944y.mo14941v(j4)) {
                                i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                            }
                            i5 |= i11;
                        } else {
                            j4 = j3;
                        }
                        i11 = Segment.SIZE;
                        i5 |= i11;
                    } else {
                        j4 = j3;
                    }
                    if ((i5 & 9363) == 9362 || !composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i12 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i6 != 0) {
                                str2 = null;
                            }
                            if (i8 != 0) {
                                function3M111031a = ComposableSingletons$TitleBarKt.f121257a.m111031a();
                            }
                            if ((i4 & 16) != 0) {
                                actionBar = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getActionBar();
                                function4 = function3M111031a;
                                i10 = i5 & (-57345);
                                str3 = str2;
                            } else {
                                i10 = i5;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1397051569, i10, -1, "com.kursx.smartbook.ui.TitleBar (TitleBar.kt:36)");
                            }
                            colors = (Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f());
                            TopAppBarColors topAppBarColorsM13432o = TopAppBarDefaults.f21924a.m13432o(actionBar, 0L, 0L, 0L, 0L, composerMo14944y, ((i10 >> 12) & 14) | (TopAppBarDefaults.f21930g << 15), 30);
                            Modifier modifierM5463i = SizeKt.m5463i(BackgroundKt.m3852b(modifier3, actionBar, null, 2, null), C1840Dp.m23553h(48));
                            composerMo14944y.mo14936q(-2044251827);
                            zMo14935p = composerMo14944y.mo14935p(colors);
                            objMo14909L = composerMo14944y.mo14909L();
                            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.i0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return TitleBarKt.m111144d(colors, (DrawScope) obj);
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            composerMo14944y.mo14933n();
                            AppBarKt.m10791p(ComposableLambdaKt.m16516e(-1995833333, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$2
                                /* JADX INFO: renamed from: b */
                                public final void m111146b(Composer composer2, int i13) {
                                    if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1995833333, i13, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous> (TitleBar.kt:40)");
                                    }
                                    if (str3 != null) {
                                        Modifier.Companion companion = Modifier.INSTANCE;
                                        Modifier modifierM5458d = SizeKt.m5458d(companion, 0.0f, 1, null);
                                        String str4 = str3;
                                        Alignment.Companion companion2 = Alignment.INSTANCE;
                                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5458d);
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
                                        long strongGrayTextColor = ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
                                        FontWeight fontWeightM22887f = FontWeight.INSTANCE.m22887f();
                                        TextKt.m13179c(str4, boxScopeInstance.mo5089a(companion, companion2.m16916h()), strongGrayTextColor, TextUnitKt.m23667f(20), null, fontWeightM22887f, null, 0L, null, null, TextUnitKt.m23667f(24), 0, false, 0, 0, null, null, composer2, 199680, 6, 130000);
                                        composer2.mo14926g();
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m111146b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), DrawModifierKt.m17138b(modifierM5463i, (Function1) objMo14909L), ComposableLambdaKt.m16516e(-1320673207, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$3
                                /* JADX INFO: renamed from: b */
                                public final void m111147b(Composer composer2, int i13) {
                                    if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1320673207, i13, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous> (TitleBar.kt:56)");
                                    }
                                    Function0 function0 = onBackPressed;
                                    final Colors colors2 = colors;
                                    IconButtonKt.m11864e(function0, null, false, null, null, ComposableLambdaKt.m16516e(-802265652, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$3.1
                                        /* JADX INFO: renamed from: b */
                                        public final void m111148b(Composer composer3, int i14) {
                                            if ((i14 & 3) == 2 && composer3.mo14921b()) {
                                                composer3.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-802265652, i14, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous>.<anonymous> (TitleBar.kt:57)");
                                            }
                                            IconKt.m11890c(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_back, composer3, 6), composer3, 0), StringResKt.m109986d(StringRes.back, new Object[0], composer3, 6), null, colors2.getMenuButtonColor(), composer3, VectorPainter.f27333n, 4);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m111148b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer2, 54), composer2, 196608, 30);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m111147b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), function4, 0.0f, null, topAppBarColorsM13432o, null, composerMo14944y, (i10 & 7168) | 390, 176);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            function3M111031a = function4;
                            j5 = actionBar;
                        } else {
                            composerMo14944y.mo14930k();
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                            }
                            i10 = i5;
                            modifier3 = modifier2;
                        }
                        str3 = str2;
                        function4 = function3M111031a;
                        actionBar = j4;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1397051569, i10, -1, "com.kursx.smartbook.ui.TitleBar (TitleBar.kt:36)");
                        }
                        colors = (Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f());
                        TopAppBarColors topAppBarColorsM13432o2 = TopAppBarDefaults.f21924a.m13432o(actionBar, 0L, 0L, 0L, 0L, composerMo14944y, ((i10 >> 12) & 14) | (TopAppBarDefaults.f21930g << 15), 30);
                        Modifier modifierM5463i2 = SizeKt.m5463i(BackgroundKt.m3852b(modifier3, actionBar, null, 2, null), C1840Dp.m23553h(48));
                        composerMo14944y.mo14936q(-2044251827);
                        zMo14935p = composerMo14944y.mo14935p(colors);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.i0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return TitleBarKt.m111144d(colors, (DrawScope) obj);
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.i0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return TitleBarKt.m111144d(colors, (DrawScope) obj);
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        composerMo14944y.mo14933n();
                        AppBarKt.m10791p(ComposableLambdaKt.m16516e(-1995833333, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$2
                            /* JADX INFO: renamed from: b */
                            public final void m111146b(Composer composer2, int i13) {
                                if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1995833333, i13, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous> (TitleBar.kt:40)");
                                }
                                if (str3 != null) {
                                    Modifier.Companion companion = Modifier.INSTANCE;
                                    Modifier modifierM5458d = SizeKt.m5458d(companion, 0.0f, 1, null);
                                    String str4 = str3;
                                    Alignment.Companion companion2 = Alignment.INSTANCE;
                                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5458d);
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
                                    long strongGrayTextColor = ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
                                    FontWeight fontWeightM22887f = FontWeight.INSTANCE.m22887f();
                                    TextKt.m13179c(str4, boxScopeInstance.mo5089a(companion, companion2.m16916h()), strongGrayTextColor, TextUnitKt.m23667f(20), null, fontWeightM22887f, null, 0L, null, null, TextUnitKt.m23667f(24), 0, false, 0, 0, null, null, composer2, 199680, 6, 130000);
                                    composer2.mo14926g();
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m111146b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), DrawModifierKt.m17138b(modifierM5463i2, (Function1) objMo14909L), ComposableLambdaKt.m16516e(-1320673207, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$3
                            /* JADX INFO: renamed from: b */
                            public final void m111147b(Composer composer2, int i13) {
                                if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1320673207, i13, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous> (TitleBar.kt:56)");
                                }
                                Function0 function0 = onBackPressed;
                                final Colors colors2 = colors;
                                IconButtonKt.m11864e(function0, null, false, null, null, ComposableLambdaKt.m16516e(-802265652, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$3.1
                                    /* JADX INFO: renamed from: b */
                                    public final void m111148b(Composer composer3, int i14) {
                                        if ((i14 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-802265652, i14, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous>.<anonymous> (TitleBar.kt:57)");
                                        }
                                        IconKt.m11890c(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_back, composer3, 6), composer3, 0), StringResKt.m109986d(StringRes.back, new Object[0], composer3, 6), null, colors2.getMenuButtonColor(), composer3, VectorPainter.f27333n, 4);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m111148b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, 196608, 30);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m111147b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), function4, 0.0f, null, topAppBarColorsM13432o2, null, composerMo14944y, (i10 & 7168) | 390, 176);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function3M111031a = function4;
                        j5 = actionBar;
                    } else {
                        composerMo14944y.mo14930k();
                        modifier3 = modifier2;
                        str3 = str2;
                        j5 = j4;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier4 = modifier3;
                        final Function3 function5 = function3M111031a;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.j0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return TitleBarKt.m111145e(onBackPressed, modifier4, str3, function5, j5, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 |= 3072;
                function3M111031a = function3;
                if ((i3 & 24576) == 0) {
                    if ((i4 & 16) == 0) {
                        j4 = j3;
                        if (composerMo14944y.mo14941v(j4)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i5 |= i11;
                    } else {
                        j4 = j3;
                    }
                    i11 = Segment.SIZE;
                    i5 |= i11;
                } else {
                    j4 = j3;
                }
                if ((i5 & 9363) == 9362) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            str2 = null;
                        }
                        if (i8 != 0) {
                            function3M111031a = ComposableSingletons$TitleBarKt.f121257a.m111031a();
                        }
                        if ((i4 & 16) != 0) {
                            actionBar = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getActionBar();
                            function4 = function3M111031a;
                            i10 = i5 & (-57345);
                            str3 = str2;
                        } else {
                            i10 = i5;
                            str3 = str2;
                            function4 = function3M111031a;
                            actionBar = j4;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            str2 = null;
                        }
                        if (i8 != 0) {
                            function3M111031a = ComposableSingletons$TitleBarKt.f121257a.m111031a();
                        }
                        if ((i4 & 16) != 0) {
                            actionBar = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getActionBar();
                            function4 = function3M111031a;
                            i10 = i5 & (-57345);
                            str3 = str2;
                        } else {
                            i10 = i5;
                            str3 = str2;
                            function4 = function3M111031a;
                            actionBar = j4;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1397051569, i10, -1, "com.kursx.smartbook.ui.TitleBar (TitleBar.kt:36)");
                    }
                    colors = (Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f());
                    TopAppBarColors topAppBarColorsM13432o3 = TopAppBarDefaults.f21924a.m13432o(actionBar, 0L, 0L, 0L, 0L, composerMo14944y, ((i10 >> 12) & 14) | (TopAppBarDefaults.f21930g << 15), 30);
                    Modifier modifierM5463i3 = SizeKt.m5463i(BackgroundKt.m3852b(modifier3, actionBar, null, 2, null), C1840Dp.m23553h(48));
                    composerMo14944y.mo14936q(-2044251827);
                    zMo14935p = composerMo14944y.mo14935p(colors);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.i0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return TitleBarKt.m111144d(colors, (DrawScope) obj);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.i0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return TitleBarKt.m111144d(colors, (DrawScope) obj);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    composerMo14944y.mo14933n();
                    AppBarKt.m10791p(ComposableLambdaKt.m16516e(-1995833333, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$2
                        /* JADX INFO: renamed from: b */
                        public final void m111146b(Composer composer2, int i13) {
                            if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1995833333, i13, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous> (TitleBar.kt:40)");
                            }
                            if (str3 != null) {
                                Modifier.Companion companion = Modifier.INSTANCE;
                                Modifier modifierM5458d = SizeKt.m5458d(companion, 0.0f, 1, null);
                                String str4 = str3;
                                Alignment.Companion companion2 = Alignment.INSTANCE;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5458d);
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
                                long strongGrayTextColor = ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
                                FontWeight fontWeightM22887f = FontWeight.INSTANCE.m22887f();
                                TextKt.m13179c(str4, boxScopeInstance.mo5089a(companion, companion2.m16916h()), strongGrayTextColor, TextUnitKt.m23667f(20), null, fontWeightM22887f, null, 0L, null, null, TextUnitKt.m23667f(24), 0, false, 0, 0, null, null, composer2, 199680, 6, 130000);
                                composer2.mo14926g();
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m111146b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), DrawModifierKt.m17138b(modifierM5463i3, (Function1) objMo14909L), ComposableLambdaKt.m16516e(-1320673207, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$3
                        /* JADX INFO: renamed from: b */
                        public final void m111147b(Composer composer2, int i13) {
                            if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1320673207, i13, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous> (TitleBar.kt:56)");
                            }
                            Function0 function0 = onBackPressed;
                            final Colors colors2 = colors;
                            IconButtonKt.m11864e(function0, null, false, null, null, ComposableLambdaKt.m16516e(-802265652, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$3.1
                                /* JADX INFO: renamed from: b */
                                public final void m111148b(Composer composer3, int i14) {
                                    if ((i14 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-802265652, i14, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous>.<anonymous> (TitleBar.kt:57)");
                                    }
                                    IconKt.m11890c(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_back, composer3, 6), composer3, 0), StringResKt.m109986d(StringRes.back, new Object[0], composer3, 6), null, colors2.getMenuButtonColor(), composer3, VectorPainter.f27333n, 4);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m111148b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 196608, 30);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m111147b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), function4, 0.0f, null, topAppBarColorsM13432o3, null, composerMo14944y, (i10 & 7168) | 390, 176);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function3M111031a = function4;
                    j5 = actionBar;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            str2 = null;
                        }
                        if (i8 != 0) {
                            function3M111031a = ComposableSingletons$TitleBarKt.f121257a.m111031a();
                        }
                        if ((i4 & 16) != 0) {
                            actionBar = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getActionBar();
                            function4 = function3M111031a;
                            i10 = i5 & (-57345);
                            str3 = str2;
                        } else {
                            i10 = i5;
                            str3 = str2;
                            function4 = function3M111031a;
                            actionBar = j4;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            str2 = null;
                        }
                        if (i8 != 0) {
                            function3M111031a = ComposableSingletons$TitleBarKt.f121257a.m111031a();
                        }
                        if ((i4 & 16) != 0) {
                            actionBar = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getActionBar();
                            function4 = function3M111031a;
                            i10 = i5 & (-57345);
                            str3 = str2;
                        } else {
                            i10 = i5;
                            str3 = str2;
                            function4 = function3M111031a;
                            actionBar = j4;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1397051569, i10, -1, "com.kursx.smartbook.ui.TitleBar (TitleBar.kt:36)");
                    }
                    colors = (Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f());
                    TopAppBarColors topAppBarColorsM13432o4 = TopAppBarDefaults.f21924a.m13432o(actionBar, 0L, 0L, 0L, 0L, composerMo14944y, ((i10 >> 12) & 14) | (TopAppBarDefaults.f21930g << 15), 30);
                    Modifier modifierM5463i4 = SizeKt.m5463i(BackgroundKt.m3852b(modifier3, actionBar, null, 2, null), C1840Dp.m23553h(48));
                    composerMo14944y.mo14936q(-2044251827);
                    zMo14935p = composerMo14944y.mo14935p(colors);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.i0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return TitleBarKt.m111144d(colors, (DrawScope) obj);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.i0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return TitleBarKt.m111144d(colors, (DrawScope) obj);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    composerMo14944y.mo14933n();
                    AppBarKt.m10791p(ComposableLambdaKt.m16516e(-1995833333, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$2
                        /* JADX INFO: renamed from: b */
                        public final void m111146b(Composer composer2, int i13) {
                            if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1995833333, i13, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous> (TitleBar.kt:40)");
                            }
                            if (str3 != null) {
                                Modifier.Companion companion = Modifier.INSTANCE;
                                Modifier modifierM5458d = SizeKt.m5458d(companion, 0.0f, 1, null);
                                String str4 = str3;
                                Alignment.Companion companion2 = Alignment.INSTANCE;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5458d);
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
                                long strongGrayTextColor = ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
                                FontWeight fontWeightM22887f = FontWeight.INSTANCE.m22887f();
                                TextKt.m13179c(str4, boxScopeInstance.mo5089a(companion, companion2.m16916h()), strongGrayTextColor, TextUnitKt.m23667f(20), null, fontWeightM22887f, null, 0L, null, null, TextUnitKt.m23667f(24), 0, false, 0, 0, null, null, composer2, 199680, 6, 130000);
                                composer2.mo14926g();
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m111146b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), DrawModifierKt.m17138b(modifierM5463i4, (Function1) objMo14909L), ComposableLambdaKt.m16516e(-1320673207, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$3
                        /* JADX INFO: renamed from: b */
                        public final void m111147b(Composer composer2, int i13) {
                            if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1320673207, i13, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous> (TitleBar.kt:56)");
                            }
                            Function0 function0 = onBackPressed;
                            final Colors colors2 = colors;
                            IconButtonKt.m11864e(function0, null, false, null, null, ComposableLambdaKt.m16516e(-802265652, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$3.1
                                /* JADX INFO: renamed from: b */
                                public final void m111148b(Composer composer3, int i14) {
                                    if ((i14 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-802265652, i14, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous>.<anonymous> (TitleBar.kt:57)");
                                    }
                                    IconKt.m11890c(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_back, composer3, 6), composer3, 0), StringResKt.m109986d(StringRes.back, new Object[0], composer3, 6), null, colors2.getMenuButtonColor(), composer3, VectorPainter.f27333n, 4);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m111148b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 196608, 30);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m111147b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), function4, 0.0f, null, topAppBarColorsM13432o4, null, composerMo14944y, (i10 & 7168) | 390, 176);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function3M111031a = function4;
                    j5 = actionBar;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier5 = modifier3;
                    final Function3 function6 = function3M111031a;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.j0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TitleBarKt.m111145e(onBackPressed, modifier5, str3, function6, j5, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 384;
            str2 = str;
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    function3M111031a = function3;
                    if (composerMo14944y.mo14911N(function3M111031a)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                if ((i3 & 24576) == 0) {
                    if ((i4 & 16) == 0) {
                        j4 = j3;
                        if (composerMo14944y.mo14941v(j4)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i5 |= i11;
                    } else {
                        j4 = j3;
                    }
                    i11 = Segment.SIZE;
                    i5 |= i11;
                } else {
                    j4 = j3;
                }
                if ((i5 & 9363) == 9362) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            str2 = null;
                        }
                        if (i8 != 0) {
                            function3M111031a = ComposableSingletons$TitleBarKt.f121257a.m111031a();
                        }
                        if ((i4 & 16) != 0) {
                            actionBar = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getActionBar();
                            function4 = function3M111031a;
                            i10 = i5 & (-57345);
                            str3 = str2;
                        } else {
                            i10 = i5;
                            str3 = str2;
                            function4 = function3M111031a;
                            actionBar = j4;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            str2 = null;
                        }
                        if (i8 != 0) {
                            function3M111031a = ComposableSingletons$TitleBarKt.f121257a.m111031a();
                        }
                        if ((i4 & 16) != 0) {
                            actionBar = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getActionBar();
                            function4 = function3M111031a;
                            i10 = i5 & (-57345);
                            str3 = str2;
                        } else {
                            i10 = i5;
                            str3 = str2;
                            function4 = function3M111031a;
                            actionBar = j4;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1397051569, i10, -1, "com.kursx.smartbook.ui.TitleBar (TitleBar.kt:36)");
                    }
                    colors = (Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f());
                    TopAppBarColors topAppBarColorsM13432o5 = TopAppBarDefaults.f21924a.m13432o(actionBar, 0L, 0L, 0L, 0L, composerMo14944y, ((i10 >> 12) & 14) | (TopAppBarDefaults.f21930g << 15), 30);
                    Modifier modifierM5463i5 = SizeKt.m5463i(BackgroundKt.m3852b(modifier3, actionBar, null, 2, null), C1840Dp.m23553h(48));
                    composerMo14944y.mo14936q(-2044251827);
                    zMo14935p = composerMo14944y.mo14935p(colors);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.i0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return TitleBarKt.m111144d(colors, (DrawScope) obj);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.i0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return TitleBarKt.m111144d(colors, (DrawScope) obj);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    composerMo14944y.mo14933n();
                    AppBarKt.m10791p(ComposableLambdaKt.m16516e(-1995833333, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$2
                        /* JADX INFO: renamed from: b */
                        public final void m111146b(Composer composer2, int i13) {
                            if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1995833333, i13, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous> (TitleBar.kt:40)");
                            }
                            if (str3 != null) {
                                Modifier.Companion companion = Modifier.INSTANCE;
                                Modifier modifierM5458d = SizeKt.m5458d(companion, 0.0f, 1, null);
                                String str4 = str3;
                                Alignment.Companion companion2 = Alignment.INSTANCE;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5458d);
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
                                long strongGrayTextColor = ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
                                FontWeight fontWeightM22887f = FontWeight.INSTANCE.m22887f();
                                TextKt.m13179c(str4, boxScopeInstance.mo5089a(companion, companion2.m16916h()), strongGrayTextColor, TextUnitKt.m23667f(20), null, fontWeightM22887f, null, 0L, null, null, TextUnitKt.m23667f(24), 0, false, 0, 0, null, null, composer2, 199680, 6, 130000);
                                composer2.mo14926g();
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m111146b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), DrawModifierKt.m17138b(modifierM5463i5, (Function1) objMo14909L), ComposableLambdaKt.m16516e(-1320673207, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$3
                        /* JADX INFO: renamed from: b */
                        public final void m111147b(Composer composer2, int i13) {
                            if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1320673207, i13, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous> (TitleBar.kt:56)");
                            }
                            Function0 function0 = onBackPressed;
                            final Colors colors2 = colors;
                            IconButtonKt.m11864e(function0, null, false, null, null, ComposableLambdaKt.m16516e(-802265652, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$3.1
                                /* JADX INFO: renamed from: b */
                                public final void m111148b(Composer composer3, int i14) {
                                    if ((i14 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-802265652, i14, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous>.<anonymous> (TitleBar.kt:57)");
                                    }
                                    IconKt.m11890c(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_back, composer3, 6), composer3, 0), StringResKt.m109986d(StringRes.back, new Object[0], composer3, 6), null, colors2.getMenuButtonColor(), composer3, VectorPainter.f27333n, 4);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m111148b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 196608, 30);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m111147b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), function4, 0.0f, null, topAppBarColorsM13432o5, null, composerMo14944y, (i10 & 7168) | 390, 176);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function3M111031a = function4;
                    j5 = actionBar;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            str2 = null;
                        }
                        if (i8 != 0) {
                            function3M111031a = ComposableSingletons$TitleBarKt.f121257a.m111031a();
                        }
                        if ((i4 & 16) != 0) {
                            actionBar = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getActionBar();
                            function4 = function3M111031a;
                            i10 = i5 & (-57345);
                            str3 = str2;
                        } else {
                            i10 = i5;
                            str3 = str2;
                            function4 = function3M111031a;
                            actionBar = j4;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            str2 = null;
                        }
                        if (i8 != 0) {
                            function3M111031a = ComposableSingletons$TitleBarKt.f121257a.m111031a();
                        }
                        if ((i4 & 16) != 0) {
                            actionBar = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getActionBar();
                            function4 = function3M111031a;
                            i10 = i5 & (-57345);
                            str3 = str2;
                        } else {
                            i10 = i5;
                            str3 = str2;
                            function4 = function3M111031a;
                            actionBar = j4;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1397051569, i10, -1, "com.kursx.smartbook.ui.TitleBar (TitleBar.kt:36)");
                    }
                    colors = (Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f());
                    TopAppBarColors topAppBarColorsM13432o6 = TopAppBarDefaults.f21924a.m13432o(actionBar, 0L, 0L, 0L, 0L, composerMo14944y, ((i10 >> 12) & 14) | (TopAppBarDefaults.f21930g << 15), 30);
                    Modifier modifierM5463i6 = SizeKt.m5463i(BackgroundKt.m3852b(modifier3, actionBar, null, 2, null), C1840Dp.m23553h(48));
                    composerMo14944y.mo14936q(-2044251827);
                    zMo14935p = composerMo14944y.mo14935p(colors);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.i0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return TitleBarKt.m111144d(colors, (DrawScope) obj);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.i0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return TitleBarKt.m111144d(colors, (DrawScope) obj);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    composerMo14944y.mo14933n();
                    AppBarKt.m10791p(ComposableLambdaKt.m16516e(-1995833333, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$2
                        /* JADX INFO: renamed from: b */
                        public final void m111146b(Composer composer2, int i13) {
                            if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1995833333, i13, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous> (TitleBar.kt:40)");
                            }
                            if (str3 != null) {
                                Modifier.Companion companion = Modifier.INSTANCE;
                                Modifier modifierM5458d = SizeKt.m5458d(companion, 0.0f, 1, null);
                                String str4 = str3;
                                Alignment.Companion companion2 = Alignment.INSTANCE;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5458d);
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
                                long strongGrayTextColor = ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
                                FontWeight fontWeightM22887f = FontWeight.INSTANCE.m22887f();
                                TextKt.m13179c(str4, boxScopeInstance.mo5089a(companion, companion2.m16916h()), strongGrayTextColor, TextUnitKt.m23667f(20), null, fontWeightM22887f, null, 0L, null, null, TextUnitKt.m23667f(24), 0, false, 0, 0, null, null, composer2, 199680, 6, 130000);
                                composer2.mo14926g();
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m111146b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), DrawModifierKt.m17138b(modifierM5463i6, (Function1) objMo14909L), ComposableLambdaKt.m16516e(-1320673207, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$3
                        /* JADX INFO: renamed from: b */
                        public final void m111147b(Composer composer2, int i13) {
                            if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1320673207, i13, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous> (TitleBar.kt:56)");
                            }
                            Function0 function0 = onBackPressed;
                            final Colors colors2 = colors;
                            IconButtonKt.m11864e(function0, null, false, null, null, ComposableLambdaKt.m16516e(-802265652, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$3.1
                                /* JADX INFO: renamed from: b */
                                public final void m111148b(Composer composer3, int i14) {
                                    if ((i14 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-802265652, i14, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous>.<anonymous> (TitleBar.kt:57)");
                                    }
                                    IconKt.m11890c(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_back, composer3, 6), composer3, 0), StringResKt.m109986d(StringRes.back, new Object[0], composer3, 6), null, colors2.getMenuButtonColor(), composer3, VectorPainter.f27333n, 4);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m111148b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 196608, 30);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m111147b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), function4, 0.0f, null, topAppBarColorsM13432o6, null, composerMo14944y, (i10 & 7168) | 390, 176);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function3M111031a = function4;
                    j5 = actionBar;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier6 = modifier3;
                    final Function3 function7 = function3M111031a;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.j0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TitleBarKt.m111145e(onBackPressed, modifier6, str3, function7, j5, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 3072;
            function3M111031a = function3;
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    j4 = j3;
                    if (composerMo14944y.mo14941v(j4)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i11;
                } else {
                    j4 = j3;
                }
                i11 = Segment.SIZE;
                i5 |= i11;
            } else {
                j4 = j3;
            }
            if ((i5 & 9363) == 9362) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        str2 = null;
                    }
                    if (i8 != 0) {
                        function3M111031a = ComposableSingletons$TitleBarKt.f121257a.m111031a();
                    }
                    if ((i4 & 16) != 0) {
                        actionBar = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getActionBar();
                        function4 = function3M111031a;
                        i10 = i5 & (-57345);
                        str3 = str2;
                    } else {
                        i10 = i5;
                        str3 = str2;
                        function4 = function3M111031a;
                        actionBar = j4;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        str2 = null;
                    }
                    if (i8 != 0) {
                        function3M111031a = ComposableSingletons$TitleBarKt.f121257a.m111031a();
                    }
                    if ((i4 & 16) != 0) {
                        actionBar = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getActionBar();
                        function4 = function3M111031a;
                        i10 = i5 & (-57345);
                        str3 = str2;
                    } else {
                        i10 = i5;
                        str3 = str2;
                        function4 = function3M111031a;
                        actionBar = j4;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1397051569, i10, -1, "com.kursx.smartbook.ui.TitleBar (TitleBar.kt:36)");
                }
                colors = (Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f());
                TopAppBarColors topAppBarColorsM13432o7 = TopAppBarDefaults.f21924a.m13432o(actionBar, 0L, 0L, 0L, 0L, composerMo14944y, ((i10 >> 12) & 14) | (TopAppBarDefaults.f21930g << 15), 30);
                Modifier modifierM5463i7 = SizeKt.m5463i(BackgroundKt.m3852b(modifier3, actionBar, null, 2, null), C1840Dp.m23553h(48));
                composerMo14944y.mo14936q(-2044251827);
                zMo14935p = composerMo14944y.mo14935p(colors);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.i0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TitleBarKt.m111144d(colors, (DrawScope) obj);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.i0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TitleBarKt.m111144d(colors, (DrawScope) obj);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                composerMo14944y.mo14933n();
                AppBarKt.m10791p(ComposableLambdaKt.m16516e(-1995833333, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$2
                    /* JADX INFO: renamed from: b */
                    public final void m111146b(Composer composer2, int i13) {
                        if ((i13 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1995833333, i13, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous> (TitleBar.kt:40)");
                        }
                        if (str3 != null) {
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM5458d = SizeKt.m5458d(companion, 0.0f, 1, null);
                            String str4 = str3;
                            Alignment.Companion companion2 = Alignment.INSTANCE;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5458d);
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
                            long strongGrayTextColor = ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
                            FontWeight fontWeightM22887f = FontWeight.INSTANCE.m22887f();
                            TextKt.m13179c(str4, boxScopeInstance.mo5089a(companion, companion2.m16916h()), strongGrayTextColor, TextUnitKt.m23667f(20), null, fontWeightM22887f, null, 0L, null, null, TextUnitKt.m23667f(24), 0, false, 0, 0, null, null, composer2, 199680, 6, 130000);
                            composer2.mo14926g();
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m111146b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), DrawModifierKt.m17138b(modifierM5463i7, (Function1) objMo14909L), ComposableLambdaKt.m16516e(-1320673207, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$3
                    /* JADX INFO: renamed from: b */
                    public final void m111147b(Composer composer2, int i13) {
                        if ((i13 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1320673207, i13, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous> (TitleBar.kt:56)");
                        }
                        Function0 function0 = onBackPressed;
                        final Colors colors2 = colors;
                        IconButtonKt.m11864e(function0, null, false, null, null, ComposableLambdaKt.m16516e(-802265652, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$3.1
                            /* JADX INFO: renamed from: b */
                            public final void m111148b(Composer composer3, int i14) {
                                if ((i14 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-802265652, i14, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous>.<anonymous> (TitleBar.kt:57)");
                                }
                                IconKt.m11890c(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_back, composer3, 6), composer3, 0), StringResKt.m109986d(StringRes.back, new Object[0], composer3, 6), null, colors2.getMenuButtonColor(), composer3, VectorPainter.f27333n, 4);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m111148b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 196608, 30);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m111147b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), function4, 0.0f, null, topAppBarColorsM13432o7, null, composerMo14944y, (i10 & 7168) | 390, 176);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function3M111031a = function4;
                j5 = actionBar;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        str2 = null;
                    }
                    if (i8 != 0) {
                        function3M111031a = ComposableSingletons$TitleBarKt.f121257a.m111031a();
                    }
                    if ((i4 & 16) != 0) {
                        actionBar = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getActionBar();
                        function4 = function3M111031a;
                        i10 = i5 & (-57345);
                        str3 = str2;
                    } else {
                        i10 = i5;
                        str3 = str2;
                        function4 = function3M111031a;
                        actionBar = j4;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        str2 = null;
                    }
                    if (i8 != 0) {
                        function3M111031a = ComposableSingletons$TitleBarKt.f121257a.m111031a();
                    }
                    if ((i4 & 16) != 0) {
                        actionBar = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getActionBar();
                        function4 = function3M111031a;
                        i10 = i5 & (-57345);
                        str3 = str2;
                    } else {
                        i10 = i5;
                        str3 = str2;
                        function4 = function3M111031a;
                        actionBar = j4;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1397051569, i10, -1, "com.kursx.smartbook.ui.TitleBar (TitleBar.kt:36)");
                }
                colors = (Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f());
                TopAppBarColors topAppBarColorsM13432o8 = TopAppBarDefaults.f21924a.m13432o(actionBar, 0L, 0L, 0L, 0L, composerMo14944y, ((i10 >> 12) & 14) | (TopAppBarDefaults.f21930g << 15), 30);
                Modifier modifierM5463i8 = SizeKt.m5463i(BackgroundKt.m3852b(modifier3, actionBar, null, 2, null), C1840Dp.m23553h(48));
                composerMo14944y.mo14936q(-2044251827);
                zMo14935p = composerMo14944y.mo14935p(colors);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.i0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TitleBarKt.m111144d(colors, (DrawScope) obj);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.i0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TitleBarKt.m111144d(colors, (DrawScope) obj);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                composerMo14944y.mo14933n();
                AppBarKt.m10791p(ComposableLambdaKt.m16516e(-1995833333, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$2
                    /* JADX INFO: renamed from: b */
                    public final void m111146b(Composer composer2, int i13) {
                        if ((i13 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1995833333, i13, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous> (TitleBar.kt:40)");
                        }
                        if (str3 != null) {
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM5458d = SizeKt.m5458d(companion, 0.0f, 1, null);
                            String str4 = str3;
                            Alignment.Companion companion2 = Alignment.INSTANCE;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5458d);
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
                            long strongGrayTextColor = ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
                            FontWeight fontWeightM22887f = FontWeight.INSTANCE.m22887f();
                            TextKt.m13179c(str4, boxScopeInstance.mo5089a(companion, companion2.m16916h()), strongGrayTextColor, TextUnitKt.m23667f(20), null, fontWeightM22887f, null, 0L, null, null, TextUnitKt.m23667f(24), 0, false, 0, 0, null, null, composer2, 199680, 6, 130000);
                            composer2.mo14926g();
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m111146b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), DrawModifierKt.m17138b(modifierM5463i8, (Function1) objMo14909L), ComposableLambdaKt.m16516e(-1320673207, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$3
                    /* JADX INFO: renamed from: b */
                    public final void m111147b(Composer composer2, int i13) {
                        if ((i13 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1320673207, i13, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous> (TitleBar.kt:56)");
                        }
                        Function0 function0 = onBackPressed;
                        final Colors colors2 = colors;
                        IconButtonKt.m11864e(function0, null, false, null, null, ComposableLambdaKt.m16516e(-802265652, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$3.1
                            /* JADX INFO: renamed from: b */
                            public final void m111148b(Composer composer3, int i14) {
                                if ((i14 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-802265652, i14, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous>.<anonymous> (TitleBar.kt:57)");
                                }
                                IconKt.m11890c(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_back, composer3, 6), composer3, 0), StringResKt.m109986d(StringRes.back, new Object[0], composer3, 6), null, colors2.getMenuButtonColor(), composer3, VectorPainter.f27333n, 4);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m111148b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 196608, 30);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m111147b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), function4, 0.0f, null, topAppBarColorsM13432o8, null, composerMo14944y, (i10 & 7168) | 390, 176);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function3M111031a = function4;
                j5 = actionBar;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier7 = modifier3;
                final Function3 function8 = function3M111031a;
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.j0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TitleBarKt.m111145e(onBackPressed, modifier7, str3, function8, j5, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i3 & 384) == 0) {
                str2 = str;
                if (composerMo14944y.mo14935p(str2)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    function3M111031a = function3;
                    if (composerMo14944y.mo14911N(function3M111031a)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                if ((i3 & 24576) == 0) {
                    if ((i4 & 16) == 0) {
                        j4 = j3;
                        if (composerMo14944y.mo14941v(j4)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i5 |= i11;
                    } else {
                        j4 = j3;
                    }
                    i11 = Segment.SIZE;
                    i5 |= i11;
                } else {
                    j4 = j3;
                }
                if ((i5 & 9363) == 9362) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            str2 = null;
                        }
                        if (i8 != 0) {
                            function3M111031a = ComposableSingletons$TitleBarKt.f121257a.m111031a();
                        }
                        if ((i4 & 16) != 0) {
                            actionBar = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getActionBar();
                            function4 = function3M111031a;
                            i10 = i5 & (-57345);
                            str3 = str2;
                        } else {
                            i10 = i5;
                            str3 = str2;
                            function4 = function3M111031a;
                            actionBar = j4;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            str2 = null;
                        }
                        if (i8 != 0) {
                            function3M111031a = ComposableSingletons$TitleBarKt.f121257a.m111031a();
                        }
                        if ((i4 & 16) != 0) {
                            actionBar = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getActionBar();
                            function4 = function3M111031a;
                            i10 = i5 & (-57345);
                            str3 = str2;
                        } else {
                            i10 = i5;
                            str3 = str2;
                            function4 = function3M111031a;
                            actionBar = j4;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1397051569, i10, -1, "com.kursx.smartbook.ui.TitleBar (TitleBar.kt:36)");
                    }
                    colors = (Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f());
                    TopAppBarColors topAppBarColorsM13432o9 = TopAppBarDefaults.f21924a.m13432o(actionBar, 0L, 0L, 0L, 0L, composerMo14944y, ((i10 >> 12) & 14) | (TopAppBarDefaults.f21930g << 15), 30);
                    Modifier modifierM5463i9 = SizeKt.m5463i(BackgroundKt.m3852b(modifier3, actionBar, null, 2, null), C1840Dp.m23553h(48));
                    composerMo14944y.mo14936q(-2044251827);
                    zMo14935p = composerMo14944y.mo14935p(colors);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.i0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return TitleBarKt.m111144d(colors, (DrawScope) obj);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.i0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return TitleBarKt.m111144d(colors, (DrawScope) obj);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    composerMo14944y.mo14933n();
                    AppBarKt.m10791p(ComposableLambdaKt.m16516e(-1995833333, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$2
                        /* JADX INFO: renamed from: b */
                        public final void m111146b(Composer composer2, int i13) {
                            if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1995833333, i13, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous> (TitleBar.kt:40)");
                            }
                            if (str3 != null) {
                                Modifier.Companion companion = Modifier.INSTANCE;
                                Modifier modifierM5458d = SizeKt.m5458d(companion, 0.0f, 1, null);
                                String str4 = str3;
                                Alignment.Companion companion2 = Alignment.INSTANCE;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5458d);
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
                                long strongGrayTextColor = ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
                                FontWeight fontWeightM22887f = FontWeight.INSTANCE.m22887f();
                                TextKt.m13179c(str4, boxScopeInstance.mo5089a(companion, companion2.m16916h()), strongGrayTextColor, TextUnitKt.m23667f(20), null, fontWeightM22887f, null, 0L, null, null, TextUnitKt.m23667f(24), 0, false, 0, 0, null, null, composer2, 199680, 6, 130000);
                                composer2.mo14926g();
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m111146b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), DrawModifierKt.m17138b(modifierM5463i9, (Function1) objMo14909L), ComposableLambdaKt.m16516e(-1320673207, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$3
                        /* JADX INFO: renamed from: b */
                        public final void m111147b(Composer composer2, int i13) {
                            if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1320673207, i13, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous> (TitleBar.kt:56)");
                            }
                            Function0 function0 = onBackPressed;
                            final Colors colors2 = colors;
                            IconButtonKt.m11864e(function0, null, false, null, null, ComposableLambdaKt.m16516e(-802265652, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$3.1
                                /* JADX INFO: renamed from: b */
                                public final void m111148b(Composer composer3, int i14) {
                                    if ((i14 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-802265652, i14, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous>.<anonymous> (TitleBar.kt:57)");
                                    }
                                    IconKt.m11890c(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_back, composer3, 6), composer3, 0), StringResKt.m109986d(StringRes.back, new Object[0], composer3, 6), null, colors2.getMenuButtonColor(), composer3, VectorPainter.f27333n, 4);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m111148b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 196608, 30);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m111147b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), function4, 0.0f, null, topAppBarColorsM13432o9, null, composerMo14944y, (i10 & 7168) | 390, 176);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function3M111031a = function4;
                    j5 = actionBar;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            str2 = null;
                        }
                        if (i8 != 0) {
                            function3M111031a = ComposableSingletons$TitleBarKt.f121257a.m111031a();
                        }
                        if ((i4 & 16) != 0) {
                            actionBar = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getActionBar();
                            function4 = function3M111031a;
                            i10 = i5 & (-57345);
                            str3 = str2;
                        } else {
                            i10 = i5;
                            str3 = str2;
                            function4 = function3M111031a;
                            actionBar = j4;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            str2 = null;
                        }
                        if (i8 != 0) {
                            function3M111031a = ComposableSingletons$TitleBarKt.f121257a.m111031a();
                        }
                        if ((i4 & 16) != 0) {
                            actionBar = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getActionBar();
                            function4 = function3M111031a;
                            i10 = i5 & (-57345);
                            str3 = str2;
                        } else {
                            i10 = i5;
                            str3 = str2;
                            function4 = function3M111031a;
                            actionBar = j4;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1397051569, i10, -1, "com.kursx.smartbook.ui.TitleBar (TitleBar.kt:36)");
                    }
                    colors = (Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f());
                    TopAppBarColors topAppBarColorsM13432o10 = TopAppBarDefaults.f21924a.m13432o(actionBar, 0L, 0L, 0L, 0L, composerMo14944y, ((i10 >> 12) & 14) | (TopAppBarDefaults.f21930g << 15), 30);
                    Modifier modifierM5463i10 = SizeKt.m5463i(BackgroundKt.m3852b(modifier3, actionBar, null, 2, null), C1840Dp.m23553h(48));
                    composerMo14944y.mo14936q(-2044251827);
                    zMo14935p = composerMo14944y.mo14935p(colors);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.i0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return TitleBarKt.m111144d(colors, (DrawScope) obj);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.i0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return TitleBarKt.m111144d(colors, (DrawScope) obj);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    composerMo14944y.mo14933n();
                    AppBarKt.m10791p(ComposableLambdaKt.m16516e(-1995833333, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$2
                        /* JADX INFO: renamed from: b */
                        public final void m111146b(Composer composer2, int i13) {
                            if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1995833333, i13, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous> (TitleBar.kt:40)");
                            }
                            if (str3 != null) {
                                Modifier.Companion companion = Modifier.INSTANCE;
                                Modifier modifierM5458d = SizeKt.m5458d(companion, 0.0f, 1, null);
                                String str4 = str3;
                                Alignment.Companion companion2 = Alignment.INSTANCE;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5458d);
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
                                long strongGrayTextColor = ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
                                FontWeight fontWeightM22887f = FontWeight.INSTANCE.m22887f();
                                TextKt.m13179c(str4, boxScopeInstance.mo5089a(companion, companion2.m16916h()), strongGrayTextColor, TextUnitKt.m23667f(20), null, fontWeightM22887f, null, 0L, null, null, TextUnitKt.m23667f(24), 0, false, 0, 0, null, null, composer2, 199680, 6, 130000);
                                composer2.mo14926g();
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m111146b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), DrawModifierKt.m17138b(modifierM5463i10, (Function1) objMo14909L), ComposableLambdaKt.m16516e(-1320673207, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$3
                        /* JADX INFO: renamed from: b */
                        public final void m111147b(Composer composer2, int i13) {
                            if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1320673207, i13, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous> (TitleBar.kt:56)");
                            }
                            Function0 function0 = onBackPressed;
                            final Colors colors2 = colors;
                            IconButtonKt.m11864e(function0, null, false, null, null, ComposableLambdaKt.m16516e(-802265652, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$3.1
                                /* JADX INFO: renamed from: b */
                                public final void m111148b(Composer composer3, int i14) {
                                    if ((i14 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-802265652, i14, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous>.<anonymous> (TitleBar.kt:57)");
                                    }
                                    IconKt.m11890c(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_back, composer3, 6), composer3, 0), StringResKt.m109986d(StringRes.back, new Object[0], composer3, 6), null, colors2.getMenuButtonColor(), composer3, VectorPainter.f27333n, 4);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m111148b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 196608, 30);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m111147b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), function4, 0.0f, null, topAppBarColorsM13432o10, null, composerMo14944y, (i10 & 7168) | 390, 176);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function3M111031a = function4;
                    j5 = actionBar;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier8 = modifier3;
                    final Function3 function9 = function3M111031a;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.j0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TitleBarKt.m111145e(onBackPressed, modifier8, str3, function9, j5, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 3072;
            function3M111031a = function3;
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    j4 = j3;
                    if (composerMo14944y.mo14941v(j4)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i11;
                } else {
                    j4 = j3;
                }
                i11 = Segment.SIZE;
                i5 |= i11;
            } else {
                j4 = j3;
            }
            if ((i5 & 9363) == 9362) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        str2 = null;
                    }
                    if (i8 != 0) {
                        function3M111031a = ComposableSingletons$TitleBarKt.f121257a.m111031a();
                    }
                    if ((i4 & 16) != 0) {
                        actionBar = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getActionBar();
                        function4 = function3M111031a;
                        i10 = i5 & (-57345);
                        str3 = str2;
                    } else {
                        i10 = i5;
                        str3 = str2;
                        function4 = function3M111031a;
                        actionBar = j4;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        str2 = null;
                    }
                    if (i8 != 0) {
                        function3M111031a = ComposableSingletons$TitleBarKt.f121257a.m111031a();
                    }
                    if ((i4 & 16) != 0) {
                        actionBar = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getActionBar();
                        function4 = function3M111031a;
                        i10 = i5 & (-57345);
                        str3 = str2;
                    } else {
                        i10 = i5;
                        str3 = str2;
                        function4 = function3M111031a;
                        actionBar = j4;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1397051569, i10, -1, "com.kursx.smartbook.ui.TitleBar (TitleBar.kt:36)");
                }
                colors = (Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f());
                TopAppBarColors topAppBarColorsM13432o11 = TopAppBarDefaults.f21924a.m13432o(actionBar, 0L, 0L, 0L, 0L, composerMo14944y, ((i10 >> 12) & 14) | (TopAppBarDefaults.f21930g << 15), 30);
                Modifier modifierM5463i11 = SizeKt.m5463i(BackgroundKt.m3852b(modifier3, actionBar, null, 2, null), C1840Dp.m23553h(48));
                composerMo14944y.mo14936q(-2044251827);
                zMo14935p = composerMo14944y.mo14935p(colors);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.i0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TitleBarKt.m111144d(colors, (DrawScope) obj);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.i0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TitleBarKt.m111144d(colors, (DrawScope) obj);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                composerMo14944y.mo14933n();
                AppBarKt.m10791p(ComposableLambdaKt.m16516e(-1995833333, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$2
                    /* JADX INFO: renamed from: b */
                    public final void m111146b(Composer composer2, int i13) {
                        if ((i13 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1995833333, i13, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous> (TitleBar.kt:40)");
                        }
                        if (str3 != null) {
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM5458d = SizeKt.m5458d(companion, 0.0f, 1, null);
                            String str4 = str3;
                            Alignment.Companion companion2 = Alignment.INSTANCE;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5458d);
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
                            long strongGrayTextColor = ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
                            FontWeight fontWeightM22887f = FontWeight.INSTANCE.m22887f();
                            TextKt.m13179c(str4, boxScopeInstance.mo5089a(companion, companion2.m16916h()), strongGrayTextColor, TextUnitKt.m23667f(20), null, fontWeightM22887f, null, 0L, null, null, TextUnitKt.m23667f(24), 0, false, 0, 0, null, null, composer2, 199680, 6, 130000);
                            composer2.mo14926g();
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m111146b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), DrawModifierKt.m17138b(modifierM5463i11, (Function1) objMo14909L), ComposableLambdaKt.m16516e(-1320673207, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$3
                    /* JADX INFO: renamed from: b */
                    public final void m111147b(Composer composer2, int i13) {
                        if ((i13 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1320673207, i13, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous> (TitleBar.kt:56)");
                        }
                        Function0 function0 = onBackPressed;
                        final Colors colors2 = colors;
                        IconButtonKt.m11864e(function0, null, false, null, null, ComposableLambdaKt.m16516e(-802265652, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$3.1
                            /* JADX INFO: renamed from: b */
                            public final void m111148b(Composer composer3, int i14) {
                                if ((i14 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-802265652, i14, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous>.<anonymous> (TitleBar.kt:57)");
                                }
                                IconKt.m11890c(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_back, composer3, 6), composer3, 0), StringResKt.m109986d(StringRes.back, new Object[0], composer3, 6), null, colors2.getMenuButtonColor(), composer3, VectorPainter.f27333n, 4);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m111148b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 196608, 30);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m111147b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), function4, 0.0f, null, topAppBarColorsM13432o11, null, composerMo14944y, (i10 & 7168) | 390, 176);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function3M111031a = function4;
                j5 = actionBar;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        str2 = null;
                    }
                    if (i8 != 0) {
                        function3M111031a = ComposableSingletons$TitleBarKt.f121257a.m111031a();
                    }
                    if ((i4 & 16) != 0) {
                        actionBar = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getActionBar();
                        function4 = function3M111031a;
                        i10 = i5 & (-57345);
                        str3 = str2;
                    } else {
                        i10 = i5;
                        str3 = str2;
                        function4 = function3M111031a;
                        actionBar = j4;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        str2 = null;
                    }
                    if (i8 != 0) {
                        function3M111031a = ComposableSingletons$TitleBarKt.f121257a.m111031a();
                    }
                    if ((i4 & 16) != 0) {
                        actionBar = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getActionBar();
                        function4 = function3M111031a;
                        i10 = i5 & (-57345);
                        str3 = str2;
                    } else {
                        i10 = i5;
                        str3 = str2;
                        function4 = function3M111031a;
                        actionBar = j4;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1397051569, i10, -1, "com.kursx.smartbook.ui.TitleBar (TitleBar.kt:36)");
                }
                colors = (Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f());
                TopAppBarColors topAppBarColorsM13432o12 = TopAppBarDefaults.f21924a.m13432o(actionBar, 0L, 0L, 0L, 0L, composerMo14944y, ((i10 >> 12) & 14) | (TopAppBarDefaults.f21930g << 15), 30);
                Modifier modifierM5463i12 = SizeKt.m5463i(BackgroundKt.m3852b(modifier3, actionBar, null, 2, null), C1840Dp.m23553h(48));
                composerMo14944y.mo14936q(-2044251827);
                zMo14935p = composerMo14944y.mo14935p(colors);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.i0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TitleBarKt.m111144d(colors, (DrawScope) obj);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.i0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TitleBarKt.m111144d(colors, (DrawScope) obj);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                composerMo14944y.mo14933n();
                AppBarKt.m10791p(ComposableLambdaKt.m16516e(-1995833333, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$2
                    /* JADX INFO: renamed from: b */
                    public final void m111146b(Composer composer2, int i13) {
                        if ((i13 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1995833333, i13, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous> (TitleBar.kt:40)");
                        }
                        if (str3 != null) {
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM5458d = SizeKt.m5458d(companion, 0.0f, 1, null);
                            String str4 = str3;
                            Alignment.Companion companion2 = Alignment.INSTANCE;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5458d);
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
                            long strongGrayTextColor = ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
                            FontWeight fontWeightM22887f = FontWeight.INSTANCE.m22887f();
                            TextKt.m13179c(str4, boxScopeInstance.mo5089a(companion, companion2.m16916h()), strongGrayTextColor, TextUnitKt.m23667f(20), null, fontWeightM22887f, null, 0L, null, null, TextUnitKt.m23667f(24), 0, false, 0, 0, null, null, composer2, 199680, 6, 130000);
                            composer2.mo14926g();
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m111146b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), DrawModifierKt.m17138b(modifierM5463i12, (Function1) objMo14909L), ComposableLambdaKt.m16516e(-1320673207, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$3
                    /* JADX INFO: renamed from: b */
                    public final void m111147b(Composer composer2, int i13) {
                        if ((i13 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1320673207, i13, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous> (TitleBar.kt:56)");
                        }
                        Function0 function0 = onBackPressed;
                        final Colors colors2 = colors;
                        IconButtonKt.m11864e(function0, null, false, null, null, ComposableLambdaKt.m16516e(-802265652, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$3.1
                            /* JADX INFO: renamed from: b */
                            public final void m111148b(Composer composer3, int i14) {
                                if ((i14 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-802265652, i14, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous>.<anonymous> (TitleBar.kt:57)");
                                }
                                IconKt.m11890c(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_back, composer3, 6), composer3, 0), StringResKt.m109986d(StringRes.back, new Object[0], composer3, 6), null, colors2.getMenuButtonColor(), composer3, VectorPainter.f27333n, 4);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m111148b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 196608, 30);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m111147b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), function4, 0.0f, null, topAppBarColorsM13432o12, null, composerMo14944y, (i10 & 7168) | 390, 176);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function3M111031a = function4;
                j5 = actionBar;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier9 = modifier3;
                final Function3 function10 = function3M111031a;
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.j0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TitleBarKt.m111145e(onBackPressed, modifier9, str3, function10, j5, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 384;
        str2 = str;
        i8 = i4 & 8;
        if (i8 != 0) {
            if ((i3 & 3072) == 0) {
                function3M111031a = function3;
                if (composerMo14944y.mo14911N(function3M111031a)) {
                    i9 = C13781a.f101803n;
                } else {
                    i9 = 1024;
                }
                i5 |= i9;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    j4 = j3;
                    if (composerMo14944y.mo14941v(j4)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i11;
                } else {
                    j4 = j3;
                }
                i11 = Segment.SIZE;
                i5 |= i11;
            } else {
                j4 = j3;
            }
            if ((i5 & 9363) == 9362) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        str2 = null;
                    }
                    if (i8 != 0) {
                        function3M111031a = ComposableSingletons$TitleBarKt.f121257a.m111031a();
                    }
                    if ((i4 & 16) != 0) {
                        actionBar = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getActionBar();
                        function4 = function3M111031a;
                        i10 = i5 & (-57345);
                        str3 = str2;
                    } else {
                        i10 = i5;
                        str3 = str2;
                        function4 = function3M111031a;
                        actionBar = j4;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        str2 = null;
                    }
                    if (i8 != 0) {
                        function3M111031a = ComposableSingletons$TitleBarKt.f121257a.m111031a();
                    }
                    if ((i4 & 16) != 0) {
                        actionBar = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getActionBar();
                        function4 = function3M111031a;
                        i10 = i5 & (-57345);
                        str3 = str2;
                    } else {
                        i10 = i5;
                        str3 = str2;
                        function4 = function3M111031a;
                        actionBar = j4;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1397051569, i10, -1, "com.kursx.smartbook.ui.TitleBar (TitleBar.kt:36)");
                }
                colors = (Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f());
                TopAppBarColors topAppBarColorsM13432o13 = TopAppBarDefaults.f21924a.m13432o(actionBar, 0L, 0L, 0L, 0L, composerMo14944y, ((i10 >> 12) & 14) | (TopAppBarDefaults.f21930g << 15), 30);
                Modifier modifierM5463i13 = SizeKt.m5463i(BackgroundKt.m3852b(modifier3, actionBar, null, 2, null), C1840Dp.m23553h(48));
                composerMo14944y.mo14936q(-2044251827);
                zMo14935p = composerMo14944y.mo14935p(colors);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.i0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TitleBarKt.m111144d(colors, (DrawScope) obj);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.i0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TitleBarKt.m111144d(colors, (DrawScope) obj);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                composerMo14944y.mo14933n();
                AppBarKt.m10791p(ComposableLambdaKt.m16516e(-1995833333, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$2
                    /* JADX INFO: renamed from: b */
                    public final void m111146b(Composer composer2, int i13) {
                        if ((i13 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1995833333, i13, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous> (TitleBar.kt:40)");
                        }
                        if (str3 != null) {
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM5458d = SizeKt.m5458d(companion, 0.0f, 1, null);
                            String str4 = str3;
                            Alignment.Companion companion2 = Alignment.INSTANCE;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5458d);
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
                            long strongGrayTextColor = ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
                            FontWeight fontWeightM22887f = FontWeight.INSTANCE.m22887f();
                            TextKt.m13179c(str4, boxScopeInstance.mo5089a(companion, companion2.m16916h()), strongGrayTextColor, TextUnitKt.m23667f(20), null, fontWeightM22887f, null, 0L, null, null, TextUnitKt.m23667f(24), 0, false, 0, 0, null, null, composer2, 199680, 6, 130000);
                            composer2.mo14926g();
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m111146b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), DrawModifierKt.m17138b(modifierM5463i13, (Function1) objMo14909L), ComposableLambdaKt.m16516e(-1320673207, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$3
                    /* JADX INFO: renamed from: b */
                    public final void m111147b(Composer composer2, int i13) {
                        if ((i13 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1320673207, i13, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous> (TitleBar.kt:56)");
                        }
                        Function0 function0 = onBackPressed;
                        final Colors colors2 = colors;
                        IconButtonKt.m11864e(function0, null, false, null, null, ComposableLambdaKt.m16516e(-802265652, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$3.1
                            /* JADX INFO: renamed from: b */
                            public final void m111148b(Composer composer3, int i14) {
                                if ((i14 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-802265652, i14, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous>.<anonymous> (TitleBar.kt:57)");
                                }
                                IconKt.m11890c(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_back, composer3, 6), composer3, 0), StringResKt.m109986d(StringRes.back, new Object[0], composer3, 6), null, colors2.getMenuButtonColor(), composer3, VectorPainter.f27333n, 4);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m111148b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 196608, 30);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m111147b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), function4, 0.0f, null, topAppBarColorsM13432o13, null, composerMo14944y, (i10 & 7168) | 390, 176);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function3M111031a = function4;
                j5 = actionBar;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        str2 = null;
                    }
                    if (i8 != 0) {
                        function3M111031a = ComposableSingletons$TitleBarKt.f121257a.m111031a();
                    }
                    if ((i4 & 16) != 0) {
                        actionBar = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getActionBar();
                        function4 = function3M111031a;
                        i10 = i5 & (-57345);
                        str3 = str2;
                    } else {
                        i10 = i5;
                        str3 = str2;
                        function4 = function3M111031a;
                        actionBar = j4;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        str2 = null;
                    }
                    if (i8 != 0) {
                        function3M111031a = ComposableSingletons$TitleBarKt.f121257a.m111031a();
                    }
                    if ((i4 & 16) != 0) {
                        actionBar = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getActionBar();
                        function4 = function3M111031a;
                        i10 = i5 & (-57345);
                        str3 = str2;
                    } else {
                        i10 = i5;
                        str3 = str2;
                        function4 = function3M111031a;
                        actionBar = j4;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1397051569, i10, -1, "com.kursx.smartbook.ui.TitleBar (TitleBar.kt:36)");
                }
                colors = (Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f());
                TopAppBarColors topAppBarColorsM13432o14 = TopAppBarDefaults.f21924a.m13432o(actionBar, 0L, 0L, 0L, 0L, composerMo14944y, ((i10 >> 12) & 14) | (TopAppBarDefaults.f21930g << 15), 30);
                Modifier modifierM5463i14 = SizeKt.m5463i(BackgroundKt.m3852b(modifier3, actionBar, null, 2, null), C1840Dp.m23553h(48));
                composerMo14944y.mo14936q(-2044251827);
                zMo14935p = composerMo14944y.mo14935p(colors);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.i0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TitleBarKt.m111144d(colors, (DrawScope) obj);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.i0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TitleBarKt.m111144d(colors, (DrawScope) obj);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                composerMo14944y.mo14933n();
                AppBarKt.m10791p(ComposableLambdaKt.m16516e(-1995833333, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$2
                    /* JADX INFO: renamed from: b */
                    public final void m111146b(Composer composer2, int i13) {
                        if ((i13 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1995833333, i13, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous> (TitleBar.kt:40)");
                        }
                        if (str3 != null) {
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM5458d = SizeKt.m5458d(companion, 0.0f, 1, null);
                            String str4 = str3;
                            Alignment.Companion companion2 = Alignment.INSTANCE;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5458d);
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
                            long strongGrayTextColor = ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
                            FontWeight fontWeightM22887f = FontWeight.INSTANCE.m22887f();
                            TextKt.m13179c(str4, boxScopeInstance.mo5089a(companion, companion2.m16916h()), strongGrayTextColor, TextUnitKt.m23667f(20), null, fontWeightM22887f, null, 0L, null, null, TextUnitKt.m23667f(24), 0, false, 0, 0, null, null, composer2, 199680, 6, 130000);
                            composer2.mo14926g();
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m111146b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), DrawModifierKt.m17138b(modifierM5463i14, (Function1) objMo14909L), ComposableLambdaKt.m16516e(-1320673207, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$3
                    /* JADX INFO: renamed from: b */
                    public final void m111147b(Composer composer2, int i13) {
                        if ((i13 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1320673207, i13, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous> (TitleBar.kt:56)");
                        }
                        Function0 function0 = onBackPressed;
                        final Colors colors2 = colors;
                        IconButtonKt.m11864e(function0, null, false, null, null, ComposableLambdaKt.m16516e(-802265652, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$3.1
                            /* JADX INFO: renamed from: b */
                            public final void m111148b(Composer composer3, int i14) {
                                if ((i14 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-802265652, i14, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous>.<anonymous> (TitleBar.kt:57)");
                                }
                                IconKt.m11890c(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_back, composer3, 6), composer3, 0), StringResKt.m109986d(StringRes.back, new Object[0], composer3, 6), null, colors2.getMenuButtonColor(), composer3, VectorPainter.f27333n, 4);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m111148b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 196608, 30);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m111147b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), function4, 0.0f, null, topAppBarColorsM13432o14, null, composerMo14944y, (i10 & 7168) | 390, 176);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function3M111031a = function4;
                j5 = actionBar;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier10 = modifier3;
                final Function3 function11 = function3M111031a;
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.j0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TitleBarKt.m111145e(onBackPressed, modifier10, str3, function11, j5, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 3072;
        function3M111031a = function3;
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                j4 = j3;
                if (composerMo14944y.mo14941v(j4)) {
                    i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i11;
            } else {
                j4 = j3;
            }
            i11 = Segment.SIZE;
            i5 |= i11;
        } else {
            j4 = j3;
        }
        if ((i5 & 9363) == 9362) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    str2 = null;
                }
                if (i8 != 0) {
                    function3M111031a = ComposableSingletons$TitleBarKt.f121257a.m111031a();
                }
                if ((i4 & 16) != 0) {
                    actionBar = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getActionBar();
                    function4 = function3M111031a;
                    i10 = i5 & (-57345);
                    str3 = str2;
                } else {
                    i10 = i5;
                    str3 = str2;
                    function4 = function3M111031a;
                    actionBar = j4;
                }
            } else {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    str2 = null;
                }
                if (i8 != 0) {
                    function3M111031a = ComposableSingletons$TitleBarKt.f121257a.m111031a();
                }
                if ((i4 & 16) != 0) {
                    actionBar = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getActionBar();
                    function4 = function3M111031a;
                    i10 = i5 & (-57345);
                    str3 = str2;
                } else {
                    i10 = i5;
                    str3 = str2;
                    function4 = function3M111031a;
                    actionBar = j4;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1397051569, i10, -1, "com.kursx.smartbook.ui.TitleBar (TitleBar.kt:36)");
            }
            colors = (Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f());
            TopAppBarColors topAppBarColorsM13432o15 = TopAppBarDefaults.f21924a.m13432o(actionBar, 0L, 0L, 0L, 0L, composerMo14944y, ((i10 >> 12) & 14) | (TopAppBarDefaults.f21930g << 15), 30);
            Modifier modifierM5463i15 = SizeKt.m5463i(BackgroundKt.m3852b(modifier3, actionBar, null, 2, null), C1840Dp.m23553h(48));
            composerMo14944y.mo14936q(-2044251827);
            zMo14935p = composerMo14944y.mo14935p(colors);
            objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.i0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TitleBarKt.m111144d(colors, (DrawScope) obj);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.i0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TitleBarKt.m111144d(colors, (DrawScope) obj);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            composerMo14944y.mo14933n();
            AppBarKt.m10791p(ComposableLambdaKt.m16516e(-1995833333, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$2
                /* JADX INFO: renamed from: b */
                public final void m111146b(Composer composer2, int i13) {
                    if ((i13 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1995833333, i13, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous> (TitleBar.kt:40)");
                    }
                    if (str3 != null) {
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM5458d = SizeKt.m5458d(companion, 0.0f, 1, null);
                        String str4 = str3;
                        Alignment.Companion companion2 = Alignment.INSTANCE;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5458d);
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
                        long strongGrayTextColor = ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
                        FontWeight fontWeightM22887f = FontWeight.INSTANCE.m22887f();
                        TextKt.m13179c(str4, boxScopeInstance.mo5089a(companion, companion2.m16916h()), strongGrayTextColor, TextUnitKt.m23667f(20), null, fontWeightM22887f, null, 0L, null, null, TextUnitKt.m23667f(24), 0, false, 0, 0, null, null, composer2, 199680, 6, 130000);
                        composer2.mo14926g();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m111146b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), DrawModifierKt.m17138b(modifierM5463i15, (Function1) objMo14909L), ComposableLambdaKt.m16516e(-1320673207, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$3
                /* JADX INFO: renamed from: b */
                public final void m111147b(Composer composer2, int i13) {
                    if ((i13 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1320673207, i13, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous> (TitleBar.kt:56)");
                    }
                    Function0 function0 = onBackPressed;
                    final Colors colors2 = colors;
                    IconButtonKt.m11864e(function0, null, false, null, null, ComposableLambdaKt.m16516e(-802265652, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$3.1
                        /* JADX INFO: renamed from: b */
                        public final void m111148b(Composer composer3, int i14) {
                            if ((i14 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-802265652, i14, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous>.<anonymous> (TitleBar.kt:57)");
                            }
                            IconKt.m11890c(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_back, composer3, 6), composer3, 0), StringResKt.m109986d(StringRes.back, new Object[0], composer3, 6), null, colors2.getMenuButtonColor(), composer3, VectorPainter.f27333n, 4);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m111148b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, 196608, 30);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m111147b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), function4, 0.0f, null, topAppBarColorsM13432o15, null, composerMo14944y, (i10 & 7168) | 390, 176);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            function3M111031a = function4;
            j5 = actionBar;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    str2 = null;
                }
                if (i8 != 0) {
                    function3M111031a = ComposableSingletons$TitleBarKt.f121257a.m111031a();
                }
                if ((i4 & 16) != 0) {
                    actionBar = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getActionBar();
                    function4 = function3M111031a;
                    i10 = i5 & (-57345);
                    str3 = str2;
                } else {
                    i10 = i5;
                    str3 = str2;
                    function4 = function3M111031a;
                    actionBar = j4;
                }
            } else {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    str2 = null;
                }
                if (i8 != 0) {
                    function3M111031a = ComposableSingletons$TitleBarKt.f121257a.m111031a();
                }
                if ((i4 & 16) != 0) {
                    actionBar = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getActionBar();
                    function4 = function3M111031a;
                    i10 = i5 & (-57345);
                    str3 = str2;
                } else {
                    i10 = i5;
                    str3 = str2;
                    function4 = function3M111031a;
                    actionBar = j4;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1397051569, i10, -1, "com.kursx.smartbook.ui.TitleBar (TitleBar.kt:36)");
            }
            colors = (Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f());
            TopAppBarColors topAppBarColorsM13432o16 = TopAppBarDefaults.f21924a.m13432o(actionBar, 0L, 0L, 0L, 0L, composerMo14944y, ((i10 >> 12) & 14) | (TopAppBarDefaults.f21930g << 15), 30);
            Modifier modifierM5463i16 = SizeKt.m5463i(BackgroundKt.m3852b(modifier3, actionBar, null, 2, null), C1840Dp.m23553h(48));
            composerMo14944y.mo14936q(-2044251827);
            zMo14935p = composerMo14944y.mo14935p(colors);
            objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.i0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TitleBarKt.m111144d(colors, (DrawScope) obj);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function1() { // from class: com.kursx.smartbook.ui.i0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TitleBarKt.m111144d(colors, (DrawScope) obj);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            composerMo14944y.mo14933n();
            AppBarKt.m10791p(ComposableLambdaKt.m16516e(-1995833333, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$2
                /* JADX INFO: renamed from: b */
                public final void m111146b(Composer composer2, int i13) {
                    if ((i13 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1995833333, i13, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous> (TitleBar.kt:40)");
                    }
                    if (str3 != null) {
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM5458d = SizeKt.m5458d(companion, 0.0f, 1, null);
                        String str4 = str3;
                        Alignment.Companion companion2 = Alignment.INSTANCE;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5458d);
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
                        long strongGrayTextColor = ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
                        FontWeight fontWeightM22887f = FontWeight.INSTANCE.m22887f();
                        TextKt.m13179c(str4, boxScopeInstance.mo5089a(companion, companion2.m16916h()), strongGrayTextColor, TextUnitKt.m23667f(20), null, fontWeightM22887f, null, 0L, null, null, TextUnitKt.m23667f(24), 0, false, 0, 0, null, null, composer2, 199680, 6, 130000);
                        composer2.mo14926g();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m111146b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), DrawModifierKt.m17138b(modifierM5463i16, (Function1) objMo14909L), ComposableLambdaKt.m16516e(-1320673207, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$3
                /* JADX INFO: renamed from: b */
                public final void m111147b(Composer composer2, int i13) {
                    if ((i13 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1320673207, i13, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous> (TitleBar.kt:56)");
                    }
                    Function0 function0 = onBackPressed;
                    final Colors colors2 = colors;
                    IconButtonKt.m11864e(function0, null, false, null, null, ComposableLambdaKt.m16516e(-802265652, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.TitleBarKt$TitleBar$3.1
                        /* JADX INFO: renamed from: b */
                        public final void m111148b(Composer composer3, int i14) {
                            if ((i14 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-802265652, i14, -1, "com.kursx.smartbook.ui.TitleBar.<anonymous>.<anonymous> (TitleBar.kt:57)");
                            }
                            IconKt.m11890c(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_back, composer3, 6), composer3, 0), StringResKt.m109986d(StringRes.back, new Object[0], composer3, 6), null, colors2.getMenuButtonColor(), composer3, VectorPainter.f27333n, 4);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m111148b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, 196608, 30);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m111147b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), function4, 0.0f, null, topAppBarColorsM13432o16, null, composerMo14944y, (i10 & 7168) | 390, 176);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            function3M111031a = function4;
            j5 = actionBar;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier11 = modifier3;
            final Function3 function12 = function3M111031a;
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.j0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TitleBarKt.m111145e(onBackPressed, modifier11, str3, function12, j5, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final Unit m111144d(Colors colors, DrawScope drawBehind) {
        Intrinsics.m151744j(drawBehind, "$this$drawBehind");
        DrawScope.CC.m18468j(drawBehind, colors.getLine(), OffsetKt.m17475a(0.0f, Size.m17535g(drawBehind.mo18415b())), OffsetKt.m17475a(Size.m17537i(drawBehind.mo18415b()), Size.m17535g(drawBehind.mo18415b())), drawBehind.mo4383D1(C1840Dp.m23553h(1)), 0, null, 0.0f, null, 0, 496, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final Unit m111145e(Function0 function0, Modifier modifier, String str, Function3 function3, long j3, int i3, int i4, Composer composer, int i5) {
        m111143c(function0, modifier, str, function3, j3, composer, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
        return Unit.f175455a;
    }
}
