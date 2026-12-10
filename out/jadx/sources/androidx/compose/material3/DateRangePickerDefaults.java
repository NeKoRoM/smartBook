package androidx.compose.material3;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.material3.internal.Strings;
import androidx.compose.material3.internal.Strings_androidKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.semantics.LiveRegionMode;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.util.Locale;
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
@ExperimentalMaterial3Api
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0087\u0001\u0010\u0016\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0011\u0010\u0013\u001a\r\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0002\b\u00122\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0002\b\u00122\u0011\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0002\b\u0012H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J$\u0010\u0018\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J@\u0010\u001a\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, m150671d2 = {"Landroidx/compose/material3/DateRangePickerDefaults;", "", "<init>", "()V", "", "selectedStartDateMillis", "selectedEndDateMillis", "Landroidx/compose/material3/DisplayMode;", "displayMode", "Landroidx/compose/material3/DatePickerFormatter;", "dateFormatter", "Landroidx/compose/ui/Modifier;", "modifier", "", "startDateText", "endDateText", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "startDatePlaceholder", "endDatePlaceholder", "datesDelimiter", "a", "(Ljava/lang/Long;Ljava/lang/Long;ILandroidx/compose/material3/DatePickerFormatter;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "c", "(ILandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Long;Ljava/lang/Long;ILandroidx/compose/material3/DatePickerFormatter;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Stable
@SourceDebugExtension
public final class DateRangePickerDefaults {

    /* JADX INFO: renamed from: a */
    public static final DateRangePickerDefaults f17567a = new DateRangePickerDefaults();

    private DateRangePickerDefaults() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m11548a(final Long l2, final Long l3, final int i3, final DatePickerFormatter datePickerFormatter, final Modifier modifier, final String str, final String str2, final Function2 function2, final Function2 function3, final Function2 function4, Composer composer, final int i4, final int i5) {
        int i6;
        Composer composer2;
        Composer composerMo14944y = composer.mo14944y(-820363420);
        if ((i4 & 6) == 0) {
            i6 = (composerMo14944y.mo14935p(l2) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= composerMo14944y.mo14935p(l3) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= composerMo14944y.mo14940u(i3) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= (i4 & 4096) == 0 ? composerMo14944y.mo14935p(datePickerFormatter) : composerMo14944y.mo14911N(datePickerFormatter) ? C13781a.f101803n : 1024;
        }
        if ((i4 & 24576) == 0) {
            i6 |= composerMo14944y.mo14935p(modifier) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i4) == 0) {
            i6 |= composerMo14944y.mo14935p(str) ? 131072 : 65536;
        }
        if ((1572864 & i4) == 0) {
            i6 |= composerMo14944y.mo14935p(str2) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((12582912 & i4) == 0) {
            i6 |= composerMo14944y.mo14911N(function2) ? 8388608 : 4194304;
        }
        if ((100663296 & i4) == 0) {
            i6 |= composerMo14944y.mo14911N(function3) ? 67108864 : 33554432;
        }
        if ((805306368 & i4) == 0) {
            i6 |= composerMo14944y.mo14911N(function4) ? DriveFile.MODE_WRITE_ONLY : DriveFile.MODE_READ_ONLY;
        }
        if ((306783379 & i6) == 306783378 && (i5 & 1) == 0 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            composer2 = composerMo14944y;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-820363420, i6, i5, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerHeadline (DateRangePicker.kt:415)");
            }
            Locale localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
            int i7 = i6;
            String strM13623a = AbstractC1314e.m13623a(datePickerFormatter, l2, localeM10987a, false, 4, null);
            String strM13623a2 = AbstractC1314e.m13623a(datePickerFormatter, l3, localeM10987a, false, 4, null);
            String strMo11421b = datePickerFormatter.mo11421b(l2, localeM10987a, true);
            composer2 = composerMo14944y;
            composer2.mo14936q(1063152176);
            String strM13855a = "";
            if (strMo11421b == null) {
                DisplayMode.Companion companion = DisplayMode.INSTANCE;
                if (DisplayMode.m11628f(i3, companion.m11633b())) {
                    composer2.mo14936q(1063160130);
                    Strings.Companion companion2 = Strings.INSTANCE;
                    strMo11421b = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19642q), composer2, 0);
                    composer2.mo14933n();
                } else if (DisplayMode.m11628f(i3, companion.m11632a())) {
                    composer2.mo14936q(1063163101);
                    Strings.Companion companion3 = Strings.INSTANCE;
                    strMo11421b = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19637l), composer2, 0);
                    composer2.mo14933n();
                } else {
                    composer2.mo14936q(-1401609201);
                    composer2.mo14933n();
                    strMo11421b = "";
                }
            }
            composer2.mo14933n();
            String strMo11421b2 = datePickerFormatter.mo11421b(l3, localeM10987a, true);
            composer2.mo14936q(1063168270);
            if (strMo11421b2 == null) {
                DisplayMode.Companion companion4 = DisplayMode.INSTANCE;
                if (DisplayMode.m11628f(i3, companion4.m11633b())) {
                    composer2.mo14936q(1063176162);
                    Strings.Companion companion5 = Strings.INSTANCE;
                    strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19642q), composer2, 0);
                    composer2.mo14933n();
                } else if (DisplayMode.m11628f(i3, companion4.m11632a())) {
                    composer2.mo14936q(1063179133);
                    Strings.Companion companion6 = Strings.INSTANCE;
                    strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19637l), composer2, 0);
                    composer2.mo14933n();
                } else {
                    composer2.mo14936q(-1401112209);
                    composer2.mo14933n();
                }
            } else {
                strM13855a = strMo11421b2;
            }
            composer2.mo14933n();
            final String str3 = str + ": " + strMo11421b;
            final String str4 = str2 + ": " + strM13855a;
            boolean zMo14935p = composer2.mo14935p(str3) | composer2.mo14935p(str4);
            Object objMo14909L = composer2.mo14909L();
            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11555b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21887g0(semanticsPropertyReceiver, LiveRegionMode.INSTANCE.m21674b());
                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str3 + ", " + str4);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m11555b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composer2.mo14902E(objMo14909L);
            }
            Modifier modifierM21745a = SemanticsModifierKt.m21745a(modifier, (Function1) objMo14909L);
            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5034o(C1840Dp.m23553h(4)), Alignment.INSTANCE.m16917i(), composer2, 54);
            int iM14891a = ComposablesKt.m14891a(composer2, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM21745a);
            ComposeUiNode.Companion companion7 = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion7.m19969a();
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
            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion7.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion7.m19973e());
            Function2 function2M19970b = companion7.m19970b();
            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion7.m19972d());
            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
            if (strM13623a != null) {
                composer2.mo14936q(303346581);
                TextKt.m13179c(strM13623a, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 131070);
                composer2.mo14933n();
            } else {
                composer2.mo14936q(303414750);
                function2.invoke(composer2, Integer.valueOf((i7 >> 21) & 14));
                composer2.mo14933n();
            }
            function4.invoke(composer2, Integer.valueOf((i7 >> 27) & 14));
            if (strM13623a2 != null) {
                composer2.mo14936q(303539959);
                TextKt.m13179c(strM13623a2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 131070);
                composer2.mo14933n();
            } else {
                composer2.mo14936q(303606144);
                function3.invoke(composer2, Integer.valueOf((i7 >> 24) & 14));
                composer2.mo14933n();
            }
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11556b(Composer composer3, int i8) {
                    this.f17580g.m11548a(l2, l3, i3, datePickerFormatter, modifier, str, str2, function2, function3, function4, composer3, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11556b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:75:0x00db  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:81:0x015c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0167  */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public final void m11550b(final Long l2, final Long l3, final int i3, final DatePickerFormatter datePickerFormatter, Modifier modifier, Composer composer, final int i4, final int i5) {
        int i6;
        Modifier modifier2;
        int i7;
        Modifier modifier3;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-1611069472);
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
            i6 |= composerMo14944y.mo14935p(l3) ? 32 : 16;
        }
        if ((i5 & 4) != 0) {
            i6 |= 384;
        } else if ((i4 & 384) == 0) {
            i6 |= composerMo14944y.mo14940u(i3) ? 256 : 128;
        }
        if ((i5 & 8) != 0) {
            i6 |= 3072;
        } else if ((i4 & 3072) == 0) {
            i6 |= (i4 & 4096) == 0 ? composerMo14944y.mo14935p(datePickerFormatter) : composerMo14944y.mo14911N(datePickerFormatter) ? C13781a.f101803n : 1024;
        }
        int i8 = i5 & 16;
        if (i8 == 0) {
            if ((i4 & 24576) == 0) {
                modifier2 = modifier;
                i6 |= composerMo14944y.mo14935p(modifier2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
            }
            if ((i5 & 32) != 0) {
                i6 |= 196608;
            } else if ((i4 & 196608) == 0) {
                if (composerMo14944y.mo14935p(this)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i6 |= i7;
            }
            if ((74899 & i6) == 74898 || !composerMo14944y.mo14921b()) {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1611069472, i6, -1, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerHeadline (DateRangePicker.kt:362)");
                }
                Strings.Companion companion = Strings.INSTANCE;
                final String strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19605I), composerMo14944y, 0);
                final String strM13855a2 = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19602F), composerMo14944y, 0);
                m11548a(l2, l3, i3, datePickerFormatter, modifier3, strM13855a, strM13855a2, ComposableLambdaKt.m16516e(482821121, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11552b(Composer composer2, int i9) {
                        if ((i9 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(482821121, i9, -1, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerHeadline.<anonymous> (DateRangePicker.kt:373)");
                        }
                        TextKt.m13179c(strM13855a, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 131070);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11552b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), ComposableLambdaKt.m16516e(-1522669758, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11553b(Composer composer2, int i9) {
                        if ((i9 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1522669758, i9, -1, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerHeadline.<anonymous> (DateRangePicker.kt:374)");
                        }
                        TextKt.m13179c(strM13855a2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 131070);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11553b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), ComposableSingletons$DateRangePickerKt.f17032a.m11306a(), composerMo14944y, (i6 & 14) | 918552576 | (i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i6 & 896) | (i6 & 7168) | (57344 & i6), (i6 >> 15) & 14);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
            } else {
                composerMo14944y.mo14930k();
                modifier4 = modifier2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11554b(Composer composer2, int i9) {
                        this.f17570g.m11550b(l2, l3, i3, datePickerFormatter, modifier4, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11554b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 24576;
        modifier2 = modifier;
        if ((i5 & 32) != 0) {
            i6 |= 196608;
        } else if ((i4 & 196608) == 0) {
            if (composerMo14944y.mo14935p(this)) {
                i7 = 131072;
            } else {
                i7 = 65536;
            }
            i6 |= i7;
        }
        if ((74899 & i6) == 74898) {
            if (i8 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1611069472, i6, -1, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerHeadline (DateRangePicker.kt:362)");
            }
            Strings.Companion companion2 = Strings.INSTANCE;
            final String strM13855a3 = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19605I), composerMo14944y, 0);
            final String strM13855a4 = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19602F), composerMo14944y, 0);
            m11548a(l2, l3, i3, datePickerFormatter, modifier3, strM13855a3, strM13855a4, ComposableLambdaKt.m16516e(482821121, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11552b(Composer composer2, int i9) {
                    if ((i9 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(482821121, i9, -1, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerHeadline.<anonymous> (DateRangePicker.kt:373)");
                    }
                    TextKt.m13179c(strM13855a3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 131070);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11552b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), ComposableLambdaKt.m16516e(-1522669758, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11553b(Composer composer2, int i9) {
                    if ((i9 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1522669758, i9, -1, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerHeadline.<anonymous> (DateRangePicker.kt:374)");
                    }
                    TextKt.m13179c(strM13855a4, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 131070);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11553b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), ComposableSingletons$DateRangePickerKt.f17032a.m11306a(), composerMo14944y, (i6 & 14) | 918552576 | (i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i6 & 896) | (i6 & 7168) | (57344 & i6), (i6 >> 15) & 14);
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
                ComposerKt.m15078S(-1611069472, i6, -1, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerHeadline (DateRangePicker.kt:362)");
            }
            Strings.Companion companion3 = Strings.INSTANCE;
            final String strM13855a5 = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19605I), composerMo14944y, 0);
            final String strM13855a6 = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19602F), composerMo14944y, 0);
            m11548a(l2, l3, i3, datePickerFormatter, modifier3, strM13855a5, strM13855a6, ComposableLambdaKt.m16516e(482821121, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11552b(Composer composer2, int i9) {
                    if ((i9 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(482821121, i9, -1, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerHeadline.<anonymous> (DateRangePicker.kt:373)");
                    }
                    TextKt.m13179c(strM13855a5, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 131070);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11552b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), ComposableLambdaKt.m16516e(-1522669758, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11553b(Composer composer2, int i9) {
                    if ((i9 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1522669758, i9, -1, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerHeadline.<anonymous> (DateRangePicker.kt:374)");
                    }
                    TextKt.m13179c(strM13855a6, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 131070);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11553b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), ComposableSingletons$DateRangePickerKt.f17032a.m11306a(), composerMo14944y, (i6 & 14) | 918552576 | (i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i6 & 896) | (i6 & 7168) | (57344 & i6), (i6 >> 15) & 14);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11554b(Composer composer2, int i9) {
                    this.f17570g.m11550b(l2, l3, i3, datePickerFormatter, modifier4, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11554b((Composer) obj, ((Number) obj2).intValue());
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
    /* JADX INFO: renamed from: c */
    public final void m11551c(final int i3, Modifier modifier, Composer composer, final int i4, final int i5) {
        int i6;
        Modifier modifier2;
        int i7;
        Modifier modifier3;
        DisplayMode.Companion companion;
        Composer composer2;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-1412719908);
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
                    ComposerKt.m15078S(-1412719908, i7, -1, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerTitle (DateRangePicker.kt:334)");
                }
                companion = DisplayMode.INSTANCE;
                if (DisplayMode.m11628f(i3, companion.m11633b())) {
                    composerMo14944y.mo14936q(980462952);
                    Strings.Companion companion2 = Strings.INSTANCE;
                    composer2 = composerMo14944y;
                    TextKt.m13179c(Strings_androidKt.m13855a(Strings.m13850a(R.string.f19606J), composerMo14944y, 0), modifier3, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 0, 131068);
                    composer2.mo14933n();
                } else if (DisplayMode.m11628f(i3, companion.m11632a())) {
                    composerMo14944y.mo14936q(980466951);
                    Strings.Companion companion3 = Strings.INSTANCE;
                    composer2 = composerMo14944y;
                    TextKt.m13179c(Strings_androidKt.m13855a(Strings.m13850a(R.string.f19600D), composerMo14944y, 0), modifier3, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 0, 131068);
                    composer2.mo14933n();
                } else {
                    composer2 = composerMo14944y;
                    composer2.mo14936q(329785445);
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
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerTitle$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11557b(Composer composer3, int i9) {
                        this.f17593g.m11551c(i3, modifier4, composer3, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11557b((Composer) obj, ((Number) obj2).intValue());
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
                ComposerKt.m15078S(-1412719908, i7, -1, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerTitle (DateRangePicker.kt:334)");
            }
            companion = DisplayMode.INSTANCE;
            if (DisplayMode.m11628f(i3, companion.m11633b())) {
                composerMo14944y.mo14936q(980462952);
                Strings.Companion companion4 = Strings.INSTANCE;
                composer2 = composerMo14944y;
                TextKt.m13179c(Strings_androidKt.m13855a(Strings.m13850a(R.string.f19606J), composerMo14944y, 0), modifier3, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 0, 131068);
                composer2.mo14933n();
            } else if (DisplayMode.m11628f(i3, companion.m11632a())) {
                composerMo14944y.mo14936q(980466951);
                Strings.Companion companion5 = Strings.INSTANCE;
                composer2 = composerMo14944y;
                TextKt.m13179c(Strings_androidKt.m13855a(Strings.m13850a(R.string.f19600D), composerMo14944y, 0), modifier3, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 0, 131068);
                composer2.mo14933n();
            } else {
                composer2 = composerMo14944y;
                composer2.mo14936q(329785445);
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
                ComposerKt.m15078S(-1412719908, i7, -1, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerTitle (DateRangePicker.kt:334)");
            }
            companion = DisplayMode.INSTANCE;
            if (DisplayMode.m11628f(i3, companion.m11633b())) {
                composerMo14944y.mo14936q(980462952);
                Strings.Companion companion6 = Strings.INSTANCE;
                composer2 = composerMo14944y;
                TextKt.m13179c(Strings_androidKt.m13855a(Strings.m13850a(R.string.f19606J), composerMo14944y, 0), modifier3, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 0, 131068);
                composer2.mo14933n();
            } else if (DisplayMode.m11628f(i3, companion.m11632a())) {
                composerMo14944y.mo14936q(980466951);
                Strings.Companion companion7 = Strings.INSTANCE;
                composer2 = composerMo14944y;
                TextKt.m13179c(Strings_androidKt.m13855a(Strings.m13850a(R.string.f19600D), composerMo14944y, 0), modifier3, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 0, 131068);
                composer2.mo14933n();
            } else {
                composer2 = composerMo14944y;
                composer2.mo14936q(329785445);
                composer2.mo14933n();
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerTitle$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11557b(Composer composer3, int i9) {
                    this.f17593g.m11551c(i3, modifier4, composer3, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11557b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
