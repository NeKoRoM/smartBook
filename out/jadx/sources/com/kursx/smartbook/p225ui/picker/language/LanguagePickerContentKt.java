package com.kursx.smartbook.p225ui.picker.language;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextFieldDefaults;
import androidx.compose.material3.TextFieldKt;
import androidx.compose.material3.TextKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.ClipKt;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.text.TextRange;
import androidx.compose.p005ui.text.font.FontWeight;
import androidx.compose.p005ui.text.input.TextFieldValue;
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
import com.applovin.sdk.AppLovinEventTypes;
import com.google.android.gms.drive.DriveFile;
import com.json.mediationsdk.metadata.C13781a;
import com.kursx.smartbook.p225ui.Colors;
import com.kursx.smartbook.p225ui.SmartBookThemeKt;
import com.kursx.smartbook.p225ui.SpacersKt;
import com.kursx.smartbook.strings.LanguageString;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u001a_\u0010\r\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u00072\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a_\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0016²\u0006\u000e\u0010\u0013\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002²\u0006\u0012\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u00148\nX\u008a\u0084\u0002"}, m150671d2 = {"Lcom/kursx/smartbook/strings/LanguageString;", "languageString", "Lcom/kursx/smartbook/ui/picker/language/LanguagePickerState;", "state", "Lkotlin/Function0;", "", "onDismiss", "Lkotlin/Function1;", "", "onItemSelected", "onItemLongClick", "Landroidx/compose/ui/Modifier;", "modifier", CampaignEx.JSON_KEY_AD_K, "(Lcom/kursx/smartbook/strings/LanguageString;Lcom/kursx/smartbook/ui/picker/language/LanguagePickerState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "language", "g", "(Ljava/lang/String;Lcom/kursx/smartbook/strings/LanguageString;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/text/input/TextFieldValue;", AppLovinEventTypes.USER_EXECUTED_SEARCH, "", "filteredLanguages", "ui_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LanguagePickerContentKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x0167  */
    /* JADX WARN: Code duplicated, block: B:102:0x016f  */
    /* JADX WARN: Code duplicated, block: B:105:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:109:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:77:0x0117  */
    /* JADX WARN: Code duplicated, block: B:78:0x0119  */
    /* JADX WARN: Code duplicated, block: B:81:0x011f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0121  */
    /* JADX WARN: Code duplicated, block: B:85:0x0129  */
    /* JADX WARN: Code duplicated, block: B:87:0x0131  */
    /* JADX WARN: Code duplicated, block: B:90:0x014c  */
    /* JADX WARN: Code duplicated, block: B:91:0x014f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0153  */
    /* JADX WARN: Code duplicated, block: B:94:0x0155  */
    /* JADX WARN: Code duplicated, block: B:97:0x015f  */
    /* JADX INFO: renamed from: g */
    public static final void m111167g(final String str, final LanguageString languageString, final Function1 function1, final Function1 function2, final Function0 function0, Modifier modifier, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        boolean z2;
        int i6;
        boolean z3;
        boolean z4;
        Object objMo14909L;
        int i7;
        boolean z5;
        boolean z6;
        boolean z7;
        Object objMo14909L2;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-1247024807);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(str) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(languageString) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14911N(function1) ? 256 : 128;
        }
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i5 |= composerMo14944y.mo14911N(function2) ? C13781a.f101803n : 1024;
        }
        if ((i4 & 16) != 0) {
            i5 |= 24576;
        } else if ((i3 & 24576) == 0) {
            i5 |= composerMo14944y.mo14911N(function0) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i8 = i4 & 32;
        if (i8 == 0) {
            if ((196608 & i3) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 131072 : 65536;
            }
            if ((i5 & 74899) == 74898 || !composerMo14944y.mo14921b()) {
                if (i8 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1247024807, i5, -1, "com.kursx.smartbook.ui.picker.language.LanguageItem (LanguagePickerContent.kt:137)");
                }
                String strMo104507a = languageString.mo104507a(str);
                long jM23667f = TextUnitKt.m23667f(18);
                long strongGrayTextColor = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
                FontWeight fontWeightM22885d = FontWeight.INSTANCE.m22885d();
                float f3 = 8;
                Modifier modifierM17131a = ClipKt.m17131a(PaddingKt.m5393k(SizeKt.m5462h(modifier2, 0.0f, 1, null), C1840Dp.m23553h(f3), 0.0f, 2, null), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(4)));
                composerMo14944y.mo14936q(1745400206);
                if ((i5 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                i6 = i5 & 14;
                if (i6 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z2 | z3;
                objMo14909L = composerMo14944y.mo14909L();
                if (z4 || objMo14909L == Composer.INSTANCE.m14946a()) {
                    objMo14909L = new Function0() { // from class: com.kursx.smartbook.ui.picker.language.e
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LanguagePickerContentKt.m111168h(function2, str);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Function0 function3 = (Function0) objMo14909L;
                composerMo14944y.mo14933n();
                composerMo14944y.mo14936q(1745402097);
                if ((i5 & 896) == 256) {
                    i7 = 4;
                    z5 = true;
                } else {
                    i7 = 4;
                    z5 = false;
                }
                if (i6 == i7) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = z6 | z5 | ((i5 & 57344) == 16384);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z7 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                    objMo14909L2 = new Function0() { // from class: com.kursx.smartbook.ui.picker.language.f
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LanguagePickerContentKt.m111169i(function1, str, function0);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                composerMo14944y.mo14933n();
                Modifier modifier3 = modifier2;
                TextKt.m13179c(strMo104507a, PaddingKt.m5392j(ClickableKt.m3951g(modifierM17131a, (47 & 1) != 0, (47 & 2) != 0 ? null : null, (47 & 4) != 0 ? null : null, (47 & 8) != 0 ? null : null, (47 & 16) != 0 ? null : function3, (47 & 32) != 0 ? null : null, (Function0) objMo14909L2), C1840Dp.m23553h(f3), C1840Dp.m23553h(6)), strongGrayTextColor, jM23667f, null, fontWeightM22885d, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerMo14944y, 199680, 0, 131024);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier2 = modifier3;
            } else {
                composerMo14944y.mo14930k();
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier4 = modifier2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.picker.language.g
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return LanguagePickerContentKt.m111170j(str, languageString, function1, function2, function0, modifier4, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 196608;
        modifier2 = modifier;
        if ((i5 & 74899) == 74898) {
            if (i8 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1247024807, i5, -1, "com.kursx.smartbook.ui.picker.language.LanguageItem (LanguagePickerContent.kt:137)");
            }
            String strMo104507a2 = languageString.mo104507a(str);
            long jM23667f2 = TextUnitKt.m23667f(18);
            long strongGrayTextColor2 = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
            FontWeight fontWeightM22885d2 = FontWeight.INSTANCE.m22885d();
            float f4 = 8;
            Modifier modifierM17131a2 = ClipKt.m17131a(PaddingKt.m5393k(SizeKt.m5462h(modifier2, 0.0f, 1, null), C1840Dp.m23553h(f4), 0.0f, 2, null), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(4)));
            composerMo14944y.mo14936q(1745400206);
            if ((i5 & 7168) == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            i6 = i5 & 14;
            if (i6 == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = z2 | z3;
            objMo14909L = composerMo14944y.mo14909L();
            if (z4) {
                objMo14909L = new Function0() { // from class: com.kursx.smartbook.ui.picker.language.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LanguagePickerContentKt.m111168h(function2, str);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function0() { // from class: com.kursx.smartbook.ui.picker.language.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LanguagePickerContentKt.m111168h(function2, str);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            Function0 function4 = (Function0) objMo14909L;
            composerMo14944y.mo14933n();
            composerMo14944y.mo14936q(1745402097);
            if ((i5 & 896) == 256) {
                i7 = 4;
                z5 = true;
            } else {
                i7 = 4;
                z5 = false;
            }
            if (i6 == i7) {
                z6 = true;
            } else {
                z6 = false;
            }
            z7 = z6 | z5 | ((i5 & 57344) == 16384);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (z7) {
                objMo14909L2 = new Function0() { // from class: com.kursx.smartbook.ui.picker.language.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LanguagePickerContentKt.m111169i(function1, str, function0);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new Function0() { // from class: com.kursx.smartbook.ui.picker.language.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LanguagePickerContentKt.m111169i(function1, str, function0);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            composerMo14944y.mo14933n();
            Modifier modifier5 = modifier2;
            TextKt.m13179c(strMo104507a2, PaddingKt.m5392j(ClickableKt.m3951g(modifierM17131a2, (47 & 1) != 0, (47 & 2) != 0 ? null : null, (47 & 4) != 0 ? null : null, (47 & 8) != 0 ? null : null, (47 & 16) != 0 ? null : function4, (47 & 32) != 0 ? null : null, (Function0) objMo14909L2), C1840Dp.m23553h(f4), C1840Dp.m23553h(6)), strongGrayTextColor2, jM23667f2, null, fontWeightM22885d2, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerMo14944y, 199680, 0, 131024);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier2 = modifier5;
        } else {
            if (i8 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1247024807, i5, -1, "com.kursx.smartbook.ui.picker.language.LanguageItem (LanguagePickerContent.kt:137)");
            }
            String strMo104507a3 = languageString.mo104507a(str);
            long jM23667f3 = TextUnitKt.m23667f(18);
            long strongGrayTextColor3 = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
            FontWeight fontWeightM22885d3 = FontWeight.INSTANCE.m22885d();
            float f5 = 8;
            Modifier modifierM17131a3 = ClipKt.m17131a(PaddingKt.m5393k(SizeKt.m5462h(modifier2, 0.0f, 1, null), C1840Dp.m23553h(f5), 0.0f, 2, null), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(4)));
            composerMo14944y.mo14936q(1745400206);
            if ((i5 & 7168) == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            i6 = i5 & 14;
            if (i6 == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = z2 | z3;
            objMo14909L = composerMo14944y.mo14909L();
            if (z4) {
                objMo14909L = new Function0() { // from class: com.kursx.smartbook.ui.picker.language.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LanguagePickerContentKt.m111168h(function2, str);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function0() { // from class: com.kursx.smartbook.ui.picker.language.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LanguagePickerContentKt.m111168h(function2, str);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            Function0 function5 = (Function0) objMo14909L;
            composerMo14944y.mo14933n();
            composerMo14944y.mo14936q(1745402097);
            if ((i5 & 896) == 256) {
                i7 = 4;
                z5 = true;
            } else {
                i7 = 4;
                z5 = false;
            }
            if (i6 == i7) {
                z6 = true;
            } else {
                z6 = false;
            }
            z7 = z6 | z5 | ((i5 & 57344) == 16384);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (z7) {
                objMo14909L2 = new Function0() { // from class: com.kursx.smartbook.ui.picker.language.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LanguagePickerContentKt.m111169i(function1, str, function0);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new Function0() { // from class: com.kursx.smartbook.ui.picker.language.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LanguagePickerContentKt.m111169i(function1, str, function0);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            composerMo14944y.mo14933n();
            Modifier modifier6 = modifier2;
            TextKt.m13179c(strMo104507a3, PaddingKt.m5392j(ClickableKt.m3951g(modifierM17131a3, (47 & 1) != 0, (47 & 2) != 0 ? null : null, (47 & 4) != 0 ? null : null, (47 & 8) != 0 ? null : null, (47 & 16) != 0 ? null : function5, (47 & 32) != 0 ? null : null, (Function0) objMo14909L2), C1840Dp.m23553h(f5), C1840Dp.m23553h(6)), strongGrayTextColor3, jM23667f3, null, fontWeightM22885d3, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerMo14944y, 199680, 0, 131024);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier2 = modifier6;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier7 = modifier2;
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.picker.language.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LanguagePickerContentKt.m111170j(str, languageString, function1, function2, function0, modifier7, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final Unit m111168h(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Unit m111169i(Function1 function1, String str, Function0 function0) {
        function1.invoke(str);
        function0.invoke();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final Unit m111170j(String str, LanguageString languageString, Function1 function1, Function1 function2, Function0 function0, Modifier modifier, int i3, int i4, Composer composer, int i5) {
        m111167g(str, languageString, function1, function2, function0, modifier, composer, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:104:0x0202  */
    /* JADX WARN: Code duplicated, block: B:107:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:110:0x034c  */
    /* JADX WARN: Code duplicated, block: B:111:0x034e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0358  */
    /* JADX WARN: Code duplicated, block: B:115:0x035a  */
    /* JADX WARN: Code duplicated, block: B:118:0x0362  */
    /* JADX WARN: Code duplicated, block: B:119:0x0364  */
    /* JADX WARN: Code duplicated, block: B:122:0x0372  */
    /* JADX WARN: Code duplicated, block: B:126:0x037d  */
    /* JADX WARN: Code duplicated, block: B:129:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:133:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:137:0x017c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:78:0x0106  */
    /* JADX WARN: Code duplicated, block: B:81:0x0141  */
    /* JADX WARN: Code duplicated, block: B:85:0x014b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0160  */
    /* JADX WARN: Code duplicated, block: B:90:0x0179  */
    /* JADX WARN: Code duplicated, block: B:95:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:98:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:99:0x01d5  */
    /* JADX INFO: renamed from: k */
    public static final void m111171k(final LanguageString languageString, final LanguagePickerState state, final Function0 onDismiss, final Function1 onItemSelected, final Function1 onItemLongClick, Modifier modifier, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        Modifier modifier3;
        Object objMo14909L;
        Composer.Companion companion;
        final MutableState mutableState;
        boolean zMo14935p;
        Object objMo14909L2;
        ArrayList arrayList;
        int i6;
        Object obj;
        final MutableState mutableState2;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        int i7;
        Object objMo14909L3;
        Composer.Companion companion2;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean zMo14935p2;
        Object objMo14909L4;
        Composer composer2;
        Composer composer3;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Intrinsics.m151744j(languageString, "languageString");
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(onDismiss, "onDismiss");
        Intrinsics.m151744j(onItemSelected, "onItemSelected");
        Intrinsics.m151744j(onItemLongClick, "onItemLongClick");
        Composer composerMo14944y = composer.mo14944y(1395451267);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(languageString) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(state) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14911N(onDismiss) ? 256 : 128;
        }
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i5 |= composerMo14944y.mo14911N(onItemSelected) ? C13781a.f101803n : 1024;
        }
        if ((i4 & 16) != 0) {
            i5 |= 24576;
        } else if ((i3 & 24576) == 0) {
            i5 |= composerMo14944y.mo14911N(onItemLongClick) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i8 = i4 & 32;
        if (i8 == 0) {
            if ((196608 & i3) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 131072 : 65536;
            }
            if ((i5 & 74899) == 74898 || !composerMo14944y.mo14921b()) {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1395451267, i5, -1, "com.kursx.smartbook.ui.picker.language.LanguagePickerContent (LanguagePickerContent.kt:46)");
                }
                composerMo14944y.mo14936q(-1902071110);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(new TextFieldValue((String) null, 0L, (TextRange) null, 7, (DefaultConstructorMarker) null), null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableState = (MutableState) objMo14909L;
                composerMo14944y.mo14933n();
                List languages = state.getLanguages();
                TextFieldValue textFieldValueM111172l = m111172l(mutableState);
                composerMo14944y.mo14936q(-1902068520);
                zMo14935p = composerMo14944y.mo14935p(textFieldValueM111172l) | composerMo14944y.mo14935p(languages);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (!zMo14935p || objMo14909L2 == companion.m14946a()) {
                    List languages2 = state.getLanguages();
                    arrayList = new ArrayList();
                    for (Object obj2 : languages2) {
                        if (StringsKt.m158003U(languageString.mo104507a((String) obj2), m111172l(mutableState).m23114i(), true)) {
                            arrayList.add(obj2);
                        }
                    }
                    i6 = 2;
                    obj = null;
                    objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(arrayList, null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    i6 = 2;
                    obj = null;
                }
                mutableState2 = (MutableState) objMo14909L2;
                composerMo14944y.mo14933n();
                float f3 = 8;
                Modifier modifierM5393k = PaddingKt.m5393k(modifier3, C1840Dp.m23553h(f3), 0.0f, i6, obj);
                MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composerMo14944y, 0);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k);
                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                Modifier modifier5 = modifier3;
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
                TextFieldValue textFieldValueM111172l2 = m111172l(mutableState);
                TextFieldDefaults textFieldDefaults = TextFieldDefaults.f21155a;
                i7 = i5;
                Color.Companion companion4 = Color.INSTANCE;
                TextFieldColors textFieldColorsM13126e = textFieldDefaults.m13126e(0L, 0L, 0L, 0L, companion4.m17841e(), companion4.m17841e(), 0L, 0L, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getBlackTextColor(), 0L, null, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 221184, 0, 0, 0, 3072, 2147481295, 4095);
                Modifier.Companion companion5 = Modifier.INSTANCE;
                Modifier modifierM5462h = SizeKt.m5462h(PaddingKt.m5393k(companion5, C1840Dp.m23553h(f3), 0.0f, 2, null), 0.0f, 1, null);
                composerMo14944y.mo14936q(-1795505061);
                objMo14909L3 = composerMo14944y.mo14909L();
                companion2 = Composer.INSTANCE;
                if (objMo14909L3 == companion2.m14946a()) {
                    objMo14909L3 = new Function1() { // from class: com.kursx.smartbook.ui.picker.language.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return LanguagePickerContentKt.m111174n(mutableState, (TextFieldValue) obj3);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                composerMo14944y.mo14933n();
                TextFieldKt.m13143a(textFieldValueM111172l2, (Function1) objMo14909L3, modifierM5462h, false, false, null, null, null, ComposableSingletons$LanguagePickerContentKt.f121519a.m111149a(), ComposableLambdaKt.m16516e(-258809166, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.picker.language.LanguagePickerContentKt$LanguagePickerContent$1$2
                    /* JADX INFO: renamed from: b */
                    public final void m111179b(Composer composer4, int i9) {
                        if ((i9 & 3) == 2 && composer4.mo14921b()) {
                            composer4.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-258809166, i9, -1, "com.kursx.smartbook.ui.picker.language.LanguagePickerContent.<anonymous>.<anonymous> (LanguagePickerContent.kt:69)");
                        }
                        ButtonKt.m10978e(onDismiss, null, false, null, ButtonDefaults.f16358a.m10967z(0L, ((Colors) composer4.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), 0L, 0L, composer4, ButtonDefaults.f16372o << 12, 13), null, null, null, null, ComposableSingletons$LanguagePickerContentKt.f121519a.m111150b(), composer4, DriveFile.MODE_READ_WRITE, 494);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj3, Object obj4) {
                        m111179b((Composer) obj3, ((Number) obj4).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), null, null, null, false, null, null, null, false, 0, 0, null, null, textFieldColorsM13126e, composerMo14944y, 905970096, 0, 0, 4193528);
                SpacersKt.m111133e(16, composerMo14944y, 6);
                Modifier modifierM5450C = SizeKt.m5450C(SizeKt.m5462h(companion5, 0.0f, 1, null), null, false, 3, null);
                composerMo14944y.mo14936q(-1795460624);
                boolean zMo14911N = composerMo14944y.mo14911N(state) | composerMo14944y.mo14911N(languageString);
                if ((i7 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z5 = zMo14911N | z2;
                if ((57344 & i7) == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z6 = z5 | z3;
                if ((i7 & 896) == 256) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zMo14935p2 = z6 | z4 | composerMo14944y.mo14935p(mutableState2);
                objMo14909L4 = composerMo14944y.mo14909L();
                if (!zMo14935p2 || objMo14909L4 == companion2.m14946a()) {
                    composer2 = composerMo14944y;
                    Function1 function1 = new Function1() { // from class: com.kursx.smartbook.ui.picker.language.c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return LanguagePickerContentKt.m111173m(state, mutableState, languageString, onItemSelected, onItemLongClick, onDismiss, mutableState2, (LazyListScope) obj3);
                        }
                    };
                    composer2.mo14902E(function1);
                    objMo14909L4 = function1;
                } else {
                    composer2 = composerMo14944y;
                }
                composer2.mo14933n();
                composer3 = composer2;
                LazyDslKt.m5702b(modifierM5450C, null, null, false, null, null, null, false, (Function1) objMo14909L4, composer3, 6, 254);
                composer3.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier5;
            } else {
                composerMo14944y.mo14930k();
                modifier4 = modifier2;
                composer3 = composerMo14944y;
            }
            scopeUpdateScopeMo14898A = composer3.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.picker.language.d
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        return LanguagePickerContentKt.m111175o(languageString, state, onDismiss, onItemSelected, onItemLongClick, modifier4, i3, i4, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                });
            }
        }
        i5 |= 196608;
        modifier2 = modifier;
        if ((i5 & 74899) == 74898) {
            if (i8 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1395451267, i5, -1, "com.kursx.smartbook.ui.picker.language.LanguagePickerContent (LanguagePickerContent.kt:46)");
            }
            composerMo14944y.mo14936q(-1902071110);
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(new TextFieldValue((String) null, 0L, (TextRange) null, 7, (DefaultConstructorMarker) null), null, 2, null);
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableState = (MutableState) objMo14909L;
            composerMo14944y.mo14933n();
            List languages3 = state.getLanguages();
            TextFieldValue textFieldValueM111172l3 = m111172l(mutableState);
            composerMo14944y.mo14936q(-1902068520);
            zMo14935p = composerMo14944y.mo14935p(textFieldValueM111172l3) | composerMo14944y.mo14935p(languages3);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14935p) {
                List languages4 = state.getLanguages();
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (StringsKt.m158003U(languageString.mo104507a((String) obj2), m111172l(mutableState).m23114i(), true)) {
                        arrayList.add(obj2);
                    }
                }
                i6 = 2;
                obj = null;
                objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(arrayList, null, 2, null);
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                List languages5 = state.getLanguages();
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (StringsKt.m158003U(languageString.mo104507a((String) obj2), m111172l(mutableState).m23114i(), true)) {
                        arrayList.add(obj2);
                    }
                }
                i6 = 2;
                obj = null;
                objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(arrayList, null, 2, null);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            mutableState2 = (MutableState) objMo14909L2;
            composerMo14944y.mo14933n();
            float f4 = 8;
            Modifier modifierM5393k2 = PaddingKt.m5393k(modifier3, C1840Dp.m23553h(f4), 0.0f, i6, obj);
            MeasurePolicy measurePolicyM5098a2 = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composerMo14944y, 0);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k2);
            ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
            Modifier modifier6 = modifier3;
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
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d2, companion6.m19973e());
            function2M19970b = companion6.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e2, companion6.m19972d());
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.f7322a;
            TextFieldValue textFieldValueM111172l4 = m111172l(mutableState);
            TextFieldDefaults textFieldDefaults2 = TextFieldDefaults.f21155a;
            i7 = i5;
            Color.Companion companion7 = Color.INSTANCE;
            TextFieldColors textFieldColorsM13126e2 = textFieldDefaults2.m13126e(0L, 0L, 0L, 0L, companion7.m17841e(), companion7.m17841e(), 0L, 0L, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getBlackTextColor(), 0L, null, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 221184, 0, 0, 0, 3072, 2147481295, 4095);
            Modifier.Companion companion8 = Modifier.INSTANCE;
            Modifier modifierM5462h2 = SizeKt.m5462h(PaddingKt.m5393k(companion8, C1840Dp.m23553h(f4), 0.0f, 2, null), 0.0f, 1, null);
            composerMo14944y.mo14936q(-1795505061);
            objMo14909L3 = composerMo14944y.mo14909L();
            companion2 = Composer.INSTANCE;
            if (objMo14909L3 == companion2.m14946a()) {
                objMo14909L3 = new Function1() { // from class: com.kursx.smartbook.ui.picker.language.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return LanguagePickerContentKt.m111174n(mutableState, (TextFieldValue) obj3);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            }
            composerMo14944y.mo14933n();
            TextFieldKt.m13143a(textFieldValueM111172l4, (Function1) objMo14909L3, modifierM5462h2, false, false, null, null, null, ComposableSingletons$LanguagePickerContentKt.f121519a.m111149a(), ComposableLambdaKt.m16516e(-258809166, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.picker.language.LanguagePickerContentKt$LanguagePickerContent$1$2
                /* JADX INFO: renamed from: b */
                public final void m111179b(Composer composer4, int i9) {
                    if ((i9 & 3) == 2 && composer4.mo14921b()) {
                        composer4.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-258809166, i9, -1, "com.kursx.smartbook.ui.picker.language.LanguagePickerContent.<anonymous>.<anonymous> (LanguagePickerContent.kt:69)");
                    }
                    ButtonKt.m10978e(onDismiss, null, false, null, ButtonDefaults.f16358a.m10967z(0L, ((Colors) composer4.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), 0L, 0L, composer4, ButtonDefaults.f16372o << 12, 13), null, null, null, null, ComposableSingletons$LanguagePickerContentKt.f121519a.m111150b(), composer4, DriveFile.MODE_READ_WRITE, 494);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj3, Object obj4) {
                    m111179b((Composer) obj3, ((Number) obj4).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), null, null, null, false, null, null, null, false, 0, 0, null, null, textFieldColorsM13126e2, composerMo14944y, 905970096, 0, 0, 4193528);
            SpacersKt.m111133e(16, composerMo14944y, 6);
            Modifier modifierM5450C2 = SizeKt.m5450C(SizeKt.m5462h(companion8, 0.0f, 1, null), null, false, 3, null);
            composerMo14944y.mo14936q(-1795460624);
            boolean zMo14911N2 = composerMo14944y.mo14911N(state) | composerMo14944y.mo14911N(languageString);
            if ((i7 & 7168) == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z7 = zMo14911N2 | z2;
            if ((57344 & i7) == 16384) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z8 = z7 | z3;
            if ((i7 & 896) == 256) {
                z4 = true;
            } else {
                z4 = false;
            }
            zMo14935p2 = z8 | z4 | composerMo14944y.mo14935p(mutableState2);
            objMo14909L4 = composerMo14944y.mo14909L();
            if (zMo14935p2) {
                composer2 = composerMo14944y;
                Function1 function2 = new Function1() { // from class: com.kursx.smartbook.ui.picker.language.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return LanguagePickerContentKt.m111173m(state, mutableState, languageString, onItemSelected, onItemLongClick, onDismiss, mutableState2, (LazyListScope) obj3);
                    }
                };
                composer2.mo14902E(function2);
                objMo14909L4 = function2;
            } else {
                composer2 = composerMo14944y;
                Function1 function3 = new Function1() { // from class: com.kursx.smartbook.ui.picker.language.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return LanguagePickerContentKt.m111173m(state, mutableState, languageString, onItemSelected, onItemLongClick, onDismiss, mutableState2, (LazyListScope) obj3);
                    }
                };
                composer2.mo14902E(function3);
                objMo14909L4 = function3;
            }
            composer2.mo14933n();
            composer3 = composer2;
            LazyDslKt.m5702b(modifierM5450C2, null, null, false, null, null, null, false, (Function1) objMo14909L4, composer3, 6, 254);
            composer3.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier6;
        } else {
            if (i8 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1395451267, i5, -1, "com.kursx.smartbook.ui.picker.language.LanguagePickerContent (LanguagePickerContent.kt:46)");
            }
            composerMo14944y.mo14936q(-1902071110);
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(new TextFieldValue((String) null, 0L, (TextRange) null, 7, (DefaultConstructorMarker) null), null, 2, null);
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableState = (MutableState) objMo14909L;
            composerMo14944y.mo14933n();
            List languages6 = state.getLanguages();
            TextFieldValue textFieldValueM111172l5 = m111172l(mutableState);
            composerMo14944y.mo14936q(-1902068520);
            zMo14935p = composerMo14944y.mo14935p(textFieldValueM111172l5) | composerMo14944y.mo14935p(languages6);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14935p) {
                List languages7 = state.getLanguages();
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (StringsKt.m158003U(languageString.mo104507a((String) obj2), m111172l(mutableState).m23114i(), true)) {
                        arrayList.add(obj2);
                    }
                }
                i6 = 2;
                obj = null;
                objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(arrayList, null, 2, null);
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                List languages8 = state.getLanguages();
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (StringsKt.m158003U(languageString.mo104507a((String) obj2), m111172l(mutableState).m23114i(), true)) {
                        arrayList.add(obj2);
                    }
                }
                i6 = 2;
                obj = null;
                objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(arrayList, null, 2, null);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            mutableState2 = (MutableState) objMo14909L2;
            composerMo14944y.mo14933n();
            float f5 = 8;
            Modifier modifierM5393k3 = PaddingKt.m5393k(modifier3, C1840Dp.m23553h(f5), 0.0f, i6, obj);
            MeasurePolicy measurePolicyM5098a3 = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composerMo14944y, 0);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k3);
            ComposeUiNode.Companion companion9 = ComposeUiNode.INSTANCE;
            Modifier modifier7 = modifier3;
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
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d3, companion9.m19973e());
            function2M19970b = companion9.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e3, companion9.m19972d());
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.f7322a;
            TextFieldValue textFieldValueM111172l6 = m111172l(mutableState);
            TextFieldDefaults textFieldDefaults3 = TextFieldDefaults.f21155a;
            i7 = i5;
            Color.Companion companion10 = Color.INSTANCE;
            TextFieldColors textFieldColorsM13126e3 = textFieldDefaults3.m13126e(0L, 0L, 0L, 0L, companion10.m17841e(), companion10.m17841e(), 0L, 0L, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getBlackTextColor(), 0L, null, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 221184, 0, 0, 0, 3072, 2147481295, 4095);
            Modifier.Companion companion11 = Modifier.INSTANCE;
            Modifier modifierM5462h3 = SizeKt.m5462h(PaddingKt.m5393k(companion11, C1840Dp.m23553h(f5), 0.0f, 2, null), 0.0f, 1, null);
            composerMo14944y.mo14936q(-1795505061);
            objMo14909L3 = composerMo14944y.mo14909L();
            companion2 = Composer.INSTANCE;
            if (objMo14909L3 == companion2.m14946a()) {
                objMo14909L3 = new Function1() { // from class: com.kursx.smartbook.ui.picker.language.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return LanguagePickerContentKt.m111174n(mutableState, (TextFieldValue) obj3);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            }
            composerMo14944y.mo14933n();
            TextFieldKt.m13143a(textFieldValueM111172l6, (Function1) objMo14909L3, modifierM5462h3, false, false, null, null, null, ComposableSingletons$LanguagePickerContentKt.f121519a.m111149a(), ComposableLambdaKt.m16516e(-258809166, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.picker.language.LanguagePickerContentKt$LanguagePickerContent$1$2
                /* JADX INFO: renamed from: b */
                public final void m111179b(Composer composer4, int i9) {
                    if ((i9 & 3) == 2 && composer4.mo14921b()) {
                        composer4.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-258809166, i9, -1, "com.kursx.smartbook.ui.picker.language.LanguagePickerContent.<anonymous>.<anonymous> (LanguagePickerContent.kt:69)");
                    }
                    ButtonKt.m10978e(onDismiss, null, false, null, ButtonDefaults.f16358a.m10967z(0L, ((Colors) composer4.mo14900C(SmartBookThemeKt.m111126f())).getThemeColor(), 0L, 0L, composer4, ButtonDefaults.f16372o << 12, 13), null, null, null, null, ComposableSingletons$LanguagePickerContentKt.f121519a.m111150b(), composer4, DriveFile.MODE_READ_WRITE, 494);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj3, Object obj4) {
                    m111179b((Composer) obj3, ((Number) obj4).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), null, null, null, false, null, null, null, false, 0, 0, null, null, textFieldColorsM13126e3, composerMo14944y, 905970096, 0, 0, 4193528);
            SpacersKt.m111133e(16, composerMo14944y, 6);
            Modifier modifierM5450C3 = SizeKt.m5450C(SizeKt.m5462h(companion11, 0.0f, 1, null), null, false, 3, null);
            composerMo14944y.mo14936q(-1795460624);
            boolean zMo14911N3 = composerMo14944y.mo14911N(state) | composerMo14944y.mo14911N(languageString);
            if ((i7 & 7168) == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z9 = zMo14911N3 | z2;
            if ((57344 & i7) == 16384) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z10 = z9 | z3;
            if ((i7 & 896) == 256) {
                z4 = true;
            } else {
                z4 = false;
            }
            zMo14935p2 = z10 | z4 | composerMo14944y.mo14935p(mutableState2);
            objMo14909L4 = composerMo14944y.mo14909L();
            if (zMo14935p2) {
                composer2 = composerMo14944y;
                Function1 function4 = new Function1() { // from class: com.kursx.smartbook.ui.picker.language.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return LanguagePickerContentKt.m111173m(state, mutableState, languageString, onItemSelected, onItemLongClick, onDismiss, mutableState2, (LazyListScope) obj3);
                    }
                };
                composer2.mo14902E(function4);
                objMo14909L4 = function4;
            } else {
                composer2 = composerMo14944y;
                Function1 function5 = new Function1() { // from class: com.kursx.smartbook.ui.picker.language.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return LanguagePickerContentKt.m111173m(state, mutableState, languageString, onItemSelected, onItemLongClick, onDismiss, mutableState2, (LazyListScope) obj3);
                    }
                };
                composer2.mo14902E(function5);
                objMo14909L4 = function5;
            }
            composer2.mo14933n();
            composer3 = composer2;
            LazyDslKt.m5702b(modifierM5450C3, null, null, false, null, null, null, false, (Function1) objMo14909L4, composer3, 6, 254);
            composer3.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier7;
        }
        scopeUpdateScopeMo14898A = composer3.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.picker.language.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return LanguagePickerContentKt.m111175o(languageString, state, onDismiss, onItemSelected, onItemLongClick, modifier4, i3, i4, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: l */
    private static final TextFieldValue m111172l(MutableState mutableState) {
        return (TextFieldValue) mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final Unit m111173m(LanguagePickerState languagePickerState, MutableState mutableState, final LanguageString languageString, final Function1 function1, final Function1 function2, final Function0 function0, MutableState mutableState2, LazyListScope LazyColumn) {
        Intrinsics.m151744j(LazyColumn, "$this$LazyColumn");
        if (m111172l(mutableState).m23114i().length() == 0 && !languagePickerState.getLastUsedLanguages().isEmpty()) {
            final List lastUsedLanguages = languagePickerState.getLastUsedLanguages();
            final C16125x67d0d958 c16125x67d0d958 = new Function1() { // from class: com.kursx.smartbook.ui.picker.language.LanguagePickerContentKt$LanguagePickerContent$lambda$13$lambda$12$lambda$11$$inlined$items$default$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Void invoke(Object obj) {
                    return null;
                }
            };
            LazyColumn.mo5750c(lastUsedLanguages.size(), null, new Function1<Integer, Object>() { // from class: com.kursx.smartbook.ui.picker.language.LanguagePickerContentKt$LanguagePickerContent$lambda$13$lambda$12$lambda$11$$inlined$items$default$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final Object m111183b(int i3) {
                    return c16125x67d0d958.invoke(lastUsedLanguages.get(i3));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return m111183b(((Number) obj).intValue());
                }
            }, ComposableLambdaKt.m16514c(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.picker.language.LanguagePickerContentKt$LanguagePickerContent$lambda$13$lambda$12$lambda$11$$inlined$items$default$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                /* JADX INFO: renamed from: b */
                public final void m111184b(LazyItemScope lazyItemScope, int i3, Composer composer, int i4) {
                    int i5;
                    if ((i4 & 6) == 0) {
                        i5 = (composer.mo14935p(lazyItemScope) ? 4 : 2) | i4;
                    } else {
                        i5 = i4;
                    }
                    if ((i4 & 48) == 0) {
                        i5 |= composer.mo14940u(i3) ? 32 : 16;
                    }
                    if ((i5 & 147) == 146 && composer.mo14921b()) {
                        composer.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-632812321, i5, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                    }
                    String str = (String) lastUsedLanguages.get(i3);
                    composer.mo14936q(177251950);
                    LanguagePickerContentKt.m111167g(str, languageString, function1, function2, function0, null, composer, 0, 32);
                    composer.mo14933n();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function4
                /* JADX INFO: renamed from: z */
                public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
                    m111184b((LazyItemScope) obj, ((Number) obj2).intValue(), (Composer) obj3, ((Number) obj4).intValue());
                    return Unit.f175455a;
                }
            }));
            LazyListScope.CC.m5831a(LazyColumn, null, null, ComposableSingletons$LanguagePickerContentKt.f121519a.m111151c(), 3, null);
        }
        final List listM111177q = m111177q(mutableState2);
        final C16129x67d0d95c c16129x67d0d95c = new Function1() { // from class: com.kursx.smartbook.ui.picker.language.LanguagePickerContentKt$LanguagePickerContent$lambda$13$lambda$12$lambda$11$$inlined$items$default$5
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Void invoke(Object obj) {
                return null;
            }
        };
        LazyColumn.mo5750c(listM111177q.size(), null, new Function1<Integer, Object>() { // from class: com.kursx.smartbook.ui.picker.language.LanguagePickerContentKt$LanguagePickerContent$lambda$13$lambda$12$lambda$11$$inlined$items$default$7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final Object m111187b(int i3) {
                return c16129x67d0d95c.invoke(listM111177q.get(i3));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m111187b(((Number) obj).intValue());
            }
        }, ComposableLambdaKt.m16514c(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.picker.language.LanguagePickerContentKt$LanguagePickerContent$lambda$13$lambda$12$lambda$11$$inlined$items$default$8
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            /* JADX INFO: renamed from: b */
            public final void m111188b(LazyItemScope lazyItemScope, int i3, Composer composer, int i4) {
                int i5;
                if ((i4 & 6) == 0) {
                    i5 = (composer.mo14935p(lazyItemScope) ? 4 : 2) | i4;
                } else {
                    i5 = i4;
                }
                if ((i4 & 48) == 0) {
                    i5 |= composer.mo14940u(i3) ? 32 : 16;
                }
                if ((i5 & 147) == 146 && composer.mo14921b()) {
                    composer.mo14930k();
                    return;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-632812321, i5, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                }
                String str = (String) listM111177q.get(i3);
                composer.mo14936q(177725971);
                LanguageString languageString2 = languageString;
                Function1 function3 = function1;
                composer.mo14936q(282833867);
                Object objMo14909L = composer.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    objMo14909L = new Function1<String, Unit>() { // from class: com.kursx.smartbook.ui.picker.language.LanguagePickerContentKt$LanguagePickerContent$1$3$1$2$1$1
                        /* JADX INFO: renamed from: b */
                        public final void m111180b(String it) {
                            Intrinsics.m151744j(it, "it");
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m111180b((String) obj);
                            return Unit.f175455a;
                        }
                    };
                    composer.mo14902E(objMo14909L);
                }
                composer.mo14933n();
                LanguagePickerContentKt.m111167g(str, languageString2, function3, (Function1) objMo14909L, function0, null, composer, 3072, 32);
                composer.mo14933n();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            /* JADX INFO: renamed from: z */
            public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
                m111188b((LazyItemScope) obj, ((Number) obj2).intValue(), (Composer) obj3, ((Number) obj4).intValue());
                return Unit.f175455a;
            }
        }));
        LazyListScope.CC.m5831a(LazyColumn, null, null, ComposableSingletons$LanguagePickerContentKt.f121519a.m111152d(), 3, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final Unit m111174n(MutableState mutableState, TextFieldValue it) {
        Intrinsics.m151744j(it, "it");
        m111176p(mutableState, it);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final Unit m111175o(LanguageString languageString, LanguagePickerState languagePickerState, Function0 function0, Function1 function1, Function1 function2, Modifier modifier, int i3, int i4, Composer composer, int i5) {
        m111171k(languageString, languagePickerState, function0, function1, function2, modifier, composer, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: p */
    private static final void m111176p(MutableState mutableState, TextFieldValue textFieldValue) {
        mutableState.setValue(textFieldValue);
    }

    /* JADX INFO: renamed from: q */
    private static final List m111177q(MutableState mutableState) {
        return (List) mutableState.getValue();
    }
}
