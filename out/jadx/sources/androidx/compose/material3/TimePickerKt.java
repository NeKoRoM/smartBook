package androidx.compose.material3;

import androidx.collection.IntList;
import androidx.collection.IntListKt;
import androidx.collection.MutableIntList;
import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.selection.SelectableGroupKt;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt;
import androidx.compose.material3.internal.Strings;
import androidx.compose.material3.internal.Strings_androidKt;
import androidx.compose.material3.tokens.TimeInputTokens;
import androidx.compose.material3.tokens.TimePickerTokens;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.ZIndexModifierKt;
import androidx.compose.p005ui.draw.DrawModifierKt;
import androidx.compose.p005ui.focus.FocusRequester;
import androidx.compose.p005ui.focus.FocusRequesterModifierKt;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.graphics.BlendMode;
import androidx.compose.p005ui.graphics.Brush;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.input.key.KeyEvent;
import androidx.compose.p005ui.input.key.KeyEvent_androidKt;
import androidx.compose.p005ui.input.key.KeyInputModifierKt;
import androidx.compose.p005ui.layout.AbstractC1625c;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.layout.LayoutCoordinatesKt;
import androidx.compose.p005ui.layout.LayoutIdKt;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.platform.InspectableValueKt;
import androidx.compose.p005ui.platform.InspectorInfo;
import androidx.compose.p005ui.semantics.Role;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.text.TextRange;
import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.p005ui.text.input.ImeAction;
import androidx.compose.p005ui.text.input.KeyboardType;
import androidx.compose.p005ui.text.input.TextFieldValue;
import androidx.compose.p005ui.text.input.VisualTransformation;
import androidx.compose.p005ui.text.style.LineHeightStyle;
import androidx.compose.p005ui.text.style.TextAlign;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.DpKt;
import androidx.compose.p005ui.unit.DpOffset;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.p005ui.unit.LayoutDirection;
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
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import com.applovin.sdk.AppLovinMediationProvider;
import com.json.C13832nb;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.BuildConfig;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.text.CharsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p420ws.WebSocketProtocol;
import okio.Segment;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a8\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a+\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a6\u0010\u0013\u001a\u00020\b*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a?\u0010\u0018\u001a\u00020\b*\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a3\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00152\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001a3\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00152\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u001c\u0010\u001b\u001a'\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001f\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u001f\u0010 \u001a\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u000f\u0010 \u001a\u001f\u0010!\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b!\u0010 \u001a'\u0010\"\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\"\u0010#\u001a'\u0010$\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b$\u0010#\u001a?\u0010*\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'H\u0003¢\u0006\u0004\b*\u0010+\u001aS\u0010\u000e\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u00162\u0006\u0010-\u001a\u00020'2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\b0.2\u0006\u0010\u0005\u001a\u00020\u00042\u001c\u00104\u001a\u0018\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\b00¢\u0006\u0002\b2¢\u0006\u0002\b3H\u0003¢\u0006\u0004\b\u000e\u00105\u001a\u0017\u00106\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b6\u00107\u001a:\u0010<\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00109\u001a\u0002082\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010;\u001a\u00020:2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003ø\u0001\u0000¢\u0006\u0004\b<\u0010=\u001a'\u0010>\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b>\u0010?\u001a#\u0010@\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b@\u0010A\u001a/\u0010B\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00152\u0006\u00109\u001a\u0002082\u0006\u0010\u0017\u001a\u00020\u0016H\u0003¢\u0006\u0004\bB\u0010C\u001a]\u0010J\u001a\u00020\b2\u0006\u0010;\u001a\u00020:2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u00109\u001a\u00020D2\u0006\u0010E\u001a\u00020D2\u0006\u0010F\u001a\u0002082!\u0010I\u001a\u001d\u0012\u0013\u0012\u00110D¢\u0006\f\bG\u0012\b\bH\u0012\u0004\b\b(9\u0012\u0004\u0012\u00020\b00H\u0002ø\u0001\u0000¢\u0006\u0004\bJ\u0010K\u001ab\u0010Q\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00109\u001a\u00020D2\u0012\u0010L\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020\b002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010;\u001a\u00020:2\b\b\u0002\u0010N\u001a\u00020M2\b\b\u0002\u0010P\u001a\u00020O2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003ø\u0001\u0000¢\u0006\u0004\bQ\u0010R\u001a7\u0010U\u001a\u00020\b2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010T\u001a\u00020S2\u0011\u00104\u001a\r\u0012\u0004\u0012\u00020\b0.¢\u0006\u0002\b2H\u0003ø\u0001\u0000¢\u0006\u0004\bU\u0010V\u001a*\u0010Z\u001a\u00020Y2\u0006\u0010;\u001a\u00020:2\u0006\u0010W\u001a\u00020\u00162\u0006\u0010X\u001a\u000208H\u0001ø\u0001\u0000¢\u0006\u0004\bZ\u0010[\u001a/\u0010`\u001a\u00020\r2\u0006\u0010\\\u001a\u00020\r2\u0006\u0010]\u001a\u00020\r2\u0006\u0010^\u001a\u0002082\u0006\u0010_\u001a\u000208H\u0002¢\u0006\u0004\b`\u0010a\u001a\u001f\u0010b\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\bb\u0010c\u001a\u001b\u0010e\u001a\u00020\u0002*\u00020\u00022\u0006\u0010d\u001a\u00020\u0016H\u0003¢\u0006\u0004\be\u0010f\"\u0014\u0010h\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010g\"\u0014\u0010i\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010g\"\u0014\u0010j\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010g\"\u0014\u0010k\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010g\"\u0014\u0010m\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010g\"\u0014\u0010o\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010g\"\u0014\u0010q\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010g\"\u0014\u0010s\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010g\"\u0014\u0010t\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010g\"\u0014\u0010w\u001a\u00020u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010v\"\u0014\u0010x\u001a\u00020u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010v\"\u0014\u0010y\u001a\u00020u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010v\"\u0014\u0010z\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010g\"\u0018\u0010}\u001a\u000208*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b{\u0010|\"\u001a\u0010\u0081\u0001\u001a\u00020~*\u00020\u00158@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u007f\u0010\u0080\u0001\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0087\u0001²\u0006\r\u0010\u0082\u0001\u001a\u00020\u00168\nX\u008a\u0084\u0002²\u0006\u000f\u0010\u0083\u0001\u001a\u00020D8\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0084\u0001\u001a\u00020D8\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0012\u001a\u00030\u0085\u00018\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0086\u0001\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002"}, m150671d2 = {"Landroidx/compose/material3/TimePickerState;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/material3/TimePickerColors;", "colors", "Landroidx/compose/material3/TimePickerLayoutType;", "layoutType", "", "t", "(Landroidx/compose/material3/TimePickerState;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/TimePickerColors;ILandroidx/compose/runtime/Composer;II)V", C13832nb.f102296q, "(Landroidx/compose/material3/TimePickerState;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/TimePickerColors;Landroidx/compose/runtime/Composer;II)V", "", "x", "y", "maxDist", "Landroidx/compose/ui/unit/IntOffset;", TtmlNode.CENTER, "m0", "(Landroidx/compose/material3/TimePickerState;FFFJ)V", "Landroidx/compose/material3/AnalogTimePickerState;", "", "autoSwitchToMinute", "o0", "(Landroidx/compose/material3/AnalogTimePickerState;FFFZJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "A", "(Landroidx/compose/material3/AnalogTimePickerState;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/TimePickerColors;ZLandroidx/compose/runtime/Composer;II)V", "l", "o", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material3/TimePickerColors;Landroidx/compose/material3/TimePickerState;Landroidx/compose/runtime/Composer;I)V", "j", "(Landroidx/compose/material3/TimePickerState;Landroidx/compose/material3/TimePickerColors;Landroidx/compose/runtime/Composer;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/ui/Modifier;Landroidx/compose/material3/TimePickerState;Landroidx/compose/material3/TimePickerColors;Landroidx/compose/runtime/Composer;I)V", "z", "Landroidx/compose/ui/layout/MeasurePolicy;", "measurePolicy", "Landroidx/compose/ui/graphics/Shape;", "startShape", "endShape", "m", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material3/TimePickerState;Landroidx/compose/material3/TimePickerColors;Landroidx/compose/ui/layout/MeasurePolicy;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/runtime/Composer;I)V", "checked", "shape", "Lkotlin/Function0;", "onClick", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "content", "(ZLandroidx/compose/ui/graphics/Shape;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/TimePickerColors;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "i", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "", "value", "Landroidx/compose/material3/TimePickerSelectionMode;", "selection", "w", "(Landroidx/compose/ui/Modifier;ILandroidx/compose/material3/TimePickerState;ILandroidx/compose/material3/TimePickerColors;Landroidx/compose/runtime/Composer;I)V", "c", "(Landroidx/compose/material3/AnalogTimePickerState;Landroidx/compose/material3/TimePickerColors;ZLandroidx/compose/runtime/Composer;I)V", "j0", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material3/AnalogTimePickerState;Landroidx/compose/material3/TimePickerColors;)Landroidx/compose/ui/Modifier;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/Modifier;Landroidx/compose/material3/AnalogTimePickerState;IZLandroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/text/input/TextFieldValue;", "prevValue", AppLovinMediationProvider.MAX, "Lkotlin/ParameterName;", "name", "onNewValue", "p0", "(ILandroidx/compose/material3/TimePickerState;Landroidx/compose/ui/text/input/TextFieldValue;Landroidx/compose/ui/text/input/TextFieldValue;ILkotlin/jvm/functions/Function1;)V", "onValueChange", "Landroidx/compose/foundation/text/KeyboardOptions;", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardActions;", "keyboardActions", "u", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/TimePickerState;ILandroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;Landroidx/compose/material3/TimePickerColors;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/unit/Dp;", "radius", "a", "(Landroidx/compose/ui/Modifier;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "is24Hour", "number", "", "n0", "(IZILandroidx/compose/runtime/Composer;I)Ljava/lang/String;", "x1", "y1", "x2", "y2", "i0", "(FFII)F", "h0", "(FF)F", "visible", "q0", "(Landroidx/compose/ui/Modifier;Z)Landroidx/compose/ui/Modifier;", "F", "OuterCircleSizeRadius", "InnerCircleRadius", "ClockDisplayBottomMargin", "ClockFaceBottomMargin", "e", "DisplaySeparatorWidth", "f", "SupportLabelTop", "g", "TimeInputBottomPadding", "h", "MaxDistance", "MinimumInteractiveSize", "Landroidx/collection/IntList;", "Landroidx/collection/IntList;", "Minutes", "Hours", "ExtraHours", "PeriodToggleMargin", "k0", "(Landroidx/compose/material3/TimePickerState;)I", "hourForDisplay", "Landroidx/compose/ui/unit/DpOffset;", "l0", "(Landroidx/compose/material3/AnalogTimePickerState;)J", "selectorPos", "a11yServicesEnabled", "hourValue", "minuteValue", "Landroidx/compose/ui/geometry/Offset;", "parentCenter", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TimePickerKt {

    /* JADX INFO: renamed from: d */
    private static final float f21517d;

    /* JADX INFO: renamed from: e */
    private static final float f21518e;

    /* JADX INFO: renamed from: g */
    private static final float f21520g;

    /* JADX INFO: renamed from: k */
    private static final IntList f21524k;

    /* JADX INFO: renamed from: l */
    private static final IntList f21525l;

    /* JADX INFO: renamed from: m */
    private static final float f21526m;

    /* JADX INFO: renamed from: a */
    private static final float f21514a = C1840Dp.m23553h(101);

    /* JADX INFO: renamed from: b */
    private static final float f21515b = C1840Dp.m23553h(69);

    /* JADX INFO: renamed from: c */
    private static final float f21516c = C1840Dp.m23553h(36);

    /* JADX INFO: renamed from: f */
    private static final float f21519f = C1840Dp.m23553h(7);

    /* JADX INFO: renamed from: h */
    private static final float f21521h = C1840Dp.m23553h(74);

    /* JADX INFO: renamed from: i */
    private static final float f21522i = C1840Dp.m23553h(48);

    /* JADX INFO: renamed from: j */
    private static final IntList f21523j = IntListKt.m2270b(0, 5, 10, 15, 20, 25, 30, 35, 40, 45, 50, 55);

    static {
        float f3 = 24;
        f21517d = C1840Dp.m23553h(f3);
        f21518e = C1840Dp.m23553h(f3);
        f21520g = C1840Dp.m23553h(f3);
        IntList intListM2270b = IntListKt.m2270b(12, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11);
        f21524k = intListM2270b;
        MutableIntList mutableIntList = new MutableIntList(intListM2270b.get_size());
        int[] iArr = intListM2270b.content;
        int i3 = intListM2270b._size;
        for (int i4 = 0; i4 < i3; i4++) {
            mutableIntList.m2378i((iArr[i4] % 12) + 12);
        }
        f21525l = mutableIntList;
        f21526m = C1840Dp.m23553h(12);
    }

    /* JADX INFO: renamed from: A */
    public static final void m13216A(final AnalogTimePickerState analogTimePickerState, Modifier modifier, TimePickerColors timePickerColors, final boolean z2, Composer composer, final int i3, final int i4) {
        int i5;
        Composer composerMo14944y = composer.mo14944y(1249591487);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(analogTimePickerState) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i6 = 2 & i4;
        if (i6 != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14935p(modifier) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= ((i4 & 4) == 0 && composerMo14944y.mo14935p(timePickerColors)) ? 256 : 128;
        }
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i5 |= composerMo14944y.mo14938s(z2) ? C13781a.f101803n : 1024;
        }
        if ((i5 & 1171) == 1170 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) == 0 || composerMo14944y.mo14931l()) {
                if (i6 != 0) {
                    modifier = Modifier.INSTANCE;
                }
                if ((i4 & 4) != 0) {
                    timePickerColors = TimePickerDefaults.f21513a.m13213a(composerMo14944y, 6);
                    i5 &= -897;
                }
            } else {
                composerMo14944y.mo14930k();
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1249591487, i5, -1, "androidx.compose.material3.VerticalTimePicker (TimePicker.kt:929)");
            }
            Modifier modifierM21748d = SemanticsModifierKt.m21748d(modifier, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$VerticalTimePicker$1
                /* JADX INFO: renamed from: b */
                public final void m13337b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    SemanticsPropertiesKt.m21845B0(semanticsPropertyReceiver, true);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m13337b((SemanticsPropertyReceiver) obj);
                    return Unit.f175455a;
                }
            }, 1, null);
            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16915g(), composerMo14944y, 48);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM21748d);
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion.m19969a();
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
            Updater.m15877e(composerM15873a, measurePolicyM5098a, companion.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
            Function2 function2M19970b = companion.m19970b();
            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
            int i7 = i5 >> 3;
            int i8 = (i5 & 14) | (i7 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
            m13283y(analogTimePickerState, timePickerColors, composerMo14944y, i8);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            SpacerKt.m5502a(SizeKt.m5463i(companion2, f21516c), composerMo14944y, 6);
            m13246c(analogTimePickerState, timePickerColors, z2, composerMo14944y, i8 | (i7 & 896));
            SpacerKt.m5502a(SizeKt.m5463i(companion2, f21517d), composerMo14944y, 6);
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        final Modifier modifier2 = modifier;
        final TimePickerColors timePickerColors2 = timePickerColors;
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$VerticalTimePicker$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13338b(Composer composer2, int i9) {
                    TimePickerKt.m13216A(analogTimePickerState, modifier2, timePickerColors2, z2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13338b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m13242a(Modifier modifier, final float f3, final Function2 function2, Composer composer, final int i3, final int i4) {
        int i5;
        Composer composerMo14944y = composer.mo14944y(1548175696);
        int i6 = i4 & 1;
        if (i6 != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14939t(f3) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14911N(function2) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (i6 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1548175696, i5, -1, "androidx.compose.material3.CircularLayout (TimePicker.kt:1870)");
            }
            boolean z2 = (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32;
            Object objMo14909L = composerMo14944y.mo14909L();
            if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new MeasurePolicy() { // from class: androidx.compose.material3.TimePickerKt$CircularLayout$1$1
                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: a */
                    public final MeasureResult mo2693a(MeasureScope measureScope, List list, final long j3) {
                        Object obj;
                        Object obj2;
                        final float fMo4383D1 = measureScope.mo4383D1(f3);
                        long jM23510d = Constraints.m23510d(j3, 0, 0, 0, 0, 10, null);
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        int i7 = 0;
                        for (int i8 = 0; i8 < size; i8++) {
                            Object obj3 = list.get(i8);
                            Measurable measurable = (Measurable) obj3;
                            if (LayoutIdKt.m19666a(measurable) != LayoutId.Selector && LayoutIdKt.m19666a(measurable) != LayoutId.InnerCircle) {
                                arrayList.add(obj3);
                            }
                        }
                        final ArrayList arrayList2 = new ArrayList(arrayList.size());
                        int size2 = arrayList.size();
                        for (int i9 = 0; i9 < size2; i9++) {
                            arrayList2.add(((Measurable) arrayList.get(i9)).mo19637f0(jM23510d));
                        }
                        int size3 = list.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 >= size3) {
                                obj = null;
                                break;
                            }
                            obj = list.get(i10);
                            if (LayoutIdKt.m19666a((Measurable) obj) == LayoutId.Selector) {
                                break;
                            }
                            i10++;
                        }
                        Measurable measurable2 = (Measurable) obj;
                        int size4 = list.size();
                        while (true) {
                            if (i7 >= size4) {
                                obj2 = null;
                                break;
                            }
                            obj2 = list.get(i7);
                            if (LayoutIdKt.m19666a((Measurable) obj2) == LayoutId.InnerCircle) {
                                break;
                            }
                            i7++;
                        }
                        Measurable measurable3 = (Measurable) obj2;
                        final float size5 = 6.2831855f / arrayList2.size();
                        Placeable placeableMo19637f0 = measurable2 != null ? measurable2.mo19637f0(jM23510d) : null;
                        final Placeable placeableMo19637f1 = measurable3 != null ? measurable3.mo19637f0(jM23510d) : null;
                        final Placeable placeable = placeableMo19637f0;
                        return AbstractC1627e.m19872b(measureScope, Constraints.m23520n(j3), Constraints.m23519m(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.TimePickerKt$CircularLayout$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13285b(Placeable.PlacementScope placementScope) {
                                Placeable placeable2 = placeable;
                                if (placeable2 != null) {
                                    Placeable.PlacementScope.m19798i(placementScope, placeable2, 0, 0, 0.0f, 4, null);
                                }
                                List list2 = arrayList2;
                                long j4 = j3;
                                float f4 = fMo4383D1;
                                float f5 = size5;
                                int size6 = list2.size();
                                int i11 = 0;
                                while (i11 < size6) {
                                    Placeable placeable3 = (Placeable) list2.get(i11);
                                    double d3 = f4;
                                    double d4 = ((double) (i11 * f5)) - 1.5707963267948966d;
                                    Placeable.PlacementScope.m19798i(placementScope, placeable3, MathKt.m151830c((Math.cos(d4) * d3) + ((double) ((Constraints.m23518l(j4) / 2) - (placeable3.getWidth() / 2)))), MathKt.m151830c((d3 * Math.sin(d4)) + ((double) ((Constraints.m23517k(j4) / 2) - (placeable3.getHeight() / 2)))), 0.0f, 4, null);
                                    i11++;
                                    list2 = list2;
                                    j4 = j4;
                                }
                                Placeable placeable4 = placeableMo19637f1;
                                if (placeable4 != null) {
                                    Placeable.PlacementScope.m19798i(placementScope, placeable4, (Constraints.m23520n(j3) - placeableMo19637f1.getWidth()) / 2, (Constraints.m23519m(j3) - placeableMo19637f1.getHeight()) / 2, 0.0f, 4, null);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj4) {
                                m13285b((Placeable.PlacementScope) obj4);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: b */
                    public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i7) {
                        return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i7);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: c */
                    public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i7) {
                        return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i7);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: d */
                    public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i7) {
                        return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i7);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: g */
                    public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i7) {
                        return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i7);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) objMo14909L;
            int i7 = ((i5 >> 6) & 14) | ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifier);
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion.m19969a();
            int i8 = ((i7 << 6) & 896) | 6;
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
            Updater.m15877e(composerM15873a, measurePolicy, companion.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
            Function2 function2M19970b = companion.m19970b();
            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
            function2.invoke(composerMo14944y, Integer.valueOf((i8 >> 6) & 14));
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        final Modifier modifier2 = modifier;
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$CircularLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13286b(Composer composer2, int i9) {
                    TimePickerKt.m13242a(modifier2, f3, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13286b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m13244b(final TimePickerState timePickerState, final TimePickerColors timePickerColors, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(-934561141);
        if ((i3 & 6) == 0) {
            i4 = ((i3 & 8) == 0 ? composerMo14944y.mo14935p(timePickerState) : composerMo14944y.mo14911N(timePickerState) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14935p(timePickerColors) ? 32 : 16;
        }
        if ((i4 & 19) == 18 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-934561141, i4, -1, "androidx.compose.material3.ClockDisplayNumbers (TimePicker.kt:1126)");
            }
            CompositionLocalKt.m15170c(new ProvidedValue[]{TextKt.m13182f().m15383d(TypographyKt.m13460c(TimePickerTokens.f24374a.m14713x(), composerMo14944y, 6)), CompositionLocalsKt.m21165k().m15383d(LayoutDirection.Ltr)}, ComposableLambdaKt.m16516e(-477913269, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$ClockDisplayNumbers$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13287b(Composer composer2, int i5) {
                    if ((i5 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-477913269, i5, -1, "androidx.compose.material3.ClockDisplayNumbers.<anonymous> (TimePicker.kt:1132)");
                    }
                    TimePickerState timePickerState2 = timePickerState;
                    TimePickerColors timePickerColors2 = timePickerColors;
                    Modifier.Companion companion = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l(), composer2, 0);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion);
                    ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a = companion2.m19969a();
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
                    Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                    Function2 function2M19970b = companion2.m19970b();
                    if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                    RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                    TimePickerTokens timePickerTokens = TimePickerTokens.f24374a;
                    Modifier modifierM5476v = SizeKt.m5476v(companion, timePickerTokens.m14712w(), timePickerTokens.m14710u());
                    int iM13263k0 = TimePickerKt.m13263k0(timePickerState2);
                    TimePickerSelectionMode.Companion companion3 = TimePickerSelectionMode.INSTANCE;
                    TimePickerKt.m13281w(modifierM5476v, iM13263k0, timePickerState2, companion3.m13361a(), timePickerColors2, composer2, 3078);
                    TimePickerKt.m13258i(SizeKt.m5476v(companion, TimePickerKt.f21518e, timePickerTokens.m14708s()), composer2, 6);
                    TimePickerKt.m13281w(SizeKt.m5476v(companion, timePickerTokens.m14712w(), timePickerTokens.m14710u()), timePickerState2.mo10754h(), timePickerState2, companion3.m13362b(), timePickerColors2, composer2, 3078);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13287b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$ClockDisplayNumbers$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13288b(Composer composer2, int i5) {
                    TimePickerKt.m13244b(timePickerState, timePickerColors, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13288b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m13246c(final AnalogTimePickerState analogTimePickerState, final TimePickerColors timePickerColors, final boolean z2, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(-1170157036);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14911N(analogTimePickerState) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14935p(timePickerColors) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14938s(z2) ? 256 : 128;
        }
        if ((i4 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1170157036, i4, -1, "androidx.compose.material3.ClockFace (TimePicker.kt:1512)");
            }
            CrossfadeKt.m2824b(analogTimePickerState.m10757u(), m13261j0(SizeKt.m5474t(BackgroundKt.m3851a(Modifier.INSTANCE, timePickerColors.getClockDialColor(), RoundedCornerShapeKt.m6881f()).mo2732j0(new ClockDialModifier(analogTimePickerState, z2, analogTimePickerState.mo10751e(), null)), TimePickerTokens.f24374a.m14691b()), analogTimePickerState, timePickerColors), AnimationSpecKt.m3258n(200, 0, null, 6, null), null, ComposableLambdaKt.m16516e(-1022006568, true, new Function3<IntList, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$ClockFace$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX INFO: renamed from: b */
                public final void m13289b(final IntList intList, Composer composer2, int i5) {
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1022006568, i5, -1, "androidx.compose.material3.ClockFace.<anonymous> (TimePicker.kt:1522)");
                    }
                    Modifier modifierM21748d = SemanticsModifierKt.m21748d(SizeKt.m5474t(Modifier.INSTANCE, TimePickerTokens.f24374a.m14691b()), false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$ClockFace$1.1
                        /* JADX INFO: renamed from: b */
                        public final void m13290b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21871X(semanticsPropertyReceiver);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m13290b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    }, 1, null);
                    float f3 = TimePickerKt.f21514a;
                    final TimePickerColors timePickerColors2 = timePickerColors;
                    final AnalogTimePickerState analogTimePickerState2 = analogTimePickerState;
                    final boolean z3 = z2;
                    TimePickerKt.m13242a(modifierM21748d, f3, ComposableLambdaKt.m16516e(-320307952, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$ClockFace$1.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13291b(Composer composer3, int i6) {
                            if ((i6 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-320307952, i6, -1, "androidx.compose.material3.ClockFace.<anonymous>.<anonymous> (TimePicker.kt:1526)");
                            }
                            ProvidedValue providedValueM15383d = ContentColorKt.m11360a().m15383d(Color.m17822h(timePickerColors2.m13205a(false)));
                            final IntList intList2 = intList;
                            final AnalogTimePickerState analogTimePickerState3 = analogTimePickerState2;
                            final boolean z4 = z3;
                            CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(1992872400, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt.ClockFace.1.2.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m13292b(Composer composer4, int i7) {
                                    if ((i7 & 3) == 2 && composer4.mo14921b()) {
                                        composer4.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1992872400, i7, -1, "androidx.compose.material3.ClockFace.<anonymous>.<anonymous>.<anonymous> (TimePicker.kt:1529)");
                                    }
                                    composer4.mo14936q(1547046870);
                                    int i8 = intList2.get_size();
                                    AnalogTimePickerState analogTimePickerState4 = analogTimePickerState3;
                                    IntList intList3 = intList2;
                                    boolean z5 = z4;
                                    for (final int i9 = 0; i9 < i8; i9++) {
                                        int iM2263a = (!analogTimePickerState4.getIs24hour() || TimePickerSelectionMode.m13357f(analogTimePickerState4.mo10751e(), TimePickerSelectionMode.INSTANCE.m13362b())) ? intList3.m2263a(i9) : intList3.m2263a(i9) % 12;
                                        Modifier.Companion companion = Modifier.INSTANCE;
                                        boolean zMo14940u = composer4.mo14940u(i9);
                                        Object objMo14909L = composer4.mo14909L();
                                        if (zMo14940u || objMo14909L == Composer.INSTANCE.m14946a()) {
                                            objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$ClockFace$1$2$1$1$1$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(1);
                                                }

                                                /* JADX INFO: renamed from: b */
                                                public final void m13293b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                                    SemanticsPropertiesKt.m21847C0(semanticsPropertyReceiver, i9);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                    m13293b((SemanticsPropertyReceiver) obj);
                                                    return Unit.f175455a;
                                                }
                                            };
                                            composer4.mo14902E(objMo14909L);
                                        }
                                        TimePickerKt.m13248d(SemanticsModifierKt.m21748d(companion, false, (Function1) objMo14909L, 1, null), analogTimePickerState4, iM2263a, z5, composer4, 0);
                                    }
                                    composer4.mo14933n();
                                    if (TimePickerSelectionMode.m13357f(analogTimePickerState3.mo10751e(), TimePickerSelectionMode.INSTANCE.m13361a()) && analogTimePickerState3.getIs24hour()) {
                                        Modifier modifierM3851a = BackgroundKt.m3851a(SizeKt.m5474t(LayoutIdKt.m19667b(Modifier.INSTANCE, LayoutId.InnerCircle), TimePickerTokens.f24374a.m14691b()), Color.INSTANCE.m17841e(), RoundedCornerShapeKt.m6881f());
                                        float f4 = TimePickerKt.f21515b;
                                        final AnalogTimePickerState analogTimePickerState5 = analogTimePickerState3;
                                        final boolean z6 = z4;
                                        TimePickerKt.m13242a(modifierM3851a, f4, ComposableLambdaKt.m16516e(-205464413, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt.ClockFace.1.2.1.2
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(2);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m13294b(Composer composer5, int i10) {
                                                if ((i10 & 3) == 2 && composer5.mo14921b()) {
                                                    composer5.mo14930k();
                                                    return;
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15078S(-205464413, i10, -1, "androidx.compose.material3.ClockFace.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TimePicker.kt:1552)");
                                                }
                                                int i11 = TimePickerKt.f21525l.get_size();
                                                AnalogTimePickerState analogTimePickerState6 = analogTimePickerState5;
                                                boolean z7 = z6;
                                                for (final int i12 = 0; i12 < i11; i12++) {
                                                    int iM2263a2 = TimePickerKt.f21525l.m2263a(i12);
                                                    Modifier.Companion companion2 = Modifier.INSTANCE;
                                                    boolean zMo14940u2 = composer5.mo14940u(i12);
                                                    Object objMo14909L2 = composer5.mo14909L();
                                                    if (zMo14940u2 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                                        objMo14909L2 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$ClockFace$1$2$1$2$1$1$1
                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            {
                                                                super(1);
                                                            }

                                                            /* JADX INFO: renamed from: b */
                                                            public final void m13295b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                                                SemanticsPropertiesKt.m21847C0(semanticsPropertyReceiver, 12 + i12);
                                                            }

                                                            @Override // kotlin.jvm.functions.Function1
                                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                                m13295b((SemanticsPropertyReceiver) obj);
                                                                return Unit.f175455a;
                                                            }
                                                        };
                                                        composer5.mo14902E(objMo14909L2);
                                                    }
                                                    TimePickerKt.m13248d(SemanticsModifierKt.m21748d(companion2, false, (Function1) objMo14909L2, 1, null), analogTimePickerState6, iM2263a2, z7, composer5, 0);
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15077R();
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                m13294b((Composer) obj, ((Number) obj2).intValue());
                                                return Unit.f175455a;
                                            }
                                        }, composer4, 54), composer4, 432, 0);
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m13292b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54), composer3, ProvidedValue.f24868i | 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13291b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, 432, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    m13289b((IntList) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, 24960, 8);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$ClockFace$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13296b(Composer composer2, int i5) {
                    TimePickerKt.m13246c(analogTimePickerState, timePickerColors, z2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13296b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m13248d(final Modifier modifier, final AnalogTimePickerState analogTimePickerState, final int i3, final boolean z2, Composer composer, final int i4) {
        int i5;
        final MutableState mutableState;
        final MutableState mutableState2;
        Composer composer2;
        Composer composerMo14944y = composer.mo14944y(-206784607);
        if ((i4 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(analogTimePickerState) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= composerMo14944y.mo14940u(i3) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= composerMo14944y.mo14938s(z2) ? C13781a.f101803n : 1024;
        }
        int i6 = i5;
        if ((i6 & 1171) == 1170 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            composer2 = composerMo14944y;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-206784607, i6, -1, "androidx.compose.material3.ClockText (TimePicker.kt:1638)");
            }
            TextStyle textStyleM13460c = TypographyKt.m13460c(TimePickerTokens.f24374a.m14692c(), composerMo14944y, 6);
            final float fMo4383D1 = ((Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f21521h);
            Object objMo14909L = composerMo14944y.mo14909L();
            Composer.Companion companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotStateKt__SnapshotStateKt.m15856e(Offset.m17453d(Offset.INSTANCE.m17474c()), null, 2, null);
                composerMo14944y.mo14902E(objMo14909L);
            }
            MutableState mutableState3 = (MutableState) objMo14909L;
            Object objMo14909L2 = composerMo14944y.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(IntOffset.m23595b(IntOffset.INSTANCE.m23609a()), null, 2, null);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            MutableState mutableState4 = (MutableState) objMo14909L2;
            Object objMo14909L3 = composerMo14944y.mo14909L();
            if (objMo14909L3 == companion.m14946a()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller);
                objMo14909L3 = compositionScopedCoroutineScopeCanceller;
            }
            final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L3).getCoroutineScope();
            final String strM13269n0 = m13269n0(analogTimePickerState.mo10751e(), analogTimePickerState.getIs24hour(), i3, composerMo14944y, i6 & 896);
            String strM10990c = CalendarLocale_jvmKt.m10990c(i3, 0, 0, false, 7, null);
            final boolean zM151739e = TimePickerSelectionMode.m13357f(analogTimePickerState.mo10751e(), TimePickerSelectionMode.INSTANCE.m13362b()) ? Intrinsics.m151739e(CalendarLocale_jvmKt.m10990c(analogTimePickerState.mo10754h(), 0, 0, false, 7, null), strM10990c) : Intrinsics.m151739e(CalendarLocale_jvmKt.m10990c(analogTimePickerState.mo10747a(), 0, 0, false, 7, null), strM10990c);
            Alignment alignmentM16913e = Alignment.INSTANCE.m16913e();
            Modifier modifierM5474t = SizeKt.m5474t(InteractiveComponentSizeKt.m11928b(modifier), f21522i);
            Object objMo14909L4 = composerMo14944y.mo14909L();
            if (objMo14909L4 == companion.m14946a()) {
                mutableState = mutableState4;
                mutableState2 = mutableState3;
                objMo14909L4 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.TimePickerKt$ClockText$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13297b(LayoutCoordinates layoutCoordinates) {
                        MutableState mutableState5 = mutableState;
                        LayoutCoordinates layoutCoordinatesMo19646M = layoutCoordinates.mo19646M();
                        TimePickerKt.m13256h(mutableState5, layoutCoordinatesMo19646M != null ? IntSizeKt.m23643b(layoutCoordinatesMo19646M.mo19651a()) : IntOffset.INSTANCE.m23609a());
                        TimePickerKt.m13252f(mutableState2, LayoutCoordinatesKt.m19656a(layoutCoordinates).m17494m());
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m13297b((LayoutCoordinates) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L4);
            } else {
                mutableState = mutableState4;
                mutableState2 = mutableState3;
            }
            final MutableState mutableState5 = mutableState2;
            Modifier modifierM4063b = FocusableKt.m4063b(OnGloballyPositionedModifierKt.m19765a(modifierM5474t, (Function1) objMo14909L4), false, null, 3, null);
            boolean zMo14911N = composerMo14944y.mo14911N(coroutineScope) | composerMo14944y.mo14911N(analogTimePickerState) | composerMo14944y.mo14939t(fMo4383D1) | ((i6 & 7168) == 2048) | composerMo14944y.mo14938s(zM151739e);
            Object objMo14909L5 = composerMo14944y.mo14909L();
            if (zMo14911N || objMo14909L5 == companion.m14946a()) {
                final MutableState mutableState6 = mutableState;
                Function1<SemanticsPropertyReceiver, Unit> function1 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$ClockText$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13298b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        final CoroutineScope coroutineScope2 = coroutineScope;
                        final AnalogTimePickerState analogTimePickerState2 = analogTimePickerState;
                        final float f3 = fMo4383D1;
                        final boolean z3 = z2;
                        final MutableState mutableState7 = mutableState5;
                        final MutableState mutableState8 = mutableState6;
                        SemanticsPropertiesKt.m21924z(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material3.TimePickerKt$ClockText$2$1.1

                            /* JADX INFO: renamed from: androidx.compose.material3.TimePickerKt$ClockText$2$1$1$1, reason: invalid class name */
                            /* JADX INFO: loaded from: classes3.dex */
                            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                            @DebugMetadata(m151440c = "androidx.compose.material3.TimePickerKt$ClockText$2$1$1$1", m151441f = "TimePicker.kt", m151442l = {1674}, m151443m = "invokeSuspend")
                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                                /* JADX INFO: renamed from: l */
                                int f21578l;

                                /* JADX INFO: renamed from: m */
                                final /* synthetic */ AnalogTimePickerState f21579m;

                                /* JADX INFO: renamed from: n */
                                final /* synthetic */ float f21580n;

                                /* JADX INFO: renamed from: o */
                                final /* synthetic */ boolean f21581o;

                                /* JADX INFO: renamed from: p */
                                final /* synthetic */ MutableState f21582p;

                                /* JADX INFO: renamed from: q */
                                final /* synthetic */ MutableState f21583q;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                AnonymousClass1(AnalogTimePickerState analogTimePickerState, float f3, boolean z2, MutableState mutableState, MutableState mutableState2, Continuation continuation) {
                                    super(2, continuation);
                                    this.f21579m = analogTimePickerState;
                                    this.f21580n = f3;
                                    this.f21581o = z2;
                                    this.f21582p = mutableState;
                                    this.f21583q = mutableState2;
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Continuation create(Object obj, Continuation continuation) {
                                    return new AnonymousClass1(this.f21579m, this.f21580n, this.f21581o, this.f21582p, this.f21583q, continuation);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    Object objF = IntrinsicsKt.m151432f();
                                    int i3 = this.f21578l;
                                    if (i3 == 0) {
                                        ResultKt.m150695b(obj);
                                        AnalogTimePickerState analogTimePickerState = this.f21579m;
                                        float fM17462m = Offset.m17462m(TimePickerKt.m13250e(this.f21582p));
                                        float fM17463n = Offset.m17463n(TimePickerKt.m13250e(this.f21582p));
                                        float f3 = this.f21580n;
                                        boolean z2 = this.f21581o;
                                        long jM13254g = TimePickerKt.m13254g(this.f21583q);
                                        this.f21578l = 1;
                                        if (TimePickerKt.m13271o0(analogTimePickerState, fM17462m, fM17463n, f3, z2, jM13254g, this) == objF) {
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
                                BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new AnonymousClass1(analogTimePickerState2, f3, z3, mutableState7, mutableState8, null), 3, null);
                                return Boolean.TRUE;
                            }
                        }, 1, null);
                        SemanticsPropertiesKt.m21901n0(semanticsPropertyReceiver, zM151739e);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m13298b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(function1);
                objMo14909L5 = function1;
            }
            Modifier modifierM21747c = SemanticsModifierKt.m21747c(modifierM4063b, true, (Function1) objMo14909L5);
            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(alignmentM16913e, false);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM21747c);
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
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
            Modifier.Companion companion3 = Modifier.INSTANCE;
            boolean zMo14935p = composerMo14944y.mo14935p(strM13269n0);
            Object objMo14909L6 = composerMo14944y.mo14909L();
            if (zMo14935p || objMo14909L6 == companion.m14946a()) {
                objMo14909L6 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$ClockText$3$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13299b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13269n0);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m13299b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L6);
            }
            Modifier modifierM21745a = SemanticsModifierKt.m21745a(companion3, (Function1) objMo14909L6);
            composer2 = composerMo14944y;
            TextKt.m13179c(strM10990c, modifierM21745a, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyleM13460c, composer2, 0, 0, 65532);
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$ClockText$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13300b(Composer composer3, int i7) {
                    TimePickerKt.m13248d(modifier, analogTimePickerState, i3, z2, composer3, RecomposeScopeImplKt.m15433a(i4 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13300b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final long m13250e(MutableState mutableState) {
        return ((Offset) mutableState.getValue()).getPackedValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m13252f(MutableState mutableState, long j3) {
        mutableState.setValue(Offset.m17453d(j3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final long m13254g(MutableState mutableState) {
        return ((IntOffset) mutableState.getValue()).getPackedValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m13256h(MutableState mutableState, long j3) {
        mutableState.setValue(IntOffset.m23595b(j3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public static final float m13257h0(float f3, float f4) {
        float fAtan2 = ((float) Math.atan2(f3, f4)) - 1.5707964f;
        return fAtan2 < 0.0f ? fAtan2 + 6.2831855f : fAtan2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m13258i(final Modifier modifier, Composer composer, final int i3) {
        int i4;
        Composer composer2;
        Composer composerMo14944y = composer.mo14944y(2100674302);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i4 & 3) == 2 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            composer2 = composerMo14944y;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(2100674302, i4, -1, "androidx.compose.material3.DisplaySeparator (TimePicker.kt:1324)");
            }
            TextStyle textStyle = (TextStyle) composerMo14944y.mo14900C(TextKt.m13182f());
            TextStyle textStyleM22422b = textStyle.m22422b((15695871 & 1) != 0 ? textStyle.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? textStyle.spanStyle.getFontSize() : 0L, (15695871 & 4) != 0 ? textStyle.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? textStyle.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? textStyle.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? textStyle.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? textStyle.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? textStyle.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? textStyle.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? textStyle.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? textStyle.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? textStyle.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? textStyle.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? textStyle.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? textStyle.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? textStyle.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m23421a(), (15695871 & 65536) != 0 ? textStyle.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? textStyle.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? textStyle.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? textStyle.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? textStyle.paragraphStyle.getLineHeightStyle() : new LineHeightStyle(LineHeightStyle.Alignment.INSTANCE.m23391a(), LineHeightStyle.Trim.INSTANCE.m23404a(), null), (15695871 & 2097152) != 0 ? textStyle.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? textStyle.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? textStyle.paragraphStyle.getTextMotion() : null);
            Modifier modifierM21745a = SemanticsModifierKt.m21745a(modifier, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$DisplaySeparator$1
                /* JADX INFO: renamed from: b */
                public final void m13301b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m13301b((SemanticsPropertyReceiver) obj);
                    return Unit.f175455a;
                }
            });
            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM21745a);
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion.m19969a();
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
            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
            Function2 function2M19970b = companion.m19970b();
            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
            composer2 = composerMo14944y;
            TextKt.m13179c(StringUtils.PROCESS_POSTFIX_DELIMITER, null, ColorSchemeKt.m11251g(TimeInputTokens.f24322a.m14685g(), composerMo14944y, 6), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyleM22422b, composer2, 6, 0, 65530);
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$DisplaySeparator$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13302b(Composer composer3, int i5) {
                    TimePickerKt.m13258i(modifier, composer3, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13302b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: i0 */
    private static final float m13259i0(float f3, float f4, int i3, int i4) {
        return (float) Math.hypot(i3 - f3, i4 - f4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final void m13260j(final TimePickerState timePickerState, final TimePickerColors timePickerColors, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(755539561);
        if ((i3 & 6) == 0) {
            i4 = ((i3 & 8) == 0 ? composerMo14944y.mo14935p(timePickerState) : composerMo14944y.mo14911N(timePickerState) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14935p(timePickerColors) ? 32 : 16;
        }
        if ((i4 & 19) == 18 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(755539561, i4, -1, "androidx.compose.material3.HorizontalClockDisplay (TimePicker.kt:1086)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM5021b = Arrangement.f7231a.m5021b();
            Modifier.Companion companion = Modifier.INSTANCE;
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(horizontalOrVerticalM5021b, companion2.m16919k(), composerMo14944y, 6);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, companion);
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion3.m19969a();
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
            Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
            Function2 function2M19970b = companion3.m19970b();
            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
            m13244b(timePickerState, timePickerColors, composerMo14944y, i4 & WebSocketProtocol.PAYLOAD_SHORT);
            composerMo14944y.mo14936q(919638492);
            if (!timePickerState.getIs24hour()) {
                Modifier modifierM5395m = PaddingKt.m5395m(companion, 0.0f, f21526m, 0.0f, 0.0f, 13, null);
                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                int iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5395m);
                Function0 function0M19969a2 = companion3.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a2);
                } else {
                    composerMo14944y.mo14924e();
                }
                Composer composerM15873a2 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion3.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                Function2 function2M19970b2 = companion3.m19970b();
                if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                TimePickerTokens timePickerTokens = TimePickerTokens.f24374a;
                int i5 = i4 << 3;
                m13262k(SizeKt.m5476v(companion, timePickerTokens.m14702m(), timePickerTokens.m14701l()), timePickerState, timePickerColors, composerMo14944y, (i5 & 896) | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6);
                composerMo14944y.mo14926g();
            }
            composerMo14944y.mo14933n();
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$HorizontalClockDisplay$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13303b(Composer composer2, int i6) {
                    TimePickerKt.m13260j(timePickerState, timePickerColors, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13303b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: j0 */
    private static final Modifier m13261j0(Modifier modifier, final AnalogTimePickerState analogTimePickerState, final TimePickerColors timePickerColors) {
        return DrawModifierKt.m17140d(modifier, new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.material3.TimePickerKt$drawSelector$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m13339b(ContentDrawScope contentDrawScope) {
                long jM17475a = OffsetKt.m17475a(contentDrawScope.mo4383D1(DpOffset.m23571f(TimePickerKt.m13265l0(analogTimePickerState))), contentDrawScope.mo4383D1(DpOffset.m23572g(TimePickerKt.m13265l0(analogTimePickerState))));
                TimePickerTokens timePickerTokens = TimePickerTokens.f24374a;
                float f3 = 2;
                float fMo4383D1 = contentDrawScope.mo4383D1(timePickerTokens.m14696g()) / f3;
                long selectorColor = timePickerColors.getSelectorColor();
                long jM17837a = Color.INSTANCE.m17837a();
                BlendMode.Companion companion = BlendMode.INSTANCE;
                DrawScope.CC.m18464f(contentDrawScope, jM17837a, fMo4383D1, jM17475a, 0.0f, null, null, companion.m17757a(), 56, null);
                contentDrawScope.mo18457J0();
                DrawScope.CC.m18464f(contentDrawScope, selectorColor, fMo4383D1, jM17475a, 0.0f, null, null, companion.m17756C(), 56, null);
                DrawScope.CC.m18468j(contentDrawScope, selectorColor, androidx.compose.p005ui.geometry.SizeKt.m17545b(contentDrawScope.mo18415b()), Offset.m17466q(jM17475a, OffsetKt.m17475a(((float) Math.cos(analogTimePickerState.m10758v())) * fMo4383D1, ((float) Math.sin(analogTimePickerState.m10758v())) * fMo4383D1)), contentDrawScope.mo4383D1(timePickerTokens.m14697h()), 0, null, 0.0f, null, companion.m17755B(), PsExtractor.VIDEO_STREAM_MASK, null);
                DrawScope.CC.m18464f(contentDrawScope, selectorColor, contentDrawScope.mo4383D1(timePickerTokens.m14694e()) / f3, androidx.compose.p005ui.geometry.SizeKt.m17545b(contentDrawScope.mo18415b()), 0.0f, null, null, 0, 120, null);
                DrawScope.CC.m18464f(contentDrawScope, timePickerColors.m13205a(true), fMo4383D1, jM17475a, 0.0f, null, null, companion.m17767k(), 56, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m13339b((ContentDrawScope) obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m13262k(final Modifier modifier, final TimePickerState timePickerState, final TimePickerColors timePickerColors, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(1261215927);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= (i3 & 64) == 0 ? composerMo14944y.mo14935p(timePickerState) : composerMo14944y.mo14911N(timePickerState) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14935p(timePickerColors) ? 256 : 128;
        }
        if ((i4 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1261215927, i4, -1, "androidx.compose.material3.HorizontalPeriodToggle (TimePicker.kt:1159)");
            }
            Object objMo14909L = composerMo14944y.mo14909L();
            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new MeasurePolicy() { // from class: androidx.compose.material3.TimePickerKt$HorizontalPeriodToggle$measurePolicy$1$1
                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: a */
                    public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                        int size = list.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            Measurable measurable = (Measurable) list.get(i5);
                            if (Intrinsics.m151739e(LayoutIdKt.m19666a(measurable), "Spacer")) {
                                final Placeable placeableMo19637f0 = measurable.mo19637f0(Constraints.m23510d(j3, 0, measureScope.mo4391b1(TimePickerTokens.f24374a.m14704o()), 0, 0, 12, null));
                                ArrayList arrayList = new ArrayList(list.size());
                                int size2 = list.size();
                                for (int i6 = 0; i6 < size2; i6++) {
                                    Object obj = list.get(i6);
                                    if (!Intrinsics.m151739e(LayoutIdKt.m19666a((Measurable) obj), "Spacer")) {
                                        arrayList.add(obj);
                                    }
                                }
                                final ArrayList arrayList2 = new ArrayList(arrayList.size());
                                int size3 = arrayList.size();
                                for (int i7 = 0; i7 < size3; i7++) {
                                    arrayList2.add(((Measurable) arrayList.get(i7)).mo19637f0(Constraints.m23510d(j3, 0, Constraints.m23518l(j3) / 2, 0, 0, 12, null)));
                                }
                                return AbstractC1627e.m19872b(measureScope, Constraints.m23518l(j3), Constraints.m23517k(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.TimePickerKt$HorizontalPeriodToggle$measurePolicy$1$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m13305b(Placeable.PlacementScope placementScope) {
                                        Placeable.PlacementScope.m19798i(placementScope, (Placeable) arrayList2.get(0), 0, 0, 0.0f, 4, null);
                                        Placeable.PlacementScope.m19798i(placementScope, (Placeable) arrayList2.get(1), ((Placeable) arrayList2.get(0)).getWidth(), 0, 0.0f, 4, null);
                                        Placeable.PlacementScope.m19798i(placementScope, placeableMo19637f0, ((Placeable) arrayList2.get(0)).getWidth() - (placeableMo19637f0.getWidth() / 2), 0, 0.0f, 4, null);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                        m13305b((Placeable.PlacementScope) obj2);
                                        return Unit.f175455a;
                                    }
                                }, 4, null);
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: b */
                    public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i5) {
                        return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i5);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: c */
                    public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i5) {
                        return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i5);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: d */
                    public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i5) {
                        return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i5);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: g */
                    public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i5) {
                        return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i5);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) objMo14909L;
            Shape shapeM12687e = ShapesKt.m12687e(TimePickerTokens.f24374a.m14700k(), composerMo14944y, 6);
            Intrinsics.m151742h(shapeM12687e, "null cannot be cast to non-null type androidx.compose.foundation.shape.CornerBasedShape");
            CornerBasedShape cornerBasedShape = (CornerBasedShape) shapeM12687e;
            m13266m(modifier, timePickerState, timePickerColors, measurePolicy, ShapesKt.m12688f(cornerBasedShape), ShapesKt.m12684b(cornerBasedShape), composerMo14944y, (i4 & 14) | 3072 | (i4 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i4 & 896));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$HorizontalPeriodToggle$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13304b(Composer composer2, int i5) {
                    TimePickerKt.m13262k(modifier, timePickerState, timePickerColors, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13304b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: k0 */
    public static final int m13263k0(TimePickerState timePickerState) {
        if (timePickerState.getIs24hour()) {
            return timePickerState.mo10747a() % 24;
        }
        if (timePickerState.mo10747a() % 12 == 0) {
            return 12;
        }
        return timePickerState.mo10748b() ? timePickerState.mo10747a() - 12 : timePickerState.mo10747a();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Code duplicated, block: B:34:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0071  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:51:0x008b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0092  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a2 A[PHI: r9 r10
      0x00a2: PHI (r9v17 int) = (r9v13 int), (r9v13 int), (r9v18 int) binds: [B:63:0x00ab, B:57:0x009e, B:58:0x00a0] A[DONT_GENERATE, DONT_INLINE]
      0x00a2: PHI (r10v6 androidx.compose.ui.Modifier) = (r10v3 androidx.compose.ui.Modifier), (r10v2 androidx.compose.ui.Modifier), (r10v2 androidx.compose.ui.Modifier) binds: [B:63:0x00ab, B:57:0x009e, B:58:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:60:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:67:0x00be  */
    /* JADX WARN: Code duplicated, block: B:70:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:73:0x0109  */
    /* JADX WARN: Code duplicated, block: B:74:0x010d  */
    /* JADX WARN: Code duplicated, block: B:77:0x012c  */
    /* JADX WARN: Code duplicated, block: B:79:0x013a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0175  */
    /* JADX WARN: Code duplicated, block: B:86:0x0180  */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: l */
    public static final void m13264l(final AnalogTimePickerState analogTimePickerState, Modifier modifier, TimePickerColors timePickerColors, final boolean z2, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        TimePickerColors timePickerColors2;
        int i6;
        TimePickerColors timePickerColorsM13213a;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        final TimePickerColors timePickerColors3;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(1432307537);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(analogTimePickerState) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i7 = i4 & 2;
        if (i7 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                if ((i4 & 4) == 0) {
                    timePickerColors2 = timePickerColors;
                    int i8 = composerMo14944y.mo14935p(timePickerColors2) ? 256 : 128;
                    i5 |= i8;
                } else {
                    timePickerColors2 = timePickerColors;
                }
                i5 |= i8;
            } else {
                timePickerColors2 = timePickerColors;
            }
            if ((i4 & 8) != 0) {
                i5 |= 3072;
            } else if ((i3 & 3072) == 0) {
                if (composerMo14944y.mo14938s(z2)) {
                    i6 = C13781a.f101803n;
                } else {
                    i6 = 1024;
                }
                i5 |= i6;
            }
            if ((i5 & 1171) == 1170 || !composerMo14944y.mo14921b()) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                    if (i7 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        timePickerColorsM13213a = TimePickerDefaults.f21513a.m13213a(composerMo14944y, 6);
                        i5 &= -897;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1432307537, i5, -1, "androidx.compose.material3.HorizontalTimePicker (TimePicker.kt:947)");
                    }
                    Modifier modifierM5395m = PaddingKt.m5395m(modifier2, 0.0f, 0.0f, 0.0f, f21517d, 7, null);
                    MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM5395m);
                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                    function0M19969a = companion.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                    function2M19970b = companion.m19970b();
                    if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                    RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                    int i9 = i5 >> 3;
                    int i10 = (i5 & 14) | (i9 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                    m13260j(analogTimePickerState, timePickerColorsM13213a, composerMo14944y, i10);
                    SpacerKt.m5502a(SizeKt.m5479y(Modifier.INSTANCE, f21516c), composerMo14944y, 6);
                    m13246c(analogTimePickerState, timePickerColorsM13213a, z2, composerMo14944y, i10 | (i9 & 896));
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    timePickerColors3 = timePickerColorsM13213a;
                    modifier3 = modifier2;
                } else {
                    composerMo14944y.mo14930k();
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                    }
                }
                timePickerColorsM13213a = timePickerColors2;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1432307537, i5, -1, "androidx.compose.material3.HorizontalTimePicker (TimePicker.kt:947)");
                }
                Modifier modifierM5395m2 = PaddingKt.m5395m(modifier2, 0.0f, 0.0f, 0.0f, f21517d, 7, null);
                MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5395m2);
                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                function0M19969a = companion2.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5432b2, companion2.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d2, companion2.m19973e());
                function2M19970b = companion2.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e2, companion2.m19972d());
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                int i11 = i5 >> 3;
                int i12 = (i5 & 14) | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                m13260j(analogTimePickerState, timePickerColorsM13213a, composerMo14944y, i12);
                SpacerKt.m5502a(SizeKt.m5479y(Modifier.INSTANCE, f21516c), composerMo14944y, 6);
                m13246c(analogTimePickerState, timePickerColorsM13213a, z2, composerMo14944y, i12 | (i11 & 896));
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                timePickerColors3 = timePickerColorsM13213a;
                modifier3 = modifier2;
            } else {
                composerMo14944y.mo14930k();
                modifier3 = modifier2;
                timePickerColors3 = timePickerColors2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$HorizontalTimePicker$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13306b(Composer composer2, int i13) {
                        TimePickerKt.m13264l(analogTimePickerState, modifier3, timePickerColors3, z2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13306b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        if ((i3 & 384) == 0) {
            if ((i4 & 4) == 0) {
                timePickerColors2 = timePickerColors;
                if (composerMo14944y.mo14935p(timePickerColors2)) {
                }
                i5 |= i8;
            } else {
                timePickerColors2 = timePickerColors;
            }
            i5 |= i8;
        } else {
            timePickerColors2 = timePickerColors;
        }
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            if (composerMo14944y.mo14938s(z2)) {
                i6 = C13781a.f101803n;
            } else {
                i6 = 1024;
            }
            i5 |= i6;
        }
        if ((i5 & 1171) == 1170) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i7 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i4 & 4) != 0) {
                    timePickerColorsM13213a = TimePickerDefaults.f21513a.m13213a(composerMo14944y, 6);
                    i5 &= -897;
                } else {
                    timePickerColorsM13213a = timePickerColors2;
                }
            } else {
                if (i7 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i4 & 4) != 0) {
                    timePickerColorsM13213a = TimePickerDefaults.f21513a.m13213a(composerMo14944y, 6);
                    i5 &= -897;
                } else {
                    timePickerColorsM13213a = timePickerColors2;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1432307537, i5, -1, "androidx.compose.material3.HorizontalTimePicker (TimePicker.kt:947)");
            }
            Modifier modifierM5395m3 = PaddingKt.m5395m(modifier2, 0.0f, 0.0f, 0.0f, f21517d, 7, null);
            MeasurePolicy measurePolicyM5432b3 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5395m3);
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            function0M19969a = companion3.m19969a();
            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.mo14943x()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5432b3, companion3.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d3, companion3.m19973e());
            function2M19970b = companion3.m19970b();
            if (composerM15873a.mo14943x()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e3, companion3.m19972d());
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.f7721a;
            int i13 = i5 >> 3;
            int i14 = (i5 & 14) | (i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
            m13260j(analogTimePickerState, timePickerColorsM13213a, composerMo14944y, i14);
            SpacerKt.m5502a(SizeKt.m5479y(Modifier.INSTANCE, f21516c), composerMo14944y, 6);
            m13246c(analogTimePickerState, timePickerColorsM13213a, z2, composerMo14944y, i14 | (i13 & 896));
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            timePickerColors3 = timePickerColorsM13213a;
            modifier3 = modifier2;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i7 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i4 & 4) != 0) {
                    timePickerColorsM13213a = TimePickerDefaults.f21513a.m13213a(composerMo14944y, 6);
                    i5 &= -897;
                } else {
                    timePickerColorsM13213a = timePickerColors2;
                }
            } else {
                if (i7 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i4 & 4) != 0) {
                    timePickerColorsM13213a = TimePickerDefaults.f21513a.m13213a(composerMo14944y, 6);
                    i5 &= -897;
                } else {
                    timePickerColorsM13213a = timePickerColors2;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1432307537, i5, -1, "androidx.compose.material3.HorizontalTimePicker (TimePicker.kt:947)");
            }
            Modifier modifierM5395m4 = PaddingKt.m5395m(modifier2, 0.0f, 0.0f, 0.0f, f21517d, 7, null);
            MeasurePolicy measurePolicyM5432b4 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
            Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5395m4);
            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
            function0M19969a = companion4.m19969a();
            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.mo14943x()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5432b4, companion4.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d4, companion4.m19973e());
            function2M19970b = companion4.m19970b();
            if (composerM15873a.mo14943x()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e4, companion4.m19972d());
            RowScopeInstance rowScopeInstance4 = RowScopeInstance.f7721a;
            int i15 = i5 >> 3;
            int i16 = (i5 & 14) | (i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
            m13260j(analogTimePickerState, timePickerColorsM13213a, composerMo14944y, i16);
            SpacerKt.m5502a(SizeKt.m5479y(Modifier.INSTANCE, f21516c), composerMo14944y, 6);
            m13246c(analogTimePickerState, timePickerColorsM13213a, z2, composerMo14944y, i16 | (i15 & 896));
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            timePickerColors3 = timePickerColorsM13213a;
            modifier3 = modifier2;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$HorizontalTimePicker$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13306b(Composer composer2, int i17) {
                    TimePickerKt.m13264l(analogTimePickerState, modifier3, timePickerColors3, z2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13306b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: l0 */
    public static final long m13265l0(AnalogTimePickerState analogTimePickerState) {
        TimePickerTokens timePickerTokens = TimePickerTokens.f24374a;
        float f3 = 2;
        float fM23553h = C1840Dp.m23553h(timePickerTokens.m14696g() / f3);
        float fM23553h2 = C1840Dp.m23553h(C1840Dp.m23553h(((analogTimePickerState.getIs24hour() && analogTimePickerState.mo10748b() && TimePickerSelectionMode.m13357f(analogTimePickerState.mo10751e(), TimePickerSelectionMode.INSTANCE.m13361a())) ? f21515b : f21514a) - fM23553h) + fM23553h);
        return DpKt.m23563a(C1840Dp.m23553h(C1840Dp.m23553h(((float) Math.cos(analogTimePickerState.m10758v())) * fM23553h2) + C1840Dp.m23553h(timePickerTokens.m14691b() / f3)), C1840Dp.m23553h(C1840Dp.m23553h(fM23553h2 * ((float) Math.sin(analogTimePickerState.m10758v()))) + C1840Dp.m23553h(timePickerTokens.m14691b() / f3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final void m13266m(final Modifier modifier, final TimePickerState timePickerState, final TimePickerColors timePickerColors, final MeasurePolicy measurePolicy, final Shape shape, final Shape shape2, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(1374241901);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= (i3 & 64) == 0 ? composerMo14944y.mo14935p(timePickerState) : composerMo14944y.mo14911N(timePickerState) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14935p(timePickerColors) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerMo14944y.mo14935p(measurePolicy) ? C13781a.f101803n : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerMo14944y.mo14935p(shape) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i3) == 0) {
            i4 |= composerMo14944y.mo14935p(shape2) ? 131072 : 65536;
        }
        if ((74899 & i4) == 74898 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1374241901, i4, -1, "androidx.compose.material3.PeriodToggleImpl (TimePicker.kt:1254)");
            }
            TimePickerTokens timePickerTokens = TimePickerTokens.f24374a;
            BorderStroke borderStrokeM3936a = BorderStrokeKt.m3936a(timePickerTokens.m14704o(), timePickerColors.getPeriodSelectorBorderColor());
            Shape shapeM12687e = ShapesKt.m12687e(timePickerTokens.m14700k(), composerMo14944y, 6);
            Intrinsics.m151742h(shapeM12687e, "null cannot be cast to non-null type androidx.compose.foundation.shape.CornerBasedShape");
            CornerBasedShape cornerBasedShape = (CornerBasedShape) shapeM12687e;
            Strings.Companion companion = Strings.INSTANCE;
            final String strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19626b0), composerMo14944y, 0);
            boolean zMo14935p = composerMo14944y.mo14935p(strM13855a);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$PeriodToggleImpl$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13307b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21845B0(semanticsPropertyReceiver, true);
                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m13307b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            Modifier modifierM3907e = BorderKt.m3907e(SelectableGroupKt.m6833a(SemanticsModifierKt.m21748d(modifier, false, (Function1) objMo14909L, 1, null)), borderStrokeM3936a, cornerBasedShape);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM3907e);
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
            Updater.m15877e(composerM15873a, measurePolicy, companion2.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
            Function2 function2M19970b = companion2.m19970b();
            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
            boolean z2 = !timePickerState.mo10748b();
            int i5 = i4 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
            boolean z3 = i5 == 32 || ((i4 & 64) != 0 && composerMo14944y.mo14911N(timePickerState));
            Object objMo14909L2 = composerMo14944y.mo14909L();
            if (z3 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.material3.TimePickerKt$PeriodToggleImpl$2$1$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168224invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168224invoke() {
                        timePickerState.mo10749c(false);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            ComposableSingletons$TimePickerKt composableSingletons$TimePickerKt = ComposableSingletons$TimePickerKt.f17092a;
            int i6 = (i4 << 3) & 7168;
            m13282x(z2, shape, (Function0) objMo14909L2, timePickerColors, composableSingletons$TimePickerKt.m11356a(), composerMo14944y, ((i4 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 24576 | i6);
            SpacerKt.m5502a(BackgroundKt.m3852b(SizeKt.m5460f(ZIndexModifierKt.m16984a(LayoutIdKt.m19667b(Modifier.INSTANCE, "Spacer"), 2.0f), 0.0f, 1, null), timePickerColors.getPeriodSelectorBorderColor(), null, 2, null), composerMo14944y, 0);
            boolean zMo10748b = timePickerState.mo10748b();
            boolean z4 = i5 == 32 || ((i4 & 64) != 0 && composerMo14944y.mo14911N(timePickerState));
            Object objMo14909L3 = composerMo14944y.mo14909L();
            if (z4 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                objMo14909L3 = new Function0<Unit>() { // from class: androidx.compose.material3.TimePickerKt$PeriodToggleImpl$2$2$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168225invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168225invoke() {
                        timePickerState.mo10749c(true);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            }
            m13282x(zMo10748b, shape2, (Function0) objMo14909L3, timePickerColors, composableSingletons$TimePickerKt.m11357b(), composerMo14944y, ((i4 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 24576 | i6);
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$PeriodToggleImpl$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13308b(Composer composer2, int i7) {
                    TimePickerKt.m13266m(modifier, timePickerState, timePickerColors, measurePolicy, shape, shape2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13308b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public static final void m13267m0(TimePickerState timePickerState, float f3, float f4, float f5, long j3) {
        if (TimePickerSelectionMode.m13357f(timePickerState.mo10751e(), TimePickerSelectionMode.INSTANCE.m13361a()) && timePickerState.getIs24hour()) {
            timePickerState.mo10749c(m13259i0(f3, f4, IntOffset.m23601h(j3), IntOffset.m23602i(j3)) < f5);
        }
    }

    /* JADX INFO: renamed from: n */
    public static final void m13268n(final TimePickerState timePickerState, Modifier modifier, TimePickerColors timePickerColors, Composer composer, final int i3, final int i4) {
        int i5;
        Composer composerMo14944y = composer.mo14944y(-760850373);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = ((i3 & 8) == 0 ? composerMo14944y.mo14935p(timePickerState) : composerMo14944y.mo14911N(timePickerState) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i6 = i4 & 2;
        if (i6 != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14935p(modifier) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= ((i4 & 4) == 0 && composerMo14944y.mo14935p(timePickerColors)) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) == 0 || composerMo14944y.mo14931l()) {
                if (i6 != 0) {
                    modifier = Modifier.INSTANCE;
                }
                if ((i4 & 4) != 0) {
                    timePickerColors = TimePickerDefaults.f21513a.m13213a(composerMo14944y, 6);
                    i5 &= -897;
                }
            } else {
                composerMo14944y.mo14930k();
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-760850373, i5, -1, "androidx.compose.material3.TimeInput (TimePicker.kt:260)");
            }
            m13270o(modifier, timePickerColors, timePickerState, composerMo14944y, ((i5 >> 3) & WebSocketProtocol.PAYLOAD_SHORT) | ((i5 << 6) & 896));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        final Modifier modifier2 = modifier;
        final TimePickerColors timePickerColors2 = timePickerColors;
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimeInput$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13309b(Composer composer2, int i7) {
                    TimePickerKt.m13268n(timePickerState, modifier2, timePickerColors2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13309b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: n0 */
    public static final String m13269n0(int i3, boolean z2, int i4, Composer composer, int i5) {
        int iM13850a;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(194237364, i5, -1, "androidx.compose.material3.numberContentDescription (TimePicker.kt:1914)");
        }
        if (TimePickerSelectionMode.m13357f(i3, TimePickerSelectionMode.INSTANCE.m13362b())) {
            Strings.Companion companion = Strings.INSTANCE;
            iM13850a = Strings.m13850a(R.string.f19622Z);
        } else if (z2) {
            Strings.Companion companion2 = Strings.INSTANCE;
            iM13850a = Strings.m13850a(R.string.f19616T);
        } else {
            Strings.Companion companion3 = Strings.INSTANCE;
            iM13850a = Strings.m13850a(R.string.f19618V);
        }
        String strM13856b = Strings_androidKt.m13856b(iM13850a, new Object[]{Integer.valueOf(i4)}, composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return strM13856b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final void m13270o(final Modifier modifier, final TimePickerColors timePickerColors, final TimePickerState timePickerState, Composer composer, final int i3) {
        int i4;
        Composer composer2;
        Composer composerMo14944y = composer.mo14944y(-475657989);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14935p(timePickerColors) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= (i3 & 512) == 0 ? composerMo14944y.mo14935p(timePickerState) : composerMo14944y.mo14911N(timePickerState) ? 256 : 128;
        }
        int i5 = i4;
        if ((i5 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            composer2 = composerMo14944y;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-475657989, i5, -1, "androidx.compose.material3.TimeInputImpl (TimePicker.kt:963)");
            }
            Object[] objArr = new Object[0];
            TextFieldValue.Companion companion = TextFieldValue.INSTANCE;
            Saver saverM23115a = companion.m23115a();
            int i6 = i5 & 896;
            boolean z2 = i6 == 256 || ((i5 & 512) != 0 && composerMo14944y.mo14911N(timePickerState));
            Object objMo14909L = composerMo14944y.mo14909L();
            if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new Function0<MutableState<TextFieldValue>>() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$hourValue$2$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final MutableState invoke() {
                        return SnapshotStateKt__SnapshotStateKt.m15856e(new TextFieldValue(CalendarLocale_jvmKt.m10990c(TimePickerKt.m13263k0(timePickerState), 2, 0, false, 6, null), 0L, (TextRange) null, 6, (DefaultConstructorMarker) null), null, 2, null);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            final MutableState mutableStateM16554d = RememberSaveableKt.m16554d(objArr, saverM23115a, null, (Function0) objMo14909L, composerMo14944y, 0, 4);
            Object[] objArr2 = new Object[0];
            Saver saverM23115a2 = companion.m23115a();
            boolean z3 = i6 == 256 || ((i5 & 512) != 0 && composerMo14944y.mo14911N(timePickerState));
            Object objMo14909L2 = composerMo14944y.mo14909L();
            if (z3 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                objMo14909L2 = new Function0<MutableState<TextFieldValue>>() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$minuteValue$2$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final MutableState invoke() {
                        return SnapshotStateKt__SnapshotStateKt.m15856e(new TextFieldValue(CalendarLocale_jvmKt.m10990c(timePickerState.mo10754h(), 2, 0, false, 6, null), 0L, (TextRange) null, 6, (DefaultConstructorMarker) null), null, 2, null);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            final MutableState mutableStateM16554d2 = RememberSaveableKt.m16554d(objArr2, saverM23115a2, null, (Function0) objMo14909L2, composerMo14944y, 0, 4);
            composer2 = composerMo14944y;
            Modifier modifierM5395m = PaddingKt.m5395m(modifier, 0.0f, 0.0f, 0.0f, f21520g, 7, null);
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5026g(), companion2.m16920l(), composer2, 48);
            int iM14891a = ComposablesKt.m14891a(composer2, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5395m);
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
            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion3.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
            Function2 function2M19970b = companion3.m19970b();
            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
            TimeInputTokens timeInputTokens = TimeInputTokens.f24322a;
            TextStyle textStyleM13460c = TypographyKt.m13460c(timeInputTokens.m14684f(), composer2, 6);
            CompositionLocalKt.m15170c(new ProvidedValue[]{TextKt.m13182f().m15383d(textStyleM13460c.m22422b((15695871 & 1) != 0 ? textStyleM13460c.spanStyle.m22277g() : timePickerColors.m13212h(true), (15695871 & 2) != 0 ? textStyleM13460c.spanStyle.getFontSize() : 0L, (15695871 & 4) != 0 ? textStyleM13460c.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? textStyleM13460c.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? textStyleM13460c.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? textStyleM13460c.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? textStyleM13460c.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? textStyleM13460c.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? textStyleM13460c.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? textStyleM13460c.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? textStyleM13460c.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? textStyleM13460c.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? textStyleM13460c.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? textStyleM13460c.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? textStyleM13460c.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? textStyleM13460c.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m23421a(), (15695871 & 65536) != 0 ? textStyleM13460c.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? textStyleM13460c.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? textStyleM13460c.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? textStyleM13460c.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? textStyleM13460c.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? textStyleM13460c.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? textStyleM13460c.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? textStyleM13460c.paragraphStyle.getTextMotion() : null)), CompositionLocalsKt.m21165k().m15383d(LayoutDirection.Ltr)}, ComposableLambdaKt.m16516e(1306700887, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13310b(Composer composer3, int i7) {
                    if ((i7 & 3) == 2 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1306700887, i7, -1, "androidx.compose.material3.TimeInputImpl.<anonymous>.<anonymous> (TimePicker.kt:987)");
                    }
                    final MutableState mutableState = mutableStateM16554d;
                    final TimePickerState timePickerState2 = timePickerState;
                    TimePickerColors timePickerColors2 = timePickerColors;
                    final MutableState mutableState2 = mutableStateM16554d2;
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5026g(), Alignment.INSTANCE.m16920l(), composer3, 0);
                    int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                    CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, companion4);
                    ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a2 = companion5.m19969a();
                    if (!(composer3.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer3.mo14928i();
                    if (composer3.mo14943x()) {
                        composer3.mo14915R(function0M19969a2);
                    } else {
                        composer3.mo14924e();
                    }
                    Composer composerM15873a2 = Updater.m15873a(composer3);
                    Updater.m15877e(composerM15873a2, measurePolicyM5432b2, companion5.m19971c());
                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion5.m19973e());
                    Function2 function2M19970b2 = companion5.m19970b();
                    if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    }
                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion5.m19972d());
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                    boolean zMo14935p = composer3.mo14935p(mutableState) | composer3.mo14911N(timePickerState2);
                    Object objMo14909L3 = composer3.mo14909L();
                    if (zMo14935p || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                        objMo14909L3 = new Function1<KeyEvent, Boolean>() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final Boolean m13311b(android.view.KeyEvent keyEvent) {
                                int iM19207c = KeyEvent_androidKt.m19207c(keyEvent);
                                if (48 <= iM19207c && iM19207c < 58 && TextRange.m22395n(TimePickerKt.m13274q(mutableState).getSelection()) == 2 && TimePickerKt.m13274q(mutableState).m23114i().length() == 2) {
                                    timePickerState2.mo10750d(TimePickerSelectionMode.INSTANCE.m13362b());
                                }
                                return Boolean.FALSE;
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m13311b(((KeyEvent) obj).getNativeKeyEvent());
                            }
                        };
                        composer3.mo14902E(objMo14909L3);
                    }
                    Modifier modifierM19213a = KeyInputModifierKt.m19213a(companion4, (Function1) objMo14909L3);
                    TextFieldValue textFieldValueM13274q = TimePickerKt.m13274q(mutableState);
                    boolean zMo14911N = composer3.mo14911N(timePickerState2) | composer3.mo14935p(mutableState);
                    Object objMo14909L4 = composer3.mo14909L();
                    if (zMo14911N || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                        objMo14909L4 = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1$1$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13312b(TextFieldValue textFieldValue) {
                                int iM13361a = TimePickerSelectionMode.INSTANCE.m13361a();
                                TimePickerState timePickerState3 = timePickerState2;
                                TextFieldValue textFieldValueM13274q2 = TimePickerKt.m13274q(mutableState);
                                int i8 = timePickerState2.getIs24hour() ? 23 : 12;
                                final MutableState mutableState3 = mutableState;
                                TimePickerKt.m13273p0(iM13361a, timePickerState3, textFieldValue, textFieldValueM13274q2, i8, new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1$1$2$1.1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m13313b(TextFieldValue textFieldValue2) {
                                        TimePickerKt.m13276r(mutableState3, textFieldValue2);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m13313b((TextFieldValue) obj);
                                        return Unit.f175455a;
                                    }
                                });
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m13312b((TextFieldValue) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer3.mo14902E(objMo14909L4);
                    }
                    Function1 function1 = (Function1) objMo14909L4;
                    TimePickerSelectionMode.Companion companion6 = TimePickerSelectionMode.INSTANCE;
                    int iM13361a = companion6.m13361a();
                    ImeAction.Companion companion7 = ImeAction.INSTANCE;
                    int iM23015d = companion7.m23015d();
                    KeyboardType.Companion companion8 = KeyboardType.INSTANCE;
                    KeyboardOptions keyboardOptions = new KeyboardOptions(0, null, companion8.m23082d(), iM23015d, null, null, null, BuildConfig.API_LEVEL, null);
                    boolean zMo14911N2 = composer3.mo14911N(timePickerState2);
                    Object objMo14909L5 = composer3.mo14909L();
                    if (zMo14911N2 || objMo14909L5 == Composer.INSTANCE.m14946a()) {
                        objMo14909L5 = new Function1<KeyboardActionScope, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1$1$3$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13314b(KeyboardActionScope keyboardActionScope) {
                                timePickerState2.mo10750d(TimePickerSelectionMode.INSTANCE.m13362b());
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m13314b((KeyboardActionScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer3.mo14902E(objMo14909L5);
                    }
                    TimePickerKt.m13279u(modifierM19213a, textFieldValueM13274q, function1, timePickerState2, iM13361a, keyboardOptions, new KeyboardActions(null, null, (Function1) objMo14909L5, null, null, null, 59, null), timePickerColors2, composer3, 24576, 0);
                    TimePickerKt.m13258i(SizeKt.m5476v(companion4, TimePickerKt.f21518e, TimeInputTokens.f24322a.m14679a()), composer3, 6);
                    boolean zMo14935p2 = composer3.mo14935p(mutableState2) | composer3.mo14911N(timePickerState2);
                    Object objMo14909L6 = composer3.mo14909L();
                    if (zMo14935p2 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
                        objMo14909L6 = new Function1<KeyEvent, Boolean>() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1$1$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final Boolean m13315b(android.view.KeyEvent keyEvent) {
                                boolean z4 = KeyEvent_androidKt.m19207c(keyEvent) == 0 && TextRange.m22395n(TimePickerKt.m13277s(mutableState2).getSelection()) == 0;
                                if (z4) {
                                    timePickerState2.mo10750d(TimePickerSelectionMode.INSTANCE.m13361a());
                                }
                                return Boolean.valueOf(z4);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return m13315b(((KeyEvent) obj).getNativeKeyEvent());
                            }
                        };
                        composer3.mo14902E(objMo14909L6);
                    }
                    Modifier modifierM19214b = KeyInputModifierKt.m19214b(companion4, (Function1) objMo14909L6);
                    TextFieldValue textFieldValueM13277s = TimePickerKt.m13277s(mutableState2);
                    boolean zMo14911N3 = composer3.mo14911N(timePickerState2) | composer3.mo14935p(mutableState2);
                    Object objMo14909L7 = composer3.mo14909L();
                    if (zMo14911N3 || objMo14909L7 == Composer.INSTANCE.m14946a()) {
                        objMo14909L7 = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1$1$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13316b(TextFieldValue textFieldValue) {
                                int iM13362b = TimePickerSelectionMode.INSTANCE.m13362b();
                                TimePickerState timePickerState3 = timePickerState2;
                                TextFieldValue textFieldValueM13277s2 = TimePickerKt.m13277s(mutableState2);
                                final MutableState mutableState3 = mutableState2;
                                TimePickerKt.m13273p0(iM13362b, timePickerState3, textFieldValue, textFieldValueM13277s2, 59, new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1$1$5$1.1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m13317b(TextFieldValue textFieldValue2) {
                                        TimePickerKt.m13272p(mutableState3, textFieldValue2);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m13317b((TextFieldValue) obj);
                                        return Unit.f175455a;
                                    }
                                });
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m13316b((TextFieldValue) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer3.mo14902E(objMo14909L7);
                    }
                    Function1 function2 = (Function1) objMo14909L7;
                    int iM13362b = companion6.m13362b();
                    KeyboardOptions keyboardOptions2 = new KeyboardOptions(0, null, companion8.m23082d(), companion7.m23013b(), null, null, null, BuildConfig.API_LEVEL, null);
                    boolean zMo14911N4 = composer3.mo14911N(timePickerState2);
                    Object objMo14909L8 = composer3.mo14909L();
                    if (zMo14911N4 || objMo14909L8 == Composer.INSTANCE.m14946a()) {
                        objMo14909L8 = new Function1<KeyboardActionScope, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1$1$6$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13318b(KeyboardActionScope keyboardActionScope) {
                                timePickerState2.mo10750d(TimePickerSelectionMode.INSTANCE.m13362b());
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m13318b((KeyboardActionScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer3.mo14902E(objMo14909L8);
                    }
                    TimePickerKt.m13279u(modifierM19214b, textFieldValueM13277s, function2, timePickerState2, iM13362b, keyboardOptions2, new KeyboardActions(null, null, (Function1) objMo14909L8, null, null, null, 59, null), timePickerColors2, composer3, 24576, 0);
                    composer3.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13310b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
            composer2.mo14936q(511443242);
            if (!timePickerState.getIs24hour()) {
                Modifier.Companion companion4 = Modifier.INSTANCE;
                Modifier modifierM5395m2 = PaddingKt.m5395m(companion4, f21526m, 0.0f, 0.0f, 0.0f, 14, null);
                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierM5395m2);
                Function0 function0M19969a2 = companion3.m19969a();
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
                Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion3.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                Function2 function2M19970b2 = companion3.m19970b();
                if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                m13284z(SizeKt.m5476v(companion4, timeInputTokens.m14680b(), timeInputTokens.m14679a()), timePickerState, timePickerColors, composer2, ((i5 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i5 << 3) & 896));
                composer2.mo14926g();
            }
            composer2.mo14933n();
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13319b(Composer composer3, int i7) {
                    TimePickerKt.m13270o(modifier, timePickerColors, timePickerState, composer3, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13319b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:35:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    /* JADX INFO: renamed from: o0 */
    public static final Object m13271o0(AnalogTimePickerState analogTimePickerState, float f3, float f4, float f5, boolean z2, long j3, Continuation continuation) {
        TimePickerKt$onTap$1 timePickerKt$onTap$1;
        float f6;
        float fRint;
        boolean z3;
        AnalogTimePickerState analogTimePickerState2;
        boolean z4;
        if (continuation instanceof TimePickerKt$onTap$1) {
            timePickerKt$onTap$1 = (TimePickerKt$onTap$1) continuation;
            int i3 = timePickerKt$onTap$1.f21716o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                timePickerKt$onTap$1.f21716o = i3 - Integer.MIN_VALUE;
            } else {
                timePickerKt$onTap$1 = new TimePickerKt$onTap$1(continuation);
            }
        } else {
            timePickerKt$onTap$1 = new TimePickerKt$onTap$1(continuation);
        }
        TimePickerKt$onTap$1 timePickerKt$onTap$2 = timePickerKt$onTap$1;
        Object obj = timePickerKt$onTap$2.f21715n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = timePickerKt$onTap$2.f21716o;
        if (i4 != 0) {
            if (i4 == 1) {
                boolean z5 = timePickerKt$onTap$2.f21714m;
                analogTimePickerState2 = (AnalogTimePickerState) timePickerKt$onTap$2.f21713l;
                ResultKt.m150695b(obj);
                z3 = z5;
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z4 = timePickerKt$onTap$2.f21714m;
                analogTimePickerState2 = (AnalogTimePickerState) timePickerKt$onTap$2.f21713l;
                ResultKt.m150695b(obj);
            }
            z3 = z4;
            if (z3) {
                analogTimePickerState2.mo10750d(TimePickerSelectionMode.INSTANCE.m13362b());
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        float fM13257h0 = m13257h0(f4 - IntOffset.m23602i(j3), f3 - IntOffset.m23601h(j3));
        if (TimePickerSelectionMode.m13357f(analogTimePickerState.mo10751e(), TimePickerSelectionMode.INSTANCE.m13362b())) {
            f6 = 0.10471976f;
            fRint = ((float) Math.rint((fM13257h0 / 0.10471976f) / 5.0f)) * 5.0f;
        } else {
            f6 = 0.5235988f;
            fRint = (float) Math.rint(fM13257h0 / 0.5235988f);
        }
        float f7 = fRint * f6;
        m13267m0(analogTimePickerState, f3, f4, f5, j3);
        timePickerKt$onTap$2.f21713l = analogTimePickerState;
        z3 = z2;
        timePickerKt$onTap$2.f21714m = z3;
        timePickerKt$onTap$2.f21716o = 1;
        if (analogTimePickerState.m10746B(f7, true, timePickerKt$onTap$2) == objF) {
            return objF;
        }
        analogTimePickerState2 = analogTimePickerState;
        if (TimePickerSelectionMode.m13357f(analogTimePickerState2.mo10751e(), TimePickerSelectionMode.INSTANCE.m13361a()) && z3) {
            timePickerKt$onTap$2.f21713l = analogTimePickerState2;
            timePickerKt$onTap$2.f21714m = z3;
            timePickerKt$onTap$2.f21716o = 2;
            if (DelayKt.m158438b(100L, timePickerKt$onTap$2) == objF) {
                return objF;
            }
            z4 = z3;
            z3 = z4;
        }
        if (z3) {
            analogTimePickerState2.mo10750d(TimePickerSelectionMode.INSTANCE.m13362b());
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final void m13272p(MutableState mutableState, TextFieldValue textFieldValue) {
        mutableState.setValue(textFieldValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p0 */
    public static final void m13273p0(int i3, TimePickerState timePickerState, TextFieldValue textFieldValue, TextFieldValue textFieldValue2, int i4, Function1 function1) {
        if (Intrinsics.m151739e(textFieldValue.m23114i(), textFieldValue2.m23114i())) {
            function1.invoke(textFieldValue);
            return;
        }
        if (textFieldValue.m23114i().length() == 0) {
            if (TimePickerSelectionMode.m13357f(i3, TimePickerSelectionMode.INSTANCE.m13361a())) {
                timePickerState.mo10752f(0);
            } else {
                timePickerState.mo10753g(0);
            }
            function1.invoke(TextFieldValue.m23108e(textFieldValue, "", 0L, null, 6, null));
            return;
        }
        try {
            int iG = (textFieldValue.m23114i().length() == 3 && TextRange.m22395n(textFieldValue.getSelection()) == 1) ? CharsKt.m157866g(textFieldValue.m23114i().charAt(0)) : Integer.parseInt(textFieldValue.m23114i());
            if (iG <= i4) {
                TimePickerSelectionMode.Companion companion = TimePickerSelectionMode.INSTANCE;
                if (TimePickerSelectionMode.m13357f(i3, companion.m13361a())) {
                    timePickerState.mo10752f(iG);
                    if (iG > 1 && !timePickerState.getIs24hour()) {
                        timePickerState.mo10750d(companion.m13362b());
                    }
                } else {
                    timePickerState.mo10753g(iG);
                }
                if (textFieldValue.m23114i().length() > 2) {
                    textFieldValue = TextFieldValue.m23108e(textFieldValue, String.valueOf(textFieldValue.m23114i().charAt(0)), 0L, null, 6, null);
                }
                function1.invoke(textFieldValue);
            }
        } catch (NumberFormatException | IllegalArgumentException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final TextFieldValue m13274q(MutableState mutableState) {
        return (TextFieldValue) mutableState.getValue();
    }

    /* JADX INFO: renamed from: q0 */
    private static final Modifier m13275q0(Modifier modifier, final boolean z2) {
        return modifier.mo2732j0(new VisibleModifier(z2, InspectableValueKt.m21300b() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.material3.TimePickerKt$visible$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m13341b(InspectorInfo inspectorInfo) {
                inspectorInfo.m21305b("visible");
                inspectorInfo.getProperties().m21411c("visible", Boolean.valueOf(z2));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m13341b((InspectorInfo) obj);
                return Unit.f175455a;
            }
        } : InspectableValueKt.m21299a()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final void m13276r(MutableState mutableState, TextFieldValue textFieldValue) {
        mutableState.setValue(textFieldValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final TextFieldValue m13277s(MutableState mutableState) {
        return (TextFieldValue) mutableState.getValue();
    }

    /* JADX INFO: renamed from: t */
    public static final void m13278t(final TimePickerState timePickerState, Modifier modifier, TimePickerColors timePickerColors, int i3, Composer composer, final int i4, final int i5) {
        int i6;
        Composer composerMo14944y = composer.mo14944y(-619286452);
        if ((i5 & 1) != 0) {
            i6 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i6 = ((i4 & 8) == 0 ? composerMo14944y.mo14935p(timePickerState) : composerMo14944y.mo14911N(timePickerState) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        int i7 = i5 & 2;
        if (i7 != 0) {
            i6 |= 48;
        } else if ((i4 & 48) == 0) {
            i6 |= composerMo14944y.mo14935p(modifier) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= ((i5 & 4) == 0 && composerMo14944y.mo14935p(timePickerColors)) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= ((i5 & 8) == 0 && composerMo14944y.mo14940u(i3)) ? C13781a.f101803n : 1024;
        }
        if ((i6 & 1171) == 1170 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            composerMo14944y.mo14912O();
            if ((i4 & 1) == 0 || composerMo14944y.mo14931l()) {
                if (i7 != 0) {
                    modifier = Modifier.INSTANCE;
                }
                if ((i5 & 4) != 0) {
                    timePickerColors = TimePickerDefaults.f21513a.m13213a(composerMo14944y, 6);
                    i6 &= -897;
                }
                if ((i5 & 8) != 0) {
                    i3 = TimePickerDefaults.f21513a.m13215c(composerMo14944y, 6);
                    i6 &= -7169;
                }
            } else {
                composerMo14944y.mo14930k();
                if ((i5 & 4) != 0) {
                    i6 &= -897;
                }
                if ((i5 & 8) != 0) {
                    i6 &= -7169;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-619286452, i6, -1, "androidx.compose.material3.TimePicker (TimePicker.kt:220)");
            }
            boolean z2 = false;
            State stateM13630c = AccessibilityServiceStateProvider_androidKt.m13630c(false, false, composerMo14944y, 0, 3);
            if ((i6 & 14) == 4 || ((i6 & 8) != 0 && composerMo14944y.mo14935p(timePickerState))) {
                z2 = true;
            }
            Object objMo14909L = composerMo14944y.mo14909L();
            if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new AnalogTimePickerState(timePickerState);
                composerMo14944y.mo14902E(objMo14909L);
            }
            AnalogTimePickerState analogTimePickerState = (AnalogTimePickerState) objMo14909L;
            if (TimePickerLayoutType.m13346e(i3, TimePickerLayoutType.INSTANCE.m13351b())) {
                composerMo14944y.mo14936q(-337235422);
                m13216A(analogTimePickerState, modifier, timePickerColors, !m13280v(stateM13630c), composerMo14944y, i6 & 1008, 0);
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(-337036960);
                m13264l(analogTimePickerState, modifier, timePickerColors, !m13280v(stateM13630c), composerMo14944y, i6 & 1008, 0);
                composerMo14944y.mo14933n();
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        final Modifier modifier2 = modifier;
        final TimePickerColors timePickerColors2 = timePickerColors;
        final int i8 = i3;
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePicker$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13322b(Composer composer2, int i9) {
                    TimePickerKt.m13278t(timePickerState, modifier2, timePickerColors2, i8, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13322b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x0134  */
    /* JADX WARN: Code duplicated, block: B:103:0x013c  */
    /* JADX WARN: Code duplicated, block: B:106:0x014e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0162  */
    /* JADX WARN: Code duplicated, block: B:112:0x0218  */
    /* JADX WARN: Code duplicated, block: B:115:0x0224  */
    /* JADX WARN: Code duplicated, block: B:116:0x0228  */
    /* JADX WARN: Code duplicated, block: B:119:0x0247  */
    /* JADX WARN: Code duplicated, block: B:121:0x0255  */
    /* JADX WARN: Code duplicated, block: B:124:0x0274  */
    /* JADX WARN: Code duplicated, block: B:126:0x0290  */
    /* JADX WARN: Code duplicated, block: B:128:0x0296  */
    /* JADX WARN: Code duplicated, block: B:130:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:133:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:135:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:138:0x031c  */
    /* JADX WARN: Code duplicated, block: B:141:0x0328  */
    /* JADX WARN: Code duplicated, block: B:142:0x032c  */
    /* JADX WARN: Code duplicated, block: B:145:0x034b  */
    /* JADX WARN: Code duplicated, block: B:147:0x0359  */
    /* JADX WARN: Code duplicated, block: B:150:0x038c  */
    /* JADX WARN: Code duplicated, block: B:152:0x0392  */
    /* JADX WARN: Code duplicated, block: B:155:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:157:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:160:0x0521  */
    /* JADX WARN: Code duplicated, block: B:162:0x0527  */
    /* JADX WARN: Code duplicated, block: B:166:0x0530  */
    /* JADX WARN: Code duplicated, block: B:171:0x053a  */
    /* JADX WARN: Code duplicated, block: B:174:0x0542  */
    /* JADX WARN: Code duplicated, block: B:176:0x0548  */
    /* JADX WARN: Code duplicated, block: B:179:0x055d  */
    /* JADX WARN: Code duplicated, block: B:183:0x0568  */
    /* JADX WARN: Code duplicated, block: B:185:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x007e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0081  */
    /* JADX WARN: Code duplicated, block: B:40:0x0085  */
    /* JADX WARN: Code duplicated, block: B:42:0x0089  */
    /* JADX WARN: Code duplicated, block: B:43:0x008e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0094  */
    /* JADX WARN: Code duplicated, block: B:46:0x0097  */
    /* JADX WARN: Code duplicated, block: B:50:0x009d  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:91:0x010b  */
    /* JADX WARN: Code duplicated, block: B:95:0x011c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x011e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0127  */
    /* JADX WARN: Code duplicated, block: B:99:0x012b  */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: u */
    public static final void m13279u(final Modifier modifier, final TextFieldValue textFieldValue, final Function1 function1, final TimePickerState timePickerState, final int i3, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, final TimePickerColors timePickerColors, Composer composer, final int i4, final int i5) {
        int i6;
        boolean zMo14911N;
        int i7;
        int i8;
        int i9;
        KeyboardOptions keyboardOptions2;
        int i10;
        int i11;
        final KeyboardActions keyboardActions2;
        int i12;
        int i13;
        KeyboardOptions keyboardOptionsM7121a;
        KeyboardActions keyboardActionsM7108a;
        Object objMo14909L;
        Composer.Companion companion;
        Object objMo14909L2;
        FocusRequester focusRequester;
        boolean zM13357f;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        boolean z2;
        float f3;
        ?? r13;
        TimePickerSelectionMode.Companion companion2;
        int iM13850a;
        final String strM13855a;
        int iM14891a2;
        Function0 function0M19969a2;
        Composer composerM15873a2;
        Function2 function2M19970b2;
        boolean zMo14935p;
        Object objMo14909L3;
        int i14;
        int iM13850a2;
        Composer composer2;
        TimePickerState timePickerState2;
        boolean z3;
        Object objMo14909L4;
        int iMo10754h;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(1299172990);
        if ((i5 & 1) != 0) {
            i6 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i6 = i4 | (composerMo14944y.mo14935p(modifier) ? 4 : 2);
        } else {
            i6 = i4;
        }
        if ((i5 & 2) != 0) {
            i6 |= 48;
        } else if ((i4 & 48) == 0) {
            i6 |= composerMo14944y.mo14935p(textFieldValue) ? 32 : 16;
        }
        int i15 = i6;
        if ((i5 & 4) == 0) {
            if ((i4 & 384) == 0) {
                i15 |= composerMo14944y.mo14911N(function1) ? 256 : 128;
            }
            if ((i5 & 8) != 0) {
                i15 |= 3072;
            } else if ((i4 & 3072) == 0) {
                if ((i4 & 4096) == 0) {
                    zMo14911N = composerMo14944y.mo14935p(timePickerState);
                } else {
                    zMo14911N = composerMo14944y.mo14911N(timePickerState);
                }
                if (zMo14911N) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i15 |= i7;
            }
            if ((16 & i5) != 0) {
                i15 |= 24576;
            } else if ((i4 & 24576) == 0) {
                if (composerMo14944y.mo14940u(i3)) {
                    i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i8 = Segment.SIZE;
                }
                i15 |= i8;
            }
            i9 = i5 & 32;
            if (i9 != 0) {
                if ((196608 & i4) == 0) {
                    keyboardOptions2 = keyboardOptions;
                    if (composerMo14944y.mo14935p(keyboardOptions2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i15 |= i10;
                }
                i11 = i5 & 64;
                if (i11 != 0) {
                    i15 |= 1572864;
                    keyboardActions2 = keyboardActions;
                } else {
                    keyboardActions2 = keyboardActions;
                    if ((i4 & 1572864) == 0) {
                        if (composerMo14944y.mo14935p(keyboardActions2)) {
                            i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i12 = 524288;
                        }
                        i15 |= i12;
                    }
                }
                if ((128 & i5) != 0) {
                    i15 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(timePickerColors)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i15 |= i13;
                }
                if ((4793491 & i15) == 4793490 || !composerMo14944y.mo14921b()) {
                    if (i9 != 0) {
                        keyboardOptionsM7121a = KeyboardOptions.INSTANCE.m7121a();
                    } else {
                        keyboardOptionsM7121a = keyboardOptions2;
                    }
                    if (i11 != 0) {
                        keyboardActionsM7108a = KeyboardActions.INSTANCE.m7108a();
                    } else {
                        keyboardActionsM7108a = keyboardActions2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1299172990, i15, -1, "androidx.compose.material3.TimePickerTextField (TimePicker.kt:1761)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    final MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objMo14909L;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new FocusRequester();
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    focusRequester = (FocusRequester) objMo14909L2;
                    final TextFieldColors textFieldColorsM12340e = OutlinedTextFieldDefaults.f19197a.m12340e(timePickerColors.m13212h(true), 0L, 0L, 0L, timePickerColors.m13211g(true), timePickerColors.m13211g(true), 0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 0, 0, 0, 3072, 2147483598, 4095);
                    zM13357f = TimePickerSelectionMode.m13357f(i3, timePickerState.mo10751e());
                    Arrangement.Vertical verticalM5027h = Arrangement.f7231a.m5027h();
                    Alignment.Companion companion3 = Alignment.INSTANCE;
                    MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion3.m16919k(), composerMo14944y, 0);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifier);
                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion4.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5098a, companion4.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion4.m19973e());
                    function2M19970b = companion4.m19970b();
                    if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion4.m19972d());
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
                    composerMo14944y.mo14936q(2011386807);
                    if (zM13357f) {
                        z2 = zM13357f;
                        f3 = 0.0f;
                        r13 = 0;
                    } else {
                        Modifier.Companion companion5 = Modifier.INSTANCE;
                        TimeInputTokens timeInputTokens = TimeInputTokens.f24322a;
                        Modifier modifierM5476v = SizeKt.m5476v(companion5, timeInputTokens.m14683e(), timeInputTokens.m14681c());
                        if (TimePickerSelectionMode.m13357f(i3, TimePickerSelectionMode.INSTANCE.m13361a())) {
                            iMo10754h = m13263k0(timePickerState);
                        } else {
                            iMo10754h = timePickerState.mo10754h();
                        }
                        int i16 = iMo10754h;
                        int i17 = i15 >> 3;
                        z2 = zM13357f;
                        r13 = 0;
                        f3 = 0.0f;
                        m13281w(modifierM5476v, i16, timePickerState, i3, timePickerColors, composerMo14944y, (i17 & 7168) | (i17 & 896) | 6 | ((i15 >> 9) & 57344));
                    }
                    composerMo14944y.mo14933n();
                    companion2 = TimePickerSelectionMode.INSTANCE;
                    if (TimePickerSelectionMode.m13357f(i3, companion2.m13362b())) {
                        Strings.Companion companion6 = Strings.INSTANCE;
                        iM13850a = Strings.m13850a(R.string.f19624a0);
                    } else {
                        Strings.Companion companion7 = Strings.INSTANCE;
                        iM13850a = Strings.m13850a(R.string.f19619W);
                    }
                    strM13855a = Strings_androidKt.m13855a(iM13850a, composerMo14944y, r13);
                    Modifier.Companion companion8 = Modifier.INSTANCE;
                    Modifier modifierM13275q0 = m13275q0(companion8, z2);
                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion3.m16923o(), r13);
                    iM14891a2 = ComposablesKt.m14891a(composerMo14944y, r13);
                    CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13275q0);
                    function0M19969a2 = companion4.m19969a();
                    if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.mo14943x()) {
                        composerMo14944y.mo14915R(function0M19969a2);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a2 = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion4.m19971c());
                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion4.m19973e());
                    function2M19970b2 = companion4.m19970b();
                    if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    }
                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion4.m19972d());
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                    Modifier modifierM17314a = FocusRequesterModifierKt.m17314a(companion8, r129);
                    TimeInputTokens timeInputTokens2 = TimeInputTokens.f24322a;
                    Modifier modifierM5476v2 = SizeKt.m5476v(modifierM17314a, timeInputTokens2.m14683e(), timeInputTokens2.m14681c());
                    zMo14935p = composerMo14944y.mo14935p(strM13855a);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p || objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13323b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m13323b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    Modifier modifierM21748d = SemanticsModifierKt.m21748d(modifierM5476v2, false, (Function1) objMo14909L3, 1, null);
                    TextStyle textStyle = (TextStyle) composerMo14944y.mo14900C(TextKt.m13182f());
                    Brush.Companion companion9 = Brush.INSTANCE;
                    Float fValueOf = Float.valueOf(f3);
                    Color.Companion companion10 = Color.INSTANCE;
                    Pair pairM150704a = TuplesKt.m150704a(fValueOf, Color.m17822h(companion10.m17841e()));
                    Pair pairM150704a2 = TuplesKt.m150704a(Float.valueOf(0.1f), Color.m17822h(companion10.m17841e()));
                    Float fValueOf2 = Float.valueOf(0.1f);
                    MaterialTheme materialTheme = MaterialTheme.f18408a;
                    int i18 = i15 >> 3;
                    int i19 = i15 << 3;
                    i14 = i15;
                    BasicTextFieldKt.m6916c(textFieldValue, function1, modifierM21748d, true, false, textStyle, keyboardOptionsM7121a, keyboardActionsM7108a, true, 0, 0, null, null, mutableInteractionSource, Brush.Companion.m17794e(companion9, new Pair[]{pairM150704a, pairM150704a2, TuplesKt.m150704a(fValueOf2, Color.m17822h(materialTheme.m12007a(composerMo14944y, 6).getPrimary())), TuplesKt.m150704a(Float.valueOf(0.9f), Color.m17822h(materialTheme.m12007a(composerMo14944y, 6).getPrimary())), TuplesKt.m150704a(Float.valueOf(0.9f), Color.m17822h(companion10.m17841e())), TuplesKt.m150704a(Float.valueOf(1.0f), Color.m17822h(companion10.m17841e()))}, 0.0f, 0.0f, 0, 14, null), ComposableLambdaKt.m16516e(825138052, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX WARN: Type inference fix 'apply assigned field type' failed
                        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                         */
                        /* JADX INFO: renamed from: b */
                        public final void m13324b(Function2 function2, Composer composer3, int i20) {
                            int i21;
                            if ((i20 & 6) == 0) {
                                i21 = i20 | (composer3.mo14911N(function2) ? 4 : 2);
                            } else {
                                i21 = i20;
                            }
                            if ((i21 & 19) == 18 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(825138052, i21, -1, "androidx.compose.material3.TimePickerTextField.<anonymous>.<anonymous>.<anonymous> (TimePicker.kt:1820)");
                            }
                            OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                            String strM23114i = textFieldValue.m23114i();
                            VisualTransformation visualTransformationM23168c = VisualTransformation.INSTANCE.m23168c();
                            PaddingValues paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                            final MutableInteractionSource mutableInteractionSource2 = mutableInteractionSource;
                            final TextFieldColors textFieldColors = textFieldColorsM12340e;
                            outlinedTextFieldDefaults.m12338c(strM23114i, function2, true, true, visualTransformationM23168c, mutableInteractionSource2, false, null, null, null, null, null, null, null, textFieldColors, paddingValuesM5383a, ComposableLambdaKt.m16516e(-833003881, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$2.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m13325b(Composer composer4, int i22) {
                                    if ((i22 & 3) == 2 && composer4.mo14921b()) {
                                        composer4.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-833003881, i22, -1, "androidx.compose.material3.TimePickerTextField.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TimePicker.kt:1830)");
                                    }
                                    OutlinedTextFieldDefaults.f19197a.m12336a(true, false, mutableInteractionSource2, null, textFieldColors, ShapesKt.m12687e(TimeInputTokens.f24322a.m14682d(), composer4, 6), 0.0f, 0.0f, composer4, 100663734, 200);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m13325b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54), composer3, ((i21 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 224640, 14352384, 16320);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m13324b((Function2) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i18 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i18 & 14) | 100666368 | (3670016 & i19) | (i19 & 29360128), 199680, 7696);
                    composerMo14944y.mo14926g();
                    Modifier modifierM21745a = SemanticsModifierKt.m21745a(androidx.compose.foundation.layout.OffsetKt.m5352c(companion8, 0.0f, f21519f, 1, null), new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$2
                        /* JADX INFO: renamed from: b */
                        public final void m13326b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m13326b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    if (TimePickerSelectionMode.m13357f(i3, companion2.m13361a())) {
                        iM13850a2 = Strings.m13850a(R.string.f19615S);
                    } else {
                        iM13850a2 = Strings.m13850a(R.string.f19620X);
                    }
                    composer2 = composerMo14944y;
                    TextKt.m13179c(Strings_androidKt.m13855a(iM13850a2, composer2, 0), modifierM21745a, ColorSchemeKt.m11251g(timeInputTokens2.m14686h(), composer2, 6), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TypographyKt.m13460c(timeInputTokens2.m14687i(), composer2, 6), composer2, 0, 0, 65528);
                    composer2.mo14926g();
                    TimePickerSelectionMode timePickerSelectionModeM13354c = TimePickerSelectionMode.m13354c(timePickerState.mo10751e());
                    if ((i14 & 7168) != 2048) {
                        timePickerState2 = timePickerState;
                        boolean z4 = (i14 & 4096) == 0 && composer2.mo14911N(timePickerState2);
                        z3 = z4 | ((i14 & 57344) == 16384);
                        objMo14909L4 = composer2.mo14909L();
                        if (z3 || objMo14909L4 == companion.m14946a()) {
                            objMo14909L4 = new TimePickerKt$TimePickerTextField$2$1(timePickerState2, i3, focusRequester, null);
                            composer2.mo14902E(objMo14909L4);
                        }
                        EffectsKt.m15220e(timePickerSelectionModeM13354c, (Function2) objMo14909L4, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        keyboardActions2 = keyboardActionsM7108a;
                    } else {
                        timePickerState2 = timePickerState;
                    }
                    z3 = z4 | ((i14 & 57344) == 16384);
                    objMo14909L4 = composer2.mo14909L();
                    if (z3) {
                        objMo14909L4 = new TimePickerKt$TimePickerTextField$2$1(timePickerState2, i3, focusRequester, null);
                        composer2.mo14902E(objMo14909L4);
                    } else {
                        objMo14909L4 = new TimePickerKt$TimePickerTextField$2$1(timePickerState2, i3, focusRequester, null);
                        composer2.mo14902E(objMo14909L4);
                    }
                    EffectsKt.m15220e(timePickerSelectionModeM13354c, (Function2) objMo14909L4, composer2, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    keyboardActions2 = keyboardActionsM7108a;
                } else {
                    composerMo14944y.mo14930k();
                    keyboardOptionsM7121a = keyboardOptions2;
                    composer2 = composerMo14944y;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final KeyboardOptions keyboardOptions3 = keyboardOptionsM7121a;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13327b(Composer composer3, int i20) {
                            TimePickerKt.m13279u(modifier, textFieldValue, function1, timePickerState, i3, keyboardOptions3, keyboardActions2, timePickerColors, composer3, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13327b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i15 |= 196608;
            keyboardOptions2 = keyboardOptions;
            i11 = i5 & 64;
            if (i11 != 0) {
                i15 |= 1572864;
                keyboardActions2 = keyboardActions;
            } else {
                keyboardActions2 = keyboardActions;
                if ((i4 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(keyboardActions2)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i15 |= i12;
                }
            }
            if ((128 & i5) != 0) {
                i15 |= 12582912;
            } else if ((i4 & 12582912) == 0) {
                if (composerMo14944y.mo14935p(timePickerColors)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i15 |= i13;
            }
            if ((4793491 & i15) == 4793490) {
                if (i9 != 0) {
                    keyboardOptionsM7121a = KeyboardOptions.INSTANCE.m7121a();
                } else {
                    keyboardOptionsM7121a = keyboardOptions2;
                }
                if (i11 != 0) {
                    keyboardActionsM7108a = KeyboardActions.INSTANCE.m7108a();
                } else {
                    keyboardActionsM7108a = keyboardActions2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1299172990, i15, -1, "androidx.compose.material3.TimePickerTextField (TimePicker.kt:1761)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = InteractionSourceKt.m4968a();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                final MutableInteractionSource mutableInteractionSource2 = (MutableInteractionSource) objMo14909L;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new FocusRequester();
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                focusRequester = (FocusRequester) objMo14909L2;
                final TextFieldColors textFieldColorsM12340e2 = OutlinedTextFieldDefaults.f19197a.m12340e(timePickerColors.m13212h(true), 0L, 0L, 0L, timePickerColors.m13211g(true), timePickerColors.m13211g(true), 0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 0, 0, 0, 3072, 2147483598, 4095);
                zM13357f = TimePickerSelectionMode.m13357f(i3, timePickerState.mo10751e());
                Arrangement.Vertical verticalM5027h2 = Arrangement.f7231a.m5027h();
                Alignment.Companion companion11 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyM5098a2 = ColumnKt.m5098a(verticalM5027h2, companion11.m16919k(), composerMo14944y, 0);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
                Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifier);
                ComposeUiNode.Companion companion12 = ComposeUiNode.INSTANCE;
                function0M19969a = companion12.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5098a2, companion12.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d3, companion12.m19973e());
                function2M19970b = companion12.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e3, companion12.m19972d());
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.f7322a;
                composerMo14944y.mo14936q(2011386807);
                if (zM13357f) {
                    Modifier.Companion companion13 = Modifier.INSTANCE;
                    TimeInputTokens timeInputTokens3 = TimeInputTokens.f24322a;
                    Modifier modifierM5476v3 = SizeKt.m5476v(companion13, timeInputTokens3.m14683e(), timeInputTokens3.m14681c());
                    if (TimePickerSelectionMode.m13357f(i3, TimePickerSelectionMode.INSTANCE.m13361a())) {
                        iMo10754h = m13263k0(timePickerState);
                    } else {
                        iMo10754h = timePickerState.mo10754h();
                    }
                    int i110 = iMo10754h;
                    int i111 = i15 >> 3;
                    z2 = zM13357f;
                    r13 = 0;
                    f3 = 0.0f;
                    m13281w(modifierM5476v3, i110, timePickerState, i3, timePickerColors, composerMo14944y, (i111 & 7168) | (i111 & 896) | 6 | ((i15 >> 9) & 57344));
                } else {
                    z2 = zM13357f;
                    f3 = 0.0f;
                    r13 = 0;
                }
                composerMo14944y.mo14933n();
                companion2 = TimePickerSelectionMode.INSTANCE;
                if (TimePickerSelectionMode.m13357f(i3, companion2.m13362b())) {
                    Strings.Companion companion14 = Strings.INSTANCE;
                    iM13850a = Strings.m13850a(R.string.f19624a0);
                } else {
                    Strings.Companion companion15 = Strings.INSTANCE;
                    iM13850a = Strings.m13850a(R.string.f19619W);
                }
                strM13855a = Strings_androidKt.m13855a(iM13850a, composerMo14944y, r13);
                Modifier.Companion companion16 = Modifier.INSTANCE;
                Modifier modifierM13275q1 = m13275q0(companion16, z2);
                MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion11.m16923o(), r13);
                iM14891a2 = ComposablesKt.m14891a(composerMo14944y, r13);
                CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
                Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13275q1);
                function0M19969a2 = companion12.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a2);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a2 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a2, measurePolicyM5080h2, companion12.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d4, companion12.m19973e());
                function2M19970b2 = companion12.m19970b();
                if (composerM15873a2.mo14943x()) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                } else {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e4, companion12.m19972d());
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
                Modifier modifierM17314a2 = FocusRequesterModifierKt.m17314a(companion16, r129);
                TimeInputTokens timeInputTokens4 = TimeInputTokens.f24322a;
                Modifier modifierM5476v4 = SizeKt.m5476v(modifierM17314a2, timeInputTokens4.m14683e(), timeInputTokens4.m14681c());
                zMo14935p = composerMo14944y.mo14935p(strM13855a);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13323b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m13323b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13323b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m13323b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                Modifier modifierM21748d2 = SemanticsModifierKt.m21748d(modifierM5476v4, false, (Function1) objMo14909L3, 1, null);
                TextStyle textStyle2 = (TextStyle) composerMo14944y.mo14900C(TextKt.m13182f());
                Brush.Companion companion17 = Brush.INSTANCE;
                Float fValueOf3 = Float.valueOf(f3);
                Color.Companion companion18 = Color.INSTANCE;
                Pair pairM150704a3 = TuplesKt.m150704a(fValueOf3, Color.m17822h(companion18.m17841e()));
                Pair pairM150704a4 = TuplesKt.m150704a(Float.valueOf(0.1f), Color.m17822h(companion18.m17841e()));
                Float fValueOf4 = Float.valueOf(0.1f);
                MaterialTheme materialTheme2 = MaterialTheme.f18408a;
                int i112 = i15 >> 3;
                int i113 = i15 << 3;
                i14 = i15;
                BasicTextFieldKt.m6916c(textFieldValue, function1, modifierM21748d2, true, false, textStyle2, keyboardOptionsM7121a, keyboardActionsM7108a, true, 0, 0, null, null, mutableInteractionSource2, Brush.Companion.m17794e(companion17, new Pair[]{pairM150704a3, pairM150704a4, TuplesKt.m150704a(fValueOf4, Color.m17822h(materialTheme2.m12007a(composerMo14944y, 6).getPrimary())), TuplesKt.m150704a(Float.valueOf(0.9f), Color.m17822h(materialTheme2.m12007a(composerMo14944y, 6).getPrimary())), TuplesKt.m150704a(Float.valueOf(0.9f), Color.m17822h(companion18.m17841e())), TuplesKt.m150704a(Float.valueOf(1.0f), Color.m17822h(companion18.m17841e()))}, 0.0f, 0.0f, 0, 14, null), ComposableLambdaKt.m16516e(825138052, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    /* JADX INFO: renamed from: b */
                    public final void m13324b(Function2 function2, Composer composer3, int i20) {
                        int i21;
                        if ((i20 & 6) == 0) {
                            i21 = i20 | (composer3.mo14911N(function2) ? 4 : 2);
                        } else {
                            i21 = i20;
                        }
                        if ((i21 & 19) == 18 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(825138052, i21, -1, "androidx.compose.material3.TimePickerTextField.<anonymous>.<anonymous>.<anonymous> (TimePicker.kt:1820)");
                        }
                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                        String strM23114i = textFieldValue.m23114i();
                        VisualTransformation visualTransformationM23168c = VisualTransformation.INSTANCE.m23168c();
                        PaddingValues paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        final MutableInteractionSource mutableInteractionSource3 = mutableInteractionSource2;
                        final TextFieldColors textFieldColors = textFieldColorsM12340e2;
                        outlinedTextFieldDefaults.m12338c(strM23114i, function2, true, true, visualTransformationM23168c, mutableInteractionSource3, false, null, null, null, null, null, null, null, textFieldColors, paddingValuesM5383a, ComposableLambdaKt.m16516e(-833003881, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13325b(Composer composer4, int i22) {
                                if ((i22 & 3) == 2 && composer4.mo14921b()) {
                                    composer4.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-833003881, i22, -1, "androidx.compose.material3.TimePickerTextField.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TimePicker.kt:1830)");
                                }
                                OutlinedTextFieldDefaults.f19197a.m12336a(true, false, mutableInteractionSource3, null, textFieldColors, ShapesKt.m12687e(TimeInputTokens.f24322a.m14682d(), composer4, 6), 0.0f, 0.0f, composer4, 100663734, 200);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m13325b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54), composer3, ((i21 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 224640, 14352384, 16320);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m13324b((Function2) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i112 & 14) | 100666368 | (3670016 & i113) | (i113 & 29360128), 199680, 7696);
                composerMo14944y.mo14926g();
                Modifier modifierM21745a2 = SemanticsModifierKt.m21745a(androidx.compose.foundation.layout.OffsetKt.m5352c(companion16, 0.0f, f21519f, 1, null), new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$2
                    /* JADX INFO: renamed from: b */
                    public final void m13326b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m13326b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                });
                if (TimePickerSelectionMode.m13357f(i3, companion2.m13361a())) {
                    iM13850a2 = Strings.m13850a(R.string.f19615S);
                } else {
                    iM13850a2 = Strings.m13850a(R.string.f19620X);
                }
                composer2 = composerMo14944y;
                TextKt.m13179c(Strings_androidKt.m13855a(iM13850a2, composer2, 0), modifierM21745a2, ColorSchemeKt.m11251g(timeInputTokens4.m14686h(), composer2, 6), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TypographyKt.m13460c(timeInputTokens4.m14687i(), composer2, 6), composer2, 0, 0, 65528);
                composer2.mo14926g();
                TimePickerSelectionMode timePickerSelectionModeM13354c2 = TimePickerSelectionMode.m13354c(timePickerState.mo10751e());
                if ((i14 & 7168) != 2048) {
                    timePickerState2 = timePickerState;
                    if ((i14 & 4096) == 0) {
                    }
                    z3 = z4 | ((i14 & 57344) == 16384);
                    objMo14909L4 = composer2.mo14909L();
                    if (z3) {
                        objMo14909L4 = new TimePickerKt$TimePickerTextField$2$1(timePickerState2, i3, focusRequester, null);
                        composer2.mo14902E(objMo14909L4);
                    } else {
                        objMo14909L4 = new TimePickerKt$TimePickerTextField$2$1(timePickerState2, i3, focusRequester, null);
                        composer2.mo14902E(objMo14909L4);
                    }
                    EffectsKt.m15220e(timePickerSelectionModeM13354c2, (Function2) objMo14909L4, composer2, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    keyboardActions2 = keyboardActionsM7108a;
                } else {
                    timePickerState2 = timePickerState;
                }
                z3 = z4 | ((i14 & 57344) == 16384);
                objMo14909L4 = composer2.mo14909L();
                if (z3) {
                    objMo14909L4 = new TimePickerKt$TimePickerTextField$2$1(timePickerState2, i3, focusRequester, null);
                    composer2.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new TimePickerKt$TimePickerTextField$2$1(timePickerState2, i3, focusRequester, null);
                    composer2.mo14902E(objMo14909L4);
                }
                EffectsKt.m15220e(timePickerSelectionModeM13354c2, (Function2) objMo14909L4, composer2, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                keyboardActions2 = keyboardActionsM7108a;
            } else {
                if (i9 != 0) {
                    keyboardOptionsM7121a = KeyboardOptions.INSTANCE.m7121a();
                } else {
                    keyboardOptionsM7121a = keyboardOptions2;
                }
                if (i11 != 0) {
                    keyboardActionsM7108a = KeyboardActions.INSTANCE.m7108a();
                } else {
                    keyboardActionsM7108a = keyboardActions2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1299172990, i15, -1, "androidx.compose.material3.TimePickerTextField (TimePicker.kt:1761)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = InteractionSourceKt.m4968a();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                final MutableInteractionSource mutableInteractionSource3 = (MutableInteractionSource) objMo14909L;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new FocusRequester();
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                focusRequester = (FocusRequester) objMo14909L2;
                final TextFieldColors textFieldColorsM12340e3 = OutlinedTextFieldDefaults.f19197a.m12340e(timePickerColors.m13212h(true), 0L, 0L, 0L, timePickerColors.m13211g(true), timePickerColors.m13211g(true), 0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 0, 0, 0, 3072, 2147483598, 4095);
                zM13357f = TimePickerSelectionMode.m13357f(i3, timePickerState.mo10751e());
                Arrangement.Vertical verticalM5027h3 = Arrangement.f7231a.m5027h();
                Alignment.Companion companion19 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyM5098a3 = ColumnKt.m5098a(verticalM5027h3, companion19.m16919k(), composerMo14944y, 0);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d5 = composerMo14944y.mo14923d();
                Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composerMo14944y, modifier);
                ComposeUiNode.Companion companion110 = ComposeUiNode.INSTANCE;
                function0M19969a = companion110.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5098a3, companion110.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d5, companion110.m19973e());
                function2M19970b = companion110.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e5, companion110.m19972d());
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.f7322a;
                composerMo14944y.mo14936q(2011386807);
                if (zM13357f) {
                    Modifier.Companion companion111 = Modifier.INSTANCE;
                    TimeInputTokens timeInputTokens5 = TimeInputTokens.f24322a;
                    Modifier modifierM5476v5 = SizeKt.m5476v(companion111, timeInputTokens5.m14683e(), timeInputTokens5.m14681c());
                    if (TimePickerSelectionMode.m13357f(i3, TimePickerSelectionMode.INSTANCE.m13361a())) {
                        iMo10754h = m13263k0(timePickerState);
                    } else {
                        iMo10754h = timePickerState.mo10754h();
                    }
                    int i114 = iMo10754h;
                    int i115 = i15 >> 3;
                    z2 = zM13357f;
                    r13 = 0;
                    f3 = 0.0f;
                    m13281w(modifierM5476v5, i114, timePickerState, i3, timePickerColors, composerMo14944y, (i115 & 7168) | (i115 & 896) | 6 | ((i15 >> 9) & 57344));
                } else {
                    z2 = zM13357f;
                    f3 = 0.0f;
                    r13 = 0;
                }
                composerMo14944y.mo14933n();
                companion2 = TimePickerSelectionMode.INSTANCE;
                if (TimePickerSelectionMode.m13357f(i3, companion2.m13362b())) {
                    Strings.Companion companion112 = Strings.INSTANCE;
                    iM13850a = Strings.m13850a(R.string.f19624a0);
                } else {
                    Strings.Companion companion113 = Strings.INSTANCE;
                    iM13850a = Strings.m13850a(R.string.f19619W);
                }
                strM13855a = Strings_androidKt.m13855a(iM13850a, composerMo14944y, r13);
                Modifier.Companion companion114 = Modifier.INSTANCE;
                Modifier modifierM13275q2 = m13275q0(companion114, z2);
                MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(companion19.m16923o(), r13);
                iM14891a2 = ComposablesKt.m14891a(composerMo14944y, r13);
                CompositionLocalMap compositionLocalMapMo14923d6 = composerMo14944y.mo14923d();
                Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13275q2);
                function0M19969a2 = companion110.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a2);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a2 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a2, measurePolicyM5080h3, companion110.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d6, companion110.m19973e());
                function2M19970b2 = companion110.m19970b();
                if (composerM15873a2.mo14943x()) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                } else {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e6, companion110.m19972d());
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.f7298a;
                Modifier modifierM17314a3 = FocusRequesterModifierKt.m17314a(companion114, r129);
                TimeInputTokens timeInputTokens6 = TimeInputTokens.f24322a;
                Modifier modifierM5476v6 = SizeKt.m5476v(modifierM17314a3, timeInputTokens6.m14683e(), timeInputTokens6.m14681c());
                zMo14935p = composerMo14944y.mo14935p(strM13855a);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13323b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m13323b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13323b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m13323b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                Modifier modifierM21748d3 = SemanticsModifierKt.m21748d(modifierM5476v6, false, (Function1) objMo14909L3, 1, null);
                TextStyle textStyle3 = (TextStyle) composerMo14944y.mo14900C(TextKt.m13182f());
                Brush.Companion companion115 = Brush.INSTANCE;
                Float fValueOf5 = Float.valueOf(f3);
                Color.Companion companion116 = Color.INSTANCE;
                Pair pairM150704a5 = TuplesKt.m150704a(fValueOf5, Color.m17822h(companion116.m17841e()));
                Pair pairM150704a6 = TuplesKt.m150704a(Float.valueOf(0.1f), Color.m17822h(companion116.m17841e()));
                Float fValueOf6 = Float.valueOf(0.1f);
                MaterialTheme materialTheme3 = MaterialTheme.f18408a;
                int i116 = i15 >> 3;
                int i117 = i15 << 3;
                i14 = i15;
                BasicTextFieldKt.m6916c(textFieldValue, function1, modifierM21748d3, true, false, textStyle3, keyboardOptionsM7121a, keyboardActionsM7108a, true, 0, 0, null, null, mutableInteractionSource3, Brush.Companion.m17794e(companion115, new Pair[]{pairM150704a5, pairM150704a6, TuplesKt.m150704a(fValueOf6, Color.m17822h(materialTheme3.m12007a(composerMo14944y, 6).getPrimary())), TuplesKt.m150704a(Float.valueOf(0.9f), Color.m17822h(materialTheme3.m12007a(composerMo14944y, 6).getPrimary())), TuplesKt.m150704a(Float.valueOf(0.9f), Color.m17822h(companion116.m17841e())), TuplesKt.m150704a(Float.valueOf(1.0f), Color.m17822h(companion116.m17841e()))}, 0.0f, 0.0f, 0, 14, null), ComposableLambdaKt.m16516e(825138052, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    /* JADX INFO: renamed from: b */
                    public final void m13324b(Function2 function2, Composer composer3, int i20) {
                        int i21;
                        if ((i20 & 6) == 0) {
                            i21 = i20 | (composer3.mo14911N(function2) ? 4 : 2);
                        } else {
                            i21 = i20;
                        }
                        if ((i21 & 19) == 18 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(825138052, i21, -1, "androidx.compose.material3.TimePickerTextField.<anonymous>.<anonymous>.<anonymous> (TimePicker.kt:1820)");
                        }
                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                        String strM23114i = textFieldValue.m23114i();
                        VisualTransformation visualTransformationM23168c = VisualTransformation.INSTANCE.m23168c();
                        PaddingValues paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        final MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource3;
                        final TextFieldColors textFieldColors = textFieldColorsM12340e3;
                        outlinedTextFieldDefaults.m12338c(strM23114i, function2, true, true, visualTransformationM23168c, mutableInteractionSource4, false, null, null, null, null, null, null, null, textFieldColors, paddingValuesM5383a, ComposableLambdaKt.m16516e(-833003881, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13325b(Composer composer4, int i22) {
                                if ((i22 & 3) == 2 && composer4.mo14921b()) {
                                    composer4.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-833003881, i22, -1, "androidx.compose.material3.TimePickerTextField.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TimePicker.kt:1830)");
                                }
                                OutlinedTextFieldDefaults.f19197a.m12336a(true, false, mutableInteractionSource4, null, textFieldColors, ShapesKt.m12687e(TimeInputTokens.f24322a.m14682d(), composer4, 6), 0.0f, 0.0f, composer4, 100663734, 200);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m13325b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54), composer3, ((i21 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 224640, 14352384, 16320);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m13324b((Function2) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i116 & 14) | 100666368 | (3670016 & i117) | (i117 & 29360128), 199680, 7696);
                composerMo14944y.mo14926g();
                Modifier modifierM21745a3 = SemanticsModifierKt.m21745a(androidx.compose.foundation.layout.OffsetKt.m5352c(companion114, 0.0f, f21519f, 1, null), new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$2
                    /* JADX INFO: renamed from: b */
                    public final void m13326b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m13326b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                });
                if (TimePickerSelectionMode.m13357f(i3, companion2.m13361a())) {
                    iM13850a2 = Strings.m13850a(R.string.f19615S);
                } else {
                    iM13850a2 = Strings.m13850a(R.string.f19620X);
                }
                composer2 = composerMo14944y;
                TextKt.m13179c(Strings_androidKt.m13855a(iM13850a2, composer2, 0), modifierM21745a3, ColorSchemeKt.m11251g(timeInputTokens6.m14686h(), composer2, 6), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TypographyKt.m13460c(timeInputTokens6.m14687i(), composer2, 6), composer2, 0, 0, 65528);
                composer2.mo14926g();
                TimePickerSelectionMode timePickerSelectionModeM13354c3 = TimePickerSelectionMode.m13354c(timePickerState.mo10751e());
                if ((i14 & 7168) != 2048) {
                    timePickerState2 = timePickerState;
                    if ((i14 & 4096) == 0) {
                    }
                    z3 = z4 | ((i14 & 57344) == 16384);
                    objMo14909L4 = composer2.mo14909L();
                    if (z3) {
                        objMo14909L4 = new TimePickerKt$TimePickerTextField$2$1(timePickerState2, i3, focusRequester, null);
                        composer2.mo14902E(objMo14909L4);
                    } else {
                        objMo14909L4 = new TimePickerKt$TimePickerTextField$2$1(timePickerState2, i3, focusRequester, null);
                        composer2.mo14902E(objMo14909L4);
                    }
                    EffectsKt.m15220e(timePickerSelectionModeM13354c3, (Function2) objMo14909L4, composer2, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    keyboardActions2 = keyboardActionsM7108a;
                } else {
                    timePickerState2 = timePickerState;
                }
                z3 = z4 | ((i14 & 57344) == 16384);
                objMo14909L4 = composer2.mo14909L();
                if (z3) {
                    objMo14909L4 = new TimePickerKt$TimePickerTextField$2$1(timePickerState2, i3, focusRequester, null);
                    composer2.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new TimePickerKt$TimePickerTextField$2$1(timePickerState2, i3, focusRequester, null);
                    composer2.mo14902E(objMo14909L4);
                }
                EffectsKt.m15220e(timePickerSelectionModeM13354c3, (Function2) objMo14909L4, composer2, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                keyboardActions2 = keyboardActionsM7108a;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final KeyboardOptions keyboardOptions4 = keyboardOptionsM7121a;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13327b(Composer composer3, int i20) {
                        TimePickerKt.m13279u(modifier, textFieldValue, function1, timePickerState, i3, keyboardOptions4, keyboardActions2, timePickerColors, composer3, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13327b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i15 |= 384;
        if ((i5 & 8) != 0) {
            i15 |= 3072;
        } else if ((i4 & 3072) == 0) {
            if ((i4 & 4096) == 0) {
                zMo14911N = composerMo14944y.mo14935p(timePickerState);
            } else {
                zMo14911N = composerMo14944y.mo14911N(timePickerState);
            }
            if (zMo14911N) {
                i7 = C13781a.f101803n;
            } else {
                i7 = 1024;
            }
            i15 |= i7;
        }
        if ((16 & i5) != 0) {
            i15 |= 24576;
        } else if ((i4 & 24576) == 0) {
            if (composerMo14944y.mo14940u(i3)) {
                i8 = Http2.INITIAL_MAX_FRAME_SIZE;
            } else {
                i8 = Segment.SIZE;
            }
            i15 |= i8;
        }
        i9 = i5 & 32;
        if (i9 != 0) {
            if ((196608 & i4) == 0) {
                keyboardOptions2 = keyboardOptions;
                if (composerMo14944y.mo14935p(keyboardOptions2)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i15 |= i10;
            }
            i11 = i5 & 64;
            if (i11 != 0) {
                i15 |= 1572864;
                keyboardActions2 = keyboardActions;
            } else {
                keyboardActions2 = keyboardActions;
                if ((i4 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(keyboardActions2)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i15 |= i12;
                }
            }
            if ((128 & i5) != 0) {
                i15 |= 12582912;
            } else if ((i4 & 12582912) == 0) {
                if (composerMo14944y.mo14935p(timePickerColors)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i15 |= i13;
            }
            if ((4793491 & i15) == 4793490) {
                if (i9 != 0) {
                    keyboardOptionsM7121a = KeyboardOptions.INSTANCE.m7121a();
                } else {
                    keyboardOptionsM7121a = keyboardOptions2;
                }
                if (i11 != 0) {
                    keyboardActionsM7108a = KeyboardActions.INSTANCE.m7108a();
                } else {
                    keyboardActionsM7108a = keyboardActions2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1299172990, i15, -1, "androidx.compose.material3.TimePickerTextField (TimePicker.kt:1761)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = InteractionSourceKt.m4968a();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                final MutableInteractionSource mutableInteractionSource4 = (MutableInteractionSource) objMo14909L;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new FocusRequester();
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                focusRequester = (FocusRequester) objMo14909L2;
                final TextFieldColors textFieldColorsM12340e4 = OutlinedTextFieldDefaults.f19197a.m12340e(timePickerColors.m13212h(true), 0L, 0L, 0L, timePickerColors.m13211g(true), timePickerColors.m13211g(true), 0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 0, 0, 0, 3072, 2147483598, 4095);
                zM13357f = TimePickerSelectionMode.m13357f(i3, timePickerState.mo10751e());
                Arrangement.Vertical verticalM5027h4 = Arrangement.f7231a.m5027h();
                Alignment.Companion companion117 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyM5098a4 = ColumnKt.m5098a(verticalM5027h4, companion117.m16919k(), composerMo14944y, 0);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d7 = composerMo14944y.mo14923d();
                Modifier modifierM16934e7 = ComposedModifierKt.m16934e(composerMo14944y, modifier);
                ComposeUiNode.Companion companion118 = ComposeUiNode.INSTANCE;
                function0M19969a = companion118.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5098a4, companion118.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d7, companion118.m19973e());
                function2M19970b = companion118.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e7, companion118.m19972d());
                ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.f7322a;
                composerMo14944y.mo14936q(2011386807);
                if (zM13357f) {
                    Modifier.Companion companion119 = Modifier.INSTANCE;
                    TimeInputTokens timeInputTokens7 = TimeInputTokens.f24322a;
                    Modifier modifierM5476v7 = SizeKt.m5476v(companion119, timeInputTokens7.m14683e(), timeInputTokens7.m14681c());
                    if (TimePickerSelectionMode.m13357f(i3, TimePickerSelectionMode.INSTANCE.m13361a())) {
                        iMo10754h = m13263k0(timePickerState);
                    } else {
                        iMo10754h = timePickerState.mo10754h();
                    }
                    int i118 = iMo10754h;
                    int i119 = i15 >> 3;
                    z2 = zM13357f;
                    r13 = 0;
                    f3 = 0.0f;
                    m13281w(modifierM5476v7, i118, timePickerState, i3, timePickerColors, composerMo14944y, (i119 & 7168) | (i119 & 896) | 6 | ((i15 >> 9) & 57344));
                } else {
                    z2 = zM13357f;
                    f3 = 0.0f;
                    r13 = 0;
                }
                composerMo14944y.mo14933n();
                companion2 = TimePickerSelectionMode.INSTANCE;
                if (TimePickerSelectionMode.m13357f(i3, companion2.m13362b())) {
                    Strings.Companion companion1110 = Strings.INSTANCE;
                    iM13850a = Strings.m13850a(R.string.f19624a0);
                } else {
                    Strings.Companion companion1111 = Strings.INSTANCE;
                    iM13850a = Strings.m13850a(R.string.f19619W);
                }
                strM13855a = Strings_androidKt.m13855a(iM13850a, composerMo14944y, r13);
                Modifier.Companion companion1112 = Modifier.INSTANCE;
                Modifier modifierM13275q3 = m13275q0(companion1112, z2);
                MeasurePolicy measurePolicyM5080h4 = BoxKt.m5080h(companion117.m16923o(), r13);
                iM14891a2 = ComposablesKt.m14891a(composerMo14944y, r13);
                CompositionLocalMap compositionLocalMapMo14923d8 = composerMo14944y.mo14923d();
                Modifier modifierM16934e8 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13275q3);
                function0M19969a2 = companion118.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a2);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a2 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a2, measurePolicyM5080h4, companion118.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d8, companion118.m19973e());
                function2M19970b2 = companion118.m19970b();
                if (composerM15873a2.mo14943x()) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                } else {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e8, companion118.m19972d());
                BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.f7298a;
                Modifier modifierM17314a4 = FocusRequesterModifierKt.m17314a(companion1112, r129);
                TimeInputTokens timeInputTokens8 = TimeInputTokens.f24322a;
                Modifier modifierM5476v8 = SizeKt.m5476v(modifierM17314a4, timeInputTokens8.m14683e(), timeInputTokens8.m14681c());
                zMo14935p = composerMo14944y.mo14935p(strM13855a);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13323b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m13323b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13323b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m13323b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                Modifier modifierM21748d4 = SemanticsModifierKt.m21748d(modifierM5476v8, false, (Function1) objMo14909L3, 1, null);
                TextStyle textStyle4 = (TextStyle) composerMo14944y.mo14900C(TextKt.m13182f());
                Brush.Companion companion1113 = Brush.INSTANCE;
                Float fValueOf7 = Float.valueOf(f3);
                Color.Companion companion1114 = Color.INSTANCE;
                Pair pairM150704a7 = TuplesKt.m150704a(fValueOf7, Color.m17822h(companion1114.m17841e()));
                Pair pairM150704a8 = TuplesKt.m150704a(Float.valueOf(0.1f), Color.m17822h(companion1114.m17841e()));
                Float fValueOf8 = Float.valueOf(0.1f);
                MaterialTheme materialTheme4 = MaterialTheme.f18408a;
                int i1110 = i15 >> 3;
                int i1111 = i15 << 3;
                i14 = i15;
                BasicTextFieldKt.m6916c(textFieldValue, function1, modifierM21748d4, true, false, textStyle4, keyboardOptionsM7121a, keyboardActionsM7108a, true, 0, 0, null, null, mutableInteractionSource4, Brush.Companion.m17794e(companion1113, new Pair[]{pairM150704a7, pairM150704a8, TuplesKt.m150704a(fValueOf8, Color.m17822h(materialTheme4.m12007a(composerMo14944y, 6).getPrimary())), TuplesKt.m150704a(Float.valueOf(0.9f), Color.m17822h(materialTheme4.m12007a(composerMo14944y, 6).getPrimary())), TuplesKt.m150704a(Float.valueOf(0.9f), Color.m17822h(companion1114.m17841e())), TuplesKt.m150704a(Float.valueOf(1.0f), Color.m17822h(companion1114.m17841e()))}, 0.0f, 0.0f, 0, 14, null), ComposableLambdaKt.m16516e(825138052, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    /* JADX INFO: renamed from: b */
                    public final void m13324b(Function2 function2, Composer composer3, int i20) {
                        int i21;
                        if ((i20 & 6) == 0) {
                            i21 = i20 | (composer3.mo14911N(function2) ? 4 : 2);
                        } else {
                            i21 = i20;
                        }
                        if ((i21 & 19) == 18 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(825138052, i21, -1, "androidx.compose.material3.TimePickerTextField.<anonymous>.<anonymous>.<anonymous> (TimePicker.kt:1820)");
                        }
                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                        String strM23114i = textFieldValue.m23114i();
                        VisualTransformation visualTransformationM23168c = VisualTransformation.INSTANCE.m23168c();
                        PaddingValues paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        final MutableInteractionSource mutableInteractionSource5 = mutableInteractionSource4;
                        final TextFieldColors textFieldColors = textFieldColorsM12340e4;
                        outlinedTextFieldDefaults.m12338c(strM23114i, function2, true, true, visualTransformationM23168c, mutableInteractionSource5, false, null, null, null, null, null, null, null, textFieldColors, paddingValuesM5383a, ComposableLambdaKt.m16516e(-833003881, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13325b(Composer composer4, int i22) {
                                if ((i22 & 3) == 2 && composer4.mo14921b()) {
                                    composer4.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-833003881, i22, -1, "androidx.compose.material3.TimePickerTextField.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TimePicker.kt:1830)");
                                }
                                OutlinedTextFieldDefaults.f19197a.m12336a(true, false, mutableInteractionSource5, null, textFieldColors, ShapesKt.m12687e(TimeInputTokens.f24322a.m14682d(), composer4, 6), 0.0f, 0.0f, composer4, 100663734, 200);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m13325b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54), composer3, ((i21 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 224640, 14352384, 16320);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m13324b((Function2) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i1110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1110 & 14) | 100666368 | (3670016 & i1111) | (i1111 & 29360128), 199680, 7696);
                composerMo14944y.mo14926g();
                Modifier modifierM21745a4 = SemanticsModifierKt.m21745a(androidx.compose.foundation.layout.OffsetKt.m5352c(companion1112, 0.0f, f21519f, 1, null), new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$2
                    /* JADX INFO: renamed from: b */
                    public final void m13326b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m13326b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                });
                if (TimePickerSelectionMode.m13357f(i3, companion2.m13361a())) {
                    iM13850a2 = Strings.m13850a(R.string.f19615S);
                } else {
                    iM13850a2 = Strings.m13850a(R.string.f19620X);
                }
                composer2 = composerMo14944y;
                TextKt.m13179c(Strings_androidKt.m13855a(iM13850a2, composer2, 0), modifierM21745a4, ColorSchemeKt.m11251g(timeInputTokens8.m14686h(), composer2, 6), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TypographyKt.m13460c(timeInputTokens8.m14687i(), composer2, 6), composer2, 0, 0, 65528);
                composer2.mo14926g();
                TimePickerSelectionMode timePickerSelectionModeM13354c4 = TimePickerSelectionMode.m13354c(timePickerState.mo10751e());
                if ((i14 & 7168) != 2048) {
                    timePickerState2 = timePickerState;
                    if ((i14 & 4096) == 0) {
                    }
                    z3 = z4 | ((i14 & 57344) == 16384);
                    objMo14909L4 = composer2.mo14909L();
                    if (z3) {
                        objMo14909L4 = new TimePickerKt$TimePickerTextField$2$1(timePickerState2, i3, focusRequester, null);
                        composer2.mo14902E(objMo14909L4);
                    } else {
                        objMo14909L4 = new TimePickerKt$TimePickerTextField$2$1(timePickerState2, i3, focusRequester, null);
                        composer2.mo14902E(objMo14909L4);
                    }
                    EffectsKt.m15220e(timePickerSelectionModeM13354c4, (Function2) objMo14909L4, composer2, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    keyboardActions2 = keyboardActionsM7108a;
                } else {
                    timePickerState2 = timePickerState;
                }
                z3 = z4 | ((i14 & 57344) == 16384);
                objMo14909L4 = composer2.mo14909L();
                if (z3) {
                    objMo14909L4 = new TimePickerKt$TimePickerTextField$2$1(timePickerState2, i3, focusRequester, null);
                    composer2.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new TimePickerKt$TimePickerTextField$2$1(timePickerState2, i3, focusRequester, null);
                    composer2.mo14902E(objMo14909L4);
                }
                EffectsKt.m15220e(timePickerSelectionModeM13354c4, (Function2) objMo14909L4, composer2, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                keyboardActions2 = keyboardActionsM7108a;
            } else {
                if (i9 != 0) {
                    keyboardOptionsM7121a = KeyboardOptions.INSTANCE.m7121a();
                } else {
                    keyboardOptionsM7121a = keyboardOptions2;
                }
                if (i11 != 0) {
                    keyboardActionsM7108a = KeyboardActions.INSTANCE.m7108a();
                } else {
                    keyboardActionsM7108a = keyboardActions2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1299172990, i15, -1, "androidx.compose.material3.TimePickerTextField (TimePicker.kt:1761)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = InteractionSourceKt.m4968a();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                final MutableInteractionSource mutableInteractionSource5 = (MutableInteractionSource) objMo14909L;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new FocusRequester();
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                focusRequester = (FocusRequester) objMo14909L2;
                final TextFieldColors textFieldColorsM12340e5 = OutlinedTextFieldDefaults.f19197a.m12340e(timePickerColors.m13212h(true), 0L, 0L, 0L, timePickerColors.m13211g(true), timePickerColors.m13211g(true), 0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 0, 0, 0, 3072, 2147483598, 4095);
                zM13357f = TimePickerSelectionMode.m13357f(i3, timePickerState.mo10751e());
                Arrangement.Vertical verticalM5027h5 = Arrangement.f7231a.m5027h();
                Alignment.Companion companion1115 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyM5098a5 = ColumnKt.m5098a(verticalM5027h5, companion1115.m16919k(), composerMo14944y, 0);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d9 = composerMo14944y.mo14923d();
                Modifier modifierM16934e9 = ComposedModifierKt.m16934e(composerMo14944y, modifier);
                ComposeUiNode.Companion companion1116 = ComposeUiNode.INSTANCE;
                function0M19969a = companion1116.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5098a5, companion1116.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d9, companion1116.m19973e());
                function2M19970b = companion1116.m19970b();
                if (composerM15873a.mo14943x()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e9, companion1116.m19972d());
                ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.f7322a;
                composerMo14944y.mo14936q(2011386807);
                if (zM13357f) {
                    Modifier.Companion companion1117 = Modifier.INSTANCE;
                    TimeInputTokens timeInputTokens9 = TimeInputTokens.f24322a;
                    Modifier modifierM5476v9 = SizeKt.m5476v(companion1117, timeInputTokens9.m14683e(), timeInputTokens9.m14681c());
                    if (TimePickerSelectionMode.m13357f(i3, TimePickerSelectionMode.INSTANCE.m13361a())) {
                        iMo10754h = m13263k0(timePickerState);
                    } else {
                        iMo10754h = timePickerState.mo10754h();
                    }
                    int i1112 = iMo10754h;
                    int i1113 = i15 >> 3;
                    z2 = zM13357f;
                    r13 = 0;
                    f3 = 0.0f;
                    m13281w(modifierM5476v9, i1112, timePickerState, i3, timePickerColors, composerMo14944y, (i1113 & 7168) | (i1113 & 896) | 6 | ((i15 >> 9) & 57344));
                } else {
                    z2 = zM13357f;
                    f3 = 0.0f;
                    r13 = 0;
                }
                composerMo14944y.mo14933n();
                companion2 = TimePickerSelectionMode.INSTANCE;
                if (TimePickerSelectionMode.m13357f(i3, companion2.m13362b())) {
                    Strings.Companion companion1118 = Strings.INSTANCE;
                    iM13850a = Strings.m13850a(R.string.f19624a0);
                } else {
                    Strings.Companion companion1119 = Strings.INSTANCE;
                    iM13850a = Strings.m13850a(R.string.f19619W);
                }
                strM13855a = Strings_androidKt.m13855a(iM13850a, composerMo14944y, r13);
                Modifier.Companion companion11110 = Modifier.INSTANCE;
                Modifier modifierM13275q4 = m13275q0(companion11110, z2);
                MeasurePolicy measurePolicyM5080h5 = BoxKt.m5080h(companion1115.m16923o(), r13);
                iM14891a2 = ComposablesKt.m14891a(composerMo14944y, r13);
                CompositionLocalMap compositionLocalMapMo14923d10 = composerMo14944y.mo14923d();
                Modifier modifierM16934e10 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13275q4);
                function0M19969a2 = companion1116.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a2);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a2 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a2, measurePolicyM5080h5, companion1116.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d10, companion1116.m19973e());
                function2M19970b2 = companion1116.m19970b();
                if (composerM15873a2.mo14943x()) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                } else {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e10, companion1116.m19972d());
                BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.f7298a;
                Modifier modifierM17314a5 = FocusRequesterModifierKt.m17314a(companion11110, r129);
                TimeInputTokens timeInputTokens10 = TimeInputTokens.f24322a;
                Modifier modifierM5476v10 = SizeKt.m5476v(modifierM17314a5, timeInputTokens10.m14683e(), timeInputTokens10.m14681c());
                zMo14935p = composerMo14944y.mo14935p(strM13855a);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13323b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m13323b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13323b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m13323b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                Modifier modifierM21748d5 = SemanticsModifierKt.m21748d(modifierM5476v10, false, (Function1) objMo14909L3, 1, null);
                TextStyle textStyle5 = (TextStyle) composerMo14944y.mo14900C(TextKt.m13182f());
                Brush.Companion companion11111 = Brush.INSTANCE;
                Float fValueOf9 = Float.valueOf(f3);
                Color.Companion companion11112 = Color.INSTANCE;
                Pair pairM150704a9 = TuplesKt.m150704a(fValueOf9, Color.m17822h(companion11112.m17841e()));
                Pair pairM150704a10 = TuplesKt.m150704a(Float.valueOf(0.1f), Color.m17822h(companion11112.m17841e()));
                Float fValueOf10 = Float.valueOf(0.1f);
                MaterialTheme materialTheme5 = MaterialTheme.f18408a;
                int i1114 = i15 >> 3;
                int i1115 = i15 << 3;
                i14 = i15;
                BasicTextFieldKt.m6916c(textFieldValue, function1, modifierM21748d5, true, false, textStyle5, keyboardOptionsM7121a, keyboardActionsM7108a, true, 0, 0, null, null, mutableInteractionSource5, Brush.Companion.m17794e(companion11111, new Pair[]{pairM150704a9, pairM150704a10, TuplesKt.m150704a(fValueOf10, Color.m17822h(materialTheme5.m12007a(composerMo14944y, 6).getPrimary())), TuplesKt.m150704a(Float.valueOf(0.9f), Color.m17822h(materialTheme5.m12007a(composerMo14944y, 6).getPrimary())), TuplesKt.m150704a(Float.valueOf(0.9f), Color.m17822h(companion11112.m17841e())), TuplesKt.m150704a(Float.valueOf(1.0f), Color.m17822h(companion11112.m17841e()))}, 0.0f, 0.0f, 0, 14, null), ComposableLambdaKt.m16516e(825138052, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    /* JADX INFO: renamed from: b */
                    public final void m13324b(Function2 function2, Composer composer3, int i20) {
                        int i21;
                        if ((i20 & 6) == 0) {
                            i21 = i20 | (composer3.mo14911N(function2) ? 4 : 2);
                        } else {
                            i21 = i20;
                        }
                        if ((i21 & 19) == 18 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(825138052, i21, -1, "androidx.compose.material3.TimePickerTextField.<anonymous>.<anonymous>.<anonymous> (TimePicker.kt:1820)");
                        }
                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                        String strM23114i = textFieldValue.m23114i();
                        VisualTransformation visualTransformationM23168c = VisualTransformation.INSTANCE.m23168c();
                        PaddingValues paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                        final MutableInteractionSource mutableInteractionSource6 = mutableInteractionSource5;
                        final TextFieldColors textFieldColors = textFieldColorsM12340e5;
                        outlinedTextFieldDefaults.m12338c(strM23114i, function2, true, true, visualTransformationM23168c, mutableInteractionSource6, false, null, null, null, null, null, null, null, textFieldColors, paddingValuesM5383a, ComposableLambdaKt.m16516e(-833003881, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13325b(Composer composer4, int i22) {
                                if ((i22 & 3) == 2 && composer4.mo14921b()) {
                                    composer4.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-833003881, i22, -1, "androidx.compose.material3.TimePickerTextField.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TimePicker.kt:1830)");
                                }
                                OutlinedTextFieldDefaults.f19197a.m12336a(true, false, mutableInteractionSource6, null, textFieldColors, ShapesKt.m12687e(TimeInputTokens.f24322a.m14682d(), composer4, 6), 0.0f, 0.0f, composer4, 100663734, 200);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m13325b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54), composer3, ((i21 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 224640, 14352384, 16320);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m13324b((Function2) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i1114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1114 & 14) | 100666368 | (3670016 & i1115) | (i1115 & 29360128), 199680, 7696);
                composerMo14944y.mo14926g();
                Modifier modifierM21745a5 = SemanticsModifierKt.m21745a(androidx.compose.foundation.layout.OffsetKt.m5352c(companion11110, 0.0f, f21519f, 1, null), new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$2
                    /* JADX INFO: renamed from: b */
                    public final void m13326b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m13326b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                });
                if (TimePickerSelectionMode.m13357f(i3, companion2.m13361a())) {
                    iM13850a2 = Strings.m13850a(R.string.f19615S);
                } else {
                    iM13850a2 = Strings.m13850a(R.string.f19620X);
                }
                composer2 = composerMo14944y;
                TextKt.m13179c(Strings_androidKt.m13855a(iM13850a2, composer2, 0), modifierM21745a5, ColorSchemeKt.m11251g(timeInputTokens10.m14686h(), composer2, 6), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TypographyKt.m13460c(timeInputTokens10.m14687i(), composer2, 6), composer2, 0, 0, 65528);
                composer2.mo14926g();
                TimePickerSelectionMode timePickerSelectionModeM13354c5 = TimePickerSelectionMode.m13354c(timePickerState.mo10751e());
                if ((i14 & 7168) != 2048) {
                    timePickerState2 = timePickerState;
                    if ((i14 & 4096) == 0) {
                    }
                    z3 = z4 | ((i14 & 57344) == 16384);
                    objMo14909L4 = composer2.mo14909L();
                    if (z3) {
                        objMo14909L4 = new TimePickerKt$TimePickerTextField$2$1(timePickerState2, i3, focusRequester, null);
                        composer2.mo14902E(objMo14909L4);
                    } else {
                        objMo14909L4 = new TimePickerKt$TimePickerTextField$2$1(timePickerState2, i3, focusRequester, null);
                        composer2.mo14902E(objMo14909L4);
                    }
                    EffectsKt.m15220e(timePickerSelectionModeM13354c5, (Function2) objMo14909L4, composer2, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    keyboardActions2 = keyboardActionsM7108a;
                } else {
                    timePickerState2 = timePickerState;
                }
                z3 = z4 | ((i14 & 57344) == 16384);
                objMo14909L4 = composer2.mo14909L();
                if (z3) {
                    objMo14909L4 = new TimePickerKt$TimePickerTextField$2$1(timePickerState2, i3, focusRequester, null);
                    composer2.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new TimePickerKt$TimePickerTextField$2$1(timePickerState2, i3, focusRequester, null);
                    composer2.mo14902E(objMo14909L4);
                }
                EffectsKt.m15220e(timePickerSelectionModeM13354c5, (Function2) objMo14909L4, composer2, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                keyboardActions2 = keyboardActionsM7108a;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final KeyboardOptions keyboardOptions5 = keyboardOptionsM7121a;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13327b(Composer composer3, int i20) {
                        TimePickerKt.m13279u(modifier, textFieldValue, function1, timePickerState, i3, keyboardOptions5, keyboardActions2, timePickerColors, composer3, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13327b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i15 |= 196608;
        keyboardOptions2 = keyboardOptions;
        i11 = i5 & 64;
        if (i11 != 0) {
            i15 |= 1572864;
            keyboardActions2 = keyboardActions;
        } else {
            keyboardActions2 = keyboardActions;
            if ((i4 & 1572864) == 0) {
                if (composerMo14944y.mo14935p(keyboardActions2)) {
                    i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i12 = 524288;
                }
                i15 |= i12;
            }
        }
        if ((128 & i5) != 0) {
            i15 |= 12582912;
        } else if ((i4 & 12582912) == 0) {
            if (composerMo14944y.mo14935p(timePickerColors)) {
                i13 = 8388608;
            } else {
                i13 = 4194304;
            }
            i15 |= i13;
        }
        if ((4793491 & i15) == 4793490) {
            if (i9 != 0) {
                keyboardOptionsM7121a = KeyboardOptions.INSTANCE.m7121a();
            } else {
                keyboardOptionsM7121a = keyboardOptions2;
            }
            if (i11 != 0) {
                keyboardActionsM7108a = KeyboardActions.INSTANCE.m7108a();
            } else {
                keyboardActionsM7108a = keyboardActions2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1299172990, i15, -1, "androidx.compose.material3.TimePickerTextField (TimePicker.kt:1761)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = InteractionSourceKt.m4968a();
                composerMo14944y.mo14902E(objMo14909L);
            }
            final MutableInteractionSource mutableInteractionSource6 = (MutableInteractionSource) objMo14909L;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = new FocusRequester();
                composerMo14944y.mo14902E(objMo14909L2);
            }
            focusRequester = (FocusRequester) objMo14909L2;
            final TextFieldColors textFieldColorsM12340e6 = OutlinedTextFieldDefaults.f19197a.m12340e(timePickerColors.m13212h(true), 0L, 0L, 0L, timePickerColors.m13211g(true), timePickerColors.m13211g(true), 0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 0, 0, 0, 3072, 2147483598, 4095);
            zM13357f = TimePickerSelectionMode.m13357f(i3, timePickerState.mo10751e());
            Arrangement.Vertical verticalM5027h6 = Arrangement.f7231a.m5027h();
            Alignment.Companion companion11113 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyM5098a6 = ColumnKt.m5098a(verticalM5027h6, companion11113.m16919k(), composerMo14944y, 0);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d11 = composerMo14944y.mo14923d();
            Modifier modifierM16934e11 = ComposedModifierKt.m16934e(composerMo14944y, modifier);
            ComposeUiNode.Companion companion11114 = ComposeUiNode.INSTANCE;
            function0M19969a = companion11114.m19969a();
            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.mo14943x()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5098a6, companion11114.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d11, companion11114.m19973e());
            function2M19970b = companion11114.m19970b();
            if (composerM15873a.mo14943x()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e11, companion11114.m19972d());
            ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.f7322a;
            composerMo14944y.mo14936q(2011386807);
            if (zM13357f) {
                Modifier.Companion companion11115 = Modifier.INSTANCE;
                TimeInputTokens timeInputTokens11 = TimeInputTokens.f24322a;
                Modifier modifierM5476v11 = SizeKt.m5476v(companion11115, timeInputTokens11.m14683e(), timeInputTokens11.m14681c());
                if (TimePickerSelectionMode.m13357f(i3, TimePickerSelectionMode.INSTANCE.m13361a())) {
                    iMo10754h = m13263k0(timePickerState);
                } else {
                    iMo10754h = timePickerState.mo10754h();
                }
                int i1116 = iMo10754h;
                int i1117 = i15 >> 3;
                z2 = zM13357f;
                r13 = 0;
                f3 = 0.0f;
                m13281w(modifierM5476v11, i1116, timePickerState, i3, timePickerColors, composerMo14944y, (i1117 & 7168) | (i1117 & 896) | 6 | ((i15 >> 9) & 57344));
            } else {
                z2 = zM13357f;
                f3 = 0.0f;
                r13 = 0;
            }
            composerMo14944y.mo14933n();
            companion2 = TimePickerSelectionMode.INSTANCE;
            if (TimePickerSelectionMode.m13357f(i3, companion2.m13362b())) {
                Strings.Companion companion11116 = Strings.INSTANCE;
                iM13850a = Strings.m13850a(R.string.f19624a0);
            } else {
                Strings.Companion companion11117 = Strings.INSTANCE;
                iM13850a = Strings.m13850a(R.string.f19619W);
            }
            strM13855a = Strings_androidKt.m13855a(iM13850a, composerMo14944y, r13);
            Modifier.Companion companion11118 = Modifier.INSTANCE;
            Modifier modifierM13275q5 = m13275q0(companion11118, z2);
            MeasurePolicy measurePolicyM5080h6 = BoxKt.m5080h(companion11113.m16923o(), r13);
            iM14891a2 = ComposablesKt.m14891a(composerMo14944y, r13);
            CompositionLocalMap compositionLocalMapMo14923d12 = composerMo14944y.mo14923d();
            Modifier modifierM16934e12 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13275q5);
            function0M19969a2 = companion11114.m19969a();
            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.mo14943x()) {
                composerMo14944y.mo14915R(function0M19969a2);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a2 = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a2, measurePolicyM5080h6, companion11114.m19971c());
            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d12, companion11114.m19973e());
            function2M19970b2 = companion11114.m19970b();
            if (composerM15873a2.mo14943x()) {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            } else {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            }
            Updater.m15877e(composerM15873a2, modifierM16934e12, companion11114.m19972d());
            BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.f7298a;
            Modifier modifierM17314a6 = FocusRequesterModifierKt.m17314a(companion11118, r129);
            TimeInputTokens timeInputTokens12 = TimeInputTokens.f24322a;
            Modifier modifierM5476v12 = SizeKt.m5476v(modifierM17314a6, timeInputTokens12.m14683e(), timeInputTokens12.m14681c());
            zMo14935p = composerMo14944y.mo14935p(strM13855a);
            objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13323b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m13323b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            } else {
                objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13323b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m13323b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            }
            Modifier modifierM21748d6 = SemanticsModifierKt.m21748d(modifierM5476v12, false, (Function1) objMo14909L3, 1, null);
            TextStyle textStyle6 = (TextStyle) composerMo14944y.mo14900C(TextKt.m13182f());
            Brush.Companion companion11119 = Brush.INSTANCE;
            Float fValueOf11 = Float.valueOf(f3);
            Color.Companion companion111110 = Color.INSTANCE;
            Pair pairM150704a11 = TuplesKt.m150704a(fValueOf11, Color.m17822h(companion111110.m17841e()));
            Pair pairM150704a12 = TuplesKt.m150704a(Float.valueOf(0.1f), Color.m17822h(companion111110.m17841e()));
            Float fValueOf12 = Float.valueOf(0.1f);
            MaterialTheme materialTheme6 = MaterialTheme.f18408a;
            int i1118 = i15 >> 3;
            int i1119 = i15 << 3;
            i14 = i15;
            BasicTextFieldKt.m6916c(textFieldValue, function1, modifierM21748d6, true, false, textStyle6, keyboardOptionsM7121a, keyboardActionsM7108a, true, 0, 0, null, null, mutableInteractionSource6, Brush.Companion.m17794e(companion11119, new Pair[]{pairM150704a11, pairM150704a12, TuplesKt.m150704a(fValueOf12, Color.m17822h(materialTheme6.m12007a(composerMo14944y, 6).getPrimary())), TuplesKt.m150704a(Float.valueOf(0.9f), Color.m17822h(materialTheme6.m12007a(composerMo14944y, 6).getPrimary())), TuplesKt.m150704a(Float.valueOf(0.9f), Color.m17822h(companion111110.m17841e())), TuplesKt.m150704a(Float.valueOf(1.0f), Color.m17822h(companion111110.m17841e()))}, 0.0f, 0.0f, 0, 14, null), ComposableLambdaKt.m16516e(825138052, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                /* JADX INFO: renamed from: b */
                public final void m13324b(Function2 function2, Composer composer3, int i20) {
                    int i21;
                    if ((i20 & 6) == 0) {
                        i21 = i20 | (composer3.mo14911N(function2) ? 4 : 2);
                    } else {
                        i21 = i20;
                    }
                    if ((i21 & 19) == 18 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(825138052, i21, -1, "androidx.compose.material3.TimePickerTextField.<anonymous>.<anonymous>.<anonymous> (TimePicker.kt:1820)");
                    }
                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                    String strM23114i = textFieldValue.m23114i();
                    VisualTransformation visualTransformationM23168c = VisualTransformation.INSTANCE.m23168c();
                    PaddingValues paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    final MutableInteractionSource mutableInteractionSource7 = mutableInteractionSource6;
                    final TextFieldColors textFieldColors = textFieldColorsM12340e6;
                    outlinedTextFieldDefaults.m12338c(strM23114i, function2, true, true, visualTransformationM23168c, mutableInteractionSource7, false, null, null, null, null, null, null, null, textFieldColors, paddingValuesM5383a, ComposableLambdaKt.m16516e(-833003881, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13325b(Composer composer4, int i22) {
                            if ((i22 & 3) == 2 && composer4.mo14921b()) {
                                composer4.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-833003881, i22, -1, "androidx.compose.material3.TimePickerTextField.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TimePicker.kt:1830)");
                            }
                            OutlinedTextFieldDefaults.f19197a.m12336a(true, false, mutableInteractionSource7, null, textFieldColors, ShapesKt.m12687e(TimeInputTokens.f24322a.m14682d(), composer4, 6), 0.0f, 0.0f, composer4, 100663734, 200);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13325b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer3, 54), composer3, ((i21 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 224640, 14352384, 16320);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    m13324b((Function2) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i1118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1118 & 14) | 100666368 | (3670016 & i1119) | (i1119 & 29360128), 199680, 7696);
            composerMo14944y.mo14926g();
            Modifier modifierM21745a6 = SemanticsModifierKt.m21745a(androidx.compose.foundation.layout.OffsetKt.m5352c(companion11118, 0.0f, f21519f, 1, null), new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$2
                /* JADX INFO: renamed from: b */
                public final void m13326b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m13326b((SemanticsPropertyReceiver) obj);
                    return Unit.f175455a;
                }
            });
            if (TimePickerSelectionMode.m13357f(i3, companion2.m13361a())) {
                iM13850a2 = Strings.m13850a(R.string.f19615S);
            } else {
                iM13850a2 = Strings.m13850a(R.string.f19620X);
            }
            composer2 = composerMo14944y;
            TextKt.m13179c(Strings_androidKt.m13855a(iM13850a2, composer2, 0), modifierM21745a6, ColorSchemeKt.m11251g(timeInputTokens12.m14686h(), composer2, 6), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TypographyKt.m13460c(timeInputTokens12.m14687i(), composer2, 6), composer2, 0, 0, 65528);
            composer2.mo14926g();
            TimePickerSelectionMode timePickerSelectionModeM13354c6 = TimePickerSelectionMode.m13354c(timePickerState.mo10751e());
            if ((i14 & 7168) != 2048) {
                timePickerState2 = timePickerState;
                if ((i14 & 4096) == 0) {
                }
                z3 = z4 | ((i14 & 57344) == 16384);
                objMo14909L4 = composer2.mo14909L();
                if (z3) {
                    objMo14909L4 = new TimePickerKt$TimePickerTextField$2$1(timePickerState2, i3, focusRequester, null);
                    composer2.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new TimePickerKt$TimePickerTextField$2$1(timePickerState2, i3, focusRequester, null);
                    composer2.mo14902E(objMo14909L4);
                }
                EffectsKt.m15220e(timePickerSelectionModeM13354c6, (Function2) objMo14909L4, composer2, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                keyboardActions2 = keyboardActionsM7108a;
            } else {
                timePickerState2 = timePickerState;
            }
            z3 = z4 | ((i14 & 57344) == 16384);
            objMo14909L4 = composer2.mo14909L();
            if (z3) {
                objMo14909L4 = new TimePickerKt$TimePickerTextField$2$1(timePickerState2, i3, focusRequester, null);
                composer2.mo14902E(objMo14909L4);
            } else {
                objMo14909L4 = new TimePickerKt$TimePickerTextField$2$1(timePickerState2, i3, focusRequester, null);
                composer2.mo14902E(objMo14909L4);
            }
            EffectsKt.m15220e(timePickerSelectionModeM13354c6, (Function2) objMo14909L4, composer2, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            keyboardActions2 = keyboardActionsM7108a;
        } else {
            if (i9 != 0) {
                keyboardOptionsM7121a = KeyboardOptions.INSTANCE.m7121a();
            } else {
                keyboardOptionsM7121a = keyboardOptions2;
            }
            if (i11 != 0) {
                keyboardActionsM7108a = KeyboardActions.INSTANCE.m7108a();
            } else {
                keyboardActionsM7108a = keyboardActions2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1299172990, i15, -1, "androidx.compose.material3.TimePickerTextField (TimePicker.kt:1761)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = InteractionSourceKt.m4968a();
                composerMo14944y.mo14902E(objMo14909L);
            }
            final MutableInteractionSource mutableInteractionSource7 = (MutableInteractionSource) objMo14909L;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = new FocusRequester();
                composerMo14944y.mo14902E(objMo14909L2);
            }
            focusRequester = (FocusRequester) objMo14909L2;
            final TextFieldColors textFieldColorsM12340e7 = OutlinedTextFieldDefaults.f19197a.m12340e(timePickerColors.m13212h(true), 0L, 0L, 0L, timePickerColors.m13211g(true), timePickerColors.m13211g(true), 0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, 0, 0, 0, 3072, 2147483598, 4095);
            zM13357f = TimePickerSelectionMode.m13357f(i3, timePickerState.mo10751e());
            Arrangement.Vertical verticalM5027h7 = Arrangement.f7231a.m5027h();
            Alignment.Companion companion111111 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyM5098a7 = ColumnKt.m5098a(verticalM5027h7, companion111111.m16919k(), composerMo14944y, 0);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d13 = composerMo14944y.mo14923d();
            Modifier modifierM16934e13 = ComposedModifierKt.m16934e(composerMo14944y, modifier);
            ComposeUiNode.Companion companion111112 = ComposeUiNode.INSTANCE;
            function0M19969a = companion111112.m19969a();
            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.mo14943x()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5098a7, companion111112.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d13, companion111112.m19973e());
            function2M19970b = companion111112.m19970b();
            if (composerM15873a.mo14943x()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e13, companion111112.m19972d());
            ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.f7322a;
            composerMo14944y.mo14936q(2011386807);
            if (zM13357f) {
                Modifier.Companion companion111113 = Modifier.INSTANCE;
                TimeInputTokens timeInputTokens13 = TimeInputTokens.f24322a;
                Modifier modifierM5476v13 = SizeKt.m5476v(companion111113, timeInputTokens13.m14683e(), timeInputTokens13.m14681c());
                if (TimePickerSelectionMode.m13357f(i3, TimePickerSelectionMode.INSTANCE.m13361a())) {
                    iMo10754h = m13263k0(timePickerState);
                } else {
                    iMo10754h = timePickerState.mo10754h();
                }
                int i11110 = iMo10754h;
                int i11111 = i15 >> 3;
                z2 = zM13357f;
                r13 = 0;
                f3 = 0.0f;
                m13281w(modifierM5476v13, i11110, timePickerState, i3, timePickerColors, composerMo14944y, (i11111 & 7168) | (i11111 & 896) | 6 | ((i15 >> 9) & 57344));
            } else {
                z2 = zM13357f;
                f3 = 0.0f;
                r13 = 0;
            }
            composerMo14944y.mo14933n();
            companion2 = TimePickerSelectionMode.INSTANCE;
            if (TimePickerSelectionMode.m13357f(i3, companion2.m13362b())) {
                Strings.Companion companion111114 = Strings.INSTANCE;
                iM13850a = Strings.m13850a(R.string.f19624a0);
            } else {
                Strings.Companion companion111115 = Strings.INSTANCE;
                iM13850a = Strings.m13850a(R.string.f19619W);
            }
            strM13855a = Strings_androidKt.m13855a(iM13850a, composerMo14944y, r13);
            Modifier.Companion companion111116 = Modifier.INSTANCE;
            Modifier modifierM13275q6 = m13275q0(companion111116, z2);
            MeasurePolicy measurePolicyM5080h7 = BoxKt.m5080h(companion111111.m16923o(), r13);
            iM14891a2 = ComposablesKt.m14891a(composerMo14944y, r13);
            CompositionLocalMap compositionLocalMapMo14923d14 = composerMo14944y.mo14923d();
            Modifier modifierM16934e14 = ComposedModifierKt.m16934e(composerMo14944y, modifierM13275q6);
            function0M19969a2 = companion111112.m19969a();
            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.mo14943x()) {
                composerMo14944y.mo14915R(function0M19969a2);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a2 = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a2, measurePolicyM5080h7, companion111112.m19971c());
            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d14, companion111112.m19973e());
            function2M19970b2 = companion111112.m19970b();
            if (composerM15873a2.mo14943x()) {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            } else {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            }
            Updater.m15877e(composerM15873a2, modifierM16934e14, companion111112.m19972d());
            BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.f7298a;
            Modifier modifierM17314a7 = FocusRequesterModifierKt.m17314a(companion111116, r129);
            TimeInputTokens timeInputTokens14 = TimeInputTokens.f24322a;
            Modifier modifierM5476v14 = SizeKt.m5476v(modifierM17314a7, timeInputTokens14.m14683e(), timeInputTokens14.m14681c());
            zMo14935p = composerMo14944y.mo14935p(strM13855a);
            objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13323b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m13323b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            } else {
                objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13323b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m13323b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            }
            Modifier modifierM21748d7 = SemanticsModifierKt.m21748d(modifierM5476v14, false, (Function1) objMo14909L3, 1, null);
            TextStyle textStyle7 = (TextStyle) composerMo14944y.mo14900C(TextKt.m13182f());
            Brush.Companion companion111117 = Brush.INSTANCE;
            Float fValueOf13 = Float.valueOf(f3);
            Color.Companion companion111118 = Color.INSTANCE;
            Pair pairM150704a13 = TuplesKt.m150704a(fValueOf13, Color.m17822h(companion111118.m17841e()));
            Pair pairM150704a14 = TuplesKt.m150704a(Float.valueOf(0.1f), Color.m17822h(companion111118.m17841e()));
            Float fValueOf14 = Float.valueOf(0.1f);
            MaterialTheme materialTheme7 = MaterialTheme.f18408a;
            int i11112 = i15 >> 3;
            int i11113 = i15 << 3;
            i14 = i15;
            BasicTextFieldKt.m6916c(textFieldValue, function1, modifierM21748d7, true, false, textStyle7, keyboardOptionsM7121a, keyboardActionsM7108a, true, 0, 0, null, null, mutableInteractionSource7, Brush.Companion.m17794e(companion111117, new Pair[]{pairM150704a13, pairM150704a14, TuplesKt.m150704a(fValueOf14, Color.m17822h(materialTheme7.m12007a(composerMo14944y, 6).getPrimary())), TuplesKt.m150704a(Float.valueOf(0.9f), Color.m17822h(materialTheme7.m12007a(composerMo14944y, 6).getPrimary())), TuplesKt.m150704a(Float.valueOf(0.9f), Color.m17822h(companion111118.m17841e())), TuplesKt.m150704a(Float.valueOf(1.0f), Color.m17822h(companion111118.m17841e()))}, 0.0f, 0.0f, 0, 14, null), ComposableLambdaKt.m16516e(825138052, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                /* JADX INFO: renamed from: b */
                public final void m13324b(Function2 function2, Composer composer3, int i20) {
                    int i21;
                    if ((i20 & 6) == 0) {
                        i21 = i20 | (composer3.mo14911N(function2) ? 4 : 2);
                    } else {
                        i21 = i20;
                    }
                    if ((i21 & 19) == 18 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(825138052, i21, -1, "androidx.compose.material3.TimePickerTextField.<anonymous>.<anonymous>.<anonymous> (TimePicker.kt:1820)");
                    }
                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                    String strM23114i = textFieldValue.m23114i();
                    VisualTransformation visualTransformationM23168c = VisualTransformation.INSTANCE.m23168c();
                    PaddingValues paddingValuesM5383a = PaddingKt.m5383a(C1840Dp.m23553h(0));
                    final MutableInteractionSource mutableInteractionSource8 = mutableInteractionSource7;
                    final TextFieldColors textFieldColors = textFieldColorsM12340e7;
                    outlinedTextFieldDefaults.m12338c(strM23114i, function2, true, true, visualTransformationM23168c, mutableInteractionSource8, false, null, null, null, null, null, null, null, textFieldColors, paddingValuesM5383a, ComposableLambdaKt.m16516e(-833003881, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13325b(Composer composer4, int i22) {
                            if ((i22 & 3) == 2 && composer4.mo14921b()) {
                                composer4.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-833003881, i22, -1, "androidx.compose.material3.TimePickerTextField.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TimePicker.kt:1830)");
                            }
                            OutlinedTextFieldDefaults.f19197a.m12336a(true, false, mutableInteractionSource8, null, textFieldColors, ShapesKt.m12687e(TimeInputTokens.f24322a.m14682d(), composer4, 6), 0.0f, 0.0f, composer4, 100663734, 200);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13325b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer3, 54), composer3, ((i21 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 224640, 14352384, 16320);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    m13324b((Function2) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i11112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11112 & 14) | 100666368 | (3670016 & i11113) | (i11113 & 29360128), 199680, 7696);
            composerMo14944y.mo14926g();
            Modifier modifierM21745a7 = SemanticsModifierKt.m21745a(androidx.compose.foundation.layout.OffsetKt.m5352c(companion111116, 0.0f, f21519f, 1, null), new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$2
                /* JADX INFO: renamed from: b */
                public final void m13326b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m13326b((SemanticsPropertyReceiver) obj);
                    return Unit.f175455a;
                }
            });
            if (TimePickerSelectionMode.m13357f(i3, companion2.m13361a())) {
                iM13850a2 = Strings.m13850a(R.string.f19615S);
            } else {
                iM13850a2 = Strings.m13850a(R.string.f19620X);
            }
            composer2 = composerMo14944y;
            TextKt.m13179c(Strings_androidKt.m13855a(iM13850a2, composer2, 0), modifierM21745a7, ColorSchemeKt.m11251g(timeInputTokens14.m14686h(), composer2, 6), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TypographyKt.m13460c(timeInputTokens14.m14687i(), composer2, 6), composer2, 0, 0, 65528);
            composer2.mo14926g();
            TimePickerSelectionMode timePickerSelectionModeM13354c7 = TimePickerSelectionMode.m13354c(timePickerState.mo10751e());
            if ((i14 & 7168) != 2048) {
                timePickerState2 = timePickerState;
                if ((i14 & 4096) == 0) {
                }
                z3 = z4 | ((i14 & 57344) == 16384);
                objMo14909L4 = composer2.mo14909L();
                if (z3) {
                    objMo14909L4 = new TimePickerKt$TimePickerTextField$2$1(timePickerState2, i3, focusRequester, null);
                    composer2.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new TimePickerKt$TimePickerTextField$2$1(timePickerState2, i3, focusRequester, null);
                    composer2.mo14902E(objMo14909L4);
                }
                EffectsKt.m15220e(timePickerSelectionModeM13354c7, (Function2) objMo14909L4, composer2, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                keyboardActions2 = keyboardActionsM7108a;
            } else {
                timePickerState2 = timePickerState;
            }
            z3 = z4 | ((i14 & 57344) == 16384);
            objMo14909L4 = composer2.mo14909L();
            if (z3) {
                objMo14909L4 = new TimePickerKt$TimePickerTextField$2$1(timePickerState2, i3, focusRequester, null);
                composer2.mo14902E(objMo14909L4);
            } else {
                objMo14909L4 = new TimePickerKt$TimePickerTextField$2$1(timePickerState2, i3, focusRequester, null);
                composer2.mo14902E(objMo14909L4);
            }
            EffectsKt.m15220e(timePickerSelectionModeM13354c7, (Function2) objMo14909L4, composer2, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            keyboardActions2 = keyboardActionsM7108a;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final KeyboardOptions keyboardOptions6 = keyboardOptionsM7121a;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13327b(Composer composer3, int i20) {
                    TimePickerKt.m13279u(modifier, textFieldValue, function1, timePickerState, i3, keyboardOptions6, keyboardActions2, timePickerColors, composer3, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13327b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: v */
    private static final boolean m13280v(State state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static final void m13281w(final Modifier modifier, final int i3, final TimePickerState timePickerState, final int i4, final TimePickerColors timePickerColors, Composer composer, final int i5) {
        int i6;
        int iM13850a;
        Composer composer2;
        Composer composerMo14944y = composer.mo14944y(-1148055889);
        if ((i5 & 6) == 0) {
            i6 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= composerMo14944y.mo14940u(i3) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= (i5 & 512) == 0 ? composerMo14944y.mo14935p(timePickerState) : composerMo14944y.mo14911N(timePickerState) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= composerMo14944y.mo14940u(i4) ? C13781a.f101803n : 1024;
        }
        if ((i5 & 24576) == 0) {
            i6 |= composerMo14944y.mo14935p(timePickerColors) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i6 & 9363) == 9362 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            composer2 = composerMo14944y;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1148055889, i6, -1, "androidx.compose.material3.TimeSelector (TimePicker.kt:1348)");
            }
            boolean zM13357f = TimePickerSelectionMode.m13357f(timePickerState.mo10751e(), i4);
            if (TimePickerSelectionMode.m13357f(i4, TimePickerSelectionMode.INSTANCE.m13361a())) {
                Strings.Companion companion = Strings.INSTANCE;
                iM13850a = Strings.m13850a(R.string.f19617U);
            } else {
                Strings.Companion companion2 = Strings.INSTANCE;
                iM13850a = Strings.m13850a(R.string.f19621Y);
            }
            final String strM13855a = Strings_androidKt.m13855a(iM13850a, composerMo14944y, 0);
            long jM13211g = timePickerColors.m13211g(zM13357f);
            final long jM13212h = timePickerColors.m13212h(zM13357f);
            boolean zMo14935p = composerMo14944y.mo14935p(strM13855a);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimeSelector$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13328b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21698e());
                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m13328b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            Modifier modifierM21747c = SemanticsModifierKt.m21747c(modifier, true, (Function1) objMo14909L);
            Shape shapeM12687e = ShapesKt.m12687e(TimePickerTokens.f24374a.m14711v(), composerMo14944y, 6);
            boolean z2 = ((i6 & 7168) == 2048) | ((i6 & 896) == 256 || ((i6 & 512) != 0 && composerMo14944y.mo14911N(timePickerState)));
            Object objMo14909L2 = composerMo14944y.mo14909L();
            if (z2 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimeSelector$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168226invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168226invoke() {
                        if (TimePickerSelectionMode.m13357f(i4, timePickerState.mo10751e())) {
                            return;
                        }
                        timePickerState.mo10750d(i4);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            composer2 = composerMo14944y;
            SurfaceKt.m12941b(zM13357f, (Function0) objMo14909L2, modifierM21747c, false, shapeM12687e, jM13211g, 0L, 0.0f, 0.0f, null, null, ComposableLambdaKt.m16516e(-1477282471, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimeSelector$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13329b(Composer composer3, int i7) {
                    if ((i7 & 3) == 2 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1477282471, i7, -1, "androidx.compose.material3.TimeSelector.<anonymous> (TimePicker.kt:1376)");
                    }
                    final String strM13269n0 = TimePickerKt.m13269n0(i4, timePickerState.getIs24hour(), i3, composer3, 0);
                    Alignment alignmentM16913e = Alignment.INSTANCE.m16913e();
                    int i8 = i3;
                    long j3 = jM13212h;
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(alignmentM16913e, false);
                    int iM14891a = ComposablesKt.m14891a(composer3, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer3.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer3, companion3);
                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a = companion4.m19969a();
                    if (!(composer3.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer3.mo14928i();
                    if (composer3.mo14943x()) {
                        composer3.mo14915R(function0M19969a);
                    } else {
                        composer3.mo14924e();
                    }
                    Composer composerM15873a = Updater.m15873a(composer3);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h, companion4.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion4.m19973e());
                    Function2 function2M19970b = companion4.m19970b();
                    if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion4.m19972d());
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                    boolean zMo14935p2 = composer3.mo14935p(strM13269n0);
                    Object objMo14909L3 = composer3.mo14909L();
                    if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                        objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimeSelector$3$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13330b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13269n0);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m13330b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer3.mo14902E(objMo14909L3);
                    }
                    TextKt.m13179c(CalendarLocale_jvmKt.m10990c(i8, 2, 0, false, 6, null), SemanticsModifierKt.m21748d(companion3, false, (Function1) objMo14909L3, 1, null), j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 0, 0, 131064);
                    composer3.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13329b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composer2, 0, 48, 1992);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimeSelector$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13331b(Composer composer3, int i7) {
                    TimePickerKt.m13281w(modifier, i3, timePickerState, i4, timePickerColors, composer3, RecomposeScopeImplKt.m15433a(i5 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13331b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final void m13282x(final boolean z2, final Shape shape, final Function0 function0, final TimePickerColors timePickerColors, final Function3 function3, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(-1937408098);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14938s(z2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14935p(shape) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14911N(function0) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerMo14944y.mo14935p(timePickerColors) ? C13781a.f101803n : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerMo14944y.mo14911N(function3) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i4 & 9363) == 9362 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1937408098, i4, -1, "androidx.compose.material3.ToggleItem (TimePicker.kt:1304)");
            }
            long jM13210f = timePickerColors.m13210f(z2);
            long jM13209e = timePickerColors.m13209e(z2);
            Modifier modifierM5460f = SizeKt.m5460f(ZIndexModifierKt.m16984a(Modifier.INSTANCE, z2 ? 0.0f : 1.0f), 0.0f, 1, null);
            boolean z3 = (i4 & 14) == 4;
            Object objMo14909L = composerMo14944y.mo14909L();
            if (z3 || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$ToggleItem$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13332b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21901n0(semanticsPropertyReceiver, z2);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m13332b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            ButtonKt.m10978e(function0, SemanticsModifierKt.m21748d(modifierM5460f, false, (Function1) objMo14909L, 1, null), false, shape, ButtonDefaults.f16358a.m10967z(jM13209e, jM13210f, 0L, 0L, composerMo14944y, 24576, 12), null, null, PaddingKt.m5383a(C1840Dp.m23553h(0)), null, function3, composerMo14944y, ((i4 >> 6) & 14) | 12582912 | ((i4 << 6) & 7168) | ((i4 << 15) & 1879048192), 356);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$ToggleItem$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13333b(Composer composer2, int i5) {
                    TimePickerKt.m13282x(z2, shape, function0, timePickerColors, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13333b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static final void m13283y(final TimePickerState timePickerState, final TimePickerColors timePickerColors, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(2054675515);
        if ((i3 & 6) == 0) {
            i4 = ((i3 & 8) == 0 ? composerMo14944y.mo14935p(timePickerState) : composerMo14944y.mo14911N(timePickerState) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14935p(timePickerColors) ? 32 : 16;
        }
        if ((i4 & 19) == 18 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(2054675515, i4, -1, "androidx.compose.material3.VerticalClockDisplay (TimePicker.kt:1106)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM5021b = Arrangement.f7231a.m5021b();
            Modifier.Companion companion = Modifier.INSTANCE;
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalOrVerticalM5021b, companion2.m16920l(), composerMo14944y, 6);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, companion);
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion3.m19969a();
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
            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion3.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
            Function2 function2M19970b = companion3.m19970b();
            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
            m13244b(timePickerState, timePickerColors, composerMo14944y, i4 & WebSocketProtocol.PAYLOAD_SHORT);
            composerMo14944y.mo14936q(-709485014);
            if (!timePickerState.getIs24hour()) {
                Modifier modifierM5395m = PaddingKt.m5395m(companion, f21526m, 0.0f, 0.0f, 0.0f, 14, null);
                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                int iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5395m);
                Function0 function0M19969a2 = companion3.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a2);
                } else {
                    composerMo14944y.mo14924e();
                }
                Composer composerM15873a2 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion3.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                Function2 function2M19970b2 = companion3.m19970b();
                if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                TimePickerTokens timePickerTokens = TimePickerTokens.f24374a;
                int i5 = i4 << 3;
                m13284z(SizeKt.m5476v(companion, timePickerTokens.m14709t(), timePickerTokens.m14708s()), timePickerState, timePickerColors, composerMo14944y, (i5 & 896) | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6);
                composerMo14944y.mo14926g();
            }
            composerMo14944y.mo14933n();
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$VerticalClockDisplay$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13334b(Composer composer2, int i6) {
                    TimePickerKt.m13283y(timePickerState, timePickerColors, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13334b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static final void m13284z(final Modifier modifier, final TimePickerState timePickerState, final TimePickerColors timePickerColors, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(-1898918107);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= (i3 & 64) == 0 ? composerMo14944y.mo14935p(timePickerState) : composerMo14944y.mo14911N(timePickerState) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14935p(timePickerColors) ? 256 : 128;
        }
        if ((i4 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1898918107, i4, -1, "androidx.compose.material3.VerticalPeriodToggle (TimePicker.kt:1205)");
            }
            Object objMo14909L = composerMo14944y.mo14909L();
            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new MeasurePolicy() { // from class: androidx.compose.material3.TimePickerKt$VerticalPeriodToggle$measurePolicy$1$1
                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: a */
                    public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                        int size = list.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            Measurable measurable = (Measurable) list.get(i5);
                            if (Intrinsics.m151739e(LayoutIdKt.m19666a(measurable), "Spacer")) {
                                final Placeable placeableMo19637f0 = measurable.mo19637f0(Constraints.m23510d(j3, 0, 0, 0, measureScope.mo4391b1(TimePickerTokens.f24374a.m14704o()), 3, null));
                                ArrayList arrayList = new ArrayList(list.size());
                                int size2 = list.size();
                                for (int i6 = 0; i6 < size2; i6++) {
                                    Object obj = list.get(i6);
                                    if (!Intrinsics.m151739e(LayoutIdKt.m19666a((Measurable) obj), "Spacer")) {
                                        arrayList.add(obj);
                                    }
                                }
                                final ArrayList arrayList2 = new ArrayList(arrayList.size());
                                int size3 = arrayList.size();
                                for (int i7 = 0; i7 < size3; i7++) {
                                    arrayList2.add(((Measurable) arrayList.get(i7)).mo19637f0(Constraints.m23510d(j3, 0, 0, 0, Constraints.m23517k(j3) / 2, 3, null)));
                                }
                                return AbstractC1627e.m19872b(measureScope, Constraints.m23518l(j3), Constraints.m23517k(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.TimePickerKt$VerticalPeriodToggle$measurePolicy$1$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m13336b(Placeable.PlacementScope placementScope) {
                                        Placeable.PlacementScope.m19798i(placementScope, (Placeable) arrayList2.get(0), 0, 0, 0.0f, 4, null);
                                        Placeable.PlacementScope.m19798i(placementScope, (Placeable) arrayList2.get(1), 0, ((Placeable) arrayList2.get(0)).getHeight(), 0.0f, 4, null);
                                        Placeable.PlacementScope.m19798i(placementScope, placeableMo19637f0, 0, ((Placeable) arrayList2.get(0)).getHeight() - (placeableMo19637f0.getHeight() / 2), 0.0f, 4, null);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                        m13336b((Placeable.PlacementScope) obj2);
                                        return Unit.f175455a;
                                    }
                                }, 4, null);
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: b */
                    public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i5) {
                        return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i5);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: c */
                    public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i5) {
                        return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i5);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: d */
                    public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i5) {
                        return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i5);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: g */
                    public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i5) {
                        return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i5);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) objMo14909L;
            Shape shapeM12687e = ShapesKt.m12687e(TimePickerTokens.f24374a.m14700k(), composerMo14944y, 6);
            Intrinsics.m151742h(shapeM12687e, "null cannot be cast to non-null type androidx.compose.foundation.shape.CornerBasedShape");
            CornerBasedShape cornerBasedShape = (CornerBasedShape) shapeM12687e;
            m13266m(modifier, timePickerState, timePickerColors, measurePolicy, ShapesKt.m12689g(cornerBasedShape), ShapesKt.m12683a(cornerBasedShape), composerMo14944y, (i4 & 14) | 3072 | (i4 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i4 & 896));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$VerticalPeriodToggle$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13335b(Composer composer2, int i5) {
                    TimePickerKt.m13284z(modifier, timePickerState, timePickerColors, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13335b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
