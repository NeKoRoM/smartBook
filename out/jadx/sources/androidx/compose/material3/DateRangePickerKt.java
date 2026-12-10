package androidx.compose.material3;

import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.AbstractC0741a;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.material3.internal.CalendarDate;
import androidx.compose.material3.internal.CalendarModel;
import androidx.compose.material3.internal.CalendarModel_androidKt;
import androidx.compose.material3.internal.CalendarMonth;
import androidx.compose.material3.internal.Strings;
import androidx.compose.material3.internal.Strings_androidKt;
import androidx.compose.material3.tokens.DatePickerModalTokens;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.geometry.SizeKt;
import androidx.compose.p005ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.semantics.CustomAccessibilityAction;
import androidx.compose.p005ui.semantics.ScrollAxisRange;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.google.android.gms.drive.DriveFile;
import com.json.C13832nb;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001am\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0015\b\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\b\b2\u0015\b\u0002\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\b\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a½\u0001\u0010&\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00152:\u0010\u001c\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00070\u00172!\u0010\u001f\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00070\u001d2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$2\u0006\u0010\u000e\u001a\u00020\rH\u0003ø\u0001\u0000¢\u0006\u0004\b&\u0010'\u001a²\u0001\u0010(\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00112:\u0010\u001c\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00070\u00172!\u0010\u001f\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00070\u001d2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$2\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b(\u0010)\u001a²\u0001\u0010,\u001a\u00020\u00072\u0006\u0010+\u001a\u00020*2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112:\u0010\u001c\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00070\u00172!\u0010\u001f\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00070\u001d2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$2\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b,\u0010-\u001ag\u00101\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u00112\b\u0010/\u001a\u0004\u0018\u00010\u00112\b\u00100\u001a\u0004\u0018\u00010\u00112:\u0010\u001c\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00070\u0017H\u0002¢\u0006\u0004\b1\u00102\u001a&\u00108\u001a\u00020\u0007*\u0002032\u0006\u00105\u001a\u0002042\u0006\u00107\u001a\u000206H\u0000ø\u0001\u0000¢\u0006\u0004\b8\u00109\u001a5\u0010A\u001a\b\u0012\u0004\u0012\u00020@0?2\u0006\u0010\u0001\u001a\u00020*2\u0006\u0010;\u001a\u00020:2\u0006\u0010=\u001a\u00020<2\u0006\u0010>\u001a\u00020<H\u0002¢\u0006\u0004\bA\u0010B\"\u001a\u0010G\u001a\u00020C8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010D\u001a\u0004\bE\u0010F\"\u0014\u0010H\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010D\"\u0014\u0010I\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010D\"\u0014\u0010L\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010K\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006M"}, m150671d2 = {"Landroidx/compose/material3/DateRangePickerState;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/material3/DatePickerFormatter;", "dateFormatter", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "title", "headline", "", "showModeToggle", "Landroidx/compose/material3/DatePickerColors;", "colors", "a", "(Landroidx/compose/material3/DateRangePickerState;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/DatePickerFormatter;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;II)V", "", "selectedStartDateMillis", "selectedEndDateMillis", "displayedMonthMillis", "Landroidx/compose/material3/DisplayMode;", "displayMode", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "startDateMillis", "endDateMillis", "onDatesSelectionChange", "Lkotlin/Function1;", "monthInMillis", "onDisplayedMonthChange", "Landroidx/compose/material3/internal/CalendarModel;", "calendarModel", "Lkotlin/ranges/IntRange;", "yearRange", "Landroidx/compose/material3/SelectableDates;", "selectableDates", "c", "(Ljava/lang/Long;Ljava/lang/Long;JILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/CalendarModel;Lkotlin/ranges/IntRange;Landroidx/compose/material3/DatePickerFormatter;Landroidx/compose/material3/SelectableDates;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;II)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Long;Ljava/lang/Long;JLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/CalendarModel;Lkotlin/ranges/IntRange;Landroidx/compose/material3/DatePickerFormatter;Landroidx/compose/material3/SelectableDates;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/foundation/lazy/LazyListState;", "lazyListState", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/foundation/lazy/LazyListState;Ljava/lang/Long;Ljava/lang/Long;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/CalendarModel;Lkotlin/ranges/IntRange;Landroidx/compose/material3/DatePickerFormatter;Landroidx/compose/material3/SelectableDates;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;I)V", "dateInMillis", "currentStartDateMillis", "currentEndDateMillis", "o", "(JLjava/lang/Long;Ljava/lang/Long;Lkotlin/jvm/functions/Function2;)V", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "Landroidx/compose/material3/SelectedRangeInfo;", "selectedRangeInfo", "Landroidx/compose/ui/graphics/Color;", "color", "m", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;Landroidx/compose/material3/SelectedRangeInfo;J)V", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "", "scrollUpLabel", "scrollDownLabel", "", "Landroidx/compose/ui/semantics/CustomAccessibilityAction;", "l", "(Landroidx/compose/foundation/lazy/LazyListState;Lkotlinx/coroutines/CoroutineScope;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "Landroidx/compose/foundation/layout/PaddingValues;", "Landroidx/compose/foundation/layout/PaddingValues;", C13832nb.f102296q, "()Landroidx/compose/foundation/layout/PaddingValues;", "CalendarMonthSubheadPadding", "DateRangePickerTitlePadding", "DateRangePickerHeadlinePadding", "Landroidx/compose/ui/unit/Dp;", "F", "HeaderHeightOffset", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DateRangePickerKt {

    /* JADX INFO: renamed from: b */
    private static final PaddingValues f17599b;

    /* JADX INFO: renamed from: c */
    private static final PaddingValues f17600c;

    /* JADX INFO: renamed from: a */
    private static final PaddingValues f17598a = PaddingKt.m5387e(C1840Dp.m23553h(24), C1840Dp.m23553h(20), 0.0f, C1840Dp.m23553h(8), 4, null);

    /* JADX INFO: renamed from: d */
    private static final float f17601d = C1840Dp.m23553h(60);

    static {
        float f3 = 64;
        float f4 = 12;
        f17599b = PaddingKt.m5387e(C1840Dp.m23553h(f3), 0.0f, C1840Dp.m23553h(f4), 0.0f, 10, null);
        f17600c = PaddingKt.m5387e(C1840Dp.m23553h(f3), 0.0f, C1840Dp.m23553h(f4), C1840Dp.m23553h(f4), 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x010d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0114  */
    /* JADX WARN: Code duplicated, block: B:105:0x0120  */
    /* JADX WARN: Code duplicated, block: B:108:0x0139  */
    /* JADX WARN: Code duplicated, block: B:109:0x0149  */
    /* JADX WARN: Code duplicated, block: B:111:0x014d  */
    /* JADX WARN: Code duplicated, block: B:113:0x015c  */
    /* JADX WARN: Code duplicated, block: B:116:0x0161  */
    /* JADX WARN: Code duplicated, block: B:119:0x0179  */
    /* JADX WARN: Code duplicated, block: B:122:0x0191  */
    /* JADX WARN: Code duplicated, block: B:124:0x0199  */
    /* JADX WARN: Code duplicated, block: B:127:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:129:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:132:0x020e  */
    /* JADX WARN: Code duplicated, block: B:136:0x021c  */
    /* JADX WARN: Code duplicated, block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:28:0x0049  */
    /* JADX WARN: Code duplicated, block: B:30:0x004d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0052  */
    /* JADX WARN: Code duplicated, block: B:33:0x0058  */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0062  */
    /* JADX WARN: Code duplicated, block: B:40:0x0067  */
    /* JADX WARN: Code duplicated, block: B:42:0x006b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0073  */
    /* JADX WARN: Code duplicated, block: B:45:0x0076  */
    /* JADX WARN: Code duplicated, block: B:49:0x007d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0082  */
    /* JADX WARN: Code duplicated, block: B:53:0x0086  */
    /* JADX WARN: Code duplicated, block: B:55:0x008e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0091  */
    /* JADX WARN: Code duplicated, block: B:60:0x009a  */
    /* JADX WARN: Code duplicated, block: B:62:0x009e  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:79:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:97:0x0105 A[PHI: r0 r4 r6 r9 r11 r13
      0x0105: PHI (r0v7 androidx.compose.material3.DatePickerFormatter) = 
      (r0v1 androidx.compose.material3.DatePickerFormatter)
      (r0v0 androidx.compose.material3.DatePickerFormatter)
      (r0v0 androidx.compose.material3.DatePickerFormatter)
     binds: [B:115:0x015f, B:95:0x00ff, B:96:0x0101] A[DONT_GENERATE, DONT_INLINE]
      0x0105: PHI (r4v25 int) = (r4v19 int), (r4v26 int), (r4v27 int) binds: [B:115:0x015f, B:95:0x00ff, B:96:0x0101] A[DONT_GENERATE, DONT_INLINE]
      0x0105: PHI (r6v7 androidx.compose.ui.Modifier) = (r6v3 androidx.compose.ui.Modifier), (r6v2 androidx.compose.ui.Modifier), (r6v2 androidx.compose.ui.Modifier) binds: [B:115:0x015f, B:95:0x00ff, B:96:0x0101] A[DONT_GENERATE, DONT_INLINE]
      0x0105: PHI (r9v11 kotlin.jvm.functions.Function2) = (r9v3 kotlin.jvm.functions.Function2), (r9v2 kotlin.jvm.functions.Function2), (r9v2 kotlin.jvm.functions.Function2) binds: [B:115:0x015f, B:95:0x00ff, B:96:0x0101] A[DONT_GENERATE, DONT_INLINE]
      0x0105: PHI (r11v20 kotlin.jvm.functions.Function2) = (r11v3 kotlin.jvm.functions.Function2), (r11v2 kotlin.jvm.functions.Function2), (r11v2 kotlin.jvm.functions.Function2) binds: [B:115:0x015f, B:95:0x00ff, B:96:0x0101] A[DONT_GENERATE, DONT_INLINE]
      0x0105: PHI (r13v9 boolean) = (r13v4 boolean), (r13v3 boolean), (r13v3 boolean) binds: [B:115:0x015f, B:95:0x00ff, B:96:0x0101] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:99:0x010b A[DONT_INVERT] */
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
    /* JADX INFO: renamed from: a */
    public static final void m11558a(final DateRangePickerState dateRangePickerState, Modifier modifier, DatePickerFormatter datePickerFormatter, Function2 function2, Function2 function3, boolean z2, DatePickerColors datePickerColors, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        Function2 function2M16516e;
        int i7;
        int i8;
        Function2 function2M16516e2;
        int i9;
        int i10;
        boolean z3;
        int i11;
        DatePickerColors datePickerColors2;
        int i12;
        final DatePickerColors datePickerColorsM11400c;
        Function2 function4;
        boolean z4;
        Object objMo14909L;
        int i13;
        Locale localeM10987a;
        boolean zMo14935p;
        Object objMo14909L2;
        ComposableLambda composableLambdaM16516e;
        final Modifier modifier3;
        final boolean z5;
        final Function2 function5;
        DatePickerFormatter datePickerFormatter2;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i14;
        boolean zMo14911N;
        final DatePickerFormatter datePickerFormatter3 = datePickerFormatter;
        Composer composerMo14944y = composer.mo14944y(650830774);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(dateRangePickerState) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i15 = i4 & 2;
        if (i15 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                if ((i4 & 4) != 0) {
                    i14 = 128;
                } else {
                    if ((i3 & 512) == 0) {
                        zMo14911N = composerMo14944y.mo14935p(datePickerFormatter3);
                    } else {
                        zMo14911N = composerMo14944y.mo14911N(datePickerFormatter3);
                    }
                    if (zMo14911N) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                }
                i5 |= i14;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    function2M16516e = function2;
                    if (composerMo14944y.mo14911N(function2M16516e)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 16;
                if (i8 != 0) {
                    if ((i3 & 24576) == 0) {
                        function2M16516e2 = function3;
                        if (composerMo14944y.mo14911N(function2M16516e2)) {
                            i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i9 = Segment.SIZE;
                        }
                        i5 |= i9;
                    }
                    i10 = i4 & 32;
                    if (i10 != 0) {
                        if ((196608 & i3) == 0) {
                            z3 = z2;
                            if (composerMo14944y.mo14938s(z3)) {
                                i11 = 131072;
                            } else {
                                i11 = 65536;
                            }
                            i5 |= i11;
                        }
                        if ((1572864 & i3) == 0) {
                            if ((i4 & 64) == 0) {
                                datePickerColors2 = datePickerColors;
                                int i16 = composerMo14944y.mo14935p(datePickerColors2) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
                                i5 |= i16;
                            } else {
                                datePickerColors2 = datePickerColors;
                            }
                            i5 |= i16;
                        } else {
                            datePickerColors2 = datePickerColors;
                        }
                        if ((599187 & i5) == 599186 || !composerMo14944y.mo14921b()) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                                if (i15 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if ((i4 & 4) != 0) {
                                    objMo14909L = composerMo14944y.mo14909L();
                                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                        objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                        composerMo14944y.mo14902E(objMo14909L);
                                    }
                                    datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                                    i5 &= -897;
                                }
                                if (i6 != 0) {
                                    i12 = 54;
                                    function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11573b(Composer composer2, int i17) {
                                            if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                                composer2.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-162164694, i17, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                            }
                                            DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m11573b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composerMo14944y, 54);
                                } else {
                                    i12 = 54;
                                }
                                if (i8 != 0) {
                                    function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11574b(Composer composer2, int i17) {
                                            if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                                composer2.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-185279404, i17, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                            }
                                            DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m11574b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composerMo14944y, i12);
                                }
                                if (i10 != 0) {
                                    z3 = true;
                                }
                                if ((i4 & 64) != 0) {
                                    i5 &= -3670017;
                                    datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                                    function4 = function2M16516e;
                                    z4 = z3;
                                }
                                i13 = i5;
                                Function2 function6 = function2M16516e2;
                                composerMo14944y.mo14903F();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(650830774, i13, -1, "androidx.compose.material3.DateRangePicker (DateRangePicker.kt:113)");
                                }
                                localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
                                zMo14935p = composerMo14944y.mo14935p(localeM10987a);
                                objMo14909L2 = composerMo14944y.mo14909L();
                                if (zMo14935p || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                                    composerMo14944y.mo14902E(objMo14909L2);
                                }
                                final CalendarModel calendarModel = (CalendarModel) objMo14909L2;
                                composerMo14944y.mo14936q(-1454747621);
                                if (z4) {
                                    composableLambdaM16516e = ComposableLambdaKt.m16516e(-1490010652, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11575b(Composer composer2, int i17) {
                                            if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                                composer2.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-1490010652, i17, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:123)");
                                            }
                                            Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                            int iMo11600e = dateRangePickerState.mo11600e();
                                            boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                                            final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                                            Object objMo14909L3 = composer2.mo14909L();
                                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                                objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4$1$1
                                                    {
                                                        super(1);
                                                    }

                                                    /* JADX INFO: renamed from: b */
                                                    public final void m11576b(int i18) {
                                                        dateRangePickerState2.mo11599d(i18);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function1
                                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                        m11576b(((DisplayMode) obj).getValue());
                                                        return Unit.f175455a;
                                                    }
                                                };
                                                composer2.mo14902E(objMo14909L3);
                                            }
                                            DatePickerKt.m11440h(modifierM5390h, iMo11600e, (Function1) objMo14909L3, composer2, 6);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m11575b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composerMo14944y, 54);
                                } else {
                                    composableLambdaM16516e = null;
                                }
                                ComposableLambda composableLambda = composableLambdaM16516e;
                                composerMo14944y.mo14933n();
                                DatePickerModalTokens datePickerModalTokens = DatePickerModalTokens.f22940a;
                                int i17 = ((i13 >> 3) & 14) | 14155776;
                                int i18 = i13 >> 6;
                                DatePickerKt.m11433a(modifier2, function4, function6, composableLambda, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens.m14126v(), composerMo14944y, 6), C1840Dp.m23553h(datePickerModalTokens.m14125u() - f17601d), ComposableLambdaKt.m16516e(-57534331, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11577b(Composer composer2, int i19) {
                                        if ((i19 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-57534331, i19, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:137)");
                                        }
                                        Long lMo11604k = dateRangePickerState.mo11604k();
                                        Long lMo11602h = dateRangePickerState.mo11602h();
                                        long jM11601f = dateRangePickerState.m11601f();
                                        int iMo11600e = dateRangePickerState.mo11600e();
                                        boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                                        final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                                        Object objMo14909L3 = composer2.mo14909L();
                                        if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                            objMo14909L3 = new Function2<Long, Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$1$1
                                                {
                                                    super(2);
                                                }

                                                /* JADX INFO: renamed from: b */
                                                public final void m11578b(Long l2, Long l3) {
                                                    try {
                                                        dateRangePickerState2.mo11603i(l2, l3);
                                                    } catch (IllegalArgumentException unused) {
                                                    }
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                    m11578b((Long) obj, (Long) obj2);
                                                    return Unit.f175455a;
                                                }
                                            };
                                            composer2.mo14902E(objMo14909L3);
                                        }
                                        Function2 function7 = (Function2) objMo14909L3;
                                        boolean zMo14935p3 = composer2.mo14935p(dateRangePickerState);
                                        final DateRangePickerState dateRangePickerState3 = dateRangePickerState;
                                        Object objMo14909L4 = composer2.mo14909L();
                                        if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                            objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$2$1
                                                {
                                                    super(1);
                                                }

                                                /* JADX INFO: renamed from: b */
                                                public final void m11579b(long j3) {
                                                    dateRangePickerState3.m11596a(j3);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                    m11579b(((Number) obj).longValue());
                                                    return Unit.f175455a;
                                                }
                                            };
                                            composer2.mo14902E(objMo14909L4);
                                        }
                                        DateRangePickerKt.m11560c(lMo11604k, lMo11602h, jM11601f, iMo11600e, function7, (Function1) objMo14909L4, calendarModel, dateRangePickerState.m11598c(), datePickerFormatter3, dateRangePickerState.m11597b(), datePickerColorsM11400c, composer2, 0, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11577b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54), composerMo14944y, i17 | (i18 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i18 & 896) | (i18 & 57344));
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                                function2M16516e = function4;
                                modifier3 = modifier2;
                                z5 = z4;
                                function5 = function6;
                                datePickerFormatter2 = datePickerFormatter3;
                            } else {
                                composerMo14944y.mo14930k();
                                if ((i4 & 4) != 0) {
                                    i5 &= -897;
                                }
                                if ((i4 & 64) != 0) {
                                    i5 &= -3670017;
                                }
                            }
                            function4 = function2M16516e;
                            z4 = z3;
                            datePickerColorsM11400c = datePickerColors2;
                            i13 = i5;
                            Function2 function7 = function2M16516e2;
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(650830774, i13, -1, "androidx.compose.material3.DateRangePicker (DateRangePicker.kt:113)");
                            }
                            localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
                            zMo14935p = composerMo14944y.mo14935p(localeM10987a);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (zMo14935p) {
                                objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                                composerMo14944y.mo14902E(objMo14909L2);
                            } else {
                                objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            final CalendarModel calendarModel2 = (CalendarModel) objMo14909L2;
                            composerMo14944y.mo14936q(-1454747621);
                            if (z4) {
                                composableLambdaM16516e = ComposableLambdaKt.m16516e(-1490010652, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11575b(Composer composer2, int i19) {
                                        if ((i19 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1490010652, i19, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:123)");
                                        }
                                        Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                        int iMo11600e = dateRangePickerState.mo11600e();
                                        boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                                        final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                                        Object objMo14909L3 = composer2.mo14909L();
                                        if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                            objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4$1$1
                                                {
                                                    super(1);
                                                }

                                                /* JADX INFO: renamed from: b */
                                                public final void m11576b(int i110) {
                                                    dateRangePickerState2.mo11599d(i110);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                    m11576b(((DisplayMode) obj).getValue());
                                                    return Unit.f175455a;
                                                }
                                            };
                                            composer2.mo14902E(objMo14909L3);
                                        }
                                        DatePickerKt.m11440h(modifierM5390h, iMo11600e, (Function1) objMo14909L3, composer2, 6);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11575b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            } else {
                                composableLambdaM16516e = null;
                            }
                            ComposableLambda composableLambda2 = composableLambdaM16516e;
                            composerMo14944y.mo14933n();
                            DatePickerModalTokens datePickerModalTokens2 = DatePickerModalTokens.f22940a;
                            int i19 = ((i13 >> 3) & 14) | 14155776;
                            int i110 = i13 >> 6;
                            DatePickerKt.m11433a(modifier2, function4, function7, composableLambda2, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens2.m14126v(), composerMo14944y, 6), C1840Dp.m23553h(datePickerModalTokens2.m14125u() - f17601d), ComposableLambdaKt.m16516e(-57534331, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11577b(Composer composer2, int i111) {
                                    if ((i111 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-57534331, i111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:137)");
                                    }
                                    Long lMo11604k = dateRangePickerState.mo11604k();
                                    Long lMo11602h = dateRangePickerState.mo11602h();
                                    long jM11601f = dateRangePickerState.m11601f();
                                    int iMo11600e = dateRangePickerState.mo11600e();
                                    boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                                    final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                                    Object objMo14909L3 = composer2.mo14909L();
                                    if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                        objMo14909L3 = new Function2<Long, Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$1$1
                                            {
                                                super(2);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m11578b(Long l2, Long l3) {
                                                try {
                                                    dateRangePickerState2.mo11603i(l2, l3);
                                                } catch (IllegalArgumentException unused) {
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                m11578b((Long) obj, (Long) obj2);
                                                return Unit.f175455a;
                                            }
                                        };
                                        composer2.mo14902E(objMo14909L3);
                                    }
                                    Function2 function8 = (Function2) objMo14909L3;
                                    boolean zMo14935p3 = composer2.mo14935p(dateRangePickerState);
                                    final DateRangePickerState dateRangePickerState3 = dateRangePickerState;
                                    Object objMo14909L4 = composer2.mo14909L();
                                    if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                        objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$2$1
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m11579b(long j3) {
                                                dateRangePickerState3.m11596a(j3);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m11579b(((Number) obj).longValue());
                                                return Unit.f175455a;
                                            }
                                        };
                                        composer2.mo14902E(objMo14909L4);
                                    }
                                    DateRangePickerKt.m11560c(lMo11604k, lMo11602h, jM11601f, iMo11600e, function8, (Function1) objMo14909L4, calendarModel2, dateRangePickerState.m11598c(), datePickerFormatter3, dateRangePickerState.m11597b(), datePickerColorsM11400c, composer2, 0, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11577b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, i19 | (i110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i110 & 896) | (i110 & 57344));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            function2M16516e = function4;
                            modifier3 = modifier2;
                            z5 = z4;
                            function5 = function7;
                            datePickerFormatter2 = datePickerFormatter3;
                        } else {
                            composerMo14944y.mo14930k();
                            datePickerFormatter2 = datePickerFormatter3;
                            modifier3 = modifier2;
                            function5 = function2M16516e2;
                            z5 = z3;
                            datePickerColorsM11400c = datePickerColors2;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final DatePickerFormatter datePickerFormatter4 = datePickerFormatter2;
                            final Function2 function8 = function2M16516e;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$6
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11580b(Composer composer2, int i20) {
                                    DateRangePickerKt.m11558a(dateRangePickerState, modifier3, datePickerFormatter4, function8, function5, z5, datePickerColorsM11400c, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11580b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= 196608;
                    z3 = z2;
                    if ((1572864 & i3) == 0) {
                        if ((i4 & 64) == 0) {
                            datePickerColors2 = datePickerColors;
                            if (composerMo14944y.mo14935p(datePickerColors2)) {
                            }
                            i5 |= i16;
                        } else {
                            datePickerColors2 = datePickerColors;
                        }
                        i5 |= i16;
                    } else {
                        datePickerColors2 = datePickerColors;
                    }
                    if ((599187 & i5) == 599186) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i4 & 4) != 0) {
                                objMo14909L = composerMo14944y.mo14909L();
                                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                    objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                    composerMo14944y.mo14902E(objMo14909L);
                                }
                                datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                                i5 &= -897;
                            }
                            if (i6 != 0) {
                                i12 = 54;
                                function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11573b(Composer composer2, int i111) {
                                        if ((i111 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-162164694, i111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                        }
                                        DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11573b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            } else {
                                i12 = 54;
                            }
                            if (i8 != 0) {
                                function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11574b(Composer composer2, int i111) {
                                        if ((i111 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-185279404, i111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                        }
                                        DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11574b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, i12);
                            }
                            if (i10 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                                function4 = function2M16516e;
                                z4 = z3;
                            } else {
                                function4 = function2M16516e;
                                z4 = z3;
                                datePickerColorsM11400c = datePickerColors2;
                            }
                        } else {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i4 & 4) != 0) {
                                objMo14909L = composerMo14944y.mo14909L();
                                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                    objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                    composerMo14944y.mo14902E(objMo14909L);
                                }
                                datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                                i5 &= -897;
                            }
                            if (i6 != 0) {
                                i12 = 54;
                                function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11573b(Composer composer2, int i111) {
                                        if ((i111 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-162164694, i111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                        }
                                        DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11573b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            } else {
                                i12 = 54;
                            }
                            if (i8 != 0) {
                                function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11574b(Composer composer2, int i111) {
                                        if ((i111 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-185279404, i111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                        }
                                        DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11574b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, i12);
                            }
                            if (i10 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                                function4 = function2M16516e;
                                z4 = z3;
                            } else {
                                function4 = function2M16516e;
                                z4 = z3;
                                datePickerColorsM11400c = datePickerColors2;
                            }
                        }
                        i13 = i5;
                        Function2 function9 = function2M16516e2;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(650830774, i13, -1, "androidx.compose.material3.DateRangePicker (DateRangePicker.kt:113)");
                        }
                        localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
                        zMo14935p = composerMo14944y.mo14935p(localeM10987a);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        final CalendarModel calendarModel3 = (CalendarModel) objMo14909L2;
                        composerMo14944y.mo14936q(-1454747621);
                        if (z4) {
                            composableLambdaM16516e = ComposableLambdaKt.m16516e(-1490010652, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11575b(Composer composer2, int i111) {
                                    if ((i111 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1490010652, i111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:123)");
                                    }
                                    Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                    int iMo11600e = dateRangePickerState.mo11600e();
                                    boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                                    final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                                    Object objMo14909L3 = composer2.mo14909L();
                                    if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                        objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4$1$1
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m11576b(int i112) {
                                                dateRangePickerState2.mo11599d(i112);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m11576b(((DisplayMode) obj).getValue());
                                                return Unit.f175455a;
                                            }
                                        };
                                        composer2.mo14902E(objMo14909L3);
                                    }
                                    DatePickerKt.m11440h(modifierM5390h, iMo11600e, (Function1) objMo14909L3, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11575b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            composableLambdaM16516e = null;
                        }
                        ComposableLambda composableLambda3 = composableLambdaM16516e;
                        composerMo14944y.mo14933n();
                        DatePickerModalTokens datePickerModalTokens3 = DatePickerModalTokens.f22940a;
                        int i111 = ((i13 >> 3) & 14) | 14155776;
                        int i112 = i13 >> 6;
                        DatePickerKt.m11433a(modifier2, function4, function9, composableLambda3, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens3.m14126v(), composerMo14944y, 6), C1840Dp.m23553h(datePickerModalTokens3.m14125u() - f17601d), ComposableLambdaKt.m16516e(-57534331, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11577b(Composer composer2, int i113) {
                                if ((i113 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-57534331, i113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:137)");
                                }
                                Long lMo11604k = dateRangePickerState.mo11604k();
                                Long lMo11602h = dateRangePickerState.mo11602h();
                                long jM11601f = dateRangePickerState.m11601f();
                                int iMo11600e = dateRangePickerState.mo11600e();
                                boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                                final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function2<Long, Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$1$1
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11578b(Long l2, Long l3) {
                                            try {
                                                dateRangePickerState2.mo11603i(l2, l3);
                                            } catch (IllegalArgumentException unused) {
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m11578b((Long) obj, (Long) obj2);
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                Function2 function10 = (Function2) objMo14909L3;
                                boolean zMo14935p3 = composer2.mo14935p(dateRangePickerState);
                                final DateRangePickerState dateRangePickerState3 = dateRangePickerState;
                                Object objMo14909L4 = composer2.mo14909L();
                                if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$2$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11579b(long j3) {
                                            dateRangePickerState3.m11596a(j3);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11579b(((Number) obj).longValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L4);
                                }
                                DateRangePickerKt.m11560c(lMo11604k, lMo11602h, jM11601f, iMo11600e, function10, (Function1) objMo14909L4, calendarModel3, dateRangePickerState.m11598c(), datePickerFormatter3, dateRangePickerState.m11597b(), datePickerColorsM11400c, composer2, 0, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11577b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, i111 | (i112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i112 & 896) | (i112 & 57344));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function2M16516e = function4;
                        modifier3 = modifier2;
                        z5 = z4;
                        function5 = function9;
                        datePickerFormatter2 = datePickerFormatter3;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i4 & 4) != 0) {
                                objMo14909L = composerMo14944y.mo14909L();
                                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                    objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                    composerMo14944y.mo14902E(objMo14909L);
                                }
                                datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                                i5 &= -897;
                            }
                            if (i6 != 0) {
                                i12 = 54;
                                function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11573b(Composer composer2, int i113) {
                                        if ((i113 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-162164694, i113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                        }
                                        DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11573b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            } else {
                                i12 = 54;
                            }
                            if (i8 != 0) {
                                function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11574b(Composer composer2, int i113) {
                                        if ((i113 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-185279404, i113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                        }
                                        DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11574b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, i12);
                            }
                            if (i10 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                                function4 = function2M16516e;
                                z4 = z3;
                            } else {
                                function4 = function2M16516e;
                                z4 = z3;
                                datePickerColorsM11400c = datePickerColors2;
                            }
                        } else {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i4 & 4) != 0) {
                                objMo14909L = composerMo14944y.mo14909L();
                                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                    objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                    composerMo14944y.mo14902E(objMo14909L);
                                }
                                datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                                i5 &= -897;
                            }
                            if (i6 != 0) {
                                i12 = 54;
                                function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11573b(Composer composer2, int i113) {
                                        if ((i113 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-162164694, i113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                        }
                                        DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11573b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            } else {
                                i12 = 54;
                            }
                            if (i8 != 0) {
                                function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11574b(Composer composer2, int i113) {
                                        if ((i113 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-185279404, i113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                        }
                                        DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11574b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, i12);
                            }
                            if (i10 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                                function4 = function2M16516e;
                                z4 = z3;
                            } else {
                                function4 = function2M16516e;
                                z4 = z3;
                                datePickerColorsM11400c = datePickerColors2;
                            }
                        }
                        i13 = i5;
                        Function2 function10 = function2M16516e2;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(650830774, i13, -1, "androidx.compose.material3.DateRangePicker (DateRangePicker.kt:113)");
                        }
                        localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
                        zMo14935p = composerMo14944y.mo14935p(localeM10987a);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        final CalendarModel calendarModel4 = (CalendarModel) objMo14909L2;
                        composerMo14944y.mo14936q(-1454747621);
                        if (z4) {
                            composableLambdaM16516e = ComposableLambdaKt.m16516e(-1490010652, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11575b(Composer composer2, int i113) {
                                    if ((i113 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1490010652, i113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:123)");
                                    }
                                    Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                    int iMo11600e = dateRangePickerState.mo11600e();
                                    boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                                    final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                                    Object objMo14909L3 = composer2.mo14909L();
                                    if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                        objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4$1$1
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m11576b(int i114) {
                                                dateRangePickerState2.mo11599d(i114);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m11576b(((DisplayMode) obj).getValue());
                                                return Unit.f175455a;
                                            }
                                        };
                                        composer2.mo14902E(objMo14909L3);
                                    }
                                    DatePickerKt.m11440h(modifierM5390h, iMo11600e, (Function1) objMo14909L3, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11575b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            composableLambdaM16516e = null;
                        }
                        ComposableLambda composableLambda4 = composableLambdaM16516e;
                        composerMo14944y.mo14933n();
                        DatePickerModalTokens datePickerModalTokens4 = DatePickerModalTokens.f22940a;
                        int i113 = ((i13 >> 3) & 14) | 14155776;
                        int i114 = i13 >> 6;
                        DatePickerKt.m11433a(modifier2, function4, function10, composableLambda4, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens4.m14126v(), composerMo14944y, 6), C1840Dp.m23553h(datePickerModalTokens4.m14125u() - f17601d), ComposableLambdaKt.m16516e(-57534331, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11577b(Composer composer2, int i115) {
                                if ((i115 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-57534331, i115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:137)");
                                }
                                Long lMo11604k = dateRangePickerState.mo11604k();
                                Long lMo11602h = dateRangePickerState.mo11602h();
                                long jM11601f = dateRangePickerState.m11601f();
                                int iMo11600e = dateRangePickerState.mo11600e();
                                boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                                final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function2<Long, Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$1$1
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11578b(Long l2, Long l3) {
                                            try {
                                                dateRangePickerState2.mo11603i(l2, l3);
                                            } catch (IllegalArgumentException unused) {
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m11578b((Long) obj, (Long) obj2);
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                Function2 function11 = (Function2) objMo14909L3;
                                boolean zMo14935p3 = composer2.mo14935p(dateRangePickerState);
                                final DateRangePickerState dateRangePickerState3 = dateRangePickerState;
                                Object objMo14909L4 = composer2.mo14909L();
                                if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$2$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11579b(long j3) {
                                            dateRangePickerState3.m11596a(j3);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11579b(((Number) obj).longValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L4);
                                }
                                DateRangePickerKt.m11560c(lMo11604k, lMo11602h, jM11601f, iMo11600e, function11, (Function1) objMo14909L4, calendarModel4, dateRangePickerState.m11598c(), datePickerFormatter3, dateRangePickerState.m11597b(), datePickerColorsM11400c, composer2, 0, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11577b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, i113 | (i114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i114 & 896) | (i114 & 57344));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function2M16516e = function4;
                        modifier3 = modifier2;
                        z5 = z4;
                        function5 = function10;
                        datePickerFormatter2 = datePickerFormatter3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final DatePickerFormatter datePickerFormatter5 = datePickerFormatter2;
                        final Function2 function11 = function2M16516e;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11580b(Composer composer2, int i20) {
                                DateRangePickerKt.m11558a(dateRangePickerState, modifier3, datePickerFormatter5, function11, function5, z5, datePickerColorsM11400c, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11580b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                function2M16516e2 = function3;
                i10 = i4 & 32;
                if (i10 != 0) {
                    if ((196608 & i3) == 0) {
                        z3 = z2;
                        if (composerMo14944y.mo14938s(z3)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i5 |= i11;
                    }
                    if ((1572864 & i3) == 0) {
                        if ((i4 & 64) == 0) {
                            datePickerColors2 = datePickerColors;
                            if (composerMo14944y.mo14935p(datePickerColors2)) {
                            }
                            i5 |= i16;
                        } else {
                            datePickerColors2 = datePickerColors;
                        }
                        i5 |= i16;
                    } else {
                        datePickerColors2 = datePickerColors;
                    }
                    if ((599187 & i5) == 599186) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i4 & 4) != 0) {
                                objMo14909L = composerMo14944y.mo14909L();
                                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                    objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                    composerMo14944y.mo14902E(objMo14909L);
                                }
                                datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                                i5 &= -897;
                            }
                            if (i6 != 0) {
                                i12 = 54;
                                function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11573b(Composer composer2, int i115) {
                                        if ((i115 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-162164694, i115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                        }
                                        DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11573b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            } else {
                                i12 = 54;
                            }
                            if (i8 != 0) {
                                function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11574b(Composer composer2, int i115) {
                                        if ((i115 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-185279404, i115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                        }
                                        DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11574b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, i12);
                            }
                            if (i10 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                                function4 = function2M16516e;
                                z4 = z3;
                            } else {
                                function4 = function2M16516e;
                                z4 = z3;
                                datePickerColorsM11400c = datePickerColors2;
                            }
                        } else {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i4 & 4) != 0) {
                                objMo14909L = composerMo14944y.mo14909L();
                                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                    objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                    composerMo14944y.mo14902E(objMo14909L);
                                }
                                datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                                i5 &= -897;
                            }
                            if (i6 != 0) {
                                i12 = 54;
                                function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11573b(Composer composer2, int i115) {
                                        if ((i115 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-162164694, i115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                        }
                                        DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11573b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            } else {
                                i12 = 54;
                            }
                            if (i8 != 0) {
                                function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11574b(Composer composer2, int i115) {
                                        if ((i115 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-185279404, i115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                        }
                                        DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11574b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, i12);
                            }
                            if (i10 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                                function4 = function2M16516e;
                                z4 = z3;
                            } else {
                                function4 = function2M16516e;
                                z4 = z3;
                                datePickerColorsM11400c = datePickerColors2;
                            }
                        }
                        i13 = i5;
                        Function2 function12 = function2M16516e2;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(650830774, i13, -1, "androidx.compose.material3.DateRangePicker (DateRangePicker.kt:113)");
                        }
                        localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
                        zMo14935p = composerMo14944y.mo14935p(localeM10987a);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        final CalendarModel calendarModel5 = (CalendarModel) objMo14909L2;
                        composerMo14944y.mo14936q(-1454747621);
                        if (z4) {
                            composableLambdaM16516e = ComposableLambdaKt.m16516e(-1490010652, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11575b(Composer composer2, int i115) {
                                    if ((i115 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1490010652, i115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:123)");
                                    }
                                    Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                    int iMo11600e = dateRangePickerState.mo11600e();
                                    boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                                    final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                                    Object objMo14909L3 = composer2.mo14909L();
                                    if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                        objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4$1$1
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m11576b(int i116) {
                                                dateRangePickerState2.mo11599d(i116);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m11576b(((DisplayMode) obj).getValue());
                                                return Unit.f175455a;
                                            }
                                        };
                                        composer2.mo14902E(objMo14909L3);
                                    }
                                    DatePickerKt.m11440h(modifierM5390h, iMo11600e, (Function1) objMo14909L3, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11575b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            composableLambdaM16516e = null;
                        }
                        ComposableLambda composableLambda5 = composableLambdaM16516e;
                        composerMo14944y.mo14933n();
                        DatePickerModalTokens datePickerModalTokens5 = DatePickerModalTokens.f22940a;
                        int i115 = ((i13 >> 3) & 14) | 14155776;
                        int i116 = i13 >> 6;
                        DatePickerKt.m11433a(modifier2, function4, function12, composableLambda5, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens5.m14126v(), composerMo14944y, 6), C1840Dp.m23553h(datePickerModalTokens5.m14125u() - f17601d), ComposableLambdaKt.m16516e(-57534331, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11577b(Composer composer2, int i117) {
                                if ((i117 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-57534331, i117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:137)");
                                }
                                Long lMo11604k = dateRangePickerState.mo11604k();
                                Long lMo11602h = dateRangePickerState.mo11602h();
                                long jM11601f = dateRangePickerState.m11601f();
                                int iMo11600e = dateRangePickerState.mo11600e();
                                boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                                final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function2<Long, Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$1$1
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11578b(Long l2, Long l3) {
                                            try {
                                                dateRangePickerState2.mo11603i(l2, l3);
                                            } catch (IllegalArgumentException unused) {
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m11578b((Long) obj, (Long) obj2);
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                Function2 function13 = (Function2) objMo14909L3;
                                boolean zMo14935p3 = composer2.mo14935p(dateRangePickerState);
                                final DateRangePickerState dateRangePickerState3 = dateRangePickerState;
                                Object objMo14909L4 = composer2.mo14909L();
                                if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$2$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11579b(long j3) {
                                            dateRangePickerState3.m11596a(j3);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11579b(((Number) obj).longValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L4);
                                }
                                DateRangePickerKt.m11560c(lMo11604k, lMo11602h, jM11601f, iMo11600e, function13, (Function1) objMo14909L4, calendarModel5, dateRangePickerState.m11598c(), datePickerFormatter3, dateRangePickerState.m11597b(), datePickerColorsM11400c, composer2, 0, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11577b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, i115 | (i116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i116 & 896) | (i116 & 57344));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function2M16516e = function4;
                        modifier3 = modifier2;
                        z5 = z4;
                        function5 = function12;
                        datePickerFormatter2 = datePickerFormatter3;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i4 & 4) != 0) {
                                objMo14909L = composerMo14944y.mo14909L();
                                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                    objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                    composerMo14944y.mo14902E(objMo14909L);
                                }
                                datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                                i5 &= -897;
                            }
                            if (i6 != 0) {
                                i12 = 54;
                                function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11573b(Composer composer2, int i117) {
                                        if ((i117 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-162164694, i117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                        }
                                        DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11573b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            } else {
                                i12 = 54;
                            }
                            if (i8 != 0) {
                                function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11574b(Composer composer2, int i117) {
                                        if ((i117 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-185279404, i117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                        }
                                        DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11574b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, i12);
                            }
                            if (i10 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                                function4 = function2M16516e;
                                z4 = z3;
                            } else {
                                function4 = function2M16516e;
                                z4 = z3;
                                datePickerColorsM11400c = datePickerColors2;
                            }
                        } else {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i4 & 4) != 0) {
                                objMo14909L = composerMo14944y.mo14909L();
                                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                    objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                    composerMo14944y.mo14902E(objMo14909L);
                                }
                                datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                                i5 &= -897;
                            }
                            if (i6 != 0) {
                                i12 = 54;
                                function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11573b(Composer composer2, int i117) {
                                        if ((i117 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-162164694, i117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                        }
                                        DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11573b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            } else {
                                i12 = 54;
                            }
                            if (i8 != 0) {
                                function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11574b(Composer composer2, int i117) {
                                        if ((i117 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-185279404, i117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                        }
                                        DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11574b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, i12);
                            }
                            if (i10 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                                function4 = function2M16516e;
                                z4 = z3;
                            } else {
                                function4 = function2M16516e;
                                z4 = z3;
                                datePickerColorsM11400c = datePickerColors2;
                            }
                        }
                        i13 = i5;
                        Function2 function13 = function2M16516e2;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(650830774, i13, -1, "androidx.compose.material3.DateRangePicker (DateRangePicker.kt:113)");
                        }
                        localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
                        zMo14935p = composerMo14944y.mo14935p(localeM10987a);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        final CalendarModel calendarModel6 = (CalendarModel) objMo14909L2;
                        composerMo14944y.mo14936q(-1454747621);
                        if (z4) {
                            composableLambdaM16516e = ComposableLambdaKt.m16516e(-1490010652, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11575b(Composer composer2, int i117) {
                                    if ((i117 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1490010652, i117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:123)");
                                    }
                                    Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                    int iMo11600e = dateRangePickerState.mo11600e();
                                    boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                                    final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                                    Object objMo14909L3 = composer2.mo14909L();
                                    if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                        objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4$1$1
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m11576b(int i118) {
                                                dateRangePickerState2.mo11599d(i118);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m11576b(((DisplayMode) obj).getValue());
                                                return Unit.f175455a;
                                            }
                                        };
                                        composer2.mo14902E(objMo14909L3);
                                    }
                                    DatePickerKt.m11440h(modifierM5390h, iMo11600e, (Function1) objMo14909L3, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11575b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            composableLambdaM16516e = null;
                        }
                        ComposableLambda composableLambda6 = composableLambdaM16516e;
                        composerMo14944y.mo14933n();
                        DatePickerModalTokens datePickerModalTokens6 = DatePickerModalTokens.f22940a;
                        int i117 = ((i13 >> 3) & 14) | 14155776;
                        int i118 = i13 >> 6;
                        DatePickerKt.m11433a(modifier2, function4, function13, composableLambda6, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens6.m14126v(), composerMo14944y, 6), C1840Dp.m23553h(datePickerModalTokens6.m14125u() - f17601d), ComposableLambdaKt.m16516e(-57534331, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11577b(Composer composer2, int i119) {
                                if ((i119 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-57534331, i119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:137)");
                                }
                                Long lMo11604k = dateRangePickerState.mo11604k();
                                Long lMo11602h = dateRangePickerState.mo11602h();
                                long jM11601f = dateRangePickerState.m11601f();
                                int iMo11600e = dateRangePickerState.mo11600e();
                                boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                                final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function2<Long, Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$1$1
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11578b(Long l2, Long l3) {
                                            try {
                                                dateRangePickerState2.mo11603i(l2, l3);
                                            } catch (IllegalArgumentException unused) {
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m11578b((Long) obj, (Long) obj2);
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                Function2 function14 = (Function2) objMo14909L3;
                                boolean zMo14935p3 = composer2.mo14935p(dateRangePickerState);
                                final DateRangePickerState dateRangePickerState3 = dateRangePickerState;
                                Object objMo14909L4 = composer2.mo14909L();
                                if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$2$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11579b(long j3) {
                                            dateRangePickerState3.m11596a(j3);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11579b(((Number) obj).longValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L4);
                                }
                                DateRangePickerKt.m11560c(lMo11604k, lMo11602h, jM11601f, iMo11600e, function14, (Function1) objMo14909L4, calendarModel6, dateRangePickerState.m11598c(), datePickerFormatter3, dateRangePickerState.m11597b(), datePickerColorsM11400c, composer2, 0, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11577b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, i117 | (i118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i118 & 896) | (i118 & 57344));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function2M16516e = function4;
                        modifier3 = modifier2;
                        z5 = z4;
                        function5 = function13;
                        datePickerFormatter2 = datePickerFormatter3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final DatePickerFormatter datePickerFormatter6 = datePickerFormatter2;
                        final Function2 function14 = function2M16516e;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11580b(Composer composer2, int i20) {
                                DateRangePickerKt.m11558a(dateRangePickerState, modifier3, datePickerFormatter6, function14, function5, z5, datePickerColorsM11400c, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11580b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                z3 = z2;
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        datePickerColors2 = datePickerColors;
                        if (composerMo14944y.mo14935p(datePickerColors2)) {
                        }
                        i5 |= i16;
                    } else {
                        datePickerColors2 = datePickerColors;
                    }
                    i5 |= i16;
                } else {
                    datePickerColors2 = datePickerColors;
                }
                if ((599187 & i5) == 599186) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                            i5 &= -897;
                        }
                        if (i6 != 0) {
                            i12 = 54;
                            function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11573b(Composer composer2, int i119) {
                                    if ((i119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-162164694, i119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11573b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11574b(Composer composer2, int i119) {
                                    if ((i119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-185279404, i119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11574b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, i12);
                        }
                        if (i10 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                            function4 = function2M16516e;
                            z4 = z3;
                        } else {
                            function4 = function2M16516e;
                            z4 = z3;
                            datePickerColorsM11400c = datePickerColors2;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                            i5 &= -897;
                        }
                        if (i6 != 0) {
                            i12 = 54;
                            function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11573b(Composer composer2, int i119) {
                                    if ((i119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-162164694, i119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11573b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11574b(Composer composer2, int i119) {
                                    if ((i119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-185279404, i119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11574b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, i12);
                        }
                        if (i10 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                            function4 = function2M16516e;
                            z4 = z3;
                        } else {
                            function4 = function2M16516e;
                            z4 = z3;
                            datePickerColorsM11400c = datePickerColors2;
                        }
                    }
                    i13 = i5;
                    Function2 function15 = function2M16516e2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(650830774, i13, -1, "androidx.compose.material3.DateRangePicker (DateRangePicker.kt:113)");
                    }
                    localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
                    zMo14935p = composerMo14944y.mo14935p(localeM10987a);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final CalendarModel calendarModel7 = (CalendarModel) objMo14909L2;
                    composerMo14944y.mo14936q(-1454747621);
                    if (z4) {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(-1490010652, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11575b(Composer composer2, int i119) {
                                if ((i119 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1490010652, i119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:123)");
                                }
                                Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                int iMo11600e = dateRangePickerState.mo11600e();
                                boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                                final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11576b(int i1110) {
                                            dateRangePickerState2.mo11599d(i1110);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11576b(((DisplayMode) obj).getValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                DatePickerKt.m11440h(modifierM5390h, iMo11600e, (Function1) objMo14909L3, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11575b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        composableLambdaM16516e = null;
                    }
                    ComposableLambda composableLambda7 = composableLambdaM16516e;
                    composerMo14944y.mo14933n();
                    DatePickerModalTokens datePickerModalTokens7 = DatePickerModalTokens.f22940a;
                    int i119 = ((i13 >> 3) & 14) | 14155776;
                    int i1110 = i13 >> 6;
                    DatePickerKt.m11433a(modifier2, function4, function15, composableLambda7, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens7.m14126v(), composerMo14944y, 6), C1840Dp.m23553h(datePickerModalTokens7.m14125u() - f17601d), ComposableLambdaKt.m16516e(-57534331, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11577b(Composer composer2, int i1111) {
                            if ((i1111 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-57534331, i1111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:137)");
                            }
                            Long lMo11604k = dateRangePickerState.mo11604k();
                            Long lMo11602h = dateRangePickerState.mo11602h();
                            long jM11601f = dateRangePickerState.m11601f();
                            int iMo11600e = dateRangePickerState.mo11600e();
                            boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                            final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function2<Long, Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11578b(Long l2, Long l3) {
                                        try {
                                            dateRangePickerState2.mo11603i(l2, l3);
                                        } catch (IllegalArgumentException unused) {
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11578b((Long) obj, (Long) obj2);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Function2 function16 = (Function2) objMo14909L3;
                            boolean zMo14935p3 = composer2.mo14935p(dateRangePickerState);
                            final DateRangePickerState dateRangePickerState3 = dateRangePickerState;
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$2$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11579b(long j3) {
                                        dateRangePickerState3.m11596a(j3);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11579b(((Number) obj).longValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            DateRangePickerKt.m11560c(lMo11604k, lMo11602h, jM11601f, iMo11600e, function16, (Function1) objMo14909L4, calendarModel7, dateRangePickerState.m11598c(), datePickerFormatter3, dateRangePickerState.m11597b(), datePickerColorsM11400c, composer2, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11577b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, i119 | (i1110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1110 & 896) | (i1110 & 57344));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function2M16516e = function4;
                    modifier3 = modifier2;
                    z5 = z4;
                    function5 = function15;
                    datePickerFormatter2 = datePickerFormatter3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                            i5 &= -897;
                        }
                        if (i6 != 0) {
                            i12 = 54;
                            function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11573b(Composer composer2, int i1111) {
                                    if ((i1111 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-162164694, i1111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11573b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11574b(Composer composer2, int i1111) {
                                    if ((i1111 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-185279404, i1111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11574b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, i12);
                        }
                        if (i10 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                            function4 = function2M16516e;
                            z4 = z3;
                        } else {
                            function4 = function2M16516e;
                            z4 = z3;
                            datePickerColorsM11400c = datePickerColors2;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                            i5 &= -897;
                        }
                        if (i6 != 0) {
                            i12 = 54;
                            function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11573b(Composer composer2, int i1111) {
                                    if ((i1111 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-162164694, i1111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11573b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11574b(Composer composer2, int i1111) {
                                    if ((i1111 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-185279404, i1111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11574b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, i12);
                        }
                        if (i10 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                            function4 = function2M16516e;
                            z4 = z3;
                        } else {
                            function4 = function2M16516e;
                            z4 = z3;
                            datePickerColorsM11400c = datePickerColors2;
                        }
                    }
                    i13 = i5;
                    Function2 function16 = function2M16516e2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(650830774, i13, -1, "androidx.compose.material3.DateRangePicker (DateRangePicker.kt:113)");
                    }
                    localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
                    zMo14935p = composerMo14944y.mo14935p(localeM10987a);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final CalendarModel calendarModel8 = (CalendarModel) objMo14909L2;
                    composerMo14944y.mo14936q(-1454747621);
                    if (z4) {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(-1490010652, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11575b(Composer composer2, int i1111) {
                                if ((i1111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1490010652, i1111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:123)");
                                }
                                Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                int iMo11600e = dateRangePickerState.mo11600e();
                                boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                                final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11576b(int i1112) {
                                            dateRangePickerState2.mo11599d(i1112);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11576b(((DisplayMode) obj).getValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                DatePickerKt.m11440h(modifierM5390h, iMo11600e, (Function1) objMo14909L3, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11575b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        composableLambdaM16516e = null;
                    }
                    ComposableLambda composableLambda8 = composableLambdaM16516e;
                    composerMo14944y.mo14933n();
                    DatePickerModalTokens datePickerModalTokens8 = DatePickerModalTokens.f22940a;
                    int i1111 = ((i13 >> 3) & 14) | 14155776;
                    int i1112 = i13 >> 6;
                    DatePickerKt.m11433a(modifier2, function4, function16, composableLambda8, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens8.m14126v(), composerMo14944y, 6), C1840Dp.m23553h(datePickerModalTokens8.m14125u() - f17601d), ComposableLambdaKt.m16516e(-57534331, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11577b(Composer composer2, int i1113) {
                            if ((i1113 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-57534331, i1113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:137)");
                            }
                            Long lMo11604k = dateRangePickerState.mo11604k();
                            Long lMo11602h = dateRangePickerState.mo11602h();
                            long jM11601f = dateRangePickerState.m11601f();
                            int iMo11600e = dateRangePickerState.mo11600e();
                            boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                            final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function2<Long, Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11578b(Long l2, Long l3) {
                                        try {
                                            dateRangePickerState2.mo11603i(l2, l3);
                                        } catch (IllegalArgumentException unused) {
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11578b((Long) obj, (Long) obj2);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Function2 function17 = (Function2) objMo14909L3;
                            boolean zMo14935p3 = composer2.mo14935p(dateRangePickerState);
                            final DateRangePickerState dateRangePickerState3 = dateRangePickerState;
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$2$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11579b(long j3) {
                                        dateRangePickerState3.m11596a(j3);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11579b(((Number) obj).longValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            DateRangePickerKt.m11560c(lMo11604k, lMo11602h, jM11601f, iMo11600e, function17, (Function1) objMo14909L4, calendarModel8, dateRangePickerState.m11598c(), datePickerFormatter3, dateRangePickerState.m11597b(), datePickerColorsM11400c, composer2, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11577b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, i1111 | (i1112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1112 & 896) | (i1112 & 57344));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function2M16516e = function4;
                    modifier3 = modifier2;
                    z5 = z4;
                    function5 = function16;
                    datePickerFormatter2 = datePickerFormatter3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final DatePickerFormatter datePickerFormatter7 = datePickerFormatter2;
                    final Function2 function17 = function2M16516e;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11580b(Composer composer2, int i20) {
                            DateRangePickerKt.m11558a(dateRangePickerState, modifier3, datePickerFormatter7, function17, function5, z5, datePickerColorsM11400c, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11580b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            function2M16516e = function2;
            i8 = i4 & 16;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    function2M16516e2 = function3;
                    if (composerMo14944y.mo14911N(function2M16516e2)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 32;
                if (i10 != 0) {
                    if ((196608 & i3) == 0) {
                        z3 = z2;
                        if (composerMo14944y.mo14938s(z3)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i5 |= i11;
                    }
                    if ((1572864 & i3) == 0) {
                        if ((i4 & 64) == 0) {
                            datePickerColors2 = datePickerColors;
                            if (composerMo14944y.mo14935p(datePickerColors2)) {
                            }
                            i5 |= i16;
                        } else {
                            datePickerColors2 = datePickerColors;
                        }
                        i5 |= i16;
                    } else {
                        datePickerColors2 = datePickerColors;
                    }
                    if ((599187 & i5) == 599186) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i4 & 4) != 0) {
                                objMo14909L = composerMo14944y.mo14909L();
                                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                    objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                    composerMo14944y.mo14902E(objMo14909L);
                                }
                                datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                                i5 &= -897;
                            }
                            if (i6 != 0) {
                                i12 = 54;
                                function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11573b(Composer composer2, int i1113) {
                                        if ((i1113 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-162164694, i1113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                        }
                                        DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11573b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            } else {
                                i12 = 54;
                            }
                            if (i8 != 0) {
                                function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11574b(Composer composer2, int i1113) {
                                        if ((i1113 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-185279404, i1113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                        }
                                        DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11574b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, i12);
                            }
                            if (i10 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                                function4 = function2M16516e;
                                z4 = z3;
                            } else {
                                function4 = function2M16516e;
                                z4 = z3;
                                datePickerColorsM11400c = datePickerColors2;
                            }
                        } else {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i4 & 4) != 0) {
                                objMo14909L = composerMo14944y.mo14909L();
                                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                    objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                    composerMo14944y.mo14902E(objMo14909L);
                                }
                                datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                                i5 &= -897;
                            }
                            if (i6 != 0) {
                                i12 = 54;
                                function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11573b(Composer composer2, int i1113) {
                                        if ((i1113 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-162164694, i1113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                        }
                                        DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11573b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            } else {
                                i12 = 54;
                            }
                            if (i8 != 0) {
                                function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11574b(Composer composer2, int i1113) {
                                        if ((i1113 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-185279404, i1113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                        }
                                        DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11574b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, i12);
                            }
                            if (i10 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                                function4 = function2M16516e;
                                z4 = z3;
                            } else {
                                function4 = function2M16516e;
                                z4 = z3;
                                datePickerColorsM11400c = datePickerColors2;
                            }
                        }
                        i13 = i5;
                        Function2 function18 = function2M16516e2;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(650830774, i13, -1, "androidx.compose.material3.DateRangePicker (DateRangePicker.kt:113)");
                        }
                        localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
                        zMo14935p = composerMo14944y.mo14935p(localeM10987a);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        final CalendarModel calendarModel9 = (CalendarModel) objMo14909L2;
                        composerMo14944y.mo14936q(-1454747621);
                        if (z4) {
                            composableLambdaM16516e = ComposableLambdaKt.m16516e(-1490010652, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11575b(Composer composer2, int i1113) {
                                    if ((i1113 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1490010652, i1113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:123)");
                                    }
                                    Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                    int iMo11600e = dateRangePickerState.mo11600e();
                                    boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                                    final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                                    Object objMo14909L3 = composer2.mo14909L();
                                    if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                        objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4$1$1
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m11576b(int i1114) {
                                                dateRangePickerState2.mo11599d(i1114);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m11576b(((DisplayMode) obj).getValue());
                                                return Unit.f175455a;
                                            }
                                        };
                                        composer2.mo14902E(objMo14909L3);
                                    }
                                    DatePickerKt.m11440h(modifierM5390h, iMo11600e, (Function1) objMo14909L3, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11575b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            composableLambdaM16516e = null;
                        }
                        ComposableLambda composableLambda9 = composableLambdaM16516e;
                        composerMo14944y.mo14933n();
                        DatePickerModalTokens datePickerModalTokens9 = DatePickerModalTokens.f22940a;
                        int i1113 = ((i13 >> 3) & 14) | 14155776;
                        int i1114 = i13 >> 6;
                        DatePickerKt.m11433a(modifier2, function4, function18, composableLambda9, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens9.m14126v(), composerMo14944y, 6), C1840Dp.m23553h(datePickerModalTokens9.m14125u() - f17601d), ComposableLambdaKt.m16516e(-57534331, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11577b(Composer composer2, int i1115) {
                                if ((i1115 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-57534331, i1115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:137)");
                                }
                                Long lMo11604k = dateRangePickerState.mo11604k();
                                Long lMo11602h = dateRangePickerState.mo11602h();
                                long jM11601f = dateRangePickerState.m11601f();
                                int iMo11600e = dateRangePickerState.mo11600e();
                                boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                                final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function2<Long, Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$1$1
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11578b(Long l2, Long l3) {
                                            try {
                                                dateRangePickerState2.mo11603i(l2, l3);
                                            } catch (IllegalArgumentException unused) {
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m11578b((Long) obj, (Long) obj2);
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                Function2 function19 = (Function2) objMo14909L3;
                                boolean zMo14935p3 = composer2.mo14935p(dateRangePickerState);
                                final DateRangePickerState dateRangePickerState3 = dateRangePickerState;
                                Object objMo14909L4 = composer2.mo14909L();
                                if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$2$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11579b(long j3) {
                                            dateRangePickerState3.m11596a(j3);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11579b(((Number) obj).longValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L4);
                                }
                                DateRangePickerKt.m11560c(lMo11604k, lMo11602h, jM11601f, iMo11600e, function19, (Function1) objMo14909L4, calendarModel9, dateRangePickerState.m11598c(), datePickerFormatter3, dateRangePickerState.m11597b(), datePickerColorsM11400c, composer2, 0, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11577b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, i1113 | (i1114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1114 & 896) | (i1114 & 57344));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function2M16516e = function4;
                        modifier3 = modifier2;
                        z5 = z4;
                        function5 = function18;
                        datePickerFormatter2 = datePickerFormatter3;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i4 & 4) != 0) {
                                objMo14909L = composerMo14944y.mo14909L();
                                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                    objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                    composerMo14944y.mo14902E(objMo14909L);
                                }
                                datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                                i5 &= -897;
                            }
                            if (i6 != 0) {
                                i12 = 54;
                                function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11573b(Composer composer2, int i1115) {
                                        if ((i1115 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-162164694, i1115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                        }
                                        DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11573b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            } else {
                                i12 = 54;
                            }
                            if (i8 != 0) {
                                function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11574b(Composer composer2, int i1115) {
                                        if ((i1115 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-185279404, i1115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                        }
                                        DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11574b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, i12);
                            }
                            if (i10 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                                function4 = function2M16516e;
                                z4 = z3;
                            } else {
                                function4 = function2M16516e;
                                z4 = z3;
                                datePickerColorsM11400c = datePickerColors2;
                            }
                        } else {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i4 & 4) != 0) {
                                objMo14909L = composerMo14944y.mo14909L();
                                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                    objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                    composerMo14944y.mo14902E(objMo14909L);
                                }
                                datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                                i5 &= -897;
                            }
                            if (i6 != 0) {
                                i12 = 54;
                                function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11573b(Composer composer2, int i1115) {
                                        if ((i1115 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-162164694, i1115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                        }
                                        DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11573b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            } else {
                                i12 = 54;
                            }
                            if (i8 != 0) {
                                function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11574b(Composer composer2, int i1115) {
                                        if ((i1115 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-185279404, i1115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                        }
                                        DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11574b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, i12);
                            }
                            if (i10 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                                function4 = function2M16516e;
                                z4 = z3;
                            } else {
                                function4 = function2M16516e;
                                z4 = z3;
                                datePickerColorsM11400c = datePickerColors2;
                            }
                        }
                        i13 = i5;
                        Function2 function19 = function2M16516e2;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(650830774, i13, -1, "androidx.compose.material3.DateRangePicker (DateRangePicker.kt:113)");
                        }
                        localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
                        zMo14935p = composerMo14944y.mo14935p(localeM10987a);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        final CalendarModel calendarModel10 = (CalendarModel) objMo14909L2;
                        composerMo14944y.mo14936q(-1454747621);
                        if (z4) {
                            composableLambdaM16516e = ComposableLambdaKt.m16516e(-1490010652, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11575b(Composer composer2, int i1115) {
                                    if ((i1115 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1490010652, i1115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:123)");
                                    }
                                    Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                    int iMo11600e = dateRangePickerState.mo11600e();
                                    boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                                    final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                                    Object objMo14909L3 = composer2.mo14909L();
                                    if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                        objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4$1$1
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m11576b(int i1116) {
                                                dateRangePickerState2.mo11599d(i1116);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m11576b(((DisplayMode) obj).getValue());
                                                return Unit.f175455a;
                                            }
                                        };
                                        composer2.mo14902E(objMo14909L3);
                                    }
                                    DatePickerKt.m11440h(modifierM5390h, iMo11600e, (Function1) objMo14909L3, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11575b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            composableLambdaM16516e = null;
                        }
                        ComposableLambda composableLambda10 = composableLambdaM16516e;
                        composerMo14944y.mo14933n();
                        DatePickerModalTokens datePickerModalTokens10 = DatePickerModalTokens.f22940a;
                        int i1115 = ((i13 >> 3) & 14) | 14155776;
                        int i1116 = i13 >> 6;
                        DatePickerKt.m11433a(modifier2, function4, function19, composableLambda10, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens10.m14126v(), composerMo14944y, 6), C1840Dp.m23553h(datePickerModalTokens10.m14125u() - f17601d), ComposableLambdaKt.m16516e(-57534331, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11577b(Composer composer2, int i1117) {
                                if ((i1117 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-57534331, i1117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:137)");
                                }
                                Long lMo11604k = dateRangePickerState.mo11604k();
                                Long lMo11602h = dateRangePickerState.mo11602h();
                                long jM11601f = dateRangePickerState.m11601f();
                                int iMo11600e = dateRangePickerState.mo11600e();
                                boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                                final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function2<Long, Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$1$1
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11578b(Long l2, Long l3) {
                                            try {
                                                dateRangePickerState2.mo11603i(l2, l3);
                                            } catch (IllegalArgumentException unused) {
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m11578b((Long) obj, (Long) obj2);
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                Function2 function110 = (Function2) objMo14909L3;
                                boolean zMo14935p3 = composer2.mo14935p(dateRangePickerState);
                                final DateRangePickerState dateRangePickerState3 = dateRangePickerState;
                                Object objMo14909L4 = composer2.mo14909L();
                                if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$2$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11579b(long j3) {
                                            dateRangePickerState3.m11596a(j3);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11579b(((Number) obj).longValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L4);
                                }
                                DateRangePickerKt.m11560c(lMo11604k, lMo11602h, jM11601f, iMo11600e, function110, (Function1) objMo14909L4, calendarModel10, dateRangePickerState.m11598c(), datePickerFormatter3, dateRangePickerState.m11597b(), datePickerColorsM11400c, composer2, 0, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11577b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, i1115 | (i1116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1116 & 896) | (i1116 & 57344));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function2M16516e = function4;
                        modifier3 = modifier2;
                        z5 = z4;
                        function5 = function19;
                        datePickerFormatter2 = datePickerFormatter3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final DatePickerFormatter datePickerFormatter8 = datePickerFormatter2;
                        final Function2 function110 = function2M16516e;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11580b(Composer composer2, int i20) {
                                DateRangePickerKt.m11558a(dateRangePickerState, modifier3, datePickerFormatter8, function110, function5, z5, datePickerColorsM11400c, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11580b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                z3 = z2;
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        datePickerColors2 = datePickerColors;
                        if (composerMo14944y.mo14935p(datePickerColors2)) {
                        }
                        i5 |= i16;
                    } else {
                        datePickerColors2 = datePickerColors;
                    }
                    i5 |= i16;
                } else {
                    datePickerColors2 = datePickerColors;
                }
                if ((599187 & i5) == 599186) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                            i5 &= -897;
                        }
                        if (i6 != 0) {
                            i12 = 54;
                            function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11573b(Composer composer2, int i1117) {
                                    if ((i1117 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-162164694, i1117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11573b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11574b(Composer composer2, int i1117) {
                                    if ((i1117 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-185279404, i1117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11574b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, i12);
                        }
                        if (i10 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                            function4 = function2M16516e;
                            z4 = z3;
                        } else {
                            function4 = function2M16516e;
                            z4 = z3;
                            datePickerColorsM11400c = datePickerColors2;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                            i5 &= -897;
                        }
                        if (i6 != 0) {
                            i12 = 54;
                            function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11573b(Composer composer2, int i1117) {
                                    if ((i1117 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-162164694, i1117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11573b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11574b(Composer composer2, int i1117) {
                                    if ((i1117 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-185279404, i1117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11574b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, i12);
                        }
                        if (i10 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                            function4 = function2M16516e;
                            z4 = z3;
                        } else {
                            function4 = function2M16516e;
                            z4 = z3;
                            datePickerColorsM11400c = datePickerColors2;
                        }
                    }
                    i13 = i5;
                    Function2 function111 = function2M16516e2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(650830774, i13, -1, "androidx.compose.material3.DateRangePicker (DateRangePicker.kt:113)");
                    }
                    localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
                    zMo14935p = composerMo14944y.mo14935p(localeM10987a);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final CalendarModel calendarModel11 = (CalendarModel) objMo14909L2;
                    composerMo14944y.mo14936q(-1454747621);
                    if (z4) {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(-1490010652, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11575b(Composer composer2, int i1117) {
                                if ((i1117 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1490010652, i1117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:123)");
                                }
                                Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                int iMo11600e = dateRangePickerState.mo11600e();
                                boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                                final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11576b(int i1118) {
                                            dateRangePickerState2.mo11599d(i1118);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11576b(((DisplayMode) obj).getValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                DatePickerKt.m11440h(modifierM5390h, iMo11600e, (Function1) objMo14909L3, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11575b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        composableLambdaM16516e = null;
                    }
                    ComposableLambda composableLambda11 = composableLambdaM16516e;
                    composerMo14944y.mo14933n();
                    DatePickerModalTokens datePickerModalTokens11 = DatePickerModalTokens.f22940a;
                    int i1117 = ((i13 >> 3) & 14) | 14155776;
                    int i1118 = i13 >> 6;
                    DatePickerKt.m11433a(modifier2, function4, function111, composableLambda11, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens11.m14126v(), composerMo14944y, 6), C1840Dp.m23553h(datePickerModalTokens11.m14125u() - f17601d), ComposableLambdaKt.m16516e(-57534331, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11577b(Composer composer2, int i1119) {
                            if ((i1119 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-57534331, i1119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:137)");
                            }
                            Long lMo11604k = dateRangePickerState.mo11604k();
                            Long lMo11602h = dateRangePickerState.mo11602h();
                            long jM11601f = dateRangePickerState.m11601f();
                            int iMo11600e = dateRangePickerState.mo11600e();
                            boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                            final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function2<Long, Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11578b(Long l2, Long l3) {
                                        try {
                                            dateRangePickerState2.mo11603i(l2, l3);
                                        } catch (IllegalArgumentException unused) {
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11578b((Long) obj, (Long) obj2);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Function2 function112 = (Function2) objMo14909L3;
                            boolean zMo14935p3 = composer2.mo14935p(dateRangePickerState);
                            final DateRangePickerState dateRangePickerState3 = dateRangePickerState;
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$2$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11579b(long j3) {
                                        dateRangePickerState3.m11596a(j3);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11579b(((Number) obj).longValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            DateRangePickerKt.m11560c(lMo11604k, lMo11602h, jM11601f, iMo11600e, function112, (Function1) objMo14909L4, calendarModel11, dateRangePickerState.m11598c(), datePickerFormatter3, dateRangePickerState.m11597b(), datePickerColorsM11400c, composer2, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11577b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, i1117 | (i1118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1118 & 896) | (i1118 & 57344));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function2M16516e = function4;
                    modifier3 = modifier2;
                    z5 = z4;
                    function5 = function111;
                    datePickerFormatter2 = datePickerFormatter3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                            i5 &= -897;
                        }
                        if (i6 != 0) {
                            i12 = 54;
                            function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11573b(Composer composer2, int i1119) {
                                    if ((i1119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-162164694, i1119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11573b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11574b(Composer composer2, int i1119) {
                                    if ((i1119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-185279404, i1119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11574b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, i12);
                        }
                        if (i10 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                            function4 = function2M16516e;
                            z4 = z3;
                        } else {
                            function4 = function2M16516e;
                            z4 = z3;
                            datePickerColorsM11400c = datePickerColors2;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                            i5 &= -897;
                        }
                        if (i6 != 0) {
                            i12 = 54;
                            function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11573b(Composer composer2, int i1119) {
                                    if ((i1119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-162164694, i1119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11573b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11574b(Composer composer2, int i1119) {
                                    if ((i1119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-185279404, i1119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11574b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, i12);
                        }
                        if (i10 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                            function4 = function2M16516e;
                            z4 = z3;
                        } else {
                            function4 = function2M16516e;
                            z4 = z3;
                            datePickerColorsM11400c = datePickerColors2;
                        }
                    }
                    i13 = i5;
                    Function2 function112 = function2M16516e2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(650830774, i13, -1, "androidx.compose.material3.DateRangePicker (DateRangePicker.kt:113)");
                    }
                    localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
                    zMo14935p = composerMo14944y.mo14935p(localeM10987a);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final CalendarModel calendarModel12 = (CalendarModel) objMo14909L2;
                    composerMo14944y.mo14936q(-1454747621);
                    if (z4) {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(-1490010652, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11575b(Composer composer2, int i1119) {
                                if ((i1119 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1490010652, i1119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:123)");
                                }
                                Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                int iMo11600e = dateRangePickerState.mo11600e();
                                boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                                final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11576b(int i11110) {
                                            dateRangePickerState2.mo11599d(i11110);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11576b(((DisplayMode) obj).getValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                DatePickerKt.m11440h(modifierM5390h, iMo11600e, (Function1) objMo14909L3, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11575b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        composableLambdaM16516e = null;
                    }
                    ComposableLambda composableLambda12 = composableLambdaM16516e;
                    composerMo14944y.mo14933n();
                    DatePickerModalTokens datePickerModalTokens12 = DatePickerModalTokens.f22940a;
                    int i1119 = ((i13 >> 3) & 14) | 14155776;
                    int i11110 = i13 >> 6;
                    DatePickerKt.m11433a(modifier2, function4, function112, composableLambda12, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens12.m14126v(), composerMo14944y, 6), C1840Dp.m23553h(datePickerModalTokens12.m14125u() - f17601d), ComposableLambdaKt.m16516e(-57534331, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11577b(Composer composer2, int i11111) {
                            if ((i11111 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-57534331, i11111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:137)");
                            }
                            Long lMo11604k = dateRangePickerState.mo11604k();
                            Long lMo11602h = dateRangePickerState.mo11602h();
                            long jM11601f = dateRangePickerState.m11601f();
                            int iMo11600e = dateRangePickerState.mo11600e();
                            boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                            final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function2<Long, Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11578b(Long l2, Long l3) {
                                        try {
                                            dateRangePickerState2.mo11603i(l2, l3);
                                        } catch (IllegalArgumentException unused) {
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11578b((Long) obj, (Long) obj2);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Function2 function113 = (Function2) objMo14909L3;
                            boolean zMo14935p3 = composer2.mo14935p(dateRangePickerState);
                            final DateRangePickerState dateRangePickerState3 = dateRangePickerState;
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$2$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11579b(long j3) {
                                        dateRangePickerState3.m11596a(j3);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11579b(((Number) obj).longValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            DateRangePickerKt.m11560c(lMo11604k, lMo11602h, jM11601f, iMo11600e, function113, (Function1) objMo14909L4, calendarModel12, dateRangePickerState.m11598c(), datePickerFormatter3, dateRangePickerState.m11597b(), datePickerColorsM11400c, composer2, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11577b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, i1119 | (i11110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11110 & 896) | (i11110 & 57344));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function2M16516e = function4;
                    modifier3 = modifier2;
                    z5 = z4;
                    function5 = function112;
                    datePickerFormatter2 = datePickerFormatter3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final DatePickerFormatter datePickerFormatter9 = datePickerFormatter2;
                    final Function2 function113 = function2M16516e;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11580b(Composer composer2, int i20) {
                            DateRangePickerKt.m11558a(dateRangePickerState, modifier3, datePickerFormatter9, function113, function5, z5, datePickerColorsM11400c, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11580b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            function2M16516e2 = function3;
            i10 = i4 & 32;
            if (i10 != 0) {
                if ((196608 & i3) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        datePickerColors2 = datePickerColors;
                        if (composerMo14944y.mo14935p(datePickerColors2)) {
                        }
                        i5 |= i16;
                    } else {
                        datePickerColors2 = datePickerColors;
                    }
                    i5 |= i16;
                } else {
                    datePickerColors2 = datePickerColors;
                }
                if ((599187 & i5) == 599186) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                            i5 &= -897;
                        }
                        if (i6 != 0) {
                            i12 = 54;
                            function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11573b(Composer composer2, int i11111) {
                                    if ((i11111 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-162164694, i11111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11573b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11574b(Composer composer2, int i11111) {
                                    if ((i11111 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-185279404, i11111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11574b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, i12);
                        }
                        if (i10 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                            function4 = function2M16516e;
                            z4 = z3;
                        } else {
                            function4 = function2M16516e;
                            z4 = z3;
                            datePickerColorsM11400c = datePickerColors2;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                            i5 &= -897;
                        }
                        if (i6 != 0) {
                            i12 = 54;
                            function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11573b(Composer composer2, int i11111) {
                                    if ((i11111 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-162164694, i11111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11573b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11574b(Composer composer2, int i11111) {
                                    if ((i11111 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-185279404, i11111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11574b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, i12);
                        }
                        if (i10 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                            function4 = function2M16516e;
                            z4 = z3;
                        } else {
                            function4 = function2M16516e;
                            z4 = z3;
                            datePickerColorsM11400c = datePickerColors2;
                        }
                    }
                    i13 = i5;
                    Function2 function114 = function2M16516e2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(650830774, i13, -1, "androidx.compose.material3.DateRangePicker (DateRangePicker.kt:113)");
                    }
                    localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
                    zMo14935p = composerMo14944y.mo14935p(localeM10987a);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final CalendarModel calendarModel13 = (CalendarModel) objMo14909L2;
                    composerMo14944y.mo14936q(-1454747621);
                    if (z4) {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(-1490010652, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11575b(Composer composer2, int i11111) {
                                if ((i11111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1490010652, i11111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:123)");
                                }
                                Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                int iMo11600e = dateRangePickerState.mo11600e();
                                boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                                final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11576b(int i11112) {
                                            dateRangePickerState2.mo11599d(i11112);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11576b(((DisplayMode) obj).getValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                DatePickerKt.m11440h(modifierM5390h, iMo11600e, (Function1) objMo14909L3, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11575b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        composableLambdaM16516e = null;
                    }
                    ComposableLambda composableLambda13 = composableLambdaM16516e;
                    composerMo14944y.mo14933n();
                    DatePickerModalTokens datePickerModalTokens13 = DatePickerModalTokens.f22940a;
                    int i11111 = ((i13 >> 3) & 14) | 14155776;
                    int i11112 = i13 >> 6;
                    DatePickerKt.m11433a(modifier2, function4, function114, composableLambda13, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens13.m14126v(), composerMo14944y, 6), C1840Dp.m23553h(datePickerModalTokens13.m14125u() - f17601d), ComposableLambdaKt.m16516e(-57534331, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11577b(Composer composer2, int i11113) {
                            if ((i11113 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-57534331, i11113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:137)");
                            }
                            Long lMo11604k = dateRangePickerState.mo11604k();
                            Long lMo11602h = dateRangePickerState.mo11602h();
                            long jM11601f = dateRangePickerState.m11601f();
                            int iMo11600e = dateRangePickerState.mo11600e();
                            boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                            final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function2<Long, Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11578b(Long l2, Long l3) {
                                        try {
                                            dateRangePickerState2.mo11603i(l2, l3);
                                        } catch (IllegalArgumentException unused) {
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11578b((Long) obj, (Long) obj2);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Function2 function115 = (Function2) objMo14909L3;
                            boolean zMo14935p3 = composer2.mo14935p(dateRangePickerState);
                            final DateRangePickerState dateRangePickerState3 = dateRangePickerState;
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$2$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11579b(long j3) {
                                        dateRangePickerState3.m11596a(j3);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11579b(((Number) obj).longValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            DateRangePickerKt.m11560c(lMo11604k, lMo11602h, jM11601f, iMo11600e, function115, (Function1) objMo14909L4, calendarModel13, dateRangePickerState.m11598c(), datePickerFormatter3, dateRangePickerState.m11597b(), datePickerColorsM11400c, composer2, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11577b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, i11111 | (i11112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11112 & 896) | (i11112 & 57344));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function2M16516e = function4;
                    modifier3 = modifier2;
                    z5 = z4;
                    function5 = function114;
                    datePickerFormatter2 = datePickerFormatter3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                            i5 &= -897;
                        }
                        if (i6 != 0) {
                            i12 = 54;
                            function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11573b(Composer composer2, int i11113) {
                                    if ((i11113 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-162164694, i11113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11573b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11574b(Composer composer2, int i11113) {
                                    if ((i11113 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-185279404, i11113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11574b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, i12);
                        }
                        if (i10 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                            function4 = function2M16516e;
                            z4 = z3;
                        } else {
                            function4 = function2M16516e;
                            z4 = z3;
                            datePickerColorsM11400c = datePickerColors2;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                            i5 &= -897;
                        }
                        if (i6 != 0) {
                            i12 = 54;
                            function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11573b(Composer composer2, int i11113) {
                                    if ((i11113 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-162164694, i11113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11573b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11574b(Composer composer2, int i11113) {
                                    if ((i11113 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-185279404, i11113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11574b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, i12);
                        }
                        if (i10 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                            function4 = function2M16516e;
                            z4 = z3;
                        } else {
                            function4 = function2M16516e;
                            z4 = z3;
                            datePickerColorsM11400c = datePickerColors2;
                        }
                    }
                    i13 = i5;
                    Function2 function115 = function2M16516e2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(650830774, i13, -1, "androidx.compose.material3.DateRangePicker (DateRangePicker.kt:113)");
                    }
                    localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
                    zMo14935p = composerMo14944y.mo14935p(localeM10987a);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final CalendarModel calendarModel14 = (CalendarModel) objMo14909L2;
                    composerMo14944y.mo14936q(-1454747621);
                    if (z4) {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(-1490010652, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11575b(Composer composer2, int i11113) {
                                if ((i11113 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1490010652, i11113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:123)");
                                }
                                Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                int iMo11600e = dateRangePickerState.mo11600e();
                                boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                                final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11576b(int i11114) {
                                            dateRangePickerState2.mo11599d(i11114);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11576b(((DisplayMode) obj).getValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                DatePickerKt.m11440h(modifierM5390h, iMo11600e, (Function1) objMo14909L3, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11575b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        composableLambdaM16516e = null;
                    }
                    ComposableLambda composableLambda14 = composableLambdaM16516e;
                    composerMo14944y.mo14933n();
                    DatePickerModalTokens datePickerModalTokens14 = DatePickerModalTokens.f22940a;
                    int i11113 = ((i13 >> 3) & 14) | 14155776;
                    int i11114 = i13 >> 6;
                    DatePickerKt.m11433a(modifier2, function4, function115, composableLambda14, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens14.m14126v(), composerMo14944y, 6), C1840Dp.m23553h(datePickerModalTokens14.m14125u() - f17601d), ComposableLambdaKt.m16516e(-57534331, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11577b(Composer composer2, int i11115) {
                            if ((i11115 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-57534331, i11115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:137)");
                            }
                            Long lMo11604k = dateRangePickerState.mo11604k();
                            Long lMo11602h = dateRangePickerState.mo11602h();
                            long jM11601f = dateRangePickerState.m11601f();
                            int iMo11600e = dateRangePickerState.mo11600e();
                            boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                            final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function2<Long, Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11578b(Long l2, Long l3) {
                                        try {
                                            dateRangePickerState2.mo11603i(l2, l3);
                                        } catch (IllegalArgumentException unused) {
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11578b((Long) obj, (Long) obj2);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Function2 function116 = (Function2) objMo14909L3;
                            boolean zMo14935p3 = composer2.mo14935p(dateRangePickerState);
                            final DateRangePickerState dateRangePickerState3 = dateRangePickerState;
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$2$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11579b(long j3) {
                                        dateRangePickerState3.m11596a(j3);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11579b(((Number) obj).longValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            DateRangePickerKt.m11560c(lMo11604k, lMo11602h, jM11601f, iMo11600e, function116, (Function1) objMo14909L4, calendarModel14, dateRangePickerState.m11598c(), datePickerFormatter3, dateRangePickerState.m11597b(), datePickerColorsM11400c, composer2, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11577b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, i11113 | (i11114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11114 & 896) | (i11114 & 57344));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function2M16516e = function4;
                    modifier3 = modifier2;
                    z5 = z4;
                    function5 = function115;
                    datePickerFormatter2 = datePickerFormatter3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final DatePickerFormatter datePickerFormatter10 = datePickerFormatter2;
                    final Function2 function116 = function2M16516e;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11580b(Composer composer2, int i20) {
                            DateRangePickerKt.m11558a(dateRangePickerState, modifier3, datePickerFormatter10, function116, function5, z5, datePickerColorsM11400c, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11580b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            z3 = z2;
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    datePickerColors2 = datePickerColors;
                    if (composerMo14944y.mo14935p(datePickerColors2)) {
                    }
                    i5 |= i16;
                } else {
                    datePickerColors2 = datePickerColors;
                }
                i5 |= i16;
            } else {
                datePickerColors2 = datePickerColors;
            }
            if ((599187 & i5) == 599186) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                        i5 &= -897;
                    }
                    if (i6 != 0) {
                        i12 = 54;
                        function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11573b(Composer composer2, int i11115) {
                                if ((i11115 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-162164694, i11115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                }
                                DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11573b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i12 = 54;
                    }
                    if (i8 != 0) {
                        function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11574b(Composer composer2, int i11115) {
                                if ((i11115 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-185279404, i11115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                }
                                DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11574b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, i12);
                    }
                    if (i10 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                        function4 = function2M16516e;
                        z4 = z3;
                    } else {
                        function4 = function2M16516e;
                        z4 = z3;
                        datePickerColorsM11400c = datePickerColors2;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                        i5 &= -897;
                    }
                    if (i6 != 0) {
                        i12 = 54;
                        function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11573b(Composer composer2, int i11115) {
                                if ((i11115 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-162164694, i11115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                }
                                DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11573b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i12 = 54;
                    }
                    if (i8 != 0) {
                        function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11574b(Composer composer2, int i11115) {
                                if ((i11115 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-185279404, i11115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                }
                                DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11574b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, i12);
                    }
                    if (i10 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                        function4 = function2M16516e;
                        z4 = z3;
                    } else {
                        function4 = function2M16516e;
                        z4 = z3;
                        datePickerColorsM11400c = datePickerColors2;
                    }
                }
                i13 = i5;
                Function2 function117 = function2M16516e2;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(650830774, i13, -1, "androidx.compose.material3.DateRangePicker (DateRangePicker.kt:113)");
                }
                localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
                zMo14935p = composerMo14944y.mo14935p(localeM10987a);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                final CalendarModel calendarModel15 = (CalendarModel) objMo14909L2;
                composerMo14944y.mo14936q(-1454747621);
                if (z4) {
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(-1490010652, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11575b(Composer composer2, int i11115) {
                            if ((i11115 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1490010652, i11115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:123)");
                            }
                            Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                            int iMo11600e = dateRangePickerState.mo11600e();
                            boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                            final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11576b(int i11116) {
                                        dateRangePickerState2.mo11599d(i11116);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11576b(((DisplayMode) obj).getValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            DatePickerKt.m11440h(modifierM5390h, iMo11600e, (Function1) objMo14909L3, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11575b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    composableLambdaM16516e = null;
                }
                ComposableLambda composableLambda15 = composableLambdaM16516e;
                composerMo14944y.mo14933n();
                DatePickerModalTokens datePickerModalTokens15 = DatePickerModalTokens.f22940a;
                int i11115 = ((i13 >> 3) & 14) | 14155776;
                int i11116 = i13 >> 6;
                DatePickerKt.m11433a(modifier2, function4, function117, composableLambda15, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens15.m14126v(), composerMo14944y, 6), C1840Dp.m23553h(datePickerModalTokens15.m14125u() - f17601d), ComposableLambdaKt.m16516e(-57534331, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11577b(Composer composer2, int i11117) {
                        if ((i11117 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-57534331, i11117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:137)");
                        }
                        Long lMo11604k = dateRangePickerState.mo11604k();
                        Long lMo11602h = dateRangePickerState.mo11602h();
                        long jM11601f = dateRangePickerState.m11601f();
                        int iMo11600e = dateRangePickerState.mo11600e();
                        boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                        final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                        Object objMo14909L3 = composer2.mo14909L();
                        if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function2<Long, Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11578b(Long l2, Long l3) {
                                    try {
                                        dateRangePickerState2.mo11603i(l2, l3);
                                    } catch (IllegalArgumentException unused) {
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11578b((Long) obj, (Long) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        Function2 function118 = (Function2) objMo14909L3;
                        boolean zMo14935p3 = composer2.mo14935p(dateRangePickerState);
                        final DateRangePickerState dateRangePickerState3 = dateRangePickerState;
                        Object objMo14909L4 = composer2.mo14909L();
                        if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$2$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11579b(long j3) {
                                    dateRangePickerState3.m11596a(j3);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11579b(((Number) obj).longValue());
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L4);
                        }
                        DateRangePickerKt.m11560c(lMo11604k, lMo11602h, jM11601f, iMo11600e, function118, (Function1) objMo14909L4, calendarModel15, dateRangePickerState.m11598c(), datePickerFormatter3, dateRangePickerState.m11597b(), datePickerColorsM11400c, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11577b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, i11115 | (i11116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11116 & 896) | (i11116 & 57344));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function2M16516e = function4;
                modifier3 = modifier2;
                z5 = z4;
                function5 = function117;
                datePickerFormatter2 = datePickerFormatter3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                        i5 &= -897;
                    }
                    if (i6 != 0) {
                        i12 = 54;
                        function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11573b(Composer composer2, int i11117) {
                                if ((i11117 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-162164694, i11117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                }
                                DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11573b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i12 = 54;
                    }
                    if (i8 != 0) {
                        function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11574b(Composer composer2, int i11117) {
                                if ((i11117 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-185279404, i11117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                }
                                DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11574b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, i12);
                    }
                    if (i10 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                        function4 = function2M16516e;
                        z4 = z3;
                    } else {
                        function4 = function2M16516e;
                        z4 = z3;
                        datePickerColorsM11400c = datePickerColors2;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                        i5 &= -897;
                    }
                    if (i6 != 0) {
                        i12 = 54;
                        function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11573b(Composer composer2, int i11117) {
                                if ((i11117 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-162164694, i11117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                }
                                DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11573b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i12 = 54;
                    }
                    if (i8 != 0) {
                        function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11574b(Composer composer2, int i11117) {
                                if ((i11117 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-185279404, i11117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                }
                                DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11574b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, i12);
                    }
                    if (i10 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                        function4 = function2M16516e;
                        z4 = z3;
                    } else {
                        function4 = function2M16516e;
                        z4 = z3;
                        datePickerColorsM11400c = datePickerColors2;
                    }
                }
                i13 = i5;
                Function2 function118 = function2M16516e2;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(650830774, i13, -1, "androidx.compose.material3.DateRangePicker (DateRangePicker.kt:113)");
                }
                localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
                zMo14935p = composerMo14944y.mo14935p(localeM10987a);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                final CalendarModel calendarModel16 = (CalendarModel) objMo14909L2;
                composerMo14944y.mo14936q(-1454747621);
                if (z4) {
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(-1490010652, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11575b(Composer composer2, int i11117) {
                            if ((i11117 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1490010652, i11117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:123)");
                            }
                            Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                            int iMo11600e = dateRangePickerState.mo11600e();
                            boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                            final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11576b(int i11118) {
                                        dateRangePickerState2.mo11599d(i11118);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11576b(((DisplayMode) obj).getValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            DatePickerKt.m11440h(modifierM5390h, iMo11600e, (Function1) objMo14909L3, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11575b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    composableLambdaM16516e = null;
                }
                ComposableLambda composableLambda16 = composableLambdaM16516e;
                composerMo14944y.mo14933n();
                DatePickerModalTokens datePickerModalTokens16 = DatePickerModalTokens.f22940a;
                int i11117 = ((i13 >> 3) & 14) | 14155776;
                int i11118 = i13 >> 6;
                DatePickerKt.m11433a(modifier2, function4, function118, composableLambda16, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens16.m14126v(), composerMo14944y, 6), C1840Dp.m23553h(datePickerModalTokens16.m14125u() - f17601d), ComposableLambdaKt.m16516e(-57534331, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11577b(Composer composer2, int i11119) {
                        if ((i11119 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-57534331, i11119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:137)");
                        }
                        Long lMo11604k = dateRangePickerState.mo11604k();
                        Long lMo11602h = dateRangePickerState.mo11602h();
                        long jM11601f = dateRangePickerState.m11601f();
                        int iMo11600e = dateRangePickerState.mo11600e();
                        boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                        final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                        Object objMo14909L3 = composer2.mo14909L();
                        if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function2<Long, Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11578b(Long l2, Long l3) {
                                    try {
                                        dateRangePickerState2.mo11603i(l2, l3);
                                    } catch (IllegalArgumentException unused) {
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11578b((Long) obj, (Long) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        Function2 function119 = (Function2) objMo14909L3;
                        boolean zMo14935p3 = composer2.mo14935p(dateRangePickerState);
                        final DateRangePickerState dateRangePickerState3 = dateRangePickerState;
                        Object objMo14909L4 = composer2.mo14909L();
                        if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$2$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11579b(long j3) {
                                    dateRangePickerState3.m11596a(j3);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11579b(((Number) obj).longValue());
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L4);
                        }
                        DateRangePickerKt.m11560c(lMo11604k, lMo11602h, jM11601f, iMo11600e, function119, (Function1) objMo14909L4, calendarModel16, dateRangePickerState.m11598c(), datePickerFormatter3, dateRangePickerState.m11597b(), datePickerColorsM11400c, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11577b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, i11117 | (i11118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11118 & 896) | (i11118 & 57344));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function2M16516e = function4;
                modifier3 = modifier2;
                z5 = z4;
                function5 = function118;
                datePickerFormatter2 = datePickerFormatter3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final DatePickerFormatter datePickerFormatter11 = datePickerFormatter2;
                final Function2 function119 = function2M16516e;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11580b(Composer composer2, int i20) {
                        DateRangePickerKt.m11558a(dateRangePickerState, modifier3, datePickerFormatter11, function119, function5, z5, datePickerColorsM11400c, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11580b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        if ((i3 & 384) == 0) {
            if ((i4 & 4) != 0) {
                i14 = 128;
            } else {
                if ((i3 & 512) == 0) {
                    zMo14911N = composerMo14944y.mo14935p(datePickerFormatter3);
                } else {
                    zMo14911N = composerMo14944y.mo14911N(datePickerFormatter3);
                }
                if (zMo14911N) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
            }
            i5 |= i14;
        }
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                function2M16516e = function2;
                if (composerMo14944y.mo14911N(function2M16516e)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            i8 = i4 & 16;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    function2M16516e2 = function3;
                    if (composerMo14944y.mo14911N(function2M16516e2)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 32;
                if (i10 != 0) {
                    if ((196608 & i3) == 0) {
                        z3 = z2;
                        if (composerMo14944y.mo14938s(z3)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i5 |= i11;
                    }
                    if ((1572864 & i3) == 0) {
                        if ((i4 & 64) == 0) {
                            datePickerColors2 = datePickerColors;
                            if (composerMo14944y.mo14935p(datePickerColors2)) {
                            }
                            i5 |= i16;
                        } else {
                            datePickerColors2 = datePickerColors;
                        }
                        i5 |= i16;
                    } else {
                        datePickerColors2 = datePickerColors;
                    }
                    if ((599187 & i5) == 599186) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i4 & 4) != 0) {
                                objMo14909L = composerMo14944y.mo14909L();
                                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                    objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                    composerMo14944y.mo14902E(objMo14909L);
                                }
                                datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                                i5 &= -897;
                            }
                            if (i6 != 0) {
                                i12 = 54;
                                function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11573b(Composer composer2, int i11119) {
                                        if ((i11119 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-162164694, i11119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                        }
                                        DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11573b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            } else {
                                i12 = 54;
                            }
                            if (i8 != 0) {
                                function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11574b(Composer composer2, int i11119) {
                                        if ((i11119 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-185279404, i11119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                        }
                                        DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11574b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, i12);
                            }
                            if (i10 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                                function4 = function2M16516e;
                                z4 = z3;
                            } else {
                                function4 = function2M16516e;
                                z4 = z3;
                                datePickerColorsM11400c = datePickerColors2;
                            }
                        } else {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i4 & 4) != 0) {
                                objMo14909L = composerMo14944y.mo14909L();
                                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                    objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                    composerMo14944y.mo14902E(objMo14909L);
                                }
                                datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                                i5 &= -897;
                            }
                            if (i6 != 0) {
                                i12 = 54;
                                function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11573b(Composer composer2, int i11119) {
                                        if ((i11119 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-162164694, i11119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                        }
                                        DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11573b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            } else {
                                i12 = 54;
                            }
                            if (i8 != 0) {
                                function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11574b(Composer composer2, int i11119) {
                                        if ((i11119 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-185279404, i11119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                        }
                                        DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11574b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, i12);
                            }
                            if (i10 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                                function4 = function2M16516e;
                                z4 = z3;
                            } else {
                                function4 = function2M16516e;
                                z4 = z3;
                                datePickerColorsM11400c = datePickerColors2;
                            }
                        }
                        i13 = i5;
                        Function2 function1110 = function2M16516e2;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(650830774, i13, -1, "androidx.compose.material3.DateRangePicker (DateRangePicker.kt:113)");
                        }
                        localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
                        zMo14935p = composerMo14944y.mo14935p(localeM10987a);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        final CalendarModel calendarModel17 = (CalendarModel) objMo14909L2;
                        composerMo14944y.mo14936q(-1454747621);
                        if (z4) {
                            composableLambdaM16516e = ComposableLambdaKt.m16516e(-1490010652, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11575b(Composer composer2, int i11119) {
                                    if ((i11119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1490010652, i11119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:123)");
                                    }
                                    Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                    int iMo11600e = dateRangePickerState.mo11600e();
                                    boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                                    final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                                    Object objMo14909L3 = composer2.mo14909L();
                                    if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                        objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4$1$1
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m11576b(int i111110) {
                                                dateRangePickerState2.mo11599d(i111110);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m11576b(((DisplayMode) obj).getValue());
                                                return Unit.f175455a;
                                            }
                                        };
                                        composer2.mo14902E(objMo14909L3);
                                    }
                                    DatePickerKt.m11440h(modifierM5390h, iMo11600e, (Function1) objMo14909L3, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11575b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            composableLambdaM16516e = null;
                        }
                        ComposableLambda composableLambda17 = composableLambdaM16516e;
                        composerMo14944y.mo14933n();
                        DatePickerModalTokens datePickerModalTokens17 = DatePickerModalTokens.f22940a;
                        int i11119 = ((i13 >> 3) & 14) | 14155776;
                        int i111110 = i13 >> 6;
                        DatePickerKt.m11433a(modifier2, function4, function1110, composableLambda17, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens17.m14126v(), composerMo14944y, 6), C1840Dp.m23553h(datePickerModalTokens17.m14125u() - f17601d), ComposableLambdaKt.m16516e(-57534331, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11577b(Composer composer2, int i111111) {
                                if ((i111111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-57534331, i111111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:137)");
                                }
                                Long lMo11604k = dateRangePickerState.mo11604k();
                                Long lMo11602h = dateRangePickerState.mo11602h();
                                long jM11601f = dateRangePickerState.m11601f();
                                int iMo11600e = dateRangePickerState.mo11600e();
                                boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                                final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function2<Long, Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$1$1
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11578b(Long l2, Long l3) {
                                            try {
                                                dateRangePickerState2.mo11603i(l2, l3);
                                            } catch (IllegalArgumentException unused) {
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m11578b((Long) obj, (Long) obj2);
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                Function2 function1111 = (Function2) objMo14909L3;
                                boolean zMo14935p3 = composer2.mo14935p(dateRangePickerState);
                                final DateRangePickerState dateRangePickerState3 = dateRangePickerState;
                                Object objMo14909L4 = composer2.mo14909L();
                                if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$2$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11579b(long j3) {
                                            dateRangePickerState3.m11596a(j3);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11579b(((Number) obj).longValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L4);
                                }
                                DateRangePickerKt.m11560c(lMo11604k, lMo11602h, jM11601f, iMo11600e, function1111, (Function1) objMo14909L4, calendarModel17, dateRangePickerState.m11598c(), datePickerFormatter3, dateRangePickerState.m11597b(), datePickerColorsM11400c, composer2, 0, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11577b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, i11119 | (i111110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111110 & 896) | (i111110 & 57344));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function2M16516e = function4;
                        modifier3 = modifier2;
                        z5 = z4;
                        function5 = function1110;
                        datePickerFormatter2 = datePickerFormatter3;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i4 & 4) != 0) {
                                objMo14909L = composerMo14944y.mo14909L();
                                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                    objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                    composerMo14944y.mo14902E(objMo14909L);
                                }
                                datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                                i5 &= -897;
                            }
                            if (i6 != 0) {
                                i12 = 54;
                                function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11573b(Composer composer2, int i111111) {
                                        if ((i111111 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-162164694, i111111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                        }
                                        DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11573b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            } else {
                                i12 = 54;
                            }
                            if (i8 != 0) {
                                function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11574b(Composer composer2, int i111111) {
                                        if ((i111111 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-185279404, i111111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                        }
                                        DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11574b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, i12);
                            }
                            if (i10 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                                function4 = function2M16516e;
                                z4 = z3;
                            } else {
                                function4 = function2M16516e;
                                z4 = z3;
                                datePickerColorsM11400c = datePickerColors2;
                            }
                        } else {
                            if (i15 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i4 & 4) != 0) {
                                objMo14909L = composerMo14944y.mo14909L();
                                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                    objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                    composerMo14944y.mo14902E(objMo14909L);
                                }
                                datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                                i5 &= -897;
                            }
                            if (i6 != 0) {
                                i12 = 54;
                                function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11573b(Composer composer2, int i111111) {
                                        if ((i111111 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-162164694, i111111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                        }
                                        DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11573b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            } else {
                                i12 = 54;
                            }
                            if (i8 != 0) {
                                function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11574b(Composer composer2, int i111111) {
                                        if ((i111111 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-185279404, i111111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                        }
                                        DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11574b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, i12);
                            }
                            if (i10 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 64) != 0) {
                                i5 &= -3670017;
                                datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                                function4 = function2M16516e;
                                z4 = z3;
                            } else {
                                function4 = function2M16516e;
                                z4 = z3;
                                datePickerColorsM11400c = datePickerColors2;
                            }
                        }
                        i13 = i5;
                        Function2 function1111 = function2M16516e2;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(650830774, i13, -1, "androidx.compose.material3.DateRangePicker (DateRangePicker.kt:113)");
                        }
                        localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
                        zMo14935p = composerMo14944y.mo14935p(localeM10987a);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        final CalendarModel calendarModel18 = (CalendarModel) objMo14909L2;
                        composerMo14944y.mo14936q(-1454747621);
                        if (z4) {
                            composableLambdaM16516e = ComposableLambdaKt.m16516e(-1490010652, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11575b(Composer composer2, int i111111) {
                                    if ((i111111 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1490010652, i111111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:123)");
                                    }
                                    Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                    int iMo11600e = dateRangePickerState.mo11600e();
                                    boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                                    final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                                    Object objMo14909L3 = composer2.mo14909L();
                                    if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                        objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4$1$1
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m11576b(int i111112) {
                                                dateRangePickerState2.mo11599d(i111112);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m11576b(((DisplayMode) obj).getValue());
                                                return Unit.f175455a;
                                            }
                                        };
                                        composer2.mo14902E(objMo14909L3);
                                    }
                                    DatePickerKt.m11440h(modifierM5390h, iMo11600e, (Function1) objMo14909L3, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11575b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            composableLambdaM16516e = null;
                        }
                        ComposableLambda composableLambda18 = composableLambdaM16516e;
                        composerMo14944y.mo14933n();
                        DatePickerModalTokens datePickerModalTokens18 = DatePickerModalTokens.f22940a;
                        int i111111 = ((i13 >> 3) & 14) | 14155776;
                        int i111112 = i13 >> 6;
                        DatePickerKt.m11433a(modifier2, function4, function1111, composableLambda18, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens18.m14126v(), composerMo14944y, 6), C1840Dp.m23553h(datePickerModalTokens18.m14125u() - f17601d), ComposableLambdaKt.m16516e(-57534331, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11577b(Composer composer2, int i111113) {
                                if ((i111113 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-57534331, i111113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:137)");
                                }
                                Long lMo11604k = dateRangePickerState.mo11604k();
                                Long lMo11602h = dateRangePickerState.mo11602h();
                                long jM11601f = dateRangePickerState.m11601f();
                                int iMo11600e = dateRangePickerState.mo11600e();
                                boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                                final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function2<Long, Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$1$1
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11578b(Long l2, Long l3) {
                                            try {
                                                dateRangePickerState2.mo11603i(l2, l3);
                                            } catch (IllegalArgumentException unused) {
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m11578b((Long) obj, (Long) obj2);
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                Function2 function1112 = (Function2) objMo14909L3;
                                boolean zMo14935p3 = composer2.mo14935p(dateRangePickerState);
                                final DateRangePickerState dateRangePickerState3 = dateRangePickerState;
                                Object objMo14909L4 = composer2.mo14909L();
                                if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$2$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11579b(long j3) {
                                            dateRangePickerState3.m11596a(j3);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11579b(((Number) obj).longValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L4);
                                }
                                DateRangePickerKt.m11560c(lMo11604k, lMo11602h, jM11601f, iMo11600e, function1112, (Function1) objMo14909L4, calendarModel18, dateRangePickerState.m11598c(), datePickerFormatter3, dateRangePickerState.m11597b(), datePickerColorsM11400c, composer2, 0, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11577b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, i111111 | (i111112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111112 & 896) | (i111112 & 57344));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function2M16516e = function4;
                        modifier3 = modifier2;
                        z5 = z4;
                        function5 = function1111;
                        datePickerFormatter2 = datePickerFormatter3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final DatePickerFormatter datePickerFormatter12 = datePickerFormatter2;
                        final Function2 function1112 = function2M16516e;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11580b(Composer composer2, int i20) {
                                DateRangePickerKt.m11558a(dateRangePickerState, modifier3, datePickerFormatter12, function1112, function5, z5, datePickerColorsM11400c, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11580b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                z3 = z2;
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        datePickerColors2 = datePickerColors;
                        if (composerMo14944y.mo14935p(datePickerColors2)) {
                        }
                        i5 |= i16;
                    } else {
                        datePickerColors2 = datePickerColors;
                    }
                    i5 |= i16;
                } else {
                    datePickerColors2 = datePickerColors;
                }
                if ((599187 & i5) == 599186) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                            i5 &= -897;
                        }
                        if (i6 != 0) {
                            i12 = 54;
                            function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11573b(Composer composer2, int i111113) {
                                    if ((i111113 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-162164694, i111113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11573b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11574b(Composer composer2, int i111113) {
                                    if ((i111113 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-185279404, i111113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11574b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, i12);
                        }
                        if (i10 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                            function4 = function2M16516e;
                            z4 = z3;
                        } else {
                            function4 = function2M16516e;
                            z4 = z3;
                            datePickerColorsM11400c = datePickerColors2;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                            i5 &= -897;
                        }
                        if (i6 != 0) {
                            i12 = 54;
                            function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11573b(Composer composer2, int i111113) {
                                    if ((i111113 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-162164694, i111113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11573b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11574b(Composer composer2, int i111113) {
                                    if ((i111113 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-185279404, i111113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11574b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, i12);
                        }
                        if (i10 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                            function4 = function2M16516e;
                            z4 = z3;
                        } else {
                            function4 = function2M16516e;
                            z4 = z3;
                            datePickerColorsM11400c = datePickerColors2;
                        }
                    }
                    i13 = i5;
                    Function2 function1113 = function2M16516e2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(650830774, i13, -1, "androidx.compose.material3.DateRangePicker (DateRangePicker.kt:113)");
                    }
                    localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
                    zMo14935p = composerMo14944y.mo14935p(localeM10987a);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final CalendarModel calendarModel19 = (CalendarModel) objMo14909L2;
                    composerMo14944y.mo14936q(-1454747621);
                    if (z4) {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(-1490010652, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11575b(Composer composer2, int i111113) {
                                if ((i111113 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1490010652, i111113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:123)");
                                }
                                Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                int iMo11600e = dateRangePickerState.mo11600e();
                                boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                                final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11576b(int i111114) {
                                            dateRangePickerState2.mo11599d(i111114);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11576b(((DisplayMode) obj).getValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                DatePickerKt.m11440h(modifierM5390h, iMo11600e, (Function1) objMo14909L3, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11575b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        composableLambdaM16516e = null;
                    }
                    ComposableLambda composableLambda19 = composableLambdaM16516e;
                    composerMo14944y.mo14933n();
                    DatePickerModalTokens datePickerModalTokens19 = DatePickerModalTokens.f22940a;
                    int i111113 = ((i13 >> 3) & 14) | 14155776;
                    int i111114 = i13 >> 6;
                    DatePickerKt.m11433a(modifier2, function4, function1113, composableLambda19, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens19.m14126v(), composerMo14944y, 6), C1840Dp.m23553h(datePickerModalTokens19.m14125u() - f17601d), ComposableLambdaKt.m16516e(-57534331, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11577b(Composer composer2, int i111115) {
                            if ((i111115 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-57534331, i111115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:137)");
                            }
                            Long lMo11604k = dateRangePickerState.mo11604k();
                            Long lMo11602h = dateRangePickerState.mo11602h();
                            long jM11601f = dateRangePickerState.m11601f();
                            int iMo11600e = dateRangePickerState.mo11600e();
                            boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                            final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function2<Long, Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11578b(Long l2, Long l3) {
                                        try {
                                            dateRangePickerState2.mo11603i(l2, l3);
                                        } catch (IllegalArgumentException unused) {
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11578b((Long) obj, (Long) obj2);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Function2 function1114 = (Function2) objMo14909L3;
                            boolean zMo14935p3 = composer2.mo14935p(dateRangePickerState);
                            final DateRangePickerState dateRangePickerState3 = dateRangePickerState;
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$2$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11579b(long j3) {
                                        dateRangePickerState3.m11596a(j3);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11579b(((Number) obj).longValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            DateRangePickerKt.m11560c(lMo11604k, lMo11602h, jM11601f, iMo11600e, function1114, (Function1) objMo14909L4, calendarModel19, dateRangePickerState.m11598c(), datePickerFormatter3, dateRangePickerState.m11597b(), datePickerColorsM11400c, composer2, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11577b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, i111113 | (i111114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111114 & 896) | (i111114 & 57344));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function2M16516e = function4;
                    modifier3 = modifier2;
                    z5 = z4;
                    function5 = function1113;
                    datePickerFormatter2 = datePickerFormatter3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                            i5 &= -897;
                        }
                        if (i6 != 0) {
                            i12 = 54;
                            function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11573b(Composer composer2, int i111115) {
                                    if ((i111115 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-162164694, i111115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11573b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11574b(Composer composer2, int i111115) {
                                    if ((i111115 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-185279404, i111115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11574b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, i12);
                        }
                        if (i10 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                            function4 = function2M16516e;
                            z4 = z3;
                        } else {
                            function4 = function2M16516e;
                            z4 = z3;
                            datePickerColorsM11400c = datePickerColors2;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                            i5 &= -897;
                        }
                        if (i6 != 0) {
                            i12 = 54;
                            function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11573b(Composer composer2, int i111115) {
                                    if ((i111115 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-162164694, i111115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11573b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11574b(Composer composer2, int i111115) {
                                    if ((i111115 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-185279404, i111115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11574b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, i12);
                        }
                        if (i10 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                            function4 = function2M16516e;
                            z4 = z3;
                        } else {
                            function4 = function2M16516e;
                            z4 = z3;
                            datePickerColorsM11400c = datePickerColors2;
                        }
                    }
                    i13 = i5;
                    Function2 function1114 = function2M16516e2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(650830774, i13, -1, "androidx.compose.material3.DateRangePicker (DateRangePicker.kt:113)");
                    }
                    localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
                    zMo14935p = composerMo14944y.mo14935p(localeM10987a);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final CalendarModel calendarModel110 = (CalendarModel) objMo14909L2;
                    composerMo14944y.mo14936q(-1454747621);
                    if (z4) {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(-1490010652, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11575b(Composer composer2, int i111115) {
                                if ((i111115 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1490010652, i111115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:123)");
                                }
                                Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                int iMo11600e = dateRangePickerState.mo11600e();
                                boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                                final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11576b(int i111116) {
                                            dateRangePickerState2.mo11599d(i111116);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11576b(((DisplayMode) obj).getValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                DatePickerKt.m11440h(modifierM5390h, iMo11600e, (Function1) objMo14909L3, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11575b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        composableLambdaM16516e = null;
                    }
                    ComposableLambda composableLambda110 = composableLambdaM16516e;
                    composerMo14944y.mo14933n();
                    DatePickerModalTokens datePickerModalTokens110 = DatePickerModalTokens.f22940a;
                    int i111115 = ((i13 >> 3) & 14) | 14155776;
                    int i111116 = i13 >> 6;
                    DatePickerKt.m11433a(modifier2, function4, function1114, composableLambda110, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens110.m14126v(), composerMo14944y, 6), C1840Dp.m23553h(datePickerModalTokens110.m14125u() - f17601d), ComposableLambdaKt.m16516e(-57534331, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11577b(Composer composer2, int i111117) {
                            if ((i111117 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-57534331, i111117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:137)");
                            }
                            Long lMo11604k = dateRangePickerState.mo11604k();
                            Long lMo11602h = dateRangePickerState.mo11602h();
                            long jM11601f = dateRangePickerState.m11601f();
                            int iMo11600e = dateRangePickerState.mo11600e();
                            boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                            final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function2<Long, Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11578b(Long l2, Long l3) {
                                        try {
                                            dateRangePickerState2.mo11603i(l2, l3);
                                        } catch (IllegalArgumentException unused) {
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11578b((Long) obj, (Long) obj2);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Function2 function1115 = (Function2) objMo14909L3;
                            boolean zMo14935p3 = composer2.mo14935p(dateRangePickerState);
                            final DateRangePickerState dateRangePickerState3 = dateRangePickerState;
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$2$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11579b(long j3) {
                                        dateRangePickerState3.m11596a(j3);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11579b(((Number) obj).longValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            DateRangePickerKt.m11560c(lMo11604k, lMo11602h, jM11601f, iMo11600e, function1115, (Function1) objMo14909L4, calendarModel110, dateRangePickerState.m11598c(), datePickerFormatter3, dateRangePickerState.m11597b(), datePickerColorsM11400c, composer2, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11577b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, i111115 | (i111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111116 & 896) | (i111116 & 57344));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function2M16516e = function4;
                    modifier3 = modifier2;
                    z5 = z4;
                    function5 = function1114;
                    datePickerFormatter2 = datePickerFormatter3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final DatePickerFormatter datePickerFormatter13 = datePickerFormatter2;
                    final Function2 function1115 = function2M16516e;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11580b(Composer composer2, int i20) {
                            DateRangePickerKt.m11558a(dateRangePickerState, modifier3, datePickerFormatter13, function1115, function5, z5, datePickerColorsM11400c, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11580b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            function2M16516e2 = function3;
            i10 = i4 & 32;
            if (i10 != 0) {
                if ((196608 & i3) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        datePickerColors2 = datePickerColors;
                        if (composerMo14944y.mo14935p(datePickerColors2)) {
                        }
                        i5 |= i16;
                    } else {
                        datePickerColors2 = datePickerColors;
                    }
                    i5 |= i16;
                } else {
                    datePickerColors2 = datePickerColors;
                }
                if ((599187 & i5) == 599186) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                            i5 &= -897;
                        }
                        if (i6 != 0) {
                            i12 = 54;
                            function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11573b(Composer composer2, int i111117) {
                                    if ((i111117 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-162164694, i111117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11573b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11574b(Composer composer2, int i111117) {
                                    if ((i111117 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-185279404, i111117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11574b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, i12);
                        }
                        if (i10 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                            function4 = function2M16516e;
                            z4 = z3;
                        } else {
                            function4 = function2M16516e;
                            z4 = z3;
                            datePickerColorsM11400c = datePickerColors2;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                            i5 &= -897;
                        }
                        if (i6 != 0) {
                            i12 = 54;
                            function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11573b(Composer composer2, int i111117) {
                                    if ((i111117 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-162164694, i111117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11573b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11574b(Composer composer2, int i111117) {
                                    if ((i111117 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-185279404, i111117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11574b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, i12);
                        }
                        if (i10 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                            function4 = function2M16516e;
                            z4 = z3;
                        } else {
                            function4 = function2M16516e;
                            z4 = z3;
                            datePickerColorsM11400c = datePickerColors2;
                        }
                    }
                    i13 = i5;
                    Function2 function1116 = function2M16516e2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(650830774, i13, -1, "androidx.compose.material3.DateRangePicker (DateRangePicker.kt:113)");
                    }
                    localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
                    zMo14935p = composerMo14944y.mo14935p(localeM10987a);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final CalendarModel calendarModel111 = (CalendarModel) objMo14909L2;
                    composerMo14944y.mo14936q(-1454747621);
                    if (z4) {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(-1490010652, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11575b(Composer composer2, int i111117) {
                                if ((i111117 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1490010652, i111117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:123)");
                                }
                                Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                int iMo11600e = dateRangePickerState.mo11600e();
                                boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                                final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11576b(int i111118) {
                                            dateRangePickerState2.mo11599d(i111118);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11576b(((DisplayMode) obj).getValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                DatePickerKt.m11440h(modifierM5390h, iMo11600e, (Function1) objMo14909L3, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11575b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        composableLambdaM16516e = null;
                    }
                    ComposableLambda composableLambda111 = composableLambdaM16516e;
                    composerMo14944y.mo14933n();
                    DatePickerModalTokens datePickerModalTokens111 = DatePickerModalTokens.f22940a;
                    int i111117 = ((i13 >> 3) & 14) | 14155776;
                    int i111118 = i13 >> 6;
                    DatePickerKt.m11433a(modifier2, function4, function1116, composableLambda111, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens111.m14126v(), composerMo14944y, 6), C1840Dp.m23553h(datePickerModalTokens111.m14125u() - f17601d), ComposableLambdaKt.m16516e(-57534331, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11577b(Composer composer2, int i111119) {
                            if ((i111119 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-57534331, i111119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:137)");
                            }
                            Long lMo11604k = dateRangePickerState.mo11604k();
                            Long lMo11602h = dateRangePickerState.mo11602h();
                            long jM11601f = dateRangePickerState.m11601f();
                            int iMo11600e = dateRangePickerState.mo11600e();
                            boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                            final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function2<Long, Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11578b(Long l2, Long l3) {
                                        try {
                                            dateRangePickerState2.mo11603i(l2, l3);
                                        } catch (IllegalArgumentException unused) {
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11578b((Long) obj, (Long) obj2);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Function2 function1117 = (Function2) objMo14909L3;
                            boolean zMo14935p3 = composer2.mo14935p(dateRangePickerState);
                            final DateRangePickerState dateRangePickerState3 = dateRangePickerState;
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$2$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11579b(long j3) {
                                        dateRangePickerState3.m11596a(j3);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11579b(((Number) obj).longValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            DateRangePickerKt.m11560c(lMo11604k, lMo11602h, jM11601f, iMo11600e, function1117, (Function1) objMo14909L4, calendarModel111, dateRangePickerState.m11598c(), datePickerFormatter3, dateRangePickerState.m11597b(), datePickerColorsM11400c, composer2, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11577b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, i111117 | (i111118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111118 & 896) | (i111118 & 57344));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function2M16516e = function4;
                    modifier3 = modifier2;
                    z5 = z4;
                    function5 = function1116;
                    datePickerFormatter2 = datePickerFormatter3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                            i5 &= -897;
                        }
                        if (i6 != 0) {
                            i12 = 54;
                            function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11573b(Composer composer2, int i111119) {
                                    if ((i111119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-162164694, i111119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11573b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11574b(Composer composer2, int i111119) {
                                    if ((i111119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-185279404, i111119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11574b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, i12);
                        }
                        if (i10 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                            function4 = function2M16516e;
                            z4 = z3;
                        } else {
                            function4 = function2M16516e;
                            z4 = z3;
                            datePickerColorsM11400c = datePickerColors2;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                            i5 &= -897;
                        }
                        if (i6 != 0) {
                            i12 = 54;
                            function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11573b(Composer composer2, int i111119) {
                                    if ((i111119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-162164694, i111119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11573b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11574b(Composer composer2, int i111119) {
                                    if ((i111119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-185279404, i111119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11574b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, i12);
                        }
                        if (i10 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                            function4 = function2M16516e;
                            z4 = z3;
                        } else {
                            function4 = function2M16516e;
                            z4 = z3;
                            datePickerColorsM11400c = datePickerColors2;
                        }
                    }
                    i13 = i5;
                    Function2 function1117 = function2M16516e2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(650830774, i13, -1, "androidx.compose.material3.DateRangePicker (DateRangePicker.kt:113)");
                    }
                    localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
                    zMo14935p = composerMo14944y.mo14935p(localeM10987a);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final CalendarModel calendarModel112 = (CalendarModel) objMo14909L2;
                    composerMo14944y.mo14936q(-1454747621);
                    if (z4) {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(-1490010652, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11575b(Composer composer2, int i111119) {
                                if ((i111119 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1490010652, i111119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:123)");
                                }
                                Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                int iMo11600e = dateRangePickerState.mo11600e();
                                boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                                final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11576b(int i1111110) {
                                            dateRangePickerState2.mo11599d(i1111110);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11576b(((DisplayMode) obj).getValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                DatePickerKt.m11440h(modifierM5390h, iMo11600e, (Function1) objMo14909L3, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11575b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        composableLambdaM16516e = null;
                    }
                    ComposableLambda composableLambda112 = composableLambdaM16516e;
                    composerMo14944y.mo14933n();
                    DatePickerModalTokens datePickerModalTokens112 = DatePickerModalTokens.f22940a;
                    int i111119 = ((i13 >> 3) & 14) | 14155776;
                    int i1111110 = i13 >> 6;
                    DatePickerKt.m11433a(modifier2, function4, function1117, composableLambda112, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens112.m14126v(), composerMo14944y, 6), C1840Dp.m23553h(datePickerModalTokens112.m14125u() - f17601d), ComposableLambdaKt.m16516e(-57534331, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11577b(Composer composer2, int i1111111) {
                            if ((i1111111 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-57534331, i1111111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:137)");
                            }
                            Long lMo11604k = dateRangePickerState.mo11604k();
                            Long lMo11602h = dateRangePickerState.mo11602h();
                            long jM11601f = dateRangePickerState.m11601f();
                            int iMo11600e = dateRangePickerState.mo11600e();
                            boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                            final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function2<Long, Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11578b(Long l2, Long l3) {
                                        try {
                                            dateRangePickerState2.mo11603i(l2, l3);
                                        } catch (IllegalArgumentException unused) {
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11578b((Long) obj, (Long) obj2);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Function2 function1118 = (Function2) objMo14909L3;
                            boolean zMo14935p3 = composer2.mo14935p(dateRangePickerState);
                            final DateRangePickerState dateRangePickerState3 = dateRangePickerState;
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$2$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11579b(long j3) {
                                        dateRangePickerState3.m11596a(j3);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11579b(((Number) obj).longValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            DateRangePickerKt.m11560c(lMo11604k, lMo11602h, jM11601f, iMo11600e, function1118, (Function1) objMo14909L4, calendarModel112, dateRangePickerState.m11598c(), datePickerFormatter3, dateRangePickerState.m11597b(), datePickerColorsM11400c, composer2, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11577b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, i111119 | (i1111110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111110 & 896) | (i1111110 & 57344));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function2M16516e = function4;
                    modifier3 = modifier2;
                    z5 = z4;
                    function5 = function1117;
                    datePickerFormatter2 = datePickerFormatter3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final DatePickerFormatter datePickerFormatter14 = datePickerFormatter2;
                    final Function2 function1118 = function2M16516e;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11580b(Composer composer2, int i20) {
                            DateRangePickerKt.m11558a(dateRangePickerState, modifier3, datePickerFormatter14, function1118, function5, z5, datePickerColorsM11400c, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11580b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            z3 = z2;
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    datePickerColors2 = datePickerColors;
                    if (composerMo14944y.mo14935p(datePickerColors2)) {
                    }
                    i5 |= i16;
                } else {
                    datePickerColors2 = datePickerColors;
                }
                i5 |= i16;
            } else {
                datePickerColors2 = datePickerColors;
            }
            if ((599187 & i5) == 599186) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                        i5 &= -897;
                    }
                    if (i6 != 0) {
                        i12 = 54;
                        function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11573b(Composer composer2, int i1111111) {
                                if ((i1111111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-162164694, i1111111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                }
                                DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11573b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i12 = 54;
                    }
                    if (i8 != 0) {
                        function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11574b(Composer composer2, int i1111111) {
                                if ((i1111111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-185279404, i1111111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                }
                                DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11574b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, i12);
                    }
                    if (i10 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                        function4 = function2M16516e;
                        z4 = z3;
                    } else {
                        function4 = function2M16516e;
                        z4 = z3;
                        datePickerColorsM11400c = datePickerColors2;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                        i5 &= -897;
                    }
                    if (i6 != 0) {
                        i12 = 54;
                        function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11573b(Composer composer2, int i1111111) {
                                if ((i1111111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-162164694, i1111111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                }
                                DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11573b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i12 = 54;
                    }
                    if (i8 != 0) {
                        function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11574b(Composer composer2, int i1111111) {
                                if ((i1111111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-185279404, i1111111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                }
                                DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11574b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, i12);
                    }
                    if (i10 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                        function4 = function2M16516e;
                        z4 = z3;
                    } else {
                        function4 = function2M16516e;
                        z4 = z3;
                        datePickerColorsM11400c = datePickerColors2;
                    }
                }
                i13 = i5;
                Function2 function1119 = function2M16516e2;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(650830774, i13, -1, "androidx.compose.material3.DateRangePicker (DateRangePicker.kt:113)");
                }
                localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
                zMo14935p = composerMo14944y.mo14935p(localeM10987a);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                final CalendarModel calendarModel113 = (CalendarModel) objMo14909L2;
                composerMo14944y.mo14936q(-1454747621);
                if (z4) {
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(-1490010652, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11575b(Composer composer2, int i1111111) {
                            if ((i1111111 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1490010652, i1111111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:123)");
                            }
                            Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                            int iMo11600e = dateRangePickerState.mo11600e();
                            boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                            final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11576b(int i1111112) {
                                        dateRangePickerState2.mo11599d(i1111112);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11576b(((DisplayMode) obj).getValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            DatePickerKt.m11440h(modifierM5390h, iMo11600e, (Function1) objMo14909L3, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11575b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    composableLambdaM16516e = null;
                }
                ComposableLambda composableLambda113 = composableLambdaM16516e;
                composerMo14944y.mo14933n();
                DatePickerModalTokens datePickerModalTokens113 = DatePickerModalTokens.f22940a;
                int i1111111 = ((i13 >> 3) & 14) | 14155776;
                int i1111112 = i13 >> 6;
                DatePickerKt.m11433a(modifier2, function4, function1119, composableLambda113, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens113.m14126v(), composerMo14944y, 6), C1840Dp.m23553h(datePickerModalTokens113.m14125u() - f17601d), ComposableLambdaKt.m16516e(-57534331, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11577b(Composer composer2, int i1111113) {
                        if ((i1111113 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-57534331, i1111113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:137)");
                        }
                        Long lMo11604k = dateRangePickerState.mo11604k();
                        Long lMo11602h = dateRangePickerState.mo11602h();
                        long jM11601f = dateRangePickerState.m11601f();
                        int iMo11600e = dateRangePickerState.mo11600e();
                        boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                        final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                        Object objMo14909L3 = composer2.mo14909L();
                        if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function2<Long, Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11578b(Long l2, Long l3) {
                                    try {
                                        dateRangePickerState2.mo11603i(l2, l3);
                                    } catch (IllegalArgumentException unused) {
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11578b((Long) obj, (Long) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        Function2 function11110 = (Function2) objMo14909L3;
                        boolean zMo14935p3 = composer2.mo14935p(dateRangePickerState);
                        final DateRangePickerState dateRangePickerState3 = dateRangePickerState;
                        Object objMo14909L4 = composer2.mo14909L();
                        if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$2$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11579b(long j3) {
                                    dateRangePickerState3.m11596a(j3);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11579b(((Number) obj).longValue());
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L4);
                        }
                        DateRangePickerKt.m11560c(lMo11604k, lMo11602h, jM11601f, iMo11600e, function11110, (Function1) objMo14909L4, calendarModel113, dateRangePickerState.m11598c(), datePickerFormatter3, dateRangePickerState.m11597b(), datePickerColorsM11400c, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11577b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, i1111111 | (i1111112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111112 & 896) | (i1111112 & 57344));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function2M16516e = function4;
                modifier3 = modifier2;
                z5 = z4;
                function5 = function1119;
                datePickerFormatter2 = datePickerFormatter3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                        i5 &= -897;
                    }
                    if (i6 != 0) {
                        i12 = 54;
                        function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11573b(Composer composer2, int i1111113) {
                                if ((i1111113 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-162164694, i1111113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                }
                                DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11573b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i12 = 54;
                    }
                    if (i8 != 0) {
                        function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11574b(Composer composer2, int i1111113) {
                                if ((i1111113 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-185279404, i1111113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                }
                                DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11574b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, i12);
                    }
                    if (i10 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                        function4 = function2M16516e;
                        z4 = z3;
                    } else {
                        function4 = function2M16516e;
                        z4 = z3;
                        datePickerColorsM11400c = datePickerColors2;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                        i5 &= -897;
                    }
                    if (i6 != 0) {
                        i12 = 54;
                        function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11573b(Composer composer2, int i1111113) {
                                if ((i1111113 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-162164694, i1111113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                }
                                DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11573b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i12 = 54;
                    }
                    if (i8 != 0) {
                        function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11574b(Composer composer2, int i1111113) {
                                if ((i1111113 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-185279404, i1111113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                }
                                DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11574b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, i12);
                    }
                    if (i10 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                        function4 = function2M16516e;
                        z4 = z3;
                    } else {
                        function4 = function2M16516e;
                        z4 = z3;
                        datePickerColorsM11400c = datePickerColors2;
                    }
                }
                i13 = i5;
                Function2 function11110 = function2M16516e2;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(650830774, i13, -1, "androidx.compose.material3.DateRangePicker (DateRangePicker.kt:113)");
                }
                localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
                zMo14935p = composerMo14944y.mo14935p(localeM10987a);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                final CalendarModel calendarModel114 = (CalendarModel) objMo14909L2;
                composerMo14944y.mo14936q(-1454747621);
                if (z4) {
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(-1490010652, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11575b(Composer composer2, int i1111113) {
                            if ((i1111113 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1490010652, i1111113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:123)");
                            }
                            Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                            int iMo11600e = dateRangePickerState.mo11600e();
                            boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                            final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11576b(int i1111114) {
                                        dateRangePickerState2.mo11599d(i1111114);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11576b(((DisplayMode) obj).getValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            DatePickerKt.m11440h(modifierM5390h, iMo11600e, (Function1) objMo14909L3, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11575b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    composableLambdaM16516e = null;
                }
                ComposableLambda composableLambda114 = composableLambdaM16516e;
                composerMo14944y.mo14933n();
                DatePickerModalTokens datePickerModalTokens114 = DatePickerModalTokens.f22940a;
                int i1111113 = ((i13 >> 3) & 14) | 14155776;
                int i1111114 = i13 >> 6;
                DatePickerKt.m11433a(modifier2, function4, function11110, composableLambda114, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens114.m14126v(), composerMo14944y, 6), C1840Dp.m23553h(datePickerModalTokens114.m14125u() - f17601d), ComposableLambdaKt.m16516e(-57534331, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11577b(Composer composer2, int i1111115) {
                        if ((i1111115 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-57534331, i1111115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:137)");
                        }
                        Long lMo11604k = dateRangePickerState.mo11604k();
                        Long lMo11602h = dateRangePickerState.mo11602h();
                        long jM11601f = dateRangePickerState.m11601f();
                        int iMo11600e = dateRangePickerState.mo11600e();
                        boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                        final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                        Object objMo14909L3 = composer2.mo14909L();
                        if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function2<Long, Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11578b(Long l2, Long l3) {
                                    try {
                                        dateRangePickerState2.mo11603i(l2, l3);
                                    } catch (IllegalArgumentException unused) {
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11578b((Long) obj, (Long) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        Function2 function11111 = (Function2) objMo14909L3;
                        boolean zMo14935p3 = composer2.mo14935p(dateRangePickerState);
                        final DateRangePickerState dateRangePickerState3 = dateRangePickerState;
                        Object objMo14909L4 = composer2.mo14909L();
                        if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$2$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11579b(long j3) {
                                    dateRangePickerState3.m11596a(j3);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11579b(((Number) obj).longValue());
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L4);
                        }
                        DateRangePickerKt.m11560c(lMo11604k, lMo11602h, jM11601f, iMo11600e, function11111, (Function1) objMo14909L4, calendarModel114, dateRangePickerState.m11598c(), datePickerFormatter3, dateRangePickerState.m11597b(), datePickerColorsM11400c, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11577b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, i1111113 | (i1111114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111114 & 896) | (i1111114 & 57344));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function2M16516e = function4;
                modifier3 = modifier2;
                z5 = z4;
                function5 = function11110;
                datePickerFormatter2 = datePickerFormatter3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final DatePickerFormatter datePickerFormatter15 = datePickerFormatter2;
                final Function2 function11111 = function2M16516e;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11580b(Composer composer2, int i20) {
                        DateRangePickerKt.m11558a(dateRangePickerState, modifier3, datePickerFormatter15, function11111, function5, z5, datePickerColorsM11400c, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11580b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        function2M16516e = function2;
        i8 = i4 & 16;
        if (i8 != 0) {
            if ((i3 & 24576) == 0) {
                function2M16516e2 = function3;
                if (composerMo14944y.mo14911N(function2M16516e2)) {
                    i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i9 = Segment.SIZE;
                }
                i5 |= i9;
            }
            i10 = i4 & 32;
            if (i10 != 0) {
                if ((196608 & i3) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
                if ((1572864 & i3) == 0) {
                    if ((i4 & 64) == 0) {
                        datePickerColors2 = datePickerColors;
                        if (composerMo14944y.mo14935p(datePickerColors2)) {
                        }
                        i5 |= i16;
                    } else {
                        datePickerColors2 = datePickerColors;
                    }
                    i5 |= i16;
                } else {
                    datePickerColors2 = datePickerColors;
                }
                if ((599187 & i5) == 599186) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                            i5 &= -897;
                        }
                        if (i6 != 0) {
                            i12 = 54;
                            function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11573b(Composer composer2, int i1111115) {
                                    if ((i1111115 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-162164694, i1111115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11573b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11574b(Composer composer2, int i1111115) {
                                    if ((i1111115 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-185279404, i1111115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11574b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, i12);
                        }
                        if (i10 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                            function4 = function2M16516e;
                            z4 = z3;
                        } else {
                            function4 = function2M16516e;
                            z4 = z3;
                            datePickerColorsM11400c = datePickerColors2;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                            i5 &= -897;
                        }
                        if (i6 != 0) {
                            i12 = 54;
                            function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11573b(Composer composer2, int i1111115) {
                                    if ((i1111115 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-162164694, i1111115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11573b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11574b(Composer composer2, int i1111115) {
                                    if ((i1111115 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-185279404, i1111115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11574b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, i12);
                        }
                        if (i10 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                            function4 = function2M16516e;
                            z4 = z3;
                        } else {
                            function4 = function2M16516e;
                            z4 = z3;
                            datePickerColorsM11400c = datePickerColors2;
                        }
                    }
                    i13 = i5;
                    Function2 function11112 = function2M16516e2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(650830774, i13, -1, "androidx.compose.material3.DateRangePicker (DateRangePicker.kt:113)");
                    }
                    localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
                    zMo14935p = composerMo14944y.mo14935p(localeM10987a);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final CalendarModel calendarModel115 = (CalendarModel) objMo14909L2;
                    composerMo14944y.mo14936q(-1454747621);
                    if (z4) {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(-1490010652, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11575b(Composer composer2, int i1111115) {
                                if ((i1111115 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1490010652, i1111115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:123)");
                                }
                                Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                int iMo11600e = dateRangePickerState.mo11600e();
                                boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                                final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11576b(int i1111116) {
                                            dateRangePickerState2.mo11599d(i1111116);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11576b(((DisplayMode) obj).getValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                DatePickerKt.m11440h(modifierM5390h, iMo11600e, (Function1) objMo14909L3, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11575b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        composableLambdaM16516e = null;
                    }
                    ComposableLambda composableLambda115 = composableLambdaM16516e;
                    composerMo14944y.mo14933n();
                    DatePickerModalTokens datePickerModalTokens115 = DatePickerModalTokens.f22940a;
                    int i1111115 = ((i13 >> 3) & 14) | 14155776;
                    int i1111116 = i13 >> 6;
                    DatePickerKt.m11433a(modifier2, function4, function11112, composableLambda115, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens115.m14126v(), composerMo14944y, 6), C1840Dp.m23553h(datePickerModalTokens115.m14125u() - f17601d), ComposableLambdaKt.m16516e(-57534331, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11577b(Composer composer2, int i1111117) {
                            if ((i1111117 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-57534331, i1111117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:137)");
                            }
                            Long lMo11604k = dateRangePickerState.mo11604k();
                            Long lMo11602h = dateRangePickerState.mo11602h();
                            long jM11601f = dateRangePickerState.m11601f();
                            int iMo11600e = dateRangePickerState.mo11600e();
                            boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                            final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function2<Long, Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11578b(Long l2, Long l3) {
                                        try {
                                            dateRangePickerState2.mo11603i(l2, l3);
                                        } catch (IllegalArgumentException unused) {
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11578b((Long) obj, (Long) obj2);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Function2 function11113 = (Function2) objMo14909L3;
                            boolean zMo14935p3 = composer2.mo14935p(dateRangePickerState);
                            final DateRangePickerState dateRangePickerState3 = dateRangePickerState;
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$2$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11579b(long j3) {
                                        dateRangePickerState3.m11596a(j3);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11579b(((Number) obj).longValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            DateRangePickerKt.m11560c(lMo11604k, lMo11602h, jM11601f, iMo11600e, function11113, (Function1) objMo14909L4, calendarModel115, dateRangePickerState.m11598c(), datePickerFormatter3, dateRangePickerState.m11597b(), datePickerColorsM11400c, composer2, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11577b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, i1111115 | (i1111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111116 & 896) | (i1111116 & 57344));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function2M16516e = function4;
                    modifier3 = modifier2;
                    z5 = z4;
                    function5 = function11112;
                    datePickerFormatter2 = datePickerFormatter3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                            i5 &= -897;
                        }
                        if (i6 != 0) {
                            i12 = 54;
                            function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11573b(Composer composer2, int i1111117) {
                                    if ((i1111117 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-162164694, i1111117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11573b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11574b(Composer composer2, int i1111117) {
                                    if ((i1111117 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-185279404, i1111117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11574b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, i12);
                        }
                        if (i10 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                            function4 = function2M16516e;
                            z4 = z3;
                        } else {
                            function4 = function2M16516e;
                            z4 = z3;
                            datePickerColorsM11400c = datePickerColors2;
                        }
                    } else {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            objMo14909L = composerMo14944y.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                            i5 &= -897;
                        }
                        if (i6 != 0) {
                            i12 = 54;
                            function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11573b(Composer composer2, int i1111117) {
                                    if ((i1111117 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-162164694, i1111117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11573b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11574b(Composer composer2, int i1111117) {
                                    if ((i1111117 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-185279404, i1111117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                    }
                                    DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11574b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, i12);
                        }
                        if (i10 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                            datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                            function4 = function2M16516e;
                            z4 = z3;
                        } else {
                            function4 = function2M16516e;
                            z4 = z3;
                            datePickerColorsM11400c = datePickerColors2;
                        }
                    }
                    i13 = i5;
                    Function2 function11113 = function2M16516e2;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(650830774, i13, -1, "androidx.compose.material3.DateRangePicker (DateRangePicker.kt:113)");
                    }
                    localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
                    zMo14935p = composerMo14944y.mo14935p(localeM10987a);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    final CalendarModel calendarModel116 = (CalendarModel) objMo14909L2;
                    composerMo14944y.mo14936q(-1454747621);
                    if (z4) {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(-1490010652, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11575b(Composer composer2, int i1111117) {
                                if ((i1111117 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1490010652, i1111117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:123)");
                                }
                                Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                int iMo11600e = dateRangePickerState.mo11600e();
                                boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                                final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11576b(int i1111118) {
                                            dateRangePickerState2.mo11599d(i1111118);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11576b(((DisplayMode) obj).getValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                DatePickerKt.m11440h(modifierM5390h, iMo11600e, (Function1) objMo14909L3, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11575b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        composableLambdaM16516e = null;
                    }
                    ComposableLambda composableLambda116 = composableLambdaM16516e;
                    composerMo14944y.mo14933n();
                    DatePickerModalTokens datePickerModalTokens116 = DatePickerModalTokens.f22940a;
                    int i1111117 = ((i13 >> 3) & 14) | 14155776;
                    int i1111118 = i13 >> 6;
                    DatePickerKt.m11433a(modifier2, function4, function11113, composableLambda116, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens116.m14126v(), composerMo14944y, 6), C1840Dp.m23553h(datePickerModalTokens116.m14125u() - f17601d), ComposableLambdaKt.m16516e(-57534331, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11577b(Composer composer2, int i1111119) {
                            if ((i1111119 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-57534331, i1111119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:137)");
                            }
                            Long lMo11604k = dateRangePickerState.mo11604k();
                            Long lMo11602h = dateRangePickerState.mo11602h();
                            long jM11601f = dateRangePickerState.m11601f();
                            int iMo11600e = dateRangePickerState.mo11600e();
                            boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                            final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function2<Long, Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11578b(Long l2, Long l3) {
                                        try {
                                            dateRangePickerState2.mo11603i(l2, l3);
                                        } catch (IllegalArgumentException unused) {
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11578b((Long) obj, (Long) obj2);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Function2 function11114 = (Function2) objMo14909L3;
                            boolean zMo14935p3 = composer2.mo14935p(dateRangePickerState);
                            final DateRangePickerState dateRangePickerState3 = dateRangePickerState;
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$2$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11579b(long j3) {
                                        dateRangePickerState3.m11596a(j3);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11579b(((Number) obj).longValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            DateRangePickerKt.m11560c(lMo11604k, lMo11602h, jM11601f, iMo11600e, function11114, (Function1) objMo14909L4, calendarModel116, dateRangePickerState.m11598c(), datePickerFormatter3, dateRangePickerState.m11597b(), datePickerColorsM11400c, composer2, 0, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11577b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, i1111117 | (i1111118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111118 & 896) | (i1111118 & 57344));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function2M16516e = function4;
                    modifier3 = modifier2;
                    z5 = z4;
                    function5 = function11113;
                    datePickerFormatter2 = datePickerFormatter3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final DatePickerFormatter datePickerFormatter16 = datePickerFormatter2;
                    final Function2 function11114 = function2M16516e;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11580b(Composer composer2, int i20) {
                            DateRangePickerKt.m11558a(dateRangePickerState, modifier3, datePickerFormatter16, function11114, function5, z5, datePickerColorsM11400c, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11580b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            z3 = z2;
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    datePickerColors2 = datePickerColors;
                    if (composerMo14944y.mo14935p(datePickerColors2)) {
                    }
                    i5 |= i16;
                } else {
                    datePickerColors2 = datePickerColors;
                }
                i5 |= i16;
            } else {
                datePickerColors2 = datePickerColors;
            }
            if ((599187 & i5) == 599186) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                        i5 &= -897;
                    }
                    if (i6 != 0) {
                        i12 = 54;
                        function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11573b(Composer composer2, int i1111119) {
                                if ((i1111119 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-162164694, i1111119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                }
                                DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11573b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i12 = 54;
                    }
                    if (i8 != 0) {
                        function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11574b(Composer composer2, int i1111119) {
                                if ((i1111119 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-185279404, i1111119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                }
                                DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11574b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, i12);
                    }
                    if (i10 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                        function4 = function2M16516e;
                        z4 = z3;
                    } else {
                        function4 = function2M16516e;
                        z4 = z3;
                        datePickerColorsM11400c = datePickerColors2;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                        i5 &= -897;
                    }
                    if (i6 != 0) {
                        i12 = 54;
                        function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11573b(Composer composer2, int i1111119) {
                                if ((i1111119 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-162164694, i1111119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                }
                                DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11573b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i12 = 54;
                    }
                    if (i8 != 0) {
                        function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11574b(Composer composer2, int i1111119) {
                                if ((i1111119 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-185279404, i1111119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                }
                                DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11574b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, i12);
                    }
                    if (i10 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                        function4 = function2M16516e;
                        z4 = z3;
                    } else {
                        function4 = function2M16516e;
                        z4 = z3;
                        datePickerColorsM11400c = datePickerColors2;
                    }
                }
                i13 = i5;
                Function2 function11115 = function2M16516e2;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(650830774, i13, -1, "androidx.compose.material3.DateRangePicker (DateRangePicker.kt:113)");
                }
                localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
                zMo14935p = composerMo14944y.mo14935p(localeM10987a);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                final CalendarModel calendarModel117 = (CalendarModel) objMo14909L2;
                composerMo14944y.mo14936q(-1454747621);
                if (z4) {
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(-1490010652, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11575b(Composer composer2, int i1111119) {
                            if ((i1111119 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1490010652, i1111119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:123)");
                            }
                            Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                            int iMo11600e = dateRangePickerState.mo11600e();
                            boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                            final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11576b(int i11111110) {
                                        dateRangePickerState2.mo11599d(i11111110);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11576b(((DisplayMode) obj).getValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            DatePickerKt.m11440h(modifierM5390h, iMo11600e, (Function1) objMo14909L3, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11575b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    composableLambdaM16516e = null;
                }
                ComposableLambda composableLambda117 = composableLambdaM16516e;
                composerMo14944y.mo14933n();
                DatePickerModalTokens datePickerModalTokens117 = DatePickerModalTokens.f22940a;
                int i1111119 = ((i13 >> 3) & 14) | 14155776;
                int i11111110 = i13 >> 6;
                DatePickerKt.m11433a(modifier2, function4, function11115, composableLambda117, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens117.m14126v(), composerMo14944y, 6), C1840Dp.m23553h(datePickerModalTokens117.m14125u() - f17601d), ComposableLambdaKt.m16516e(-57534331, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11577b(Composer composer2, int i11111111) {
                        if ((i11111111 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-57534331, i11111111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:137)");
                        }
                        Long lMo11604k = dateRangePickerState.mo11604k();
                        Long lMo11602h = dateRangePickerState.mo11602h();
                        long jM11601f = dateRangePickerState.m11601f();
                        int iMo11600e = dateRangePickerState.mo11600e();
                        boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                        final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                        Object objMo14909L3 = composer2.mo14909L();
                        if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function2<Long, Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11578b(Long l2, Long l3) {
                                    try {
                                        dateRangePickerState2.mo11603i(l2, l3);
                                    } catch (IllegalArgumentException unused) {
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11578b((Long) obj, (Long) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        Function2 function11116 = (Function2) objMo14909L3;
                        boolean zMo14935p3 = composer2.mo14935p(dateRangePickerState);
                        final DateRangePickerState dateRangePickerState3 = dateRangePickerState;
                        Object objMo14909L4 = composer2.mo14909L();
                        if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$2$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11579b(long j3) {
                                    dateRangePickerState3.m11596a(j3);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11579b(((Number) obj).longValue());
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L4);
                        }
                        DateRangePickerKt.m11560c(lMo11604k, lMo11602h, jM11601f, iMo11600e, function11116, (Function1) objMo14909L4, calendarModel117, dateRangePickerState.m11598c(), datePickerFormatter3, dateRangePickerState.m11597b(), datePickerColorsM11400c, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11577b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, i1111119 | (i11111110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11111110 & 896) | (i11111110 & 57344));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function2M16516e = function4;
                modifier3 = modifier2;
                z5 = z4;
                function5 = function11115;
                datePickerFormatter2 = datePickerFormatter3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                        i5 &= -897;
                    }
                    if (i6 != 0) {
                        i12 = 54;
                        function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11573b(Composer composer2, int i11111111) {
                                if ((i11111111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-162164694, i11111111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                }
                                DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11573b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i12 = 54;
                    }
                    if (i8 != 0) {
                        function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11574b(Composer composer2, int i11111111) {
                                if ((i11111111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-185279404, i11111111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                }
                                DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11574b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, i12);
                    }
                    if (i10 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                        function4 = function2M16516e;
                        z4 = z3;
                    } else {
                        function4 = function2M16516e;
                        z4 = z3;
                        datePickerColorsM11400c = datePickerColors2;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                        i5 &= -897;
                    }
                    if (i6 != 0) {
                        i12 = 54;
                        function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11573b(Composer composer2, int i11111111) {
                                if ((i11111111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-162164694, i11111111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                }
                                DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11573b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i12 = 54;
                    }
                    if (i8 != 0) {
                        function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11574b(Composer composer2, int i11111111) {
                                if ((i11111111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-185279404, i11111111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                }
                                DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11574b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, i12);
                    }
                    if (i10 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                        function4 = function2M16516e;
                        z4 = z3;
                    } else {
                        function4 = function2M16516e;
                        z4 = z3;
                        datePickerColorsM11400c = datePickerColors2;
                    }
                }
                i13 = i5;
                Function2 function11116 = function2M16516e2;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(650830774, i13, -1, "androidx.compose.material3.DateRangePicker (DateRangePicker.kt:113)");
                }
                localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
                zMo14935p = composerMo14944y.mo14935p(localeM10987a);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                final CalendarModel calendarModel118 = (CalendarModel) objMo14909L2;
                composerMo14944y.mo14936q(-1454747621);
                if (z4) {
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(-1490010652, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11575b(Composer composer2, int i11111111) {
                            if ((i11111111 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1490010652, i11111111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:123)");
                            }
                            Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                            int iMo11600e = dateRangePickerState.mo11600e();
                            boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                            final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11576b(int i11111112) {
                                        dateRangePickerState2.mo11599d(i11111112);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11576b(((DisplayMode) obj).getValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            DatePickerKt.m11440h(modifierM5390h, iMo11600e, (Function1) objMo14909L3, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11575b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    composableLambdaM16516e = null;
                }
                ComposableLambda composableLambda118 = composableLambdaM16516e;
                composerMo14944y.mo14933n();
                DatePickerModalTokens datePickerModalTokens118 = DatePickerModalTokens.f22940a;
                int i11111111 = ((i13 >> 3) & 14) | 14155776;
                int i11111112 = i13 >> 6;
                DatePickerKt.m11433a(modifier2, function4, function11116, composableLambda118, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens118.m14126v(), composerMo14944y, 6), C1840Dp.m23553h(datePickerModalTokens118.m14125u() - f17601d), ComposableLambdaKt.m16516e(-57534331, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11577b(Composer composer2, int i11111113) {
                        if ((i11111113 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-57534331, i11111113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:137)");
                        }
                        Long lMo11604k = dateRangePickerState.mo11604k();
                        Long lMo11602h = dateRangePickerState.mo11602h();
                        long jM11601f = dateRangePickerState.m11601f();
                        int iMo11600e = dateRangePickerState.mo11600e();
                        boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                        final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                        Object objMo14909L3 = composer2.mo14909L();
                        if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function2<Long, Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11578b(Long l2, Long l3) {
                                    try {
                                        dateRangePickerState2.mo11603i(l2, l3);
                                    } catch (IllegalArgumentException unused) {
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11578b((Long) obj, (Long) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        Function2 function11117 = (Function2) objMo14909L3;
                        boolean zMo14935p3 = composer2.mo14935p(dateRangePickerState);
                        final DateRangePickerState dateRangePickerState3 = dateRangePickerState;
                        Object objMo14909L4 = composer2.mo14909L();
                        if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$2$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11579b(long j3) {
                                    dateRangePickerState3.m11596a(j3);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11579b(((Number) obj).longValue());
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L4);
                        }
                        DateRangePickerKt.m11560c(lMo11604k, lMo11602h, jM11601f, iMo11600e, function11117, (Function1) objMo14909L4, calendarModel118, dateRangePickerState.m11598c(), datePickerFormatter3, dateRangePickerState.m11597b(), datePickerColorsM11400c, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11577b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, i11111111 | (i11111112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11111112 & 896) | (i11111112 & 57344));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function2M16516e = function4;
                modifier3 = modifier2;
                z5 = z4;
                function5 = function11116;
                datePickerFormatter2 = datePickerFormatter3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final DatePickerFormatter datePickerFormatter17 = datePickerFormatter2;
                final Function2 function11117 = function2M16516e;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11580b(Composer composer2, int i20) {
                        DateRangePickerKt.m11558a(dateRangePickerState, modifier3, datePickerFormatter17, function11117, function5, z5, datePickerColorsM11400c, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11580b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        function2M16516e2 = function3;
        i10 = i4 & 32;
        if (i10 != 0) {
            if ((196608 & i3) == 0) {
                z3 = z2;
                if (composerMo14944y.mo14938s(z3)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i5 |= i11;
            }
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    datePickerColors2 = datePickerColors;
                    if (composerMo14944y.mo14935p(datePickerColors2)) {
                    }
                    i5 |= i16;
                } else {
                    datePickerColors2 = datePickerColors;
                }
                i5 |= i16;
            } else {
                datePickerColors2 = datePickerColors;
            }
            if ((599187 & i5) == 599186) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                        i5 &= -897;
                    }
                    if (i6 != 0) {
                        i12 = 54;
                        function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11573b(Composer composer2, int i11111113) {
                                if ((i11111113 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-162164694, i11111113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                }
                                DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11573b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i12 = 54;
                    }
                    if (i8 != 0) {
                        function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11574b(Composer composer2, int i11111113) {
                                if ((i11111113 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-185279404, i11111113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                }
                                DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11574b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, i12);
                    }
                    if (i10 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                        function4 = function2M16516e;
                        z4 = z3;
                    } else {
                        function4 = function2M16516e;
                        z4 = z3;
                        datePickerColorsM11400c = datePickerColors2;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                        i5 &= -897;
                    }
                    if (i6 != 0) {
                        i12 = 54;
                        function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11573b(Composer composer2, int i11111113) {
                                if ((i11111113 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-162164694, i11111113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                }
                                DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11573b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i12 = 54;
                    }
                    if (i8 != 0) {
                        function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11574b(Composer composer2, int i11111113) {
                                if ((i11111113 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-185279404, i11111113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                }
                                DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11574b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, i12);
                    }
                    if (i10 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                        function4 = function2M16516e;
                        z4 = z3;
                    } else {
                        function4 = function2M16516e;
                        z4 = z3;
                        datePickerColorsM11400c = datePickerColors2;
                    }
                }
                i13 = i5;
                Function2 function11118 = function2M16516e2;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(650830774, i13, -1, "androidx.compose.material3.DateRangePicker (DateRangePicker.kt:113)");
                }
                localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
                zMo14935p = composerMo14944y.mo14935p(localeM10987a);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                final CalendarModel calendarModel119 = (CalendarModel) objMo14909L2;
                composerMo14944y.mo14936q(-1454747621);
                if (z4) {
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(-1490010652, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11575b(Composer composer2, int i11111113) {
                            if ((i11111113 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1490010652, i11111113, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:123)");
                            }
                            Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                            int iMo11600e = dateRangePickerState.mo11600e();
                            boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                            final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11576b(int i11111114) {
                                        dateRangePickerState2.mo11599d(i11111114);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11576b(((DisplayMode) obj).getValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            DatePickerKt.m11440h(modifierM5390h, iMo11600e, (Function1) objMo14909L3, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11575b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    composableLambdaM16516e = null;
                }
                ComposableLambda composableLambda119 = composableLambdaM16516e;
                composerMo14944y.mo14933n();
                DatePickerModalTokens datePickerModalTokens119 = DatePickerModalTokens.f22940a;
                int i11111113 = ((i13 >> 3) & 14) | 14155776;
                int i11111114 = i13 >> 6;
                DatePickerKt.m11433a(modifier2, function4, function11118, composableLambda119, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens119.m14126v(), composerMo14944y, 6), C1840Dp.m23553h(datePickerModalTokens119.m14125u() - f17601d), ComposableLambdaKt.m16516e(-57534331, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11577b(Composer composer2, int i11111115) {
                        if ((i11111115 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-57534331, i11111115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:137)");
                        }
                        Long lMo11604k = dateRangePickerState.mo11604k();
                        Long lMo11602h = dateRangePickerState.mo11602h();
                        long jM11601f = dateRangePickerState.m11601f();
                        int iMo11600e = dateRangePickerState.mo11600e();
                        boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                        final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                        Object objMo14909L3 = composer2.mo14909L();
                        if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function2<Long, Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11578b(Long l2, Long l3) {
                                    try {
                                        dateRangePickerState2.mo11603i(l2, l3);
                                    } catch (IllegalArgumentException unused) {
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11578b((Long) obj, (Long) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        Function2 function11119 = (Function2) objMo14909L3;
                        boolean zMo14935p3 = composer2.mo14935p(dateRangePickerState);
                        final DateRangePickerState dateRangePickerState3 = dateRangePickerState;
                        Object objMo14909L4 = composer2.mo14909L();
                        if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$2$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11579b(long j3) {
                                    dateRangePickerState3.m11596a(j3);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11579b(((Number) obj).longValue());
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L4);
                        }
                        DateRangePickerKt.m11560c(lMo11604k, lMo11602h, jM11601f, iMo11600e, function11119, (Function1) objMo14909L4, calendarModel119, dateRangePickerState.m11598c(), datePickerFormatter3, dateRangePickerState.m11597b(), datePickerColorsM11400c, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11577b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, i11111113 | (i11111114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11111114 & 896) | (i11111114 & 57344));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function2M16516e = function4;
                modifier3 = modifier2;
                z5 = z4;
                function5 = function11118;
                datePickerFormatter2 = datePickerFormatter3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                        i5 &= -897;
                    }
                    if (i6 != 0) {
                        i12 = 54;
                        function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11573b(Composer composer2, int i11111115) {
                                if ((i11111115 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-162164694, i11111115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                }
                                DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11573b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i12 = 54;
                    }
                    if (i8 != 0) {
                        function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11574b(Composer composer2, int i11111115) {
                                if ((i11111115 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-185279404, i11111115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                }
                                DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11574b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, i12);
                    }
                    if (i10 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                        function4 = function2M16516e;
                        z4 = z3;
                    } else {
                        function4 = function2M16516e;
                        z4 = z3;
                        datePickerColorsM11400c = datePickerColors2;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                        i5 &= -897;
                    }
                    if (i6 != 0) {
                        i12 = 54;
                        function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11573b(Composer composer2, int i11111115) {
                                if ((i11111115 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-162164694, i11111115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                                }
                                DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11573b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i12 = 54;
                    }
                    if (i8 != 0) {
                        function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11574b(Composer composer2, int i11111115) {
                                if ((i11111115 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-185279404, i11111115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                                }
                                DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11574b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, i12);
                    }
                    if (i10 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                        function4 = function2M16516e;
                        z4 = z3;
                    } else {
                        function4 = function2M16516e;
                        z4 = z3;
                        datePickerColorsM11400c = datePickerColors2;
                    }
                }
                i13 = i5;
                Function2 function11119 = function2M16516e2;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(650830774, i13, -1, "androidx.compose.material3.DateRangePicker (DateRangePicker.kt:113)");
                }
                localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
                zMo14935p = composerMo14944y.mo14935p(localeM10987a);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                final CalendarModel calendarModel1110 = (CalendarModel) objMo14909L2;
                composerMo14944y.mo14936q(-1454747621);
                if (z4) {
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(-1490010652, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11575b(Composer composer2, int i11111115) {
                            if ((i11111115 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1490010652, i11111115, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:123)");
                            }
                            Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                            int iMo11600e = dateRangePickerState.mo11600e();
                            boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                            final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11576b(int i11111116) {
                                        dateRangePickerState2.mo11599d(i11111116);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11576b(((DisplayMode) obj).getValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            DatePickerKt.m11440h(modifierM5390h, iMo11600e, (Function1) objMo14909L3, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11575b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    composableLambdaM16516e = null;
                }
                ComposableLambda composableLambda1110 = composableLambdaM16516e;
                composerMo14944y.mo14933n();
                DatePickerModalTokens datePickerModalTokens1110 = DatePickerModalTokens.f22940a;
                int i11111115 = ((i13 >> 3) & 14) | 14155776;
                int i11111116 = i13 >> 6;
                DatePickerKt.m11433a(modifier2, function4, function11119, composableLambda1110, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens1110.m14126v(), composerMo14944y, 6), C1840Dp.m23553h(datePickerModalTokens1110.m14125u() - f17601d), ComposableLambdaKt.m16516e(-57534331, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11577b(Composer composer2, int i11111117) {
                        if ((i11111117 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-57534331, i11111117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:137)");
                        }
                        Long lMo11604k = dateRangePickerState.mo11604k();
                        Long lMo11602h = dateRangePickerState.mo11602h();
                        long jM11601f = dateRangePickerState.m11601f();
                        int iMo11600e = dateRangePickerState.mo11600e();
                        boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                        final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                        Object objMo14909L3 = composer2.mo14909L();
                        if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function2<Long, Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11578b(Long l2, Long l3) {
                                    try {
                                        dateRangePickerState2.mo11603i(l2, l3);
                                    } catch (IllegalArgumentException unused) {
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11578b((Long) obj, (Long) obj2);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        Function2 function111110 = (Function2) objMo14909L3;
                        boolean zMo14935p3 = composer2.mo14935p(dateRangePickerState);
                        final DateRangePickerState dateRangePickerState3 = dateRangePickerState;
                        Object objMo14909L4 = composer2.mo14909L();
                        if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$2$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11579b(long j3) {
                                    dateRangePickerState3.m11596a(j3);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11579b(((Number) obj).longValue());
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L4);
                        }
                        DateRangePickerKt.m11560c(lMo11604k, lMo11602h, jM11601f, iMo11600e, function111110, (Function1) objMo14909L4, calendarModel1110, dateRangePickerState.m11598c(), datePickerFormatter3, dateRangePickerState.m11597b(), datePickerColorsM11400c, composer2, 0, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11577b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, i11111115 | (i11111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11111116 & 896) | (i11111116 & 57344));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function2M16516e = function4;
                modifier3 = modifier2;
                z5 = z4;
                function5 = function11119;
                datePickerFormatter2 = datePickerFormatter3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final DatePickerFormatter datePickerFormatter18 = datePickerFormatter2;
                final Function2 function111110 = function2M16516e;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11580b(Composer composer2, int i20) {
                        DateRangePickerKt.m11558a(dateRangePickerState, modifier3, datePickerFormatter18, function111110, function5, z5, datePickerColorsM11400c, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11580b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 196608;
        z3 = z2;
        if ((1572864 & i3) == 0) {
            if ((i4 & 64) == 0) {
                datePickerColors2 = datePickerColors;
                if (composerMo14944y.mo14935p(datePickerColors2)) {
                }
                i5 |= i16;
            } else {
                datePickerColors2 = datePickerColors;
            }
            i5 |= i16;
        } else {
            datePickerColors2 = datePickerColors;
        }
        if ((599187 & i5) == 599186) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i4 & 4) != 0) {
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                    i5 &= -897;
                }
                if (i6 != 0) {
                    i12 = 54;
                    function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11573b(Composer composer2, int i11111117) {
                            if ((i11111117 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-162164694, i11111117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                            }
                            DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11573b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    i12 = 54;
                }
                if (i8 != 0) {
                    function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11574b(Composer composer2, int i11111117) {
                            if ((i11111117 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-185279404, i11111117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                            }
                            DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11574b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, i12);
                }
                if (i10 != 0) {
                    z3 = true;
                }
                if ((i4 & 64) != 0) {
                    i5 &= -3670017;
                    datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                    function4 = function2M16516e;
                    z4 = z3;
                } else {
                    function4 = function2M16516e;
                    z4 = z3;
                    datePickerColorsM11400c = datePickerColors2;
                }
            } else {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i4 & 4) != 0) {
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                    i5 &= -897;
                }
                if (i6 != 0) {
                    i12 = 54;
                    function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11573b(Composer composer2, int i11111117) {
                            if ((i11111117 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-162164694, i11111117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                            }
                            DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11573b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    i12 = 54;
                }
                if (i8 != 0) {
                    function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11574b(Composer composer2, int i11111117) {
                            if ((i11111117 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-185279404, i11111117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                            }
                            DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11574b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, i12);
                }
                if (i10 != 0) {
                    z3 = true;
                }
                if ((i4 & 64) != 0) {
                    i5 &= -3670017;
                    datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                    function4 = function2M16516e;
                    z4 = z3;
                } else {
                    function4 = function2M16516e;
                    z4 = z3;
                    datePickerColorsM11400c = datePickerColors2;
                }
            }
            i13 = i5;
            Function2 function111111 = function2M16516e2;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(650830774, i13, -1, "androidx.compose.material3.DateRangePicker (DateRangePicker.kt:113)");
            }
            localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
            zMo14935p = composerMo14944y.mo14935p(localeM10987a);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            final CalendarModel calendarModel1111 = (CalendarModel) objMo14909L2;
            composerMo14944y.mo14936q(-1454747621);
            if (z4) {
                composableLambdaM16516e = ComposableLambdaKt.m16516e(-1490010652, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11575b(Composer composer2, int i11111117) {
                        if ((i11111117 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1490010652, i11111117, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:123)");
                        }
                        Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                        int iMo11600e = dateRangePickerState.mo11600e();
                        boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                        final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                        Object objMo14909L3 = composer2.mo14909L();
                        if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4$1$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11576b(int i11111118) {
                                    dateRangePickerState2.mo11599d(i11111118);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11576b(((DisplayMode) obj).getValue());
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        DatePickerKt.m11440h(modifierM5390h, iMo11600e, (Function1) objMo14909L3, composer2, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11575b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
            } else {
                composableLambdaM16516e = null;
            }
            ComposableLambda composableLambda1111 = composableLambdaM16516e;
            composerMo14944y.mo14933n();
            DatePickerModalTokens datePickerModalTokens1111 = DatePickerModalTokens.f22940a;
            int i11111117 = ((i13 >> 3) & 14) | 14155776;
            int i11111118 = i13 >> 6;
            DatePickerKt.m11433a(modifier2, function4, function111111, composableLambda1111, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens1111.m14126v(), composerMo14944y, 6), C1840Dp.m23553h(datePickerModalTokens1111.m14125u() - f17601d), ComposableLambdaKt.m16516e(-57534331, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11577b(Composer composer2, int i11111119) {
                    if ((i11111119 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-57534331, i11111119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:137)");
                    }
                    Long lMo11604k = dateRangePickerState.mo11604k();
                    Long lMo11602h = dateRangePickerState.mo11602h();
                    long jM11601f = dateRangePickerState.m11601f();
                    int iMo11600e = dateRangePickerState.mo11600e();
                    boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                    final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                    Object objMo14909L3 = composer2.mo14909L();
                    if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                        objMo14909L3 = new Function2<Long, Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11578b(Long l2, Long l3) {
                                try {
                                    dateRangePickerState2.mo11603i(l2, l3);
                                } catch (IllegalArgumentException unused) {
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11578b((Long) obj, (Long) obj2);
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L3);
                    }
                    Function2 function111112 = (Function2) objMo14909L3;
                    boolean zMo14935p3 = composer2.mo14935p(dateRangePickerState);
                    final DateRangePickerState dateRangePickerState3 = dateRangePickerState;
                    Object objMo14909L4 = composer2.mo14909L();
                    if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                        objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$2$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11579b(long j3) {
                                dateRangePickerState3.m11596a(j3);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m11579b(((Number) obj).longValue());
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L4);
                    }
                    DateRangePickerKt.m11560c(lMo11604k, lMo11602h, jM11601f, iMo11600e, function111112, (Function1) objMo14909L4, calendarModel1111, dateRangePickerState.m11598c(), datePickerFormatter3, dateRangePickerState.m11597b(), datePickerColorsM11400c, composer2, 0, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11577b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, i11111117 | (i11111118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11111118 & 896) | (i11111118 & 57344));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            function2M16516e = function4;
            modifier3 = modifier2;
            z5 = z4;
            function5 = function111111;
            datePickerFormatter2 = datePickerFormatter3;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i4 & 4) != 0) {
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                    i5 &= -897;
                }
                if (i6 != 0) {
                    i12 = 54;
                    function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11573b(Composer composer2, int i11111119) {
                            if ((i11111119 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-162164694, i11111119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                            }
                            DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11573b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    i12 = 54;
                }
                if (i8 != 0) {
                    function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11574b(Composer composer2, int i11111119) {
                            if ((i11111119 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-185279404, i11111119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                            }
                            DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11574b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, i12);
                }
                if (i10 != 0) {
                    z3 = true;
                }
                if ((i4 & 64) != 0) {
                    i5 &= -3670017;
                    datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                    function4 = function2M16516e;
                    z4 = z3;
                } else {
                    function4 = function2M16516e;
                    z4 = z3;
                    datePickerColorsM11400c = datePickerColors2;
                }
            } else {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i4 & 4) != 0) {
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = DatePickerDefaults.m11397e(DatePickerDefaults.f17179a, null, null, null, 7, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    datePickerFormatter3 = (DatePickerFormatter) objMo14909L;
                    i5 &= -897;
                }
                if (i6 != 0) {
                    i12 = 54;
                    function2M16516e = ComposableLambdaKt.m16516e(-162164694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11573b(Composer composer2, int i11111119) {
                            if ((i11111119 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-162164694, i11111119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:97)");
                            }
                            DateRangePickerDefaults.f17567a.m11551c(dateRangePickerState.mo11600e(), PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17599b), composer2, 432, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11573b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    i12 = 54;
                }
                if (i8 != 0) {
                    function2M16516e2 = ComposableLambdaKt.m16516e(-185279404, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11574b(Composer composer2, int i11111119) {
                            if ((i11111119 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-185279404, i11111119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:103)");
                            }
                            DateRangePickerDefaults.f17567a.m11550b(dateRangePickerState.mo11604k(), dateRangePickerState.mo11602h(), dateRangePickerState.mo11600e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.f17600c), composer2, 221184, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11574b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, i12);
                }
                if (i10 != 0) {
                    z3 = true;
                }
                if ((i4 & 64) != 0) {
                    i5 &= -3670017;
                    datePickerColorsM11400c = DatePickerDefaults.f17179a.m11400c(composerMo14944y, 6);
                    function4 = function2M16516e;
                    z4 = z3;
                } else {
                    function4 = function2M16516e;
                    z4 = z3;
                    datePickerColorsM11400c = datePickerColors2;
                }
            }
            i13 = i5;
            Function2 function111112 = function2M16516e2;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(650830774, i13, -1, "androidx.compose.material3.DateRangePicker (DateRangePicker.kt:113)");
            }
            localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
            zMo14935p = composerMo14944y.mo14935p(localeM10987a);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            final CalendarModel calendarModel1112 = (CalendarModel) objMo14909L2;
            composerMo14944y.mo14936q(-1454747621);
            if (z4) {
                composableLambdaM16516e = ComposableLambdaKt.m16516e(-1490010652, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11575b(Composer composer2, int i11111119) {
                        if ((i11111119 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1490010652, i11111119, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:123)");
                        }
                        Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                        int iMo11600e = dateRangePickerState.mo11600e();
                        boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                        final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                        Object objMo14909L3 = composer2.mo14909L();
                        if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4$1$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11576b(int i111111110) {
                                    dateRangePickerState2.mo11599d(i111111110);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11576b(((DisplayMode) obj).getValue());
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        DatePickerKt.m11440h(modifierM5390h, iMo11600e, (Function1) objMo14909L3, composer2, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11575b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
            } else {
                composableLambdaM16516e = null;
            }
            ComposableLambda composableLambda1112 = composableLambdaM16516e;
            composerMo14944y.mo14933n();
            DatePickerModalTokens datePickerModalTokens1112 = DatePickerModalTokens.f22940a;
            int i11111119 = ((i13 >> 3) & 14) | 14155776;
            int i111111110 = i13 >> 6;
            DatePickerKt.m11433a(modifier2, function4, function111112, composableLambda1112, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens1112.m14126v(), composerMo14944y, 6), C1840Dp.m23553h(datePickerModalTokens1112.m14125u() - f17601d), ComposableLambdaKt.m16516e(-57534331, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11577b(Composer composer2, int i111111111) {
                    if ((i111111111 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-57534331, i111111111, -1, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:137)");
                    }
                    Long lMo11604k = dateRangePickerState.mo11604k();
                    Long lMo11602h = dateRangePickerState.mo11602h();
                    long jM11601f = dateRangePickerState.m11601f();
                    int iMo11600e = dateRangePickerState.mo11600e();
                    boolean zMo14935p2 = composer2.mo14935p(dateRangePickerState);
                    final DateRangePickerState dateRangePickerState2 = dateRangePickerState;
                    Object objMo14909L3 = composer2.mo14909L();
                    if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                        objMo14909L3 = new Function2<Long, Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11578b(Long l2, Long l3) {
                                try {
                                    dateRangePickerState2.mo11603i(l2, l3);
                                } catch (IllegalArgumentException unused) {
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11578b((Long) obj, (Long) obj2);
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L3);
                    }
                    Function2 function111113 = (Function2) objMo14909L3;
                    boolean zMo14935p3 = composer2.mo14935p(dateRangePickerState);
                    final DateRangePickerState dateRangePickerState3 = dateRangePickerState;
                    Object objMo14909L4 = composer2.mo14909L();
                    if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                        objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$2$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11579b(long j3) {
                                dateRangePickerState3.m11596a(j3);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m11579b(((Number) obj).longValue());
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L4);
                    }
                    DateRangePickerKt.m11560c(lMo11604k, lMo11602h, jM11601f, iMo11600e, function111113, (Function1) objMo14909L4, calendarModel1112, dateRangePickerState.m11598c(), datePickerFormatter3, dateRangePickerState.m11597b(), datePickerColorsM11400c, composer2, 0, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11577b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, i11111119 | (i111111110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111111110 & 896) | (i111111110 & 57344));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            function2M16516e = function4;
            modifier3 = modifier2;
            z5 = z4;
            function5 = function111112;
            datePickerFormatter2 = datePickerFormatter3;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final DatePickerFormatter datePickerFormatter19 = datePickerFormatter2;
            final Function2 function111113 = function2M16516e;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11580b(Composer composer2, int i20) {
                    DateRangePickerKt.m11558a(dateRangePickerState, modifier3, datePickerFormatter19, function111113, function5, z5, datePickerColorsM11400c, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11580b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m11559b(final Long l2, final Long l3, final long j3, final Function2 function2, final Function1 function1, final CalendarModel calendarModel, final IntRange intRange, final DatePickerFormatter datePickerFormatter, final SelectableDates selectableDates, final DatePickerColors datePickerColors, Composer composer, final int i3) {
        int i4;
        Composer composer2;
        Composer composerMo14944y = composer.mo14944y(-787063721);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(l2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14935p(l3) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14941v(j3) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerMo14944y.mo14911N(function2) ? C13781a.f101803n : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerMo14944y.mo14911N(function1) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i3) == 0) {
            i4 |= composerMo14944y.mo14911N(calendarModel) ? 131072 : 65536;
        }
        if ((1572864 & i3) == 0) {
            i4 |= composerMo14944y.mo14911N(intRange) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((12582912 & i3) == 0) {
            i4 |= (16777216 & i3) == 0 ? composerMo14944y.mo14935p(datePickerFormatter) : composerMo14944y.mo14911N(datePickerFormatter) ? 8388608 : 4194304;
        }
        if ((100663296 & i3) == 0) {
            i4 |= composerMo14944y.mo14935p(selectableDates) ? 67108864 : 33554432;
        }
        if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
            i4 |= composerMo14944y.mo14935p(datePickerColors) ? DriveFile.MODE_WRITE_ONLY : DriveFile.MODE_READ_ONLY;
        }
        if ((i4 & 306783379) == 306783378 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            composer2 = composerMo14944y;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-787063721, i4, -1, "androidx.compose.material3.DateRangePickerContent (DateRangePicker.kt:715)");
            }
            LazyListState lazyListStateM5895c = LazyListStateKt.m5895c(calendarModel.mo13741g(j3).m13762g(intRange), 0, composerMo14944y, 0, 2);
            Modifier modifierM5393k = PaddingKt.m5393k(Modifier.INSTANCE, DatePickerKt.m11428G(), 0.0f, 2, null);
            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composerMo14944y, 0);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k);
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion.m19969a();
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
            Updater.m15877e(composerM15873a, measurePolicyM5098a, companion.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
            Function2 function2M19970b = companion.m19970b();
            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
            DatePickerKt.m11445m(datePickerColors, calendarModel, composerMo14944y, ((i4 >> 27) & 14) | ((i4 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
            composer2 = composerMo14944y;
            m11561d(lazyListStateM5895c, l2, l3, function2, function1, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, composer2, ((i4 << 3) & 1008) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (3670016 & i4) | (29360128 & i4) | (234881024 & i4) | (1879048192 & i4));
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePickerContent$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11581b(Composer composer3, int i5) {
                    DateRangePickerKt.m11559b(l2, l3, j3, function2, function1, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, composer3, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11581b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m11560c(final Long l2, final Long l3, final long j3, final int i3, final Function2 function2, final Function1 function1, final CalendarModel calendarModel, final IntRange intRange, final DatePickerFormatter datePickerFormatter, final SelectableDates selectableDates, final DatePickerColors datePickerColors, Composer composer, final int i4, final int i5) {
        int i6;
        int i7;
        Composer composerMo14944y = composer.mo14944y(-532789335);
        if ((i4 & 6) == 0) {
            i6 = (composerMo14944y.mo14935p(l2) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= composerMo14944y.mo14935p(l3) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= composerMo14944y.mo14941v(j3) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= composerMo14944y.mo14940u(i3) ? C13781a.f101803n : 1024;
        }
        if ((i4 & 24576) == 0) {
            i6 |= composerMo14944y.mo14911N(function2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i4) == 0) {
            i6 |= composerMo14944y.mo14911N(function1) ? 131072 : 65536;
        }
        if ((1572864 & i4) == 0) {
            i6 |= composerMo14944y.mo14911N(calendarModel) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((12582912 & i4) == 0) {
            i6 |= composerMo14944y.mo14911N(intRange) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i6 |= (i4 & 134217728) == 0 ? composerMo14944y.mo14935p(datePickerFormatter) : composerMo14944y.mo14911N(datePickerFormatter) ? 67108864 : 33554432;
        }
        if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
            i6 |= composerMo14944y.mo14935p(selectableDates) ? DriveFile.MODE_WRITE_ONLY : DriveFile.MODE_READ_ONLY;
        }
        if ((i5 & 6) == 0) {
            i7 = i5 | (composerMo14944y.mo14935p(datePickerColors) ? 4 : 2);
        } else {
            i7 = i5;
        }
        if ((i6 & 306783379) == 306783378 && (i7 & 3) == 2 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-532789335, i6, i7, "androidx.compose.material3.SwitchableDateEntryContent (DateRangePicker.kt:661)");
            }
            CrossfadeKt.m2824b(DisplayMode.m11625c(i3), SemanticsModifierKt.m21748d(Modifier.INSTANCE, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$SwitchableDateEntryContent$1
                /* JADX INFO: renamed from: b */
                public final void m11582b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    SemanticsPropertiesKt.m21873Z(semanticsPropertyReceiver, true);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m11582b((SemanticsPropertyReceiver) obj);
                    return Unit.f175455a;
                }
            }, 1, null), AnimationSpecKt.m3256l(0.0f, 0.0f, null, 7, null), null, ComposableLambdaKt.m16516e(-1026642619, true, new Function3<DisplayMode, Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$SwitchableDateEntryContent$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX INFO: renamed from: b */
                public final void m11583b(int i8, Composer composer2, int i9) {
                    int i10;
                    if ((i9 & 6) == 0) {
                        i10 = i9 | (composer2.mo14940u(i8) ? 4 : 2);
                    } else {
                        i10 = i9;
                    }
                    if ((i10 & 19) == 18 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1026642619, i10, -1, "androidx.compose.material3.SwitchableDateEntryContent.<anonymous> (DateRangePicker.kt:673)");
                    }
                    DisplayMode.Companion companion = DisplayMode.INSTANCE;
                    if (DisplayMode.m11628f(i8, companion.m11633b())) {
                        composer2.mo14936q(-1871305297);
                        DateRangePickerKt.m11559b(l2, l3, j3, function2, function1, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, composer2, 0);
                        composer2.mo14933n();
                    } else if (DisplayMode.m11628f(i8, companion.m11632a())) {
                        composer2.mo14936q(-1871284056);
                        DateRangeInputKt.m11536a(l2, l3, function2, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, composer2, 0);
                        composer2.mo14933n();
                    } else {
                        composer2.mo14936q(2120210493);
                        composer2.mo14933n();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    m11583b(((DisplayMode) obj).getValue(), (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, ((i6 >> 9) & 14) | 24960, 8);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$SwitchableDateEntryContent$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11584b(Composer composer2, int i8) {
                    DateRangePickerKt.m11560c(l2, l3, j3, i3, function2, function1, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11584b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m11561d(final LazyListState lazyListState, final Long l2, final Long l3, final Function2 function2, final Function1 function1, final CalendarModel calendarModel, final IntRange intRange, final DatePickerFormatter datePickerFormatter, final SelectableDates selectableDates, final DatePickerColors datePickerColors, Composer composer, final int i3) {
        int i4;
        Composer composer2;
        Composer composerMo14944y = composer.mo14944y(1257365001);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(lazyListState) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14935p(l2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14935p(l3) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerMo14944y.mo14911N(function2) ? C13781a.f101803n : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerMo14944y.mo14911N(function1) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i3) == 0) {
            i4 |= composerMo14944y.mo14911N(calendarModel) ? 131072 : 65536;
        }
        if ((1572864 & i3) == 0) {
            i4 |= composerMo14944y.mo14911N(intRange) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((12582912 & i3) == 0) {
            i4 |= (16777216 & i3) == 0 ? composerMo14944y.mo14935p(datePickerFormatter) : composerMo14944y.mo14911N(datePickerFormatter) ? 8388608 : 4194304;
        }
        if ((100663296 & i3) == 0) {
            i4 |= composerMo14944y.mo14935p(selectableDates) ? 67108864 : 33554432;
        }
        if ((805306368 & i3) == 0) {
            i4 |= composerMo14944y.mo14935p(datePickerColors) ? DriveFile.MODE_WRITE_ONLY : DriveFile.MODE_READ_ONLY;
        }
        if ((i4 & 306783379) == 306783378 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            composer2 = composerMo14944y;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1257365001, i4, -1, "androidx.compose.material3.VerticalMonthsList (DateRangePicker.kt:753)");
            }
            final CalendarDate calendarDateMo13743i = calendarModel.mo13743i();
            boolean zMo14935p = composerMo14944y.mo14935p(intRange);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = calendarModel.mo13740f(intRange.getFirst(), 1);
                composerMo14944y.mo14902E(objMo14909L);
            }
            final CalendarMonth calendarMonth = (CalendarMonth) objMo14909L;
            int i5 = i4;
            TextKt.m13177a(TypographyKt.m13460c(DatePickerModalTokens.f22940a.m14110f(), composerMo14944y, 6), ComposableLambdaKt.m16516e(1090773432, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11585b(Composer composer3, int i6) {
                    if ((i6 & 3) == 2 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1090773432, i6, -1, "androidx.compose.material3.VerticalMonthsList.<anonymous> (DateRangePicker.kt:763)");
                    }
                    Object objMo14909L2 = composer3.mo14909L();
                    Composer.Companion companion = Composer.INSTANCE;
                    if (objMo14909L2 == companion.m14946a()) {
                        Object compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composer3));
                        composer3.mo14902E(compositionScopedCoroutineScopeCanceller);
                        objMo14909L2 = compositionScopedCoroutineScopeCanceller;
                    }
                    CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L2).getCoroutineScope();
                    Strings.Companion companion2 = Strings.INSTANCE;
                    String strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19604H), composer3, 0);
                    String strM13855a2 = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19603G), composer3, 0);
                    boolean zMo14935p2 = composer3.mo14935p(l2) | composer3.mo14935p(l3) | composer3.mo14935p(function2);
                    final Long l4 = l2;
                    final Long l5 = l3;
                    final Function2 function3 = function2;
                    Object objMo14909L3 = composer3.mo14909L();
                    if (zMo14935p2 || objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1$onDateSelectionChange$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11593b(long j3) {
                                DateRangePickerKt.m11572o(j3, l4, l5, function3);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m11593b(((Number) obj).longValue());
                                return Unit.f175455a;
                            }
                        };
                        composer3.mo14902E(objMo14909L3);
                    }
                    final Function1 function4 = (Function1) objMo14909L3;
                    final List listM11569l = DateRangePickerKt.m11569l(lazyListState, coroutineScope, strM13855a, strM13855a2);
                    Modifier modifierM21748d = SemanticsModifierKt.m21748d(Modifier.INSTANCE, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1.1
                        /* JADX INFO: renamed from: b */
                        public final void m11586b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21849D0(semanticsPropertyReceiver, new ScrollAxisRange(new Function0<Float>() { // from class: androidx.compose.material3.DateRangePickerKt.VerticalMonthsList.1.1.1
                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Float invoke() {
                                    return Float.valueOf(0.0f);
                                }
                            }, new Function0<Float>() { // from class: androidx.compose.material3.DateRangePickerKt.VerticalMonthsList.1.1.2
                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Float invoke() {
                                    return Float.valueOf(0.0f);
                                }
                            }, false, 4, null));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m11586b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    }, 1, null);
                    LazyListState lazyListState2 = lazyListState;
                    boolean zMo14911N = composer3.mo14911N(intRange) | composer3.mo14911N(calendarModel) | composer3.mo14935p(calendarMonth) | composer3.mo14911N(datePickerFormatter) | composer3.mo14911N(listM11569l) | composer3.mo14935p(datePickerColors) | composer3.mo14935p(l2) | composer3.mo14935p(l3) | composer3.mo14935p(function4) | composer3.mo14935p(calendarDateMo13743i) | composer3.mo14935p(selectableDates);
                    final IntRange intRange2 = intRange;
                    final CalendarModel calendarModel2 = calendarModel;
                    final CalendarMonth calendarMonth2 = calendarMonth;
                    final Long l6 = l2;
                    final Long l7 = l3;
                    final CalendarDate calendarDate = calendarDateMo13743i;
                    final DatePickerFormatter datePickerFormatter2 = datePickerFormatter;
                    final SelectableDates selectableDates2 = selectableDates;
                    final DatePickerColors datePickerColors2 = datePickerColors;
                    Object objMo14909L4 = composer3.mo14909L();
                    if (zMo14911N || objMo14909L4 == companion.m14946a()) {
                        objMo14909L4 = new Function1<LazyListScope, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11589b(LazyListScope lazyListScope) {
                                int iM11431J = DatePickerKt.m11431J(intRange2);
                                final CalendarModel calendarModel3 = calendarModel2;
                                final CalendarMonth calendarMonth3 = calendarMonth2;
                                final Long l8 = l6;
                                final Long l9 = l7;
                                final Function1 function5 = function4;
                                final CalendarDate calendarDate2 = calendarDate;
                                final DatePickerFormatter datePickerFormatter3 = datePickerFormatter2;
                                final SelectableDates selectableDates3 = selectableDates2;
                                final DatePickerColors datePickerColors3 = datePickerColors2;
                                final List list = listM11569l;
                                LazyListScope.CC.m5832b(lazyListScope, iM11431J, null, null, ComposableLambdaKt.m16514c(-1413501381, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1$2$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(4);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11590b(LazyItemScope lazyItemScope, int i7, Composer composer4, int i8) {
                                        int i9;
                                        SelectedRangeInfo selectedRangeInfo;
                                        if ((i8 & 6) == 0) {
                                            i9 = i8 | (composer4.mo14935p(lazyItemScope) ? 4 : 2);
                                        } else {
                                            i9 = i8;
                                        }
                                        if ((i8 & 48) == 0) {
                                            i9 |= composer4.mo14940u(i7) ? 32 : 16;
                                        }
                                        if ((i9 & 147) == 146 && composer4.mo14921b()) {
                                            composer4.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1413501381, i9, -1, "androidx.compose.material3.VerticalMonthsList.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DateRangePicker.kt:796)");
                                        }
                                        final CalendarMonth calendarMonthMo13746l = calendarModel3.mo13746l(calendarMonth3, i7);
                                        Modifier modifierM5904a = AbstractC0741a.m5904a(lazyItemScope, Modifier.INSTANCE, 0.0f, 1, null);
                                        Long l10 = l8;
                                        Long l11 = l9;
                                        Function1 function6 = function5;
                                        CalendarDate calendarDate3 = calendarDate2;
                                        final DatePickerFormatter datePickerFormatter4 = datePickerFormatter3;
                                        SelectableDates selectableDates4 = selectableDates3;
                                        final DatePickerColors datePickerColors4 = datePickerColors3;
                                        final List list2 = list;
                                        CalendarModel calendarModel4 = calendarModel3;
                                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer4, 0);
                                        int iM14891a = ComposablesKt.m14891a(composer4, 0);
                                        CompositionLocalMap compositionLocalMapMo14923d = composer4.mo14923d();
                                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer4, modifierM5904a);
                                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                        Function0 function0M19969a = companion3.m19969a();
                                        if (!(composer4.getApplier() instanceof Applier)) {
                                            ComposablesKt.m14893c();
                                        }
                                        composer4.mo14928i();
                                        if (composer4.getInserting()) {
                                            composer4.mo14915R(function0M19969a);
                                        } else {
                                            composer4.mo14924e();
                                        }
                                        Composer composerM15873a = Updater.m15873a(composer4);
                                        Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
                                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                                        Function2 function2M19970b = companion3.m19970b();
                                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                        }
                                        Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
                                        TextKt.m13177a(TypographyKt.m13460c(DatePickerModalTokens.f22940a.m14128x(), composer4, 6), ComposableLambdaKt.m16516e(1622100276, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1$2$1$1$1$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(2);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m11591b(Composer composer5, int i10) {
                                                if ((i10 & 3) == 2 && composer5.mo14921b()) {
                                                    composer5.mo14930k();
                                                    return;
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15078S(1622100276, i10, -1, "androidx.compose.material3.VerticalMonthsList.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DateRangePicker.kt:799)");
                                                }
                                                String strMo11420a = datePickerFormatter4.mo11420a(Long.valueOf(calendarMonthMo13746l.getStartUtcTimeMillis()), CalendarLocale_androidKt.m10987a(composer5, 0));
                                                if (strMo11420a == null) {
                                                    strMo11420a = "-";
                                                }
                                                String str = strMo11420a;
                                                Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DateRangePickerKt.m11571n());
                                                boolean zMo14911N2 = composer5.mo14911N(list2);
                                                final List list3 = list2;
                                                Object objMo14909L5 = composer5.mo14909L();
                                                if (zMo14911N2 || objMo14909L5 == Composer.INSTANCE.m14946a()) {
                                                    objMo14909L5 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1$2$1$1$1$1$1$1
                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        {
                                                            super(1);
                                                        }

                                                        /* JADX INFO: renamed from: b */
                                                        public final void m11592b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                                            SemanticsPropertiesKt.m21877b0(semanticsPropertyReceiver, list3);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function1
                                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                            m11592b((SemanticsPropertyReceiver) obj);
                                                            return Unit.f175455a;
                                                        }
                                                    };
                                                    composer5.mo14902E(objMo14909L5);
                                                }
                                                TextKt.m13179c(str, SemanticsModifierKt.m21748d(modifierM5390h, false, (Function1) objMo14909L5, 1, null), datePickerColors4.getSubheadContentColor(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer5, 0, 0, 131064);
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15077R();
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                m11591b((Composer) obj, ((Number) obj2).intValue());
                                                return Unit.f175455a;
                                            }
                                        }, composer4, 54), composer4, 48);
                                        composer4.mo14936q(2125314509);
                                        if (l10 == null || l11 == null) {
                                            datePickerColors4 = datePickerColors4;
                                            selectedRangeInfo = null;
                                        } else {
                                            boolean zMo14935p3 = composer4.mo14935p(l10) | composer4.mo14935p(l11);
                                            Object objMo14909L5 = composer4.mo14909L();
                                            if (zMo14935p3 || objMo14909L5 == Composer.INSTANCE.m14946a()) {
                                                objMo14909L5 = SelectedRangeInfo.INSTANCE.m12672a(calendarMonthMo13746l, calendarModel4.mo13736b(l10.longValue()), calendarModel4.mo13736b(l11.longValue()));
                                                composer4.mo14902E(objMo14909L5);
                                            }
                                            selectedRangeInfo = (SelectedRangeInfo) objMo14909L5;
                                        }
                                        composer4.mo14933n();
                                        DatePickerKt.m11442j(calendarMonthMo13746l, function6, calendarDate3.getUtcTimeMillis(), l10, l11, selectedRangeInfo, datePickerFormatter4, selectableDates4, datePickerColors4, composer4, 0);
                                        composer4.mo14926g();
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function4
                                    /* JADX INFO: renamed from: z */
                                    public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
                                        m11590b((LazyItemScope) obj, ((Number) obj2).intValue(), (Composer) obj3, ((Number) obj4).intValue());
                                        return Unit.f175455a;
                                    }
                                }), 6, null);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m11589b((LazyListScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer3.mo14902E(objMo14909L4);
                    }
                    LazyDslKt.m5702b(modifierM21748d, lazyListState2, null, false, null, null, null, false, (Function1) objMo14909L4, composer3, 0, 252);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11585b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, 48);
            int i6 = i5 & 14;
            composer2 = composerMo14944y;
            boolean zMo14911N = (i6 == 4) | ((i5 & 57344) == 16384) | composerMo14944y.mo14911N(calendarModel) | composer2.mo14911N(intRange);
            Object objMo14909L2 = composer2.mo14909L();
            if (zMo14911N || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                DateRangePickerKt$VerticalMonthsList$2$1 dateRangePickerKt$VerticalMonthsList$2$1 = new DateRangePickerKt$VerticalMonthsList$2$1(lazyListState, function1, calendarModel, intRange, null);
                composer2.mo14902E(dateRangePickerKt$VerticalMonthsList$2$1);
                objMo14909L2 = dateRangePickerKt$VerticalMonthsList$2$1;
            }
            EffectsKt.m15220e(lazyListState, (Function2) objMo14909L2, composer2, i6);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11594b(Composer composer3, int i7) {
                    DateRangePickerKt.m11561d(lazyListState, l2, l3, function2, function1, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, composer3, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11594b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final List m11569l(final LazyListState lazyListState, final CoroutineScope coroutineScope, String str, String str2) {
        return CollectionsKt.m151045q(new CustomAccessibilityAction(str, new Function0<Boolean>() { // from class: androidx.compose.material3.DateRangePickerKt$customScrollActions$scrollUpAction$1

            /* JADX INFO: renamed from: androidx.compose.material3.DateRangePickerKt$customScrollActions$scrollUpAction$1$1 */
            /* JADX INFO: loaded from: classes8.dex */
            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            @DebugMetadata(m151440c = "androidx.compose.material3.DateRangePickerKt$customScrollActions$scrollUpAction$1$1", m151441f = "DateRangePicker.kt", m151442l = {IronSourceError.ERROR_RV_INIT_FAILED_TIMEOUT}, m151443m = "invokeSuspend")
            static final class C11881 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: l */
                int f17722l;

                /* JADX INFO: renamed from: m */
                final /* synthetic */ LazyListState f17723m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C11881(LazyListState lazyListState, Continuation continuation) {
                    super(2, continuation);
                    this.f17723m = lazyListState;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C11881(this.f17723m, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                    return ((C11881) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objF = IntrinsicsKt.m151432f();
                    int i3 = this.f17722l;
                    if (i3 == 0) {
                        ResultKt.m150695b(obj);
                        LazyListState lazyListState = this.f17723m;
                        int iM5874r = lazyListState.m5874r() - 1;
                        this.f17722l = 1;
                        if (LazyListState.m5847K(lazyListState, iM5874r, 0, this, 2, null) == objF) {
                            return objF;
                        }
                    } else {
                        if (i3 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m150695b(obj);
                    }
                    return Unit.f175455a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                boolean z2;
                if (lazyListState.mo4234d()) {
                    BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C11881(lazyListState, null), 3, null);
                    z2 = true;
                } else {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            }
        }), new CustomAccessibilityAction(str2, new Function0<Boolean>() { // from class: androidx.compose.material3.DateRangePickerKt$customScrollActions$scrollDownAction$1

            /* JADX INFO: renamed from: androidx.compose.material3.DateRangePickerKt$customScrollActions$scrollDownAction$1$1 */
            /* JADX INFO: loaded from: classes4.dex */
            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            @DebugMetadata(m151440c = "androidx.compose.material3.DateRangePickerKt$customScrollActions$scrollDownAction$1$1", m151441f = "DateRangePicker.kt", m151442l = {IronSourceError.ERROR_RV_INSTANCE_INIT_EXCEPTION}, m151443m = "invokeSuspend")
            static final class C11871 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: l */
                int f17718l;

                /* JADX INFO: renamed from: m */
                final /* synthetic */ LazyListState f17719m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C11871(LazyListState lazyListState, Continuation continuation) {
                    super(2, continuation);
                    this.f17719m = lazyListState;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C11871(this.f17719m, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                    return ((C11871) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objF = IntrinsicsKt.m151432f();
                    int i3 = this.f17718l;
                    if (i3 == 0) {
                        ResultKt.m150695b(obj);
                        LazyListState lazyListState = this.f17719m;
                        int iM5874r = lazyListState.m5874r() + 1;
                        this.f17718l = 1;
                        if (LazyListState.m5847K(lazyListState, iM5874r, 0, this, 2, null) == objF) {
                            return objF;
                        }
                    } else {
                        if (i3 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m150695b(obj);
                    }
                    return Unit.f175455a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                boolean z2;
                if (lazyListState.mo4233c()) {
                    BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C11871(lazyListState, null), 3, null);
                    z2 = true;
                } else {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            }
        }));
    }

    /* JADX INFO: renamed from: m */
    public static final void m11570m(ContentDrawScope contentDrawScope, SelectedRangeInfo selectedRangeInfo, long j3) {
        float fMo4383D1 = contentDrawScope.mo4383D1(DatePickerKt.m11430I());
        float fMo4383D2 = contentDrawScope.mo4383D1(DatePickerKt.m11430I());
        float fMo4383D3 = contentDrawScope.mo4383D1(DatePickerModalTokens.f22940a.m14113i());
        float f3 = 2;
        float f4 = (fMo4383D2 - fMo4383D3) / f3;
        float f5 = 7;
        float fM17537i = (Size.m17537i(contentDrawScope.mo18415b()) - (f5 * fMo4383D1)) / f5;
        long gridStartCoordinates = selectedRangeInfo.getGridStartCoordinates();
        int iM23601h = IntOffset.m23601h(gridStartCoordinates);
        int iM23602i = IntOffset.m23602i(gridStartCoordinates);
        long gridEndCoordinates = selectedRangeInfo.getGridEndCoordinates();
        int iM23601h2 = IntOffset.m23601h(gridEndCoordinates);
        int iM23602i2 = IntOffset.m23602i(gridEndCoordinates);
        float f6 = fMo4383D1 + fM17537i;
        float f7 = fM17537i / f3;
        float fM17537i2 = (iM23601h * f6) + (selectedRangeInfo.getFirstIsSelectionStart() ? fMo4383D1 / f3 : 0.0f) + f7;
        float f8 = (iM23602i * fMo4383D2) + f4;
        float f9 = iM23601h2 * f6;
        if (selectedRangeInfo.getLastIsSelectionEnd()) {
            fMo4383D1 /= f3;
        }
        float fM17537i3 = f9 + fMo4383D1 + f7;
        float f10 = (iM23602i2 * fMo4383D2) + f4;
        boolean z2 = contentDrawScope.getLayoutDirection() == LayoutDirection.Rtl;
        if (z2) {
            fM17537i2 = Size.m17537i(contentDrawScope.mo18415b()) - fM17537i2;
            fM17537i3 = Size.m17537i(contentDrawScope.mo18415b()) - fM17537i3;
        }
        float fM17537i4 = fM17537i3;
        DrawScope.CC.m18473o(contentDrawScope, j3, OffsetKt.m17475a(fM17537i2, f8), SizeKt.m17544a(iM23602i == iM23602i2 ? fM17537i4 - fM17537i2 : z2 ? -fM17537i2 : Size.m17537i(contentDrawScope.mo18415b()) - fM17537i2, fMo4383D3), 0.0f, null, null, 0, 120, null);
        if (iM23602i != iM23602i2) {
            for (int i3 = (iM23602i2 - iM23602i) - 1; i3 > 0; i3--) {
                DrawScope.CC.m18473o(contentDrawScope, j3, OffsetKt.m17475a(0.0f, f8 + (i3 * fMo4383D2)), SizeKt.m17544a(Size.m17537i(contentDrawScope.mo18415b()), fMo4383D3), 0.0f, null, null, 0, 120, null);
            }
            long jM17475a = OffsetKt.m17475a(contentDrawScope.getLayoutDirection() == LayoutDirection.Ltr ? 0.0f : Size.m17537i(contentDrawScope.mo18415b()), f10);
            if (z2) {
                fM17537i4 -= Size.m17537i(contentDrawScope.mo18415b());
            }
            DrawScope.CC.m18473o(contentDrawScope, j3, jM17475a, SizeKt.m17544a(fM17537i4, fMo4383D3), 0.0f, null, null, 0, 120, null);
        }
    }

    /* JADX INFO: renamed from: n */
    public static final PaddingValues m11571n() {
        return f17598a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final void m11572o(long j3, Long l2, Long l3, Function2 function2) {
        if ((l2 == null && l3 == null) || (l2 != null && l3 != null)) {
            function2.invoke(Long.valueOf(j3), null);
        } else if (l2 == null || j3 < l2.longValue()) {
            function2.invoke(Long.valueOf(j3), null);
        } else {
            function2.invoke(l2, Long.valueOf(j3));
        }
    }
}
