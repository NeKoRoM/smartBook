package com.kursx.smartbook.p225ui;

import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.AbstractC0724e;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.ClipKt;
import androidx.compose.p005ui.graphics.vector.VectorPainter;
import androidx.compose.p005ui.graphics.vector.VectorPainterKt;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.text.font.FontWeight;
import androidx.compose.p005ui.text.style.TextAlign;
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
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.kursx.smartbook.drawables.DrawableRes;
import com.kursx.smartbook.drawables.DrawableResKt;
import com.kursx.smartbook.strings.StringRes;
import com.kursx.smartbook.strings.StringResKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aU\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u001e\b\u0002\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\b¢\u0006\u0002\b\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"", "isPageMode", "Lkotlin/Function1;", "", "onPageModeChanged", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/runtime/Composable;", "title", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "ui_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PageModeKt {
    /* JADX WARN: Code duplicated, block: B:100:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:103:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:104:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:107:0x02db  */
    /* JADX WARN: Code duplicated, block: B:109:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:112:0x031f  */
    /* JADX WARN: Code duplicated, block: B:115:0x032b  */
    /* JADX WARN: Code duplicated, block: B:116:0x032f  */
    /* JADX WARN: Code duplicated, block: B:119:0x034e  */
    /* JADX WARN: Code duplicated, block: B:121:0x035c  */
    /* JADX WARN: Code duplicated, block: B:124:0x047e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0480  */
    /* JADX WARN: Code duplicated, block: B:128:0x0487  */
    /* JADX WARN: Code duplicated, block: B:130:0x048f  */
    /* JADX WARN: Code duplicated, block: B:133:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:134:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:137:0x052d  */
    /* JADX WARN: Code duplicated, block: B:140:0x0539  */
    /* JADX WARN: Code duplicated, block: B:141:0x053d  */
    /* JADX WARN: Code duplicated, block: B:144:0x055c  */
    /* JADX WARN: Code duplicated, block: B:146:0x056a  */
    /* JADX WARN: Code duplicated, block: B:149:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:152:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:153:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:156:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:158:0x05de  */
    /* JADX WARN: Code duplicated, block: B:161:0x069d  */
    /* JADX WARN: Code duplicated, block: B:165:0x06a8  */
    /* JADX WARN: Code duplicated, block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0064  */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x006d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:47:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x0090 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0092  */
    /* JADX WARN: Code duplicated, block: B:53:0x0096  */
    /* JADX WARN: Code duplicated, block: B:55:0x0099  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:69:0x0115  */
    /* JADX WARN: Code duplicated, block: B:71:0x0123  */
    /* JADX WARN: Code duplicated, block: B:74:0x016d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0179  */
    /* JADX WARN: Code duplicated, block: B:78:0x017d  */
    /* JADX WARN: Code duplicated, block: B:81:0x019c  */
    /* JADX WARN: Code duplicated, block: B:83:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:86:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:90:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:92:0x0202  */
    /* JADX WARN: Code duplicated, block: B:95:0x0226  */
    /* JADX WARN: Code duplicated, block: B:97:0x0243  */
    /* JADX INFO: renamed from: d */
    public static final void m111110d(final boolean z2, final Function1 onPageModeChanged, Modifier modifier, Function3 function3, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        Function3 function4;
        int i7;
        Modifier modifier3;
        Function3 function3M111029a;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        int iM14891a2;
        Function0 function0M19969a2;
        Composer composerM15873a2;
        Function2 function2M19970b2;
        int i8;
        boolean z3;
        Object objMo14909L;
        long themeColor;
        int iM14891a3;
        Function0 function0M19969a3;
        Composer composerM15873a3;
        Function2 function2M19970b3;
        int iM14891a4;
        Function0 function0M19969a4;
        Composer composerM15873a4;
        Function2 function2M19970b4;
        Modifier modifier4;
        boolean z4;
        Object objMo14909L2;
        long gray;
        int iM14891a5;
        Function0 function0M19969a5;
        Composer composerM15873a5;
        Function2 function2M19970b5;
        int iM14891a6;
        Function0 function0M19969a6;
        Composer composerM15873a6;
        Function2 function2M19970b6;
        final Function3 function5;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Intrinsics.m151744j(onPageModeChanged, "onPageModeChanged");
        Composer composerMo14944y = composer.mo14944y(216565548);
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
            i5 |= composerMo14944y.mo14911N(onPageModeChanged) ? 32 : 16;
        }
        int i9 = i4 & 4;
        if (i9 == 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 256 : 128;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    function4 = function3;
                    if (composerMo14944y.mo14911N(function4)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                if ((i5 & 1171) == 1170 || !composerMo14944y.mo14921b()) {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        function3M111029a = ComposableSingletons$PageModeKt.f121254a.m111029a();
                    } else {
                        function3M111029a = function4;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(216565548, i5, -1, "com.kursx.smartbook.ui.PageMode (PageMode.kt:33)");
                    }
                    Alignment.Companion companion = Alignment.INSTANCE;
                    Alignment.Horizontal horizontalM16915g = companion.m16915g();
                    Arrangement arrangement = Arrangement.f7231a;
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM5021b = arrangement.m5021b();
                    float f3 = 16;
                    Modifier modifierM5393k = PaddingKt.m5393k(modifier3, C1840Dp.m23553h(f3), 0.0f, 2, null);
                    MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(horizontalOrVerticalM5021b, horizontalM16915g, composerMo14944y, 54);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k);
                    ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion2.m19969a();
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
                    Updater.m15877e(composerM15873a, measurePolicyM5098a, companion2.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                    function2M19970b = companion2.m19970b();
                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                    function3M111029a.invoke(ColumnScopeInstance.f7322a, composerMo14944y, Integer.valueOf(((i5 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyM5432b = RowKt.m5432b(arrangement.m5026g(), companion.m16920l(), composerMo14944y, 0);
                    iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, companion3);
                    function0M19969a2 = companion2.m19969a();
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
                    Updater.m15877e(composerM15873a2, measurePolicyM5432b, companion2.m19971c());
                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion2.m19973e());
                    function2M19970b2 = companion2.m19970b();
                    if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    }
                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion2.m19972d());
                    RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                    Alignment.Horizontal horizontalM16915g2 = companion.m16915g();
                    float f4 = 8;
                    Modifier modifierM17131a = ClipKt.m17131a(AbstractC0724e.m5683a(rowScopeInstance, companion3, 1.0f, false, 2, null), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f4)));
                    composerMo14944y.mo14936q(243045564);
                    i8 = i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                    if (i8 == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z3 || objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = new Function0() { // from class: com.kursx.smartbook.ui.z
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PageModeKt.m111112f(onPageModeChanged);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    composerMo14944y.mo14933n();
                    Modifier modifierM3948d = ClickableKt.m3948d(modifierM17131a, false, null, null, (Function0) objMo14909L, 7, null);
                    float f5 = 1;
                    float fM23553h = C1840Dp.m23553h(f5);
                    if (z2) {
                        composerMo14944y.mo14936q(-1055377646);
                        themeColor = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getGray();
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(-1055292148);
                        themeColor = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
                        composerMo14944y.mo14933n();
                    }
                    Function3 function6 = function3M111029a;
                    Modifier modifier5 = modifier3;
                    float f6 = 32;
                    Modifier modifierM5393k2 = PaddingKt.m5393k(PaddingKt.m5395m(BorderKt.m3908f(modifierM3948d, fM23553h, themeColor, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f4))), 0.0f, C1840Dp.m23553h(f6), 0.0f, 0.0f, 13, null), C1840Dp.m23553h(f3), 0.0f, 2, null);
                    MeasurePolicy measurePolicyM5098a2 = ColumnKt.m5098a(arrangement.m5027h(), horizontalM16915g2, composerMo14944y, 48);
                    iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k2);
                    function0M19969a3 = companion2.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a3);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a3 = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a3, measurePolicyM5098a2, companion2.m19971c());
                    Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion2.m19973e());
                    function2M19970b3 = companion2.m19970b();
                    if (composerM15873a3.getInserting() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                        composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                        composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                    }
                    Updater.m15877e(composerM15873a3, modifierM16934e3, companion2.m19972d());
                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion.m16923o(), false);
                    iM14891a4 = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, companion3);
                    function0M19969a4 = companion2.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a4);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a4 = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a4, measurePolicyM5080h, companion2.m19971c());
                    Updater.m15877e(composerM15873a4, compositionLocalMapMo14923d4, companion2.m19973e());
                    function2M19970b4 = companion2.m19970b();
                    if (composerM15873a4.getInserting() || !Intrinsics.m151739e(composerM15873a4.mo14909L(), Integer.valueOf(iM14891a4))) {
                        composerM15873a4.mo14902E(Integer.valueOf(iM14891a4));
                        composerM15873a4.mo14922c(Integer.valueOf(iM14891a4), function2M19970b4);
                    }
                    Updater.m15877e(composerM15873a4, modifierM16934e4, companion2.m19972d());
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                    DrawableRes drawableRes = DrawableRes.ic_reading_mode;
                    VectorPainter vectorPainterM19039h = VectorPainterKt.m19039h(DrawableResKt.m102594b(drawableRes, composerMo14944y, 6), composerMo14944y, 0);
                    Modifier modifierMo5089a = boxScopeInstance.mo5089a(PaddingKt.m5393k(companion3, C1840Dp.m23553h(f4), 0.0f, 2, null), companion.m16913e());
                    int i10 = VectorPainter.f27333n;
                    modifier4 = modifier5;
                    ImageKt.m4091a(vectorPainterM19039h, null, modifierMo5089a, null, null, 0.0f, null, composerMo14944y, i10 | 48, 120);
                    ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_vertical_scroll, composerMo14944y, 6), composerMo14944y, 0), null, boxScopeInstance.mo5089a(companion3, companion.m16911c()), null, null, 0.0f, null, composerMo14944y, i10 | 48, 120);
                    composerMo14944y.mo14926g();
                    SpacersKt.m111133e(20, composerMo14944y, 6);
                    String strM109986d = StringResKt.m109986d(StringRes.vertical, new Object[0], composerMo14944y, 6);
                    long jM23667f = TextUnitKt.m23667f(16);
                    long strongGrayTextColor = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
                    FontWeight.Companion companion4 = FontWeight.INSTANCE;
                    FontWeight fontWeightM22887f = companion4.m22887f();
                    TextAlign.Companion companion5 = TextAlign.INSTANCE;
                    TextKt.m13179c(strM109986d, null, strongGrayTextColor, jM23667f, null, fontWeightM22887f, null, 0L, null, TextAlign.m23414h(companion5.m23421a()), 0L, 0, false, 0, 2, null, null, composerMo14944y, 199680, 24576, 114130);
                    composerMo14944y.mo14926g();
                    SpacersKt.m111131c(16, composerMo14944y, 6);
                    Alignment.Horizontal horizontalM16915g3 = companion.m16915g();
                    Modifier modifierM17131a2 = ClipKt.m17131a(AbstractC0724e.m5683a(rowScopeInstance, companion3, 1.0f, false, 2, null), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f4)));
                    composerMo14944y.mo14936q(243104635);
                    if (i8 == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z4 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        objMo14909L2 = new Function0() { // from class: com.kursx.smartbook.ui.a0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PageModeKt.m111113g(onPageModeChanged);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    composerMo14944y.mo14933n();
                    Modifier modifierM3948d2 = ClickableKt.m3948d(modifierM17131a2, false, null, null, (Function0) objMo14909L2, 7, null);
                    float fM23553h2 = C1840Dp.m23553h(f5);
                    if (z2) {
                        composerMo14944y.mo14936q(-1053547220);
                        gray = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(-1053456142);
                        gray = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getGray();
                        composerMo14944y.mo14933n();
                    }
                    Modifier modifierM5393k3 = PaddingKt.m5393k(PaddingKt.m5395m(BorderKt.m3908f(modifierM3948d2, fM23553h2, gray, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f4))), 0.0f, C1840Dp.m23553h(f6), 0.0f, 0.0f, 13, null), C1840Dp.m23553h(f3), 0.0f, 2, null);
                    MeasurePolicy measurePolicyM5098a3 = ColumnKt.m5098a(arrangement.m5027h(), horizontalM16915g3, composerMo14944y, 48);
                    iM14891a5 = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d5 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k3);
                    function0M19969a5 = companion2.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a5);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a5 = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a5, measurePolicyM5098a3, companion2.m19971c());
                    Updater.m15877e(composerM15873a5, compositionLocalMapMo14923d5, companion2.m19973e());
                    function2M19970b5 = companion2.m19970b();
                    if (composerM15873a5.getInserting() || !Intrinsics.m151739e(composerM15873a5.mo14909L(), Integer.valueOf(iM14891a5))) {
                        composerM15873a5.mo14902E(Integer.valueOf(iM14891a5));
                        composerM15873a5.mo14922c(Integer.valueOf(iM14891a5), function2M19970b5);
                    }
                    Updater.m15877e(composerM15873a5, modifierM16934e5, companion2.m19972d());
                    MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion.m16923o(), false);
                    iM14891a6 = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d6 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composerMo14944y, companion3);
                    function0M19969a6 = companion2.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a6);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a6 = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a6, measurePolicyM5080h2, companion2.m19971c());
                    Updater.m15877e(composerM15873a6, compositionLocalMapMo14923d6, companion2.m19973e());
                    function2M19970b6 = companion2.m19970b();
                    if (composerM15873a6.getInserting() || !Intrinsics.m151739e(composerM15873a6.mo14909L(), Integer.valueOf(iM14891a6))) {
                        composerM15873a6.mo14902E(Integer.valueOf(iM14891a6));
                        composerM15873a6.mo14922c(Integer.valueOf(iM14891a6), function2M19970b6);
                    }
                    Updater.m15877e(composerM15873a6, modifierM16934e6, companion2.m19972d());
                    ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(drawableRes, composerMo14944y, 6), composerMo14944y, 0), null, boxScopeInstance.mo5089a(PaddingKt.m5393k(companion3, C1840Dp.m23553h(f4), 0.0f, 2, null), companion.m16913e()), null, null, 0.0f, null, composerMo14944y, i10 | 48, 120);
                    ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_horizontal_scroll, composerMo14944y, 6), composerMo14944y, 0), null, boxScopeInstance.mo5089a(companion3, companion.m16911c()), null, null, 0.0f, null, composerMo14944y, i10 | 48, 120);
                    composerMo14944y.mo14926g();
                    SpacersKt.m111133e(20, composerMo14944y, 6);
                    TextKt.m13179c(StringResKt.m109986d(StringRes.page_by_page, new Object[0], composerMo14944y, 6), null, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), TextUnitKt.m23667f(16), null, companion4.m22887f(), null, 0L, null, TextAlign.m23414h(companion5.m23421a()), 0L, 0, false, 0, 2, null, null, composerMo14944y, 199680, 24576, 114130);
                    composerMo14944y.mo14926g();
                    composerMo14944y.mo14926g();
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function5 = function6;
                } else {
                    composerMo14944y.mo14930k();
                    modifier4 = modifier2;
                    function5 = function4;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier6 = modifier4;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.b0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PageModeKt.m111111e(z2, onPageModeChanged, modifier6, function5, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 3072;
            function4 = function3;
            if ((i5 & 1171) == 1170) {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    function3M111029a = ComposableSingletons$PageModeKt.f121254a.m111029a();
                } else {
                    function3M111029a = function4;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(216565548, i5, -1, "com.kursx.smartbook.ui.PageMode (PageMode.kt:33)");
                }
                Alignment.Companion companion6 = Alignment.INSTANCE;
                Alignment.Horizontal horizontalM16915g4 = companion6.m16915g();
                Arrangement arrangement2 = Arrangement.f7231a;
                Arrangement.HorizontalOrVertical horizontalOrVerticalM5021b2 = arrangement2.m5021b();
                float f7 = 16;
                Modifier modifierM5393k4 = PaddingKt.m5393k(modifier3, C1840Dp.m23553h(f7), 0.0f, 2, null);
                MeasurePolicy measurePolicyM5098a4 = ColumnKt.m5098a(horizontalOrVerticalM5021b2, horizontalM16915g4, composerMo14944y, 54);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d7 = composerMo14944y.mo14923d();
                Modifier modifierM16934e7 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k4);
                ComposeUiNode.Companion companion7 = ComposeUiNode.INSTANCE;
                function0M19969a = companion7.m19969a();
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
                Updater.m15877e(composerM15873a, measurePolicyM5098a4, companion7.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d7, companion7.m19973e());
                function2M19970b = companion7.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e7, companion7.m19972d());
                function3M111029a.invoke(ColumnScopeInstance.f7322a, composerMo14944y, Integer.valueOf(((i5 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                Modifier.Companion companion8 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(arrangement2.m5026g(), companion6.m16920l(), composerMo14944y, 0);
                iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d8 = composerMo14944y.mo14923d();
                Modifier modifierM16934e8 = ComposedModifierKt.m16934e(composerMo14944y, companion8);
                function0M19969a2 = companion7.m19969a();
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
                Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion7.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d8, companion7.m19973e());
                function2M19970b2 = companion7.m19970b();
                if (composerM15873a2.getInserting()) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                } else {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e8, companion7.m19972d());
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                Alignment.Horizontal horizontalM16915g5 = companion6.m16915g();
                float f8 = 8;
                Modifier modifierM17131a3 = ClipKt.m17131a(AbstractC0724e.m5683a(rowScopeInstance2, companion8, 1.0f, false, 2, null), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f8)));
                composerMo14944y.mo14936q(243045564);
                i8 = i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                if (i8 == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z3) {
                    objMo14909L = new Function0() { // from class: com.kursx.smartbook.ui.z
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PageModeKt.m111112f(onPageModeChanged);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function0() { // from class: com.kursx.smartbook.ui.z
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PageModeKt.m111112f(onPageModeChanged);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                composerMo14944y.mo14933n();
                Modifier modifierM3948d3 = ClickableKt.m3948d(modifierM17131a3, false, null, null, (Function0) objMo14909L, 7, null);
                float f9 = 1;
                float fM23553h3 = C1840Dp.m23553h(f9);
                if (z2) {
                    composerMo14944y.mo14936q(-1055377646);
                    themeColor = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getGray();
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(-1055292148);
                    themeColor = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
                    composerMo14944y.mo14933n();
                }
                Function3 function7 = function3M111029a;
                Modifier modifier7 = modifier3;
                float f10 = 32;
                Modifier modifierM5393k5 = PaddingKt.m5393k(PaddingKt.m5395m(BorderKt.m3908f(modifierM3948d3, fM23553h3, themeColor, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f8))), 0.0f, C1840Dp.m23553h(f10), 0.0f, 0.0f, 13, null), C1840Dp.m23553h(f7), 0.0f, 2, null);
                MeasurePolicy measurePolicyM5098a5 = ColumnKt.m5098a(arrangement2.m5027h(), horizontalM16915g5, composerMo14944y, 48);
                iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d9 = composerMo14944y.mo14923d();
                Modifier modifierM16934e9 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k5);
                function0M19969a3 = companion7.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a3);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a3 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a3, measurePolicyM5098a5, companion7.m19971c());
                Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d9, companion7.m19973e());
                function2M19970b3 = companion7.m19970b();
                if (composerM15873a3.getInserting()) {
                    composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                    composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                } else {
                    composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                    composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                }
                Updater.m15877e(composerM15873a3, modifierM16934e9, companion7.m19972d());
                MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(companion6.m16923o(), false);
                iM14891a4 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d10 = composerMo14944y.mo14923d();
                Modifier modifierM16934e10 = ComposedModifierKt.m16934e(composerMo14944y, companion8);
                function0M19969a4 = companion7.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a4);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a4 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a4, measurePolicyM5080h3, companion7.m19971c());
                Updater.m15877e(composerM15873a4, compositionLocalMapMo14923d10, companion7.m19973e());
                function2M19970b4 = companion7.m19970b();
                if (composerM15873a4.getInserting()) {
                    composerM15873a4.mo14902E(Integer.valueOf(iM14891a4));
                    composerM15873a4.mo14922c(Integer.valueOf(iM14891a4), function2M19970b4);
                } else {
                    composerM15873a4.mo14902E(Integer.valueOf(iM14891a4));
                    composerM15873a4.mo14922c(Integer.valueOf(iM14891a4), function2M19970b4);
                }
                Updater.m15877e(composerM15873a4, modifierM16934e10, companion7.m19972d());
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
                DrawableRes drawableRes2 = DrawableRes.ic_reading_mode;
                VectorPainter vectorPainterM19039h2 = VectorPainterKt.m19039h(DrawableResKt.m102594b(drawableRes2, composerMo14944y, 6), composerMo14944y, 0);
                Modifier modifierMo5089a2 = boxScopeInstance2.mo5089a(PaddingKt.m5393k(companion8, C1840Dp.m23553h(f8), 0.0f, 2, null), companion6.m16913e());
                int i11 = VectorPainter.f27333n;
                modifier4 = modifier7;
                ImageKt.m4091a(vectorPainterM19039h2, null, modifierMo5089a2, null, null, 0.0f, null, composerMo14944y, i11 | 48, 120);
                ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_vertical_scroll, composerMo14944y, 6), composerMo14944y, 0), null, boxScopeInstance2.mo5089a(companion8, companion6.m16911c()), null, null, 0.0f, null, composerMo14944y, i11 | 48, 120);
                composerMo14944y.mo14926g();
                SpacersKt.m111133e(20, composerMo14944y, 6);
                String strM109986d2 = StringResKt.m109986d(StringRes.vertical, new Object[0], composerMo14944y, 6);
                long jM23667f2 = TextUnitKt.m23667f(16);
                long strongGrayTextColor2 = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
                FontWeight.Companion companion9 = FontWeight.INSTANCE;
                FontWeight fontWeightM22887f2 = companion9.m22887f();
                TextAlign.Companion companion10 = TextAlign.INSTANCE;
                TextKt.m13179c(strM109986d2, null, strongGrayTextColor2, jM23667f2, null, fontWeightM22887f2, null, 0L, null, TextAlign.m23414h(companion10.m23421a()), 0L, 0, false, 0, 2, null, null, composerMo14944y, 199680, 24576, 114130);
                composerMo14944y.mo14926g();
                SpacersKt.m111131c(16, composerMo14944y, 6);
                Alignment.Horizontal horizontalM16915g6 = companion6.m16915g();
                Modifier modifierM17131a4 = ClipKt.m17131a(AbstractC0724e.m5683a(rowScopeInstance2, companion8, 1.0f, false, 2, null), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f8)));
                composerMo14944y.mo14936q(243104635);
                if (i8 == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z4) {
                    objMo14909L2 = new Function0() { // from class: com.kursx.smartbook.ui.a0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PageModeKt.m111113g(onPageModeChanged);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function0() { // from class: com.kursx.smartbook.ui.a0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PageModeKt.m111113g(onPageModeChanged);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                composerMo14944y.mo14933n();
                Modifier modifierM3948d4 = ClickableKt.m3948d(modifierM17131a4, false, null, null, (Function0) objMo14909L2, 7, null);
                float fM23553h4 = C1840Dp.m23553h(f9);
                if (z2) {
                    composerMo14944y.mo14936q(-1053547220);
                    gray = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(-1053456142);
                    gray = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getGray();
                    composerMo14944y.mo14933n();
                }
                Modifier modifierM5393k6 = PaddingKt.m5393k(PaddingKt.m5395m(BorderKt.m3908f(modifierM3948d4, fM23553h4, gray, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f8))), 0.0f, C1840Dp.m23553h(f10), 0.0f, 0.0f, 13, null), C1840Dp.m23553h(f7), 0.0f, 2, null);
                MeasurePolicy measurePolicyM5098a6 = ColumnKt.m5098a(arrangement2.m5027h(), horizontalM16915g6, composerMo14944y, 48);
                iM14891a5 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d11 = composerMo14944y.mo14923d();
                Modifier modifierM16934e11 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k6);
                function0M19969a5 = companion7.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a5);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a5 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a5, measurePolicyM5098a6, companion7.m19971c());
                Updater.m15877e(composerM15873a5, compositionLocalMapMo14923d11, companion7.m19973e());
                function2M19970b5 = companion7.m19970b();
                if (composerM15873a5.getInserting()) {
                    composerM15873a5.mo14902E(Integer.valueOf(iM14891a5));
                    composerM15873a5.mo14922c(Integer.valueOf(iM14891a5), function2M19970b5);
                } else {
                    composerM15873a5.mo14902E(Integer.valueOf(iM14891a5));
                    composerM15873a5.mo14922c(Integer.valueOf(iM14891a5), function2M19970b5);
                }
                Updater.m15877e(composerM15873a5, modifierM16934e11, companion7.m19972d());
                MeasurePolicy measurePolicyM5080h4 = BoxKt.m5080h(companion6.m16923o(), false);
                iM14891a6 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d12 = composerMo14944y.mo14923d();
                Modifier modifierM16934e12 = ComposedModifierKt.m16934e(composerMo14944y, companion8);
                function0M19969a6 = companion7.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a6);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a6 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a6, measurePolicyM5080h4, companion7.m19971c());
                Updater.m15877e(composerM15873a6, compositionLocalMapMo14923d12, companion7.m19973e());
                function2M19970b6 = companion7.m19970b();
                if (composerM15873a6.getInserting()) {
                    composerM15873a6.mo14902E(Integer.valueOf(iM14891a6));
                    composerM15873a6.mo14922c(Integer.valueOf(iM14891a6), function2M19970b6);
                } else {
                    composerM15873a6.mo14902E(Integer.valueOf(iM14891a6));
                    composerM15873a6.mo14922c(Integer.valueOf(iM14891a6), function2M19970b6);
                }
                Updater.m15877e(composerM15873a6, modifierM16934e12, companion7.m19972d());
                ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(drawableRes2, composerMo14944y, 6), composerMo14944y, 0), null, boxScopeInstance2.mo5089a(PaddingKt.m5393k(companion8, C1840Dp.m23553h(f8), 0.0f, 2, null), companion6.m16913e()), null, null, 0.0f, null, composerMo14944y, i11 | 48, 120);
                ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_horizontal_scroll, composerMo14944y, 6), composerMo14944y, 0), null, boxScopeInstance2.mo5089a(companion8, companion6.m16911c()), null, null, 0.0f, null, composerMo14944y, i11 | 48, 120);
                composerMo14944y.mo14926g();
                SpacersKt.m111133e(20, composerMo14944y, 6);
                TextKt.m13179c(StringResKt.m109986d(StringRes.page_by_page, new Object[0], composerMo14944y, 6), null, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), TextUnitKt.m23667f(16), null, companion9.m22887f(), null, 0L, null, TextAlign.m23414h(companion10.m23421a()), 0L, 0, false, 0, 2, null, null, composerMo14944y, 199680, 24576, 114130);
                composerMo14944y.mo14926g();
                composerMo14944y.mo14926g();
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function5 = function7;
            } else {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    function3M111029a = ComposableSingletons$PageModeKt.f121254a.m111029a();
                } else {
                    function3M111029a = function4;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(216565548, i5, -1, "com.kursx.smartbook.ui.PageMode (PageMode.kt:33)");
                }
                Alignment.Companion companion11 = Alignment.INSTANCE;
                Alignment.Horizontal horizontalM16915g7 = companion11.m16915g();
                Arrangement arrangement3 = Arrangement.f7231a;
                Arrangement.HorizontalOrVertical horizontalOrVerticalM5021b3 = arrangement3.m5021b();
                float f11 = 16;
                Modifier modifierM5393k7 = PaddingKt.m5393k(modifier3, C1840Dp.m23553h(f11), 0.0f, 2, null);
                MeasurePolicy measurePolicyM5098a7 = ColumnKt.m5098a(horizontalOrVerticalM5021b3, horizontalM16915g7, composerMo14944y, 54);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d13 = composerMo14944y.mo14923d();
                Modifier modifierM16934e13 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k7);
                ComposeUiNode.Companion companion12 = ComposeUiNode.INSTANCE;
                function0M19969a = companion12.m19969a();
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
                Updater.m15877e(composerM15873a, measurePolicyM5098a7, companion12.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d13, companion12.m19973e());
                function2M19970b = companion12.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e13, companion12.m19972d());
                function3M111029a.invoke(ColumnScopeInstance.f7322a, composerMo14944y, Integer.valueOf(((i5 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                Modifier.Companion companion13 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyM5432b3 = RowKt.m5432b(arrangement3.m5026g(), companion11.m16920l(), composerMo14944y, 0);
                iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d14 = composerMo14944y.mo14923d();
                Modifier modifierM16934e14 = ComposedModifierKt.m16934e(composerMo14944y, companion13);
                function0M19969a2 = companion12.m19969a();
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
                Updater.m15877e(composerM15873a2, measurePolicyM5432b3, companion12.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d14, companion12.m19973e());
                function2M19970b2 = companion12.m19970b();
                if (composerM15873a2.getInserting()) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                } else {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e14, companion12.m19972d());
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.f7721a;
                Alignment.Horizontal horizontalM16915g8 = companion11.m16915g();
                float f12 = 8;
                Modifier modifierM17131a5 = ClipKt.m17131a(AbstractC0724e.m5683a(rowScopeInstance3, companion13, 1.0f, false, 2, null), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f12)));
                composerMo14944y.mo14936q(243045564);
                i8 = i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                if (i8 == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z3) {
                    objMo14909L = new Function0() { // from class: com.kursx.smartbook.ui.z
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PageModeKt.m111112f(onPageModeChanged);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function0() { // from class: com.kursx.smartbook.ui.z
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PageModeKt.m111112f(onPageModeChanged);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                composerMo14944y.mo14933n();
                Modifier modifierM3948d5 = ClickableKt.m3948d(modifierM17131a5, false, null, null, (Function0) objMo14909L, 7, null);
                float f13 = 1;
                float fM23553h5 = C1840Dp.m23553h(f13);
                if (z2) {
                    composerMo14944y.mo14936q(-1055377646);
                    themeColor = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getGray();
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(-1055292148);
                    themeColor = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
                    composerMo14944y.mo14933n();
                }
                Function3 function8 = function3M111029a;
                Modifier modifier8 = modifier3;
                float f14 = 32;
                Modifier modifierM5393k8 = PaddingKt.m5393k(PaddingKt.m5395m(BorderKt.m3908f(modifierM3948d5, fM23553h5, themeColor, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f12))), 0.0f, C1840Dp.m23553h(f14), 0.0f, 0.0f, 13, null), C1840Dp.m23553h(f11), 0.0f, 2, null);
                MeasurePolicy measurePolicyM5098a8 = ColumnKt.m5098a(arrangement3.m5027h(), horizontalM16915g8, composerMo14944y, 48);
                iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d15 = composerMo14944y.mo14923d();
                Modifier modifierM16934e15 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k8);
                function0M19969a3 = companion12.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a3);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a3 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a3, measurePolicyM5098a8, companion12.m19971c());
                Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d15, companion12.m19973e());
                function2M19970b3 = companion12.m19970b();
                if (composerM15873a3.getInserting()) {
                    composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                    composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                } else {
                    composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                    composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                }
                Updater.m15877e(composerM15873a3, modifierM16934e15, companion12.m19972d());
                MeasurePolicy measurePolicyM5080h5 = BoxKt.m5080h(companion11.m16923o(), false);
                iM14891a4 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d16 = composerMo14944y.mo14923d();
                Modifier modifierM16934e16 = ComposedModifierKt.m16934e(composerMo14944y, companion13);
                function0M19969a4 = companion12.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a4);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a4 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a4, measurePolicyM5080h5, companion12.m19971c());
                Updater.m15877e(composerM15873a4, compositionLocalMapMo14923d16, companion12.m19973e());
                function2M19970b4 = companion12.m19970b();
                if (composerM15873a4.getInserting()) {
                    composerM15873a4.mo14902E(Integer.valueOf(iM14891a4));
                    composerM15873a4.mo14922c(Integer.valueOf(iM14891a4), function2M19970b4);
                } else {
                    composerM15873a4.mo14902E(Integer.valueOf(iM14891a4));
                    composerM15873a4.mo14922c(Integer.valueOf(iM14891a4), function2M19970b4);
                }
                Updater.m15877e(composerM15873a4, modifierM16934e16, companion12.m19972d());
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.f7298a;
                DrawableRes drawableRes3 = DrawableRes.ic_reading_mode;
                VectorPainter vectorPainterM19039h3 = VectorPainterKt.m19039h(DrawableResKt.m102594b(drawableRes3, composerMo14944y, 6), composerMo14944y, 0);
                Modifier modifierMo5089a3 = boxScopeInstance3.mo5089a(PaddingKt.m5393k(companion13, C1840Dp.m23553h(f12), 0.0f, 2, null), companion11.m16913e());
                int i12 = VectorPainter.f27333n;
                modifier4 = modifier8;
                ImageKt.m4091a(vectorPainterM19039h3, null, modifierMo5089a3, null, null, 0.0f, null, composerMo14944y, i12 | 48, 120);
                ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_vertical_scroll, composerMo14944y, 6), composerMo14944y, 0), null, boxScopeInstance3.mo5089a(companion13, companion11.m16911c()), null, null, 0.0f, null, composerMo14944y, i12 | 48, 120);
                composerMo14944y.mo14926g();
                SpacersKt.m111133e(20, composerMo14944y, 6);
                String strM109986d3 = StringResKt.m109986d(StringRes.vertical, new Object[0], composerMo14944y, 6);
                long jM23667f3 = TextUnitKt.m23667f(16);
                long strongGrayTextColor3 = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
                FontWeight.Companion companion14 = FontWeight.INSTANCE;
                FontWeight fontWeightM22887f3 = companion14.m22887f();
                TextAlign.Companion companion15 = TextAlign.INSTANCE;
                TextKt.m13179c(strM109986d3, null, strongGrayTextColor3, jM23667f3, null, fontWeightM22887f3, null, 0L, null, TextAlign.m23414h(companion15.m23421a()), 0L, 0, false, 0, 2, null, null, composerMo14944y, 199680, 24576, 114130);
                composerMo14944y.mo14926g();
                SpacersKt.m111131c(16, composerMo14944y, 6);
                Alignment.Horizontal horizontalM16915g9 = companion11.m16915g();
                Modifier modifierM17131a6 = ClipKt.m17131a(AbstractC0724e.m5683a(rowScopeInstance3, companion13, 1.0f, false, 2, null), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f12)));
                composerMo14944y.mo14936q(243104635);
                if (i8 == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z4) {
                    objMo14909L2 = new Function0() { // from class: com.kursx.smartbook.ui.a0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PageModeKt.m111113g(onPageModeChanged);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function0() { // from class: com.kursx.smartbook.ui.a0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PageModeKt.m111113g(onPageModeChanged);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                composerMo14944y.mo14933n();
                Modifier modifierM3948d6 = ClickableKt.m3948d(modifierM17131a6, false, null, null, (Function0) objMo14909L2, 7, null);
                float fM23553h6 = C1840Dp.m23553h(f13);
                if (z2) {
                    composerMo14944y.mo14936q(-1053547220);
                    gray = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(-1053456142);
                    gray = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getGray();
                    composerMo14944y.mo14933n();
                }
                Modifier modifierM5393k9 = PaddingKt.m5393k(PaddingKt.m5395m(BorderKt.m3908f(modifierM3948d6, fM23553h6, gray, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f12))), 0.0f, C1840Dp.m23553h(f14), 0.0f, 0.0f, 13, null), C1840Dp.m23553h(f11), 0.0f, 2, null);
                MeasurePolicy measurePolicyM5098a9 = ColumnKt.m5098a(arrangement3.m5027h(), horizontalM16915g9, composerMo14944y, 48);
                iM14891a5 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d17 = composerMo14944y.mo14923d();
                Modifier modifierM16934e17 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k9);
                function0M19969a5 = companion12.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a5);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a5 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a5, measurePolicyM5098a9, companion12.m19971c());
                Updater.m15877e(composerM15873a5, compositionLocalMapMo14923d17, companion12.m19973e());
                function2M19970b5 = companion12.m19970b();
                if (composerM15873a5.getInserting()) {
                    composerM15873a5.mo14902E(Integer.valueOf(iM14891a5));
                    composerM15873a5.mo14922c(Integer.valueOf(iM14891a5), function2M19970b5);
                } else {
                    composerM15873a5.mo14902E(Integer.valueOf(iM14891a5));
                    composerM15873a5.mo14922c(Integer.valueOf(iM14891a5), function2M19970b5);
                }
                Updater.m15877e(composerM15873a5, modifierM16934e17, companion12.m19972d());
                MeasurePolicy measurePolicyM5080h6 = BoxKt.m5080h(companion11.m16923o(), false);
                iM14891a6 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d18 = composerMo14944y.mo14923d();
                Modifier modifierM16934e18 = ComposedModifierKt.m16934e(composerMo14944y, companion13);
                function0M19969a6 = companion12.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a6);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a6 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a6, measurePolicyM5080h6, companion12.m19971c());
                Updater.m15877e(composerM15873a6, compositionLocalMapMo14923d18, companion12.m19973e());
                function2M19970b6 = companion12.m19970b();
                if (composerM15873a6.getInserting()) {
                    composerM15873a6.mo14902E(Integer.valueOf(iM14891a6));
                    composerM15873a6.mo14922c(Integer.valueOf(iM14891a6), function2M19970b6);
                } else {
                    composerM15873a6.mo14902E(Integer.valueOf(iM14891a6));
                    composerM15873a6.mo14922c(Integer.valueOf(iM14891a6), function2M19970b6);
                }
                Updater.m15877e(composerM15873a6, modifierM16934e18, companion12.m19972d());
                ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(drawableRes3, composerMo14944y, 6), composerMo14944y, 0), null, boxScopeInstance3.mo5089a(PaddingKt.m5393k(companion13, C1840Dp.m23553h(f12), 0.0f, 2, null), companion11.m16913e()), null, null, 0.0f, null, composerMo14944y, i12 | 48, 120);
                ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_horizontal_scroll, composerMo14944y, 6), composerMo14944y, 0), null, boxScopeInstance3.mo5089a(companion13, companion11.m16911c()), null, null, 0.0f, null, composerMo14944y, i12 | 48, 120);
                composerMo14944y.mo14926g();
                SpacersKt.m111133e(20, composerMo14944y, 6);
                TextKt.m13179c(StringResKt.m109986d(StringRes.page_by_page, new Object[0], composerMo14944y, 6), null, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), TextUnitKt.m23667f(16), null, companion14.m22887f(), null, 0L, null, TextAlign.m23414h(companion15.m23421a()), 0L, 0, false, 0, 2, null, null, composerMo14944y, 199680, 24576, 114130);
                composerMo14944y.mo14926g();
                composerMo14944y.mo14926g();
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function5 = function8;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier9 = modifier4;
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.b0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PageModeKt.m111111e(z2, onPageModeChanged, modifier9, function5, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 384;
        modifier2 = modifier;
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                function4 = function3;
                if (composerMo14944y.mo14911N(function4)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            if ((i5 & 1171) == 1170) {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    function3M111029a = ComposableSingletons$PageModeKt.f121254a.m111029a();
                } else {
                    function3M111029a = function4;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(216565548, i5, -1, "com.kursx.smartbook.ui.PageMode (PageMode.kt:33)");
                }
                Alignment.Companion companion16 = Alignment.INSTANCE;
                Alignment.Horizontal horizontalM16915g10 = companion16.m16915g();
                Arrangement arrangement4 = Arrangement.f7231a;
                Arrangement.HorizontalOrVertical horizontalOrVerticalM5021b4 = arrangement4.m5021b();
                float f15 = 16;
                Modifier modifierM5393k10 = PaddingKt.m5393k(modifier3, C1840Dp.m23553h(f15), 0.0f, 2, null);
                MeasurePolicy measurePolicyM5098a10 = ColumnKt.m5098a(horizontalOrVerticalM5021b4, horizontalM16915g10, composerMo14944y, 54);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d19 = composerMo14944y.mo14923d();
                Modifier modifierM16934e19 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k10);
                ComposeUiNode.Companion companion17 = ComposeUiNode.INSTANCE;
                function0M19969a = companion17.m19969a();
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
                Updater.m15877e(composerM15873a, measurePolicyM5098a10, companion17.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d19, companion17.m19973e());
                function2M19970b = companion17.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e19, companion17.m19972d());
                function3M111029a.invoke(ColumnScopeInstance.f7322a, composerMo14944y, Integer.valueOf(((i5 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                Modifier.Companion companion18 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyM5432b4 = RowKt.m5432b(arrangement4.m5026g(), companion16.m16920l(), composerMo14944y, 0);
                iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d110 = composerMo14944y.mo14923d();
                Modifier modifierM16934e110 = ComposedModifierKt.m16934e(composerMo14944y, companion18);
                function0M19969a2 = companion17.m19969a();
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
                Updater.m15877e(composerM15873a2, measurePolicyM5432b4, companion17.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d110, companion17.m19973e());
                function2M19970b2 = companion17.m19970b();
                if (composerM15873a2.getInserting()) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                } else {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e110, companion17.m19972d());
                RowScopeInstance rowScopeInstance4 = RowScopeInstance.f7721a;
                Alignment.Horizontal horizontalM16915g11 = companion16.m16915g();
                float f16 = 8;
                Modifier modifierM17131a7 = ClipKt.m17131a(AbstractC0724e.m5683a(rowScopeInstance4, companion18, 1.0f, false, 2, null), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f16)));
                composerMo14944y.mo14936q(243045564);
                i8 = i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                if (i8 == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z3) {
                    objMo14909L = new Function0() { // from class: com.kursx.smartbook.ui.z
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PageModeKt.m111112f(onPageModeChanged);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function0() { // from class: com.kursx.smartbook.ui.z
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PageModeKt.m111112f(onPageModeChanged);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                composerMo14944y.mo14933n();
                Modifier modifierM3948d7 = ClickableKt.m3948d(modifierM17131a7, false, null, null, (Function0) objMo14909L, 7, null);
                float f17 = 1;
                float fM23553h7 = C1840Dp.m23553h(f17);
                if (z2) {
                    composerMo14944y.mo14936q(-1055377646);
                    themeColor = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getGray();
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(-1055292148);
                    themeColor = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
                    composerMo14944y.mo14933n();
                }
                Function3 function9 = function3M111029a;
                Modifier modifier10 = modifier3;
                float f18 = 32;
                Modifier modifierM5393k11 = PaddingKt.m5393k(PaddingKt.m5395m(BorderKt.m3908f(modifierM3948d7, fM23553h7, themeColor, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f16))), 0.0f, C1840Dp.m23553h(f18), 0.0f, 0.0f, 13, null), C1840Dp.m23553h(f15), 0.0f, 2, null);
                MeasurePolicy measurePolicyM5098a11 = ColumnKt.m5098a(arrangement4.m5027h(), horizontalM16915g11, composerMo14944y, 48);
                iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d111 = composerMo14944y.mo14923d();
                Modifier modifierM16934e111 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k11);
                function0M19969a3 = companion17.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a3);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a3 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a3, measurePolicyM5098a11, companion17.m19971c());
                Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d111, companion17.m19973e());
                function2M19970b3 = companion17.m19970b();
                if (composerM15873a3.getInserting()) {
                    composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                    composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                } else {
                    composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                    composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                }
                Updater.m15877e(composerM15873a3, modifierM16934e111, companion17.m19972d());
                MeasurePolicy measurePolicyM5080h7 = BoxKt.m5080h(companion16.m16923o(), false);
                iM14891a4 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d112 = composerMo14944y.mo14923d();
                Modifier modifierM16934e112 = ComposedModifierKt.m16934e(composerMo14944y, companion18);
                function0M19969a4 = companion17.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a4);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a4 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a4, measurePolicyM5080h7, companion17.m19971c());
                Updater.m15877e(composerM15873a4, compositionLocalMapMo14923d112, companion17.m19973e());
                function2M19970b4 = companion17.m19970b();
                if (composerM15873a4.getInserting()) {
                    composerM15873a4.mo14902E(Integer.valueOf(iM14891a4));
                    composerM15873a4.mo14922c(Integer.valueOf(iM14891a4), function2M19970b4);
                } else {
                    composerM15873a4.mo14902E(Integer.valueOf(iM14891a4));
                    composerM15873a4.mo14922c(Integer.valueOf(iM14891a4), function2M19970b4);
                }
                Updater.m15877e(composerM15873a4, modifierM16934e112, companion17.m19972d());
                BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.f7298a;
                DrawableRes drawableRes4 = DrawableRes.ic_reading_mode;
                VectorPainter vectorPainterM19039h4 = VectorPainterKt.m19039h(DrawableResKt.m102594b(drawableRes4, composerMo14944y, 6), composerMo14944y, 0);
                Modifier modifierMo5089a4 = boxScopeInstance4.mo5089a(PaddingKt.m5393k(companion18, C1840Dp.m23553h(f16), 0.0f, 2, null), companion16.m16913e());
                int i13 = VectorPainter.f27333n;
                modifier4 = modifier10;
                ImageKt.m4091a(vectorPainterM19039h4, null, modifierMo5089a4, null, null, 0.0f, null, composerMo14944y, i13 | 48, 120);
                ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_vertical_scroll, composerMo14944y, 6), composerMo14944y, 0), null, boxScopeInstance4.mo5089a(companion18, companion16.m16911c()), null, null, 0.0f, null, composerMo14944y, i13 | 48, 120);
                composerMo14944y.mo14926g();
                SpacersKt.m111133e(20, composerMo14944y, 6);
                String strM109986d4 = StringResKt.m109986d(StringRes.vertical, new Object[0], composerMo14944y, 6);
                long jM23667f4 = TextUnitKt.m23667f(16);
                long strongGrayTextColor4 = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
                FontWeight.Companion companion19 = FontWeight.INSTANCE;
                FontWeight fontWeightM22887f4 = companion19.m22887f();
                TextAlign.Companion companion110 = TextAlign.INSTANCE;
                TextKt.m13179c(strM109986d4, null, strongGrayTextColor4, jM23667f4, null, fontWeightM22887f4, null, 0L, null, TextAlign.m23414h(companion110.m23421a()), 0L, 0, false, 0, 2, null, null, composerMo14944y, 199680, 24576, 114130);
                composerMo14944y.mo14926g();
                SpacersKt.m111131c(16, composerMo14944y, 6);
                Alignment.Horizontal horizontalM16915g12 = companion16.m16915g();
                Modifier modifierM17131a8 = ClipKt.m17131a(AbstractC0724e.m5683a(rowScopeInstance4, companion18, 1.0f, false, 2, null), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f16)));
                composerMo14944y.mo14936q(243104635);
                if (i8 == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z4) {
                    objMo14909L2 = new Function0() { // from class: com.kursx.smartbook.ui.a0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PageModeKt.m111113g(onPageModeChanged);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function0() { // from class: com.kursx.smartbook.ui.a0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PageModeKt.m111113g(onPageModeChanged);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                composerMo14944y.mo14933n();
                Modifier modifierM3948d8 = ClickableKt.m3948d(modifierM17131a8, false, null, null, (Function0) objMo14909L2, 7, null);
                float fM23553h8 = C1840Dp.m23553h(f17);
                if (z2) {
                    composerMo14944y.mo14936q(-1053547220);
                    gray = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(-1053456142);
                    gray = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getGray();
                    composerMo14944y.mo14933n();
                }
                Modifier modifierM5393k12 = PaddingKt.m5393k(PaddingKt.m5395m(BorderKt.m3908f(modifierM3948d8, fM23553h8, gray, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f16))), 0.0f, C1840Dp.m23553h(f18), 0.0f, 0.0f, 13, null), C1840Dp.m23553h(f15), 0.0f, 2, null);
                MeasurePolicy measurePolicyM5098a12 = ColumnKt.m5098a(arrangement4.m5027h(), horizontalM16915g12, composerMo14944y, 48);
                iM14891a5 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d113 = composerMo14944y.mo14923d();
                Modifier modifierM16934e113 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k12);
                function0M19969a5 = companion17.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a5);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a5 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a5, measurePolicyM5098a12, companion17.m19971c());
                Updater.m15877e(composerM15873a5, compositionLocalMapMo14923d113, companion17.m19973e());
                function2M19970b5 = companion17.m19970b();
                if (composerM15873a5.getInserting()) {
                    composerM15873a5.mo14902E(Integer.valueOf(iM14891a5));
                    composerM15873a5.mo14922c(Integer.valueOf(iM14891a5), function2M19970b5);
                } else {
                    composerM15873a5.mo14902E(Integer.valueOf(iM14891a5));
                    composerM15873a5.mo14922c(Integer.valueOf(iM14891a5), function2M19970b5);
                }
                Updater.m15877e(composerM15873a5, modifierM16934e113, companion17.m19972d());
                MeasurePolicy measurePolicyM5080h8 = BoxKt.m5080h(companion16.m16923o(), false);
                iM14891a6 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d114 = composerMo14944y.mo14923d();
                Modifier modifierM16934e114 = ComposedModifierKt.m16934e(composerMo14944y, companion18);
                function0M19969a6 = companion17.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a6);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a6 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a6, measurePolicyM5080h8, companion17.m19971c());
                Updater.m15877e(composerM15873a6, compositionLocalMapMo14923d114, companion17.m19973e());
                function2M19970b6 = companion17.m19970b();
                if (composerM15873a6.getInserting()) {
                    composerM15873a6.mo14902E(Integer.valueOf(iM14891a6));
                    composerM15873a6.mo14922c(Integer.valueOf(iM14891a6), function2M19970b6);
                } else {
                    composerM15873a6.mo14902E(Integer.valueOf(iM14891a6));
                    composerM15873a6.mo14922c(Integer.valueOf(iM14891a6), function2M19970b6);
                }
                Updater.m15877e(composerM15873a6, modifierM16934e114, companion17.m19972d());
                ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(drawableRes4, composerMo14944y, 6), composerMo14944y, 0), null, boxScopeInstance4.mo5089a(PaddingKt.m5393k(companion18, C1840Dp.m23553h(f16), 0.0f, 2, null), companion16.m16913e()), null, null, 0.0f, null, composerMo14944y, i13 | 48, 120);
                ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_horizontal_scroll, composerMo14944y, 6), composerMo14944y, 0), null, boxScopeInstance4.mo5089a(companion18, companion16.m16911c()), null, null, 0.0f, null, composerMo14944y, i13 | 48, 120);
                composerMo14944y.mo14926g();
                SpacersKt.m111133e(20, composerMo14944y, 6);
                TextKt.m13179c(StringResKt.m109986d(StringRes.page_by_page, new Object[0], composerMo14944y, 6), null, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), TextUnitKt.m23667f(16), null, companion19.m22887f(), null, 0L, null, TextAlign.m23414h(companion110.m23421a()), 0L, 0, false, 0, 2, null, null, composerMo14944y, 199680, 24576, 114130);
                composerMo14944y.mo14926g();
                composerMo14944y.mo14926g();
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function5 = function9;
            } else {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    function3M111029a = ComposableSingletons$PageModeKt.f121254a.m111029a();
                } else {
                    function3M111029a = function4;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(216565548, i5, -1, "com.kursx.smartbook.ui.PageMode (PageMode.kt:33)");
                }
                Alignment.Companion companion111 = Alignment.INSTANCE;
                Alignment.Horizontal horizontalM16915g13 = companion111.m16915g();
                Arrangement arrangement5 = Arrangement.f7231a;
                Arrangement.HorizontalOrVertical horizontalOrVerticalM5021b5 = arrangement5.m5021b();
                float f19 = 16;
                Modifier modifierM5393k13 = PaddingKt.m5393k(modifier3, C1840Dp.m23553h(f19), 0.0f, 2, null);
                MeasurePolicy measurePolicyM5098a13 = ColumnKt.m5098a(horizontalOrVerticalM5021b5, horizontalM16915g13, composerMo14944y, 54);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d115 = composerMo14944y.mo14923d();
                Modifier modifierM16934e115 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k13);
                ComposeUiNode.Companion companion112 = ComposeUiNode.INSTANCE;
                function0M19969a = companion112.m19969a();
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
                Updater.m15877e(composerM15873a, measurePolicyM5098a13, companion112.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d115, companion112.m19973e());
                function2M19970b = companion112.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e115, companion112.m19972d());
                function3M111029a.invoke(ColumnScopeInstance.f7322a, composerMo14944y, Integer.valueOf(((i5 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                Modifier.Companion companion113 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyM5432b5 = RowKt.m5432b(arrangement5.m5026g(), companion111.m16920l(), composerMo14944y, 0);
                iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d116 = composerMo14944y.mo14923d();
                Modifier modifierM16934e116 = ComposedModifierKt.m16934e(composerMo14944y, companion113);
                function0M19969a2 = companion112.m19969a();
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
                Updater.m15877e(composerM15873a2, measurePolicyM5432b5, companion112.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d116, companion112.m19973e());
                function2M19970b2 = companion112.m19970b();
                if (composerM15873a2.getInserting()) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                } else {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e116, companion112.m19972d());
                RowScopeInstance rowScopeInstance5 = RowScopeInstance.f7721a;
                Alignment.Horizontal horizontalM16915g14 = companion111.m16915g();
                float f110 = 8;
                Modifier modifierM17131a9 = ClipKt.m17131a(AbstractC0724e.m5683a(rowScopeInstance5, companion113, 1.0f, false, 2, null), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f110)));
                composerMo14944y.mo14936q(243045564);
                i8 = i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                if (i8 == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (z3) {
                    objMo14909L = new Function0() { // from class: com.kursx.smartbook.ui.z
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PageModeKt.m111112f(onPageModeChanged);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function0() { // from class: com.kursx.smartbook.ui.z
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PageModeKt.m111112f(onPageModeChanged);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                composerMo14944y.mo14933n();
                Modifier modifierM3948d9 = ClickableKt.m3948d(modifierM17131a9, false, null, null, (Function0) objMo14909L, 7, null);
                float f111 = 1;
                float fM23553h9 = C1840Dp.m23553h(f111);
                if (z2) {
                    composerMo14944y.mo14936q(-1055377646);
                    themeColor = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getGray();
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(-1055292148);
                    themeColor = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
                    composerMo14944y.mo14933n();
                }
                Function3 function10 = function3M111029a;
                Modifier modifier11 = modifier3;
                float f112 = 32;
                Modifier modifierM5393k14 = PaddingKt.m5393k(PaddingKt.m5395m(BorderKt.m3908f(modifierM3948d9, fM23553h9, themeColor, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f110))), 0.0f, C1840Dp.m23553h(f112), 0.0f, 0.0f, 13, null), C1840Dp.m23553h(f19), 0.0f, 2, null);
                MeasurePolicy measurePolicyM5098a14 = ColumnKt.m5098a(arrangement5.m5027h(), horizontalM16915g14, composerMo14944y, 48);
                iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d117 = composerMo14944y.mo14923d();
                Modifier modifierM16934e117 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k14);
                function0M19969a3 = companion112.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a3);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a3 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a3, measurePolicyM5098a14, companion112.m19971c());
                Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d117, companion112.m19973e());
                function2M19970b3 = companion112.m19970b();
                if (composerM15873a3.getInserting()) {
                    composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                    composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                } else {
                    composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                    composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                }
                Updater.m15877e(composerM15873a3, modifierM16934e117, companion112.m19972d());
                MeasurePolicy measurePolicyM5080h9 = BoxKt.m5080h(companion111.m16923o(), false);
                iM14891a4 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d118 = composerMo14944y.mo14923d();
                Modifier modifierM16934e118 = ComposedModifierKt.m16934e(composerMo14944y, companion113);
                function0M19969a4 = companion112.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a4);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a4 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a4, measurePolicyM5080h9, companion112.m19971c());
                Updater.m15877e(composerM15873a4, compositionLocalMapMo14923d118, companion112.m19973e());
                function2M19970b4 = companion112.m19970b();
                if (composerM15873a4.getInserting()) {
                    composerM15873a4.mo14902E(Integer.valueOf(iM14891a4));
                    composerM15873a4.mo14922c(Integer.valueOf(iM14891a4), function2M19970b4);
                } else {
                    composerM15873a4.mo14902E(Integer.valueOf(iM14891a4));
                    composerM15873a4.mo14922c(Integer.valueOf(iM14891a4), function2M19970b4);
                }
                Updater.m15877e(composerM15873a4, modifierM16934e118, companion112.m19972d());
                BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.f7298a;
                DrawableRes drawableRes5 = DrawableRes.ic_reading_mode;
                VectorPainter vectorPainterM19039h5 = VectorPainterKt.m19039h(DrawableResKt.m102594b(drawableRes5, composerMo14944y, 6), composerMo14944y, 0);
                Modifier modifierMo5089a5 = boxScopeInstance5.mo5089a(PaddingKt.m5393k(companion113, C1840Dp.m23553h(f110), 0.0f, 2, null), companion111.m16913e());
                int i14 = VectorPainter.f27333n;
                modifier4 = modifier11;
                ImageKt.m4091a(vectorPainterM19039h5, null, modifierMo5089a5, null, null, 0.0f, null, composerMo14944y, i14 | 48, 120);
                ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_vertical_scroll, composerMo14944y, 6), composerMo14944y, 0), null, boxScopeInstance5.mo5089a(companion113, companion111.m16911c()), null, null, 0.0f, null, composerMo14944y, i14 | 48, 120);
                composerMo14944y.mo14926g();
                SpacersKt.m111133e(20, composerMo14944y, 6);
                String strM109986d5 = StringResKt.m109986d(StringRes.vertical, new Object[0], composerMo14944y, 6);
                long jM23667f5 = TextUnitKt.m23667f(16);
                long strongGrayTextColor5 = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
                FontWeight.Companion companion114 = FontWeight.INSTANCE;
                FontWeight fontWeightM22887f5 = companion114.m22887f();
                TextAlign.Companion companion115 = TextAlign.INSTANCE;
                TextKt.m13179c(strM109986d5, null, strongGrayTextColor5, jM23667f5, null, fontWeightM22887f5, null, 0L, null, TextAlign.m23414h(companion115.m23421a()), 0L, 0, false, 0, 2, null, null, composerMo14944y, 199680, 24576, 114130);
                composerMo14944y.mo14926g();
                SpacersKt.m111131c(16, composerMo14944y, 6);
                Alignment.Horizontal horizontalM16915g15 = companion111.m16915g();
                Modifier modifierM17131a10 = ClipKt.m17131a(AbstractC0724e.m5683a(rowScopeInstance5, companion113, 1.0f, false, 2, null), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f110)));
                composerMo14944y.mo14936q(243104635);
                if (i8 == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z4) {
                    objMo14909L2 = new Function0() { // from class: com.kursx.smartbook.ui.a0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PageModeKt.m111113g(onPageModeChanged);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function0() { // from class: com.kursx.smartbook.ui.a0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PageModeKt.m111113g(onPageModeChanged);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                composerMo14944y.mo14933n();
                Modifier modifierM3948d10 = ClickableKt.m3948d(modifierM17131a10, false, null, null, (Function0) objMo14909L2, 7, null);
                float fM23553h10 = C1840Dp.m23553h(f111);
                if (z2) {
                    composerMo14944y.mo14936q(-1053547220);
                    gray = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(-1053456142);
                    gray = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getGray();
                    composerMo14944y.mo14933n();
                }
                Modifier modifierM5393k15 = PaddingKt.m5393k(PaddingKt.m5395m(BorderKt.m3908f(modifierM3948d10, fM23553h10, gray, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f110))), 0.0f, C1840Dp.m23553h(f112), 0.0f, 0.0f, 13, null), C1840Dp.m23553h(f19), 0.0f, 2, null);
                MeasurePolicy measurePolicyM5098a15 = ColumnKt.m5098a(arrangement5.m5027h(), horizontalM16915g15, composerMo14944y, 48);
                iM14891a5 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d119 = composerMo14944y.mo14923d();
                Modifier modifierM16934e119 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k15);
                function0M19969a5 = companion112.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a5);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a5 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a5, measurePolicyM5098a15, companion112.m19971c());
                Updater.m15877e(composerM15873a5, compositionLocalMapMo14923d119, companion112.m19973e());
                function2M19970b5 = companion112.m19970b();
                if (composerM15873a5.getInserting()) {
                    composerM15873a5.mo14902E(Integer.valueOf(iM14891a5));
                    composerM15873a5.mo14922c(Integer.valueOf(iM14891a5), function2M19970b5);
                } else {
                    composerM15873a5.mo14902E(Integer.valueOf(iM14891a5));
                    composerM15873a5.mo14922c(Integer.valueOf(iM14891a5), function2M19970b5);
                }
                Updater.m15877e(composerM15873a5, modifierM16934e119, companion112.m19972d());
                MeasurePolicy measurePolicyM5080h10 = BoxKt.m5080h(companion111.m16923o(), false);
                iM14891a6 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d1110 = composerMo14944y.mo14923d();
                Modifier modifierM16934e1110 = ComposedModifierKt.m16934e(composerMo14944y, companion113);
                function0M19969a6 = companion112.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a6);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a6 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a6, measurePolicyM5080h10, companion112.m19971c());
                Updater.m15877e(composerM15873a6, compositionLocalMapMo14923d1110, companion112.m19973e());
                function2M19970b6 = companion112.m19970b();
                if (composerM15873a6.getInserting()) {
                    composerM15873a6.mo14902E(Integer.valueOf(iM14891a6));
                    composerM15873a6.mo14922c(Integer.valueOf(iM14891a6), function2M19970b6);
                } else {
                    composerM15873a6.mo14902E(Integer.valueOf(iM14891a6));
                    composerM15873a6.mo14922c(Integer.valueOf(iM14891a6), function2M19970b6);
                }
                Updater.m15877e(composerM15873a6, modifierM16934e1110, companion112.m19972d());
                ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(drawableRes5, composerMo14944y, 6), composerMo14944y, 0), null, boxScopeInstance5.mo5089a(PaddingKt.m5393k(companion113, C1840Dp.m23553h(f110), 0.0f, 2, null), companion111.m16913e()), null, null, 0.0f, null, composerMo14944y, i14 | 48, 120);
                ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_horizontal_scroll, composerMo14944y, 6), composerMo14944y, 0), null, boxScopeInstance5.mo5089a(companion113, companion111.m16911c()), null, null, 0.0f, null, composerMo14944y, i14 | 48, 120);
                composerMo14944y.mo14926g();
                SpacersKt.m111133e(20, composerMo14944y, 6);
                TextKt.m13179c(StringResKt.m109986d(StringRes.page_by_page, new Object[0], composerMo14944y, 6), null, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), TextUnitKt.m23667f(16), null, companion114.m22887f(), null, 0L, null, TextAlign.m23414h(companion115.m23421a()), 0L, 0, false, 0, 2, null, null, composerMo14944y, 199680, 24576, 114130);
                composerMo14944y.mo14926g();
                composerMo14944y.mo14926g();
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function5 = function10;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier12 = modifier4;
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.b0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PageModeKt.m111111e(z2, onPageModeChanged, modifier12, function5, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 3072;
        function4 = function3;
        if ((i5 & 1171) == 1170) {
            if (i9 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                function3M111029a = ComposableSingletons$PageModeKt.f121254a.m111029a();
            } else {
                function3M111029a = function4;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(216565548, i5, -1, "com.kursx.smartbook.ui.PageMode (PageMode.kt:33)");
            }
            Alignment.Companion companion116 = Alignment.INSTANCE;
            Alignment.Horizontal horizontalM16915g16 = companion116.m16915g();
            Arrangement arrangement6 = Arrangement.f7231a;
            Arrangement.HorizontalOrVertical horizontalOrVerticalM5021b6 = arrangement6.m5021b();
            float f113 = 16;
            Modifier modifierM5393k16 = PaddingKt.m5393k(modifier3, C1840Dp.m23553h(f113), 0.0f, 2, null);
            MeasurePolicy measurePolicyM5098a16 = ColumnKt.m5098a(horizontalOrVerticalM5021b6, horizontalM16915g16, composerMo14944y, 54);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d1111 = composerMo14944y.mo14923d();
            Modifier modifierM16934e1111 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k16);
            ComposeUiNode.Companion companion117 = ComposeUiNode.INSTANCE;
            function0M19969a = companion117.m19969a();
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
            Updater.m15877e(composerM15873a, measurePolicyM5098a16, companion117.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d1111, companion117.m19973e());
            function2M19970b = companion117.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e1111, companion117.m19972d());
            function3M111029a.invoke(ColumnScopeInstance.f7322a, composerMo14944y, Integer.valueOf(((i5 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
            Modifier.Companion companion118 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyM5432b6 = RowKt.m5432b(arrangement6.m5026g(), companion116.m16920l(), composerMo14944y, 0);
            iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d1112 = composerMo14944y.mo14923d();
            Modifier modifierM16934e1112 = ComposedModifierKt.m16934e(composerMo14944y, companion118);
            function0M19969a2 = companion117.m19969a();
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
            Updater.m15877e(composerM15873a2, measurePolicyM5432b6, companion117.m19971c());
            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d1112, companion117.m19973e());
            function2M19970b2 = companion117.m19970b();
            if (composerM15873a2.getInserting()) {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            } else {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            }
            Updater.m15877e(composerM15873a2, modifierM16934e1112, companion117.m19972d());
            RowScopeInstance rowScopeInstance6 = RowScopeInstance.f7721a;
            Alignment.Horizontal horizontalM16915g17 = companion116.m16915g();
            float f114 = 8;
            Modifier modifierM17131a11 = ClipKt.m17131a(AbstractC0724e.m5683a(rowScopeInstance6, companion118, 1.0f, false, 2, null), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f114)));
            composerMo14944y.mo14936q(243045564);
            i8 = i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
            if (i8 == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            objMo14909L = composerMo14944y.mo14909L();
            if (z3) {
                objMo14909L = new Function0() { // from class: com.kursx.smartbook.ui.z
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PageModeKt.m111112f(onPageModeChanged);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function0() { // from class: com.kursx.smartbook.ui.z
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PageModeKt.m111112f(onPageModeChanged);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            composerMo14944y.mo14933n();
            Modifier modifierM3948d11 = ClickableKt.m3948d(modifierM17131a11, false, null, null, (Function0) objMo14909L, 7, null);
            float f115 = 1;
            float fM23553h11 = C1840Dp.m23553h(f115);
            if (z2) {
                composerMo14944y.mo14936q(-1055377646);
                themeColor = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getGray();
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(-1055292148);
                themeColor = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
                composerMo14944y.mo14933n();
            }
            Function3 function11 = function3M111029a;
            Modifier modifier13 = modifier3;
            float f116 = 32;
            Modifier modifierM5393k17 = PaddingKt.m5393k(PaddingKt.m5395m(BorderKt.m3908f(modifierM3948d11, fM23553h11, themeColor, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f114))), 0.0f, C1840Dp.m23553h(f116), 0.0f, 0.0f, 13, null), C1840Dp.m23553h(f113), 0.0f, 2, null);
            MeasurePolicy measurePolicyM5098a17 = ColumnKt.m5098a(arrangement6.m5027h(), horizontalM16915g17, composerMo14944y, 48);
            iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d1113 = composerMo14944y.mo14923d();
            Modifier modifierM16934e1113 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k17);
            function0M19969a3 = companion117.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a3);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a3 = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a3, measurePolicyM5098a17, companion117.m19971c());
            Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d1113, companion117.m19973e());
            function2M19970b3 = companion117.m19970b();
            if (composerM15873a3.getInserting()) {
                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
            } else {
                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
            }
            Updater.m15877e(composerM15873a3, modifierM16934e1113, companion117.m19972d());
            MeasurePolicy measurePolicyM5080h11 = BoxKt.m5080h(companion116.m16923o(), false);
            iM14891a4 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d1114 = composerMo14944y.mo14923d();
            Modifier modifierM16934e1114 = ComposedModifierKt.m16934e(composerMo14944y, companion118);
            function0M19969a4 = companion117.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a4);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a4 = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a4, measurePolicyM5080h11, companion117.m19971c());
            Updater.m15877e(composerM15873a4, compositionLocalMapMo14923d1114, companion117.m19973e());
            function2M19970b4 = companion117.m19970b();
            if (composerM15873a4.getInserting()) {
                composerM15873a4.mo14902E(Integer.valueOf(iM14891a4));
                composerM15873a4.mo14922c(Integer.valueOf(iM14891a4), function2M19970b4);
            } else {
                composerM15873a4.mo14902E(Integer.valueOf(iM14891a4));
                composerM15873a4.mo14922c(Integer.valueOf(iM14891a4), function2M19970b4);
            }
            Updater.m15877e(composerM15873a4, modifierM16934e1114, companion117.m19972d());
            BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.f7298a;
            DrawableRes drawableRes6 = DrawableRes.ic_reading_mode;
            VectorPainter vectorPainterM19039h6 = VectorPainterKt.m19039h(DrawableResKt.m102594b(drawableRes6, composerMo14944y, 6), composerMo14944y, 0);
            Modifier modifierMo5089a6 = boxScopeInstance6.mo5089a(PaddingKt.m5393k(companion118, C1840Dp.m23553h(f114), 0.0f, 2, null), companion116.m16913e());
            int i15 = VectorPainter.f27333n;
            modifier4 = modifier13;
            ImageKt.m4091a(vectorPainterM19039h6, null, modifierMo5089a6, null, null, 0.0f, null, composerMo14944y, i15 | 48, 120);
            ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_vertical_scroll, composerMo14944y, 6), composerMo14944y, 0), null, boxScopeInstance6.mo5089a(companion118, companion116.m16911c()), null, null, 0.0f, null, composerMo14944y, i15 | 48, 120);
            composerMo14944y.mo14926g();
            SpacersKt.m111133e(20, composerMo14944y, 6);
            String strM109986d6 = StringResKt.m109986d(StringRes.vertical, new Object[0], composerMo14944y, 6);
            long jM23667f6 = TextUnitKt.m23667f(16);
            long strongGrayTextColor6 = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
            FontWeight.Companion companion119 = FontWeight.INSTANCE;
            FontWeight fontWeightM22887f6 = companion119.m22887f();
            TextAlign.Companion companion1110 = TextAlign.INSTANCE;
            TextKt.m13179c(strM109986d6, null, strongGrayTextColor6, jM23667f6, null, fontWeightM22887f6, null, 0L, null, TextAlign.m23414h(companion1110.m23421a()), 0L, 0, false, 0, 2, null, null, composerMo14944y, 199680, 24576, 114130);
            composerMo14944y.mo14926g();
            SpacersKt.m111131c(16, composerMo14944y, 6);
            Alignment.Horizontal horizontalM16915g18 = companion116.m16915g();
            Modifier modifierM17131a12 = ClipKt.m17131a(AbstractC0724e.m5683a(rowScopeInstance6, companion118, 1.0f, false, 2, null), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f114)));
            composerMo14944y.mo14936q(243104635);
            if (i8 == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            objMo14909L2 = composerMo14944y.mo14909L();
            if (z4) {
                objMo14909L2 = new Function0() { // from class: com.kursx.smartbook.ui.a0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PageModeKt.m111113g(onPageModeChanged);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new Function0() { // from class: com.kursx.smartbook.ui.a0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PageModeKt.m111113g(onPageModeChanged);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            composerMo14944y.mo14933n();
            Modifier modifierM3948d12 = ClickableKt.m3948d(modifierM17131a12, false, null, null, (Function0) objMo14909L2, 7, null);
            float fM23553h12 = C1840Dp.m23553h(f115);
            if (z2) {
                composerMo14944y.mo14936q(-1053547220);
                gray = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(-1053456142);
                gray = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getGray();
                composerMo14944y.mo14933n();
            }
            Modifier modifierM5393k18 = PaddingKt.m5393k(PaddingKt.m5395m(BorderKt.m3908f(modifierM3948d12, fM23553h12, gray, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f114))), 0.0f, C1840Dp.m23553h(f116), 0.0f, 0.0f, 13, null), C1840Dp.m23553h(f113), 0.0f, 2, null);
            MeasurePolicy measurePolicyM5098a18 = ColumnKt.m5098a(arrangement6.m5027h(), horizontalM16915g18, composerMo14944y, 48);
            iM14891a5 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d1115 = composerMo14944y.mo14923d();
            Modifier modifierM16934e1115 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k18);
            function0M19969a5 = companion117.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a5);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a5 = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a5, measurePolicyM5098a18, companion117.m19971c());
            Updater.m15877e(composerM15873a5, compositionLocalMapMo14923d1115, companion117.m19973e());
            function2M19970b5 = companion117.m19970b();
            if (composerM15873a5.getInserting()) {
                composerM15873a5.mo14902E(Integer.valueOf(iM14891a5));
                composerM15873a5.mo14922c(Integer.valueOf(iM14891a5), function2M19970b5);
            } else {
                composerM15873a5.mo14902E(Integer.valueOf(iM14891a5));
                composerM15873a5.mo14922c(Integer.valueOf(iM14891a5), function2M19970b5);
            }
            Updater.m15877e(composerM15873a5, modifierM16934e1115, companion117.m19972d());
            MeasurePolicy measurePolicyM5080h12 = BoxKt.m5080h(companion116.m16923o(), false);
            iM14891a6 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d1116 = composerMo14944y.mo14923d();
            Modifier modifierM16934e1116 = ComposedModifierKt.m16934e(composerMo14944y, companion118);
            function0M19969a6 = companion117.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a6);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a6 = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a6, measurePolicyM5080h12, companion117.m19971c());
            Updater.m15877e(composerM15873a6, compositionLocalMapMo14923d1116, companion117.m19973e());
            function2M19970b6 = companion117.m19970b();
            if (composerM15873a6.getInserting()) {
                composerM15873a6.mo14902E(Integer.valueOf(iM14891a6));
                composerM15873a6.mo14922c(Integer.valueOf(iM14891a6), function2M19970b6);
            } else {
                composerM15873a6.mo14902E(Integer.valueOf(iM14891a6));
                composerM15873a6.mo14922c(Integer.valueOf(iM14891a6), function2M19970b6);
            }
            Updater.m15877e(composerM15873a6, modifierM16934e1116, companion117.m19972d());
            ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(drawableRes6, composerMo14944y, 6), composerMo14944y, 0), null, boxScopeInstance6.mo5089a(PaddingKt.m5393k(companion118, C1840Dp.m23553h(f114), 0.0f, 2, null), companion116.m16913e()), null, null, 0.0f, null, composerMo14944y, i15 | 48, 120);
            ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_horizontal_scroll, composerMo14944y, 6), composerMo14944y, 0), null, boxScopeInstance6.mo5089a(companion118, companion116.m16911c()), null, null, 0.0f, null, composerMo14944y, i15 | 48, 120);
            composerMo14944y.mo14926g();
            SpacersKt.m111133e(20, composerMo14944y, 6);
            TextKt.m13179c(StringResKt.m109986d(StringRes.page_by_page, new Object[0], composerMo14944y, 6), null, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), TextUnitKt.m23667f(16), null, companion119.m22887f(), null, 0L, null, TextAlign.m23414h(companion1110.m23421a()), 0L, 0, false, 0, 2, null, null, composerMo14944y, 199680, 24576, 114130);
            composerMo14944y.mo14926g();
            composerMo14944y.mo14926g();
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            function5 = function11;
        } else {
            if (i9 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                function3M111029a = ComposableSingletons$PageModeKt.f121254a.m111029a();
            } else {
                function3M111029a = function4;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(216565548, i5, -1, "com.kursx.smartbook.ui.PageMode (PageMode.kt:33)");
            }
            Alignment.Companion companion1111 = Alignment.INSTANCE;
            Alignment.Horizontal horizontalM16915g19 = companion1111.m16915g();
            Arrangement arrangement7 = Arrangement.f7231a;
            Arrangement.HorizontalOrVertical horizontalOrVerticalM5021b7 = arrangement7.m5021b();
            float f117 = 16;
            Modifier modifierM5393k19 = PaddingKt.m5393k(modifier3, C1840Dp.m23553h(f117), 0.0f, 2, null);
            MeasurePolicy measurePolicyM5098a19 = ColumnKt.m5098a(horizontalOrVerticalM5021b7, horizontalM16915g19, composerMo14944y, 54);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d1117 = composerMo14944y.mo14923d();
            Modifier modifierM16934e1117 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k19);
            ComposeUiNode.Companion companion1112 = ComposeUiNode.INSTANCE;
            function0M19969a = companion1112.m19969a();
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
            Updater.m15877e(composerM15873a, measurePolicyM5098a19, companion1112.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d1117, companion1112.m19973e());
            function2M19970b = companion1112.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e1117, companion1112.m19972d());
            function3M111029a.invoke(ColumnScopeInstance.f7322a, composerMo14944y, Integer.valueOf(((i5 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
            Modifier.Companion companion1113 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyM5432b7 = RowKt.m5432b(arrangement7.m5026g(), companion1111.m16920l(), composerMo14944y, 0);
            iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d1118 = composerMo14944y.mo14923d();
            Modifier modifierM16934e1118 = ComposedModifierKt.m16934e(composerMo14944y, companion1113);
            function0M19969a2 = companion1112.m19969a();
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
            Updater.m15877e(composerM15873a2, measurePolicyM5432b7, companion1112.m19971c());
            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d1118, companion1112.m19973e());
            function2M19970b2 = companion1112.m19970b();
            if (composerM15873a2.getInserting()) {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            } else {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            }
            Updater.m15877e(composerM15873a2, modifierM16934e1118, companion1112.m19972d());
            RowScopeInstance rowScopeInstance7 = RowScopeInstance.f7721a;
            Alignment.Horizontal horizontalM16915g110 = companion1111.m16915g();
            float f118 = 8;
            Modifier modifierM17131a13 = ClipKt.m17131a(AbstractC0724e.m5683a(rowScopeInstance7, companion1113, 1.0f, false, 2, null), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f118)));
            composerMo14944y.mo14936q(243045564);
            i8 = i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
            if (i8 == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            objMo14909L = composerMo14944y.mo14909L();
            if (z3) {
                objMo14909L = new Function0() { // from class: com.kursx.smartbook.ui.z
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PageModeKt.m111112f(onPageModeChanged);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function0() { // from class: com.kursx.smartbook.ui.z
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PageModeKt.m111112f(onPageModeChanged);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            composerMo14944y.mo14933n();
            Modifier modifierM3948d13 = ClickableKt.m3948d(modifierM17131a13, false, null, null, (Function0) objMo14909L, 7, null);
            float f119 = 1;
            float fM23553h13 = C1840Dp.m23553h(f119);
            if (z2) {
                composerMo14944y.mo14936q(-1055377646);
                themeColor = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getGray();
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(-1055292148);
                themeColor = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
                composerMo14944y.mo14933n();
            }
            Function3 function12 = function3M111029a;
            Modifier modifier14 = modifier3;
            float f1110 = 32;
            Modifier modifierM5393k110 = PaddingKt.m5393k(PaddingKt.m5395m(BorderKt.m3908f(modifierM3948d13, fM23553h13, themeColor, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f118))), 0.0f, C1840Dp.m23553h(f1110), 0.0f, 0.0f, 13, null), C1840Dp.m23553h(f117), 0.0f, 2, null);
            MeasurePolicy measurePolicyM5098a110 = ColumnKt.m5098a(arrangement7.m5027h(), horizontalM16915g110, composerMo14944y, 48);
            iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d1119 = composerMo14944y.mo14923d();
            Modifier modifierM16934e1119 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k110);
            function0M19969a3 = companion1112.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a3);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a3 = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a3, measurePolicyM5098a110, companion1112.m19971c());
            Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d1119, companion1112.m19973e());
            function2M19970b3 = companion1112.m19970b();
            if (composerM15873a3.getInserting()) {
                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
            } else {
                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
            }
            Updater.m15877e(composerM15873a3, modifierM16934e1119, companion1112.m19972d());
            MeasurePolicy measurePolicyM5080h13 = BoxKt.m5080h(companion1111.m16923o(), false);
            iM14891a4 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d11110 = composerMo14944y.mo14923d();
            Modifier modifierM16934e11110 = ComposedModifierKt.m16934e(composerMo14944y, companion1113);
            function0M19969a4 = companion1112.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a4);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a4 = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a4, measurePolicyM5080h13, companion1112.m19971c());
            Updater.m15877e(composerM15873a4, compositionLocalMapMo14923d11110, companion1112.m19973e());
            function2M19970b4 = companion1112.m19970b();
            if (composerM15873a4.getInserting()) {
                composerM15873a4.mo14902E(Integer.valueOf(iM14891a4));
                composerM15873a4.mo14922c(Integer.valueOf(iM14891a4), function2M19970b4);
            } else {
                composerM15873a4.mo14902E(Integer.valueOf(iM14891a4));
                composerM15873a4.mo14922c(Integer.valueOf(iM14891a4), function2M19970b4);
            }
            Updater.m15877e(composerM15873a4, modifierM16934e11110, companion1112.m19972d());
            BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.f7298a;
            DrawableRes drawableRes7 = DrawableRes.ic_reading_mode;
            VectorPainter vectorPainterM19039h7 = VectorPainterKt.m19039h(DrawableResKt.m102594b(drawableRes7, composerMo14944y, 6), composerMo14944y, 0);
            Modifier modifierMo5089a7 = boxScopeInstance7.mo5089a(PaddingKt.m5393k(companion1113, C1840Dp.m23553h(f118), 0.0f, 2, null), companion1111.m16913e());
            int i16 = VectorPainter.f27333n;
            modifier4 = modifier14;
            ImageKt.m4091a(vectorPainterM19039h7, null, modifierMo5089a7, null, null, 0.0f, null, composerMo14944y, i16 | 48, 120);
            ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_vertical_scroll, composerMo14944y, 6), composerMo14944y, 0), null, boxScopeInstance7.mo5089a(companion1113, companion1111.m16911c()), null, null, 0.0f, null, composerMo14944y, i16 | 48, 120);
            composerMo14944y.mo14926g();
            SpacersKt.m111133e(20, composerMo14944y, 6);
            String strM109986d7 = StringResKt.m109986d(StringRes.vertical, new Object[0], composerMo14944y, 6);
            long jM23667f7 = TextUnitKt.m23667f(16);
            long strongGrayTextColor7 = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
            FontWeight.Companion companion1114 = FontWeight.INSTANCE;
            FontWeight fontWeightM22887f7 = companion1114.m22887f();
            TextAlign.Companion companion1115 = TextAlign.INSTANCE;
            TextKt.m13179c(strM109986d7, null, strongGrayTextColor7, jM23667f7, null, fontWeightM22887f7, null, 0L, null, TextAlign.m23414h(companion1115.m23421a()), 0L, 0, false, 0, 2, null, null, composerMo14944y, 199680, 24576, 114130);
            composerMo14944y.mo14926g();
            SpacersKt.m111131c(16, composerMo14944y, 6);
            Alignment.Horizontal horizontalM16915g111 = companion1111.m16915g();
            Modifier modifierM17131a14 = ClipKt.m17131a(AbstractC0724e.m5683a(rowScopeInstance7, companion1113, 1.0f, false, 2, null), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f118)));
            composerMo14944y.mo14936q(243104635);
            if (i8 == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            objMo14909L2 = composerMo14944y.mo14909L();
            if (z4) {
                objMo14909L2 = new Function0() { // from class: com.kursx.smartbook.ui.a0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PageModeKt.m111113g(onPageModeChanged);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new Function0() { // from class: com.kursx.smartbook.ui.a0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PageModeKt.m111113g(onPageModeChanged);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            composerMo14944y.mo14933n();
            Modifier modifierM3948d14 = ClickableKt.m3948d(modifierM17131a14, false, null, null, (Function0) objMo14909L2, 7, null);
            float fM23553h14 = C1840Dp.m23553h(f119);
            if (z2) {
                composerMo14944y.mo14936q(-1053547220);
                gray = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor();
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(-1053456142);
                gray = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getGray();
                composerMo14944y.mo14933n();
            }
            Modifier modifierM5393k111 = PaddingKt.m5393k(PaddingKt.m5395m(BorderKt.m3908f(modifierM3948d14, fM23553h14, gray, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f118))), 0.0f, C1840Dp.m23553h(f1110), 0.0f, 0.0f, 13, null), C1840Dp.m23553h(f117), 0.0f, 2, null);
            MeasurePolicy measurePolicyM5098a111 = ColumnKt.m5098a(arrangement7.m5027h(), horizontalM16915g111, composerMo14944y, 48);
            iM14891a5 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d11111 = composerMo14944y.mo14923d();
            Modifier modifierM16934e11111 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k111);
            function0M19969a5 = companion1112.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a5);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a5 = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a5, measurePolicyM5098a111, companion1112.m19971c());
            Updater.m15877e(composerM15873a5, compositionLocalMapMo14923d11111, companion1112.m19973e());
            function2M19970b5 = companion1112.m19970b();
            if (composerM15873a5.getInserting()) {
                composerM15873a5.mo14902E(Integer.valueOf(iM14891a5));
                composerM15873a5.mo14922c(Integer.valueOf(iM14891a5), function2M19970b5);
            } else {
                composerM15873a5.mo14902E(Integer.valueOf(iM14891a5));
                composerM15873a5.mo14922c(Integer.valueOf(iM14891a5), function2M19970b5);
            }
            Updater.m15877e(composerM15873a5, modifierM16934e11111, companion1112.m19972d());
            MeasurePolicy measurePolicyM5080h14 = BoxKt.m5080h(companion1111.m16923o(), false);
            iM14891a6 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d11112 = composerMo14944y.mo14923d();
            Modifier modifierM16934e11112 = ComposedModifierKt.m16934e(composerMo14944y, companion1113);
            function0M19969a6 = companion1112.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a6);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a6 = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a6, measurePolicyM5080h14, companion1112.m19971c());
            Updater.m15877e(composerM15873a6, compositionLocalMapMo14923d11112, companion1112.m19973e());
            function2M19970b6 = companion1112.m19970b();
            if (composerM15873a6.getInserting()) {
                composerM15873a6.mo14902E(Integer.valueOf(iM14891a6));
                composerM15873a6.mo14922c(Integer.valueOf(iM14891a6), function2M19970b6);
            } else {
                composerM15873a6.mo14902E(Integer.valueOf(iM14891a6));
                composerM15873a6.mo14922c(Integer.valueOf(iM14891a6), function2M19970b6);
            }
            Updater.m15877e(composerM15873a6, modifierM16934e11112, companion1112.m19972d());
            ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(drawableRes7, composerMo14944y, 6), composerMo14944y, 0), null, boxScopeInstance7.mo5089a(PaddingKt.m5393k(companion1113, C1840Dp.m23553h(f118), 0.0f, 2, null), companion1111.m16913e()), null, null, 0.0f, null, composerMo14944y, i16 | 48, 120);
            ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_horizontal_scroll, composerMo14944y, 6), composerMo14944y, 0), null, boxScopeInstance7.mo5089a(companion1113, companion1111.m16911c()), null, null, 0.0f, null, composerMo14944y, i16 | 48, 120);
            composerMo14944y.mo14926g();
            SpacersKt.m111133e(20, composerMo14944y, 6);
            TextKt.m13179c(StringResKt.m109986d(StringRes.page_by_page, new Object[0], composerMo14944y, 6), null, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), TextUnitKt.m23667f(16), null, companion1114.m22887f(), null, 0L, null, TextAlign.m23414h(companion1115.m23421a()), 0L, 0, false, 0, 2, null, null, composerMo14944y, 199680, 24576, 114130);
            composerMo14944y.mo14926g();
            composerMo14944y.mo14926g();
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            function5 = function12;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier15 = modifier4;
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PageModeKt.m111111e(z2, onPageModeChanged, modifier15, function5, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final Unit m111111e(boolean z2, Function1 function1, Modifier modifier, Function3 function3, int i3, int i4, Composer composer, int i5) {
        m111110d(z2, function1, modifier, function3, composer, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Unit m111112f(Function1 function1) {
        function1.invoke(Boolean.FALSE);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final Unit m111113g(Function1 function1) {
        function1.invoke(Boolean.TRUE);
        return Unit.f175455a;
    }
}
