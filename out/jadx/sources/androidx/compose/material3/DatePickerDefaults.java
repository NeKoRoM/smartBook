package androidx.compose.material3;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpecKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.TargetedFlingBehavior;
import androidx.compose.foundation.gestures.snapping.LazyListSnapLayoutInfoProviderKt;
import androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt;
import androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material3.internal.Strings;
import androidx.compose.material3.internal.Strings_androidKt;
import androidx.compose.material3.tokens.DatePickerModalTokens;
import androidx.compose.material3.tokens.DividerTokens;
import androidx.compose.material3.tokens.ElevationTokens;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.semantics.LiveRegionMode;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Stable;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes6.dex */
@ExperimentalMaterial3Api
@Metadata(m150670d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ$\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J6\u0010\u0018\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010 \u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u001a2\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0001¢\u0006\u0004\b \u0010!R\u0017\u0010&\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b\u0013\u0010#\u001a\u0004\b$\u0010%R\u001d\u0010+\u001a\u00020'8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010(\u001a\u0004\b)\u0010*R\u0017\u00100\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b\f\u0010-\u001a\u0004\b.\u0010/R\u0018\u00104\u001a\u00020\u0004*\u0002018AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u0011\u00108\u001a\u0002058G¢\u0006\u0006\u001a\u0004\b6\u00107\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00069"}, m150671d2 = {"Landroidx/compose/material3/DatePickerDefaults;", "", "<init>", "()V", "Landroidx/compose/material3/DatePickerColors;", "c", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/DatePickerColors;", "", "yearSelectionSkeleton", "selectedDateSkeleton", "selectedDateDescriptionSkeleton", "Landroidx/compose/material3/DatePickerFormatter;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroidx/compose/material3/DatePickerFormatter;", "Landroidx/compose/material3/DisplayMode;", "displayMode", "Landroidx/compose/ui/Modifier;", "modifier", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ILandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "", "selectedDateMillis", "dateFormatter", "a", "(Ljava/lang/Long;ILandroidx/compose/material3/DatePickerFormatter;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/foundation/lazy/LazyListState;", "lazyListState", "Landroidx/compose/animation/core/DecayAnimationSpec;", "", "decayAnimationSpec", "Landroidx/compose/foundation/gestures/FlingBehavior;", "i", "(Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/animation/core/DecayAnimationSpec;Landroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/gestures/FlingBehavior;", "Lkotlin/ranges/IntRange;", "Lkotlin/ranges/IntRange;", "getYearRange", "()Lkotlin/ranges/IntRange;", "YearRange", "Landroidx/compose/ui/unit/Dp;", "F", "h", "()F", "TonalElevation", "Landroidx/compose/material3/SelectableDates;", "Landroidx/compose/material3/SelectableDates;", "getAllDates", "()Landroidx/compose/material3/SelectableDates;", "AllDates", "Landroidx/compose/material3/ColorScheme;", "f", "(Landroidx/compose/material3/ColorScheme;Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/DatePickerColors;", "defaultDatePickerColors", "Landroidx/compose/ui/graphics/Shape;", "g", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "shape", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Stable
@SourceDebugExtension
public final class DatePickerDefaults {

    /* JADX INFO: renamed from: a */
    public static final DatePickerDefaults f17179a = new DatePickerDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final IntRange YearRange = new IntRange(1900, 2100);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final float TonalElevation = ElevationTokens.f23024a.m14164a();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final SelectableDates AllDates = new SelectableDates() { // from class: androidx.compose.material3.DatePickerDefaults$AllDates$1
        @Override // androidx.compose.material3.SelectableDates
        /* JADX INFO: renamed from: a */
        public /* synthetic */ boolean mo11406a(long j3) {
            return AbstractC1317h.m13625a(this, j3);
        }

        @Override // androidx.compose.material3.SelectableDates
        /* JADX INFO: renamed from: b */
        public /* synthetic */ boolean mo11407b(int i3) {
            return AbstractC1317h.m13626b(this, i3);
        }
    };

    private DatePickerDefaults() {
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ DatePickerFormatter m11397e(DatePickerDefaults datePickerDefaults, String str, String str2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = "yMMMM";
        }
        if ((i3 & 2) != 0) {
            str2 = "yMMMd";
        }
        if ((i3 & 4) != 0) {
            str3 = "yMMMMEEEEd";
        }
        return datePickerDefaults.m11401d(str, str2, str3);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0094  */
    /* JADX WARN: Code duplicated, block: B:55:0x0098  */
    /* JADX WARN: Code duplicated, block: B:58:0x009f  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:67:0x0105  */
    /* JADX WARN: Code duplicated, block: B:70:0x011a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0126  */
    /* JADX WARN: Code duplicated, block: B:73:0x013c  */
    /* JADX WARN: Code duplicated, block: B:75:0x0146  */
    /* JADX WARN: Code duplicated, block: B:76:0x015c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0175  */
    /* JADX WARN: Code duplicated, block: B:80:0x018b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0195  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:86:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:88:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:91:0x021a  */
    /* JADX WARN: Code duplicated, block: B:95:0x0224  */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final void m11398a(final Long l2, final int i3, final DatePickerFormatter datePickerFormatter, Modifier modifier, Composer composer, final int i4, final int i5) {
        int i6;
        Modifier modifier2;
        Modifier modifier3;
        String strM13623a;
        String strMo11421b;
        String strM13855a;
        DisplayMode.Companion companion;
        final String str;
        boolean zMo14935p;
        Object objMo14909L;
        Composer composer2;
        final Modifier modifier4;
        DisplayMode.Companion companion2;
        DisplayMode.Companion companion3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(1502835813);
        if ((i5 & 1) != 0) {
            i6 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i6 = (composerMo14944y.mo14935p(l2) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i5 & 2) != 0) {
            i6 |= 48;
        } else if ((i4 & 48) == 0) {
            i6 |= composerMo14944y.mo14940u(i3) ? 32 : 16;
        }
        if ((i5 & 4) != 0) {
            i6 |= 384;
        } else if ((i4 & 384) == 0) {
            i6 |= (i4 & 512) == 0 ? composerMo14944y.mo14935p(datePickerFormatter) : composerMo14944y.mo14911N(datePickerFormatter) ? 256 : 128;
        }
        int i7 = i5 & 8;
        if (i7 == 0) {
            if ((i4 & 3072) == 0) {
                modifier2 = modifier;
                i6 |= composerMo14944y.mo14935p(modifier2) ? C13781a.f101803n : 1024;
            }
            if ((i6 & 1171) == 1170 || !composerMo14944y.mo14921b()) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1502835813, i6, -1, "androidx.compose.material3.DatePickerDefaults.DatePickerHeadline (DatePicker.kt:650)");
                }
                Locale localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
                strM13623a = AbstractC1314e.m13623a(datePickerFormatter, l2, localeM10987a, false, 4, null);
                strMo11421b = datePickerFormatter.mo11421b(l2, localeM10987a, true);
                composerMo14944y.mo14936q(1148829161);
                strM13855a = "";
                if (strMo11421b == null) {
                    companion3 = DisplayMode.INSTANCE;
                    if (DisplayMode.m11628f(i3, companion3.m11633b())) {
                        composerMo14944y.mo14936q(1148836960);
                        Strings.Companion companion4 = Strings.INSTANCE;
                        strMo11421b = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19642q), composerMo14944y, 0);
                        composerMo14944y.mo14933n();
                    } else if (DisplayMode.m11628f(i3, companion3.m11632a())) {
                        composerMo14944y.mo14936q(1148839931);
                        Strings.Companion companion5 = Strings.INSTANCE;
                        strMo11421b = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19637l), composerMo14944y, 0);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1254372529);
                        composerMo14944y.mo14933n();
                        strMo11421b = "";
                    }
                }
                composerMo14944y.mo14933n();
                composerMo14944y.mo14936q(1148844497);
                if (strM13623a == null) {
                    companion2 = DisplayMode.INSTANCE;
                    if (DisplayMode.m11628f(i3, companion2.m11633b())) {
                        composerMo14944y.mo14936q(1148847346);
                        Strings.Companion companion6 = Strings.INSTANCE;
                        strM13623a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19639n), composerMo14944y, 0);
                        composerMo14944y.mo14933n();
                    } else if (DisplayMode.m11628f(i3, companion2.m11632a())) {
                        composerMo14944y.mo14936q(1148849873);
                        Strings.Companion companion7 = Strings.INSTANCE;
                        strM13623a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19631f), composerMo14944y, 0);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1254671121);
                        composerMo14944y.mo14933n();
                        strM13623a = "";
                    }
                }
                composerMo14944y.mo14933n();
                companion = DisplayMode.INSTANCE;
                if (DisplayMode.m11628f(i3, companion.m11633b())) {
                    composerMo14944y.mo14936q(1148856029);
                    Strings.Companion companion8 = Strings.INSTANCE;
                    strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19640o), composerMo14944y, 0);
                    composerMo14944y.mo14933n();
                } else if (DisplayMode.m11628f(i3, companion.m11632a())) {
                    composerMo14944y.mo14936q(1148858780);
                    Strings.Companion companion9 = Strings.INSTANCE;
                    strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19632g), composerMo14944y, 0);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(1254953841);
                    composerMo14944y.mo14933n();
                }
                str = String.format(strM13855a, Arrays.copyOf(new Object[]{strMo11421b}, 1));
                Intrinsics.m151743i(str, "format(this, *args)");
                zMo14935p = composerMo14944y.mo14935p(str);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                    objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DatePickerDefaults$DatePickerHeadline$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11408b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21887g0(semanticsPropertyReceiver, LiveRegionMode.INSTANCE.m21674b());
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m11408b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Modifier modifierM21748d = SemanticsModifierKt.m21748d(modifier3, false, (Function1) objMo14909L, 1, null);
                Modifier modifier5 = modifier3;
                composer2 = composerMo14944y;
                TextKt.m13179c(strM13623a, modifierM21748d, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, composer2, 0, 3072, 122876);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier5;
            } else {
                composerMo14944y.mo14930k();
                modifier4 = modifier2;
                composer2 = composerMo14944y;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerDefaults$DatePickerHeadline$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11409b(Composer composer3, int i8) {
                        this.f17184g.m11398a(l2, i3, datePickerFormatter, modifier4, composer3, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11409b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 3072;
        modifier2 = modifier;
        if ((i6 & 1171) == 1170) {
            if (i7 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1502835813, i6, -1, "androidx.compose.material3.DatePickerDefaults.DatePickerHeadline (DatePicker.kt:650)");
            }
            Locale localeM10987a2 = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
            strM13623a = AbstractC1314e.m13623a(datePickerFormatter, l2, localeM10987a2, false, 4, null);
            strMo11421b = datePickerFormatter.mo11421b(l2, localeM10987a2, true);
            composerMo14944y.mo14936q(1148829161);
            strM13855a = "";
            if (strMo11421b == null) {
                companion3 = DisplayMode.INSTANCE;
                if (DisplayMode.m11628f(i3, companion3.m11633b())) {
                    composerMo14944y.mo14936q(1148836960);
                    Strings.Companion companion10 = Strings.INSTANCE;
                    strMo11421b = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19642q), composerMo14944y, 0);
                    composerMo14944y.mo14933n();
                } else if (DisplayMode.m11628f(i3, companion3.m11632a())) {
                    composerMo14944y.mo14936q(1148839931);
                    Strings.Companion companion11 = Strings.INSTANCE;
                    strMo11421b = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19637l), composerMo14944y, 0);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(1254372529);
                    composerMo14944y.mo14933n();
                    strMo11421b = "";
                }
            }
            composerMo14944y.mo14933n();
            composerMo14944y.mo14936q(1148844497);
            if (strM13623a == null) {
                companion2 = DisplayMode.INSTANCE;
                if (DisplayMode.m11628f(i3, companion2.m11633b())) {
                    composerMo14944y.mo14936q(1148847346);
                    Strings.Companion companion12 = Strings.INSTANCE;
                    strM13623a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19639n), composerMo14944y, 0);
                    composerMo14944y.mo14933n();
                } else if (DisplayMode.m11628f(i3, companion2.m11632a())) {
                    composerMo14944y.mo14936q(1148849873);
                    Strings.Companion companion13 = Strings.INSTANCE;
                    strM13623a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19631f), composerMo14944y, 0);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(1254671121);
                    composerMo14944y.mo14933n();
                    strM13623a = "";
                }
            }
            composerMo14944y.mo14933n();
            companion = DisplayMode.INSTANCE;
            if (DisplayMode.m11628f(i3, companion.m11633b())) {
                composerMo14944y.mo14936q(1148856029);
                Strings.Companion companion14 = Strings.INSTANCE;
                strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19640o), composerMo14944y, 0);
                composerMo14944y.mo14933n();
            } else if (DisplayMode.m11628f(i3, companion.m11632a())) {
                composerMo14944y.mo14936q(1148858780);
                Strings.Companion companion15 = Strings.INSTANCE;
                strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19632g), composerMo14944y, 0);
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(1254953841);
                composerMo14944y.mo14933n();
            }
            str = String.format(strM13855a, Arrays.copyOf(new Object[]{strMo11421b}, 1));
            Intrinsics.m151743i(str, "format(this, *args)");
            zMo14935p = composerMo14944y.mo14935p(str);
            objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DatePickerDefaults$DatePickerHeadline$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11408b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21887g0(semanticsPropertyReceiver, LiveRegionMode.INSTANCE.m21674b());
                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m11408b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DatePickerDefaults$DatePickerHeadline$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11408b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21887g0(semanticsPropertyReceiver, LiveRegionMode.INSTANCE.m21674b());
                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m11408b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            Modifier modifierM21748d2 = SemanticsModifierKt.m21748d(modifier3, false, (Function1) objMo14909L, 1, null);
            Modifier modifier6 = modifier3;
            composer2 = composerMo14944y;
            TextKt.m13179c(strM13623a, modifierM21748d2, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, composer2, 0, 3072, 122876);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier6;
        } else {
            if (i7 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1502835813, i6, -1, "androidx.compose.material3.DatePickerDefaults.DatePickerHeadline (DatePicker.kt:650)");
            }
            Locale localeM10987a3 = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
            strM13623a = AbstractC1314e.m13623a(datePickerFormatter, l2, localeM10987a3, false, 4, null);
            strMo11421b = datePickerFormatter.mo11421b(l2, localeM10987a3, true);
            composerMo14944y.mo14936q(1148829161);
            strM13855a = "";
            if (strMo11421b == null) {
                companion3 = DisplayMode.INSTANCE;
                if (DisplayMode.m11628f(i3, companion3.m11633b())) {
                    composerMo14944y.mo14936q(1148836960);
                    Strings.Companion companion16 = Strings.INSTANCE;
                    strMo11421b = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19642q), composerMo14944y, 0);
                    composerMo14944y.mo14933n();
                } else if (DisplayMode.m11628f(i3, companion3.m11632a())) {
                    composerMo14944y.mo14936q(1148839931);
                    Strings.Companion companion17 = Strings.INSTANCE;
                    strMo11421b = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19637l), composerMo14944y, 0);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(1254372529);
                    composerMo14944y.mo14933n();
                    strMo11421b = "";
                }
            }
            composerMo14944y.mo14933n();
            composerMo14944y.mo14936q(1148844497);
            if (strM13623a == null) {
                companion2 = DisplayMode.INSTANCE;
                if (DisplayMode.m11628f(i3, companion2.m11633b())) {
                    composerMo14944y.mo14936q(1148847346);
                    Strings.Companion companion18 = Strings.INSTANCE;
                    strM13623a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19639n), composerMo14944y, 0);
                    composerMo14944y.mo14933n();
                } else if (DisplayMode.m11628f(i3, companion2.m11632a())) {
                    composerMo14944y.mo14936q(1148849873);
                    Strings.Companion companion19 = Strings.INSTANCE;
                    strM13623a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19631f), composerMo14944y, 0);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(1254671121);
                    composerMo14944y.mo14933n();
                    strM13623a = "";
                }
            }
            composerMo14944y.mo14933n();
            companion = DisplayMode.INSTANCE;
            if (DisplayMode.m11628f(i3, companion.m11633b())) {
                composerMo14944y.mo14936q(1148856029);
                Strings.Companion companion110 = Strings.INSTANCE;
                strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19640o), composerMo14944y, 0);
                composerMo14944y.mo14933n();
            } else if (DisplayMode.m11628f(i3, companion.m11632a())) {
                composerMo14944y.mo14936q(1148858780);
                Strings.Companion companion111 = Strings.INSTANCE;
                strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19632g), composerMo14944y, 0);
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(1254953841);
                composerMo14944y.mo14933n();
            }
            str = String.format(strM13855a, Arrays.copyOf(new Object[]{strMo11421b}, 1));
            Intrinsics.m151743i(str, "format(this, *args)");
            zMo14935p = composerMo14944y.mo14935p(str);
            objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DatePickerDefaults$DatePickerHeadline$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11408b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21887g0(semanticsPropertyReceiver, LiveRegionMode.INSTANCE.m21674b());
                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m11408b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DatePickerDefaults$DatePickerHeadline$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11408b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21887g0(semanticsPropertyReceiver, LiveRegionMode.INSTANCE.m21674b());
                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m11408b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            Modifier modifierM21748d3 = SemanticsModifierKt.m21748d(modifier3, false, (Function1) objMo14909L, 1, null);
            Modifier modifier7 = modifier3;
            composer2 = composerMo14944y;
            TextKt.m13179c(strM13623a, modifierM21748d3, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, composer2, 0, 3072, 122876);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier7;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerDefaults$DatePickerHeadline$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11409b(Composer composer3, int i8) {
                    this.f17184g.m11398a(l2, i3, datePickerFormatter, modifier4, composer3, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11409b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x005b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x0075  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:46:0x0109  */
    /* JADX WARN: Code duplicated, block: B:50:0x0113  */
    /* JADX WARN: Code duplicated, block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public final void m11399b(final int i3, Modifier modifier, Composer composer, final int i4, final int i5) {
        int i6;
        Modifier modifier2;
        int i7;
        Modifier modifier3;
        DisplayMode.Companion companion;
        Composer composer2;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(327413563);
        if ((i5 & 1) != 0) {
            i6 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i6 = i4 | (composerMo14944y.mo14940u(i3) ? 4 : 2);
        } else {
            i6 = i4;
        }
        int i8 = i5 & 2;
        if (i8 == 0) {
            if ((i4 & 48) == 0) {
                modifier2 = modifier;
                i6 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            i7 = i6;
            if ((i7 & 19) == 18 || !composerMo14944y.mo14921b()) {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(327413563, i7, -1, "androidx.compose.material3.DatePickerDefaults.DatePickerTitle (DatePicker.kt:625)");
                }
                companion = DisplayMode.INSTANCE;
                if (DisplayMode.m11628f(i3, companion.m11633b())) {
                    composerMo14944y.mo14936q(406433164);
                    Strings.Companion companion2 = Strings.INSTANCE;
                    composer2 = composerMo14944y;
                    TextKt.m13179c(Strings_androidKt.m13855a(Strings.m13850a(R.string.f19651z), composerMo14944y, 0), modifier3, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 0, 131068);
                    composer2.mo14933n();
                } else if (DisplayMode.m11628f(i3, companion.m11632a())) {
                    composerMo14944y.mo14936q(406437227);
                    Strings.Companion companion3 = Strings.INSTANCE;
                    composer2 = composerMo14944y;
                    TextKt.m13179c(Strings_androidKt.m13855a(Strings.m13850a(R.string.f19638m), composerMo14944y, 0), modifier3, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 0, 131068);
                    composer2.mo14933n();
                } else {
                    composer2 = composerMo14944y;
                    composer2.mo14936q(-285264893);
                    composer2.mo14933n();
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
            } else {
                composerMo14944y.mo14930k();
                composer2 = composerMo14944y;
                modifier4 = modifier2;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerDefaults$DatePickerTitle$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11410b(Composer composer3, int i9) {
                        this.f17191g.m11399b(i3, modifier4, composer3, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11410b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 48;
        modifier2 = modifier;
        i7 = i6;
        if ((i7 & 19) == 18) {
            if (i8 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(327413563, i7, -1, "androidx.compose.material3.DatePickerDefaults.DatePickerTitle (DatePicker.kt:625)");
            }
            companion = DisplayMode.INSTANCE;
            if (DisplayMode.m11628f(i3, companion.m11633b())) {
                composerMo14944y.mo14936q(406433164);
                Strings.Companion companion4 = Strings.INSTANCE;
                composer2 = composerMo14944y;
                TextKt.m13179c(Strings_androidKt.m13855a(Strings.m13850a(R.string.f19651z), composerMo14944y, 0), modifier3, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 0, 131068);
                composer2.mo14933n();
            } else if (DisplayMode.m11628f(i3, companion.m11632a())) {
                composerMo14944y.mo14936q(406437227);
                Strings.Companion companion5 = Strings.INSTANCE;
                composer2 = composerMo14944y;
                TextKt.m13179c(Strings_androidKt.m13855a(Strings.m13850a(R.string.f19638m), composerMo14944y, 0), modifier3, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 0, 131068);
                composer2.mo14933n();
            } else {
                composer2 = composerMo14944y;
                composer2.mo14936q(-285264893);
                composer2.mo14933n();
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
        } else {
            if (i8 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(327413563, i7, -1, "androidx.compose.material3.DatePickerDefaults.DatePickerTitle (DatePicker.kt:625)");
            }
            companion = DisplayMode.INSTANCE;
            if (DisplayMode.m11628f(i3, companion.m11633b())) {
                composerMo14944y.mo14936q(406433164);
                Strings.Companion companion6 = Strings.INSTANCE;
                composer2 = composerMo14944y;
                TextKt.m13179c(Strings_androidKt.m13855a(Strings.m13850a(R.string.f19651z), composerMo14944y, 0), modifier3, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 0, 131068);
                composer2.mo14933n();
            } else if (DisplayMode.m11628f(i3, companion.m11632a())) {
                composerMo14944y.mo14936q(406437227);
                Strings.Companion companion7 = Strings.INSTANCE;
                composer2 = composerMo14944y;
                TextKt.m13179c(Strings_androidKt.m13855a(Strings.m13850a(R.string.f19638m), composerMo14944y, 0), modifier3, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 0, 131068);
                composer2.mo14933n();
            } else {
                composer2 = composerMo14944y;
                composer2.mo14936q(-285264893);
                composer2.mo14933n();
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerDefaults$DatePickerTitle$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11410b(Composer composer3, int i9) {
                    this.f17191g.m11399b(i3, modifier4, composer3, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11410b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    public final DatePickerColors m11400c(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-275219611, i3, -1, "androidx.compose.material3.DatePickerDefaults.colors (DatePicker.kt:428)");
        }
        DatePickerColors datePickerColorsM11402f = m11402f(MaterialTheme.f18408a.m12007a(composer, 6), composer, (i3 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return datePickerColorsM11402f;
    }

    /* JADX INFO: renamed from: d */
    public final DatePickerFormatter m11401d(String yearSelectionSkeleton, String selectedDateSkeleton, String selectedDateDescriptionSkeleton) {
        return new DatePickerFormatterImpl(yearSelectionSkeleton, selectedDateSkeleton, selectedDateDescriptionSkeleton);
    }

    /* JADX INFO: renamed from: f */
    public final DatePickerColors m11402f(ColorScheme colorScheme, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1180555308, i3, -1, "androidx.compose.material3.DatePickerDefaults.<get-defaultDatePickerColors> (DatePicker.kt:527)");
        }
        DatePickerColors defaultDatePickerColorsCached = colorScheme.getDefaultDatePickerColorsCached();
        composer.mo14936q(-653687021);
        if (defaultDatePickerColorsCached == null) {
            DatePickerModalTokens datePickerModalTokens = DatePickerModalTokens.f22940a;
            defaultDatePickerColorsCached = new DatePickerColors(ColorSchemeKt.m11249e(colorScheme, datePickerModalTokens.m14105a()), ColorSchemeKt.m11249e(colorScheme, datePickerModalTokens.m14122r()), ColorSchemeKt.m11249e(colorScheme, datePickerModalTokens.m14120p()), ColorSchemeKt.m11249e(colorScheme, datePickerModalTokens.m14103G()), ColorSchemeKt.m11249e(colorScheme, datePickerModalTokens.m14127w()), colorScheme.getOnSurfaceVariant(), ColorSchemeKt.m11249e(colorScheme, datePickerModalTokens.m14102F()), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, datePickerModalTokens.m14102F()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.m11249e(colorScheme, datePickerModalTokens.m14117m()), ColorSchemeKt.m11249e(colorScheme, datePickerModalTokens.m14100D()), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, datePickerModalTokens.m14100D()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.m11249e(colorScheme, datePickerModalTokens.m14099C()), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, datePickerModalTokens.m14099C()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.m11249e(colorScheme, datePickerModalTokens.m14118n()), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, datePickerModalTokens.m14118n()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.m11249e(colorScheme, datePickerModalTokens.m14112h()), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, datePickerModalTokens.m14112h()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.m11249e(colorScheme, datePickerModalTokens.m14111g()), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, datePickerModalTokens.m14111g()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.m11249e(colorScheme, datePickerModalTokens.m14117m()), ColorSchemeKt.m11249e(colorScheme, datePickerModalTokens.m14115k()), ColorSchemeKt.m11249e(colorScheme, datePickerModalTokens.m14124t()), ColorSchemeKt.m11249e(colorScheme, datePickerModalTokens.m14129y()), ColorSchemeKt.m11249e(colorScheme, DividerTokens.f22981a.m14140a()), OutlinedTextFieldDefaults.f19197a.m12342h(colorScheme, composer, (i3 & 14) | 48), null);
            colorScheme.m11135D0(defaultDatePickerColorsCached);
        }
        composer.mo14933n();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return defaultDatePickerColorsCached;
    }

    /* JADX INFO: renamed from: g */
    public final Shape m11403g(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(700927667, i3, -1, "androidx.compose.material3.DatePickerDefaults.<get-shape> (DatePicker.kt:730)");
        }
        Shape shapeM12687e = ShapesKt.m12687e(DatePickerModalTokens.f22940a.m14107c(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return shapeM12687e;
    }

    /* JADX INFO: renamed from: h */
    public final float m11404h() {
        return TonalElevation;
    }

    /* JADX INFO: renamed from: i */
    public final FlingBehavior m11405i(LazyListState lazyListState, DecayAnimationSpec decayAnimationSpec, Composer composer, int i3, int i4) {
        if ((i4 & 2) != 0) {
            decayAnimationSpec = DecayAnimationSpecKt.m3343c(0.0f, 0.0f, 3, null);
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-2036003494, i3, -1, "androidx.compose.material3.DatePickerDefaults.rememberSnapFlingBehavior (DatePicker.kt:703)");
        }
        boolean zMo14935p = ((((i3 & 14) ^ 6) > 4 && composer.mo14935p(lazyListState)) || (i3 & 6) == 4) | composer.mo14935p(decayAnimationSpec);
        Object objMo14909L = composer.mo14909L();
        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
            final SnapLayoutInfoProvider snapLayoutInfoProviderM4909b = LazyListSnapLayoutInfoProviderKt.m4909b(lazyListState, null, 2, null);
            objMo14909L = SnapFlingBehaviorKt.m4949o(new SnapLayoutInfoProvider() { // from class: androidx.compose.material3.DatePickerDefaults$rememberSnapFlingBehavior$1$snapLayoutInfoProvider$1
                @Override // androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
                /* JADX INFO: renamed from: a */
                public float mo4906a(float velocity) {
                    return snapLayoutInfoProviderM4909b.mo4906a(velocity);
                }

                @Override // androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
                /* JADX INFO: renamed from: b */
                public float mo4907b(float velocity, float decayOffset) {
                    return 0.0f;
                }
            }, decayAnimationSpec, AnimationSpecKt.m3256l(0.0f, 400.0f, null, 5, null));
            composer.mo14902E(objMo14909L);
        }
        TargetedFlingBehavior targetedFlingBehavior = (TargetedFlingBehavior) objMo14909L;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return targetedFlingBehavior;
    }
}
