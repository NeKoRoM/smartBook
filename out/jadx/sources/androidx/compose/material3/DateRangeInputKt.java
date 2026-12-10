package androidx.compose.material3;

import androidx.compose.foundation.layout.AbstractC0724e;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.material3.internal.CalendarModel;
import androidx.compose.material3.internal.DateInputFormat;
import androidx.compose.material3.internal.Strings;
import androidx.compose.material3.internal.Strings_androidKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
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
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0087\u0001\u0010\u0014\u001a\u00020\b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002:\u0010\t\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0000¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0015\u0012\u0013\u0018\u00010\u0000¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\"\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017¨\u0006\u0019"}, m150671d2 = {"", "selectedStartDateMillis", "selectedEndDateMillis", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "startDateMillis", "endDateMillis", "", "onDatesSelectionChange", "Landroidx/compose/material3/internal/CalendarModel;", "calendarModel", "Lkotlin/ranges/IntRange;", "yearRange", "Landroidx/compose/material3/DatePickerFormatter;", "dateFormatter", "Landroidx/compose/material3/SelectableDates;", "selectableDates", "Landroidx/compose/material3/DatePickerColors;", "colors", "a", "(Ljava/lang/Long;Ljava/lang/Long;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/internal/CalendarModel;Lkotlin/ranges/IntRange;Landroidx/compose/material3/DatePickerFormatter;Landroidx/compose/material3/SelectableDates;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/unit/Dp;", "F", "TextFieldSpacing", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DateRangeInputKt {

    /* JADX INFO: renamed from: a */
    private static final float f17541a = C1840Dp.m23553h(8);

    /* JADX INFO: renamed from: a */
    public static final void m11536a(final Long l2, final Long l3, final Function2 function2, final CalendarModel calendarModel, final IntRange intRange, final DatePickerFormatter datePickerFormatter, final SelectableDates selectableDates, final DatePickerColors datePickerColors, Composer composer, final int i3) {
        int i4;
        Composer composer2;
        Composer composerMo14944y = composer.mo14944y(-607499086);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(l2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14935p(l3) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14911N(function2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerMo14944y.mo14911N(calendarModel) ? C13781a.f101803n : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerMo14944y.mo14911N(intRange) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i3) == 0) {
            i4 |= (i3 & 262144) == 0 ? composerMo14944y.mo14935p(datePickerFormatter) : composerMo14944y.mo14911N(datePickerFormatter) ? 131072 : 65536;
        }
        if ((1572864 & i3) == 0) {
            i4 |= composerMo14944y.mo14935p(selectableDates) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i4 |= composerMo14944y.mo14935p(datePickerColors) ? 8388608 : 4194304;
        }
        if ((i4 & 4793491) == 4793490 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            composer2 = composerMo14944y;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-607499086, i4, -1, "androidx.compose.material3.DateRangeInputContent (DateRangeInput.kt:43)");
            }
            Locale localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
            boolean zMo14935p = composerMo14944y.mo14935p(localeM10987a);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = calendarModel.mo13737c(localeM10987a);
                composerMo14944y.mo14902E(objMo14909L);
            }
            DateInputFormat dateInputFormat = (DateInputFormat) objMo14909L;
            Strings.Companion companion = Strings.INSTANCE;
            String strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19633h), composerMo14944y, 0);
            String strM13855a2 = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19635j), composerMo14944y, 0);
            String strM13855a3 = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19634i), composerMo14944y, 0);
            String strM13855a4 = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19599C), composerMo14944y, 0);
            boolean zMo14935p2 = composerMo14944y.mo14935p(dateInputFormat) | ((i4 & 458752) == 131072 || ((i4 & 262144) != 0 && composerMo14944y.mo14935p(datePickerFormatter)));
            Object objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14935p2 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                objMo14909L2 = new DateInputValidator(intRange, selectableDates, dateInputFormat, datePickerFormatter, strM13855a, strM13855a2, strM13855a3, strM13855a4, null, null, 768, null);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            DateInputValidator dateInputValidator = (DateInputValidator) objMo14909L2;
            dateInputValidator.m11380b(l2);
            dateInputValidator.m11379a(l3);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM5390h = PaddingKt.m5390h(companion2, DateInputKt.m11367f());
            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5034o(f17541a), Alignment.INSTANCE.m16920l(), composerMo14944y, 6);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM5390h);
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion3.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            Composer composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion3.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
            Function2 function2M19970b = companion3.m19970b();
            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
            final String upperCase = dateInputFormat.getPatternWithDelimiters().toUpperCase(Locale.ROOT);
            Intrinsics.m151743i(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            final String strM13855a5 = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19605I), composerMo14944y, 0);
            Modifier modifierM5683a = AbstractC0724e.m5683a(rowScopeInstance, companion2, 0.5f, false, 2, null);
            InputIdentifier.Companion companion4 = InputIdentifier.INSTANCE;
            int iM11926c = companion4.m11926c();
            int i5 = i4 & 896;
            boolean z2 = i5 == 256;
            int i6 = i4 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
            boolean z3 = z2 | (i6 == 32);
            Object objMo14909L3 = composerMo14944y.mo14909L();
            if (z3 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                objMo14909L3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11537b(Long l4) {
                        function2.invoke(l4, l3);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m11537b((Long) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            }
            int i7 = i4 & 7168;
            int i8 = (i4 >> 21) & 14;
            int i9 = i4;
            DateInputKt.m11363b(modifierM5683a, l2, (Function1) objMo14909L3, calendarModel, ComposableLambdaKt.m16516e(801434508, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11538b(Composer composer3, int i10) {
                    if ((i10 & 3) == 2 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(801434508, i10, -1, "androidx.compose.material3.DateRangeInputContent.<anonymous>.<anonymous> (DateRangeInput.kt:80)");
                    }
                    String str = strM13855a5;
                    Modifier.Companion companion5 = Modifier.INSTANCE;
                    boolean zMo14935p3 = composer3.mo14935p(strM13855a5) | composer3.mo14935p(upperCase);
                    final String str2 = strM13855a5;
                    final String str3 = upperCase;
                    Object objMo14909L4 = composer3.mo14909L();
                    if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                        objMo14909L4 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11539b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str2 + ", " + str3);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m11539b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer3.mo14902E(objMo14909L4);
                    }
                    TextKt.m13179c(str, SemanticsModifierKt.m21748d(companion5, false, (Function1) objMo14909L4, 1, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 0, 0, 131068);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11538b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), ComposableLambdaKt.m16516e(665407211, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11540b(Composer composer3, int i10) {
                    if ((i10 & 3) == 2 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(665407211, i10, -1, "androidx.compose.material3.DateRangeInputContent.<anonymous>.<anonymous> (DateRangeInput.kt:86)");
                    }
                    TextKt.m13179c(upperCase, SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$3.1
                        /* JADX INFO: renamed from: b */
                        public final void m11541b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m11541b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    }), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 0, 0, 131068);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11540b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), iM11926c, dateInputValidator, dateInputFormat, localeM10987a, datePickerColors, composerMo14944y, ((i4 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 1794048 | i7, i8);
            final String strM13855a6 = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19602F), composerMo14944y, 0);
            Modifier modifierM5683a2 = AbstractC0724e.m5683a(rowScopeInstance, companion2, 0.5f, false, 2, null);
            int iM11924a = companion4.m11924a();
            boolean z4 = (i5 == 256) | ((i9 & 14) == 4);
            Object objMo14909L4 = composerMo14944y.mo14909L();
            if (z4 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11542b(Long l4) {
                        function2.invoke(l2, l4);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m11542b((Long) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L4);
            }
            composer2 = composerMo14944y;
            DateInputKt.m11363b(modifierM5683a2, l3, (Function1) objMo14909L4, calendarModel, ComposableLambdaKt.m16516e(911487285, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11543b(Composer composer3, int i10) {
                    if ((i10 & 3) == 2 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(911487285, i10, -1, "androidx.compose.material3.DateRangeInputContent.<anonymous>.<anonymous> (DateRangeInput.kt:103)");
                    }
                    String str = strM13855a6;
                    Modifier.Companion companion5 = Modifier.INSTANCE;
                    boolean zMo14935p3 = composer3.mo14935p(strM13855a6) | composer3.mo14935p(upperCase);
                    final String str2 = strM13855a6;
                    final String str3 = upperCase;
                    Object objMo14909L5 = composer3.mo14909L();
                    if (zMo14935p3 || objMo14909L5 == Composer.INSTANCE.m14946a()) {
                        objMo14909L5 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$5$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11544b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str2 + ", " + str3);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m11544b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer3.mo14902E(objMo14909L5);
                    }
                    TextKt.m13179c(str, SemanticsModifierKt.m21748d(companion5, false, (Function1) objMo14909L5, 1, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 0, 0, 131068);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11543b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), ComposableLambdaKt.m16516e(-961726252, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11545b(Composer composer3, int i10) {
                    if ((i10 & 3) == 2 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-961726252, i10, -1, "androidx.compose.material3.DateRangeInputContent.<anonymous>.<anonymous> (DateRangeInput.kt:108)");
                    }
                    TextKt.m13179c(upperCase, SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$6.1
                        /* JADX INFO: renamed from: b */
                        public final void m11546b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m11546b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    }), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 0, 0, 131068);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11545b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), iM11924a, dateInputValidator, dateInputFormat, localeM10987a, datePickerColors, composerMo14944y, i6 | 1794048 | i7, i8);
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11547b(Composer composer3, int i10) {
                    DateRangeInputKt.m11536a(l2, l3, function2, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, composer3, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11547b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
