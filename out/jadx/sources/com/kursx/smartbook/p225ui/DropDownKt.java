package com.kursx.smartbook.p225ui;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.ArrowDropDownKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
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
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\u001ai\u0010\f\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010²\u0006\u000e\u0010\u000f\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "selectedItem", "", "items", "Lkotlin/Function1;", "", "onClick", "", "itemText", "Landroidx/compose/ui/Modifier;", "modifier", "title", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Object;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "", "showPicker", "ui_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DropDownKt {
    /* JADX WARN: Code duplicated, block: B:100:0x0212  */
    /* JADX WARN: Code duplicated, block: B:103:0x023b  */
    /* JADX WARN: Code duplicated, block: B:104:0x023d  */
    /* JADX WARN: Code duplicated, block: B:107:0x0247  */
    /* JADX WARN: Code duplicated, block: B:113:0x0255  */
    /* JADX WARN: Code duplicated, block: B:116:0x025e  */
    /* JADX WARN: Code duplicated, block: B:118:0x0264  */
    /* JADX WARN: Code duplicated, block: B:121:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:124:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:125:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:128:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:130:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:133:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:136:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:137:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:140:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:142:0x0406  */
    /* JADX WARN: Code duplicated, block: B:145:0x042f  */
    /* JADX WARN: Code duplicated, block: B:148:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:152:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:84:0x011b  */
    /* JADX WARN: Code duplicated, block: B:87:0x0157  */
    /* JADX WARN: Code duplicated, block: B:90:0x0163  */
    /* JADX WARN: Code duplicated, block: B:91:0x0167  */
    /* JADX WARN: Code duplicated, block: B:94:0x0186  */
    /* JADX WARN: Code duplicated, block: B:96:0x0194  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b5  */
    /* JADX INFO: renamed from: d */
    public static final void m111040d(final Object obj, final List items, final Function1 onClick, final Function1 itemText, Modifier modifier, String str, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        final String str2;
        int i7;
        String str3;
        Colors colors;
        Object objMo14909L;
        Composer.Companion companion;
        final MutableState mutableState;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        Composer composer2;
        int i8;
        int i9;
        boolean z2;
        boolean z3;
        boolean z4;
        Object objMo14909L2;
        int iM14891a2;
        Function0 function0M19969a2;
        Composer composerM15873a2;
        Function2 function2M19970b2;
        int iM14891a3;
        Function0 function0M19969a3;
        Composer composerM15873a3;
        Function2 function2M19970b3;
        Object objMo14909L3;
        Composer composer3;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Intrinsics.m151744j(items, "items");
        Intrinsics.m151744j(onClick, "onClick");
        Intrinsics.m151744j(itemText, "itemText");
        Composer composerMo14944y = composer.mo14944y(1940666416);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = ((i3 & 8) == 0 ? composerMo14944y.mo14935p(obj) : composerMo14944y.mo14911N(obj) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(items) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14911N(onClick) ? 256 : 128;
        }
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i5 |= composerMo14944y.mo14911N(itemText) ? C13781a.f101803n : 1024;
        }
        int i10 = i4 & 16;
        if (i10 == 0) {
            if ((i3 & 24576) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
            }
            i6 = i4 & 32;
            if (i6 != 0) {
                i5 |= 196608;
                str2 = str;
            } else {
                str2 = str;
                if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(str2)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i5 |= i7;
                }
            }
            if ((i5 & 74899) == 74898 || !composerMo14944y.mo14921b()) {
                if (i10 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                Modifier modifier4 = modifier2;
                if (i6 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1940666416, i5, -1, "com.kursx.smartbook.ui.DropDown (DropDown.kt:36)");
                }
                colors = (Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f());
                composerMo14944y.mo14936q(241080803);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                composerMo14944y.mo14933n();
                Arrangement.Vertical verticalM5027h = Arrangement.f7231a.m5027h();
                Alignment.Companion companion2 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion2.m16919k(), composerMo14944y, 0);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifier4);
                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                function0M19969a = companion3.m19969a();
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
                Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                function2M19970b = companion3.m19970b();
                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
                composerMo14944y.mo14936q(3501854);
                if (str3 != null) {
                    i8 = i5;
                    i9 = 1;
                    composer2 = composerMo14944y;
                    String str4 = str3;
                    TextKt.m13179c(str4, PaddingKt.m5395m(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C1840Dp.m23553h(4), 7, null), colors.getFigmaInactiveIcons(), TextUnitKt.m23667f(12), null, FontWeight.INSTANCE.m22887f(), null, 0L, null, null, TextUnitKt.m23667f(15), 0, false, 0, 0, null, null, composer2, ((i8 >> 15) & 14) | 199728, 6, 130000);
                } else {
                    composer2 = composerMo14944y;
                    i8 = i5;
                    i9 = 1;
                }
                composer2.mo14933n();
                Modifier.Companion companion4 = Modifier.INSTANCE;
                Modifier modifierM5463i = SizeKt.m5463i(SizeKt.m5462h(companion4, 0.0f, i9, null), C1840Dp.m23553h(48));
                composer2.mo14936q(3516521);
                boolean zMo14911N = composer2.mo14911N(items);
                if ((i8 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z5 = zMo14911N | z2;
                if ((i8 & 14) != 4 || ((i8 & 8) != 0 && composer2.mo14911N(obj))) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z5 | z3;
                objMo14909L2 = composer2.mo14909L();
                if (z4 || objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new Function0() { // from class: com.kursx.smartbook.ui.h
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DropDownKt.m111044h(items, onClick, obj, mutableState);
                        }
                    };
                    composer2.mo14902E(objMo14909L2);
                }
                composer2.mo14933n();
                float f3 = 6;
                Modifier modifierM3908f = BorderKt.m3908f(BackgroundKt.m3851a(ExtensionsKt.m111051a(modifierM5463i, (Function0) objMo14909L2, composer2, 6), colors.getSpinner(), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f3))), C1840Dp.m23553h((float) 0.4d), colors.getStrongGray(), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f3)));
                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierM3908f);
                function0M19969a2 = companion3.m19969a();
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composer2.mo14928i();
                if (composer2.getInserting()) {
                    composer2.mo14915R(function0M19969a2);
                } else {
                    composer2.mo14924e();
                }
                composerM15873a2 = Updater.m15873a(composer2);
                Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion3.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                function2M19970b2 = companion3.m19970b();
                if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                float f4 = 12;
                TextKt.m13179c((String) itemText.invoke(obj), PaddingKt.m5393k(boxScopeInstance.mo5089a(companion4, companion2.m16916h()), C1840Dp.m23553h(f4), 0.0f, 2, null), colors.getStrongGrayTextColor(), TextUnitKt.m23667f(14), null, null, null, 0L, null, null, TextUnitKt.m23667f(22), 0, false, 0, 0, null, null, composer2, 3072, 6, 130032);
                IconKt.m11891d(ArrowDropDownKt.m10506a(Icons.f15441a.m10503a()), null, boxScopeInstance.mo5089a(PaddingKt.m5392j(companion4, C1840Dp.m23553h(f4), C1840Dp.m23553h(8)), companion2.m16914f()), colors.getButtonsGrayColor(), composer2, 48, 0);
                composer2.mo14926g();
                SpacersKt.m111133e(12, composer2, 6);
                Modifier modifierM5462h = SizeKt.m5462h(companion4, 0.0f, 1, null);
                MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion2.m16923o(), false);
                iM14891a3 = ComposablesKt.m14891a(composer2, 0);
                CompositionLocalMap compositionLocalMapMo14923d3 = composer2.mo14923d();
                Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer2, modifierM5462h);
                function0M19969a3 = companion3.m19969a();
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composer2.mo14928i();
                if (composer2.getInserting()) {
                    composer2.mo14915R(function0M19969a3);
                } else {
                    composer2.mo14924e();
                }
                composerM15873a3 = Updater.m15873a(composer2);
                Updater.m15877e(composerM15873a3, measurePolicyM5080h2, companion3.m19971c());
                Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion3.m19973e());
                function2M19970b3 = companion3.m19970b();
                if (composerM15873a3.getInserting() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                    composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                    composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                }
                Updater.m15877e(composerM15873a3, modifierM16934e3, companion3.m19972d());
                boolean zM111041e = m111041e(mutableState);
                composer2.mo14936q(-1860085163);
                objMo14909L3 = composer2.mo14909L();
                if (objMo14909L3 == companion.m14946a()) {
                    objMo14909L3 = new Function0() { // from class: com.kursx.smartbook.ui.i
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DropDownKt.m111045i(mutableState);
                        }
                    };
                    composer2.mo14902E(objMo14909L3);
                }
                composer2.mo14933n();
                composer3 = composer2;
                AndroidMenu_androidKt.m10764c(zM111041e, (Function0) objMo14909L3, PaddingKt.m5393k(BackgroundKt.m3852b(companion4, ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getIo.appmetrica.analytics.impl.G2.g java.lang.String(), null, 2, null), C1840Dp.m23553h(16), 0.0f, 2, null), 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1173005480, true, new DropDownKt$DropDown$1$3$2(items, onClick, colors, itemText, mutableState), composer3, 54), composer3, 48, 48, IronSourceError.ERROR_INIT_ALREADY_FINISHED);
                composer3.mo14926g();
                composer3.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier4;
                str2 = str3;
            } else {
                composerMo14944y.mo14930k();
                modifier3 = modifier2;
                composer3 = composerMo14944y;
            }
            scopeUpdateScopeMo14898A = composer3.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.j
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return DropDownKt.m111042f(obj, items, onClick, itemText, modifier3, str2, i3, i4, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i5 |= 24576;
        modifier2 = modifier;
        i6 = i4 & 32;
        if (i6 != 0) {
            i5 |= 196608;
            str2 = str;
        } else {
            str2 = str;
            if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14935p(str2)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i5 |= i7;
            }
        }
        if ((i5 & 74899) == 74898) {
            if (i10 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            Modifier modifier5 = modifier2;
            if (i6 != 0) {
                str3 = null;
            } else {
                str3 = str2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1940666416, i5, -1, "com.kursx.smartbook.ui.DropDown (DropDown.kt:36)");
            }
            colors = (Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f());
            composerMo14944y.mo14936q(241080803);
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, null, 2, null);
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableState = (MutableState) objMo14909L;
            composerMo14944y.mo14933n();
            Arrangement.Vertical verticalM5027h2 = Arrangement.f7231a.m5027h();
            Alignment.Companion companion5 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyM5098a2 = ColumnKt.m5098a(verticalM5027h2, companion5.m16919k(), composerMo14944y, 0);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
            Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, modifier5);
            ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
            function0M19969a = companion6.m19969a();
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
            Updater.m15877e(composerM15873a, measurePolicyM5098a2, companion6.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d4, companion6.m19973e());
            function2M19970b = companion6.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e4, companion6.m19972d());
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.f7322a;
            composerMo14944y.mo14936q(3501854);
            if (str3 != null) {
                i8 = i5;
                i9 = 1;
                composer2 = composerMo14944y;
                String str5 = str3;
                TextKt.m13179c(str5, PaddingKt.m5395m(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C1840Dp.m23553h(4), 7, null), colors.getFigmaInactiveIcons(), TextUnitKt.m23667f(12), null, FontWeight.INSTANCE.m22887f(), null, 0L, null, null, TextUnitKt.m23667f(15), 0, false, 0, 0, null, null, composer2, ((i8 >> 15) & 14) | 199728, 6, 130000);
            } else {
                composer2 = composerMo14944y;
                i8 = i5;
                i9 = 1;
            }
            composer2.mo14933n();
            Modifier.Companion companion7 = Modifier.INSTANCE;
            Modifier modifierM5463i2 = SizeKt.m5463i(SizeKt.m5462h(companion7, 0.0f, i9, null), C1840Dp.m23553h(48));
            composer2.mo14936q(3516521);
            boolean zMo14911N2 = composer2.mo14911N(items);
            if ((i8 & 896) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z6 = zMo14911N2 | z2;
            if ((i8 & 14) != 4) {
                z3 = true;
            } else {
                z3 = true;
            }
            z4 = z6 | z3;
            objMo14909L2 = composer2.mo14909L();
            if (z4) {
                objMo14909L2 = new Function0() { // from class: com.kursx.smartbook.ui.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DropDownKt.m111044h(items, onClick, obj, mutableState);
                    }
                };
                composer2.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new Function0() { // from class: com.kursx.smartbook.ui.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DropDownKt.m111044h(items, onClick, obj, mutableState);
                    }
                };
                composer2.mo14902E(objMo14909L2);
            }
            composer2.mo14933n();
            float f5 = 6;
            Modifier modifierM3908f2 = BorderKt.m3908f(BackgroundKt.m3851a(ExtensionsKt.m111051a(modifierM5463i2, (Function0) objMo14909L2, composer2, 6), colors.getSpinner(), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f5))), C1840Dp.m23553h((float) 0.4d), colors.getStrongGray(), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f5)));
            MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(companion5.m16923o(), false);
            iM14891a2 = ComposablesKt.m14891a(composer2, 0);
            CompositionLocalMap compositionLocalMapMo14923d5 = composer2.mo14923d();
            Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composer2, modifierM3908f2);
            function0M19969a2 = companion6.m19969a();
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composer2.mo14928i();
            if (composer2.getInserting()) {
                composer2.mo14915R(function0M19969a2);
            } else {
                composer2.mo14924e();
            }
            composerM15873a2 = Updater.m15873a(composer2);
            Updater.m15877e(composerM15873a2, measurePolicyM5080h3, companion6.m19971c());
            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d5, companion6.m19973e());
            function2M19970b2 = companion6.m19970b();
            if (composerM15873a2.getInserting()) {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            } else {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            }
            Updater.m15877e(composerM15873a2, modifierM16934e5, companion6.m19972d());
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
            float f6 = 12;
            TextKt.m13179c((String) itemText.invoke(obj), PaddingKt.m5393k(boxScopeInstance2.mo5089a(companion7, companion5.m16916h()), C1840Dp.m23553h(f6), 0.0f, 2, null), colors.getStrongGrayTextColor(), TextUnitKt.m23667f(14), null, null, null, 0L, null, null, TextUnitKt.m23667f(22), 0, false, 0, 0, null, null, composer2, 3072, 6, 130032);
            IconKt.m11891d(ArrowDropDownKt.m10506a(Icons.f15441a.m10503a()), null, boxScopeInstance2.mo5089a(PaddingKt.m5392j(companion7, C1840Dp.m23553h(f6), C1840Dp.m23553h(8)), companion5.m16914f()), colors.getButtonsGrayColor(), composer2, 48, 0);
            composer2.mo14926g();
            SpacersKt.m111133e(12, composer2, 6);
            Modifier modifierM5462h2 = SizeKt.m5462h(companion7, 0.0f, 1, null);
            MeasurePolicy measurePolicyM5080h4 = BoxKt.m5080h(companion5.m16923o(), false);
            iM14891a3 = ComposablesKt.m14891a(composer2, 0);
            CompositionLocalMap compositionLocalMapMo14923d6 = composer2.mo14923d();
            Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composer2, modifierM5462h2);
            function0M19969a3 = companion6.m19969a();
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composer2.mo14928i();
            if (composer2.getInserting()) {
                composer2.mo14915R(function0M19969a3);
            } else {
                composer2.mo14924e();
            }
            composerM15873a3 = Updater.m15873a(composer2);
            Updater.m15877e(composerM15873a3, measurePolicyM5080h4, companion6.m19971c());
            Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d6, companion6.m19973e());
            function2M19970b3 = companion6.m19970b();
            if (composerM15873a3.getInserting()) {
                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
            } else {
                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
            }
            Updater.m15877e(composerM15873a3, modifierM16934e6, companion6.m19972d());
            boolean zM111041e2 = m111041e(mutableState);
            composer2.mo14936q(-1860085163);
            objMo14909L3 = composer2.mo14909L();
            if (objMo14909L3 == companion.m14946a()) {
                objMo14909L3 = new Function0() { // from class: com.kursx.smartbook.ui.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DropDownKt.m111045i(mutableState);
                    }
                };
                composer2.mo14902E(objMo14909L3);
            }
            composer2.mo14933n();
            composer3 = composer2;
            AndroidMenu_androidKt.m10764c(zM111041e2, (Function0) objMo14909L3, PaddingKt.m5393k(BackgroundKt.m3852b(companion7, ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getIo.appmetrica.analytics.impl.G2.g java.lang.String(), null, 2, null), C1840Dp.m23553h(16), 0.0f, 2, null), 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1173005480, true, new DropDownKt$DropDown$1$3$2(items, onClick, colors, itemText, mutableState), composer3, 54), composer3, 48, 48, IronSourceError.ERROR_INIT_ALREADY_FINISHED);
            composer3.mo14926g();
            composer3.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier5;
            str2 = str3;
        } else {
            if (i10 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            Modifier modifier6 = modifier2;
            if (i6 != 0) {
                str3 = null;
            } else {
                str3 = str2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1940666416, i5, -1, "com.kursx.smartbook.ui.DropDown (DropDown.kt:36)");
            }
            colors = (Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f());
            composerMo14944y.mo14936q(241080803);
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, null, 2, null);
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableState = (MutableState) objMo14909L;
            composerMo14944y.mo14933n();
            Arrangement.Vertical verticalM5027h3 = Arrangement.f7231a.m5027h();
            Alignment.Companion companion8 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyM5098a3 = ColumnKt.m5098a(verticalM5027h3, companion8.m16919k(), composerMo14944y, 0);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d7 = composerMo14944y.mo14923d();
            Modifier modifierM16934e7 = ComposedModifierKt.m16934e(composerMo14944y, modifier6);
            ComposeUiNode.Companion companion9 = ComposeUiNode.INSTANCE;
            function0M19969a = companion9.m19969a();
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
            Updater.m15877e(composerM15873a, measurePolicyM5098a3, companion9.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d7, companion9.m19973e());
            function2M19970b = companion9.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e7, companion9.m19972d());
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.f7322a;
            composerMo14944y.mo14936q(3501854);
            if (str3 != null) {
                i8 = i5;
                i9 = 1;
                composer2 = composerMo14944y;
                String str6 = str3;
                TextKt.m13179c(str6, PaddingKt.m5395m(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C1840Dp.m23553h(4), 7, null), colors.getFigmaInactiveIcons(), TextUnitKt.m23667f(12), null, FontWeight.INSTANCE.m22887f(), null, 0L, null, null, TextUnitKt.m23667f(15), 0, false, 0, 0, null, null, composer2, ((i8 >> 15) & 14) | 199728, 6, 130000);
            } else {
                composer2 = composerMo14944y;
                i8 = i5;
                i9 = 1;
            }
            composer2.mo14933n();
            Modifier.Companion companion10 = Modifier.INSTANCE;
            Modifier modifierM5463i3 = SizeKt.m5463i(SizeKt.m5462h(companion10, 0.0f, i9, null), C1840Dp.m23553h(48));
            composer2.mo14936q(3516521);
            boolean zMo14911N3 = composer2.mo14911N(items);
            if ((i8 & 896) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z7 = zMo14911N3 | z2;
            if ((i8 & 14) != 4) {
                z3 = true;
            } else {
                z3 = true;
            }
            z4 = z7 | z3;
            objMo14909L2 = composer2.mo14909L();
            if (z4) {
                objMo14909L2 = new Function0() { // from class: com.kursx.smartbook.ui.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DropDownKt.m111044h(items, onClick, obj, mutableState);
                    }
                };
                composer2.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new Function0() { // from class: com.kursx.smartbook.ui.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DropDownKt.m111044h(items, onClick, obj, mutableState);
                    }
                };
                composer2.mo14902E(objMo14909L2);
            }
            composer2.mo14933n();
            float f7 = 6;
            Modifier modifierM3908f3 = BorderKt.m3908f(BackgroundKt.m3851a(ExtensionsKt.m111051a(modifierM5463i3, (Function0) objMo14909L2, composer2, 6), colors.getSpinner(), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f7))), C1840Dp.m23553h((float) 0.4d), colors.getStrongGray(), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f7)));
            MeasurePolicy measurePolicyM5080h5 = BoxKt.m5080h(companion8.m16923o(), false);
            iM14891a2 = ComposablesKt.m14891a(composer2, 0);
            CompositionLocalMap compositionLocalMapMo14923d8 = composer2.mo14923d();
            Modifier modifierM16934e8 = ComposedModifierKt.m16934e(composer2, modifierM3908f3);
            function0M19969a2 = companion9.m19969a();
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composer2.mo14928i();
            if (composer2.getInserting()) {
                composer2.mo14915R(function0M19969a2);
            } else {
                composer2.mo14924e();
            }
            composerM15873a2 = Updater.m15873a(composer2);
            Updater.m15877e(composerM15873a2, measurePolicyM5080h5, companion9.m19971c());
            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d8, companion9.m19973e());
            function2M19970b2 = companion9.m19970b();
            if (composerM15873a2.getInserting()) {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            } else {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            }
            Updater.m15877e(composerM15873a2, modifierM16934e8, companion9.m19972d());
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.f7298a;
            float f8 = 12;
            TextKt.m13179c((String) itemText.invoke(obj), PaddingKt.m5393k(boxScopeInstance3.mo5089a(companion10, companion8.m16916h()), C1840Dp.m23553h(f8), 0.0f, 2, null), colors.getStrongGrayTextColor(), TextUnitKt.m23667f(14), null, null, null, 0L, null, null, TextUnitKt.m23667f(22), 0, false, 0, 0, null, null, composer2, 3072, 6, 130032);
            IconKt.m11891d(ArrowDropDownKt.m10506a(Icons.f15441a.m10503a()), null, boxScopeInstance3.mo5089a(PaddingKt.m5392j(companion10, C1840Dp.m23553h(f8), C1840Dp.m23553h(8)), companion8.m16914f()), colors.getButtonsGrayColor(), composer2, 48, 0);
            composer2.mo14926g();
            SpacersKt.m111133e(12, composer2, 6);
            Modifier modifierM5462h3 = SizeKt.m5462h(companion10, 0.0f, 1, null);
            MeasurePolicy measurePolicyM5080h6 = BoxKt.m5080h(companion8.m16923o(), false);
            iM14891a3 = ComposablesKt.m14891a(composer2, 0);
            CompositionLocalMap compositionLocalMapMo14923d9 = composer2.mo14923d();
            Modifier modifierM16934e9 = ComposedModifierKt.m16934e(composer2, modifierM5462h3);
            function0M19969a3 = companion9.m19969a();
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composer2.mo14928i();
            if (composer2.getInserting()) {
                composer2.mo14915R(function0M19969a3);
            } else {
                composer2.mo14924e();
            }
            composerM15873a3 = Updater.m15873a(composer2);
            Updater.m15877e(composerM15873a3, measurePolicyM5080h6, companion9.m19971c());
            Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d9, companion9.m19973e());
            function2M19970b3 = companion9.m19970b();
            if (composerM15873a3.getInserting()) {
                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
            } else {
                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
            }
            Updater.m15877e(composerM15873a3, modifierM16934e9, companion9.m19972d());
            boolean zM111041e3 = m111041e(mutableState);
            composer2.mo14936q(-1860085163);
            objMo14909L3 = composer2.mo14909L();
            if (objMo14909L3 == companion.m14946a()) {
                objMo14909L3 = new Function0() { // from class: com.kursx.smartbook.ui.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DropDownKt.m111045i(mutableState);
                    }
                };
                composer2.mo14902E(objMo14909L3);
            }
            composer2.mo14933n();
            composer3 = composer2;
            AndroidMenu_androidKt.m10764c(zM111041e3, (Function0) objMo14909L3, PaddingKt.m5393k(BackgroundKt.m3852b(companion10, ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getIo.appmetrica.analytics.impl.G2.g java.lang.String(), null, 2, null), C1840Dp.m23553h(16), 0.0f, 2, null), 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-1173005480, true, new DropDownKt$DropDown$1$3$2(items, onClick, colors, itemText, mutableState), composer3, 54), composer3, 48, 48, IronSourceError.ERROR_INIT_ALREADY_FINISHED);
            composer3.mo14926g();
            composer3.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier6;
            str2 = str3;
        }
        scopeUpdateScopeMo14898A = composer3.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return DropDownKt.m111042f(obj, items, onClick, itemText, modifier3, str2, i3, i4, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: e */
    private static final boolean m111041e(MutableState mutableState) {
        return ((Boolean) mutableState.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Unit m111042f(Object obj, List list, Function1 function1, Function1 function2, Modifier modifier, String str, int i3, int i4, Composer composer, int i5) {
        m111040d(obj, list, function1, function2, modifier, str, composer, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m111043g(MutableState mutableState, boolean z2) {
        mutableState.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final Unit m111044h(List list, Function1 function1, Object obj, MutableState mutableState) {
        if (list.isEmpty()) {
            function1.invoke(obj);
        } else {
            m111043g(mutableState, true);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Unit m111045i(MutableState mutableState) {
        m111043g(mutableState, false);
        return Unit.f175455a;
    }
}
