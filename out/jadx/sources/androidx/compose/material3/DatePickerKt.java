package androidx.compose.material3;

import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.layout.AbstractC0724e;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.lazy.grid.GridCells;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemInfo;
import androidx.compose.foundation.lazy.grid.LazyGridItemScope;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.grid.LazyGridStateKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.ArrowDropDownKt;
import androidx.compose.material3.internal.CalendarDate;
import androidx.compose.material3.internal.CalendarModel;
import androidx.compose.material3.internal.CalendarModel_androidKt;
import androidx.compose.material3.internal.CalendarMonth;
import androidx.compose.material3.internal.ProvideContentColorTextStyleKt;
import androidx.compose.material3.internal.Strings;
import androidx.compose.material3.internal.Strings_androidKt;
import androidx.compose.material3.tokens.DatePickerModalTokens;
import androidx.compose.material3.tokens.MotionTokens;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.ClipKt;
import androidx.compose.p005ui.draw.DrawModifierKt;
import androidx.compose.p005ui.draw.RotateKt;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.p005ui.graphics.vector.ImageVector;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.semantics.CustomAccessibilityAction;
import androidx.compose.p005ui.semantics.LiveRegionMode;
import androidx.compose.p005ui.semantics.Role;
import androidx.compose.p005ui.semantics.ScrollAxisRange;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.text.AnnotatedString;
import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.p005ui.text.style.TextAlign;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.drive.DriveFile;
import com.json.C13832nb;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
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
import kotlinx.coroutines.flow.FlowCollector;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\u001am\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0015\b\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\b\b2\u0015\b\u0002\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\b\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0084\u0001\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0013\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\b\b2\u0013\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\b\b2\u0013\u0010\u0011\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\b\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0001ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a6\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00070\u001bH\u0001ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u009c\u0001\u0010.\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u00192#\u0010%\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00070\u001b2!\u0010'\u001a\u001d\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u00070\u001b2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,2\u0006\u0010\u000e\u001a\u00020\rH\u0003ø\u0001\u0000¢\u0006\u0004\b.\u0010/\u001a\u008f\u0001\u00100\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010!\u001a\u00020\u001f2!\u0010%\u001a\u001d\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00070\u001b2!\u0010'\u001a\u001d\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u00070\u001b2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,2\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b0\u00101\u001aZ\u00106\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0013\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\b\b2\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u0002022\u0006\u00105\u001a\u00020\u00142\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0001ø\u0001\u0000¢\u0006\u0004\b6\u00107\u001a\u008f\u0001\u0010:\u001a\u00020\u00072\u0006\u00109\u001a\u0002082\b\u0010 \u001a\u0004\u0018\u00010\u001f2!\u0010%\u001a\u001d\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00070\u001b2!\u0010'\u001a\u001d\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u00070\u001b2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,2\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b:\u0010;\u001aK\u0010<\u001a\u00020\u00072\u0006\u00109\u001a\u0002082!\u0010'\u001a\u001d\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u00070\u001b2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*H\u0080@¢\u0006\u0004\b<\u0010=\u001a\u001f\u0010>\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010)\u001a\u00020(H\u0001¢\u0006\u0004\b>\u0010?\u001ax\u0010G\u001a\u00020\u00072\u0006\u0010A\u001a\u00020@2!\u0010%\u001a\u001d\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00070\u001b2\u0006\u0010B\u001a\u00020\u001f2\b\u0010C\u001a\u0004\u0018\u00010\u001f2\b\u0010D\u001a\u0004\u0018\u00010\u001f2\b\u0010F\u001a\u0004\u0018\u00010E2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\bG\u0010H\u001a\u0017\u0010J\u001a\u00020I2\u0006\u0010+\u001a\u00020*H\u0000¢\u0006\u0004\bJ\u0010K\u001a9\u0010R\u001a\u0004\u0018\u00010Q2\u0006\u0010L\u001a\u00020\u000b2\u0006\u0010M\u001a\u00020\u000b2\u0006\u0010N\u001a\u00020\u000b2\u0006\u0010O\u001a\u00020\u000b2\u0006\u0010P\u001a\u00020\u000bH\u0003¢\u0006\u0004\bR\u0010S\u001ap\u0010[\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010T\u001a\u00020\u000b2\f\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010V\u001a\u00020\u000b2\u0006\u0010W\u001a\u00020\u000b2\u0006\u0010X\u001a\u00020\u000b2\u0006\u0010Y\u001a\u00020\u000b2\u0006\u0010Z\u001a\u00020Q2\u0006\u0010\u000e\u001a\u00020\r2\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0003¢\u0006\u0004\b[\u0010\\\u001ab\u0010_\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u001f2!\u0010^\u001a\u001d\u0012\u0013\u0012\u00110I¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(]\u0012\u0004\u0012\u00020\u00070\u001b2\u0006\u0010-\u001a\u00020,2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b_\u0010`\u001a`\u0010b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010T\u001a\u00020\u000b2\u0006\u0010a\u001a\u00020\u000b2\f\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010W\u001a\u00020\u000b2\u0006\u0010Z\u001a\u00020Q2\u0006\u0010\u000e\u001a\u00020\r2\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0003¢\u0006\u0004\bb\u0010c\u001ai\u0010k\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010d\u001a\u00020\u000b2\u0006\u0010e\u001a\u00020\u000b2\u0006\u0010f\u001a\u00020\u000b2\u0006\u0010g\u001a\u00020Q2\f\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\bk\u0010l\u001aB\u0010n\u001a\u00020\u00072\f\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010m\u001a\u00020\u000b2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0003¢\u0006\u0004\bn\u0010o\u001a5\u0010w\u001a\b\u0012\u0004\u0012\u00020v0u2\u0006\u0010\u0001\u001a\u00020p2\u0006\u0010r\u001a\u00020q2\u0006\u0010s\u001a\u00020Q2\u0006\u0010t\u001a\u00020QH\u0002¢\u0006\u0004\bw\u0010x\"\u001a\u0010{\u001a\u00020\u00148\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010R\u001a\u0004\by\u0010z\"\u001a\u0010}\u001a\u00020\u00148\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010R\u001a\u0004\b|\u0010z\"\u001a\u0010\u007f\u001a\u00020\u00148\u0000X\u0080\u0004¢\u0006\f\n\u0004\b0\u0010R\u001a\u0004\b~\u0010z\" \u0010\u0085\u0001\u001a\u00030\u0080\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0018\u0010\u0087\u0001\u001a\u00030\u0080\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0082\u0001\"\u0017\u0010\u0088\u0001\u001a\u00030\u0080\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b6\u0010\u0082\u0001\"\u0015\u0010\u0089\u0001\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010R\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u008a\u0001²\u0006\u000e\u0010f\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002"}, m150671d2 = {"Landroidx/compose/material3/DatePickerState;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/material3/DatePickerFormatter;", "dateFormatter", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "title", "headline", "", "showModeToggle", "Landroidx/compose/material3/DatePickerColors;", "colors", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/material3/DatePickerState;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/DatePickerFormatter;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;II)V", "modeToggleButton", "Landroidx/compose/ui/text/TextStyle;", "headlineTextStyle", "Landroidx/compose/ui/unit/Dp;", "headerMinHeight", "content", "a", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/ui/text/TextStyle;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/material3/DisplayMode;", "displayMode", "Lkotlin/Function1;", "onDisplayModeChange", "h", "(Landroidx/compose/ui/Modifier;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "", "selectedDateMillis", "displayedMonthMillis", "Lkotlin/ParameterName;", "name", "dateInMillis", "onDateSelectionChange", "monthInMillis", "onDisplayedMonthChange", "Landroidx/compose/material3/internal/CalendarModel;", "calendarModel", "Lkotlin/ranges/IntRange;", "yearRange", "Landroidx/compose/material3/SelectableDates;", "selectableDates", "l", "(Ljava/lang/Long;JILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/CalendarModel;Lkotlin/ranges/IntRange;Landroidx/compose/material3/DatePickerFormatter;Landroidx/compose/material3/SelectableDates;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;I)V", "c", "(Ljava/lang/Long;JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/CalendarModel;Lkotlin/ranges/IntRange;Landroidx/compose/material3/DatePickerFormatter;Landroidx/compose/material3/SelectableDates;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/graphics/Color;", "titleContentColor", "headlineContentColor", "minHeight", "f", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;JJFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/foundation/lazy/LazyListState;", "lazyListState", "i", "(Landroidx/compose/foundation/lazy/LazyListState;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/CalendarModel;Lkotlin/ranges/IntRange;Landroidx/compose/material3/DatePickerFormatter;Landroidx/compose/material3/SelectableDates;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;I)V", "K", "(Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/CalendarModel;Lkotlin/ranges/IntRange;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "m", "(Landroidx/compose/material3/DatePickerColors;Landroidx/compose/material3/internal/CalendarModel;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/material3/internal/CalendarMonth;", "month", "todayMillis", "startDateMillis", "endDateMillis", "Landroidx/compose/material3/SelectedRangeInfo;", "rangeSelectionInfo", "j", "(Landroidx/compose/material3/internal/CalendarMonth;Lkotlin/jvm/functions/Function1;JLjava/lang/Long;Ljava/lang/Long;Landroidx/compose/material3/SelectedRangeInfo;Landroidx/compose/material3/DatePickerFormatter;Landroidx/compose/material3/SelectableDates;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;I)V", "", "J", "(Lkotlin/ranges/IntRange;)I", "rangeSelectionEnabled", "isToday", "isStartDate", "isEndDate", "isInRange", "", "F", "(ZZZZZLandroidx/compose/runtime/Composer;I)Ljava/lang/String;", "selected", "onClick", "animateChecked", "enabled", "today", "inRange", "description", "g", "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;ZZZZLjava/lang/String;Landroidx/compose/material3/DatePickerColors;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "year", "onYearSelected", "o", "(Landroidx/compose/ui/Modifier;JLkotlin/jvm/functions/Function1;Landroidx/compose/material3/SelectableDates;Landroidx/compose/material3/internal/CalendarModel;Lkotlin/ranges/IntRange;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;I)V", "currentYear", C13832nb.f102296q, "(Landroidx/compose/ui/Modifier;ZZLkotlin/jvm/functions/Function0;ZLjava/lang/String;Landroidx/compose/material3/DatePickerColors;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "nextAvailable", "previousAvailable", "yearPickerVisible", "yearPickerText", "onNextClicked", "onPreviousClicked", "onYearPickerButtonClicked", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/ui/Modifier;ZZZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;I)V", MRAIDCommunicatorUtil.STATES_EXPANDED, TtmlNode.TAG_P, "(Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "scrollUpLabel", "scrollDownLabel", "", "Landroidx/compose/ui/semantics/CustomAccessibilityAction;", "E", "(Landroidx/compose/foundation/lazy/grid/LazyGridState;Lkotlinx/coroutines/CoroutineScope;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "I", "()F", "RecommendedSizeForAccessibility", "getMonthYearHeight", "MonthYearHeight", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "DatePickerHorizontalPadding", "Landroidx/compose/foundation/layout/PaddingValues;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/foundation/layout/PaddingValues;", "H", "()Landroidx/compose/foundation/layout/PaddingValues;", "DatePickerModeTogglePadding", "e", "DatePickerTitlePadding", "DatePickerHeadlinePadding", "YearsVerticalPadding", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DatePickerKt {

    /* JADX INFO: renamed from: a */
    private static final float f17228a = C1840Dp.m23553h(48);

    /* JADX INFO: renamed from: b */
    private static final float f17229b = C1840Dp.m23553h(56);

    /* JADX INFO: renamed from: c */
    private static final float f17230c;

    /* JADX INFO: renamed from: d */
    private static final PaddingValues f17231d;

    /* JADX INFO: renamed from: e */
    private static final PaddingValues f17232e;

    /* JADX INFO: renamed from: f */
    private static final PaddingValues f17233f;

    /* JADX INFO: renamed from: g */
    private static final float f17234g;

    static {
        float f3 = 12;
        f17230c = C1840Dp.m23553h(f3);
        f17231d = PaddingKt.m5387e(0.0f, 0.0f, C1840Dp.m23553h(f3), C1840Dp.m23553h(f3), 3, null);
        float f4 = 24;
        float f5 = 16;
        f17232e = PaddingKt.m5387e(C1840Dp.m23553h(f4), C1840Dp.m23553h(f5), C1840Dp.m23553h(f3), 0.0f, 8, null);
        f17233f = PaddingKt.m5387e(C1840Dp.m23553h(f4), 0.0f, C1840Dp.m23553h(f3), C1840Dp.m23553h(f3), 2, null);
        f17234g = C1840Dp.m23553h(f5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public static final List m11426E(final LazyGridState lazyGridState, final CoroutineScope coroutineScope, String str, String str2) {
        return CollectionsKt.m151045q(new CustomAccessibilityAction(str, new Function0<Boolean>() { // from class: androidx.compose.material3.DatePickerKt$customScrollActions$scrollUpAction$1

            /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$customScrollActions$scrollUpAction$1$1 */
            /* JADX INFO: loaded from: classes2.dex */
            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            @DebugMetadata(m151440c = "androidx.compose.material3.DatePickerKt$customScrollActions$scrollUpAction$1$1", m151441f = "DatePicker.kt", m151442l = {2222}, m151443m = "invokeSuspend")
            static final class C11821 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: l */
                int f17522l;

                /* JADX INFO: renamed from: m */
                final /* synthetic */ LazyGridState f17523m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C11821(LazyGridState lazyGridState, Continuation continuation) {
                    super(2, continuation);
                    this.f17523m = lazyGridState;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C11821(this.f17523m, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                    return ((C11821) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objF = IntrinsicsKt.m151432f();
                    int i3 = this.f17522l;
                    if (i3 == 0) {
                        ResultKt.m150695b(obj);
                        LazyGridState lazyGridState = this.f17523m;
                        int iM6079o = lazyGridState.m6079o() - 3;
                        this.f17522l = 1;
                        if (LazyGridState.m6061F(lazyGridState, iM6079o, 0, this, 2, null) == objF) {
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
                if (lazyGridState.mo4234d()) {
                    BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C11821(lazyGridState, null), 3, null);
                    z2 = true;
                } else {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            }
        }), new CustomAccessibilityAction(str2, new Function0<Boolean>() { // from class: androidx.compose.material3.DatePickerKt$customScrollActions$scrollDownAction$1

            /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$customScrollActions$scrollDownAction$1$1 */
            /* JADX INFO: loaded from: classes5.dex */
            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            @DebugMetadata(m151440c = "androidx.compose.material3.DatePickerKt$customScrollActions$scrollDownAction$1$1", m151441f = "DatePicker.kt", m151442l = {2230}, m151443m = "invokeSuspend")
            static final class C11811 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: l */
                int f17518l;

                /* JADX INFO: renamed from: m */
                final /* synthetic */ LazyGridState f17519m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C11811(LazyGridState lazyGridState, Continuation continuation) {
                    super(2, continuation);
                    this.f17519m = lazyGridState;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C11811(this.f17519m, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                    return ((C11811) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objF = IntrinsicsKt.m151432f();
                    int i3 = this.f17518l;
                    if (i3 == 0) {
                        ResultKt.m150695b(obj);
                        LazyGridState lazyGridState = this.f17519m;
                        int iM6079o = lazyGridState.m6079o() + 3;
                        this.f17518l = 1;
                        if (LazyGridState.m6061F(lazyGridState, iM6079o, 0, this, 2, null) == objF) {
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
                if (lazyGridState.mo4233c()) {
                    BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C11811(lazyGridState, null), 3, null);
                    z2 = true;
                } else {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            }
        }));
    }

    /* JADX INFO: renamed from: F */
    private static final String m11427F(boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(502032503, i3, -1, "androidx.compose.material3.dayContentDescription (DatePicker.kt:1889)");
        }
        StringBuilder sb = new StringBuilder();
        composer.mo14936q(-647758197);
        if (z2) {
            if (z4) {
                composer.mo14936q(-647755172);
                Strings.Companion companion = Strings.INSTANCE;
                sb.append(Strings_androidKt.m13855a(Strings.m13850a(R.string.f19605I), composer, 0));
                composer.mo14933n();
            } else if (z5) {
                composer.mo14936q(-647751174);
                Strings.Companion companion2 = Strings.INSTANCE;
                sb.append(Strings_androidKt.m13855a(Strings.m13850a(R.string.f19602F), composer, 0));
                composer.mo14933n();
            } else if (z6) {
                composer.mo14936q(-647747239);
                Strings.Companion companion3 = Strings.INSTANCE;
                sb.append(Strings_androidKt.m13855a(Strings.m13850a(R.string.f19601E), composer, 0));
                composer.mo14933n();
            } else {
                composer.mo14936q(1394740614);
                composer.mo14933n();
            }
        }
        composer.mo14933n();
        composer.mo14936q(-647744489);
        if (z3) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            Strings.Companion companion4 = Strings.INSTANCE;
            sb.append(Strings_androidKt.m13855a(Strings.m13850a(R.string.f19597A), composer, 0));
        }
        composer.mo14933n();
        String string = sb.length() == 0 ? null : sb.toString();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return string;
    }

    /* JADX INFO: renamed from: G */
    public static final float m11428G() {
        return f17230c;
    }

    /* JADX INFO: renamed from: H */
    public static final PaddingValues m11429H() {
        return f17231d;
    }

    /* JADX INFO: renamed from: I */
    public static final float m11430I() {
        return f17228a;
    }

    /* JADX INFO: renamed from: J */
    public static final int m11431J(IntRange intRange) {
        return ((intRange.getLast() - intRange.getFirst()) + 1) * 12;
    }

    /* JADX INFO: renamed from: K */
    public static final Object m11432K(final LazyListState lazyListState, final Function1 function1, final CalendarModel calendarModel, final IntRange intRange, Continuation continuation) {
        Object objCollect = SnapshotStateKt.m15833p(new Function0<Integer>() { // from class: androidx.compose.material3.DatePickerKt$updateDisplayedMonth$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Integer invoke() {
                return Integer.valueOf(lazyListState.m5874r());
            }
        }).collect(new FlowCollector() { // from class: androidx.compose.material3.DatePickerKt$updateDisplayedMonth$3
            /* JADX INFO: renamed from: a */
            public final Object m11525a(int i3, Continuation continuation2) {
                int iM5874r = lazyListState.m5874r() / 12;
                function1.invoke(Boxing.m151438f(calendarModel.mo13740f(intRange.getFirst() + iM5874r, (lazyListState.m5874r() % 12) + 1).getStartUtcTimeMillis()));
                return Unit.f175455a;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation2) {
                return m11525a(((Number) obj).intValue(), continuation2);
            }
        }, continuation);
        return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
    }

    /* JADX INFO: renamed from: a */
    public static final void m11433a(final Modifier modifier, final Function2 function2, final Function2 function3, final Function2 function4, final DatePickerColors datePickerColors, final TextStyle textStyle, final float f3, final Function2 function5, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(1507356255);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14911N(function2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14911N(function3) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerMo14944y.mo14911N(function4) ? C13781a.f101803n : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerMo14944y.mo14935p(datePickerColors) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i3) == 0) {
            i4 |= composerMo14944y.mo14935p(textStyle) ? 131072 : 65536;
        }
        if ((1572864 & i3) == 0) {
            i4 |= composerMo14944y.mo14939t(f3) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((12582912 & i3) == 0) {
            i4 |= composerMo14944y.mo14911N(function5) ? 8388608 : 4194304;
        }
        if ((4793491 & i4) == 4793490 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1507356255, i4, -1, "androidx.compose.material3.DateEntryContainer (DatePicker.kt:1302)");
            }
            Modifier modifierM3852b = BackgroundKt.m3852b(SemanticsModifierKt.m21748d(SizeKt.m5478x(modifier, DatePickerModalTokens.f22940a.m14108d(), 0.0f, 0.0f, 0.0f, 14, null), false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DateEntryContainer$1
                /* JADX INFO: renamed from: b */
                public final void m11459b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    SemanticsPropertiesKt.m21873Z(semanticsPropertyReceiver, true);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m11459b((SemanticsPropertyReceiver) obj);
                    return Unit.f175455a;
                }
            }, 1, null), datePickerColors.getContainerColor(), null, 2, null);
            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composerMo14944y, 0);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM3852b);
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
            m11438f(Modifier.INSTANCE, function2, datePickerColors.getTitleContentColor(), datePickerColors.getHeadlineContentColor(), f3, ComposableLambdaKt.m16516e(-229007058, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DateEntryContainer$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11460b(Composer composer2, int i5) {
                    Arrangement.Horizontal horizontalM5026g;
                    if ((i5 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-229007058, i5, -1, "androidx.compose.material3.DateEntryContainer.<anonymous>.<anonymous> (DatePicker.kt:1320)");
                    }
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    Modifier modifierM5462h = SizeKt.m5462h(companion2, 0.0f, 1, null);
                    final Function2 function6 = function3;
                    Function2 function7 = function4;
                    Function2 function8 = function2;
                    DatePickerColors datePickerColors2 = datePickerColors;
                    TextStyle textStyle2 = textStyle;
                    Arrangement arrangement = Arrangement.f7231a;
                    Arrangement.Vertical verticalM5027h = arrangement.m5027h();
                    Alignment.Companion companion3 = Alignment.INSTANCE;
                    MeasurePolicy measurePolicyM5098a2 = ColumnKt.m5098a(verticalM5027h, companion3.m16919k(), composer2, 0);
                    int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierM5462h);
                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a2 = companion4.m19969a();
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer2.mo14928i();
                    if (composer2.getInserting()) {
                        composer2.mo14915R(function0M19969a2);
                    } else {
                        composer2.mo14924e();
                    }
                    Composer composerM15873a2 = Updater.m15873a(composer2);
                    Updater.m15877e(composerM15873a2, measurePolicyM5098a2, companion4.m19971c());
                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion4.m19973e());
                    Function2 function2M19970b2 = companion4.m19970b();
                    if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    }
                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion4.m19972d());
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.f7322a;
                    if (function6 == null || function7 == null) {
                        horizontalM5026g = function6 != null ? arrangement.m5026g() : arrangement.m5022c();
                    } else {
                        horizontalM5026g = arrangement.m5024e();
                    }
                    Modifier modifierM5462h2 = SizeKt.m5462h(companion2, 0.0f, 1, null);
                    MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, companion3.m16917i(), composer2, 48);
                    int iM14891a3 = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d3 = composer2.mo14923d();
                    Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer2, modifierM5462h2);
                    Function0 function0M19969a3 = companion4.m19969a();
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer2.mo14928i();
                    if (composer2.getInserting()) {
                        composer2.mo14915R(function0M19969a3);
                    } else {
                        composer2.mo14924e();
                    }
                    Composer composerM15873a3 = Updater.m15873a(composer2);
                    Updater.m15877e(composerM15873a3, measurePolicyM5432b, companion4.m19971c());
                    Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion4.m19973e());
                    Function2 function2M19970b3 = companion4.m19970b();
                    if (composerM15873a3.getInserting() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                        composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                        composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                    }
                    Updater.m15877e(composerM15873a3, modifierM16934e3, companion4.m19972d());
                    final RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                    composer2.mo14936q(-1287352520);
                    if (function6 != null) {
                        TextKt.m13177a(textStyle2, ComposableLambdaKt.m16516e(-962031352, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DateEntryContainer$2$1$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11461b(Composer composer3, int i6) {
                                if ((i6 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-962031352, i6, -1, "androidx.compose.material3.DateEntryContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DatePicker.kt:1334)");
                                }
                                Modifier modifierM5683a = AbstractC0724e.m5683a(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                                Function2 function9 = function6;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                int iM14891a4 = ComposablesKt.m14891a(composer3, 0);
                                CompositionLocalMap compositionLocalMapMo14923d4 = composer3.mo14923d();
                                Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composer3, modifierM5683a);
                                ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a4 = companion5.m19969a();
                                if (!(composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer3.mo14928i();
                                if (composer3.getInserting()) {
                                    composer3.mo14915R(function0M19969a4);
                                } else {
                                    composer3.mo14924e();
                                }
                                Composer composerM15873a4 = Updater.m15873a(composer3);
                                Updater.m15877e(composerM15873a4, measurePolicyM5080h, companion5.m19971c());
                                Updater.m15877e(composerM15873a4, compositionLocalMapMo14923d4, companion5.m19973e());
                                Function2 function2M19970b4 = companion5.m19970b();
                                if (composerM15873a4.getInserting() || !Intrinsics.m151739e(composerM15873a4.mo14909L(), Integer.valueOf(iM14891a4))) {
                                    composerM15873a4.mo14902E(Integer.valueOf(iM14891a4));
                                    composerM15873a4.mo14922c(Integer.valueOf(iM14891a4), function2M19970b4);
                                }
                                Updater.m15877e(composerM15873a4, modifierM16934e4, companion5.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                function9.invoke(composer3, 0);
                                composer3.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11461b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 48);
                    }
                    composer2.mo14933n();
                    composer2.mo14936q(-1287344444);
                    if (function7 != null) {
                        function7.invoke(composer2, 0);
                    }
                    composer2.mo14933n();
                    composer2.mo14926g();
                    composer2.mo14936q(1995129302);
                    if (function8 != null || function6 != null || function7 != null) {
                        DividerKt.m11637b(null, 0.0f, datePickerColors2.getDividerColor(), composer2, 0, 3);
                    }
                    composer2.mo14933n();
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11460b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i4 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 196614 | (57344 & (i4 >> 6)));
            function5.invoke(composerMo14944y, Integer.valueOf((i4 >> 21) & 14));
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DateEntryContainer$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11462b(Composer composer2, int i5) {
                    DatePickerKt.m11433a(modifier, function2, function3, function4, datePickerColors, textStyle, f3, function5, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11462b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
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
    /* JADX WARN: Code duplicated, block: B:132:0x0207  */
    /* JADX WARN: Code duplicated, block: B:136:0x0215  */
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
      0x0105: PHI (r11v19 kotlin.jvm.functions.Function2) = (r11v3 kotlin.jvm.functions.Function2), (r11v2 kotlin.jvm.functions.Function2), (r11v2 kotlin.jvm.functions.Function2) binds: [B:115:0x015f, B:95:0x00ff, B:96:0x0101] A[DONT_GENERATE, DONT_INLINE]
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
    /* JADX INFO: renamed from: b */
    public static final void m11434b(final DatePickerState datePickerState, Modifier modifier, DatePickerFormatter datePickerFormatter, Function2 function2, Function2 function3, boolean z2, DatePickerColors datePickerColors, Composer composer, final int i3, final int i4) {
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
        Composer composerMo14944y = composer.mo14944y(809701813);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(datePickerState) ? 4 : 2) | i3;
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
                                    function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11463b(Composer composer2, int i17) {
                                            if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                                composer2.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-1504998463, i17, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                            }
                                            DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m11463b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composerMo14944y, 54);
                                } else {
                                    i12 = 54;
                                }
                                if (i8 != 0) {
                                    function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11464b(Composer composer2, int i17) {
                                            if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                                composer2.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-1780043561, i17, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                            }
                                            DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m11464b((Composer) obj, ((Number) obj2).intValue());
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
                                    ComposerKt.m15078S(809701813, i13, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:188)");
                                }
                                localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
                                zMo14935p = composerMo14944y.mo14935p(localeM10987a);
                                objMo14909L2 = composerMo14944y.mo14909L();
                                if (zMo14935p || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L2 = CalendarModel_androidKt.m13754a(localeM10987a);
                                    composerMo14944y.mo14902E(objMo14909L2);
                                }
                                final CalendarModel calendarModel = (CalendarModel) objMo14909L2;
                                composerMo14944y.mo14936q(255587712);
                                if (z4) {
                                    composableLambdaM16516e = ComposableLambdaKt.m16516e(1982226759, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11465b(Composer composer2, int i17) {
                                            if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                                composer2.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(1982226759, i17, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:198)");
                                            }
                                            Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                            int iMo11530e = datePickerState.mo11530e();
                                            boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                                            final DatePickerState datePickerState2 = datePickerState;
                                            Object objMo14909L3 = composer2.mo14909L();
                                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                                objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4$1$1
                                                    {
                                                        super(1);
                                                    }

                                                    /* JADX INFO: renamed from: b */
                                                    public final void m11466b(int i18) {
                                                        datePickerState2.mo11529d(i18);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function1
                                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                        m11466b(((DisplayMode) obj).getValue());
                                                        return Unit.f175455a;
                                                    }
                                                };
                                                composer2.mo14902E(objMo14909L3);
                                            }
                                            DatePickerKt.m11440h(modifierM5390h, iMo11530e, (Function1) objMo14909L3, composer2, 6);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m11465b((Composer) obj, ((Number) obj2).intValue());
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
                                m11433a(modifier2, function4, function6, composableLambda, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens.m14121q(), composerMo14944y, 6), datePickerModalTokens.m14119o(), ComposableLambdaKt.m16516e(-1840727866, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11467b(Composer composer2, int i19) {
                                        if ((i19 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1840727866, i19, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:211)");
                                        }
                                        Long lMo11533j = datePickerState.mo11533j();
                                        long jM11531f = datePickerState.m11531f();
                                        int iMo11530e = datePickerState.mo11530e();
                                        boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                                        final DatePickerState datePickerState2 = datePickerState;
                                        Object objMo14909L3 = composer2.mo14909L();
                                        if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                            objMo14909L3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$1$1
                                                {
                                                    super(1);
                                                }

                                                /* JADX INFO: renamed from: b */
                                                public final void m11468b(Long l2) {
                                                    datePickerState2.mo11532g(l2);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                    m11468b((Long) obj);
                                                    return Unit.f175455a;
                                                }
                                            };
                                            composer2.mo14902E(objMo14909L3);
                                        }
                                        Function1 function1 = (Function1) objMo14909L3;
                                        boolean zMo14935p3 = composer2.mo14935p(datePickerState);
                                        final DatePickerState datePickerState3 = datePickerState;
                                        Object objMo14909L4 = composer2.mo14909L();
                                        if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                            objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$2$1
                                                {
                                                    super(1);
                                                }

                                                /* JADX INFO: renamed from: b */
                                                public final void m11469b(long j3) {
                                                    datePickerState3.m11526a(j3);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                    m11469b(((Number) obj).longValue());
                                                    return Unit.f175455a;
                                                }
                                            };
                                            composer2.mo14902E(objMo14909L4);
                                        }
                                        DatePickerKt.m11444l(lMo11533j, jM11531f, iMo11530e, function1, (Function1) objMo14909L4, calendarModel, datePickerState.m11528c(), datePickerFormatter3, datePickerState.m11527b(), datePickerColorsM11400c, composer2, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11467b((Composer) obj, ((Number) obj2).intValue());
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
                                ComposerKt.m15078S(809701813, i13, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:188)");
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
                            composerMo14944y.mo14936q(255587712);
                            if (z4) {
                                composableLambdaM16516e = ComposableLambdaKt.m16516e(1982226759, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11465b(Composer composer2, int i19) {
                                        if ((i19 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(1982226759, i19, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:198)");
                                        }
                                        Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                        int iMo11530e = datePickerState.mo11530e();
                                        boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                                        final DatePickerState datePickerState2 = datePickerState;
                                        Object objMo14909L3 = composer2.mo14909L();
                                        if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                            objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4$1$1
                                                {
                                                    super(1);
                                                }

                                                /* JADX INFO: renamed from: b */
                                                public final void m11466b(int i110) {
                                                    datePickerState2.mo11529d(i110);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                    m11466b(((DisplayMode) obj).getValue());
                                                    return Unit.f175455a;
                                                }
                                            };
                                            composer2.mo14902E(objMo14909L3);
                                        }
                                        DatePickerKt.m11440h(modifierM5390h, iMo11530e, (Function1) objMo14909L3, composer2, 6);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11465b((Composer) obj, ((Number) obj2).intValue());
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
                            m11433a(modifier2, function4, function7, composableLambda2, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens2.m14121q(), composerMo14944y, 6), datePickerModalTokens2.m14119o(), ComposableLambdaKt.m16516e(-1840727866, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11467b(Composer composer2, int i111) {
                                    if ((i111 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1840727866, i111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:211)");
                                    }
                                    Long lMo11533j = datePickerState.mo11533j();
                                    long jM11531f = datePickerState.m11531f();
                                    int iMo11530e = datePickerState.mo11530e();
                                    boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                                    final DatePickerState datePickerState2 = datePickerState;
                                    Object objMo14909L3 = composer2.mo14909L();
                                    if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                        objMo14909L3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$1$1
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m11468b(Long l2) {
                                                datePickerState2.mo11532g(l2);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m11468b((Long) obj);
                                                return Unit.f175455a;
                                            }
                                        };
                                        composer2.mo14902E(objMo14909L3);
                                    }
                                    Function1 function1 = (Function1) objMo14909L3;
                                    boolean zMo14935p3 = composer2.mo14935p(datePickerState);
                                    final DatePickerState datePickerState3 = datePickerState;
                                    Object objMo14909L4 = composer2.mo14909L();
                                    if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                        objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$2$1
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m11469b(long j3) {
                                                datePickerState3.m11526a(j3);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m11469b(((Number) obj).longValue());
                                                return Unit.f175455a;
                                            }
                                        };
                                        composer2.mo14902E(objMo14909L4);
                                    }
                                    DatePickerKt.m11444l(lMo11533j, jM11531f, iMo11530e, function1, (Function1) objMo14909L4, calendarModel2, datePickerState.m11528c(), datePickerFormatter3, datePickerState.m11527b(), datePickerColorsM11400c, composer2, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11467b((Composer) obj, ((Number) obj2).intValue());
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
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$6
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11470b(Composer composer2, int i20) {
                                    DatePickerKt.m11434b(datePickerState, modifier3, datePickerFormatter4, function8, function5, z5, datePickerColorsM11400c, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11470b((Composer) obj, ((Number) obj2).intValue());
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
                                function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11463b(Composer composer2, int i111) {
                                        if ((i111 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1504998463, i111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                        }
                                        DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11463b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            } else {
                                i12 = 54;
                            }
                            if (i8 != 0) {
                                function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11464b(Composer composer2, int i111) {
                                        if ((i111 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1780043561, i111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                        }
                                        DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11464b((Composer) obj, ((Number) obj2).intValue());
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
                                function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11463b(Composer composer2, int i111) {
                                        if ((i111 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1504998463, i111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                        }
                                        DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11463b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            } else {
                                i12 = 54;
                            }
                            if (i8 != 0) {
                                function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11464b(Composer composer2, int i111) {
                                        if ((i111 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1780043561, i111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                        }
                                        DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11464b((Composer) obj, ((Number) obj2).intValue());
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
                            ComposerKt.m15078S(809701813, i13, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:188)");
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
                        composerMo14944y.mo14936q(255587712);
                        if (z4) {
                            composableLambdaM16516e = ComposableLambdaKt.m16516e(1982226759, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11465b(Composer composer2, int i111) {
                                    if ((i111 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1982226759, i111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:198)");
                                    }
                                    Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                    int iMo11530e = datePickerState.mo11530e();
                                    boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                                    final DatePickerState datePickerState2 = datePickerState;
                                    Object objMo14909L3 = composer2.mo14909L();
                                    if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                        objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4$1$1
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m11466b(int i112) {
                                                datePickerState2.mo11529d(i112);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m11466b(((DisplayMode) obj).getValue());
                                                return Unit.f175455a;
                                            }
                                        };
                                        composer2.mo14902E(objMo14909L3);
                                    }
                                    DatePickerKt.m11440h(modifierM5390h, iMo11530e, (Function1) objMo14909L3, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11465b((Composer) obj, ((Number) obj2).intValue());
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
                        m11433a(modifier2, function4, function9, composableLambda3, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens3.m14121q(), composerMo14944y, 6), datePickerModalTokens3.m14119o(), ComposableLambdaKt.m16516e(-1840727866, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11467b(Composer composer2, int i113) {
                                if ((i113 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1840727866, i113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:211)");
                                }
                                Long lMo11533j = datePickerState.mo11533j();
                                long jM11531f = datePickerState.m11531f();
                                int iMo11530e = datePickerState.mo11530e();
                                boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                                final DatePickerState datePickerState2 = datePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11468b(Long l2) {
                                            datePickerState2.mo11532g(l2);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11468b((Long) obj);
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                Function1 function1 = (Function1) objMo14909L3;
                                boolean zMo14935p3 = composer2.mo14935p(datePickerState);
                                final DatePickerState datePickerState3 = datePickerState;
                                Object objMo14909L4 = composer2.mo14909L();
                                if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$2$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11469b(long j3) {
                                            datePickerState3.m11526a(j3);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11469b(((Number) obj).longValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L4);
                                }
                                DatePickerKt.m11444l(lMo11533j, jM11531f, iMo11530e, function1, (Function1) objMo14909L4, calendarModel3, datePickerState.m11528c(), datePickerFormatter3, datePickerState.m11527b(), datePickerColorsM11400c, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11467b((Composer) obj, ((Number) obj2).intValue());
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
                                function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11463b(Composer composer2, int i113) {
                                        if ((i113 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1504998463, i113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                        }
                                        DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11463b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            } else {
                                i12 = 54;
                            }
                            if (i8 != 0) {
                                function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11464b(Composer composer2, int i113) {
                                        if ((i113 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1780043561, i113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                        }
                                        DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11464b((Composer) obj, ((Number) obj2).intValue());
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
                                function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11463b(Composer composer2, int i113) {
                                        if ((i113 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1504998463, i113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                        }
                                        DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11463b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            } else {
                                i12 = 54;
                            }
                            if (i8 != 0) {
                                function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11464b(Composer composer2, int i113) {
                                        if ((i113 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1780043561, i113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                        }
                                        DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11464b((Composer) obj, ((Number) obj2).intValue());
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
                            ComposerKt.m15078S(809701813, i13, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:188)");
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
                        composerMo14944y.mo14936q(255587712);
                        if (z4) {
                            composableLambdaM16516e = ComposableLambdaKt.m16516e(1982226759, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11465b(Composer composer2, int i113) {
                                    if ((i113 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1982226759, i113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:198)");
                                    }
                                    Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                    int iMo11530e = datePickerState.mo11530e();
                                    boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                                    final DatePickerState datePickerState2 = datePickerState;
                                    Object objMo14909L3 = composer2.mo14909L();
                                    if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                        objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4$1$1
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m11466b(int i114) {
                                                datePickerState2.mo11529d(i114);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m11466b(((DisplayMode) obj).getValue());
                                                return Unit.f175455a;
                                            }
                                        };
                                        composer2.mo14902E(objMo14909L3);
                                    }
                                    DatePickerKt.m11440h(modifierM5390h, iMo11530e, (Function1) objMo14909L3, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11465b((Composer) obj, ((Number) obj2).intValue());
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
                        m11433a(modifier2, function4, function10, composableLambda4, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens4.m14121q(), composerMo14944y, 6), datePickerModalTokens4.m14119o(), ComposableLambdaKt.m16516e(-1840727866, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11467b(Composer composer2, int i115) {
                                if ((i115 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1840727866, i115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:211)");
                                }
                                Long lMo11533j = datePickerState.mo11533j();
                                long jM11531f = datePickerState.m11531f();
                                int iMo11530e = datePickerState.mo11530e();
                                boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                                final DatePickerState datePickerState2 = datePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11468b(Long l2) {
                                            datePickerState2.mo11532g(l2);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11468b((Long) obj);
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                Function1 function1 = (Function1) objMo14909L3;
                                boolean zMo14935p3 = composer2.mo14935p(datePickerState);
                                final DatePickerState datePickerState3 = datePickerState;
                                Object objMo14909L4 = composer2.mo14909L();
                                if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$2$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11469b(long j3) {
                                            datePickerState3.m11526a(j3);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11469b(((Number) obj).longValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L4);
                                }
                                DatePickerKt.m11444l(lMo11533j, jM11531f, iMo11530e, function1, (Function1) objMo14909L4, calendarModel4, datePickerState.m11528c(), datePickerFormatter3, datePickerState.m11527b(), datePickerColorsM11400c, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11467b((Composer) obj, ((Number) obj2).intValue());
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
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11470b(Composer composer2, int i20) {
                                DatePickerKt.m11434b(datePickerState, modifier3, datePickerFormatter5, function11, function5, z5, datePickerColorsM11400c, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11470b((Composer) obj, ((Number) obj2).intValue());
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
                                function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11463b(Composer composer2, int i115) {
                                        if ((i115 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1504998463, i115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                        }
                                        DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11463b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            } else {
                                i12 = 54;
                            }
                            if (i8 != 0) {
                                function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11464b(Composer composer2, int i115) {
                                        if ((i115 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1780043561, i115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                        }
                                        DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11464b((Composer) obj, ((Number) obj2).intValue());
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
                                function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11463b(Composer composer2, int i115) {
                                        if ((i115 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1504998463, i115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                        }
                                        DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11463b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            } else {
                                i12 = 54;
                            }
                            if (i8 != 0) {
                                function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11464b(Composer composer2, int i115) {
                                        if ((i115 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1780043561, i115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                        }
                                        DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11464b((Composer) obj, ((Number) obj2).intValue());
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
                            ComposerKt.m15078S(809701813, i13, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:188)");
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
                        composerMo14944y.mo14936q(255587712);
                        if (z4) {
                            composableLambdaM16516e = ComposableLambdaKt.m16516e(1982226759, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11465b(Composer composer2, int i115) {
                                    if ((i115 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1982226759, i115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:198)");
                                    }
                                    Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                    int iMo11530e = datePickerState.mo11530e();
                                    boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                                    final DatePickerState datePickerState2 = datePickerState;
                                    Object objMo14909L3 = composer2.mo14909L();
                                    if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                        objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4$1$1
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m11466b(int i116) {
                                                datePickerState2.mo11529d(i116);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m11466b(((DisplayMode) obj).getValue());
                                                return Unit.f175455a;
                                            }
                                        };
                                        composer2.mo14902E(objMo14909L3);
                                    }
                                    DatePickerKt.m11440h(modifierM5390h, iMo11530e, (Function1) objMo14909L3, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11465b((Composer) obj, ((Number) obj2).intValue());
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
                        m11433a(modifier2, function4, function12, composableLambda5, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens5.m14121q(), composerMo14944y, 6), datePickerModalTokens5.m14119o(), ComposableLambdaKt.m16516e(-1840727866, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11467b(Composer composer2, int i117) {
                                if ((i117 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1840727866, i117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:211)");
                                }
                                Long lMo11533j = datePickerState.mo11533j();
                                long jM11531f = datePickerState.m11531f();
                                int iMo11530e = datePickerState.mo11530e();
                                boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                                final DatePickerState datePickerState2 = datePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11468b(Long l2) {
                                            datePickerState2.mo11532g(l2);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11468b((Long) obj);
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                Function1 function1 = (Function1) objMo14909L3;
                                boolean zMo14935p3 = composer2.mo14935p(datePickerState);
                                final DatePickerState datePickerState3 = datePickerState;
                                Object objMo14909L4 = composer2.mo14909L();
                                if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$2$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11469b(long j3) {
                                            datePickerState3.m11526a(j3);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11469b(((Number) obj).longValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L4);
                                }
                                DatePickerKt.m11444l(lMo11533j, jM11531f, iMo11530e, function1, (Function1) objMo14909L4, calendarModel5, datePickerState.m11528c(), datePickerFormatter3, datePickerState.m11527b(), datePickerColorsM11400c, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11467b((Composer) obj, ((Number) obj2).intValue());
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
                                function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11463b(Composer composer2, int i117) {
                                        if ((i117 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1504998463, i117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                        }
                                        DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11463b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            } else {
                                i12 = 54;
                            }
                            if (i8 != 0) {
                                function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11464b(Composer composer2, int i117) {
                                        if ((i117 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1780043561, i117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                        }
                                        DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11464b((Composer) obj, ((Number) obj2).intValue());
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
                                function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11463b(Composer composer2, int i117) {
                                        if ((i117 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1504998463, i117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                        }
                                        DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11463b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            } else {
                                i12 = 54;
                            }
                            if (i8 != 0) {
                                function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11464b(Composer composer2, int i117) {
                                        if ((i117 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1780043561, i117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                        }
                                        DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11464b((Composer) obj, ((Number) obj2).intValue());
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
                            ComposerKt.m15078S(809701813, i13, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:188)");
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
                        composerMo14944y.mo14936q(255587712);
                        if (z4) {
                            composableLambdaM16516e = ComposableLambdaKt.m16516e(1982226759, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11465b(Composer composer2, int i117) {
                                    if ((i117 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1982226759, i117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:198)");
                                    }
                                    Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                    int iMo11530e = datePickerState.mo11530e();
                                    boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                                    final DatePickerState datePickerState2 = datePickerState;
                                    Object objMo14909L3 = composer2.mo14909L();
                                    if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                        objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4$1$1
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m11466b(int i118) {
                                                datePickerState2.mo11529d(i118);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m11466b(((DisplayMode) obj).getValue());
                                                return Unit.f175455a;
                                            }
                                        };
                                        composer2.mo14902E(objMo14909L3);
                                    }
                                    DatePickerKt.m11440h(modifierM5390h, iMo11530e, (Function1) objMo14909L3, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11465b((Composer) obj, ((Number) obj2).intValue());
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
                        m11433a(modifier2, function4, function13, composableLambda6, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens6.m14121q(), composerMo14944y, 6), datePickerModalTokens6.m14119o(), ComposableLambdaKt.m16516e(-1840727866, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11467b(Composer composer2, int i119) {
                                if ((i119 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1840727866, i119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:211)");
                                }
                                Long lMo11533j = datePickerState.mo11533j();
                                long jM11531f = datePickerState.m11531f();
                                int iMo11530e = datePickerState.mo11530e();
                                boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                                final DatePickerState datePickerState2 = datePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11468b(Long l2) {
                                            datePickerState2.mo11532g(l2);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11468b((Long) obj);
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                Function1 function1 = (Function1) objMo14909L3;
                                boolean zMo14935p3 = composer2.mo14935p(datePickerState);
                                final DatePickerState datePickerState3 = datePickerState;
                                Object objMo14909L4 = composer2.mo14909L();
                                if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$2$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11469b(long j3) {
                                            datePickerState3.m11526a(j3);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11469b(((Number) obj).longValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L4);
                                }
                                DatePickerKt.m11444l(lMo11533j, jM11531f, iMo11530e, function1, (Function1) objMo14909L4, calendarModel6, datePickerState.m11528c(), datePickerFormatter3, datePickerState.m11527b(), datePickerColorsM11400c, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11467b((Composer) obj, ((Number) obj2).intValue());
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
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11470b(Composer composer2, int i20) {
                                DatePickerKt.m11434b(datePickerState, modifier3, datePickerFormatter6, function14, function5, z5, datePickerColorsM11400c, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11470b((Composer) obj, ((Number) obj2).intValue());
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
                            function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11463b(Composer composer2, int i119) {
                                    if ((i119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1504998463, i119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                    }
                                    DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11463b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11464b(Composer composer2, int i119) {
                                    if ((i119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1780043561, i119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                    }
                                    DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11464b((Composer) obj, ((Number) obj2).intValue());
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
                            function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11463b(Composer composer2, int i119) {
                                    if ((i119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1504998463, i119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                    }
                                    DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11463b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11464b(Composer composer2, int i119) {
                                    if ((i119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1780043561, i119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                    }
                                    DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11464b((Composer) obj, ((Number) obj2).intValue());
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
                        ComposerKt.m15078S(809701813, i13, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:188)");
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
                    composerMo14944y.mo14936q(255587712);
                    if (z4) {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(1982226759, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11465b(Composer composer2, int i119) {
                                if ((i119 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1982226759, i119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:198)");
                                }
                                Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                int iMo11530e = datePickerState.mo11530e();
                                boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                                final DatePickerState datePickerState2 = datePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11466b(int i1110) {
                                            datePickerState2.mo11529d(i1110);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11466b(((DisplayMode) obj).getValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                DatePickerKt.m11440h(modifierM5390h, iMo11530e, (Function1) objMo14909L3, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11465b((Composer) obj, ((Number) obj2).intValue());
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
                    m11433a(modifier2, function4, function15, composableLambda7, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens7.m14121q(), composerMo14944y, 6), datePickerModalTokens7.m14119o(), ComposableLambdaKt.m16516e(-1840727866, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11467b(Composer composer2, int i1111) {
                            if ((i1111 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1840727866, i1111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:211)");
                            }
                            Long lMo11533j = datePickerState.mo11533j();
                            long jM11531f = datePickerState.m11531f();
                            int iMo11530e = datePickerState.mo11530e();
                            boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                            final DatePickerState datePickerState2 = datePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11468b(Long l2) {
                                        datePickerState2.mo11532g(l2);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11468b((Long) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Function1 function1 = (Function1) objMo14909L3;
                            boolean zMo14935p3 = composer2.mo14935p(datePickerState);
                            final DatePickerState datePickerState3 = datePickerState;
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$2$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11469b(long j3) {
                                        datePickerState3.m11526a(j3);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11469b(((Number) obj).longValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            DatePickerKt.m11444l(lMo11533j, jM11531f, iMo11530e, function1, (Function1) objMo14909L4, calendarModel7, datePickerState.m11528c(), datePickerFormatter3, datePickerState.m11527b(), datePickerColorsM11400c, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11467b((Composer) obj, ((Number) obj2).intValue());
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
                            function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11463b(Composer composer2, int i1111) {
                                    if ((i1111 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1504998463, i1111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                    }
                                    DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11463b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11464b(Composer composer2, int i1111) {
                                    if ((i1111 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1780043561, i1111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                    }
                                    DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11464b((Composer) obj, ((Number) obj2).intValue());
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
                            function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11463b(Composer composer2, int i1111) {
                                    if ((i1111 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1504998463, i1111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                    }
                                    DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11463b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11464b(Composer composer2, int i1111) {
                                    if ((i1111 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1780043561, i1111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                    }
                                    DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11464b((Composer) obj, ((Number) obj2).intValue());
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
                        ComposerKt.m15078S(809701813, i13, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:188)");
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
                    composerMo14944y.mo14936q(255587712);
                    if (z4) {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(1982226759, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11465b(Composer composer2, int i1111) {
                                if ((i1111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1982226759, i1111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:198)");
                                }
                                Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                int iMo11530e = datePickerState.mo11530e();
                                boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                                final DatePickerState datePickerState2 = datePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11466b(int i1112) {
                                            datePickerState2.mo11529d(i1112);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11466b(((DisplayMode) obj).getValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                DatePickerKt.m11440h(modifierM5390h, iMo11530e, (Function1) objMo14909L3, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11465b((Composer) obj, ((Number) obj2).intValue());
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
                    m11433a(modifier2, function4, function16, composableLambda8, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens8.m14121q(), composerMo14944y, 6), datePickerModalTokens8.m14119o(), ComposableLambdaKt.m16516e(-1840727866, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11467b(Composer composer2, int i1113) {
                            if ((i1113 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1840727866, i1113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:211)");
                            }
                            Long lMo11533j = datePickerState.mo11533j();
                            long jM11531f = datePickerState.m11531f();
                            int iMo11530e = datePickerState.mo11530e();
                            boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                            final DatePickerState datePickerState2 = datePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11468b(Long l2) {
                                        datePickerState2.mo11532g(l2);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11468b((Long) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Function1 function1 = (Function1) objMo14909L3;
                            boolean zMo14935p3 = composer2.mo14935p(datePickerState);
                            final DatePickerState datePickerState3 = datePickerState;
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$2$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11469b(long j3) {
                                        datePickerState3.m11526a(j3);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11469b(((Number) obj).longValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            DatePickerKt.m11444l(lMo11533j, jM11531f, iMo11530e, function1, (Function1) objMo14909L4, calendarModel8, datePickerState.m11528c(), datePickerFormatter3, datePickerState.m11527b(), datePickerColorsM11400c, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11467b((Composer) obj, ((Number) obj2).intValue());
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
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11470b(Composer composer2, int i20) {
                            DatePickerKt.m11434b(datePickerState, modifier3, datePickerFormatter7, function17, function5, z5, datePickerColorsM11400c, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11470b((Composer) obj, ((Number) obj2).intValue());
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
                                function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11463b(Composer composer2, int i1113) {
                                        if ((i1113 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1504998463, i1113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                        }
                                        DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11463b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            } else {
                                i12 = 54;
                            }
                            if (i8 != 0) {
                                function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11464b(Composer composer2, int i1113) {
                                        if ((i1113 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1780043561, i1113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                        }
                                        DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11464b((Composer) obj, ((Number) obj2).intValue());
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
                                function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11463b(Composer composer2, int i1113) {
                                        if ((i1113 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1504998463, i1113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                        }
                                        DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11463b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            } else {
                                i12 = 54;
                            }
                            if (i8 != 0) {
                                function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11464b(Composer composer2, int i1113) {
                                        if ((i1113 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1780043561, i1113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                        }
                                        DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11464b((Composer) obj, ((Number) obj2).intValue());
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
                            ComposerKt.m15078S(809701813, i13, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:188)");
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
                        composerMo14944y.mo14936q(255587712);
                        if (z4) {
                            composableLambdaM16516e = ComposableLambdaKt.m16516e(1982226759, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11465b(Composer composer2, int i1113) {
                                    if ((i1113 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1982226759, i1113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:198)");
                                    }
                                    Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                    int iMo11530e = datePickerState.mo11530e();
                                    boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                                    final DatePickerState datePickerState2 = datePickerState;
                                    Object objMo14909L3 = composer2.mo14909L();
                                    if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                        objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4$1$1
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m11466b(int i1114) {
                                                datePickerState2.mo11529d(i1114);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m11466b(((DisplayMode) obj).getValue());
                                                return Unit.f175455a;
                                            }
                                        };
                                        composer2.mo14902E(objMo14909L3);
                                    }
                                    DatePickerKt.m11440h(modifierM5390h, iMo11530e, (Function1) objMo14909L3, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11465b((Composer) obj, ((Number) obj2).intValue());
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
                        m11433a(modifier2, function4, function18, composableLambda9, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens9.m14121q(), composerMo14944y, 6), datePickerModalTokens9.m14119o(), ComposableLambdaKt.m16516e(-1840727866, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11467b(Composer composer2, int i1115) {
                                if ((i1115 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1840727866, i1115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:211)");
                                }
                                Long lMo11533j = datePickerState.mo11533j();
                                long jM11531f = datePickerState.m11531f();
                                int iMo11530e = datePickerState.mo11530e();
                                boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                                final DatePickerState datePickerState2 = datePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11468b(Long l2) {
                                            datePickerState2.mo11532g(l2);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11468b((Long) obj);
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                Function1 function1 = (Function1) objMo14909L3;
                                boolean zMo14935p3 = composer2.mo14935p(datePickerState);
                                final DatePickerState datePickerState3 = datePickerState;
                                Object objMo14909L4 = composer2.mo14909L();
                                if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$2$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11469b(long j3) {
                                            datePickerState3.m11526a(j3);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11469b(((Number) obj).longValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L4);
                                }
                                DatePickerKt.m11444l(lMo11533j, jM11531f, iMo11530e, function1, (Function1) objMo14909L4, calendarModel9, datePickerState.m11528c(), datePickerFormatter3, datePickerState.m11527b(), datePickerColorsM11400c, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11467b((Composer) obj, ((Number) obj2).intValue());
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
                                function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11463b(Composer composer2, int i1115) {
                                        if ((i1115 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1504998463, i1115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                        }
                                        DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11463b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            } else {
                                i12 = 54;
                            }
                            if (i8 != 0) {
                                function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11464b(Composer composer2, int i1115) {
                                        if ((i1115 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1780043561, i1115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                        }
                                        DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11464b((Composer) obj, ((Number) obj2).intValue());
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
                                function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11463b(Composer composer2, int i1115) {
                                        if ((i1115 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1504998463, i1115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                        }
                                        DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11463b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            } else {
                                i12 = 54;
                            }
                            if (i8 != 0) {
                                function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11464b(Composer composer2, int i1115) {
                                        if ((i1115 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1780043561, i1115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                        }
                                        DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11464b((Composer) obj, ((Number) obj2).intValue());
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
                            ComposerKt.m15078S(809701813, i13, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:188)");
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
                        composerMo14944y.mo14936q(255587712);
                        if (z4) {
                            composableLambdaM16516e = ComposableLambdaKt.m16516e(1982226759, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11465b(Composer composer2, int i1115) {
                                    if ((i1115 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1982226759, i1115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:198)");
                                    }
                                    Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                    int iMo11530e = datePickerState.mo11530e();
                                    boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                                    final DatePickerState datePickerState2 = datePickerState;
                                    Object objMo14909L3 = composer2.mo14909L();
                                    if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                        objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4$1$1
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m11466b(int i1116) {
                                                datePickerState2.mo11529d(i1116);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m11466b(((DisplayMode) obj).getValue());
                                                return Unit.f175455a;
                                            }
                                        };
                                        composer2.mo14902E(objMo14909L3);
                                    }
                                    DatePickerKt.m11440h(modifierM5390h, iMo11530e, (Function1) objMo14909L3, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11465b((Composer) obj, ((Number) obj2).intValue());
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
                        m11433a(modifier2, function4, function19, composableLambda10, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens10.m14121q(), composerMo14944y, 6), datePickerModalTokens10.m14119o(), ComposableLambdaKt.m16516e(-1840727866, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11467b(Composer composer2, int i1117) {
                                if ((i1117 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1840727866, i1117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:211)");
                                }
                                Long lMo11533j = datePickerState.mo11533j();
                                long jM11531f = datePickerState.m11531f();
                                int iMo11530e = datePickerState.mo11530e();
                                boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                                final DatePickerState datePickerState2 = datePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11468b(Long l2) {
                                            datePickerState2.mo11532g(l2);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11468b((Long) obj);
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                Function1 function1 = (Function1) objMo14909L3;
                                boolean zMo14935p3 = composer2.mo14935p(datePickerState);
                                final DatePickerState datePickerState3 = datePickerState;
                                Object objMo14909L4 = composer2.mo14909L();
                                if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$2$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11469b(long j3) {
                                            datePickerState3.m11526a(j3);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11469b(((Number) obj).longValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L4);
                                }
                                DatePickerKt.m11444l(lMo11533j, jM11531f, iMo11530e, function1, (Function1) objMo14909L4, calendarModel10, datePickerState.m11528c(), datePickerFormatter3, datePickerState.m11527b(), datePickerColorsM11400c, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11467b((Composer) obj, ((Number) obj2).intValue());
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
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11470b(Composer composer2, int i20) {
                                DatePickerKt.m11434b(datePickerState, modifier3, datePickerFormatter8, function110, function5, z5, datePickerColorsM11400c, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11470b((Composer) obj, ((Number) obj2).intValue());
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
                            function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11463b(Composer composer2, int i1117) {
                                    if ((i1117 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1504998463, i1117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                    }
                                    DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11463b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11464b(Composer composer2, int i1117) {
                                    if ((i1117 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1780043561, i1117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                    }
                                    DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11464b((Composer) obj, ((Number) obj2).intValue());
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
                            function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11463b(Composer composer2, int i1117) {
                                    if ((i1117 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1504998463, i1117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                    }
                                    DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11463b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11464b(Composer composer2, int i1117) {
                                    if ((i1117 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1780043561, i1117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                    }
                                    DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11464b((Composer) obj, ((Number) obj2).intValue());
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
                        ComposerKt.m15078S(809701813, i13, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:188)");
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
                    composerMo14944y.mo14936q(255587712);
                    if (z4) {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(1982226759, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11465b(Composer composer2, int i1117) {
                                if ((i1117 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1982226759, i1117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:198)");
                                }
                                Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                int iMo11530e = datePickerState.mo11530e();
                                boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                                final DatePickerState datePickerState2 = datePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11466b(int i1118) {
                                            datePickerState2.mo11529d(i1118);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11466b(((DisplayMode) obj).getValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                DatePickerKt.m11440h(modifierM5390h, iMo11530e, (Function1) objMo14909L3, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11465b((Composer) obj, ((Number) obj2).intValue());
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
                    m11433a(modifier2, function4, function111, composableLambda11, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens11.m14121q(), composerMo14944y, 6), datePickerModalTokens11.m14119o(), ComposableLambdaKt.m16516e(-1840727866, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11467b(Composer composer2, int i1119) {
                            if ((i1119 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1840727866, i1119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:211)");
                            }
                            Long lMo11533j = datePickerState.mo11533j();
                            long jM11531f = datePickerState.m11531f();
                            int iMo11530e = datePickerState.mo11530e();
                            boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                            final DatePickerState datePickerState2 = datePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11468b(Long l2) {
                                        datePickerState2.mo11532g(l2);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11468b((Long) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Function1 function1 = (Function1) objMo14909L3;
                            boolean zMo14935p3 = composer2.mo14935p(datePickerState);
                            final DatePickerState datePickerState3 = datePickerState;
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$2$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11469b(long j3) {
                                        datePickerState3.m11526a(j3);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11469b(((Number) obj).longValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            DatePickerKt.m11444l(lMo11533j, jM11531f, iMo11530e, function1, (Function1) objMo14909L4, calendarModel11, datePickerState.m11528c(), datePickerFormatter3, datePickerState.m11527b(), datePickerColorsM11400c, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11467b((Composer) obj, ((Number) obj2).intValue());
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
                            function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11463b(Composer composer2, int i1119) {
                                    if ((i1119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1504998463, i1119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                    }
                                    DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11463b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11464b(Composer composer2, int i1119) {
                                    if ((i1119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1780043561, i1119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                    }
                                    DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11464b((Composer) obj, ((Number) obj2).intValue());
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
                            function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11463b(Composer composer2, int i1119) {
                                    if ((i1119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1504998463, i1119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                    }
                                    DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11463b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11464b(Composer composer2, int i1119) {
                                    if ((i1119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1780043561, i1119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                    }
                                    DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11464b((Composer) obj, ((Number) obj2).intValue());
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
                        ComposerKt.m15078S(809701813, i13, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:188)");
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
                    composerMo14944y.mo14936q(255587712);
                    if (z4) {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(1982226759, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11465b(Composer composer2, int i1119) {
                                if ((i1119 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1982226759, i1119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:198)");
                                }
                                Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                int iMo11530e = datePickerState.mo11530e();
                                boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                                final DatePickerState datePickerState2 = datePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11466b(int i11110) {
                                            datePickerState2.mo11529d(i11110);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11466b(((DisplayMode) obj).getValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                DatePickerKt.m11440h(modifierM5390h, iMo11530e, (Function1) objMo14909L3, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11465b((Composer) obj, ((Number) obj2).intValue());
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
                    m11433a(modifier2, function4, function112, composableLambda12, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens12.m14121q(), composerMo14944y, 6), datePickerModalTokens12.m14119o(), ComposableLambdaKt.m16516e(-1840727866, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11467b(Composer composer2, int i11111) {
                            if ((i11111 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1840727866, i11111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:211)");
                            }
                            Long lMo11533j = datePickerState.mo11533j();
                            long jM11531f = datePickerState.m11531f();
                            int iMo11530e = datePickerState.mo11530e();
                            boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                            final DatePickerState datePickerState2 = datePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11468b(Long l2) {
                                        datePickerState2.mo11532g(l2);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11468b((Long) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Function1 function1 = (Function1) objMo14909L3;
                            boolean zMo14935p3 = composer2.mo14935p(datePickerState);
                            final DatePickerState datePickerState3 = datePickerState;
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$2$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11469b(long j3) {
                                        datePickerState3.m11526a(j3);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11469b(((Number) obj).longValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            DatePickerKt.m11444l(lMo11533j, jM11531f, iMo11530e, function1, (Function1) objMo14909L4, calendarModel12, datePickerState.m11528c(), datePickerFormatter3, datePickerState.m11527b(), datePickerColorsM11400c, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11467b((Composer) obj, ((Number) obj2).intValue());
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
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11470b(Composer composer2, int i20) {
                            DatePickerKt.m11434b(datePickerState, modifier3, datePickerFormatter9, function113, function5, z5, datePickerColorsM11400c, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11470b((Composer) obj, ((Number) obj2).intValue());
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
                            function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11463b(Composer composer2, int i11111) {
                                    if ((i11111 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1504998463, i11111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                    }
                                    DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11463b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11464b(Composer composer2, int i11111) {
                                    if ((i11111 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1780043561, i11111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                    }
                                    DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11464b((Composer) obj, ((Number) obj2).intValue());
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
                            function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11463b(Composer composer2, int i11111) {
                                    if ((i11111 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1504998463, i11111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                    }
                                    DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11463b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11464b(Composer composer2, int i11111) {
                                    if ((i11111 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1780043561, i11111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                    }
                                    DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11464b((Composer) obj, ((Number) obj2).intValue());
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
                        ComposerKt.m15078S(809701813, i13, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:188)");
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
                    composerMo14944y.mo14936q(255587712);
                    if (z4) {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(1982226759, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11465b(Composer composer2, int i11111) {
                                if ((i11111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1982226759, i11111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:198)");
                                }
                                Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                int iMo11530e = datePickerState.mo11530e();
                                boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                                final DatePickerState datePickerState2 = datePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11466b(int i11112) {
                                            datePickerState2.mo11529d(i11112);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11466b(((DisplayMode) obj).getValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                DatePickerKt.m11440h(modifierM5390h, iMo11530e, (Function1) objMo14909L3, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11465b((Composer) obj, ((Number) obj2).intValue());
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
                    m11433a(modifier2, function4, function114, composableLambda13, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens13.m14121q(), composerMo14944y, 6), datePickerModalTokens13.m14119o(), ComposableLambdaKt.m16516e(-1840727866, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11467b(Composer composer2, int i11113) {
                            if ((i11113 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1840727866, i11113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:211)");
                            }
                            Long lMo11533j = datePickerState.mo11533j();
                            long jM11531f = datePickerState.m11531f();
                            int iMo11530e = datePickerState.mo11530e();
                            boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                            final DatePickerState datePickerState2 = datePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11468b(Long l2) {
                                        datePickerState2.mo11532g(l2);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11468b((Long) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Function1 function1 = (Function1) objMo14909L3;
                            boolean zMo14935p3 = composer2.mo14935p(datePickerState);
                            final DatePickerState datePickerState3 = datePickerState;
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$2$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11469b(long j3) {
                                        datePickerState3.m11526a(j3);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11469b(((Number) obj).longValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            DatePickerKt.m11444l(lMo11533j, jM11531f, iMo11530e, function1, (Function1) objMo14909L4, calendarModel13, datePickerState.m11528c(), datePickerFormatter3, datePickerState.m11527b(), datePickerColorsM11400c, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11467b((Composer) obj, ((Number) obj2).intValue());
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
                            function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11463b(Composer composer2, int i11113) {
                                    if ((i11113 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1504998463, i11113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                    }
                                    DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11463b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11464b(Composer composer2, int i11113) {
                                    if ((i11113 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1780043561, i11113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                    }
                                    DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11464b((Composer) obj, ((Number) obj2).intValue());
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
                            function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11463b(Composer composer2, int i11113) {
                                    if ((i11113 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1504998463, i11113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                    }
                                    DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11463b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11464b(Composer composer2, int i11113) {
                                    if ((i11113 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1780043561, i11113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                    }
                                    DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11464b((Composer) obj, ((Number) obj2).intValue());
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
                        ComposerKt.m15078S(809701813, i13, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:188)");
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
                    composerMo14944y.mo14936q(255587712);
                    if (z4) {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(1982226759, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11465b(Composer composer2, int i11113) {
                                if ((i11113 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1982226759, i11113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:198)");
                                }
                                Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                int iMo11530e = datePickerState.mo11530e();
                                boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                                final DatePickerState datePickerState2 = datePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11466b(int i11114) {
                                            datePickerState2.mo11529d(i11114);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11466b(((DisplayMode) obj).getValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                DatePickerKt.m11440h(modifierM5390h, iMo11530e, (Function1) objMo14909L3, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11465b((Composer) obj, ((Number) obj2).intValue());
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
                    m11433a(modifier2, function4, function115, composableLambda14, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens14.m14121q(), composerMo14944y, 6), datePickerModalTokens14.m14119o(), ComposableLambdaKt.m16516e(-1840727866, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11467b(Composer composer2, int i11115) {
                            if ((i11115 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1840727866, i11115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:211)");
                            }
                            Long lMo11533j = datePickerState.mo11533j();
                            long jM11531f = datePickerState.m11531f();
                            int iMo11530e = datePickerState.mo11530e();
                            boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                            final DatePickerState datePickerState2 = datePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11468b(Long l2) {
                                        datePickerState2.mo11532g(l2);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11468b((Long) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Function1 function1 = (Function1) objMo14909L3;
                            boolean zMo14935p3 = composer2.mo14935p(datePickerState);
                            final DatePickerState datePickerState3 = datePickerState;
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$2$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11469b(long j3) {
                                        datePickerState3.m11526a(j3);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11469b(((Number) obj).longValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            DatePickerKt.m11444l(lMo11533j, jM11531f, iMo11530e, function1, (Function1) objMo14909L4, calendarModel14, datePickerState.m11528c(), datePickerFormatter3, datePickerState.m11527b(), datePickerColorsM11400c, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11467b((Composer) obj, ((Number) obj2).intValue());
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
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11470b(Composer composer2, int i20) {
                            DatePickerKt.m11434b(datePickerState, modifier3, datePickerFormatter10, function116, function5, z5, datePickerColorsM11400c, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11470b((Composer) obj, ((Number) obj2).intValue());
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
                        function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11463b(Composer composer2, int i11115) {
                                if ((i11115 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1504998463, i11115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                }
                                DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11463b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i12 = 54;
                    }
                    if (i8 != 0) {
                        function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11464b(Composer composer2, int i11115) {
                                if ((i11115 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1780043561, i11115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                }
                                DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11464b((Composer) obj, ((Number) obj2).intValue());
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
                        function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11463b(Composer composer2, int i11115) {
                                if ((i11115 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1504998463, i11115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                }
                                DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11463b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i12 = 54;
                    }
                    if (i8 != 0) {
                        function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11464b(Composer composer2, int i11115) {
                                if ((i11115 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1780043561, i11115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                }
                                DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11464b((Composer) obj, ((Number) obj2).intValue());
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
                    ComposerKt.m15078S(809701813, i13, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:188)");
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
                composerMo14944y.mo14936q(255587712);
                if (z4) {
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(1982226759, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11465b(Composer composer2, int i11115) {
                            if ((i11115 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1982226759, i11115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:198)");
                            }
                            Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                            int iMo11530e = datePickerState.mo11530e();
                            boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                            final DatePickerState datePickerState2 = datePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11466b(int i11116) {
                                        datePickerState2.mo11529d(i11116);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11466b(((DisplayMode) obj).getValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            DatePickerKt.m11440h(modifierM5390h, iMo11530e, (Function1) objMo14909L3, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11465b((Composer) obj, ((Number) obj2).intValue());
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
                m11433a(modifier2, function4, function117, composableLambda15, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens15.m14121q(), composerMo14944y, 6), datePickerModalTokens15.m14119o(), ComposableLambdaKt.m16516e(-1840727866, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11467b(Composer composer2, int i11117) {
                        if ((i11117 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1840727866, i11117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:211)");
                        }
                        Long lMo11533j = datePickerState.mo11533j();
                        long jM11531f = datePickerState.m11531f();
                        int iMo11530e = datePickerState.mo11530e();
                        boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                        final DatePickerState datePickerState2 = datePickerState;
                        Object objMo14909L3 = composer2.mo14909L();
                        if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$1$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11468b(Long l2) {
                                    datePickerState2.mo11532g(l2);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11468b((Long) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        Function1 function1 = (Function1) objMo14909L3;
                        boolean zMo14935p3 = composer2.mo14935p(datePickerState);
                        final DatePickerState datePickerState3 = datePickerState;
                        Object objMo14909L4 = composer2.mo14909L();
                        if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$2$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11469b(long j3) {
                                    datePickerState3.m11526a(j3);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11469b(((Number) obj).longValue());
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L4);
                        }
                        DatePickerKt.m11444l(lMo11533j, jM11531f, iMo11530e, function1, (Function1) objMo14909L4, calendarModel15, datePickerState.m11528c(), datePickerFormatter3, datePickerState.m11527b(), datePickerColorsM11400c, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11467b((Composer) obj, ((Number) obj2).intValue());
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
                        function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11463b(Composer composer2, int i11117) {
                                if ((i11117 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1504998463, i11117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                }
                                DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11463b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i12 = 54;
                    }
                    if (i8 != 0) {
                        function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11464b(Composer composer2, int i11117) {
                                if ((i11117 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1780043561, i11117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                }
                                DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11464b((Composer) obj, ((Number) obj2).intValue());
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
                        function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11463b(Composer composer2, int i11117) {
                                if ((i11117 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1504998463, i11117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                }
                                DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11463b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i12 = 54;
                    }
                    if (i8 != 0) {
                        function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11464b(Composer composer2, int i11117) {
                                if ((i11117 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1780043561, i11117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                }
                                DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11464b((Composer) obj, ((Number) obj2).intValue());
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
                    ComposerKt.m15078S(809701813, i13, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:188)");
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
                composerMo14944y.mo14936q(255587712);
                if (z4) {
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(1982226759, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11465b(Composer composer2, int i11117) {
                            if ((i11117 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1982226759, i11117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:198)");
                            }
                            Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                            int iMo11530e = datePickerState.mo11530e();
                            boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                            final DatePickerState datePickerState2 = datePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11466b(int i11118) {
                                        datePickerState2.mo11529d(i11118);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11466b(((DisplayMode) obj).getValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            DatePickerKt.m11440h(modifierM5390h, iMo11530e, (Function1) objMo14909L3, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11465b((Composer) obj, ((Number) obj2).intValue());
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
                m11433a(modifier2, function4, function118, composableLambda16, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens16.m14121q(), composerMo14944y, 6), datePickerModalTokens16.m14119o(), ComposableLambdaKt.m16516e(-1840727866, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11467b(Composer composer2, int i11119) {
                        if ((i11119 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1840727866, i11119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:211)");
                        }
                        Long lMo11533j = datePickerState.mo11533j();
                        long jM11531f = datePickerState.m11531f();
                        int iMo11530e = datePickerState.mo11530e();
                        boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                        final DatePickerState datePickerState2 = datePickerState;
                        Object objMo14909L3 = composer2.mo14909L();
                        if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$1$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11468b(Long l2) {
                                    datePickerState2.mo11532g(l2);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11468b((Long) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        Function1 function1 = (Function1) objMo14909L3;
                        boolean zMo14935p3 = composer2.mo14935p(datePickerState);
                        final DatePickerState datePickerState3 = datePickerState;
                        Object objMo14909L4 = composer2.mo14909L();
                        if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$2$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11469b(long j3) {
                                    datePickerState3.m11526a(j3);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11469b(((Number) obj).longValue());
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L4);
                        }
                        DatePickerKt.m11444l(lMo11533j, jM11531f, iMo11530e, function1, (Function1) objMo14909L4, calendarModel16, datePickerState.m11528c(), datePickerFormatter3, datePickerState.m11527b(), datePickerColorsM11400c, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11467b((Composer) obj, ((Number) obj2).intValue());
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
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11470b(Composer composer2, int i20) {
                        DatePickerKt.m11434b(datePickerState, modifier3, datePickerFormatter11, function119, function5, z5, datePickerColorsM11400c, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11470b((Composer) obj, ((Number) obj2).intValue());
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
                                function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11463b(Composer composer2, int i11119) {
                                        if ((i11119 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1504998463, i11119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                        }
                                        DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11463b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            } else {
                                i12 = 54;
                            }
                            if (i8 != 0) {
                                function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11464b(Composer composer2, int i11119) {
                                        if ((i11119 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1780043561, i11119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                        }
                                        DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11464b((Composer) obj, ((Number) obj2).intValue());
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
                                function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11463b(Composer composer2, int i11119) {
                                        if ((i11119 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1504998463, i11119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                        }
                                        DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11463b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            } else {
                                i12 = 54;
                            }
                            if (i8 != 0) {
                                function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11464b(Composer composer2, int i11119) {
                                        if ((i11119 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1780043561, i11119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                        }
                                        DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11464b((Composer) obj, ((Number) obj2).intValue());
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
                            ComposerKt.m15078S(809701813, i13, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:188)");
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
                        composerMo14944y.mo14936q(255587712);
                        if (z4) {
                            composableLambdaM16516e = ComposableLambdaKt.m16516e(1982226759, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11465b(Composer composer2, int i11119) {
                                    if ((i11119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1982226759, i11119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:198)");
                                    }
                                    Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                    int iMo11530e = datePickerState.mo11530e();
                                    boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                                    final DatePickerState datePickerState2 = datePickerState;
                                    Object objMo14909L3 = composer2.mo14909L();
                                    if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                        objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4$1$1
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m11466b(int i111110) {
                                                datePickerState2.mo11529d(i111110);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m11466b(((DisplayMode) obj).getValue());
                                                return Unit.f175455a;
                                            }
                                        };
                                        composer2.mo14902E(objMo14909L3);
                                    }
                                    DatePickerKt.m11440h(modifierM5390h, iMo11530e, (Function1) objMo14909L3, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11465b((Composer) obj, ((Number) obj2).intValue());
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
                        m11433a(modifier2, function4, function1110, composableLambda17, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens17.m14121q(), composerMo14944y, 6), datePickerModalTokens17.m14119o(), ComposableLambdaKt.m16516e(-1840727866, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11467b(Composer composer2, int i111111) {
                                if ((i111111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1840727866, i111111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:211)");
                                }
                                Long lMo11533j = datePickerState.mo11533j();
                                long jM11531f = datePickerState.m11531f();
                                int iMo11530e = datePickerState.mo11530e();
                                boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                                final DatePickerState datePickerState2 = datePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11468b(Long l2) {
                                            datePickerState2.mo11532g(l2);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11468b((Long) obj);
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                Function1 function1 = (Function1) objMo14909L3;
                                boolean zMo14935p3 = composer2.mo14935p(datePickerState);
                                final DatePickerState datePickerState3 = datePickerState;
                                Object objMo14909L4 = composer2.mo14909L();
                                if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$2$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11469b(long j3) {
                                            datePickerState3.m11526a(j3);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11469b(((Number) obj).longValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L4);
                                }
                                DatePickerKt.m11444l(lMo11533j, jM11531f, iMo11530e, function1, (Function1) objMo14909L4, calendarModel17, datePickerState.m11528c(), datePickerFormatter3, datePickerState.m11527b(), datePickerColorsM11400c, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11467b((Composer) obj, ((Number) obj2).intValue());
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
                                function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11463b(Composer composer2, int i111111) {
                                        if ((i111111 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1504998463, i111111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                        }
                                        DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11463b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            } else {
                                i12 = 54;
                            }
                            if (i8 != 0) {
                                function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11464b(Composer composer2, int i111111) {
                                        if ((i111111 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1780043561, i111111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                        }
                                        DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11464b((Composer) obj, ((Number) obj2).intValue());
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
                                function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11463b(Composer composer2, int i111111) {
                                        if ((i111111 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1504998463, i111111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                        }
                                        DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11463b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            } else {
                                i12 = 54;
                            }
                            if (i8 != 0) {
                                function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11464b(Composer composer2, int i111111) {
                                        if ((i111111 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1780043561, i111111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                        }
                                        DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m11464b((Composer) obj, ((Number) obj2).intValue());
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
                            ComposerKt.m15078S(809701813, i13, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:188)");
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
                        composerMo14944y.mo14936q(255587712);
                        if (z4) {
                            composableLambdaM16516e = ComposableLambdaKt.m16516e(1982226759, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11465b(Composer composer2, int i111111) {
                                    if ((i111111 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1982226759, i111111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:198)");
                                    }
                                    Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                    int iMo11530e = datePickerState.mo11530e();
                                    boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                                    final DatePickerState datePickerState2 = datePickerState;
                                    Object objMo14909L3 = composer2.mo14909L();
                                    if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                        objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4$1$1
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m11466b(int i111112) {
                                                datePickerState2.mo11529d(i111112);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m11466b(((DisplayMode) obj).getValue());
                                                return Unit.f175455a;
                                            }
                                        };
                                        composer2.mo14902E(objMo14909L3);
                                    }
                                    DatePickerKt.m11440h(modifierM5390h, iMo11530e, (Function1) objMo14909L3, composer2, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11465b((Composer) obj, ((Number) obj2).intValue());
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
                        m11433a(modifier2, function4, function1111, composableLambda18, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens18.m14121q(), composerMo14944y, 6), datePickerModalTokens18.m14119o(), ComposableLambdaKt.m16516e(-1840727866, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11467b(Composer composer2, int i111113) {
                                if ((i111113 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1840727866, i111113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:211)");
                                }
                                Long lMo11533j = datePickerState.mo11533j();
                                long jM11531f = datePickerState.m11531f();
                                int iMo11530e = datePickerState.mo11530e();
                                boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                                final DatePickerState datePickerState2 = datePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11468b(Long l2) {
                                            datePickerState2.mo11532g(l2);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11468b((Long) obj);
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                Function1 function1 = (Function1) objMo14909L3;
                                boolean zMo14935p3 = composer2.mo14935p(datePickerState);
                                final DatePickerState datePickerState3 = datePickerState;
                                Object objMo14909L4 = composer2.mo14909L();
                                if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$2$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11469b(long j3) {
                                            datePickerState3.m11526a(j3);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11469b(((Number) obj).longValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L4);
                                }
                                DatePickerKt.m11444l(lMo11533j, jM11531f, iMo11530e, function1, (Function1) objMo14909L4, calendarModel18, datePickerState.m11528c(), datePickerFormatter3, datePickerState.m11527b(), datePickerColorsM11400c, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11467b((Composer) obj, ((Number) obj2).intValue());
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
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11470b(Composer composer2, int i20) {
                                DatePickerKt.m11434b(datePickerState, modifier3, datePickerFormatter12, function1112, function5, z5, datePickerColorsM11400c, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11470b((Composer) obj, ((Number) obj2).intValue());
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
                            function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11463b(Composer composer2, int i111113) {
                                    if ((i111113 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1504998463, i111113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                    }
                                    DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11463b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11464b(Composer composer2, int i111113) {
                                    if ((i111113 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1780043561, i111113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                    }
                                    DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11464b((Composer) obj, ((Number) obj2).intValue());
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
                            function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11463b(Composer composer2, int i111113) {
                                    if ((i111113 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1504998463, i111113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                    }
                                    DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11463b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11464b(Composer composer2, int i111113) {
                                    if ((i111113 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1780043561, i111113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                    }
                                    DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11464b((Composer) obj, ((Number) obj2).intValue());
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
                        ComposerKt.m15078S(809701813, i13, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:188)");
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
                    composerMo14944y.mo14936q(255587712);
                    if (z4) {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(1982226759, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11465b(Composer composer2, int i111113) {
                                if ((i111113 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1982226759, i111113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:198)");
                                }
                                Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                int iMo11530e = datePickerState.mo11530e();
                                boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                                final DatePickerState datePickerState2 = datePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11466b(int i111114) {
                                            datePickerState2.mo11529d(i111114);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11466b(((DisplayMode) obj).getValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                DatePickerKt.m11440h(modifierM5390h, iMo11530e, (Function1) objMo14909L3, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11465b((Composer) obj, ((Number) obj2).intValue());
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
                    m11433a(modifier2, function4, function1113, composableLambda19, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens19.m14121q(), composerMo14944y, 6), datePickerModalTokens19.m14119o(), ComposableLambdaKt.m16516e(-1840727866, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11467b(Composer composer2, int i111115) {
                            if ((i111115 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1840727866, i111115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:211)");
                            }
                            Long lMo11533j = datePickerState.mo11533j();
                            long jM11531f = datePickerState.m11531f();
                            int iMo11530e = datePickerState.mo11530e();
                            boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                            final DatePickerState datePickerState2 = datePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11468b(Long l2) {
                                        datePickerState2.mo11532g(l2);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11468b((Long) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Function1 function1 = (Function1) objMo14909L3;
                            boolean zMo14935p3 = composer2.mo14935p(datePickerState);
                            final DatePickerState datePickerState3 = datePickerState;
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$2$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11469b(long j3) {
                                        datePickerState3.m11526a(j3);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11469b(((Number) obj).longValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            DatePickerKt.m11444l(lMo11533j, jM11531f, iMo11530e, function1, (Function1) objMo14909L4, calendarModel19, datePickerState.m11528c(), datePickerFormatter3, datePickerState.m11527b(), datePickerColorsM11400c, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11467b((Composer) obj, ((Number) obj2).intValue());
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
                            function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11463b(Composer composer2, int i111115) {
                                    if ((i111115 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1504998463, i111115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                    }
                                    DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11463b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11464b(Composer composer2, int i111115) {
                                    if ((i111115 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1780043561, i111115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                    }
                                    DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11464b((Composer) obj, ((Number) obj2).intValue());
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
                            function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11463b(Composer composer2, int i111115) {
                                    if ((i111115 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1504998463, i111115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                    }
                                    DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11463b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11464b(Composer composer2, int i111115) {
                                    if ((i111115 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1780043561, i111115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                    }
                                    DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11464b((Composer) obj, ((Number) obj2).intValue());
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
                        ComposerKt.m15078S(809701813, i13, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:188)");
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
                    composerMo14944y.mo14936q(255587712);
                    if (z4) {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(1982226759, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11465b(Composer composer2, int i111115) {
                                if ((i111115 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1982226759, i111115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:198)");
                                }
                                Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                int iMo11530e = datePickerState.mo11530e();
                                boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                                final DatePickerState datePickerState2 = datePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11466b(int i111116) {
                                            datePickerState2.mo11529d(i111116);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11466b(((DisplayMode) obj).getValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                DatePickerKt.m11440h(modifierM5390h, iMo11530e, (Function1) objMo14909L3, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11465b((Composer) obj, ((Number) obj2).intValue());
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
                    m11433a(modifier2, function4, function1114, composableLambda110, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens110.m14121q(), composerMo14944y, 6), datePickerModalTokens110.m14119o(), ComposableLambdaKt.m16516e(-1840727866, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11467b(Composer composer2, int i111117) {
                            if ((i111117 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1840727866, i111117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:211)");
                            }
                            Long lMo11533j = datePickerState.mo11533j();
                            long jM11531f = datePickerState.m11531f();
                            int iMo11530e = datePickerState.mo11530e();
                            boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                            final DatePickerState datePickerState2 = datePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11468b(Long l2) {
                                        datePickerState2.mo11532g(l2);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11468b((Long) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Function1 function1 = (Function1) objMo14909L3;
                            boolean zMo14935p3 = composer2.mo14935p(datePickerState);
                            final DatePickerState datePickerState3 = datePickerState;
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$2$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11469b(long j3) {
                                        datePickerState3.m11526a(j3);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11469b(((Number) obj).longValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            DatePickerKt.m11444l(lMo11533j, jM11531f, iMo11530e, function1, (Function1) objMo14909L4, calendarModel110, datePickerState.m11528c(), datePickerFormatter3, datePickerState.m11527b(), datePickerColorsM11400c, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11467b((Composer) obj, ((Number) obj2).intValue());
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
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11470b(Composer composer2, int i20) {
                            DatePickerKt.m11434b(datePickerState, modifier3, datePickerFormatter13, function1115, function5, z5, datePickerColorsM11400c, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11470b((Composer) obj, ((Number) obj2).intValue());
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
                            function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11463b(Composer composer2, int i111117) {
                                    if ((i111117 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1504998463, i111117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                    }
                                    DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11463b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11464b(Composer composer2, int i111117) {
                                    if ((i111117 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1780043561, i111117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                    }
                                    DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11464b((Composer) obj, ((Number) obj2).intValue());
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
                            function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11463b(Composer composer2, int i111117) {
                                    if ((i111117 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1504998463, i111117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                    }
                                    DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11463b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11464b(Composer composer2, int i111117) {
                                    if ((i111117 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1780043561, i111117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                    }
                                    DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11464b((Composer) obj, ((Number) obj2).intValue());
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
                        ComposerKt.m15078S(809701813, i13, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:188)");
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
                    composerMo14944y.mo14936q(255587712);
                    if (z4) {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(1982226759, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11465b(Composer composer2, int i111117) {
                                if ((i111117 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1982226759, i111117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:198)");
                                }
                                Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                int iMo11530e = datePickerState.mo11530e();
                                boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                                final DatePickerState datePickerState2 = datePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11466b(int i111118) {
                                            datePickerState2.mo11529d(i111118);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11466b(((DisplayMode) obj).getValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                DatePickerKt.m11440h(modifierM5390h, iMo11530e, (Function1) objMo14909L3, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11465b((Composer) obj, ((Number) obj2).intValue());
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
                    m11433a(modifier2, function4, function1116, composableLambda111, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens111.m14121q(), composerMo14944y, 6), datePickerModalTokens111.m14119o(), ComposableLambdaKt.m16516e(-1840727866, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11467b(Composer composer2, int i111119) {
                            if ((i111119 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1840727866, i111119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:211)");
                            }
                            Long lMo11533j = datePickerState.mo11533j();
                            long jM11531f = datePickerState.m11531f();
                            int iMo11530e = datePickerState.mo11530e();
                            boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                            final DatePickerState datePickerState2 = datePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11468b(Long l2) {
                                        datePickerState2.mo11532g(l2);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11468b((Long) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Function1 function1 = (Function1) objMo14909L3;
                            boolean zMo14935p3 = composer2.mo14935p(datePickerState);
                            final DatePickerState datePickerState3 = datePickerState;
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$2$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11469b(long j3) {
                                        datePickerState3.m11526a(j3);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11469b(((Number) obj).longValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            DatePickerKt.m11444l(lMo11533j, jM11531f, iMo11530e, function1, (Function1) objMo14909L4, calendarModel111, datePickerState.m11528c(), datePickerFormatter3, datePickerState.m11527b(), datePickerColorsM11400c, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11467b((Composer) obj, ((Number) obj2).intValue());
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
                            function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11463b(Composer composer2, int i111119) {
                                    if ((i111119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1504998463, i111119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                    }
                                    DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11463b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11464b(Composer composer2, int i111119) {
                                    if ((i111119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1780043561, i111119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                    }
                                    DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11464b((Composer) obj, ((Number) obj2).intValue());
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
                            function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11463b(Composer composer2, int i111119) {
                                    if ((i111119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1504998463, i111119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                    }
                                    DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11463b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11464b(Composer composer2, int i111119) {
                                    if ((i111119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1780043561, i111119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                    }
                                    DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11464b((Composer) obj, ((Number) obj2).intValue());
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
                        ComposerKt.m15078S(809701813, i13, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:188)");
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
                    composerMo14944y.mo14936q(255587712);
                    if (z4) {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(1982226759, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11465b(Composer composer2, int i111119) {
                                if ((i111119 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1982226759, i111119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:198)");
                                }
                                Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                int iMo11530e = datePickerState.mo11530e();
                                boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                                final DatePickerState datePickerState2 = datePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11466b(int i1111110) {
                                            datePickerState2.mo11529d(i1111110);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11466b(((DisplayMode) obj).getValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                DatePickerKt.m11440h(modifierM5390h, iMo11530e, (Function1) objMo14909L3, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11465b((Composer) obj, ((Number) obj2).intValue());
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
                    m11433a(modifier2, function4, function1117, composableLambda112, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens112.m14121q(), composerMo14944y, 6), datePickerModalTokens112.m14119o(), ComposableLambdaKt.m16516e(-1840727866, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11467b(Composer composer2, int i1111111) {
                            if ((i1111111 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1840727866, i1111111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:211)");
                            }
                            Long lMo11533j = datePickerState.mo11533j();
                            long jM11531f = datePickerState.m11531f();
                            int iMo11530e = datePickerState.mo11530e();
                            boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                            final DatePickerState datePickerState2 = datePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11468b(Long l2) {
                                        datePickerState2.mo11532g(l2);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11468b((Long) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Function1 function1 = (Function1) objMo14909L3;
                            boolean zMo14935p3 = composer2.mo14935p(datePickerState);
                            final DatePickerState datePickerState3 = datePickerState;
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$2$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11469b(long j3) {
                                        datePickerState3.m11526a(j3);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11469b(((Number) obj).longValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            DatePickerKt.m11444l(lMo11533j, jM11531f, iMo11530e, function1, (Function1) objMo14909L4, calendarModel112, datePickerState.m11528c(), datePickerFormatter3, datePickerState.m11527b(), datePickerColorsM11400c, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11467b((Composer) obj, ((Number) obj2).intValue());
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
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11470b(Composer composer2, int i20) {
                            DatePickerKt.m11434b(datePickerState, modifier3, datePickerFormatter14, function1118, function5, z5, datePickerColorsM11400c, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11470b((Composer) obj, ((Number) obj2).intValue());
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
                        function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11463b(Composer composer2, int i1111111) {
                                if ((i1111111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1504998463, i1111111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                }
                                DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11463b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i12 = 54;
                    }
                    if (i8 != 0) {
                        function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11464b(Composer composer2, int i1111111) {
                                if ((i1111111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1780043561, i1111111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                }
                                DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11464b((Composer) obj, ((Number) obj2).intValue());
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
                        function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11463b(Composer composer2, int i1111111) {
                                if ((i1111111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1504998463, i1111111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                }
                                DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11463b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i12 = 54;
                    }
                    if (i8 != 0) {
                        function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11464b(Composer composer2, int i1111111) {
                                if ((i1111111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1780043561, i1111111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                }
                                DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11464b((Composer) obj, ((Number) obj2).intValue());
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
                    ComposerKt.m15078S(809701813, i13, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:188)");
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
                composerMo14944y.mo14936q(255587712);
                if (z4) {
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(1982226759, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11465b(Composer composer2, int i1111111) {
                            if ((i1111111 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1982226759, i1111111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:198)");
                            }
                            Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                            int iMo11530e = datePickerState.mo11530e();
                            boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                            final DatePickerState datePickerState2 = datePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11466b(int i1111112) {
                                        datePickerState2.mo11529d(i1111112);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11466b(((DisplayMode) obj).getValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            DatePickerKt.m11440h(modifierM5390h, iMo11530e, (Function1) objMo14909L3, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11465b((Composer) obj, ((Number) obj2).intValue());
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
                m11433a(modifier2, function4, function1119, composableLambda113, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens113.m14121q(), composerMo14944y, 6), datePickerModalTokens113.m14119o(), ComposableLambdaKt.m16516e(-1840727866, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11467b(Composer composer2, int i1111113) {
                        if ((i1111113 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1840727866, i1111113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:211)");
                        }
                        Long lMo11533j = datePickerState.mo11533j();
                        long jM11531f = datePickerState.m11531f();
                        int iMo11530e = datePickerState.mo11530e();
                        boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                        final DatePickerState datePickerState2 = datePickerState;
                        Object objMo14909L3 = composer2.mo14909L();
                        if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$1$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11468b(Long l2) {
                                    datePickerState2.mo11532g(l2);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11468b((Long) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        Function1 function1 = (Function1) objMo14909L3;
                        boolean zMo14935p3 = composer2.mo14935p(datePickerState);
                        final DatePickerState datePickerState3 = datePickerState;
                        Object objMo14909L4 = composer2.mo14909L();
                        if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$2$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11469b(long j3) {
                                    datePickerState3.m11526a(j3);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11469b(((Number) obj).longValue());
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L4);
                        }
                        DatePickerKt.m11444l(lMo11533j, jM11531f, iMo11530e, function1, (Function1) objMo14909L4, calendarModel113, datePickerState.m11528c(), datePickerFormatter3, datePickerState.m11527b(), datePickerColorsM11400c, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11467b((Composer) obj, ((Number) obj2).intValue());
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
                        function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11463b(Composer composer2, int i1111113) {
                                if ((i1111113 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1504998463, i1111113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                }
                                DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11463b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i12 = 54;
                    }
                    if (i8 != 0) {
                        function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11464b(Composer composer2, int i1111113) {
                                if ((i1111113 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1780043561, i1111113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                }
                                DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11464b((Composer) obj, ((Number) obj2).intValue());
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
                        function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11463b(Composer composer2, int i1111113) {
                                if ((i1111113 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1504998463, i1111113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                }
                                DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11463b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i12 = 54;
                    }
                    if (i8 != 0) {
                        function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11464b(Composer composer2, int i1111113) {
                                if ((i1111113 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1780043561, i1111113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                }
                                DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11464b((Composer) obj, ((Number) obj2).intValue());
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
                    ComposerKt.m15078S(809701813, i13, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:188)");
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
                composerMo14944y.mo14936q(255587712);
                if (z4) {
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(1982226759, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11465b(Composer composer2, int i1111113) {
                            if ((i1111113 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1982226759, i1111113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:198)");
                            }
                            Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                            int iMo11530e = datePickerState.mo11530e();
                            boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                            final DatePickerState datePickerState2 = datePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11466b(int i1111114) {
                                        datePickerState2.mo11529d(i1111114);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11466b(((DisplayMode) obj).getValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            DatePickerKt.m11440h(modifierM5390h, iMo11530e, (Function1) objMo14909L3, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11465b((Composer) obj, ((Number) obj2).intValue());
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
                m11433a(modifier2, function4, function11110, composableLambda114, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens114.m14121q(), composerMo14944y, 6), datePickerModalTokens114.m14119o(), ComposableLambdaKt.m16516e(-1840727866, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11467b(Composer composer2, int i1111115) {
                        if ((i1111115 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1840727866, i1111115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:211)");
                        }
                        Long lMo11533j = datePickerState.mo11533j();
                        long jM11531f = datePickerState.m11531f();
                        int iMo11530e = datePickerState.mo11530e();
                        boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                        final DatePickerState datePickerState2 = datePickerState;
                        Object objMo14909L3 = composer2.mo14909L();
                        if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$1$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11468b(Long l2) {
                                    datePickerState2.mo11532g(l2);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11468b((Long) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        Function1 function1 = (Function1) objMo14909L3;
                        boolean zMo14935p3 = composer2.mo14935p(datePickerState);
                        final DatePickerState datePickerState3 = datePickerState;
                        Object objMo14909L4 = composer2.mo14909L();
                        if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$2$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11469b(long j3) {
                                    datePickerState3.m11526a(j3);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11469b(((Number) obj).longValue());
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L4);
                        }
                        DatePickerKt.m11444l(lMo11533j, jM11531f, iMo11530e, function1, (Function1) objMo14909L4, calendarModel114, datePickerState.m11528c(), datePickerFormatter3, datePickerState.m11527b(), datePickerColorsM11400c, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11467b((Composer) obj, ((Number) obj2).intValue());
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
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11470b(Composer composer2, int i20) {
                        DatePickerKt.m11434b(datePickerState, modifier3, datePickerFormatter15, function11111, function5, z5, datePickerColorsM11400c, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11470b((Composer) obj, ((Number) obj2).intValue());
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
                            function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11463b(Composer composer2, int i1111115) {
                                    if ((i1111115 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1504998463, i1111115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                    }
                                    DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11463b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11464b(Composer composer2, int i1111115) {
                                    if ((i1111115 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1780043561, i1111115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                    }
                                    DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11464b((Composer) obj, ((Number) obj2).intValue());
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
                            function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11463b(Composer composer2, int i1111115) {
                                    if ((i1111115 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1504998463, i1111115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                    }
                                    DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11463b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11464b(Composer composer2, int i1111115) {
                                    if ((i1111115 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1780043561, i1111115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                    }
                                    DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11464b((Composer) obj, ((Number) obj2).intValue());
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
                        ComposerKt.m15078S(809701813, i13, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:188)");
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
                    composerMo14944y.mo14936q(255587712);
                    if (z4) {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(1982226759, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11465b(Composer composer2, int i1111115) {
                                if ((i1111115 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1982226759, i1111115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:198)");
                                }
                                Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                int iMo11530e = datePickerState.mo11530e();
                                boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                                final DatePickerState datePickerState2 = datePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11466b(int i1111116) {
                                            datePickerState2.mo11529d(i1111116);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11466b(((DisplayMode) obj).getValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                DatePickerKt.m11440h(modifierM5390h, iMo11530e, (Function1) objMo14909L3, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11465b((Composer) obj, ((Number) obj2).intValue());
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
                    m11433a(modifier2, function4, function11112, composableLambda115, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens115.m14121q(), composerMo14944y, 6), datePickerModalTokens115.m14119o(), ComposableLambdaKt.m16516e(-1840727866, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11467b(Composer composer2, int i1111117) {
                            if ((i1111117 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1840727866, i1111117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:211)");
                            }
                            Long lMo11533j = datePickerState.mo11533j();
                            long jM11531f = datePickerState.m11531f();
                            int iMo11530e = datePickerState.mo11530e();
                            boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                            final DatePickerState datePickerState2 = datePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11468b(Long l2) {
                                        datePickerState2.mo11532g(l2);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11468b((Long) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Function1 function1 = (Function1) objMo14909L3;
                            boolean zMo14935p3 = composer2.mo14935p(datePickerState);
                            final DatePickerState datePickerState3 = datePickerState;
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$2$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11469b(long j3) {
                                        datePickerState3.m11526a(j3);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11469b(((Number) obj).longValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            DatePickerKt.m11444l(lMo11533j, jM11531f, iMo11530e, function1, (Function1) objMo14909L4, calendarModel115, datePickerState.m11528c(), datePickerFormatter3, datePickerState.m11527b(), datePickerColorsM11400c, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11467b((Composer) obj, ((Number) obj2).intValue());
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
                            function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11463b(Composer composer2, int i1111117) {
                                    if ((i1111117 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1504998463, i1111117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                    }
                                    DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11463b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11464b(Composer composer2, int i1111117) {
                                    if ((i1111117 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1780043561, i1111117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                    }
                                    DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11464b((Composer) obj, ((Number) obj2).intValue());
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
                            function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11463b(Composer composer2, int i1111117) {
                                    if ((i1111117 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1504998463, i1111117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                    }
                                    DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11463b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            i12 = 54;
                        }
                        if (i8 != 0) {
                            function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11464b(Composer composer2, int i1111117) {
                                    if ((i1111117 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1780043561, i1111117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                    }
                                    DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11464b((Composer) obj, ((Number) obj2).intValue());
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
                        ComposerKt.m15078S(809701813, i13, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:188)");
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
                    composerMo14944y.mo14936q(255587712);
                    if (z4) {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(1982226759, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11465b(Composer composer2, int i1111117) {
                                if ((i1111117 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1982226759, i1111117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:198)");
                                }
                                Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                                int iMo11530e = datePickerState.mo11530e();
                                boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                                final DatePickerState datePickerState2 = datePickerState;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m11466b(int i1111118) {
                                            datePickerState2.mo11529d(i1111118);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m11466b(((DisplayMode) obj).getValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                DatePickerKt.m11440h(modifierM5390h, iMo11530e, (Function1) objMo14909L3, composer2, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11465b((Composer) obj, ((Number) obj2).intValue());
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
                    m11433a(modifier2, function4, function11113, composableLambda116, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens116.m14121q(), composerMo14944y, 6), datePickerModalTokens116.m14119o(), ComposableLambdaKt.m16516e(-1840727866, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11467b(Composer composer2, int i1111119) {
                            if ((i1111119 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1840727866, i1111119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:211)");
                            }
                            Long lMo11533j = datePickerState.mo11533j();
                            long jM11531f = datePickerState.m11531f();
                            int iMo11530e = datePickerState.mo11530e();
                            boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                            final DatePickerState datePickerState2 = datePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11468b(Long l2) {
                                        datePickerState2.mo11532g(l2);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11468b((Long) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Function1 function1 = (Function1) objMo14909L3;
                            boolean zMo14935p3 = composer2.mo14935p(datePickerState);
                            final DatePickerState datePickerState3 = datePickerState;
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$2$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11469b(long j3) {
                                        datePickerState3.m11526a(j3);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11469b(((Number) obj).longValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            DatePickerKt.m11444l(lMo11533j, jM11531f, iMo11530e, function1, (Function1) objMo14909L4, calendarModel116, datePickerState.m11528c(), datePickerFormatter3, datePickerState.m11527b(), datePickerColorsM11400c, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11467b((Composer) obj, ((Number) obj2).intValue());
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
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11470b(Composer composer2, int i20) {
                            DatePickerKt.m11434b(datePickerState, modifier3, datePickerFormatter16, function11114, function5, z5, datePickerColorsM11400c, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11470b((Composer) obj, ((Number) obj2).intValue());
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
                        function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11463b(Composer composer2, int i1111119) {
                                if ((i1111119 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1504998463, i1111119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                }
                                DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11463b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i12 = 54;
                    }
                    if (i8 != 0) {
                        function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11464b(Composer composer2, int i1111119) {
                                if ((i1111119 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1780043561, i1111119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                }
                                DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11464b((Composer) obj, ((Number) obj2).intValue());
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
                        function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11463b(Composer composer2, int i1111119) {
                                if ((i1111119 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1504998463, i1111119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                }
                                DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11463b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i12 = 54;
                    }
                    if (i8 != 0) {
                        function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11464b(Composer composer2, int i1111119) {
                                if ((i1111119 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1780043561, i1111119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                }
                                DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11464b((Composer) obj, ((Number) obj2).intValue());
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
                    ComposerKt.m15078S(809701813, i13, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:188)");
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
                composerMo14944y.mo14936q(255587712);
                if (z4) {
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(1982226759, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11465b(Composer composer2, int i1111119) {
                            if ((i1111119 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1982226759, i1111119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:198)");
                            }
                            Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                            int iMo11530e = datePickerState.mo11530e();
                            boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                            final DatePickerState datePickerState2 = datePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11466b(int i11111110) {
                                        datePickerState2.mo11529d(i11111110);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11466b(((DisplayMode) obj).getValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            DatePickerKt.m11440h(modifierM5390h, iMo11530e, (Function1) objMo14909L3, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11465b((Composer) obj, ((Number) obj2).intValue());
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
                m11433a(modifier2, function4, function11115, composableLambda117, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens117.m14121q(), composerMo14944y, 6), datePickerModalTokens117.m14119o(), ComposableLambdaKt.m16516e(-1840727866, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11467b(Composer composer2, int i11111111) {
                        if ((i11111111 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1840727866, i11111111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:211)");
                        }
                        Long lMo11533j = datePickerState.mo11533j();
                        long jM11531f = datePickerState.m11531f();
                        int iMo11530e = datePickerState.mo11530e();
                        boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                        final DatePickerState datePickerState2 = datePickerState;
                        Object objMo14909L3 = composer2.mo14909L();
                        if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$1$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11468b(Long l2) {
                                    datePickerState2.mo11532g(l2);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11468b((Long) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        Function1 function1 = (Function1) objMo14909L3;
                        boolean zMo14935p3 = composer2.mo14935p(datePickerState);
                        final DatePickerState datePickerState3 = datePickerState;
                        Object objMo14909L4 = composer2.mo14909L();
                        if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$2$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11469b(long j3) {
                                    datePickerState3.m11526a(j3);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11469b(((Number) obj).longValue());
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L4);
                        }
                        DatePickerKt.m11444l(lMo11533j, jM11531f, iMo11530e, function1, (Function1) objMo14909L4, calendarModel117, datePickerState.m11528c(), datePickerFormatter3, datePickerState.m11527b(), datePickerColorsM11400c, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11467b((Composer) obj, ((Number) obj2).intValue());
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
                        function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11463b(Composer composer2, int i11111111) {
                                if ((i11111111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1504998463, i11111111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                }
                                DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11463b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i12 = 54;
                    }
                    if (i8 != 0) {
                        function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11464b(Composer composer2, int i11111111) {
                                if ((i11111111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1780043561, i11111111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                }
                                DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11464b((Composer) obj, ((Number) obj2).intValue());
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
                        function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11463b(Composer composer2, int i11111111) {
                                if ((i11111111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1504998463, i11111111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                }
                                DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11463b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i12 = 54;
                    }
                    if (i8 != 0) {
                        function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11464b(Composer composer2, int i11111111) {
                                if ((i11111111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1780043561, i11111111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                }
                                DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11464b((Composer) obj, ((Number) obj2).intValue());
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
                    ComposerKt.m15078S(809701813, i13, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:188)");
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
                composerMo14944y.mo14936q(255587712);
                if (z4) {
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(1982226759, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11465b(Composer composer2, int i11111111) {
                            if ((i11111111 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1982226759, i11111111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:198)");
                            }
                            Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                            int iMo11530e = datePickerState.mo11530e();
                            boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                            final DatePickerState datePickerState2 = datePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11466b(int i11111112) {
                                        datePickerState2.mo11529d(i11111112);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11466b(((DisplayMode) obj).getValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            DatePickerKt.m11440h(modifierM5390h, iMo11530e, (Function1) objMo14909L3, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11465b((Composer) obj, ((Number) obj2).intValue());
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
                m11433a(modifier2, function4, function11116, composableLambda118, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens118.m14121q(), composerMo14944y, 6), datePickerModalTokens118.m14119o(), ComposableLambdaKt.m16516e(-1840727866, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11467b(Composer composer2, int i11111113) {
                        if ((i11111113 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1840727866, i11111113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:211)");
                        }
                        Long lMo11533j = datePickerState.mo11533j();
                        long jM11531f = datePickerState.m11531f();
                        int iMo11530e = datePickerState.mo11530e();
                        boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                        final DatePickerState datePickerState2 = datePickerState;
                        Object objMo14909L3 = composer2.mo14909L();
                        if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$1$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11468b(Long l2) {
                                    datePickerState2.mo11532g(l2);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11468b((Long) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        Function1 function1 = (Function1) objMo14909L3;
                        boolean zMo14935p3 = composer2.mo14935p(datePickerState);
                        final DatePickerState datePickerState3 = datePickerState;
                        Object objMo14909L4 = composer2.mo14909L();
                        if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$2$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11469b(long j3) {
                                    datePickerState3.m11526a(j3);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11469b(((Number) obj).longValue());
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L4);
                        }
                        DatePickerKt.m11444l(lMo11533j, jM11531f, iMo11530e, function1, (Function1) objMo14909L4, calendarModel118, datePickerState.m11528c(), datePickerFormatter3, datePickerState.m11527b(), datePickerColorsM11400c, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11467b((Composer) obj, ((Number) obj2).intValue());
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
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11470b(Composer composer2, int i20) {
                        DatePickerKt.m11434b(datePickerState, modifier3, datePickerFormatter17, function11117, function5, z5, datePickerColorsM11400c, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11470b((Composer) obj, ((Number) obj2).intValue());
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
                        function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11463b(Composer composer2, int i11111113) {
                                if ((i11111113 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1504998463, i11111113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                }
                                DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11463b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i12 = 54;
                    }
                    if (i8 != 0) {
                        function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11464b(Composer composer2, int i11111113) {
                                if ((i11111113 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1780043561, i11111113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                }
                                DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11464b((Composer) obj, ((Number) obj2).intValue());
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
                        function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11463b(Composer composer2, int i11111113) {
                                if ((i11111113 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1504998463, i11111113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                }
                                DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11463b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i12 = 54;
                    }
                    if (i8 != 0) {
                        function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11464b(Composer composer2, int i11111113) {
                                if ((i11111113 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1780043561, i11111113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                }
                                DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11464b((Composer) obj, ((Number) obj2).intValue());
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
                    ComposerKt.m15078S(809701813, i13, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:188)");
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
                composerMo14944y.mo14936q(255587712);
                if (z4) {
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(1982226759, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11465b(Composer composer2, int i11111113) {
                            if ((i11111113 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1982226759, i11111113, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:198)");
                            }
                            Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                            int iMo11530e = datePickerState.mo11530e();
                            boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                            final DatePickerState datePickerState2 = datePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11466b(int i11111114) {
                                        datePickerState2.mo11529d(i11111114);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11466b(((DisplayMode) obj).getValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            DatePickerKt.m11440h(modifierM5390h, iMo11530e, (Function1) objMo14909L3, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11465b((Composer) obj, ((Number) obj2).intValue());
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
                m11433a(modifier2, function4, function11118, composableLambda119, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens119.m14121q(), composerMo14944y, 6), datePickerModalTokens119.m14119o(), ComposableLambdaKt.m16516e(-1840727866, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11467b(Composer composer2, int i11111115) {
                        if ((i11111115 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1840727866, i11111115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:211)");
                        }
                        Long lMo11533j = datePickerState.mo11533j();
                        long jM11531f = datePickerState.m11531f();
                        int iMo11530e = datePickerState.mo11530e();
                        boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                        final DatePickerState datePickerState2 = datePickerState;
                        Object objMo14909L3 = composer2.mo14909L();
                        if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$1$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11468b(Long l2) {
                                    datePickerState2.mo11532g(l2);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11468b((Long) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        Function1 function1 = (Function1) objMo14909L3;
                        boolean zMo14935p3 = composer2.mo14935p(datePickerState);
                        final DatePickerState datePickerState3 = datePickerState;
                        Object objMo14909L4 = composer2.mo14909L();
                        if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$2$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11469b(long j3) {
                                    datePickerState3.m11526a(j3);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11469b(((Number) obj).longValue());
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L4);
                        }
                        DatePickerKt.m11444l(lMo11533j, jM11531f, iMo11530e, function1, (Function1) objMo14909L4, calendarModel119, datePickerState.m11528c(), datePickerFormatter3, datePickerState.m11527b(), datePickerColorsM11400c, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11467b((Composer) obj, ((Number) obj2).intValue());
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
                        function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11463b(Composer composer2, int i11111115) {
                                if ((i11111115 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1504998463, i11111115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                }
                                DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11463b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i12 = 54;
                    }
                    if (i8 != 0) {
                        function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11464b(Composer composer2, int i11111115) {
                                if ((i11111115 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1780043561, i11111115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                }
                                DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11464b((Composer) obj, ((Number) obj2).intValue());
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
                        function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11463b(Composer composer2, int i11111115) {
                                if ((i11111115 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1504998463, i11111115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                                }
                                DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11463b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        i12 = 54;
                    }
                    if (i8 != 0) {
                        function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11464b(Composer composer2, int i11111115) {
                                if ((i11111115 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1780043561, i11111115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                                }
                                DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11464b((Composer) obj, ((Number) obj2).intValue());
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
                    ComposerKt.m15078S(809701813, i13, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:188)");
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
                composerMo14944y.mo14936q(255587712);
                if (z4) {
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(1982226759, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11465b(Composer composer2, int i11111115) {
                            if ((i11111115 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1982226759, i11111115, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:198)");
                            }
                            Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                            int iMo11530e = datePickerState.mo11530e();
                            boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                            final DatePickerState datePickerState2 = datePickerState;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11466b(int i11111116) {
                                        datePickerState2.mo11529d(i11111116);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11466b(((DisplayMode) obj).getValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            DatePickerKt.m11440h(modifierM5390h, iMo11530e, (Function1) objMo14909L3, composer2, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11465b((Composer) obj, ((Number) obj2).intValue());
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
                m11433a(modifier2, function4, function11119, composableLambda1110, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens1110.m14121q(), composerMo14944y, 6), datePickerModalTokens1110.m14119o(), ComposableLambdaKt.m16516e(-1840727866, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11467b(Composer composer2, int i11111117) {
                        if ((i11111117 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1840727866, i11111117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:211)");
                        }
                        Long lMo11533j = datePickerState.mo11533j();
                        long jM11531f = datePickerState.m11531f();
                        int iMo11530e = datePickerState.mo11530e();
                        boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                        final DatePickerState datePickerState2 = datePickerState;
                        Object objMo14909L3 = composer2.mo14909L();
                        if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$1$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11468b(Long l2) {
                                    datePickerState2.mo11532g(l2);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11468b((Long) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        Function1 function1 = (Function1) objMo14909L3;
                        boolean zMo14935p3 = composer2.mo14935p(datePickerState);
                        final DatePickerState datePickerState3 = datePickerState;
                        Object objMo14909L4 = composer2.mo14909L();
                        if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$2$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11469b(long j3) {
                                    datePickerState3.m11526a(j3);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11469b(((Number) obj).longValue());
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L4);
                        }
                        DatePickerKt.m11444l(lMo11533j, jM11531f, iMo11530e, function1, (Function1) objMo14909L4, calendarModel1110, datePickerState.m11528c(), datePickerFormatter3, datePickerState.m11527b(), datePickerColorsM11400c, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11467b((Composer) obj, ((Number) obj2).intValue());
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
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11470b(Composer composer2, int i20) {
                        DatePickerKt.m11434b(datePickerState, modifier3, datePickerFormatter18, function111110, function5, z5, datePickerColorsM11400c, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11470b((Composer) obj, ((Number) obj2).intValue());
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
                    function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11463b(Composer composer2, int i11111117) {
                            if ((i11111117 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1504998463, i11111117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                            }
                            DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11463b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    i12 = 54;
                }
                if (i8 != 0) {
                    function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11464b(Composer composer2, int i11111117) {
                            if ((i11111117 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1780043561, i11111117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                            }
                            DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11464b((Composer) obj, ((Number) obj2).intValue());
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
                    function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11463b(Composer composer2, int i11111117) {
                            if ((i11111117 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1504998463, i11111117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                            }
                            DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11463b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    i12 = 54;
                }
                if (i8 != 0) {
                    function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11464b(Composer composer2, int i11111117) {
                            if ((i11111117 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1780043561, i11111117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                            }
                            DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11464b((Composer) obj, ((Number) obj2).intValue());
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
                ComposerKt.m15078S(809701813, i13, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:188)");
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
            composerMo14944y.mo14936q(255587712);
            if (z4) {
                composableLambdaM16516e = ComposableLambdaKt.m16516e(1982226759, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11465b(Composer composer2, int i11111117) {
                        if ((i11111117 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1982226759, i11111117, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:198)");
                        }
                        Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                        int iMo11530e = datePickerState.mo11530e();
                        boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                        final DatePickerState datePickerState2 = datePickerState;
                        Object objMo14909L3 = composer2.mo14909L();
                        if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4$1$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11466b(int i11111118) {
                                    datePickerState2.mo11529d(i11111118);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11466b(((DisplayMode) obj).getValue());
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        DatePickerKt.m11440h(modifierM5390h, iMo11530e, (Function1) objMo14909L3, composer2, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11465b((Composer) obj, ((Number) obj2).intValue());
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
            m11433a(modifier2, function4, function111111, composableLambda1111, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens1111.m14121q(), composerMo14944y, 6), datePickerModalTokens1111.m14119o(), ComposableLambdaKt.m16516e(-1840727866, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11467b(Composer composer2, int i11111119) {
                    if ((i11111119 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1840727866, i11111119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:211)");
                    }
                    Long lMo11533j = datePickerState.mo11533j();
                    long jM11531f = datePickerState.m11531f();
                    int iMo11530e = datePickerState.mo11530e();
                    boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                    final DatePickerState datePickerState2 = datePickerState;
                    Object objMo14909L3 = composer2.mo14909L();
                    if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                        objMo14909L3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$1$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11468b(Long l2) {
                                datePickerState2.mo11532g(l2);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m11468b((Long) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L3);
                    }
                    Function1 function1 = (Function1) objMo14909L3;
                    boolean zMo14935p3 = composer2.mo14935p(datePickerState);
                    final DatePickerState datePickerState3 = datePickerState;
                    Object objMo14909L4 = composer2.mo14909L();
                    if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                        objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$2$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11469b(long j3) {
                                datePickerState3.m11526a(j3);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m11469b(((Number) obj).longValue());
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L4);
                    }
                    DatePickerKt.m11444l(lMo11533j, jM11531f, iMo11530e, function1, (Function1) objMo14909L4, calendarModel1111, datePickerState.m11528c(), datePickerFormatter3, datePickerState.m11527b(), datePickerColorsM11400c, composer2, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11467b((Composer) obj, ((Number) obj2).intValue());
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
                    function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11463b(Composer composer2, int i11111119) {
                            if ((i11111119 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1504998463, i11111119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                            }
                            DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11463b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    i12 = 54;
                }
                if (i8 != 0) {
                    function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11464b(Composer composer2, int i11111119) {
                            if ((i11111119 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1780043561, i11111119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                            }
                            DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11464b((Composer) obj, ((Number) obj2).intValue());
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
                    function2M16516e = ComposableLambdaKt.m16516e(-1504998463, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$2
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11463b(Composer composer2, int i11111119) {
                            if ((i11111119 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1504998463, i11111119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
                            }
                            DatePickerDefaults.f17179a.m11399b(datePickerState.mo11530e(), PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17232e), composer2, 432, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11463b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    i12 = 54;
                }
                if (i8 != 0) {
                    function2M16516e2 = ComposableLambdaKt.m16516e(-1780043561, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11464b(Composer composer2, int i11111119) {
                            if ((i11111119 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1780043561, i11111119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:179)");
                            }
                            DatePickerDefaults.f17179a.m11398a(datePickerState.mo11533j(), datePickerState.mo11530e(), datePickerFormatter3, PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.f17233f), composer2, 27648, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11464b((Composer) obj, ((Number) obj2).intValue());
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
                ComposerKt.m15078S(809701813, i13, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:188)");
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
            composerMo14944y.mo14936q(255587712);
            if (z4) {
                composableLambdaM16516e = ComposableLambdaKt.m16516e(1982226759, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11465b(Composer composer2, int i11111119) {
                        if ((i11111119 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1982226759, i11111119, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:198)");
                        }
                        Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, DatePickerKt.m11429H());
                        int iMo11530e = datePickerState.mo11530e();
                        boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                        final DatePickerState datePickerState2 = datePickerState;
                        Object objMo14909L3 = composer2.mo14909L();
                        if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function1<DisplayMode, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$4$1$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11466b(int i111111110) {
                                    datePickerState2.mo11529d(i111111110);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m11466b(((DisplayMode) obj).getValue());
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L3);
                        }
                        DatePickerKt.m11440h(modifierM5390h, iMo11530e, (Function1) objMo14909L3, composer2, 6);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11465b((Composer) obj, ((Number) obj2).intValue());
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
            m11433a(modifier2, function4, function111112, composableLambda1112, datePickerColorsM11400c, TypographyKt.m13460c(datePickerModalTokens1112.m14121q(), composerMo14944y, 6), datePickerModalTokens1112.m14119o(), ComposableLambdaKt.m16516e(-1840727866, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11467b(Composer composer2, int i111111111) {
                    if ((i111111111 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1840727866, i111111111, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:211)");
                    }
                    Long lMo11533j = datePickerState.mo11533j();
                    long jM11531f = datePickerState.m11531f();
                    int iMo11530e = datePickerState.mo11530e();
                    boolean zMo14935p2 = composer2.mo14935p(datePickerState);
                    final DatePickerState datePickerState2 = datePickerState;
                    Object objMo14909L3 = composer2.mo14909L();
                    if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                        objMo14909L3 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$1$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11468b(Long l2) {
                                datePickerState2.mo11532g(l2);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m11468b((Long) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L3);
                    }
                    Function1 function1 = (Function1) objMo14909L3;
                    boolean zMo14935p3 = composer2.mo14935p(datePickerState);
                    final DatePickerState datePickerState3 = datePickerState;
                    Object objMo14909L4 = composer2.mo14909L();
                    if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                        objMo14909L4 = new Function1<Long, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$5$2$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11469b(long j3) {
                                datePickerState3.m11526a(j3);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m11469b(((Number) obj).longValue());
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L4);
                    }
                    DatePickerKt.m11444l(lMo11533j, jM11531f, iMo11530e, function1, (Function1) objMo14909L4, calendarModel1112, datePickerState.m11528c(), datePickerFormatter3, datePickerState.m11527b(), datePickerColorsM11400c, composer2, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11467b((Composer) obj, ((Number) obj2).intValue());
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
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePicker$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11470b(Composer composer2, int i20) {
                    DatePickerKt.m11434b(datePickerState, modifier3, datePickerFormatter19, function111113, function5, z5, datePickerColorsM11400c, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11470b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m11435c(final Long l2, final long j3, final Function1 function1, final Function1 function2, final CalendarModel calendarModel, final IntRange intRange, final DatePickerFormatter datePickerFormatter, final SelectableDates selectableDates, final DatePickerColors datePickerColors, Composer composer, final int i3) {
        int i4;
        Composer composer2;
        Composer composerMo14944y = composer.mo14944y(-434467002);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(l2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14941v(j3) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14911N(function1) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerMo14944y.mo14911N(function2) ? C13781a.f101803n : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerMo14944y.mo14911N(calendarModel) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i3) == 0) {
            i4 |= composerMo14944y.mo14911N(intRange) ? 131072 : 65536;
        }
        if ((1572864 & i3) == 0) {
            i4 |= (2097152 & i3) == 0 ? composerMo14944y.mo14935p(datePickerFormatter) : composerMo14944y.mo14911N(datePickerFormatter) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((12582912 & i3) == 0) {
            i4 |= composerMo14944y.mo14935p(selectableDates) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i4 |= composerMo14944y.mo14935p(datePickerColors) ? 67108864 : 33554432;
        }
        if ((i4 & 38347923) == 38347922 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            composer2 = composerMo14944y;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-434467002, i4, -1, "androidx.compose.material3.DatePickerContent (DatePicker.kt:1485)");
            }
            final CalendarMonth calendarMonthMo13741g = calendarModel.mo13741g(j3);
            final LazyListState lazyListStateM5895c = LazyListStateKt.m5895c(calendarMonthMo13741g.m13762g(intRange), 0, composerMo14944y, 0, 2);
            Object objMo14909L = composerMo14944y.mo14909L();
            Composer.Companion companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller);
                objMo14909L = compositionScopedCoroutineScopeCanceller;
            }
            final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
            int i5 = i4;
            composer2 = composerMo14944y;
            final MutableState mutableState = (MutableState) RememberSaveableKt.m16555e(new Object[0], null, null, new Function0<MutableState<Boolean>>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$yearPickerVisible$2
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final MutableState invoke() {
                    return SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, null, 2, null);
                }
            }, composerMo14944y, 3072, 6);
            Locale localeM10987a = CalendarLocale_androidKt.m10987a(composer2, 0);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Arrangement arrangement = Arrangement.f7231a;
            Arrangement.Vertical verticalM5027h = arrangement.m5027h();
            Alignment.Companion companion3 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion3.m16919k(), composer2, 0);
            int iM14891a = ComposablesKt.m14891a(composer2, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion2);
            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion4.m19969a();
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
            Updater.m15877e(composerM15873a, measurePolicyM5098a, companion4.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion4.m19973e());
            Function2 function2M19970b = companion4.m19970b();
            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion4.m19972d());
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
            float f3 = f17230c;
            Modifier modifierM5393k = PaddingKt.m5393k(companion2, f3, 0.0f, 2, null);
            boolean zMo4233c = lazyListStateM5895c.mo4233c();
            boolean zMo4234d = lazyListStateM5895c.mo4234d();
            boolean zM11436d = m11436d(mutableState);
            String strMo11420a = datePickerFormatter.mo11420a(Long.valueOf(j3), localeM10987a);
            if (strMo11420a == null) {
                strMo11420a = "-";
            }
            String str = strMo11420a;
            boolean zMo14911N = composer2.mo14911N(coroutineScope) | composer2.mo14935p(lazyListStateM5895c);
            Object objMo14909L2 = composer2.mo14909L();
            if (zMo14911N || objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$1$1

                    /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$DatePickerContent$1$1$1$1 */
                    /* JADX INFO: loaded from: classes4.dex */
                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                    @DebugMetadata(m151440c = "androidx.compose.material3.DatePickerKt$DatePickerContent$1$1$1$1", m151441f = "DatePicker.kt", m151442l = {1507}, m151443m = "invokeSuspend")
                    static final class C11671 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                        /* JADX INFO: renamed from: l */
                        int f17274l;

                        /* JADX INFO: renamed from: m */
                        final /* synthetic */ LazyListState f17275m;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        C11671(LazyListState lazyListState, Continuation continuation) {
                            super(2, continuation);
                            this.f17275m = lazyListState;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new C11671(this.f17275m, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                            return ((C11671) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            Object objF = IntrinsicsKt.m151432f();
                            int i3 = this.f17274l;
                            try {
                                if (i3 == 0) {
                                    ResultKt.m150695b(obj);
                                    LazyListState lazyListState = this.f17275m;
                                    int iM5874r = lazyListState.m5874r() + 1;
                                    this.f17274l = 1;
                                    if (LazyListState.m5856l(lazyListState, iM5874r, 0, this, 2, null) == objF) {
                                        return objF;
                                    }
                                } else {
                                    if (i3 != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    ResultKt.m150695b(obj);
                                }
                            } catch (IllegalArgumentException unused) {
                            }
                            return Unit.f175455a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168199invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168199invoke() {
                        BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C11671(lazyListStateM5895c, null), 3, null);
                    }
                };
                composer2.mo14902E(objMo14909L2);
            }
            Function0 function0 = (Function0) objMo14909L2;
            boolean zMo14911N2 = composer2.mo14911N(coroutineScope) | composer2.mo14935p(lazyListStateM5895c);
            Object objMo14909L3 = composer2.mo14909L();
            if (zMo14911N2 || objMo14909L3 == companion.m14946a()) {
                objMo14909L3 = new Function0<Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$2$1

                    /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$DatePickerContent$1$2$1$1 */
                    /* JADX INFO: loaded from: classes.dex */
                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                    @DebugMetadata(m151440c = "androidx.compose.material3.DatePickerKt$DatePickerContent$1$2$1$1", m151441f = "DatePicker.kt", m151442l = {1519}, m151443m = "invokeSuspend")
                    static final class C11681 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                        /* JADX INFO: renamed from: l */
                        int f17278l;

                        /* JADX INFO: renamed from: m */
                        final /* synthetic */ LazyListState f17279m;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        C11681(LazyListState lazyListState, Continuation continuation) {
                            super(2, continuation);
                            this.f17279m = lazyListState;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new C11681(this.f17279m, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                            return ((C11681) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            Object objF = IntrinsicsKt.m151432f();
                            int i3 = this.f17278l;
                            try {
                                if (i3 == 0) {
                                    ResultKt.m150695b(obj);
                                    LazyListState lazyListState = this.f17279m;
                                    int iM5874r = lazyListState.m5874r() - 1;
                                    this.f17278l = 1;
                                    if (LazyListState.m5856l(lazyListState, iM5874r, 0, this, 2, null) == objF) {
                                        return objF;
                                    }
                                } else {
                                    if (i3 != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    ResultKt.m150695b(obj);
                                }
                            } catch (IllegalArgumentException unused) {
                            }
                            return Unit.f175455a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168200invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168200invoke() {
                        BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C11681(lazyListStateM5895c, null), 3, null);
                    }
                };
                composer2.mo14902E(objMo14909L3);
            }
            Function0 function3 = (Function0) objMo14909L3;
            boolean zMo14935p = composer2.mo14935p(mutableState);
            Object objMo14909L4 = composer2.mo14909L();
            if (zMo14935p || objMo14909L4 == companion.m14946a()) {
                objMo14909L4 = new Function0<Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$3$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168201invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168201invoke() {
                        MutableState mutableState2 = mutableState;
                        DatePickerKt.m11437e(mutableState2, !DatePickerKt.m11436d(mutableState2));
                    }
                };
                composer2.mo14902E(objMo14909L4);
            }
            int i6 = i5 & 234881024;
            m11443k(modifierM5393k, zMo4233c, zMo4234d, zM11436d, str, function0, function3, (Function0) objMo14909L4, datePickerColors, composer2, i6 | 6);
            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion3.m16923o(), false);
            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
            CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, companion2);
            Function0 function0M19969a2 = companion4.m19969a();
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composer2.mo14928i();
            if (composer2.getInserting()) {
                composer2.mo14915R(function0M19969a2);
            } else {
                composer2.mo14924e();
            }
            Composer composerM15873a2 = Updater.m15873a(composer2);
            Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion4.m19971c());
            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion4.m19973e());
            Function2 function2M19970b2 = companion4.m19970b();
            if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            }
            Updater.m15877e(composerM15873a2, modifierM16934e2, companion4.m19972d());
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
            Modifier modifierM5393k2 = PaddingKt.m5393k(companion2, f3, 0.0f, 2, null);
            MeasurePolicy measurePolicyM5098a2 = ColumnKt.m5098a(arrangement.m5027h(), companion3.m16919k(), composer2, 0);
            int iM14891a3 = ComposablesKt.m14891a(composer2, 0);
            CompositionLocalMap compositionLocalMapMo14923d3 = composer2.mo14923d();
            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer2, modifierM5393k2);
            Function0 function0M19969a3 = companion4.m19969a();
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composer2.mo14928i();
            if (composer2.getInserting()) {
                composer2.mo14915R(function0M19969a3);
            } else {
                composer2.mo14924e();
            }
            Composer composerM15873a3 = Updater.m15873a(composer2);
            Updater.m15877e(composerM15873a3, measurePolicyM5098a2, companion4.m19971c());
            Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion4.m19973e());
            Function2 function2M19970b3 = companion4.m19970b();
            if (composerM15873a3.getInserting() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
            }
            Updater.m15877e(composerM15873a3, modifierM16934e3, companion4.m19972d());
            m11445m(datePickerColors, calendarModel, composer2, ((i5 >> 24) & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
            m11441i(lazyListStateM5895c, l2, function1, function2, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, composer2, ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896) | (i5 & 7168) | (57344 & i5) | (458752 & i5) | (3670016 & i5) | (29360128 & i5) | i6);
            composer2.mo14926g();
            AnimatedVisibilityKt.m2757j(m11436d(mutableState), ClipKt.m17132b(companion2), EnterExitTransitionKt.m2865m(null, null, false, null, 15, null).m2935c(EnterExitTransitionKt.m2867o(null, 0.6f, 1, null)), EnterExitTransitionKt.m2877y(null, null, false, null, 15, null).m2939c(EnterExitTransitionKt.m2869q(null, 0.0f, 3, null)), null, ComposableLambdaKt.m16516e(1193716082, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX INFO: renamed from: b */
                public final void m11471b(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i7) {
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1193716082, i7, -1, "androidx.compose.material3.DatePickerContent.<anonymous>.<anonymous>.<anonymous> (DatePicker.kt:1556)");
                    }
                    Strings.Companion companion5 = Strings.INSTANCE;
                    final String strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19598B), composer3, 0);
                    Modifier.Companion companion6 = Modifier.INSTANCE;
                    boolean zMo14935p2 = composer3.mo14935p(strM13855a);
                    Object objMo14909L5 = composer3.mo14909L();
                    if (zMo14935p2 || objMo14909L5 == Composer.INSTANCE.m14946a()) {
                        objMo14909L5 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11472b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21891i0(semanticsPropertyReceiver, strM13855a);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m11472b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer3.mo14902E(objMo14909L5);
                    }
                    Modifier modifierM21748d = SemanticsModifierKt.m21748d(companion6, false, (Function1) objMo14909L5, 1, null);
                    long j4 = j3;
                    final MutableState mutableState2 = mutableState;
                    final CoroutineScope coroutineScope2 = coroutineScope;
                    final LazyListState lazyListState = lazyListStateM5895c;
                    final IntRange intRange2 = intRange;
                    final CalendarMonth calendarMonth = calendarMonthMo13741g;
                    SelectableDates selectableDates2 = selectableDates;
                    CalendarModel calendarModel2 = calendarModel;
                    DatePickerColors datePickerColors2 = datePickerColors;
                    MeasurePolicy measurePolicyM5098a3 = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer3, 0);
                    int iM14891a4 = ComposablesKt.m14891a(composer3, 0);
                    CompositionLocalMap compositionLocalMapMo14923d4 = composer3.mo14923d();
                    Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composer3, modifierM21748d);
                    ComposeUiNode.Companion companion7 = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a4 = companion7.m19969a();
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer3.mo14928i();
                    if (composer3.getInserting()) {
                        composer3.mo14915R(function0M19969a4);
                    } else {
                        composer3.mo14924e();
                    }
                    Composer composerM15873a4 = Updater.m15873a(composer3);
                    Updater.m15877e(composerM15873a4, measurePolicyM5098a3, companion7.m19971c());
                    Updater.m15877e(composerM15873a4, compositionLocalMapMo14923d4, companion7.m19973e());
                    Function2 function2M19970b4 = companion7.m19970b();
                    if (composerM15873a4.getInserting() || !Intrinsics.m151739e(composerM15873a4.mo14909L(), Integer.valueOf(iM14891a4))) {
                        composerM15873a4.mo14902E(Integer.valueOf(iM14891a4));
                        composerM15873a4.mo14922c(Integer.valueOf(iM14891a4), function2M19970b4);
                    }
                    Updater.m15877e(composerM15873a4, modifierM16934e4, companion7.m19972d());
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.f7322a;
                    Modifier modifierM5393k3 = PaddingKt.m5393k(SizeKt.m5466l(companion6, C1840Dp.m23553h(C1840Dp.m23553h(DatePickerKt.m11430I() * 7) - DividerDefaults.f17764a.m11635b())), DatePickerKt.m11428G(), 0.0f, 2, null);
                    boolean zMo14935p3 = composer3.mo14935p(mutableState2) | composer3.mo14911N(coroutineScope2) | composer3.mo14935p(lazyListState) | composer3.mo14911N(intRange2) | composer3.mo14935p(calendarMonth);
                    Object objMo14909L6 = composer3.mo14909L();
                    if (zMo14935p3 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
                        objMo14909L6 = new Function1<Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2$2$1$1

                            /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2$2$1$1$1 */
                            /* JADX INFO: loaded from: classes5.dex */
                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                            @DebugMetadata(m151440c = "androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2$2$1$1$1", m151441f = "DatePicker.kt", m151442l = {1577}, m151443m = "invokeSuspend")
                            static final class C11691 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                /* JADX INFO: renamed from: l */
                                int f17296l;

                                /* JADX INFO: renamed from: m */
                                final /* synthetic */ LazyListState f17297m;

                                /* JADX INFO: renamed from: n */
                                final /* synthetic */ int f17298n;

                                /* JADX INFO: renamed from: o */
                                final /* synthetic */ IntRange f17299o;

                                /* JADX INFO: renamed from: p */
                                final /* synthetic */ CalendarMonth f17300p;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                C11691(LazyListState lazyListState, int i3, IntRange intRange, CalendarMonth calendarMonth, Continuation continuation) {
                                    super(2, continuation);
                                    this.f17297m = lazyListState;
                                    this.f17298n = i3;
                                    this.f17299o = intRange;
                                    this.f17300p = calendarMonth;
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Continuation create(Object obj, Continuation continuation) {
                                    return new C11691(this.f17297m, this.f17298n, this.f17299o, this.f17300p, continuation);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                    return ((C11691) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    Object objF = IntrinsicsKt.m151432f();
                                    int i3 = this.f17296l;
                                    if (i3 == 0) {
                                        ResultKt.m150695b(obj);
                                        LazyListState lazyListState = this.f17297m;
                                        int first = (((this.f17298n - this.f17299o.getFirst()) * 12) + this.f17300p.getMonth()) - 1;
                                        this.f17296l = 1;
                                        if (LazyListState.m5847K(lazyListState, first, 0, this, 2, null) == objF) {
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
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11473b(int i8) {
                                MutableState mutableState3 = mutableState2;
                                DatePickerKt.m11437e(mutableState3, !DatePickerKt.m11436d(mutableState3));
                                BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new C11691(lazyListState, i8, intRange2, calendarMonth, null), 3, null);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m11473b(((Number) obj).intValue());
                                return Unit.f175455a;
                            }
                        };
                        composer3.mo14902E(objMo14909L6);
                    }
                    DatePickerKt.m11447o(modifierM5393k3, j4, (Function1) objMo14909L6, selectableDates2, calendarModel2, intRange2, r17, composer3, 6);
                    DividerKt.m11637b(null, 0.0f, datePickerColors2.getDividerColor(), composer3, 0, 3);
                    composer3.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    m11471b((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            }, composer2, 54), composer2, 200112, 16);
            composer2.mo14926g();
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11474b(Composer composer3, int i7) {
                    DatePickerKt.m11435c(l2, j3, function1, function2, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, composer3, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11474b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final boolean m11436d(MutableState mutableState) {
        return ((Boolean) mutableState.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m11437e(MutableState mutableState, boolean z2) {
        mutableState.setValue(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: f */
    public static final void m11438f(final Modifier modifier, final Function2 function2, final long j3, final long j4, final float f3, final Function2 function3, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(-996037719);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14911N(function2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14941v(j3) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerMo14944y.mo14941v(j4) ? C13781a.f101803n : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerMo14944y.mo14939t(f3) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i3) == 0) {
            i4 |= composerMo14944y.mo14911N(function3) ? 131072 : 65536;
        }
        if ((74899 & i4) == 74898 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-996037719, i4, -1, "androidx.compose.material3.DatePickerHeader (DatePicker.kt:1601)");
            }
            Modifier modifierMo2732j0 = SizeKt.m5462h(modifier, 0.0f, 1, null).mo2732j0(function2 != null ? SizeKt.m5456b(Modifier.INSTANCE, 0.0f, f3, 1, null) : Modifier.INSTANCE);
            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5024e(), Alignment.INSTANCE.m16919k(), composerMo14944y, 6);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierMo2732j0);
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
            composerMo14944y.mo14936q(594298678);
            if (function2 != null) {
                ProvideContentColorTextStyleKt.m13848a(j3, TypographyKt.m13460c(DatePickerModalTokens.f22940a.m14123s(), composerMo14944y, 6), ComposableLambdaKt.m16516e(1936268514, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerHeader$1$1
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11476b(Composer composer2, int i5) {
                        if ((i5 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1936268514, i5, -1, "androidx.compose.material3.DatePickerHeader.<anonymous>.<anonymous> (DatePicker.kt:1616)");
                        }
                        Alignment alignmentM16912d = Alignment.INSTANCE.m16912d();
                        Function2 function4 = function2;
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(alignmentM16912d, false);
                        int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, companion2);
                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a2 = companion3.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a2);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a2 = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion3.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                        Function2 function2M19970b2 = companion3.m19970b();
                        if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        function4.invoke(composer2, 0);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11476b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i4 >> 6) & 14) | 384);
            }
            composerMo14944y.mo14933n();
            CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(j4)), function3, composerMo14944y, ProvidedValue.f24868i | ((i4 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerHeader$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11477b(Composer composer2, int i5) {
                    DatePickerKt.m11438f(modifier, function2, j3, j4, f3, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11477b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m11439g(final Modifier modifier, final boolean z2, final Function0 function0, final boolean z3, final boolean z4, final boolean z5, final boolean z6, final String str, final DatePickerColors datePickerColors, final Function2 function2, Composer composer, final int i3) {
        int i4;
        Composer composer2;
        Composer composerMo14944y = composer.mo14944y(-1434777861);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14938s(z2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14911N(function0) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerMo14944y.mo14938s(z3) ? C13781a.f101803n : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerMo14944y.mo14938s(z4) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i3) == 0) {
            i4 |= composerMo14944y.mo14938s(z5) ? 131072 : 65536;
        }
        if ((1572864 & i3) == 0) {
            i4 |= composerMo14944y.mo14938s(z6) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((12582912 & i3) == 0) {
            i4 |= composerMo14944y.mo14935p(str) ? 8388608 : 4194304;
        }
        if ((100663296 & i3) == 0) {
            i4 |= composerMo14944y.mo14935p(datePickerColors) ? 67108864 : 33554432;
        }
        if ((805306368 & i3) == 0) {
            i4 |= composerMo14944y.mo14911N(function2) ? DriveFile.MODE_WRITE_ONLY : DriveFile.MODE_READ_ONLY;
        }
        int i5 = i4;
        if ((306783379 & i5) == 306783378 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            composer2 = composerMo14944y;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1434777861, i5, -1, "androidx.compose.material3.Day (DatePicker.kt:1921)");
            }
            boolean z7 = (29360128 & i5) == 8388608;
            Object objMo14909L = composerMo14944y.mo14909L();
            if (z7 || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DatePickerKt$Day$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11478b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21913t0(semanticsPropertyReceiver, new AnnotatedString(str, null, null, 6, null));
                        SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21694a());
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m11478b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            Modifier modifierM21747c = SemanticsModifierKt.m21747c(modifier, true, (Function1) objMo14909L);
            DatePickerModalTokens datePickerModalTokens = DatePickerModalTokens.f22940a;
            int i6 = i5 >> 3;
            int i7 = i5 >> 15;
            int i8 = i5 >> 12;
            composer2 = composerMo14944y;
            SurfaceKt.m12941b(z2, function0, modifierM21747c, z4, ShapesKt.m12687e(datePickerModalTokens.m14109e(), composerMo14944y, 6), ((Color) datePickerColors.m11382a(z2, z4, z3, composerMo14944y, (i7 & 7168) | (i6 & 14) | ((i5 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i6 & 896)).getValue()).getValue(), ((Color) datePickerColors.m11383b(z5, z2, z6, z4, composerMo14944y, (i7 & 14) | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i8 & 896) | (i6 & 7168) | (i8 & 57344)).getValue()).getValue(), 0.0f, 0.0f, (!z5 || z2) ? null : BorderStrokeKt.m3936a(datePickerModalTokens.m14116l(), datePickerColors.getTodayDateBorderColor()), null, ComposableLambdaKt.m16516e(-2031780827, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$Day$2
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11479b(Composer composer3, int i9) {
                    if ((i9 & 3) == 2 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-2031780827, i9, -1, "androidx.compose.material3.Day.<anonymous> (DatePicker.kt:1960)");
                    }
                    Modifier.Companion companion = Modifier.INSTANCE;
                    DatePickerModalTokens datePickerModalTokens2 = DatePickerModalTokens.f22940a;
                    Modifier modifierM5470p = SizeKt.m5470p(companion, datePickerModalTokens2.m14114j(), datePickerModalTokens2.m14113i());
                    Alignment alignmentM16913e = Alignment.INSTANCE.m16913e();
                    Function2 function3 = function2;
                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(alignmentM16913e, false);
                    int iM14891a = ComposablesKt.m14891a(composer3, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer3.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer3, modifierM5470p);
                    ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a = companion2.m19969a();
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer3.mo14928i();
                    if (composer3.getInserting()) {
                        composer3.mo14915R(function0M19969a);
                    } else {
                        composer3.mo14924e();
                    }
                    Composer composerM15873a = Updater.m15873a(composer3);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                    Function2 function2M19970b = companion2.m19970b();
                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                    function3.invoke(composer3, 0);
                    composer3.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11479b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composer2, i6 & 7294, 48, 1408);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$Day$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11480b(Composer composer3, int i9) {
                    DatePickerKt.m11439g(modifier, z2, function0, z3, z4, z5, z6, str, datePickerColors, function2, composer3, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11480b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m11440h(final Modifier modifier, final int i3, final Function1 function1, Composer composer, final int i4) {
        int i5;
        boolean z2;
        Composer composerMo14944y = composer.mo14944y(1393846115);
        if ((i4 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= composerMo14944y.mo14940u(i3) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= composerMo14944y.mo14911N(function1) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1393846115, i5, -1, "androidx.compose.material3.DisplayModeToggleButton (DatePicker.kt:1355)");
            }
            if (DisplayMode.m11628f(i3, DisplayMode.INSTANCE.m11633b())) {
                composerMo14944y.mo14936q(-411460444);
                z2 = (i5 & 896) == 256;
                Object objMo14909L = composerMo14944y.mo14909L();
                if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
                    objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.DatePickerKt$DisplayModeToggleButton$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168202invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168202invoke() {
                            function1.invoke(DisplayMode.m11625c(DisplayMode.INSTANCE.m11632a()));
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                IconButtonKt.m11864e((Function0) objMo14909L, modifier, false, null, null, ComposableSingletons$DatePickerKt.f17023a.m11298a(), composerMo14944y, ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 196608, 28);
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(-411178437);
                z2 = (i5 & 896) == 256;
                Object objMo14909L2 = composerMo14944y.mo14909L();
                if (z2 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                    objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.material3.DatePickerKt$DisplayModeToggleButton$2$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168203invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168203invoke() {
                            function1.invoke(DisplayMode.m11625c(DisplayMode.INSTANCE.m11633b()));
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                IconButtonKt.m11864e((Function0) objMo14909L2, modifier, false, null, null, ComposableSingletons$DatePickerKt.f17023a.m11299b(), composerMo14944y, ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 196608, 28);
                composerMo14944y.mo14933n();
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DisplayModeToggleButton$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11481b(Composer composer2, int i6) {
                    DatePickerKt.m11440h(modifier, i3, function1, composer2, RecomposeScopeImplKt.m15433a(i4 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11481b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m11441i(final LazyListState lazyListState, final Long l2, final Function1 function1, final Function1 function2, final CalendarModel calendarModel, final IntRange intRange, final DatePickerFormatter datePickerFormatter, final SelectableDates selectableDates, final DatePickerColors datePickerColors, Composer composer, final int i3) {
        int i4;
        Composer composer2;
        Composer composerMo14944y = composer.mo14944y(-1994757941);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(lazyListState) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14935p(l2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14911N(function1) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerMo14944y.mo14911N(function2) ? C13781a.f101803n : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerMo14944y.mo14911N(calendarModel) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i3) == 0) {
            i4 |= composerMo14944y.mo14911N(intRange) ? 131072 : 65536;
        }
        if ((1572864 & i3) == 0) {
            i4 |= (2097152 & i3) == 0 ? composerMo14944y.mo14935p(datePickerFormatter) : composerMo14944y.mo14911N(datePickerFormatter) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((12582912 & i3) == 0) {
            i4 |= composerMo14944y.mo14935p(selectableDates) ? 8388608 : 4194304;
        }
        if ((100663296 & i3) == 0) {
            i4 |= composerMo14944y.mo14935p(datePickerColors) ? 67108864 : 33554432;
        }
        int i5 = i4;
        if ((38347923 & i5) == 38347922 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            composer2 = composerMo14944y;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1994757941, i5, -1, "androidx.compose.material3.HorizontalMonthsList (DatePicker.kt:1636)");
            }
            final CalendarDate calendarDateMo13743i = calendarModel.mo13743i();
            boolean zMo14935p = composerMo14944y.mo14935p(intRange);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = calendarModel.mo13740f(intRange.getFirst(), 1);
                composerMo14944y.mo14902E(objMo14909L);
            }
            final CalendarMonth calendarMonth = (CalendarMonth) objMo14909L;
            composer2 = composerMo14944y;
            TextKt.m13177a(TypographyKt.m13460c(DatePickerModalTokens.f22940a.m14110f(), composerMo14944y, 6), ComposableLambdaKt.m16516e(1504086906, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$HorizontalMonthsList$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
                    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v13 ??, still in use, count: 1, list:
                      (r1v13 ?? I:java.lang.Object) from 0x00ae: INVOKE (r22v0 ?? I:androidx.compose.runtime.Composer), (r1v13 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.E(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
                    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
                    	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
                    	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
                    	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
                    */
                /* JADX INFO: renamed from: b */
                public final void m11482b(
                /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
                    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v13 ??, still in use, count: 1, list:
                      (r1v13 ?? I:java.lang.Object) from 0x00ae: INVOKE (r22v0 ?? I:androidx.compose.runtime.Composer), (r1v13 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.E(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
                    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
                    	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
                    	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
                    */
                /*  JADX ERROR: Method generation error
                    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r22v0 ??
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
                    	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                    	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:845)
                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                    	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                    	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                    	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                    	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
                    */

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11482b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composer2, 54), composer2, 48);
            int i6 = i5 & 14;
            boolean zMo14911N = (i6 == 4) | ((i5 & 7168) == 2048) | composer2.mo14911N(calendarModel) | composer2.mo14911N(intRange);
            Object objMo14909L2 = composer2.mo14909L();
            if (zMo14911N || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                DatePickerKt$HorizontalMonthsList$2$1 datePickerKt$HorizontalMonthsList$2$1 = new DatePickerKt$HorizontalMonthsList$2$1(lazyListState, function2, calendarModel, intRange, null);
                composer2.mo14902E(datePickerKt$HorizontalMonthsList$2$1);
                objMo14909L2 = datePickerKt$HorizontalMonthsList$2$1;
            }
            EffectsKt.m15220e(lazyListState, (Function2) objMo14909L2, composer2, i6);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$HorizontalMonthsList$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11488b(Composer composer3, int i7) {
                    DatePickerKt.m11441i(lazyListState, l2, function1, function2, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, composer3, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11488b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:168:0x031a  */
    /* JADX WARN: Code duplicated, block: B:212:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:213:0x03e9  */
    /* JADX WARN: Instruction removed from duplicated block: B:212:0x03d4, please report this as an issue */
    /* JADX INFO: renamed from: j */
    public static final void m11442j(final CalendarMonth calendarMonth, final Function1 function1, final long j3, final Long l2, final Long l3, final SelectedRangeInfo selectedRangeInfo, final DatePickerFormatter datePickerFormatter, final SelectableDates selectableDates, final DatePickerColors datePickerColors, Composer composer, final int i3) {
        int i4;
        Modifier modifierM17140d;
        Composer composer2;
        Locale locale;
        Composer composer3;
        boolean zBooleanValue;
        Locale locale2;
        String str;
        boolean z2;
        Object objM15856e;
        long j4 = j3;
        Object obj = l2;
        Object obj2 = l3;
        final SelectedRangeInfo selectedRangeInfo2 = selectedRangeInfo;
        DatePickerFormatter datePickerFormatter2 = datePickerFormatter;
        Composer composerMo14944y = composer.mo14944y(-1912870997);
        if ((i3 & 6) == 0) {
            i4 = i3 | (composerMo14944y.mo14935p(calendarMonth) ? 4 : 2);
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14911N(function1) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14941v(j4) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerMo14944y.mo14935p(obj) ? C13781a.f101803n : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerMo14944y.mo14935p(obj2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i3) == 0) {
            i4 |= composerMo14944y.mo14935p(selectedRangeInfo2) ? 131072 : 65536;
        }
        if ((1572864 & i3) == 0) {
            i4 |= (2097152 & i3) == 0 ? composerMo14944y.mo14935p(datePickerFormatter2) : composerMo14944y.mo14911N(datePickerFormatter2) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((12582912 & i3) == 0) {
            i4 |= composerMo14944y.mo14935p(selectableDates) ? 8388608 : 4194304;
        }
        if ((100663296 & i3) == 0) {
            i4 |= composerMo14944y.mo14935p(datePickerColors) ? 67108864 : 33554432;
        }
        int i5 = i4;
        if ((i5 & 38347923) == 38347922 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            composer2 = composerMo14944y;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1912870997, i5, -1, "androidx.compose.material3.Month (DatePicker.kt:1762)");
            }
            composerMo14944y.mo14936q(1821406531);
            if (selectedRangeInfo2 != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                boolean z3 = ((i5 & 234881024) == 67108864) | ((i5 & 458752) == 131072);
                Object objMo14909L = composerMo14944y.mo14909L();
                if (z3 || objMo14909L == Composer.INSTANCE.m14946a()) {
                    objMo14909L = new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.material3.DatePickerKt$Month$rangeSelectionDrawModifier$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11492b(ContentDrawScope contentDrawScope) {
                            DateRangePickerKt.m11570m(contentDrawScope, selectedRangeInfo2, datePickerColors.getDayInSelectionRangeContainerColor());
                            contentDrawScope.mo18457J0();
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                            m11492b((ContentDrawScope) obj3);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                modifierM17140d = DrawModifierKt.m17140d(companion, (Function1) objMo14909L);
            } else {
                modifierM17140d = Modifier.INSTANCE;
            }
            composerMo14944y.mo14933n();
            Locale localeM10987a = CalendarLocale_androidKt.m10987a(composerMo14944y, 0);
            Modifier modifierMo2732j0 = SizeKt.m5466l(Modifier.INSTANCE, C1840Dp.m23553h(f17228a * 6)).mo2732j0(modifierM17140d);
            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5025f(), Alignment.INSTANCE.m16919k(), composerMo14944y, 6);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierMo2732j0);
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion2.m19969a();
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
            Updater.m15877e(composerM15873a, measurePolicyM5098a, companion2.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
            Function2 function2M19970b = companion2.m19970b();
            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
            composerMo14944y.mo14936q(-647488269);
            int i6 = 0;
            int i7 = 6;
            int i8 = 0;
            while (i6 < i7) {
                Modifier modifierM5462h = SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null);
                MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5025f(), Alignment.INSTANCE.m16917i(), composerMo14944y, 54);
                int iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5462h);
                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                Function0 function0M19969a2 = companion3.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a2);
                } else {
                    composerMo14944y.mo14924e();
                }
                Composer composerM15873a2 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a2, measurePolicyM5432b, companion3.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                Function2 function2M19970b2 = companion3.m19970b();
                if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                composerMo14944y.mo14936q(-88422904);
                int i9 = i8;
                int i10 = 0;
                while (i10 < 7) {
                    if (i9 < calendarMonth.getDaysFromStartOfWeekToFirstOfMonth() || i9 >= calendarMonth.getDaysFromStartOfWeekToFirstOfMonth() + calendarMonth.getNumberOfDays()) {
                        locale = localeM10987a;
                        composer3 = composerMo14944y;
                        composer3.mo14936q(1554022070);
                        Modifier.Companion companion4 = Modifier.INSTANCE;
                        float f3 = f17228a;
                        SpacerKt.m5502a(SizeKt.m5470p(companion4, f3, f3), composer3, 6);
                        composer3.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1554536112);
                        final int daysFromStartOfWeekToFirstOfMonth = i9 - calendarMonth.getDaysFromStartOfWeekToFirstOfMonth();
                        final long startUtcTimeMillis = calendarMonth.getStartUtcTimeMillis() + (((long) daysFromStartOfWeekToFirstOfMonth) * 86400000);
                        boolean z4 = startUtcTimeMillis == j4;
                        boolean z5 = obj != null && startUtcTimeMillis == l2.longValue();
                        boolean z6 = obj2 != null && startUtcTimeMillis == l3.longValue();
                        composerMo14944y.mo14936q(-88387804);
                        if (selectedRangeInfo2 != null) {
                            boolean zMo14941v = ((i5 & 458752) == 131072) | composerMo14944y.mo14941v(startUtcTimeMillis);
                            Object objMo14909L2 = composerMo14944y.mo14909L();
                            if (zMo14941v || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                if (startUtcTimeMillis < (obj != null ? l2.longValue() : Long.MAX_VALUE)) {
                                    z2 = false;
                                } else {
                                    if (startUtcTimeMillis <= (obj2 != null ? l3.longValue() : Long.MIN_VALUE)) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                }
                                objM15856e = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.valueOf(z2), null, 2, null);
                                composerMo14944y.mo14902E(objM15856e);
                            } else {
                                objM15856e = objMo14909L2;
                            }
                            zBooleanValue = ((Boolean) ((MutableState) objM15856e).getValue()).booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        composerMo14944y.mo14933n();
                        String strM11427F = m11427F(selectedRangeInfo2 != null, z4, z5, z6, zBooleanValue, composerMo14944y, 0);
                        String strMo11421b = datePickerFormatter2.mo11421b(Long.valueOf(startUtcTimeMillis), localeM10987a, true);
                        if (strMo11421b == null) {
                            strMo11421b = "";
                        }
                        Modifier.Companion companion5 = Modifier.INSTANCE;
                        boolean z7 = z5 || z6;
                        boolean zMo14941v2 = ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) | composerMo14944y.mo14941v(startUtcTimeMillis);
                        Object objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14941v2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = new Function0<Unit>() { // from class: androidx.compose.material3.DatePickerKt$Month$1$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168204invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168204invoke() {
                                    function1.invoke(Long.valueOf(startUtcTimeMillis));
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        Function0 function0 = (Function0) objMo14909L3;
                        boolean zMo14941v3 = composerMo14944y.mo14941v(startUtcTimeMillis);
                        Object objMo14909L4 = composerMo14944y.mo14909L();
                        if (zMo14941v3) {
                            locale2 = localeM10987a;
                        } else {
                            locale2 = localeM10987a;
                            if (objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            }
                            boolean zBooleanValue2 = ((Boolean) objMo14909L4).booleanValue();
                            if (strM11427F != null) {
                                str = strM11427F + ", " + strMo11421b;
                            } else {
                                str = strMo11421b;
                            }
                            Composer composer4 = composerMo14944y;
                            locale = locale2;
                            m11439g(companion5, z7, function0, z5, zBooleanValue2, z4, zBooleanValue, str, datePickerColors, ComposableLambdaKt.m16516e(-2095706591, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$Month$1$1$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11489b(Composer composer5, int i11) {
                                    if ((i11 & 3) == 2 && composer5.mo14921b()) {
                                        composer5.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-2095706591, i11, -1, "androidx.compose.material3.Month.<anonymous>.<anonymous>.<anonymous> (DatePicker.kt:1863)");
                                    }
                                    TextKt.m13179c(CalendarLocale_jvmKt.m10990c(daysFromStartOfWeekToFirstOfMonth + 1, 0, 0, false, 7, null), SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DatePickerKt$Month$1$1$3.1
                                        /* JADX INFO: renamed from: b */
                                        public final void m11490b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                                            m11490b((SemanticsPropertyReceiver) obj3);
                                            return Unit.f175455a;
                                        }
                                    }), 0L, 0L, null, null, null, 0L, null, TextAlign.m23414h(TextAlign.INSTANCE.m23421a()), 0L, 0, false, 0, 0, null, null, composer5, 0, 0, 130556);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj3, Object obj4) {
                                    m11489b((Composer) obj3, ((Number) obj4).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composer4, (i5 & 234881024) | 805306374);
                            composer4.mo14933n();
                            composer3 = composer4;
                        }
                        objMo14909L4 = Boolean.valueOf(selectableDates.mo11407b(calendarMonth.getYear()) && selectableDates.mo11406a(startUtcTimeMillis));
                        composerMo14944y.mo14902E(objMo14909L4);
                        boolean zBooleanValue3 = ((Boolean) objMo14909L4).booleanValue();
                        if (strM11427F != null) {
                            str = strM11427F + ", " + strMo11421b;
                        } else {
                            str = strMo11421b;
                        }
                        Composer composer5 = composerMo14944y;
                        locale = locale2;
                        m11439g(companion5, z7, function0, z5, zBooleanValue3, z4, zBooleanValue, str, datePickerColors, ComposableLambdaKt.m16516e(-2095706591, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$Month$1$1$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11489b(Composer composer6, int i11) {
                                if ((i11 & 3) == 2 && composer6.mo14921b()) {
                                    composer6.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-2095706591, i11, -1, "androidx.compose.material3.Month.<anonymous>.<anonymous>.<anonymous> (DatePicker.kt:1863)");
                                }
                                TextKt.m13179c(CalendarLocale_jvmKt.m10990c(daysFromStartOfWeekToFirstOfMonth + 1, 0, 0, false, 7, null), SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DatePickerKt$Month$1$1$3.1
                                    /* JADX INFO: renamed from: b */
                                    public final void m11490b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                                        m11490b((SemanticsPropertyReceiver) obj3);
                                        return Unit.f175455a;
                                    }
                                }), 0L, 0L, null, null, null, 0L, null, TextAlign.m23414h(TextAlign.INSTANCE.m23421a()), 0L, 0, false, 0, 0, null, null, composer6, 0, 0, 130556);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj3, Object obj4) {
                                m11489b((Composer) obj3, ((Number) obj4).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composer5, (i5 & 234881024) | 805306374);
                        composer5.mo14933n();
                        composer3 = composer5;
                    }
                    i9++;
                    obj = l2;
                    obj2 = l3;
                    datePickerFormatter2 = datePickerFormatter;
                    i10++;
                    composerMo14944y = composer3;
                    localeM10987a = locale;
                    i5 = i5;
                    i6 = i6;
                    j4 = j3;
                    selectedRangeInfo2 = selectedRangeInfo;
                }
                Composer composer6 = composerMo14944y;
                composer6.mo14933n();
                composer6.mo14926g();
                i6++;
                obj = l2;
                obj2 = l3;
                datePickerFormatter2 = datePickerFormatter;
                i8 = i9;
                i7 = 6;
                j4 = j3;
                selectedRangeInfo2 = selectedRangeInfo;
            }
            composer2 = composerMo14944y;
            composer2.mo14933n();
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$Month$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11491b(Composer composer7, int i11) {
                    DatePickerKt.m11442j(calendarMonth, function1, j3, l2, l3, selectedRangeInfo, datePickerFormatter, selectableDates, datePickerColors, composer7, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj3, Object obj4) {
                    m11491b((Composer) obj3, ((Number) obj4).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m11443k(final Modifier modifier, final boolean z2, final boolean z3, final boolean z4, final String str, final Function0 function0, final Function0 function1, final Function0 function2, final DatePickerColors datePickerColors, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(-773929258);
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
            i4 |= composerMo14944y.mo14938s(z4) ? C13781a.f101803n : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerMo14944y.mo14935p(str) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i3) == 0) {
            i4 |= composerMo14944y.mo14911N(function0) ? 131072 : 65536;
        }
        if ((1572864 & i3) == 0) {
            i4 |= composerMo14944y.mo14911N(function1) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((12582912 & i3) == 0) {
            i4 |= composerMo14944y.mo14911N(function2) ? 8388608 : 4194304;
        }
        if ((100663296 & i3) == 0) {
            i4 |= composerMo14944y.mo14935p(datePickerColors) ? 67108864 : 33554432;
        }
        if ((38347923 & i4) == 38347922 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-773929258, i4, -1, "androidx.compose.material3.MonthsNavigation (DatePicker.kt:2130)");
            }
            Modifier modifierM5466l = SizeKt.m5466l(SizeKt.m5462h(modifier, 0.0f, 1, null), f17229b);
            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(z4 ? Arrangement.f7231a.m5026g() : Arrangement.f7231a.m5024e(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM5466l);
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
            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
            Function2 function2M19970b = companion.m19970b();
            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
            CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(datePickerColors.getNavigationContentColor())), ComposableLambdaKt.m16516e(-962805198, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$MonthsNavigation$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11493b(Composer composer2, int i5) {
                    if ((i5 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-962805198, i5, -1, "androidx.compose.material3.MonthsNavigation.<anonymous>.<anonymous> (DatePicker.kt:2143)");
                    }
                    Function0 function3 = function2;
                    boolean z5 = z4;
                    final String str2 = str;
                    DatePickerKt.m11448p(function3, z5, null, ComposableLambdaKt.m16516e(1377272806, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$MonthsNavigation$1$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11494b(Composer composer3, int i6) {
                            if ((i6 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1377272806, i6, -1, "androidx.compose.material3.MonthsNavigation.<anonymous>.<anonymous>.<anonymous> (DatePicker.kt:2147)");
                            }
                            String str3 = str2;
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            boolean zMo14935p = composer3.mo14935p(str2);
                            final String str4 = str2;
                            Object objMo14909L = composer3.mo14909L();
                            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DatePickerKt$MonthsNavigation$1$1$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11495b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.m21887g0(semanticsPropertyReceiver, LiveRegionMode.INSTANCE.m21674b());
                                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, str4);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m11495b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer3.mo14902E(objMo14909L);
                            }
                            TextKt.m13179c(str3, SemanticsModifierKt.m21748d(companion2, false, (Function1) objMo14909L, 1, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 0, 0, 131068);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11494b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, 3072, 4);
                    if (!z4) {
                        Function0 function4 = function1;
                        boolean z6 = z3;
                        Function0 function5 = function0;
                        boolean z7 = z2;
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l(), composer2, 0);
                        int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, companion2);
                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a2 = companion3.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a2);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a2 = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion3.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                        Function2 function2M19970b2 = companion3.m19970b();
                        if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                        ComposableSingletons$DatePickerKt composableSingletons$DatePickerKt = ComposableSingletons$DatePickerKt.f17023a;
                        IconButtonKt.m11864e(function4, null, z6, null, null, composableSingletons$DatePickerKt.m11300c(), composer2, 196608, 26);
                        IconButtonKt.m11864e(function5, null, z7, null, null, composableSingletons$DatePickerKt.m11301d(), composer2, 196608, 26);
                        composer2.mo14926g();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11493b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$MonthsNavigation$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11496b(Composer composer2, int i5) {
                    DatePickerKt.m11443k(modifier, z2, z3, z4, str, function0, function1, function2, datePickerColors, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11496b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final void m11444l(final Long l2, final long j3, final int i3, final Function1 function1, final Function1 function2, final CalendarModel calendarModel, final IntRange intRange, final DatePickerFormatter datePickerFormatter, final SelectableDates selectableDates, final DatePickerColors datePickerColors, Composer composer, final int i4) {
        int i5;
        Composer composerMo14944y = composer.mo14944y(-895379221);
        if ((i4 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(l2) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= composerMo14944y.mo14941v(j3) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= composerMo14944y.mo14940u(i3) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= composerMo14944y.mo14911N(function1) ? C13781a.f101803n : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= composerMo14944y.mo14911N(function2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i4) == 0) {
            i5 |= composerMo14944y.mo14911N(calendarModel) ? 131072 : 65536;
        }
        if ((1572864 & i4) == 0) {
            i5 |= composerMo14944y.mo14911N(intRange) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((12582912 & i4) == 0) {
            i5 |= (16777216 & i4) == 0 ? composerMo14944y.mo14935p(datePickerFormatter) : composerMo14944y.mo14911N(datePickerFormatter) ? 8388608 : 4194304;
        }
        if ((100663296 & i4) == 0) {
            i5 |= composerMo14944y.mo14935p(selectableDates) ? 67108864 : 33554432;
        }
        if ((805306368 & i4) == 0) {
            i5 |= composerMo14944y.mo14935p(datePickerColors) ? DriveFile.MODE_WRITE_ONLY : DriveFile.MODE_READ_ONLY;
        }
        int i6 = i5;
        if ((306783379 & i6) == 306783378 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-895379221, i6, -1, "androidx.compose.material3.SwitchableDateEntryContent (DatePicker.kt:1390)");
            }
            final int i7 = -((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4391b1(C1840Dp.m23553h(48));
            DisplayMode displayModeM11625c = DisplayMode.m11625c(i3);
            Modifier modifierM21748d = SemanticsModifierKt.m21748d(Modifier.INSTANCE, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$1
                /* JADX INFO: renamed from: b */
                public final void m11497b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    SemanticsPropertiesKt.m21873Z(semanticsPropertyReceiver, true);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m11497b((SemanticsPropertyReceiver) obj);
                    return Unit.f175455a;
                }
            }, 1, null);
            boolean zMo14940u = composerMo14944y.mo14940u(i7);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14940u || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new Function1<AnimatedContentTransitionScope<DisplayMode>, ContentTransform>() { // from class: androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final ContentTransform invoke(AnimatedContentTransitionScope animatedContentTransitionScope) {
                        ContentTransform contentTransformM2680e;
                        if (DisplayMode.m11628f(((DisplayMode) animatedContentTransitionScope.getTargetState()).getValue(), DisplayMode.INSTANCE.m11632a())) {
                            EnterTransition enterTransitionM2935c = EnterExitTransitionKt.m2841B(null, new Function1<Integer, Integer>() { // from class: androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$2$1.1
                                /* JADX INFO: renamed from: b */
                                public final Integer m11499b(int i8) {
                                    return Integer.valueOf(i8);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    return m11499b(((Number) obj).intValue());
                                }
                            }, 1, null).m2935c(EnterExitTransitionKt.m2867o(AnimationSpecKt.m3258n(100, 100, null, 4, null), 0.0f, 2, null));
                            ExitTransition exitTransitionM2869q = EnterExitTransitionKt.m2869q(AnimationSpecKt.m3258n(100, 0, null, 6, null), 0.0f, 2, null);
                            final int i8 = i7;
                            contentTransformM2680e = AnimatedContentKt.m2680e(enterTransitionM2935c, exitTransitionM2869q.m2939c(EnterExitTransitionKt.m2844E(null, new Function1<Integer, Integer>() { // from class: androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$2$1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final Integer m11500b(int i9) {
                                    return Integer.valueOf(i8);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    return m11500b(((Number) obj).intValue());
                                }
                            }, 1, null)));
                        } else {
                            TweenSpec tweenSpecM3258n = AnimationSpecKt.m3258n(0, 50, null, 5, null);
                            final int i9 = i7;
                            contentTransformM2680e = AnimatedContentKt.m2680e(EnterExitTransitionKt.m2840A(tweenSpecM3258n, new Function1<Integer, Integer>() { // from class: androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$2$1.3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final Integer m11501b(int i10) {
                                    return Integer.valueOf(i9);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    return m11501b(((Number) obj).intValue());
                                }
                            }).m2935c(EnterExitTransitionKt.m2867o(AnimationSpecKt.m3258n(100, 100, null, 4, null), 0.0f, 2, null)), EnterExitTransitionKt.m2844E(null, new Function1<Integer, Integer>() { // from class: androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$2$1.4
                                /* JADX INFO: renamed from: b */
                                public final Integer m11502b(int i10) {
                                    return Integer.valueOf(i10);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    return m11502b(((Number) obj).intValue());
                                }
                            }, 1, null).m2939c(EnterExitTransitionKt.m2869q(AnimationSpecKt.m3258n(100, 0, null, 6, null), 0.0f, 2, null)));
                        }
                        return animatedContentTransitionScope.mo2701c(contentTransformM2680e, AnimatedContentKt.m2678c(true, new Function2<IntSize, IntSize, FiniteAnimationSpec<IntSize>>() { // from class: androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$2$1.5
                            /* JADX INFO: renamed from: b */
                            public final FiniteAnimationSpec m11503b(long j4, long j5) {
                                return AnimationSpecKt.m3258n(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE, 0, MotionTokens.f23564a.m14362b(), 2, null);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m11503b(((IntSize) obj).getPackedValue(), ((IntSize) obj2).getPackedValue());
                            }
                        }));
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            AnimatedContentKt.m2677b(displayModeM11625c, modifierM21748d, (Function1) objMo14909L, null, "DatePickerDisplayModeAnimation", null, ComposableLambdaKt.m16516e(-459778869, true, new Function4<AnimatedContentScope, DisplayMode, Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                /* JADX INFO: renamed from: b */
                public final void m11504b(AnimatedContentScope animatedContentScope, int i8, Composer composer2, int i9) {
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-459778869, i9, -1, "androidx.compose.material3.SwitchableDateEntryContent.<anonymous> (DatePicker.kt:1446)");
                    }
                    DisplayMode.Companion companion = DisplayMode.INSTANCE;
                    if (DisplayMode.m11628f(i8, companion.m11633b())) {
                        composer2.mo14936q(-1870124677);
                        DatePickerKt.m11435c(l2, j3, function1, function2, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, composer2, 0);
                        composer2.mo14933n();
                    } else if (DisplayMode.m11628f(i8, companion.m11632a())) {
                        composer2.mo14936q(-1870106124);
                        DateInputKt.m11362a(l2, function1, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, composer2, 0);
                        composer2.mo14933n();
                    } else {
                        composer2.mo14936q(-2138321635);
                        composer2.mo14933n();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function4
                /* JADX INFO: renamed from: z */
                public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
                    m11504b((AnimatedContentScope) obj, ((DisplayMode) obj2).getValue(), (Composer) obj3, ((Number) obj4).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, ((i6 >> 6) & 14) | 1597440, 40);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11505b(Composer composer2, int i8) {
                    DatePickerKt.m11444l(l2, j3, i3, function1, function2, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, composer2, RecomposeScopeImplKt.m15433a(i4 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11505b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX INFO: renamed from: m */
    public static final void m11445m(final DatePickerColors datePickerColors, final CalendarModel calendarModel, Composer composer, final int i3) {
        Composer composer2;
        Composer composerMo14944y = composer.mo14944y(-1849465391);
        int i4 = (i3 & 6) == 0 ? (composerMo14944y.mo14935p(datePickerColors) ? 4 : 2) | i3 : i3;
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14911N(calendarModel) ? 32 : 16;
        }
        if ((i4 & 19) == 18 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            composer2 = composerMo14944y;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1849465391, i4, -1, "androidx.compose.material3.WeekDays (DatePicker.kt:1708)");
            }
            int firstDayOfWeek = calendarModel.getFirstDayOfWeek();
            List weekdayNames = calendarModel.getWeekdayNames();
            ArrayList arrayList = new ArrayList();
            int i5 = firstDayOfWeek - 1;
            int size = weekdayNames.size();
            for (int i6 = i5; i6 < size; i6++) {
                arrayList.add(weekdayNames.get(i6));
            }
            ?? r13 = 0;
            for (int i7 = 0; i7 < i5; i7++) {
                arrayList.add(weekdayNames.get(i7));
            }
            TextStyle textStyleM13460c = TypographyKt.m13460c(DatePickerModalTokens.f22940a.m14104H(), composerMo14944y, 6);
            Modifier modifierM5462h = SizeKt.m5462h(SizeKt.m5456b(Modifier.INSTANCE, 0.0f, f17228a, 1, null), 0.0f, 1, null);
            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5025f(), Alignment.INSTANCE.m16917i(), composerMo14944y, 54);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM5462h);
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
            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
            Function2 function2M19970b = companion.m19970b();
            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
            composerMo14944y.mo14936q(396170355);
            int size2 = arrayList.size();
            int i8 = 0;
            while (i8 < size2) {
                final Pair pair = (Pair) arrayList.get(i8);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                boolean zMo14935p = composerMo14944y.mo14935p(pair);
                Object objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                    objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DatePickerKt$WeekDays$1$1$1$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11506b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, (String) pair.m150681e());
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m11506b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Modifier modifierM21745a = SemanticsModifierKt.m21745a(companion2, (Function1) objMo14909L);
                float f3 = f17228a;
                Modifier modifierM5476v = SizeKt.m5476v(modifierM21745a, f3, f3);
                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), r13);
                int iM14891a2 = ComposablesKt.m14891a(composerMo14944y, r13);
                CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5476v);
                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                Function0 function0M19969a2 = companion3.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a2);
                } else {
                    composerMo14944y.mo14924e();
                }
                Composer composerM15873a2 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion3.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                Function2 function2M19970b2 = companion3.m19970b();
                if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                Composer composer3 = composerMo14944y;
                TextKt.m13179c((String) pair.m150682f(), SizeKt.m5452E(companion2, null, false, 3, null), datePickerColors.getWeekdayContentColor(), 0L, null, null, null, 0L, null, TextAlign.m23414h(TextAlign.INSTANCE.m23421a()), 0L, 0, false, 0, 0, null, textStyleM13460c, composer3, 48, 0, 65016);
                composer3.mo14926g();
                i8++;
                size2 = size2;
                composerMo14944y = composer3;
                arrayList = arrayList;
                r13 = 0;
            }
            composer2 = composerMo14944y;
            composer2.mo14933n();
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$WeekDays$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11507b(Composer composer4, int i9) {
                    DatePickerKt.m11445m(datePickerColors, calendarModel, composer4, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11507b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final void m11446n(final Modifier modifier, final boolean z2, final boolean z3, final Function0 function0, final boolean z4, final String str, final DatePickerColors datePickerColors, final Function2 function2, Composer composer, final int i3) {
        int i4;
        Object objM3936a;
        Composer composer2;
        Composer composerMo14944y = composer.mo14944y(238547184);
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
            i4 |= composerMo14944y.mo14911N(function0) ? C13781a.f101803n : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerMo14944y.mo14938s(z4) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i3) == 0) {
            i4 |= composerMo14944y.mo14935p(str) ? 131072 : 65536;
        }
        if ((1572864 & i3) == 0) {
            i4 |= composerMo14944y.mo14935p(datePickerColors) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((12582912 & i3) == 0) {
            i4 |= composerMo14944y.mo14911N(function2) ? 8388608 : 4194304;
        }
        if ((4793491 & i4) == 4793490 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            composer2 = composerMo14944y;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(238547184, i4, -1, "androidx.compose.material3.Year (DatePicker.kt:2077)");
            }
            boolean z5 = (i4 & 896) == 256;
            int i5 = i4 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
            boolean z6 = z5 | (i5 == 32);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (z6 || objMo14909L == Composer.INSTANCE.m14946a()) {
                objM3936a = (!z3 || z2) ? null : BorderStrokeKt.m3936a(DatePickerModalTokens.f22940a.m14116l(), datePickerColors.getTodayDateBorderColor());
                composerMo14944y.mo14902E(objM3936a);
            } else {
                objM3936a = objMo14909L;
            }
            BorderStroke borderStroke = (BorderStroke) objM3936a;
            boolean z7 = (458752 & i4) == 131072;
            Object objMo14909L2 = composerMo14944y.mo14909L();
            if (z7 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                objMo14909L2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DatePickerKt$Year$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11508b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21913t0(semanticsPropertyReceiver, new AnnotatedString(str, null, null, 6, null));
                        SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21694a());
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m11508b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            Modifier modifierM21747c = SemanticsModifierKt.m21747c(modifier, true, (Function1) objMo14909L2);
            Shape shapeM12687e = ShapesKt.m12687e(DatePickerModalTokens.f22940a.m14101E(), composerMo14944y, 6);
            int i6 = i4 >> 3;
            int i7 = i6 & 14;
            int i8 = i4 >> 9;
            long value = ((Color) datePickerColors.m11394m(z2, z4, composerMo14944y, i7 | (i8 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i4 >> 12) & 896)).getValue()).getValue();
            int i9 = i4 >> 6;
            composer2 = composerMo14944y;
            SurfaceKt.m12941b(z2, function0, modifierM21747c, z4, shapeM12687e, value, ((Color) datePickerColors.m11395n(z3, z2, z4, composerMo14944y, (i9 & 14) | i5 | (i9 & 896) | (i8 & 7168)).getValue()).getValue(), 0.0f, 0.0f, borderStroke, null, ComposableLambdaKt.m16516e(-1573188346, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$Year$2
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11509b(Composer composer3, int i10) {
                    if ((i10 & 3) == 2 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1573188346, i10, -1, "androidx.compose.material3.Year.<anonymous> (DatePicker.kt:2110)");
                    }
                    Modifier modifierM5462h = SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null);
                    Alignment alignmentM16913e = Alignment.INSTANCE.m16913e();
                    Function2 function3 = function2;
                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(alignmentM16913e, false);
                    int iM14891a = ComposablesKt.m14891a(composer3, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer3.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer3, modifierM5462h);
                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a = companion.m19969a();
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer3.mo14928i();
                    if (composer3.getInserting()) {
                        composer3.mo14915R(function0M19969a);
                    } else {
                        composer3.mo14924e();
                    }
                    Composer composerM15873a = Updater.m15873a(composer3);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                    Function2 function2M19970b = companion.m19970b();
                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                    function3.invoke(composer3, 0);
                    composer3.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11509b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composer2, 54), composer2, i7 | (i9 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i6 & 7168), 48, 1408);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$Year$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11510b(Composer composer3, int i10) {
                    DatePickerKt.m11446n(modifier, z2, z3, function0, z4, str, datePickerColors, function2, composer3, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11510b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final void m11447o(final Modifier modifier, final long j3, final Function1 function1, final SelectableDates selectableDates, final CalendarModel calendarModel, final IntRange intRange, final DatePickerColors datePickerColors, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(-1286899812);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14941v(j3) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14911N(function1) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerMo14944y.mo14935p(selectableDates) ? C13781a.f101803n : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerMo14944y.mo14911N(calendarModel) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i3) == 0) {
            i4 |= composerMo14944y.mo14911N(intRange) ? 131072 : 65536;
        }
        if ((1572864 & i3) == 0) {
            i4 |= composerMo14944y.mo14935p(datePickerColors) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((599187 & i4) == 599186 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1286899812, i4, -1, "androidx.compose.material3.YearPicker (DatePicker.kt:1983)");
            }
            TextKt.m13177a(TypographyKt.m13460c(DatePickerModalTokens.f22940a.m14098B(), composerMo14944y, 6), ComposableLambdaKt.m16516e(1301915789, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$YearPicker$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11511b(Composer composer2, int i5) {
                    if ((i5 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1301915789, i5, -1, "androidx.compose.material3.YearPicker.<anonymous> (DatePicker.kt:1985)");
                    }
                    CalendarModel calendarModel2 = calendarModel;
                    final int year = calendarModel2.mo13742h(calendarModel2.mo13743i()).getYear();
                    final int year2 = calendarModel.mo13741g(j3).getYear();
                    final LazyGridState lazyGridStateM6100b = LazyGridStateKt.m6100b(Math.max(0, (year2 - intRange.getFirst()) - 3), 0, composer2, 0, 2);
                    long containerColor = datePickerColors.getContainerColor();
                    Object objMo14909L = composer2.mo14909L();
                    Composer.Companion companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        Object compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composer2));
                        composer2.mo14902E(compositionScopedCoroutineScopeCanceller);
                        objMo14909L = compositionScopedCoroutineScopeCanceller;
                    }
                    final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    Strings.Companion companion2 = Strings.INSTANCE;
                    final String strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19643r), composer2, 0);
                    final String strM13855a2 = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19644s), composer2, 0);
                    GridCells.Fixed fixed = new GridCells.Fixed(3);
                    Modifier modifierM21748d = SemanticsModifierKt.m21748d(BackgroundKt.m3852b(modifier, containerColor, null, 2, null), false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DatePickerKt$YearPicker$1.1
                        /* JADX INFO: renamed from: b */
                        public final void m11512b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21849D0(semanticsPropertyReceiver, new ScrollAxisRange(new Function0<Float>() { // from class: androidx.compose.material3.DatePickerKt.YearPicker.1.1.1
                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Float invoke() {
                                    return Float.valueOf(0.0f);
                                }
                            }, new Function0<Float>() { // from class: androidx.compose.material3.DatePickerKt.YearPicker.1.1.2
                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Float invoke() {
                                    return Float.valueOf(0.0f);
                                }
                            }, false, 4, null));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m11512b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    }, 1, null);
                    Arrangement arrangement = Arrangement.f7231a;
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM5025f = arrangement.m5025f();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM5034o = arrangement.m5034o(DatePickerKt.f17234g);
                    boolean zMo14911N = composer2.mo14911N(intRange) | composer2.mo14935p(lazyGridStateM6100b) | composer2.mo14911N(coroutineScope) | composer2.mo14935p(strM13855a) | composer2.mo14935p(strM13855a2) | composer2.mo14940u(year2) | composer2.mo14940u(year) | composer2.mo14935p(function1) | composer2.mo14935p(selectableDates) | composer2.mo14935p(datePickerColors);
                    final IntRange intRange2 = intRange;
                    final Function1 function2 = function1;
                    final SelectableDates selectableDates2 = selectableDates;
                    final DatePickerColors datePickerColors2 = datePickerColors;
                    Object objMo14909L2 = composer2.mo14909L();
                    if (zMo14911N || objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new Function1<LazyGridScope, Unit>() { // from class: androidx.compose.material3.DatePickerKt$YearPicker$1$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11515b(LazyGridScope lazyGridScope) {
                                int iK0 = CollectionsKt.m151128k0(intRange2);
                                final IntRange intRange3 = intRange2;
                                final LazyGridState lazyGridState = lazyGridStateM6100b;
                                final CoroutineScope coroutineScope2 = coroutineScope;
                                final String str = strM13855a;
                                final String str2 = strM13855a2;
                                final int i6 = year2;
                                final int i7 = year;
                                final Function1 function3 = function2;
                                final SelectableDates selectableDates3 = selectableDates2;
                                final DatePickerColors datePickerColors3 = datePickerColors2;
                                LazyGridScope.CC.m6029a(lazyGridScope, iK0, null, null, null, ComposableLambdaKt.m16514c(1040623618, true, new Function4<LazyGridItemScope, Integer, Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$YearPicker$1$2$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(4);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m11516b(LazyGridItemScope lazyGridItemScope, final int i8, Composer composer3, int i9) {
                                        int i10;
                                        if ((i9 & 48) == 0) {
                                            i10 = i9 | (composer3.mo14940u(i8) ? 32 : 16);
                                        } else {
                                            i10 = i9;
                                        }
                                        if ((i10 & 145) == 144 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(1040623618, i10, -1, "androidx.compose.material3.YearPicker.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DatePicker.kt:2014)");
                                        }
                                        final int first = i8 + intRange3.getFirst();
                                        final String strM10990c = CalendarLocale_jvmKt.m10990c(first, 0, 0, false, 7, null);
                                        Modifier.Companion companion3 = Modifier.INSTANCE;
                                        DatePickerModalTokens datePickerModalTokens = DatePickerModalTokens.f22940a;
                                        Modifier modifierM5470p = SizeKt.m5470p(companion3, datePickerModalTokens.m14097A(), datePickerModalTokens.m14130z());
                                        boolean zMo14935p = ((i10 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) | composer3.mo14935p(lazyGridState) | composer3.mo14911N(coroutineScope2) | composer3.mo14935p(str) | composer3.mo14935p(str2);
                                        final LazyGridState lazyGridState2 = lazyGridState;
                                        final CoroutineScope coroutineScope3 = coroutineScope2;
                                        final String str3 = str;
                                        final String str4 = str2;
                                        Object objMo14909L3 = composer3.mo14909L();
                                        if (zMo14935p || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                            objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DatePickerKt$YearPicker$1$2$1$1$1$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(1);
                                                }

                                                /* JADX INFO: renamed from: b */
                                                public final void m11517b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                                    LazyGridItemInfo lazyGridItemInfo;
                                                    SemanticsPropertiesKt.m21877b0(semanticsPropertyReceiver, (lazyGridState2.m6079o() == i8 || ((lazyGridItemInfo = (LazyGridItemInfo) CollectionsKt.m151095I0(lazyGridState2.m6083s().getVisibleItemsInfo())) != null && lazyGridItemInfo.getIndex() == i8)) ? DatePickerKt.m11426E(lazyGridState2, coroutineScope3, str3, str4) : CollectionsKt.m151042n());
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                    m11517b((SemanticsPropertyReceiver) obj);
                                                    return Unit.f175455a;
                                                }
                                            };
                                            composer3.mo14902E(objMo14909L3);
                                        }
                                        Modifier modifierM21748d2 = SemanticsModifierKt.m21748d(modifierM5470p, false, (Function1) objMo14909L3, 1, null);
                                        boolean z2 = first == i6;
                                        boolean z3 = first == i7;
                                        boolean zMo14935p2 = composer3.mo14935p(function3) | composer3.mo14940u(first);
                                        final Function1 function4 = function3;
                                        Object objMo14909L4 = composer3.mo14909L();
                                        if (zMo14935p2 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                            objMo14909L4 = new Function0<Unit>() { // from class: androidx.compose.material3.DatePickerKt$YearPicker$1$2$1$1$2$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(0);
                                                }

                                                @Override // kotlin.jvm.functions.Function0
                                                public /* bridge */ /* synthetic */ Object invoke() {
                                                    m168205invoke();
                                                    return Unit.f175455a;
                                                }

                                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                public final void m168205invoke() {
                                                    function4.invoke(Integer.valueOf(first));
                                                }
                                            };
                                            composer3.mo14902E(objMo14909L4);
                                        }
                                        Function0 function0 = (Function0) objMo14909L4;
                                        boolean zMo11407b = selectableDates3.mo11407b(first);
                                        Strings.Companion companion4 = Strings.INSTANCE;
                                        String str5 = String.format(Strings_androidKt.m13855a(Strings.m13850a(R.string.f19641p), composer3, 0), Arrays.copyOf(new Object[]{strM10990c}, 1));
                                        Intrinsics.m151743i(str5, "format(this, *args)");
                                        DatePickerKt.m11446n(modifierM21748d2, z2, z3, function0, zMo11407b, str5, datePickerColors3, ComposableLambdaKt.m16516e(882189459, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt.YearPicker.1.2.1.1.3
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(2);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m11518b(Composer composer4, int i11) {
                                                if ((i11 & 3) == 2 && composer4.mo14921b()) {
                                                    composer4.mo14930k();
                                                    return;
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15078S(882189459, i11, -1, "androidx.compose.material3.YearPicker.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DatePicker.kt:2054)");
                                                }
                                                TextKt.m13179c(strM10990c, SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DatePickerKt.YearPicker.1.2.1.1.3.1
                                                    /* JADX INFO: renamed from: b */
                                                    public final void m11519b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                                    }

                                                    @Override // kotlin.jvm.functions.Function1
                                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                        m11519b((SemanticsPropertyReceiver) obj);
                                                        return Unit.f175455a;
                                                    }
                                                }), 0L, 0L, null, null, null, 0L, null, TextAlign.m23414h(TextAlign.INSTANCE.m23421a()), 0L, 0, false, 0, 0, null, null, composer4, 0, 0, 130556);
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15077R();
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                m11518b((Composer) obj, ((Number) obj2).intValue());
                                                return Unit.f175455a;
                                            }
                                        }, composer3, 54), composer3, 12582912);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function4
                                    /* JADX INFO: renamed from: z */
                                    public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
                                        m11516b((LazyGridItemScope) obj, ((Number) obj2).intValue(), (Composer) obj3, ((Number) obj4).intValue());
                                        return Unit.f175455a;
                                    }
                                }), 14, null);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m11515b((LazyGridScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L2);
                    }
                    LazyGridDslKt.m5923b(fixed, modifierM21748d, lazyGridStateM6100b, null, false, horizontalOrVerticalM5034o, horizontalOrVerticalM5025f, null, false, (Function1) objMo14909L2, composer2, 1769472, 408);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11511b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, 48);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$YearPicker$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11520b(Composer composer2, int i5) {
                    DatePickerKt.m11447o(modifier, j3, function1, selectableDates, calendarModel, intRange, datePickerColors, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11520b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0071  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:51:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0093  */
    /* JADX WARN: Code duplicated, block: B:56:0x009b  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:62:0x0100  */
    /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: p */
    public static final void m11448p(final Function0 function0, final boolean z2, Modifier modifier, final Function2 function2, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        int i7;
        Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(409654418);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(function0) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14938s(z2) ? 32 : 16;
        }
        int i8 = i4 & 4;
        if (i8 == 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 256 : 128;
            }
            if ((i4 & 8) != 0) {
                i5 |= 3072;
            } else if ((i3 & 3072) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i6 = C13781a.f101803n;
                } else {
                    i6 = 1024;
                }
                i5 |= i6;
            }
            i7 = i5;
            if ((i7 & 1171) == 1170 || !composerMo14944y.mo14921b()) {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(409654418, i7, -1, "androidx.compose.material3.YearPickerMenuButton (DatePicker.kt:2187)");
                }
                ButtonKt.m10978e(function0, modifier3, false, RoundedCornerShapeKt.m6881f(), ButtonDefaults.f16358a.m10967z(0L, ((Color) composerMo14944y.mo14900C(ContentColorKt.m11360a())).getValue(), 0L, 0L, composerMo14944y, 24576, 13), null, null, null, null, ComposableLambdaKt.m16516e(1899012021, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$YearPickerMenuButton$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11521b(RowScope rowScope, Composer composer2, int i9) {
                        String strM13855a;
                        if ((i9 & 17) == 16 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1899012021, i9, -1, "androidx.compose.material3.YearPickerMenuButton.<anonymous> (DatePicker.kt:2196)");
                        }
                        function2.invoke(composer2, 0);
                        Modifier.Companion companion = Modifier.INSTANCE;
                        SpacerKt.m5502a(SizeKt.m5474t(companion, ButtonDefaults.f16358a.m10957p()), composer2, 6);
                        ImageVector imageVectorM10506a = ArrowDropDownKt.m10506a(Icons.Filled.f15450a);
                        if (z2) {
                            composer2.mo14936q(-1360891317);
                            Strings.Companion companion2 = Strings.INSTANCE;
                            strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19646u), composer2, 0);
                            composer2.mo14933n();
                        } else {
                            composer2.mo14936q(-1360797046);
                            Strings.Companion companion3 = Strings.INSTANCE;
                            strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19650y), composer2, 0);
                            composer2.mo14933n();
                        }
                        IconKt.m11891d(imageVectorM10506a, strM13855a, RotateKt.m17165a(companion, z2 ? 180.0f : 0.0f), 0L, composer2, 0, 8);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m11521b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i7 & 14) | 807075840 | ((i7 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 388);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                composerMo14944y.mo14930k();
                modifier3 = modifier2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier4 = modifier3;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$YearPickerMenuButton$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11522b(Composer composer2, int i9) {
                        DatePickerKt.m11448p(function0, z2, modifier4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11522b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        modifier2 = modifier;
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            if (composerMo14944y.mo14911N(function2)) {
                i6 = C13781a.f101803n;
            } else {
                i6 = 1024;
            }
            i5 |= i6;
        }
        i7 = i5;
        if ((i7 & 1171) == 1170) {
            if (i8 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(409654418, i7, -1, "androidx.compose.material3.YearPickerMenuButton (DatePicker.kt:2187)");
            }
            ButtonKt.m10978e(function0, modifier3, false, RoundedCornerShapeKt.m6881f(), ButtonDefaults.f16358a.m10967z(0L, ((Color) composerMo14944y.mo14900C(ContentColorKt.m11360a())).getValue(), 0L, 0L, composerMo14944y, 24576, 13), null, null, null, null, ComposableLambdaKt.m16516e(1899012021, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$YearPickerMenuButton$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX INFO: renamed from: b */
                public final void m11521b(RowScope rowScope, Composer composer2, int i9) {
                    String strM13855a;
                    if ((i9 & 17) == 16 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1899012021, i9, -1, "androidx.compose.material3.YearPickerMenuButton.<anonymous> (DatePicker.kt:2196)");
                    }
                    function2.invoke(composer2, 0);
                    Modifier.Companion companion = Modifier.INSTANCE;
                    SpacerKt.m5502a(SizeKt.m5474t(companion, ButtonDefaults.f16358a.m10957p()), composer2, 6);
                    ImageVector imageVectorM10506a = ArrowDropDownKt.m10506a(Icons.Filled.f15450a);
                    if (z2) {
                        composer2.mo14936q(-1360891317);
                        Strings.Companion companion2 = Strings.INSTANCE;
                        strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19646u), composer2, 0);
                        composer2.mo14933n();
                    } else {
                        composer2.mo14936q(-1360797046);
                        Strings.Companion companion3 = Strings.INSTANCE;
                        strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19650y), composer2, 0);
                        composer2.mo14933n();
                    }
                    IconKt.m11891d(imageVectorM10506a, strM13855a, RotateKt.m17165a(companion, z2 ? 180.0f : 0.0f), 0L, composer2, 0, 8);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    m11521b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i7 & 14) | 807075840 | ((i7 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 388);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        } else {
            if (i8 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(409654418, i7, -1, "androidx.compose.material3.YearPickerMenuButton (DatePicker.kt:2187)");
            }
            ButtonKt.m10978e(function0, modifier3, false, RoundedCornerShapeKt.m6881f(), ButtonDefaults.f16358a.m10967z(0L, ((Color) composerMo14944y.mo14900C(ContentColorKt.m11360a())).getValue(), 0L, 0L, composerMo14944y, 24576, 13), null, null, null, null, ComposableLambdaKt.m16516e(1899012021, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$YearPickerMenuButton$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX INFO: renamed from: b */
                public final void m11521b(RowScope rowScope, Composer composer2, int i9) {
                    String strM13855a;
                    if ((i9 & 17) == 16 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1899012021, i9, -1, "androidx.compose.material3.YearPickerMenuButton.<anonymous> (DatePicker.kt:2196)");
                    }
                    function2.invoke(composer2, 0);
                    Modifier.Companion companion = Modifier.INSTANCE;
                    SpacerKt.m5502a(SizeKt.m5474t(companion, ButtonDefaults.f16358a.m10957p()), composer2, 6);
                    ImageVector imageVectorM10506a = ArrowDropDownKt.m10506a(Icons.Filled.f15450a);
                    if (z2) {
                        composer2.mo14936q(-1360891317);
                        Strings.Companion companion2 = Strings.INSTANCE;
                        strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19646u), composer2, 0);
                        composer2.mo14933n();
                    } else {
                        composer2.mo14936q(-1360797046);
                        Strings.Companion companion3 = Strings.INSTANCE;
                        strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19650y), composer2, 0);
                        composer2.mo14933n();
                    }
                    IconKt.m11891d(imageVectorM10506a, strM13855a, RotateKt.m17165a(companion, z2 ? 180.0f : 0.0f), 0L, composer2, 0, 8);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    m11521b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i7 & 14) | 807075840 | ((i7 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 388);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier5 = modifier3;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$YearPickerMenuButton$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11522b(Composer composer2, int i9) {
                    DatePickerKt.m11448p(function0, z2, modifier5, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11522b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
