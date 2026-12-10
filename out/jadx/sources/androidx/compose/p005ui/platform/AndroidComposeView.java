package androidx.compose.p005ui.platform;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Point;
import android.os.Build;
import android.os.SystemClock;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.annotation.VisibleForTesting;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.SessionMutex;
import androidx.compose.p005ui.autofill.AndroidAutofill;
import androidx.compose.p005ui.autofill.AndroidAutofill_androidKt;
import androidx.compose.p005ui.autofill.Autofill;
import androidx.compose.p005ui.autofill.AutofillCallback;
import androidx.compose.p005ui.autofill.AutofillTree;
import androidx.compose.p005ui.contentcapture.AndroidContentCaptureManager;
import androidx.compose.p005ui.draganddrop.ComposeDragShadowBuilder;
import androidx.compose.p005ui.draganddrop.DragAndDropManager;
import androidx.compose.p005ui.draganddrop.DragAndDropTransferData;
import androidx.compose.p005ui.focus.FocusDirection;
import androidx.compose.p005ui.focus.FocusInteropUtils_androidKt;
import androidx.compose.p005ui.focus.FocusOwner;
import androidx.compose.p005ui.focus.FocusOwnerImpl;
import androidx.compose.p005ui.focus.FocusOwnerImplKt;
import androidx.compose.p005ui.focus.FocusTargetNode;
import androidx.compose.p005ui.focus.FocusTransactionsKt;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.graphics.AndroidGraphicsContext_androidKt;
import androidx.compose.p005ui.graphics.CanvasHolder;
import androidx.compose.p005ui.graphics.GraphicsContext;
import androidx.compose.p005ui.graphics.Matrix;
import androidx.compose.p005ui.graphics.RectHelper_androidKt;
import androidx.compose.p005ui.graphics.layer.GraphicsLayer;
import androidx.compose.p005ui.hapticfeedback.HapticFeedback;
import androidx.compose.p005ui.hapticfeedback.PlatformHapticFeedback;
import androidx.compose.p005ui.input.InputMode;
import androidx.compose.p005ui.input.InputModeManager;
import androidx.compose.p005ui.input.InputModeManagerImpl;
import androidx.compose.p005ui.input.key.Key;
import androidx.compose.p005ui.input.key.KeyEvent;
import androidx.compose.p005ui.input.key.KeyEventType;
import androidx.compose.p005ui.input.key.KeyEvent_androidKt;
import androidx.compose.p005ui.input.key.KeyInputModifierKt;
import androidx.compose.p005ui.input.pointer.MotionEventAdapter;
import androidx.compose.p005ui.input.pointer.PointerIcon;
import androidx.compose.p005ui.input.pointer.PointerIconService;
import androidx.compose.p005ui.input.pointer.PointerInputEvent;
import androidx.compose.p005ui.input.pointer.PointerInputEventData;
import androidx.compose.p005ui.input.pointer.PointerInputEventProcessor;
import androidx.compose.p005ui.input.pointer.PointerInputEventProcessorKt;
import androidx.compose.p005ui.input.pointer.PointerKeyboardModifiers;
import androidx.compose.p005ui.input.pointer.PositionCalculator;
import androidx.compose.p005ui.input.pointer.ProcessResult;
import androidx.compose.p005ui.input.pointer.SuspendingPointerInputModifierNode;
import androidx.compose.p005ui.input.rotary.RotaryInputModifierKt;
import androidx.compose.p005ui.input.rotary.RotaryScrollEvent;
import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.layout.PlaceableKt;
import androidx.compose.p005ui.layout.RootMeasurePolicy;
import androidx.compose.p005ui.modifier.ModifierLocalManager;
import androidx.compose.p005ui.node.AbstractC1643d;
import androidx.compose.p005ui.node.DelegatableNode;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.p005ui.node.DelegatingNode;
import androidx.compose.p005ui.node.LayoutNode;
import androidx.compose.p005ui.node.LayoutNodeDrawScope;
import androidx.compose.p005ui.node.MeasureAndLayoutDelegate;
import androidx.compose.p005ui.node.NestedVectorStack;
import androidx.compose.p005ui.node.NodeKind;
import androidx.compose.p005ui.node.OwnedLayer;
import androidx.compose.p005ui.node.Owner;
import androidx.compose.p005ui.node.OwnerSnapshotObserver;
import androidx.compose.p005ui.node.PointerInputModifierNode;
import androidx.compose.p005ui.node.RootForTest;
import androidx.compose.p005ui.scrollcapture.ScrollCapture;
import androidx.compose.p005ui.semantics.EmptySemanticsElement;
import androidx.compose.p005ui.semantics.EmptySemanticsModifier;
import androidx.compose.p005ui.semantics.SemanticsNodeKt;
import androidx.compose.p005ui.semantics.SemanticsOwner;
import androidx.compose.p005ui.text.font.Font;
import androidx.compose.p005ui.text.font.FontFamily;
import androidx.compose.p005ui.text.font.FontFamilyResolver_androidKt;
import androidx.compose.p005ui.text.input.PlatformTextInputService;
import androidx.compose.p005ui.text.input.TextInputService;
import androidx.compose.p005ui.text.input.TextInputServiceAndroid;
import androidx.compose.p005ui.unit.AndroidDensity_androidKt;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.DensityKt;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntOffsetKt;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.p005ui.viewinterop.AndroidViewHolder;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.core.app.NotificationCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewConfigurationCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.p504lifecycle.AbstractC2380a;
import androidx.p504lifecycle.DefaultLifecycleObserver;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p509savedstate.SavedStateRegistryOwner;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.C13371cr;
import com.json.C13832nb;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import kotlin.Deprecated;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000Ì\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b*\u0002µ\u0004\b\u0000\u0018\u0000 \u000f2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0004ç\u0004è\u0004B\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J&\u0010\u001a\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0011H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ;\u0010'\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0017\u0010&\u001a\u0013\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u001c0#¢\u0006\u0002\b%H\u0002ø\u0001\u0000¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u0001H\u0002¢\u0006\u0004\b*\u0010+J'\u00101\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020\u00142\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102J\u001b\u00105\u001a\u00020\u001c2\n\b\u0002\u00104\u001a\u0004\u0018\u000103H\u0002¢\u0006\u0004\b5\u00106J\u0013\u00107\u001a\u00020\u000e*\u000203H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u001cH\u0002¢\u0006\u0004\b9\u0010\u001eJ%\u0010=\u001a\u00020<2\u0006\u0010:\u001a\u00020\u00142\u0006\u0010;\u001a\u00020\u0014H\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b=\u0010>J\u001d\u0010@\u001a\u00020<2\u0006\u0010?\u001a\u00020\u0014H\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u001cH\u0002¢\u0006\u0004\bB\u0010\u001eJ\u0017\u0010D\u001a\u00020\u001c2\u0006\u0010C\u001a\u000203H\u0002¢\u0006\u0004\bD\u00106J\u0017\u0010E\u001a\u00020\u001c2\u0006\u0010C\u001a\u000203H\u0002¢\u0006\u0004\bE\u00106J\u0017\u0010H\u001a\u00020\u000e2\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bH\u0010IJ\u001d\u0010L\u001a\u00020K2\u0006\u0010J\u001a\u00020FH\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bL\u0010MJ\u001f\u0010O\u001a\u00020\u000e2\u0006\u0010G\u001a\u00020F2\u0006\u0010N\u001a\u00020FH\u0002¢\u0006\u0004\bO\u0010PJ\u0017\u0010Q\u001a\u00020\u000e2\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bQ\u0010IJ\u001d\u0010R\u001a\u00020K2\u0006\u0010J\u001a\u00020FH\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bR\u0010MJ1\u0010W\u001a\u00020\u001c2\u0006\u0010J\u001a\u00020F2\u0006\u0010S\u001a\u00020\u00142\u0006\u0010U\u001a\u00020T2\b\b\u0002\u0010V\u001a\u00020\u000eH\u0002¢\u0006\u0004\bW\u0010XJ\u0017\u0010Y\u001a\u00020\u000e2\u0006\u0010J\u001a\u00020FH\u0002¢\u0006\u0004\bY\u0010IJ\u000f\u0010Z\u001a\u00020\u001cH\u0002¢\u0006\u0004\bZ\u0010\u001eJ\u0017\u0010[\u001a\u00020\u001c2\u0006\u0010J\u001a\u00020FH\u0002¢\u0006\u0004\b[\u0010\\J\u000f\u0010]\u001a\u00020\u001cH\u0002¢\u0006\u0004\b]\u0010\u001eJ\u000f\u0010^\u001a\u00020\u000eH\u0002¢\u0006\u0004\b^\u0010_J\u0017\u0010`\u001a\u00020\u000e2\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\b`\u0010IJ\u0017\u0010a\u001a\u00020\u000e2\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\ba\u0010IJ!\u0010d\u001a\u0004\u0018\u00010\u00162\u0006\u0010b\u001a\u00020\u00142\u0006\u0010c\u001a\u00020\u0016H\u0002¢\u0006\u0004\bd\u0010eJ9\u0010l\u001a\u00020i2'\u0010k\u001a#\b\u0001\u0012\u0004\u0012\u00020g\u0012\n\u0012\b\u0012\u0004\u0012\u00020i0h\u0012\u0006\u0012\u0004\u0018\u00010j0f¢\u0006\u0002\b%H\u0096@¢\u0006\u0004\bl\u0010mJ\u0017\u0010p\u001a\u00020\u001c2\u0006\u0010o\u001a\u00020nH\u0016¢\u0006\u0004\bp\u0010qJ\u0017\u0010t\u001a\u00020\u001c2\u0006\u0010s\u001a\u00020rH\u0016¢\u0006\u0004\bt\u0010uJ-\u0010|\u001a\u00020\u001c2\u0006\u0010v\u001a\u00020n2\u0006\u0010x\u001a\u00020w2\f\u0010{\u001a\b\u0012\u0004\u0012\u00020z0yH\u0016¢\u0006\u0004\b|\u0010}J\u001a\u0010\u0080\u0001\u001a\u00020\u001c2\u0006\u0010\u007f\u001a\u00020~H\u0016¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J'\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00162\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J$\u0010\u0085\u0001\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010nH\u0016¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J-\u0010\u0088\u0001\u001a\u00020\u001c2\u0007\u0010\u0087\u0001\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010nH\u0014¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u001b\u0010\u008b\u0001\u001a\u00020\u001c2\u0007\u0010\u008a\u0001\u001a\u00020\u000eH\u0016¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u001b\u0010\u008e\u0001\u001a\u00020\u000e2\u0007\u0010G\u001a\u00030\u008d\u0001H\u0016¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u001b\u0010\u0090\u0001\u001a\u00020\u000e2\u0007\u0010G\u001a\u00030\u008d\u0001H\u0016¢\u0006\u0006\b\u0090\u0001\u0010\u008f\u0001J\u001b\u0010\u0092\u0001\u001a\u00020\u001c2\u0007\u0010\u0091\u0001\u001a\u00020TH\u0016¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u0019\u0010\u0094\u0001\u001a\u00020\u001c2\u0006\u0010C\u001a\u000203H\u0016¢\u0006\u0005\b\u0094\u0001\u00106J\u0019\u0010\u0095\u0001\u001a\u00020\u001c2\u0006\u0010C\u001a\u000203H\u0016¢\u0006\u0005\b\u0095\u0001\u00106J\u000f\u0010\u0096\u0001\u001a\u00020\u001c¢\u0006\u0005\b\u0096\u0001\u0010\u001eJ\u0011\u0010\u0097\u0001\u001a\u00020\u001cH\u0016¢\u0006\u0005\b\u0097\u0001\u0010\u001eJ\"\u0010\u009a\u0001\u001a\u00020\u001c2\u000e\u0010\u0099\u0001\u001a\t\u0012\u0004\u0012\u00020\u001c0\u0098\u0001H\u0016¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u001d\u0010\u009d\u0001\u001a\u00020\u001c2\t\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J&\u0010\u009d\u0001\u001a\u00020\u001c2\t\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u00162\u0007\u0010\u009f\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0006\b\u009d\u0001\u0010 \u0001J/\u0010\u009d\u0001\u001a\u00020\u001c2\t\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u00162\u0007\u0010¡\u0001\u001a\u00020\u00142\u0007\u0010¢\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0006\b\u009d\u0001\u0010£\u0001J)\u0010\u009d\u0001\u001a\u00020\u001c2\t\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u00162\n\u0010¥\u0001\u001a\u0005\u0018\u00010¤\u0001H\u0016¢\u0006\u0006\b\u009d\u0001\u0010¦\u0001J2\u0010\u009d\u0001\u001a\u00020\u001c2\t\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u00162\u0007\u0010\u009f\u0001\u001a\u00020\u00142\n\u0010¥\u0001\u001a\u0005\u0018\u00010¤\u0001H\u0016¢\u0006\u0006\b\u009d\u0001\u0010§\u0001J#\u0010«\u0001\u001a\u00020\u001c2\b\u0010©\u0001\u001a\u00030¨\u00012\u0007\u0010ª\u0001\u001a\u000203¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u001a\u0010\u00ad\u0001\u001a\u00020\u001c2\b\u0010©\u0001\u001a\u00030¨\u0001¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J$\u0010±\u0001\u001a\u00020\u001c2\b\u0010©\u0001\u001a\u00030¨\u00012\b\u0010°\u0001\u001a\u00030¯\u0001¢\u0006\u0006\b±\u0001\u0010²\u0001J\u0019\u0010:\u001a\u00020\u001c2\u0007\u0010³\u0001\u001a\u00020\u000eH\u0016¢\u0006\u0005\b:\u0010\u008c\u0001J(\u0010¶\u0001\u001a\u00020\u001c2\u0007\u0010ª\u0001\u001a\u0002032\b\u0010µ\u0001\u001a\u00030´\u0001H\u0016ø\u0001\u0000¢\u0006\u0006\b¶\u0001\u0010·\u0001J$\u0010¹\u0001\u001a\u00020\u001c2\u0007\u0010ª\u0001\u001a\u0002032\u0007\u0010¸\u0001\u001a\u00020\u000eH\u0016¢\u0006\u0006\b¹\u0001\u0010º\u0001J6\u0010½\u0001\u001a\u00020\u001c2\u0007\u0010ª\u0001\u001a\u0002032\u0007\u0010¸\u0001\u001a\u00020\u000e2\u0007\u0010»\u0001\u001a\u00020\u000e2\u0007\u0010¼\u0001\u001a\u00020\u000eH\u0016¢\u0006\u0006\b½\u0001\u0010¾\u0001J-\u0010¿\u0001\u001a\u00020\u001c2\u0007\u0010ª\u0001\u001a\u0002032\u0007\u0010¸\u0001\u001a\u00020\u000e2\u0007\u0010»\u0001\u001a\u00020\u000eH\u0016¢\u0006\u0006\b¿\u0001\u0010À\u0001J\u001a\u0010Á\u0001\u001a\u00020\u001c2\u0007\u0010ª\u0001\u001a\u000203H\u0016¢\u0006\u0005\bÁ\u0001\u00106J$\u0010Ä\u0001\u001a\u00020\u001c2\u0007\u0010Â\u0001\u001a\u00020\u00142\u0007\u0010Ã\u0001\u001a\u00020\u0014H\u0014¢\u0006\u0006\bÄ\u0001\u0010Å\u0001J>\u0010É\u0001\u001a\u00020\u001c2\u0007\u0010Æ\u0001\u001a\u00020\u000e2\u0007\u0010½\u0001\u001a\u00020\u00142\u0007\u0010Ç\u0001\u001a\u00020\u00142\u0007\u0010È\u0001\u001a\u00020\u00142\u0006\u0010;\u001a\u00020\u0014H\u0014¢\u0006\u0006\bÉ\u0001\u0010Ê\u0001J\u001c\u0010Ë\u0001\u001a\u00020\u001c2\b\u0010°\u0001\u001a\u00030¯\u0001H\u0014¢\u0006\u0006\bË\u0001\u0010Ì\u0001Jr\u0010Ö\u0001\u001a\u00030Õ\u00012A\u0010Ò\u0001\u001a<\u0012\u0017\u0012\u00150Í\u0001¢\u0006\u000f\bÎ\u0001\u0012\n\bÏ\u0001\u0012\u0005\b\b(°\u0001\u0012\u0019\u0012\u0017\u0018\u00010Ð\u0001¢\u0006\u000f\bÎ\u0001\u0012\n\bÏ\u0001\u0012\u0005\b\b(Ñ\u0001\u0012\u0004\u0012\u00020\u001c0f2\u000e\u0010Ó\u0001\u001a\t\u0012\u0004\u0012\u00020\u001c0\u0098\u00012\n\u0010Ô\u0001\u001a\u0005\u0018\u00010Ð\u0001H\u0016¢\u0006\u0006\bÖ\u0001\u0010×\u0001J\u001c\u0010Ù\u0001\u001a\u00020\u000e2\b\u0010Ø\u0001\u001a\u00030Õ\u0001H\u0000¢\u0006\u0006\bÙ\u0001\u0010Ú\u0001J\u0011\u0010Û\u0001\u001a\u00020\u001cH\u0016¢\u0006\u0005\bÛ\u0001\u0010\u001eJ\u001a\u0010Ü\u0001\u001a\u00020\u001c2\u0007\u0010ª\u0001\u001a\u000203H\u0016¢\u0006\u0005\bÜ\u0001\u00106J \u0010Þ\u0001\u001a\u00020\u001c2\f\u0010©\u0001\u001a\u00070\u0016j\u0003`Ý\u0001H\u0016¢\u0006\u0006\bÞ\u0001\u0010\u009e\u0001J\u001c\u0010à\u0001\u001a\u00020\u001c2\b\u0010\u0099\u0001\u001a\u00030ß\u0001H\u0016¢\u0006\u0006\bà\u0001\u0010á\u0001J!\u0010ä\u0001\u001a\u0004\u0018\u00010\f2\b\u0010ã\u0001\u001a\u00030â\u0001H\u0016ø\u0001\u0000¢\u0006\u0006\bä\u0001\u0010å\u0001J\u001c\u0010æ\u0001\u001a\u00020\u001c2\b\u0010°\u0001\u001a\u00030¯\u0001H\u0014¢\u0006\u0006\bæ\u0001\u0010Ì\u0001J%\u0010è\u0001\u001a\u00020\u001c2\b\u0010Ø\u0001\u001a\u00030Õ\u00012\u0007\u0010ç\u0001\u001a\u00020\u000eH\u0000¢\u0006\u0006\bè\u0001\u0010é\u0001J&\u0010ì\u0001\u001a\u00020\u001c2\u0014\u0010ë\u0001\u001a\u000f\u0012\u0005\u0012\u00030ê\u0001\u0012\u0004\u0012\u00020\u001c0#¢\u0006\u0006\bì\u0001\u0010í\u0001J\u0013\u0010î\u0001\u001a\u00020\u001cH\u0086@¢\u0006\u0006\bî\u0001\u0010ï\u0001J\u0013\u0010ð\u0001\u001a\u00020\u001cH\u0086@¢\u0006\u0006\bð\u0001\u0010ï\u0001J\u0011\u0010ñ\u0001\u001a\u00020\u001cH\u0016¢\u0006\u0005\bñ\u0001\u0010\u001eJ\u0011\u0010ò\u0001\u001a\u00020\u001cH\u0014¢\u0006\u0005\bò\u0001\u0010\u001eJ\u0011\u0010ó\u0001\u001a\u00020\u001cH\u0014¢\u0006\u0005\bó\u0001\u0010\u001eJ%\u0010õ\u0001\u001a\u00020\u001c2\b\u0010s\u001a\u0004\u0018\u00010r2\u0007\u0010ô\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0006\bõ\u0001\u0010ö\u0001J#\u0010ú\u0001\u001a\u00020\u001c2\u000f\u0010ù\u0001\u001a\n\u0012\u0005\u0012\u00030ø\u00010÷\u0001H\u0016¢\u0006\u0006\bú\u0001\u0010û\u0001J8\u0010\u0082\u0002\u001a\u00020\u001c2\b\u0010ý\u0001\u001a\u00030ü\u00012\b\u0010ÿ\u0001\u001a\u00030þ\u00012\u0010\u0010\u0081\u0002\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0080\u00020yH\u0017¢\u0006\u0006\b\u0082\u0002\u0010\u0083\u0002J%\u0010\u0087\u0002\u001a\u00020\u001c2\u0011\u0010\u0086\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0085\u00020\u0084\u0002H\u0017¢\u0006\u0006\b\u0087\u0002\u0010\u0088\u0002J\u0019\u0010\u0089\u0002\u001a\u00020\u000e2\u0006\u0010J\u001a\u00020FH\u0016¢\u0006\u0005\b\u0089\u0002\u0010IJ\u0019\u0010\u008a\u0002\u001a\u00020\u000e2\u0006\u0010J\u001a\u00020FH\u0016¢\u0006\u0005\b\u008a\u0002\u0010IJ\u0019\u0010\u008b\u0002\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0005\b\u008b\u0002\u0010\u0010J\u0019\u0010\u008c\u0002\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0005\b\u008c\u0002\u0010\u0010J \u0010\u008f\u0002\u001a\u00030\u008d\u00022\b\u0010\u008e\u0002\u001a\u00030\u008d\u0002H\u0016ø\u0001\u0000¢\u0006\u0006\b\u008f\u0002\u0010\u0090\u0002J\u001f\u0010\u0093\u0002\u001a\u00020\u001c2\b\u0010\u0092\u0002\u001a\u00030\u0091\u0002H\u0016ø\u0001\u0000¢\u0006\u0006\b\u0093\u0002\u0010\u0094\u0002J \u0010\u0096\u0002\u001a\u00030\u008d\u00022\b\u0010\u0095\u0002\u001a\u00030\u008d\u0002H\u0016ø\u0001\u0000¢\u0006\u0006\b\u0096\u0002\u0010\u0090\u0002J\u0011\u0010\u0097\u0002\u001a\u00020\u000eH\u0016¢\u0006\u0005\b\u0097\u0002\u0010_J\u001f\u0010\u009b\u0002\u001a\u0005\u0018\u00010\u009a\u00022\b\u0010\u0099\u0002\u001a\u00030\u0098\u0002H\u0016¢\u0006\u0006\b\u009b\u0002\u0010\u009c\u0002J \u0010\u009e\u0002\u001a\u00030\u008d\u00022\b\u0010\u009d\u0002\u001a\u00030\u008d\u0002H\u0016ø\u0001\u0000¢\u0006\u0006\b\u009e\u0002\u0010\u0090\u0002J \u0010Ç\u0001\u001a\u00030\u008d\u00022\b\u0010\u008e\u0002\u001a\u00030\u008d\u0002H\u0016ø\u0001\u0000¢\u0006\u0006\bÇ\u0001\u0010\u0090\u0002J\u001c\u0010¡\u0002\u001a\u00020\u001c2\b\u0010 \u0002\u001a\u00030\u009f\u0002H\u0014¢\u0006\u0006\b¡\u0002\u0010¢\u0002J\u001b\u0010¤\u0002\u001a\u00020\u001c2\u0007\u0010£\u0002\u001a\u00020\u0014H\u0016¢\u0006\u0006\b¤\u0002\u0010¥\u0002J\u0019\u0010¦\u0002\u001a\u00020\u000e2\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0005\b¦\u0002\u0010IJ\u0019\u0010§\u0002\u001a\u0004\u0018\u00010\u00162\u0006\u0010b\u001a\u00020\u0014¢\u0006\u0005\b§\u0002\u0010\u0018J\u0011\u0010¨\u0002\u001a\u00020\u000eH\u0016¢\u0006\u0005\b¨\u0002\u0010_R\u001f\u0010ª\u0002\u001a\u00030\u008d\u00028\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0007\n\u0005\b;\u0010©\u0002R\u0019\u0010¬\u0002\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010«\u0002R \u0010±\u0002\u001a\u00030\u00ad\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÞ\u0001\u0010®\u0002\u001a\u0006\b¯\u0002\u0010°\u0002R5\u0010¹\u0002\u001a\u00030²\u00022\b\u0010³\u0002\u001a\u00030²\u00028V@RX\u0096\u008e\u0002¢\u0006\u0018\n\u0006\bÖ\u0001\u0010´\u0002\u001a\u0006\bµ\u0002\u0010¶\u0002\"\u0006\b·\u0002\u0010¸\u0002R\u0018\u0010¼\u0002\u001a\u00030º\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0001\u0010»\u0002R\u0018\u0010¿\u0002\u001a\u00030½\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0001\u0010¾\u0002R \u0010Å\u0002\u001a\u00030À\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÁ\u0002\u0010Â\u0002\u001a\u0006\bÃ\u0002\u0010Ä\u0002R\u0018\u0010É\u0002\u001a\u00030Æ\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÇ\u0002\u0010È\u0002R1\u0010\t\u001a\u00020\b2\u0007\u0010Ê\u0002\u001a\u00020\b8\u0016@VX\u0096\u000e¢\u0006\u0018\n\u0006\b\u009e\u0002\u0010Ë\u0002\u001a\u0006\bÌ\u0002\u0010Í\u0002\"\u0006\bÎ\u0002\u0010Ï\u0002R \u0010Ô\u0002\u001a\u00030Ð\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b½\u0001\u0010Ñ\u0002\u001a\u0006\bÒ\u0002\u0010Ó\u0002R\u0018\u0010×\u0002\u001a\u00030Õ\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0002\u0010Ö\u0002R\u0018\u0010Ú\u0002\u001a\u00030Ø\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0002\u0010Ù\u0002R\u0018\u0010Û\u0002\u001a\u00030Ø\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010Ù\u0002R\u0018\u0010ß\u0002\u001a\u00030Ü\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÝ\u0002\u0010Þ\u0002R\u001f\u0010ä\u0002\u001a\u0002038\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bà\u0002\u0010á\u0002\u001a\u0006\bâ\u0002\u0010ã\u0002R \u0010é\u0002\u001a\u00030å\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÈ\u0001\u0010æ\u0002\u001a\u0006\bç\u0002\u0010è\u0002R \u0010î\u0002\u001a\u00030ê\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¿\u0001\u0010ë\u0002\u001a\u0006\bì\u0002\u0010í\u0002R\u0018\u0010ñ\u0002\u001a\u00030ï\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÇ\u0001\u0010ð\u0002R*\u0010ø\u0002\u001a\u00030ò\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bÜ\u0001\u0010ó\u0002\u001a\u0006\bô\u0002\u0010õ\u0002\"\u0006\bö\u0002\u0010÷\u0002R \u0010ý\u0002\u001a\u00030ù\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¹\u0001\u0010ú\u0002\u001a\u0006\bû\u0002\u0010ü\u0002R\u001f\u0010\u0082\u0003\u001a\u00030þ\u00028\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\bl\u0010ÿ\u0002\u001a\u0006\b\u0080\u0003\u0010\u0081\u0003R \u0010\u0087\u0003\u001a\u00030\u0083\u00038\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0094\u0001\u0010\u0084\u0003\u001a\u0006\b\u0085\u0003\u0010\u0086\u0003R\u001f\u0010\u008a\u0003\u001a\n\u0012\u0005\u0012\u00030Õ\u00010\u0088\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0089\u0003R#\u0010\u008b\u0003\u001a\f\u0012\u0005\u0012\u00030Õ\u0001\u0018\u00010\u0088\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0002\u0010\u0089\u0003R\u0019\u0010\u008c\u0003\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010«\u0002R\u0019\u0010\u008d\u0003\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0001\u0010«\u0002R\u0018\u0010\u0091\u0003\u001a\u00030\u008e\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0003\u0010\u0090\u0003R\u0018\u0010\u0095\u0003\u001a\u00030\u0092\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0003\u0010\u0094\u0003R6\u0010\u009b\u0003\u001a\u000f\u0012\u0005\u0012\u00030\u009f\u0002\u0012\u0004\u0012\u00020\u001c0#8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0096\u0003\u0010\u0097\u0003\u001a\u0006\b\u0098\u0003\u0010\u0099\u0003\"\u0006\b\u009a\u0003\u0010í\u0001R\u001a\u0010\u009f\u0003\u001a\u0005\u0018\u00010\u009c\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0003\u0010\u009e\u0003R\u0019\u0010¡\u0003\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0003\u0010«\u0002R \u0010§\u0003\u001a\u00030¢\u00038\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b£\u0003\u0010¤\u0003\u001a\u0006\b¥\u0003\u0010¦\u0003R \u0010\u00ad\u0003\u001a\u00030¨\u00038\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b©\u0003\u0010ª\u0003\u001a\u0006\b«\u0003\u0010¬\u0003R/\u0010±\u0003\u001a\u00020\u000e8\u0016@\u0016X\u0096\u000e¢\u0006\u001e\n\u0006\b©\u0002\u0010«\u0002\u0012\u0005\b°\u0003\u0010\u001e\u001a\u0005\b®\u0003\u0010_\"\u0006\b¯\u0003\u0010\u008c\u0001R\u001c\u0010µ\u0003\u001a\u0005\u0018\u00010²\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0003\u0010´\u0003R\u001c\u0010¹\u0003\u001a\u0005\u0018\u00010¶\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0003\u0010¸\u0003R\"\u0010¼\u0003\u001a\u0005\u0018\u00010´\u00018\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\b\n\u0006\bº\u0003\u0010»\u0003R\u0019\u0010¾\u0003\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0003\u0010«\u0002R\u0018\u0010Â\u0003\u001a\u00030¿\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÀ\u0003\u0010Á\u0003R \u0010È\u0003\u001a\u00030Ã\u00038\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÄ\u0003\u0010Å\u0003\u001a\u0006\bÆ\u0003\u0010Ç\u0003R \u0010Ë\u0003\u001a\u00030É\u00038\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\b\n\u0006\bÊ\u0003\u0010©\u0002R\u0018\u0010Î\u0003\u001a\u00030þ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÌ\u0003\u0010Í\u0003R\u001e\u0010Ñ\u0003\u001a\u00030\u0091\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\b\n\u0006\bÏ\u0003\u0010Ð\u0003R\u001e\u0010Ó\u0003\u001a\u00030\u0091\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\b\n\u0006\bÒ\u0003\u0010Ð\u0003R\u001e\u0010Õ\u0003\u001a\u00030\u0091\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\b\n\u0006\bÔ\u0003\u0010Ð\u0003R0\u0010Û\u0003\u001a\u00020T8\u0000@\u0000X\u0081\u000e¢\u0006\u001f\n\u0006\bÖ\u0003\u0010©\u0002\u0012\u0005\bÚ\u0003\u0010\u001e\u001a\u0006\b×\u0003\u0010Ø\u0003\"\u0006\bÙ\u0003\u0010\u0093\u0001R\u0019\u0010Ý\u0003\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÜ\u0003\u0010«\u0002R \u0010ß\u0003\u001a\u00030\u008d\u00028\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\b\n\u0006\bÞ\u0003\u0010©\u0002R\u0019\u0010à\u0003\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0001\u0010«\u0002R9\u0010æ\u0003\u001a\u0005\u0018\u00010ê\u00012\n\u0010³\u0002\u001a\u0005\u0018\u00010ê\u00018B@BX\u0082\u008e\u0002¢\u0006\u0018\n\u0006\bá\u0003\u0010´\u0002\u001a\u0006\bâ\u0003\u0010ã\u0003\"\u0006\bä\u0003\u0010å\u0003R\"\u0010é\u0003\u001a\u0005\u0018\u00010ê\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b1\u0010ç\u0003\u001a\u0006\bè\u0003\u0010ã\u0003R'\u0010ê\u0003\u001a\u0011\u0012\u0005\u0012\u00030ê\u0001\u0012\u0004\u0012\u00020\u001c\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b^\u0010\u0097\u0003R\u0018\u0010í\u0003\u001a\u00030ë\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bð\u0001\u0010ì\u0003R\u0018\u0010ð\u0003\u001a\u00030î\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bî\u0001\u0010ï\u0003R\u0017\u0010ó\u0003\u001a\u00030ñ\u00038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b7\u0010ò\u0003R\u0017\u0010ö\u0003\u001a\u00030ô\u00038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b*\u0010õ\u0003R\u001f\u0010û\u0003\u001a\u00030÷\u00038\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b@\u0010ø\u0003\u001a\u0006\bù\u0003\u0010ú\u0003R$\u0010ÿ\u0003\u001a\n\u0012\u0005\u0012\u00030ý\u00030ü\u00038\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0007\n\u0005\b9\u0010þ\u0003R \u0010\u0084\u0004\u001a\u00030\u0080\u00048\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b±\u0001\u0010\u0081\u0004\u001a\u0006\b\u0082\u0004\u0010\u0083\u0004R&\u0010\u008a\u0004\u001a\u00030\u0085\u00048\u0016X\u0097\u0004¢\u0006\u0016\n\u0005\b\u0017\u0010\u0086\u0004\u0012\u0005\b\u0089\u0004\u0010\u001e\u001a\u0006\b\u0087\u0004\u0010\u0088\u0004R4\u0010\u0090\u0004\u001a\u00030\u008b\u00042\b\u0010³\u0002\u001a\u00030\u008b\u00048V@RX\u0096\u008e\u0002¢\u0006\u0017\n\u0005\bd\u0010´\u0002\u001a\u0006\b\u008c\u0004\u0010\u008d\u0004\"\u0006\b\u008e\u0004\u0010\u008f\u0004R\u0019\u0010\u0092\u0004\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0004\u0010©\u0003R5\u0010£\u0002\u001a\u00030\u0093\u00042\b\u0010³\u0002\u001a\u00030\u0093\u00048V@RX\u0096\u008e\u0002¢\u0006\u0018\n\u0006\bä\u0001\u0010´\u0002\u001a\u0006\b\u0094\u0004\u0010\u0095\u0004\"\u0006\b\u0096\u0004\u0010\u0097\u0004R \u0010\u009d\u0004\u001a\u00030\u0098\u00048\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0099\u0004\u0010\u009a\u0004\u001a\u0006\b\u009b\u0004\u0010\u009c\u0004R\u0018\u0010¡\u0004\u001a\u00030\u009e\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0004\u0010 \u0004R\u001f\u0010¦\u0004\u001a\u00030¢\u00048\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\bL\u0010£\u0004\u001a\u0006\b¤\u0004\u0010¥\u0004R\u001f\u0010«\u0004\u001a\u00030§\u00048\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\bH\u0010¨\u0004\u001a\u0006\b©\u0004\u0010ª\u0004R\u001a\u0010\u00ad\u0004\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bO\u0010¬\u0004R\u0019\u0010®\u0004\u001a\u00020T8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bñ\u0001\u0010©\u0002R\u001e\u0010±\u0004\u001a\n\u0012\u0005\u0012\u00030Õ\u00010¯\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bE\u0010°\u0004R&\u0010´\u0004\u001a\u0012\u0012\r\u0012\u000b\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0098\u00010²\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bD\u0010³\u0004R\u0017\u0010·\u0004\u001a\u00030µ\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b`\u0010¶\u0004R\u0017\u0010º\u0004\u001a\u00030¸\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bQ\u0010¹\u0004R\u0018\u0010»\u0004\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bY\u0010«\u0002R\u001d\u0010½\u0004\u001a\t\u0012\u0004\u0012\u00020\u001c0\u0098\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\ba\u0010¼\u0004R\u0018\u0010À\u0004\u001a\u00030¾\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\bè\u0001\u0010¿\u0004R\u0018\u0010Á\u0004\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001d\u0010«\u0002R\u001a\u0010Å\u0004\u001a\u0005\u0018\u00010Â\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÃ\u0004\u0010Ä\u0004R\u001f\u0010Ê\u0004\u001a\u00030Æ\u00048\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b\u0012\u0010Ç\u0004\u001a\u0006\bÈ\u0004\u0010É\u0004R\u001c\u0010Ì\u0004\u001a\u00020\u0014*\u00030\u009f\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0099\u0004\u0010Ë\u0004R\u0017\u0010©\u0001\u001a\u00020\u00168VX\u0096\u0004¢\u0006\b\u001a\u0006\bÍ\u0004\u0010Î\u0004R\u0018\u0010Ò\u0004\u001a\u00030Ï\u00048VX\u0096\u0004¢\u0006\b\u001a\u0006\bÐ\u0004\u0010Ñ\u0004R\u001a\u0010ú\u0001\u001a\u0005\u0018\u00010Ó\u00048VX\u0096\u0004¢\u0006\b\u001a\u0006\bÔ\u0004\u0010Õ\u0004R\u0018\u0010Ø\u0004\u001a\u00030²\u00038@X\u0080\u0004¢\u0006\b\u001a\u0006\bÖ\u0004\u0010×\u0004R\u0017\u0010Ú\u0004\u001a\u00020T8VX\u0096\u0004¢\u0006\b\u001a\u0006\bÙ\u0004\u0010Ø\u0003R\u0016\u0010Ü\u0004\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÛ\u0004\u0010_R\u0018\u0010à\u0004\u001a\u00030Ý\u00048VX\u0096\u0004¢\u0006\b\u001a\u0006\bÞ\u0004\u0010ß\u0004R\u0018\u0010ä\u0004\u001a\u00030á\u00048VX\u0096\u0004¢\u0006\b\u001a\u0006\bâ\u0004\u0010ã\u0004R\u0016\u0010æ\u0004\u001a\u00020\u000e8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bå\u0004\u0010_\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006é\u0004"}, m150671d2 = {"Landroidx/compose/ui/platform/AndroidComposeView;", "Landroid/view/ViewGroup;", "Landroidx/compose/ui/node/Owner;", "Landroidx/compose/ui/platform/ViewRootForTest;", "Landroidx/compose/ui/input/pointer/PositionCalculator;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Landroid/content/Context;", "context", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "<init>", "(Landroid/content/Context;Lkotlin/coroutines/CoroutineContext;)V", "Landroidx/compose/ui/focus/FocusDirection;", "focusDirection", "", "G0", "(I)Z", "Landroidx/compose/ui/geometry/Rect;", "F0", "()Landroidx/compose/ui/geometry/Rect;", "", "direction", "Landroid/view/View;", "m0", "(I)Landroid/view/View;", "previouslyFocusedRect", "H0", "(Landroidx/compose/ui/focus/FocusDirection;Landroidx/compose/ui/geometry/Rect;)Z", "", "D0", "()V", "Landroidx/compose/ui/draganddrop/DragAndDropTransferData;", "transferData", "Landroidx/compose/ui/geometry/Size;", "decorationSize", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Lkotlin/ExtensionFunctionType;", "drawDragDecoration", "W0", "(Landroidx/compose/ui/draganddrop/DragAndDropTransferData;JLkotlin/jvm/functions/Function1;)Z", "viewGroup", "i0", "(Landroid/view/ViewGroup;)V", "virtualViewId", "Landroid/view/accessibility/AccessibilityNodeInfo;", "info", "", "extraDataKey", "d0", "(ILandroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/String;)V", "Landroidx/compose/ui/node/LayoutNode;", "nodeToRemeasure", "P0", "(Landroidx/compose/ui/node/LayoutNode;)V", "h0", "(Landroidx/compose/ui/node/LayoutNode;)Z", "k0", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/ULong;", "I0", "(II)J", "measureSpec", "j0", "(I)J", "Y0", "node", "x0", "w0", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "t0", "(Landroid/view/MotionEvent;)Z", "motionEvent", "Landroidx/compose/ui/input/pointer/ProcessResult;", "s0", "(Landroid/view/MotionEvent;)I", "lastEvent", "u0", "(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)Z", "z0", "T0", "action", "", "eventTime", "forceHover", "U0", "(Landroid/view/MotionEvent;IJZ)V", "A0", "J0", "K0", "(Landroid/view/MotionEvent;)V", "L0", "e0", "()Z", "y0", "B0", "accessibilityId", "currentView", "n0", "(ILandroid/view/View;)Landroid/view/View;", "Lkotlin/Function2;", "Landroidx/compose/ui/platform/PlatformTextInputSessionScope;", "Lkotlin/coroutines/Continuation;", "", "", "session", "w", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/graphics/Rect;", "rect", "getFocusedRect", "(Landroid/graphics/Rect;)V", "Landroid/view/ViewStructure;", "structure", "dispatchProvideStructure", "(Landroid/view/ViewStructure;)V", "localVisibleRect", "Landroid/graphics/Point;", "windowOffset", "Ljava/util/function/Consumer;", "Landroid/view/ScrollCaptureTarget;", "targets", "onScrollCaptureSearch", "(Landroid/graphics/Rect;Landroid/graphics/Point;Ljava/util/function/Consumer;)V", "Landroidx/lifecycle/LifecycleOwner;", "owner", "g", "(Landroidx/lifecycle/LifecycleOwner;)V", "focused", "focusSearch", "(Landroid/view/View;I)Landroid/view/View;", "requestFocus", "(ILandroid/graphics/Rect;)Z", "gainFocus", "onFocusChanged", "(ZILandroid/graphics/Rect;)V", "hasWindowFocus", "onWindowFocusChanged", "(Z)V", "Landroid/view/KeyEvent;", "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "dispatchKeyEventPreIme", "intervalMillis", "setAccessibilityEventBatchIntervalMillis", "(J)V", "x", "y", "O0", "o", "Lkotlin/Function0;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "A", "(Lkotlin/jvm/functions/Function0;)V", "child", "addView", "(Landroid/view/View;)V", "index", "(Landroid/view/View;I)V", "width", "height", "(Landroid/view/View;II)V", "Landroid/view/ViewGroup$LayoutParams;", "params", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V", "Landroidx/compose/ui/viewinterop/AndroidViewHolder;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "layoutNode", "b0", "(Landroidx/compose/ui/viewinterop/AndroidViewHolder;Landroidx/compose/ui/node/LayoutNode;)V", "N0", "(Landroidx/compose/ui/viewinterop/AndroidViewHolder;)V", "Landroid/graphics/Canvas;", "canvas", "l0", "(Landroidx/compose/ui/viewinterop/AndroidViewHolder;Landroid/graphics/Canvas;)V", "sendPointerUpdate", "Landroidx/compose/ui/unit/Constraints;", "constraints", "h", "(Landroidx/compose/ui/node/LayoutNode;J)V", "affectsLookahead", "v", "(Landroidx/compose/ui/node/LayoutNode;Z)V", "forceRequest", "scheduleMeasureAndLayout", "l", "(Landroidx/compose/ui/node/LayoutNode;ZZZ)V", "s", "(Landroidx/compose/ui/node/LayoutNode;ZZ)V", "c", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "changed", "t", "r", "onLayout", "(ZIIII)V", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroidx/compose/ui/graphics/Canvas;", "Lkotlin/ParameterName;", "name", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "parentLayer", "drawBlock", "invalidateParentLayer", "explicitLayer", "Landroidx/compose/ui/node/OwnedLayer;", "f", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/layer/GraphicsLayer;)Landroidx/compose/ui/node/OwnedLayer;", "layer", "M0", "(Landroidx/compose/ui/node/OwnedLayer;)Z", "B", "u", "Landroidx/compose/ui/viewinterop/InteropView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/ui/node/Owner$OnLayoutCompletedListener;", "e", "(Landroidx/compose/ui/node/Owner$OnLayoutCompletedListener;)V", "Landroidx/compose/ui/input/key/KeyEvent;", "keyEvent", "p0", "(Landroid/view/KeyEvent;)Landroidx/compose/ui/focus/FocusDirection;", "dispatchDraw", "isDirty", "C0", "(Landroidx/compose/ui/node/OwnedLayer;Z)V", "Landroidx/compose/ui/platform/AndroidComposeView$ViewTreeOwners;", "callback", "setOnViewTreeOwnersAvailable", "(Lkotlin/jvm/functions/Function1;)V", "g0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f0", "v0", "onAttachedToWindow", "onDetachedFromWindow", "flags", "onProvideAutofillVirtualStructure", "(Landroid/view/ViewStructure;I)V", "Landroid/util/SparseArray;", "Landroid/view/autofill/AutofillValue;", "values", "autofill", "(Landroid/util/SparseArray;)V", "", "virtualIds", "", "supportedFormats", "Landroid/view/translation/ViewTranslationRequest;", "requestsCollector", "onCreateVirtualViewTranslationRequests", "([J[ILjava/util/function/Consumer;)V", "Landroid/util/LongSparseArray;", "Landroid/view/translation/ViewTranslationResponse;", C13371cr.f99728n, "onVirtualViewTranslationResponses", "(Landroid/util/LongSparseArray;)V", "dispatchGenericMotionEvent", "dispatchTouchEvent", "canScrollHorizontally", "canScrollVertically", "Landroidx/compose/ui/geometry/Offset;", "localPosition", "z", "(J)J", "Landroidx/compose/ui/graphics/Matrix;", "localTransform", C13832nb.f102296q, "([F)V", "positionOnScreen", "m", "onCheckIsTextEditor", "Landroid/view/inputmethod/EditorInfo;", "outAttrs", "Landroid/view/inputmethod/InputConnection;", "onCreateInputConnection", "(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;", "positionInWindow", CampaignEx.JSON_KEY_AD_K, "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "layoutDirection", "onRtlPropertiesChanged", "(I)V", "dispatchHoverEvent", "findViewByAccessibilityIdTraversal", "shouldDelayChildPressedState", "J", "lastDownPointerPosition", "Z", "superclassInitComplete", "Landroidx/compose/ui/node/LayoutNodeDrawScope;", "Landroidx/compose/ui/node/LayoutNodeDrawScope;", "getSharedDrawScope", "()Landroidx/compose/ui/node/LayoutNodeDrawScope;", "sharedDrawScope", "Landroidx/compose/ui/unit/Density;", "<set-?>", "Landroidx/compose/runtime/MutableState;", "getDensity", "()Landroidx/compose/ui/unit/Density;", "setDensity", "(Landroidx/compose/ui/unit/Density;)V", "density", "Landroidx/compose/ui/semantics/EmptySemanticsModifier;", "Landroidx/compose/ui/semantics/EmptySemanticsModifier;", "rootSemanticsNode", "Landroidx/compose/ui/semantics/EmptySemanticsElement;", "Landroidx/compose/ui/semantics/EmptySemanticsElement;", "semanticsModifier", "Landroidx/compose/ui/focus/FocusOwner;", "i", "Landroidx/compose/ui/focus/FocusOwner;", "getFocusOwner", "()Landroidx/compose/ui/focus/FocusOwner;", "focusOwner", "Landroidx/compose/ui/platform/DragAndDropModifierOnDragListener;", "j", "Landroidx/compose/ui/platform/DragAndDropModifierOnDragListener;", "dragAndDropModifierOnDragListener", "value", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "setCoroutineContext", "(Lkotlin/coroutines/CoroutineContext;)V", "Landroidx/compose/ui/draganddrop/DragAndDropManager;", "Landroidx/compose/ui/draganddrop/DragAndDropManager;", "getDragAndDropManager", "()Landroidx/compose/ui/draganddrop/DragAndDropManager;", "dragAndDropManager", "Landroidx/compose/ui/platform/WindowInfoImpl;", "Landroidx/compose/ui/platform/WindowInfoImpl;", "_windowInfo", "Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/Modifier;", "keyInputModifier", "rotaryInputModifier", "Landroidx/compose/ui/graphics/CanvasHolder;", TtmlNode.TAG_P, "Landroidx/compose/ui/graphics/CanvasHolder;", "canvasHolder", CampaignEx.JSON_KEY_AD_Q, "Landroidx/compose/ui/node/LayoutNode;", "getRoot", "()Landroidx/compose/ui/node/LayoutNode;", "root", "Landroidx/compose/ui/node/RootForTest;", "Landroidx/compose/ui/node/RootForTest;", "getRootForTest", "()Landroidx/compose/ui/node/RootForTest;", "rootForTest", "Landroidx/compose/ui/semantics/SemanticsOwner;", "Landroidx/compose/ui/semantics/SemanticsOwner;", "getSemanticsOwner", "()Landroidx/compose/ui/semantics/SemanticsOwner;", "semanticsOwner", "Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat;", "Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat;", "composeAccessibilityDelegate", "Landroidx/compose/ui/contentcapture/AndroidContentCaptureManager;", "Landroidx/compose/ui/contentcapture/AndroidContentCaptureManager;", "getContentCaptureManager$ui_release", "()Landroidx/compose/ui/contentcapture/AndroidContentCaptureManager;", "setContentCaptureManager$ui_release", "(Landroidx/compose/ui/contentcapture/AndroidContentCaptureManager;)V", "contentCaptureManager", "Landroidx/compose/ui/platform/AndroidAccessibilityManager;", "Landroidx/compose/ui/platform/AndroidAccessibilityManager;", "getAccessibilityManager", "()Landroidx/compose/ui/platform/AndroidAccessibilityManager;", "accessibilityManager", "Landroidx/compose/ui/graphics/GraphicsContext;", "Landroidx/compose/ui/graphics/GraphicsContext;", "getGraphicsContext", "()Landroidx/compose/ui/graphics/GraphicsContext;", "graphicsContext", "Landroidx/compose/ui/autofill/AutofillTree;", "Landroidx/compose/ui/autofill/AutofillTree;", "getAutofillTree", "()Landroidx/compose/ui/autofill/AutofillTree;", "autofillTree", "", "Ljava/util/List;", "dirtyLayers", "postponedDirtyLayers", "isDrawingContent", "isPendingInteropViewLayoutChangeDispatch", "Landroidx/compose/ui/input/pointer/MotionEventAdapter;", "C", "Landroidx/compose/ui/input/pointer/MotionEventAdapter;", "motionEventAdapter", "Landroidx/compose/ui/input/pointer/PointerInputEventProcessor;", "D", "Landroidx/compose/ui/input/pointer/PointerInputEventProcessor;", "pointerInputEventProcessor", "E", "Lkotlin/jvm/functions/Function1;", "getConfigurationChangeObserver", "()Lkotlin/jvm/functions/Function1;", "setConfigurationChangeObserver", "configurationChangeObserver", "Landroidx/compose/ui/autofill/AndroidAutofill;", "F", "Landroidx/compose/ui/autofill/AndroidAutofill;", "_autofill", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "observationClearRequested", "Landroidx/compose/ui/platform/AndroidClipboardManager;", "H", "Landroidx/compose/ui/platform/AndroidClipboardManager;", "getClipboardManager", "()Landroidx/compose/ui/platform/AndroidClipboardManager;", "clipboardManager", "Landroidx/compose/ui/node/OwnerSnapshotObserver;", "I", "Landroidx/compose/ui/node/OwnerSnapshotObserver;", "getSnapshotObserver", "()Landroidx/compose/ui/node/OwnerSnapshotObserver;", "snapshotObserver", "getShowLayoutBounds", "setShowLayoutBounds", "getShowLayoutBounds$annotations", "showLayoutBounds", "Landroidx/compose/ui/platform/AndroidViewsHandler;", "K", "Landroidx/compose/ui/platform/AndroidViewsHandler;", "_androidViewsHandler", "Landroidx/compose/ui/platform/DrawChildContainer;", "L", "Landroidx/compose/ui/platform/DrawChildContainer;", "viewLayersContainer", "M", "Landroidx/compose/ui/unit/Constraints;", "onMeasureConstraints", "N", "wasMeasuredWithMultipleConstraints", "Landroidx/compose/ui/node/MeasureAndLayoutDelegate;", "O", "Landroidx/compose/ui/node/MeasureAndLayoutDelegate;", "measureAndLayoutDelegate", "Landroidx/compose/ui/platform/ViewConfiguration;", "P", "Landroidx/compose/ui/platform/ViewConfiguration;", "getViewConfiguration", "()Landroidx/compose/ui/platform/ViewConfiguration;", "viewConfiguration", "Landroidx/compose/ui/unit/IntOffset;", "Q", "globalPosition", "R", "[I", "tmpPositionArray", "S", "[F", "tmpMatrix", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "viewToWindowMatrix", "U", "windowToViewMatrix", "V", "getLastMatrixRecalculationAnimationTime$ui_release", "()J", "setLastMatrixRecalculationAnimationTime$ui_release", "getLastMatrixRecalculationAnimationTime$ui_release$annotations", "lastMatrixRecalculationAnimationTime", "W", "forceUseMatrixCache", "a0", "windowPosition", "isRenderNodeCompatible", "c0", "get_viewTreeOwners", "()Landroidx/compose/ui/platform/AndroidComposeView$ViewTreeOwners;", "set_viewTreeOwners", "(Landroidx/compose/ui/platform/AndroidComposeView$ViewTreeOwners;)V", "_viewTreeOwners", "Landroidx/compose/runtime/State;", "getViewTreeOwners", "viewTreeOwners", "onViewTreeOwnersAvailable", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "globalLayoutListener", "Landroid/view/ViewTreeObserver$OnScrollChangedListener;", "Landroid/view/ViewTreeObserver$OnScrollChangedListener;", "scrollChangedListener", "Landroid/view/ViewTreeObserver$OnTouchModeChangeListener;", "Landroid/view/ViewTreeObserver$OnTouchModeChangeListener;", "touchModeChangeListener", "Landroidx/compose/ui/text/input/TextInputServiceAndroid;", "Landroidx/compose/ui/text/input/TextInputServiceAndroid;", "legacyTextInputServiceAndroid", "Landroidx/compose/ui/text/input/TextInputService;", "Landroidx/compose/ui/text/input/TextInputService;", "getTextInputService", "()Landroidx/compose/ui/text/input/TextInputService;", "textInputService", "Landroidx/compose/ui/SessionMutex;", "Landroidx/compose/ui/platform/AndroidPlatformTextInputSession;", "Ljava/util/concurrent/atomic/AtomicReference;", "textInputSessionMutex", "Landroidx/compose/ui/platform/SoftwareKeyboardController;", "Landroidx/compose/ui/platform/SoftwareKeyboardController;", "getSoftwareKeyboardController", "()Landroidx/compose/ui/platform/SoftwareKeyboardController;", "softwareKeyboardController", "Landroidx/compose/ui/text/font/Font$ResourceLoader;", "Landroidx/compose/ui/text/font/Font$ResourceLoader;", "getFontLoader", "()Landroidx/compose/ui/text/font/Font$ResourceLoader;", "getFontLoader$annotations", "fontLoader", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "getFontFamilyResolver", "()Landroidx/compose/ui/text/font/FontFamily$Resolver;", "setFontFamilyResolver", "(Landroidx/compose/ui/text/font/FontFamily$Resolver;)V", "fontFamilyResolver", "o0", "currentFontWeightAdjustment", "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "setLayoutDirection", "(Landroidx/compose/ui/unit/LayoutDirection;)V", "Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "q0", "Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "getHapticFeedBack", "()Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "hapticFeedBack", "Landroidx/compose/ui/input/InputModeManagerImpl;", "r0", "Landroidx/compose/ui/input/InputModeManagerImpl;", "_inputModeManager", "Landroidx/compose/ui/modifier/ModifierLocalManager;", "Landroidx/compose/ui/modifier/ModifierLocalManager;", "getModifierLocalManager", "()Landroidx/compose/ui/modifier/ModifierLocalManager;", "modifierLocalManager", "Landroidx/compose/ui/platform/TextToolbar;", "Landroidx/compose/ui/platform/TextToolbar;", "getTextToolbar", "()Landroidx/compose/ui/platform/TextToolbar;", "textToolbar", "Landroid/view/MotionEvent;", "previousMotionEvent", "relayoutTime", "Landroidx/compose/ui/platform/WeakCache;", "Landroidx/compose/ui/platform/WeakCache;", "layerCache", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/runtime/collection/MutableVector;", "endApplyChangesListeners", "androidx/compose/ui/platform/AndroidComposeView$resendMotionEventRunnable$1", "Landroidx/compose/ui/platform/AndroidComposeView$resendMotionEventRunnable$1;", "resendMotionEventRunnable", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "sendHoverExitEvent", "hoverExitReceived", "Lkotlin/jvm/functions/Function0;", "resendMotionEventOnLayout", "Landroidx/compose/ui/platform/CalculateMatrixToWindow;", "Landroidx/compose/ui/platform/CalculateMatrixToWindow;", "matrixToWindow", "keyboardModifiersRequireUpdate", "Landroidx/compose/ui/scrollcapture/ScrollCapture;", "E0", "Landroidx/compose/ui/scrollcapture/ScrollCapture;", "scrollCapture", "Landroidx/compose/ui/input/pointer/PointerIconService;", "Landroidx/compose/ui/input/pointer/PointerIconService;", "getPointerIconService", "()Landroidx/compose/ui/input/pointer/PointerIconService;", "pointerIconService", "(Landroid/content/res/Configuration;)I", "fontWeightAdjustmentCompat", "getView", "()Landroid/view/View;", "Landroidx/compose/ui/platform/WindowInfo;", "getWindowInfo", "()Landroidx/compose/ui/platform/WindowInfo;", "windowInfo", "Landroidx/compose/ui/autofill/Autofill;", "getAutofill", "()Landroidx/compose/ui/autofill/Autofill;", "getAndroidViewsHandler$ui_release", "()Landroidx/compose/ui/platform/AndroidViewsHandler;", "androidViewsHandler", "getMeasureIteration", "measureIteration", "getHasPendingMeasureOrLayout", "hasPendingMeasureOrLayout", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "getPlacementScope", "()Landroidx/compose/ui/layout/Placeable$PlacementScope;", "placementScope", "Landroidx/compose/ui/input/InputModeManager;", "getInputModeManager", "()Landroidx/compose/ui/input/InputModeManager;", "inputModeManager", "getScrollCaptureInProgress$ui_release", "scrollCaptureInProgress", "Companion", "ViewTreeOwners", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AndroidComposeView extends ViewGroup implements Owner, ViewRootForTest, PositionCalculator, DefaultLifecycleObserver {

    /* JADX INFO: renamed from: G0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: H0 */
    public static final int f28709H0 = 8;

    /* JADX INFO: renamed from: I0 */
    private static Class f28710I0;

    /* JADX INFO: renamed from: J0 */
    private static Method f28711J0;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private boolean isDrawingContent;

    /* JADX INFO: renamed from: A0, reason: from kotlin metadata */
    private boolean hoverExitReceived;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private boolean isPendingInteropViewLayoutChangeDispatch;

    /* JADX INFO: renamed from: B0, reason: from kotlin metadata */
    private final Function0 resendMotionEventOnLayout;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final MotionEventAdapter motionEventAdapter;

    /* JADX INFO: renamed from: C0, reason: from kotlin metadata */
    private final CalculateMatrixToWindow matrixToWindow;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final PointerInputEventProcessor pointerInputEventProcessor;

    /* JADX INFO: renamed from: D0, reason: from kotlin metadata */
    private boolean keyboardModifiersRequireUpdate;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private Function1 configurationChangeObserver;

    /* JADX INFO: renamed from: E0, reason: from kotlin metadata */
    private final ScrollCapture scrollCapture;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final AndroidAutofill _autofill;

    /* JADX INFO: renamed from: F0, reason: from kotlin metadata */
    private final PointerIconService pointerIconService;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private boolean observationClearRequested;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final AndroidClipboardManager clipboardManager;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final OwnerSnapshotObserver snapshotObserver;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private boolean showLayoutBounds;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private AndroidViewsHandler _androidViewsHandler;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private DrawChildContainer viewLayersContainer;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private Constraints onMeasureConstraints;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private boolean wasMeasuredWithMultipleConstraints;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private final MeasureAndLayoutDelegate measureAndLayoutDelegate;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final ViewConfiguration viewConfiguration;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private long globalPosition;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    private final int[] tmpPositionArray;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    private final float[] tmpMatrix;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    private final float[] viewToWindowMatrix;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    private final float[] windowToViewMatrix;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private long lastMatrixRecalculationAnimationTime;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private boolean forceUseMatrixCache;

    /* JADX INFO: renamed from: a0, reason: from kotlin metadata */
    private long windowPosition;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private long lastDownPointerPosition;

    /* JADX INFO: renamed from: b0, reason: from kotlin metadata */
    private boolean isRenderNodeCompatible;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean superclassInitComplete;

    /* JADX INFO: renamed from: c0, reason: from kotlin metadata */
    private final MutableState _viewTreeOwners;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final LayoutNodeDrawScope sharedDrawScope;

    /* JADX INFO: renamed from: d0, reason: from kotlin metadata */
    private final State viewTreeOwners;

    /* JADX INFO: renamed from: e0, reason: from kotlin metadata */
    private Function1 onViewTreeOwnersAvailable;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final MutableState density;

    /* JADX INFO: renamed from: f0, reason: from kotlin metadata */
    private final ViewTreeObserver.OnGlobalLayoutListener globalLayoutListener;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final EmptySemanticsModifier rootSemanticsNode;

    /* JADX INFO: renamed from: g0, reason: from kotlin metadata */
    private final ViewTreeObserver.OnScrollChangedListener scrollChangedListener;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final EmptySemanticsElement semanticsModifier;

    /* JADX INFO: renamed from: h0, reason: from kotlin metadata */
    private final ViewTreeObserver.OnTouchModeChangeListener touchModeChangeListener;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final FocusOwner focusOwner;

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    private final TextInputServiceAndroid legacyTextInputServiceAndroid;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final DragAndDropModifierOnDragListener dragAndDropModifierOnDragListener;

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
    private final TextInputService textInputService;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private CoroutineContext coroutineContext;

    /* JADX INFO: renamed from: k0, reason: from kotlin metadata */
    private final AtomicReference textInputSessionMutex;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final DragAndDropManager dragAndDropManager;

    /* JADX INFO: renamed from: l0, reason: from kotlin metadata */
    private final SoftwareKeyboardController softwareKeyboardController;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final WindowInfoImpl _windowInfo;

    /* JADX INFO: renamed from: m0, reason: from kotlin metadata */
    private final Font.ResourceLoader fontLoader;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Modifier keyInputModifier;

    /* JADX INFO: renamed from: n0, reason: from kotlin metadata */
    private final MutableState fontFamilyResolver;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final Modifier rotaryInputModifier;

    /* JADX INFO: renamed from: o0, reason: from kotlin metadata */
    private int currentFontWeightAdjustment;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final CanvasHolder canvasHolder;

    /* JADX INFO: renamed from: p0, reason: from kotlin metadata */
    private final MutableState layoutDirection;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final LayoutNode root;

    /* JADX INFO: renamed from: q0, reason: from kotlin metadata */
    private final HapticFeedback hapticFeedBack;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final RootForTest rootForTest;

    /* JADX INFO: renamed from: r0, reason: from kotlin metadata */
    private final InputModeManagerImpl _inputModeManager;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final SemanticsOwner semanticsOwner;

    /* JADX INFO: renamed from: s0, reason: from kotlin metadata */
    private final ModifierLocalManager modifierLocalManager;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final AndroidComposeViewAccessibilityDelegateCompat composeAccessibilityDelegate;

    /* JADX INFO: renamed from: t0, reason: from kotlin metadata */
    private final TextToolbar textToolbar;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private AndroidContentCaptureManager contentCaptureManager;

    /* JADX INFO: renamed from: u0, reason: from kotlin metadata */
    private MotionEvent previousMotionEvent;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final AndroidAccessibilityManager accessibilityManager;

    /* JADX INFO: renamed from: v0, reason: from kotlin metadata */
    private long relayoutTime;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final GraphicsContext graphicsContext;

    /* JADX INFO: renamed from: w0, reason: from kotlin metadata */
    private final WeakCache layerCache;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final AutofillTree autofillTree;

    /* JADX INFO: renamed from: x0, reason: from kotlin metadata */
    private final MutableVector endApplyChangesListeners;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final List dirtyLayers;

    /* JADX INFO: renamed from: y0, reason: from kotlin metadata */
    private final AndroidComposeView$resendMotionEventRunnable$1 resendMotionEventRunnable;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private List postponedDirtyLayers;

    /* JADX INFO: renamed from: z0, reason: from kotlin metadata */
    private final Runnable sendHoverExitEvent;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u001c\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Landroidx/compose/ui/platform/AndroidComposeView$Companion;", "", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Z", "Ljava/lang/reflect/Method;", "getBooleanMethod", "Ljava/lang/reflect/Method;", "Ljava/lang/Class;", "systemPropertiesClass", "Ljava/lang/Class;", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final boolean m20891b() {
            try {
                if (AndroidComposeView.f28710I0 == null) {
                    AndroidComposeView.f28710I0 = Class.forName("android.os.SystemProperties");
                    Class cls = AndroidComposeView.f28710I0;
                    AndroidComposeView.f28711J0 = cls != null ? cls.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE) : null;
                }
                Method method = AndroidComposeView.f28711J0;
                Object objInvoke = method != null ? method.invoke(null, "debug.layout", Boolean.FALSE) : null;
                Boolean bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
                if (bool != null) {
                    return bool.booleanValue();
                }
                return false;
            } catch (Exception unused) {
                return false;
            }
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m150671d2 = {"Landroidx/compose/ui/platform/AndroidComposeView$ViewTreeOwners;", "", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Landroidx/savedstate/SavedStateRegistryOwner;", "savedStateRegistryOwner", "<init>", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/savedstate/SavedStateRegistryOwner;)V", "a", "Landroidx/lifecycle/LifecycleOwner;", "()Landroidx/lifecycle/LifecycleOwner;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/savedstate/SavedStateRegistryOwner;", "()Landroidx/savedstate/SavedStateRegistryOwner;", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class ViewTreeOwners {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final LifecycleOwner lifecycleOwner;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final SavedStateRegistryOwner savedStateRegistryOwner;

        public ViewTreeOwners(LifecycleOwner lifecycleOwner, SavedStateRegistryOwner savedStateRegistryOwner) {
            this.lifecycleOwner = lifecycleOwner;
            this.savedStateRegistryOwner = savedStateRegistryOwner;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final LifecycleOwner getLifecycleOwner() {
            return this.lifecycleOwner;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final SavedStateRegistryOwner getSavedStateRegistryOwner() {
            return this.savedStateRegistryOwner;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v13, types: [androidx.compose.ui.platform.AndroidComposeView$resendMotionEventRunnable$1] */
    public AndroidComposeView(Context context, CoroutineContext coroutineContext) {
        super(context);
        Offset.Companion companion = Offset.INSTANCE;
        this.lastDownPointerPosition = companion.m17473b();
        this.superclassInitComplete = true;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        this.sharedDrawScope = new LayoutNodeDrawScope(0 == true ? 1 : 0, 1, 0 == true ? 1 : 0);
        this.density = SnapshotStateKt.m15826i(AndroidDensity_androidKt.m23506a(context), SnapshotStateKt.m15831n());
        EmptySemanticsModifier emptySemanticsModifier = new EmptySemanticsModifier();
        this.rootSemanticsNode = emptySemanticsModifier;
        EmptySemanticsElement emptySemanticsElement = new EmptySemanticsElement(emptySemanticsModifier);
        this.semanticsModifier = emptySemanticsElement;
        this.focusOwner = new FocusOwnerImpl(new AndroidComposeView$focusOwner$1(this), new AndroidComposeView$focusOwner$2(this), new AndroidComposeView$focusOwner$3(this), new AndroidComposeView$focusOwner$4(this), new AndroidComposeView$focusOwner$5(this), new MutablePropertyReference0Impl(this) { // from class: androidx.compose.ui.platform.AndroidComposeView$focusOwner$6
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AndroidComposeView) this.receiver).getLayoutDirection();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((AndroidComposeView) this.receiver).setLayoutDirection((LayoutDirection) obj);
            }
        });
        DragAndDropModifierOnDragListener dragAndDropModifierOnDragListener = new DragAndDropModifierOnDragListener(new AndroidComposeView$dragAndDropModifierOnDragListener$1(this));
        this.dragAndDropModifierOnDragListener = dragAndDropModifierOnDragListener;
        this.coroutineContext = coroutineContext;
        this.dragAndDropManager = dragAndDropModifierOnDragListener;
        this._windowInfo = new WindowInfoImpl();
        Modifier.Companion companion2 = Modifier.INSTANCE;
        Modifier modifierM19213a = KeyInputModifierKt.m19213a(companion2, new Function1<KeyEvent, Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeView$keyInputModifier$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final Boolean m20906b(android.view.KeyEvent keyEvent) {
                final FocusDirection focusDirectionM20888p0 = this.f28802g.m20888p0(keyEvent);
                if (focusDirectionM20888p0 == null || !KeyEventType.m19198f(KeyEvent_androidKt.m19206b(keyEvent), KeyEventType.INSTANCE.m19202a())) {
                    return Boolean.FALSE;
                }
                Rect rectM20826F0 = this.f28802g.m20826F0();
                Boolean boolMo17248g = this.f28802g.getFocusOwner().mo17248g(focusDirectionM20888p0.getValue(), rectM20826F0, new Function1<FocusTargetNode, Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeView$keyInputModifier$1$focusWasMovedOrCancelled$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(FocusTargetNode focusTargetNode) {
                        Boolean boolM17379k = FocusTransactionsKt.m17379k(focusTargetNode, focusDirectionM20888p0.getValue());
                        return Boolean.valueOf(boolM17379k != null ? boolM17379k.booleanValue() : true);
                    }
                });
                if (boolMo17248g != null ? boolMo17248g.booleanValue() : true) {
                    return Boolean.TRUE;
                }
                if (!FocusOwnerImplKt.m17270a(focusDirectionM20888p0.getValue())) {
                    return Boolean.FALSE;
                }
                Integer numM17224c = FocusInteropUtils_androidKt.m17224c(focusDirectionM20888p0.getValue());
                if (numM17224c == null) {
                    throw new IllegalStateException("Invalid focus direction");
                }
                int iIntValue = numM17224c.intValue();
                android.graphics.Rect rectM18083a = rectM20826F0 != null ? RectHelper_androidKt.m18083a(rectM20826F0) : null;
                if (rectM18083a == null) {
                    throw new IllegalStateException("Invalid rect");
                }
                View viewM20869m0 = this.f28802g.m20869m0(iIntValue);
                if (Intrinsics.m151739e(viewM20869m0, this.f28802g)) {
                    viewM20869m0 = null;
                }
                if ((viewM20869m0 == null || !FocusInteropUtils_androidKt.m17223b(viewM20869m0, Integer.valueOf(iIntValue), rectM18083a)) && this.f28802g.getFocusOwner().mo17246e(false, true, false, focusDirectionM20888p0.getValue())) {
                    Boolean boolMo17248g2 = this.f28802g.getFocusOwner().mo17248g(focusDirectionM20888p0.getValue(), null, new Function1<FocusTargetNode, Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeView$keyInputModifier$1.1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(FocusTargetNode focusTargetNode) {
                            Boolean boolM17379k = FocusTransactionsKt.m17379k(focusTargetNode, focusDirectionM20888p0.getValue());
                            return Boolean.valueOf(boolM17379k != null ? boolM17379k.booleanValue() : true);
                        }
                    });
                    return Boolean.valueOf(boolMo17248g2 != null ? boolMo17248g2.booleanValue() : true);
                }
                return Boolean.TRUE;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m20906b(((KeyEvent) obj).getNativeKeyEvent());
            }
        });
        this.keyInputModifier = modifierM19213a;
        Modifier modifierM19563a = RotaryInputModifierKt.m19563a(companion2, new Function1<RotaryScrollEvent, Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeView$rotaryInputModifier$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(RotaryScrollEvent rotaryScrollEvent) {
                return Boolean.FALSE;
            }
        });
        this.rotaryInputModifier = modifierM19563a;
        this.canvasHolder = new CanvasHolder();
        LayoutNode layoutNode = new LayoutNode(false, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        layoutNode.mo19965g(RootMeasurePolicy.f28173b);
        layoutNode.mo19963c(getDensity());
        layoutNode.mo19966h(companion2.mo2732j0(emptySemanticsElement).mo2732j0(modifierM19563a).mo2732j0(modifierM19213a).mo2732j0(getFocusOwner().getModifier()).mo2732j0(dragAndDropModifierOnDragListener.getModifier()));
        this.root = layoutNode;
        this.rootForTest = this;
        this.semanticsOwner = new SemanticsOwner(getRoot(), emptySemanticsModifier);
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = new AndroidComposeViewAccessibilityDelegateCompat(this);
        this.composeAccessibilityDelegate = androidComposeViewAccessibilityDelegateCompat;
        this.contentCaptureManager = new AndroidContentCaptureManager(this, new AndroidComposeView$contentCaptureManager$1(this));
        this.accessibilityManager = new AndroidAccessibilityManager(context);
        this.graphicsContext = AndroidGraphicsContext_androidKt.m17598a(this);
        this.autofillTree = new AutofillTree();
        this.dirtyLayers = new ArrayList();
        this.motionEventAdapter = new MotionEventAdapter();
        this.pointerInputEventProcessor = new PointerInputEventProcessor(getRoot());
        this.configurationChangeObserver = new Function1<Configuration, Unit>() { // from class: androidx.compose.ui.platform.AndroidComposeView$configurationChangeObserver$1
            /* JADX INFO: renamed from: b */
            public final void m20897b(Configuration configuration) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m20897b((Configuration) obj);
                return Unit.f175455a;
            }
        };
        this._autofill = m20864e0() ? new AndroidAutofill(this, getAutofillTree()) : null;
        this.clipboardManager = new AndroidClipboardManager(context);
        this.snapshotObserver = new OwnerSnapshotObserver(new AndroidComposeView$snapshotObserver$1(this));
        this.measureAndLayoutDelegate = new MeasureAndLayoutDelegate(getRoot());
        this.viewConfiguration = new AndroidViewConfiguration(ViewConfiguration.get(context));
        this.globalPosition = IntOffsetKt.m23610a(Integer.MAX_VALUE, Integer.MAX_VALUE);
        this.tmpPositionArray = new int[]{0, 0};
        float[] fArrM17995c = Matrix.m17995c(null, 1, null);
        this.tmpMatrix = fArrM17995c;
        this.viewToWindowMatrix = Matrix.m17995c(null, 1, null);
        this.windowToViewMatrix = Matrix.m17995c(null, 1, null);
        this.lastMatrixRecalculationAnimationTime = -1L;
        this.windowPosition = companion.m17472a();
        this.isRenderNodeCompatible = true;
        this._viewTreeOwners = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
        this.viewTreeOwners = SnapshotStateKt.m15822e(new Function0<ViewTreeOwners>() { // from class: androidx.compose.ui.platform.AndroidComposeView$viewTreeOwners$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AndroidComposeView.ViewTreeOwners invoke() {
                return this.f28818g.get_viewTreeOwners();
            }
        });
        this.globalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.compose.ui.platform.b
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                AndroidComposeView.m20872r0(this.f29413b);
            }
        };
        this.scrollChangedListener = new ViewTreeObserver.OnScrollChangedListener() { // from class: androidx.compose.ui.platform.c
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                AndroidComposeView.m20846R0(this.f29415b);
            }
        };
        this.touchModeChangeListener = new ViewTreeObserver.OnTouchModeChangeListener() { // from class: androidx.compose.ui.platform.d
            @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
            public final void onTouchModeChanged(boolean z2) {
                AndroidComposeView.m20858X0(this.f29420b, z2);
            }
        };
        TextInputServiceAndroid textInputServiceAndroid = new TextInputServiceAndroid(getView(), this);
        this.legacyTextInputServiceAndroid = textInputServiceAndroid;
        this.textInputService = new TextInputService((PlatformTextInputService) AndroidComposeView_androidKt.m21066h().invoke(textInputServiceAndroid));
        this.textInputSessionMutex = SessionMutex.m16972a();
        this.softwareKeyboardController = new DelegatingSoftwareKeyboardController(getTextInputService());
        this.fontLoader = new AndroidFontResourceLoader(context);
        this.fontFamilyResolver = SnapshotStateKt.m15826i(FontFamilyResolver_androidKt.m22813a(context), SnapshotStateKt.m15831n());
        this.currentFontWeightAdjustment = m20871q0(context.getResources().getConfiguration());
        LayoutDirection layoutDirectionM17226e = FocusInteropUtils_androidKt.m17226e(context.getResources().getConfiguration().getLayoutDirection());
        this.layoutDirection = SnapshotStateKt__SnapshotStateKt.m15856e(layoutDirectionM17226e == null ? LayoutDirection.Ltr : layoutDirectionM17226e, null, 2, null);
        this.hapticFeedBack = new PlatformHapticFeedback(this);
        this._inputModeManager = new InputModeManagerImpl(isInTouchMode() ? InputMode.INSTANCE.m19149b() : InputMode.INSTANCE.m19148a(), new Function1<InputMode, Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeView$_inputModeManager$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final Boolean m20894b(int i3) {
                boolean zRequestFocusFromTouch;
                InputMode.Companion companion3 = InputMode.INSTANCE;
                if (InputMode.m19144f(i3, companion3.m19149b())) {
                    zRequestFocusFromTouch = this.f28793g.isInTouchMode();
                } else if (InputMode.m19144f(i3, companion3.m19148a())) {
                    zRequestFocusFromTouch = this.f28793g.isInTouchMode() ? this.f28793g.requestFocusFromTouch() : true;
                } else {
                    zRequestFocusFromTouch = false;
                }
                return Boolean.valueOf(zRequestFocusFromTouch);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m20894b(((InputMode) obj).getValue());
            }
        }, objArr2 == true ? 1 : 0);
        this.modifierLocalManager = new ModifierLocalManager(this);
        this.textToolbar = new AndroidTextToolbar(this);
        this.layerCache = new WeakCache();
        this.endApplyChangesListeners = new MutableVector(new Function0[16], 0);
        this.resendMotionEventRunnable = new Runnable() { // from class: androidx.compose.ui.platform.AndroidComposeView$resendMotionEventRunnable$1
            @Override // java.lang.Runnable
            public void run() {
                this.f28811b.removeCallbacks(this);
                MotionEvent motionEvent = this.f28811b.previousMotionEvent;
                if (motionEvent != null) {
                    boolean z2 = motionEvent.getToolType(0) == 3;
                    int actionMasked = motionEvent.getActionMasked();
                    if (z2) {
                        if (actionMasked == 10 || actionMasked == 1) {
                            return;
                        }
                    } else if (actionMasked == 1) {
                        return;
                    }
                    int i3 = (actionMasked == 7 || actionMasked == 9) ? 7 : 2;
                    AndroidComposeView androidComposeView = this.f28811b;
                    androidComposeView.m20852U0(motionEvent, i3, androidComposeView.relayoutTime, false);
                }
            }
        };
        this.sendHoverExitEvent = new Runnable() { // from class: androidx.compose.ui.platform.e
            @Override // java.lang.Runnable
            public final void run() {
                AndroidComposeView.m20848S0(this.f29421b);
            }
        };
        this.resendMotionEventOnLayout = new Function0<Unit>() { // from class: androidx.compose.ui.platform.AndroidComposeView$resendMotionEventOnLayout$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168265invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168265invoke() {
                MotionEvent motionEvent = this.f28810g.previousMotionEvent;
                if (motionEvent != null) {
                    int actionMasked = motionEvent.getActionMasked();
                    if (actionMasked == 7 || actionMasked == 9) {
                        this.f28810g.relayoutTime = SystemClock.uptimeMillis();
                        AndroidComposeView androidComposeView = this.f28810g;
                        androidComposeView.post(androidComposeView.resendMotionEventRunnable);
                    }
                }
            }
        };
        int i3 = Build.VERSION.SDK_INT;
        this.matrixToWindow = i3 < 29 ? new CalculateMatrixToWindowApi21(fArrM17995c, objArr == true ? 1 : 0) : new CalculateMatrixToWindowApi29();
        addOnAttachStateChangeListener(this.contentCaptureManager);
        setWillNotDraw(false);
        setFocusable(true);
        if (i3 >= 26) {
            AndroidComposeViewVerificationHelperMethodsO.f28899a.m21058a(this, 1, false);
        }
        setFocusableInTouchMode(true);
        setClipChildren(false);
        ViewCompat.m27958w0(this, androidComposeViewAccessibilityDelegateCompat);
        Function1 function1M21441a = ViewRootForTest.INSTANCE.m21441a();
        if (function1M21441a != null) {
            function1M21441a.invoke(this);
        }
        setOnDragListener(dragAndDropModifierOnDragListener);
        getRoot().m20232u(this);
        if (i3 >= 29) {
            AndroidComposeViewForceDarkModeQ.f28894a.m21053a(this);
        }
        this.scrollCapture = i3 >= 31 ? new ScrollCapture() : null;
        this.pointerIconService = new PointerIconService() { // from class: androidx.compose.ui.platform.AndroidComposeView$pointerIconService$1

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private PointerIcon currentIcon = PointerIcon.INSTANCE.m19378a();

            @Override // androidx.compose.p005ui.input.pointer.PointerIconService
            /* JADX INFO: renamed from: a */
            public void mo19382a(PointerIcon value) {
                if (value == null) {
                    value = PointerIcon.INSTANCE.m19378a();
                }
                this.currentIcon = value;
                if (Build.VERSION.SDK_INT >= 24) {
                    AndroidComposeViewVerificationHelperMethodsN.f28898a.m21057a(this.f28806b, value);
                }
            }
        };
    }

    /* JADX INFO: renamed from: A0 */
    private final boolean m20819A0(MotionEvent motionEvent) {
        float x2 = motionEvent.getX();
        float y2 = motionEvent.getY();
        return 0.0f <= x2 && x2 <= ((float) getWidth()) && 0.0f <= y2 && y2 <= ((float) getHeight());
    }

    /* JADX INFO: renamed from: B0 */
    private final boolean m20820B0(MotionEvent event) {
        MotionEvent motionEvent;
        return (event.getPointerCount() == 1 && (motionEvent = this.previousMotionEvent) != null && motionEvent.getPointerCount() == event.getPointerCount() && event.getRawX() == motionEvent.getRawX() && event.getRawY() == motionEvent.getRawY()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D0 */
    public final void m20823D0() {
        if (isFocused() || hasFocus()) {
            super.clearFocus();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F0 */
    public final Rect m20826F0() {
        if (isFocused()) {
            return getFocusOwner().mo17254n();
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus != null) {
            return FocusInteropUtils_androidKt.m17222a(viewFindFocus);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G0 */
    public final boolean m20828G0(int focusDirection) {
        FocusDirection.Companion companion = FocusDirection.INSTANCE;
        if (FocusDirection.m17201l(focusDirection, companion.m17206b()) || FocusDirection.m17201l(focusDirection, companion.m17207c())) {
            return false;
        }
        Integer numM17224c = FocusInteropUtils_androidKt.m17224c(focusDirection);
        if (numM17224c == null) {
            throw new IllegalStateException("Invalid focus direction");
        }
        int iIntValue = numM17224c.intValue();
        Rect rectM20826F0 = m20826F0();
        android.graphics.Rect rectM18083a = rectM20826F0 != null ? RectHelper_androidKt.m18083a(rectM20826F0) : null;
        FocusFinder focusFinder = FocusFinder.getInstance();
        View viewFindNextFocus = rectM18083a == null ? focusFinder.findNextFocus(this, findFocus(), iIntValue) : focusFinder.findNextFocusFromRect(this, rectM18083a, iIntValue);
        if (viewFindNextFocus != null) {
            return FocusInteropUtils_androidKt.m17223b(viewFindNextFocus, Integer.valueOf(iIntValue), rectM18083a);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H0 */
    public final boolean m20830H0(FocusDirection focusDirection, Rect previouslyFocusedRect) {
        Integer numM17224c;
        if (isFocused() || hasFocus()) {
            return true;
        }
        return super.requestFocus((focusDirection == null || (numM17224c = FocusInteropUtils_androidKt.m17224c(focusDirection.getValue())) == null) ? TsExtractor.TS_STREAM_TYPE_HDMV_DTS : numM17224c.intValue(), previouslyFocusedRect != null ? RectHelper_androidKt.m18083a(previouslyFocusedRect) : null);
    }

    /* JADX INFO: renamed from: I0 */
    private final long m20832I0(int a3, int b3) {
        return ULong.m150752b(ULong.m150752b(b3) | ULong.m150752b(ULong.m150752b(a3) << 32));
    }

    /* JADX INFO: renamed from: J0 */
    private final void m20834J0() {
        if (this.forceUseMatrixCache) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.lastMatrixRecalculationAnimationTime) {
            this.lastMatrixRecalculationAnimationTime = jCurrentAnimationTimeMillis;
            m20837L0();
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            view.getLocationOnScreen(this.tmpPositionArray);
            int[] iArr = this.tmpPositionArray;
            float f3 = iArr[0];
            float f4 = iArr[1];
            view.getLocationInWindow(iArr);
            int[] iArr2 = this.tmpPositionArray;
            this.windowPosition = OffsetKt.m17475a(f3 - iArr2[0], f4 - iArr2[1]);
        }
    }

    /* JADX INFO: renamed from: K0 */
    private final void m20835K0(MotionEvent motionEvent) {
        this.lastMatrixRecalculationAnimationTime = AnimationUtils.currentAnimationTimeMillis();
        m20837L0();
        long jM17998f = Matrix.m17998f(this.viewToWindowMatrix, OffsetKt.m17475a(motionEvent.getX(), motionEvent.getY()));
        this.windowPosition = OffsetKt.m17475a(motionEvent.getRawX() - Offset.m17462m(jM17998f), motionEvent.getRawY() - Offset.m17463n(jM17998f));
    }

    /* JADX INFO: renamed from: L0 */
    private final void m20837L0() {
        this.matrixToWindow.mo21136a(this, this.viewToWindowMatrix);
        InvertMatrixKt.m21307a(this.viewToWindowMatrix, this.windowToViewMatrix);
    }

    /* JADX INFO: renamed from: P0 */
    private final void m20842P0(LayoutNode nodeToRemeasure) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (nodeToRemeasure != null) {
            while (nodeToRemeasure != null && nodeToRemeasure.m20212g0() == LayoutNode.UsageByParent.InMeasureBlock && m20865h0(nodeToRemeasure)) {
                nodeToRemeasure = nodeToRemeasure.m20224p0();
            }
            if (nodeToRemeasure == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    /* JADX INFO: renamed from: Q0 */
    static /* synthetic */ void m20844Q0(AndroidComposeView androidComposeView, LayoutNode layoutNode, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            layoutNode = null;
        }
        androidComposeView.m20842P0(layoutNode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R0 */
    public static final void m20846R0(AndroidComposeView androidComposeView) {
        androidComposeView.m20860Y0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S0 */
    public static final void m20848S0(AndroidComposeView androidComposeView) {
        androidComposeView.hoverExitReceived = false;
        MotionEvent motionEvent = androidComposeView.previousMotionEvent;
        Intrinsics.m151741g(motionEvent);
        if (motionEvent.getActionMasked() != 10) {
            throw new IllegalStateException("The ACTION_HOVER_EXIT event was not cleared.");
        }
        androidComposeView.m20850T0(motionEvent);
    }

    /* JADX INFO: renamed from: T0 */
    private final int m20850T0(MotionEvent motionEvent) {
        Object obj;
        if (this.keyboardModifiersRequireUpdate) {
            this.keyboardModifiersRequireUpdate = false;
            this._windowInfo.m21446b(PointerKeyboardModifiers.m19463b(motionEvent.getMetaState()));
        }
        PointerInputEvent pointerInputEventM19293c = this.motionEventAdapter.m19293c(motionEvent, this);
        if (pointerInputEventM19293c == null) {
            this.pointerInputEventProcessor.m19431c();
            return PointerInputEventProcessorKt.m19432a(false, false);
        }
        List pointers = pointerInputEventM19293c.getPointers();
        int size = pointers.size() - 1;
        if (size < 0) {
            obj = null;
            break;
        }
        while (true) {
            int i3 = size - 1;
            obj = pointers.get(size);
            if (((PointerInputEventData) obj).getDown()) {
                break;
            }
            if (i3 < 0) {
                obj = null;
                break;
            }
            size = i3;
        }
        PointerInputEventData pointerInputEventData = (PointerInputEventData) obj;
        if (pointerInputEventData != null) {
            this.lastDownPointerPosition = pointerInputEventData.getPosition();
        }
        int iM19430b = this.pointerInputEventProcessor.m19430b(pointerInputEventM19293c, this, m20819A0(motionEvent));
        int actionMasked = motionEvent.getActionMasked();
        if ((actionMasked != 0 && actionMasked != 5) || ProcessResult.m19490d(iM19430b)) {
            return iM19430b;
        }
        this.motionEventAdapter.m19294e(motionEvent.getPointerId(motionEvent.getActionIndex()));
        return iM19430b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U0 */
    public final void m20852U0(MotionEvent motionEvent, int action, long eventTime, boolean forceHover) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (action != 9 && action != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i3 = 0; i3 < pointerCount; i3++) {
            pointerPropertiesArr[i3] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i4 = 0; i4 < pointerCount; i4++) {
            pointerCoordsArr[i4] = new MotionEvent.PointerCoords();
        }
        int i5 = 0;
        while (i5 < pointerCount) {
            int i6 = ((actionIndex < 0 || i5 < actionIndex) ? 0 : 1) + i5;
            motionEvent.getPointerProperties(i6, pointerPropertiesArr[i5]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i5];
            motionEvent.getPointerCoords(i6, pointerCoords);
            long jMo19486z = mo19486z(OffsetKt.m17475a(pointerCoords.x, pointerCoords.y));
            pointerCoords.x = Offset.m17462m(jMo19486z);
            pointerCoords.y = Offset.m17463n(jMo19486z);
            i5++;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? eventTime : motionEvent.getDownTime(), eventTime, action, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), forceHover ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        PointerInputEvent pointerInputEventM19293c = this.motionEventAdapter.m19293c(motionEventObtain, this);
        Intrinsics.m151741g(pointerInputEventM19293c);
        this.pointerInputEventProcessor.m19430b(pointerInputEventM19293c, this, true);
        motionEventObtain.recycle();
    }

    /* JADX INFO: renamed from: V0 */
    static /* synthetic */ void m20854V0(AndroidComposeView androidComposeView, MotionEvent motionEvent, int i3, long j3, boolean z2, int i4, Object obj) {
        androidComposeView.m20852U0(motionEvent, i3, j3, (i4 & 8) != 0 ? true : z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W0 */
    public final boolean m20856W0(DragAndDropTransferData transferData, long decorationSize, Function1 drawDragDecoration) {
        Resources resources = getContext().getResources();
        ComposeDragShadowBuilder composeDragShadowBuilder = new ComposeDragShadowBuilder(DensityKt.m23546a(resources.getDisplayMetrics().density, resources.getConfiguration().fontScale), decorationSize, drawDragDecoration, null);
        return Build.VERSION.SDK_INT >= 24 ? AndroidComposeViewStartDragAndDropN.f28895a.m21054a(this, transferData, composeDragShadowBuilder) : startDrag(transferData.getClipData(), composeDragShadowBuilder, transferData.getLocalState(), transferData.getFlags());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X0 */
    public static final void m20858X0(AndroidComposeView androidComposeView, boolean z2) {
        androidComposeView._inputModeManager.m19151b(z2 ? InputMode.INSTANCE.m19149b() : InputMode.INSTANCE.m19148a());
    }

    /* JADX INFO: renamed from: Y0 */
    private final void m20860Y0() {
        getLocationOnScreen(this.tmpPositionArray);
        long j3 = this.globalPosition;
        int iM23601h = IntOffset.m23601h(j3);
        int iM23602i = IntOffset.m23602i(j3);
        int[] iArr = this.tmpPositionArray;
        boolean z2 = false;
        int i3 = iArr[0];
        if (iM23601h != i3 || iM23602i != iArr[1]) {
            this.globalPosition = IntOffsetKt.m23610a(i3, iArr[1]);
            if (iM23601h != Integer.MAX_VALUE && iM23602i != Integer.MAX_VALUE) {
                getRoot().getLayoutDelegate().getMeasurePassDelegate().m20387y1();
                z2 = true;
            }
        }
        this.measureAndLayoutDelegate.m20460c(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public final void m20863d0(int virtualViewId, AccessibilityNodeInfo info, String extraDataKey) {
        int iM2250e;
        if (Intrinsics.m151739e(extraDataKey, this.composeAccessibilityDelegate.getExtraDataTestTraversalBeforeVal())) {
            int iM2250e2 = this.composeAccessibilityDelegate.getIdToBeforeMap().m2250e(virtualViewId, -1);
            if (iM2250e2 != -1) {
                info.getExtras().putInt(extraDataKey, iM2250e2);
                return;
            }
            return;
        }
        if (!Intrinsics.m151739e(extraDataKey, this.composeAccessibilityDelegate.getExtraDataTestTraversalAfterVal()) || (iM2250e = this.composeAccessibilityDelegate.getIdToAfterMap().m2250e(virtualViewId, -1)) == -1) {
            return;
        }
        info.getExtras().putInt(extraDataKey, iM2250e);
    }

    /* JADX INFO: renamed from: e0 */
    private final boolean m20864e0() {
        return Build.VERSION.SDK_INT >= 26;
    }

    @Deprecated
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ViewTreeOwners get_viewTreeOwners() {
        return (ViewTreeOwners) this._viewTreeOwners.getValue();
    }

    /* JADX INFO: renamed from: h0 */
    private final boolean m20865h0(LayoutNode layoutNode) {
        LayoutNode layoutNodeM20224p0;
        return this.wasMeasuredWithMultipleConstraints || !((layoutNodeM20224p0 = layoutNode.m20224p0()) == null || layoutNodeM20224p0.m20178O());
    }

    /* JADX INFO: renamed from: i0 */
    private final void m20866i0(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = viewGroup.getChildAt(i3);
            if (childAt instanceof AndroidComposeView) {
                ((AndroidComposeView) childAt).mo20690o();
            } else if (childAt instanceof ViewGroup) {
                m20866i0((ViewGroup) childAt);
            }
        }
    }

    /* JADX INFO: renamed from: j0 */
    private final long m20867j0(int measureSpec) {
        int mode = View.MeasureSpec.getMode(measureSpec);
        int size = View.MeasureSpec.getSize(measureSpec);
        if (mode == Integer.MIN_VALUE) {
            return m20832I0(0, size);
        }
        if (mode == 0) {
            return m20832I0(0, Integer.MAX_VALUE);
        }
        if (mode == 1073741824) {
            return m20832I0(size, size);
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: k0 */
    private final void m20868k0() {
        if (this.isPendingInteropViewLayoutChangeDispatch) {
            getViewTreeObserver().dispatchOnGlobalLayout();
            this.isPendingInteropViewLayoutChangeDispatch = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public final View m20869m0(int direction) {
        View viewFindNextFocus = this;
        while (viewFindNextFocus != null) {
            FocusFinder focusFinder = FocusFinder.getInstance();
            View rootView = getRootView();
            Intrinsics.m151742h(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
            viewFindNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, viewFindNextFocus, direction);
            if (viewFindNextFocus != null && !AndroidComposeView_androidKt.m21063e(this, viewFindNextFocus)) {
                return viewFindNextFocus;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: n0 */
    private final View m20870n0(int accessibilityId, View currentView) throws NoSuchMethodException {
        if (Build.VERSION.SDK_INT < 29) {
            Method declaredMethod = View.class.getDeclaredMethod("getAccessibilityViewId", null);
            declaredMethod.setAccessible(true);
            if (Intrinsics.m151739e(declaredMethod.invoke(currentView, null), Integer.valueOf(accessibilityId))) {
                return currentView;
            }
            if (currentView instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) currentView;
                int childCount = viewGroup.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View viewM20870n0 = m20870n0(accessibilityId, viewGroup.getChildAt(i3));
                    if (viewM20870n0 != null) {
                        return viewM20870n0;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: q0 */
    private final int m20871q0(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            return configuration.fontWeightAdjustment;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r0 */
    public static final void m20872r0(AndroidComposeView androidComposeView) {
        androidComposeView.m20860Y0();
    }

    /* JADX INFO: renamed from: s0 */
    private final int m20873s0(MotionEvent motionEvent) {
        int i3;
        int i4;
        removeCallbacks(this.resendMotionEventRunnable);
        try {
            m20835K0(motionEvent);
            this.forceUseMatrixCache = true;
            mo20682a(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked = motionEvent.getActionMasked();
                MotionEvent motionEvent2 = this.previousMotionEvent;
                boolean z2 = motionEvent2 != null && motionEvent2.getToolType(0) == 3;
                if (motionEvent2 == null || !m20875u0(motionEvent, motionEvent2)) {
                    i3 = 10;
                } else {
                    if (m20879z0(motionEvent2)) {
                        this.pointerInputEventProcessor.m19431c();
                    } else if (motionEvent2.getActionMasked() != 10 && z2) {
                        i3 = 10;
                        m20854V0(this, motionEvent2, 10, motionEvent2.getEventTime(), false, 8, null);
                    }
                    i3 = 10;
                }
                boolean z3 = motionEvent.getToolType(0) == 3;
                if (z2 || !z3 || actionMasked == 3 || actionMasked == 9 || !m20819A0(motionEvent)) {
                    i4 = 9;
                } else {
                    i4 = 9;
                    m20854V0(this, motionEvent, 9, motionEvent.getEventTime(), false, 8, null);
                }
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                MotionEvent motionEvent3 = this.previousMotionEvent;
                if (motionEvent3 != null && motionEvent3.getAction() == i3) {
                    MotionEvent motionEvent4 = this.previousMotionEvent;
                    int pointerId = motionEvent4 != null ? motionEvent4.getPointerId(0) : -1;
                    if (motionEvent.getAction() == i4 && motionEvent.getHistorySize() == 0) {
                        if (pointerId >= 0) {
                            this.motionEventAdapter.m19294e(pointerId);
                        }
                    } else if (motionEvent.getAction() == 0 && motionEvent.getHistorySize() == 0) {
                        MotionEvent motionEvent5 = this.previousMotionEvent;
                        float x2 = motionEvent5 != null ? motionEvent5.getX() : Float.NaN;
                        MotionEvent motionEvent6 = this.previousMotionEvent;
                        boolean z4 = (x2 == motionEvent.getX() && (motionEvent6 != null ? motionEvent6.getY() : Float.NaN) == motionEvent.getY()) ? false : true;
                        MotionEvent motionEvent7 = this.previousMotionEvent;
                        boolean z5 = (motionEvent7 != null ? motionEvent7.getEventTime() : -1L) != motionEvent.getEventTime();
                        if (z4 || z5) {
                            if (pointerId >= 0) {
                                this.motionEventAdapter.m19294e(pointerId);
                            }
                            this.pointerInputEventProcessor.m19429a();
                        }
                    }
                }
                this.previousMotionEvent = MotionEvent.obtainNoHistory(motionEvent);
                int iM20850T0 = m20850T0(motionEvent);
                Trace.endSection();
                this.forceUseMatrixCache = false;
                return iM20850T0;
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            this.forceUseMatrixCache = false;
            throw th2;
        }
    }

    private void setDensity(Density density) {
        this.density.setValue(density);
    }

    private void setFontFamilyResolver(FontFamily.Resolver resolver) {
        this.fontFamilyResolver.setValue(resolver);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLayoutDirection(LayoutDirection layoutDirection) {
        this.layoutDirection.setValue(layoutDirection);
    }

    private final void set_viewTreeOwners(ViewTreeOwners viewTreeOwners) {
        this._viewTreeOwners.setValue(viewTreeOwners);
    }

    /* JADX INFO: renamed from: t0 */
    private final boolean m20874t0(MotionEvent event) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        float f3 = -event.getAxisValue(26);
        return getFocusOwner().mo17245d(new RotaryScrollEvent(f3 * ViewConfigurationCompat.m28085j(viewConfiguration, getContext()), f3 * ViewConfigurationCompat.m28081f(viewConfiguration, getContext()), event.getEventTime(), event.getDeviceId()));
    }

    /* JADX INFO: renamed from: u0 */
    private final boolean m20875u0(MotionEvent event, MotionEvent lastEvent) {
        return (lastEvent.getSource() == event.getSource() && lastEvent.getToolType(0) == event.getToolType(0)) ? false : true;
    }

    /* JADX INFO: renamed from: w0 */
    private final void m20876w0(LayoutNode node) {
        node.m20155F0();
        MutableVector mutableVectorM20238x0 = node.m20238x0();
        int size = mutableVectorM20238x0.getSize();
        if (size > 0) {
            Object[] content = mutableVectorM20238x0.getContent();
            int i3 = 0;
            do {
                m20876w0((LayoutNode) content[i3]);
                i3++;
            } while (i3 < size);
        }
    }

    /* JADX INFO: renamed from: x0 */
    private final void m20877x0(LayoutNode node) {
        int i3 = 0;
        MeasureAndLayoutDelegate.m20437H(this.measureAndLayoutDelegate, node, false, 2, null);
        MutableVector mutableVectorM20238x0 = node.m20238x0();
        int size = mutableVectorM20238x0.getSize();
        if (size > 0) {
            Object[] content = mutableVectorM20238x0.getContent();
            do {
                m20877x0((LayoutNode) content[i3]);
                i3++;
            } while (i3 < size);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    /* JADX WARN: Code duplicated, block: B:37:0x007f  */
    /* JADX INFO: renamed from: y0 */
    private final boolean m20878y0(MotionEvent event) {
        boolean z2;
        float x2 = event.getX();
        if (Float.isInfinite(x2) || Float.isNaN(x2)) {
            z2 = true;
        } else {
            float y2 = event.getY();
            if (Float.isInfinite(y2) || Float.isNaN(y2)) {
                z2 = true;
            } else {
                float rawX = event.getRawX();
                if (Float.isInfinite(rawX) || Float.isNaN(rawX)) {
                    z2 = true;
                } else {
                    float rawY = event.getRawY();
                    if (Float.isInfinite(rawY) || Float.isNaN(rawY)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
            }
        }
        if (!z2) {
            int pointerCount = event.getPointerCount();
            for (int i3 = 1; i3 < pointerCount; i3++) {
                float x3 = event.getX(i3);
                if (Float.isInfinite(x3) || Float.isNaN(x3)) {
                    z2 = true;
                } else {
                    float y3 = event.getY(i3);
                    if (Float.isInfinite(y3) || Float.isNaN(y3) || (Build.VERSION.SDK_INT >= 29 && !MotionEventVerifierApi29.f29176a.m21313a(event, i3))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    break;
                }
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: z0 */
    private final boolean m20879z0(MotionEvent event) {
        int actionMasked;
        return event.getButtonState() != 0 || (actionMasked = event.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6;
    }

    @Override // androidx.compose.p005ui.node.Owner
    /* JADX INFO: renamed from: A */
    public void mo20680A(Function0 listener) {
        if (this.endApplyChangesListeners.m16066i(listener)) {
            return;
        }
        this.endApplyChangesListeners.m16059b(listener);
    }

    @Override // androidx.compose.p005ui.node.Owner
    /* JADX INFO: renamed from: B */
    public void mo20681B() {
        this.composeAccessibilityDelegate.m21014u0();
        this.contentCaptureManager.m17059y();
    }

    /* JADX INFO: renamed from: C0 */
    public final void m20880C0(OwnedLayer layer, boolean isDirty) {
        if (!isDirty) {
            if (this.isDrawingContent) {
                return;
            }
            this.dirtyLayers.remove(layer);
            List list = this.postponedDirtyLayers;
            if (list != null) {
                list.remove(layer);
                return;
            }
            return;
        }
        if (!this.isDrawingContent) {
            this.dirtyLayers.add(layer);
            return;
        }
        List arrayList = this.postponedDirtyLayers;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.postponedDirtyLayers = arrayList;
        }
        arrayList.add(layer);
    }

    @Override // androidx.p504lifecycle.DefaultLifecycleObserver
    /* JADX INFO: renamed from: K */
    public /* synthetic */ void mo17045K(LifecycleOwner lifecycleOwner) {
        AbstractC2380a.m31504f(this, lifecycleOwner);
    }

    /* JADX INFO: renamed from: M0 */
    public final boolean m20881M0(OwnedLayer layer) {
        boolean z2 = this.viewLayersContainer == null || ViewLayer.INSTANCE.m21433b() || Build.VERSION.SDK_INT >= 23;
        if (z2) {
            this.layerCache.m21444c(layer);
        }
        return z2;
    }

    /* JADX INFO: renamed from: N0 */
    public final void m20882N0(final AndroidViewHolder view) {
        mo20680A(new Function0<Unit>() { // from class: androidx.compose.ui.platform.AndroidComposeView$removeAndroidView$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168264invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168264invoke() {
                this.f28807g.getAndroidViewsHandler$ui_release().removeViewInLayout(view);
                HashMap<LayoutNode, AndroidViewHolder> layoutNodeToHolder = this.f28807g.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder();
                TypeIntrinsics.m151800d(layoutNodeToHolder).remove(this.f28807g.getAndroidViewsHandler$ui_release().getHolderToLayoutNode().remove(view));
                view.setImportantForAccessibility(0);
            }
        });
    }

    /* JADX INFO: renamed from: O0 */
    public final void m20883O0() {
        this.observationClearRequested = true;
    }

    @Override // androidx.compose.p005ui.node.Owner
    /* JADX INFO: renamed from: a */
    public void mo20682a(boolean sendPointerUpdate) {
        Function0 function0;
        if (this.measureAndLayoutDelegate.m20462m() || this.measureAndLayoutDelegate.m20463n()) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (sendPointerUpdate) {
                try {
                    function0 = this.resendMotionEventOnLayout;
                } finally {
                    Trace.endSection();
                }
            } else {
                function0 = null;
            }
            if (this.measureAndLayoutDelegate.m20465r(function0)) {
                requestLayout();
            }
            MeasureAndLayoutDelegate.m20440d(this.measureAndLayoutDelegate, false, 1, null);
            m20868k0();
            Unit unit = Unit.f175455a;
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View child) {
        addView(child, -1);
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index) {
        Intrinsics.m151741g(child);
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addView(child, index, layoutParams);
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int width, int height) {
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.width = width;
        layoutParamsGenerateDefaultLayoutParams.height = height;
        Unit unit = Unit.f175455a;
        addView(child, -1, layoutParamsGenerateDefaultLayoutParams);
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index, ViewGroup.LayoutParams params) {
        addViewInLayout(child, index, params, true);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View child, ViewGroup.LayoutParams params) {
        addView(child, -1, params);
    }

    @Override // android.view.View
    public void autofill(SparseArray values) {
        AndroidAutofill androidAutofill;
        if (!m20864e0() || (androidAutofill = this._autofill) == null) {
            return;
        }
        AndroidAutofill_androidKt.m16993a(androidAutofill, values);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m20884b0(AndroidViewHolder view, final LayoutNode layoutNode) {
        getAndroidViewsHandler$ui_release().getHolderToLayoutNode().put(view, layoutNode);
        getAndroidViewsHandler$ui_release().addView(view);
        getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().put(layoutNode, view);
        view.setImportantForAccessibility(1);
        ViewCompat.m27958w0(view, new AccessibilityDelegateCompat() { // from class: androidx.compose.ui.platform.AndroidComposeView$addAndroidView$1
            /* JADX WARN: Code duplicated, block: B:13:0x003e  */
            @Override // androidx.core.view.AccessibilityDelegateCompat
            /* JADX INFO: renamed from: g */
            public void mo20895g(View host, AccessibilityNodeInfoCompat info) {
                super.mo20895g(host, info);
                if (this.f28794d.composeAccessibilityDelegate.m21012p0()) {
                    info.m28366e1(false);
                }
                LayoutNode layoutNodeM21789f = SemanticsNodeKt.m21789f(layoutNode, new Function1<LayoutNode, Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeView$addAndroidView$1$onInitializeAccessibilityNodeInfo$parentId$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(LayoutNode layoutNode2) {
                        return Boolean.valueOf(layoutNode2.getNodes().m20520q(NodeKind.m20631a(8)));
                    }
                });
                Integer numValueOf = layoutNodeM21789f != null ? Integer.valueOf(layoutNodeM21789f.getSemanticsId()) : null;
                if (numValueOf != null) {
                    if (numValueOf.intValue() == this.f28794d.getSemanticsOwner().m21793a().getId()) {
                        numValueOf = -1;
                    }
                } else {
                    numValueOf = -1;
                }
                info.m28329M0(this, numValueOf.intValue());
                int semanticsId = layoutNode.getSemanticsId();
                int iM2250e = this.f28794d.composeAccessibilityDelegate.getIdToBeforeMap().m2250e(semanticsId, -1);
                if (iM2250e != -1) {
                    View viewM21396g = SemanticsUtils_androidKt.m21396g(this.f28794d.getAndroidViewsHandler$ui_release(), iM2250e);
                    if (viewM21396g != null) {
                        info.m28359b1(viewM21396g);
                    } else {
                        info.m28361c1(this, iM2250e);
                    }
                    this.f28794d.m20863d0(semanticsId, info.m28369f1(), this.f28794d.composeAccessibilityDelegate.getExtraDataTestTraversalBeforeVal());
                }
                int iM2250e2 = this.f28794d.composeAccessibilityDelegate.getIdToAfterMap().m2250e(semanticsId, -1);
                if (iM2250e2 != -1) {
                    View viewM21396g2 = SemanticsUtils_androidKt.m21396g(this.f28794d.getAndroidViewsHandler$ui_release(), iM2250e2);
                    if (viewM21396g2 != null) {
                        info.m28355Z0(viewM21396g2);
                    } else {
                        info.m28357a1(this, iM2250e2);
                    }
                    this.f28794d.m20863d0(semanticsId, info.m28369f1(), this.f28794d.composeAccessibilityDelegate.getExtraDataTestTraversalAfterVal());
                }
            }
        });
    }

    @Override // androidx.compose.p005ui.node.Owner
    /* JADX INFO: renamed from: c */
    public void mo20683c(LayoutNode layoutNode) {
        this.measureAndLayoutDelegate.m20456E(layoutNode);
        m20844Q0(this, null, 1, null);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int direction) {
        return this.composeAccessibilityDelegate.m21002N(false, direction, this.lastDownPointerPosition);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int direction) {
        return this.composeAccessibilityDelegate.m21002N(true, direction, this.lastDownPointerPosition);
    }

    @Override // androidx.compose.p005ui.node.Owner
    /* JADX INFO: renamed from: d */
    public void mo20684d(View view) {
        this.isPendingInteropViewLayoutChangeDispatch = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        if (!isAttachedToWindow()) {
            m20876w0(getRoot());
        }
        AbstractC1643d.m20759c(this, false, 1, null);
        Snapshot.INSTANCE.m16676o();
        this.isDrawingContent = true;
        CanvasHolder canvasHolder = this.canvasHolder;
        Canvas internalCanvas = canvasHolder.getAndroidCanvas().getInternalCanvas();
        canvasHolder.getAndroidCanvas().m17576z(canvas);
        getRoot().m20144B(canvasHolder.getAndroidCanvas(), null);
        canvasHolder.getAndroidCanvas().m17576z(internalCanvas);
        if (!this.dirtyLayers.isEmpty()) {
            int size = this.dirtyLayers.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((OwnedLayer) this.dirtyLayers.get(i3)).mo20679k();
            }
        }
        if (ViewLayer.INSTANCE.m21433b()) {
            int iSave = canvas.save();
            canvas.clipRect(0.0f, 0.0f, 0.0f, 0.0f);
            super.dispatchDraw(canvas);
            canvas.restoreToCount(iSave);
        }
        this.dirtyLayers.clear();
        this.isDrawingContent = false;
        List list = this.postponedDirtyLayers;
        if (list != null) {
            Intrinsics.m151741g(list);
            this.dirtyLayers.addAll(list);
            list.clear();
        }
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if (this.hoverExitReceived) {
            removeCallbacks(this.sendHoverExitEvent);
            if (motionEvent.getActionMasked() == 8) {
                this.hoverExitReceived = false;
            } else {
                this.sendHoverExitEvent.run();
            }
        }
        if (motionEvent.getActionMasked() != 8) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (m20878y0(motionEvent) || !isAttachedToWindow()) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        return motionEvent.isFromSource(4194304) ? m20874t0(motionEvent) : ProcessResult.m19490d(m20873s0(motionEvent));
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchHoverEvent(MotionEvent event) {
        if (this.hoverExitReceived) {
            removeCallbacks(this.sendHoverExitEvent);
            this.sendHoverExitEvent.run();
        }
        if (m20878y0(event) || !isAttachedToWindow()) {
            return false;
        }
        this.composeAccessibilityDelegate.m21004V(event);
        int actionMasked = event.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 10 && m20819A0(event)) {
                if (event.getToolType(0) == 3 && event.getButtonState() != 0) {
                    return false;
                }
                MotionEvent motionEvent = this.previousMotionEvent;
                if (motionEvent != null) {
                    motionEvent.recycle();
                }
                this.previousMotionEvent = MotionEvent.obtainNoHistory(event);
                this.hoverExitReceived = true;
                postDelayed(this.sendHoverExitEvent, 8L);
                return false;
            }
        } else if (!m20820B0(event)) {
            return false;
        }
        return ProcessResult.m19490d(m20873s0(event));
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(final android.view.KeyEvent event) {
        if (!isFocused()) {
            return getFocusOwner().mo17251k(KeyEvent.m19188b(event), new Function0<Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeView.dispatchKeyEvent.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Boolean invoke() {
                    return Boolean.valueOf(AndroidComposeView.super.dispatchKeyEvent(event));
                }
            });
        }
        this._windowInfo.m21446b(PointerKeyboardModifiers.m19463b(event.getMetaState()));
        return FocusOwner.CC.m17256a(getFocusOwner(), KeyEvent.m19188b(event), null, 2, null) || super.dispatchKeyEvent(event);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEventPreIme(android.view.KeyEvent event) {
        return (isFocused() && getFocusOwner().mo17243b(KeyEvent.m19188b(event))) || super.dispatchKeyEventPreIme(event);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideStructure(ViewStructure structure) {
        int i3 = Build.VERSION.SDK_INT;
        if (23 > i3 || i3 >= 28) {
            super.dispatchProvideStructure(structure);
        } else {
            AndroidComposeViewAssistHelperMethodsO.f28893a.m21052a(structure, getView());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.hoverExitReceived) {
            removeCallbacks(this.sendHoverExitEvent);
            MotionEvent motionEvent2 = this.previousMotionEvent;
            Intrinsics.m151741g(motionEvent2);
            if (motionEvent.getActionMasked() != 0 || m20875u0(motionEvent, motionEvent2)) {
                this.sendHoverExitEvent.run();
            } else {
                this.hoverExitReceived = false;
            }
        }
        if (m20878y0(motionEvent) || !isAttachedToWindow()) {
            return false;
        }
        if (motionEvent.getActionMasked() == 2 && !m20820B0(motionEvent)) {
            return false;
        }
        int iM20873s0 = m20873s0(motionEvent);
        if (ProcessResult.m19489c(iM20873s0)) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return ProcessResult.m19490d(iM20873s0);
    }

    @Override // androidx.compose.p005ui.node.Owner
    /* JADX INFO: renamed from: e */
    public void mo20685e(Owner.OnLayoutCompletedListener listener) {
        this.measureAndLayoutDelegate.m20469x(listener);
        m20844Q0(this, null, 1, null);
    }

    @Override // androidx.compose.p005ui.node.Owner
    /* JADX INFO: renamed from: f */
    public OwnedLayer mo20686f(Function2 drawBlock, Function0 invalidateParentLayer, GraphicsLayer explicitLayer) {
        int i3;
        if (explicitLayer != null) {
            return new GraphicsLayerOwnerLayer(explicitLayer, null, this, drawBlock, invalidateParentLayer);
        }
        OwnedLayer ownedLayer = (OwnedLayer) this.layerCache.m21443b();
        if (ownedLayer != null) {
            ownedLayer.mo20669a(drawBlock, invalidateParentLayer);
            return ownedLayer;
        }
        if (isHardwareAccelerated() && (i3 = Build.VERSION.SDK_INT) >= 23 && i3 != 28) {
            return new GraphicsLayerOwnerLayer(getGraphicsContext().mo17168a(), getGraphicsContext(), this, drawBlock, invalidateParentLayer);
        }
        if (isHardwareAccelerated() && Build.VERSION.SDK_INT >= 23 && this.isRenderNodeCompatible) {
            try {
                return new RenderNodeLayer(this, drawBlock, invalidateParentLayer);
            } catch (Throwable unused) {
                this.isRenderNodeCompatible = false;
            }
        }
        if (this.viewLayersContainer == null) {
            ViewLayer.Companion companion = ViewLayer.INSTANCE;
            if (!companion.m21432a()) {
                companion.m21435d(new View(getContext()));
            }
            DrawChildContainer drawChildContainer = companion.m21433b() ? new DrawChildContainer(getContext()) : new ViewLayerContainer(getContext());
            this.viewLayersContainer = drawChildContainer;
            addView(drawChildContainer);
        }
        DrawChildContainer drawChildContainer2 = this.viewLayersContainer;
        Intrinsics.m151741g(drawChildContainer2);
        return new ViewLayer(this, drawChildContainer2, drawBlock, invalidateParentLayer);
    }

    /* JADX INFO: renamed from: f0 */
    public final Object m20885f0(Continuation continuation) {
        Object objM21001M = this.composeAccessibilityDelegate.m21001M(continuation);
        return objM21001M == IntrinsicsKt.m151432f() ? objM21001M : Unit.f175455a;
    }

    @Nullable
    public final View findViewByAccessibilityIdTraversal(int accessibilityId) throws IllegalAccessException, InvocationTargetException {
        View viewM20870n0 = null;
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
                declaredMethod.setAccessible(true);
                Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(accessibilityId));
                if (objInvoke instanceof View) {
                    viewM20870n0 = (View) objInvoke;
                }
            } else {
                viewM20870n0 = m20870n0(accessibilityId, this);
            }
        } catch (NoSuchMethodException unused) {
        }
        return viewM20870n0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View focused, int direction) {
        if (focused != null) {
            Rect rectM17222a = FocusInteropUtils_androidKt.m17222a(focused);
            FocusDirection focusDirectionM17225d = FocusInteropUtils_androidKt.m17225d(direction);
            if (Intrinsics.m151739e(getFocusOwner().mo17248g(focusDirectionM17225d != null ? focusDirectionM17225d.getValue() : FocusDirection.INSTANCE.m17205a(), rectM17222a, new Function1<FocusTargetNode, Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeView.focusSearch.1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(FocusTargetNode focusTargetNode) {
                    return Boolean.TRUE;
                }
            }), Boolean.TRUE)) {
                return this;
            }
        }
        return super.focusSearch(focused, direction);
    }

    @Override // androidx.p504lifecycle.DefaultLifecycleObserver
    /* JADX INFO: renamed from: g */
    public void mo17047g(LifecycleOwner owner) {
        setShowLayoutBounds(INSTANCE.m20891b());
    }

    /* JADX INFO: renamed from: g0 */
    public final Object m20886g0(Continuation continuation) throws Throwable {
        Object objM17046c = this.contentCaptureManager.m17046c(continuation);
        return objM17046c == IntrinsicsKt.m151432f() ? objM17046c : Unit.f175455a;
    }

    @Override // androidx.compose.p005ui.node.Owner
    @NotNull
    public AndroidAccessibilityManager getAccessibilityManager() {
        return this.accessibilityManager;
    }

    @NotNull
    public final AndroidViewsHandler getAndroidViewsHandler$ui_release() {
        if (this._androidViewsHandler == null) {
            AndroidViewsHandler androidViewsHandler = new AndroidViewsHandler(getContext());
            this._androidViewsHandler = androidViewsHandler;
            addView(androidViewsHandler);
            requestLayout();
        }
        AndroidViewsHandler androidViewsHandler2 = this._androidViewsHandler;
        Intrinsics.m151741g(androidViewsHandler2);
        return androidViewsHandler2;
    }

    @Override // androidx.compose.p005ui.node.Owner
    @Nullable
    public Autofill getAutofill() {
        return this._autofill;
    }

    @Override // androidx.compose.p005ui.node.Owner
    @NotNull
    public AutofillTree getAutofillTree() {
        return this.autofillTree;
    }

    @Override // androidx.compose.p005ui.node.Owner
    @NotNull
    public AndroidClipboardManager getClipboardManager() {
        return this.clipboardManager;
    }

    @NotNull
    public final Function1<Configuration, Unit> getConfigurationChangeObserver() {
        return this.configurationChangeObserver;
    }

    @NotNull
    /* JADX INFO: renamed from: getContentCaptureManager$ui_release, reason: from getter */
    public final AndroidContentCaptureManager getContentCaptureManager() {
        return this.contentCaptureManager;
    }

    @Override // androidx.compose.p005ui.node.Owner
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // androidx.compose.p005ui.node.Owner
    @NotNull
    public Density getDensity() {
        return (Density) this.density.getValue();
    }

    @Override // androidx.compose.p005ui.node.Owner
    @NotNull
    public DragAndDropManager getDragAndDropManager() {
        return this.dragAndDropManager;
    }

    @Override // androidx.compose.p005ui.node.Owner
    @NotNull
    public FocusOwner getFocusOwner() {
        return this.focusOwner;
    }

    @Override // android.view.View
    public void getFocusedRect(android.graphics.Rect rect) {
        Unit unit;
        Rect rectM20826F0 = m20826F0();
        if (rectM20826F0 != null) {
            rect.left = Math.round(rectM20826F0.m17496o());
            rect.top = Math.round(rectM20826F0.m17499r());
            rect.right = Math.round(rectM20826F0.m17497p());
            rect.bottom = Math.round(rectM20826F0.m17490i());
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        if (unit == null) {
            super.getFocusedRect(rect);
        }
    }

    @Override // androidx.compose.p005ui.node.Owner
    @NotNull
    public FontFamily.Resolver getFontFamilyResolver() {
        return (FontFamily.Resolver) this.fontFamilyResolver.getValue();
    }

    @Override // androidx.compose.p005ui.node.Owner
    @NotNull
    public Font.ResourceLoader getFontLoader() {
        return this.fontLoader;
    }

    @Override // androidx.compose.p005ui.node.Owner
    @NotNull
    public GraphicsContext getGraphicsContext() {
        return this.graphicsContext;
    }

    @Override // androidx.compose.p005ui.node.Owner
    @NotNull
    public HapticFeedback getHapticFeedBack() {
        return this.hapticFeedBack;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return this.measureAndLayoutDelegate.m20462m();
    }

    @Override // androidx.compose.p005ui.node.Owner
    @NotNull
    public InputModeManager getInputModeManager() {
        return this._inputModeManager;
    }

    /* JADX INFO: renamed from: getLastMatrixRecalculationAnimationTime$ui_release, reason: from getter */
    public final long getLastMatrixRecalculationAnimationTime() {
        return this.lastMatrixRecalculationAnimationTime;
    }

    @Override // android.view.View, android.view.ViewParent, androidx.compose.p005ui.node.Owner
    @NotNull
    public LayoutDirection getLayoutDirection() {
        return (LayoutDirection) this.layoutDirection.getValue();
    }

    public long getMeasureIteration() {
        return this.measureAndLayoutDelegate.m20464q();
    }

    @Override // androidx.compose.p005ui.node.Owner
    @NotNull
    public ModifierLocalManager getModifierLocalManager() {
        return this.modifierLocalManager;
    }

    @Override // androidx.compose.p005ui.node.Owner
    @NotNull
    public Placeable.PlacementScope getPlacementScope() {
        return PlaceableKt.m19819b(this);
    }

    @Override // androidx.compose.p005ui.node.Owner
    @NotNull
    public PointerIconService getPointerIconService() {
        return this.pointerIconService;
    }

    @Override // androidx.compose.p005ui.node.Owner
    @NotNull
    public LayoutNode getRoot() {
        return this.root;
    }

    @NotNull
    public RootForTest getRootForTest() {
        return this.rootForTest;
    }

    public final boolean getScrollCaptureInProgress$ui_release() {
        ScrollCapture scrollCapture;
        if (Build.VERSION.SDK_INT < 31 || (scrollCapture = this.scrollCapture) == null) {
            return false;
        }
        return scrollCapture.m21624c();
    }

    @NotNull
    public SemanticsOwner getSemanticsOwner() {
        return this.semanticsOwner;
    }

    @Override // androidx.compose.p005ui.node.Owner
    @NotNull
    public LayoutNodeDrawScope getSharedDrawScope() {
        return this.sharedDrawScope;
    }

    @Override // androidx.compose.p005ui.node.Owner
    public boolean getShowLayoutBounds() {
        return this.showLayoutBounds;
    }

    @Override // androidx.compose.p005ui.node.Owner
    @NotNull
    public OwnerSnapshotObserver getSnapshotObserver() {
        return this.snapshotObserver;
    }

    @Override // androidx.compose.p005ui.node.Owner
    @NotNull
    public SoftwareKeyboardController getSoftwareKeyboardController() {
        return this.softwareKeyboardController;
    }

    @Override // androidx.compose.p005ui.node.Owner
    @NotNull
    public TextInputService getTextInputService() {
        return this.textInputService;
    }

    @Override // androidx.compose.p005ui.node.Owner
    @NotNull
    public TextToolbar getTextToolbar() {
        return this.textToolbar;
    }

    @NotNull
    public View getView() {
        return this;
    }

    @Override // androidx.compose.p005ui.node.Owner
    @NotNull
    public ViewConfiguration getViewConfiguration() {
        return this.viewConfiguration;
    }

    @Nullable
    public final ViewTreeOwners getViewTreeOwners() {
        return (ViewTreeOwners) this.viewTreeOwners.getValue();
    }

    @Override // androidx.compose.p005ui.node.Owner
    @NotNull
    public WindowInfo getWindowInfo() {
        return this._windowInfo;
    }

    @Override // androidx.compose.p005ui.node.Owner
    /* JADX INFO: renamed from: h */
    public void mo20687h(LayoutNode layoutNode, long constraints) {
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            this.measureAndLayoutDelegate.m20466s(layoutNode, constraints);
            if (!this.measureAndLayoutDelegate.m20462m()) {
                MeasureAndLayoutDelegate.m20440d(this.measureAndLayoutDelegate, false, 1, null);
                m20868k0();
            }
            Unit unit = Unit.f175455a;
        } finally {
            Trace.endSection();
        }
    }

    @Override // androidx.p504lifecycle.DefaultLifecycleObserver
    /* JADX INFO: renamed from: i */
    public /* synthetic */ void mo17048i(LifecycleOwner lifecycleOwner) {
        AbstractC2380a.m31501c(this, lifecycleOwner);
    }

    @Override // androidx.compose.p005ui.node.Owner
    /* JADX INFO: renamed from: k */
    public long mo20688k(long positionInWindow) {
        m20834J0();
        return Matrix.m17998f(this.windowToViewMatrix, positionInWindow);
    }

    @Override // androidx.compose.p005ui.node.Owner
    /* JADX INFO: renamed from: l */
    public void mo20689l(LayoutNode layoutNode, boolean affectsLookahead, boolean forceRequest, boolean scheduleMeasureAndLayout) {
        if (affectsLookahead) {
            if (this.measureAndLayoutDelegate.m20455D(layoutNode, forceRequest) && scheduleMeasureAndLayout) {
                m20842P0(layoutNode);
                return;
            }
            return;
        }
        if (this.measureAndLayoutDelegate.m20458G(layoutNode, forceRequest) && scheduleMeasureAndLayout) {
            m20842P0(layoutNode);
        }
    }

    /* JADX INFO: renamed from: l0 */
    public final void m20887l0(AndroidViewHolder view, Canvas canvas) {
        getAndroidViewsHandler$ui_release().m21132a(view, canvas);
    }

    @Override // androidx.compose.p005ui.input.pointer.PositionCalculator
    /* JADX INFO: renamed from: m */
    public long mo19484m(long positionOnScreen) {
        m20834J0();
        return Matrix.m17998f(this.windowToViewMatrix, OffsetKt.m17475a(Offset.m17462m(positionOnScreen) - Offset.m17462m(this.windowPosition), Offset.m17463n(positionOnScreen) - Offset.m17463n(this.windowPosition)));
    }

    @Override // androidx.compose.p005ui.input.pointer.PositionCalculator
    /* JADX INFO: renamed from: n */
    public void mo19485n(float[] localTransform) {
        m20834J0();
        Matrix.m18006n(localTransform, this.viewToWindowMatrix);
        AndroidComposeView_androidKt.m21068j(localTransform, Offset.m17462m(this.windowPosition), Offset.m17463n(this.windowPosition), this.tmpMatrix);
    }

    @Override // androidx.compose.p005ui.node.Owner
    /* JADX INFO: renamed from: o */
    public void mo20690o() {
        if (this.observationClearRequested) {
            getSnapshotObserver().m20703b();
            this.observationClearRequested = false;
        }
        AndroidViewsHandler androidViewsHandler = this._androidViewsHandler;
        if (androidViewsHandler != null) {
            m20866i0(androidViewsHandler);
        }
        while (this.endApplyChangesListeners.m16074q()) {
            int size = this.endApplyChangesListeners.getSize();
            for (int i3 = 0; i3 < size; i3++) {
                Function0 function0 = (Function0) this.endApplyChangesListeners.getContent()[i3];
                this.endApplyChangesListeners.m16082y(i3, null);
                if (function0 != null) {
                    function0.invoke();
                }
            }
            this.endApplyChangesListeners.m16080w(0, size);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwner2;
        AndroidAutofill androidAutofill;
        super.onAttachedToWindow();
        this._windowInfo.m21447c(hasWindowFocus());
        m20877x0(getRoot());
        m20876w0(getRoot());
        getSnapshotObserver().m20709k();
        if (m20864e0() && (androidAutofill = this._autofill) != null) {
            AutofillCallback.f26031a.m17008a(androidAutofill);
        }
        LifecycleOwner lifecycleOwnerM31491a = androidx.p504lifecycle.View.m31491a(this);
        SavedStateRegistryOwner savedStateRegistryOwnerM40665a = androidx.p509savedstate.View.m40665a(this);
        ViewTreeOwners viewTreeOwners = getViewTreeOwners();
        Lifecycle lifecycle2 = null;
        if (viewTreeOwners == null || (lifecycleOwnerM31491a != null && savedStateRegistryOwnerM40665a != null && (lifecycleOwnerM31491a != viewTreeOwners.getLifecycleOwner() || savedStateRegistryOwnerM40665a != viewTreeOwners.getLifecycleOwner()))) {
            if (lifecycleOwnerM31491a == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            }
            if (savedStateRegistryOwnerM40665a == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
            }
            if (viewTreeOwners != null && (lifecycleOwner = viewTreeOwners.getLifecycleOwner()) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.mo31330d(this);
            }
            lifecycleOwnerM31491a.getLifecycle().mo31327a(this);
            ViewTreeOwners viewTreeOwners2 = new ViewTreeOwners(lifecycleOwnerM31491a, savedStateRegistryOwnerM40665a);
            set_viewTreeOwners(viewTreeOwners2);
            Function1 function1 = this.onViewTreeOwnersAvailable;
            if (function1 != null) {
                function1.invoke(viewTreeOwners2);
            }
            this.onViewTreeOwnersAvailable = null;
        }
        this._inputModeManager.m19151b(isInTouchMode() ? InputMode.INSTANCE.m19149b() : InputMode.INSTANCE.m19148a());
        ViewTreeOwners viewTreeOwners3 = getViewTreeOwners();
        if (viewTreeOwners3 != null && (lifecycleOwner2 = viewTreeOwners3.getLifecycleOwner()) != null) {
            lifecycle2 = lifecycleOwner2.getLifecycle();
        }
        if (lifecycle2 == null) {
            InlineClassHelperKt.m19570c("No lifecycle owner exists");
            throw new KotlinNothingValueException();
        }
        lifecycle2.mo31327a(this);
        lifecycle2.mo31327a(this.contentCaptureManager);
        getViewTreeObserver().addOnGlobalLayoutListener(this.globalLayoutListener);
        getViewTreeObserver().addOnScrollChangedListener(this.scrollChangedListener);
        getViewTreeObserver().addOnTouchModeChangeListener(this.touchModeChangeListener);
        if (Build.VERSION.SDK_INT >= 31) {
            AndroidComposeViewTranslationCallbackS.f28897a.m21056b(this);
        }
    }

    @Override // android.view.View
    public boolean onCheckIsTextEditor() {
        AndroidPlatformTextInputSession androidPlatformTextInputSession = (AndroidPlatformTextInputSession) SessionMutex.m16975d(this.textInputSessionMutex);
        return androidPlatformTextInputSession == null ? this.legacyTextInputServiceAndroid.getEditorHasFocus() : androidPlatformTextInputSession.m21102e();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        setDensity(AndroidDensity_androidKt.m23506a(getContext()));
        if (m20871q0(newConfig) != this.currentFontWeightAdjustment) {
            this.currentFontWeightAdjustment = m20871q0(newConfig);
            setFontFamilyResolver(FontFamilyResolver_androidKt.m22813a(getContext()));
        }
        this.configurationChangeObserver.invoke(newConfig);
    }

    @Override // android.view.View
    public InputConnection onCreateInputConnection(EditorInfo outAttrs) {
        AndroidPlatformTextInputSession androidPlatformTextInputSession = (AndroidPlatformTextInputSession) SessionMutex.m16975d(this.textInputSessionMutex);
        return androidPlatformTextInputSession == null ? this.legacyTextInputServiceAndroid.m23141o(outAttrs) : androidPlatformTextInputSession.m21101d(outAttrs);
    }

    @Override // android.view.View
    public void onCreateVirtualViewTranslationRequests(long[] virtualIds, int[] supportedFormats, Consumer requestsCollector) {
        this.contentCaptureManager.m17056v(virtualIds, supportedFormats, requestsCollector);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        AndroidAutofill androidAutofill;
        LifecycleOwner lifecycleOwner;
        super.onDetachedFromWindow();
        getSnapshotObserver().m20710l();
        ViewTreeOwners viewTreeOwners = getViewTreeOwners();
        Lifecycle lifecycle = (viewTreeOwners == null || (lifecycleOwner = viewTreeOwners.getLifecycleOwner()) == null) ? null : lifecycleOwner.getLifecycle();
        if (lifecycle == null) {
            InlineClassHelperKt.m19570c("No lifecycle owner exists");
            throw new KotlinNothingValueException();
        }
        lifecycle.mo31330d(this.contentCaptureManager);
        lifecycle.mo31330d(this);
        if (m20864e0() && (androidAutofill = this._autofill) != null) {
            AutofillCallback.f26031a.m17009b(androidAutofill);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.globalLayoutListener);
        getViewTreeObserver().removeOnScrollChangedListener(this.scrollChangedListener);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.touchModeChangeListener);
        if (Build.VERSION.SDK_INT >= 31) {
            AndroidComposeViewTranslationCallbackS.f28897a.m21055a(this);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean gainFocus, int direction, android.graphics.Rect previouslyFocusedRect) {
        super.onFocusChanged(gainFocus, direction, previouslyFocusedRect);
        if (gainFocus || hasFocus()) {
            return;
        }
        getFocusOwner().mo17255o();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l2, int t2, int r2, int b3) {
        this.measureAndLayoutDelegate.m20465r(this.resendMotionEventOnLayout);
        this.onMeasureConstraints = null;
        m20860Y0();
        if (this._androidViewsHandler != null) {
            getAndroidViewsHandler$ui_release().layout(0, 0, r2 - l2, b3 - t2);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                m20877x0(getRoot());
            }
            long jM20867j0 = m20867j0(widthMeasureSpec);
            int iM150752b = (int) ULong.m150752b(jM20867j0 >>> 32);
            int iM150752b2 = (int) ULong.m150752b(jM20867j0 & 4294967295L);
            long jM20867j1 = m20867j0(heightMeasureSpec);
            long jM23525a = Constraints.INSTANCE.m23525a(iM150752b, iM150752b2, (int) ULong.m150752b(jM20867j1 >>> 32), (int) ULong.m150752b(4294967295L & jM20867j1));
            Constraints constraints = this.onMeasureConstraints;
            boolean zM23512f = false;
            if (constraints == null) {
                this.onMeasureConstraints = Constraints.m23507a(jM23525a);
                this.wasMeasuredWithMultipleConstraints = false;
            } else {
                if (constraints != null) {
                    zM23512f = Constraints.m23512f(constraints.getValue(), jM23525a);
                }
                if (!zM23512f) {
                    this.wasMeasuredWithMultipleConstraints = true;
                }
            }
            this.measureAndLayoutDelegate.m20459I(jM23525a);
            this.measureAndLayoutDelegate.m20467t();
            setMeasuredDimension(getRoot().m20233u0(), getRoot().m20180P());
            if (this._androidViewsHandler != null) {
                getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec(getRoot().m20233u0(), 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().m20180P(), 1073741824));
            }
            Unit unit = Unit.f175455a;
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.view.View
    public void onProvideAutofillVirtualStructure(ViewStructure structure, int flags) {
        AndroidAutofill androidAutofill;
        if (!m20864e0() || structure == null || (androidAutofill = this._autofill) == null) {
            return;
        }
        AndroidAutofill_androidKt.m16994b(androidAutofill, structure);
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int layoutDirection) {
        if (this.superclassInitComplete) {
            LayoutDirection layoutDirectionM17226e = FocusInteropUtils_androidKt.m17226e(layoutDirection);
            if (layoutDirectionM17226e == null) {
                layoutDirectionM17226e = LayoutDirection.Ltr;
            }
            setLayoutDirection(layoutDirectionM17226e);
        }
    }

    @Override // android.view.View
    public void onScrollCaptureSearch(android.graphics.Rect localVisibleRect, Point windowOffset, Consumer targets) {
        ScrollCapture scrollCapture;
        if (Build.VERSION.SDK_INT < 31 || (scrollCapture = this.scrollCapture) == null) {
            return;
        }
        scrollCapture.m21625d(this, getSemanticsOwner(), getCoroutineContext(), targets);
    }

    @Override // android.view.View
    public void onVirtualViewTranslationResponses(LongSparseArray response) {
        AndroidContentCaptureManager androidContentCaptureManager = this.contentCaptureManager;
        androidContentCaptureManager.m17044A(androidContentCaptureManager, response);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean hasWindowFocus) {
        boolean zM20891b;
        this._windowInfo.m21447c(hasWindowFocus);
        this.keyboardModifiersRequireUpdate = true;
        super.onWindowFocusChanged(hasWindowFocus);
        if (!hasWindowFocus || getShowLayoutBounds() == (zM20891b = INSTANCE.m20891b())) {
            return;
        }
        setShowLayoutBounds(zM20891b);
        m20889v0();
    }

    @Override // androidx.p504lifecycle.DefaultLifecycleObserver
    /* JADX INFO: renamed from: p */
    public /* synthetic */ void mo17052p(LifecycleOwner lifecycleOwner) {
        AbstractC2380a.m31500b(this, lifecycleOwner);
    }

    /* JADX INFO: renamed from: p0 */
    public FocusDirection m20888p0(android.view.KeyEvent keyEvent) {
        long jM19205a = KeyEvent_androidKt.m19205a(keyEvent);
        Key.Companion companion = Key.INSTANCE;
        if (Key.m19171p(jM19205a, companion.m19186l())) {
            return FocusDirection.m17198i(KeyEvent_androidKt.m19210f(keyEvent) ? FocusDirection.INSTANCE.m17210f() : FocusDirection.INSTANCE.m17209e());
        }
        if (Key.m19171p(jM19205a, companion.m19179e())) {
            return FocusDirection.m17198i(FocusDirection.INSTANCE.m17211g());
        }
        if (Key.m19171p(jM19205a, companion.m19178d())) {
            return FocusDirection.m17198i(FocusDirection.INSTANCE.m17208d());
        }
        if (Key.m19171p(jM19205a, companion.m19180f()) ? true : Key.m19171p(jM19205a, companion.m19185k())) {
            return FocusDirection.m17198i(FocusDirection.INSTANCE.m17212h());
        }
        if (Key.m19171p(jM19205a, companion.m19177c()) ? true : Key.m19171p(jM19205a, companion.m19184j())) {
            return FocusDirection.m17198i(FocusDirection.INSTANCE.m17205a());
        }
        if (Key.m19171p(jM19205a, companion.m19176b()) ? true : Key.m19171p(jM19205a, companion.m19181g()) ? true : Key.m19171p(jM19205a, companion.m19183i())) {
            return FocusDirection.m17198i(FocusDirection.INSTANCE.m17206b());
        }
        if (Key.m19171p(jM19205a, companion.m19175a()) ? true : Key.m19171p(jM19205a, companion.m19182h())) {
            return FocusDirection.m17198i(FocusDirection.INSTANCE.m17207c());
        }
        return null;
    }

    @Override // androidx.p504lifecycle.DefaultLifecycleObserver
    /* JADX INFO: renamed from: q */
    public /* synthetic */ void mo17053q(LifecycleOwner lifecycleOwner) {
        AbstractC2380a.m31503e(this, lifecycleOwner);
    }

    @Override // androidx.p504lifecycle.DefaultLifecycleObserver
    /* JADX INFO: renamed from: r */
    public /* synthetic */ void mo17054r(LifecycleOwner lifecycleOwner) {
        AbstractC2380a.m31499a(this, lifecycleOwner);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int direction, android.graphics.Rect previouslyFocusedRect) {
        if (isFocused()) {
            return true;
        }
        if (getFocusOwner().mo17252l().mo17334b()) {
            return super.requestFocus(direction, previouslyFocusedRect);
        }
        if (isInTouchMode()) {
            return false;
        }
        FocusDirection focusDirectionM17225d = FocusInteropUtils_androidKt.m17225d(direction);
        final int value = focusDirectionM17225d != null ? focusDirectionM17225d.getValue() : FocusDirection.INSTANCE.m17206b();
        Boolean boolMo17248g = getFocusOwner().mo17248g(value, previouslyFocusedRect != null ? RectHelper_androidKt.m18087e(previouslyFocusedRect) : null, new Function1<FocusTargetNode, Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeView.requestFocus.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(FocusTargetNode focusTargetNode) {
                Boolean boolM17379k = FocusTransactionsKt.m17379k(focusTargetNode, value);
                return Boolean.valueOf(boolM17379k != null ? boolM17379k.booleanValue() : false);
            }
        });
        if (boolMo17248g != null) {
            return boolMo17248g.booleanValue();
        }
        return false;
    }

    @Override // androidx.compose.p005ui.node.Owner
    /* JADX INFO: renamed from: s */
    public void mo20691s(LayoutNode layoutNode, boolean affectsLookahead, boolean forceRequest) {
        if (affectsLookahead) {
            if (this.measureAndLayoutDelegate.m20454C(layoutNode, forceRequest)) {
                m20844Q0(this, null, 1, null);
            }
        } else if (this.measureAndLayoutDelegate.m20457F(layoutNode, forceRequest)) {
            m20844Q0(this, null, 1, null);
        }
    }

    public void setAccessibilityEventBatchIntervalMillis(long intervalMillis) {
        this.composeAccessibilityDelegate.m21003S0(intervalMillis);
    }

    public final void setConfigurationChangeObserver(@NotNull Function1<? super Configuration, Unit> function1) {
        this.configurationChangeObserver = function1;
    }

    public final void setContentCaptureManager$ui_release(@NotNull AndroidContentCaptureManager androidContentCaptureManager) {
        this.contentCaptureManager = androidContentCaptureManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v5 */
    public void setCoroutineContext(@NotNull CoroutineContext coroutineContext) {
        this.coroutineContext = coroutineContext;
        DelegatableNode head = getRoot().getNodes().getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_HEAD java.lang.String();
        if (head instanceof SuspendingPointerInputModifierNode) {
            ((SuspendingPointerInputModifierNode) head).mo19504i1();
        }
        int iM20631a = NodeKind.m20631a(16);
        if (!head.getNode().getIsAttached()) {
            InlineClassHelperKt.m19569b("visitSubtree called on an unattached node");
        }
        Modifier.Node child = head.getNode().getChild();
        LayoutNode layoutNodeM19996m = DelegatableNodeKt.m19996m(head);
        NestedVectorStack nestedVectorStack = new NestedVectorStack();
        while (layoutNodeM19996m != null) {
            if (child == null) {
                child = layoutNodeM19996m.getNodes().getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_HEAD java.lang.String();
            }
            if ((child.getAggregateChildKindSet() & iM20631a) != 0) {
                while (child != null) {
                    if ((child.getKindSet() & iM20631a) != 0) {
                        ?? M19990g = child;
                        ?? mutableVector = 0;
                        while (M19990g != 0) {
                            if (M19990g instanceof PointerInputModifierNode) {
                                PointerInputModifierNode pointerInputModifierNode = (PointerInputModifierNode) M19990g;
                                if (pointerInputModifierNode instanceof SuspendingPointerInputModifierNode) {
                                    ((SuspendingPointerInputModifierNode) pointerInputModifierNode).mo19504i1();
                                }
                            } else if ((M19990g.getKindSet() & iM20631a) != 0 && (M19990g instanceof DelegatingNode)) {
                                Modifier.Node delegate = ((DelegatingNode) M19990g).getDelegate();
                                int i3 = 0;
                                M19990g = M19990g;
                                mutableVector = mutableVector;
                                while (delegate != null) {
                                    if ((delegate.getKindSet() & iM20631a) != 0) {
                                        i3++;
                                        mutableVector = mutableVector;
                                        if (i3 == 1) {
                                            M19990g = delegate;
                                        } else {
                                            if (mutableVector == 0) {
                                                mutableVector = new MutableVector(new Modifier.Node[16], 0);
                                            }
                                            if (M19990g != 0) {
                                                mutableVector.m16059b(M19990g);
                                                M19990g = 0;
                                            }
                                            mutableVector.m16059b(delegate);
                                        }
                                    }
                                    delegate = delegate.getChild();
                                    M19990g = M19990g;
                                    mutableVector = mutableVector;
                                }
                                if (i3 == 1) {
                                }
                            }
                            M19990g = DelegatableNodeKt.m19990g(mutableVector);
                        }
                    }
                    child = child.getChild();
                }
            }
            nestedVectorStack.m20493c(layoutNodeM19996m.m20238x0());
            layoutNodeM19996m = nestedVectorStack.m20491a() ? (LayoutNode) nestedVectorStack.m20492b() : null;
            child = null;
        }
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long j3) {
        this.lastMatrixRecalculationAnimationTime = j3;
    }

    public final void setOnViewTreeOwnersAvailable(@NotNull Function1<? super ViewTreeOwners, Unit> callback) {
        ViewTreeOwners viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            callback.invoke(viewTreeOwners);
        }
        if (isAttachedToWindow()) {
            return;
        }
        this.onViewTreeOwnersAvailable = callback;
    }

    @Override // androidx.compose.p005ui.node.Owner
    public void setShowLayoutBounds(boolean z2) {
        this.showLayoutBounds = z2;
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // androidx.compose.p005ui.node.Owner
    /* JADX INFO: renamed from: t */
    public long mo20692t(long localPosition) {
        m20834J0();
        return Matrix.m17998f(this.viewToWindowMatrix, localPosition);
    }

    @Override // androidx.compose.p005ui.node.Owner
    /* JADX INFO: renamed from: u */
    public void mo20693u(LayoutNode layoutNode) {
        this.composeAccessibilityDelegate.m21013t0(layoutNode);
        this.contentCaptureManager.m17058x(layoutNode);
    }

    @Override // androidx.compose.p005ui.node.Owner
    /* JADX INFO: renamed from: v */
    public void mo20694v(LayoutNode layoutNode, boolean affectsLookahead) {
        this.measureAndLayoutDelegate.m20461i(layoutNode, affectsLookahead);
    }

    /* JADX INFO: renamed from: v0 */
    public void m20889v0() {
        m20876w0(getRoot());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.p005ui.node.Owner
    /* JADX INFO: renamed from: w */
    public Object mo20695w(Function2 function2, Continuation continuation) {
        AndroidComposeView$textInputSession$1 androidComposeView$textInputSession$1;
        if (continuation instanceof AndroidComposeView$textInputSession$1) {
            androidComposeView$textInputSession$1 = (AndroidComposeView$textInputSession$1) continuation;
            int i3 = androidComposeView$textInputSession$1.f28816n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                androidComposeView$textInputSession$1.f28816n = i3 - Integer.MIN_VALUE;
            } else {
                androidComposeView$textInputSession$1 = new AndroidComposeView$textInputSession$1(this, continuation);
            }
        } else {
            androidComposeView$textInputSession$1 = new AndroidComposeView$textInputSession$1(this, continuation);
        }
        Object obj = androidComposeView$textInputSession$1.f28814l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = androidComposeView$textInputSession$1.f28816n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            AtomicReference atomicReference = this.textInputSessionMutex;
            Function1<CoroutineScope, AndroidPlatformTextInputSession> function1 = new Function1<CoroutineScope, AndroidPlatformTextInputSession>() { // from class: androidx.compose.ui.platform.AndroidComposeView$textInputSession$2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final AndroidPlatformTextInputSession invoke(CoroutineScope coroutineScope) {
                    AndroidComposeView androidComposeView = this.f28817g;
                    return new AndroidPlatformTextInputSession(androidComposeView, androidComposeView.getTextInputService(), coroutineScope);
                }
            };
            androidComposeView$textInputSession$1.f28816n = 1;
            if (SessionMutex.m16978h(atomicReference, function1, function2, androidComposeView$textInputSession$1) == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.p005ui.node.Owner
    /* JADX INFO: renamed from: x */
    public void mo20696x(LayoutNode node) {
    }

    @Override // androidx.compose.p005ui.node.Owner
    /* JADX INFO: renamed from: y */
    public void mo20697y(LayoutNode node) {
        this.measureAndLayoutDelegate.m20468v(node);
        m20883O0();
    }

    @Override // androidx.compose.p005ui.input.pointer.PositionCalculator
    /* JADX INFO: renamed from: z */
    public long mo19486z(long localPosition) {
        m20834J0();
        long jM17998f = Matrix.m17998f(this.viewToWindowMatrix, localPosition);
        return OffsetKt.m17475a(Offset.m17462m(jM17998f) + Offset.m17462m(this.windowPosition), Offset.m17463n(jM17998f) + Offset.m17463n(this.windowPosition));
    }
}
